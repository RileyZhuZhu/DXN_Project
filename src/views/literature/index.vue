<template>
  <div class="app-container">
    <div id="search">
      <!-- 使用Element UI的表单组件，设置为行内显示 -->
      <el-form
        :model="searchForm"
        :inline="true"
      >
        <!-- 标题搜索输入框 -->
        <el-form-item label="标题：">
          <el-input
            v-model="searchForm.title"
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
            v-if="isShow"
          >批量删除
          </el-button>
          <!-- 数据读取按钮：从数据库读取数据 -->
          <el-button
            type="primary"
            @click="openSearchDialog"
          >数据检索
          </el-button>
          <el-dropdown
            style="margin: 0 10px;"
            trigger="click"
            @command="handleCommand"
          >
            <el-button type="primary">
              批处理<i class="el-icon-arrow-down el-icon--right"></i>
            </el-button>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="exportData">
                数据导出
              </el-dropdown-item>
              <el-dropdown-item command="dbBackup">
                数据库备份
              </el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
          <!-- 导入文献按钮：导入文献 -->
          <el-button
            type="primary"
            @click="handleImportLiterature"
            v-if="isShow"
          >导入文献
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
    <!-- 数据检索弹窗-->
    <combine-search
      :searchDialogVisible="searchFormDialogVisible"
      :searchForm="searchForm"
      :type="'literature'"
      @close="closeSearchDialog"
      @search="handleCombineSearch"
      @reset="handleReset"
    ></combine-search>
    <!--详情弹窗-->
    <data-detail
      :form="form"
      :detail-dialog-visible="detailDialogVisible"
      @close="detailDialogVisible = false"
      :type="'literature'"
    ></data-detail>
    <!--技术点识别-->
    <tech-point-detection
      :form="form"
      :techPointDetectionDialogVisible="techPointDetectionDialogVisible"
      @close="techPointDetectionDialogVisible = false"
    ></tech-point-detection>
    <!--编辑弹窗-->
    <el-dialog title="编辑" :visible="editDialogVisible" width="800px" center top="5vh" @close="handleCancel">
      <el-form ref="editForm" :model="editForm" label-width="110px" class="edit-form" label-suffix="：" :rules="editFormRules">
        <el-form-item label="标题" prop="title">
          <el-input v-model="editForm.title" placeholder="请输入标题" />
        </el-form-item>
        <el-form-item label="作者" prop="authorsValue">
          <el-input v-model="editForm.authorsValue" placeholder="请输入作者(多个作者用逗号分隔，总长度不超过100字符)" />
        </el-form-item>
        <el-form-item label="文献出处" prop="publisher">
          <el-input v-model="editForm.publisher" placeholder="请输入文献出处" />
        </el-form-item>
        <el-form-item label="关键词" prop="keywordsValue">
          <el-input v-model="editForm.keywordsValue" placeholder="请输入关键词(多个关键词用逗号分隔)" />
        </el-form-item>
        <el-form-item label="发表时间" prop="year">
          <el-date-picker
            style="width: 100%;"
            v-model="editForm.year"
            type="year"
            placeholder="请选择发表时间"
          />
        </el-form-item>
        <el-form-item label="内容摘要" prop="abstractContent">
          <el-input type="textarea" :rows="5" v-model="editForm.abstractContent" placeholder="请输入内容摘要" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="handleCancel">取消</el-button>
        <el-button type="primary" @click="handleSubmit">保存</el-button>
      </div>
    </el-dialog>

    <!-- 适配度计算进度条对话框 -->
    <el-dialog
      title="技术点识别中"
      :visible.sync="progressVisible"
      :close-on-click-modal="false"
      :close-on-press-escape="false"
      :show-close="false"
      width="30%"
    >
      <div style="padding: 20px 0;">
        <el-progress :stroke-width="26" :percentage="progressPercentage" :text-inside="true"></el-progress>
        <p style="text-align: center; margin-top: 20px;">{{ progressPercentage < 100 ? "正在识别技术点，请稍候..." : "识别完成！" }}</p>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import Table from "@/components/Table/index.vue";
