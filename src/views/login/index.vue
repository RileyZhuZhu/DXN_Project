<template>
  <div class="login-container">
    <!-- Canvas 粒子能量场背景 -->
    <canvas ref="energyCanvas" class="energy-canvas"></canvas>

    <!-- 扫描线 HUD 效果 -->
    <div class="scan-line"></div>
    <div class="hud-corner tl"></div>
    <div class="hud-corner tr"></div>
    <div class="hud-corner bl"></div>
    <div class="hud-corner br"></div>

    <!-- 背景能量环 -->
    <div class="energy-ring-outer"></div>
    <div class="energy-ring-inner"></div>

    <!-- 登录卡片 -->
    <div class="login-card">
      <!-- 顶部装饰条 -->
      <div class="card-accent-bar"></div>

      <div class="system-logo">
        <div class="logo-icon">
          <svg viewBox="0 0 100 100" class="energy-logo">
            <!-- 外环 -->
            <circle cx="50" cy="50" r="45" fill="none" stroke="#38bdf8" stroke-width="1" opacity="0.4" stroke-dasharray="4 4"/>
            <circle cx="50" cy="50" r="38" fill="none" stroke="#38bdf8" stroke-width="0.5" opacity="0.3"/>
            <!-- 能量射线 -->
            <line x1="50" y1="10" x2="50" y2="50" stroke="#7dd3fc" stroke-width="2" stroke-linecap="round" opacity="0.9"/>
            <line x1="50" y1="90" x2="50" y2="50" stroke="#7dd3fc" stroke-width="2" stroke-linecap="round" opacity="0.9"/>
            <line x1="10" y1="50" x2="50" y2="50" stroke="#7dd3fc" stroke-width="2" stroke-linecap="round" opacity="0.9"/>
            <line x1="90" y1="50" x2="50" y2="50" stroke="#7dd3fc" stroke-width="2" stroke-linecap="round" opacity="0.9"/>
            <!-- 对角能量束 -->
            <line x1="22" y1="22" x2="50" y2="50" stroke="#38bdf8" stroke-width="1.5" stroke-linecap="round" opacity="0.6"/>
            <line x1="78" y1="22" x2="50" y2="50" stroke="#38bdf8" stroke-width="1.5" stroke-linecap="round" opacity="0.6"/>
            <line x1="22" y1="78" x2="50" y2="50" stroke="#38bdf8" stroke-width="1.5" stroke-linecap="round" opacity="0.6"/>
            <line x1="78" y1="78" x2="50" y2="50" stroke="#38bdf8" stroke-width="1.5" stroke-linecap="round" opacity="0.6"/>
            <!-- 中心能量球 -->
            <circle cx="50" cy="50" r="8" fill="#38bdf8" opacity="0.9"/>
            <circle cx="50" cy="50" r="14" fill="none" stroke="#38bdf8" stroke-width="1.5" opacity="0.5"/>
            <circle cx="50" cy="50" r="5" fill="#bae6fd" opacity="0.8"/>
          </svg>
        </div>
      </div>

      <div class="system-title">
        <h1>{{ title }}</h1>
        <div class="subtitle-line">
          <span class="line"></span>
          <span class="subtitle">定向能武器系统</span>
          <span class="line"></span>
        </div>
      </div>

      <!-- 状态指示 -->
      <div class="status-bar">
        <span class="status-dot online"></span>
        <span class="status-text">系统在线</span>
      </div>

      <el-form
        ref="loginForm"
        :model="loginForm"
        class="login-form"
        autocomplete="on"
        label-position="top"
      >
        <el-form-item prop="username">
          <el-input
            ref="username"
            v-model="loginForm.username"
            placeholder="用户名"
            name="username"
            type="text"
            tabindex="1"
            autocomplete="on"
          />
        </el-form-item>
        <el-tooltip
          v-model="capsTooltip"
          content="Caps lock is On"
          placement="right"
          manual
        >
          <el-form-item prop="password">
            <el-input
              :key="passwordType"
              ref="password"
              v-model="loginForm.password"
              :type="passwordType"
              placeholder="密码"
              name="password"
              tabindex="2"
              autocomplete="on"
              @keyup.native="checkCapslock"
              @blur="capsTooltip = false"
              @keyup.enter.native="handleLogin"
            />
          </el-form-item>
        </el-tooltip>
        <el-button
          :loading="loading"
          type="primary"
          style="width:100%;margin-bottom:30px;color:#fff;"
          @click.native.prevent="handleLogin"
        >登 录
        </el-button>
      </el-form>

      <div class="login-footer">
        <div class="footer-line"></div>
        <div class="login_copyright">北京华戍防务技术有限公司 版权所有©2019-{{ times }}</div>
      </div>
    </div>
  </div>
</template>

