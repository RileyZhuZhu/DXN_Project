<template>
  <div class="app-container documentation-container">
    <el-row :gutter="10">
      <el-col
        :span="4"
        :xs="24"
      >
        <el-tree
          class="public-tree"
          :data="deployTreeData"
          :props="defaultProps"
          @node-click="handleDeployNodeClick"
          :load="loadDeployNode"
          @node-contextmenu="baseRightMenu"
          ref="tree"
          :highlight-current="showSelectNode"
          :expand-on-click-node="false"
          node-key="guid"
          :accordion=true
          lazy
        >
               <span
                 style="font-size: 14px;"
                 slot-scope="{node,data}"
                 :class="[nodeGuid!=''&& newGuid==data.guid ? 'activeGcp':'']"
               >
                                        <span :title="node.label">{{ node.label  | ellipsis(15) }}</span>
                                    </span>
        </el-tree>
        <div
          id="baseMenu"
          @mouseleave="otherBox"
        >
          <el-card
            class="bb"
            v-show="baseMenuVisible1 && accountType!= 1 && roleAuth == '管理员'&& deployMenuCode =='' || baseMenuVisible1 && accountType!= 1 && deployMenuCode =='deploy' && deployAuthorType=='2'"
          >
            <div
              class="menu-item"
              @mouseover="addBt"
              v-if="beDir"
            >
              <el-link
                icon="el-icon-circle-plus-outline"
                :underline="false"
              >添加 <i
                v-if="baseMenuVisible2==true "
                class="el-icon-caret-bottom"
              ></i><i
                v-else
                class="el-icon-caret-right"
              ></i>
              </el-link>
            </div>
            <div
              class="menu-item"
              @click="initEditNode()"
              @mouseover="otherBox1"
            >
              <el-link
                icon="el-icon-edit"
                :underline="false"
              >编辑
              </el-link>
            </div>
            <!--              <div class="menu-item" @click="ScreenClick()" @mouseover="otherBox1">-->
            <!--                <el-link icon="el-icon-share" :underline="false">是否显示</el-link>-->
            <!--              </div>-->
            <!--              <div class="menu-item" @click="isShowIcon()" @mouseover="otherBox1" >-->
            <!--                <el-link icon="el-icon-share" :underline="false">显示</el-link>-->
            <!--              </div>-->
            <!--              <div class="menu-item" @click="isHiddenIcon()"  @mouseover="otherBox1" >-->
            <!--                <el-link icon="el-icon-edit" :underline="false">隐藏</el-link>-->
            <!--              </div>-->
            <div
              class="menu-item"
              @click="deleteNode()"
              @mouseover="otherBox1"
            >
              <el-link
                icon="el-icon-remove-outline"
                :underline="false"
              >删除
              </el-link>
            </div>
          </el-card>

          <el-card
            v-show="baseMenuVisible2"
            class="bb"
          >
            <div
              class="menu-item"
              @mouseover="otherBox2"
              @click="addVClassify"
            >
              <el-link :underline="false">添加分类</el-link>
            </div>
            <div
              class="menu-item"
              @mouseover="addSs"
              v-if="this.parentid!='hsfw-deployfile-00000000000001'"
            >
              <el-link :underline="false">添加设施 <i
                v-if="baseMenuVisible3==true"
                class="el-icon-caret-bottom"
              ></i><i
                v-else
                class="el-icon-caret-right"
              ></i>
              </el-link>
            </div>
          </el-card>
          <el-card
            v-show="baseMenuVisible3"
            class="bb"
            style="margin-top:50px;"
          >
            <div
              class="menu-item"
              @click="handAdd"
            >
              <el-link :underline="false">手动添加</el-link>
            </div>
            <div
              class="menu-item"
              @click="ScreenClick"
            >
              <el-link :underline="false">地球选点</el-link>
            </div>
          </el-card>
        </div>
        <div
          class="menu-item"
          v-show="zong"
          id="zongBox"
          v-if="flgName == 'admin' "
        >
          <el-link
            icon="el-icon-circle-plus-outline"
            :underline="false"
            @click="addLevel()"
          >添加
          </el-link>
        </div>
      </el-col>
      <el-col
        :span="20"
        :xs="24"
        class="box"
      >
        <span
          class="el-icon-d-arrow-right"
          style="color:#fff; cursor: pointer;font-weight:bold;position:absolute;top:10px;font-size:18px; right:20px;z-index:1000;"
          title="打开table"
          @click="showTable1"
        ></span>
        <div
          id="cesiumContainer"
          style="height:100%;"
        ></div>
        <span style="color:#fff; cursor: pointer;font-weight:bold;position:absolute;bottom:10px;font-size:18px; right:400px;z-index:1000;">
          <span style="padding:5px;box-sizing: border-box;font-size:14px; color:orange; ">{{ mouseLat }}</span>
          <span style="padding:5px;box-sizing: border-box; font-size:14px;color:orange;  ">{{ mouseLng }}</span>
        </span>
      </el-col>
    </el-row>

    <!--添加分类-->
    <el-dialog
      center
      stretch="true"
      width="500px"
      title="添加分类"
      :visible.sync="addclassify"
      :close-on-click-modal="false"
      class="AddBox"
    >
      <el-form
        :model="addForm"
        :rules="rules"
        ref="addForm"
        label-width="110px"
        class="addDialog"
      >
        <el-form-item
          label="名称 :"
          prop="name"
        >
          <el-input
            v-model="addForm.name"
            placeholder="请输入名称"
          ></el-input>
        </el-form-item>
        <el-form-item
          label="有效期开始于 :"
          prop="dateStart"
        >
          <el-date-picker
            v-model="addForm.dateStart"
            type="date"
            placeholder="选择日期"
            value-format="yyyy-MM-dd"
          ></el-date-picker>
        </el-form-item>
        <el-form-item
          label="有效期岂止于 :"
          prop="dateEnd"
        >
          <el-date-picker
            v-model="addForm.dateEnd"
            type="date"
            placeholder="选择日期"
            value-format="yyyy-MM-dd"
          ></el-date-picker>
        </el-form-item>
        <el-form-item
          label="说明 :"
          prop="content"
        >
          <textarea
            v-model="addForm.content"
            :rows="4"
            placeholder="请输入说明"
          ></textarea>
        </el-form-item>

      </el-form>
      <div
        slot="footer"
        class="dialog-footer"
      >
        <el-button @click="classifyCancel">取 消</el-button>
        <el-button
          type="primary"
          @click="saveMenuDataAdd()"
        >确 定
        </el-button>
      </div>
    </el-dialog>
    <!--    编辑分类-->
    <el-dialog
      center
      stretch="true"
      width="500px"
      title="编辑分类信息"
      :visible.sync="editclassify"
      :close-on-click-modal="false"
      class="AddBox"
    >
      <el-form
        :model="editForm"
        :rules="rules"
        ref="editForm"
        label-width="110px"
        class="addDialog"
      >
        <el-form-item
          label="名称 :"
          prop="name"
        >
          <el-input v-model="editForm.name"></el-input>
        </el-form-item>
        <el-form-item
          label="有效期开始于 :"
          prop="dateStart"
        >
          <el-date-picker
            v-model="editForm.dateStart"
            type="date"
            placeholder="选择日期"
            value-format="yyyy-MM-dd"
          ></el-date-picker>
        </el-form-item>
        <el-form-item
          label="有效期岂止于 :"
          prop="dateEnd"
        >
          <el-date-picker
            v-model="editForm.dateEnd"
            type="date"
            placeholder="选择日期"
            value-format="yyyy-MM-dd"
          ></el-date-picker>
        </el-form-item>
        <el-form-item
          label="说明 :"
          prop="tip"
        >
          <textarea
            v-model="editForm.tip"
            :rows="4"
          ></textarea>
        </el-form-item>

      </el-form>
      <div
        slot="footer"
        class="dialog-footer"
      >
        <el-button @click="editclassifyCancel">取 消</el-button>
        <el-button
          type="primary"
          @click="saveMenuDataEdit()"
        >确 定
        </el-button>
      </div>
    </el-dialog>

    <!--    编辑设施-->
    <el-dialog
      center
      stretch="true"
      width="700px"
      top="4%"
      title="编辑设施信息"
      :visible.sync="editfacility"
      :close-on-click-modal="false"
      class="AddBox"
    >
      <el-table
        :data="tableDataList"
        border
        :row-style="{height:'10px'}"
      >
        <el-table-column
          prop="name"
          label="属性"
          align="center"
          width="120"
        ></el-table-column>
        <el-table-column
          prop="value"
          label="值"
          align="center"
        >
          <template slot-scope="scope">
            <span v-if="scope.row.name == '单元名称'">
              <el-input
                v-model="scope.row.value"
                clearable
                type="text"
              ></el-input>
            </span>
            <span v-else-if="scope.row.name == '经度'">
              <el-input
                v-model="scope.row.value"
                clearable
                type="number"
              ></el-input>
            </span>
            <span v-else-if="scope.row.name == '纬度'">
              <el-input
                v-model="scope.row.value"
                clearable
                type="number"
              ></el-input>
            </span>
            <span v-else-if="scope.row.name == '海拔'">
              <el-input
                v-model="scope.row.value"
                clearable
                type="number"
              ></el-input>
            </span>
            <span v-else-if="scope.row.name == '类型'">
             <span>{{ scope.row.value }}</span>
              <span
                style="padding-left:20px; box-sizing: border-box; color:blue; cursor: pointer;"
                @click="getEditDetail(tableDataList,scope.row)"
              >详 情</span>
            </span>
            <span v-else>{{ scope.row.value }}</span>
          </template>
        </el-table-column>
      </el-table>

      <div
        slot="footer"
        class="dialog-footer"
      >
        <el-button @click="editfacility = false">取 消</el-button>
        <el-button
          type="primary"
          @click="savefacilityEdit()"
        >确 定
        </el-button>
      </div>
    </el-dialog>
    <!--    编辑页面详情-->
    <el-dialog
      center
      width="70% "
      :title="entityDialogTitle"
      :visible.sync="entityDialogVisible"
      v-if="entityDialogVisible"
      top="1%"
      :close-on-click-modal="false"
    >
      <EditPage1
        ref="editComponent"
        :contentList="contentPageObj"
        style="max-height:710px;"
      ></EditPage1>
      <div
        slot="footer"
        class="dialog-footer"
        style="border-top:1px solid #eee; padding-top:15px;box-sizing: border-box;"
      >
        <el-button @click="entityDialogVisibleCancel">取 消</el-button>
      </div>

    </el-dialog>

    <!--    手动添加设施-->
    <el-dialog
      center
      stretch="true"
      top="1%"
      width="1000px"
      title="添加设施"
      :visible.sync="handadd"
      :close-on-click-modal="false"
      class="AddBox"
    >
      <el-form
        :model="handForm"
        :rules="rules"
        ref="handForm"
        label-width="110px"
        class="addDialog"
      >
        <div class="viewBox">
          <span class="viewleft">类型:</span>
          <span>
            <el-select
              v-model="handForm.classify"
              @change="selectName"
              style="width:78%;"
            >
            <el-option
              v-for="item in classifyList"
              :key="item.id"
              :label="item.text"
              :value="item.id"
            >
            </el-option>
          </el-select>

          </span>
        </div>
        <div class="viewBox">
          <span class="viewleft">名称:</span>
          <span>
             <el-input
               style="width:78%;"
               v-model="handForm.name"
             ></el-input>
          </span>
        </div>
        <div class="viewBox">
          <el-row>
            <el-col :span="3">
              <el-select v-model="handForm.lgSelected">
                <el-option
                  label="东经"
                  value="east"
                ></el-option>
                <el-option
                  label="西经"
                  value="west"
                ></el-option>
              </el-select>
            </el-col>
            <el-col
              :span="5"
              style="margin-left:8px;"
            >
              <el-row>
                <el-col :span="23">
                  <el-input
                    type="number"
                    v-model="handForm.lgtotal"
                    @change="changelg"
                  ></el-input>
                </el-col>
                <el-col
                  :span="1"
                  style="margin-top:-8px;"
                >°
                </el-col>
              </el-row>
            </el-col>
            <el-col :span="4">
              <el-row>
                <el-col :span="3">或</el-col>
                <el-col :span="20">
                  <el-input-number
                    style="width:98%;"
                    v-model="handForm.lgleft"
                    controls-position="right"
                    @change="handleChange"
                    :min="0"
                    :max="179"
                  ></el-input-number>
                </el-col>
                <el-col
                  :span="1"
                  style="margin-top:-8px;"
                >°
                </el-col>
              </el-row>
            </el-col>
            <el-col :span="4">
              <el-row>
                <el-col :span="23">
                  <el-input-number
                    style="width:98%;"
                    v-model="handForm.lgmiddle"
                    controls-position="right"
                    @change="handleChange1"
                    :min="0"
                    :max="60"
                  ></el-input-number>
                </el-col>
                <el-col
                  :span="1"
                  style="margin-top:-8px;"
                >'
                </el-col>
              </el-row>
            </el-col>
            <el-col :span="4">
              <el-row>
                <el-col :span="23">
                  <el-input-number
                    style="width:98%;"
                    v-model="handForm.lgright"
                    controls-position="right"
                    @change="handleChange2"
                    :min="0"
                    :max="60"
                  ></el-input-number>
                </el-col>
                <el-col
                  :span="1"
                  style="margin-top:-8px;"
                >"
                </el-col>
              </el-row>
            </el-col>
          </el-row>
        </div>
        <div class="viewBox">
          <el-row>
            <el-col :span="3">
              <el-select v-model="handForm.laSelected">
                <el-option
                  label="北纬"
                  value="north"
                ></el-option>
                <el-option
                  label="南纬"
                  value="south"
                ></el-option>
              </el-select>
            </el-col>
            <el-col
              :span="5"
              style="margin-left:8px;"
            >
              <el-row>
                <el-col :span="23">
                  <el-input
                    type="number"
                    v-model="handForm.latotal"
                    max="90"
                    @change="changela"
                  ></el-input>
                </el-col>
                <el-col
                  :span="1"
                  style="margin-top:-8px;"
                >°
                </el-col>
              </el-row>
            </el-col>
            <el-col :span="4">
              <el-row>
                <el-col :span="3">或</el-col>
                <el-col :span="20">
                  <el-input-number
                    style="width:98%;"
                    v-model="handForm.laleft"
                    controls-position="right"
                    @change="handleChange3"
                    :min="0"
                    :max="89"
                  ></el-input-number>
                </el-col>
                <el-col
                  :span="1"
                  style="margin-top:-8px;"
                >°
                </el-col>
              </el-row>
            </el-col>
            <el-col :span="4">
              <el-row>
                <el-col :span="23">
                  <el-input-number
                    style="width:98%;"
                    v-model="handForm.lamiddle"
                    controls-position="right"
                    @change="handleChange4"
                    :min="0"
                    :max="60"
                  ></el-input-number>
                </el-col>
                <el-col
                  :span="1"
                  style="margin-top:-8px;"
                >'
                </el-col>
              </el-row>
            </el-col>
            <el-col :span="4">
              <el-row>
                <el-col :span="23">
                  <el-input-number
                    style="width:98%;"
                    v-model="handForm.laright"
                    controls-position="right"
                    @change="handleChange5"
                    :min="0"
                    :max="60"
                  ></el-input-number>
                </el-col>
                <el-col
                  :span="1"
                  style="margin-top:-8px;"
                >"
                </el-col>
              </el-row>
            </el-col>
          </el-row>
        </div>
      </el-form>
      <div
        class="titlename"
        style="font-weight:bold;"
      >{{ handForm.title }} 列表
      </div>
      <div
        class="titlename"
        style="border-top:none; border-bottom:none;"
      >
       <span class="box1">
          <span class="tips">名称:</span><span><el-input
         style="width:200px;"
         v-model="searchName"
         @keyup.enter.native="searchEntInfo"
       ></el-input></span>
       </span>
        <span class="box1">
          <span class="tips">国家/地区:</span>
          <span>
            <el-select
              v-model="countryId"
              @change="changeCountry"
            >
            <el-option
              v-for="item in countryList"
              :key="item.id"
              :label="item.text"
              :value="item.id"
            >
            </el-option>
          </el-select>
          </span>
       </span>
        <span class="box1">
          <span class="tips">假想:</span>
          <span>
             <el-select
               v-model="isJX"
               @change="changeJX"
             >
               <el-option
                 v-for="item in isJXList"
                 :key="item.id"
                 :label="item.text"
                 :value="item.id"
               >
            </el-option>
          </el-select>
          </span>
       </span>
      </div>
      <div class="setTable">
        <el-table
          :data="tableData"
          style="max-height:452px; overflow-y: auto;"
          @row-click="selectRowName"
          border
        >
          <el-table-column
            prop="ID"
            label="#DBID"
            width="80"
            align="center"
          ></el-table-column>
          <el-table-column
            prop="Name"
            label="平台"
            :show-overflow-tooltip="true"
            align="center"
          ></el-table-column>
          <el-table-column
            prop="OperatorCountry"
            label="国家/地区"
            align="center"
          ></el-table-column>
          <el-table-column
            prop="YearCommissioned"
            label="服役"
            align="center"
          ></el-table-column>
          <el-table-column
            prop="YearDecommissioned"
            label="退役"
            align="center"
          ></el-table-column>
          <el-table-column
            prop="Hypothetical"
            label="假想"
            align="center"
          >
            <template slot-scope="scope">
              <span v-if="scope.row.Hypothetical=='true'">是</span>
              <span v-else>否</span>
            </template>
          </el-table-column>
        </el-table>

      </div>
      <div style="widht:100%; height:40px; margin-top:10px; line-height:40px; ">
        <el-pagination
          style="float: right; margin-right:10px; "
          background
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :popper-append-to-body="false"
          :current-page="startPage"
          :page-sizes="[10,15,20,50,100]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
        >
        </el-pagination>
      </div>
      <div
        slot="footer"
        class="dialog-footer"
      >
        <el-button @click="handCancel">取 消</el-button>
        <el-button
          type="primary"
          @click="submitHand()"
        >确 定
        </el-button>
      </div>
    </el-dialog>
    <!--    抽屉-->
    <el-drawer
      :visible.sync="drawer"
      size="20%"
      :modal="false"
      :with-header="false"
      :direction="direction"
      ref="closeDrawer1"
    >
      <div
        id="tableDetail"
        style="font-size:12px;"
      >
        <div style="font-size:14px;margin-bottom:15px; ">
          <span
            class="el-icon-d-arrow-left"
            style="color:blue; cursor: pointer;font-weight:bold;padding-right:15px;box-sizing: border-box;"
            @click="handleClose"
            title="关闭table"
          ></span>
          <span style="line-height:25px;font-weight:bold;font-size:12px;">{{ tableTitle }}</span>
        </div>
        <el-table
          :data="tableDataList"
          border
          :row-style="{height:'20px'} "
          style="font-size:12px;"
        >
          <el-table-column
            prop="name"
            label="属性"
            align="center"
            width="100"
            :show-overflow-tooltip="true"
          ></el-table-column>
          <el-table-column
            prop="value"
            label="值"
            align="center"
            :show-overflow-tooltip="true"
          ></el-table-column>
        </el-table>
        <div style="margin:15px 0px; font-weight:bold;font-size:12px;">设施下的单元列表</div>
        <el-table
          :data="tableDataListOther"
          border
          :row-style="{height:'20px'}"
          style="font-size:12px;"
        >
          <el-table-column
            prop="recordsname"
            label="名称"
            align="center"
            width="50"
            :show-overflow-tooltip="true"
          ></el-table-column>
          <el-table-column
            prop="AC_DBID"
            label="数据库id"
            align="center"
            :show-overflow-tooltip="true"
            width="50"
          ></el-table-column>
          <el-table-column
            prop="Loadout_ID"
            label="挂载id"
            align="center"
            width="48"
            :show-overflow-tooltip="true"
          ></el-table-column>
          <el-table-column
            prop="ReadyTime_Mins"
            label="出动准备时间"
            align="center"
            :show-overflow-tooltip="true"
          ></el-table-column>
        </el-table>
      </div>
    </el-drawer>
  </div>
