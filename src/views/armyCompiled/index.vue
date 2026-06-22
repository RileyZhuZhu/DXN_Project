<template>
  <div class="app-container documentation-container">
    <el-row :gutter="10">
      <el-col
        :span="4"
        :xs="24"
      >
        <el-tree
          class="public-tree"
          :data="armyTreeData"
          :props="armyTreeDefaultProps"
          @node-click="handleArmyNodeClick"
          :load="loadArmyNode"
          @node-contextmenu="baseRightMenu"
          node-key="guid"
          :expand-on-click-node="false"
          highlight-current
          lazy
        >
          <span
            style="font-size: 14px;"
            slot-scope="{node,data}"
            :class="[nodeGuid!=''&& newGuid==data.guid ? 'activeGcp':'']"
          >
            <span :title="node.label">{{ node.label | ellipsis(15) }}</span>
          </span>
        </el-tree>
      </el-col>
      <el-col
        :span="20"
        :xs="24"
        style="background-color: #013A48;padding: 10px;"
      >
        <div id="search">
          <!-- 使用Element UI的表单组件，设置为行内显示 -->
          <el-form :inline="true">
            <!-- 标题搜索输入框 -->
            <el-form-item label="名称：">
              <el-input
                v-model="searchName"
                clearable
                @keydown.enter.native="searchArmyEntity()"
              ></el-input>
            </el-form-item>
            <!-- 查询按钮 -->
            <el-form-item>
              <el-button
                type="primary"
                @click="searchArmyEntity"
              >查询
              </el-button>
            </el-form-item>
            <!-- 操作按钮组，右对齐显示 -->
            <el-form-item style="float: right;margin-right: 0;">
              <el-button
                type="primary"
                icon="el-icon-plus"
                @click="armyDialogShow= true"
                v-show="(roleAuth == '管理员'&& armyMenuCode =='' && accountType != '1' ) || (armyMenuCode =='army' && armyAuthorType=='2' && accountType != '1')"
                :disabled="armyMenuId==''"
              >添加
              </el-button>
            </el-form-item>
          </el-form>
        </div>
        <el-table
          :height="tableHeight"
          :data="armyTableData"
          tooltip-effect="dark"
          size="mini"
          class="public-table"
          border
          stripe
          @row-dblclick="getInfoByRow"
        >
          <el-table-column
            type="index"
            :index="indexMethod"
            label="#DBID"
            prop="id"
            width="100"
            align="center"
          ></el-table-column>
          <el-table-column
            prop="armName"
            label="名称"
            width="500"
            align="center"
            :show-overflow-tooltip="true"
          ></el-table-column>
          <el-table-column
            prop="path"
            label="所属编制"
            align="center"
            :show-overflow-tooltip="true"
          ></el-table-column>
          <el-table-column
            prop="armCount"
            label="数量"
            width="80"
            align="center"
          ></el-table-column>
          <el-table-column
            label="操作"
            width="120"
            align="center"
            v-if="privateVersion=='1' && roleAuth == '管理员'&& armyMenuCode =='' && accountType != '1'  || privateVersion=='1' && armyMenuCode =='army' && armyAuthorType=='2' && accountType != '1'"
          >
            <template slot-scope="scope">
              <el-button
                icon="el-icon-delete"
                type="danger"
                class="resetCSS"
                @click="deleteArmyOpDialog(scope.row)"
                size="small"
                v-if="scope.row.createUser==flgName || flgName =='admin' "
              >删除
              </el-button>
              <el-button
                icon="el-icon-delete"
                type="danger"
                class="resetCSS"
                size="small"
                v-else
                disabled
              >删除
              </el-button>
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            width="120"
            align="center"
            v-if="privateVersion=='0' && roleAuth == '管理员'&& armyMenuCode =='' && accountType != '1'  || privateVersion=='0' && armyMenuCode =='army' && armyAuthorType=='2' && accountType != '1'"
          >
            <template slot-scope="scope">
              <el-button
                icon="el-icon-delete"
                type="danger"
                class="resetCSS"
                @click="deleteArmyOpDialog(scope.row)"
                size="small"
              >删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>

        <div id="pagination">
          <el-pagination
            background
            @size-change="armyHandleSizeChange"
            @current-change="armyHandleCurrentChange"
            :popper-append-to-body="false"
            :current-page="currentPage"
            :page-sizes="pageList"
            :page-size="pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="totalNum"
          >
          </el-pagination>
        </div>
        <el-dialog
          title="添加编制"
          :visible.sync="armyDialogShow"
          width="60%"
          top="1%"
          center
          style="padding: 8px"
        >
          <table style="width:100%;border-collapse:separate; border-spacing:0px 10px;">
            <tr>
              <td>
                <span>类型：</span>
                <el-select
                  v-model="armyEntityType"
                  @change="selectChange"
                  style="width:240px"
                  placeholder="请选择"
                >
                  <el-option
                    v-for="item in entityTypeList"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  >
                  </el-option>
                </el-select>
              </td>
              <td style="margin-left: 2px;">
                <span>名称：</span>
                <el-input
                  v-model="armyName"
                  class="editStyle"
                ></el-input>
              </td>
              <td>
                <span>数量：</span>
                <el-input
                  v-model="armyCount"
                  type="text"
                  onkeyup="value=value.replace(/[^\d]/g,'')"
                  class="editStyle"
                ></el-input>
              </td>
            </tr>
          </table>
          <div style="margin-bottom: 5%;  padding: 1%;">
            <div class="panel-title"></div>
            <span>
                        <div
                          class="clearfix"
                          style="margin: 1% 1% 0% 1%"
                        >
                            <span style="float: right;">
                                <span style="margin-left: 10px">名称：</span>
                                <el-input
                                  v-model="planeName"
                                  clearable
                                  style="width: 200px"
                                  @keydown.enter.native="searchEntity()"
                                ></el-input>
                                <span style="margin-left: 10px">国家/地区：</span>
                                <el-select v-model="countryId">
                                    <el-option
                                      v-for="item in options"
                                      :key="item.value"
                                      :label="item.label"
                                      :value="item.value"
                                    >
                                    </el-option>
                                </el-select>
                                <el-button
                                  icon="el-icon-search"
                                  @click.native="searchEntityDataList()"
                                ></el-button>
                            </span>
                        </div>
                        <div style="max-height:533px; overflow-y: auto;">
                          <el-table
                            :data="armyDetailTableData"
                            border
                            style="margin-left: 2px;width: 99%;margin-top: 8px"
                            :row-style="{height:'30px'}"
                            :cell-style="{padding:'0px'}"
                            @row-click="getDetails"
                            highlight-current-row
                          >
                                        <el-table-column
                                          prop="id"
                                          label="#DBID"
                                          width="100"
                                        ></el-table-column>
                                        <el-table-column
                                          prop="name"
                                          label="平台"
                                          width="360"
                                        ></el-table-column>
                                        <el-table-column
                                          prop="operatorCountry"
                                          label="国家和地区"
                                          width="290"
                                        ></el-table-column>
                                        <el-table-column
                                          prop="yearCommissioned"
                                          label="服役"
                                          width="100"
                                        ></el-table-column>
                                        <el-table-column
                                          prop="yearDecommissioned"
                                          label="退役"
                                          width="100"
                                        ></el-table-column>
                                        <el-table-column
                                          prop="hypothetical"
                                          label="假想"
                                          width="88"
                                        ></el-table-column>
                                    </el-table>
                        </div>

                    <el-pagination
                      background
                      @size-change="armyDetailHandleSizeChange"
                      @current-change="armyDetailHandleCurrentChange"
                      :popper-append-to-body="false"
                      :current-page="armyCurrentPage"
                      :page-sizes="armyPageList"
                      :page-size="armyPageSize"
                      layout="total, sizes, prev, pager, next, jumper"
                      :total="armyDetailtotalNum"
                      style="float: right;margin-top: 12px"
                    >
                    </el-pagination>
                    </span>
          </div>
          <span
            slot="footer"
            class="dialog-footer"
            style="margin-top: 7px"
          >
                    <el-button @click="armyDialogShow = false">取  消</el-button>
                    <el-button
                      type="primary"
                      @click="addArmyDetail"
                    >确  定</el-button>
                </span>
        </el-dialog>
      </el-col>
    </el-row>
    <!-- 左侧树-->
    <div
      class="baseMenu"
      v-show="baseMenuVisible "
      @mouseleave="baseMenuVisible=false"
      v-if="roleAuth == '管理员'&& armyMenuCode =='' && accountType != '1'  || armyMenuCode =='army' && armyAuthorType=='2' && accountType != '1'"
    >
      <el-card>
        <div
          class="menu-item"
          @click="initAddNode()"
        >
          <el-link
            icon="el-icon-circle-plus-outline"
            :underline="false"
          >添加
          </el-link>
        </div>
        <div
          class="menu-item"
          @click="initEditNode()"
          v-show="showEditItem"
        >
          <el-link
            icon="el-icon-edit"
            :underline="false"
          >编辑
          </el-link>
        </div>
        <div
          class="menu-item"
          @click="deleteNode()"
          v-show="showDeleteItem"
        >
          <el-link
            icon="el-icon-remove-outline"
            :underline="false"
          >删除
          </el-link>
        </div>
        <div
          class="menu-item"
          @click="upNode()"
          v-show="showUpItem"
        >
          <el-link
            icon="el-icon-caret-top"
            :underline="false"
          >上移
          </el-link>
        </div>
        <div
          class="menu-item"
          @click="downNode()"
          v-show="showDownItem"
        >
          <el-link
            icon="el-icon-caret-bottom"
            :underline="false"
          >下移
          </el-link>
        </div>
        <div
          class="menu-item"
          @click="nodeDetail()"
          v-show="showDetailItem"
        >
          <el-link
            icon="el-icon-s-order"
            :underline="false"
          >详情
          </el-link>
        </div>
      </el-card>
    </div>
    <div
      class="baseMenu"
      v-show="baseMenuVisible"
      @mouseleave="baseMenuVisible=false"
      v-else
    >
      <el-card>
        <div
          class="menu-item"
          @click="nodeDetail()"
          v-show="showDetailItem"
        >
          <el-link
            icon="el-icon-s-order"
            :underline="false"
          >详情
          </el-link>
        </div>
      </el-card>
    </div>
    <!-- 添加-->
    <el-dialog
      center
      stretch="true"
      width="400px"
      :title="menuTitle"
      :visible.sync="treeMenuDialogVisible"
      v-if="treeMenuDialogVisible"
      :close-on-click-modal="false"
      append-to-body
    >
      <table style="width:100%;border-collapse:separate; border-spacing:0px 10px;">
        <tr>
          <td colspan="1">名称：</td>
          <td colspan="4">
            <el-input
              v-model="newTreeName"
              clearable
            ></el-input>
          </td>
        </tr>
      </table>
      <div
        slot="footer"
        class="dialog-footer"
      >
        <el-button @click="treeMenuDialogVisible = false">取 消</el-button>
        <el-button
          type="primary"
          @click="saveMenuData()"
        >确 定
        </el-button>
      </div>
    </el-dialog>
    <!-- 左侧树详情-->
    <el-dialog
      center
      stretch="true"
      width="600px"
      :title="nodeDetailDialogTitle"
      :visible.sync="nodeDetailDialogVisible"
      v-if="nodeDetailDialogVisible"
      :close-on-click-modal="false"
      append-to-body
    >
      <el-table
        :data="detailData.tableData"
        tooltip-effect="dark"
        border
        stripe
        style="width: 100%"
      >
        <el-table-column
          v-for="(item, index) in detailData.tableHead"
          :key="index"
          :prop="item.prop"
          :type="item.type=='index'?'index':''"
          :label="item.label"
          :formatter="valueFormatter"
        >
        </el-table-column>
      </el-table>
      <div
        slot="footer"
        class="dialog-footer"
      >
        <el-button @click="nodeDetailDialogVisible = false">取 消</el-button>
      </div>
    </el-dialog>
    <el-dialog
      center
      width="70%"
      :title="entityDialogTitle"
      :visible.sync="entityDialogVisible"
      v-if="entityDialogVisible"
      top="1%"
      :close-on-click-modal="false"
    >
      <EditPage
        ref="editComponent"
        :contentList="contentPageObj"
        style="max-height:710px;"
        v-if="contentPageObj.edit"
      ></EditPage>
      <EditPage1
        ref="editComponent"
        :contentList="contentPageObj"
        style="max-height:710px;"
        v-else
      ></EditPage1>
      <div
        slot="footer"
        class="dialog-footer"
      >
        <el-button
          type="primary"
          v-if="contentPageObj.edit"
          @click="savaData()"
        >保存
        </el-button>
        <el-button @click="entityDialogVisible = false">取 消</el-button>
      </div>

    </el-dialog>
  </div>
