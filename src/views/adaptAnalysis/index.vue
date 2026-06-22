<template>
  <div class="app-container">
    <div id="search">
      <!-- 使用Element UI的表单组件，设置为行内显示 -->
      <el-form :model="searchForm" :inline="true">
        <!-- 标题搜索输入框 -->
        <el-form-item label="作战场景名称：">
          <el-input v-model="searchForm.scenarioName" placeholder="请输入作战场景名称" clearable></el-input>
        </el-form-item>
        <!-- 查询按钮 -->
        <el-form-item>
          <el-button
            type="primary"
            @click="handleSearch"
          >查询
          </el-button>
        </el-form-item>
        <!-- 操作按钮组，右对齐显示 -->
        <el-form-item style="float: right;margin-right: 0;">
          <!-- 批量删除按钮：删除选中的数据 -->
          <el-button
            type="danger"
            @click="handleBatchDelete"
            v-if="isShow"
          >批量删除
          </el-button>
          <!-- 数据读取按钮：从数据库读取数据 -->
          <el-button
            type="primary"
            @click="addScene"
            v-if="isShow"
          >新增
          </el-button>
        </el-form-item>
      </el-form>
    </div>
    <!-- 列表数据 -->
    <Table
      ref="Table"
      :current-page="pageParams.startPage"
      :total="total"
      :page-size="pageParams.pageSize"
      :table-data="tableData"
      :columns="columns"
      :row-key="row => row.id"
      @sizeChange="handleSizeChange"
      @currentChange="handleCurrentChange"
      @handleSelectionChange="handleSelectionChange"
    >
    </Table>
  </div>
</template>

<script>
import Table from "@/components/Table/index.vue";
import { deleteScenario, getWeaponAndTechnological, queryScenarioAll } from "@/api/adaptAnalysis";
import { mapActions, mapState } from "vuex";

