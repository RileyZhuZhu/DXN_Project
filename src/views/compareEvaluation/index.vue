<template>
  <div class="app-container">
    <div class="column column-first">
      <div class="scene-select">
        <div class="info-title">场景选择</div>
        <div class="select-container mb20 mt20">
          <el-select v-model="sceneId" @change="handleChangeScene" placeholder="请选择场景">
            <el-option
              v-for="item in sceneOptions"
              :key="item.id"
              :value="item.id"
              :label="item.scenarioName"
            ></el-option>
          </el-select>
        </div>

      </div>
      <div class="scene-select mt20">
        <div class="info-title">定向能武器技术对比评估</div>
        <div class="select-container mt20 mb20">
          <tree-select
            v-model="techPointValue1"
            :data="techPointOptions"
            :props="techPointProps"
            placeholder="请选择技术点"
            :node-key="'key'"
          />
          <tree-select
            v-model="techPointValue2"
            :data="techPointOptions"
            :props="techPointProps"
            placeholder="请选择技术点"
            :node-key="'key'"
          />
          <tree-select
            v-model="techPointValue3"
            :data="techPointOptions"
            :props="techPointProps"
            placeholder="请选择技术点"
            :node-key="'key'"
          />
        </div>
      </div>
      <div class="button-container">
        <el-button
          type="primary"
          @click="handleAnalyze"
        >开始分析
        </el-button>
      </div>

    </div>
    <div class="column column-second">
      <div class="info-title">评估指标</div>
      <div class="weapon-metric-container">
        <div v-for="(target, index) in targetTreeDataMap" :key="index" class="weapon-metric">
          <div class="metric-title">{{ getTechPointLabel(target.analysisId) }}</div>
          <div class="metric-content">
            <el-tree
              class="public-tree"
              :data="target.scores"
              :props="targetProps"
              node-key="id"
              :default-expand-all="true"
              :expand-on-click-node="false"
            >
            <span
              class="custom-tree-node"
              slot-scope="{ node, data }"
            >
              <span>{{ node.label }}</span>
              <span
                v-if="node.level === 1"
                class="value-display"
              >
                <span class="value-item">分值</span>
                <span class="value-item">权重</span>
              </span>
              <span
                v-else
                class="score-weight-container"
              >
                <el-input-number
                  v-model="data.score"
                  :min="0"
                  :max="10"
                  :precision="2"
                  size="mini"
                  :controls="false"
                ></el-input-number>
                <div class="weight-input-container">
                  <el-input-number
                    v-model="data.weight"
                    :min="0"
                    :max="100"
                    :step="5"
                    size="mini"
                    :controls="false"
                  ></el-input-number>
                  <!--                  <span class="percent-sign">%</span>-->
                </div>
              </span>
            </span>
            </el-tree>
          </div>
        </div>
      </div>
      <div class="button-container">
        <el-button
          type="primary"
          @click="handleCompareEvaluation"
        >执行对比评估
        </el-button>
      </div>
    </div>
    <div class="column column-third">
      <div class="third-top">
        <div class="third-left">
          <div class="info-title">多维对比折线图
            <el-select
              v-model="currentRadarIndicator"
              style="float:right;"
              size="mini"
            >
              <el-option
                v-for="item in indicatorOptions"
                :key="item.id"
                :value="item.key"
                :label="item.key"
              ></el-option>
            </el-select>
          </div>
          <multiple-line-chart
            :height="'calc(100% - 40px)'"
            :chart-data="radarChartData"
          />
        </div>
        <div class="third-right">
          <div class="info-title">综合评分排名
            <el-select
              v-model="currentBarIndicator"
              style="float:right;"
              size="mini"
            >
              <el-option
                v-for="item in indicatorOptions"
                :key="item.id"
                :value="item.key"
                :label="item.key"
              ></el-option>
            </el-select>
          </div>
          <bar-chart
            :height="'calc(100% - 40px)'"
            :chart-data="barChartData"
            :horizontal="true"
            :sort="true"
            :bar-color="barColor"
            x-axis-name="数值"
            y-axis-name="技术点"
          />
        </div>
      </div>
      <div class="third-bottom">
        <div class="info-title">评估详情结果表</div>
        <Table
          ref="Table"
          :table-data="tableData"
          :columns="columns"
          :row-key="row => row.id"
          :height="tableHeight"
          :isNeedPagination="false"
          :default-expand-all="true"
        ></Table>
      </div>
    </div>
  </div>
</template>

<script>
import MultipleLineChart from "@/components/Echarts/MultipleLineChart.vue";
import BarChart from "@/components/Echarts/BarChart.vue";
import Table from "@/components/Table/index.vue";
import { queryScenarioAll } from "@/api/adaptAnalysis";
import { getAnalysisList, getAnalysisTarget, getTechPointOptions } from "@/api/techPoint";
import TreeSelect from "@/components/TreeSelect/index.vue";

