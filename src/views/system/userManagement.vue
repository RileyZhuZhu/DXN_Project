<template>
  <div class="app-container">
    <el-tabs
      @tab-click="changeAccount"
      type="border-card"
      v-model="activeName"
    >
      <el-tab-pane
        label="账号管理"
        name="first"
      >
        <div id="search">
          <el-form
            :model="searchForm"
            :inline="true"
          >
            <el-form-item label="姓名：">
              <el-input
                v-model="searchForm.UserName"
                placeholder="请输入姓名"
              ></el-input>
            </el-form-item>
            <el-form-item label="账号：">
              <el-input
                v-model="searchForm.Account"
                placeholder="请输入账号"
              ></el-input>
            </el-form-item>
            <el-form-item label="角色：">
              <el-input
                v-model="searchForm.role_name"
                placeholder="请输入角色"
              ></el-input>
            </el-form-item>
            <el-form-item>
              <el-button
                type="primary"
                v-show="(roleAuth == '管理员'&& systemMenuCode =='' ) || (systemMenuCode =='system' && systemAuthorType=='2')"
                @click="search"
              >
                查询
              </el-button>
            </el-form-item>
            <el-form-item>
              <el-button
                @click="resetSearchForm"
                v-show="(roleAuth == '管理员'&& systemMenuCode =='' ) || (systemMenuCode =='system' && systemAuthorType=='2')"
              >
                重置
              </el-button>
            </el-form-item>
            <el-form-item style="float: right;margin-right: 0;">
              <!--              <el-dropdown
                              style="margin-right: 10px;"
                              trigger="click"
                            >
                              <el-button type="primary">
                                批处理<i class="el-icon-arrow-down el-icon&#45;&#45;right"></i>
                              </el-button>
                              <el-dropdown-menu slot="dropdown">
                                <el-dropdown-item>
                                  &lt;!&ndash;                    <svg-icon style="margin-right: 6px;" icon-class="downloadTemplate"/>&ndash;&gt;
                                  下载模版
                                </el-dropdown-item>
                                <el-dropdown-item>
                                  &lt;!&ndash;                    <svg-icon style="margin-right: 6px;" icon-class="upload"/>&ndash;&gt;
                                  导入数据
                                </el-dropdown-item>
                                <el-dropdown-item>
                                  &lt;!&ndash;                    <svg-icon style="margin-right: 6px;" icon-class="download"/>&ndash;&gt;
                                  导出数据
                                </el-dropdown-item>
                              </el-dropdown-menu>
                            </el-dropdown>-->
              <el-button
                @click="accoutDialogShow= true"
                type="primary"
                v-show="(roleAuth == '管理员'&& systemMenuCode =='' ) || (systemMenuCode =='system' && systemAuthorType=='2')"
              >
                新增用户
              </el-button>
            </el-form-item>
          </el-form>
        </div>
        <div class="accountManage">
          <el-table
            :data="accountManageTableData"
            border
            stripe
            :height="tableHeight"
            size="mini"
            class="public-table"
          >
            <el-table-column
              type="index"
              :index="indexMethod"
              label="序号"
              width="100"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="UserName"
              label="姓名"
              width="280"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="Account"
              label="账号"
              width="280"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="role_name"
              label="角色分组"
              width="280"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="remark"
              label="备注"
              align="center"
            ></el-table-column>
            <el-table-column
              label="操作"
              width="320"
              align="center"
            >
              <template slot-scope="scope">
                <span v-if="scope.row.roleType==2 && scope.row.Account != userId">
                  <el-button
                    class="resetCSS"
                    type="primary"
                    icon="el-icon-edit"
                    size="small"
                    @click="editAccout(scope.row)"
                    v-show="(roleAuth == '管理员'&& systemMenuCode =='' ) || (systemMenuCode =='system' && systemAuthorType=='2')"
                  >编辑</el-button>
                  <el-button
                    icon="el-icon-delete"
                    class="resetCSS"
                    type="danger"
                    @click="delAccout(scope.row)"
                    size="small"
                    v-show="(roleAuth == '管理员'&& systemMenuCode =='' ) || (systemMenuCode =='system' && systemAuthorType=='2')"
                  >删除</el-button>
                  <el-button
                    icon="el-icon-unlock"
                    class="resetCSS"
                    type="success"
                    size="small"
                    @click="restPassWord(scope.row)"
                    v-show="(roleAuth == '管理员'&& systemMenuCode =='' ) || (systemMenuCode =='system' && systemAuthorType=='2')"
                  >重置密码</el-button>
                </span>

                <span v-if="scope.row.roleType==1 || scope.row.Account== userId">
                  <el-button
                    class="resetCSS"
                    type="primary"
                    size="small"
                    icon="el-icon-edit"
                    disabled
                    @click="editAccout(scope.row)"
                  >编辑</el-button>
                  <el-button
                    icon="el-icon-delete"
                    class="resetCSS"
                    type="danger"
                    size="small"
                    disabled
                  >删除</el-button><el-button
                  icon="el-icon-unlock"
                  class="resetCSS"
                  size="small"
                  type="success"
                  disabled
                >重置密码</el-button>
                </span>
              </template>

            </el-table-column>
          </el-table>
        </div>
        <div
          id="pagination"
          style="margin-top: 20px;float:right"
        >
          <el-pagination
            background
            @size-change="handleAccountSizeChange"
            @current-change="handleAccountCurrentChange"
            :popper-append-to-body="false"
            :current-page="startPage"
            :page-sizes="[15,30,50,100]"
            :page-size="pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="accountNum"
          >
          </el-pagination>
        </div>
      </el-tab-pane>
      <el-tab-pane
        label="角色管理"
        name="second"
      >
        <div id="search">
          <el-form>
            <el-form-item style="float:right;">
              <el-button
                icon="el-icon-plus"
                @click="roleDialogShow= true"
                type="primary"
                v-show="(roleAuth == '管理员'&& systemMenuCode =='' ) || (systemMenuCode =='system' && systemAuthorType=='2')"
              >
                创建角色
              </el-button>
            </el-form-item>
          </el-form>
        </div>
        <div class="roleManage">
          <el-table
            :data="roleManageTableData"
            border
            stripe
            :height="tableHeight"
            size="mini"
            class="public-table"
          >
            <el-table-column
              type="index"
              :index="indexMethodR"
              label="序号"
              width="100"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="roleName"
              label="角色名"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="userCount"
              label="人数"
              width="280"
              align="center"
            ></el-table-column>
            <el-table-column
              label="操作"
              width="280"
              align="center"
            >
              <template slot-scope="scope">
                <span v-if="scope.row.roleName=='管理员'">
                  <el-button
                    icon="el-icon-edit"
                    type="primary"
                    size="small"
                    class="resetCSS"
                    disabled
                    @click="editRole(scope.row)"
                  >编辑</el-button>
                  <el-button
                    icon="el-icon-delete"
                    type="danger"
                    size="small"
                    class="resetCSS"
                    disabled
                    @click="delRole(scope.row)"
                  >删除</el-button>
                </span>
                <span v-if="scope.row.roleName !='管理员'">
                  <el-button
                    icon="el-icon-edit"
                    type="primary"
                    class="resetCSS"
                    size="small"
                    @click="editRole(scope.row)"
                    v-show="(roleAuth == '管理员'&& systemMenuCode =='' ) || (systemMenuCode =='system' && systemAuthorType=='2')"
                  >编辑</el-button>
                  <el-button
                    icon="el-icon-delete"
                    type="danger"
                    size="small"
                    class="resetCSS"
                    @click="delRole(scope.row)"
                    v-show="(roleAuth == '管理员'&& systemMenuCode =='' ) || (systemMenuCode =='system' && systemAuthorType=='2')"
                  >删除</el-button>
                </span>
              </template>
            </el-table-column>
          </el-table>
        </div>
        <div
          id="pagination"
          style="margin-top: 20px;float:right"
        >
          <el-pagination
            background
            @size-change="handleRoleSizeChange"
            @current-change="handleRoleCurrentChange"
            :popper-append-to-body="false"
            :current-page="startPageR"
            :page-sizes="[15,30,50,100]"
            :page-size="pageSizeR"
            layout="total, sizes, prev, pager, next, jumper"
            :total="accountNumR"
          >
          </el-pagination>
        </div>
      </el-tab-pane>
    </el-tabs>

    <!--    对话框-->
    <!-- 添加账号对话框 -->
    <el-dialog
      title="添加账号"
      :visible.sync="accoutDialogShow"
      width="30%"
      center
      style="padding: 8px"
    >
      <el-form
        :model="accountForm"
        label-width="140px"
        :rules="accountRules"
        ref="accountForm"
      >
        <el-form-item
          label="姓名："
          prop="UserName"
        >
          <el-input
            v-model="accountForm.userName"
            maxlength="20"
            style="width: 80%;"
          ></el-input>
          <div style="font-size:12px;color:#ccc">（1-20位字母或中文）</div>
        </el-form-item>
        <el-form-item
          label="账号："
          prop="account"
          style="margin-top: -27px"
        >
          <el-input
            v-model="accountForm.account"
            maxlength="20"
            style="width: 80%;"
          ></el-input>
          <div style="fontsize:12px;color:#ccc">（6-20位字母、数字和下划线组合）</div>
        </el-form-item>
        <el-form-item
          label="角色："
          prop="type"
          style="margin-top: -27px"
        >
          <el-select
            v-model="accountForm.type"
            placeholder="请选择角色"
            style="width: 80%;"
            @change="handleChangeRole"
          >
            <el-option
              v-for="item in roleManageTableData"
              :key="item.id"
              :label="item.role_name"
              :value="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item
          label="密码："
          prop="pwd"
          style="margin-top: -7px"
        >
          <el-input
            type="password"
            show-password
            v-model="accountForm.pwd"
            maxlength="20"
            style="width: 80%;"
          ></el-input>
          <div style="fontsize:12px;color:#ccc">（6-20位字母、数字和下划线组合）</div>
        </el-form-item>
        <el-form-item
          label="确认密码："
          prop="checkPassword"
          style="margin-top: -27px"
        >
          <el-input
            type="password"
            show-password
            v-model="accountForm.checkPassword"
            style="width: 80%;"
          ></el-input>
        </el-form-item>
        <el-form-item
          label="对定向能熟悉程度："
          prop="domainProficiency"
          style="margin-top: -7px"
          v-if="domainProficiencyShow"
        >
          <el-select
            v-model="accountForm.domainProficiency"
            placeholder="请选择熟悉程度"
            style="width: 80%;"
          >
            <el-option
              v-for="item in weaponFamiliarityOptions"
              :key="item.id"
              :label="item.value"
              :value="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item
          label="备注："
          prop="remark"
          style="margin-top: -7px"
        >
          <el-input
            v-model="accountForm.remark"
            style="width: 80%;"
          ></el-input>
        </el-form-item>
        <!--        <el-form-item
                  label="导入导出设置："
                  style="margin-top: -7px"
                >
                  <el-checkbox v-model="accountForm.importData">数据导入</el-checkbox>
                  <el-checkbox v-model="accountForm.exportData">数据导出</el-checkbox>
                </el-form-item>-->
        <el-form-item
          label="状态："
          prop="flag"
          style="margin-top: -17px;margin-bottom:0px;"
        >
          <el-radio
            v-model="accountForm.flag"
            label="1"
            style="width:80px;"
          >启用
          </el-radio>
          <el-radio
            v-model="accountForm.flag"
            label="2"
            style="width:80px;"
          >禁用
          </el-radio>
        </el-form-item>
        <!--        <el-form-item label="状态：" prop="flag" style="margin-top: -27px">-->
        <!--          <el-radio v-model="accountForm.flag" label="1">启用</el-radio>-->
        <!--          <el-radio v-model="accountForm.flag" label="2">禁用</el-radio>-->
        <!--        </el-form-item>-->
      </el-form>
      <span
        slot="footer"
        class="dialog-footer"
        style="margin-top: -47px; "
      >
                <el-button @click="accoutDialogShow = false">取  消</el-button>
                <el-button
                  type="primary"
                  @click="addAccount"
                >确  定</el-button>
            </span>
    </el-dialog>
    <!-- 编辑账号对话框 -->
    <el-dialog
      title="编辑账号"
      :visible.sync="editAccoutDialogShow"
      width="30%"
      center
      style="padding: 8px"
    >
      <el-form
        :model="editAccoutInfo"
        label-width="140px"
        :rules="accountRules"
        ref="editAccountInfoRef"
      >
        <el-form-item
          label="姓名："
          prop="userName"
        >
          <el-input
            v-model="editAccoutInfo.userName"
            maxlength="20"
            style="width: 80%;"
          ></el-input>
          <div style="font-size:12px;color:#ccc">（1-20位字母或中文）</div>
        </el-form-item>
        <el-form-item
          label="账号："
          prop="Account"
          style="margin-top: -27px"
        >
          <el-input
            v-model="editAccoutInfo.account"
            disabled
            style="width: 80%;"
          ></el-input>
          <div style="font-size:12px;color:#ccc">（6-20位字母、数字和下划线组合）</div>
        </el-form-item>
        <el-form-item
          label="角色："
          prop="role_id"
          style="margin-top: -27px"
        >
          <el-select
            v-model="editAccoutInfo.role_id"
            placeholder="请选择角色"
            style="width: 80%;"
            @change="handleChangeRole"
          >
            <el-option
              v-for="item in roleManageTableData"
              :key="item.id"
              :label="item.role_name"
              :value="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item
          label="对定向能熟悉程度："
          prop="domainProficiency"
          style="margin-top: -7px"
          v-if="domainProficiencyShow"
        >
          <el-select
            v-model="accountForm.domainProficiency"
            placeholder="请选择熟悉程度"
            style="width: 80%;"
          >
            <el-option
              v-for="item in weaponFamiliarityOptions"
              :key="item.id"
              :label="item.value"
              :value="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item
          label="备注："
          prop="remark"
          style="margin-top: -7px"
        >
          <el-input
            v-model="editAccoutInfo.remark"
            style="width: 80%;"
          ></el-input>
        </el-form-item>
        <!--        <el-form-item
                  label="导入导出设置："
                  style="margin-top: -7px"
                >
                  <el-checkbox v-model="editAccoutInfo.importData">数据导入</el-checkbox>
                  <el-checkbox v-model="editAccoutInfo.exportData">数据导出</el-checkbox>
                </el-form-item>-->
        <el-form-item
          label="状态："
          prop="state"
          style="margin-top: -17px;margin-bottom:0;"
        >
          <el-radio
            v-model="editAccoutInfo.flag"
            label="1"
            style="width:80px;"
          >启用
          </el-radio>
          <el-radio
            v-model="editAccoutInfo.flag"
            label="2"
            style="width:80px;"
          >禁用
          </el-radio>
        </el-form-item>
        <!--        <el-form-item label="状态：" prop="state" style="margin-top: -27px">-->
        <!--          <el-radio v-model="editAccoutInfo.flag" label="1">启用</el-radio>-->
        <!--          <el-radio v-model="editAccoutInfo.flag" label="2">禁用</el-radio>-->
        <!--        </el-form-item>-->
      </el-form>
      <span
        slot="footer"
        class="dialog-footer"
        style="margin-top: -47px; "
      >
                <el-button @click="editAccoutDialogShow = false">取  消</el-button>
                <el-button
                  type="primary"
                  @click="saveEditAccount()"
                >确  定</el-button>
            </span>
    </el-dialog>

    <!-- 添加角色对话框 -->
    <el-dialog
      title="添加角色"
      :visible.sync="roleDialogShow"
      width="30%"
      center
    >
      <el-form
        :model="roleForm"
        label-width="90px"
      >
        <el-form-item
          label="角色名称："
          prop="name"
        >
          <el-input
            v-model="roleForm.name"
            maxlength="20"
            style="width: 80%;"
          ></el-input>
          <div style="font-size:12px;color:#ccc">（1-20位字母或中文）</div>
        </el-form-item>
        <el-form-item
          label="拥有权限："
          prop="type"
          style="margin-top: -27px"
        >
          <div>
              <span style="margin-right:40px">
                <el-checkbox
                  v-model="checkAll"
                  @change="checkAllFn"
                >全选
                </el-checkbox>
                 <el-checkbox
                   v-model="chek"
                   @change="chekFn"
                 >反选
                </el-checkbox>
                <el-checkbox
                  v-model="chekNone"
                  @change="chekNoneFn"
                >全不选
                </el-checkbox>
              </span>
          </div>
          <div class="userChecked">
            <!-- 系统设置 -->
