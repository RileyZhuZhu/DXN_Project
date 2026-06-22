<template>
  <div class="home-container">
    <div class="home-container-header">
      <span>{{ title }}</span>
      <RightMenu />
    </div>
    <div class="home-container-content">
      <div class="home-container-content-left">
        <div
          class="system-card"
          v-for="item in cardList"
          @click="handleSwitchPage(item.id)"
        >
          <img
            :src="item.bgUrl"
            class="card-bg"
            alt="情报专题数据库背景"
          >
          <div class="card-content">
            <h2 class="card-title">{{ item.title }}</h2>
          </div>
        </div>
      </div>
      <div class="home-container-content-right">
        <database-statistics :title="'情报专题数据库统计'"></database-statistics>
        <div class="scene-techPoint-container">
          <div class="flex-container">
            <div class="info-title">定向能武器典型应用场景</div>
            <div class="scene-container">
              <template v-if="sceneList.length > 0">
                <div
                  class="scene-card"
                  v-for="item in sceneList"
                >
                  <img
                    class="scene-img"
                    :src="item.image"
                    alt="暂无图片"
                  >
                  <div class="scene-content">
                    <div class="scene-title">{{ item.scenarioName }}</div>
                    <div class="scene-tags">
                      <el-tag
                        effect="dark"
                      >
                        {{ item.missionTypeValue }}
                      </el-tag>
                    </div>
                    <div class="scene-desc">{{ item.scenarioDesc }}</div>
                  </div>
                </div>
              </template>
              <template v-else>
                <div class="scene-empty">暂无数据</div>
              </template>
            </div>
          </div>
          <div class="flex-container techPoint-container">
            <div class="flex-techPoint">
              <div class="info-title">技术点统计（TOP5）
                <el-select
                  v-model="techPointType"
                  style="float:right;"
                  size="mini"
                  @change="handleTechPointType"
                >
                  <el-option
                    v-for="item in techPointTypeOptions"
                    :key="item.value"
                    :value="item.value"
                    :label="item.label"
                  ></el-option>
                </el-select>
              </div>
              <bar-chart
                :height="'calc(100% - 40px)'"
                :chart-data="barChartData"
                :bar-color="barColor"
                y-axis-name="数值" 
                x-axis-name="技术点" 
              />
            </div>
            <div class="flex-techPoint">
              <div class="info-title">技术点数量占比</div>
              <pie-chart
                :height="'calc(100% - 40px)'"
                :chart-data="pieChartData"
              />
            </div>

          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import RightMenu from "@/components/RightMenu/index.vue";
import DatabaseStatistics from "@/components/DatabaseStatistics/index.vue";
import BarChart from "@/components/Echarts/BarChart.vue";
import PieChart from "@/components/Echarts/PieChart.vue";
import settings from "@/settings";
import { proportion, selectTopFive } from "@/api/techPoint";
import { queryScenarioAll } from "@/api/adaptAnalysis";
import { mapActions, mapState } from "vuex";

