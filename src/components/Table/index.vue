<template>
  <div class="table-box">
    <el-table
      ref="multipleTable"
      v-loading="loading"
      element-loading-background="rgba(0, 0, 0, 0.7)"
      :row-key="rowKey"
      :show-header="showHeader"
      :data="tableData"
      :height="computedHeight"
      :max-height="maxHeight"
      :summary-method="getSummaries"
      :show-summary="showSummary"
      :cell-style="cellStyle"
      :row-style="rowStyle"
      :cell-class-name="tableCellClassName"
      :header-cell-class-name="headerCellClassName"
      :span-method="arraySpanMethod"
      :empty-text="emptyText"
      :default-expand-all="defaultExpandAll"
      :expand-row-keys="expandRowKeys"
      :default-sort="defaultSort"
      :tooltip-effect="tooltipEffect"
      @selection-change="handleSelectionChange"
      @select="handleSelect"
      @select-all="handleSelectAll"
      @row-click="rowClick"
      @row-dblclick="rowDbClick"
      @row-contextmenu="rowContextmenu"
      @sort-change="sortChange"
      @filter-change="filterChange"
      @expand-change="expandChange"
      :border="border"
      size="mini"
      :highlight-current-row="highlightCurrentRow"
      :stripe="isStripe"
      :fit="fit"
      :lazy="lazy"
      :load="load"
      :tree-props="treeProps"
      class="public-table"
    >
      <slot name="expand" />
      <template
        v-for="(column, index) in columns"
        v-if="typeof column.show === 'function' ? column.show(scope.row, column, scope.$index) : column.show !== false"
      >
        <!-- 多选框 根据columns数据中的type进行判断 selectable设置多选框的禁用  -->
        <el-table-column
          v-if="column.type == 'selection'"
          :selectable="column.selectable"
          type="selection"
          :align="column.align"
          :width="column.width || '55px'"
          :reserve-selection="isReserve"
        ></el-table-column>
        <!-- 单选框 根据columns数据中的type进行判断 disabled设置多选框的禁用 -->
        <el-table-column
          v-else-if="column.type == 'radio'"
          :label="column.label"
          width="55"
          :align="column.align"
          :fixed="column.fixed"
        >
          <template v-slot="scope">
            <!-- 当单选框未被禁用时，点击会触发 handleRadioChange 事件
                  当单选框被禁用时，点击不会触发任何事件 -->
            <div @click.stop="!isDisabled(scope.row, column) && handleRadioChange($event,scope.row)">
              <el-radio
                :disabled="isDisabled(scope.row, column)"
                :label="scope.$index"
                v-model="radio"
              >{{ '' }}
              </el-radio>
            </div>
          </template>
        </el-table-column>
        <!-- 序号 -->
        <el-table-column
          v-else-if="column.type == 'index'"
          :label="column.label"
          type="index"
          :index="indexMethod"
          :align="column.align || 'center'"
          :width="column.width || '60px'"
        ></el-table-column>
        <!-- 正常列 -->
        <el-table-column
          v-else
          :prop="column.prop"
          :key="column.label || index"
          :label="column.label"
          :align="column.align || 'center'"
          :width="column.width || ''"
          :min-width="column.minWidth || ''"
          :fixed="column.fixed || false"
          :sortable="column.sortable || false"
          :sort-method="column.sortMethod"
          :sort-by="column.sortBy"
          :sort-orders="column.sortOrders || ['ascending', 'descending', null]"
          :resizable="column.resizable !== false"
          :show-overflow-tooltip="column.showTooltip || false"
          :filters="column.filters"
          :filter-placement="column.filterPlacement"
          :filter-multiple="column.filterMultiple !== false"
          :filter-method="column.filterMethod"
          :filtered-value="column.filteredValue"
          :class-name="column.className"
          :label-class-name="column.labelClassName"
        >
          <template v-slot:header="scope">
            <template v-if="column.headerSlot">
              <slot
                :name="column.prop + 'Header'"
                :column="scope.column"
                :index="scope.$index"
              ></slot>
            </template>
            <template v-else>
              {{ scope.column.label }}
            </template>
          </template>
          <template v-slot="scope">
            <!-- 自定义插槽，可以根据slot属性，单独设置列的展现形式 -->
            <template v-if="column.slot">
              <slot
                :name="column.prop"
                :row="scope.row"
                :column="scope.column"
                :$index="scope.$index"
              ></slot>
            </template>
            <!-- formatter渲染 -->
            <template v-else-if="column.formatter">
              <span v-html="column.formatter(scope.row, scope.column, scope.row[column.prop], scope.$index)"></span>
            </template>
            <!-- render渲染 -->
            <template v-else-if="column.render">
              <!-- render渲染自定义组件方式处理 -->
              <expand-dom
                :column="column"
                :row="scope.row"
                :render="column.render"
                :index="scope.$index"
              ></expand-dom>
            </template>
            <!-- 操作列 包含显示与隐藏、按钮禁用、按钮的type、图标、class、按钮的事件 -->
            <template v-else-if="column.actions">
              <template v-for="(button, i) in column.actions">
                <el-button
                  :key="'button_' + i"
                  :size="button.size || 'small'"
                  :type="button.type || 'primary'"
                  :icon="button.icon"
                  :class="button.class"
                  v-show="typeof button.show === 'function' ? button.show(scope.row, column, scope.$index) : button.show !== false"
                  :disabled="typeof button.disabled === 'function' ? button.disabled(scope.row, column, scope.$index) : !!button.disabled"
                  @click.stop="button.callback(scope.row, column, scope.$index)"
                  :plain="button.plain"
                  :round="button.round"
                  :circle="button.circle"
                  :loading="button.loading"
                >
                  <!-- 操作列按钮嵌入svg图标 -->
                  <template v-if="button.svgClass">
                    <svg-icon :icon-class="button.svgClass"></svg-icon>
                  </template>
                  <template>{{ button.text }}</template>
                </el-button>
              </template>
            </template>
            <!-- 不进行处理的列 -->
            <template v-else>
              <span>{{ scope.row[column.prop] }}</span>
            </template>
          </template>
        </el-table-column>
      </template>
    </el-table>
    <!-- 分页根据isNeedPagination进行判断 -->
    <div
      id="pagination"
      v-if="isNeedPagination"
    >
      <el-pagination
        background
        ref="pagination"
        :page-sizes="pageSizes"
        :page-size.sync="computedPageSize"
        :hide-on-single-page="isSinglePageHide"
        layout="total, sizes, prev, pager, next, jumper"
        :current-page.sync="computedCurrentPage"
        :total="total"
        :small="small"
        :pager-count="pagerCount"
        @current-change="currentChange"
        @size-change="sizeChange"
      />
    </div>
  </div>
