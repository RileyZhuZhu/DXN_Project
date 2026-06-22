<template>
  <div class="app-container">
    <div class="column column-first">
      <div class="scene-select">
        <div class="info-title">技术分析计算</div>
        <div class="select-container">
          <el-select v-model="weaponId">
            <el-option
              v-for="item in techPointOptions"
              :key="item.id"
              :value="item.id"
              :label="item.name"
              placeholder="请选择场景"
            ></el-option>
          </el-select>
        </div>
      </div>
      <div class="button-container">
        <el-button type="primary" @click="startAnalysis">开始分析</el-button>
      </div>
    </div>
    <div class="column column-second">
      <el-tabs type="border-card" v-model="activeName">
        <el-tab-pane label="技术创新水平" name="first">
          <template v-if="activeName === 'first'">
            <div class="title-container">
              <div class="title-value">创新值：{{ barChartData.result || 0 }}（{{ percentValue(barChartData.result) }}%）</div>
              <div class="title-content">
                <span>结果：{{ barChartData.describe }}</span>
                <div class="switch-container">
                  <svg-icon
                    icon-class="barChart"
                    @click="innovationLevelChart = 1"
                    :class="{ 'active': innovationLevelChart === 1 }"
                  ></svg-icon>
                  <svg-icon
                    icon-class="lineChart"
                    @click="innovationLevelChart = 2"
                    :class="{ 'active': innovationLevelChart === 2 }"
                  ></svg-icon>
                  <!-- <svg-icon
                    icon-class="barChart"
                    @click="innovationLevelChart = 3"
                    :class="{ 'active': innovationLevelChart === 3 }"
                  ></svg-icon> -->
                </div>
              </div>
            </div>
            <bar-chart
              v-if="innovationLevelChart === 1"
              ref="barChart1"
              :title="'每年创新性文献数量柱状图'"
              :chart-data="barChartData"
              :height="'calc(100% - 80px)'"
              x-axis-name="年份"
              y-axis-name="数量"
            ></bar-chart>
            <line-chart
              v-if="innovationLevelChart === 2"
              ref="lineChart"
              :title="'每年创新性文献数量曲线图'"
              :chart-data="barChartData"
              :height="'calc(100% - 80px)'"
              x-axis-name="年份"
              y-axis-name="数量"
            ></line-chart>
            <bar-chart
              v-if="innovationLevelChart === 3"
              ref="barChart2"
              :title="'各领域创新性文献数量柱状图'"
              :chart-data="barChartData"
              :height="'calc(100% - 80px)'"
              x-axis-name="年份"
              y-axis-name="数量"
            ></bar-chart>
          </template>
        </el-tab-pane>
        <el-tab-pane label="技术成熟度" name="second">
          <template v-if="activeName === 'second'">
            <div class="title-container">
              <div class="title-value">成熟度：{{ barChartData.result || 0 }}（{{ percentValue(barChartData.result) }}%）</div>
              <div class="title-content">结果：{{ barChartData.describe }}</div>
            </div>
            <bar-chart
              ref="barChart1"
              :title="'每年成熟度统计柱状图'"
              :chart-data="barChartData"
              :height="'calc(100% - 80px)'"
              x-axis-name="年份"
              y-axis-name="技术成熟度数值"
            ></bar-chart>
          </template>
        </el-tab-pane>
        <el-tab-pane label="技术增加值" name="third">
          <template v-if="activeName === 'third'">
            <div class="title-container">
              <div class="title-value">增加值：{{ barChartData.result || 0 }}（{{ percentValue(barChartData.result) || 0 }}%）</div>
              <div class="title-content">
                <span>结果：{{ barChartData.describe }}</span>
                <div class="switch-container">
                  <svg-icon
                    icon-class="barChart"
                    @click="addValueChart = 1"
                    :class="{ 'active': addValueChart === 1 }"
                  ></svg-icon>
                  <svg-icon
                    icon-class="lineChart"
                    @click="addValueChart = 2"
                    :class="{ 'active': addValueChart === 2 }"
                  ></svg-icon>
                  <!-- <svg-icon
                    icon-class="barChart"
                    @click="addValueChart = 3"
                    :class="{ 'active': addValueChart === 3 }"
                  ></svg-icon> -->
                </div>
              </div>
            </div>
            <bar-chart
              v-if="addValueChart === 1"
              :title="'每年具有增加值文献数量柱状图'"
              :chart-data="barChartData"
              :height="'calc(100% - 80px)'"
              x-axis-name="年份"
              y-axis-name="数量"
            ></bar-chart>
            <line-chart
              v-if="addValueChart === 2"
              :title="'每年含增加值文献所占技术点相关文献百分比曲线图'"
              :chart-data="barChartData"
              :height="'calc(100% - 80px)'"
              x-axis-name="年份"
              y-axis-name="数量"
            ></line-chart>
            <bar-chart
              v-if="addValueChart === 3"
              :title="'各领域具有增加值文献数柱状图'"
              :chart-data="barChartData"
              :height="'calc(100% - 80px)'"
              x-axis-name="年份"
              y-axis-name="数量"
            ></bar-chart>
          </template>
        </el-tab-pane>
        <el-tab-pane label="综合分析" name="fourth">
          <template v-if="activeName === 'fourth'">
            <div class="title-container">
              <div class="title-value">分析理论</div>
              <div class="title-content">
                净评估值：<span class="title-content-value">{{ barChartData.data.source }}（{{ percentValue(barChartData.data.source) }}%）</span>
                技术创新水平：<span class="title-content-value">{{ barChartData.data.innovation }}（{{ percentValue(barChartData.data.innovation) }}%）</span>
                技术成熟度：<span class="title-content-value">{{ barChartData.data.maturity }}（{{ percentValue(barChartData.data.maturity) }}%）</span>
                技术增加值：<span class="title-content-value">{{ barChartData.data.enhance }}（{{ percentValue(barChartData.data.enhance) }}%）</span>
              </div>
            </div>
            <bar-chart
              :title="'综合分析柱状图'"
              :chart-data="barChartData"
              :height="'calc(100% - 80px)'"
              :bar-color="barColor"
              x-axis-name=" "
              y-axis-name="综合分值"
            ></bar-chart>
          </template>
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script>
import BarChart from "@/components/Echarts/BarChart.vue";
import LineChart from "@/components/Echarts/LineChart.vue";
import { getTechPointList, singleAnalysis } from "@/api/techPoint";