export default {
  name: "index",
  components: { TreeSelect, BarChart, MultipleLineChart, Table },
  data() {
    return {
      barColor: ["#00FFFF", "#F59A23", "#0000FF", "#3ba272", "#fc8452", "#9a60b4", "#ea7ccc"],
      tableHeight: 0,
      // 评估详情结果表数据
      tableData: [],
      // 评估详情结果表column
      columns: [],
      // 选择的场景
      sceneId: "",
      // 场景下拉数据
      sceneOptions: [],
      // 2026/1/7, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 选择的技术点
      techPointValue1: "",
      techPointValue2: "",
      techPointValue3: "",
      techPointOptions: [],
      techPointProps: { children: "children", label: "value", disabled: "disabled" },
      // 树形组件的默认属性配置
      targetProps: {
        children: "children",
        label: "label"
      },

      // 一级指标下拉框数据
      indicatorOptions: [],
      // 当前一级指标数据
      currentRadarIndicator: "",
      // 初始化为空对象，点击"开始分析"按钮后再赋值
      targetTreeDataMap: [],
      // 多维对比雷达图总数据
      radarTotalData: {},

      // 当前一级指标
      currentBarIndicator: "",
      // 综合评分排名横向柱状图
      // barChartData: {},
      // 综合评分排名总数据
      barChartTotalData: {}
    };
  },
  computed: {
    // 计算属性：获取已选择的技术点
    selectedWeapons() {
      return [this.techPointValue1, this.techPointValue2, this.techPointValue3].filter(t => t !== undefined && t !== null && t !== "");
    },
    barChartData() {
      if (this.barChartTotalData && this.barChartTotalData.length > 0) {
        const data = this.barChartTotalData.find(item => item.key === this.currentBarIndicator).data;
        // 将 name 和 value 转换为 names 和 values
        return {
          names: data.name,
          values: data.value
        };
      } else {
        return {};
      }
    },
    radarChartData() {
      if (this.radarTotalData && this.radarTotalData.length > 0) {
        return this.radarTotalData.find(item => item.key === this.currentRadarIndicator).data;
      } else {
        return {};
      }
    },
  },
  mounted() {
    this.getSceneList();
    this.calculateTableHeight();
    // 监听窗口大小变化，重新计算表格高度
    window.addEventListener("resize", this.calculateTableHeight);
  },
  beforeDestroy() {
    // 组件销毁前移除事件监听
    window.removeEventListener("resize", this.calculateTableHeight);
  },
  methods: {
    /**
     * @description { 计算表格高度 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/8 }
     * @param { Null }
     * @return { Null }
     */
    calculateTableHeight() {
      this.$nextTick(() => {
        this.tableHeight = (document.body.clientHeight || document.documentElement.clientHeight) - 480;
      });
    },

    /**
     * @description { 获取场景数据 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/16 }
     * @param { Null }
     * @return { Null }
     */
    async getSceneList() {
      const response = await queryScenarioAll({});
      if (response.code !== 200) return this.$message.error(response.message);
      this.sceneOptions = response.obj.list;
    },

    /**
     * @description { 切换场景 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/16 }
     * @param { Null }
     * @return { Null }
     */
    async handleChangeScene(value) {
      this.sceneId = value;
      this.techPointValue1 = "";
      this.techPointValue2 = "";
      this.techPointValue3 = "";
      this.getTechPointOptions();
    },

    /**
     * @description { 获取典型场景数据 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/16 }
     * @param { Null }
     * @return { Null }
     */
    async getTechPointOptions() {
      const data = { scenarioId: this.sceneId };
      const response = await getTechPointOptions(data);
      if (response.code !== 200) return this.$message.error(response.message);
      response.obj.forEach(techPoint => {
        if (!techPoint.children || techPoint.children === 0) {
          techPoint.disabled = true;
        }
      });
      this.techPointOptions = response.obj;
    },

    /**
     * @description { 处理分析按钮点击事件 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/8 }
     * @param { Null }
     * @return { Null }
     */
    handleAnalyze() {
      // 检查是否选择了至少两个技术点
      if (this.selectedWeapons.length < 2) {
        this.$message.warning("请至少选择两个技术点进行对比分析");
        return;
      }

      // 检查技术点是否重复
      const uniqueWeapons = [...new Set(this.selectedWeapons)];

      if (uniqueWeapons.length < this.selectedWeapons.length) {
        this.$message.error("选择的技术点不能重复，请重新选择");
        return;
      }
      // 获取评估评估指标数据
      this.getAnalysisTarget();
      // 这里可以添加更多分析逻辑
    },

    /**
     * @description { 获取评估指标 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/16 }
     * @param { Null }
     * @return { Null }
     */
    async getAnalysisTarget() {
      const data = { scenarioId: this.sceneId, analysisIds: this.selectedWeapons };
      const response = await getAnalysisTarget(data);
      if (response.code !== 200) return this.$message.error(response.message);
      this.targetTreeDataMap = response.obj;
    },

    /**
     * @description { 递归查找树形数据中的节点 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/8 }
     * @param { Array } tree-树形数据
     * @param { String } key-要查找的key
     * @return { Object } 找到的节点对象
     */
    findTreeNode(tree, key) {
      for (const node of tree) {
        if (node.key == key) {
          return node;
        }
        if (node.children && node.children.length > 0) {
          const found = this.findTreeNode(node.children, key);
          if (found) {
            return found;
          }
        }
      }
      return null;
    },

    /**
     * @description { 获取技术点标签 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/8 }
     * @param { String } value-技术点的值
     * @return { String } 技术点的标签
     */
    getTechPointLabel(value) {
      const techPoint = this.findTreeNode(this.techPointOptions, value);
      return techPoint ? techPoint.value : "";
    },
    /**
     * @description { 执行对比评估，对权重进行校验 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/8 }
     * @param { Null }
     * @return { Null }
     */
    async handleCompareEvaluation() {
      // 检查是否已选择技术点
      if (this.selectedWeapons.length === 0) {
        this.$message.warning("请先选择技术点");
        return;
      }

      // 校验同一指标的权重总和是否为100%
      const validateWeights = () => {
        // 递归检查节点权重
        const checkNodeWeights = (nodes, parentLabel = "", techPointLabel) => {
          for (const node of nodes) {
            if (node.children && node.children.length > 0) {
              // 检查子节点
              const childResult = checkNodeWeights(node.children, node.label, techPointLabel);
              if (!childResult.valid) {
                return childResult;
              }
            } else {
              // 计算同级叶子节点的权重总和
              const totalWeight = nodes.reduce((sum, n) => sum + (n.weight || 0), 0);
              if (totalWeight !== 1) {
                return {
                  valid: false,
                  message: `技术点"${ techPointLabel }"中，指标"${ parentLabel }"的子指标权重总和为${ totalWeight }，不等于1`
                };
              }
              break; // 同级节点只需检查一次
            }
          }
          return { valid: true };
        };

        // 检查所有技术点的权重
        for (const target of this.targetTreeDataMap) {
          const techPointLabel = this.getTechPointLabel(target.analysisId);
          const result = checkNodeWeights(target.scores, "", techPointLabel);
          if (!result.valid) {
            return result;
          }
        }
        return { valid: true };
      };

      const validation = validateWeights();

      // 根据校验结果显示消息
      if (!validation.valid) {
        this.$message.error(validation.message || "权重校验未通过");
        return;
      }
      // 将 targetTreeDataMap 转换为 接口所需 格式
      const transformTargetTreeData = (targetTreeDataMap) => {
        return targetTreeDataMap.map(item => {
          // 递归提取叶子节点
          const extractLeafNodes = (nodes) => {
            let leafNodes = [];
            nodes.forEach(node => {
              if (node.children && node.children.length > 0) {
                leafNodes = leafNodes.concat(extractLeafNodes(node.children));
              } else {
                // 叶子节点，提取 id, score, weight
                leafNodes.push({
                  id: node.id,
                  score: node.score || 0,
                  weight: node.weight || 0
                });
              }
            });
            return leafNodes;
          };

          return {
            analysisId: item.analysisId,
            childrens: extractLeafNodes(item.scores || [])
          };
        });
      };

      const data = {
        scenarioId: this.sceneId,
        sourceDtos: transformTargetTreeData(this.targetTreeDataMap)
      };
      const response = await getAnalysisList(data);
      if (response.code !== 200) return this.$message.error(response.message);

      // 评估详细结果表格数据
      response.obj.table.nameList.unshift({
        prop: "name",
        label: "评估维度",
        align: "left",
      });
      this.columns = response.obj.table.nameList;
      this.tableData = response.obj.table.data;

      //筛选下拉框数据F
      this.indicatorOptions = response.obj.radarChart.map((r, i) => {
        return {
          id: i + 1,
          key: r.key
        };
      });
      // 雷达图数据
      this.currentRadarIndicator = response.obj.barChart[0].key;
      this.radarTotalData = response.obj.radarChart;
      // 柱状图数据
      this.currentBarIndicator = response.obj.radarChart[0].key;
      this.barChartTotalData = response.obj.barChart;
    },

    /**
     * @description { 计算综合得分 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/8 }
     * @param { Object } param-table列表的列和数据
     * @return { Null }
     */
    /* getSummaries(param) {
       const { columns, data } = param;
       const sums = [];
       columns.forEach((column, index) => {
         if (index === 0) {
           sums[index] = "综合评分";
           return;
         }

         // 提取所有叶子节点的分数
         const extractLeafScores = (items) => {
           let scores = [];
           items.forEach(item => {
             if (item.children && item.children.length > 0) {
               // 如果有子节点，递归处理
               scores = scores.concat(extractLeafScores(item.children));
             } else {
               // 如果是叶子节点，获取分数
               if (item[column.property] !== undefined && item[column.property] !== null) {
                 scores.push(Number(item[column.property]));
               }
             }
           });
           return scores;
         };

         const values = extractLeafScores(data);

         if (values.length > 0 && !values.every(value => isNaN(value))) {
           const validValues = values.filter(v => !isNaN(v));
           if (validValues.length > 0) {
             // 计算平均值
             sums[index] = validValues.reduce((prev, curr) => prev + curr, 0);
           } else {
             sums[index] = "N/A";
           }
         } else {
           sums[index] = "N/A";
         }
       });

       return sums;
     },*/
  }
};
</script>

