<template>
  <!-- 雷达图容器 -->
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
      type: Object,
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
      // 初始化echarts实例，使用macarons主题
      this.chart = echarts.init(this.$el, 'macarons')
      // 设置图表选项
      this.setOptions(this.chartData)
    },
    /**
     * 设置图表选项
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/17 }
     * @param {Object} param - 参数对象
     * @param {Array} param.indicator - 雷达图指标数据
     * @param {Array} param.seriesData - 雷达图系列数据
     */
    setOptions({ indicator, seriesData } = {}) {
      // 如果图表实例不存在，则返回
      if (!this.chart) {
        return
      }
      // 设置图表配置项
      this.chart.setOption({
        backgroundColor: 'transparent',
        // 提示框组件
        tooltip: {
          trigger: 'item', // 触发类型，数据项图形触发
          /*   backgroundColor: 'rgba(0,0,0,0.7)',
             borderColor: 'rgba(255,255,255,0.2)',
             textStyle: {
               color: '#333333' // 文字颜色
             }*/
        },
        // 图例组件
        legend: {
          orient: 'vertical', // 图例列表的布局朝向，垂直排列
          left: 10, // 图例组件离容器左侧的距离
          // top: 'center', // 图例组件垂直居中
          textStyle: {
            color: '#fff' // 文字颜色
          }
        },
        // 雷达图坐标系组件
        radar: {
          indicator: indicator, // 雷达图的指示器，用来指定雷达图中的多个变量
          shape: 'polygon', // 雷达图形状，可选 'polygon' 多边形，'circle' 圆形
          radius: '60%', // 雷达图半径
          center: ['55%', '50%'], // 雷达图中心位置
          splitNumber: 5, // 分割段数
          name: {
            nameGap: 30,
            textStyle: {
              color: '#fff' // 文字颜色
            }
          },
          splitArea: {
            show: true,
            areaStyle: {
              color: ['rgba(255,255,255, 0.02)', 'rgba(255,255,255, 0.05)'] // 分割区域颜色
            }
          },
          axisLine: {
            lineStyle: {
              color: 'rgba(255,255,255,0.2)' // 轴线颜色
            }
          },
          axisLabel: {
            margin: 20 // 增大标签与图形的空白区域
          }
        },
        // 系列列表
        series: [
          {
            type: 'radar',
            data: (seriesData || []).map((item, index) => {
              return {
                name: item.name, // 系列名称
                value: item.data, // 系列中的数据内容数组
                symbol: 'circle', // 标记的图形
                symbolSize: 8, // 标记的大小
                lineStyle: {
                  width: 2 // 线条宽度
                },
                // 区域填充样式
                areaStyle: {
                  opacity: 0.3 // 透明度
                },
                // 数据标签
                label: {
                  show: true,
                  formatter: (params) => {
                    return params.value
                  },
                  color: '#fff', // 文字颜色
                  position: 'inside', // 标签位置，设置在数据点内部
                  distance: 0 // 标签与图形的距离
                }
              }
            }),
          }
        ],
        // 颜色列表
        color: ['#02A7F0', '#00FFFF', '#F59A23', '#0000FF', '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc']
      })
    }
  }
}
</script>
