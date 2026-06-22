<template>
  <div class="app-container documentation-container">
    <el-row :gutter="10">
      <el-col
        :span="4"
        :xs="24"
      >
        <!--        <div class="info-title">模型分类</div>-->
        <el-tree
          class="public-tree"
          :data="baseTreeData"
          :props="defaultProps"
          @node-click="handleBaseNodeClick"
          :load="loadBaseNode"
          ref="tree"
          @node-contextmenu="baseRightMenu"
          :highlight-current="showSelectNode"
          node-key="guid"
          lazy
          :expand-on-click-node="false"
          :accordion=true
          @insertAfter="addNode"
        >
        <span
          style="font-size: 14px;"
          slot-scope="{node,data}"
          :class="[nodeGuid!=''&& newGuid==data.guid ? 'activeGcp':'']"
        >
          <span :title="node.label">{{ node.label  | ellipsis(14) }}</span>
        </span>
        </el-tree>
      </el-col>
      <el-col
        :span="20"
        :xs="24"
        style="background-color: #013A48;padding: 10px;"
      >
        <!--        <span v-show="EntityTypeCode!=''">-->
        <div id="search" v-show="EntityTypeCode!=''">
          <el-form :inline="true">
            <template v-if="applyType=='dataweaponswProfile'">
              <el-form-item label="描述:">
                <el-input
                  style="display: inline-block;width: 200px;vertical-align: middle;padding-right:10px; box-sizing: border-box;"
                  placeholder="描述"
                  v-model="weapondescribe"
                  @keydown.enter.native="weaponsearchEntity()"
                ></el-input>
              </el-form-item>
              <el-form-item>
                <el-button
                  type="primary"
                  icon="el-icon-search"
                  style="display:inline-block;vertical-align: middle;"
                  @click.native="weaponsearchEntity()"
                >查询
                </el-button>
              </el-form-item>
            </template>
            <template v-if="applyType!='dataweaponswProfile'">
              <el-form-item
                label="数据类型:"
                v-if="privateVersion=='1'"
              >
                <el-select
                  style="width:160px; margin-right:10px;"
                  v-model="privatisation"
                  filterable
                  reserve-keyword
                  placeholder="请选择"
                  @change="privatisationBt"
                  v-if="privateVersion=='1'"
                >
                  <el-option
                    label="所有"
                    value=" "
                  >
                  </el-option>
                  <el-option
                    label="公有"
                    value="1"
                  >
                  </el-option>
                  <el-option
                    label="私有"
                    value="2"
                  >
                  </el-option>
                </el-select>
              </el-form-item>
              <el-form-item label="国家/地区:">
                <el-select
                  v-model="countryNum"
                  filterable
                  reserve-keyword
                  placeholder="国家/地区"
                  :filter-method="filterCountry"
                  @blur="selectBlur"
                  style="width:160px;"
                  :disabled="countrySelectDisabled"
                >
                  <el-option
                    v-for="item in options"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  >
                  </el-option>
                </el-select>
              </el-form-item>
              <el-form-item :label="EntityTypeCode == 'enumloadoutmissionprofile' ? '描述:' : '名称:'">
                <el-input
                  :placeholder="EntityTypeCode=='enumloadoutmissionprofile'?'描述':'名称'"
                  v-model="searchName"
                  clearable
                  style="width: 160px"
                  @keydown.enter.native="searchEntity()"
                ></el-input>
              </el-form-item>
              <el-form-item label="DBID:">
                <el-input
                  type="number"
                  v-model="searchId"
                  placeholder="DBID"
                  clearable
                  style="width: 160px"
                  @keydown.enter.native="searchEntity()"
                >
                </el-input>
              </el-form-item>
              <el-form-item>
                <el-button
                  type="primary"
                  icon="el-icon-search"
                  @click.native="searchEntity()"
                >查询
                </el-button>
              </el-form-item>
            </template>
            <el-form-item
              v-show="(roleAuth == '管理员'&& baseMenuCode =='' && applyType!='dataweaponswProfile') || (baseMenuCode =='base' && baseAuthorType=='2' &&
              applyType!='dataweaponswProfile')"
            >
              <el-button
                type="primary"
                icon="el-icon-plus"
                @click="addOp()"
              >
                添加
              </el-button>
            </el-form-item>
            <el-form-item
              v-if="(roleAuth == '管理员'&& baseMenuCode ==''&& applyType=='dataweaponswProfile' ) || (baseMenuCode =='base' && baseAuthorType=='2'&& applyType=='dataweaponswProfile')"
            >
              <el-button
                type="primary"
                icon="el-icon-plus"
                @click="addWeapon()"
              >
                添加
              </el-button>
            </el-form-item>
            <el-form-item v-if="(roleAuth == '管理员'&& baseMenuCode =='' ) || (baseMenuCode =='base' && baseAuthorType=='2')">
              <el-button
                type="primary"
                icon="el-icon-setting"
                @click="manageEquipVisible=true"
              >装备管理
              </el-button>
            </el-form-item>
            <el-form-item v-if="(roleAuth == '管理员'&& baseMenuCode =='' )  || setImport==true ">
              <el-button
                type="primary"
                icon="el-icon-bottom-left"
                @click="triggerImportEntityDialog1()"
              >导入数据
              </el-button>
            </el-form-item>
            <el-form-item v-if="EntityTypeCode=='dataSatellite' && roleAuth == '管理员'|| EntityTypeCode=='dataSatelliteorbits' && roleAuth == '管理员'">
              <el-button
                type="danger"
                icon="el-icon-delete"
                :disabled="multipleSatelliteList.length<1"
                @click="batchDelete"
              >批量删除
              </el-button>
            </el-form-item>
            <el-form-item
              v-if="(EntityTypeCode=='dataSatellite' && roleAuth == '管理员')|| (newGuid!='-3' && EntityTypeCode=='dataSatelliteorbits'&& roleAuth == '管理员') "
            >
              <el-button
                type="primary"
                icon="el-icon-bottom-left"
                @click="satelliteImport()"
              >导入卫星轨道数据
              </el-button>
            </el-form-item>
            <el-form-item
              v-if="(EntityTypeCode=='dataSatellite' && roleAuth == '管理员')|| (newGuid!='-3' && EntityTypeCode=='dataSatelliteorbits'&& roleAuth == '管理员') "
            >
              <el-dropdown>
                <el-button
                  type="primary"
                  icon="el-icon-download"
                >导入模板下载
                </el-button>
                <el-dropdown-menu slot="dropdown">
                  <el-dropdown-item>
                    <a
                      href="/doc/卫星及轨道数据模板.xlsx"
                      download
                    >卫星及轨道数据Excel文档模板</a>
                  </el-dropdown-item>
                  <el-dropdown-item>
                    <a
                      href="/doc/卫星轨道两行根数模板.txt"
                      download
                    >卫星轨道两行根数Txt文档模板</a>
                  </el-dropdown-item>
                </el-dropdown-menu>
              </el-dropdown>
            </el-form-item>
          </el-form>
        </div>
        <el-table
          v-loading="loading"
          element-loading-background="rgba(0, 0, 0, 0.7)"
          :data="weaponprofileList"
          v-if="applyType=='dataweaponswProfile'"
          stripe
          size="mini"
          class="public-table"
          :height="tableHeight"
          border
          highlight-current-row
          @row-dblclick="getWeaponInfoByRow"
        >
          <el-table-column
            label="序号"
            type="index"
            :index="typeIndex"
            align="center"
            width="100"
          ></el-table-column>
          <el-table-column
            :key="Math.random()"
            label="描述"
            prop="description"
            :show-overflow-tooltip="true"
            align="center"
          ></el-table-column>
          <el-table-column
            :key="Math.random()"
            label="操作"
            width="450"
            v-if="columnFlag"
            align="center"
          >
            <template slot-scope="scope">
              <el-button
                icon="el-icon-document-copy"
                type="warning"
                class="resetCSS"
                @click="weaponcopy(scope.row)"
                size="small"
                v-show="(roleAuth == '管理员'&& baseMenuCode =='' ) || (baseMenuCode =='base' && baseAuthorType=='2')"
              >复制
              </el-button>
              <el-button
                icon="el-icon-edit"
                type="primary"
                class="resetCSS"
                @click="weaponedit(scope.row)"
                size="small"
                v-show="(roleAuth == '管理员'&& baseMenuCode =='' ) || (baseMenuCode =='base' && baseAuthorType=='2')"
                :disabled="scope.row.createUser!=flgName"
              >编辑
              </el-button>
              <el-button
                icon="el-icon-delete"
                type="danger"
                class="resetCSS"
                @click="weapondelete(scope.row)"
                size="small"
                v-show="(roleAuth == '管理员'&& baseMenuCode =='' ) || (baseMenuCode =='base' && baseAuthorType=='2')"
                v-if="scope.row.createUser==flgName && scope.row.status != '2' || flgName =='admin' && scope.row.status != '2' "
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
              <el-button
                type="primary"
                icon="el-icon-s-marketing"
                class="resetCSS"
                size="small"
                @click="weaponshow(scope.row)"
              >预览
              </el-button>
              <el-button
                icon="el-icon-document-add"
                type="danger"
                class="resetCSS"
                @click="applyTotal(scope.row)"
                style="background:#169BD5;border:1px solid #169BD5;"
                size="small"
                v-if="scope.row.createUser==flgName && flgName !=='admin' && scope.row.status== '1' || scope.row.createUser==flgName && flgName !=='admin' && scope.row.status== null"
              >
                申请成为公有
              </el-button>
              <el-button
                icon="el-icon-document-add"
                type="danger"
                class="resetCSS"
                @click="undoTotal(scope.row)"
                size="small"
                v-else-if="scope.row.createUser==flgName && flgName !=='admin' && scope.row.status== '2'"
              >撤销申请
              </el-button>
              <el-button
                icon="el-icon-document-add"
                type="danger"
                class="resetCSS"
                @click="updateTotal(scope.row)"
                style="background:#169BD5;border:1px solid #169BD5;"
                size="small"
                v-else-if="scope.row.createUser==flgName && flgName !=='admin' && scope.row.status== '3'"
              >申请更新公有
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-table
          v-loading="loading"
          element-loading-background="rgba(0, 0, 0, 0.7)"
          v-else
          size="mini"
          class="public-table"
          :height="tableHeight"
          :data="tableData"
          tooltip-effect="dark"
          border
          stripe
          highlight-current-row
          ref="multipleTable"
          @selection-change="handleSelectionChangeSatellite"
          @row-dblclick="getInfoByRow"
        >
          <el-table-column
            type="selection"
            align="center"
            width="45"
            :key="Math.random()"
            v-if="EntityTypeCode=='dataSatellite' || EntityTypeCode=='dataSatelliteorbits'"
          ></el-table-column>
          <el-table-column
            v-for="(item, index) in tableLabel"
            align="center"
            :show-overflow-tooltip="true"
            :key="Math.random()"
            :prop="item.prop"
            :type="item.type=='index'?'index':''"
            :label="item.label"
            :width="cloumnWidth(index)"
          >
          </el-table-column>
          <el-table-column
            label="操作"

            :key="Math.random()"
            :width="EntityTypeCode=='dataSatellite' && roleAuth == '管理员' ?'450':'360'"
            align="center"
            v-if=" privateVersion=='1' && columnFlag==true && roleAuth == '管理员'&& baseMenuCode ==''  || privateVersion=='1' && columnFlag==true && baseMenuCode =='base' && baseAuthorType=='2'"
          >
            <template slot-scope="scope">
              <el-button
                icon="el-icon-document-copy"
                type="warning"
                class="resetCSS"
                @click="copyOp(scope.row)"
                size="small"
              >复制
              </el-button>
              <el-button
                icon="el-icon-edit"
                type="primary"
                class="resetCSS"
                @click="editOp(scope.row)"
                size="small"
                v-if="scope.row.createUser==flgName"
              >编辑
              </el-button>
              <el-button
                icon="el-icon-edit"
                type="primary"
                class="resetCSS"
                size="small"
                v-else
                disabled
              >编辑
              </el-button>
              <el-button
                icon="el-icon-delete"
                type="danger"
                class="resetCSS"
                @click="deleteOpDialog(scope.row)"
                size="small"
                v-if="scope.row.createUser==flgName && scope.row.status != '2' || flgName =='admin' && scope.row.status != '2' "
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
              <el-button
                icon="el-icon-document-add"
                type="danger"
                class="resetCSS"
                @click="applyTotal(scope.row)"
                style="background:#169BD5;border:1px solid #169BD5;"
                size="small"
                v-if="scope.row.createUser==flgName && flgName !=='admin' && scope.row.status== '1' || scope.row.createUser==flgName && flgName !=='admin' && scope.row.status== null"
              >
                申请成为公有
              </el-button>
              <el-button
                icon="el-icon-document-add"
                type="danger"
                class="resetCSS"
                @click="undoTotal(scope.row)"
                size="small"
                v-else-if="scope.row.createUser==flgName && flgName !=='admin' && scope.row.status== '2'"
              >撤销申请
              </el-button>
              <el-button
                icon="el-icon-document-add"
                type="danger"
                class="resetCSS"
                @click="updateTotal(scope.row)"
                style="background:#169BD5;border:1px solid #169BD5;"
                size="small"
                v-else-if="scope.row.createUser==flgName && flgName !=='admin' && scope.row.status== '3'"
              >申请更新公有
              </el-button>
              <el-button
                icon="el-icon-bottom-left"
                type="primary"
                class="resetCSS"
                size="small"
                v-show=" EntityTypeCode=='dataSatellite' && roleAuth == '管理员' "
                @click="importSingle(scope.row)"
              >导入两行根数
              </el-button>
            </template>
          </el-table-column>
          <el-table-column
            label="操作"
            :key="Math.random()"
            :width="EntityTypeCode=='dataSatellite' && roleAuth == '管理员' ?'450':'360'"
            align="center"
            v-if="privateVersion=='0' && columnFlag==true && roleAuth == '管理员'&& baseMenuCode ==''  || privateVersion=='0'&& columnFlag==true && baseMenuCode =='base' && baseAuthorType=='2'"
          >
            <template slot-scope="scope">
              <el-button
                icon="el-icon-document-copy"
                type="warning"
                class="resetCSS"
                @click="copyOp(scope.row)"
                size="small"
              >复制
              </el-button>
              <el-button
                icon="el-icon-edit"
                type="primary"
                class="resetCSS"
                @click="editOp(scope.row)"
                size="small"
              >编辑
              </el-button>
              <el-button
                icon="el-icon-delete"
                type="danger"
                class="resetCSS"
                @click="deleteOpDialog(scope.row)"
                size="small"
              >删除
              </el-button>
              <el-button
                icon="el-icon-bottom-left"
                type="primary"
                class="resetCSS"
                size="small"
                v-show=" EntityTypeCode=='dataSatellite' && roleAuth == '管理员' "
                @click="importSingle(scope.row)"
              >导入两行根数
              </el-button>
            </template>
          </el-table-column>
        </el-table>

        <div id="pagination">
          <el-pagination
            v-if="applyType=='dataweaponswProfile'"
            background
            @size-change="weaponhandleSizeChange"
            @current-change="weaponhandleCurrentChange"
            :popper-append-to-body="false"
            :current-page="weaponcurrentPage"
            :page-sizes="[15,30,50,100]"
            :page-size="weaponpageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="weapontotalNum"
          >
          </el-pagination>
          <el-pagination
            v-else
            background
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
            :popper-append-to-body="false"
            :current-page="currentPage"
            :page-sizes="[15,30,50,100]"
            :page-size="pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="totalNum"
          >
          </el-pagination>
        </div>

      </el-col>
      <el-dialog
        center
        width="75% "
        :title="entityDialogTitle"
        :visible.sync="entityDialogVisible"
        v-if="entityDialogVisible"
        top="1%"
        :close-on-click-modal="false"
      >

        <EditPage
          ref="editComponent"
          :contentList="contentPageObj"
          style="max-height:680px;"
          v-if="contentPageObj.edit"
        ></EditPage>
        <EditPage1
          ref="editComponent"
          :contentList="contentPageObj"
          style="max-height:680px;"
          v-else
        ></EditPage1>
        <div
          slot="footer"
          class="dialog-footer"
          style="border-top:1px solid #eee; padding-top:15px;box-sizing: border-box;"
        >
          <el-button
            type="primary"
            v-if="contentPageObj.edit"
            @click="savaData()"
          >保 存
          </el-button>
          <!--          <el-button @click="entityDialogVisible = false">取 消</el-button>-->
          <el-button @click="entityDialogVisibleCancel">取 消</el-button>
        </div>

      </el-dialog>
      <el-dialog
        top="1%"
        center
        width="70%"
        title="装备管理"
        :visible.sync="manageEquipVisible"
        v-if="manageEquipVisible"
        :close-on-click-modal="false"
      >
        <manage-equip-page></manage-equip-page>
        <div
          slot="footer"
          class="dialog-footer"
        >
          <el-button @click="manageEquipVisible = false">取 消</el-button>
        </div>
      </el-dialog>
    </el-row>
    <el-dialog
      center
      width="400px"
      title="导入数据"
      v-if="importEntityVisible"
      :close-on-click-modal="false"
      :visible.sync="importEntityVisible"
    >
      <table style="width:100%;border-collapse:separate; border-spacing:0px 10px;">
        <tr>
          <td>是否覆盖：</td>
          <td>
            <el-select
              v-model="importXmlFileInfo.cover"
              placeholder="请选择"
              @change="promptMessage()"
            >
              <el-option
                v-for="item in trueOrFalse"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              >
              </el-option>
            </el-select>
          </td>
        </tr>

        <tr>
          <td>文件：</td>
          <td>
            {{ importXmlFileInfo.fileName }}
            <el-button
              type="primary"
              icon="el-icon-bottom-left"
              @click="triggerEntityImport()"
              style="margin-left: 10px"
            >导入文件
            </el-button>
          </td>
        </tr>
      </table>
      <input
        type="file"
        @change="uploadEntity($event)"
        accept=".xml"
        id="importEntityInput"
        style="display: none;"
        multiple
      />
      <div
        slot="footer"
        class="dialog-footer"
      >
        <el-button @click="importEntityCancel()">取 消</el-button>
        <el-button
          type="primary"
          @click="importEntity()"
        >确 定
        </el-button>
      </div>
    </el-dialog>
    <!--目录树-->
    <div
      class="baseMenu"
      v-show="baseMenuVisible"
      @mouseleave="baseMenuVisible=false"
      v-if="(roleAuth == '管理员'&& baseMenuCode =='' ) || (baseMenuCode =='base' && baseAuthorType=='2')"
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
    <!--添加-->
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
        <tr
          :visible.sync="EntityTypeVisible"
          v-if="EntityTypeVisible"
        >
          <td colspan="1">实体类型：</td>
          <td colspan="4">
            <el-select
              v-model="newEntityType"
              v-on:change="indexSekect($event)"
              style="width:280px"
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

        </tr>
        <tr
          :visible.sync="EntityTypeVisible1"
          v-if="EntityTypeVisible1"
        >
          <td colspan="1">默认类别：</td>
          <td colspan="4">
            <el-select
              v-model="newType"
              style="width:280px"
              placeholder="请选择"
            >
              <el-option
                v-for="item in typeList"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              >
              </el-option>
            </el-select>
          </td>
        </tr>
        <tr
          :visible.sync="EntityTypeVisible2"
          v-if="EntityTypeVisible2"
        >
          <td colspan="1">默认类型：</td>
          <td colspan="4">
            <el-select
              v-model="newCategory"
              style="width:280px"
              placeholder="请选择"
            >
              <el-option
                v-for="item in newCategoryList"
                :key="item.value"
                :label="item.label"
                :value="item.value"
              >
              </el-option>
            </el-select>
          </td>

        </tr>
        <tr v-if="menuType!=='scenarioData' && menuType!=='fileData'">
          <td>备注：</td>
          <td>
            <el-input
              type="textarea"
              v-model="newComment"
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
    <!--详情-->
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
        size="mini"
      >
        <el-table-column
          v-for="(item, index) in detailData.tableHead"
          :key="item.prop + '_' + item.label + '_' + index"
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

    <!--    申请公有数据-->
    <el-dialog
      center
      stretch="true"
      width="600px"
      :title="applyTotalDialogTitle"
      :visible.sync="applyTotalDialog"
      v-if="applyTotalDialog"
      :close-on-click-modal="false"
      append-to-body
    >
      <el-form
        ref="applyForm"
        :model="applyForm"
        label-width="100px"
      >
        <el-form-item label="数据ID">
          <span>{{ applyForm.id }}</span>
        </el-form-item>
        <el-form-item label="数据类型">
          <span>{{ applyForm.type }}</span>
        </el-form-item>
        <el-form-item label="数据名称">
          <span>{{ applyForm.name }}</span>
        </el-form-item>
        <el-form-item label="申请理由">
          <el-input
            type="textarea"
            v-model="applyForm.reason"
          >
          </el-input>
        </el-form-item>
      </el-form>
      <div
        slot="footer"
        class="dialog-footer"
      >
        <el-button @click="applyCancel">取 消</el-button>
        <el-button
          type="primary"
          @click="applyAdd"
        >确 定
        </el-button>
      </div>

    </el-dialog>

    <!-- 武器剖面添加和编辑-->
    <el-dialog
      center
      stretch="true"
      width="1200px"
      top="1%"
      :title="weaponsFormDialogTitle"
      :visible.sync="weaponsFormDialog"
      v-if="weaponsFormDialog"
      :close-on-click-modal="false"
      append-to-body
    >
      <div class="pm">
        <el-tabs type="card">
          <el-tab-pane label="总体数据">
            <div
              class="editbox"
              style="max-height:670px; overflow-y: auto;"
            >
              <tr class="tr1">
                <td class="td1">序号</td>
                <td class="td2">属性</td>
                <td class="td3">值</td>
              </tr>
              <tr class="tr2">
                <td class="td1">1</td>
                <td class="td2">描述</td>
                <td class="td3">
                  <el-input
                    type="textarea"
                    placeholder="请输入"
                    v-model="editWeaponsForm.description"
                    style="vertical-align: middle;"
                  />
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">2</td>
                <td class="td2">备注</td>
                <td class="td3">
                  <el-input
                    type="textarea"
                    placeholder="请输入"
                    v-model="editWeaponsForm.comment"
                    style="vertical-align: middle;"
                  />
                </td>
              </tr>
              <tr
                class="tr2"
                style="background:#efefee;height:35px;line-height:35px; "
              >
                <td
                  class="td1"
                  style="border-right:1px solid transparent;"
                ></td>
                <td
                  class="td2"
                  style="font-weight: bold;border-right:1px solid transparent;"
                >参数设置
                </td>
                <td class="td3">
                  <el-radio
                    style="font-weight: bold;"
                    label="1"
                    v-model="checkType"
                    @change.native="setUp"
                  >距离百分比
                  </el-radio>
                  <el-radio
                    style="font-weight: bold;"
                    label="2"
                    v-model="checkType"
                    @change.native="setUp"
                  >距离范围
                  </el-radio>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='2'"
              >
                <td class="td1">3</td>
                <td class="td2">出航段的距离范围值（km）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.formUpRangeValue"
                  ></el-input-number>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='1'"
              >
                <td class="td1">3</td>
                <td class="td2">出航段距离占武器发射点到目标距离百分比</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="100"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.formUpRangepercent"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">4</td>
                <td class="td2">出航段最大高度(m)</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.formUpAltitude"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">5</td>
                <td class="td2">出航段最大速度（km/h）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.formUpSpeed"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">6</td>
                <td class="td2">出航段是否地形跟随</td>
                <td class="td3">
                  <el-checkbox v-model="editWeaponsForm.formUpAltitudeTerrainFollowing"></el-checkbox>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='2'"
              >
                <td class="td1">7</td>
                <td class="td2">武器发射点到巡航前段结束的距离范围值（km）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseFirstRangeValue"
                  ></el-input-number>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='1'"
              >
                <td class="td1">7</td>
                <td class="td2">武器发射点到巡航前段结束的距离占武器发射点到目标距离的百分比</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="100"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseeFirstRangePercent"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">8</td>
                <td class="td2">巡航前段高度（m）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseeFirstAltitude"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">9</td>
                <td class="td2">巡航前段速度(km/h)</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseeFirstSpeed"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">10</td>
                <td class="td2">巡航前段是否地形跟随</td>
                <td class="td3">
                  <el-checkbox v-model="editWeaponsForm.cruiseeFirstAltitudeTerrainFollowing"></el-checkbox>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='2'"
              >
                <td class="td1">11</td>
                <td class="td2">武器发射点到巡航中段结束的距离范围值（km）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseMiddleRangeValue"
                  ></el-input-number>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='1'"
              >
                <td class="td1">11</td>
                <td class="td2">武器发射点到巡航中段结束的距离占武器发射点到目标距离的百分比</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="100"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseMiddleRangePercent"
                  ></el-input-number>
                </td>
              </tr>

              <tr class="tr2">
                <td class="td1">12</td>
                <td class="td2">巡航中段高度（m）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseMiddleAltitude"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">13</td>
                <td class="td2">巡航中段速度（km/h）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseMiddleSpeed"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">14</td>
                <td class="td2">巡航中段是否地形跟随</td>
                <td class="td3">
                  <el-checkbox v-model="editWeaponsForm.cruiseMiddleAltitudeTerrainFollowing"></el-checkbox>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='2'"
              >
                <td class="td1">15</td>
                <td class="td2">武器发射点到巡航后段结束的距离范围值（km）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseLastRangeValue"
                  ></el-input-number>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='1'"
              >
                <td class="td1">15</td>
                <td class="td2">武器发射点到巡航后段结束的距离占武器发射点到目标距离的百分比</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="100"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseLastRangePercent"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">16</td>
                <td class="td2">巡航后段高度（m）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseLastAltitude"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">17</td>
                <td class="td2">巡航后段速度（km/h）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.cruiseLastSpeed"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">18</td>
                <td class="td2">巡航后段是否地形跟随</td>
                <td class="td3">
                  <el-checkbox v-model="editWeaponsForm.cruiseLastAltitudeTerrainFollowing"></el-checkbox>
                </td>
              </tr>

              <tr
                class="tr2"
                v-if="checkType=='2'"
              >
                <td class="td1">19</td>
                <td class="td2">武器发射点到攻击段结束的距离范围值（km）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.attackRangeValue"
                  ></el-input-number>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='1'"
              >
                <td class="td1">19</td>
                <td class="td2">武器发射点到攻击段结束的距离占武器发射点到目标距离的百分比</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="100"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.attackRangePercent"
                  ></el-input-number>
                </td>
              </tr>

              <tr class="tr2">
                <td class="td1">20</td>
                <td class="td2">攻击段默认高度（m）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.attackDefaultAltitude"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">21</td>
                <td class="td2">攻击段默认速度（km/h）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="editWeaponsForm.attackDefaultSpeed"
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">22</td>
                <td class="td2">攻击段是否地形跟随</td>
                <td class="td3">
                  <el-checkbox v-model="editWeaponsForm.attackAltitudeTerrainFollowing"></el-checkbox>
                </td>
              </tr>
            </div>
          </el-tab-pane>
        </el-tabs>
        <div
          slot="footer"
          class="dialog-footer"
          style=" text-align:center; padding-top:35px;box-sizing: border-box;"
        >
          <el-button
            type="primary"
            style="margin-right:20px;"
            @click="showProfileBtn()"
          >剖面预览
          </el-button>
          <el-button
            type="primary"
            @click="savaWeaponsData()"
          >保 存
          </el-button>
          <el-button
            type="primary"
            @click="cancelWeaponsData()"
          >取 消
          </el-button>
        </div>
      </div>
    </el-dialog>
    <!-- 剖面详情-->
    <el-dialog
      center
      stretch="true"
      width="1200px"
      top="1%"
      :title="detailWeaponsFormDialogTitle"
      :visible.sync="detailWeaponsFormDialog"
      v-if="detailWeaponsFormDialog"
      :close-on-click-modal="false"
      append-to-body
    >
      <div class="pm">
        <el-tabs type="card">
          <el-tab-pane label="总体数据">
            <div
              class="editbox"
              style="max-height:670px; overflow-y: auto;"
            >
              <tr class="tr1">
                <td class="td1">序号</td>
                <td class="td2">属性</td>
                <td class="td3">值</td>
              </tr>
              <tr class="tr2">
                <td class="td1">1</td>
                <td class="td2">描述</td>
                <td class="td3">
                  {{ detailWeaponsForm.description }}
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">2</td>
                <td class="td2">备注</td>
                <td class="td3">
                  {{ detailWeaponsForm.comment }}
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='2'"
              >
                <td class="td1">3</td>
                <td class="td2">出航段的距离范围（km）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.formUpRangeValue"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='1'"
              >
                <td class="td1">3</td>
                <td class="td2">出航段距离占武器发射点到目标距离百分比</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="100"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.formUpRangepercent"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">4</td>
                <td class="td2">出航段最大高度(m)</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.formUpAltitude"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">5</td>
                <td class="td2">出航段最大速度（km/h）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.formUpSpeed"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">6</td>
                <td class="td2">出航段是否地形跟随</td>
                <td class="td3">
                  <el-checkbox
                    v-model="detailWeaponsForm.formUpAltitudeTerrainFollowing"
                    disabled
                  ></el-checkbox>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='2'"
              >
                <td class="td1">7</td>
                <td class="td2">武器发射点到巡航前段结束的距离范围值（km）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseFirstRangeValue"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='1'"
              >
                <td class="td1">7</td>
                <td class="td2">武器发射点到巡航前段结束的距离占武器发射点到目标距离的百分比</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="100"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseeFirstRangePercent"
                    disabled
                  ></el-input-number>
                </td>
              </tr>

              <tr class="tr2">
                <td class="td1">8</td>
                <td class="td2">巡航前段高度（m）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseeFirstAltitude"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">9</td>
                <td class="td2">巡航前段速度(km/h)</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseeFirstSpeed"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">10</td>
                <td class="td2">巡航前段是否地形跟随</td>
                <td class="td3">
                  <el-checkbox
                    v-model="detailWeaponsForm.cruiseeFirstAltitudeTerrainFollowing"
                    disabled
                  ></el-checkbox>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='2'"
              >
                <td class="td1">11</td>
                <td class="td2">武器发射点到巡航中段结束的距离范围值（km）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseMiddleRangeValue"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='1'"
              >
                <td class="td1">11</td>
                <td class="td2">武器发射点到巡航中段结束的距离占武器发射点到目标距离的百分比</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="100"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseMiddleRangePercent"
                    disabled
                  ></el-input-number>
                </td>
              </tr>

              <tr class="tr2">
                <td class="td1">12</td>
                <td class="td2">巡航中段高度（m）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseMiddleAltitude"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">13</td>
                <td class="td2">巡航中段速度（km/h）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseMiddleSpeed"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">14</td>
                <td class="td2">巡航中段是否地形跟随</td>
                <td class="td3">
                  <el-checkbox
                    v-model="detailWeaponsForm.cruiseMiddleAltitudeTerrainFollowing"
                    disabled
                  ></el-checkbox>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='2'"
              >
                <td class="td1">15</td>
                <td class="td2">武器发射点到巡航后段结束的距离范围值（km）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseLastRangeValue"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='1'"
              >
                <td class="td1">15</td>
                <td class="td2">武器发射点巡航后段距离占武器发射点到目标距离的百分比</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="100"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseLastRangePercent"
                    disabled
                  ></el-input-number>
                </td>
              </tr>

              <tr class="tr2">
                <td class="td1">16</td>
                <td class="td2">巡航后段高度（m）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseLastAltitude"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">17</td>
                <td class="td2">巡航后段速度（km/h）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.cruiseLastSpeed"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">18</td>
                <td class="td2">巡航后段是否地形跟随</td>
                <td class="td3">
                  <el-checkbox
                    v-model="detailWeaponsForm.cruiseLastAltitudeTerrainFollowing"
                    disabled
                  ></el-checkbox>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='2'"
              >
                <td class="td1">19</td>
                <td class="td2">武器发射点到攻击段结束的距离范围值（km）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.attackRangeValue"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr
                class="tr2"
                v-if="checkType=='1'"
              >
                <td class="td1">19</td>
                <td class="td2">武器发射点到攻击段结束的距离占武器发射点到目标距离的百分比</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="100"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.attackRangePercent"
                    disabled
                  ></el-input-number>
                </td>
              </tr>

              <tr class="tr2">
                <td class="td1">20</td>
                <td class="td2">攻击段默认高度（m）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.attackDefaultAltitude"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">21</td>
                <td class="td2">攻击段默认速度（km/h）</td>
                <td class="td3">
                  <el-input-number
                    :min="0"
                    :max="999999999"
                    :precision="1"
                    :step="1"
                    v-model="detailWeaponsForm.attackDefaultSpeed"
                    disabled
                  ></el-input-number>
                </td>
              </tr>
              <tr class="tr2">
                <td class="td1">22</td>
                <td class="td2">攻击段是否地形跟随</td>
                <td class="td3">
                  <el-checkbox
                    v-model="detailWeaponsForm.attackAltitudeTerrainFollowing"
                    disabled
                  ></el-checkbox>
                </td>
              </tr>
            </div>
          </el-tab-pane>
        </el-tabs>
        <div
          slot="footer"
          class="dialog-footer"
          style=" text-align:center; padding-top:35px;box-sizing: border-box;"
        >
          <el-button
            type="primary"
            @click="detailWeaponsFormDialog=false"
          >关 闭
          </el-button>
        </div>
      </div>
    </el-dialog>
    <!--    剖面预览-->
    <el-dialog
      center
      stretch="true"
      width="50%"
      top="2%"
      :title="profileShowTitle"
      :visible.sync="profileShow"
      v-if="profileShow"
      :show-close="false"
      :close-on-click-modal="false"
      append-to-body
    >
      <div
        id="echartShow"
        style=" width:90%;"
      ></div>
      <div>
        <span style="font-size:16px; padding-right:20px; box-sizing: border-box">武器剖面描述:</span>
        <span>{{ profileDescribe }}</span>
      </div>
      <div
        slot="footer"
        class="dialog-footer"
        style=" text-align:center; padding-top:15px;box-sizing: border-box;"
      >
        <el-button
          type="primary"
          @click="closeProfileBtn()"
        >关 闭
        </el-button>
      </div>
    </el-dialog>

    <!--        卫星及卫星轨道组合导入-->
    <el-dialog
      center
      stretch="true"
      width="640px"
      top="140px"
      title="导入数据"
      :visible.sync="combinationImportDialog"
      v-if="combinationImportDialog"
      :close-on-click-modal="false"
      append-to-body
    >
      <el-form
        ref="combinationImportForm"
        :model="combinationImportForm"
        label-width="220px"
        label-position="right"
        class="combination"
      >
        <el-form-item
          label="导入卫星数据(卫星数据) :"
          prop="excelFile"
        >
          <el-upload
            ref="elUpload"
            class="upload-demo"
            action="customize"
            accept=".xlsx"
            multiple
            :on-change="uploadFnSatelliteExcel"
            :on-remove="removeExcel"
            :file-list="fileListSatelliteExcel"
            :auto-upload="false"
          >
            <el-button
              class="uplodeBtton"
              ref="uplodeBtton"
              type="primary"
            >
              选择excel(可多选)
            </el-button>
            <el-popover
              trigger="hover"
              placement="top"
              title="导入提示"
              width="400"
            >
              <p style="line-height:25px;">1.名称与类型相同作为判断卫星重复的依据。</p>
              <p style="line-height:25px;">2.卫星名称和类型及卫星轨道的国际编号和名称都重复，则判定该条数据重复。</p>
              <p style="line-height:25px;">3.卫星重复轨道不重复，则将轨道数据添加到最后（guid最大）一个卫星中。</p>
              <p style="line-height:25px;">4.卫星和轨道都重复，则放弃该条数据。</p>
              <span
                slot="reference"
                class="el-icon-question"
                style="background:transparent;border:none;font-size:25px; margin-left:15px;color:#e08533"
              >
                            </span>
            </el-popover>
          </el-upload>
        </el-form-item>
        <el-form-item
          label="导入轨道数据(两行根数) :"
          prop="txtFile"
        >
          <el-upload
            ref="elUpload"
            class="upload-demo"
            accept=".txt"
            action="customize"
            multiple
            :on-change="uploadFnSatelliteTxt"
            :on-remove="removeTxt"
            :file-list="fileListSatelliteTxt"
            :auto-upload="false"
          >
            <el-button
              class="uplodeBtton"
              ref="uplodeBtton"
              type="primary"
            >
              选择txt(可多选)
            </el-button>
            <el-popover
              trigger="hover"
              placement="top"
              title="导入提示"
              width="400"
            >
              <p style="line-height:25px;">1.导入文件后，系统会根据卫星的国际编号更新对应卫星的两行根数。</p>
              <p style="line-height:25px;">2.若所选节点下没有对应的国际编号，则导入的两行根数作为无效数据处理。</p>
              <span
                slot="reference"
                class="el-icon-question"
                style="background:transparent;border:none;font-size:25px; margin-left:15px;color:#e08533;padding-top:5px;box-sizing:border-box;"
              >
                            </span>
            </el-popover>
          </el-upload>
        </el-form-item>
      </el-form>
      <div
        slot="footer"
        class="dialog-footer"
        style=" text-align:center; padding-top:35px;box-sizing: border-box;"
      >
        <el-button
          type="info"
          style="margin-right:20px;"
          @click="combinationImportDialog=false"
        >取 消
        </el-button>
        <el-button
          type="primary"
          @click="submitImportSatellite"
        >确 定
        </el-button>
      </div>
    </el-dialog>

    <!--        选择使用原始数据或使用新数据-->
    <el-dialog
      center
      stretch="true"
      width="440px"
      top="300px"
      title="数据重复提示"
      :visible.sync="selectWayDialog"
      v-if="selectWayDialog"
      :close-on-click-modal="false"
      append-to-body
    >
      <div>导入数据与原有数据重复, 请选择处理方式?</div>
      <div
        slot="footer"
        class="dialog-footer"
        style=" text-align:center; padding-top:5px;box-sizing: border-box;"
      >
        <el-button
          type="primary"
          @click="selectOld"
          style="margin-right:20px;"
        >使用原始数据
        </el-button>
        <el-button
          type="primary"
          @click="selectNew"
        >使用新数据
        </el-button>
      </div>
    </el-dialog>
    <!--        导入结果提示框-->
    <el-dialog
      center
      stretch="true"
      width="440px"
      top="300px"
      title="导入结果提示"
      :visible.sync="resultImportDialog"
      v-if="resultImportDialog"
      :close-on-click-modal="false"
      append-to-body
      :showClose="false"
    >
      <p style="line-height:30px;">导入的数据总条数为{{ resultImportTotal }}条。</p>
      <p style="line-height:30px;">成功导入数据{{ resultImportTotal }}条，并生成轨道。</p>
      <div
        slot="footer"
        class="dialog-footer"
        style=" text-align:center; padding-top:5px;box-sizing: border-box;"
      >
        <el-button
          type="primary"
          @click="resultBtnSingle"
          style="margin-right:20px;"
        >关 闭
        </el-button>
      </div>
    </el-dialog>

    <!--        组合导入结果提示框-->
    <el-dialog
      center
      stretch="true"
      width="440px"
      top="300px"
      title="导入结果提示"
      :visible.sync="resultImportDialogzh"
      v-if="resultImportDialogzh"
      :close-on-click-modal="false"
      append-to-body
      :showClose="false"
    >
      <div v-if="excelImportDataTip==true">
        <h3 style="font-weight:bold;">卫星数据:</h3>
        <p style="line-height:30px;">导入的数据总条数为{{ resultImportTotalzu }}条。</p>
        <p style="line-height:30px;">成功导入卫星数据{{ satelliteCount }}条。</p>
        <p style="line-height:30px;">成功导入卫星轨道数据{{ satelliteorbitsCount }}条。</p>
      </div>
      <div v-if="txtImportDataTip==true">
        <h3 style="font-weight:bold;">轨道数据:</h3>
        <p style="line-height:30px;">导入的数据总条数为{{ orbitalImportTotal }}条。</p>
        <p style="line-height:30px;">有{{ orbitalImportTotalInvalid }}条没有找到对应的国际编号数据，无法导入。</p>
      </div>

      <div
        slot="footer"
        class="dialog-footer"
        style=" text-align:center; padding-top:5px;box-sizing: border-box;"
      >
        <el-button
          type="primary"
          @click="resultBtnZh"
          style="margin-right:20px;"
        >关 闭
        </el-button>
      </div>
    </el-dialog>

    <!-- 单节点导入-->
    <el-dialog
      center
      stretch="true"
      width="640px"
      top="140px"
      title="导入数据"
      :visible.sync="combinationImportSingleDialog"
      v-if="combinationImportSingleDialog"
      :close-on-click-modal="false"
      append-to-body
      :showClose="false"
    >
      <el-form
        ref="combinationImportForm"
        :model="combinationImportForm"
        label-width="220px"
        label-position="right"
        class="combination"
      >
        <el-form-item
          label="导入轨道数据(两行根数) :"
          prop="txtFile"
        >
          <el-upload
            ref="elUpload"
            class="upload-demo"
            accept=".txt"
            action="customize"
            multiple
            :on-change="uploadFnSatelliteTxt"
            :on-remove="removeTxt"
            :file-list="fileListSatelliteTxt"
            :auto-upload="false"
          >
            <el-button
              class="uplodeBtton"
              ref="uplodeBtton"
              type="primary"
            >
              选择txt(可多选)
            </el-button>
            <el-popover
              trigger="hover"
              placement="top"
              title="导入提示"
              width="400"
            >
              <p style="line-height:25px;">导入包含两行根数数据的txt文件后，系统根据导入两行根数的数量给卫星自动创建轨道，并将两行根数填入对应位置。</p>
              <span
                slot="reference"
                class="el-icon-question"
                style="background:transparent;border:none;font-size:25px; margin-left:15px;color:#e08533;padding-top:5px;box-sizing:border-box;"
              >
                            </span>
            </el-popover>
          </el-upload>
        </el-form-item>
      </el-form>
      <div
        slot="footer"
        class="dialog-footer"
        style=" text-align:center; padding-top:15px;box-sizing: border-box;"
      >
        <el-button
          type="info"
          style="margin-right:20px;"
          @click="combinationImportSingleDialog=false"
        >取 消
        </el-button>
        <el-button
          type="primary"
          @click="submitImportSingleSatellite"
        >确 定
        </el-button>
      </div>
    </el-dialog>
  </div>

