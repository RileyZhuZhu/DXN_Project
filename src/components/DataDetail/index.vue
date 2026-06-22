<template>
  <el-dialog
    title="详情"
    :visible="dialogVisible"
    width="800px"
    center
    top="5vh"
    @close="$emit('close')"
    class="data-detail-dialog"
  >
    <el-form
      :model="form"
      label-width="110px"
      class="detail-form"
      label-suffix="："
    >
      <!-- 通用字段：标题 -->
      <!--      <el-form-item label="标题">
              <el-input v-model="form.title"></el-input>
            </el-form-item>-->

      <!-- 动态渲染不同类型的表单项 -->
      <template v-for="(field, index) in typeFields">
        <el-form-item
          :key="index"
          :label="field.label"
        >
          <!-- 根据字段类型渲染不同的表单组件 -->
          <el-input
            v-if="field.type === 'input'"
            v-model="form[field.model]"
            disabled
          />
          <el-input
            v-else-if="field.type === 'textarea'"
            type="textarea"
            :rows="5"
            v-model="form[field.model]"
            disabled
          />
          <el-table
            v-else-if="field.type === 'table'"
            :data="form[field.model] || []"
            border
            style="width: 100%"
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
              </template>
            </el-table-column>
          </el-table>
          <span v-else>
            {{ form[field.model] }}
          </span>
        </el-form-item>
      </template>

      <!--      &lt;!&ndash; 通用字段：内容摘要 &ndash;&gt;
            <el-form-item label="内容摘要">
              <el-input
                type="textarea"
                :rows="6"
                v-model="form.summary"
              ></el-input>
            </el-form-item>-->
    </el-form>
    <div
      slot="footer"
      class="dialog-footer"
    >
      <el-button
        type="info"
        @click="$emit('close')"
      >关 闭
      </el-button>
    </div>
  </el-dialog>
</template>

<script>
// 数据类型对应的表单字段配置
const TYPE_FIELDS_CONFIG = {
  // 数据库管理
  database: [
    { label: "标题", model: "title", type: "input" },
    { label: "类型", model: "dbType", type: "input" },
    { label: "创建时间", model: "year", type: "input" },
    { label: "发明人/作者", model: "authorsValue", type: "input" },
    { label: "出处", model: "publisher", type: "input" },
    { label: "内容摘要", model: "abstractContent", type: "textarea" }
  ],
  // 文献数据
  literature: [
    { label: "标题", model: "title", type: "input" },
    { label: "作者", model: "authorsValue", type: "input" },
    { label: "文献出处", model: "publisher", type: "input" },
    { label: "关键词", model: "keywordsValue", type: "textarea" },
    { label: "发表时间", model: "year", type: "input" },
    { label: "内容摘要", model: "abstractContent", type: "textarea" }
  ],
  // 专利数据
  patent: [
    { label: "标题", model: "title", type: "input" },
    { label: "发明人", model: "authorsValue", type: "input" },
    { label: "领域", model: "studyFieldValue", type: "input" },
    { label: "相关网址", model: "urlValue", type: "textarea" },
    { label: "发表时间", model: "year", type: "input" },
    { label: "内容摘要", model: "abstractContent", type: "textarea" }
  ],
  // 定向能项目数据
  directedEnergy: [
    { label: "项目名称", model: "projectName", type: "input" },
    { label: "项目类型", model: "projectTypeValue", type: "input" },
    { label: "当前研发阶段", model: "developPhaseValue", type: "input" },
    { label: "项目负责人", model: "projectManager", type: "input" },
    { label: "所属国家", model: "countryValue", type: "input" },
    { label: "项目时间", model: "projectTime", type: "input" },
    { label: "项目机构", model: "projectOrg", type: "input" },
    { label: "项目目标", model: "projectGoal", type: "textarea" },
    { label: "项目资料", model: "projectFiles", type: "table" },
  ]
};

export default {
  name: "DataDetail",
  props: {
    detailDialogVisible: {
      type: Boolean,
      default: false
    },
    form: {
      type: Object,
      default: () => ({})
    },
    type: {
      type: String,
      default: "",
      validator: value => ["database", "literature", "patent", "directedEnergy", ""].includes(value)
    }
  },
  computed: {
    dialogVisible: {
      get() {
        return this.detailDialogVisible;
      },
      set(val) {
        if (!val) {
          this.$emit("close");
        }
      }
    },
    // 根据类型获取对应的表单字段配置
    typeFields() {
      return TYPE_FIELDS_CONFIG[this.type] || [];
    }
  },
  methods: {
    /**
     * @description { 下载文件 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/5 }
     * @param { Object } row - 当前行数据
     * @return { Null }
     */
    downloadFile(row) {
      // 调用父组件定向能项目研发下载文件
      this.$emit("downloadFile", row);
    }
  },
};
</script>

<style scoped lang="scss">
::v-deep .detail-form {
  max-height: 700px;
  overflow-y: auto;
}
</style>
