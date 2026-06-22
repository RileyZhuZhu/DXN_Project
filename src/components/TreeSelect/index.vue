<template>
  <el-select
    ref="select"
    v-model="selectedValues"
    v-bind="$attrs"
    :multiple="multiple"
    :clearable="clearable"
    :placeholder="placeholder"
    :disabled="disabled"
    @clear="handleClear"
    @remove-tag="handleRemoveTag"
    :popper-class="treeSelectClass"
  >
    <div
      slot="empty"
      class="tree-select-dropdown"
    >
      <el-tree
        ref="tree"
        :data="data"
        :props="props"
        :node-key="nodeKey"
        :default-expand-all="true"
        :default-expanded-keys="expandedKeys"
        :default-checked-keys="checkedKeys"
        :show-checkbox="multiple"
        :check-strictly="checkStrictly"
        :expand-on-click-node="false"
        @check="handleCheck"
        @node-click="handleNodeClick"
      >
        <span
          class="custom-tree-node"
          :key="node.path + '-' + data[nodeKey]"
          slot-scope="{ node, data }"
        >
          <span :class="{ 'leaf-node': isLeafNode(data) }">{{ node.label }}</span>
        </span>
      </el-tree>
    </div>
  </el-select>
</template>

<script>
export default {
  name: 'LeafSelectableTreeSelect',
  props: {
    // v-model
    value: {
      type: [String, Number, Array],
      default: () => undefined
    },
    // 数据源
    data: {
      type: Array,
      default: () => ([])
    },
    // 配置选项
    props: {
      type: Object,
      default: () => ({
        children: 'children',
        label: 'label',
        disabled: 'disabled'
      })
    },
    // 节点的唯一标识
    nodeKey: {
      type: String,
      default: 'id'
    },
    // 是否多选
    multiple: {
      type: Boolean,
      default: false
    },
    // 是否可清空
    clearable: {
      type: Boolean,
      default: true
    },
    // 输入框占位文本
    placeholder: {
      type: String,
      default: '请选择'
    },
    // 是否禁用
    disabled: {
      type: Boolean,
      default: false
    },
    // 在显示复选框的情况下，是否严格的遵循父子不互相关联的做法
    checkStrictly: {
      type: Boolean,
      default: false
    },
    // 默认展开的节点的 key 的数组
    defaultExpandedKeys: {
      type: Array,
      default: () => ([])
    },
    // 默认勾选的节点的 key 的数组
    defaultCheckedKeys: {
      type: Array,
      default: () => ([])
    }
  },
  data() {
    return {
      expandedKeys: [...this.defaultExpandedKeys],
      checkedKeys: [...this.defaultCheckedKeys],
      selectedNodes: [],
      treeSelectClass: 'tree-select-popper'
    }
  },
  computed: {
    selectedValues: {
      get() {
        // 对于单选，返回节点label；对于多选，返回节点label数组
        if (!this.selectedNodes || this.selectedNodes.length === 0) {
          return this.multiple ? [] : ''
        }

        if (this.multiple) {
          return this.selectedNodes.map(node => node[this.props.label])
        } else {
          return this.selectedNodes[0][this.props.label]
        }
      },
      set(val) {
        // 这个计算属性主要是为了el-select的v-model，实际值由selectedNodes控制
      }
    }
  },
  watch: {
    value: {
      handler(val) {
        if (val) {
          if (this.multiple) {
            this.checkedKeys = Array.isArray(val) ? val : [val]
          } else {
            this.checkedKeys = [val]
          }
          this.updateSelectedNodes()
        } else {
          this.checkedKeys = []
          this.selectedNodes = []
        }
      },
      immediate: true
    }
  },
  mounted() {
    // 添加样式来隐藏下拉框中的选项
    const style = document.createElement('style')
    style.textContent = `
      .${ this.treeSelectClass } .el-select-dropdown__item {
        display: none !important;
      }

      .${ this.treeSelectClass } .el-select-dropdown__empty {
        padding: 0;
        max-height: 400px;
        overflow: auto;
      }

      .${ this.treeSelectClass } .el-tree {
        max-height: 400px;
        overflow-y: auto;
      }

      .tree-select-dropdown {
        padding: 10px;
      }

      .custom-tree-node {
        font-size: 14px;
      }

    `
    document.head.appendChild(style)
  },
  methods: {
    // 判断节点是否为叶子节点
    isLeafNode(data) {
      return !data.children || !data.children.length
    },
    // 获取选中的节点
    getCheckedNodes() {
      return this.$refs.tree.getCheckedNodes()
    },
    // 获取选中的节点的key
    getCheckedKeys() {
      return this.$refs.tree.getCheckedKeys()
    },
    // 设置选中的节点
    setCheckedNodes(nodes) {
      this.$refs.tree.setCheckedNodes(nodes)
    },
    // 设置选中的节点的key
    setCheckedKeys(keys) {
      this.$refs.tree.setCheckedKeys(keys)
    },
    // 清空选中的节点
    handleClear() {
      this.$refs.tree.setCheckedKeys([])
      this.selectedNodes = []
      this.$emit('input', this.multiple ? [] : undefined)
      this.$emit('change', this.multiple ? [] : undefined)
    },
    // 多选模式下移除标签
    handleRemoveTag(label) {
      if (this.multiple) {
        // 找到要移除的节点（通过label查找）
        const nodeToRemove = this.selectedNodes.find(item => item[this.props.label] === label)
        if (nodeToRemove) {
          // 从selectedNodes中移除
          const index = this.selectedNodes.indexOf(nodeToRemove)
          if (index !== -1) {
            this.selectedNodes.splice(index, 1)
          }
          // 更新树选中状态
          this.$refs.tree.setChecked(nodeToRemove, false)
          // 更新value
          const values = this.selectedNodes.map(item => item[this.nodeKey])
          this.$emit('input', values)
          this.$emit('change', values)
        }
      }
    },
    // 处理节点点击事件
    handleNodeClick(data) {
      // 检查节点是否被禁用
      if (data[this.props.disabled]) {
        return
      }

      // 只有叶子节点可以被选中
      if (this.isLeafNode(data)) {
        if (!this.multiple) {
          this.selectedNodes = [data]
          this.$emit('input', data[this.nodeKey])
          this.$emit('change', data[this.nodeKey])
          this.$refs.select.blur()
        }
      }
    },
    // 处理复选框选中事件
    handleCheck(data, params) {
      if (this.multiple) {
        // 获取当前节点是否被选中
        const isChecked = params.checkedNodes.includes(data)

        // 处理叶子节点
        if (this.isLeafNode(data)) {
          if (isChecked) {
            // 如果节点被选中，添加到selectedNodes中（如果不存在）
            if (!this.selectedNodes.find(node => node[this.nodeKey] === data[this.nodeKey])) {
              this.selectedNodes.push(data)
            }
          } else {
            // 如果节点被取消选中，从selectedNodes中移除
            this.selectedNodes = this.selectedNodes.filter(node => node[this.nodeKey] !== data[this.nodeKey])
          }
        }
        // 处理父节点 - 全选/取消全选子节点
        else {
          // 获取所有叶子节点
          const getAllLeafNodes = (node) => {
            let leafNodes = [];
            if (!node.children || !node.children.length) {
              leafNodes.push(node);
            } else {
              node.children.forEach(child => {
                leafNodes = leafNodes.concat(getAllLeafNodes(child));
              });
            }
            return leafNodes;
          };

          const leafNodes = getAllLeafNodes(data);

          if (isChecked) {
            // 父节点被选中，添加所有叶子节点到selectedNodes
            leafNodes.forEach(leafNode => {
              if (!this.selectedNodes.find(node => node[this.nodeKey] === leafNode[this.nodeKey])) {
                this.selectedNodes.push(leafNode);
              }
            });
          } else {
            // 父节点被取消选中，从selectedNodes中移除所有叶子节点
            leafNodes.forEach(leafNode => {
              this.selectedNodes = this.selectedNodes.filter(node => node[this.nodeKey] !== leafNode[this.nodeKey]);
            });
          }
        }

        const values = this.selectedNodes.map(node => node[this.nodeKey])
        this.$emit('input', values)
        this.$emit('change', values)
      }
    },
    // 更新选中的节点
    updateSelectedNodes() {
      if (!this.data || !this.data.length) return

      const findNodeById = (nodes, id) => {
        for (const node of nodes) {
          if (node[this.nodeKey] === id) return node
          if (node.children && node.children.length) {
            const found = findNodeById(node.children, id)
            if (found) return found
          }
        }
        return null
      }

      if (this.multiple) {
        const values = Array.isArray(this.value) ? this.value : [this.value]
        this.selectedNodes = values.map(id => findNodeById(this.data, id)).filter(Boolean)
      } else if (this.value) {
        const node = findNodeById(this.data, this.value)
        this.selectedNodes = node ? [node] : []
      }
    }
  }
}
</script>
