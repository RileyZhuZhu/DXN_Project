<template>
  <el-dialog
    title="数据检索"
    :visible="dialogVisible"
    width="600px"
    center
    top="5vh"
    @close="$emit('close')"
  >
    <el-form
      :model="searchForm"
      label-position="top"
      label-suffix="："
      class="search-form"
    >
      <template v-if="type === 'literature'">
        <el-form-item label="标题">
          <el-input
            v-model="searchForm.title"
            placeholder="请输入标题"
          ></el-input>
        </el-form-item>
        <el-form-item label="作者">
          <el-input
            v-model="searchForm.authors"
            placeholder="请输入作者"
          ></el-input>
        </el-form-item>
        <el-form-item label="文献出处">
          <el-select
            v-model="searchForm.publishers"
            placeholder="请选择文献出处"
            style="width: 100%;"
            multiple
            clearable
          >
            <el-option
              style="max-width: 560px"
              v-for="item in publishersOptions"
              :key="item"
              :label="item"
              :value="item"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="关键词">
          <el-input
            v-model="searchForm.keywords"
            placeholder="请输入关键词"
          ></el-input>
        </el-form-item>
      </template>
      <template v-if="type === 'patent'">
        <el-form-item label="标题">
          <el-input
            v-model="searchForm.title"
            placeholder="请输入标题"
          ></el-input>
        </el-form-item>
        <el-form-item label="发明人">
          <el-input
            v-model="searchForm.authors"
            placeholder="请输入发明人"
          ></el-input>
        </el-form-item>
        <el-form-item label="起始时间">
          <el-date-picker
            v-model="searchForm.startTime"
            type="year"
            placeholder="请选择起始时间"
            style="width: 100%;"
            value-format="yyyy"
            :picker-options="startTimeOptions"
          >
          </el-date-picker>
        </el-form-item>
        <el-form-item label="终止时间">
          <el-date-picker
            v-model="searchForm.endTime"
            type="year"
            placeholder="请选择终止时间"
            style="width: 100%;"
            value-format="yyyy"
            :picker-options="endTimeOptions"
          >
          </el-date-picker>
        </el-form-item>
        <el-form-item label="领域">
          <el-input
            v-model="searchForm.studyField"
            placeholder="请输入领域"
          ></el-input>
        </el-form-item>
      </template>
      <template v-if="type === 'directedEnergy'">
        <el-form-item label="项目名称">
          <el-input
            v-model="searchForm.projectName"
            placeholder="请输入项目名称"
          ></el-input>
        </el-form-item>
        <el-form-item label="项目负责人">
          <el-input
            v-model="searchForm.projectManager"
            placeholder="请输入项目负责人"
          ></el-input>
        </el-form-item>
        <el-form-item label="项目时间">
          <el-date-picker
            v-model="searchForm.projectTime"
            type="date"
            placeholder="请选择项目时间"
            value-format="yyyy-MM-dd"
            style="width: 100%;"
          >
          </el-date-picker>
        </el-form-item>
        <el-form-item label="项目类型">
          <el-select
            v-model="searchForm.projectType"
            placeholder="请选择项目类型"
            style="width: 100%;"
            clearable
          >
            <el-option
              v-for="item in projectTypeOptions"
              :key="item.id"
              :label="item.value"
              :value="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="当前研发阶段">
          <el-select
            v-model="searchForm.developPhase"
            placeholder="请选择当前研发阶段"
            style="width: 100%;"
            clearable
          >
            <el-option
              v-for="item in developPhaseOptions"
              :key="item.id"
              :label="item.value"
              :value="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="国家">
          <el-select
            v-model="searchForm.country"
            placeholder="请选择国家"
            style="width: 100%;"
            clearable
          >
            <el-option
              v-for="item in countryOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
      </template>
    </el-form>
    <div
      slot="footer"
      class="dialog-footer"
    >
      <el-button @click="$emit('close')">取消检索</el-button>
      <el-button
        type="primary"
        @click="$emit('reset')"
      >重置
      </el-button>
      <el-button
        type="primary"
        @click="$emit('search')"
      >组合检索
      </el-button>
    </div>
  </el-dialog>
</template>

<script>
import { mapActions, mapState } from "vuex";
import { getPublishers } from "@/api/specialTopicIndex";

export default {
  name: "CombineSearch",
  props: {
    searchDialogVisible: {
      type: Boolean,
      default: false
    },
    searchForm: {
      type: Object,
      default: () => ({})
    },
    type: {
      type: String,
      default: ''
    }
  },
  computed: {
    ...mapState('dict', ['projectTypeOptions', 'developPhaseOptions', 'countryOptions']),
    // 2025/12/25, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 对话框打开关闭
    dialogVisible: {
      get() {
        return this.searchDialogVisible;
      },
      set(val) {
        if (!val) {
          this.$emit('close');
        }
      }
    },
    // 2025/12/25, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 起始时间不能大于终止时间设置
    startTimeOptions() {
      return {
        disabledDate: (time) => {
          if (this.searchForm.endTime) {
            // 如果选择了终止年份，则起始年份不能大于等于终止年份
            // 由于使用了 value-format="yyyy"，endTime 是字符串，需要转换为数字进行比较
            const endYear = parseInt(this.searchForm.endTime, 10);
            return time.getFullYear() >= endYear;
          }
          return false;
        }
      };
    },
    // 2025/12/25, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 终止年份不能小于起始年份设置
    endTimeOptions() {
      return {
        disabledDate: (time) => {
          if (this.searchForm.startTime) {
            // 如果选择了起始年份，则终止年份不能小于等于起始年份
            // 由于使用了 value-format="yyyy"，startTime 是字符串，需要转换为数字进行比较
            const startYear = parseInt(this.searchForm.startTime, 10);
            return time.getFullYear() <= startYear;
          }
          return false;
        }
      };
    }
  },
  watch: {
    dialogVisible: {
      handler(newValue, oldValue) {
        if (newValue && this.type === 'literature'){
          this.getPublishersOptions()
        }
      }
    }
  },
  data() {
    return {
      publishersOptions:[],
      tableData: []
    }
  },
  methods: {
    ...mapActions('dict', ['setStateData']),
    /**
     * @description { 获取出处下拉框数据 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/22 }
     * @param { Null }
     * @return { Null }
     */
    async getPublishersOptions(){
      const response = await getPublishers({type:this.type})
      if (response.code !== 200) {
        this.$message.error(response.message);
        return;
      }
      this.publishersOptions = response.obj
    }

  },
}
</script>

<style
  scoped
  lang="scss"
>
::v-deep .el-form--label-top .el-form-item {
  margin-bottom: 10px !important;
}

::v-deep .el-form--label-top .el-form-item__label {
  padding: 0 !important;
}

// 解决 el-option 和 el-tag 超出下拉框宽度的问题
::v-deep .el-select-dropdown {
  max-width: 100%;
}

::v-deep .el-select-dropdown__item {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

::v-deep .el-select__tags {
  flex-wrap: wrap;
}

::v-deep .el-tag {
  max-width: calc(100% - 30px);
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  padding-right: 30px !important;
  position: relative;
}

::v-deep .el-tag__close {
  position: absolute;
  right: 5px !important;
  top: 4px !important;
  display: inline-block !important;
}

</style>