<!--            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('systembox')"
                :class="systembox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >系统设置</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="systembox==true"
              >
                <el-checkbox
                  v-model="roleForm.systemSeeCheck"
                  @change="systemChange(1)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.systemEditCheck"
                  @change="handleCheched(1)"
                >编辑
                </el-checkbox>
              </div>
            </div>-->
            <!-- 文献数据 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('literaturebox')"
                :class="literaturebox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >文献数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="literaturebox==true"
              >
                <el-checkbox
                  v-model="roleForm.literatureSeeCheck"
                  @change="systemChange(5)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.literatureEditCheck"
                  @change="handleCheched(5)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 专利数据 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('patentbox')"
                :class="patentbox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >专利数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="patentbox==true"
              >
                <el-checkbox
                  v-model="roleForm.patentSeeCheck"
                  @change="systemChange(6)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.patentEditCheck"
                  @change="handleCheched(6)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 装备数据 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('basebox')"
                :class="basebox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >装备数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="basebox==true"
              >
                <el-checkbox
                  v-model="roleForm.baseDateSeeCheck"
                  @change="systemChange(2)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.baseDateEditCheck"
                  @change="handleCheched(2)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 编制数据 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('armybox')"
                class="el-icon-caret-bottom"
                :class="armybox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >编制数据</span>
              <div
                class="systemSet"
                v-if="armybox==true"
              >
                <el-checkbox
                  v-model="roleForm.armySeeCheck"
                  @change="systemChange(3)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.armyEditCheck"
                  @change="handleCheched(3)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 部署数据 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('deploybox')"
                :class="deploybox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >部署数据</span>
              <div
                class="systemSet"
                v-if="deploybox==true"
              >
                <el-checkbox
                  v-model="roleForm.deploySeeCheck"
                  @change="systemChange(4)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.deployEditCheck"
                  @change="handleCheched(4)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 定向能项目研发数据 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('directedEnergybox')"
                :class="directedEnergybox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >定向能项目研发数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="directedEnergybox==true"
              >
                <el-checkbox
                  v-model="roleForm.directedEnergySeeCheck"
                  @change="systemChange(7)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.directedEnergyEditCheck"
                  @change="handleCheched(7)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 技术点分析展示数据 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('techPointAnalysisbox')"
                :class="techPointAnalysisbox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >技术点分析展示数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="techPointAnalysisbox==true"
              >
                <el-checkbox
                  v-model="roleForm.techPointAnalysisSeeCheck"
                  @change="systemChange(8)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.techPointAnalysisEditCheck"
                  @change="handleCheched(8)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 技术分析计算数据 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('techPointCalculatebox')"
                :class="techPointCalculatebox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >技术分析计算数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="techPointCalculatebox==true"
              >
                <el-checkbox
                  v-model="roleForm.techPointCalculateSeeCheck"
                  @change="systemChange(9)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.techPointCalculateEditCheck"
                  @change="handleCheched(9)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 技术与作战适配分析数据 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('adaptAnalysisbox')"
                :class="adaptAnalysisbox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >技术与作战适配分析数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="adaptAnalysisbox==true"
              >
                <el-checkbox
                  v-model="roleForm.adaptAnalysisSeeCheck"
                  @change="systemChange(10)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.adaptAnalysisEditCheck"
                  @change="handleCheched(10)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 技术对比评估数据 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('compareEvaluationbox')"
                :class="compareEvaluationbox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >技术对比评估数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="compareEvaluationbox==true"
              >
                <el-checkbox
                  v-model="roleForm.compareEvaluationSeeCheck"
                  @change="systemChange(11)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.compareEvaluationEditCheck"
                  @change="handleCheched(11)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 体系实验设计 -->
            <div>
              <span
                style="margin-right:40px;cursor: pointer;"
                @click="toggleBox('systemExperimentManagementbox')"
                :class="systemExperimentManagementbox ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >大样本蒙特卡洛仿真</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="systemExperimentManagementbox==true"
              >
                <el-checkbox
                  v-model="roleForm.systemExperimentManagementSeeCheck"
                  @change="systemChange(12)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleForm.systemExperimentManagementEditCheck"
                  @change="handleCheched(12)"
                >编辑
                </el-checkbox>
              </div>
            </div>
          </div>
        </el-form-item>
      </el-form>
      <!-- 底部按钮 -->
      <span
        slot="footer"
        class="dialog-footer"
      >
                <el-button @click="clearRole">取  消</el-button>
                <el-button
                  type="primary"
                  @click="addRole"
                >确  定</el-button>
            </span>
    </el-dialog>

    <!-- 编辑角色对话框 -->
    <el-dialog
      title="编辑角色"
      :visible.sync="editRoleDialogShow"
      width="30%"
      center
    >
      <el-form
        :model="roleInfo"
        label-width="90px"
      >
        <el-form-item
          label="角色名称："
          prop="role_name"
        >
          <el-input
            v-model="roleInfo.role_name"
            maxlength="20"
            style="width: 75%;"
          ></el-input>
          <div style="font-size:12px;color:#ccc">（1-20位字母或中文）</div>
        </el-form-item>
        <el-form-item
          label="拥有权限："
          prop="type"
          style="margin-top: -27px"
        >
          <div>
              <span style="margin-right:40px">
                 <el-checkbox
                   v-model="checkAllEdit"
                   @change="checkAllFnEdit"
                 >全选
                </el-checkbox>
                 <el-checkbox
                   v-model="chekEdit"
                   @change="chekFnEdit"
                 >反选
                </el-checkbox>
                <el-checkbox
                  v-model="chekNoneEdit"
                  @change="chekNoneFnEdit"
                >全不选
                </el-checkbox>
              </span>
          </div>
          <div class="userChecked">
            <!-- 系统设置 -->