export default {
  name: "index",
  components: {
    RightMenu, DatabaseStatistics, BarChart, PieChart
  },
  data() {
    return {
      barColor: ["#02A7F0", "#00FFFF", "#F59A23", "#0000FF", "#3ba272", "#fc8452", "#9a60b4", "#ea7ccc"],
      // 2025/12/16, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 左侧页面跳转数据
      cardList: [
        { id: 1, bgUrl: require("@/assets/image/card-title1.png"), title: "情报专题数据库" },
        { id: 2, bgUrl: require("@/assets/image/card-title2.png"), title: "技术净评估与战法演训验证推演" },
        { id: 3, bgUrl: require("@/assets/image/card-title3.png"), title: "情报信息集成服务与典型场景设计系统" },
        { id: 4, bgUrl: require("@/assets/image/card-title4.png"), title: "战法训法分析评估软件系统" },
        { id: 5, bgUrl: require("@/assets/image/card-title5.png"), title: "战法训法辅助建议系统" },
      ],
      // 2025/12/16, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 应用场景数据
      sceneList: [],
      // 2025/12/18, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 选择技术点类型
      techPointType: "innovation",
      // 2025/12/18, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 技术点类型下拉框数据
      techPointTypeOptions: [
        { value: "innovation", label: "技术创新性水平" },
        { value: "maturity", label: "技术成熟度" },
        { value: "enhance", label: "技术增加值" },
      ],
      barChartData: {},
      pieChartData: [],
    };
  },
  computed: {
      ...mapState("dict", ["selectedScenarioInfo"]),
    title() {
      return settings.title;
    },
  },
  mounted() {
    this.getBarChartData("innovation");
    this.getPieChartData();
    this.getSceneList();
  },
  methods: {
    ...mapActions("dict", ["setStateData"]),
    /**
     * @description：{ 点击左侧图片列表跳转页面 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/16 }
     * @param：{ id } 唯一标识
     * @return：{ Null }
     */
    handleSwitchPage(id) {
      switch (id) {
        case 1:
          window.localStorage.setItem("routeType", "databaseManagement");
          this.$router.push("/overview/index");
          break;
        case 2:
          window.localStorage.setItem("routeType", "techAssessment");
          this.$router.push("/techPointAnalysis/index");
          break;
        case 3:        
          //原跳转墨子编辑页面
          // this.navigateToMozi("/api/scenarioedit");
          //2026.5.29 新增场景 新加 参数 describe 场景描述  zhanfaId  zhanfaValue 战法参数
          //this.selectedScenarioInfo 判断是个空对象则不触发新增场景
          if (!this.selectedScenarioInfo || !this.selectedScenarioInfo.scenarioName) {
            this.$message.warning("请先选择场景");
            return;
          }

          let selectedScenarioInfo = this.selectedScenarioInfo;
          // 处理tactic字段，将逗号分隔的字符串转换为数组 并id转数字类型
          selectedScenarioInfo.tactic = selectedScenarioInfo.tactic.split(',')
          selectedScenarioInfo.tacticValue = selectedScenarioInfo.tacticValue.split(',')

          //把数据tactic index和一个tacticValue index对应起来
          let arr = []
          selectedScenarioInfo.tactic.forEach((item, index) => {
            arr.push(`${item},${selectedScenarioInfo.tacticValue[index]}`)
          })

          fetch(window.MOZI_URL + `/api/scenarioCreate?name=${encodeURIComponent(this.selectedScenarioInfo.scenarioName)}&describe=${encodeURIComponent(this.selectedScenarioInfo.scenarioDesc)}&zhanfa=${encodeURIComponent(arr.join(';'))}`) 
            .then(response => response.text())
            .then(data => {
              this.setStateData({ selectedScenarioInfo: {} });
            })
            .catch(error => {
              this.setStateData({ selectedScenarioInfo: {} });
              this.$message.error(error.msg);
          });
          break;
        case 4:
          this.navigateToMozi("/api/situationdisplay");
          break;
        case 5:
          this.navigateToMozi("/api/statisticalanalysis");
          break;
        default:
          window.localStorage.setItem("routeType", "databaseManagement");
      }
    },

    /**
     * 跳转到Mozi
     * @author ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date 2026/3/13
     * @param null
     * @return null
     */
    navigateToMozi(path) {
      fetch(window.MOZI_URL + path)
        .then(response => response.text())
        .then(data => {
        })
        .catch(error => {
          this.$message.error(error.msg);
        });
    },

    /**
     * @description { 统计所有技术点(Top5-柱形图) }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/7 }
     * @param { String } type-下拉框的值
     * @return { Null }
     */
    async getBarChartData(type) {
      const response = await selectTopFive({ type });
      if (response.code !== 200) return this.$message.error(response.message);
      this.barChartData = response.obj;
    },

    /**
     * @description { 统计所有技术点(占比-饼图) }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/7 }
     * @param { Null }
     * @return { Null }
     */
    async getPieChartData() {
      const response = await proportion();
      if (response.code !== 200) return this.$message.error(response.message);
      this.pieChartData = response.obj;
    },


    /**
     * @description：{ 技术点统计下拉change事件 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/18 }
     * @param：{ Number } - 下拉框的值
     */
    handleTechPointType(value) {
      this.getBarChartData(value);
    },

    /**
     * @description { 获取典型场景数据 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/14 }
     * @param { Null }
     * @return { Null }
     */
    async getSceneList() {
      const response = await queryScenarioAll({});
      if (response.code !== 200) return this.$message.error(response.message);
      this.sceneList = response.obj.list.filter(s => s.isTypical === 1);
    },
  }
};