</template>

<script>
import $ from 'jquery'
import axios from 'axios'
import * as Cesium from 'cesium'
// let Cesium=reuire('cesium');
import { getTableInfo, getUtilInfoById } from '@/api/army'
import { modelTree } from '@/api/baseData'
import EditPage1 from '@/components/common/EditPage1'
import {
  addDir,
  editDir,
  editFile,
  deleteDir,
  getDirEditInfoById,
  getUtilInfoByIds,
  setNodeIsshow,
  entityInfo,
  getCountryList,
  getDatagridDataList,
  addFacilities,
  showIcon
} from '@/api/earth'

export default {
  name: 'index',
  components: { EditPage1 },
  data() {
    return {
      publicPath: process.env.BASE_URL,
      earthMap: '',
      positions: {
        position: [],
        image: '',
        width: '15',
        height: '15',
        show: true
      },
      deployTreeData: [],
      defaultProps: {
        children: 'children',
        label: 'label'
      },
      locationInfo: {
        type: Object,
        required: true
      },
      menuType: 'deploy',
      tableTitle: '',
      tableDataList: [],
      tableDataListOther: [],
      showTable: false,
      beDir: '',
      guid: '',
      prentName: '',
      parentid: '',
      baseMenuVisible1: false,
      baseMenuVisible2: false,
      baseMenuVisible3: false,
      addclassify: false, //添加分类
      editclassify: false, //编辑分类
      editfacility: false, //编辑设施
      handadd: false, //手动添加
      selectparentid: '', //选中的id
      addForm: {
        name: '',
        dateStart: '',
        dateEnd: '',
        content: ''
      }, //添加
      editForm: {
        name: '',
        dateStart: '',
        dateEnd: '',
        tip: ''
      }, //编辑
      rules: {
        name: [
          { required: true, message: '请输入名称', trigger: 'blur' }
        ],
        dateStart: [
          { required: true, message: '请选择日期', trigger: 'change' }
        ],
        dateEnd: [
          { required: true, message: '请选择日期', trigger: 'change' }
        ]

      },
      //详情插件
      //弹窗的数据信息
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
      //手动添加form
      handForm: {
        classify: 'Facility',
        name: '',
        nameID: '',
        GUID: '',
        lgSelected: 'east',
        longitude: '',
        lgtotal: '0.000000',
        lgleft: 0,
        lgmiddle: 0,
        lgright: 0,
        laSelected: 'north',
        latitude: '',
        latotal: '0.000000',
        laleft: 0,
        lamiddle: 0,
        laright: 0,
        title: '地面兵力与设施'
      },
      classifyList: [
        {
          id: 'Aircraft',
          text: '飞机'
        }, {
          id: 'Ship',
          text: '水面舰艇'
        }, {
          id: 'Submarine',
          text: '潜艇'
        }, {
          id: 'Facility',
          text: '地面兵力与设施'

        }
      ],
      searchName: '', //搜索
      countryId: '',
      countryList: [], //国家
      isJX: '',
      isJXList: [
        {
          id: -1,
          text: '显示所有平台',
          selected: true
        }, {
          id: 0,
          text: '仅显示已列装平台'
        }, {
          id: 1,
          text: '仅显示假想的平台'
        }
      ],
      total: 0,
      startPage: 1,
      pageSize: 10,
      tableData: [],
      zong: false,
      showSelectNode: true,
      nodeGuid: '',
      newGuid: '',
      flgName: '',  //账号
      accountType: '',
      wwd: {}, //保存地图
      //地图右边详情抽屉
      drawer: false,
      direction: 'rtl',
      viewer: '',
      leftHandler: '',
      mouseMove: '',
      mouseLng: '',
      mouseLat: '',
      // 权限
      deployMenuCode: '',
      deployAuthorType: '',
      roleAuth: '',
      isHandle: false
    }
  },
  created() {
    this.flgName = window.localStorage.getItem('username') //获取当前登录用户；
    this.accountType = window.localStorage.getItem('accountType') //获取当前登录用户（主要是判断是否是未来指挥官账号登陆类型位1）；

    if (window.localStorage.getItem('roleAuth') == '其他') {
      this.deployMenuCode = window.localStorage.getItem('deployMenuCode')
      this.deployAuthorType = window.localStorage.getItem('deployAuthorType')
      this.roleAuth = window.localStorage.getItem('roleAuth')
    } else if (window.localStorage.getItem('roleAuth') == '管理员') {
      this.roleAuth = window.localStorage.getItem('roleAuth')
    }
    this.mouseLng = ''
    this.mouseLat = ''
  },
  mounted() {
    this.viewer = new Cesium.Viewer('cesiumContainer', {
      geocoder: false,
      timeline: false,
      fullscreenButton: false,
      animation: false,
      shouldAnimate: false,
      imageryProvider: new Cesium.TileMapServiceImageryProvider({
        url: Cesium.buildModuleUrl('Assets/Textures/NaturalEarthII')
        // url:'http://localhost:8080/cesium/Assets/Textures/NaturalEarthII'
      }),
      baseLayerPicker: false
    })
    this.viewer.camera.flyTo({
      destination: Cesium.Cartesian3.fromDegrees(103.84, 31.15, 17850000),
      orientation: {
        heading: Cesium.Math.toRadians(348.4202942851978),
        pitch: Cesium.Math.toRadians(-89.74026687972041),
        roll: Cesium.Math.toRadians(0)
      },
      complete: function callback() {
      }
    })
    this.viewer.cesiumWidget.creditContainer.style.display = 'none'
    setTimeout(() => {
      let mouseMove = new Cesium.ScreenSpaceEventHandler(this.viewer.scene.canvas)
      mouseMove.setInputAction(movement => {
        let cartesian = this.viewer.scene.camera.pickEllipsoid(movement.endPosition)
        let lng = ''
        let lat = ''
        let tip = ''
        let tip1 = ''
        if (cartesian) {
          let cartographic = Cesium.Cartographic.fromCartesian(cartesian)
          lng = Cesium.Math.toDegrees(cartographic.longitude)
          lat = Cesium.Math.toDegrees(cartographic.latitude)
          if (lng.toString().indexOf('-') == '-1') {
            tip = 'E'
          } else {
            tip = 'W'
            lng = lng.toString().slice(1)
          }
          if (lat.toString().indexOf('-') == '-1') {
            tip1 = 'N'
          } else {
            tip1 = 'S'
            lat = lat.toString().slice(1)
          }
          this.mouseLng = Number(lng).toFixed(6) + '°' + tip
          this.mouseLat = Number(lat).toFixed(6) + '°' + tip1
        }
      }, Cesium.ScreenSpaceEventType.MOUSE_MOVE)

    }, 200)
  },
  watch: {
    locationInfo() {
      this.viewer.entities.removeAll()
      for (let ces of this.locationInfo.nodes) {
        let pt = this.positions
        pt.position = [parseFloat(ces.longitude), parseFloat(ces.latitude), 0]
        //
        // pt.image = 'data:image/png;base64,' + ces.iconimage;
        this.viewer.entities.add({
          position: Cesium.Cartesian3.fromDegrees(parseFloat(ces.longitude), parseFloat(ces.latitude), 0),
          name: '地图',
          point: {
            pixelSize: 0,
            color: Cesium.Color.TRANSPARENT,
            outlineColor: Cesium.Color.WHITE.withAlpha(0.9)
            // outlineWidth:10.0
          },
          label: {
            text: ces.label,
            font: '5pt momospace',
            outlineWidth: 0,
            fill: false,
            style: Cesium.LabelStyle.FILL_AND_OUTLINE,
            // fillColor: Cesium.Color.BLACK,
            // fillColor: Cesium.Color.fromCssColorString('#333'),
            verticalOrigin: Cesium.VerticalOrigin.BOTTOM,
            pixelOffset: new Cesium.Cartesian2(1, 25)
          },
          billboard: {
            image: 'data:image/png;base64,' + ces.iconimage,
            width: 25,
            height: 25
          }
        })
        // this.viewer.flyTo(pt.position)
        this.viewer.camera.flyTo({
          destination: Cesium.Cartesian3.fromDegrees(parseFloat(ces.longitude), parseFloat(ces.latitude), 5000000),
          duration: 2
        })
      }
    }
  },
  methods: {
    handleDeployNodeClick(data) {
      this.EntityTypeCode = 'db_deployfile'
      this.tableLabel = []
      this.currentPage = 1
      this.pageSize = 50
      this.nodeGuid = data.guid
      this.newGuid = data.guid
      this.getTableInfo(this.menuType, this.EntityTypeCode, data.guid, 1, 100, data)
      this.getDetail(data)
    },
    loadDeployNode(node, resolve) {
      // 2020/4/24 邓康欣 触发该方法的条件：1、前台树初始化2、点击树的展开图标
      let nodeId = node.data.guid
      if (node.data.length == 0) {
        // 前台树初始化
        this.tableData = []
        this.tableLabe = []
        this.getNodeIfo('hsfw-deployfile-00000000000001', 'deploy', 'NO').then((val) => {
          this.deployTreeData = val
        })
      } else {
        // 点击树的展开图标
        this.getNodeIfo(nodeId, 'deploy', 'NO').then((val) => {
          resolve(val)
        })
      }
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
      newParams.append('flag', '')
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
          } else {
            _this.tableData = null
            _this.totalNum = null
          }
        })
        .catch(error => {
          _this.$message.error(error.toString())
        })
    },
    getNodeIfo(nodeID, treeType, ifAllNode) {
      let _this = this
      let newParams = new URLSearchParams()
      newParams.append('parentID', nodeID)
      newParams.append('treeType', treeType)
      newParams.append('ifAllNode', ifAllNode)
      return new Promise((resolve) => {
        modelTree(newParams)
          .then(res => {
            // 20200426 邓康欣 有无数据都需要返回。如果为空数组，el-tree把节点状态变为文件，否则为目录
            resolve(res.obj)
          })
          .catch(error => {
            _this.$message.error(error.toString())
          })
      })
    },
    baseRightMenu(element, data) {
      this.selectparentid = data.guid
      this.beDir = data.beDir
      this.guid = data.guid
      this.prentName = data.label
      this.parentid = data.parentid
      this.zong = false
      // 禁用网页右键菜单
      document.oncontextmenu = new Function('return false;')
      this.baseMenuVisible1 = true
      let menu = document.querySelector('#baseMenu')
      let MouseEvent = element
      menu.style = 'position: fixed; left: ' + (MouseEvent.clientX + 20) + 'px' + '; top: ' + (MouseEvent.clientY - 25) + 'px; z-index: 999; cursor:pointer;'
    },
    addBt() {
      this.baseMenuVisible2 = true
    },
    addSs() {
      this.baseMenuVisible3 = true
    },
    otherBox1() {
      this.baseMenuVisible2 = false
      this.baseMenuVisible3 = false
    },
    otherBox2() {
      this.baseMenuVisible3 = false
    },
    otherBox() {
      this.baseMenuVisible1 = false
      this.baseMenuVisible2 = false
      this.baseMenuVisible3 = false
    },
    //添加分类
    addVClassify() {
      this.addclassify = true
      this.addForm.name = ''
      this.addForm.dateStart = ''
      this.addForm.dateEnd = ''
      this.addForm.content = ''
      this.$refs['addForm'].resetFields()
    },
    //保存添加分类
    saveMenuDataAdd() {
      this.$refs['addForm'].validate((valid) => {
        if (valid) {
          let data = {
            parentdirguid: this.selectparentid,
            deployfilename: this.addForm.name,
            validfrom: this.addForm.dateStart,
            validuntil: this.addForm.dateEnd,
            comments: this.addForm.content
          }
          addDir(data).then((res) => {
            if (res.code == '200') {
              this.addclassify = false
              this.zong = false
              this.getNodeIfo('hsfw-deployfile-00000000000001', 'deploy', 'NO').then((val) => {
                this.deployTreeData = val
              })
              this.$message.success('添加成功')
              this.$refs['addForm'].resetFields()
              this.selectparentid = ''
            }
          }).catch(error => {
            this.$message.error(error.toString())
            this.selectparentid = ''
          })

        } else {
          return false

        }

      })

    },
    classifyCancel() {
      this.addclassify = false
      this.zong = false
      this.selectparentid = ''
    },
    //编辑分类
    initEditNode() {
      if (this.beDir == true) {
        this.editclassify = true
        let data = {
          guid: this.selectparentid
        }
        getDirEditInfoById(data).then((res) => {
          if (res.code == '200') {
            this.editForm.tip = res.obj.Comments
            this.editForm.name = res.obj.deployfilename
            this.editForm.dateStart = res.obj.ValidFrom
            this.editForm.dateEnd = res.obj.ValidUntil
          } else {

          }
        }).catch(error => {
          _this.$message.error(error.toString())
        })

      } else {
        this.editfacility = true
        let data = {
          guid: this.guid,
          beDir: this.beDir
        }
        getUtilInfoByIds(data).then((res) => {
          if (res.code == '200') {
            this.tableDataList = res.obj.fileInfoData
            this.tableDataListOther = res.obj.unitData
          } else {
            this.$message.error(res.message)
          }
        }).catch(error => {
          this.$message.error(error.toString())
        })

      }

    },
    // 提交编辑分类
    saveMenuDataEdit() {
      this.$refs['editForm'].validate((valid) => {
        if (valid) {
          let data = {
            guid: this.selectparentid,
            deployfilename: this.editForm.name,
            validfrom: this.editForm.dateStart,
            validuntil: this.editForm.dateEnd,
            comments: this.editForm.tip
          }
          editDir(data).then((res) => {
            if (res.code == '200') {
              this.editclassify = false
              this.zong = false
              this.getNodeIfo('hsfw-deployfile-00000000000001', 'deploy', 'NO').then((val) => {
                this.deployTreeData = val
              })
              this.$message.success('编辑成功')
              this.$refs['editForm'].resetFields()
            }
          }).catch(error => {
            this.$message.error(error.toString())
          })

        } else {
          return false

        }

      })

    },
    editclassifyCancel() {
      this.zong = false
      this.editclassify = false
    },
    savefacilityEdit() {
      let membername = ''
      let longitude = ''
      let latitude = ''
      let altitude = ''
      this.tableDataList.forEach((item) => {
        if (item.name == '单元名称') {
          membername = item.value
        }
        if (item.name == '经度') {
          longitude = item.value
        }
        if (item.name == '纬度') {
          latitude = item.value
        }
        if (item.name == '海拔') {
          altitude = item.value
        }
      })

      let data = {
        membername: membername,
        longitude: longitude,
        latitude: latitude,
        altitude: altitude,
        guid: this.guid
      }
      editFile(data).then((res) => {
        if (res.code == '200') {
          this.editfacility = false
        } else {
          this.$message.error(res.message)
        }
      }).catch(error => {
        this.$message.error(error.toString())
      })

    },

    //获取数据详情
    getDetail(val) {
      this.tableTitle = val.label + '  属性'
      let data = {
        guid: val.guid,
        beDir: val.beDir
      }
      getUtilInfoByIds(data).then((res) => {
        if (res.code == '200') {
          if (val.beDir == true) {
            this.tableDataList = res.obj.dirInfoData
          } else {
            this.tableDataList = res.obj.fileInfoData
          }

        } else {
          this.$message.error(res.message)
        }

      }).catch(error => {
        this.$message.error(error.toString())
      })

    },
    showTable1() {
      this.drawer = true
    },
    //删除目录
    deleteNode() {
      let data = {
        guid: this.guid,
        beDir: this.beDir
      }
      this.$confirm('确定要将当前部署及其下属的所有设施数据从数据库中删除吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteDir(data).then((res) => {
          if (res.code == '200') {
            this.$message.success('删除成功')
            this.getNodeIfo('hsfw-deployfile-00000000000001', 'deploy', 'NO').then((val) => {
              this.deployTreeData = val
            })
          } else {
            this.$message.error(res.message)
          }
        }).catch(error => {
          this.$message.error(error.toString())
        })
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消删除'
        })
      })

    },
    nodeShow() {
      let data = {
        guid: this.guid,
        beDir: this.beDir
      }
      setNodeIsshow(data).then((res) => {
        if (res.code == '200') {
          this.$message.success(res.message)

        } else {
          this.$message.error(res.message)
        }
      }).catch(error => {
        this.$message.error(error.toString())
      })

    },

    //编辑进入详情页面
    getEditDetail(val, row) {
      let guid = ''
      let dialogTitle = ''
      val.forEach((item) => {
        if (item.name == '单元名称') {
          dialogTitle = item.value + '详情'
        }
        guid = item.Member_DBGUID
      })
      let newParams = new URLSearchParams()
      newParams.append('guid', guid)
      newParams.append('tableName', 'data' + row.type)
      newParams.append('componentNumber', '-1')

      entityInfo(newParams).then((res) => {
        if (res.code == '200') {
          let list = res.obj
          this.contentPageObj.tableList = list
          this.entityDialogVisible = true
          this.entityDialogTitle = dialogTitle
        } else {
          this.$message.error(res.message)
        }
      }).catch(error => {
        this.$message.error(error.toString())
      })
    },
    entityDialogVisibleCancel() {
      this.entityDialogVisible = false
    },
    //手动添加
    handAdd() {
      this.handadd = true
      this.isHandle = false,
        this.isJX = this.isJXList[0].id
      this.getCountry()
      setTimeout(() => {
        let id = this.countryList.filter(item => {
          return item.id == '1001'
        })
        this.countryId = id[0].id
        this.getDetailList()
      }, 300)

    },
    handleChange(newValue, oldValue) {
      var i = this.handForm.lgtotal.split('.')[0]
      var j = this.handForm.lgtotal.split('.')[1]
      if (newValue > oldValue) {
        let newI = Number(i) + Number(newValue - oldValue)
        this.handForm.lgtotal = newI + '.' + j
      } else {
        let newI = Number(i) - Number(oldValue - newValue)
        this.handForm.lgtotal = newI + '.' + j
      }
    },
    handleChange1(newValue, oldValue) {
      var dfm = this.ToDigital(this.handForm.lgleft, this.handForm.lgmiddle, this.handForm.lgright, 6)
      if (this.handForm.lgleft == 0 && this.handForm.lgmiddle == 0 && this.handForm.lgright == 0) {
        this.handForm.lgtotal = 0.000000
      } else {
        this.handForm.lgtotal = dfm
      }
      if (newValue == 60) {
        this.handForm.lgleft += 1
        this.handForm.lgmiddle = '0'
      }
    },
    handleChange2(newValue, oldValue) {
      var dfm = this.ToDigital(this.handForm.lgleft, this.handForm.lgmiddle, this.handForm.lgright, 6)
      if (this.handForm.lgleft == 0 && this.handForm.lgmiddle == 0 && this.handForm.lgright == 0) {
        this.handForm.lgtotal = 0.000000
      } else {
        this.handForm.lgtotal = dfm
      }
      if (newValue == 60) {
        this.handForm.lgmiddle += 1
        this.handForm.lgright = '0'
      }

    },
    handleChange3(newValue, oldValue) {
      var i = this.handForm.latotal.split('.')[0]
      var j = this.handForm.latotal.split('.')[1]
      if (newValue > oldValue) {
        let newI = Number(i) + Number(newValue - oldValue)
        this.handForm.latotal = newI + '.' + j
      } else {
        let newI = Number(i) - Number(oldValue - newValue)
        this.handForm.latotal = newI + '.' + j
      }

    },
    handleChange4(newValue, oldValue) {
      var dfm = this.ToDigital(this.handForm.laleft, this.handForm.lamiddle, this.handForm.laright, 6)
      if (this.handForm.laleft == 0 && this.handForm.lamiddle == 0 && this.handForm.laright == 0) {
        this.handForm.latotal = 0.000000
      } else {
        this.handForm.latotal = dfm
      }
      if (newValue == 60) {
        this.handForm.laleft += 1
        this.handForm.lamiddle = '0'
      }

    },
    handleChange5(newValue, oldValue) {
      var dfm = this.ToDigital(this.handForm.laleft, this.handForm.lamiddle, this.handForm.laright, 6)
      if (this.handForm.laleft == 0 && this.handForm.lamiddle == 0 && this.handForm.laright == 0) {
        this.handForm.latotal = 0.000000
      } else {
        this.handForm.latotal = dfm
      }
      if (newValue == 60) {
        this.handForm.lamiddle += 1
        this.handForm.laright = '0'
      }

    },
    changelg(val) {
      if (val > 180.000000) {
        this.$message.info('经度最大值为180.000000')
        this.handForm.lgtotal = '180.000000'
      }
      if (this.handForm.lgtotal.indexOf('.') != -1) {
        this.handForm.lgtotal = parseFloat(this.handForm.lgtotal).toFixed(6)
      } else {
        this.handForm.lgtotal = this.handForm.lgtotal + '.000000'
      }
      let nowlg = this.ToDegrees(this.handForm.lgtotal)
      let fenmiao = nowlg.split(',')
      this.handForm.lgleft = fenmiao[0]
      this.handForm.lgmiddle = fenmiao[1]
      this.handForm.lgright = parseInt(fenmiao[2])

    },
    changela(val) {
      if (val > 90.000000) {
        this.$message.info('经度最大值为90.000000')
        this.handForm.latotal = '89.000000'
      }
      if (this.handForm.latotal.indexOf('.') != -1) {
        this.handForm.latotal = parseFloat(this.handForm.latotal).toFixed(6)
      } else {
        this.handForm.latotal = this.handForm.latotal + '.000000'
      }
      let nowlg = this.ToDegrees(this.handForm.latotal)
      let fenmiao = nowlg.split(',')
      this.handForm.laleft = fenmiao[0]
      this.handForm.lamiddle = fenmiao[1]
      this.handForm.laright = parseInt(fenmiao[2])
    },
    selectName(val) {
      let name = this.classifyList.filter(item => {
        return item.id == val
      })
      this.handForm.title = name[0].text
      this.getDetailList()
    },
    //获取国家列表

    getCountry() {
      let data1 = {}
      getCountryList(data1).then((res) => {
        // let data = [{text: '所有', id: '-1'}];
        let data = []
        data = data.concat(res.obj)
        this.countryList = data
      })

    },
    //获取手动详情列表
    getDetailList() {
      let data = {
        startPage: this.startPage,
        pageSize: this.pageSize,
        type: this.handForm.classify,
        isJX: this.isJX,
        searchName: this.searchName,
        countryId: this.countryId
      }
      getDatagridDataList(data).then((res) => {
        if (res.code == '200') {
          this.tableData = res.obj.data
          this.total = res.obj.number
        }
      })

    },
    //分页
    handleSizeChange(val) {
      this.pageSize = val
      this.startPage = this.startPage
      this.getDetailList()

    },
    //基础数据、部队编制当前页修改后触发的方法
    handleCurrentChange(val) {
      this.startPage = val
      this.getDetailList()
    },
    //假象搜索
    changeJX() {
      this.getDetailList()
    },
    //国家搜索
    changeCountry() {
      this.getDetailList()
    },
    //名称搜索
    searchEntInfo() {
      this.getDetailList()
    },
    //点击table row 获取数据
    selectRowName(row) {
      this.handForm.name = row.Name
      this.handForm.nameID = row.ID
      this.handForm.GUID = row.GUID
    },
    ToDegrees(val) {
      if (typeof (val) == 'undefined' || val == '') {
        return ''
      }
      var i = val.indexOf('.')
      var strDu = i < 0 ? val : val.substring(0, i)//获取度
      var strFen = 0
      var strMiao = 0
      if (i > 0) {
        var strFen = '0' + val.substring(i)
        strFen = strFen * 60 + ''
        i = strFen.indexOf('.')
        if (i > 0) {
          strMiao = '0' + strFen.substring(i)
          strFen = strFen.substring(0, i)
          strMiao = strMiao * 60 + ''
          i = strMiao.indexOf('.')
          strMiao = strMiao.substring(0, i + 4)//取到小数点后最多六位
          strMiao = parseFloat(strMiao).toFixed(2)//精确到小数点后2位
        }
      }
      return strDu + ',' + strFen + ',' + strMiao
    },
    //度分秒转度
    ToDigital(strDu, strFen, strMiao, len) {
      len = (len > 6 || typeof (len) == 'undefined') ? 6 : len//精確到小數點最多六位
      strDu = (typeof (strDu) == 'undefined' || strDu == '') ? 0 : parseFloat(strDu)
      strFen = (typeof (strFen) == 'undefined' || strFen == '') ? 0 : parseFloat(strFen) / 60
      strMiao = (typeof (strMiao) == 'undefined' || strMiao == '') ? 0 : parseFloat(strMiao) / 3600
      var digital = strDu + strFen + strMiao
      if (digital == 0) {
        return ''
      } else {
        return digital.toFixed(6)
      }
    },

    //提交手动添加
    submitHand() {
      if (this.handForm.lgSelected == 'west') {
        this.handForm.lgtotal = '-' + this.handForm.lgtotal
      }
      if (this.handForm.laSelected == 'south') {
        this.handForm.latotal = '-' + this.handForm.latotal
      }
      //先调取获取信息的接口
      let data = {
        member_dbid: this.handForm.nameID,
        member_dbguid: this.handForm.GUID,
        membertype: this.handForm.classify,
        membername: this.handForm.name,
        parentgroupname: this.prentName,
        longitude: this.handForm.lgtotal,
        latitude: this.handForm.latotal,
        altitude: '0.0',
        loadoutid: '0',
        orientation: '0.0',
        parentguid: this.guid,
        isshow: 1
      }
      addFacilities(data).then((res) => {
        if (res.code == '200') {
          this.getNodeIfo('hsfw-deployfile-00000000000001', 'deploy', 'NO').then((val) => {
            this.deployTreeData = val
          })
          this.$message.success('添加成功')
          this.handadd = false
          this.handForm = {
            classify: 'Facility',
            name: '',
            nameID: '',
            GUID: '',
            lgSelected: 'east',
            longitude: '',
            lgtotal: '0.000000',
            lgleft: 0,
            lgmiddle: 0,
            lgright: 0,
            laSelected: 'north',
            latitude: '',
            latotal: '0.000000',
            laleft: 0,
            lamiddle: 0,
            laright: 0,
            title: '地面兵力与设施'
          }
          if (this.isHandle == true) {
            this.leftHandler.removeInputAction(Cesium.ScreenSpaceEventType.LEFT_CLICK) //移除地图上的点击事件
          }
          this.isHandle = false
        } else {
          if (this.isHandle == true) {
            this.leftHandler.removeInputAction(Cesium.ScreenSpaceEventType.LEFT_CLICK) //移除地图上的点击事件
          }
          this.$message.error(res.message)
          this.isHandle = false
        }
      }).catch(error => {
        if (this.isHandle == true) {
          this.leftHandler.removeInputAction(Cesium.ScreenSpaceEventType.LEFT_CLICK) //移除地图上的点击事件
        }
        this.$message.error(error.toString())
        this.isHandle = false
      })

    },
    //取消
    handCancel() {
      this.handadd = false
      this.handForm = {
        classify: 'Facility',
        name: '',
        nameID: '',
        GUID: '',
        lgSelected: 'east',
        longitude: '',
        lgtotal: '0.000000',
        lgleft: 0,
        lgmiddle: 0,
        lgright: 0,
        laSelected: 'north',
        latitude: '',
        latotal: '0.000000',
        laleft: 0,
        lamiddle: 0,
        laright: 0,
        title: '地面兵力与设施'
      }
      if (this.isHandle == true) {
        this.leftHandler.removeInputAction(Cesium.ScreenSpaceEventType.LEFT_CLICK) //移除地图上的点击事件
      }
      this.isHandle = false
    },
    //添加一级文件
    AddLevelOne(element) {
      // 禁用网页右键菜单
      document.oncontextmenu = new Function('return false;')
      this.baseMenuVisible1 = false
      this.zong = true
      let menu = document.querySelector('#zongBox')
      let MouseEvent = element
      menu.style = 'position: fixed; left: ' + (MouseEvent.clientX + 20) + 'px' + '; top: ' + (MouseEvent.clientY - 25) + 'px; z-index: 999; cursor:pointer;'
    },
    //添加一级目录
    addLevel() {
      this.addclassify = true
      this.selectparentid = 'hsfw-deployfile-00000000000001'
    },

    //初始地图=====迁地图
    viod() {
      // 为canvas 创建一个 WorldWindow
      var wwd = new WorldWind.WorldWindow('cesiumContainerNew')
      this.wwd = wwd
      // 在WorldWindow的地球上添加一些图像层
      wwd.addLayer(new WorldWind.BMNGOneImageLayer())
      wwd.addLayer(new WorldWind.BMNGLandsatLayer())

      // 在WorldWindow 上添加一个指南针，一个坐标显示和一些视图控制器
      // wwd.addLayer(new WorldWind.CompassLayer());
      wwd.addLayer(new WorldWind.CoordinatesDisplayLayer(wwd))
      // wwd.addLayer(new WorldWind.ViewControlsLayer(wwd));
      var placemarkLayer = new WorldWind.RenderableLayer()
      wwd.addLayer(placemarkLayer)
      var placemarkAttributes = new WorldWind.PlacemarkAttributes(null)
      placemarkAttributes.imageOffset = new WorldWind.Offset(
        WorldWind.OFFSET_FRACTION, 0.3,
        WorldWind.OFFSET_FRACTION, 0.0)
      placemarkAttributes.labelAttributes.offset = new WorldWind.Offset(
        WorldWind.OFFSET_FRACTION, 0.5,
        WorldWind.OFFSET_FRACTION, 1.0)
      wwd.navigator.lookAtLocation = { latitude: 36, longitude: 103.8 }//初始化为中国地理中心。
      // var serviceAddress = "192.168.1.1:8085/wms?service=WMS&request=GetCapabilities&version=1.3.0";
    },
    //点击地球旋转
    clickLocaltion(lat, lon) {
      this.wwd.goTo(new WorldWind.Location(lat, lon))
    },
    // 在地球上添加标注点
    setPosOnearthMap(utilid, lat, log, img, iconType, name) {
      // debugger
      var userPro = {
        id: 0,       // 点（线，区域）的id
        type: 0,     // 当前点所属类型(0表示util,1表示point，2表示line,3表示area)
        obj: {},     // 标绘的对象（用于移除）
        name: ''    // 用于显示名称
      }
      var curdatas = new Map()
      let str = utilid.slice(0, 1)
      if (str.match(/^[0-9]*[1-9][0-9]*$/) == null) {
        userPro.id = NaN
      } else {
        userPro.id = parseInt(utilid)
      }
      userPro.type = 0
      userPro.name = name
      this.wwd.addLayer(placemarkLayer)
      var placemarkAttributes = new WorldWind.PlacemarkAttributes(null)
      var placemark = new WorldWind.Placemark(new WorldWind.Position(lat, log, 1), false, placemarkAttributes)
      placemarkAttributes.imagesColor = WorldWind.Color.WHITE
      placemarkAttributes.imageOffset = new WorldWind.Offset(
        WorldWind.OFFSET_FRACTION, 0.3,
        WorldWind.OFFSET_FRACTION, 0.0)
      placemarkAttributes.labelAttributes.offset = new WorldWind.Offset(
        WorldWind.OFFSET_FRACTION, 0.5,
        WorldWind.OFFSET_FRACTION, 1.0)
      //本地写死
      // let baseurl=this.baseurl;
      // let url='/images/'+ iconType + '.jpg';
      // placemarkAttributes.imageSource =  baseurl + ur l;

      //请求接口
      let params = new FormData()
      params.append('IconType', iconType)
      let type = 'image/png'
      let service = axios.create({
        baseURL: process.env.VUE_APP_BASE_API,
        timeout: 1000 * 180
      })
      service({
        method: 'post',
        url: '/home/basic-data/getArmyIconImageByIconType',
        responseType: 'blob',
        data: params
      }).then(res => {
        let blob = new Blob([res.data], { type: type })
        const qrurl = window.URL.createObjectURL(blob)
        placemarkAttributes.imageSource = qrurl
      }).catch(error => {
        this.$message.error(error.toString())
      })
      placemarkAttributes.imagesScale = 0.5
      placemarkAttributes._imageScale = 0.5
      placemark.label = name
      placemark.altitudeMode = WorldWind.CLAMP_TO_GROUND
      placemark.alwaysOnTop = true
      placemark.userProperties = userPro
      placemark.attributes = placemarkAttributes
      placemark.attributes._labelAttributes._font._size = 10
      placemarkLayer.addRenderable(placemark)
      userPro.obj = placemark
      curdatas['info'] = userPro
      curdatas['obj'] = placemark
      earthDatasManager['util'][utilid] = curdatas
    },

    isShowIcon() {
      let newParams = new URLSearchParams()
      newParams.append('treeType', 'deploy')
      newParams.append('tableName', 'db_deployfile')
      newParams.append('parentId', this.guid)
      newParams.append('startPage', 1)
      newParams.append('pageNum', 200)
      newParams.append('countryNum', '')
      newParams.append('name', '')
      newParams.append('id', '')
      newParams.append('flag', '')
      showIcon(newParams).then(res => {
        if (res.code == 200) {
          res.obj.nodes.forEach((item) => {
            this.clickLocaltion(item.latitude, item.longitude)
            this.setPosOnearthMap(item.guid, item.latitude, item.longitude, item.iconimage, item.iconType, item.label)
          })
        }
      })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    isHiddenIcon() {
      let newParams = new URLSearchParams()
      newParams.append('treeType', 'deploy')
      newParams.append('tableName', 'db_deployfile')
      newParams.append('parentId', this.guid)
      newParams.append('startPage', 1)
      newParams.append('pageNum', 200)
      newParams.append('countryNum', '')
      newParams.append('name', '')
      newParams.append('id', '')
      newParams.append('flag', '')
      showIcon(newParams).then(res => {
        if (res.code == 200) {
          res.obj.nodes.forEach((item) => {
            this.removePosFromEarthByPos(item.guid, item.label, item.latitude, item.longitude)
          })
        }
      })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    removePosFromEarthByPos(utilid, lat, lon) {
      if (earthDatasManager.util[utilid]) {
        if (typeof earthDatasManager.util[utilid] != 'undefined ') {
          this.clickLocaltion(lat, lon)
          placemarkLayer.removeRenderable(earthDatasManager.util[utilid].obj)
          delete earthDatasManager.util[utilid]
        }
      }
    },
    // 关闭抽屉
    handleClose() {
      this.$refs.closeDrawer1.closeDrawer()
    },

    ScreenClick() {
      let _self = this
      _self.isHandle = true
      _self.$confirm('在地图上点击鼠标左键地球选点后添加设施！', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(() => {
        _self.leftHandler && _self.leftHandler.destroy()
        _self.leftHandler = new Cesium.ScreenSpaceEventHandler(_self.viewer.scene.canvas)
        _self.leftHandler.setInputAction(event => {
          let cartesian = _self.viewer.camera.pickEllipsoid(event.position)
          let cartographic = Cesium.Cartographic.fromCartesian(cartesian)
          let lng = Cesium.Math.toDegrees(cartographic.longitude)
          let lat = Cesium.Math.toDegrees(cartographic.latitude)
          if (lng.toString().indexOf('-') == '-1') {
            _self.handForm.lgSelected = 'east'
          } else {
            _self.handForm.lgSelected = 'west'
            lng = lng.toString().slice(1)
          }
          if (lat.toString().indexOf('-') == '-1') {
            _self.handForm.laSelected = 'north'
          } else {
            _self.handForm.laSelected = 'south'
            lat = lat.toString().slice(1)
          }
          _self.handForm.lgtotal = Number(lng).toFixed(6)
          _self.handForm.latotal = Number(lat).toFixed(6)
          _self.LGDDDtoDMS(_self.handForm.lgtotal)
          _self.LADDDtoDMS(_self.handForm.latotal)
          this.handadd = true
          //获取列表数据
          this.isJX = this.isJXList[0].id
          this.getCountry()
          setTimeout(() => {
            let id = this.countryList.filter(item => {
              return item.id == '1001'
            })
            this.countryId = id[0].id
            this.getDetailList()
          }, 200)
        }, Cesium.ScreenSpaceEventType.LEFT_CLICK)

      }).catch(() => {
        _self.$message.info('取消地球选点')
      })

    },
    //经度转度分秒
    LGDDDtoDMS(_data) {
      let value = parseFloat(_data)
      let _d = Math.floor(value) //度
      let _m = Math.floor((value - _d) * 60) //分
      let _s = Math.floor((value - _d) * 3600 % 60).toFixed(2) //精确小数点2位;
      this.handForm.lgleft = _d
      this.handForm.lgmiddle = _m
      this.handForm.lgright = _s
    },
    //维度转度分秒
    LADDDtoDMS(_data) {
      let value = parseFloat(_data)
      let _d = Math.floor(value) //度
      let _m = Math.floor((value - _d) * 60) //分
      let _s = Math.floor((value - _d) * 3600 % 60).toFixed(2) //精确小数点2位;
      this.handForm.laleft = _d
      this.handForm.lamiddle = _m
      this.handForm.laright = _s
    }
  }
}
</script>

<style
  scoped
  lang="scss"
>

::v-deep .el-row {
  height: 100%;

  .el-col {
    height: 100%;
  }
}

#tableDetail {
  padding: 10px;
  box-sizing: border-box;
}