<!--            <div>
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('systemboxEdit')"
                :class="systemboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >系统设置</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="systemboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.systemSeeCheck1"
                  @change="checkChange(1)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.systemEditCheck1"
                  @change="checkChange1(1)"
                >编辑
                </el-checkbox>
              </div>
            </div>-->
            <!-- 文献数据 -->
            <div>
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('literatureboxEdit')"
                :class="literatureboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >文献数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="literatureboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.literatureSeeCheck1"
                  @change="checkChange(5)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.literatureEditCheck1"
                  @change="checkChange1(5)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 专利数据 -->
            <div>
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('patentboxEdit')"
                :class="patentboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >专利数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="patentboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.patentSeeCheck1"
                  @change="checkChange(6)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.patentEditCheck1"
                  @change="checkChange1(6)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 装备数据 -->
            <div>
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('baseboxEdit')"
                :class="[baseboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right']"
              >装备数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="baseboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.baseDateSeeCheck1"
                  @change="checkChange(2)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.baseDateEditCheck1"
                  @change="checkChange1(2)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 编制数据 -->
            <div>
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('armyboxEdit')"
                :class="armyboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >编制数据</span>
              <div
                class="systemSet"
                v-if="armyboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.armySeeCheck1"
                  @change="checkChange(3)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.armyEditCheck1"
                  @change="checkChange1(3)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 部署数据 -->
            <div>
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('deployboxEdit')"
                :class="deployboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >部署数据</span>
              <div
                class="systemSet"
                v-if="deployboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.deploySeeCheck1"
                  @change="checkChange(4)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.deployEditCheck1"
                  @change="checkChange1(4)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 定向能项目研发数据 -->
            <div style="margin-top: -10px">
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('directedEnergyboxEdit')"
                :class="directedEnergyboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >定向能项目研发数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="directedEnergyboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.directedEnergySeeCheck1"
                  @change="checkChange(7)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.directedEnergyEditCheck1"
                  @change="checkChange1(7)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 技术点分析展示数据 -->
            <div style="margin-top: -10px">
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('techPointAnalysisboxEdit')"
                :class="techPointAnalysisboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >技术点分析展示数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="techPointAnalysisboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.techPointAnalysisSeeCheck1"
                  @change="checkChange(8)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.techPointAnalysisEditCheck1"
                  @change="checkChange1(8)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 技术分析计算数据 -->
            <div style="margin-top: -10px">
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('techPointCalculateboxEdit')"
                :class="techPointCalculateboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >技术分析计算数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="techPointCalculateboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.techPointCalculateSeeCheck1"
                  @change="checkChange(9)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.techPointCalculateEditCheck1"
                  @change="checkChange1(9)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 技术与作战适配分析数据 -->
            <div style="margin-top: -10px">
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('adaptAnalysisboxEdit')"
                :class="adaptAnalysisboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >技术与作战适配分析数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="adaptAnalysisboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.adaptAnalysisSeeCheck1"
                  @change="checkChange(10)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.adaptAnalysisEditCheck1"
                  @change="checkChange1(10)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 技术对比评估数据 -->
            <div style="margin-top: -10px">
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('compareEvaluationboxEdit')"
                :class="compareEvaluationboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >技术对比评估数据</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="compareEvaluationboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.compareEvaluationSeeCheck1"
                  @change="checkChange(11)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.compareEvaluationEditCheck1"
                  @change="checkChange1(11)"
                >编辑
                </el-checkbox>
              </div>
            </div>
            <!-- 大样本蒙特卡洛仿真数据 -->
            <div style="margin-top: -10px">
              <span
                style="margin-right:40px;cursor:pointer;"
                @click="toggleBox('systemExperimentManagementboxEdit')"
                :class="systemExperimentManagementboxEdit ? 'el-icon-caret-bottom' : 'el-icon-caret-right'"
              >大样本蒙特卡洛仿真</span>
              <div
                class="systemSet"
                style="width: 400px;"
                v-if="systemExperimentManagementboxEdit==true"
              >
                <el-checkbox
                  v-model="roleInfo.systemExperimentManagementSeeCheck1"
                  @change="checkChange(11)"
                >查看
                </el-checkbox>
                <el-checkbox
                  v-model="roleInfo.systemExperimentManagementEditCheck1"
                  @change="checkChange1(11)"
                >编辑
                </el-checkbox>
              </div>
            </div>

          </div>
        </el-form-item>
      </el-form>
      <span
        slot="footer"
        class="dialog-footer"
      >
                <el-button @click="editRoleDialogShow = false">取  消</el-button>
                <el-button
                  type="primary"
                  @click="saveEditRole()"
                >确  定</el-button>
            </span>
    </el-dialog>
  </div>
