<template>
  <div
    :class="className"
    :style="{height:height,width:width}"
  />
</template>

<script>
import * as echarts from "echarts";

require('echarts/theme/macarons') // echarts theme
import resize from './mixins/resize'

export default {
  name: "EquipmentChart",
  mixins: [resize],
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
  data() {
    return {
      chart: null,
    };
  },
  watch: {
    // 深度监听chartData变化，数据变化时重新设置图表选项
    chartData: {
      deep: true,
      handler(val) {
        this.updateChart(val);
      }
    },
  },
  methods: {
    /**
     * @description：{ 初始化图表 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/17 }
     * @param：{  }
     * @return：{  }
     */
    initChart() {
      // 2025/12/18, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 重置图表，解决视图不更新问题
      if (this.chart) {
        this.chart.dispose();
        this.chart = null;
      }
      // 初始化图表
      this.chart = echarts.init(this.$el);

      // 设置初始配置项
      const option = {
        /* title: {
           text: '装备数量统计',
           textStyle: {
             color: '#fff'
           }
         },*/
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        legend: {
          data: [],
          textStyle: {
            color: '#fff'
          },
          top: 30
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          top: 80,
          containLabel: true
        },
        xAxis: {
          type: 'category',
          name: '国家',
          nameTextStyle: {
            color: '#fff'
          },
          data: [],
          axisLabel: {
            color: '#fff'
          },
          axisLine: {
            lineStyle: {
              color: '#ffffff'
            }
          }
        },
        yAxis: {
          type: 'value',
          name: '装备数量',
          nameTextStyle: {
            color: '#fff'
          },
          axisLabel: {
            color: '#fff'
          },
          axisLine: {
            lineStyle: {
              color: '#ffffff'
            }
          },
          splitLine: {
            show: false
          },
        },
        series: []
      };

      // 使用配置项显示图表
      this.chart.setOption(option);
    },

    /**
     * @description：{ 更新图表数据 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/17 }
     * @param：{  }
     * @return：{  }
     */
    updateChart({ countries, equipmentTypes }) {
      this.initChart()

  /*    // 获取国家名称
      const countryNames = countries?.map(country =>
        typeof country === 'object' ? country.text : country
      );

      // 如果没有选择国家或装备，则显示空图表
      if (!countryNames.length || !equipmentTypes.length) {
        this.chart.setOption({
          xAxis: {
            data: []
          },
          legend: {
            data: []
          },
          series: []
        });
        return;
      }*/

      // 为每个装备类型生成一个系列
      const series = (equipmentTypes || []).map((item, index) => {
        // 这里简化处理，实际应用中应该根据type从后端获取对应名称
       /* const typeNames = ['战斗机', '坦克', '战舰', '导弹', '雷达', '无人机', '装甲车'];
        const typeName = typeof type === 'object' ? type.name : (typeNames[index % typeNames.length] || '装备');

        // 生成模拟数据（实际应用中应该从后端获取）
        const data = countryNames.map(() => Math.floor(Math.random() * 100) + 20);*/

        // 不同的装备类型使用不同的颜色
        const colors = ['#d9001b', '#f59a23', '#95f204', '#00ffff', '#02a7f0', '#3BA272', '#FC8452', '#9A60B4', '#ea7ccc', '#91cc75'];

        return {
          name: item.name,
          type: 'bar',
          data: item.values,
          itemStyle: {
            color: colors[index % colors.length]
          }
        };
      });

      // 获取所有装备类型名称用于图例
      const legendData = series.map(item => item.name);

      // 更新图表配置
      const option = {
        legend: {
          data: legendData
        },
        xAxis: {
          data: countries
        },
        series: series
      };

      this.chart.setOption(option);
    }
  },
  mounted() {
    this.initChart();
  },
  beforeDestroy() {
    // 销毁图表实例
    if (this.chart) {
      this.chart.dispose();
      this.chart = null;
    }
  }
};
</script>

<style
  scoped
  lang="scss"
>
.equipment-chart-container {
  width: 100%;
  height: 100%;
}
</style>
