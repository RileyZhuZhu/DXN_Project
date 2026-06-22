<template>
  <div class="app-container">
    <!-- 搜索区域：包含查询表单和操作按钮 -->
    <div id="search">
      <!-- 使用Element UI的表单组件，设置为行内显示 -->
      <el-form
        :model="searchForm"
        :inline="true"
      >
        <!-- 标题搜索输入框 -->
        <el-form-item label="标题：">
          <el-input
            v-model="searchForm.name"
            placeholder="请输入标题"
            clearable
          ></el-input>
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
          >批量删除
          </el-button>
          <!-- 数据读取按钮：从数据库读取数据 -->
          <el-button
            type="primary"
            @click="handleReadData"
          >数据读取
          </el-button>
          <!-- 数据库备份按钮：创建数据库备份 -->
          <el-button
            type="primary"
            @click="handleDbBackup"
          >数据库备份
          </el-button>
          <!-- 数据导出按钮：导出当前数据 -->
          <el-button
            type="primary"
            @click="handleExportData"
          >数据导出
          </el-button>
          <!-- 数据导入按钮：导入外部数据 -->
          <el-button
            type="primary"
            @click="handleImportData"
          >数据导入
          </el-button>
        </el-form-item>
      </el-form>
    </div>
    <!-- 列表数据 -->
    <Table
      ref="Table"
      :current-page="pageParams.pageNum"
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
    <!--详情弹窗-->
    <data-detail
      :form="form"
      :detail-dialog-visible="detailDialogVisible"
      :type="'database'"
      @close="detailDialogVisible = false"
    ></data-detail>
  </div>
</template>

<script>
import Table from "@/components/Table/index.vue";
import DataDetail from "@/components/DataDetail/index.vue";
import { batchDeleteDb, exportDbToWord, exportToDb, exportToWord, getDbData } from "@/api/specialTopicIndex";
import { downloadFromApi } from "@/utils/download";
import axios from "axios";

