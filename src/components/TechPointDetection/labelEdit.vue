<template>
  <el-dialog
    title="标注编辑"
    :visible="dialogVisible"
    width="900px"
    center
    top="5vh"
    append-to-body
    @close="$emit('close')"
  >
    <div class="annotation-column">
      <div class="column-title">技术识别：人</div>
      <div class="item-list">
        <div
          v-for="(item, index) in initData('人名')"
          :key="index"
          class="annotation-item"
        >
          <span class="item-text">{{ item.text }}
            <span
              style="color: red;"
              v-if="item.edit"
            >（改）</span>
          </span>
          <el-button
            size="mini"
            type="text"
            class="adjust-btn"
            @click="handleAdjustData(item)"
          >调整
          </el-button>
        </div>
      </div>
    </div>

    <div class="annotation-column">
      <div class="column-title">技术识别：机构</div>
      <div class="item-list">
        <div
          v-for="(item, index) in initData('机构')"
          :key="index"
          class="annotation-item"
        >
          <span class="item-text">{{ item.text }}<span
            style="color: red;"
            v-if="item.edit"
          >（改）</span>
          </span>
          <el-button
            size="mini"
            type="text"
            class="adjust-btn"
            @click="handleAdjustData(item)"
          >调整
          </el-button>
        </div>
      </div>
    </div>

    <div class="annotation-column">
      <div class="column-title">技术识别：技术点</div>
      <div class="item-list">
        <div
          v-for="(item, index) in initData('技术点')"
          :key="index"
          class="annotation-item"
        >
          <span class="item-text">{{ item.text }}<span
            style="color: red;"
            v-if="item.edit"
          >（改）</span>
          </span>
          <el-button
            size="mini"
            type="text"
            class="adjust-btn"
            @click="handleAdjustData(item)"
          >调整
          </el-button>
        </div>
      </div>
    </div>
    <div
      slot="footer"
      class="dialog-footer"
    >
      <el-button @click="$emit('close')">关 闭</el-button>
      <!--      <el-button type="primary" @click="handleLabelEdit">标注编辑</el-button>-->
    </div>

    <!-- 全局弹出框 -->
    <transition name="popover-fade">
      <div
        v-if="currentItem"
        class="global-popover"
        :style="popoverStyle"
      >
        <el-radio-group
          v-model="tempType"
          @input="(val)=>handleRadioChange(val,currentItem)"
        >
          <el-radio label="人名">人</el-radio>
          <el-radio label="机构" style="margin: 8px 0;display: block">机构
          </el-radio>
          <el-radio label="技术点">技术点</el-radio>
        </el-radio-group>
      </div>
    </transition>
  </el-dialog>
</template>

