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
    },
    xAxisName: {
      handler() {
        this.setOptions(this.chartData)
      }
    },
    yAxisName: {
      handler() {
        this.setOptions(this.chartData)
      }
    },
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
      // 修改后端数据格式
      const arr = (indicator || []).map((ind, index) => ({
        name: ind.name,
        data: seriesData.map(item => item.data[index])
      }))
      // 如果图表实例不存在，则返回
      if (!this.chart) {
        return
      }
      // 设置图表配置项
      this.chart.setOption({
        backgroundColor: 'transparent',
        // 提示框组件
        tooltip: {
          trigger: 'axis', // 触发类型，坐标轴触发
          /*   backgroundColor: 'rgba(0,0,0,0.7)',
             borderColor: 'rgba(255,255,255,0.2)',
             textStyle: {
               color: '#333333' // 文字颜色
             }*/
        },
        // 图例组件
        legend: {
          // orient: 'vertical', // 图例列表的布局朝向，垂直排列
          left: 'center', // 图例组件离容器左侧的距离
          // top: 'center', // 图例组件垂直居中
          textStyle: {
            color: '#fff' // 文字颜色
          }
        },
        // 直角坐标系内绘图网格
        grid: {
          left: '3%',
          right: '10%',
          bottom: '3%',
          containLabel: true
        },
        // 类目轴
        xAxis: {
          type: 'category',
          name: '技术点',
          nameTextStyle: {
            color: '#fff'
          },
          data: (seriesData || []).map(item => item.name) || [],
          axisLine: {
            lineStyle: {
              color: 'rgba(255,255,255,0.2)'
            }
          },
          axisLabel: {
            color: '#fff'
          }
        },
        // 数值轴
        yAxis: {
          type: 'value',
          name: '数值',
          nameTextStyle: {
            color: '#fff'
          },
          axisLine: {
            lineStyle: {
              color: 'rgba(255,255,255,0.2)'
            }
          },
          axisLabel: {
            color: '#fff'
          },
          splitLine: {
            lineStyle: {
              color: 'rgba(255,255,255,0.1)'
            }
          }
        },
        // 系列列表
        series: (arr || []).map((item, index) => {
          return {
            name: item.name,
            type: 'line',
            data: item.data,
            smooth: false, // 平滑曲线
            symbol: 'circle', // 标记的图形
            symbolSize: 8, // 标记的大小
            lineStyle: {
              width: 2 // 线条宽度
            },
            // 区域填充样式
            areaStyle: {
              opacity: 0.3 // 透明度
            },
            label: {
              show: true,
              position: 'top',
              color: '#fff',
              formatter: (params) => {
                return params.value
              }
            }
          }
        }),
        // 颜色列表
        color: [ '#00FFFF', '#F59A23', '#0000FF', '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc']
      })
    }
  }
}
</script>