export default {
  name: "database",
  components: {
    Table, DataDetail
  },
  data() {
    return {
      // 用户名
      userName: "",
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
          prop: "title",
          label: "标题"
        },
        {
          prop: "dbType",
          label: "类型",
          width: "300px"
        },
        {
          prop: "year",
          label: "发表时间",
          width: "300px",
          sortable: true
        },
        {
          align: "center",
          label: "操作",
          width: "200px",
          actions: [
            {
              disable: row => row.Account == this.userName, // 是否禁用
              text: "查看",
              callback: row => {
                this.handleDetail(row);
              }
            }
          ]
        }
      ],
      // 分页参数
      pageParams: {
        pageNum: 1,
        pageSize: 15
      },
      // table数据源
      tableData: [],
      // 数据总数
      total: 0,
      // 多选框选中
      selectedTableData: [],
      // 详情弹窗
      detailDialogVisible: false,
      // 详情表单
      form: {}
    };
  },
  created() {
    this.userName = window.localStorage.getItem("username");
    this.getTableData();
  },
  methods: {
    /**
     * @description：{ 查询 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/19 }
     * @param：{  }
     * @return：{  }
     */
    handleSearch() {
      this.pageParams = { pageNum: 1, pageSize: 15 };
      this.getTableData();
    },
    /**
     * @description：{ 获取数据库列表数据 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/19 }
     * @param：{  }
     * @return：{  }
     */
    async getTableData() {
      const data = {
        ...this.searchForm,
        ...this.pageParams
      };
      const response = await getDbData(data);
      if (response.code !== 200) {
        this.$message.error(response.message);
        return;
      }
      this.tableData = response.obj.data;
      this.total = response.obj.total;
    },
    // 每也条数改变
    handleSizeChange(pageSize) {
      this.pageParams = { ...this.pageParams, pageSize: pageSize };
      this.getTableData();
    },
    // 改变页数
    handleCurrentChange(pageNum) {
      this.pageParams = { ...this.pageParams, pageNum: pageNum };
      this.getTableData();
    },
    /**
     * @description：{ 多选框选中 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/19 }
     * @param：{ Array } - 选中数据集合
     */
    handleSelectionChange(multipleSelection) {
      this.selectedTableData = [...multipleSelection];
    },
    /**
     * @description：{ 批量删除功能 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/19 }
     * @param：{  }
     * @return：{  }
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
        const idAndType = this.selectedTableData.map(item => ({ id: item._id, dbType: item.dbType }));
        const response = await batchDeleteDb({ idAndType });
        if (response.code !== 200) {
          this.$message.error(response.message);
          return;
        }
        this.$message.success(response.obj);
        this.getTableData();
      }).catch(_ => {
        this.$message.info("已取消删除");
      });
    },

    /**
     * @description：{ 数据读取 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/19 }
     * @param：{  }
     * @return：{  }
     */
    handleReadData() {
      this.getTableData();
    },

    /**
     * @description：{ 数据库备份 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/19 }
     * @param：{  }
     * @return：{  }
     */
    handleDbBackup() {
      if (!this.selectedTableData.length) {
        this.$message.warning("请至少选择一条数据");
        return;
      }
      const ids = this.selectedTableData.map(item => item._id);
      downloadFromApi(exportToDb({ ids }), "数据库备份数据.txt", "text/plain");
    },

    /**
     * @description：{ 数据导入 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/19 }
     * @param：{  }
     * @return：{  }
     */
    handleImportData() {
      // 创建文件选择器
      const input = document.createElement("input");
      input.type = "file";
      input.multiple = true; // 支持多选
      input.accept = ".txt"; // 只接受 txt 文件

      input.onchange = async (e) => {
        const files = Array.from(e.target.files);
        if (files.length === 0) return;

        // 检查文件类型
        const invalidFiles = files.filter(file => !file.name.endsWith(".txt"));
        if (invalidFiles.length > 0) {
          this.$message.error("请只选择 .txt 格式的文件");
          return;
        }

        // 检查文件名格式，必须符合 papers-数字.txt 或 patents--数字.txt 的格式
        const invalidNameFiles = files.filter(file => {
          // 使用正则表达式验证文件名格式
          const fileNamePattern = /^(papers-|patents--)\d+\.txt$/;
          return !fileNamePattern.test(file.name);
        });

        if (invalidNameFiles.length > 0) {
          const invalidNames = invalidNameFiles.map(file => file.name).join(", ");
          this.$message.error(`以下文件名不符合要求（格式应为 papers-数字.txt 或 patents--数字.txt）：${ invalidNames }`);
          return;
        }

        // 创建 FormData 对象
        const formData = new FormData();
        files.forEach(file => {
          formData.append("files", file);
        });
        const loading = this.$loading({
          lock: true,
          text: "请求中...",
          spinner: "el-icon-loading",
          background: "rgba(0, 0, 0, 0.7)"
        });

        axios({
          url: window.API_PYTHON_URL + "/graph/import/literature-patent",
          method: "post",
          data: formData
        }).then(response => {
          if (response.data.status !== 1) {
            this.$message.error(response.data.message);
            loading.close();
            return;
          }
          this.$message.success("数据导入成功");
          loading.close();
          this.getTableData();
        });
      };

      // 触发文件选择
      input.click();
    },

    /**
     * @description：{ 数据导出 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/19 }
     * @param：{  }
     * @return：{  }
     */
    handleExportData() {
      if (!this.selectedTableData.length) {
        this.$message.warning("请至少选择一条数据");
        return;
      }
      const ids = this.selectedTableData.map(item => item._id);
      downloadFromApi(exportDbToWord({ ids }), "数据库数据.doc", "application/msword");
    },

    /**
     * @description：{ 查看详情弹窗打开 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/19 }
     * @param：{ Object } - 当前行的详细信息
     */
    handleDetail(row) {
      const authorsValue = row.authors.map(item => item.name).join('，');
      this.form = { ...row, authorsValue };
      this.detailDialogVisible = true;
    },
  }
};
</script>
<style scoped>

</style>