::v-deep #tableDetail .el-table .cell {
  line-height: 13px !important;
}

::v-deep #tableDetail .el-table th {
  border-bottom: 1px dashed #dfe6ec !important;
}

::v-deep #tableDetail .el-table--medium td {
  padding: 8px 0px;
}


::v-deep #tableDetail .el-table td {
  border-bottom: 1px dashed #dfe6ec !important;
}

.menu-item {
  margin-bottom: 10px;
}

#baseMenu .bb {
  float: left;
}

::v-deep #baseMenu .el-card__body {
  padding: 10px !important;
}

#baseMenu i {
  display: inline-block;
  margin-left: 8px;
}

textarea {
  border: 1px solid #eee;
  width: 100%;
}


::v-deep .addDialog .el-form-item__label {
  font-size: 12px !important;
}

::v-deep .AddBox .el-dialog--center .el-dialog__body {
  padding: 25px 25px 0px !important;
}

::v-deep .AddBox .el-date-editor.el-input, .el-date-editor.el-input__inner {
  width: 100% !important;
}

.box {
  position: relative;
}

/*.warpClass{*/
/*  overflow-x: auto;*/
/*  width:80%;*/
/*  overflow-y:hidden;*/
/*}*/
/*  .lis{*/
/*    display: inline-block;*/
/*  }*/
.addDialog .el-form-item {
  margin-bottom: 12px !important;
}

