<template>
  <div class="app-container">
    <database-statistics :title="'数据概览'"></database-statistics>
    <div
      style="margin-top: 20px"
      class="info-title"
    >多元统计分析
    </div>
    <div class="diverse-statistics">
      <div class="diverse-statistics-search">
        <el-form
          class="search-form"
          :model="searchForm"
          ref="searchForm"
          label-position="top"
        >
          <el-form-item label="国家">
            <el-select
              v-model="searchForm.countryNums"
              placeholder="请选择国家"
              multiple
            >
              <el-option
                v-for="item in countryOptions"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              >
              </el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="起始时间（服役时间）">
            <el-date-picker
              v-model="searchForm.startTime"
              type="year"
              value-format="yyyy"
              placeholder="选择年份"
            >
            </el-date-picker>
          </el-form-item>
          <el-form-item label="终止时间（服役时间）">
            <el-date-picker
              v-model="searchForm.endTime"
              type="year"
              value-format="yyyy"
              placeholder="选择年份"
            >
            </el-date-picker>
          </el-form-item>
          <el-form-item label="装备类型">
            <!--            <el-select v-model="searchForm.bases" placeholder="请选择装备类型" multiple>
                          <el-option v-for="item in countryList" :key="item.id" :label="item.text" :value="item.id">
                          </el-option>
                        </el-select>-->
            <tree-select
              v-model="searchForm.bases"
              :data="equipmentTypeData"
              node-key="id"
              :props="{children: 'children',label: 'dirName'}"
              :multiple="true"
              placeholder="请选择装备类型"
            />
          </el-form-item>
          <el-form-item label="领域">
            <el-select
              v-model="searchForm.operatorServices"
              placeholder="请选择领域"
              multiple
            >
              <el-option
                v-for="item in armyTypeOptions"
                :key="item.id"
                :label="item.value"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </el-form-item>
        </el-form>
        <el-button
          type="primary"
          @click="handleAnalyzeStatistics"
        >统计分析
        </el-button>
      </div>
      <div class="diverse-statistics-chart">
        <equipment-bar-chart :chart-data="chartData"></equipment-bar-chart>
      </div>
    </div>
  </div>
</template>

<script>
import DatabaseStatistics from "@/components/DatabaseStatistics/index.vue";
import TreeSelect from "@/components/TreeSelect/index.vue";
import EquipmentBarChart from "@/components/Echarts/EquipmentBarChart.vue";
import { mapActions, mapState } from "vuex";
import { basicCount, basicMenu, defaultInfo } from "@/api/baseData";

