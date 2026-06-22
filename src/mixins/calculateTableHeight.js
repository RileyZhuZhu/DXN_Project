/**
 * @description：{ 动态计算表格高度 }
 * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date：{ 2025/12/18 }
 */
import { debounce } from '@/utils'

export default {
  data() {
    return {
      // 存储计算出的表格高度，初始值为0
      tableHeight: 0
    }
  },
  mounted() {
    // 组件挂载后立即计算表格高度
    this.getTableHeight()
    // 创建防抖函数
    // this.debouncedGetTableHeight = debounce(this.getTableHeight, 300)
    // 监听窗口大小变化事件，当窗口大小改变时重新计算表格高度
    window.addEventListener('resize', this.getTableHeight)
  },
  beforeDestroy() {
    // 组件销毁前移除事件监听，防止内存泄漏
    window.removeEventListener('resize', this.getTableHeight)
  },
  methods: {

    /**
     * 计算表格高度的方法
     * 该方法会根据页面可视区域高度减去其他元素（导航栏、操作区、标签页头部、分页等）的高度来计算表格高度
     * 确保表格能够自适应页面大小变化
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/18 }
     */
    getTableHeight() {
      // 使用$nextTick确保DOM更新完成后再计算高度
      this.$nextTick(_ => {
        // 获取页面可视区域高度
        const h = document.body.clientHeight || document.documentElement.clientHeight
        // 获取导航栏高度，如果找不到元素则默认为0
        const navbar = document.querySelector('.navbar').clientHeight || 0
        // 获取操作区高度，使用可选链操作符避免找不到元素时报错
        const actionElement = document.querySelector('#action')
        const action = actionElement ? (actionElement.clientHeight + 24) : 0
        // 获取ElementUI标签页头部高度，并增加15px的额外间距
        const elTabHeaderElement = document.querySelector('.el-tabs__header')
        const elTabHeader = elTabHeaderElement ? (elTabHeaderElement.clientHeight + 15) : 0

        // 获取搜索栏高度
        const searchMarginTop = elTabHeaderElement ? 6 : 2
        const searchElement = document.querySelector('#search')
        const search = searchElement ? (searchElement.clientHeight + searchMarginTop) : 0
        // 获取分页区域高度
        const pagination = document.querySelector('#pagination')?.clientHeight || 0
        const breadcrumb = document.querySelector('#breadcrumb-container')?.clientHeight || 0
        // 获取表格父元素及其padding值
        let parentPaddingTop = 0, parentPaddingBottom = 0
        const tableElement = this.$refs.table || document.querySelector('.el-table')
        if (tableElement && tableElement.parentElement) {
          const parentElement = tableElement.parentElement
          const parentStyles = window.getComputedStyle(parentElement)
          parentPaddingTop = parseFloat(parentStyles.paddingTop) || 0
          parentPaddingBottom = parseFloat(parentStyles.paddingBottom) || 0
        }
        // console.log(h,navbar,elTabHeader,pagination,breadcrumb,action,search,parentPaddingTop,parentPaddingBottom);
        // 计算表格高度：总高度减去其他元素高度，减去父元素padding，再减去60px的预留空间
        const height = h - navbar - elTabHeader - pagination - breadcrumb - action - search - parentPaddingTop - parentPaddingBottom - 60
        // 设置表格高度，确保最小高度为300px
        this.tableHeight = height > 300 ? height : 300
        // console.log(this.tableHeight,'123');
      })
    }
  },
}
