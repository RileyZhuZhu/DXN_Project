<template>
  <!-- 饼图容器 -->
  <div
    :class="className"
    :style="{height:height,width:width}"
  />
</template>

<script>
// 引入echarts库
import echarts from 'echarts'

// 引入echarts主题
require('echarts/theme/macarons')
// 引入echarts自适应大小的混入
import resize from './mixins/resize'

export default {
  // 使用resize混入，实现图表自适应大小
  mixins: [resize],
  // 组件属性定义
  props: {
    className: {
      type: String,
      default: 'chart'
    },
    width: {
      type: String,
      default: '100%'
    },
    height: {
      type: String,
      default: '100%'
    },
    autoResize: {
      type: Boolean,
      default: true
    },
    chartData: {
      type: Array,
      required: true
    }
  },
  // 组件数据
  data() {
    return {
      // echarts实例
      chart: null
    }
  },
  // 监听器
  watch: {
    // 深度监听chartData变化，数据变化时重新设置图表选项
    chartData: {
      deep: true,
      handler(val) {
        this.setOptions(val)
      }
    }
  },
  // 组件挂载后初始化图表
  mounted() {
    // 等待DOM更新完成后初始化图表
    this.$nextTick(() => {
      this.initChart()
    })
  },
  // 组件销毁前清理echarts实例
  beforeDestroy() {
    if (!this.chart) {
      return
    }
    // 销毁echarts实例，释放内存
    this.chart.dispose()
    this.chart = null
  },
  // 组件方法
  methods: {
    /**
     * 初始化图表
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/17 }
     */
    initChart() {
      // 初始化echarts实例
      this.chart = echarts.init(this.$el)
      // 设置图表选项
      this.setOptions(this.chartData)
    },
    /**
     * 设置图表选项
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/17 }
     * @param {Object} param - 参数对象
     * @param {Array} param.seriesData - 饼图数据
     */
    setOptions(seriesData) {
      // 如果图表实例不存在，则返回
      if (!this.chart) {
        return
      }
      // 设置图表配置项
      this.chart.setOption({
        // 提示框组件
        tooltip: {
          trigger: 'item', // 触发类型，数据项图形触发
          formatter: '{b} : {c} ({d}%)', // 提示框内容格式器
          textStyle: {
            color: '#ffffff' // 文字颜色
          }
        },
        // 图例组件
        // legend: {
        //   orient: 'vertical', // 图例列表的布局朝向，垂直排列
        //   left: 'left', // 图例组件离容器左侧的距离
        //   textStyle: {
        //     color: '#ffffff' // 文字颜色
        //   }
        // },
        // 系列列表
        series: [
          {
            // name: '数据统计', // 系列名称，用于tooltip的显示
            type: 'pie', // 系列类型，饼图
            radius: '80%', // 饼图的半径，80%表示占容器高度的80%
            center: ['50%', '50%'], // 饼图的中心（圆心）坐标，数组的第一项是横坐标，第二项是纵坐标
            data: seriesData, // 系列中的数据内容数组
            color: ['#EC808D', '#FFFF00', '#00FFFF', '#F59A23', '#0000FF', '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc'], // 自定义颜色列表
            // 高亮状态的样式
            emphasis: {
              itemStyle: {
                shadowBlur: 10, // 图形阴影的模糊大小
                shadowOffsetX: 0, // 阴影水平方向上的偏移距离
                shadowColor: 'rgba(0, 0, 0, 0.5)' // 阴影颜色
              }
            },
            // 饼图图形上的文本标签
            label: {
              color: '#ffffff', // 文字颜色
              fontSize: 14, // 字体大小
              formatter: '{b}: {d}%' // 标签内容格式器
            },
            // 标签的视觉引导线样式
            labelLine: {
              lineStyle: {
                color: '#ffffff' // 线条颜色
              }
            }
          }
        ]
      })
    }
  }
}
</script>
