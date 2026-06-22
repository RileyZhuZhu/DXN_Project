<!--
  柱状图组件
  使用 Echarts 库实现的响应式柱状图，支持横向/纵向显示和数据排序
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
    // 是否横向显示，默认为false（纵向）
    horizontal: {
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
    // 柱状图颜色，支持渐变色数组
    barColor: {
      type: Array,
      default: () => ["#02A7F0"]
    },
    // 背景色，用于自动调整文字颜色
    backgroundColor: {
      type: String,
      default: "transparent"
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
    horizontal: {
      handler() {
        // 方向变化时更新图表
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
    barColor: {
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
            type: "shadow" // 指示器类型：阴影指示器
          },
          textStyle: {
            color: textColor // 提示框文字颜色
          }
        },
        // 网格配置，控制图表位置
        grid: {
          top: this.title ? "25%" : "10%", // 有标题时增加上边距，避免标题与数字重合
          left: "3%", // 左边距
          right: this.horizontal ? "15%" : "10%", // 横向时增加右边距以显示标签；纵向时留出空间给X轴标题
          bottom: "10%", // 下边距
          containLabel: true // 网格区域是否包含坐标轴的刻度标签
        },
        // X 轴配置
        xAxis: [{
          type: this.horizontal ? "value" : "category", // 根据方向设置轴类型
          name: this.xAxisName || (this.horizontal ? "数量" : "年份"), // 轴名称，优先使用自定义名称
          nameLocation: "end", // 轴名称显示在轴线末尾（偏右）
          nameTextStyle: {
            color: textColor, // 轴名称颜色
            fontSize: 12 ,// 轴名称字体大小
          },
          nameGap: 10, // 轴名称与轴线的距离
          data: this.horizontal ? null : processedNames, // 横向时不需要数据
          axisTick: {
            show: false // 不显示坐标轴刻度
          },
          axisLabel: {
            color: textColor, // 标签颜色
            fontSize: this.horizontal ? 14 : 12, // 根据方向调整字体大小
            interval: 0, // 强制显示所有标签
          },
          splitLine: {
            show: false // 纵向图不显示分割线
          },
          axisLine: {
            lineStyle: {
              color: textColor
            }
          }
        }],
        // Y 轴配置
        yAxis: [{
          type: this.horizontal ? "category" : "value", // 根据方向设置轴类型
          name: this.yAxisName || (this.horizontal ? "年份" : "数量"), // 轴名称，优先使用自定义名称
          nameLocation: "end", // 轴名称显示在轴线末尾（偏右）
          nameTextStyle: {
            color: textColor, // 轴名称颜色
            fontSize: 12, // 轴名称字体大小
          },
          nameGap: 10, // 轴名称与轴线的距离
          data: this.horizontal ? processedNames : null, // 横向时需要数据
          axisTick: {
            show: false // 不显示坐标轴刻度
          },
          axisLabel: {
            color: textColor, // 标签颜色
            fontSize: this.horizontal ? 12 : 14, // 根据方向调整字体大小
          },
          splitLine: {
            show: false
          },
          axisLine: {
            lineStyle: {
              color: textColor // 坐标轴线条颜色
            }
          }
        }],
        // 系列列表，定义图表类型和数据
        series: [{
          type: "bar", // 图表类型：柱状图
          barWidth: "30%", // 柱子宽度
          itemStyle: {
            color: (params) => {
              // 如果提供了多个颜色，为每个柱子分配不同颜色
              if (this.barColor.length > 1) {
                // 循环使用颜色数组中的颜色
                const colorIndex = params.dataIndex % this.barColor.length;
                return this.barColor[colorIndex];
              }
              // 否则使用单一颜色
              return this.barColor[0];
            }
          },
          data: processedValues, // 处理后的系列数据
          label: {
            show: true, // 显示标签
            position: this.horizontal ? "right" : "top", // 根据方向设置标签位置
            color: textColor, // 标签颜色
            fontSize: 12, // 标签字体大小
            formatter: (params) => { // 格式化标签，确保数字显示完整
              return params.value;
            },
            // 横向时设置边距，防止标签被截断
            margin: this.horizontal ? 20 : 8
          }
        }]
      });
    }
  }
};
</script>
