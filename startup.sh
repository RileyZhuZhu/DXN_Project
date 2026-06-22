#!/bin/bash
#
# DXN 资源管理平台微服务集群 - 一键启动脚本
#

set -e

# =============================================
# 颜色定义
# =============================================
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$PROJECT_DIR"

# =============================================
# 配置
# =============================================
JAVA_17_HOME="/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home"

SERVICES=(
    "pm-eureka:8260"
    "pm-auth-zuul:8280"
    "pm-basic-data:8281"
    "pm-wqzf:8283"
    "pm-efficiency-analy:8282"
)

LOG_DIR="$PROJECT_DIR/logs"

# =============================================
# 工具函数
# =============================================
log()    { echo -e "${GREEN}[$(date +%H:%M:%S)]${NC} $*"; }
warn()   { echo -e "${YELLOW}[$(date +%H:%M:%S)]  ⚠ $*${NC}"; }
error()  { echo -e "${RED}[$(date +%H:%M:%S)]  ✖ $*${NC}"; }
header() { echo -e "\n${BLUE}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"; }

set_java_17() {
    if [ -d "$JAVA_17_HOME" ]; then
        export JAVA_HOME="$JAVA_17_HOME"
        export PATH="$JAVA_HOME/bin:$PATH"
        log "JAVA_HOME → $JAVA_HOME"
    else
        # 尝试自动查找
        JAVA_17=$(/usr/libexec/java_home -v 17 2>/dev/null || true)
        if [ -n "$JAVA_17" ]; then
            export JAVA_HOME="$JAVA_17"
            export PATH="$JAVA_HOME/bin:$PATH"
            log "JAVA_HOME → $JAVA_HOME"
        else
            error "JDK 17 未找到！请先安装: brew install openjdk@17"
            exit 1
        fi
    fi
    java -version 2>&1 | head -1
}

check_port() {
    lsof -i :"$1" 2>/dev/null | grep -q LISTEN
}

wait_for_port() {
    local port=$1 service=$2 timeout=${3:-60}
    local waited=0
    while ! check_port "$port" && [ $waited -lt $timeout ]; do
        sleep 2
        waited=$((waited + 2))
    done
    if check_port "$port"; then
        log "$service 已启动 (端口 $port)"
        return 0
    else
        error "$service 启动超时 (${timeout}s)"
        return 1
    fi
}

kill_service() {
    local jar=$1
    pkill -f "$jar" 2>/dev/null || true
}

# =============================================
# 清理旧进程
# =============================================
cleanup() {
    header
    echo "  清理旧进程..."
    for entry in "${SERVICES[@]}"; do
        local name="${entry%%:*}"
        local jar="${name}-0.0.1-SNAPSHOT.jar"
        kill_service "$jar"
    done
    sleep 2
    log "旧进程已清理"
}

# =============================================
# 构建项目
# =============================================
build() {
    header
    echo "  编译项目..."
    mkdir -p "$LOG_DIR"
    
    if ! mvn clean package -DskipTests -q 2>&1 | tail -5; then
        error "编译失败！请检查错误信息"
        exit 1
    fi
    log "编译成功 ✅"
}

# =============================================
# 启动服务
# =============================================
start_service() {
    local name=$1 port=$2 jar_name="${name}-0.0.1-SNAPSHOT.jar"
    local jar_path="$PROJECT_DIR/$name/target/$jar_name"
    local enc_jar_path="$PROJECT_DIR/$name/target/${name}-0.0.1-SNAPSHOT-encrypted.jar"
    local log_file="$LOG_DIR/${name}.log"
    
    # 优先用加密 jar
    if [ -f "$enc_jar_path" ]; then
        local target_jar="$enc_jar_path"
        local java_agent="-javaagent:$enc_jar_path"
    elif [ -f "$jar_path" ]; then
        local target_jar="$jar_path"
        local java_agent=""
    else
        error "Jar 文件不存在: $jar_path"
        return 1
    fi
    
    log "启动 $name (端口 $port)..."
    
    # 需要 --add-opens 的只有 eureka（xstream 问题），JDK 17 下可能不需要
    local add_opens=""
    # if [ "$name" = "pm-eureka" ]; then
    #     add_opens="--add-opens java.base/java.lang=ALL-UNNAMED"
    # fi
    
    nohup java $add_opens $java_agent \
        -jar "$target_jar" \
        > "$log_file" 2>&1 &
    
    wait_for_port "$port" "$name"
}

# =============================================
# 显示状态
# =============================================
show_status() {
    header
    echo "  📊 服务状态"
    echo ""
    for entry in "${SERVICES[@]}"; do
        local name="${entry%%:*}"
        local port="${entry##*:}"
        if check_port "$port"; then
            echo -e "    ${GREEN}●${NC} $name  →  http://localhost:$port"
        else
            echo -e "    ${RED}○${NC} $name  →  未启动"
        fi
    done
    echo ""
}

# =============================================
# 主流程
# =============================================
main() {
    echo ""
    echo -e "${BLUE}╔══════════════════════════════════════╗${NC}"
    echo -e "${BLUE}║    DXN 资源管理平台 - 启动脚本       ║${NC}"
    echo -e "${BLUE}╚══════════════════════════════════════╝${NC}"
    
    set_java_17
    
    case "${1:-all}" in
        build)
            build
            ;;
        clean)
            cleanup
            ;;
        status)
            show_status
            ;;
        all)
            cleanup
            build
            for entry in "${SERVICES[@]}"; do
                local name="${entry%%:*}"
                local port="${entry##*:}"
                start_service "$name" "$port"
                sleep 3
            done
            show_status
            log "所有服务已启动！"
            echo ""
            echo -e "  ${GREEN}Eureka Dashboard:${NC}  http://localhost:8260"
            echo ""
            ;;
        *)
            echo "用法: $0 {all|build|clean|status}"
            echo ""
            echo "  all      构建 + 启动全部服务"
            echo "  build    仅编译"
            echo "  clean    停止所有服务"
            echo "  status   查看服务状态"
            ;;
    esac
}

main "$@"