<script>
import { validUsername } from "@/utils/validate";
import { mapGetters } from "vuex";
import { getpermissions } from "@/api/user";
import settings from "@/settings";

export default {
  name: "Login",
  data() {
    const validateUsername = (rule, value, callback) => {
      if (!validUsername(value)) {
        callback(new Error("Please enter the correct user name"));
      } else {
        callback();
      }
    };
    const validatePassword = (rule, value, callback) => {
      if (value.length < 6 || value.length > 20) {
        callback(new Error("密码长度必须在6-20位之间"));
      } else if (!/[a-zA-Z]/.test(value)) {
        callback(new Error("密码必须包含字母"));
      } else if (!/[0-9]/.test(value)) {
        callback(new Error("密码必须包含数字"));
      } else if (!/_/.test(value)) {
        callback(new Error("密码必须包含下划线"));
      } else {
        callback();
      }
    };
    return {
      loginForm: {
        username: "",
        password: ""
      },
      loginRules: {
        username: [{ required: true, trigger: "blur", validator: validateUsername }],
        password: [{ required: true, trigger: "blur", validator: validatePassword }]
      },
      passwordType: "password",
      capsTooltip: false,
      loading: false,
      showDialog: false,
      redirect: undefined,
      otherQuery: {},
      times: ""
    };
  },
  watch: {
    $route: {
      handler: function (route) {
        const query = route.query;
        if (query) {
          this.redirect = query.redirect;
          this.otherQuery = this.getOtherQuery(query);
        }
      },
      immediate: true
    }
  },
  created() {
    let data = new Date();
    this.times = data.getFullYear();
  },
  mounted() {
    if (this.loginForm.username === "") {
      this.$refs.username.focus();
    } else if (this.loginForm.password === "") {
      this.$refs.password.focus();
    }
    this.initEnergyField();
    window.addEventListener("resize", this.handleResize);
  },
  beforeDestroy() {
    window.removeEventListener("resize", this.handleResize);
    if (this.animFrame) {
      cancelAnimationFrame(this.animFrame);
    }
  },
  computed: {
    ...mapGetters([
      "sidebar"
    ]),
    title() {
      return settings.title;
    }
  },
  methods: {
    initEnergyField() {
      const canvas = this.$refs.energyCanvas;
      if (!canvas) return;
      const ctx = canvas.getContext("2d");
      let particles = [];
      const PARTICLE_COUNT = 120;
      const CONNECTION_DIST = 160;

      const resize = () => {
        canvas.width = window.innerWidth;
        canvas.height = window.innerHeight;
      };
      resize();

      class Particle {
        constructor() {
          this.reset();
        }
        reset() {
          this.x = Math.random() * canvas.width;
          this.y = Math.random() * canvas.height;
          this.size = Math.random() * 2.5 + 0.5;
          this.speedX = (Math.random() - 0.5) * 0.6;
          this.speedY = (Math.random() - 0.5) * 0.6;
          this.opacity = Math.random() * 0.6 + 0.2;
          this.hue = Math.random() * 60 + 190;
        }
        update() {
          this.x += this.speedX;
          this.y += this.speedY;
          if (this.x < 0 || this.x > canvas.width || this.y < 0 || this.y > canvas.height) {
            this.reset();
          }
        }
        draw() {
          ctx.beginPath();
          ctx.arc(this.x, this.y, this.size, 0, Math.PI * 2);
          ctx.fillStyle = `hsla(${this.hue}, 90%, 65%, ${this.opacity})`;
          ctx.fill();

          const gradient = ctx.createRadialGradient(this.x, this.y, 0, this.x, this.y, this.size * 4);
          gradient.addColorStop(0, `hsla(${this.hue}, 90%, 70%, ${this.opacity * 0.3})`);
          gradient.addColorStop(1, `hsla(${this.hue}, 90%, 70%, 0)`);
          ctx.beginPath();
          ctx.arc(this.x, this.y, this.size * 4, 0, Math.PI * 2);
          ctx.fillStyle = gradient;
          ctx.fill();
        }
      }

      for (let i = 0; i < PARTICLE_COUNT; i++) {
        particles.push(new Particle());
      }

      const animate = () => {
        ctx.clearRect(0, 0, canvas.width, canvas.height);

        // 网格线
        ctx.strokeStyle = "rgba(56, 189, 248, 0.03)";
        ctx.lineWidth = 0.5;
        const gridSize = 60;
        for (let x = 0; x < canvas.width; x += gridSize) {
          ctx.beginPath();
          ctx.moveTo(x, 0);
          ctx.lineTo(x, canvas.height);
          ctx.stroke();
        }
        for (let y = 0; y < canvas.height; y += gridSize) {
          ctx.beginPath();
          ctx.moveTo(0, y);
          ctx.lineTo(canvas.width, y);
          ctx.stroke();
        }

        particles.forEach((p) => {
          p.update();
          p.draw();
        });

        // 粒子连线
        for (let i = 0; i < particles.length; i++) {
          for (let j = i + 1; j < particles.length; j++) {
            const dx = particles[i].x - particles[j].x;
            const dy = particles[i].y - particles[j].y;
            const dist = Math.sqrt(dx * dx + dy * dy);
            if (dist < CONNECTION_DIST) {
              const alpha = (1 - dist / CONNECTION_DIST) * 0.25;
              ctx.beginPath();
              ctx.moveTo(particles[i].x, particles[i].y);
              ctx.lineTo(particles[j].x, particles[j].y);
              ctx.strokeStyle = `hsla(${(particles[i].hue + particles[j].hue) / 2}, 80%, 60%, ${alpha})`;
              ctx.lineWidth = 0.8;
              ctx.stroke();
            }
          }
        }

        this.animFrame = requestAnimationFrame(animate);
      };

      this.handleResize = () => {
        canvas.width = window.innerWidth;
        canvas.height = window.innerHeight;
        particles = [];
        for (let i = 0; i < PARTICLE_COUNT; i++) {
          particles.push(new Particle());
        }
      };

      animate();
    },
    checkCapslock(e) {
      const { key } = e;
      this.capsTooltip = key && key.length === 1 && (key >= "A" && key <= "Z");
    },
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true;
          this.$store.dispatch("user/login", { ...this.loginForm, password: this.$md5(this.loginForm.password) })
            .then(() => {
              this.$router.push({ path: this.redirect || "/" });
              this.loading = false;
              this.$store.dispatch("app/toggleSideBar");
            })
            .catch((error) => {
              this.loading = false;
            });
        } else {
          return false;
        }
      });
    },
    getOtherQuery(query) {
      return Object.keys(query).reduce((acc, cur) => {
        if (cur !== "redirect") {
          acc[cur] = query[cur];
        }
        return acc;
      }, {});
    }
  }
};
</script>