export default {
  name: "index",
  components: {
    Table
  },
  data() {
    return {
      // 权限相关
      menuCode: "",
      authorType: "",
      roleAuth: "",
      // 查询表单
      searchForm: {},
      // 数据列表项
      columns: [
        {
          type: "selection",
          align: "center",
          // selectable: row => row.id !== 1
        },
        {
          type: "index",
          label: "序号",
        },
        {
          prop: "scenarioName",
          label: "定向能作战场景"
        },
        {
          prop: "createUser",
          label: "创建人",
          width: "250px"
        },
        {
          prop: "combatDomainValue",
          label: "作战域",
          width: "250px"
        },
        {
          prop: "missionTypeValue",
          label: "作战类型",
          width: "200px",
        },
        {
          prop: "tacticValue",
          label: "战法训法策略选择",
          width: "200px",
        },
        {
          align: "center",
          label: "操作",
          width: "300px",
          actions: [
            {
              text: "查看",
              callback: row => {
                this.handleDetail(row);
              }
            },
            {
              text: "编辑",
              show: () => this.isShow,
              callback: row => {
                this.handleEdit(row);
              }
            },
            {
              text: "场景验证",
              callback: row => {
                this.handleValidateScene(row);
              }
            },
          ]
        }
      ],
      // 分页参数
      pageParams: {
        startPage: 1,
        pageSize: 15
      },
      // table数据源
      tableData: [],
      // 数据总数
      total: 0,
      // 多选框选中
      selectedTableData: [],
    };
  },
  mounted() {
    this.getTableData();
  },
  created() {
    if (window.localStorage.getItem("roleAuth") == "其他") {
      this.menuCode = window.localStorage.getItem("adaptAnalysisMenuCode");
      this.authorType = window.localStorage.getItem("adaptAnalysisAuthorType");
      this.roleAuth = window.localStorage.getItem("roleAuth");
    } else if (window.localStorage.getItem("roleAuth") == "管理员") {
      this.roleAuth = window.localStorage.getItem("roleAuth");
    }
  },
  computed: {
    ...mapState("dict", ["selectedScenarioInfo"]),
    isShow() {
      return (this.roleAuth == "管理员" && this.menuCode == "") || (this.menuCode == "adaptAnalysis" && this.authorType == "2");
    }
  },
  methods: {
    ...mapActions("dict", ["setStateData"]),
    /**
     * @description: { 查询功能 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/25 }
     * @param: {  }
     * @return: {  }
     */
    handleSearch() {
      this.pageParams = { pageNum: 1, pageSize: 15 };
      this.getTableData();
    },

    /**
     * @description: 获取表格数据
     * @author: ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date: 2025/1/12
     * @param: {无}
     * @return: {无}
     */
    async getTableData() {
      const params = { ...this.searchForm, ...this.pageParams };
      const response = await queryScenarioAll(params);
      if (response.code !== 200) return this.$message.error(response.message);
      this.tableData = response.obj.list;
      this.total = response.obj.total;
    },

    // 每也条数改变
    handleSizeChange(pageSize) {
      this.pageParams = { ...this.pageParams, pageSize: pageSize };
      this.getTableData();
    },
    // 改变页数
    handleCurrentChange(pageNum) {
      this.pageParams = { ...this.pageParams, startPage: pageNum };
      this.getTableData();
    },
    /**
     * @description: 多选框选中
     * @author: ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date: 2025/12/25
     * @param: {Array-选中集合}
     * @return: {无}
     */
    handleSelectionChange(multipleSelection) {
      this.selectedTableData = [...multipleSelection];
    },
    /**
     * @description: 批量删除功能
     * @author: ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date: 2025/12/25
     * @param: {}
     * @return: {}
     */
    handleBatchDelete() {
      if (!this.selectedTableData.length) {
        this.$message.warning("请至少选择一条数据");
        return;
      }
      this.$confirm("此操作将永久删除数据, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(async _ => {
        const ids = this.selectedTableData.map(item => item.id);
        const response = await deleteScenario({ ids });
        if (response.code !== 200) return this.$message.error(response.message);
        this.$message.success(response.message);
        this.getTableData();
      }).catch(_ => {
        this.$message.info("已取消删除");
      });
    },

    /**
     * @description: { 新增场景 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/25 }
     * @param: {  }
     * @return: {  }
     */
    addScene() {
      this.$router.push({
        path: "/adaptAnalysis/detail",
        query: { model: "add" }
      });
    },

    /**
     * @description: { 查看功能 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2026/1/4 }
     * @param: { Object } row - 当前行数据
     * @return: { Null }
     */
    handleDetail(row) {
      this.$router.push({
        path: "/adaptAnalysis/detail",
        query: { id: row.id, mode: "view" }
      });
    },

    /**
     * @description: { 编辑功能 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2026/1/4 }
     * @param: { Object } row - 当前行数据
     * @return: { Null }
     */
    handleEdit(row) {
      this.$router.push({
        path: "/adaptAnalysis/detail",
        query: { id: row.id, mode: "edit" }
      });
    },

    /**
     * @description: { 场景验证功能 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2026/1/4 }
     * @param: { Object } row - 当前行数据
     * @return: { Null }
     */
    handleValidateScene(row) {
      //弹窗确认
      this.$confirm("确认验证场景吗？", "提示", {
        confirmButtonText: "是",
        cancelButtonText: "否",
        type: "warning"
      }).then(async _ => {
        //把row传递给dashboard页面 保存到厂库
        this.setStateData({ selectedScenarioInfo: row });
        this.$router.push("/dashboard");    
      }).catch(_ => {
        this.$message.info("已取消验证");
      });

      //2026.5.29 修改
      // fetch(window.MOZI_URL + `/api/scenarioload?name=${ encodeURIComponent(row.scenarioName) }`)
      //   .then(response => response.text())
      //   .then(data => {
      //   })
      //   .catch(error => {
      //     this.$message.error(error.msg);
      //   });
    },
  },
};
</script>

<style scoped>

</style>