.AddBox .addDialog .el-form-item {
  margin-bottom: 20px !important;
}

.addDialog .el-input--medium .el-input__inner {
  height: 30px;
  line-height: 30px;
}

::v-deep .addDialog el-form-item__label {
  width: 40px !important;
  text-align: right !important;
}

::v-deep .setTable .el-table .cell {
  line-height: 16px !important;
  font-size: 14px;
}

.viewBox {
  height: 32px;
  line-height: 32px;
  margin-bottom: 15px !important;
}

.viewleft {
  padding-right: 20px;
  box-sizing: border-box;
}

.titlename {
  line-height: 40px;
  border-top: 1px solid #eee;
  border-bottom: 1px solid #eee;
}

.tips {
  padding-right: 20px;
  box-sizing: border-box;
}

.box1 {
  padding-right: 20px;
  box-sizing: border-box;
}

::v-deep .box1 .el-input--medium .el-input__inner {
  height: 30px !important;
  line-height: 30px !important;
}

::v-deep .addDialog .el-input--medium .el-input__inner {
  height: 32px !important;
  line-height: 32px !important;
}

::v-deep .addDialog .el-input-number__increase, .el-input-number__decrease {
  height: 16px !important;
  border: 1px solid #DCDFE6;
  border-bottom: none;
}

::v-deep .addDialog .el-input-number__decrease {
  height: 16px !important;
  border: 1px solid #DCDFE6;
}

::v-deep .cesium-navigationHelpButton-wrapper {
  display: none !important;
}

::v-deep .cesium-home-button {
  display: none !important;
}

::v-deep .cesium-viewer-toolbar {
  right: 40px !important;
}
</style>