</script>

<style
  scoped
  lang="scss"
>
::-webkit-scrollbar {
  display: none;
}

/*::-webkit-scrollbar-thumb{
  background-color: #012931;
}*/
.home-container {
  width: 100%;
  height: 100%;
  background-color: #012931;
  color: #fff;

  .home-container-header {
    background-color: #003841;
    width: 100%;
    height: 50px;
    font-size: 28px;
    font-weight: bold;
    text-align: center;
    line-height: 50px;
  }

  .home-container-content {
    width: 100%;
    height: calc(100% - 50px);
    padding: 20px;

    .home-container-content-left {
      width: 320px;
      height: 100%;
      float: left;
      display: flex;
      flex-direction: column;
      gap: 20px;

      .system-card {
        position: relative;
        height: 220px;
        border-radius: 8px;
        overflow: hidden;
        cursor: pointer;

        .card-bg {
          width: 100%;
          height: 100%;
          object-fit: cover;
          filter: brightness(0.5);
        }

        .card-content {
          position: absolute;
          top: 0;
          left: 0;
          width: 100%;
          height: 100%;
          display: flex;
          flex-direction: column;
          justify-content: center;
          align-items: center;
          padding: 60px;
          text-align: center;
          line-height: 35px;
        }

        .card-title {
          font-size: 20px;
          margin-bottom: 8px;
          color: #ffffff;
        }
      }
    }

    .home-container-content-right {
      width: calc(100% - 340px);
      height: 100%;
      float: right;

      .scene-techPoint-container {
        margin-top: 15px;
        display: flex;
        gap: 20px; /* 卡片间距 */
        width: 100%;
        height: calc(100% - 160px);
        box-sizing: border-box;
        justify-content: space-between;

        .flex-container {
          flex: 1; /* 卡片均分宽度 */
          height: 100%;
        }

        /* 卡片容器 */
        .scene-container {
          width: 100%;
          height: calc(100% - 40px);
          overflow-y: auto;

          .scene-empty {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100%;
            font-size: 14px
          }

          //padding: 10px;
          /* 单个场景卡片 */
          .scene-card {
            width: 100%;
            //border-radius: 8px;
            margin-bottom: 15px;
            height: 180px;
            background-color: #013A48; /* 卡片背景色（比页面背景浅） */
            padding: 10px;

            &:last-child {
              margin-bottom: 0;
            }

            .scene-img {
              width: 240px; /* 图片宽度，可调整 */
              height: 100%;
              object-fit: cover;
            }

            .scene-content {
              float: right;
              width: calc(100% - 250px);

              .scene-title {
                font-size: 18px;
                font-weight: bold;
              }

              .scene-tags {
                margin: 10px 0;

                ::v-deep .el-tag {
                  border-radius: 15px;
                }

                ::v-deep .el-tag:first-child:nth-last-child(2) {
                  margin-right: 20px; /* 仅两个场景卡片时，第一个加右侧间距 */
                }

                ::v-deep .el-tag:first-child:not(:nth-last-child(2)) {
                  margin-right: 0;
                }
              }

              .scene-desc {
                font-size: 16px;
                line-height: 1.5; /* 行高，控制每行高度 */
                color: #E0E0E0;
                /* 多行省略关键样式 */
                display: -webkit-box;
                -webkit-box-orient: vertical;
                -webkit-line-clamp: 4; /* 限制5行 */
                line-clamp: 4; /* 标准属性，兼容现代浏览器 */
                overflow: hidden; /* 隐藏超出内容 */
                text-overflow: ellipsis; /* 兜底显示省略号 */
              }
            }
          }
        }

        /*技术点统计*/
        .techPoint-container {
          width: 100%;
          height: 100%;
          display: flex;
          flex-direction: column;
          gap: 10px;

          .flex-techPoint {
            flex: 1; /* 卡片均分宽度 */
            width: 100%;
            height: 50%;
          }
        }
      }
    }
  }
}
</style>