export default {
  name: "index",
  components: { TreeSelect, DatabaseStatistics, EquipmentBarChart },
  data() {
    return {
      // 2025/12/17, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 表单数据
      searchForm: {},
      // 2025/12/17, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 国家下拉框数据
      countryList: [],
      // 2025/12/17, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 装备数据
      equipmentTypeData: [],
      domainList: [],
      // 2025/12/17, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 图标数据
      chartData: {},
    };
  },
  computed: {
    ...mapState("dict", ["countryOptions", "armyTypeOptions"]),
  },
  methods: {
    ...mapActions("dict", ["setStateData"]),
    /**
     * @description：{ 在树形数据中根据id查找节点 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2026/1/29 }
     * @param：{ Array } treeData - 树形数据
     * @param：{ String/Number } id - 要查找的节点id
     * @return：{ Object/null } - 找到的节点数据，未找到返回null
     */
    findNodeInTree(treeData, id) {
      if (!treeData || !treeData.length) {
        return null;
      }

      for (const node of treeData) {
        // 检查当前节点是否匹配
        if (node.id === id) {
          return node;
        }

        // 如果有子节点，递归查找
        if (node.children && node.children.length > 0) {
          const foundNode = this.findNodeInTree(node.children, id);
          if (foundNode) {
            return foundNode;
          }
        }
      }

      return null;
    },
    /**
     * @description { 获取装备类型数据 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/29 }
     * @param { Null }
     * @return { Null }
     */
    async getBaseMenuData() {
      const response = await basicMenu();
      if (response.code !== 200) {
        this.$message.error(response.message);
        return;
      }
      /**
       * 处理装备类型数据：将"其它"根据实体类型重命名为更具体的名称
       * @param {Array} data - 装备类型树形数据
       * @returns {Array} - 处理后的数据
       */
      const filterOther = (data) => {
        // 实体类型映射表：将"其它"重命名为具体类型
        const entityTypeMap = {
          "Aircraft": "其他飞机",
          "Ship": "其他水面舰艇",
          "Submarine": "其他潜艇",
          "Facility": "其他地面设施",
          "Satellite": "其他卫星",
          "Weapon": "其他武器"
        };

        return data.map(item => {
          // 重命名"其它"为具体类型
          if (item.dirName === "其它" && item.entityType) {
            item.dirName = entityTypeMap[item.entityType] || "其它";
          }
          // 递归处理子节点
          if (item.children && item.children.length > 0) {
            item.children = filterOther(item.children);
          }
          return item;
        });
      };

      this.equipmentTypeData = filterOther(response.obj);
    },

    /**
     * @description：{ 统计分析 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/17 }
     * @param：{ Object } - form表单
     * @return：{ Null }
     */
    async handleAnalyzeStatistics() {
      // 2025/12/17, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 验证国家和装备必填
      const validateField = (fieldName, displayName) => {
        if (!this.searchForm[fieldName] || !this.searchForm[fieldName].length) {
          this.$message({
            message: "国家和装备为当前操作的核心筛选维度，缺失将导致分析结果无实际参考价值，请先补全基础筛选条件",
            type: "warning",
            duration: 3000
          });
          return false;
        }
        // 2025/12/17, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 验证国家和装备选择不超过7个
        if (this.searchForm[fieldName].length > 10) {
          this.$message({
            message: `${ displayName }选择不能超过10个`,
            type: "warning",
            duration: 3000
          });
          return false;
        }

        return true;
      };

      if (!validateField("countryNums", "国家") || !validateField("bases", "装备类型")) {
        return;
      }
      const bases = [];
      // 根据选中的装备类型id，在树形数据中查找对应的节点
      this.searchForm.bases.forEach(id => {
        const node = this.findNodeInTree(this.equipmentTypeData, id);
        // 找到节点后，提取必要信息添加到查询参数数组
        if (node) {
          bases.push({
            parentId: node.id,
            dirName: node.dirName,
            tableName: `data${ node.entityType }`
          });
        }
      });
      // 表单验证通过，执行分析逻辑
      const countryNums = this.searchForm.countryNums.join(",");
      const operatorServices = this.searchForm.operatorServices.join(",");
      const data = { ...this.searchForm, bases, countryNums, operatorServices };
      const response = await basicCount(data);
      if (response.code !== 200) {
        this.$message.error(response.message);
        return;
      }
      // 更新图表数据
      this.chartData = response.obj;
    },
  },
  mounted() {
    this.getBaseMenuData();
  },
};
</script>

<style
  scoped
  lang="scss"
>
.app-container {
  height: 100%;

  .diverse-statistics {
    width: 100%;
    height: calc(100% - 200px);
    display: flex;
    gap: 20px;

    .diverse-statistics-search {
      width: 350px;
      background-color: #013a48;
      height: 100%;
      position: relative;

      ::-webkit-scrollbar {
        display: none;
      }

      .search-form {
        height: calc(100% - 45px);
        overflow-y: auto;
        padding: 10px 20px;
        padding-bottom: 0;

        ::v-deep .el-form-item {
          margin-bottom: 10px;

          .el-form-item__label {
            color: #fff;
            padding-bottom: 0;
          }

          .el-form-item__content {
            .el-select {
              width: 100%;

              .el-input {

                .el-input__inner {
                  min-height: 90px;
                  background-color: #112f37;
                }
              }
            }

            .el-date-editor {
              width: 100%;

              .el-input__inner {
                background-color: #112f37;
                color: #fff;
              }
            }
          }
        }
      }

      ::v-deep .el-button {
        position: absolute;
        bottom: 5px;
        left: 50%;
        transform: translateX(-50%)
      }
    }

    .diverse-statistics-chart {
      width: calc(100% - 350px);
      background-color: #013a48;
      height: 100%;
    }
  }
}
</style>