import DataDetail from "@/components/DataDetail/index.vue";
import TechPointDetection from "@/components/TechPointDetection/index.vue";
import CombineSearch from "@/components/CombineSearch/index.vue";
import { batchDeleteLiterature, exportDBBackup, exportToWord, getLiteratureData } from "@/api/specialTopicIndex";
import axios from "axios";
import { downloadFromApi } from "@/utils/download";

export default {
  name: "index",
  components: {
    Table, DataDetail, TechPointDetection, CombineSearch
  },
  data() {
    return {
      // 权限相关
      menuCode: "",
      authorType: "",
      roleAuth: "",
      progressVisible: false, // 进度条是否显示
      progressPercentage: 0, // 进度百分比
      progressTimer: null, // 进度条定时器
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
          label: "标题",
          // width: "200px"
        },
        {
          prop: "authorsValue",
          label: "作者",
          // width: "150px",
          /*  formatter: row => {
              return row.authors.map(item=>item.name).join(',')
            }*/
        },
        {
          prop: "publisher",
          label: "文献出处",
          // width: "200px"
          showTooltip: true
        },
        {
          prop: "keywordsValue",
          label: "关键词",
          // width: "200px"
          showTooltip: true
        },
        {
          prop: "abstractContent",
          label: "摘要",
          showTooltip: true
        },
        {
          prop: "year",
          label: "发表时间",
          width: "150px",
          sortable: true
        },
        {
          align: "center",
          label: "操作",
          width: "250px",
          actions: [
            {
              text: "查看",
              callback: row => {
                this.handleDetail(row);
              }
            },
            {
              show: () => this.isShow,
              text: "编辑",
              callback: row => {
                this.handleEdit(row);
              }
            },
            {
              show: () => this.isShow,
              text: "技术点识别",
              callback: row => {
                this.handleTechPoint(row);
              }
            },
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
      form: {},
      searchFormDialogVisible: false,
      // 技术点识别下拉框
      techPointDetectionDialogVisible: false,
      // 编辑对话框
      editDialogVisible: false,
      // 编辑弹窗
      editForm: {},
      // 年份选择器配置
      pickerOptions: {
        disabledDate(time) {
          // 禁止选择未来年份
          return time.getTime() > Date.now();
        }
      },
      // 表单校验规则
      editFormRules: {
        title: [
          { required: true, message: "请输入标题", trigger: "blur" },
          { min: 1, max: 200, message: "长度在 1 到 200 个字符", trigger: "blur" },
          /*  {
              validator: (rule, value, callback) => {
                if (/<|>|script|alert/i.test(value)) {
                  callback(new Error("标题不能包含恶意字符"));
                } else {
                  callback();
                }
              },
              trigger: "blur"
            }*/
        ],
        authorsValue: [
          { max: 100, message: "长度不能超过 100 个字符", trigger: "blur" }
        ],
        publisher: [
          { max: 150, message: "长度不能超过 150 个字符", trigger: "blur" }
        ],
        /* keywordsValue: [
           { max: 100, message: "长度不能超过 100 个字符", trigger: "blur" }
         ],*/
        /*  abstractContent: [
            { max: 1000, message: "长度不能超过 1000 个字符", trigger: "blur" }
          ],*/
        year: [
          { required: true, message: "请选择发表时间", trigger: "change" }
        ]
      }
    };
  },
  created() {
    if (window.localStorage.getItem("roleAuth") == "其他") {
      this.menuCode = window.localStorage.getItem("literatureMenuCode");
      this.authorType = window.localStorage.getItem("literatureAuthorType");
      this.roleAuth = window.localStorage.getItem("roleAuth");
    } else if (window.localStorage.getItem("roleAuth") == "管理员") {
      this.roleAuth = window.localStorage.getItem("roleAuth");
    }
  },
  computed: {
    // 判断当前用户是否为管理员
    isShow() {
      return (this.roleAuth == "管理员" && this.menuCode == "") || (this.menuCode == "literature" && this.authorType == "2");
    }
  },
  mounted() {
    this.getTableData();
  },
  methods: {
    /**
     * @description: { 查询功能 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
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
     * @date: 2025/12/23
     * @param: {无}
     * @return: {无}
     */
    async getTableData() {
      const data = {
        ...this.searchForm,
        ...this.pageParams
      };
      const response = await getLiteratureData(data);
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
     * @description: 多选框选中
     * @author: ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date: 2025/12/23
     * @param: {Array-选中集合}
     * @return: {无}
     */
    handleSelectionChange(multipleSelection) {
      this.selectedTableData = [...multipleSelection];
    },
    /**
     * @description: 批量删除功能
     * @author: ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date: 2025/12/23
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
        const ids = this.selectedTableData.map(item => item._id);
        const response = await batchDeleteLiterature({ ids });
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
     * @description: { 数据检索-关闭弹窗 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param: {  }
     * @return: {  }
     */
    closeSearchDialog() {
      this.searchFormDialogVisible = false;
      // this.searchForm = {};
    },

    /**
     * @description: { 数据检索-打开弹窗 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param: {  }
     * @return: {  }
     */
    openSearchDialog() {
      this.searchFormDialogVisible = true;
    },

    /**
     * @description: { 组合检索 - 查询 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param: {  }
     * @return: {  }
     */
    handleCombineSearch() {
      this.pageParams = { pageNum: 1, pageSize: 15 };
      this.getTableData();
      this.closeSearchDialog();
    },

    /**
     * @description { 重置 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/7 }
     * @param { Null }
     * @return { Null }
     */
    handleReset() {
      this.searchForm = {};
      this.closeSearchDialog();
      this.getTableData();
    },

    /**
     * @description: { 批处理下拉菜单事件 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param: { String - 每一项菜单绑定的字符串 }
     * @return: {  }
     */
    handleCommand(command) {
      if (command === "exportData") {
        this.handleExportData();
      }
      if (command === "dbBackup") {
        this.handleDbBackup();
      }
    },

    /**
     * @description: { 数据导出 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param: {  }
     * @return: {  }
     */
    async handleExportData() {
      if (!this.selectedTableData.length) {
        this.$message.warning("请至少选择一条数据");
        return;
      }
      const ids = this.selectedTableData.map(item => item._id);
      const data = {
        type: "literature",
        ids
      };
      downloadFromApi(exportToWord(data), "文献数据.doc", "application/msword");
    },
    /**
     * @description: { 数据库备份 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param: {  }
     * @return: {  }
     */
    handleDbBackup() {
      if (!this.selectedTableData.length) {
        this.$message.warning("请至少选择一条数据");
        return;
      }
      const ids = this.selectedTableData.map(item => item._id);
      const data = {
        type: "literature",
        ids
      };
      downloadFromApi(exportDBBackup(data), "文献数据库备份数据.txt", "text/plain");
    },

    /**
     * @description: { 导入文献功能 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/3/5 }
     * @param: {  }
     * @return: {  }
     */
    handleImportLiterature() {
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

        // 检查文件名格式，必须符合 papers-数字.txt 的格式
        const invalidNameFiles = files.filter(file => {
          // 使用正则表达式验证文件名格式
          const fileNamePattern = /^papers-\d+\.txt$/;
          return !fileNamePattern.test(file.name);
        });

        if (invalidNameFiles.length > 0) {
          const invalidNames = invalidNameFiles.map(file => file.name).join(", ");
          this.$message.error(`以下文件名不符合要求（格式应为 papers-数字.txt）：${ invalidNames }`);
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
          this.$message.success("文献导入成功");
          loading.close();
          this.getTableData();
        });
      };

      // 触发文件选择
      input.click();
    },

    /**
     * @description：{ 查看详情弹窗打开 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/23 }
     * @param：{ Object } row - 当前行的详细信息
     */
    handleDetail(row) {
      this.form = { ...row };
      this.detailDialogVisible = true;
    },

    /**
     * 编辑功能
     * @author ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date 2026/3/4
     * @param null
     * @return null
     */
    handleEdit(row) {
      this.editDialogVisible = true;
      const authorsValue = row.authors.map(item => item.name).join("，");
      const keywordsValue = row.keywords.join("，");
      // 将字符串年份转换为 Date 对象
      const yearDate = new Date(`${ row.year }-01-01`);
      this.editForm = { ...row, year: yearDate, authorsValue, keywordsValue };
    },

    /**
     * @description: { 重置表单校验 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/29 }
     * @param: { String } formName-表单的ref值
     * @return: { Null }
     */
    resetForm(formName) {
      this.$refs[formName].resetFields();
    },

    /**
     * 取消编辑
     * @author ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date 2026/3/4
     * @param null
     * @return null
     */
    handleCancel() {
      this.editDialogVisible = false;
      this.editForm = {};
      this.resetForm("editForm");
    },

    /**
     * 保存-提交表单
     * @author ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date 2026/3/5
     * @param null
     * @return null
     */
    handleSubmit() {
      this.$refs.editForm.validate(valid => {
        if (valid) {
          // 将英文逗号转换为中文逗号
          const formattedAuthorsValue = this.editForm.authorsValue.replace(/,/g, "，");
          const formattedKeywordsValue = this.editForm.keywordsValue.replace(/,/g, "，");

          const { id, docType, title, publisher, year, abstractContent } = this.editForm;
          // 将作者字符串转换为包含name和org的对象数组
          const authorsArray = formattedAuthorsValue.split("，").map(author => ({ name: author }));

          const data = {
            id,
            doc_type: docType,
            title,
            authors: authorsArray,
            publisher,
            keywords: formattedKeywordsValue.split("，"),
            year: year.getFullYear().toString(),
            abstract: abstractContent
          };
          axios({
            url: window.API_PYTHON_URL + "/graph/literature-patent/update",
            method: "post",
            data: data
          }).then(response => {
            if (response.data.status !== 1) {
              this.$message.error(response.data.message);
              return;
            }
            this.$message.success(response.data.message);
            this.handleCancel();
            this.getTableData();
          });
        } else {
          return false;
        }
      });
    },

    /**
     * @description: { 技术点识别 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param：{ Object } row - 当前行的详细信息
     */
    handleTechPoint(row) {
      this.form = { ...row };
      // 显示进度条
      this.progressVisible = true;
      this.progressPercentage = 0;

      // 记录请求开始时间
      const startTime = Date.now();

      // 根据请求时间更新进度条
      this.progressTimer = setInterval(() => {
        const elapsed = Date.now() - startTime;
        // 根据已过时间计算进度百分比，每秒增加20%
        this.progressPercentage = Math.min(Math.floor(elapsed / 1000 * 20), 95);
      }, 100);
      const data = {
        id: row.id,
        title: row.title,
        text: row.abstractContent
      };
      axios({
        url: window.API_PYTHON_URL + "/graph/text/match",
        method: "post",
        data: data
      }).then(response => {
        // 清除定时器
        clearInterval(this.progressTimer);
        if (response.data.status !== 1) {
          this.$message.error(response.data.message);
          // 进度条跳转到100%
          this.progressPercentage = 100;
          // 延迟关闭弹窗
          setTimeout(() => {
            this.progressVisible = false;
          }, 500);
          return;
        }
        this.form = {
          id: row.id,
          entities: response.data.entities,
          counter: response.data.counter
        };
        this.techPointDetectionDialogVisible = true;

        // 请求成功，将进度条设置为100%
        this.progressPercentage = 100;

        // 延迟关闭进度条，让用户看到100%的状态
        setTimeout(() => {
          this.progressVisible = false;
          this.activeStep++;
        }, 500);
      }).catch((err) => {
        // 清除定时器
        clearInterval(this.progressTimer);
        // 进度条跳转到100%
        this.progressPercentage = 100;
        // 延迟关闭弹窗
        setTimeout(() => {
          this.progressVisible = false;
        }, 500);
        this.$message.error(err.message);
      });
    },
  },
};
</script>

<style scoped lang="scss">
::v-deep .edit-form {
  max-height: 700px;
  overflow-y: auto;
}
</style>
