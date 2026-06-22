<template>
  <div style="border:1px solid #eee; padding:10px 5px; box-sizing: border-box;">
    <div style="height:320px;">
      <el-row>
        <el-col
          :span="4"
          style="overflow: auto;height: 320px;border: 1px solid #e0d7d7; border-right:none;"
        >
          <el-scrollbar id="equip-tree">
            <el-tree
              :data="entityTreeData"
              :props="defaultProps"
              @node-click="handleBaseNodeClick"
              :load="loadBaseNode"
              ref="entityTree"
              lazy
              highlight-current
              style="margin-bottom: 10px"
            ></el-tree>
          </el-scrollbar>
        </el-col>
        <el-col
          :span="20"
          style="border: 1px solid #e0d7d7; padding-top:5px; box-sizing: border-box;height: 320px;"
        >
                    <span style="float: right; margin-bottom: 5px;">
                        <span>国家/地区：</span>
                        <el-select
                          v-model="countryNum"
                          filterable
                          style="width: 150px"
                          reserve-keyword
                          placeholder="国家/地区"
                          :filter-method="filterCountry"
                          @blur="selectBlur"
                        >
                            <el-option
                              v-for="item in options"
                              :key="item.value"
                              :label="item.label"
                              :value="item.value"
                            >
                            </el-option>
                        </el-select>
                        <span style="margin-left: 10px">名称：</span>
                        <el-input
                          placeholder="名称"
                          v-model="searchName"
                          clearable
                          style="width: 150px"
                          @keydown.enter.native="searchEntity()"
                        ></el-input>
                        <span style="margin-left: 10px">DBID：</span>
                        <el-input
                          type="number"
                          v-model="searchId"
                          placeholder="DBID"
                          clearable
                          style="width: 150px"
                          @keydown.enter.native="searchEntity()"
                        >
                        </el-input>
                        <el-button
                          icon="el-icon-search"
                          @click.native="searchEntity()"
                        ></el-button>
                    </span>
          <el-table
            :row-style="{height:'25px'}"
            :cell-style="{padding:'0px'}"
            ref="entityTable"
            :data="tableData"
            tooltip-effect="dark"
            border
            stripe
            style="width: 100%;"
            height="220px"
            row-key="guid"
            highlight-current-row
            @row-click="getInfoByRow"
            :header-cell-class-name="disableSelectionAll"
          >
            <el-table-column
              prop="id"
              label="#DBID"
            ></el-table-column>
            <el-table-column
              v-for="(item, index) in tableHead"
              :key="index+EntityTypeCode"
              :prop="item.prop"
              :type="item.type=='index'?'index':''"
              :label="item.label"
              :show-overflow-tooltip="true"
              :width="item.prop==='cost'?120:''"
            >
            </el-table-column>
          </el-table>
          <div
            class="clearfix"
            style="margin-top: 10px"
          >
                        <span style="float: right">
                            <el-pagination
                              background
                              @size-change="handleSizeChange"
                              @current-change="handleCurrentChange"
                              :popper-append-to-body="false"
                              :current-page="currentPage"
                              :page-sizes="pageList"
                              :page-size="pageSize"
                              layout="total, sizes, prev, pager, next, jumper"
                              :total="totalNum"
                            >
                            </el-pagination>
                        </span>
          </div>
        </el-col>
      </el-row>
    </div>
    <div v-if="entityDialogTitle">
      <div style="text-align:center;margin-top:10px;font-size:16px; font-weight:bold; color:#1890ff;">{{ entityDialogTitle }}</div>
      <EditPage1
        v-if="entityDialogTitle"
        ref="editComponent"
        :key="entityDialogTitle"
        :contentList="contentPageObj"
        style="height:400px;"
      ></EditPage1>
    </div>
    <!-- <div v-if="loadingDialogVisible">
        <LoadingPage></LoadingPage>
    </div> -->
  </div>
</template>

<script>
import { treeMenu, tableInfo, countryInfo, entityInfo } from '@/api/equip'
import LoadingPage from './LoadingPage'
import EditPage1 from './EditPage1'
import DetailPage2 from './DetailPage2'
import $ from 'jquery'

