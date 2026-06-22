<template>
  <div class="app-container">
    <div id="search">
      <!-- 使用Element UI的表单组件，设置为行内显示 -->
      <el-form
        :model="searchForm"
        :inline="true"
        label-suffix="："
      >
        <!-- 标题搜索输入框 -->
        <el-form-item label="项目名称">
          <el-input
            v-model="searchForm.projectName"
            placeholder="请输入项目名称"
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
          <!-- 批量下载按钮：下载选中的数据 -->
          <el-button
            type="primary"
            @click="handleBatchDownload(selectedTableData)"
          >批量下载
          </el-button>
          <!-- 数据读取按钮：从数据库读取数据 -->
          <el-button
            type="primary"
            @click="openSearchDialog"
          >数据检索
          </el-button>
          <el-button
            type="primary"
            @click="edit({},'add')"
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
    <!-- 数据检索弹窗-->
    <combine-search
      :searchDialogVisible="searchFormDialogVisible"
      :searchForm="searchForm"
      :type="'directedEnergy'"
      @close="closeSearchDialog"
      @search="handleCombineSearch"
      @reset="handleReset"
    ></combine-search>
    <!--详情弹窗-->
    <data-detail
      :form="form"
      :detail-dialog-visible="detailDialogVisible"
      @close="detailDialogVisible = false"
      :type="'directedEnergy'"
      @downloadFile="downloadFile"
    ></data-detail>
    <!-- 2025/12/29 ʟɪ ᴢʜɪ ᴛᴏɴɢ 新增编辑弹窗 -->
    <el-dialog
      :title="editDialogTitle"
      :visible="editDialogVisible"
      width="840px"
      center
      top="5vh"
      @close="closeDialog"
    >
      <el-form
        class="edit-form"
        ref="editForm"
        :rules="editFormRules"
        :model="editForm"
        label-width="125px"
        label-suffix="："
      >
        <el-form-item
          label="项目名称"
          prop="projectName"
        >
          <el-input
            v-model="editForm.projectName"
            placeholder="请输入项目名称"
          ></el-input>
        </el-form-item>
        <el-form-item
          label="项目类型"
          prop="projectType"
        >
          <el-select
            v-model="editForm.projectType"
            placeholder="请选择项目类型"
            style="width: 100%;"
          >
            <el-option
              v-for="item in projectTypeOptions"
              :key="item.id"
              :label="item.value"
              :value="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item
          label="当前研发阶段"
          prop="developPhase"
        >
          <el-select
            v-model="editForm.developPhase"
            placeholder="请选择当前研发阶段"
            style="width: 100%;"
          >
            <el-option
              v-for="item in developPhaseOptions"
              :key="item.id"
              :label="item.value"
              :value="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item
          label="项目负责人"
          prop="projectManager"
        >
          <el-input
            v-model="editForm.projectManager"
            placeholder="请输入项目负责人"
          ></el-input>
        </el-form-item>
        <el-form-item
          label="所属国家"
          prop="country"
        >
          <el-select
            v-model="editForm.country"
            placeholder="请选择所属国家"
            style="width: 100%;"
          >
            <el-option
              v-for="item in countryOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item
          label="项目时间"
          prop="projectTime"
        >
          <el-date-picker
            v-model="editForm.projectTime"
            type="date"
            placeholder="请选择项目时间"
            value-format="yyyy-MM-dd"
            style="width: 100%;"
          >
          </el-date-picker>
        </el-form-item>
        <el-form-item
          label="项目机构"
          prop="projectOrg"
        >
          <el-input
            v-model="editForm.projectOrg"
            placeholder="请输入项目机构"
          ></el-input>
        </el-form-item>
        <el-form-item
          label="项目目标"
          prop="projectGoal"
        >
          <el-input
            v-model="editForm.projectGoal"
            placeholder="请输入项目目标"
            type="textarea"
            :rows="3"
          ></el-input>
        </el-form-item>
        <el-form-item
          label="项目资料"
        >
          <el-upload
            ref="elUpload"
            class="upload-demo"
            action="customize"
            multiple
            :accept="allowedTypes"
            :file-list="fileList"
            :auto-upload="false"
            :on-change="handleFileChange"
            :on-remove="handleFileRemove"
            :show-file-list="true"
          >
            <el-button type="primary">上传文件</el-button>
            <div
              slot="tip"
              style="color: #D9001B;font-size: 12px;height: 20px;"
            >提示：支持.docx/.doc/.ppt/.xlsx/.pdf/.jpg/.png文件
            </div>
          </el-upload>

          <el-table
            v-if="actionType === 'edit'"
            :data="editForm.projectFiles"
            border
            style="width: 100%;margin-top: 10px;"
            size="mini"
          >
            <el-table-column
              type="index"
              label="序号"
              align="center"
              width="55"
            />
            <el-table-column
              prop="fileName"
              label="文件名称"
              align="center"
            />
            <el-table-column
              label="操作"
              width="180"
              align="center"
            >
              <template slot-scope="scope">
                <el-button
                  type="text"
                  @click.native.stop="downloadFile(scope.row)"
                >下载
                </el-button>
                <el-button
                  type="text"
                  class="danger-text"
                  @click.native.stop="handleDeleteFile(scope.row)"
                >删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-form-item>
      </el-form>
      <div
        slot="footer"
        class="dialog-footer"
      >
        <el-button @click="closeDialog">取消</el-button>
        <el-button
          type="primary"
          @click="submit"
        >确定
        </el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import Table from "@/components/Table/index.vue";