<style
  scoped
  lang="scss"
>

::v-deep .el-tree-node.is-current > .el-tree-node__content {
  background-color: #013A48 !important;
  //color: #1890ff !important;
}

::v-deep .el-tree-node:focus > .el-tree-node__content {
  background-color: #013A48 !important;
}

::v-deep .el-tree-node__content:hover {
  background-color: #013A48 !important;
}

::v-deep .el-table .el-icon-arrow-right:before {
  color: #fff;
}

.app-container {
  display: flex;
  width: 100%;
  height: 100%;
  gap: 10px;

  .column {
    height: 100%;
    // padding: 10px;
    background-color: #013A48;
    box-sizing: border-box;
  }

  .column-first {
    width: 300px;
    //margin-right: 20px;
    display: flex;
    flex-direction: column;

    .scene-select {
      width: 100%;
      background-color: #013A48;
      //text-align: center;


      .select-container {
        width: 100%;
        padding: 0 10px;

        .el-select {
          width: 100%;

          &:nth-child(2) {
            margin: 10px 0;
          }
        }
      }
    }

    .button-container {
      display: flex;
      justify-content: center;
      padding: 15px 0;
      margin-top: auto;
      border-top: 1px solid #066988;
    }
  }

  .column-second {
    width: 400px;
    //overflow-y: auto;
    display: flex;
    flex-direction: column;

    .button-container {
      display: flex;
      justify-content: center;
      padding: 15px 0;
      margin-top: auto;
      border-top: 1px solid #066988;
    }

    .weapon-metric-container {
      height: calc(100% - 100px);
      overflow-y: auto;

      .weapon-metric {
        border-radius: 4px;
        padding: 15px;

        .metric-title {
          font-weight: bold;
          font-size: 14px;
          color: #fff;
          border-bottom: 1px solid #066988;
          padding-bottom: 10px;
        }

        .metric-content {
          .el-tree {
            background: transparent;
            padding: 10px 0 0;

            ::v-deep .el-tree-node__content {
              height: 26px;
            }

            .custom-tree-node {
              flex: 1;
              display: flex;
              align-items: center;
              justify-content: space-between;
              font-size: 14px;
              padding-right: 8px;

              .value-display {
                height: 22px;
                line-height: 22px;

                .value-item {
                  display: inline-block;
                  width: 50px;
                  height: 100%;
                  text-align: center;
                  font-size: 12px;
                }
              }

              .score-weight-container {
                display: flex;
                align-items: center;
                justify-content: space-between;

                ::v-deep .el-input-number {
                  width: 50px;
                  margin-right: 5px;

                  &:last-child {
                    margin-right: 0;
                  }

                  .el-input__inner {
                    height: 22px;
                    padding: 0 10px;
                  }
                }

                .weight-input-container {
                  display: flex;
                  align-items: center;

                  ::v-deep .el-input-number {
                    width: 45px;
                    margin-right: 0;

                    .el-input__inner {
                      border-top-right-radius: 0;
                      border-bottom-right-radius: 0;
                      border-right: none;
                    }
                  }

                  .percent-sign {
                    display: inline-block;
                    height: 22px;
                    line-height: 22px;
                    padding: 0 3px;
                    border: 1px solid #dcdfe6;
                    border-top-right-radius: 4px;
                    border-bottom-right-radius: 4px;
                    background-color: #f5f7fa;
                    color: #909399;
                    font-size: 12px;
                  }
                }
              }
            }
          }
        }
      }
    }


  }

  .column-third {
    flex: 1;
    display: flex;
    flex-direction: column;

    .third-top {
      height: 350px;
      display: flex;

      .third-left {
        width: 50%;
        //padding: 20px;
        box-sizing: border-box;
      }

      .third-right {
        width: 50%;
        //padding: 20px;
        box-sizing: border-box;
        border-left: 1px solid #066988;

      }
    }

    .third-bottom {
      flex: 1;
      box-sizing: border-box;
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
