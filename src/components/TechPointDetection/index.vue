<template>
  <el-dialog
    title="技术点识别"
    :visible="dialogVisible"
    width="800px"
    center
    top="5vh"
    @close="$emit('close')"
  >
    <div class="point-container">
      <div class="point-body" v-if="isShow">
        <span class="person">{{ personData }}</span> 在
        <span class="org">{{ orgData }}</span> 参与研究
        <span class="tech">{{ techData }}</span>
      </div>
      <div class="empty-body" v-else>
        <span class="">暂无数据</span>
      </div>
      <div class="point-footer">
        本次匹配结果统计：
        <span class="total">{{ total }}</span>
        <span class="person mt">人：{{ statisticsData.Nh }} </span>
        <span class="org mt">机构：{{ statisticsData.Ni }}</span>
        <span class="tech mt">技术点：{{ statisticsData.Te }} </span>
      </div>
    </div>

    <div
      slot="footer"
      class="dialog-footer"
    >
      <el-button @click="$emit('close')">关 闭</el-button>
      <el-button
        type="primary"
        @click="handleLabelEdit"
        v-if="isShow"
      >标注编辑
      </el-button>
    </div>

    <label-edit
      ref="labelEdit"
      :labelEditDialogVisible="labelEditDialogVisible"
      :detectionList="detectionList"
      @close="labelEditDialogVisible=false"
      @editLabel="editLabel"
    >
    </label-edit>
  </el-dialog>
</template>

<script>
import LabelEdit from "./labelEdit.vue";
import axios from "axios";

export default {
  name: "TechPointDetection",
  components: {
    LabelEdit,
  },
  props: {
    techPointDetectionDialogVisible: {
      type: Boolean,
      default: false
    },
    form: {
      type: Object,
      default: () => ({})
    }
  },
  data() {
    return {
      // 数据列表
      // 数据列表
      detectionList: [],
      statisticsData: {},
      personList: [],
      orgList: [],
      techList: [],
      // 标注编辑弹窗
      labelEditDialogVisible: false,
    };
  },
  watch: {
    dialogVisible: {
      // deep: true,
      handler(newValue, oldValue) {
        if (newValue) {
          this.detectionList = this.form.entities;
          this.statisticsData = this.form.counter;
        }
      }
    },
  },
  computed: {
    dialogVisible: {
      get() {
        return this.techPointDetectionDialogVisible;
      },
      set(val) {
        if (!val) {
          this.$emit("close");
        }
      }
    },
    total() {
      return this.statisticsData.Ni + this.statisticsData.Nh + this.statisticsData.Te;
    },

    personData() {
      return this.getTextByType("人名");
    },
    orgData() {
      return this.getTextByType("机构");
    },
    techData() {
      return this.getTextByType("技术点");
    },
    isShow() {
      return this.detectionList.length > 0;
    }
  },
  methods: {

    // 通用方法：根据类型提取文本
    getTextByType(type) {
      return this.detectionList
        .filter(item => item.type === type)
        .map(item => item.text)
        .join("、");
    },

    /**
     * @description: { 标注编辑 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param: {  }
     * @return: {  }
     */
    handleLabelEdit() {
      this.labelEditDialogVisible = true;
    },
    /**
     * @description: { 标注编辑 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param: {  }
     * @return: {  }
     */
    editLabel(value, row) {
      const data = {
        "article_id": this.form.id,
        "entity_text": row.text,
        "new_type": value
      };
      axios({
        url: window.API_PYTHON_URL + "/graph/entity/update",
        method: "post",
        data: data
      }).then(response => {
        if (response.data.status !== 1) {
          this.$message.error(response.data.message);
          // 接口调用失败，通知 labelEdit 组件恢复 tempType 的值
          this.$refs.labelEdit && this.$refs.labelEdit.revertTempType(row.type);
          return;
        }
        this.$message.success("修改成功");
        // 接口调用成功后修改 detectionList 的值
        this.detectionList.forEach(item => {
          if (item.text === row.text) {
            item.type = value;
            // 添加修改状态 显示（改）
            item.edit = true;
          }
        });
      });
    },

  },
};
</script>

<style lang="scss">
// 修改loading的z-index，使其能够覆盖在dialog之上
.el-loading-mask {
  z-index: 9999 !important;
}

.el-loading-spinner {
  z-index: 9999 !important;
}
</style>

<style scoped lang="scss">
.point-container {
  height: 500px;
  font-size: 14px;
  .point-body {
    height: 470px;
    border-bottom: 1px solid #ccc;
    line-height: 30px;
    overflow-y: auto;
  }

  .empty-body {
    height: 470px;
    display: flex;
    align-items: center;
    justify-content: center;
  }

  .point-footer {
    height: 30px;
    line-height: 30px;
  }

  .person {
    color: #F59A23;
  }

  .org {
    color: #EC808D;
  }

  .tech {
    color: #02A7F0;
  }

  .total {
    font-weight: bold;
    margin-right: 10px;
  }

  .mt {
    margin-right: 10px;
  }
}
</style>