<style scoped lang="scss">

.login-container {
  min-height: 100vh;
  background: #050a18;
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
  position: relative;
  overflow: hidden;
}

/* Canvas 粒子能量场背景 */
.energy-canvas {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 0;
  pointer-events: none;
}

/* 扫描线 HUD 效果 */
.scan-line {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 2px;
  background: linear-gradient(90deg, transparent, rgba(56, 189, 248, 0.3), transparent);
  z-index: 1;
  pointer-events: none;
  animation: scanDown 4s ease-in-out infinite;
}

@keyframes scanDown {
  0%, 100% { top: 0; opacity: 0.3; }
  50% { top: 100%; opacity: 1; }
  51% { top: 100%; opacity: 0; }
}

/* HUD 四角标识 */
.hud-corner {
  position: fixed;
  width: 40px;
  height: 40px;
  z-index: 1;
  pointer-events: none;
  border-color: rgba(56, 189, 248, 0.3);
  border-style: solid;
  border-width: 0;
}
.hud-corner.tl { top: 30px; left: 30px; border-top-width: 1px; border-left-width: 1px; }
.hud-corner.tr { top: 30px; right: 30px; border-top-width: 1px; border-right-width: 1px; }
.hud-corner.bl { bottom: 30px; left: 30px; border-bottom-width: 1px; border-left-width: 1px; }
.hud-corner.br { bottom: 30px; right: 30px; border-bottom-width: 1px; border-right-width: 1px; }