</template>
<script>
import calculateTableHeight from "@/mixins/calculateTableHeight";

export default {
  name: 'Table',
  components: {
    // render列的自定义组件
    expandDom: {
      functional: true,
      props: {
        row: Object,
        render: Function,
        index: Number,
        column: {
          type: Object,
          default: null
        }
      },
      render: (h, ctx) => {
        const params = {
          row: ctx.props.row,
          index: ctx.props.index
        }
        if (ctx.props.column) params.column = ctx.props.column
        return ctx.props.render(h, params)
      }
    }
  },
  mixins: [calculateTableHeight],
  props: {
    // 表格高度
    height: {
      type: [String, Number],
      default: undefined
    },
    // key（唯一key值，和reserve-selection搭配使用）
    rowKey: {
      type: [Object, Function],
      default: () => ({})
    },
    // 多选框是否记住上一页数据(必须与row-key唯一值搭配使用)
    isReserve: {
      type: Boolean,
      default: false
    },
    sortable: {
      type: Boolean,
      default: false
    },
    // 单元格的 style 的回调方法
    cellStyle: {
      type: [Object, Function],
      default: () => ({})
    },
    // 单元格的 style 的回调方法
    rowStyle: {
      type: [Object, Function],
      default: () => ({})
    },
    // 分页size
    small: {
      type: Boolean,
      default: false
    },
    pagerCount: {
      type: Number,
      default: 7
    },
    // 是否显示表头
    showHeader: {
      type: Boolean,
      default: true
    },
    // 是否显示合计
    showSummary: {
      type: Boolean,
      default: false
    },
    // 是否要高亮当前行
    highlightCurrentRow: {
      type: Boolean,
      default: false
    },
    // 自定义的合计计算方法
    getSummaries: {
      type: Function,
      default: () => {
      }
    },
    // 获取表格行列索引值
    tableCellClassName: {
      type: Function,
      default: () => {
      }
    },
    // 合并行或列
    arraySpanMethod: {
      type: Function,
      default: () => {
      }
    },
    // 是否select需要特殊判断
    selectable: {
      type: Function,
      default: () => {
        return true
      }
    },
    // 默认是否选中第一列
    isSetCurrentRow: {
      type: Boolean,
      default: false
    },
    // 是否需要分页
    isNeedPagination: {
      type: Boolean,
      default: true
    },
    // 是否单页隐藏，默认为true
    isSinglePageHide: {
      type: Boolean,
      default: false
    },
    // 当前页页码，支持.sync修饰符
    currentPage: {
      type: Number,
      default: 1
    },
    // 每页数据条数, 支持.sync修饰符默认为每页10条
    pageSize: {
      type: Number,
      default: 20
    },
    // 数据总条数
    total: {
      type: Number,
      default: 0
    },
    // 每页多少数据
    pageSizes: {
      type: Array,
      required: false,
      default: () => [15, 30, 50, 100]
    },
    // 获取数据时是否需要加载loading
    loading: {
      type: Boolean,
      default: false
    },
    // table数据
    tableData: {
      type: Array,
      default: () => []
    },
    // 表格展示数据列
    columns: {
      type: Array,
      default: () => []
    },
    // 是否需要边框
    border: {
      type: Boolean,
      default: true
    },
    // 操作列
    actions: {
      type: Array,
      default: () => []
    },
    // 操作fixed
    fixed: {
      type: [Boolean, String],
      default: false
    },
    // 是否为斑马纹 table
    isStripe: {
      type: Boolean,
      default: true
    },
    // 表格最大高度
    maxHeight: {
      type: [String, Number],
      default: null
    },
    // 表头单元格的 className 的回调方法
    headerCellClassName: {
      type: [String, Function],
      default: () => ''
    },
    // 空数据时显示的文本内容
    emptyText: {
      type: String,
      default: '暂无数据'
    },
    // 是否默认展开所有行
    defaultExpandAll: {
      type: Boolean,
      default: false
    },
    // 可以通过该属性设置目前展开的行
    expandRowKeys: {
      type: Array,
      default: () => []
    },
    // 默认的排序列的 prop 和顺序
    defaultSort: {
      type: Object,
      default: () => ({})
    },
    // tooltip effect 属性
    tooltipEffect: {
      type: String,
      default: 'dark'
    },
    // 列的宽度是否自撑开
    fit: {
      type: Boolean,
      default: true
    },
    // 是否懒加载子节点数据
    lazy: {
      type: Boolean,
      default: false
    },
    // 加载子节点数据的函数
    load: {
      type: Function,
      default: () => {
      }
    },
    // 渲染嵌套数据的配置选项
    treeProps: {
      type: Object,
      default: () => ({
        hasChildren: 'hasChildren',
        children: 'children'
      })
    }
  },
  data() {
    return {
      radio: null
    }
  },
  computed: {
    computedHeight() {
      return this.height || this.tableHeight
    },
    computedCurrentPage: {
      get() {
        return this.currentPage
      },
      set(val) {
        this.$emit('update:currentPage', val)
      }
    },
    computedPageSize: {
      get() {
        return this.pageSize
      },
      set(val) {
        this.$emit('update:pageSize', val)
      }
    }
  },
  watch: {
    '$parent.activeName'() {
      this.$nextTick(() => {
        this.$refs.multipleTable.doLayout()
      })
    }
  },
  mounted() {
    // 如果设置默认选中第一条出具
    if (this.isSetCurrentRow) {
      this.$nextTick(_ => {
        this.$refs.multipleTable.setCurrentRow(this.tableData[0])
      })
    }
  },
  methods: {
    // 设置序号
    indexMethod(index) {
      return (this.currentPage - 1) * this.pageSize + index + 1
    },
    // 页面切换事件  通过 @currentChange 绑定
    currentChange(val) {
      this.$emit('currentChange', val)
    },
    // 每页条数切换事件，通过@sizeChange 绑定
    sizeChange(val) {
      this.$emit('sizeChange', val)
    },
    // 表格多选事件
    handleSelectionChange(val) {
      this.$emit('handleSelectionChange', val)
    },
    // 行选中事件
    rowClick(row) {
      this.$emit('rowClick', row)
    },
    // 上级行事件
    rowDbClick(row) {
      this.$emit('rowDbClick', row)
    },
    // 单选事件
    handleRadioChange(e, row) {
      if (e.target.tagName === 'INPUT') return
      this.$emit('handleRadioChange', row)
    },
    // 判断单选框是否禁用，支持函数和布尔值两种类型
    isDisabled(row, column) {
      if (!column.disabled) return false

      // 如果是函数，调用函数并传入row参数
      if (typeof column.disabled === 'function') {
        return column.disabled(row)
      }

      // 如果是布尔值，直接返回
      return column.disabled
    },
    // 当用户手动勾选数据行的 Checkbox 时触发的事件
    handleSelect(selection, row) {
      this.$emit('select', selection, row)
    },
    // 当用户手动勾选全选 Checkbox 时触发的事件
    handleSelectAll(selection) {
      this.$emit('selectAll', selection)
    },
    // 当某一行被鼠标右键点击时会触发该事件
    rowContextmenu(row, column, event) {
      this.$emit('rowContextmenu', row, column, event)
    },
    // 当表格的排序条件发生变化的时候会触发该事件
    sortChange({ column, prop, order }) {
      this.$emit('sortChange', { column, prop, order })
    },
    // 当表格的筛选条件发生变化的时候会触发该事件
    filterChange(filters) {
      this.$emit('filterChange', filters)
    },
    // 当用户对某一行展开或者关闭的时候会触发该事件
    expandChange(row, expandedRows) {
      this.$emit('expandChange', row, expandedRows)
    },
    // 清空多选数据
    clearSelection() {
      this.$refs.multipleTable.clearSelection()
    },
    // 切换某一行的选中状态
    toggleRowSelection(row, selected) {
      this.$refs.multipleTable.toggleRowSelection(row, selected)
    },
    // 切换所有行的选中状态
    toggleAllSelection() {
      this.$refs.multipleTable.toggleAllSelection()
    },
    // 用于多选表格，切换某一行的选中状态
    toggleRowExpansion(row, expanded) {
      this.$refs.multipleTable.toggleRowExpansion(row, expanded)
    },
    // 用于可展开表格与树形表格，切换某一行的展开状态
    setCurrentRow(row) {
      this.$refs.multipleTable.setCurrentRow(row)
    },
    // 用于单选表格，设置某一行为选中行
    clearSort() {
      this.$refs.multipleTable.clearSort()
    },
    // 用于清空排序条件
    clearFilter(columnKeys) {
      this.$refs.multipleTable.clearFilter(columnKeys)
    },
    // 不传入参数时用于清空所有过滤条件
    doLayout() {
      this.$refs.multipleTable.doLayout()
    },
    // 对 Table 进行重新布局
    sort(prop, order) {
      this.$refs.multipleTable.sort(prop, order)
    }
  }
}
</script>
<style
  lang="scss"
  scoped
>
// 修改 v-loading 样式为黑色背景
/*::v-deep .el-loading-mask {
  background-color: rgba(0, 0, 0, 0.7) !important;
}

::v-deep .el-loading-spinner {
  .path {
    stroke: #ffffff;
  }

  .el-loading-text {
    color: #ffffff;
  }
}*/

</style>