<script>
export default {
  name: "labelEdit",
  props: {
    labelEditDialogVisible: {
      type: Boolean,
      default: false
    },
    detectionList: {
      type: Array,
      default: () => ([])
    }
  },
  computed: {
    dialogVisible: {
      get() {
        return this.labelEditDialogVisible;
      },
      set(val) {
        if (!val) {
          this.$emit('close');
        }
      }
    }
  },
  data() {
    return {
      // 当前选中的项目
      currentItem: null,
      // 弹出框位置
      popoverStyle: {
        position: 'absolute',
        top: '0',
        left: '0',
        padding: '10px',
        width: '100px',
        backgroundColor: '#fff',
        border: '1px solid #ebeef5',
        borderRadius: '4px',
        boxShadow: '0 2px 12px 0 rgba(0,0,0,.1)',
        zIndex: 2000
      },
      // 临时存储选中的类型，等待接口调用成功后再更新
      tempType: ''
    }
  },
  watch: {
    labelEditDialogVisible: {
      deep: true,
      handler(newValue, oldValue) {
        if (newValue) {
          this.initData()
          // 添加点击事件监听器
          this.$nextTick(() => {
            document.addEventListener('click', this.handleClickOutside)
          })
        } else {
          // 移除点击事件监听器
          document.removeEventListener('click', this.handleClickOutside)
        }
      }
    }

  },
  methods: {
    /**
     * @description: { 点击外部关闭弹出框 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/24 }
     * @param: { Event } event - 点击事件
     * @return: {  }
     */
    handleClickOutside(event) {
      // 检查点击是否在弹出框内部
      const clickedInsidePopover = event.target.closest('.global-popover')
      const clickedOnButton = event.target.closest('.adjust-btn')

      // 如果点击不在弹出框内也不在按钮上，则关闭弹出框
      if (!clickedInsidePopover && !clickedOnButton) {
        this.currentItem = null
      }
    },
    /**
     * @description: { 初始化数据 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param: {  }
     * @return: {  }
     */
    initData(type) {
      return this.detectionList.filter(item => item.type === type)
    },

    /**
     * @description: {  }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/23 }
     * @param: { val } 单选框的值
     * @param: { item } 选中行数据
     * @return: {  }
     */
    handleRadioChange(val, item) {
      // 关闭弹出框
      this.currentItem = null
      this.$emit("editLabel", val, item)
    },
    /**
     * @description: { 恢复 tempType 的值 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/24 }
     * @param: { String } type - 要恢复的类型值
     * @return: {  }
     */
    revertTempType(type) {
      this.tempType = type
    },

    /**
     * @description: { 调整技术识别类型 }
     * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date: { 2025/12/24 }
     * @param: { Object } row - 当前行数据
     * @return: {  }
     */
    handleAdjustData(row) {
      // 如果点击的是同一个按钮，则切换显示状态
      if (this.currentItem === row) {
        this.currentItem = null
      } else {
        // 否则显示新的弹出框，并计算位置
        this.currentItem = row
        // 初始化 tempType 为当前项的类型
        this.tempType = row.type
        this.$nextTick(() => {
          // 获取点击的按钮元素
          const button = event.target
          // 获取对话框主体元素
          const dialogBody = button.closest('.el-dialog__body')
          // 获取按钮相对于对话框主体的位置
          const buttonRect = button.getBoundingClientRect()
          const dialogBodyRect = dialogBody.getBoundingClientRect()

          // 计算弹出框位置
          const left = buttonRect.left - dialogBodyRect.left + buttonRect.width / 2
          const top = buttonRect.bottom - dialogBodyRect.top + 55

          // 更新弹出框位置
          this.popoverStyle = {
            ...this.popoverStyle,
            left: `${ left }px`,
            top: `${ top }px`
          }
        })
      }
    }

  },
  beforeDestroy() {
    // 组件销毁前移除事件监听器
    document.removeEventListener('click', this.handleClickOutside)
  }
}
</script>

<style
  scoped
  lang="scss"
>
::v-deep .el-dialog__body {
  display: flex;
  gap: 15px;
  min-height: 500px;
  overflow-y: auto;

  .annotation-column {
    flex: 1;
    border: 1px solid #e6e6e6;
    border-radius: 4px;

    .column-title {
      padding: 8px 15px;
      background: #f5f5f5;
      border-bottom: 1px solid #e6e6e6;
      font-size: 14px;
      font-weight: 500;
    }

    /* 列表项样式 */
    .item-list {
      padding: 10px;
    }

    .annotation-item {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 6px 0;
      border-bottom: 1px dashed #e6e6e6;
    }

    .item-text {
      font-size: 14px;
      color: #333;
    }

    .adjust-btn {
      padding: 0;
    }

    input[aria-hidden="true"] {
      display: none !important;
    }

    .el-radio:focus:not(.is-focus):not(:active):not(.is-disabled) .el-radio__inner {
      box-shadow: none !important;
    }

    .popover-fade-enter-active, .popover-fade-leave-active {
      transition: all 0.4s ease;
    }

    .popover-fade-enter, .popover-fade-leave-to {
      opacity: 0;
      transform: translateY(-10px);
    }
  }
}
</style>