/* 背景能量环 */
.energy-ring-outer {
  position: fixed;
  width: 600px;
  height: 600px;
  border: 1px solid rgba(56, 189, 248, 0.06);
  border-radius: 50%;
  z-index: 0;
  pointer-events: none;
  animation: ringRotate 30s linear infinite;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

.energy-ring-inner {
  position: fixed;
  width: 400px;
  height: 400px;
  border: 1px solid rgba(56, 189, 248, 0.04);
  border-radius: 50%;
  z-index: 0;
  pointer-events: none;
  animation: ringRotate 20s linear infinite reverse;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

@keyframes ringRotate {
  from { transform: translate(-50%, -50%) rotate(0deg); }
  to { transform: translate(-50%, -50%) rotate(360deg); }
}

/* 登录卡片 */
.login-card {
  background: rgba(8, 16, 35, 0.85);
  backdrop-filter: blur(20px);
  -webkit-backdrop-filter: blur(20px);
  border: 1px solid rgba(56, 189, 248, 0.15);
  border-radius: 12px;
  box-shadow:
    0 0 40px rgba(56, 189, 248, 0.05),
    inset 0 0 40px rgba(56, 189, 248, 0.02);
  padding: 40px;
  width: 100%;
  max-width: 420px;
  position: relative;
  z-index: 2;
}

/* 顶部装饰光条 */
.card-accent-bar {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 2px;
  background: linear-gradient(90deg,
    transparent,
    rgba(56, 189, 248, 0.8) 20%,
    #38bdf8 50%,
    rgba(56, 189, 248, 0.8) 80%,
    transparent
  );
  animation: accentPulse 3s ease-in-out infinite;
}

@keyframes accentPulse {
  0%, 100% { opacity: 0.6; }
  50% { opacity: 1; }
}

/* LOGO */
.system-logo {
  text-align: center;
  margin-bottom: 16px;
}

.logo-icon {
  width: 90px;
  height: 90px;
  margin: 0 auto 15px;
  background: radial-gradient(circle, rgba(56, 189, 248, 0.15) 0%, transparent 70%);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 1px solid rgba(56, 189, 248, 0.1);
}

.energy-logo {
  width: 50px;
  height: 50px;
  animation: logoPulse 3s ease-in-out infinite;
}

@keyframes logoPulse {
  0%, 100% { transform: scale(1); opacity: 0.9; }
  50% { transform: scale(1.08); opacity: 1; }
}

/* 标题 */
.system-title {
  text-align: center;
  margin-bottom: 20px;
}

.system-title h1 {
  color: #e2e8f0;
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 10px;
  letter-spacing: 2px;
  text-shadow: 0 0 20px rgba(56, 189, 248, 0.3);
}

.subtitle-line {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
}

.subtitle-line .line {
  display: inline-block;
  width: 40px;
  height: 1px;
  background: linear-gradient(90deg, transparent, rgba(56, 189, 248, 0.5), transparent);
}

.subtitle-line .subtitle {
  color: #38bdf8;
  font-size: 11px;
  letter-spacing: 3px;
  font-weight: 400;
  text-shadow: 0 0 10px rgba(56, 189, 248, 0.4);
}

/* 系统状态栏 */
.status-bar {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  margin-bottom: 24px;
  padding: 6px 16px;
  background: rgba(56, 189, 248, 0.05);
  border: 1px solid rgba(56, 189, 248, 0.1);
  border-radius: 4px;
}

.status-dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: #22c55e;
}

.status-dot.online {
  animation: dotPulse 2s ease-in-out infinite;
  box-shadow: 0 0 6px #22c55e;
}

@keyframes dotPulse {
  0%, 100% { opacity: 1; }
  50% { opacity: 0.4; }
}

.status-text {
  color: #64748b;
  font-size: 11px;
  letter-spacing: 1px;
}

.status-sep {
  color: #334155;
  font-size: 11px;
}

/* 输入框样式 */
::v-deep .el-input--medium .el-input__inner {
  height: 42px !important;
  line-height: 42px !important;
  background: rgba(15, 23, 42, 0.8) !important;
  border: 1px solid rgba(56, 189, 248, 0.15) !important;
  border-radius: 6px !important;
  color: #e2e8f0 !important;
  padding-left: 16px !important;
  transition: all 0.3s ease !important;
}

::v-deep .el-input--medium .el-input__inner:focus {
  border-color: #38bdf8 !important;
  box-shadow: 0 0 12px rgba(56, 189, 248, 0.15) !important;
  background: rgba(15, 23, 42, 0.95) !important;
}

::v-deep .el-input--medium .el-input__inner::placeholder {
  color: #475569 !important;
}

::v-deep .el-form-item {
  margin-bottom: 20px !important;
}

/* 登录按钮 */
::v-deep .el-button--primary {
  background: linear-gradient(135deg, #0284c7, #0ea5e9) !important;
  border: none !important;
  border-radius: 6px !important;
  font-weight: 600 !important;
  letter-spacing: 4px !important;
  height: 42px !important;
  line-height: 42px !important;
  padding: 0 !important;
  position: relative !important;
  overflow: hidden !important;
  transition: all 0.3s ease !important;
}

::v-deep .el-button--primary:hover {
  background: linear-gradient(135deg, #0369a1, #38bdf8) !important;
  box-shadow: 0 0 20px rgba(56, 189, 248, 0.3) !important;
  transform: translateY(-1px) !important;
}

::v-deep .el-button--primary:active {
  transform: translateY(0) !important;
}

::v-deep .el-button--primary.is-loading {
  background: linear-gradient(135deg, #0284c7, #0284c7) !important;
}

/* 底部版权 */
.login-footer {
  text-align: center;
}

.footer-line {
  height: 1px;
  background: linear-gradient(90deg, transparent, rgba(56, 189, 248, 0.15), transparent);
  margin-bottom: 14px;
}

.login_copyright {
  color: #334155;
  font-size: 11px;
  letter-spacing: 0.5px;
}

::v-deep .el-button--medium {
  padding: 13px 20px;
  font-weight: bold;
  font-size: 16px;
}

</style>