</template>

<script>
import {
  entityInfo,
  getArmyData,
  deleteArmyData,
  getEntityDetailInfo,
  getEntityData,
  getCountryInfo,
  addArmyData,
  getArmyTreeMenu,
  getTableInfo,
  addArmyTreeNode,
  getArmyTreeNodeData,
  updateArmyTreeNode,
  deleteArmyTreeNode,
  upArmyTreeNode,
  downArmyTreeNode
} from '@/api/army'
import EditPage from '@/components/common/EditPage.vue'
import EditPage1 from '@/components/common/EditPage1.vue'

import calculateTableHeight from "@/mixins/calculateTableHeight";

export default {
  name: 'armyCompiled',
  components: { EditPage, EditPage1 },
  mixins: [calculateTableHeight],
  data() {
    return {
      baseMenuVisible: false,
      treeMenuDialogVisible: false,
      // 显示编辑右键菜单项
      showEditItem: false,
      // 显示删除右键菜单项
      showDeleteItem: false,
      // 显示上移右键菜单项
      showUpItem: false,
      // 显示下移右键菜单项
      showDownItem: false,
      // 显示详情菜单项
      showDetailItem: true,
      armyTreeDefaultProps: {
        children: 'children',
        label: 'name'
      },
      //当前页数
      currentPage: 1,
      //每页条数
      pageSize: 15,
      //当前页数
      armyCurrentPage: 1,
      //每页条数
      armyPageSize: 15,
      //每页条数下拉框
      pageList: [15, 30, 50, 100],
      //每页条数下拉框
      armyPageList: [15, 30, 50, 100],
      //总条数
      totalNum: 0,
      armyDetailtotalNum: 0,
      armyMenuId: '',
      columnFlag: true,
      searchName: '',
      EntityTypeCode: 'dataAircraft',
      armyDetailId: '',
      armyGuid: '',
      armyEntityType: 'Aircraft',
      // 编制左侧树节点对象
      armyTreeNode: '',
      //添加编制
      armyDialogShow: false,
      armyName: '',
      armyCount: '',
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
      entityDialogVisible: false,
      entityDialogTitle: '查看',
      parentGuid: '',
      tableLabel: [],
      armyTreeData: [],
      armyTableData: [],
      planeName: '',
      countryId: '',
      armyDetailTableData: [],
      menuType: '',
      nodeGuid: '',
      // 国家下拉框数据
      options: [],
      countryOptions: [],
      countryNum: '',
      //六大实体数组
      entityTypeList: [{ value: 'Aircraft', label: '飞机' },
        { value: 'Ship', label: '水面舰艇' },
        { value: 'Submarine', label: '潜艇' },
        { value: 'Facility', label: '地面设施' },
        { value: 'Satellite', label: '卫星' },
        { value: 'Weapon', label: '武器' },
        { value: '', label: '' }],
      nodeId: '',
      basicTableLabel: {
        'army': [
          {
            'prop': 'id',
            'label': '#DBID'
          },
          {
            'prop': 'armName',
            'label': '名称'
          },
          {
            'prop': 'path',
            'label': '所属编制'
          },
          {
            'prop': 'armCount',
            'label': '数量'
          }
        ]
      },
      menuTitle: '',
      newTreeName: '',
      // 详情弹框的显示控制
      nodeDetailDialogVisible: false,
      // 详情弹框的弹框标题
      nodeDetailDialogTitle: '',
      // 树节点的详细信息
      detailData: {},

      //角色权限
      roleAuth: '',
      armyMenuCode: '',
      armyAuthorType: '',
      flgName: '',  //账号
      accountType: '',//判断是否未来指挥官账号
      //判断是否是私有化版本
      privateVersion: '' //0通用版本  1私有化版本
    }
  },
  created() {
    if (window.localStorage.getItem('roleAuth') == '其他') {
      this.armyMenuCode = window.localStorage.getItem('armyMenuCode')
      this.armyAuthorType = window.localStorage.getItem('armyAuthorType')
      this.roleAuth = window.localStorage.getItem('roleAuth')
    } else if (window.localStorage.getItem('roleAuth') == '管理员') {
      this.roleAuth = window.localStorage.getItem('roleAuth')
    }
    this.flgName = window.localStorage.getItem('username') //获取当前登录用户；
    this.accountType = window.localStorage.getItem('accountType') //获取当前登录用户；
    // 加载国家下拉框数据
    this.loadCountryOptions()
    this.getEntityDataList('', '', '', 1, 15)
    this.getArmyTableInfo('', this.searchName, this.nodeId, this.parentGuid, 1, 15, '')
    //判断是什么版本
    if (window.localStorage.getItem('msgTime1') == '' || window.localStorage.getItem('msgTime1') == null) {
      this.privateVersion = 0
    } else {
      this.privateVersion = window.localStorage.getItem('msgTime1').slice(6, 7)
    }

  },
  methods: {
    //查询部队编制
    searchArmyEntity() {
      this.currentPage = 1
      this.pageSize = 15
      this.getArmyTableInfo('', this.searchName, this.nodeId, this.parentGuid, this.currentPage, this.pageSize, '')
    },
    //查询部队编制信息
    getArmyTableInfo(armType, armName, id, parentGuid, startPage, pageNum) {
      this.armyMenuId = id
      let _this = this
      let newParams = {
        'armType': armType,
        'armName': armName,
        'parentGuid': parentGuid,
        'startPage': startPage,
        'pageSize': pageNum
      }
      getArmyData(newParams)
        .then(res => {
          if (res.code == 200) {
            _this.armyTableData = res.obj.info
            _this.totalNum = parseInt(res.obj.num)
            this.columnFlag = true
          } else {
            this.columnFlag = false
            _this.tableData = null
            _this.totalNum = null
          }
        })
        .catch(error => {
          _this.$message.error(error.toString())
        })
    },
    getInfoByRow(row) {
      // 弹框的标题设置
      let dialogTitle
      if (this.EntityTypeCode === 'enumloadoutmissionprofile') {
        dialogTitle = '任务剖面详情'
      } else if (this.EntityTypeCode == '') {
        dialogTitle = row.armName + '详情'
      } else {
        dialogTitle = row.name + '详情'
      }
      let _this = this

      let newParams = new URLSearchParams()
      newParams.append('guid', row.armGuid)
      newParams.append('tableName', 'data' + row.armType)
      newParams.append('componentNumber', '-1')
      //这里调用获取详细信息的接口
      getEntityDetailInfo(newParams)
        .then(res => {
          _this.contentPageObj.tableList = res.obj
          _this.contentPageObj.showStatus = true
          _this.contentPageObj.echarts = true
          _this.contentPageObj.edit = false
          this.entityDialogVisible = true
          this.entityDialogTitle = dialogTitle
        })
        .catch(error => {
          _this.$message.error(error.toString())
        })
    },
    //部队编制每页条数修改后触发的方法
    armyHandleSizeChange(val) {
      this.pageSize = val
      this.currentPage = 1
      this.getArmyTableInfo('', this.searchName, this.nodeId, this.parentGuid, 1, this.pageSize, '')
    },
    //部队编制当前页修改后触发的方法
    armyHandleCurrentChange(val) {
      this.currentPage = val
      this.getArmyTableInfo('', this.searchName, this.nodeId, this.parentGuid, this.currentPage, this.pageSize, '')
    },
    //删除部队编制
    deleteArmyOpDialog(row) {
      let _this = this
      let newParams = { 'id': row.id }
      this.$confirm('此操作将永久删除该信息, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteArmyData(newParams)
          .then(res => {
            if (res.code == 200) {
              // 如果是删除最后一条，则跳转到上一页
              const totalPage = Math.ceil((this.totalNum - 1) / this.pageSize)
              this.currentPage = this.currentPage > totalPage ? totalPage : this.currentPage
              this.currentPage = this.currentPage < 1 ? 1 : this.currentPage
              // 删除以后刷新表格
              this.getArmyTableInfo('', '', this.nodeId, this.parentGuid, this.currentPage, this.pageSize, '')
              this.$message.success('删除成功')
            } else {
              this.$message.error(res.message)
            }
          })
          .catch(error => {
            this.$message.error(error.toString())
          })
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },
    //部队编制切换类型
    selectChange() {
      this.currentPage = 1
      this.pageSize = 15
      this.getEntityDataList(this.armyEntityType, this.planeName, this.countryId, this.currentPage, this.pageSize)
    },
    //部队编制弹出框选择行数据
    getDetails(row) {
      this.armyName = row.name
      this.armyDetailId = row.id
      this.armyGuid = row.guid
    },
    //查询部队实体信息
    getEntityDataList(armyEntityType, planeName, countryId, currentPage, pageSize) {
      let _this = this
      let type = ''
      let countryNum = ''
      if (armyEntityType == '') {
        type = 'Aircraft'
      } else {
        type = armyEntityType
      }
      if (countryId == '-1') {
        countryNum = ''
      } else {
        countryNum = countryId
      }
      var params = {
        'startPage': currentPage,
        'pageSize': pageSize,
        'type': type,
        'countryId': countryNum,
        'name': planeName
      }
      getEntityData(params)
        .then(res => {
          this.armyDetailTableData = res.obj.info
          this.armyDetailtotalNum = res.obj.num
        })
        .catch(error => {
          _this.$message.error(error.toString)
        })
    },
    // 20200622 邓康欣 根据国家和名称查询
    searchEntity() {
      this.currentPage = 1
      this.pageSize = 15
      this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, '')
      this.loadCountryOptions()
    },
    loadCountryOptions() {
      getCountryInfo()
        .then(res => {
          // 20200507 邓康欣 增加国家的‘所有’筛选项，区分与‘全部’（国家为‘全部’）
          let data = [{ label: '所有', value: '-1' }]
          data = data.concat(res.obj)
          this.countryOptions = data
          this.options = data
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    getTableInfo(treeType, tableName, guid, startPage, pageNum, param) {
      let _this = this
      let newParams = new URLSearchParams()
      newParams.append('treeType', treeType)
      newParams.append('tableName', tableName)
      newParams.append('parentId', guid)
      newParams.append('startPage', startPage)
      newParams.append('pageNum', pageNum)
      newParams.append('countryNum', this.countryNum)
      newParams.append('name', this.searchName)
      let id = this.searchId

      newParams.append('id', typeof id === 'undefined' ? '' : id)
      getTableInfo(newParams)
        .then(res => {
          if (res.code == 200) {
            if (res.obj.nodes.length > 0 && res.obj.nodes[0].latitude) {
              _this.locationInfo = res.obj
            } else {
              _this.tableData = res.obj.nodes
              _this.totalNum = parseInt(res.obj.num)
            }
            this.columnFlag = true
          } else {
            this.columnFlag = false
            _this.tableData = null
            _this.totalNum = null
          }
        })
        .catch(error => {
          _this.$message.error(error.toString())
        })
    },
    //部队编制每页条数修改后触发的方法
    armyDetailHandleSizeChange(val, index) {
      this.armyPageSize = val
      this.currentPage = 1
      this.getEntityDataList(this.armyEntityType, this.planeName, this.countryId, 1, this.armyPageSize)

    },
    //部队编制当前页修改后触发的方法
    armyDetailHandleCurrentChange(val, index) {
      this.armyCurrentPage = val
      this.getEntityDataList(this.armyEntityType, this.planeName, this.countryId, this.armyCurrentPage, this.armyPageSize)
    },
    //保存部队编制数据
    addArmyDetail() {
      let _this = this
      let armType = this.armyEntityType
      let armCount = this.armyCount
      let armName = this.armyName
      let armGuid = this.armyGuid
      let armId = this.armyDetailId
      //目录树id
      let parentId = this.armyMenuId
      // let parentId = 9;
      if (armCount == '' || armCount < 1) {
        _this.$message.error('数量必须大于0，请重新填写！')
        return
      }
      var params = {
        'armType': armType,
        'armCount': armCount,
        'armName': armName,
        'armGuid': armGuid,
        'armId': armId,
        'parentId': parentId
      }
      addArmyData(params)
        .then(res => {
          if (res.code == 200) {
            this.$message.success('添加成功')
            this.getArmyTableInfo('', '', parentId, this.parentGuid, 1, 15)
            this.armyDialogShow = false
          } else {
            this.$message.error(res.message)
          }
        })
        .catch(error => {
          _this.$message.error(error.toString)
        })

    },
    searchEntityDataList() {
      this.currentPage = 1
      this.pageSize = 15
      this.getEntityDataList(this.armyEntityType, this.planeName, this.countryId, this.currentPage, this.pageSize)
    },
    handleArmyNodeClick(data) {
      this.EntityTypeCode = ''
      this.searchName = ''
      this.tableLabel = this.basicTableLabel['army']
      this.currentPage = 1
      this.pageSize = 15
      if (data.id != '') {
        this.nodeId = data.id
        if (data.parentId == 1) {
          this.parentGuid = data.guid
          this.getArmyTableInfo('', '', data.id, data.guid, 1, 15)
        } else {
          this.parentGuid = data.guid
          this.getArmyTableInfo('', '', data.id, data.guid, 1, 15)
        }
      }
    },
    loadArmyNode(node, resolve) {
      // 2020/4/24 邓康欣 触发该方法的条件：1、前台树初始化2、点击树的展开图标
      if (node.data.length == 0) {
        // 前台树初始化
        this.armyTableData = []
        this.tableLabel = []
        this.getArmyNodeIfo('hsfw-battleframedir-0000000001', 'army', 'NO').then((val) => {
          this.armyTreeData = val
        })
      } else {
        // 点击树的展开图标
        this.getArmyNodeIfo(node.data.guid, 'army', 'NO').then((val) => {
          resolve(val)
        })
      }
    },
    getArmyNodeIfo(nodeId, treeType, ifAllNode) {
      let _this = this
      let newParams = { 'parentGuid': nodeId }
      return new Promise((resolve) => {
        getArmyTreeMenu(newParams)
          .then(res => {
            // 20200426 邓康欣 有无数据都需要返回。如果为空数组，el-tree把节点状态变为文件，否则为目录
            resolve(res.obj)
          })
          .catch(error => {
            _this.$message.error(error.toString())
          })
      })
    },
    baseRightMenu(MouseEvent, object, Node, element) {
      // 禁用网页右键菜单
      document.oncontextmenu = new Function('return false;')
      let level
      let show = false
      if (Node != undefined) {
        // 节点层级位置
        level = Node.level
      }
      show = true
      // 部队编制
      this.armyTreeNode = Node
      if (level === 1) {

        // 对应到7大州层级，禁用部分右键菜单
        this.showDeleteItem = false
        this.showEditItem = false
        this.showDownItem = false
        this.showUpItem = false
      } else {

        this.showDeleteItem = true
        this.showEditItem = true
        this.showDownItem = true
        this.showUpItem = true

        let nodeId = Node.data.guid
        // 获取父节点的所有子节点，用于判断当前节点是首节点/尾节点
        let allParentChildNode = Node.parent.childNodes
        if (allParentChildNode.length == 1) {
          // 只有一个节点的情况，上/下移都禁用
          this.showUpItem = false
          this.showDownItem = false
        } else if (allParentChildNode[0].data.guid === nodeId) {
          // 首节点，不能上移
          this.showUpItem = false
        } else if (allParentChildNode[allParentChildNode.length - 1].data.guid === nodeId) {
          // 尾节点，不能下移
          this.showDownItem = false
        }
      }
      if (!show) {
        this.baseMenuVisible = false
      } else {
        this.baseMenuVisible = true
        let menu = document.querySelector('.baseMenu')
        menu.style.cssText = 'position: fixed; left: ' + (MouseEvent.clientX) + 'px' + '; top: ' + (MouseEvent.clientY - 25) + 'px; z-index: 999; cursor:pointer;'
      }
    },
    initAddNode() {
      this.treeMenuDialogVisible = true
      this.menuOpType = 'add'
      this.menuTitle = '添加分类'
      this.newTreeName = ''
      this.newComment = ''
    },
    // 设置编辑节点的参数
    initEditNode() {
      this.treeMenuDialogVisible = true
      this.menuOpType = 'edit'
      this.menuTitle = '重命名分类'
      this.newTreeName = this.armyTreeNode.data.name
      // 默认全部隐藏
      this.EntityTypeVisible = false
      this.EntityTypeVisible1 = false
      this.EntityTypeVisible2 = false

      // 赋值
      if (this.menuType === 'scenarioData') {
        // 想定资料
        this.newTreeName = this.selectedScenarioType.label
      } else if (this.menuType === 'base') {
        // 基础数据
        this.newTreeName = this.baseNodeData.data.label
        this.newComment = this.baseNodeData.data.comments

        let level = this.baseNodeData.level
        if (this.baseNodeData.data.label == '实体模型') {
        } else if (level > 1 && (this.baseNodeData.data.entitytype == null || this.baseNodeData.data.entitytype == '' || this.baseNodeData.data.entitytype == 'Aircraft'
          || this.baseNodeData.data.entitytype == 'Ship' || this.baseNodeData.data.entitytype == 'Submarine'
          || this.baseNodeData.data.entitytype == 'Facility' || this.baseNodeData.data.entitytype == 'Satellite'
          || this.baseNodeData.data.entitytype == 'Weapon')) {
          if (this.baseNodeData.data.entitytype == '' || this.baseNodeData.data.entitytype == null) {
            this.EntityTypeVisible = false
            this.EntityTypeVisible1 = false
            this.EntityTypeVisible2 = false
          } else {
            this.EntityTypeVisible1 = true
            this.EntityTypeVisible2 = true
            this.getEntityCategoryType(this.baseNodeData.data.entitytype)
          }
        }

      } else if (this.menuType === 'fileData') {
        // 文档管理
        this.newTreeName = this.selectedFileCategory.label
      } else if (this.menuType === 'army') {
        // 编制数据
        this.newTreeName = this.armyTreeNode.data.name
        this.newComment = this.armyTreeNode.data.comments
      }
    },
    // 保存右键菜单编辑数据,根据类型跳转到具体的方法
    saveMenuData() {
      let treeName = this.newTreeName
      if (treeName == '') {
        this.$message.warning('请输入名称')
      } else if (treeName.match(/^(\S.*\S|\S)$/) == null) {
        this.$message.error('名称不能为空格且前后不能有空格，请重新输入')
      } else if (treeName.length >= 8 && (this.menuType === 'fileData' || this.menuType === 'scenarioData')) {
        this.$message.error('名称不能超过7个字符，请重新输入')
      } else {
        let opType = this.menuOpType
        if (opType === 'add') {
          this.addNode()
        } else if (opType === 'edit') {
          this.editNode()
        }
      }
    },
    // 右键菜单，添加
    addNode() {
      let params = {
        'parentId': this.armyTreeNode.data.id,
        'parentGuid': this.armyTreeNode.data.guid,
        'name': this.newTreeName,
        'comments': this.newComment
      }
      addArmyTreeNode(params)
        .then(res => {
          if (res.code == 200) {
            this.$message.success('添加成功')
            this.treeMenuDialogVisible = false
            this.partialRefresh(this.armyTreeNode)
          } else {
            this.$message.error(res.message)
          }
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    // 右键菜单，重命名
    editNode() {
      let params = {
        'guid': this.armyTreeNode.data.guid,
        'name': this.newTreeName,
        'comments': this.newComment
      }
      updateArmyTreeNode(params)
        .then(res => {
          if (res.code == 200) {
            this.$message.success('编辑成功')
            this.treeMenuDialogVisible = false
            // 刷新
            this.partialRefresh(this.armyTreeNode.parent)
          } else {
            this.$message.error(res.message)
          }
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    // 右键菜单，删除
    deleteNode() {
      let params = { guid: this.armyTreeNode.data.guid }
      let message = '此操作将永久删除该节点及其所有的下属节点, 是否继续?'
      this.$confirm(message, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteArmyTreeNode(params)
          .then(res => {
            if (res.code == 200) {
              this.$message.success('删除成功')
              this.baseMenuVisible = false
              // 刷新
              this.partialRefresh(this.armyTreeNode.parent)
            } else {
              this.$message.error(res.message)
            }
          })
          .catch(error => {
            this.$message.error(error.toString())
          })
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },
    // 右键菜单，上移节点
    upNode() {
      let params = new URLSearchParams()
      params.append('guid', this.armyTreeNode.data.guid)
      params.append('parentGUID', this.armyTreeNode.data.parentGuid)
      // 上移，传信号值 1
      params.append('moveSignal', 1)
      upArmyTreeNode(params)
        .then(res => {
          if (res.code == 200) {
            this.$message.success('上移成功')
            this.partialRefresh(this.armyTreeNode.parent)
            this.baseMenuVisible = false
          } else {
            this.$message.error(res.message)
          }
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    // 右键菜单，下移节点
    downNode() {
      let params = new URLSearchParams()
      params.append('guid', this.armyTreeNode.data.guid)
      params.append('parentGUID', this.armyTreeNode.data.parentGuid)
      // 下移，传信号值 -1
      params.append('moveSignal', -1)
      downArmyTreeNode(params)
        .then(res => {
          if (res.code == 200) {
            this.$message.success('下移成功')
            this.partialRefresh(this.armyTreeNode.parent)
            this.baseMenuVisible = false
          } else {
            this.$message.error(res.message)
          }
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    // 右键菜单，详情数据
    nodeDetail() {
      let params = { guid: this.armyTreeNode.data.guid }
      getArmyTreeNodeData(params)
        .then(res => {
          if (res.code == 200) {
            // 编制数据
            this.detailData = res.obj
            this.nodeDetailDialogTitle = this.armyTreeNode.data.name + ' 分类详情'
            this.nodeDetailDialogVisible = true
          } else {
            this.$message.error(res.message)
          }
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    //左侧树节点实现局部刷新
    partialRefresh(node) {
      //设置loaded为false；模拟一次节点展开事件，加载重命名后的新数据；
      node.loaded = false
      node.expand()
    },

    //控制index 自动相加
    indexMethod(index) {
      index = (index + 1) + (this.currentPage - 1) * this.pageSize
      return index
    }
  }
}
</script>

<style
  scoped
  lang="scss"
>
.editStyle {
  width: 200px;
}

.publicLeft {
  padding: 20px;
  box-sizing: border-box;
  border: 1px solid #eee;
  min-height: 730px;
}

.menu-item {
  margin-bottom: 10px;
}


::v-deep .el-row {
  height: 100%;

  .el-col {
    height: 100%;
  }
}

::v-deep .clearfix .el-input--medium .el-input__inner {
  height: 34px !important;
  line-height: 34px !important;
}
</style>