// 根据activeName的值确定type参数
const typeMap = {
  "first": 1,
  "second": 2,
  "third": 3,
  "fourth": 0
};
export default {
  name: "index",
  components: { LineChart, BarChart },
  data() {
    return {
      weaponId: null,
      techPointOptions: [],
      activeName: "first",
      innovationLevelChart: 1,
      addValueChart: 1,
      barChartData: {
        data: {
          source: 0,
          innovation: 0,
          maturity: 0,
          enhance: 0
        }
      },
      barColor: ["#02A7F0", "#F59A23", "#95F204"],
    };
  },
  mounted() {
    this.getTechPointOptions();
  },
  watch: {
    activeName(newVal) {
      if (this.weaponId) {
        const type = typeMap[newVal];
        this.getDetails(type);
      }
    }
  },
  computed: {
    // 计算百分比
    percentValue() {
      // return (data) => data * 100 || 0;
      //保留两位小数
       return (data) => ((data || 0) * 100).toFixed(0);
    }
  },
  methods: {
    /** 
     * @description { 获取所有技术点 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/28 }
     * @param { Null }
     * @return { Null }
     */
    async getTechPointOptions() {
      const response = await getTechPointList();
      if (response.code !== 200) {
        this.$message.error(response.message);
        return;
      }
      this.techPointOptions = response.obj;
    },

    /**
     * @description { 开始分析确认 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/28 }
     * @param { Null }
     * @return { Null }
     */
    async startAnalysis() {
      if (!this.weaponId) {
        this.$message.error("请先选择技术点");
        return;
      }
      this.getDetails(typeMap[this.activeName]);
    },

    /**
     * @description { 调用接口 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/28 }
     * @param { Number } type-tab页的值，
     * @return { Null }
     */
    async getDetails(type) {
      const technologicalName = this.techPointOptions.find(item => item.id === this.weaponId).name;
      const data = {
        technologicalId: this.weaponId,
        technologicalName: technologicalName,
        type: type
      };
      const response = await singleAnalysis(data);
      if (response.code !== 200) {
        this.$message.error(response.message);
        return;
      }
      // 2026/1/29, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 判断是否是综合分析
      const isComprehensive = type === 0;
      const { obj } = response;

      this.barChartData = {
        names: isComprehensive ? obj.nameList : obj.timeList,
        values: isComprehensive ? obj.dataList : obj.valueList,
        ...(isComprehensive ? { data: obj.data } : { describe: obj.describe, result: obj.result })
      };
    },

  },
};
</script>

<style scoped lang="scss">
.app-container {
  display: flex;
  width: 100%;
  height: 100%;
  gap: 10px;

  .column {
    height: 100%;
    background-color: #013A48;
    box-sizing: border-box;
  }

  .column-first {
    width: 300px;
    //margin-right: 20px;
    display: flex;
    flex-direction: column;

    .button-container {
      display: flex;
      justify-content: center;
      padding: 15px 0;
      margin-top: auto;
      border-top: 1px solid #066988;
    }

    .scene-select {
      width: 100%;

      .select-container {
        width: 100%;
        padding: 0 10px;
        margin: 20px 0;

        .el-select {
          width: 100%;
        }
      }
    }
  }

  .column-second {
    flex: 1;

    ::v-deep.el-tabs {
      background-color: #013A48;
      border: none;
      box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
      height: 100%;

      .el-tabs__header {
        background-color: #004757;
        border-bottom: none;

        .el-tabs__item {
          border: none;
          color: #fff;
        }

        .el-tabs__item.is-active {
          background-color: #6CA9B2;
          color: #fff;
        }
      }

      .el-tabs__content {
        //padding: 15px;
        height: calc(100% - 40px);

        .el-tab-pane {
          height: 100%;

          .title-container {
            width: 100%;
            border-bottom: 1px solid #066988;
            font-size: 14px;
            margin-bottom: 10px;

            .title-value {
              height: 30px;
              line-height: 30px;
              font-weight: bold;
            }

            .title-content {
              height: 40px;
              line-height: 40px;

              .switch-container {
                // width: 100px;
                width: 58px;
                height: 100%;
                float: right;
                display: flex;
                //gap: 10px;
                align-items: center;
                justify-content: space-between;

                .svg-icon {
                  font-size: 20px;
                  cursor: pointer;

                  &:hover {
                    color: #fff;
                    transform: scale(1.1);
                  }

                  &.active {
                    color: #409EFF;
                    font-weight: bold;
                    transform: scale(1.2);
                  }
                }

              }

              .title-content-value {
                font-weight: bold;
                margin-right: 20px;
              }
            }
          }
        }

      }
    }
  }
}

.mt20 {
  margin-top: 20px;
}

.mb20 {
  margin-bottom: 20px;
}
</style>