</template>

<script>
import { getAccount, getRole, getpermissions, countAdd, countUpdate, countDelete, restPassword, roleAdd, roleUpdate, roleDelete } from "@/api/user";

import calculateTableHeight from "@/mixins/calculateTableHeight";
import { mapActions, mapState } from "vuex";

export default {
  name: "PagePermission",
  mixins: [calculateTableHeight],
  data() {
    return {
      // 是否显示对定向能熟悉程度
      domainProficiencyShow: false,
      searchForm: {},
      activeName: "first",
      accountNum: 0,
      startPage: 1,
      pageSize: 15,
      accountManageTableData: [], //账号管理
      accountNumR: 0,
      startPageR: 1,
      pageSizeR: 15,
      roleManageTableData: [], //角色管理
      roleAuth: "", //显示账户管理的操作列表
      userId: "",
      //显示账户管理的操作权限
      systemMenuCode: "",
      systemAuthorType: "",
      baseMenuCode: "",
      baseAuthorType: "",
      armyMenuCode: "",
      armyAuthorType: "",
      deployMenuCode: "",
      deployAuthorType: "",
      // 对话框
      accoutDialogShow: false,
      editAccoutDialogShow: false,
      // 编辑账号表单
      editAccoutInfo: {
        userName: "",
        account: "",
        roleName: "",
        flag: "",
        remark: "",
        role_id: "",
        role_name: "",
        importData: false,
        exportData: false
      },
      // 选择角色下拉框
      accountList: [],

      // 角色管理对话框
      roleDialogShow: false,
      // 编辑角色对话框
      editRoleDialogShow: false,
      // 编辑账号表单
      roleInfo: {
        role_name: "",
        systemSeeCheck1: "",
        systemEditCheck1: "",
        baseDateSeeCheck1: "",
        baseDateEditCheck1: "",
        armySeeCheck1: "",
        armyEditCheck1: "",
        deploySeeCheck1: "",
        deployEditCheck1: "",
        literatureSeeCheck1: "",
        literatureEditCheck1: "",
        patentSeeCheck1: "",
        patentEditCheck1: "",
        directedEnergySeeCheck1: "",
        directedEnergyEditCheck1: "",
      },
      menu: {
        authorType: 0,
        menuCode: ""
      },

      //表单数据
      accountForm: {
        userName: "",
        account: "",
        pwd: "",
        type: "",
        createUser: "",
        remark: "",
        flag: "1",
        checkPassword: "",
        importData: false,
        exportData: false
      },
      // 表单数据基本校验
      accountRules: {
        name: [
          { required: true, message: "请输入姓名", trigger: "blur" },
          { min: 1, max: 10, message: "长度在1到10个字符", trigger: "blur" }
        ],
        number: [
          { required: true, message: "请输入账号", trigger: "blur" },
          { min: 1, max: 20, message: "（6-20位字母、数字和下划线组合）", trigger: "blur" }
        ],
        password: [
          { required: true, message: "请输入密码", trigger: "blur" },
          { min: 6, max: 20, message: "密码长度必须在6-20位之间", trigger: "blur" },
          { pattern: /^[a-zA-Z0-9_]+$/, message: "密码只能包含字母、数字和下划线", trigger: "blur" },
          { validator: (rule, value, callback) => {
              if (!/[a-zA-Z]/.test(value)) {
                callback(new Error("密码必须包含字母"));
              } else if (!/[0-9]/.test(value)) {
                callback(new Error("密码必须包含数字"));
              } else if (!/_/.test(value)) {
                callback(new Error("密码必须包含下划线"));
              } else {
                callback();
              }
            }, trigger: "blur" }
        ]
      },
      // 角色表单数据
      roleForm: {
        system: "system",
        baseDate: "base",
        army: "army",
        deploy: "deploy",
        literature: "literature",
        patent: "patent",
        directedEnergy: "directedEnergy",
        techPointAnalysis: "techPointAnalysis",
        techPointCalculate: "techPointCalculate",
        adaptAnalysis: "adaptAnalysis",
        compareEvaluation: "compareEvaluation",
        systemExperimentManagement: "systemExperimentManagement",
        name: "",
        systemSeeCheck: "",
        systemEditCheck: "",
        baseDateSeeCheck: "",
        baseDateEditCheck: "",
        armySeeCheck: "",
        armyEditCheck: "",
        deploySeeCheck: "",
        deployEditCheck: "",
        literatureSeeCheck: "",
        literatureEditCheck: "",
        patentSeeCheck: "",
        patentEditCheck: "",
        directedEnergySeeCheck: "",
        directedEnergyEditCheck: "",
        techPointAnalysisSeeCheck: "",
        techPointAnalysisEditCheck: "",
        techPointCalculateSeeCheck: "",
        techPointCalculateEditCheck: "",
        adaptAnalysisSeeCheck: "",
        adaptAnalysisEditCheck: "",
        compareEvaluationSeeCheck: "",
        compareEvaluationEditCheck: "",
        systemExperimentManagementSeeCheck: "",
        systemExperimentManagementEditCheck: "",
      },
      //添加设置权限
      systembox: false,
      basebox: false,
      armybox: false,
      deploybox: false,
      literaturebox: false,
      patentbox: false,
      directedEnergybox: false,
      techPointAnalysisbox: false,
      techPointCalculatebox: false,
      adaptAnalysisbox: false,
      compareEvaluationbox: false,
      systemExperimentManagementbox: false,
      checkAll: false,
      chekNone: false,
      chek: false,
      //编辑设置权限
      systemboxEdit: false,
      baseboxEdit: false,
      armyboxEdit: false,
      deployboxEdit: false,
      literatureboxEdit: false,
      patentboxEdit: false,
      directedEnergyboxEdit: false,
      techPointAnalysisboxEdit: false,
      techPointCalculateboxEdit: false,
      adaptAnalysisboxEdit: false,
      compareEvaluationboxEdit: false,
      systemExperimentManagementboxEdit: false,
      checkAllEdit: false,
      chekNoneEdit: false,
      chekEdit: false,

      //设置导入导出
      setSign: 0

    };
  },
  components: {},
  created() {
    this.userId = window.localStorage.getItem("username");
    if (window.localStorage.getItem("roleAuth") == "其他") {
      this.systemMenuCode = window.localStorage.getItem("systemMenuCode");
      this.systemAuthorType = window.localStorage.getItem("systemAuthorType");
      this.baseMenuCode = window.localStorage.getItem("baseMenuCode");
      this.baseAuthorType = window.localStorage.getItem("baseAuthorType");
      this.armyMenuCode = window.localStorage.getItem("armyMenuCode");
      this.armyAuthorType = window.localStorage.getItem("armyAuthorType");
      this.deployMenuCode = window.localStorage.getItem("deployMenuCode");
      this.deployAuthorType = window.localStorage.getItem("deployAuthorType");
      this.roleAuth = window.localStorage.getItem("roleAuth");
    } else if (window.localStorage.getItem("roleAuth") == "管理员") {
      this.roleAuth = window.localStorage.getItem("roleAuth");
    }
    this.getAccountList();//获取账号信息
  },
  computed: {
    ...mapState("dict", ["weaponFamiliarityOptions"])
  },
  methods: {
    ...mapActions("dict", ["setStateData"]),
    /**
     * @description：{ 重置查询表单 }
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param：{  }
     * @return：{  }
     */
    resetSearchForm() {
      this.searchForm = {};
      this.getAccountList();
    },

    /**
     * @description: 解决账号管理分页后序号从1开始问题
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {number} index - 当前行索引
     * @return {number} - 计算后的序号
     */
    indexMethod(index) {
      return (this.startPage - 1) * this.pageSize + index + 1;
    },
    /**
     * @description: 解决角色管理分页后序号从1开始问题
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {number} index - 当前行索引
     * @return {number} - 计算后的序号
     */
    indexMethodR(index) {
      return (this.startPageR - 1) * this.pageSizeR + index + 1;
    },
    /**
     * @description: 切换标签页
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {Object} tab - 当前选中的标签页
     * @param {Event} event - 事件对象
     */
    changeAccount(tab, event) {
      if (tab.name == "first") {
        this.getAccountList();
      } else if (tab.name == "second") {
        this.getRoleList();
      }
    },
    /**
     * @description { 查询 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/20 }
     * @param { Null }
     * @return { Null }
     */
    search() {
      this.getAccountList();
    },

    /**
     * @description: 获取账号列表数据
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    getAccountList() {
      const data = {
        ...this.searchForm,
        startPage: this.startPage,
        pageSize: this.pageSize
      };
      getAccount(data).then((res) => {
        if (res.code == "200") {
          for (let i = 0; i < res.obj.info.length; i++) {
            if (res.obj.info[i].role_name == "管理员") {
              res.obj.info[i].roleType = 1;
            } else {
              res.obj.info[i].roleType = 2;
            }
          }
          this.accountManageTableData = res.obj.info;
          this.roleManageTableData = res.obj.type;
          this.accountNum = res.obj.num;
        }

      }).catch(error => {
        this.$message.error(error.toString);
      });
    },
    /**
     * @description: 处理账号管理当前页码变化
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {number} val - 新的页码
     */
    handleAccountCurrentChange(val) {
      this.startPage = val;
      this.getAccountList();
    },
    /**
     * @description: 处理账号管理每页显示数量变化
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {number} val - 新的每页数量
     */
    handleAccountSizeChange(val) {
      this.startPage = 1;
      this.pageSize = val;
      this.getAccountList();
    },
    /**
     * @description: 获取角色列表数据
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    getRoleList() {
      let data = {
        startPage: this.startPageR,
        pageSize: this.pageSizeR
      };
      getRole(data).then((res) => {
        if (res.code == "200") {
          this.roleManageTableData = res.obj.info;
          this.accountNumR = res.obj.num;
        }
      }).catch((error) => {
        this.$message.error(error.toString);
      });
    },
    /**
     * @description: 处理角色管理每页显示数量变化
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {number} val - 新的每页数量
     */
    handleRoleSizeChange(val) {
      this.startPageR = 1;
      this.pageSizeR = val;
      this.getRoleList();
    },
    /**
     * @description: 处理角色管理当前页码变化
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {number} val - 新的页码
     */
    handleRoleCurrentChange(val) {
      this.startPageR = val;
      this.getRoleList();
    },
    /**
     * @description { 选择角色 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/20 }
     * @param { String } value-选择的角色id
     * @return { Null }
     */
    handleChangeRole(value) {
      const json = this.roleManageTableData.find(role => role.id === value);
      this.domainProficiencyShow = json.role_name === "领域专家";
    },

    /**
     * @description: 新增账号
     * 验证表单数据并提交到服务器
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    addAccount() {
      let _this = this;
      let reg = /^[a-zA-Z0-9_]*$/;
      if (this.accountForm.userName == "" || _this.accountForm.userName.match(/^(\S.*\S|\S)$/) == null) {
        this.$message.error("姓名不能为空");
        return;
      }
      if (this.accountForm.account.length < 6) {
        this.$message.error("账号不能低于6位");
        return;
      }
      if (this.accountForm.account == "" || reg.test(this.accountForm.account) == false) {
        this.$message.error("请正确填写账号");
        return;
      }
      if (this.accountForm.type == "") {
        this.$message.error("角色不能为空");
        return;
      }
      if (this.accountForm.pwd.length < 6 || this.accountForm.pwd.length > 20) {
        this.$message.error("密码长度必须在6-20位之间");
        return;
      }
      if (this.accountForm.pwd == "" || !/^[a-zA-Z0-9_]+$/.test(this.accountForm.pwd)) {
        this.$message.error("密码只能包含字母、数字和下划线");
        return;
      }
      if (!/[a-zA-Z]/.test(this.accountForm.pwd)) {
        this.$message.error("密码必须包含字母");
        return;
      }
      if (!/[0-9]/.test(this.accountForm.pwd)) {
        this.$message.error("密码必须包含数字");
        return;
      }
      if (!/_/.test(this.accountForm.pwd)) {
        this.$message.error("密码必须包含下划线");
        return;
      }
      if (this.accountForm.checkPassword == "") {
        this.$message.error("请确认密码");
        return;
      }
      if (this.accountForm.flag == "") {
        this.$message.error("请选择状态");
        return;
      }
      let checkpwd = this.accountForm.checkPassword;
      let pwd = this.accountForm.pwd;
      if (checkpwd != pwd) {
        this.$message.error("请确认密码是否相同");
        return;
      }

      if (this.domainProficiencyShow && (this.accountForm.domainProficiency === "" || this.accountForm.domainProficiency === undefined)) {
        this.$message.error("请选择对定向能熟悉程度");
        return;
      }

      //设置导入导出
      let signSet = 0;
      if (this.accountForm.importData == true) {
        signSet = 1;
      }
      if (this.accountForm.exportData == true) {
        signSet = 2;
      }
      if (this.accountForm.importData == true && this.accountForm.exportData == true) {
        signSet = 3;
      }
      let params = new URLSearchParams();
      params.append("userName", _this.accountForm.userName);
      params.append("account", _this.accountForm.account);
      params.append("remark", _this.accountForm.remark);
      params.append("pwd", _this.accountForm.pwd);
      params.append("domainProficiency", this.domainProficiencyShow ? _this.accountForm.domainProficiency : "");
      params.append("flag", _this.accountForm.flag);
      params.append("roleId", _this.accountForm.type);
      params.append("sign", signSet);
      countAdd(params)
        .then(res => {
          if (res.code == 200) {
            _this.accountForm.userName = "";
            _this.accountForm.account = "";
            _this.accountForm.remark = "";
            _this.accountForm.type = "";
            _this.accountForm.pwd = "";
            _this.accountForm.checkPassword = "";
            _this.accountForm.domainProficiency = "";
            this.accoutDialogShow = false;
            this.$message.success("添加成功");
            this.getAccountList();

          } else {
            this.$message.error(res.message);
          }

        });
    },
    /**
     * @description: 编辑账号信息
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {Object} row - 要编辑的账号数据
     */
    editAccout(row) {
      // this.editAccoutInfo = row;
      this.editAccoutInfo.userName = row.UserName;
      this.editAccoutInfo.account = row.Account;
      this.editAccoutInfo.role_name = row.role_name;
      this.editAccoutInfo.flag = row.flag;
      this.editAccoutInfo.remark = row.remark;
      this.editAccoutInfo.role_id = row.role_id;
      this.editAccoutInfo.domainProficiency = row.domain_proficiency;
      this.editAccoutInfo.id = row.id;
      this.editAccoutInfo.type = row.type;
      this.editAccoutDialogShow = true;
      //设置导入导出
      this.setSign = row.sign;
      if (row.sign == "" || row.sign == 0 || row.sign == null) {
        this.editAccoutInfo.importData = false;
        this.editAccoutInfo.exportData = false;
      }
      if (row.sign == 1) {
        this.editAccoutInfo.importData = true;
        this.editAccoutInfo.exportData = false;
      }
      if (row.sign == 2) {
        this.editAccoutInfo.importData = false;
        this.editAccoutInfo.exportData = true;
      }
      if (row.sign == 3) {
        this.editAccoutInfo.importData = true;
        this.editAccoutInfo.exportData = true;
      }
      this.handleChangeRole(row.role_id);
    },
    /**
     * @description: 保存编辑后的账号信息
     * 验证表单数据并提交到服务器
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    saveEditAccount() {
      let _this = this;
      // let name = _this.editAccoutInfo.name;
      // if (!name || name.match(/^(\S.*\S|\S)$/) == null) {
      //     this.$message.error("名称不能为空格且前后不能有空格，请重新输入");
      // } else {
      let reg = /^[a-zA-Z0-9_]*$/;
      if (_this.editAccoutInfo.userName == "" || _this.editAccoutInfo.userName.match(/^(\S.*\S|\S)$/) == null) {
        this.$message.error("名称不能为空");
        return;
      }
      if (this.editAccoutInfo.account == "" && reg.test(this.editAccoutInfo.account) == false) {
        this.$message.error("请正确填写账号");
        return;
      }
      if (this.editAccoutInfo.type == "") {
        this.$message.error("角色不能为空");
        return;
      }
      // if(this.editAccoutInfo.pwd == "" || reg.test(this.editAccoutInfo.pwd) == false){
      //     this.$message.error("请正确填写密码");
      //     return ;
      // }
      // if(this.editAccoutInfo.checkPassword == "" || reg.test(this.editAccoutInfo.pwd) == false){
      //     this.$message.error("请正确填写确认密码");
      //     return ;
      // }
      if (this.editAccoutInfo.flag == "") {
        this.$message.error("请选择状态");
        return;
      }
      // let checkpwd = this.editAccoutInfo.checkPassword;
      // let pwd = this.editAccoutInfo.pwd;
      // if(checkpwd != pwd ){
      //     this.$message.error("请确认密码是否相同");
      //     return ;
      // }
      if (this.domainProficiencyShow && (this.editAccoutInfo.domainProficiency === "" || this.editAccoutInfo.domainProficiency === undefined)) {
        this.$message.error("请选择对定向能熟悉程度");
        return;
      }
      //设置导入导出
      if (this.editAccoutInfo.importData == false && this.editAccoutInfo.exportData == false) {
        this.setSign = 0;
      }
      if (this.editAccoutInfo.importData == true) {
        this.setSign = 1;
      }
      if (this.editAccoutInfo.exportData == true) {
        this.setSign = 2;
      }
      if (this.editAccoutInfo.importData == true && this.editAccoutInfo.exportData == true) {
        this.setSign = 3;
      }
      let params = new URLSearchParams();
      params.append("userName", _this.editAccoutInfo.userName);
      params.append("account", _this.editAccoutInfo.account);
      params.append("remark", _this.editAccoutInfo.remark);
      params.append("id", _this.editAccoutInfo.id);
      // params.append("pwd", _this.editAccoutInfo.pwd);
      params.append("type", _this.editAccoutInfo.type);
      params.append("flag", _this.editAccoutInfo.flag);
      params.append("roleId", _this.editAccoutInfo.role_id);
      params.append("domainProficiency", this.domainProficiencyShow ? _this.accountForm.domainProficiency : "");
      params.append("sign", this.setSign);  //设置导入导出
      countUpdate(params)
        .then(res => {
          if (res.code == 200) {
            this.$message.success("编辑成功!");
            this.editAccoutDialogShow = false;
            // 刷新页面数据
            this.getAccountList();
          } else {
            this.$message.error("编辑失败!");
          }
        });
    },
    /**
     * @description: 删除账号
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {Object} row - 要删除的账号数据
     */
    delAccout(row) {
      this.$confirm("此操作将永久删除该信息, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        let params = new URLSearchParams();
        params.append("id", row.id);
        countDelete(params)
          .then(res => {
            if (res.code == 200) {
              this.currentPage = 1;
              // 刷新数据
              this.getAccountList();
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
    /**
     * @description: 重置账号密码
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {Object} row - 要重置密码的账号数据
     */
    restPassWord(row) {
      let params = new URLSearchParams();
      params.append("id", row.id);
      params.append("pwd", "admin123_");
      restPassword(params)
        .then(res => {
          if (res.code == 200) {
            // 刷新数据
            this.getAccountList();
            this.$message.success("重置密码成功，重置密码为:admin123_");
          } else {
            this.$message.error("删除失败");
          }
        })
        .catch(error => {
          this.$message.error(error.toString());
        });
    },
    /**
     * @description: 取消添加角色，重置表单数据
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    clearRole() {
      let _this = this;
      _this.roleForm.name = "";
      _this.roleForm.systemSeeCheck = "";
      _this.roleForm.systemEditCheck = "";
      _this.roleForm.baseDateSeeCheck = "";
      _this.roleForm.baseDateEditCheck = "";
      _this.roleForm.armySeeCheck = "";
      _this.roleForm.armyEditCheck = "";
      _this.roleForm.deploySeeCheck = "";
      _this.roleForm.deployEditCheck = "";
      _this.roleForm.literatureSeeCheck = "";
      _this.roleForm.literatureEditCheck = "";
      _this.roleForm.patentSeeCheck = "";
      _this.roleForm.patentEditCheck = "";
      _this.roleForm.directedEnergySeeCheck = "";
      _this.roleForm.directedEnergyEditCheck = "";
      _this.roleForm.techPointAnalysisSeeCheck = "";
      _this.roleForm.techPointAnalysisEditCheck = "";
      _this.roleForm.techPointCalculateSeeCheck = "";
      _this.roleForm.techPointCalculateEditCheck = "";
      _this.roleForm.adaptAnalysisSeeCheck = "";
      _this.roleForm.adaptAnalysisEditCheck = "";
      _this.roleForm.compareEvaluationSeeCheck = "";
      _this.roleForm.compareEvaluationEditCheck = "";
      _this.roleForm.systemExperimentManagementSeeCheck = "";
      _this.roleForm.systemExperimentManagementEditCheck = "";
      this.roleDialogShow = false;

      //折叠
      _this.systembox = false;
      _this.basebox = false;
      _this.armybox = false;
      _this.deploybox = false;
      _this.literaturebox = false;
      _this.patent = false;
      _this.directedEnergy = false;
      _this.techPointAnalysis = false;
      _this.techPointCalculate = false;
      _this.adaptAnalysis = false;
      _this.compareEvaluation = false;
      _this.systemExperimentManagement = false;

      this.checkAll = false;
      this.chek = false;
      this.chekNone = false;
    },
    /**
     * @description: 添加新角色
     * 验证表单数据并提交到服务器
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    addRole() {
      // 计算权限标志的辅助函数
      const calculatePermissionFlag = (seeCheck, editCheck) => {
        if (!seeCheck && !editCheck) return 0;  // 无权限
        if (seeCheck && !editCheck) return 1;   // 只读权限
        return 2;                               // 编辑权限
      };

      // 定义权限模块映射
      const permissionModules = [
        { name: "system", flag: null },
        { name: "baseDate", flag: null },
        { name: "army", flag: null },
        { name: "deploy", flag: null },
        { name: "literature", flag: null },
        { name: "patent", flag: null },
        { name: "techPointAnalysis", flag: null },
        { name: "directedEnergy", flag: null },
        { name: "techPointCalculate", flag: null },
        { name: "adaptAnalysis", flag: null },
        { name: "compareEvaluation", flag: null },
        { name: "systemExperimentManagement", flag: null },
      ];

      // 计算每个模块的权限标志
      permissionModules.forEach(module => {
        module.flag = calculatePermissionFlag(
          this.roleForm[`${ module.name }SeeCheck`],
          this.roleForm[`${ module.name }EditCheck`]
        );
      });

      // 构建权限列表
      const roleAuthorityDOList = permissionModules.map(module => ({
        authorType: module.flag,
        menuCode: this.roleForm[module.name]
      }));

      // 验证角色名称
      if (!this.roleForm.name || !this.roleForm.name.match(/^(\S.*\S|\S)$/)) {
        this.$message.error("名称不能为空，请重新输入");
        return;
      }

      // 验证至少拥有一项权限
      const hasAnyPermission = permissionModules.some(module => module.flag > 0);
      if (!hasAnyPermission) {
        this.$message.error("至少拥有一项权限");
        return;
      }

      // 提交数据
      const requestData = {
        roleName: this.roleForm.name,
        roleAuthorityDOList
      };

      roleAdd(JSON.parse(JSON.stringify(requestData)))
        .then(res => {
          if (res.code === 200) {
            // 重置表单
            this.resetRoleForm();

            // 关闭对话框
            this.roleDialogShow = false;

            // 重置复选框状态
            this.checkAll = false;
            this.chek = false;
            this.chekNone = false;

            // 刷新角色列表
            this.getRoleList();
          } else {
            this.$message.error(res.message);
          }
        });
    },

    /**
     * @description: 重置角色表单数据
     * 清空所有输入和复选框状态
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    resetRoleForm() {
      // 重置名称
      this.roleForm.name = "";
      // 定义权限模块映射
      const permissionModules = [
        { name: "system", flag: null },
        { name: "baseDate", flag: null },
        { name: "army", flag: null },
        { name: "deploy", flag: null },
        { name: "literature", flag: null },
        { name: "patent", flag: null },
        { name: "directedEnergy", flag: null },
        { name: "techPointAnalysis", flag: null },
        { name: "techPointCalculate", flag: null },
        { name: "adaptAnalysis", flag: null },
        { name: "compareEvaluation", flag: null },
        { name: "systemExperimentManagement", flag: null },
      ];

      // 重置所有权限复选框
      permissionModules.forEach(module => {
        this.roleForm[`${ module.name }SeeCheck`] = "";
        this.roleForm[`${ module.name }EditCheck`] = "";
      });

      // 折叠所有权限模块
      this.systembox = false;
      this.basebox = false;
      this.armybox = false;
      this.deploybox = false;
      this.literaturebox = false;
      this.patentbox = false;
      this.directedEnergybox = false;
      this.techPointAnalysisbox = false;
      this.techPointCalculatebox = false;
      this.adaptAnalysisbox = false;
      this.compareEvaluationbox = false;
      this.systemExperimentManagementbox = false;
    },
    /**
     * @description: 编辑角色信息
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {Object} row - 要编辑的角色数据
     */
    editRole(row) {
      // 设置角色基本信息
      this.roleInfo.role_name = row.roleName;
      this.roleInfo.id = row.id;
      this.roleInfo.roleAuthorityDOList = row.roleAuthorityDOList;

      // 定义权限模块配置
      const permissionModules = [
        {
          menuCode: "system",
          seeProp: "systemSeeCheck1",
          editProp: "systemEditCheck1",
          boxProp: "systemboxEdit"
        },
        {
          menuCode: "literature",
          seeProp: "literatureSeeCheck1",
          editProp: "literatureEditCheck1",
          boxProp: "literatureboxEdit"
        },
        {
          menuCode: "patent",
          seeProp: "patentSeeCheck1",
          editProp: "patentEditCheck1",
          boxProp: "patentboxEdit"
        },
        {
          menuCode: "directedEnergy",
          seeProp: "directedEnergySeeCheck1",
          editProp: "directedEnergyEditCheck1",
          boxProp: "directedEnergyboxEdit"
        },
        {
          menuCode: "techPointAnalysis",
          seeProp: "techPointAnalysisSeeCheck1",
          editProp: "techPointAnalysisEditCheck1",
          boxProp: "techPointAnalysisboxEdit"
        },
        {
          menuCode: "techPointCalculate",
          seeProp: "techPointCalculateSeeCheck1",
          editProp: "techPointCalculateEditCheck1",
          boxProp: "techPointCalculateboxEdit"
        },
        {
          menuCode: "adaptAnalysis",
          seeProp: "adaptAnalysisSeeCheck1",
          editProp: "adaptAnalysisEditCheck1",
          boxProp: "adaptAnalysisboxEdit"
        },
        {
          menuCode: "compareEvaluation",
          seeProp: "compareEvaluationSeeCheck1",
          editProp: "compareEvaluationEditCheck1",
          boxProp: "compareEvaluationboxEdit"
        },
        {
          menuCode: "systemExperimentManagement",
          seeProp: "systemExperimentManagementSeeCheck1",
          editProp: "systemExperimentManagementEditCheck1",
          boxProp: "systemExperimentManagementboxEdit"
        },
        {
          menuCode: "base",
          seeProp: "baseDateSeeCheck1",
          editProp: "baseDateEditCheck1",
          boxProp: "baseboxEdit"
        },
        {
          menuCode: "army",
          seeProp: "armySeeCheck1",
          editProp: "armyEditCheck1",
          boxProp: "armyboxEdit"
        },
        {
          menuCode: "deploy",
          seeProp: "deploySeeCheck1",
          editProp: "deployEditCheck1",
          boxProp: "deployboxEdit"
        }
      ];

      // 初始化所有权限复选框为false
      permissionModules.forEach(module => {
        this.roleInfo[module.seeProp] = false;
        this.roleInfo[module.editProp] = false;
        this[module.boxProp] = false;
      });

      // 根据权限数据设置复选框状态
      this.roleInfo.roleAuthorityDOList.forEach(authority => {
        const module = permissionModules.find(m => m.menuCode === authority.menuCode);

        if (module) {
          if (authority.authorType === 1) {
            // 只读权限
            this.roleInfo[module.seeProp] = true;
            this[module.boxProp] = true;
          } else if (authority.authorType === 2) {
            // 编辑权限
            this.roleInfo[module.seeProp] = true;
            this.roleInfo[module.editProp] = true;
            this[module.boxProp] = true;
          }
          // authorType为0时，保持默认的false状态
        }
      });

      // 显示编辑对话框
      this.editRoleDialogShow = true;
    },
    /**
     * @description: 保存编辑后的角色信息
     * 验证表单数据并提交到服务器
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    saveEditRole() {
      // 计算权限标志的辅助函数
      const calculatePermissionFlag = (seeCheck, editCheck) => {
        if (seeCheck && editCheck) return 2;        // 编辑权限
        if (seeCheck && !editCheck) return 1;       // 只读权限
        return 0;                                   // 无权限
      };

      // 定义权限模块配置
      const permissionModules = [
        {
          name: "system",
          menuCode: "system",
          seeProp: "systemSeeCheck1",
          editProp: "systemEditCheck1",
          id: null
        },
        {
          name: "baseDate",
          menuCode: "base",
          seeProp: "baseDateSeeCheck1",
          editProp: "baseDateEditCheck1",
          id: null
        },
        {
          name: "army",
          menuCode: "army",
          seeProp: "armySeeCheck1",
          editProp: "armyEditCheck1",
          id: null
        },
        {
          name: "deploy",
          menuCode: "deploy",
          seeProp: "deploySeeCheck1",
          editProp: "deployEditCheck1",
          id: null
        },
        {
          name: "literature",
          menuCode: "literature",
          seeProp: "literatureSeeCheck1",
          editProp: "literatureEditCheck1",
          id: null
        },
        {
          name: "patent",
          menuCode: "patent",
          seeProp: "patentSeeCheck1",
          editProp: "patentEditCheck1",
          id: null
        },
        {
          name: "directedEnergy",
          menuCode: "directedEnergy",
          seeProp: "directedEnergySeeCheck1",
          editProp: "directedEnergyEditCheck1",
          id: null
        },
        {
          name: "techPointAnalysis",
          menuCode: "techPointAnalysis",
          seeProp: "techPointAnalysisSeeCheck1",
          editProp: "techPointAnalysisEditCheck1",
          id: null
        },
        {
          name: "techPointCalculate",
          menuCode: "techPointCalculate",
          seeProp: "techPointCalculateSeeCheck1",
          editProp: "techPointCalculateEditCheck1",
          id: null
        },
        {
          name: "adaptAnalysis",
          menuCode: "adaptAnalysis",
          seeProp: "adaptAnalysisSeeCheck1",
          editProp: "adaptAnalysisEditCheck1",
          id: null
        },
        {
          name: "compareEvaluation",
          menuCode: "compareEvaluation",
          seeProp: "compareEvaluationSeeCheck1",
          editProp: "compareEvaluationEditCheck1",
          id: null
        },
        {
          name: "systemExperimentManagement",
          menuCode: "systemExperimentManagement",
          seeProp: "systemExperimentManagementSeeCheck1",
          editProp: "systemExperimentManagementEditCheck1",
          id: null
        }
      ];

      // 验证角色名称
      if (!this.roleInfo.role_name || !this.roleInfo.role_name.match(/^(\S.*\S|\S)$/)) {
        this.$message.error("名称不能为空，请重新输入");
        return;
      }

      // 计算每个模块的权限标志
      permissionModules.forEach(module => {
        module.flag = calculatePermissionFlag(
          this.roleInfo[module.seeProp],
          this.roleInfo[module.editProp]
        );
      });

      // 验证至少拥有一项权限
      const hasAnyPermission = permissionModules.some(module => module.flag > 0);
      if (!hasAnyPermission) {
        this.$message.error("至少拥有一项权限");
        return;
      }

      // 从现有权限列表中获取ID
      this.roleInfo.roleAuthorityDOList.forEach(authority => {
        const module = permissionModules.find(m => m.menuCode === authority.menuCode);
        if (module) {
          module.id = authority.id;
        }
      });

      // 构建权限列表
      const roleAuthorityDOList = permissionModules.map(module => ({
        authorType: module.flag,
        menuCode: module.menuCode,
        id: module.id,
        roleId: this.roleInfo.id
      }));

      // 构建请求数据
      const requestData = {
        roleName: this.roleInfo.role_name,
        id: this.roleInfo.id,
        roleAuthorityDOList
      };

      // 提交更新请求
      roleUpdate(JSON.parse(JSON.stringify(requestData)))
        .then(res => {
          if (res.code === 200) {
            this.$message.success("编辑成功!");
            this.editRoleDialogShow = false;
            this.getRoleList();
          } else {
            this.$message.error("编辑失败!");
          }
        })
        .catch(error => {
          this.$message.error(error.toString());
        });
    },
    /**
     * @description: 删除角色
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {Object} row - 要删除的角色数据
     */
    delRole(row) {
      if (row.userCount >= 1) {
        this.$message.error("角色无法删除");
        return;
      }
      this.$confirm("此操作将永久删除该信息, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(() => {
        var str = { "id": row.id };
        roleDelete(JSON.parse(JSON.stringify(str)))
          .then(res => {
            if (res.code == 200) {
              this.currentPage = 1;
              // 刷新数据
              this.getRoleList();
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

    /**
     * @description: 获取权限模块配置
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @return {Object} - 包含各权限模块配置的对象
     */
    getPermissionModules() {
      return {
        "1": {
          seeProp: "systemSeeCheck",
          editProp: "systemEditCheck",
          seeProp1: "systemSeeCheck1",
          editProp1: "systemEditCheck1"
        },
        "2": {
          seeProp: "baseDateSeeCheck",
          editProp: "baseDateEditCheck",
          seeProp1: "baseDateSeeCheck1",
          editProp1: "baseDateEditCheck1"
        },
        "3": {
          seeProp: "armySeeCheck",
          editProp: "armyEditCheck",
          seeProp1: "armySeeCheck1",
          editProp1: "armyEditCheck1"
        },
        "4": {
          seeProp: "deploySeeCheck",
          editProp: "deployEditCheck",
          seeProp1: "deploySeeCheck1",
          editProp1: "deployEditCheck1"
        },
        "5": {
          seeProp: "literatureSeeCheck",
          editProp: "literatureEditCheck",
          seeProp1: "literatureSeeCheck1",
          editProp1: "literatureEditCheck1"
        },
        "6": {
          seeProp: "patentSeeCheck",
          editProp: "patentEditCheck",
          seeProp1: "patentSeeCheck1",
          editProp1: "patentEditCheck1"
        },
        "7": {
          seeProp: "directedEnergySeeCheck",
          editProp: "directedEnergyEditCheck",
          seeProp1: "directedEnergySeeCheck1",
          editProp1: "directedEnergyEditCheck1"
        },
        "8": {
          seeProp: "techPointAnalysisSeeCheck",
          editProp: "techPointAnalysisEditCheck",
          seeProp1: "techPointAnalysisSeeCheck1",
          editProp1: "techPointAnalysisEditCheck1"
        },
        "9": {
          seeProp: "techPointCalculateSeeCheck",
          editProp: "techPointCalculateEditCheck",
          seeProp1: "techPointCalculateSeeCheck1",
          editProp1: "techPointCalculateEditCheck1"
        },
        "10": {
          seeProp: "adaptAnalysisSeeCheck",
          editProp: "adaptAnalysisEditCheck",
          seeProp1: "adaptAnalysisSeeCheck1",
          editProp1: "adaptAnalysisEditCheck1"
        },
        "11": {
          seeProp: "compareEvaluationSeeCheck",
          editProp: "compareEvaluationEditCheck",
          seeProp1: "compareEvaluationSeeCheck1",
          editProp1: "compareEvaluationEditCheck1"
        },
        "12": {
          seeProp: "systemExperimentManagementSeeCheck",
          editProp: "systemExperimentManagementEditCheck",
          seeProp1: "systemExperimentManagementSeeCheck1",
          editProp1: "systemExperimentManagementEditCheck1"
        }
      };
    },

    /**
     * @description: 选择编辑时默认勾选查看
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {number} param - 权限模块参数
     */
    handleCheched(param) {
      const permissionModules = this.getPermissionModules();
      const module = permissionModules[param];

      // 如果模块存在且编辑权限被选中，则自动选中查看权限
      if (module && this.roleForm[module.editProp]) {
        this.roleForm[module.seeProp] = true;
      }
    },

    /**
     * @description: 取消查看时自动取消编辑
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {number} param - 权限模块参数
     */
    systemChange(param) {
      const permissionModules = this.getPermissionModules();
      const module = permissionModules[param];

      // 如果模块存在且查看权限未选中，则自动取消选中编辑权限
      if (module && !this.roleForm[module.seeProp]) {
        this.roleForm[module.editProp] = false;
      }
    },

    /**
     * @description: 取消查看时重置查看和编辑权限
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {number} param - 权限模块参数
     */
    checkChange(param) {
      const permissionModules = this.getPermissionModules();
      const module = permissionModules[param];

      // 如果模块存在且查看权限为false，则重置查看和编辑权限
      if (module && this.roleInfo[module.seeProp1] === false) {
        this.roleInfo[module.seeProp1] = "";
        this.roleInfo[module.editProp1] = "";
      }

      // 强制更新视图
      this.$forceUpdate();
    },

    /**
     * @description: 切换编辑权限状态
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {number} param - 权限模块参数
     */
    checkChange1(param) {
      const permissionModules = this.getPermissionModules();
      const module = permissionModules[param];

      if (module) {
        if (this.roleInfo[module.editProp1] === false) {
          // 如果编辑权限为false，则重置编辑权限
          this.roleInfo[module.editProp1] = "";
        } else {
          // 否则同时选中查看和编辑权限
          this.roleInfo[module.seeProp1] = true;
          this.roleInfo[module.editProp1] = true;
        }
      }

      // 强制更新视图
      this.$forceUpdate();
    },
    /**
     * @description: 通用的切换函数，用于切换权限模块的展开/折叠状态
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {string} boxName - 要切换的盒子名称
     */
    toggleBox(boxName) {
      this[boxName] = !this[boxName];
    },
    /**
     * @description: 更新权限状态的辅助方法
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {string} target - 目标对象名称
     * @param {boolean} value - 要设置的值
     * @param {boolean} isToggle - 是否切换状态
     */
    updatePermissionState(target, value, isToggle = false) {
      const permissionModules = this.getPermissionModules();
      Object.values(permissionModules).forEach(module => {
        const seeProp = target === "roleForm" ? module.seeProp : module.seeProp1;
        const editProp = target === "roleForm" ? module.editProp : module.editProp1;

        if (isToggle) {
          // 切换状态
          this[target][seeProp] = !this[target][seeProp];
          this[target][editProp] = !this[target][editProp];
        } else {
          // 设置为指定值
          this[target][seeProp] = value;
          this[target][editProp] = value;
        }
      });
    },

    /**
     * @description: 更新选择状态标志
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     * @param {boolean} all - 全选状态
     * @param {boolean} check - 反选状态
     * @param {boolean} none - 全不选状态
     * @param {boolean} isEdit - 是否为编辑模式
     */
    updateSelectionFlags(all, check, none, isEdit = false) {
      if (isEdit) {
        this.checkAllEdit = all;
        this.chekEdit = check;
        this.chekNoneEdit = none;
      } else {
        this.checkAll = all;
        this.chek = check;
        this.chekNone = none;
      }
    },

    /**
     * @description: 全选权限
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    checkAllFn() {
      this.updateSelectionFlags(true, false, false);
      this.updatePermissionState("roleForm", true);
    },

    /**
     * @description: 取消选择
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    chekNoneFn() {
      this.updateSelectionFlags(false, false, true);
      this.updatePermissionState("roleForm", false);
    },

    /**
     * @description: 切换权限状态（反选）
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    chekFn() {
      this.updateSelectionFlags(false, true, false);
      this.updatePermissionState("roleForm", null, true);
    },

    /**
     * @description: 编辑模式全选权限
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    checkAllFnEdit() {
      this.updateSelectionFlags(true, false, false, true);
      this.updatePermissionState("roleInfo", true);
    },

    /**
     * @description: 编辑模式切换权限状态（反选）
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    chekFnEdit() {
      this.updateSelectionFlags(false, true, false, true);
      this.updatePermissionState("roleInfo", null, true);
    },

    /**
     * @description: 编辑模式取消选择
     * @author：{ ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date：{ 2025/12/22 }
     */
    chekNoneFnEdit() {
      this.updateSelectionFlags(false, false, true, true);
      this.updatePermissionState("roleInfo", false);
    }
  }
};
</script>
<style
  scoped
  lang="scss"
>
::v-deep .systemSet .el-checkbox {
  display: block;
  margin-left: 25px;
  line-height: 30px;
  width: 70px;
}

::v-deep.el-tabs {
  background-color: #012931;
  border: none;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);

  #search {
    margin-top: 6px;

    .el-form-item__label {
      color: #fff;
    }

    .el-form-item__content {
      .el-input__inner {
        background-color: #003D46;
        color: #fff;
      }
    }
  }

  .el-tabs__header {
    background-color: #004757;
    border-bottom: none;

    .el-tabs__item {
      border: none;
      color: #fff;
    }

    .el-tabs__item.is-active {
      background-color: #6CA9B2;
      color: #fff;
    }
  }

  .el-tabs__content {
    padding: 15px 0 0 0;
  }
}

.userChecked {
  max-height: 400px;
  overflow-y: auto;
}

</style>