import CombineSearch from "@/components/CombineSearch/index.vue";
import DataDetail from "@/components/DataDetail/index.vue";
import { downloadFromApi, downloadLocalFile } from "@/utils/download";
import { addProject, batchDeleteProject, downloadFile, exportProject, getEnumOptions, getProject, updateProject } from "@/api/directedEnergyProject";
import { mapActions, mapState } from "vuex";
import { countryInfo } from "@/api/equip";

export default {
  name: "index",
  components: {
    DataDetail,
    Table, CombineSearch
  },

  data() {
    return {
      // 权限相关
      menuCode: "",
      authorType: "",
      roleAuth: "",
      // 允许上传的文件类型
      allowedTypes: ".docx,.doc,.ppt,.xlsx,.pdf,.jpg,.jpeg,.png",
      // 查询表单
      searchForm: {},
      searchFormDialogVisible: false,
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
          prop: "projectName",
          label: "项目名称",
        },
        {
          prop: "projectTypeValue",
          label: "项目类型",
        },
        {
          prop: "developPhaseValue",
          label: "当前研发阶段",
        },
        {
          prop: "projectManager",
          label: "项目负责人",
        },
        {
          prop: "countryValue",
          label: "所属国家",
        },
        {
          prop: "projectOrg",
          label: "项目机构",
        },
        {
          prop: "projectTime",
          label: "项目时间",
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
              text: "编辑",
              show: () => this.isShow,
              callback: row => {
                this.edit(row, "edit");
              }
            },
            {
              text: "下载",
              callback: row => {
                this.handleBatchDownload([row]);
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
      // 详情弹窗
      detailDialogVisible: false,
      // 详情表单
      form: {},
      // 新增编辑表单
      editDialogTitle: "",
      editDialogVisible: false,
      editForm: {},
      editFormRules: {
        projectName: [
          { required: true, message: "请输入项目名称", trigger: "blur" },
          { min: 1, max: 50, message: "长度在 1 到 50 个字符", trigger: "blur" },
          { pattern: /^[a-zA-Z0-9\u4e00-\u9fa5]+$/, message: "只能输入字母、中文或数字", trigger: "blur" }
        ],
        projectType: [
          { required: true, message: "请选择项目类型", trigger: "change" }
        ],
        developPhase: [
          { required: true, message: "请选择当前研发阶段", trigger: "change" }
        ],
        projectManager: [
          { required: true, message: "请输入项目负责人", trigger: "blur" },
          { min: 1, max: 30, message: "长度在 1 到 30 个字符", trigger: "blur" },
          { pattern: /^[a-zA-Z\u4e00-\u9fa5]+$/, message: "只能输入字母或中文", trigger: "blur" }
        ],
        projectTime: [
          { required: true, message: "请选择项目时间", trigger: "change" }
        ],
        country: [
          { required: true, message: "请选择所属国家", trigger: "change" }
        ],
        projectOrg: [
          { required: true, message: "请输入项目机构", trigger: "blur" }
        ],
        projectGoal: [
          { max: 500, message: "最多输入500个字符", trigger: "blur" }
        ],
     /*   files: [
          {
            validator: (rule, value, callback) => {
              // 如果是编辑模式且已有文件，则不需要上传新文件
              if (this.actionType === "edit" && this.editForm.projectFiles && this.editForm.projectFiles.length > 0) {
                callback();
              } else {
                // 否则检查是否有文件上传
                if (!value || (Array.isArray(value) && value.length === 0)) {
                  callback(new Error("请选择上传文件"));
                } else {
                  callback();
                }
              }
            },
            trigger: "change"
          }
        ]*/
      },
      fileList: [], // 导入文件
      actionType: "", // 操作类型 add-新增 edit-编辑
    };
  },
  watch: {
    /**
     * @description: { 监听文件上传列表  如果fileList.length > 0  清除表单验证规则提示 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/29 }
     * @param: { Null }
     * @return: { Null }
     */
   /* "fileList":
      {
        deep: true,
        handler(newVal, oldVal) {
          if (newVal.length) {
            this.$refs["editForm"].clearValidate(["files"]);
          }
        }
      }*/
  },
  computed: {
    ...mapState("dict", ["projectTypeOptions", "developPhaseOptions", "countryOptions"]),
    isShow() {
      return (this.roleAuth == "管理员" && this.menuCode == "") || (this.menuCode == "directedEnergy" && this.authorType == "2");
    }
  },
  created() {
    if (window.localStorage.getItem("roleAuth") == "其他") {
      this.menuCode = window.localStorage.getItem("directedEnergyMenuCode");
      this.authorType = window.localStorage.getItem("directedEnergyAuthorType");
      this.roleAuth = window.localStorage.getItem("roleAuth");
    } else if (window.localStorage.getItem("roleAuth") == "管理员") {
      this.roleAuth = window.localStorage.getItem("roleAuth");
    }
  },
  mounted() {
    this.getTableData();
  },
  methods: {
    ...mapActions("dict", ["setStateData"]),

    /**
     * @description: { 查询功能 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/29 }
     * @param: {  }
     * @return: {  }
     */
    handleSearch() {
      this.pageParams = { pageNum: 1, pageSize: 15 };
      this.getTableData();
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
     * @description 获取表格数据
     * @author ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date 2025/12/29
     * @param {}
     * @return {}
     */
    async getTableData() {
      const params = { ...this.searchForm, ...this.pageParams };
      const response = await getProject(params);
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
     * @date: 2025/12/29
     * @param: {Array-选中集合}
     * @return: {无}
     */
    handleSelectionChange(multipleSelection) {
      this.selectedTableData = [...multipleSelection];
    },
    /**
     * @description: 批量删除功能
     * @author: ʟɪ ᴢʜɪ ᴛᴏɴɢ
     * @date: 2025/12/29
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
        const response = await batchDeleteProject({ ids });
        if (response.code !== 200) return this.$message.error(response.message);
        this.$message.success(response.message);
        this.getTableData();
      }).catch(_ => {
        this.$message.info("已取消删除");
      });
    },

    /**
     * @description: { 数据检索-关闭弹窗 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/29 }
     * @param: {  }
     * @return: {  }
     */
    closeSearchDialog() {
      this.searchFormDialogVisible = false;
    },

    /**
     * @description: { 数据检索-打开弹窗 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/29 }
     * @param: {  }
     * @return: {  }
     */
    openSearchDialog() {
      this.searchFormDialogVisible = true;
    },

    /**
     * @description: { 组合检索 - 查询 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/29 }
     * @param: {  }
     * @return: {  }
     */
    handleCombineSearch() {
      this.pageParams = { pageNum: 1, pageSize: 15 };
      this.getTableData();
      this.closeSearchDialog();
    },

    /**
     * @description：{ 查看详情弹窗打开 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/29 }
     * @param：{ Object } row - 当前行的详细信息
     */
    handleDetail(row) {
      this.form = { ...row };
      this.detailDialogVisible = true;
    },

    /**
     * @description { 批量下载 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/6 }
     * @param { Array } arr-选中数据数组
     * @return { Null }
     */
    handleBatchDownload(arr) {
      if (!arr.length) {
        this.$message.warning("请至少选择一条数据");
        return;
      }
      this.$confirm("是否确认下载数据?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(async _ => {
        const ids = arr.map(item => item.id);
        downloadFromApi(exportProject({ ids }), "定向能项目研发数据.doc", "application/msword");
      }).catch(_ => {
        this.$message.info("已取消下载");
      });
    },

    /**
     * @description: { 下载文件 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/30 }
     * @param: { Object } row - 当前行数据
     * @return: { Null }
     */
    downloadFile(row) {
      // 根据文件扩展名获取对应的MIME类型
      const getMimeType = () => {
        const mimeTypes = {
          ".doc": "application/msword",
          ".docx": "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
          ".ppt": "application/vnd.ms-powerpoint",
          ".pptx": "application/vnd.openxmlformats-officedocument.presentationml.presentation",
          ".xls": "application/vnd.ms-excel",
          ".xlsx": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
          ".pdf": "application/pdf",
          ".jpg": "image/jpeg",
          ".jpeg": "image/jpeg",
          ".png": "image/png"
        };
        return mimeTypes[row.type] || "application/octet-stream";
      };

      const mimeType = getMimeType(row.fileName);
      downloadFromApi(downloadFile({ fileId: row.id }), `${ row.fileName }`, mimeType);
    },

    /**
     * @description: { 查看、编辑-打开弹窗 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/29 }
     * @param: {  }
     * @return: {  }
     */
    edit(row, type) {
      this.editDialogVisible = true;
      this.editDialogTitle = type == "add" ? "新增" : "编辑";
      this.actionType = type;
      // 深拷贝数据，特别是对 projectFiles 数组进行深拷贝，避免删除操作影响原始数据
      this.editForm = {
        ...row,
        projectFiles: row.projectFiles ? JSON.parse(JSON.stringify(row.projectFiles)) : []
      };
    },

    /**
     * @description: { 关闭弹窗 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/29 }
     * @param: { Null }
     * @return: { Null }
     */
    closeDialog() {
      this.resetForm("editForm");
      this.editForm = {};
      this.fileList = [];
      this.editDialogVisible = false;
    },

    // 文件列表的change事件
    handleFileChange(file, fileList) {
      // 获取允许的文件类型数组（从data中的allowedTypes转换）
      const allowedTypesArray = this.allowedTypes.split(",");

      // 获取文件扩展名
      const fileName = file.name;
      const fileExtension = fileName.substring(fileName.lastIndexOf(".")).toLowerCase();
      // 检查是否已存在相同名称的文件
      // 使用fileList参数而不是this.fileList，避免在同时上传多个文件时出现误判
      const isDuplicate = fileList.some(existingFile => existingFile.name === fileName && existingFile.uid !== file.uid);
      if (isDuplicate) {
        this.$message.error(`文件 "${ fileName }" 已存在，请勿上传重复文件`);
        // 从文件列表中移除重复文件
        const index = fileList.findIndex(item => item.uid === file.uid);
        if (index > -1) {
          fileList.splice(index, 1);
        }
        return;
      }

      // 验证文件类型
      if (!allowedTypesArray.includes(fileExtension)) {
        this.$message.error(`不支持的文件类型: ${ fileExtension }，请上传.docx/.doc/.ppt/.xlsx/.pdf/.jpg/.jpeg/.png格式的文件`);
        // 从文件列表中移除不支持的文件
        const index = fileList.findIndex(item => item.uid === file.uid);
        if (index > -1) {
          fileList.splice(index, 1);
        }
        return;
      }

      this.fileList = fileList;
      this.editForm = { ...this.editForm, files: this.fileList.map(item => item.raw) };
    },

    // 2026/1/6, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 文件列表移除事件
    handleFileRemove(file, fileList) {
      this.fileList = fileList;
      this.editForm = { ...this.editForm, files: this.fileList.map(item => item.raw) };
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
     * @description { 删除文件列表中的文件 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/6 }
     * @param { Object } row-当前文件列表行数据
     * @return { Null }
     */
    handleDeleteFile(row) {
      const index = this.editForm.projectFiles.findIndex(item => item.id === row.id);
      // 添加检查，确保只在找到匹配项时才删除
      if (index !== -1) {
        this.editForm.projectFiles.splice(index, 1);
      }
    },

    /**
     * @description: { 提交 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/29 }
     * @param: { Null }
     * @return: { Null }
     */
    submit() {
      // 如果projectFiles长度大于0，则删除files表单校验
    /*  if (this.editForm.projectFiles && this.editForm.projectFiles.length > 0) {
        this.$refs.editForm.clearValidate(["files"]);
      }*/

      this.$refs.editForm.validate(async valid => {
        if (valid) {
          // this.editForm = { ...this.editForm, projectType: 1, developPhase: 1, country: 2018 }
          // 创建FormData对象
          const formData = new FormData();

          // 将表单数据添加到FormData
          Object.keys(this.editForm).forEach(key => {
            if (key === "files") {
              // 处理文件数组，统一使用projectFiles作为后端接收的字段名
              if (Array.isArray(this.editForm[key])) {
                this.editForm[key].forEach((file, index) => {
                  if (file) {
                    formData.append(`projectFiles[${ (this.editForm.projectFiles ? this.editForm.projectFiles.length : 0) + index }].file`, file);
                  }
                });
              }
            } else if (this.editForm[key] !== null && this.editForm[key] !== undefined) {
              // 处理普通字段，包括projectFiles对象数组
              if (key === "projectFiles" && Array.isArray(this.editForm[key])) {
                // 如果是projectFiles数组，则序列化每个对象
                this.editForm[key].forEach((item, index) => {
                  if (item) {
                    // 为每个字段创建formData条目
                    formData.append(`projectFiles[${ index }].id`, item.id);
                  }
                });
              } else {
                // 普通字段直接添加
                formData.append(key, this.editForm[key]);
              }
            }
          });
          // 根据操作类型调用不同的API
          const apiMethod = this.actionType === "add" ? addProject : updateProject;
          const response = await apiMethod(formData);
          if (response.code !== 200) return this.$message.error(response.message);
          // 处理响应结果
          this.$message.success(response.message);
          this.closeDialog();
          this.getTableData();
        } else {
          console.error("error submit");
        }
      });
    },
  },
};
</script>

<style
  scoped
  lang="scss"
>
::v-deep .el-dialog__body {
  max-height: 700px;
  overflow-y: auto;
}

.danger-text {
  color: #F56C6C;

  &:hover {
    color: #f78989;
  }
}


</style>