export default {
  name: 'ManageEquipPage1',
  props: {
    manageEquipmentObj: ''
  },
  components: {
    LoadingPage,
    EditPage1,
    DetailPage2
  },
  data() {
    return {
      defaultProps: {
        children: 'children',
        label: 'label'
      },
      // 实体树数据
      entityTreeData: [],
      // 国家下拉框的编号
      countryNum: '',
      // 搜索名称
      searchName: '',
      searchId: '',
      //表格数据
      tableData: [],
      // 当前表头信息
      tableHead: [
        {
          'prop': 'id',
          'label': '#DBID'
        }, {
          'prop': 'name',
          'label': '名称'
        },
        {
          'prop': 'type',
          'label': '类型'
        },
        {
          'prop': 'operatorcountry',
          'label': '国家/地区'
        },
        {
          'prop': 'operatorservice',
          'label': '军种'
        },
        {
          'prop': 'yearcommissioned',
          'label': '服役年'
        },
        {
          'prop': 'yeardecommissioned',
          'label': '退役年'
        },
        {
          'prop': 'cost',
          'label': '造价(百万，￥)'
        }
      ],
      // 表头信息
      basicTableLabel: {
        'Aircraft': [
          {
            'prop': 'id',
            'label': '#DBID'
          }, {
            'prop': 'name',
            'label': '名称'
          },
          {
            'prop': 'type',
            'label': '类型'
          },
          {
            'prop': 'operatorcountry',
            'label': '国家/地区'
          },
          {
            'prop': 'operatorservice',
            'label': '军种'
          },
          {
            'prop': 'yearcommissioned',
            'label': '服役年'
          },
          {
            'prop': 'yeardecommissioned',
            'label': '退役年'
          },
          {
            'prop': 'cost',
            'label': '造价(百万，￥)'
          }
        ],
        'Ship': [
          {
            'prop': 'id',
            'label': '#DBID'
          }, {
            'prop': 'name',
            'label': '名称'
          },
          {
            'prop': 'type',
            'label': '类型'
          },
          {
            'prop': 'category',
            'label': '类别'
          },
          {
            'prop': 'operatorcountry',
            'label': '国家/地区'
          },
          {
            'prop': 'operatorservice',
            'label': '军种'
          },
          {
            'prop': 'yearcommissioned',
            'label': '服役年'
          },
          {
            'prop': 'yeardecommissioned',
            'label': '退役年'
          },
          {
            'prop': 'cost',
            'label': '造价(百万，￥)'
          },
          {
            'prop': 'comments',
            'label': '注释'
          }
        ],
        'Submarine': [
          {
            'prop': 'id',
            'label': '#DBID'
          }, {
            'prop': 'name',
            'label': '名称'
          },
          {
            'prop': 'type',
            'label': '类型'
          },
          {
            'prop': 'category',
            'label': '类别'
          },
          {
            'prop': 'operatorcountry',
            'label': '国家/地区'
          },
          {
            'prop': 'operatorservice',
            'label': '军种'
          },
          {
            'prop': 'yearcommissioned',
            'label': '服役年'
          },
          {
            'prop': 'yeardecommissioned',
            'label': '退役年'
          },
          {
            'prop': 'cost',
            'label': '造价(百万，￥)'
          },
          {
            'prop': 'comments',
            'label': '注释'
          }
        ],
        'Facility': [
          {
            'prop': 'id',
            'label': '#DBID'
          }, {
            'prop': 'name',
            'label': '名称'
          },
          {
            'prop': 'type',
            'label': '类型'
          },
          {
            'prop': 'category',
            'label': '类别'
          },
          {
            'prop': 'operatorcountry',
            'label': '国家/地区'
          },
          {
            'prop': 'operatorservice',
            'label': '军种'
          },
          {
            'prop': 'yearcommissioned',
            'label': '服役年'
          },
          {
            'prop': 'yeardecommissioned',
            'label': '退役年'
          },
          {
            'prop': 'cost',
            'label': '造价(百万，￥)'
          },
          {
            'prop': 'comments',
            'label': '注释'
          }
        ],
        'Satellite': [
          {
            'prop': 'id',
            'label': '#DBID'
          }, {
            'prop': 'name',
            'label': '名称'
          },
          {
            'prop': 'type',
            'label': '类型'
          },
          {
            'prop': 'category',
            'label': '类别'
          },
          {
            'prop': 'operatorcountry',
            'label': '国家/地区'
          },
          {
            'prop': 'operatorservice',
            'label': '军种'
          },
          {
            'prop': 'yearcommissioned',
            'label': '服役年'
          },
          {
            'prop': 'yeardecommissioned',
            'label': '退役年'
          },
          {
            'prop': 'cost',
            'label': '造价(百万，￥)'
          },
          {
            'prop': 'comments',
            'label': '注释'
          }
        ],
        'Weapon': [
          {
            'prop': 'id',
            'label': '#DBID'
          }, {
            'prop': 'name',
            'label': '名称'
          },
          {
            'prop': 'type',
            'label': '类型'
          },
          {
            'prop': 'operatorcountry',
            'label': '国家/地区'
          },
          {
            'prop': 'generation',
            'label': '生产年代'
          },
          {
            'prop': 'cost',
            'label': '造价(百万，￥)'
          },
          {
            'prop': 'comments',
            'label': '注释'
          }
        ]
      },
      // 表格中选中的行集合
      multipleSelection: [],
      // 表格选中数据的guid集合
      selectedGuids: [],
      //当前页数
      currentPage: 1,
      //每页条数
      pageSize: 10,
      //每页条数下拉框
      pageList: [10, 20, 30, 100],
      //总条数
      totalNum: 0,
      // 国家下拉框数据
      options: [],
      countryOptions: [],
      //数据实体类型
      EntityTypeCode: 'dataAircraft',
      // 树形表格数据
      treeTableData: {
        aircraft: [],
        ship: [],
        submarine: [],
        facility: [],
        weapon: [],
        satellite: []
      },

      // 等待弹框的显示控制
      loadingDialogVisible: false,
      menuType: 'base',
      //----详情弹窗信息
      entityDialogVisible: false,
      entityDialogTitle: '',
      contentPageObj: {
        //是否显示信息详情界面
        'showStatus': false,
        //浏览数量
        'scanNum': '',
        // 创建时间
        'createTime': '',
        //文章标题
        'title': '详细信息',
        //信息主题内容，可以包含html样式
        'content': '',
        //表格信息
        'tableList': '',
        //是否打开翻页功能
        'pageTurn': false,
        'video': false,
        'echarts': false,
        'edit': false,
        'gcpCopy': false
      },
      // 组件详情信息
      componentDetailData: [],

      // 表格数据的副本----详情
      copyContentList: [],

      privatisation: '' //筛选

    }
  },
  created() {
    this.getInfoByRow(this.manageEquipmentObj)
  },

  mounted() {
    // 加载国家下拉框数据
    this.loadCountryOptions()
  },
  methods: {
    // 20200622 邓康欣 基础树节点点击事件
    handleBaseNodeClick(data) {
      if (data.entitytype.toLowerCase() === 'missionprofile') {
        this.EntityTypeCode = 'enumloadoutmissionprofile'
      } else {
        this.EntityTypeCode = 'data' + data.entitytype
      }
      //获取表格表头信息
      this.tableHead = this.basicTableLabel[data.entitytype]

      this.currentPage = 1
      this.pageSize = 10
      this.nodeGuid = data.guid
      this.getTableInfo(this.EntityTypeCode, data.guid, 1, 10)
    },
    // 20200622 邓康欣 懒加载基础数据的树数据
    loadBaseNode(node, resolve) {
      // 2020/4/24 邓康欣 触发该方法的条件：1、前台树初始化2、点击树的展开图标
      let nodeId = node.data.guid
      if (node.data.length == 0) {
        // 前台树初始化
        this.getNodeIfo(-1, 'base', 'NO').then((val) => {
          resolve(val)
        })
      } else {
        this.getNodeIfo(nodeId, 'base', 'NO').then((val) => {
          resolve(val)
        })
      }
    },
    filterCountry(val) {
      this.countryNum = val
      if (val) {
        // val存在
        this.options = this.countryOptions.filter((item) => {
          if (!!~item.label.indexOf(val) || !!~item.label.toUpperCase().indexOf(val.toUpperCase())) {
            return true
          }
        })
      } else {
        // val为空时，还原数组
        this.options = this.countryOptions
      }
    },
    // 20200622 邓康欣 没有找到匹配项，置空输入框
    selectBlur(e) {
      this.countryNum = e.target.countryNum
    },
    // 20200622 邓康欣 根据国家和名称查询
    searchEntity() {
      this.currentPage = 1
      this.pageSize = 10
      this.getTableInfo(this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize)
    },
    //每页条数修改后触发的方法
    handleSizeChange(val) {
      this.pageSize = val
      // this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize);
      this.getTableInfo(this.EntityTypeCode, this.nodeGuid, 1, this.pageSize)
    },
    //当前页修改后触发的方法
    handleCurrentChange(val) {
      this.currentPage = val
      this.getTableInfo(this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize)
    },
    // 20200622 邓康欣 获取树节点信息
    getNodeIfo(nodeID, ifAllNode) {
      let _this = this
      let newParams = new URLSearchParams()
      newParams.append('parentID', nodeID)
      newParams.append('treeType', 'base')
      newParams.append('ifAllNode', ifAllNode)
      return new Promise((resolve) => {
        treeMenu(newParams)
          .then(res => {
            // 20200426 邓康欣 有无数据都需要返回。如果为空数组，el-tree把节点状态变为文件，否则为目录
            resolve(res.obj)
          })
          .catch(error => {
            _this.$message.error(error.toString())
          })
      })
    },
    // 20200622 邓康欣 右侧表格数据
    getTableInfo(tableName, parentId, startPage, pageNum) {
      let _this = this
      let newParams = new URLSearchParams()
      newParams.append('treeType', 'base')
      newParams.append('tableName', tableName)
      newParams.append('parentId', parentId)
      newParams.append('startPage', startPage)
      newParams.append('pageNum', pageNum)
      newParams.append('countryNum', this.countryNum)
      newParams.append('name', this.searchName)
      newParams.append('flag', this.privatisation)
      let id = this.searchId
      if (tableName == undefined) {
        return ''
      }
      if (startPage == undefined) {
        return ''
      }
      newParams.append('id', typeof id === 'undefined' ? '' : id)
      tableInfo(newParams)
        .then(res => {
          if (res.code == 200) {
            let data = res.obj.nodes
            _this.tableData = data
            _this.totalNum = parseInt(res.obj.num)

            _this.$nextTick(() => {
              data.forEach(each => {
                if (_this.selectedGuids.includes(each.guid)) {
                  this.$refs.entityTable.toggleRowSelection(each, true)
                }
              })
            })
          }
        })
        .catch(error => {
          _this.$message.error(error.toString())
        })
    },
    // 20200622 邓康欣 初始化国家下拉框
    loadCountryOptions() {
      let data = {}
      countryInfo(data).then(res => {
        // 20200507 邓康欣 增加国家的‘所有’筛选项，区分与‘全部’（国家为‘全部’）
        let data = [{ label: '所有', value: '-1' }]
        data = data.concat(res.obj)
        this.countryOptions = data
        this.options = data
      }).catch(error => {
        this.$message.error(error.toString())
      })
    },
    //获取组件信息
    getInfoByRow(row) {
      console.log(row, '999999')
      window.localStorage.setItem('opType', 'other')
      // 弹框的标题设置
      let dialogTitle
      //截取字符串
      let str = ''
      if (row.guid.indexOf('hsfw') == '-1') {
        str = 'data' + row.type.toLowerCase()
      } else {
        str = row.guid.match(/-(\S*)-/)[1]
      }
      if (row.name) {
        dialogTitle = row.name + '详情'
      } else {
        dialogTitle = row.orbatName + '详情'
      }
      let _this = this
      if (this.menuType == 'base') {
        let newParams = new URLSearchParams()
        newParams.append('guid', row.guid)
        newParams.append('tableName', str)
        if (row.componentnumber) {
          // 卫星轨道的情况
          newParams.append('componentNumber', row.componentnumber)
        } else {
          newParams.append('componentNumber', '-1')
        }
        //这里调用获取详细信息的接口
        entityInfo(newParams)
          .then(res => {
            let list = res.obj
            if (this.newLabel != '水声通信') {
              for (let i = 0; i < res.obj[0].tableData.length; i++) {
                if (res.obj[0].tableData[i].columnname == 'halfrangeber') {
                  res.obj[0].tableData.splice(i, 1)
                  i = i - 1
                }
                if (res.obj[0].tableData[i].columnname == 'quarterrangeber') {
                  res.obj[0].tableData.splice(i, 1)
                  i = i - 1
                }
                if (res.obj[0].tableData[i].columnname == 'halfrangeplr') {
                  res.obj[0].tableData.splice(i, 1)
                  i = i - 1
                }
                if (res.obj[0].tableData[i].columnname == 'quarterrangeplr') {
                  res.obj[0].tableData.splice(i, 1)
                  i = i - 1
                }
                if (res.obj[0].tableData[i].columnname == 'bandwidth') {
                  res.obj[0].tableData.splice(i, 1)
                  i = i - 1
                }
              }
            }
            for (let i = 0; i < list.length; i++) {
              if (list[i].tableName == '通信/数据链数据') {
                let tableData = list[i].tableData
                for (let j = 0; j < tableData.length; j++) {
                  if (tableData[j].parentspecific == false) {
                    tableData[j].parentspecific = true
                  } else {
                    tableData[j].parentspecific = false
                  }
                }
                list[i].tableData = tableData
              }
            }
            _this.contentPageObj.tableList = list
            this.entityDialogVisible = true
            this.entityDialogTitle = dialogTitle
          })
          .catch(error => {
            _this.$message.error(error.toString())
          })
      }
    }
  }
}
</script>

<style scoped>
/deep/ .el-table .publicstyle {
  color: green !important;
  /*display: none;*/
}

/deep/ .el-table .otherstyle {
  color: orangered !important;
}

/deep/ .el-table .publicstyle1 {
  color: green !important;
  display: none;
}
</style>

<style>
/*左侧树横向滚动条*/
#equip-tree .el-tree > .el-tree-node {
  min-width: 100%;
  display: inline-block;
}

#equip-tree .el-scrollbar__bar {
  height: 15px;
}

#equip-tree .el-scrollbar__thumb {
  background-color: #c1c1c1;
  border-radius: 0px;
}


</style>
