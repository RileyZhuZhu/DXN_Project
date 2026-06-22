
<!--
  曲线图组件
  使用 Echarts 库实现的响应式曲线图，支持平滑曲线和数据排序
-->
<template>
  <!-- 图表容器，使用传入的类名和样式 -->
  <div :class="className" :style="{height:height,width:width}" />
</template>

<script>
// 引入 echarts 核心库
import echarts from "echarts";

// 引入 echarts 主题
require("echarts/theme/macarons");
// 引入图表自适应大小的混入
import resize from "./mixins/resize";

export default {
  // 使用 resize 混入，实现图表自适应大小
  mixins: [resize],
  // 组件属性定义
  props: {
    // 容器类名
    className: {
      type: String,
      default: "chart"
    },
    // 图表宽度
    width: {
      type: String,
      default: "100%"
    },
    // 图表高度
    height: {
      type: String,
      default: "100%"
    },
    // 是否自动调整大小
    autoResize: {
      type: Boolean,
      default: true
    },
    // 图表数据对象，包含 x 轴和 y 轴数据
    chartData: {
      type: Object,
      required: true
    },
    // 是否平滑曲线，默认为true
    smooth: {
      type: Boolean,
      default: true
    },
    // 是否显示区域填充，默认为false
    areaStyle: {
      type: Boolean,
      default: false
    },
    // 是否排序，默认为false
    sort: {
      type: Boolean,
      default: false
    },
    // 是否降序排列，默认为true（降序）
    descending: {
      type: Boolean,
      default: false
    },
    // 曲线图颜色，支持渐变色数组
    lineColor: {
      type: Array,
      default: () => ["#02A7F0"]
    },
    // 背景色，用于自动调整文字颜色
    backgroundColor: {
      type: String,
      default: "transparent"
    },
    // 是否显示数据点，默认为true
    showSymbol: {
      type: Boolean,
      default: true
    },
    // 数据点大小，默认为4
    symbolSize: {
      type: Number,
      default: 4
    },
    // 是否显示数据点标签，默认为false
    showLabel: {
      type: Boolean,
      default: false
    },
    // 图表标题
    title: {
      type: String,
      default: ""
    },
    // X轴名称
    xAxisName: {
      type: String,
      default: ""
    },
    // Y轴名称
    yAxisName: {
      type: String,
      default: ""
    }
  },
  data() {
    return {
      // echarts 实例
      chart: null
    };
  },
  // 监听图表数据变化
  watch: {
    chartData: {
      deep: true, // 深度监听对象内部变化
      handler(val) {
        // 数据变化时更新图表
        this.setOptions(val);
      }
    },
    smooth: {
      handler() {
        // 平滑设置变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    areaStyle: {
      handler() {
        // 区域填充设置变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    sort: {
      handler() {
        // 排序设置变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    descending: {
      handler() {
        // 排序方向变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    lineColor: {
      handler() {
        // 颜色变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    backgroundColor: {
      handler() {
        // 背景色变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    showSymbol: {
      handler() {
        // 数据点显示设置变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    symbolSize: {
      handler() {
        // 数据点大小变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    showLabel: {
      handler() {
        // 标签显示设置变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    title: {
      handler() {
        // 标题变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    xAxisName: {
      handler() {
        // X轴名称变化时更新图表
        this.setOptions(this.chartData);
      }
    },
    yAxisName: {
      handler() {
        // Y轴名称变化时更新图表
        this.setOptions(this.chartData);
      }
    }
  },
  // 组件挂载后初始化图表
  mounted() {
    // 等待 DOM 更新完成后再初始化图表
    this.$nextTick(() => {
      this.initChart();
    });
  },
  // 组件销毁前清理图表实例
  beforeDestroy() {
    if (!this.chart) {
      return;
    }
    // 销毁图表实例，释放内存
    this.chart.dispose();
    this.chart = null;
  },
  methods: {
    /**
     * 根据背景色获取文字颜色
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/17 }
     * @param {String} bgColor - 背景色
     * @return {String} - 文字颜色
     */
    getTextColor(bgColor) {
      // 如果背景色为透明或未指定，默认使用白色文字
      if (!bgColor || bgColor === "transparent") {
        return "#ffffff";
      }

      // 将十六进制颜色转换为RGB
      let hex = bgColor.replace("#", "");
      if (hex.length === 3) {
        hex = hex[0] + hex[0] + hex[1] + hex[1] + hex[2] + hex[2];
      }
      const r = parseInt(hex.substring(0, 2), 16);
      const g = parseInt(hex.substring(2, 4), 16);
      const b = parseInt(hex.substring(4, 6), 16);

      // 计算亮度
      const brightness = (r * 299 + g * 587 + b * 114) / 1000;

      // 根据亮度返回合适的文字颜色
      return brightness > 128 ? "#333333" : "#ffffff";
    },
    /**
     * 初始化图表实例
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/17 }
     */
    initChart() {
      // 创建 echarts 实例
      this.chart = echarts.init(this.$el);
      // 设置初始图表配置
      this.setOptions(this.chartData);
    },
    /**
     * 设置图表选项
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/17 }
     * @param {Object} param - 参数对象
     * @param {Array} param.names - 类目名称数组
     * @param {Array} param.values - 数值数组
     */
    setOptions({ names, values } = {}) {
      // 确保图表实例存在
      if (!this.chart) {
        return;
      }

      // 处理数据
      // 确保names和values是数组，避免undefined错误
      let processedNames = Array.isArray(names) ? [...names] : [];
      let processedValues = Array.isArray(values) ? [...values] : [];

      // 如果需要排序
      if (this.sort && names && values) {
        // 创建数据索引数组，用于排序
        const indices = names.map((_, i) => i);

        // 根据数值和排序方式对索引进行排序
        indices.sort((a, b) => {
          if (this.descending) {
            return values[b] - values[a]; // 降序
          } else {
            return values[a] - values[b]; // 升序
          }
        });

        // 根据排序后的索引重新排列数据
        processedNames = indices.map(i => names[i]);
        processedValues = indices.map(i => values[i]);
      }

      // 根据背景色获取合适的文字颜色
      const textColor = this.getTextColor(this.backgroundColor);

      // 设置图表配置项
      this.chart.setOption({
        // 标题组件
        title: {
          show: !!this.title, // 有标题时才显示
          text: this.title,
          left: "center", // 标题居中
          top: 10, // 标题距离顶部10px
          textStyle: {
            color: textColor, // 标题颜色
            fontSize: 16, // 标题字体大小
            fontWeight: "bold" // 标题字体粗细
          }
        },
        // 提示框组件
        tooltip: {
          trigger: "axis", // 触发类型：坐标轴触发
          axisPointer: { // 坐标轴指示器配置
            type: "line" // 指示器类型：直线指示器
          },
          textStyle: {
            color: textColor // 提示框文字颜色
          }
        },
        // 网格配置，控制图表位置
        grid: {
          top: this.title ? "20%" : "10%", // 有标题时增加上边距
          left: "2%", // 左边距
          right: "5%", // 右边距，留出空间给X轴标题（nameLocation: end）
          bottom: "2%", // 下边距
          containLabel: true // 网格区域是否包含坐标轴的刻度标签
        },
        // X 轴配置
        xAxis: [{
          type: "category", // 轴类型：类目轴
          name: this.xAxisName || "年份", // 轴名称，优先使用自定义名称
          nameLocation: "end", // 轴名称显示在轴线末尾（偏右）
          nameTextStyle: {
            color: textColor, // 轴名称颜色
            fontSize: 12 // 轴名称字体大小
          },
          nameGap: 5, // 轴名称与轴线的距离
          data: processedNames,
          boundaryGap: false, // 坐标轴两端留白策略
          axisTick: {
            show: false // 不显示坐标轴刻度
          },
          axisLabel: {
            color: textColor, // 标签颜色
            fontSize: 12, // 标签字体大小
            interval: 0, // 强制显示所有标签
          },
          splitLine: {
            show: false // 不显示分割线
          },
          axisLine: {
            lineStyle: {
              color: textColor
            }
          }
        }],
        // Y 轴配置
        yAxis: [{
          type: "value", // 轴类型：数值轴
          name: this.yAxisName || "数量", // 轴名称，优先使用自定义名称
          nameTextStyle: {
            color: textColor, // 轴名称颜色
            fontSize: 12 // 轴名称字体大小
          },
          nameGap: 15, // 轴名称与轴线的距离
          axisTick: {
            show: false // 不显示坐标轴刻度
          },
          axisLabel: {
            color: textColor, // 标签颜色
            fontSize: 12, // 标签字体大小
          },
          splitLine: {
            show: true, // 显示分割线
            lineStyle: {
              color: this.backgroundColor === "transparent" ? "rgba(255,255,255,0.1)" : "rgba(0,0,0,0.1)" // 根据背景色设置分割线颜色
            }
          },
          axisLine: {
            lineStyle: {
              color: textColor // 坐标轴线条颜色
            }
          }
        }],
        // 系列列表，定义图表类型和数据
        series: [{
          type: "line", // 图表类型：折线图
          smooth: this.smooth, // 是否平滑曲线
          symbol: this.showSymbol ? "circle" : "none", // 数据点图形
          symbolSize: this.symbolSize, // 数据点大小
          showSymbol: this.showSymbol, // 是否显示数据点
          itemStyle: {
            color: (params) => {
              // 如果提供了多个颜色，为每个数据点分配不同颜色
              if (this.lineColor.length > 1) {
                // 循环使用颜色数组中的颜色
                const colorIndex = params.dataIndex % this.lineColor.length;
                return this.lineColor[colorIndex];
              }
              // 否则使用单一颜色
              return this.lineColor[0];
            }
          },
          lineStyle: {
            width: 2, // 线条宽度
            color: this.lineColor.length > 0 ? this.lineColor[0] : "#02A7F0" // 线条颜色
          },
          // 区域填充样式
          areaStyle: this.areaStyle ? {
            color: {
              type: "linear", // 线性渐变
              x: 0, // 渐变起点 x 坐标
              y: 0, // 渐变起点 y 坐标
              x2: 0, // 渐变终点 x 坐标
              y2: 1, // 渐变终点 y 坐标
              colorStops: [{
                offset: 0, // 0% 处的颜色
                color: this.lineColor.length > 0 ? this.hexToRgba(this.lineColor[0], 0.5) : "rgba(2, 167, 240, 0.5)"
              }, {
                offset: 1, // 100% 处的颜色
                color: this.lineColor.length > 0 ? this.hexToRgba(this.lineColor[0], 0.1) : "rgba(2, 167, 240, 0.1)"
              }]
            }
          } : null,
          data: processedValues, // 处理后的系列数据
          label: {
            show: this.showLabel, // 是否显示标签
            position: "top", // 标签位置
            color: textColor, // 标签颜色
            fontSize: 12, // 标签字体大小
            formatter: (params) => { // 格式化标签，确保数字显示完整
              return params.value;
            }
          }
        }]
      });
    },
    /**
     * 将十六进制颜色转换为RGBA
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/17 }
     * @param {String} hex - 十六进制颜色值
     * @param {Number} alpha - 透明度
     * @return {String} - RGBA颜色值
     */
    hexToRgba(hex, alpha) {
      // 如果hex为空，返回默认颜色
      if (!hex) {
        return `rgba(2, 167, 240, ${alpha})`;
      }

      // 将十六进制颜色转换为RGB
      let r = 0, g = 0, b = 0;
      // 处理简写形式，如 #03F
      if (hex.length === 4) {
        r = parseInt("0x" + hex[1] + hex[1]);
        g = parseInt("0x" + hex[2] + hex[2]);
        b = parseInt("0x" + hex[3] + hex[3]);
      } 
      // 处理完整形式，如 #0033FF
      else if (hex.length === 7) {
        r = parseInt("0x" + hex[1] + hex[2]);
        g = parseInt("0x" + hex[3] + hex[4]);
        b = parseInt("0x" + hex[5] + hex[6]);
      }
      // 返回RGBA颜色值
      return `rgba(${r}, ${g}, ${b}, ${alpha})`;
    }
  }
};
</script>