</template>

<script>
import {
  modelTree,
  getTableInfos,
  defaultInfo,
  editData,
  entityInfo,
  AddInfo,
  EditInfo,
  copyInfo,
  entityInfoDel,
  importFile,
  addTreeNode,
  getEntityCategoryType,
  updateTreeNode,
  deleteTreeNode,
  getNodeDetailInfo,
  upTreeNodeOrder,
  downTreeNodeOrder,
  saveApply,
  cancelApply,
  updateApply,
  addWeaponProfiles,
  editWeaponProfiles,
  weaponProfilesList,
  deleteWeaponProfiles,
  importSatelliteFile,
  importSatelliteFileSingle
} from "@/api/baseData";
import EditPage from "@/components/common/EditPage";
import EditPage1 from "@/components/common/EditPage1";
import ManageEquipPage from "@/components/common/ManageEquipPage";
import $ from "jquery";
import { getCountryInfo } from "@/api/army";
import echart from "echarts";
import * as echarts from "../../../node_modules/echarts";
import calculateTableHeight from "@/mixins/calculateTableHeight";

import { mapState } from "vuex";
import fa from "element-ui/src/locale/lang/fa";

export default {
  name: "EntityModel",
  computed: {
    fa() {
      return fa;
    }
  },
  components: { EditPage, EditPage1, ManageEquipPage },
  mixins: [calculateTableHeight],
  data() {
    return {
      loading: false,
      baseTreeData: [],
      showSelectNode: true,
      defaultProps: {
        children: "children",
        label: "label"
      },
      defaultTreeData: [
        {
          children: [],
          label: "实体模型",
          guid: -1
        },
        {
          children: [],
          label: "组件模型",
          guid: -2
        },
        {
          children: [],
          label: "卫星轨道",
          guid: -3
        }
      ],
      nodeGuid: "",
      baseMenuCode: "",
      baseAuthorType: "",
      roleAuth: "",
      //数据实体类型
      // EntityTypeCode: 'dataAircraft',
      EntityTypeCode: "",
      currentPage: 1,
      pageSize: 15,
      totalNum: 0,
      tableData: [],
      columnFlag: false,
      basicTableLabel: {
        "Aircraft": [{
          "prop": "id",
          "label": "#DBID"
        }, {
          "prop": "name",
          "label": "名称"
        },
          {
            "prop": "type",
            "label": "类型"
          },
          {
            "prop": "operatorcountry",
            "label": "国家/地区"
          },
          {
            "prop": "operatorservice",
            "label": "军种"
          },
          {
            "prop": "yearcommissioned",
            "label": "服役年"
          },
          {
            "prop": "yeardecommissioned",
            "label": "退役年"
          },
          {
            "prop": "cost",
            "label": "造价(百万，￥)"
          }
        ],
        "Ship": [{
          "prop": "id",
          "label": "#DBID"
        }, {
          "prop": "name",
          "label": "名称"
        },
          {
            "prop": "type",
            "label": "类型"
          },
          {
            "prop": "category",
            "label": "类别"
          },
          {
            "prop": "operatorcountry",
            "label": "国家/地区"
          },
          {
            "prop": "operatorservice",
            "label": "军种"
          },
          {
            "prop": "yearcommissioned",
            "label": "服役年"
          },
          {
            "prop": "yeardecommissioned",
            "label": "退役年"
          },
          {
            "prop": "cost",
            "label": "造价(百万，￥)"
          },
          {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "Submarine": [{
          "prop": "id",
          "label": "#DBID"
        }, {
          "prop": "name",
          "label": "名称"
        },
          {
            "prop": "type",
            "label": "类型"
          },
          {
            "prop": "category",
            "label": "类别"
          },
          {
            "prop": "operatorcountry",
            "label": "国家/地区"
          },
          {
            "prop": "operatorservice",
            "label": "军种"
          },
          {
            "prop": "yearcommissioned",
            "label": "服役年"
          },
          {
            "prop": "yeardecommissioned",
            "label": "退役年"
          },
          {
            "prop": "cost",
            "label": "造价(百万，￥)"
          },
          {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "Facility": [
          {
            "prop": "id",
            "label": "#DBID"
          }, {
            "prop": "name",
            "label": "名称"
          },
          {
            "prop": "type",
            "label": "类型"
          },
          {
            "prop": "category",
            "label": "类别"
          },
          {
            "prop": "operatorcountry",
            "label": "国家/地区"
          },
          {
            "prop": "operatorservice",
            "label": "军种"
          },
          {
            "prop": "yearcommissioned",
            "label": "服役年"
          },
          {
            "prop": "yeardecommissioned",
            "label": "退役年"
          },
          {
            "prop": "cost",
            "label": "造价(百万，￥)"
          },
          {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "Satellite": [
          {
            "prop": "id",
            "label": "#DBID"
          }, {
            "prop": "name",
            "label": "名称"
          },
          {
            "prop": "type",
            "label": "类型"
          },
          {
            "prop": "category",
            "label": "类别"
          },
          {
            "prop": "operatorcountry",
            "label": "国家/地区"
          },
          {
            "prop": "operatorservice",
            "label": "军种"
          },
          {
            "prop": "yearcommissioned",
            "label": "服役年"
          },
          {
            "prop": "yeardecommissioned",
            "label": "退役年"
          },
          {
            "prop": "cost",
            "label": "造价(百万，￥)"
          },
          {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "Weapon": [
          {
            "prop": "id",
            "label": "#DBID"
          }, {
            "prop": "name",
            "label": "名称"
          },
          {
            "prop": "type",
            "label": "类型"
          },
          {
            "prop": "operatorcountry",
            "label": "国家/地区"
          },
          {
            "prop": "generation",
            "label": "生产年代"
          },
          {
            "prop": "cost",
            "label": "造价(百万，￥)"
          },
          {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "army": [
          {
            "prop": "id",
            "label": "#DBID"
          },
          {
            "prop": "armName",
            "label": "名称"
          },
          {
            "prop": "path",
            "label": "所属编制"
          },
          {
            "prop": "armCount",
            "label": "数量"
          }
        ],
        "Comm": [
          {
            "prop": "id",
            "label": "#DBID"
          }, {
            "prop": "name",
            "label": "名称"
          }, {
            "prop": "type",
            "label": "类型"
          }, {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "Sensor": [
          {
            "prop": "id",
            "label": "#DBID"
          }, {
            "prop": "name",
            "label": "名称"
          }, {
            "prop": "type",
            "label": "类型"
          }, {
            "prop": "comments",
            "label": "注释"
          }, {
            "prop": "rangemax",
            "label": "最大作用距离（千米）"
          }
        ],
        "Loadout": [
          {
            "prop": "id",
            "label": "#DBID"
          }, {
            "prop": "name",
            "label": "名称"
          }, {
            "prop": "loadoutrole",
            "label": "挂载方案的作用"
          }, {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "Magazine": [
          {
            "prop": "id",
            "label": "#DBID"
          }, {
            "prop": "name",
            "label": "名称"
          }, {
            "prop": "armorgeneral",
            "label": "装甲"
          }, {
            "prop": "rof",
            "label": "补给间隔时间（秒）"
          }, {
            "prop": "capacity",
            "label": "容量"
          }, {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "Mount": [
          {
            "prop": "id",
            "label": "#DBID"
          }, {
            "prop": "name",
            "label": "名称"
          }, {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "Propulsion": [
          {
            "prop": "id",
            "label": "#DBID"
          }, {
            "prop": "name",
            "label": "名称"
          }, {
            "prop": "type",
            "label": "类型"
          }, {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "Warhead": [
          {
            "prop": "id",
            "label": "#DBID"
          }, {
            "prop": "name",
            "label": "名称"
          }, {
            "prop": "explosivestype",
            "label": "炸药类型"
          }, {
            "prop": "type",
            "label": "类型"
          }, {
            "prop": "comments",
            "label": "注释"
          }
        ],
        "Satelliteorbits": [
          {
            "prop": "id",
            "label": "#DBID"
          },
          {
            "prop": "componentnumber",
            "label": "组件编号"
          },
          {
            "prop": "name",
            "label": "任务名称"
          },
          {
            "prop": "orbitnumber",
            "label": "轨道数量"
          },
          {
            "prop": "launchdate",
            "label": "发射日期"
          },
          {
            "prop": "commissioningdate",
            "label": "试运行日期"
          },
          {
            "prop": "decommissioningdate",
            "label": "退役日期"
          },
          {
            "prop": "deorbitingdate",
            "label": "回收日期"
          }
        ],
        "MissionProfile": [
          {
            "prop": "id",
            "label": "#DBID"
          },
          {
            "prop": "description",
            "label": "描述"
          }
        ]
      },
      tableLabel: [],
      menuType: "base",
      countryNum: "",
      showDetailItem: true,
      showDeleteItem: true,
      showEditItem: true,
      showDownItem: true,
      showUpItem: true,
      locationInfo: {},
      countrySelectDisabled: false,
      // 国家下拉框数据
      options: [],
      countryOptions: [],
      // 查询字段
      searchName: "",
      searchId: "",
      // 操作类型，复制——copy,添加——add,编辑——edit
      opType: "",
      contentPageObj: {
        //是否显示信息详情界面
        "showStatus": false,
        //浏览数量
        "scanNum": "",
        // 创建时间
        "createTime": "",
        //文章标题
        "title": "详细信息",
        //信息主题内容，可以包含html样式
        "content": "",
        //表格信息
        "tableList": "",
        //是否打开翻页功能
        "pageTurn": false,
        "video": false,
        "echarts": false,
        "edit": false,
        "gcpCopy": false,
        "weaponsSection": "",
        "selectGuid": ""
      },
      //弹窗的数据信息
      entityDialogVisible: false,
      entityDialogTitle: "",
      // 英文表名和中文翻译的对应关系
      translateTableName: {
        "dataaircraft": "飞机",
        "dataship": "水面舰艇",
        "datasubmarine": "潜艇",
        "datafacility": "地面兵力与设施",
        "datasatellite": "卫星",
        "dataweapon": "武器",
        "datasensor": "传感器",
        "datacomm": "通信数据链",
        "datapropulsion": "推进系统",
        "datawarhead": "战斗部",
        "datamagazine": "弹药库",
        "dataloadout": "挂载方案",
        "datamount": "挂架",
        "enumloadoutmissionprofile": "任务剖面",
        "datasatelliteorbits": "卫星轨道"
      },
      // 燃油推进系统的关系
      propulsionFuelMap: {
        "其他": "无需燃料", "涡轮喷气发动机": "航空燃油", "涡轮风扇发动机": "航空燃油",
        "涡轮螺旋桨发动机": "航空燃油", "直升机涡轮轴发动机": "航空燃油", "柴油发动机": "柴油",
        "蒸汽轮机": "燃油", "燃气涡轮发动机": "气体燃料", "电力驱动": "蓄电池",
        "不依赖空气推进": "不依赖空气", "火箭发动机": "火箭燃料", "鱼雷发动机": "鱼雷燃料"
      },
      manageEquipVisible: false,
      triggerImportEntityDialog: false,
      importXmlFileInfo: {
        cover: true,
        uploadFiles: [],
        fileType: "",
        fileName: ""
      },
      importEntityVisible: false,
      trueOrFalse: [
        {
          value: true,
          label: "是"
        }, {
          value: false,
          label: "否"
        }
      ],
      baseMenuVisible: false,
      // 基础数据左侧树的编辑弹框,控制显示
      treeMenuDialogVisible: false,
      // 新增节点名称
      newTreeName: "",
      // 新增节点的备注
      newComment: "",
      // 右键菜单弹框标题
      menuTitle: "",
      newCategory: "",
      newEntityType: "",
      newType: "",
      typeList: [],
      typeList1: [],
      newCategoryList: [],
      newCategoryList1: [],
      //六大实体数组
      entityTypeList: [{ value: "Aircraft", label: "飞机" },
        { value: "Ship", label: "水面舰艇" },
        { value: "Submarine", label: "潜艇" },
        { value: "Facility", label: "地面设施" },
        { value: "Satellite", label: "卫星" },
        { value: "Weapon", label: "武器" },
        { value: "", label: "" }],
      // 详情弹框的弹框标题
      nodeDetailDialogTitle: "",
      // 详情弹框的显示控制
      nodeDetailDialogVisible: false,
      // 树节点的详细信息
      detailData: {},
      flgName: "",  //账号
      privatisation: "", //私有化
      createUser: "",  //编辑时传入创建人
      applyTotalDialog: false, //申请共有数据
      applyTotalDialogTitle: "",//申请共有数据标题
      applyForm: {
        id: "",
        type: "",
        name: "",
        reason: "",
        guid: ""
      },
      //设置导入导出权限
      setImport: false,
      setExport: false,
      //申请公有数据
      applyType: "",  //申请公有数据类型
      ispplyType: "",//判断是申请或者更新
      componentnumber: "", //组件编号针对卫星轨道
      flagPrivate: 0, //复制私有数据标识 0 公有 1私有

      //武器剖面页面====2022-07-04

      weaponsFormDialog: false,
      weaponsFormDialogTitle: "添加武器剖面",
      profileX: [],  //距离
      profileY: [],  //高度
      profileShow: false,
      profileShowTitle: "剖面预览",
      profileDescribe: "",
      editWeaponsFormDialog: true,
      editWeaponsForm: {
        description: "", //描述
        comment: "", //备注
        formUpRangeValue: 0,//出航段的距离范围（km）
        formUpRangepercent: 0, //出航距离占武器发射点到目标距离百分比
        formUpAltitude: 0, //出航段最大高度(m)
        formUpSpeed: 0,  //出航段最大速度（km/h）
        formUpAltitudeTerrainFollowing: 0, //出航段是否地形跟随
        cruiseFirstRangeValue: 0,  //巡航前段的距离范围值（km）
        cruiseeFirstRangePercent: 0, //巡航前段距离占武器发射点到目标距离的百分比
        cruiseeFirstAltitudeTerrainFollowing: 0, //巡航前段是否地形跟随  checkbox
        cruiseeFirstAltitude: 0, //巡航前段高度（m）
        cruiseeFirstSpeed: 0, //巡航前段速度(km/h)
        cruiseMiddleRangeValue: 0, //巡航中段的距离范围值（km）
        cruiseMiddleRangePercent: 0, //巡航中段距离占武器发射点到目标距离的百分比
        cruiseMiddleAltitudeTerrainFollowing: 0, //巡航中段是否地形跟随
        cruiseMiddleAltitude: 0,//巡航中段高度（m）
        cruiseMiddleSpeed: 0,//巡航中段速度（km/h）
        cruiseLastRangeValue: 0, //巡航后段的距离范围值（km）
        cruiseLastRangePercent: 0, //巡航后段距离占武器发射点到目标距离的百分比
        cruiseLastAltitudeTerrainFollowing: 0, //巡航后段是否地形跟随
        cruiseLastAltitude: 0, //巡航后段高度（m）
        cruiseLastSpeed: 0, //巡航后段速度（km/h）
        attackRangeValue: 0, //攻击段的距离范围值（km）
        attackRangePercent: 0,//攻击段距离占武器发射点到目标距离的百分比
        attackAltitudeTerrainFollowing: 0, //攻击段是否地形跟随
        attackDefaultAltitude: 0, //攻击段默认高度（m）
        attackDefaultSpeed: 0  //攻击段默认速度（km/h）
      },
      weaponprofileList: [], //武器剖面列表
      weaponcurrentPage: 1,
      weaponpageSize: 10,
      weapontotalNum: 0,
      weapondescribe: "",
      addOredit: "",
      profileShow1: false,
      profileShowTitle1: "剖面预览",
      profileDescribe1: "",
      //详情
      detailWeaponsForm: {
        description: "", //描述
        comment: "", //备注
        formUpRangeValue: 0,//出航段的距离范围（km）
        formUpRangepercent: 0, //出航距离占武器发射点到目标距离百分比
        formUpAltitude: 0, //出航段最大高度(m)
        formUpSpeed: 0,  //出航段最大速度（km/h）
        formUpAltitudeTerrainFollowing: 0, //出航段是否地形跟随
        cruiseFirstRangeValue: 0,  //巡航前段的距离范围值（km）
        cruiseeFirstRangePercent: 0, //巡航前段距离占武器发射点到目标距离的百分比
        cruiseeFirstAltitudeTerrainFollowing: 0, //巡航前段是否地形跟随  checkbox
        cruiseeFirstAltitude: 0, //巡航前段高度（m）
        cruiseeFirstSpeed: 0, //巡航前段速度(km/h)
        cruiseMiddleRangeValue: 0, //巡航中段的距离范围值（km）
        cruiseMiddleRangePercent: 0, //巡航中段距离占武器发射点到目标距离的百分比
        cruiseMiddleAltitudeTerrainFollowing: 0, //巡航中段是否地形跟随
        cruiseMiddleAltitude: 0,//巡航中段高度（m）
        cruiseMiddleSpeed: 0,//巡航中段速度（km/h）
        cruiseLastRangeValue: 0, //巡航后段的距离范围值（km）
        cruiseLastRangePercent: 0, //巡航后段距离占武器发射点到目标距离的百分比
        cruiseLastAltitudeTerrainFollowing: 0, //巡航后段是否地形跟随
        cruiseLastAltitude: 0, //巡航后段高度（m）
        cruiseLastSpeed: 0, //巡航后段速度（km/h）
        attackRangeValue: 0, //攻击段的距离范围值（km）
        attackRangePercent: 0,//攻击段距离占武器发射点到目标距离的百分比
        attackAltitudeTerrainFollowing: 0, //攻击段是否地形跟随
        attackDefaultAltitude: 0, //攻击段默认高度（m）
        attackDefaultSpeed: 0  //攻击段默认速度（km/h）
      },
      detailWeaponsFormDialogTitle: "武器剖面详情",
      detailWeaponsFormDialog: false,
      checkType: "", //设置参数
      newLabel: "",
      newGuid: "",

      //航天五院===卫星批量删除及导入
      multipleSatelliteList: [],
      combinationImportDialog: false,
      combinationImportForm: {
        tableName: "",
        excelFile: [],
        txtFile: [],
        cover: "", //使用原始数据（0）或新数据（1）
        guid: "",
        id: ""
      },
      fileListSatelliteExcel: [],
      fileListSatelliteTxt: [],
      selectWayDialog: false,
      combinationImportSingleDialog: false, //单节点导入
      resultImportDialog: false,
      resultImportTotal: "", //导入结果多少条
      // 组合导入提示结果
      resultImportDialogzh: false,
      resultImportTotalzu: "",
      satelliteorbitsCount: "",
      satelliteCount: "",
      satelliteorbitsDiscardCount: "",
      satelliteDiscardCount: "",
      satelliteImportData: {},
      excelImportDataTip: false,
      txtImportDataTip: false,
      orbitalImportTotal: "",
      orbitalImportTotalInvalid: "",
      //判断是否是私有化版本
      privateVersion: "", //0通用版本  1私有化版本
      //2023-02-27 卫星轨道复制guid错误
      copyguid: ""
    };
  },
  created() {
    this.loadCountryOptions();
    if (window.localStorage.getItem("roleAuth") == "其他") {
      this.baseMenuCode = window.localStorage.getItem("baseMenuCode");
      this.baseAuthorType = window.localStorage.getItem("baseAuthorType");
      this.roleAuth = window.localStorage.getItem("roleAuth");
    } else if (window.localStorage.getItem("roleAuth") == "管理员") {
      this.roleAuth = window.localStorage.getItem("roleAuth");
    }
    // this.loadBaseNode();
    this.loadCountryOptions();

    this.flgName = window.localStorage.getItem("account"); //获取当前登录用户；

    //导入导出
    if (window.localStorage.getItem("setType") == "" || window.localStorage.getItem("setType") == null || window.localStorage.getItem("setType") == 0) {
      this.setImport = false;
      this.setExport = false;
    }
    if (window.localStorage.getItem("setType") == 1) {
      this.setImport = true;
      this.setExport = false;
    }
    if (window.localStorage.getItem("setType") == 2) {
      this.setImport = false;
      this.setExport = true;
    }
    if (window.localStorage.getItem("setType") == 3) {
      this.setImport = true;
      this.setExport = true;
    }
    //判断是什么版本
    if (window.localStorage.getItem("msgTime1") == "" || window.localStorage.getItem("msgTime1") == null) {
      this.privateVersion = 0;
    } else {
      this.privateVersion = window.localStorage.getItem("msgTime1").slice(6, 7);
    }

  },

  methods: {
    // 基础数据右键菜单
    baseRightMenu(MouseEvent, object, Node, element) {
      // 禁用网页右键菜单
      document.oncontextmenu = new Function("return false;");
      let level;
      let show = false;
      if (Node != undefined) {
        // 节点层级位置
        level = Node.level;
      }
      // 基础数据的右键菜单
      // 卫星轨道、任务剖面、根节点如实体模型等没有右键菜单
      let isOrbit = this.setCountrySelectDisabled(Node);
      if (Node.data.label == "实体模型") {
        show = true;
        this.baseNodeData = Node;
        this.showDetailItem = false;
        this.showDeleteItem = false;
        this.showEditItem = false;
        this.showDownItem = false;
        this.showUpItem = false;
      } else if (level > 1 && !isOrbit && (Node.data.entitytype == null || Node.data.entitytype == "Aircraft"
        || Node.data.entitytype == "Ship" || Node.data.entitytype == "Submarine"
        || Node.data.entitytype == "Facility" || Node.data.entitytype == "Satellite"
        || Node.data.entitytype == "Weapon")) {
        show = true;
        this.baseNodeData = Node;
        this.showDeleteItem = true;
        this.showEditItem = true;
        this.showDownItem = true;
        this.showUpItem = true;
        this.showDetailItem = true;
        let nodeId = Node.data.guid;

        if (Node.data.entitytype == null) {
          this.showDetailItem = false;
        }
        // 获取父节点的所有子节点，用于判断当前节点是首节点/尾节点
        let allParentChildNode = Node.parent.childNodes;
        if (allParentChildNode.length == 1) {
          // 只有一个节点的情况，上/下移都禁用
          this.showUpItem = false;
          this.showDownItem = false;
        } else if (allParentChildNode[0].data.guid === nodeId) {
          // 首节点，不能上移
          this.showUpItem = false;
        } else if (allParentChildNode[allParentChildNode.length - 1].data.guid === nodeId) {
          // 尾节点，不能下移
          this.showDownItem = false;
        }
      }
      if (!isOrbit && level !== 1 && Node.data.entitytype != null && Node.data.entitytype.toLowerCase() !== "missionprofile" && Node.data.entitytype !== "Aircraft"
        && Node.data.entitytype !== "Ship" && Node.data.entitytype !== "Submarine"
        && Node.data.entitytype !== "Facility" && Node.data.entitytype !== "Satellite"
        && Node.data.entitytype !== "Weapon") {
        show = true;
        this.baseNodeData = Node;
        if (level === 2) {
          // 大类如6大实体，7大组件，不能删除\上移\下移\编辑
          this.showDeleteItem = false;
          this.showEditItem = false;
          this.showDownItem = false;
          this.showUpItem = false;
        } else {
          this.showDeleteItem = true;
          this.showEditItem = true;
          this.showDownItem = true;
          this.showUpItem = true;
          let nodeId = Node.data.guid;
          // 获取父节点的所有子节点，用于判断当前节点是首节点/尾节点
          let allParentChildNode = Node.parent.childNodes;
          if (allParentChildNode.length == 1) {
            // 只有一个节点的情况，上/下移都禁用
            this.showUpItem = false;
            this.showDownItem = false;
          } else if (allParentChildNode[0].data.guid === nodeId) {
            // 首节点，不能上移
            this.showUpItem = false;
          } else if (allParentChildNode[allParentChildNode.length - 1].data.guid === nodeId) {
            // 尾节点，不能下移
            this.showDownItem = false;
          }
        }
      }
      if (!show) {
        this.baseMenuVisible = false;
      } else {
        this.baseMenuVisible = true;
        let menu = document.querySelector(".baseMenu");
        menu.style.cssText = "position: fixed; left: " + (MouseEvent.clientX) + "px" + "; top: " + (MouseEvent.clientY - 25) + "px; z-index: 999; cursor:pointer;";
      }
    },

    getNodeIfo(nodeID, treeType, ifAllNode) {
      let _this = this;
      let newParams = new URLSearchParams();
      newParams.append("parentID", nodeID);
      newParams.append("treeType", treeType);
      newParams.append("ifAllNode", ifAllNode);
      return new Promise((resolve) => {
        modelTree(newParams)
          .then(res => {
            //2022-4-22 主要是添加武器剖面使用
            if (nodeID == "-2") {
              res.obj.push(Object.assign({}, res.obj, { entitytype: "weaponswProfile", guid: "888888", label: "武器剖面", ordernum: "9", parentid: "-2" }));
              resolve(res.obj);
            } else {
              resolve(res.obj);
            }
            // // // 20200426 邓康欣 有无数据都需要返回。如果为空数组，el-tree把节点状态变为文件，否则为目录
            // resolve(res.obj);
          })
          .catch(error => {
            _this.$message.error(error.toString());
          });
      });
    },

    // 20200622 邓康欣 懒加载基础数据的树数据
    loadBaseNode(node, resolve) {
      // 2020/4/24 邓康欣 触发该方法的条件：1、前台树初始化2、点击树的展开图标
      this.satelliteImportData = node; //主要用于卫星及卫星导入数据刷新左侧树
      let nodeId = node.data.guid;
      if (node.data.length == 0) {
        // 前台树初始化
        this.baseTreeData = this.defaultTreeData;
      } else {
        let isOrbit = this.setCountrySelectDisabled(node);
        // 基础数据
        if (isOrbit) {
          // 选择卫星轨道，卫星轨道需要特殊处理
          this.getNodeIfo(nodeId, "orbit", "NO").then((val) => {
            resolve(val);
          });
        } else {
          this.getNodeIfo(nodeId, "base", "NO").then((val) => {
            resolve(val);
          });
        }
      }
    },

    // 20200622 邓康欣 基础树节点点击事件
    handleBaseNodeClick(data) {
      this.newDefaultCategory = data.defaultCategory;
      this.newDefaultType = data.defaultType;
      this.newGuid = data.guid;
      this.newLabel = data.label;
      this.contentPageObj.selectGuid = data.guid;
      this.combinationImportForm.guid = data.guid;  //主要用于卫星及卫星轨道数据组合导入

      // 点击左侧树时重新计算表格高度
      this.getTableHeight();

      if (data.guid !== -1 && data.guid !== -2) {
        // 选择“实体模型”/“组件模型”这些具体的分类项时，不进行数据获取
        // 根据node的data数据获取node节点对象，再设置国家下拉框的禁用与否
        let isOrbit = this.setCountrySelectDisabled(this.$refs.tree.currentNode.node);
        // 基础数据
        if (isOrbit) {
          // 卫星轨道情况
          this.EntityTypeCode = "data" + "Satelliteorbits";
          //获取表格表头信息
          this.tableLabel = this.basicTableLabel["Satelliteorbits"];
          // 把卫星的id赋值，用于后续的卫星轨道添加、编辑、复制操作
          this.orbitId = data.id;
        } else {
          if (data.entitytype === null) {
            this.EntityTypeCode = null;
          } else if (data.entitytype.toLowerCase() === "missionprofile") {
            this.EntityTypeCode = "enumloadoutmissionprofile";
          } else {
            this.EntityTypeCode = "data" + data.entitytype;
          }
          //获取表格表头信息
          // console.log(data.entitytype);
          this.tableLabel = this.basicTableLabel[data.entitytype];
          // console.log(this.tableLabel );
        }
        this.currentPage = 1;
        this.pageSize = 15;
        this.nodeGuid = data.guid;
        if (data.entitytype == "weaponswProfile") {
          this.getweaponProfile();

        } else {
          this.getTableInfo(this.menuType, this.EntityTypeCode, data.guid, this.currentPage, this.pageSize, data);
        }

        // this.getTableInfo(this.menuType, this.EntityTypeCode, data.guid, this.currentPage, this.pageSize, data);
      }
    },
    //2022-4-15 高翠平 获取武器剖面列表开始
    getweaponProfile() {
      this.loading = true;
      this.applyType = "dataweaponswProfile"; //主要是判断类型 用于添加武器剖面使用 --2022-4-12
      this.contentPageObj.weaponsSection = "dataweaponswProfile"; //写死数据
      this.tableData = [];
      let newParams = {
        "describe": this.weapondescribe,
        "startPage": this.weaponcurrentPage,
        "pageNum": this.weaponpageSize,
        "guid": ""
      };
      weaponProfilesList(newParams)
        .then(res => {
          this.loading = false;
          if (res.code == 200) {
            this.weaponprofileList = res.obj.dataweaponprofileList;
            this.weapontotalNum = res.obj.count;
            this.columnFlag = true;

          } else {
            this.$message.error(res.message);
            this.columnFlag = false;
          }
        })
        .catch(error => {
          _this.$message.error(error.toString());
          this.loading = false;
        });

    },
    //分页
    weaponhandleSizeChange(val) {
      this.weaponpageSize = val;
      this.weaponcurrentPage = 1;
      this.getweaponProfile();

    },
    weaponhandleCurrentChange(val) {
      this.weaponcurrentPage = val;
      this.getweaponProfile();
    },
    //搜索
    weaponsearchEntity() {
      this.weaponcurrentPage = 1;
      this.getweaponProfile();
    },
    //2022-4-15 获取武器剖面列表开始--结束

    // 20200622 邓康欣 右侧表格数据---推进系统
    getTableInfo(treeType, tableName, guid, startPage, pageNum, param) {
      this.loading = true;
      this.weaponprofileList = [];
      this.applyType = tableName; //申请公有数据与 主要是判断类型 用于添加武器剖面使用 --2022-4-22
      window.localStorage.setItem("applyType", tableName);
      this.contentPageObj.weaponsSection = tableName;
      // console.log(this.contentPageObj.weaponsSection,param,'申请公有数据')
      let _this = this;
      let newParams = new URLSearchParams();
      newParams.append("treeType", treeType);
      newParams.append("tableName", tableName);
      newParams.append("parentId", guid);
      newParams.append("startPage", startPage);
      newParams.append("pageNum", pageNum);
      newParams.append("countryNum", this.countryNum);
      newParams.append("name", this.searchName);
      newParams.append("flag", this.privatisation);  //筛选私有化
      let id = this.searchId;

      newParams.append("id", typeof id === "undefined" ? "" : id);
      getTableInfos(newParams)
        .then(res => {
          this.loading = false;
          if (res.code == 200) {
            if (res.obj.nodes.length > 0 && res.obj.nodes[0].latitude) {
              _this.locationInfo = res.obj;
            } else {
              _this.tableData = res.obj.nodes;
              // console.log(_this.tableData)
              _this.totalNum = parseInt(res.obj.num);
            }
            this.columnFlag = true;
          } else {
            this.columnFlag = false;
            _this.tableData = null;
            _this.totalNum = null;
          }
        })
        .catch(error => {
          this.loading = false;
          _this.$message.error(error.toString());
        });
    },
    // 设置添加节点的参数
    initAddNode() {
      this.treeMenuDialogVisible = true;
      this.menuOpType = "add";
      this.menuTitle = "添加分类";
      this.newTreeName = "";
      this.newComment = "";
      // 默认全部隐藏
      this.EntityTypeVisible = false;
      this.EntityTypeVisible1 = false;
      this.EntityTypeVisible2 = false;

      let level = this.baseNodeData.level;
      this.newEntityType = "";
      if (this.baseNodeData.data && this.baseNodeData.data.label == "实体模型") {
        this.EntityTypeVisible = true;
        this.EntityTypeVisible1 = true;
        this.EntityTypeVisible2 = true;
        this.newCategory = "";
        this.newType = "";
      } else if (level > 1 && (this.baseNodeData.data.entitytype == null || this.baseNodeData.data.entitytype == "" || this.baseNodeData.data.entitytype == "Aircraft"
        || this.baseNodeData.data.entitytype == "Ship" || this.baseNodeData.data.entitytype == "Submarine"
        || this.baseNodeData.data.entitytype == "Facility" || this.baseNodeData.data.entitytype == "Satellite"
        || this.baseNodeData.data.entitytype == "Weapon")) {
        if (this.baseNodeData.data.entitytype == "" || this.baseNodeData.data.entitytype == null) {
          this.EntityTypeVisible = true;
          this.EntityTypeVisible1 = true;
          this.EntityTypeVisible2 = true;
          this.newCategory = "";
          this.newType = "";
        } else {
          this.EntityTypeVisible = false;
          this.EntityTypeVisible1 = true;
          this.EntityTypeVisible2 = true;
          this.getEntityCategoryType(this.baseNodeData.data.entitytype);
        }
      }
    },
    // 设置编辑节点的参数
    initEditNode() {
      this.treeMenuDialogVisible = true;
      this.menuOpType = "edit";
      this.menuTitle = "重命名分类";
      // 默认全部隐藏
      this.EntityTypeVisible = false;
      this.EntityTypeVisible1 = false;
      this.EntityTypeVisible2 = false;
      // 基础数据
      this.newTreeName = this.baseNodeData.data.label;
      this.newComment = this.baseNodeData.data.comments;

      let level = this.baseNodeData.level;
      if (this.baseNodeData.data.label == "实体模型") {
      } else if (level > 1 && (this.baseNodeData.data.entitytype == null || this.baseNodeData.data.entitytype == "" || this.baseNodeData.data.entitytype == "Aircraft"
        || this.baseNodeData.data.entitytype == "Ship" || this.baseNodeData.data.entitytype == "Submarine"
        || this.baseNodeData.data.entitytype == "Facility" || this.baseNodeData.data.entitytype == "Satellite"
        || this.baseNodeData.data.entitytype == "Weapon")) {
        if (this.baseNodeData.data.entitytype == "" || this.baseNodeData.data.entitytype == null) {
          this.EntityTypeVisible = false;
          this.EntityTypeVisible1 = false;
          this.EntityTypeVisible2 = false;
        } else {
          this.EntityTypeVisible1 = true;
          this.EntityTypeVisible2 = true;
          console.log(this.baseNodeData.data.entitytype, "69696969");
          this.getEntityCategoryType(this.baseNodeData.data.entitytype);
        }
      }
    },
    // 保存右键菜单编辑数据,根据类型跳转到具体的方法
    saveMenuData() {
      let treeName = this.newTreeName;
      if (treeName == "") {
        this.$message.warning("请输入名称");
      } else if (treeName.match(/^(\S.*\S|\S)$/) == null) {
        this.$message.error("名称不能为空格且前后不能有空格，请重新输入");
      } else if (treeName.length >= 8 && (this.menuType === "fileData" || this.menuType === "scenarioData")) {
        this.$message.error("名称不能超过7个字符，请重新输入");
      } else {
        let opType = this.menuOpType;
        if (opType === "add") {
          this.addNode();
        } else if (opType === "edit") {
          this.editNode();
        }
      }
    },
    // 右键菜单，添加
    addNode() {
      if (this.newType == null) {
        this.newType = "";
      }
      if (this.newCategory == null) {
        this.newCategory = "";
      }
      let params = new URLSearchParams();
      params.append("parentId", this.baseNodeData.data.guid);
      params.append("treeName", this.newTreeName);
      params.append("entityType", this.newEntityType);
      params.append("defaultType", this.newType);
      params.append("defaultCategory", this.newCategory);
      params.append("comments", this.newComment == null ? "" : this.newComment);
      addTreeNode(params)
        .then(res => {
          if (res.code == 200) {
            this.$message.success("添加成功");
            this.treeMenuDialogVisible = false;
            // 刷新
            this.partialRefresh(this.baseNodeData);
          } else {
            this.$message.error(res.message);
          }
        })
        .catch(error => {
          this.$message.error(error.toString());
        });
    },
    // 右键菜单，重命名
    editNode() {
      if (this.newType == null) {
        this.newType = "";
      }
      if (this.newCategory == null) {
        this.newCategory = "";
      }
      let params = new URLSearchParams();
      params.append("id", this.baseNodeData.data.guid);
      params.append("treeName", this.newTreeName);
      params.append("comments", this.newComment == null ? "" : this.newComment);
      params.append("defaultType", this.newType);
      params.append("defaultCategory", this.newCategory);
      updateTreeNode(params)
        .then(res => {
          if (res.code == 200) {
            this.$message.success("编辑成功");
            this.treeMenuDialogVisible = false;
            // 刷新
            this.partialRefresh(this.baseNodeData.parent);
          } else {
            this.$message.error(res.message);
          }
        })
        .catch(error => {
          this.$message.error(error.toString());
        });
    },
    // 右键菜单，删除
    deleteNode() {
      let message = "此操作将删除该分类, 是否继续?";
      let params = new URLSearchParams();
      params.append("id", this.baseNodeData.data.guid);
      this.$confirm(message, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        deleteTreeNode(params)
          .then(res => {
            if (res.code == 200) {
              this.$message.success("删除成功");
              this.baseMenuVisible = false;
              // 刷新
              this.partialRefresh(this.baseNodeData.parent);
            } else {
              this.$message.error(res.message);
            }
          })
          .catch(error => {
            this.$message.error(error.toString());
          });
      }).catch(() => {
        this.$message.info("已取消删除");
      });
    },
    // 右键菜单，上移节点
    upNode() {
      let params = new URLSearchParams();
      let url;
      params.append("id", this.baseNodeData.data.guid);
      params.append("parentId", this.baseNodeData.parent.data.guid);
      // 上移，传信号值 1
      params.append("moveSignal", 1);
      upTreeNodeOrder(params)
        .then(res => {
          if (res.code == 200) {
            this.$message.success("上移成功");
            this.partialRefresh(this.baseNodeData.parent);
            this.baseMenuVisible = false;
          } else {
            this.$message.error(res.message);
          }
        })
        .catch(error => {
          this.$message.error(error.toString());
        });
    },
    // 右键菜单，下移节点
    downNode() {
      let params = new URLSearchParams();
      params.append("id", this.baseNodeData.data.guid);
      params.append("parentId", this.baseNodeData.parent.data.guid);
      // 下移，传信号值 -1
      params.append("moveSignal", -1);
      downTreeNodeOrder(params)
        .then(res => {
          if (res.code == 200) {
            this.$message.success("下移成功");
            this.partialRefresh(this.baseNodeData.parent);
            this.baseMenuVisible = false;
          } else {
            this.$message.error(res.message);
          }
        })
        .catch(error => {
          this.$message.error(error.toString());
        });
    },
    // 右键菜单，详情数据
    nodeDetail() {
      let params = new URLSearchParams();
      params.append("id", this.baseNodeData.data.guid);
      getNodeDetailInfo(params)
        .then(res => {
          if (res.code == 200) {
            // 基础数据
            let Note = this.baseNodeData;
            if (Note.parent.parent.data.label == "实体模型") {
              this.detailData = res.obj;
            } else {
              for (let i = 0; i < res.obj.tableData.length; i++) {
                if (res.obj.tableData[i].columnname == "defaultCategory") {
                  res.obj.tableData.splice(i, 1);
                }
                if (res.obj.tableData[i].columnname == "defaultType") {
                  res.obj.tableData.splice(i, 1);
                }
              }
              this.detailData = res.obj;
            }

            this.nodeDetailDialogTitle = this.baseNodeData.data.label + " 分类详情";
            this.nodeDetailDialogVisible = true;
          } else {
            this.$message.error(res.message);
          }
        })
        .catch(error => {
          this.$message.error(error.toString());
        });
    },
    setCountrySelectDisabled(node) {
      let orbit = false;
      // 2020/05/11 邓康欣 组件模型中的组件，无国家做区分，禁用国家筛选框
      let parentNode = node.parent;
      let parentNodeText = parentNode.level;
      // 0为最顶层节点，若父节点为最顶层，则该层为实体模型/组件模型/卫星轨道这一层
      if (0 != parentNodeText) {
        orbit = this.setCountrySelectDisabled(parentNode);
      } else {
        if (node.label == "组件模型") {
          // 选中节点为组件模型及其下级节点时，禁用国家下拉框
          this.countrySelectDisabled = true;
        } else {
          this.countrySelectDisabled = false;
          if (node.label == "卫星轨道") {
            orbit = true;
          }
        }
      }
      return orbit;
    },
    filterCountry(val) {
      this.countryNum = val;
      if (val) {
        // val存在
        this.options = this.countryOptions.filter((item) => {
          if (!!~item.label.indexOf(val) || !!~item.label.toUpperCase().indexOf(val.toUpperCase())) {
            return true;
          }
        });
      } else {
        // val为空时，还原数组
        this.options = this.countryOptions;
      }
    },
    getInfoByRow(row) {
      window.localStorage.setItem("opType", "other");
      // 弹框的标题设置
      let dialogTitle;
      if (this.EntityTypeCode === "enumloadoutmissionprofile") {
        dialogTitle = "任务剖面详情";
      } else if (this.EntityTypeCode == "") {
        dialogTitle = row.armName + "详情";
      } else {
        dialogTitle = row.name + "详情";
      }
      let _this = this;
      if (this.menuType == "base") {
        let newParams = new URLSearchParams();
        newParams.append("guid", row.guid);
        newParams.append("tableName", this.EntityTypeCode);

        if (row.componentnumber) {
          // 卫星轨道的情况
          newParams.append("componentNumber", row.componentnumber);
        } else {
          newParams.append("componentNumber", "-1");
        }

        //这里调用获取详细信息的接口
        entityInfo(newParams)
          .then(res => {
            let list = res.obj;
            if (this.newLabel != "水声通信") {
              for (let i = 0; i < res.obj[0].tableData.length; i++) {
                if (res.obj[0].tableData[i].columnname == "halfrangeber") {
                  res.obj[0].tableData.splice(i, 1);
                  i = i - 1;
                }
                if (res.obj[0].tableData[i].columnname == "quarterrangeber") {
                  res.obj[0].tableData.splice(i, 1);
                  i = i - 1;
                }

                if (res.obj[0].tableData[i].columnname == "halfrangeplr") {
                  res.obj[0].tableData.splice(i, 1);
                  i = i - 1;

                }
                if (res.obj[0].tableData[i].columnname == "quarterrangeplr") {
                  res.obj[0].tableData.splice(i, 1);
                  i = i - 1;
                }
                if (res.obj[0].tableData[i].columnname == "bandwidth") {
                  res.obj[0].tableData.splice(i, 1);
                  i = i - 1;
                }

              }
            }
            for (let i = 0; i < list.length; i++) {
              if (list[i].tableName == "通信/数据链数据") {
                let tableData = list[i].tableData;
                for (let j = 0; j < tableData.length; j++) {
                  if (tableData[j].parentspecific == false) {
                    tableData[j].parentspecific = true;
                  } else {
                    tableData[j].parentspecific = false;
                  }

                }
                list[i].tableData = tableData;
              }
            }
            _this.contentPageObj.tableList = list;
            _this.contentPageObj.showStatus = true;
            _this.contentPageObj.echarts = true;
            _this.contentPageObj.edit = false;
            this.entityDialogVisible = true;
            this.entityDialogTitle = dialogTitle;
          })
          .catch(error => {
            _this.$message.error(error.toString());
          });
      } else if (this.menuType == "army") {
        let newParams = new URLSearchParams();
        newParams.append("guid", row.armGuid);
        newParams.append("tableName", "data" + row.armType);
        newParams.append("componentNumber", "-1");

        //这里调用获取详细信息的接口
        entityInfo(newParams)
          .then(res => {
            _this.contentPageObj.tableList = res.obj;
            _this.contentPageObj.showStatus = true;
            _this.contentPageObj.echarts = true;
            _this.contentPageObj.edit = false;
            this.entityDialogVisible = true;
            this.entityDialogTitle = dialogTitle;
          })
          .catch(error => {
            _this.$message.error(error.toString());
          });
      }
    },
    //基础数据、部队编制每页条数修改后触发的方法
    handleSizeChange(val) {
      this.pageSize = val;
      this.currentPage = 1;
      // this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize);
      this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, 1, this.pageSize, "");
    },
    //基础数据、部队编制当前页修改后触发的方法
    handleCurrentChange(val) {
      this.currentPage = val;
      this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
    },
    // 20200622 邓康欣 没有找到匹配项，置空输入框
    selectBlur(e) {
      this.countryNum = e.target.countryNum;
    },
    // 20200624 邓康欣 增加操作
    addOp() {
      let _this = this;
      if (this.menuType == "base") {
        _this.opType = "add";
        window.localStorage.setItem("opType1", "add"); //主要用于设置导引头
        window.localStorage.setItem("opType", "add");  //用于修改设置图表
        window.localStorage.setItem("createUser", "");
        window.localStorage.setItem("componentFlag", "1");
        let newParams = new URLSearchParams();
        if (this.EntityTypeCode == "") {
          return;
        }
        newParams.append("tableName", this.EntityTypeCode);
        let orbitId = this.orbitId;
        if ("datasatelliteorbits" == this.EntityTypeCode.toLowerCase() && !orbitId) {
          // 对于添加卫星轨道，只有选中具体某一个卫星才能添加
          this.$message.error("卫星轨道必须搭载在卫星上，请选择具体某一个卫星");
        } else {
          defaultInfo(newParams)
            .then(res => {
                if (res.code == 200) {
                  // console.info(this.newLabel);
                  if (this.newLabel != "水声通信") {
                    for (let i = 0; i < res.obj[0].tableData.length; i++) {
                      if (res.obj[0].tableData[i].columnname == "halfrangeber") {
                        res.obj[0].tableData.splice(i, 1);
                        i = i - 1;
                      }
                      if (res.obj[0].tableData[i].columnname == "quarterrangeber") {
                        res.obj[0].tableData.splice(i, 1);
                        i = i - 1;
                      }

                      if (res.obj[0].tableData[i].columnname == "halfrangeplr") {
                        res.obj[0].tableData.splice(i, 1);
                        i = i - 1;

                      }
                      if (res.obj[0].tableData[i].columnname == "quarterrangeplr") {
                        res.obj[0].tableData.splice(i, 1);
                        i = i - 1;
                      }
                      if (res.obj[0].tableData[i].columnname == "bandwidth") {
                        res.obj[0].tableData.splice(i, 1);
                        i = i - 1;
                      }

                    }
                  }
                  for (let i = 0; i < res.obj[0].tableData.length; i++) {
                    if (res.obj[0].tableData[i].columnname == "type") {

                      if (_this.newDefaultType != null && _this.newDefaultType != "") {
                        res.obj[0].tableData[i].default_value = this.newDefaultType;
                        res.obj[0].tableData[i].value = this.newDefaultType;
                      }
                    }
                    if (res.obj[0].tableData[i].columnname == "category") {
                      if (_this.newDefaultCategory != null && _this.newDefaultCategory != "") {
                        res.obj[0].tableData[i].default_value = this.newDefaultCategory;
                        res.obj[0].tableData[i].value = this.newDefaultCategory;
                      }
                    }
                    if (res.obj[0].tableData[i].columnname == "parentdirid") {
                      res.obj[0].tableData[i].default_value = this.newGuid;
                      res.obj[0].tableData[i].value = this.newGuid;
                      res.obj[0].tableData[i].treeName = this.newLabel;
                    }
                  }

                  _this.contentPageObj.tableList = res.obj;
                  _this.contentPageObj.showStatus = true;
                  _this.contentPageObj.echarts = true;
                  _this.contentPageObj.edit = true;
                  this.entityDialogVisible = true;
                  this.entityDialogTitle = "添加" + this.translateTableName[this.EntityTypeCode.toLowerCase()] + "数据";
                } else {
                  _this.$message.error(res.message);
                }
              }
            )
            .catch(error => {
              _this.$message.error(error.toString());
            });
        }
      }
    },
    // 20200624 邓康欣 复制操作
    copyOp(row) {
      this.flagPrivate = 0;
      if (this.privateVersion == "1") {
        if (row.createUser && row.createUser != "admin") {
          this.flagPrivate = 1;
        }
      }
      this.contentPageObj.gcpCopy = true;
      // 弹框的标题设置
      let dialogTitle;
      if (this.EntityTypeCode === "enumloadoutmissionprofile") {
        dialogTitle = "复制任务剖面";
      } else {
        dialogTitle = "复制" + row.name;
      }
      this.copyguid = row.guid;
      let _this = this;
      if (this.menuType == "base") {
        _this.opType = "copy";
        window.localStorage.setItem("opType1", "copy");
        window.localStorage.setItem("opType", "copy");
        window.localStorage.setItem("createUser", row.createUser);
        window.localStorage.setItem("componentFlag", "2");
        let newParams = new URLSearchParams();
        newParams.append("guid", row.guid);
        newParams.append("tableName", this.EntityTypeCode);

        if (row.componentnumber) {
          // 卫星轨道的情况
          newParams.append("componentNumber", row.componentnumber);
          this.orbitNumber = row.componentnumber;
          this.orbitId = row.id;
        } else {
          newParams.append("componentNumber", "-1");
        }

        //这里调用获取详细信息的接口
        editData(newParams)
          .then(res => {
            if (res.code == 200) {
              // 对于复制的情况，删除DBID一项，因为id需要插入数据库后才得到复制后的id
              res.obj[0].tableData.splice(0, 1);
              if (row.componentnumber) {
                // 卫星轨道的情况，需要删除componentnumber列
                res.obj[0].tableData.splice(0, 1);
              }
              let list = res.obj;
              for (let i = 0; i < list.length; i++) {
                if (list[i].tableName == "通信/数据链数据") {
                  let tableData = list[i].tableData;
                  for (let j = 0; j < tableData.length; j++) {
                    if (tableData[j].parentspecific == false) {
                      tableData[j].parentspecific = true;
                    } else {
                      tableData[j].parentspecific = false;
                    }

                  }
                  list[i].tableData = tableData;
                }
              }
              _this.contentPageObj.tableList = list;
              _this.contentPageObj.showStatus = true;
              _this.contentPageObj.echarts = true;
              _this.contentPageObj.edit = true;
              this.entityDialogVisible = true;
              this.entityDialogTitle = dialogTitle;
            } else {
              _this.$message.error(res.message);
            }
          })
          .catch(error => {
            _this.$message.error(error.toString());
          });
      }
    },
    // 20200624 邓康欣 编辑操作
    editOp(row) {
      this.contentPageObj.gcpCopy = false;
      // 弹框的标题设置
      let dialogTitle;
      if (this.EntityTypeCode === "enumloadoutmissionprofile") {
        dialogTitle = "编辑任务剖面";
      } else {
        dialogTitle = "编辑" + row.name;
      }
      let _this = this;
      if (this.menuType == "base") {
        this.editEntityGuid = row.guid;
        this.editEntityId = row.id;
        this.createUser = row.createUser; //编辑时传入创建人
        window.localStorage.setItem("createUser", row.createUser);
        window.localStorage.setItem("componentFlag", "3");

        _this.opType = "edit";
        window.localStorage.setItem("opType1", "edit");
        window.localStorage.setItem("opType", "edit");
        let newParams = new URLSearchParams();
        newParams.append("guid", row.guid);
        newParams.append("tableName", this.EntityTypeCode);
        newParams.append("createUser", this.createUser);

        if (row.componentnumber) {
          // 卫星轨道的情况
          newParams.append("componentNumber", row.componentnumber);
          this.orbitNumber = row.componentnumber;
        } else {
          newParams.append("componentNumber", "-1");
        }

        //这里调用获取详细信息的接口
        editData(newParams)
          .then(res => {
            if (res.code == 200) {
              let list = res.obj;
              if (this.newLabel != "水声通信") {
                for (let i = 0; i < res.obj[0].tableData.length; i++) {
                  if (res.obj[0].tableData[i].columnname == "halfrangeber") {
                    res.obj[0].tableData.splice(i, 1);
                    i = i - 1;
                  }
                  if (res.obj[0].tableData[i].columnname == "quarterrangeber") {
                    res.obj[0].tableData.splice(i, 1);
                    i = i - 1;
                  }

                  if (res.obj[0].tableData[i].columnname == "halfrangeplr") {
                    res.obj[0].tableData.splice(i, 1);
                    i = i - 1;

                  }
                  if (res.obj[0].tableData[i].columnname == "quarterrangeplr") {
                    res.obj[0].tableData.splice(i, 1);
                    i = i - 1;
                  }
                  if (res.obj[0].tableData[i].columnname == "bandwidth") {
                    res.obj[0].tableData.splice(i, 1);
                    i = i - 1;
                  }

                }
              }
              for (let i = 0; i < list.length; i++) {
                if (list[i].tableName == "通信/数据链数据") {
                  let tableData = list[i].tableData;
                  for (let j = 0; j < tableData.length; j++) {
                    if (tableData[j].parentspecific == false) {
                      tableData[j].parentspecific = true;
                    } else {
                      tableData[j].parentspecific = false;
                    }

                  }
                  list[i].tableData = tableData;
                }
              }
              _this.contentPageObj.tableList = list;
              _this.contentPageObj.showStatus = true;
              _this.contentPageObj.echarts = true;
              _this.contentPageObj.edit = true;
              this.entityDialogVisible = true;
              this.entityDialogTitle = dialogTitle;
            } else {
              _this.$message.error(res.message);
            }
          })
          .catch(error => {
            _this.$message.error(error.toString());
          });
      }
    },

    // 20200702 邓康欣 保存数据
    savaData() {
      let params = new URLSearchParams();
      let child = this.$refs.editComponent;
      let data = child.contentList.tableList;
      let componentguid = "";
      //获取任务剖面数据的guid
      for (var j = 0; j < data.length; j++) {
        if (data[j].tableType == "enumloadoutmissionprofile" && data[j].tableName == "任务剖面数据") {
          let length = data[j].tableData.length;
          if (length > 0) {
            if (data[j].tableData[length - 1].componentguid === undefined) {
              componentguid = data[j].tableData[length - 1].value;
              let arr = [];
              for (let i in data[j].tableData) {
                if (data[j].tableData[i].fieldname == "componentguid") {
                  arr.push({ "componentguid": data[j].tableData[i].value });
                }
              }
              data[j].tableData = arr;
            } else {
              componentguid = data[j].tableData[length - 1].componentguid;
            }

          } else {
            this.$message.error("请选择默认任务剖面");
            return;
          }
        }
      }

      let allData = child.copyContentList.tableList[0];
      for (var i = 0; i < allData.length; i++) {
        if (allData.tableData[i].columnname == "parentdirid") {
          // allData.tableData[i].
        }
      }
      // 处理总体数据
      data[0].tableData = this.dealOverallData(allData.tableData);
      //任务剖面数据的guid与主表做关联
      data[0].tableData.defaultmissionprofileguid = componentguid;
      // 任务剖面特殊处理，限制必须按要求输入描述
      if (this.EntityTypeCode === "enumloadoutmissionprofile") {
        if (data[0].tableData.description === "" || data[0].tableData.description === null) {
          this.$message.warning("请输入描述");
          return;
        } else if (data[0].tableData.description && data[0].tableData.description.match(/^(\S.*\S|\S)$/) == null) {
          this.$message.warning("描述不能为空格且前后不能有空格，请重新输入");
          return;
        }
      }

      if (data[0].tableData.name === "") {
        this.$message.warning("请输入名称");
      } else if (data[0].tableData.name && data[0].tableData.name.match(/^(\S.*\S|\S)$/) == null) {
        // 卫星轨道没有这个属性
        this.$message.error("名称不能为空格且前后不能有空格，请重新输入");
      } else if (data[0].tableData.missonname && data[0].tableData.missonname.match(/^(\S.*\S|\S)$/) == null) {
        // 卫星轨道特有的
        this.$message.error("名称不能为空格且前后不能有空格，请重新输入");
      } else if (this.EntityTypeCode.toLowerCase() === "dataweapon" && data[0].tableData.operatorcountry === "") {
        this.$message.error("请选择国家");
      } else if (this.EntityTypeCode.toLowerCase() === "datawarhead" && data[0].tableData.type === 5002 && !data[0].tableData.realweaponid) {
        this.$message.error("请选择真实武器DBID");
      } else if (this.EntityTypeCode.toLowerCase() === "datasensor" && data[0].tableData.masqueradeas === true && !data[0].tableData.realsensorid) {
        this.$message.error("请选择真实传感器DBID");
      } else if (this.EntityTypeCode.toLowerCase() === "dataloadout" && data[0].tableData.defaultmissionprofileguid === "") {
        this.$message.error("请选择默认任务剖面");
      } else {
        // 处理组件数据
        let canSave = true, propulsionType = "", fuelType = "";

        for (var i = 1; i < data.length; i++) {
          if ((this.EntityTypeCode.toLowerCase() === "dataaircraft"
              || this.EntityTypeCode.toLowerCase() === "dataship"
              || this.EntityTypeCode.toLowerCase() === "datasubmarine") &&
            data[i].tableType.toLowerCase().match(/^\w*propulsion$/)) {
            let propulsionData = data[i].tableData;
            let hasEngine = false, hasPropulsion = false;
            propulsionData.forEach(eachPropulsion => {
              let editStatus = eachPropulsion.editStatus;
              if (!editStatus || editStatus !== -1) {
                hasPropulsion = true;
                if (eachPropulsion.numberofengines !== 0) {
                  hasEngine = true;
                  propulsionType = eachPropulsion.type;
                }
              }
            });
            // 飞机、水面舰艇、潜艇必须添加推进系统
            if (propulsionData.length === 0 || !hasPropulsion) {
              this.$message.error("请添加推进系统");
              canSave = false;
              break;
            }
            if (this.EntityTypeCode.toLowerCase() === "dataaircraft" && !hasEngine) {
              this.$message.error("至少一台推进系统的发动机数量不能为0，请重新添加");
              canSave = false;
              break;
            }

          } else if (data[i].tableType.toLowerCase() === "dataaircraftfuel") {
            let fuelData = data[i].tableData;
            let hasFuel = false;
            fuelData.forEach(eachFuel => {
              let editStatus = eachFuel.editStatus;
              if (!editStatus || editStatus !== -1) {
                hasFuel = true;
                fuelType = eachFuel.type;
              }
            });
            if (fuelData.length === 0 || !hasFuel) {
              this.$message.error("请添加燃油");
              canSave = false;
              break;
            }
          }
          //保存要把通信协同作战的值 是，否 进行转换 2021-5-11 徐佩
          if (data[i].tableType.toLowerCase().match(/^\w*comms$/)) {
            if (this.opType != "edit") {
              let list = data[i].tableData;
              for (let k = 0; k < list.length; k++) {
                if (list[k].parentspecific == false) {
                  list[k].parentspecific = true;
                } else {
                  list[k].parentspecific = false;
                }
              }
              data[i].tableData = list;
            }
          }
          data[i].tableData = this.dealComponentData(data[i].tableData);
        }
        // 飞机的推进系统和燃油需要对应，特殊处理
        if (typeof propulsionType !== "undefined" && typeof fuelType !== "undefined" &&
          propulsionType !== "" && fuelType !== "" && this.propulsionFuelMap.hasOwnProperty(propulsionType)) {
          if (this.propulsionFuelMap[propulsionType] !== fuelType) {
            // 不对应的情况
            this.$message.error("添加的燃油类型不能用于推进系统的使用，请重新添加");
            canSave = false;
          }
        }

        //卫星轨道增加明确提示“请同时输入有效的两行根”校验 2021-10-27 徐佩
        if (this.EntityTypeCode.toLowerCase() === "datasatelliteorbits") {
          if (data[0].tableData.tle1 == "-") {
            if (data[0].tableData.tle2 == "-" || data[0].tableData.tle2 != "") {
              this.$message.error("如果设置转发器根数，则必须两条都设置。且一条设置为‘-’即可");
              return false;
            }
          } else if (data[0].tableData.tle2 == "-") {
            if (data[0].tableData.tle1 == "-" || data[0].tableData.tle1 != "") {
              this.$message.error("如果设置转发器根数，则必须两条都设置。且一条设置为‘-’即可");
              return false;
            }
          } else if ((data[0].tableData.tle1 == "" && data[0].tableData.tle2 != "") || (data[0].tableData.tle2 == "" && data[0].tableData.tle1 != "")) {
            this.$message.error("如果设置转发器根数，则必须两条都设置。且一条设置为‘-’即可");
            return false;
          }
        }

        if (canSave) {

          this.loadingDialogVisible = true;
          // 一个限制条件都符合的情况才可以插入数据中
          params.append("tableName", this.EntityTypeCode);
          params.append("data", JSON.stringify(data));
          params.append("flag", this.flagPrivate);
          if (this.opType == "add") {
            // console.log('我是添加')
            if ("datasatelliteorbits" == this.EntityTypeCode.toLowerCase()) {
              // 卫星轨道的情况
              params.append("orbitGuid", this.nodeGuid);
              params.append("orbitId", this.orbitId);
            }
            // console.log(data,'add')
            AddInfo(params)
              .then(res => {
                this.loadingDialogVisible = false;
                if (res.code == 200) {
                  this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
                  this.entityDialogVisible = false;
                  // 如果是操作的卫星，则刷新卫星轨道左侧树
                  if (this.EntityTypeCode.toLowerCase() === "datasatellite") {
                    let orbitNode = this.$refs.tree.getNode(-3);

                    if (orbitNode.loaded) {
                      if (orbitNode.expanded) {
                        this.partialRefresh(orbitNode);
                      } else {
                        orbitNode.loaded = false;
                        orbitNode.expanded = false;
                      }
                    }
                    let arr = ["卫星添加成功！", "在使用卫星之前，请确保已添加对应的轨道数据。"];
                    let str = arr.join("<br/>");
                    this.$message({
                      dangerouslyUseHTMLString: true,
                      message: str,
                      type: "success"
                    });
                  } else {
                    this.$message.success("保存成功");
                  }
                } else {
                  this.$message.error(res.message);
                }
              })
              .catch(error => {
                this.$message.error(error.toString());
                this.loadingDialogVisible = false;
              });
          } else if (this.opType == "copy") {
            if ("datasatelliteorbits" == this.EntityTypeCode.toLowerCase()) {
              // 卫星轨道的情况
              // params.append("orbitGuid", this.nodeGuid);
              params.append("orbitGuid", this.copyguid);
              params.append("orbitId", this.orbitId);
            }
            copyInfo(params)
              .then(res => {
                this.loadingDialogVisible = false;
                if (res.code == 200) {
                  this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
                  this.entityDialogVisible = false;
                  // 如果是操作的卫星，则刷新卫星轨道左侧树
                  if (this.EntityTypeCode.toLowerCase() === "datasatellite") {
                    let orbitNode = this.$refs.tree.getNode(-3);

                    if (orbitNode.loaded) {
                      if (orbitNode.expanded) {
                        this.partialRefresh(orbitNode);
                      } else {
                        orbitNode.loaded = false;
                        orbitNode.expanded = false;
                      }
                    }
                    let arr = ["卫星添加成功！", "在使用卫星之前，请确保已添加对应的轨道数据。"];
                    let str = arr.join("<br/>");
                    this.$message({
                      dangerouslyUseHTMLString: true,
                      message: str,
                      type: "success"
                    });
                  } else {
                    if (this.applyType == "dataSensor") {
                      setTimeout(() => {
                        this.$message.success("保存成功");
                      }, 500);
                    } else {
                      this.$message.success("保存成功");
                    }
                  }
                } else {
                  this.$message.error(res.message);
                }
              })
              .catch(error => {
                this.$message.error(error.toString());
                this.loadingDialogVisible = false;
              });
          } else if (this.opType == "edit") {
            params.append("guid", this.editEntityGuid);
            params.append("id", this.editEntityId);
            params.append("createUser", this.createUser);
            console.log(data, "edit");
            EditInfo(params)
              .then(res => {
                this.loadingDialogVisible = false;
                if (res.code == 200) {
                  this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
                  this.entityDialogVisible = false;
                  // 如果是操作的卫星，则刷新卫星轨道左侧树
                  if (this.EntityTypeCode.toLowerCase() === "datasatellite") {
                    let orbitNode = this.$refs.tree.getNode(-3);

                    if (orbitNode.loaded) {
                      if (orbitNode.expanded) {
                        this.partialRefresh(orbitNode);
                      } else {
                        orbitNode.loaded = false;
                        orbitNode.expanded = false;
                      }
                    }
                    let arr = ["卫星添加成功！", "在使用卫星之前，请确保已添加对应的轨道数据。"];
                    let str = arr.join("<br/>");
                    this.$message({
                      dangerouslyUseHTMLString: true,
                      message: str,
                      type: "success"
                    });
                  } else {
                    this.$message.success("保存成功");
                  }
                } else {
                  this.$message.error(res.message);
                }
              })
              .catch(error => {
                this.$message.error(error.toString());
                this.loadingDialogVisible = false;
              });
            if ("datasatelliteorbits" == this.EntityTypeCode.toLowerCase()) {
              // 卫星轨道的情况
              params.append("orbitNumber", this.orbitNumber);
            }
          }

        }
      }
    },
    // 20200624 邓康欣 删除操作确认框设置
    deleteOpDialog(row) {
      this.$confirm("此操作将永久删除该信息, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        this.deleteOp(row);
      }).catch(() => {
        this.$message({
          type: "info",
          message: "已取消删除"
        });
      });
    },
    deleteOp(row) {
      let _this = this;
      let newParams = new URLSearchParams();
      let url;
      if (this.menuType == "base") {
        newParams.append("guid", row.guid);
        newParams.append("tableName", this.EntityTypeCode);

        if (row.componentnumber) {
          // 卫星轨道的情况
          newParams.append("componentNumber", row.componentnumber);
        } else {
          newParams.append("componentNumber", "-1");
        }
        // url = "/dashboard/basic-data/entity-info";
      }
      //这里调用获取删除信息的接口
      entityInfoDel(newParams)
        .then(res => {
          if (res.code == 200) {
            // 如果是删除最后一条，则跳转到上一页
            const totalPage = Math.ceil((this.totalNum - 1) / this.pageSize);
            this.currentPage = this.currentPage > totalPage ? totalPage : this.currentPage;
            this.currentPage = this.currentPage < 1 ? 1 : this.currentPage;
            // 删除以后刷新表格
            _this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
            _this.$message.success("删除成功");
            // 如果是操作的卫星，则刷新卫星轨道左侧树
            if (this.EntityTypeCode.toLowerCase() === "datasatellite") {
              let orbitNode = this.$refs.tree.getNode(-3);
              if (orbitNode.loaded) {
                if (orbitNode.expanded) {
                  this.partialRefresh(orbitNode);
                } else {
                  orbitNode.loaded = false;
                  orbitNode.expanded = false;
                }
              }
            }
          } else {
            _this.$message.error(res.message);
          }
        })
        .catch(error => {
          _this.$message.error(error.toString());
        });
    },
    // 20200813 邓康欣 处理总体数据为key-value格式，便于后台插入
    dealOverallData(data) {
      let overallData = {};
      for (var i = 0; i < data.length; i++) {
        let key = data[i].columnname.toLowerCase();
        let value = data[i].value;
        if (key === "operatorcountry" && Array.isArray(value)) {
          // 武器国家多选的情况
          overallData[key] = value.toString();
        } else if (key === "realsensorid") {
          overallData.realsensorid = data[i].realsensorid;
          overallData.realsensorguid = data[i].realsensorguid;
        } else if (key === "realweaponid") {
          overallData.realweaponid = data[i].realweaponid;
          overallData.realweaponguid = data[i].realweaponguid;
        } else if (key === "defaultmissionprofile") {
          overallData.defaultmissionprofile = data[i].defaultmissionprofile;
          overallData.defaultmissionprofileguid = data[i].defaultmissionprofileguid;
        } else {
          overallData[key] = value;
        }
      }
      return overallData;
    },
    // 20200813 邓康欣 处理组件数据中是下拉框的情况，把dataid对应的值，赋值到key为data中
    dealComponentData(data) {
      for (var i = 0; i < data.length; i++) {
        let obj = data[i];

        var props = Object.keys(obj);
        for (var j = 0; j < props.length; j++) {
          var propName = props[j];
          if (propName.match(/^.+id$/)) {
            let realName = propName.substring(0, propName.lastIndexOf("id"));
            if (obj.hasOwnProperty(realName)) {
              obj[realName] = obj[propName];
            }
          }
        }
      }

      return data;
    },
    //2021-03-18 ly 导入实体
    triggerImportEntityDialog1() {
      this.importXmlFileInfo = {
        cover: true,
        uploadFiles: [],
        fileType: "",
        fileName: ""
      };
      this.importEntityVisible = true;
    },
    triggerEntityImport() {
      $("#importEntityInput").click();
    },
    promptMessage() {
      if (this.importXmlFileInfo.cover === false) {
        this.$message.warning(
          {
            message: "若选择不覆盖，将无法确保导入后平台下的组件与待导入文件中的组件数量一致"
          }
        );
      }
    },
    //20210318 ly 前端上传文件
    uploadEntity(e) {
      let _this = this;
      let files = e.target.files;
      let size = 0;
      for (let eachFile of files) {
        if (eachFile.size == 0) {
          _this.$message.error("上传文档大小不能位0,请重新上传");
          return;
        }
        size += eachFile.size;
      }

      let n = size / 1024 / 1024;
      if (n > 4096) {
        _this.$message.error("上传文档大小不能超过4GB,请重新上传");
      } else {
        _this.importXmlFileInfo.uploadFiles = files;
        _this.importXmlFileInfo.fileName = "共" + files.length + "个文件";
      }
    },

    importEntity() {
      let cover = this.importXmlFileInfo.cover;
      let files = this.importXmlFileInfo.uploadFiles;
      let length = files.length;
      if (length == 0) {
        this.$message.error("请选择数据和文件");
      } else if (length > 1) {
        this.$message.error("请重新选择，每次只能导入一个文件");
      } else {
        if (cover == null) {
          this.$message.error("请选择是否覆盖");
        }
        for (let eachFile of files) {
          let fileType = eachFile.type;
          if (fileType != "text/xml") {
            this.$message.error("请上传xml文件");
          } else {
            let params = new FormData();
            params.append("uploadFiles", eachFile);
            params.append("cover", this.importXmlFileInfo.cover);
            let loading = this.$loading({
              lock: true,
              text: "导入中...",
              spinner: "el-icon-loading",
              background: "rgba(0,0,0,0.7)"
            });
            importFile(params).then(res => {
              if (res.code == 200) {
                this.$message.success("导入成功!");
                // 刷新数据
                this.importEntityVisible = false;
                loading.close();
              } else {
                this.$message.error("导入失败!");
                this.importXmlFileInfo.fileName = "";  //导入失败时，清除文件
                loading.close();
              }
              this.loadingDialogVisible = false;
            }).catch(error => {
              this.$message.error(error.toString());
              this.importXmlFileInfo.fileName = "";  //导入失败时，清除文件
              this.loadingDialogVisible = false;
              loading.close();
            });
            // 重置文件上传框，避免再次上传同一文件失败
            $("#importEntityInput").val("");
          }
        }
      }
    },
    //取消实体导入
    importEntityCancel() {
      this.importXmlFileInfo.fileName = "";
      this.importEntityVisible = false;
    },
    //左侧树节点实现局部刷新
    partialRefresh(node) {
      //设置loaded为false；模拟一次节点展开事件，加载重命名后的新数据；
      node.loaded = false;
      node.expand();
    },
    //初始化时加载节点
    getEntityCategoryType(param) {
      var str = { "entityType": param };
      getEntityCategoryType(JSON.parse(JSON.stringify(str)))
        .then(res => {
          if (res.code == 200) {
            this.typeList = res.obj.type;
            for (var i = 0; i < this.typeList.length; i++) {
              if (this.baseNodeData.data.defaultType == null) {
                this.newType = null;
              } else if (this.baseNodeData.data.defaultType == this.typeList[i].value) {
                this.newType = this.typeList[i].value;
              }
            }
            this.newCategoryList = res.obj.category;
            for (var j = 0; j < this.newCategoryList.length; j++) {
              if (this.baseNodeData.data.defaultCategory == null) {
                this.newCategory = null;
              } else if (this.baseNodeData.data.defaultCategory == this.newCategoryList[j].value) {
                this.newCategory = this.newCategoryList[j].value;
              }
            }
          }
        })
        .catch(error => {
          this.$message.error(error.toString());
        });
    },
    indexSekect(event) {
      this.entityType = event;
      if ("" == this.entityType || this.entityType == null) {
        this.EntityTypeVisible1 = false;
        this.EntityTypeVisible2 = false;
      } else {
        this.EntityTypeVisible1 = true;
        this.EntityTypeVisible2 = true;
      }
      var str = { "entityType": this.entityType };
      getEntityCategoryType(JSON.parse(JSON.stringify(str)))
        .then(res => {
          if (res.code == 200) {
            this.typeList = res.obj.type;
            this.newType = this.typeList[0].value;
            this.newCategoryList = res.obj.category;
            this.newCategory = this.newCategoryList[0].value;
          }
        })
        .catch(error => {
          this.$message.error(error.toString());
        });
    },
    // 加载国家下拉框数据
    loadCountryOptions() {
      getCountryInfo()
        .then(res => {
          // 20200507 邓康欣 增加国家的‘所有’筛选项，区分与‘全部’（国家为‘全部’）
          let data = [{ label: "所有", value: "-1" }];
          data = data.concat(res.obj);
          this.countryOptions = data;
          this.options = data;
        })
        .catch(error => {
          this.$message.error(error.toString());
        });
    },
    // 20200622 邓康欣 根据国家和名称查询
    searchEntity() {
      this.currentPage = 1;
      this.pageSize = 15;
      this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
      this.loadCountryOptions();
    },
    entityDialogVisibleCancel() {
      this.entityDialogVisible = false;
    },
    cloumnWidth(index) {
      if (index == 8) {
        return 120;
      }
      if (index == 0) {
        return 90;
      }
    },
    //筛选
    privatisationBt() {
      this.currentPage = 1;
      this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
    },

    //申请共有数据
    applyTotal(row) {
      console.log(row);
      console.log(this.applyType);
      this.applyForm.reason = "";
      this.applyTotalDialog = true;
      this.ispplyType = "add";
      this.applyTotalDialogTitle = "申请成为公有数据";
      if (this.applyType == "dataAircraft") {
        this.applyForm.type = "飞机";
      }
      if (this.applyType == "dataShip") {
        this.applyForm.type = "水面舰艇";
      }
      if (this.applyType == "dataSubmarine") {
        this.applyForm.type = "潜艇";
      }
      if (this.applyType == "dataFacility") {
        this.applyForm.type = "地面兵力与设施";
      }
      if (this.applyType == "dataSatellite") {
        this.applyForm.type = "卫星";
      }
      if (this.applyType == "dataWeapon") {
        this.applyForm.type = "武器";
      }
      if (this.applyType == "dataSensor") {
        this.applyForm.type = "传感器";
      }
      if (this.applyType == "dataComm") {
        this.applyForm.type = "通信/数据链";
      }
      if (this.applyType == "dataPropulsion") {
        this.applyForm.type = "推进系统";
      }
      if (this.applyType == "dataWarhead") {
        this.applyForm.type = "战斗部";
      }
      if (this.applyType == "dataMagazine") {
        this.applyForm.type = "弹药库";
      }
      if (this.applyType == "dataLoadout") {
        this.applyForm.type = "挂载方案";
      }
      if (this.applyType == "dataMount") {
        this.applyForm.type = "挂架";
      }
      this.componentnumber = "";
      if (this.applyType == "dataSatelliteorbits") { //卫星轨道
        this.applyForm.id = row.id + "-" + row.componentnumber;
        // console.log(this.applyForm.id,'卫星轨道')
        this.applyForm.name = row.name;
        this.applyForm.type = "卫星轨道";
        this.componentnumber = row.componentnumber; //组件编号
      } else if (this.applyType == "enumloadoutmissionprofile") {
        this.applyType = "data" + this.applyType;
        this.applyForm.id = row.id;
        this.applyForm.name = row.description;
        this.applyForm.type = "任务剖面";
        this.componentnumber = "";
      } else if (this.applyType == "dataweaponswProfile") {
        this.applyForm.id = row.guid;
        this.applyForm.name = row.description;
        this.applyForm.type = "武器剖面";
      } else {
        this.applyForm.id = row.id;
        this.applyForm.name = row.name;
        this.componentnumber = "";
      }
      this.applyForm.guid = row.guid;

    },
    applyAdd() {
      let newParams = {
        "dbId": this.applyForm.id,
        "guid": this.applyForm.guid,
        "name": this.applyForm.name,
        "type": this.applyForm.type,
        "remark": this.applyForm.reason,
        "tableName": this.applyType.toLowerCase(),
        "componentId": this.componentnumber
      };
      if (this.ispplyType == "add") {
        saveApply(newParams).then((res) => {
          if (res.code == "200") {
            this.$message.success("申请已提交!");
            this.applyTotalDialog = false;
            this.applyForm.reason = "";
            this.ispplyType = "";

            if (this.applyType == "dataweaponswProfile") {
              this.getweaponProfile();
              console.log("456");
            } else {
              console.log("123");
              this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
            }

          }
        });
      } else if (this.ispplyType == "update") {
        updateApply(newParams).then((res) => {
          if (res.code == "200") {
            this.$message.success("申请已提交!");
            this.applyTotalDialog = false;
            this.applyForm.reason = "";
            this.ispplyType = "";
            if (this.applyType == "dataweaponswProfile") {
              this.getweaponProfile();
            } else {
              this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
            }
          }
        });
      }
    },
    applyCancel() {
      this.applyTotalDialog = false;
      this.applyForm.reason = "";
      this.ispplyType = "";
    },
    undoTotal(row) {
      let message = "此操作将撤销对本条数据的公有申请, 是否继续?";
      this.$confirm(message, "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        let type = "";
        let id = "";
        let name = "";
        if (this.applyType == "dataAircraft") {
          type = "飞机";
        }
        if (this.applyType == "dataShip") {
          type = "水面舰艇";
        }
        if (this.applyType == "dataSubmarine") {
          this.applyForm.type = "潜艇";
        }
        if (this.applyType == "dataFacility") {
          type = "地面兵力与设施";
        }
        if (this.applyType == "dataSatellite") {
          type = "卫星";
        }
        if (this.applyType == "dataWeapon") {
          this.applyForm.type = "武器";
        }
        if (this.applyType == "dataSensor") {
          type = "传感器";
        }
        if (this.applyType == "dataComm") {
          type = "通信/数据链";
        }
        if (this.applyType == "dataPropulsion") {
          type = "推进系统";
        }
        if (this.applyType == "dataWarhead") {
          type = "战斗部";
        }
        if (this.applyType == "dataMagazine") {
          type = "弹药库";
        }
        if (this.applyType == "dataLoadout") {
          type = "挂载方案";
        }
        if (this.applyType == "dataMount") {
          type = "挂架";
        }
        this.componentnumber = "";
        if (this.applyType == "dataSatelliteorbits") { //卫星轨道
          id = row.id + " - " + row.componentnumber;
          name = row.name;
          type = "卫星轨道";
          this.componentnumber = row.componentnumber; //组件编号
        } else if (this.applyType == "enumloadoutmissionprofile") {
          this.applyType = "data" + this.applyType;
          id = row.id;
          name = row.description;
          type = "任务剖面";
          this.componentnumber = "";
        } else if (this.applyType == "dataweaponswProfile") {
          this.applyForm.id = row.guid;
          this.applyForm.name = row.description;
          this.applyForm.type = "武器剖面";
        } else {
          id = row.id;
          name = row.name;
          this.componentnumber = "";
        }
        let newParams = {
          "dbId": id,
          "guid": row.guid,
          "name": name,
          "type": type,
          "remark": "",
          "tableName": this.applyType.toLowerCase(),
          "lastStatus": row.lastStatus,
          "componentId": this.componentnumber //针对卫星轨道组件编号
        };
        cancelApply(newParams).then((res) => {
          if (res.code == "200") {
            this.$message.success("撤销成功!");
            if (this.applyType == "dataweaponswProfile") {
              this.getweaponProfile();
            } else {
              this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
            }
          } else {

          }
        });
      }).catch(() => {
        this.$message({
          type: "info",
          message: "已取消撤销"
        });

      });
    },
    updateTotal(row) {
      this.applyForm.reason = "";
      this.applyTotalDialog = true;
      this.ispplyType = "update";
      this.applyTotalDialogTitle = "申请更新公有数据";
      if (this.applyType == "dataAircraft") {
        this.applyForm.type = "飞机";
      }
      if (this.applyType == "dataShip") {
        this.applyForm.type = "水面舰艇";
      }
      if (this.applyType == "dataSubmarine") {
        this.applyForm.type = "潜艇";
      }
      if (this.applyType == "dataFacility") {
        this.applyForm.type = "地面兵力与设施";
      }
      if (this.applyType == "dataSatellite") {
        this.applyForm.type = "卫星";
      }
      if (this.applyType == "dataWeapon") {
        this.applyForm.type = "武器";
      }
      if (this.applyType == "dataSensor") {
        this.applyForm.type = "传感器";
      }
      if (this.applyType == "dataComm") {
        this.applyForm.type = "通信/数据链";
      }
      if (this.applyType == "dataPropulsion") {
        this.applyForm.type = "推进系统";
      }
      if (this.applyType == "dataWarhead") {
        this.applyForm.type = "战斗部";
      }
      if (this.applyType == "dataMagazine") {
        this.applyForm.type = "弹药库";
      }
      if (this.applyType == "dataLoadout") {
        this.applyForm.type = "挂载方案";
      }
      if (this.applyType == "dataMount") {
        this.applyForm.type = "挂架";
      }
      this.componentnumber = "";
      if (this.applyType == "dataSatelliteorbits") { //卫星轨道
        this.applyForm.id = row.id + " - " + row.componentnumber;
        this.applyForm.name = row.name;
        this.applyForm.type = "卫星轨道";
        this.componentnumber = row.componentnumber; //组件编号
      } else if (this.applyType == "enumloadoutmissionprofile") {
        this.applyType = "data" + this.applyType;
        this.applyForm.id = row.id;
        this.applyForm.name = row.description;
        this.applyForm.type = "任务剖面";
        this.componentnumber = "";
      } else if (this.applyType == "dataweaponswProfile") {
        this.applyForm.id = row.guid;
        this.applyForm.name = row.description;
        this.applyForm.type = "武器剖面";
        this.componentnumber = "";
      } else {
        this.applyForm.id = row.id;
        this.applyForm.name = row.name;
        this.componentnumber = "";
      }
      this.applyForm.guid = row.guid;

    },
    //武器剖面========================================================================
    //初始化参数
    resetWeaponPar() {
      this.editWeaponsForm = {
        description: "", //描述
        comment: "", //备注
        formUpRangeValue: 0,//出航段的距离范围（km）
        formUpRangepercent: 0, //出航距离占武器发射点到目标距离百分比
        formUpAltitude: 0, //出航段最大高度(m)
        formUpSpeed: 0,  //出航段最大速度（km/h）
        formUpAltitudeTerrainFollowing: 0, //出航段是否地形跟随
        cruiseFirstRangeValue: 0,  //巡航前段的距离范围值（km）
        cruiseeFirstRangePercent: 0, //巡航前段距离占武器发射点到目标距离的百分比
        cruiseeFirstAltitudeTerrainFollowing: 0, //巡航前段是否地形跟随  checkbox
        cruiseeFirstAltitude: 0, //巡航前段高度（m）
        cruiseeFirstSpeed: 0, //巡航前段速度(km/h)
        cruiseMiddleRangeValue: 0, //巡航中段的距离范围值（km）
        cruiseMiddleRangePercent: 0, //巡航中段距离占武器发射点到目标距离的百分比
        cruiseMiddleAltitudeTerrainFollowing: 0, //巡航中段是否地形跟随
        cruiseMiddleAltitude: 0,//巡航中段高度（m）
        cruiseMiddleSpeed: 0,//巡航中段速度（km/h）
        cruiseLastRangeValue: 0, //巡航后段的距离范围值（km）
        cruiseLastRangePercent: 0, //巡航后段距离占武器发射点到目标距离的百分比
        cruiseLastAltitudeTerrainFollowing: 0, //巡航后段是否地形跟随
        cruiseLastAltitude: 0, //巡航后段高度（m）
        cruiseLastSpeed: 0, //巡航后段速度（km/h）
        attackRangeValue: 0, //攻击段的距离范围值（km）
        attackRangePercent: 0,//攻击段距离占武器发射点到目标距离的百分比
        attackAltitudeTerrainFollowing: 0, //攻击段是否地形跟随
        attackDefaultAltitude: 0, //攻击段默认高度（m）
        attackDefaultSpeed: 0  //攻击段默认速度（km/h）
      };
    },
    // 1.添加武器剖面
    addWeapon() {
      this.weaponsFormDialog = true;
      this.checkType = "1";
      this.addOredit = "add"; //判断类型是添加
      this.weaponsFormDialogTitle = "添加武器剖面";
      this.resetWeaponPar();  //初始化数据
    },
    //复制
    weaponcopy(row) {
      this.addOredit = "copy"; //判断类型是编辑
      this.checkType = "";
      this.weaponsFormDialogTitle = "复制武器剖面";
      if (row.attackAltitudeTerrainFollowing == "0") {
        row.attackAltitudeTerrainFollowing = false;
      } else {
        row.attackAltitudeTerrainFollowing = true;
      }
      if (row.cruiseLastAltitudeTerrainFollowing == "0") {
        row.cruiseLastAltitudeTerrainFollowing = false;
      } else {
        row.cruiseLastAltitudeTerrainFollowing = true;
      }
      if (row.cruiseMiddleAltitudeTerrainFollowing == "0") {
        row.cruiseMiddleAltitudeTerrainFollowing = false;
      } else {
        row.cruiseMiddleAltitudeTerrainFollowing = true;
      }
      if (row.cruiseeFirstAltitudeTerrainFollowing == "0") {
        row.cruiseeFirstAltitudeTerrainFollowing = false;
      } else {
        row.cruiseeFirstAltitudeTerrainFollowing = true;
      }
      if (row.formUpAltitudeTerrainFollowing == "0") {
        row.formUpAltitudeTerrainFollowing = false;
      } else {
        row.formUpAltitudeTerrainFollowing = true;
      }
      if (row.formUpRangeValue != 0) {
        this.checkType = "2";
      }
      if (row.formUpRangepercent != 0) {
        this.checkType = "1";
      }
      this.editWeaponsForm = row;
      this.weaponsFormDialog = true;

    },
    //编辑获取数据
    weaponedit(row) {
      console.log(row);
      this.checkType = "";
      this.addOredit = "edit"; //判断类型是编辑
      this.weaponsFormDialogTitle = "编辑武器剖面";
      if (row.attackAltitudeTerrainFollowing == "0") {
        row.attackAltitudeTerrainFollowing = false;
      } else {
        row.attackAltitudeTerrainFollowing = true;
      }
      if (row.cruiseLastAltitudeTerrainFollowing == "0") {
        row.cruiseLastAltitudeTerrainFollowing = false;
      } else {
        row.cruiseLastAltitudeTerrainFollowing = true;
      }
      if (row.cruiseMiddleAltitudeTerrainFollowing == "0") {
        row.cruiseMiddleAltitudeTerrainFollowing = false;
      } else {
        row.cruiseMiddleAltitudeTerrainFollowing = true;
      }
      if (row.cruiseeFirstAltitudeTerrainFollowing == "0") {
        row.cruiseeFirstAltitudeTerrainFollowing = false;
      } else {
        row.cruiseeFirstAltitudeTerrainFollowing = true;
      }
      if (row.formUpAltitudeTerrainFollowing == "0") {
        row.formUpAltitudeTerrainFollowing = false;
      } else {
        row.formUpAltitudeTerrainFollowing = true;
      }
      if (row.formUpRangeValue != 0) {
        this.checkType = "2";
      }
      if (row.formUpRangepercent != 0) {
        this.checkType = "1";
      }
      this.editWeaponsForm = row;
      this.weaponsFormDialog = true;

    },
    //删除
    weapondelete(row) {
      this.$confirm("此操作将永久删除该信息, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        let newParams = {
          "guid": row.guid
        };
        deleteWeaponProfiles(newParams).then(res => {
          if (res.code == 200) {
            // 如果是删除最后一条，则跳转到上一页
            const totalPage = Math.ceil((this.weapontotalNum - 1) / this.weaponpageSize);
            this.weaponcurrentPage = this.weaponcurrentPage > totalPage ? totalPage : this.weaponcurrentPage;
            this.weaponcurrentPage = this.weaponcurrentPage < 1 ? 1 : this.weaponcurrentPage;
            // 删除以后刷新表格
            this.getweaponProfile();
            this.$message.success("删除成功");
          } else {
            this.$message.error("删除失败");
          }
        })
          .catch(error => {
            this.$message.error(error.toString());
          });
      }).catch(() => {
        this.$message.info("已取消删除");
      });
    },
    //预览
    weaponshow(row) {
      this.profileX = [];
      this.profileY = [];
      this.profileDescribe = row.description;
      let unitType = "";
      if (row.formUpRangepercent != 0) {
        unitType = "距离（单位/%）";
        this.profileX.push(row.formUpRangepercent + "%", row.cruiseeFirstRangePercent + "%", row.cruiseMiddleRangePercent + "%", row.cruiseLastRangePercent + "%", row.attackRangePercent + "%");
      } else {
        unitType = "距离（单位/km）";
        this.profileX.push(row.formUpRangeValue + "km", row.cruiseFirstRangeValue + "km", row.cruiseMiddleRangeValue + "km", row.cruiseLastRangeValue + "km", row.attackRangeValue + "km");
      }

      this.profileY.push(row.formUpAltitude, row.cruiseeFirstAltitude, row.cruiseMiddleAltitude, row.cruiseLastAltitude, row.attackDefaultAltitude);
      this.profileShow = true;
      this.$nextTick(() => {
        echarts.init(document.getElementById("echartShow")).dispose();
        let myChartDrawer = echart.init(document.getElementById("echartShow"));
        let option = {
          title: {
            text: "剖面预览"
          },
          tooltip: {
            trigger: "axis"
          },
          // legend:{
          //   data:['距离','高度',]
          // },
          grid: {
            left: "7%",
            right: "4%",
            bottom: "10%",
            containLabel: true
          },
          // toolbox:{
          //     feature:{
          //         saveAsImage:{}
          //     }
          // },
          xAxis: {
            type: "category",
            // boundaryGap:false,
            data: this.profileX,
            name: unitType,
            // axisLabel:{
            //     formatter:'{value}km'
            // },
            nameLocation: "middle",
            nameTextStyle: {
              padding: 20,
              fontSize: 16
            }
          },
          yAxis: {
            type: "value",
            name: "高度（单位:m）",
            nameLocation: "middle",
            nameTextStyle: {
              padding: 40,
              fontSize: 16
            },

            axisLine: {
              show: false
            },
            axisTick: {
              show: false
            }

          },
          series: [
            {
              type: "line",
              smooth: true,
              stack: "Total",
              data: this.profileY,
              itemStyle: {
                normal: {
                  color: "#1890ff",
                  label: {
                    show: true,
                    color: "#1890ff"
                  },
                  lineStyle: {
                    color: "#1890ff"
                  }
                }
              }
            }
          ]
        };
        myChartDrawer.setOption(option);
      });

    },
    //剖面预览
    showProfileBtn() {
      this.profileX = [];
      this.profileY = [];
      let unitType = "";
      if (this.editWeaponsForm.formUpRangepercent == 0 && this.editWeaponsForm.cruiseeFirstRangePercent == 0 && this.editWeaponsForm.cruiseMiddleRangePercent == 0 && this.editWeaponsForm.cruiseLastRangePercent == 0 && this.editWeaponsForm.attackRangePercent == 0 && this.editWeaponsForm.formUpRangeValue == 0 && this.editWeaponsForm.cruiseFirstRangeValue == 0 && this.editWeaponsForm.cruiseMiddleRangeValue == 0 && this.editWeaponsForm.cruiseLastRangeValue == 0 && this.editWeaponsForm.attackRangeValue == 0) {
        this.$message.error("请先设置距离百分比或距离范围（优先设置距离百分比）");
        return;
      }
      //百分比
      if (this.editWeaponsForm.formUpRangepercent != 0 || this.editWeaponsForm.cruiseeFirstRangePercent != 0 || this.editWeaponsForm.cruiseMiddleRangePercent != 0 || this.editWeaponsForm.cruiseLastRangePercent != 0 || this.editWeaponsForm.attackRangePercent != 0) {
        if (this.editWeaponsForm.formUpRangepercent == 0) {
          this.$message.error("请设置出航距离占武器发射点到目标距离百分比");
          return;

        }
        if (this.editWeaponsForm.cruiseeFirstRangePercent == 0) {
          this.$message.error("请设置巡航前段距离占武器发射点到目标距离的百分比");
          return;
        }

        if (this.editWeaponsForm.cruiseMiddleRangePercent == 0) {
          this.$message.error("请设置巡航中段距离占武器发射点到目标距离的百分比");
          return;
        }
        if (this.editWeaponsForm.cruiseLastRangePercent == 0) {
          this.$message.error("请设置巡航后段距离占武器发射点到目标距离的百分比");
          return;
        }
        if (this.editWeaponsForm.attackRangePercent == 0) {
          this.$message.error("请设置攻击段距离占武器发射点到目标距离的百分比");
          return;
        }
      }
      if (this.editWeaponsForm.formUpRangeValue != 0 || this.editWeaponsForm.cruiseFirstRangeValue != 0 || this.editWeaponsForm.cruiseMiddleRangeValue != 0 || this.editWeaponsForm.cruiseLastRangeValue != 0 || this.editWeaponsForm.attackRangeValue != 0) {
        if (this.editWeaponsForm.formUpRangeValue == 0) {
          this.$message.error("请设置出航段的距离范围");
          return;
        }
        if (this.editWeaponsForm.cruiseFirstRangeValue == 0) {
          this.$message.error("请设置出航前段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.cruiseMiddleRangeValue == 0) {
          this.$message.error("请设置巡航中段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.cruiseLastRangeValue == 0) {
          this.$message.error("请设置巡航后段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.attackRangeValue == 0) {
          this.$message.error("请设置攻击段的距离范围值");
          return;
        }
      }
      if (this.editWeaponsForm.formUpRangepercent != 0) {
        if (this.editWeaponsForm.cruiseeFirstRangePercent <= this.editWeaponsForm.formUpRangepercent) {
          this.$message.error("巡航前段距离占武器发射点到目标距离的百分比需大于出航距离占武器发射点到目标距离百分比");
          return;
        }
        if (this.editWeaponsForm.cruiseMiddleRangePercent <= this.editWeaponsForm.cruiseeFirstRangePercent) {
          this.$message.error("巡航中段距离占武器发射点到目标距离的百分比需大于巡航前段距离占武器发射点到目标距离的百分比");
          return;
        }
        if (this.editWeaponsForm.cruiseLastRangePercent <= this.editWeaponsForm.cruiseMiddleRangePercent) {
          this.$message.error("巡航后段距离占武器发射点到目标距离的百分比需大于巡航中段距离占武器发射点到目标距离的百分比");
          return;
        }
        if (this.editWeaponsForm.attackRangePercent <= this.editWeaponsForm.cruiseLastRangePercent) {
          this.$message.error("攻击段距离占武器发射点到目标距离的百分比需大于巡航后段距离占武器发射点到目标距离的百分比");
          return;
        }
        unitType = "距离（单位/%）";
        this.profileX.push(this.editWeaponsForm.formUpRangepercent + "%", this.editWeaponsForm.cruiseeFirstRangePercent + "%", this.editWeaponsForm.cruiseMiddleRangePercent + "%", this.editWeaponsForm.cruiseLastRangePercent + "%", this.editWeaponsForm.attackRangePercent + "%");
      } else {
        if (this.editWeaponsForm.cruiseFirstRangeValue <= this.editWeaponsForm.formUpRangeValue) {
          this.$message.error("出航前段的距离范围值需大于出航段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.cruiseMiddleRangeValue <= this.editWeaponsForm.cruiseFirstRangeValue) {
          this.$message.error("巡航中段的距离范围值需大于出航前段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.cruiseLastRangeValue <= this.editWeaponsForm.cruiseMiddleRangeValue) {
          this.$message.error("巡航后段的距离范围值需大于巡航中段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.attackRangeValue <= this.editWeaponsForm.cruiseLastRangeValue) {
          this.$message.error("攻击段的距离范围值需大于巡航后段的距离范围值");
          return;
        }
        unitType = "距离（单位/km）";
        this.profileX.push(this.editWeaponsForm.formUpRangeValue + "km", this.editWeaponsForm.cruiseFirstRangeValue + "km", this.editWeaponsForm.cruiseMiddleRangeValue + "km", this.editWeaponsForm.cruiseLastRangeValue + "km", this.editWeaponsForm.attackRangeValue + "km");
      }
      this.profileY.push(this.editWeaponsForm.formUpAltitude, this.editWeaponsForm.cruiseeFirstAltitude, this.editWeaponsForm.cruiseMiddleAltitude, this.editWeaponsForm.cruiseLastAltitude, this.editWeaponsForm.attackDefaultAltitude);
      this.profileShow = true;
      this.profileDescribe = this.editWeaponsForm.description; //剖面预览描述
      this.$nextTick(() => {
        echarts.init(document.getElementById("echartShow")).dispose();
        let myChartDrawer = echart.init(document.getElementById("echartShow"));
        let option = {
          title: {
            text: "剖面预览"
          },
          tooltip: {
            trigger: "axis"
          },
          // legend:{
          //   data:['距离','高度',]
          // },
          grid: {
            left: "7%",
            right: "4%",
            bottom: "10%",
            containLabel: true
          },
          // toolbox:{
          //     feature:{
          //         saveAsImage:{}
          //     }
          // },
          xAxis: {
            type: "category",
            // boundaryGap:false,
            data: this.profileX,
            name: unitType,
            // axisLabel:{
            //     formatter:'{value}km'
            // },
            nameLocation: "middle",
            nameTextStyle: {
              padding: 20,
              fontSize: 16
            }
          },
          yAxis: {
            type: "value",
            name: "高度（单位:m）",
            nameLocation: "middle",
            nameTextStyle: {
              padding: 40,
              fontSize: 16
            },

            axisLine: {
              show: false
            },
            axisTick: {
              show: false
            }

          },
          series: [
            {
              type: "line",
              smooth: true,
              stack: "Total",
              data: this.profileY,
              itemStyle: {
                normal: {
                  color: "#1890ff",
                  label: {
                    show: true,
                    color: "#1890ff"
                  },
                  lineStyle: {
                    color: "#1890ff"
                  }
                }
              }
            }
          ]
        };
        myChartDrawer.setOption(option);
      });

    },
    //保存剖面
    savaWeaponsData() {
      if (this.editWeaponsForm.description == "") {
        this.$message.error("请输入描述信息");
        return;
      }
      if (this.editWeaponsForm.formUpRangepercent == 0 && this.editWeaponsForm.cruiseeFirstRangePercent == 0 && this.editWeaponsForm.cruiseMiddleRangePercent == 0 && this.editWeaponsForm.cruiseLastRangePercent == 0 && this.editWeaponsForm.attackRangePercent == 0 && this.editWeaponsForm.formUpRangeValue == 0 && this.editWeaponsForm.cruiseFirstRangeValue == 0 && this.editWeaponsForm.cruiseMiddleRangeValue == 0 && this.editWeaponsForm.cruiseLastRangeValue == 0 && this.editWeaponsForm.attackRangeValue == 0) {
        this.$message.error("请先设置距离百分比或距离范围（优先设置距离百分比）");
        return;
      }
      //百分比
      if (this.editWeaponsForm.formUpRangepercent != 0 || this.editWeaponsForm.cruiseeFirstRangePercent != 0 || this.editWeaponsForm.cruiseMiddleRangePercent != 0 || this.editWeaponsForm.cruiseLastRangePercent != 0 || this.editWeaponsForm.attackRangePercent != 0) {
        if (this.editWeaponsForm.formUpRangepercent == 0) {
          this.$message.error("请设置出航距离占武器发射点到目标距离百分比");
          return;
        }
        if (this.editWeaponsForm.cruiseeFirstRangePercent == 0) {
          this.$message.error("请设置巡航前段距离占武器发射点到目标距离的百分比");
          return;
        }

        if (this.editWeaponsForm.cruiseMiddleRangePercent == 0) {
          this.$message.error("请设置巡航中段距离占武器发射点到目标距离的百分比");
          return;
        }
        if (this.editWeaponsForm.cruiseLastRangePercent == 0) {
          this.$message.error("请设置巡航后段距离占武器发射点到目标距离的百分比");
          return;
        }
        if (this.editWeaponsForm.attackRangePercent == 0) {
          this.$message.error("请设置攻击段距离占武器发射点到目标距离的百分比");
          return;
        }
      }
      if (this.editWeaponsForm.formUpRangeValue != 0 || this.editWeaponsForm.cruiseFirstRangeValue != 0 || this.editWeaponsForm.cruiseMiddleRangeValue != 0 || this.editWeaponsForm.cruiseLastRangeValue != 0 || this.editWeaponsForm.attackRangeValue != 0) {
        if (this.editWeaponsForm.formUpRangeValue == 0) {
          this.$message.error("请设置出航段的距离范围");
          return;
        }
        if (this.editWeaponsForm.cruiseFirstRangeValue == 0) {
          this.$message.error("请设置出航前段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.cruiseMiddleRangeValue == 0) {
          this.$message.error("请设置巡航中段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.cruiseLastRangeValue == 0) {
          this.$message.error("请设置巡航后段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.attackRangeValue == 0) {
          this.$message.error("请设置攻击段的距离范围值");
          return;
        }
      }

      if (this.editWeaponsForm.formUpRangepercent != 0) {
        if (this.editWeaponsForm.cruiseeFirstRangePercent <= this.editWeaponsForm.formUpRangepercent) {
          this.$message.error("巡航前段距离占武器发射点到目标距离的百分比需大于出航距离占武器发射点到目标距离百分比");
          return;
        }
        if (this.editWeaponsForm.cruiseMiddleRangePercent <= this.editWeaponsForm.cruiseeFirstRangePercent) {
          this.$message.error("巡航中段距离占武器发射点到目标距离的百分比需大于巡航前段距离占武器发射点到目标距离的百分比");
          return;
        }
        if (this.editWeaponsForm.cruiseLastRangePercent <= this.editWeaponsForm.cruiseMiddleRangePercent) {
          this.$message.error("巡航后段距离占武器发射点到目标距离的百分比需大于巡航中段距离占武器发射点到目标距离的百分比");
          return;
        }
        if (this.editWeaponsForm.attackRangePercent <= this.editWeaponsForm.cruiseLastRangePercent) {
          this.$message.error("攻击段距离占武器发射点到目标距离的百分比需大于巡航后段距离占武器发射点到目标距离的百分比");
          return;
        }
        this.profileX.push(this.editWeaponsForm.formUpRangepercent + "%", this.editWeaponsForm.cruiseeFirstRangePercent + "%", this.editWeaponsForm.cruiseMiddleRangePercent + "%", this.editWeaponsForm.cruiseLastRangePercent + "%", this.editWeaponsForm.attackRangePercent + "%");
      } else {
        if (this.editWeaponsForm.cruiseFirstRangeValue <= this.editWeaponsForm.formUpRangeValue) {
          this.$message.error("出航前段的距离范围值需大于出航段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.cruiseMiddleRangeValue <= this.editWeaponsForm.cruiseFirstRangeValue) {
          this.$message.error("巡航中段的距离范围值需大于出航前段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.cruiseLastRangeValue <= this.editWeaponsForm.cruiseMiddleRangeValue) {
          this.$message.error("巡航后段的距离范围值需大于巡航中段的距离范围值");
          return;
        }
        if (this.editWeaponsForm.attackRangeValue <= this.editWeaponsForm.cruiseLastRangeValue) {
          this.$message.error("攻击段的距离范围值需大于巡航后段的距离范围值");
          return;
        }
        this.profileX.push(this.editWeaponsForm.formUpRangeValue + "km", this.editWeaponsForm.cruiseFirstRangeValue + "km", this.editWeaponsForm.cruiseMiddleRangeValue + "km", this.editWeaponsForm.cruiseLastRangeValue + "km", this.editWeaponsForm.attackRangeValue + "km");
      }
      for (let i in this.editWeaponsForm) {
        if (this.editWeaponsForm[i] == false) {
          this.editWeaponsForm[i] = 0;
        } else if (this.editWeaponsForm[i] == true) {
          this.editWeaponsForm[i] = 1;
        }
      }
      if (this.addOredit == "add") {
        let params = this.editWeaponsForm;
        addWeaponProfiles(params).then(res => {
          if (res.code == 200) {
            this.$message.success("添加成功");
            this.weaponsFormDialog = false;
            // this.weaponcurrentPage = 1;
            // 刷新数据
            this.getweaponProfile();
          } else {
            this.$message.warning(res.message);
          }
        })
          .catch(error => {
            this.$message.error(error.toString);
          });

      } else if (this.addOredit == "edit") {
        let params = this.editWeaponsForm;
        editWeaponProfiles(params).then(res => {
          if (res.code == 200) {
            this.$message.success("编辑成功");
            this.weaponsFormDialog = false;
            // this.weaponcurrentPage = 1;
            // 刷新数据
            this.getweaponProfile();
          } else {
            this.$message.warning(res.message);
          }
        })
          .catch(error => {
            this.$message.error(error.toString);
          });
      } else if (this.addOredit == "copy") {
        let params = this.editWeaponsForm;
        addWeaponProfiles(params).then(res => {
          if (res.code == 200) {
            this.$message.success("复制成功");
            this.weaponsFormDialog = false;
            // this.weaponcurrentPage = 1;
            // 刷新数据
            this.getweaponProfile();
          } else {
            this.$message.warning(res.message);
          }
        })
          .catch(error => {
            this.$message.error(error.toString);
          });

      }

    },
    //关闭
    closeProfileBtn() {
      this.profileShow = false;
    },
    //关闭
    cancelWeaponsData() {
      this.weaponsFormDialog = false;
      // 刷新数据
      this.getweaponProfile(); //主要是针对修改数据取消的状态
    },
    //分页序号
    typeIndex(index) {
      return (this.weaponcurrentPage - 1) * this.weaponpageSize + index + 1;
    },
    //双击详情
    getWeaponInfoByRow(row) {
      if (row.attackAltitudeTerrainFollowing == "0") {
        row.attackAltitudeTerrainFollowing = false;
      } else {
        row.attackAltitudeTerrainFollowing = true;
      }
      if (row.cruiseLastAltitudeTerrainFollowing == "0") {
        row.cruiseLastAltitudeTerrainFollowing = false;
      } else {
        row.cruiseLastAltitudeTerrainFollowing = true;
      }
      if (row.cruiseMiddleAltitudeTerrainFollowing == "0") {
        row.cruiseMiddleAltitudeTerrainFollowing = false;
      } else {
        row.cruiseMiddleAltitudeTerrainFollowing = true;
      }
      if (row.cruiseeFirstAltitudeTerrainFollowing == "0") {
        row.cruiseeFirstAltitudeTerrainFollowing = false;
      } else {
        row.cruiseeFirstAltitudeTerrainFollowing = true;
      }
      if (row.formUpAltitudeTerrainFollowing == "0") {
        row.formUpAltitudeTerrainFollowing = false;
      } else {
        row.formUpAltitudeTerrainFollowing = true;
      }
      this.checkType = "";
      if (row.formUpRangeValue != 0) {
        this.checkType = "2";
      }
      if (row.formUpRangepercent != 0) {
        this.checkType = "1";
      }
      this.detailWeaponsFormDialog = true;
      this.detailWeaponsForm = row;
    },
    //更改设置信息
    setUp() {
      if (this.checkType == "1") {
        this.editWeaponsForm.formUpRangeValue = "0";
        this.editWeaponsForm.cruiseFirstRangeValue = "0";
        this.editWeaponsForm.cruiseMiddleRangeValue = "0";
        this.editWeaponsForm.cruiseLastRangeValue = "0";
        this.editWeaponsForm.attackRangeValue = "0";
      }
      if (this.checkType == "2") {
        this.editWeaponsForm.formUpRangepercent = "0";
        this.editWeaponsForm.cruiseeFirstRangePercent = "0";
        this.editWeaponsForm.cruiseMiddleRangePercent = "0";
        this.editWeaponsForm.cruiseLastRangePercent = "0";
        this.editWeaponsForm.attackRangePercent = "0";
      }
    },

    //航天五院=============================================================
    //获取选择的数据
    handleSelectionChangeSatellite(val) {
      this.multipleSatelliteList = val;
    },
    //批量删除卫星及卫星轨道数据
    batchDelete() {
      this.$confirm("此操作将永久删除该信息, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        let length = this.multipleSatelliteList.length;
        this.multipleSatelliteList.forEach((row, index) => {
          this.deleteSatellite(row);
          //判断在删除最后一条数据时，提示是否成功和更新数据
          if (length - index == "1") {
            this.$message.success("删除成功");
          }
        });

      }).catch(() => {
        this.$message({
          type: "info",
          message: "已取消删除 "
        });
      });
    },
    deleteSatellite(row) {
      let _this = this;
      let newParams = new URLSearchParams();
      let url;
      if (this.menuType == "base") {
        newParams.append("guid", row.guid);
        newParams.append("tableName", this.EntityTypeCode);

        if (row.componentnumber) {
          // 卫星轨道的情况
          newParams.append("componentNumber", row.componentnumber);
        } else {
          newParams.append("componentNumber", "-1");
        }
        url = "/dashboard/basic-data/entity-info";
      }
      //这里调用获取删除信息的接口
      entityInfoDel(newParams).then(res => {
        if (res.code == "200") {
          // // 如果是删除最后一条，则跳转到上一页
          const totalPage = Math.ceil((this.totalNum - 1) / this.pageSize);
          this.currentPage = this.currentPage > totalPage ? totalPage : this.currentPage;
          this.currentPage = this.currentPage < 1 ? 1 : this.currentPage;
          // 删除以后刷新表格
          this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
          // 如果是操作的卫星，则刷新卫星轨道左侧树
          if (this.EntityTypeCode.toLowerCase() === "datasatellite") {
            let orbitNode = this.$refs.tree.getNode(-3);
            if (orbitNode.loaded) {
              if (orbitNode.expanded) {
                this.partialRefresh(orbitNode);
              } else {
                orbitNode.loaded = false;
                orbitNode.expanded = false;
              }
            }
          }
        }
      })
        .catch(error => {
          _this.$message.error(error.toString());
        });
    },
    //组合导入卫星及卫星轨道数据
    satelliteImport() {
      this.combinationImportDialog = true;
      // this.importTxt=false;
      // this.importExcel=false;
      this.combinationImportForm.excelFile = [];
      this.combinationImportForm.txtFile = [];
      this.combinationImportForm.cover = "";

    },
    uploadFnSatelliteExcel(param) {
      this.combinationImportForm.excelFile.push(param.raw);
    },
    removeExcel(file) {
      let index = this.combinationImportForm.excelFile.findIndex(item => item.uid == file.uid);
      this.combinationImportForm.excelFile.splice(index, 1);
      // console.log(this.combinationImportForm.excelFile,'删除后的文件列表')

    },
    uploadFnSatelliteTxt(param) {
      this.combinationImportForm.txtFile.push(param.raw);
    },
    removeTxt(file) {
      let index = this.combinationImportForm.txtFile.findIndex(item => item.uid == file.uid);
      this.combinationImportForm.txtFile.splice(index, 1);
    },
    //提交混合导入
    submitImportSatellite() {
      if (this.combinationImportForm.excelFile.length <= 0 && this.combinationImportForm.txtFile.length <= 0) {
        this.$message.warning("导入卫星数据(卫星数据) 与导入轨道数据(两行根数)至少导入一项！");
        return;
      }
      this.selectWayDialog = true;

    },
    selectOld() {
      this.selectWayDialog = false;
      this.combinationImportForm.cover = 1;
      // 调接口
      this.submitImportSatelliteFile();
    },
    selectNew() {
      this.selectWayDialog = false;
      this.combinationImportForm.cover = 0;
      // 调接口
      this.submitImportSatelliteFile();
    },
    resultBtnZh() {
      this.resultImportDialogzh = false;
      this.txtImportDataTip = false;
      this.excelImportDataTip = false;
      this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize, "");
      // 基础数据
      //更新除了卫星轨道以为的左侧树数据
      // console.log(this.baseNodeData)
      if (this.EntityTypeCode == "dataSatellite") {
        // this.partialRefresh(this.baseNodeData.parent);
        this.partialRefresh(this.satelliteImportData);

      }
      // //主要更新卫星轨道左侧树数据
      if (this.EntityTypeCode == "dataSatelliteorbits") {
        let orbitNode = this.$refs.tree.getNode(-3);
        this.partialRefresh(orbitNode);
      }

    },
    //组合导入接口
    submitImportSatelliteFile() {
      let params = new FormData();
      for (let eachFile of this.combinationImportForm.txtFile) {
        params.append("txtFile", eachFile);
      }
      for (let eachFile1 of this.combinationImportForm.excelFile) {
        params.append("excelFile", eachFile1);
      }
      params.append("guid", this.combinationImportForm.guid);
      params.append("cover", this.combinationImportForm.cover);
      let loading = this.$loading({
        lock: true,
        text: "数据导入中...",
        spinner: "el-icon-loading",
        background: "rgba(0,0,0,0.7)"
      });
      importSatelliteFile(params).then((res) => {
        if (res.code == "200") {
          loading.close();
          this.$nextTick(() => {
            this.combinationImportDialog = false;
          });
          this.resultImportDialogzh = true;
          let data = res.obj;
          if (data.tableTotal != 0) {
            this.resultImportTotalzu = data.tableTotal;
            this.satelliteCount = data.satelliteCount;
            this.satelliteorbitsCount = data.satelliteorbitsCount;
            this.satelliteorbitsDiscardCount = data.satelliteorbitsDiscardCount;
            this.satelliteDiscardCount = data.satelliteDiscardCount;
            this.excelImportDataTip = true;
          }
          if (data.txtTotal != 0 || data.txtDiscard != 0) {
            this.txtImportDataTip = true;
            this.orbitalImportTotal = data.txtTotal;
            if (data.txtDiscard.toString().indexOf("-") != "-1") {
              this.orbitalImportTotalInvalid = data.txtDiscard.toString().slice(1);
            } else {
              this.orbitalImportTotalInvalid = data.txtDiscard;
            }
          }
        } else {
          loading.close();
          this.$message({
            dangerouslyUseHTMLString: true,
            message: res.message,
            type: "error"
          });
        }
      }).catch((err) => {
        loading.close();
        this.$message.error(err.toString());
      });
    },
    //单节点导入
    importSingle(row) {
      // this.importTxt=false;
      this.combinationImportForm.txtFile = [];
      this.combinationImportForm.id = "";
      this.combinationImportForm.guid = "";
      // 赋值
      this.combinationImportForm.id = row.id;
      this.combinationImportForm.guid = row.guid;
      this.combinationImportSingleDialog = true;
    },
    submitImportSingleSatellite() {
      if (this.combinationImportForm.txtFile.length <= 0) {
        this.$message.warning("请先导入轨道数据(两行根数)！");
        return;
      }
      let params = new FormData();
      for (let eachFile of this.combinationImportForm.txtFile) {
        params.append("txtFile", eachFile);
      }
      params.append("guid", this.combinationImportForm.guid);
      params.append("id", this.combinationImportForm.id);
      let loading = this.$loading({
        lock: true,
        text: "轨道数据导入中...",
        spinner: "el-icon-loading",
        background: "rgba(0,0,0,0.7)"
      });
      importSatelliteFileSingle(params).then((res) => {
        if (res.code == "200") {
          loading.close();
          this.resultImportTotal = res.obj.total;
          this.$nextTick(() => {
            this.combinationImportSingleDialog = false;
          });
          this.resultImportDialog = true;
        } else {
          loading.close();
          this.$message.error(res.message);
        }
      }).catch((err) => {
        loading.close();
        this.$message.error(err.toString());
      });
    },
    resultBtnSingle() {
      this.resultImportDialog = false;
    }
  }
};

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

.publicLeft {
  //padding: 20px;
  box-sizing: border-box;
  //border: 1px solid #eee;
  height: 100%;
  overflow-x: auto;
}

.publicLeft1 {
  padding: 20px;
  box-sizing: border-box;
  border: 1px solid #eee;
  height: 100%;
  overflow-x: auto;
}

.menu-item {
  margin-bottom: 10px;
}

#echartShow {
  width: 90%;
  height: 400px;
  margin-left: 5%;
  margin-bottom: 30px;

}

/*主要用于去除添加武器剖面弹窗中多出来的一条线*/
.pm .el-table::before {
  left: 0;
  bottom: 0;
  width: 100%;
  height: 0 !important;
}

.tr1 {
  /*width:700px;*/
  line-height: 45px;
}

.tr2 {
  /*width:700px;*/
  /*line-height:45px;*/
}

.tr1 .td1 {
  width: 100px;
  text-align: center;
  border-bottom: 1px solid #eee;
  border-left: 1px solid #eee;
  border-top: 1px solid #eee;
}

.tr1 .td2 {
  width: 500px;
  text-align: center;
  border-bottom: 1px solid #eee;
  border-left: 1px solid #eee;
  border-top: 1px solid #eee;
}

.tr1 .td3 {
  width: 600px;
  border-bottom: 1px solid #eee;
  border-right: 1px solid #eee;
  border-top: 1px solid #eee;
}

.tr2 .td1 {
  width: 100px;
  text-align: center;
  border-right: 1px solid #eee;
  border-bottom: 1px solid #eee;
  border-left: 1px solid #eee;
}

.td2 {
  width: 500px;
  text-align: center;
  border-right: 1px solid #eee;
  border-bottom: 1px solid #eee;

}

.td3 {
  width: 600px;
  border-right: 1px solid #eee;
  border-bottom: 1px solid #eee;
  padding: 10px;
  box-sizing: border-box;
}

.td4 {
  width: 500px;
  border-right: 1px solid #eee;
  border-bottom: 1px solid #eee;
  padding: 10px;
  box-sizing: border-box;
}

.tr2:nth-child(odd) .td1 {
  background: #FAFAFA;
}

.tr2:nth-child(odd) .td2 {
  background: #FAFAFA;
}

.tr2:nth-child(odd) .td3 {
  background: #FAFAFA;
}

.tr2:hover {
  background: #f5f7fa;
}

</style>
