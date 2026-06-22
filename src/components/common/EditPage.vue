<template>
  <div
    class="wraper"
    style="margin-top: 10px"
  >
    <div style="font-size: 18px;padding: 10px;background-color: #FFFFFF;">
      <!--      <el-backtop target=".wraper" content="返回顶部">-->
      <!--        <div>-->
      <!--          <i class="el-icon-caret-top"></i>-->
      <!--        </div>-->
      <!--      </el-backtop>-->

      <div class="row">
        <el-tabs
          type="card"
          ref="tabs"
        >
          <el-tab-pane
            label="实体/军标图片"
            v-if="copyContentList.tableList[0].entityImage || copyContentList.tableList[0].iconImage"
          >
            <el-row :gutter="20">
              <el-col :span="16">
                <div>
                  <div>实体图片</div>
                  <el-image
                    :src="imageUrl"
                    style="width: 80%;height: 80%;margin-top:15px;"
                  ></el-image>
                </div>
                <el-button
                  v-if="copyContentList.edit"
                  type="primary"
                  style="margin-top: 2%"
                  size="small"
                  icon="el-icon-bottom-left"
                  @click="triggerImportPicture()"
                >导入图片
                </el-button>
              </el-col>
              <el-col :span="8">
                <div>
                  <div>军标图片</div>
                  <el-image
                    :src="iconUrl"
                    style="width:50%;height:50%;background-color: #a2a2a2;margin-top:15px;"
                  ></el-image>
                </div>
                <el-button
                  v-if="copyContentList.edit"
                  type="primary"
                  style="margin-top: 2%"
                  size="small"
                  icon="el-icon-bottom-left"
                  @click="iconDialogVisible=true"
                >军标设置
                </el-button>
              </el-col>
            </el-row>
            <input
              type="file"
              id="importPicture"
              accept="image/jpeg,image/jpg,image/png"
              @change="beforeUploadFile($event)"
              style="display: none;"
            />
          </el-tab-pane>
          <el-tab-pane
            v-for="(tableObj, index) in copyContentList.tableList"
            :key="index"
            :label="tableObj.tableName"
          >
            <span v-if="tableObj.tableName!='武器剖面数据'">{{ tableObj.tableName }}</span>
            <div
              style="max-height:600px; overflow-y: auto"
              v-if="tableObj.tableName=='总体数据'"
            >
              <el-table
                :row-style="{height:'20px'}"
                :cell-style="{padding:'3px'}"
                :data="tableObj.tableData"
                :row-class-name="tableRowClassName"
                stripe
                border
                class="edit-table"
                style="width: 100%;margin-bottom: 2%"
              >
                <el-table-column
                  v-for="(item, headIndex) in tableObj.tableHead"
                  :key="headIndex"
                  :width="cloumnWidth(headIndex)"
                  :prop="item.prop"
                  :formatter="valueFormatter"
                  :type="item.type=='index'?'index':''"
                  :label="item.label"
                >
                  <template slot-scope="scope">
                    <!--去除军标编号的显示，而且前台需要有这个值-->
                    <span v-if="!scope.column.type">
                                    <span v-if="scope.column.property!='fieldname'">
                                        <span
                                          v-if="copyContentList.edit && scope.row.columnname.toLowerCase() !== 'id'
                                            && scope.row.columnname.toLowerCase() !== 'componentnumber'"
                                        >
                                            <span v-if="scope.row.valuetype == 'text'">
                                                <el-input
                                                  placeholder="请输入"
                                                  v-model="scope.row[scope.column.property]"
                                                  clearable
                                                  type="text"
                                                ></el-input>
                                            </span>
                                            <span v-else-if="scope.row.valuetype == 'textarea'">
                                                <el-input
                                                  placeholder="请输入"
                                                  v-model="scope.row[scope.column.property]"
                                                  clearable
                                                  type="textarea"
                                                ></el-input>
                                            </span>
                                            <span v-else-if="scope.row.valuetype == 'combobox'">
                                                <span
                                                  v-if="scope.row.columnname.toLowerCase() == 'realsensorid'
                                                || scope.row.columnname.toLowerCase() == 'realweaponid'
                                                || scope.row.columnname.toLowerCase() == 'defaultmissionprofile'"
                                                >
                                                    <el-select
                                                      v-model="scope.row[scope.column.property]"
                                                      :disabled="scope.row.isShow==false?true:false"
                                                      placeholder="请选择"
                                                      filterable
                                                      v-el-select-loadmore="loadMore(rangeNumber)"
                                                      @change="(item)=>selectChange(index, scope.$index, scope.row.columnname.toLowerCase(), item)"
                                                      popper-class="edit-select"
                                                    >
                                                        <el-option
                                                          v-for="item in scope.row.data.slice(0,rangeNumber)"
                                                          :key="item.value"
                                                          :label="item.label"
                                                          :value="item"
                                                        >
                                                        </el-option>
                                                    </el-select>
                                                </span>
                                                <span
                                                  v-else-if="tableObj.tableType.toLowerCase()=='datawarhead' &&
                                                scope.row.columnname.toLowerCase()== 'type'"
                                                >
                                                    <el-select
                                                      v-model="scope.row[scope.column.property]"
                                                      placeholder="请选择"
                                                      @change="(value)=>setWeaponNameSelectShow(value, index)"
                                                      popper-class="edit-select"
                                                    >
                                                        <el-option
                                                          v-for="item in scope.row.data"
                                                          :key="item.value"
                                                          :label="item.label"
                                                          :value="item.value"
                                                        >
                                                        </el-option>
                                                    </el-select>
                                                </span>
                                                <span
                                                  v-else-if="tableObj.tableType.toLowerCase()=='datasensor' &&
                                                scope.row.columnname.toLowerCase()== 'type'"
                                                >
                                                    <el-select
                                                      v-model="scope.row[scope.column.property]"
                                                      placeholder="请选择"
                                                      @change="changeShowColumn"
                                                      popper-class="edit-select"
                                                    >
                                                        <el-option
                                                          v-for="item in scope.row.data"
                                                          :key="item.value"
                                                          :label="item.label"
                                                          :value="item.value"
                                                        >
                                                        </el-option>
                                                    </el-select>
                                                </span>
                                                <span
                                                  v-else-if="(tableObj.tableType.toLowerCase()=='dataaircraft' ||
                                                tableObj.tableType.toLowerCase()=='datafacility' || tableObj.tableType.toLowerCase()=='dataship' ||
                                                tableObj.tableType.toLowerCase()=='datasubmarine' || tableObj.tableType.toLowerCase()=='datasatellite' ||
                                                tableObj.tableType.toLowerCase()=='dataweapon') && scope.row.columnname.toLowerCase()== 'type' "
                                                >
                                                    <el-select
                                                      v-model="scope.row[scope.column.property]"
                                                      placeholder="请选择"
                                                      @change="changeTacviewValue"
                                                      popper-class="edit-select"
                                                    >
                                                        <el-option
                                                          v-for="item in scope.row.data"
                                                          :key="item.value"
                                                          :label="item.label"
                                                          :value="item.value"
                                                        >
                                                        </el-option>
                                                    </el-select>
                                                </span>
                                                <span v-else>
                                                    <el-select
                                                      v-model="scope.row[scope.column.property]"
                                                      placeholder="请选择"
                                                      popper-class="edit-select"
                                                    >
                                                        <el-option
                                                          v-for="item in scope.row.data"
                                                          :key="item.value"
                                                          :label="item.label"
                                                          :value="item.value"
                                                        >
                                                        </el-option>
                                                    </el-select>
                                                </span>
                                            </span>
                                            <span v-else-if="scope.row.valuetype == 'combostr'">
                                                <el-select
                                                  v-model="scope.row[scope.column.property]"
                                                  placeholder="请选择"
                                                  multiple
                                                >
                                                    <el-option
                                                      v-for="item in scope.row.data"
                                                      :key="item.value"
                                                      :label="item.label"
                                                      :value="item.value"
                                                    >
                                                    </el-option>
                                                </el-select>
                                            </span>
                                            <span v-else-if="scope.row.valuetype == 'combotree'">
                                                <el-select
                                                  v-model="scope.row[scope.column.property]"
                                                  placeholder="请选择"
                                                  disabled="disabled"
                                                >
                                                    <el-option
                                                      :value="scope.row[scope.column.property]"
                                                      :label="scope.row.treeName"
                                                      style="height:200px;overflow: auto;background-color:#fff"
                                                    >
                                                        <el-tree
                                                          :data="scope.row.data"
                                                          :props="defaultProps"
                                                          @node-click="(value)=> handleNodeClick(scope.$index, value)"
                                                        ></el-tree>
                                                    </el-option>
                                                </el-select>
                                            </span>
                                            <span v-else-if="scope.row.valuetype == 'int'">
                                                <el-input-number
                                                  v-model="scope.row[scope.column.property]"
                                                  :min="scope.row.minvalue"
                                                  :max="scope.row.maxvalue"
                                                  :precision="scope.row.precision"
                                                >
                                                </el-input-number>
                                            </span>
                                            <span v-else-if="scope.row.valuetype == 'double'">
                                                <el-input-number
                                                  v-model="scope.row[scope.column.property]"
                                                  :min="scope.row.minvalue"
                                                  :max="scope.row.maxvalue"
                                                  :precision="scope.row.precision"
                                                >
                                                </el-input-number>
                                            </span>
                                            <span v-else-if="scope.row.valuetype == 'datetime'">
                                                <el-date-picker
                                                  v-model="scope.row[scope.column.property]"
                                                  type="datetime"
                                                  placeholder="选择时间"
                                                >
                                                </el-date-picker>
                                            </span>
                                            <span v-else-if="scope.row.valuetype == 'checkbox'">
                                                <span v-if="scope.row.columnname.toLowerCase()=='masqueradeas'">
                                                    <el-checkbox
                                                      v-model="scope.row[scope.column.property]"
                                                      @change="(value)=>setSensorNameSelectShow(value, index)"
                                                    ></el-checkbox>
                                                </span>
                                                <span v-else>
                                                    <el-checkbox v-model="scope.row[scope.column.property]"></el-checkbox>
                                                </span>
                                            </span>
                                            <span v-else-if="scope.row.valuetype == 'texticon'">
                                                <el-input
                                                  placeholder="请输入"
                                                  v-model="scope.row[scope.column.property]"
                                                ></el-input>
                                            </span>
                                            <span v-else-if="scope.row.valuetype == 'cascader'">
                                                <el-cascader
                                                  v-model="scope.row[scope.column.property]"
                                                  :options="scope.row.data"
                                                  :props="{emitPath:false}"
                                                  :show-all-levels="false"
                                                >
                                                </el-cascader>
                                            </span>
                                            <span v-else-if="scope.row.columnname == 'remark' ">{{ scope.row.value }}</span>
                                            <span v-else>
                                                <el-input
                                                  placeholder="请输入"
                                                  v-model="scope.row[scope.column.property]"
                                                ></el-input>
                                            </span>
                                        </span>
                                        <span v-else>
                                            {{ scope.row[scope.column.property]|booleanFilter(scope.row.valuetype) }}
                                        </span>
                                    </span>
                                    <span v-else>
                                        <span v-if="scope.row.tip">
                                            <el-popover
                                              trigger="hover"
                                              placement="top"
                                              width="200"
                                              :content="scope.row.tip"
                                            >
                                                <div slot="reference">
                                                    {{ scope.row[scope.column.property] }}
                                                </div>
                                            </el-popover>
                                        </span>
                                        <span v-else>
                                            {{ scope.row[scope.column.property] }}
                                        </span>
                                    </span>
                                </span>
                    <span v-else>
                                    {{ scope.$index + 1 }}
                                </span>
                  </template>
                </el-table-column>
              </el-table>
            </div>
            <div
              style="max-height:600px; overflow-y: auto"
              v-else-if="tableObj.tableName=='任务剖面数据'"
            >
                    <span
                      style="margin: 1% 0%;display: inherit"
                      v-if="copyContentList.edit"
                    >
                        <el-button
                          type="primary"
                          icon="el-icon-plus"
                          size="small"
                          @click="getEnumLoadout(tableObj.tableType, index)"
                        >配置</el-button>
                    </span>
              <el-table
                :row-style="{height:'20px'}"
                :cell-style="{padding:'3px'}"
                :data="tableObj.tableData"
                stripe
                border
                :row-class-name="tableRowClassName"
                style="width: 100%;margin-bottom: 2%"
                @row-dblclick="(row)=> getComponentDetailInfo(tableObj.tableType, tableObj.tableName, row, tableObj.tableHead)"
              >
                <el-table-column
                  v-for="(item, index) in tableObj.tableHead"
                  :key="index"
                  :prop="item.prop"
                  :type="item.type=='index'?'index':''"
                  :label="item.label"
                  :formatter="valueFormatter"
                  :width="cloumnWidth(index)"
                >
                  <template slot-scope="scope">
                                <span v-if="!scope.column.type">
                                    <span v-if="scope.row[scope.column.property+'tip']">
                                        <el-popover
                                          trigger="hover"
                                          placement="top"
                                          width="200"
                                          :content="scope.row[scope.column.property+'tip']"
                                        >
                                            <div slot="reference">
                                                {{ scope.row[scope.column.property] }}
                                            </div>
                                        </el-popover>
                                    </span>
                                    <span v-else>
                                        {{ scope.row[scope.column.property]|booleanFilter }}
                                    </span>
                                </span>
                    <span v-else>
                                    {{ scope.$index + 1 }}
                                </span>
                  </template>
                </el-table-column>
              </el-table>
            </div>
            <div
              style="max-height:600px; overflow-y: auto"
              v-else-if="tableObj.tableName=='性能数据'"
            >
                    <span
                      style="margin: 1% 0%;display: inherit"
                      v-if="copyContentList.edit"
                    >
                        <el-button
                          type="primary"
                          icon="el-icon-plus"
                          @click="getEnumLoadout(tableObj.tableType, index)"
                        >新增</el-button>
                    </span>
              <el-table
                :row-style="{height:'20px'}"
                :cell-style="{padding:'3px'}"
                :data="tableObj.tableData"
                stripe
                border
                style="width: 100%;margin-bottom: 2%"
                @row-dblclick="(row)=> getComponentDetailInfo(tableObj.tableType, tableObj.tableName, row, tableObj.tableHead)"
              >
                <el-table-column
                  v-for="(item, index) in tableObj.tableHead"
                  :key="index"
                  :prop="item.prop"
                  :type="item.type=='index'?'index':''"
                  :label="item.label"
                  :formatter="valueFormatter"
                  :width="cloumnWidth(index)"
                >
                  <template slot-scope="scope">
                                <span v-if="!scope.column.type">
                                    <span v-if="scope.row[scope.column.property+'tip']">
                                        <el-popover
                                          trigger="hover"
                                          placement="top"
                                          width="200"
                                          :content="scope.row[scope.column.property+'tip']"
                                        >
                                            <div slot="reference">
                                                {{ scope.row[scope.column.property] }}
                                            </div>
                                        </el-popover>
                                    </span>
                                    <span v-else>
                                        {{ scope.row[scope.column.property]|booleanFilter }}
                                    </span>
                                </span>
                    <span v-else>
                                    {{ scope.$index + 1 }}
                                </span>
                  </template>
                </el-table-column>
                <el-table-column label="操作">
                  <template slot-scope="scope">
                    <el-button
                      icon="el-icon-delete"
                      type="danger"
                      class="resetCSS"
                      @click="remove(scope.row,scope.$index)"
                      size="small"
                    >删除
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
            <div v-else-if="tableObj.tableName=='武器剖面数据' ">
              <div v-show="contentList.weaponsSection=='dataWeapon' && contentList.selectGuid=='204' || contentList.weaponsSection=='dataWeapon' && contentList.selectGuid!='204' && selectTypeValue=='2001' && codeidid=='9999'">
                <!--                   <div >武器剖面数据</div>-->
                <div>
                  <el-button
                    type="primary"
                    icon="el-icon-plus"
                    @click="weaponListBtn()"
                    style="margin-bottom:10px; margin-top:5px;"
                  >添加
                  </el-button>
                </div>
                <el-table
                  border
                  :data="weaponList"
                  stripe
                  :cell-style="{padding:'4px'}"
                  @row-dblclick="getWeaponInfoByRow"
                >
                  <el-table-column
                    type="index"
                    label="序号"
                    width="80"
                    align="center"
                  ></el-table-column>
                  <el-table-column
                    label="描述"
                    prop="description"
                    align="center"
                    :show-overflow-tooltip="true"
                  ></el-table-column>
                  <el-table-column
                    label="操作"
                    width="180"
                  >
                    <template slot-scope="scope">
                      <el-button
                        @click="deleteWeapon(scope.row,scope.$index)"
                        type="danger"
                        class="resetCSS"
                        size="small"
                        icon="el-icon-delete"
                      >删除
                      </el-button>
                      <el-button
                        type="primary"
                        class="resetCSS"
                        size="small"
                        icon="el-icon-s-marketing"
                        @click="weaponshow(scope.row)"
                      >预览
                      </el-button>
                    </template>
                  </el-table-column>
                </el-table>
              </div>
            </div>
            <div
              style="max-height:600px; overflow-y: auto"
              v-else
            >
                    <span
                      style="margin: 1% 0%;display: inherit "
                      v-if="copyContentList.edit"
                    >
                        <el-button
                          type="primary"
                          icon="el-icon-plus"
                          size="small"
                          @click="getComponentData(tableObj.tableType, index)"
                        >添加</el-button>
                        <span
                          v-if="tableObj.tableType.toLowerCase() === 'dataweapondamageability'
                        || tableObj.tableType.toLowerCase() === 'datasensordetectability'"
                        >
                            <el-button
                              type="primary"
                              icon="el-icon-edit"
                              style="margin-left: 10px"
                              @click="setTypicalDataDialog()"
                            >编辑典型目标类型</el-button>
                        </span>
                    </span>
              <span v-if="tableObj.tableType.toLowerCase() === 'datapropulsionperformance'"></span>
              <span v-else>
                        <el-table
                          :row-style="{height:'20px'}"
                          :cell-style="{padding:'3px'}"
                          :data="tableObj.tableData"
                          stripe
                          border
                          style="width: 100%;margin-bottom: 2%"
                          @row-dblclick="(row)=> getComponentDetailInfo(tableObj.tableType, tableObj.tableName, row, tableObj.tableHead)"
                        >
                        <el-table-column
                          v-for="(item, index) in tableObj.tableHead"
                          :key="index"
                          :prop="item.prop"
                          :type="item.type=='index'?'index':''"
                          :label="item.label"
                          :formatter="valueFormatter"
                          :width="cloumnWidth(index)"
                        >
                            <template slot-scope="scope">
                                <span v-if="!scope.column.type">
                                    <span v-if="scope.row[scope.column.property+'tip']">
                                        <span v-if="tableObj.tableType.toLowerCase() != 'dataaircraftloadouts'">
                                          <el-popover
                                            trigger="hover"
                                            placement="top"
                                            width="200"
                                            :content="scope.row[scope.column.property+'tip']"
                                          >
                                              <div slot="reference">
                                                  {{ scope.row[scope.column.property] }}
                                              </div>
                                          </el-popover>
                                        </span>
                                        <span v-if="tableObj.tableType.toLowerCase() === 'dataaircraftloadouts'">
                                               <div slot="reference">
                                                {{ scope.row[scope.column.property] }}
                                            </div>
                                        </span>
                                    </span>
                                    <span v-else>
                                      {{ scope.row[scope.column.property]|booleanFilter }}
                                    </span>
                                </span>
                                <span v-else>
                                    {{ scope.$index + 1 }}
                                </span>
                            </template>
                        </el-table-column>
                        <el-table-column
                          label="操作"
                          v-if="copyContentList.edit"
                          width="260"
                          align="center"
                        >
                            <template slot-scope="scope">
                                <span
                                  v-if="tableObj.tableType.toLowerCase() === 'datasensordetectability'
                                || tableObj.tableType.toLowerCase() === 'dataradarradiateopmodefeature'
                                || tableObj.tableType.toLowerCase() === 'datacommradiateopmodefeature'
                                || tableObj.tableType.toLowerCase() === 'datasensorelectronicreconnaissancerability'
                                || tableObj.tableType.toLowerCase() === 'dataweapondamageability'
                                || (tableObj.tableType.toLowerCase() === 'datasensorcapabilities' && scope.row.codeidid == 6001)"
                                >
                                    <el-button
                                      icon="el-icon-edit"
                                      type="primary"
                                      class="resetCSS"
                                      @click="editComponentData(tableObj.tableType, index, scope.$index, scope.row)"
                                      size="small"
                                    >编辑</el-button>
                                </span>
                               <el-button
                                 icon="el-icon-edit"
                                 v-if="tableObj.tableType.match(/^\w*sensors$/) && opType1=='edit'"
                                 type="primary"
                                 class="resetCSS"
                                 @click="editcgqComponentData(tableObj.tableType, tableObj.tableName, tableObj.tableHead ,index, scope.$index, scope.row)"
                                 size="small"
                               >编辑方位角或导引头</el-button>
                                <el-button
                                  icon="el-icon-delete"
                                  type="danger"
                                  class="resetCSS"
                                  @click="delComponent(index, scope.$index, scope.row)"
                                  size="small"
                                >删除</el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                    </span>
            </div>
          </el-tab-pane>
        </el-tabs>

      </div>

      <el-dialog
        center
        stretch="true"
        width="60%"
        :title="componentTitle"
        top="1%"
        :visible.sync="addComponentDialogVisible"
        v-if="addComponentDialogVisible"
        :close-on-click-modal="false"
        append-to-body
      >
        <add-component-page
          :componentData="componentData"
          :componentIndex="componentIndex"
          :copyContentList="copyContentList"
          @addComponentData="addComponentData"
          style="max-height:780px; overflow-y: auto;"
          @cancleAddDialog="cancleAddDialog"
        ></add-component-page>
      </el-dialog>
      <el-dialog
        center
        stretch="true"
        width="70%"
        :title="componentTitle"
        top="1%"
        :visible.sync="componentDetailDialogVisible"
        v-if="componentDetailDialogVisible"
        :close-on-click-modal="false"
        append-to-body
      >
        <DetailPage
          :detailData="contentPageObj"
          style="max-height:650px;"
          @savecgqedit="savecgqedit"
        ></DetailPage>
        <div
          slot="footer"
          class="dialog-footer"
        >
          <!--          主要用于传感器-->
          <el-button
            type="primary"
            @click="savecgqEdit"
            v-if="editcgqDialog==true && editcgqDialog1==true"
          >保 存
          </el-button>
          <el-button
            type="primary"
            v-if="editcgqDialog==true && editcgqDialog1==false"
            disabled
          >保 存
          </el-button>
          <el-button @click="componentDetailDialogVisible = false">取 消</el-button>
        </div>
      </el-dialog>
      <el-dialog
        center
        stretch="true"
        width="70%"
        title="军标设置"
        top="1%"
        :visible.sync="iconDialogVisible"
        v-if="iconDialogVisible"
        :close-on-click-modal="false"
        append-to-body
      >
        <el-row :gutter="24">
          <el-col :span="6">
            军标分类
            <el-tree
              :data="iconTreeData"
              :props="defaultProps"
              @node-click="handleIconTreeNodeClick"
              highlight-current
              node-key="label"
            ></el-tree>
          </el-col>
          <el-col :span="18">
            <span>军标信息</span>
            <el-button
              type="primary"
              icon="el-icon-plus"
              size="small"
              @click="addIconData()"
              style="float: right; margin-bottom:10px;"
            >新增军标
            </el-button>
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="iconTableData"
              height="650"
              stripe
              border
              style="width: 100%;"
              ref="iconTable"
              @selection-change="handleSelectionChange"
              :header-cell-class-name="disableSelectionAll"
            >
              <el-table-column
                align="center"
                type="selection"
                width="55"
              >
              </el-table-column>
              <el-table-column
                type="index"
                label="序号"
                width="75"
                align="center"
              ></el-table-column>
              <el-table-column
                prop="iconexplain"
                label="军标名称"
                align="center"
              ></el-table-column>
              <el-table-column
                prop="type"
                label="军标类型"
                align="center"
              ></el-table-column>
              <el-table-column
                prop="isrotative"
                label="能否转向"
                :formatter="valueFormatter"
                align="center"
              >
                <template slot-scope="scope">
                  <span v-if="scope.row.isrotative=='0'">否</span>
                  <span v-else>是</span>

                </template>
              </el-table-column>
              <el-table-column
                prop="iconimage"
                label="军标图片"
                align="center"
              >
                <template
                  slot-scope="scope"
                  align="center"
                >
                  <img
                    :src="scope.row.iconimage"
                    width="40"
                    height="40"
                    style="background-color: #a2a2a2;"
                  />
                </template>
              </el-table-column>
              <el-table-column
                label="操作"
                align="center"
              >
                <template slot-scope="scope">
                  <el-button
                    icon="el-icon-delete"
                    type="danger"
                    class="resetCSS"
                    @click="delIconByIcontype(scope.row.type, scope.row.icontype)"
                    size="small"
                  >删除
                  </el-button>
                  <el-button
                    icon="el-icon-edit"
                    type="primary"
                    class="resetCSS"
                    @click="editIconData(scope.row)"
                    size="small"
                  >编辑
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
          </el-col>
        </el-row>
        <div
          slot="footer"
          class="dialog-footer"
        >
          <el-button @click="iconDialogVisible = false">取 消</el-button>
          <el-button
            type="primary"
            @click="changeIcon()"
          >确 定
          </el-button>
        </div>
      </el-dialog>
      <el-dialog
        center
        stretch="true"
        width="600px"
        :title="editIconDialogTitle"
        :visible.sync="eidtIconDialogVisible"
        v-if="eidtIconDialogVisible"
        :close-on-click-modal="false"
        append-to-body
      >
        <table style="width:100%;border-collapse:separate; border-spacing:0px 10px;">
          <tr>
            <td colspan="1">军标编号：</td>
            <td colspan="1">
              <el-input
                v-model="iconData.icontype"
                clearable
                :disabled="editIconOpType==='edit'?true:false"
              ></el-input>
            </td>
            <td
              v-if="editIconOpType==='add'"
              style="color:red"
            >
              *只能输入0~9,长度不能大于等于10
            </td>
          </tr>
          <tr>
            <td>军标名称：</td>
            <td>
              <el-input
                v-model="iconData.iconexplain"
                clearable
              ></el-input>
            </td>
            <td>
              <span style="color:red">*必输项</span>
            </td>
          </tr>
          <tr>
            <td>军标类型：</td>
            <td>
              <el-select
                v-model="iconData.type"
                placeholder="请选择"
              >
                <el-option
                  v-for="item in iconTreeData"
                  :key="item.label"
                  :label="item.label"
                  :value="item.label"
                >
                </el-option>
              </el-select>
            </td>
            <td>
              <span style="color:red">*必输项</span>
            </td>
          </tr>
          <tr>
            <td>能否转向：</td>
            <td>
              <el-checkbox v-model="iconData.isrotative"></el-checkbox>
            </td>
            <td>
              <!--              <span style="color:red">*必输项</span>-->
            </td>
          </tr>
          <tr>
            <td>军标图片：</td>
            <td>
              <img
                :src="iconData.iconimage"
                width="50"
                height="50"
              />
              <el-button
                type="primary"
                icon="el-icon-bottom-left"
                @click="triggerImportIconPicture()"
                style="margin-left: 10px"
              >导入图片
              </el-button>
            </td>
            <td>
              <span style="color:red">*必输项</span>
            </td>
          </tr>
        </table>
        <input
          type="file"
          id="importIconPicture"
          accept="image/jpeg,image/jpg,image/png"
          @change="uploadIconImg($event)"
          style="display: none;"
        />
        <div
          slot="footer"
          class="dialog-footer"
        >
          <el-button @click="cancelIconImg()">取 消</el-button>
          <el-button
            type="primary"
            @click="saveIconData()"
          >确 定
          </el-button>
        </div>
      </el-dialog>
      <el-dialog
        center
        stretch="true"
        width="500px"
        title="编辑典型目标数据"
        :visible.sync="editTypicalDialogVisible"
        v-if="editTypicalDialogVisible"
        :close-on-click-modal="false"
        append-to-body
      >
        <el-tabs
          type="card"
          v-model="activeTabName"
          @tab-click="handleTabClick"
          style="height: 50%;overflow: auto"
        >
          <el-tab-pane
            label="典型RCS"
            name="rcs"
          >
            <el-button
              type="primary"
              style="margin-bottom:10px;"
              icon="el-icon-plus"
              size="small"
              @click="addTypicalData()"
            >添加
            </el-button>
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="typicalData.tableData"
              stripe
              border
              style="width: 100%;margin-bottom: 2%"
            >
              <el-table-column
                v-for="(item, index) in typicalData.tableHead"
                :key="index"
                :width="cloumnWidth(index)"
                :prop="item.prop"
                :type="item.type=='index'?'index':''"
                :label="item.label"
              >
                <template slot-scope="scope">
                                <span v-if="!scope.column.type">
                                    {{ scope.row[scope.column.property]|booleanFilter }}
                                </span>
                  <span v-else>
                                    {{ scope.$index + 1 }}
                                </span>
                </template>
              </el-table-column>
              <el-table-column
                label="操作"
                align="center"
              >
                <template slot-scope="scope">
                  <el-button
                    icon="el-icon-edit"
                    type="primary"
                    class="resetCSS"
                    @click="editTypicalData(scope.$index, scope.row)"
                    size="small"
                  >编辑
                  </el-button>
                  <el-button
                    icon="el-icon-delete"
                    type="danger"
                    class="resetCSS"
                    @click="delTypicalData(scope.row.id)"
                    size="small"
                  >删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
            <el-pagination
              background
              @size-change="handleTypicalSizeChange"
              @current-change="handleTypicalCurrentChange"
              :popper-append-to-body="false"
              :current-page="typicalCurrentPage"
              :page-sizes="typicalPageList"
              :page-size="typicalPageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="typicalTotalNum"
            >
            </el-pagination>
          </el-tab-pane>
          <el-tab-pane
            label="典型速度"
            name="speed"
          >
            <el-button
              type="primary"
              style="margin-bottom:10px;"
              icon="el-icon-plus"
              size="small"
              @click="addTypicalData()"
            >添加
            </el-button>
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="typicalData.tableData"
              stripe
              border
              style="width: 100%;margin-bottom: 2%"
            >
              <el-table-column
                v-for="(item, index) in typicalData.tableHead"
                :key="index"
                :width="cloumnWidth(index)"
                :prop="item.prop"
                :type="item.type=='index'?'index':''"
                :label="item.label"
              >
                <template slot-scope="scope">
                                <span v-if="!scope.column.type">
                                    {{ scope.row[scope.column.property]|booleanFilter }}
                                </span>
                  <span v-else>
                                    {{ scope.$index + 1 }}
                                </span>
                </template>
              </el-table-column>
              <el-table-column label="操作">
                <template
                  slot-scope="scope"
                  align="center"
                >
                  <el-button
                    icon="el-icon-edit"
                    type="primary"
                    class="resetCSS"
                    @click="editTypicalData(scope.$index, scope.row)"
                    size="small"
                  >编辑
                  </el-button>
                  <el-button
                    icon="el-icon-delete"
                    type="danger"
                    class="resetCSS"
                    @click="delTypicalData(scope.row.id)"
                    size="small"
                  >删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
            <el-pagination
              background
              @size-change="handleTypicalSizeChange"
              @current-change="handleTypicalCurrentChange"
              :popper-append-to-body="false"
              :current-page="typicalCurrentPage"
              :page-sizes="typicalPageList"
              :page-size="typicalPageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="typicalTotalNum"
            >
            </el-pagination>
          </el-tab-pane>
          <el-tab-pane
            label="典型高度"
            name="height"
          >
            <el-button
              type="primary"
              icon="el-icon-plus"
              size="small"
              @click="addTypicalData()"
              style="margin-bottom:10px;"
            >添加
            </el-button>
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="typicalData.tableData"
              stripe
              border
              style="width: 100%;margin-bottom: 2%"
            >
              <el-table-column
                v-for="(item, index) in typicalData.tableHead"
                :key="index"
                :width="cloumnWidth(index)"
                :prop="item.prop"
                :type="item.type=='index'?'index':''"
                :label="item.label"
              >
                <template slot-scope="scope">
                                <span v-if="!scope.column.type">
                                    {{ scope.row[scope.column.property]|booleanFilter }}
                                </span>
                  <span v-else>
                                    {{ scope.$index + 1 }}
                                </span>
                </template>
              </el-table-column>
              <el-table-column label="操作">
                <template
                  slot-scope="scope"
                  align="center"
                >
                  <el-button
                    icon="el-icon-edit"
                    type="primary"
                    class="resetCSS"
                    @click="editTypicalData(scope.$index, scope.row)"
                    size="small"
                  >编辑
                  </el-button>
                  <el-button
                    icon="el-icon-delete"
                    type="danger"
                    class="resetCSS"
                    @click="delTypicalData(scope.row.id)"
                    size="small"
                  >删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
            <el-pagination
              background
              @size-change="handleTypicalSizeChange"
              @current-change="handleTypicalCurrentChange"
              :popper-append-to-body="false"
              :current-page="typicalCurrentPage"
              :page-sizes="typicalPageList"
              :page-size="typicalPageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="typicalTotalNum"
            >
            </el-pagination>
          </el-tab-pane>
        </el-tabs>
        <div
          slot="footer"
          class="dialog-footer"
        >
          <el-button @click="editTypicalDialogVisible = false">取 消</el-button>
        </div>
      </el-dialog>
      <el-dialog
        center
        stretch="true"
        width="350px"
        :title="modifyTypicalDialogTitle"
        :visible.sync="modifyTypicalDialogVisible"
        v-if="modifyTypicalDialogVisible"
        :close-on-click-modal="false"
        append-to-body
      >
        <table style="width:100%;border-collapse:separate; border-spacing:0px 10px;">
          <tr>
            <td colspan="1">{{ typicalItemName }}：</td>
            <td colspan="4">
              <el-input-number
                v-model="typicalItemValue"
                :precision="4"
              ></el-input-number>
            </td>
          </tr>
        </table>
        <div
          slot="footer"
          class="dialog-footer"
        >
          <el-button @click="modifyTypicalDialogVisible = false">取 消</el-button>
          <el-button
            type="primary"
            @click="saveTypicalData()"
          >确 定
          </el-button>
        </div>
      </el-dialog>

      <!--        武器剖面列表-->
      <el-dialog
        center
        stretch="true"
        width="70%"
        title="武器剖面数据列表"
        :visible.sync="weaponProfileDialog"
        v-if="weaponProfileDialog"
        :close-on-click-modal="false"
        append-to-body
        top="1%"
      >
        <div style="margin-bottom:20px; text-align:right;">
          <span style="display: inline-block;">关键字:</span>
          <el-input
            placeholder="描述"
            v-model="weapondescribe"
            @keydown.enter.native="weaponsearchEntity()"
            style="display: inline-block; width:240px;margin-left:10px;margin-right:5px;"
          ></el-input>
          <el-button
            type="primary"
            class="resetCSS"
            icon="el-icon-search"
            style="display: inline-block;"
            @click.native="weaponsearchEntity()"
          >筛选
          </el-button>
        </div>
        <div style="height:570px; overflow-y: auto;">
          <el-table
            border
            :data="weaponprofileList"
            stripe
            ref="multipleTable"
            @selection-change="handleSelectionChangeweapon"
            @row-dblclick="getWeaponInfoByRow"
            :cell-style="{padding:'3px'}"
          >
            <el-table-column
              type="selection"
              width="55"
              align="center"
            ></el-table-column>
            <el-table-column
              type="index"
              :index="typeIndex"
              label="序号"
              width="80"
              align="center"
            ></el-table-column>
            <el-table-column
              label="描述"
              prop="description"
              align="center"
              :show-overflow-tooltip="true"
            ></el-table-column>
            <el-table-column
              label="操作"
              width="100"
              align="center"
            >
              <template slot-scope="scope">
                <el-button
                  type="primary"
                  class="resetCSS"
                  size="small"
                  icon="el-icon-s-marketing"
                  @click="weaponshow(scope.row)"
                >预览
                </el-button>
              </template>
            </el-table-column>
          </el-table>

          <div style="margin-top: 20px;float:right;">
            <el-pagination
              background
              @size-change="weaponhandleSizeChange"
              @current-change="weaponhandleCurrentChange"
              :popper-append-to-body="false"
              :current-page="weaponcurrentPage"
              :page-sizes="pageList"
              :page-size="weaponpageSize"
              layout="total, sizes, prev, pager, next, jumper"
              :total="weapontotalNum"
            >
            </el-pagination>
          </div>
        </div>

        <div
          slot="footer"
          class="dialog-footer"
          style="margin-top:30px;"
        >
          <el-button
            type="primary"
            @click="saveSelected"
          >确 定
          </el-button>
          <el-button @click="weaponProfileDialog = false">取 消</el-button>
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
        v-show="profileShow"
        :show-close="false"
        :close-on-click-modal="false"
        append-to-body
      >
        <div
          id="echartShow"
          style=" width:85%;"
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
                  <td class="td2">出航段的距离范围值（km）</td>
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
                  v
                >
                  <td class="td1">15</td>
                  <td class="td2">武器发射点到巡航后段结束的距离占武器发射点到目标距离的百分比</td>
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

    </div>
  </div>
</template>

<script>
import AddComponentPage from './AddComponentPage'
import DetailPage from './DetailPage'
import {
  saveIconAdd,
  saveIconEdit,
  getIcon,
  getIconData,
  IconDelete,
  componentData,
  sensorData,
  typicalData,
  typicalDelete,
  tacviewData,
  deletPropulsion,
  entityInfo,
  AddtypicalData,
  EdittypicalData,
  weaponProfilesList,
  editSeekerInfo,
  editData,
  getSensorRoleList
} from '@/api/baseData'
import $ from 'jquery'
import echart from 'echarts'
import * as echarts from '../../../node_modules/echarts'

export default {
  name: 'EditPage',
  components: {
    DetailPage,
    AddComponentPage
  },
  data() {
    return {
      imageUrl: 'data:image/png;base64,' + this.contentList.tableList[0].entityImage,
      iconUrl: 'data:image/png;base64,' + this.contentList.tableList[0].iconImage,
      /*imageData:'',*/
      defaultProps: {
        children: 'children',
        label: 'label'
      },
      // 20200628 邓康欣
      addComponentDialogVisible: false,
      // 20200628 邓康欣 添加组件的信息
      componentData: {},
      // 详情查看弹框是否显示
      componentDetailDialogVisible: false,
      // 组件详情信息
      componentDetailData: [],
      // 添加组件名称
      componentTitle: '',
      // 组件数据在总体编辑数据中的索引，index
      componentIndex: 1,
      // 组件类型
      componentType: '',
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
        'componentType': '',
        'mountDetectValue': '',
        'detectValue': '',
        'dPAValue': '',
        'trackValue': '',
        'tPAValue': '',
        //是否打开翻页功能
        'pageTurn': false,
        'video': false,
        'echarts': false,
        'edit': false,
        'gcpCopy': false,
        'weaponsSection': '', //武器
        'selectGuid': '', //属性数据只用于武器
        'guidance': {}, //导引头
        'paramsList': {} //其他参数修改传感器
      },
      'selectTypeValue': '',//选择的是否时制导武器
      // 表格数据的副本
      copyContentList: [],
      // 探测方位角角度设置
      detectValue: [
        { name: 'SB1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SB2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SMF1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SMF2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SMA1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SMA2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SS1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SS2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PS1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PS2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PMA1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PMA2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PMF1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PMF2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PB1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PB2', value: 1, itemStyle: { color: '#00C1B3' } }
      ],
      // 跟踪照射方位角角度设置
      trackValue: [
        { name: 'SB1Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SB2Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SMF1Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SMF2Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SMA1Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SMA2Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SS1Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'SS2Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PS1Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PS2Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PMA1Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PMA2Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PMF1Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PMF2Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PB1Max', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PB2Max', value: 1, itemStyle: { color: '#00C1B3' } }
      ],
      // 探测俯仰角角度设置
      dPAValue: [
        { name: 'DPA1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'DPA2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'DPA3', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'DPA4', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'DPA5', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'DPA6', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'DPA7', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'DPA8', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } }
      ],
      // 跟踪照射俯仰角角度设置
      tPAValue: [
        { name: 'TPA1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'TPA2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'TPA3', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'TPA4', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'TPA5', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'TPA6', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'TPA7', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'TPA8', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } },
        { name: '无设置', value: 1, itemStyle: { color: '#fff' } }
      ],
      // 军标设置弹框的控制显示
      iconDialogVisible: false,
      // 军标设置，左侧树数据
      iconTreeData: [],
      // 军标数据
      iconTableData: [],
      // 修改的军标
      iconSelection: [],
      // 编辑/添加军标信息
      iconData: [],
      // 编辑军标弹框控制显示
      eidtIconDialogVisible: false,
      // 编辑军标弹框的标题
      editIconDialogTitle: '',
      // 编辑军标的操作类型，add——添加,edit——编辑
      editIconOpType: '',
      // 选中的军标类别
      selectIconCategory: '',
      // 对组件的操作类型（add——增加，edit——编辑）
      opType: '',
      opType1: '',
      // 具体某一组件数据在tableData中的索引值
      editComponentRowIndex: '',
      //当前页数
      currentPage: 1,
      //每页条数
      pageSize: 10,
      //每页条数下拉框
      pageList: [10, 20, 30, 100],
      //总条数
      totalNum: 0,
      // 编辑典型目标数据弹框的显示设置
      editTypicalDialogVisible: false,
      // 典型数据对象
      typicalData: {},
      // 选中的tab页标识
      activeTabName: 'rcs',
      // 编辑/增加 典型数据弹框的控制显示
      modifyTypicalDialogVisible: false,
      // 编辑/增加 典型数据弹框的标题
      modifyTypicalDialogTitle: '',
      // 增加/编辑的数据项名称
      typicalItemName: '',
      // 典型值
      typicalItemValue: '',
      // 典型数据编号
      typicalItemId: '',
      // 对典型值的操作，新增/编辑
      editTypicalOpType: '',
      // 编辑典型数据当前页数
      typicalCurrentPage: 1,
      // 编辑典型数据每页条数
      typicalPageSize: 10,
      // 编辑典型数据每页条数下拉框
      typicalPageList: [10, 20, 30, 100],
      // 编辑典型数据总条数
      typicalTotalNum: 0,
      flgName: '',
      privatisation: '',
      rangeNumber: 10,
      //武器剖面
      codeidid: '',
      //武器剖面
      weaponList: [],
      weaponListcopy: [],
      weaponListGuid: [],
      copyWeaponList: [],
      weaponProfileDialog: false,
      weaponprofileList: [], //武器剖面列表
      weaponcurrentPage: 1,
      weaponpageSize: 10,
      weapontotalNum: 0,
      //已选择列表
      selectedWeaponList: [],
      profileX: [],  //距离
      profileY: [],  //高度
      profileShow: false,
      profileDescribe: '',
      profileShowTitle: '剖面预览',
      weapondescribe: '', //搜索
      numData1: [], //假分页
      // 武器剖面详情
      detailWeaponsFormDialogTitle: '武器剖面详情',
      detailWeaponsFormDialog: false,
      //编辑传感器页面
      editcgqDialog: false,
      editcgqDialog1: false,
      cgqData: '',
      checkType: '',
      //2023-01-17 //传感器类型过滤后类别/种类重新赋值
      sensorRoleList: []

    }
  },
  props: {
    contentList: {
      type: Object,
      required: true
    }
  },
  mounted() {
    // console.log(this.opType,'c初始化数据')
    // 初始化获取军标左侧树数据
    this.loadIconTreeData()
  },
  created() {
    this.flgName = window.localStorage.getItem('username') //获取当前登录用户；
    let id = ''
    this.sensorRoleList = []
    if (this.contentList.weaponsSection == 'dataSensor' && window.localStorage.getItem('opType') == 'copy') {
      this.copyContentList = JSON.parse(JSON.stringify(this.contentList))
      id = this.contentList.tableList[0].tableData[1].value
      let params = {
        'sensorTypeId': id
      }
      getSensorRoleList(params).then((res) => {
        if (res.code == '200') {
          this.contentList.tableList[0].tableData.forEach((item3) => {
            if (item3.columnname == 'role') {
              item3.data = res.obj
            }
          })
          this.copyContentList = JSON.parse(JSON.stringify(this.contentList))
        }
      }).catch((err) => {
        this.$message.error(err.toString())
      })

    } else if (this.contentList.weaponsSection == 'dataSensor' && window.localStorage.getItem('opType') == 'edit') {
      this.copyContentList = JSON.parse(JSON.stringify(this.contentList))
      id = this.contentList.tableList[0].tableData[2].value
      let params = {
        'sensorTypeId': id
      }
      getSensorRoleList(params).then((res) => {
        if (res.code == '200') {
          this.contentList.tableList[0].tableData.forEach((item3) => {
            if (item3.columnname == 'role') {
              item3.data = res.obj
            }
          })
          this.copyContentList = JSON.parse(JSON.stringify(this.contentList))
        }
      }).catch((err) => {
        this.$message.error(err.toString())
      })

    } else {
      // 从新复制;
      // 把值传给副本
      this.copyContentList = JSON.parse(JSON.stringify(this.contentList))
    }
    // // 把值传给副本
    // this.copyContentList = JSON.parse(JSON.stringify(this.contentList));
    this.weaponList = []
    this.weaponListGuid = []
    this.weaponListcopy = []
    this.copyWeaponList = []
    if (this.contentList.weaponsSection == 'dataWeapon') {
      this.contentList.tableList.forEach((item) => {
        if (item.tableName == '总体数据') {
          item.tableData.forEach((item1) => {
            if (item1.fieldname == '所属分类') {
              this.contentList.selectGuid = item1.value
            }
            if (item1.fieldname == '类型') {
              this.selectTypeValue = item1.value
            }
          })
        }
        if (item.tableName == '属性数据') {
          if (item.tableData.length > 0) {
            item.tableData.forEach((item1) => {
              if (item1.codeid == '水平巡航飞行') {
                this.codeidid = '9999'
              } else {
                this.codeidid = ''
              }
            })
          }
        }
        // console.log(this.codeidid, '参数')
        if (item.tableName == '武器剖面数据') {
          this.weaponList = item.tableData  //单独获取数据
          this.copyWeaponList = item.tableData //主要用于传参
          if (item.tableData.length > 0) {
            item.tableData.forEach((item1) => {
              this.weaponListGuid.push(item1.componentGuid)
            })
          }
        }
      })
    }

    this.opType = window.localStorage.getItem('opType')
    this.opType1 = window.localStorage.getItem('opType1')

    //控制武器剖面tab显示与隐藏
    if (this.contentList.weaponsSection == 'dataWeapon' && this.contentList.selectGuid == '204') {
      this.$nextTick(() => {
        this.$refs.tabs.$children[0].$refs.tabs[13].style.display = 'inline-block'
      })
    } else if (this.contentList.weaponsSection == 'dataWeapon' && this.contentList.selectGuid != '204' && this.selectTypeValue == '2001' && this.codeidid == '9999') {
      this.$nextTick(() => {
        this.$refs.tabs.$children[0].$refs.tabs[13].style.display = 'inline-block'
      })
    } else {
      if (this.contentList.weaponsSection == 'dataWeapon') {
        this.$nextTick(() => {
          this.$refs.tabs.$children[0].$refs.tabs[13].style.display = 'none'
        })
      }
    }

  },
  methods: {
    //控制武器剖面tab显示与隐藏--用于武器-武器剖面使用
    setTabs() {
      if (this.contentList.weaponsSection == 'dataWeapon' && this.contentList.selectGuid == '204') {
        this.$nextTick(() => {
          this.$refs.tabs.$children[0].$refs.tabs[13].style.display = 'inline-block'
        })
      } else if (this.contentList.weaponsSection == 'dataWeapon' && this.contentList.selectGuid != '204' && this.selectTypeValue == '2001' && this.codeidid == '9999') {
        this.$nextTick(() => {
          this.$refs.tabs.$children[0].$refs.tabs[13].style.display = 'inline-block'
        })
      } else {
        this.$nextTick(() => {
          this.$refs.tabs.$children[0].$refs.tabs[13].style.display = 'none'
        })
      }
    },

    triggerImportPicture() {
      $('#importPicture').click()
    },
    beforeUploadFile(e) {
      let _this = this
      let imageFile = e.target.files[0]
      let reader = new FileReader()
      reader.readAsDataURL(imageFile)
      reader.onload = function (read) {
        let size = read.total / 1024 / 1024
        if (size > 2) {
          _this.$message.error('上传图片大小不能超过2M,请重新上传')
        } else {
          let imgData = read.target.result
          let head = imgData.indexOf('4') + 2
          let imgBase64Data = imgData.substring(head, imgData.length - head)
          _this.contentList.tableList[0].entityImage = imgBase64Data
          _this.copyContentList.tableList[0].entityImage = imgBase64Data
          _this.imageUrl = imgData
        }
      }
    },
    // 20200628 邓康欣 删除一条组件数据（前台删除，未提交后台）
    delComponent1(index, rowIndex, row) {
      let contentTableData = this.contentList.tableList[index].tableData
      for (var i = 0; i < contentTableData.length; i++) {
        if (this.objIsEqual(contentTableData[i], row)) {
          // 相等的情况
          if (contentTableData[i].editStatus === 1) {
            // 删除新增的一条的数据的情况，直接删除
            this.contentList.tableList[index].tableData.splice(i, 1)
          } else {
            this.contentList.tableList[index].tableData[i].editStatus = -1
          }
        }
      }
      this.copyContentList.tableList[index].tableData.splice(rowIndex, 1)

    },
    delComponent(index, rowIndex, row) {
      // 2022-4-14剖面武器开始
      if (this.contentList.weaponsSection == 'dataWeapon' && row.codeid == '水平巡航飞行' && row.codeidid == '9999') {
        if (this.weaponList.length > 0) {
          this.$confirm('剖面武器已配置, 是否继续?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }).then(() => {
            this.contentList.tableList.forEach((item, index) => {
              if (item.tableName == '武器剖面数据') {
                item.tableData = [] //数据清空
              }
            })
            this.codeidid = ''
            let contentTableData = this.contentList.tableList[index].tableData
            for (var i = 0; i < contentTableData.length; i++) {
              if (this.objIsEqual(contentTableData[i], row)) {
                // 相等的情况
                if (contentTableData[i].editStatus === 1) {
                  // 删除新增的一条的数据的情况，直接删除
                  this.contentList.tableList[index].tableData.splice(i, 1)
                } else {
                  this.contentList.tableList[index].tableData[i].editStatus = -1
                }
              }
            }
            this.copyContentList.tableList[index].tableData.splice(rowIndex, 1)
            this.weaponList = [] //清空选择的数据
            //控制武器剖面tab显示与隐藏--用于武器-武器剖面使用
            this.setTabs()
          }).catch(() => {
            this.$message({
              type: 'info',
              message: '已取消删除'
            })
            this.codeidid = '9999'
            this.setTabs()
          })

        } else {
          this.codeidid = ''
          let contentTableData = this.contentList.tableList[index].tableData
          for (var i = 0; i < contentTableData.length; i++) {
            if (this.objIsEqual(contentTableData[i], row)) {
              // 相等的情况
              if (contentTableData[i].editStatus === 1) {
                // 删除新增的一条的数据的情况，直接删除
                this.contentList.tableList[index].tableData.splice(i, 1)
              } else {
                this.contentList.tableList[index].tableData[i].editStatus = -1
              }
            }
          }
          this.copyContentList.tableList[index].tableData.splice(rowIndex, 1)
        }
        //以上代码主要用于武器剖面
      } else {
        //原代码
        let contentTableData = this.contentList.tableList[index].tableData
        for (var i = 0; i < contentTableData.length; i++) {
          if (this.objIsEqual(contentTableData[i], row)) {
            // 相等的情况
            if (contentTableData[i].editStatus === 1) {
              // 删除新增的一条的数据的情况，直接删除
              this.contentList.tableList[index].tableData.splice(i, 1)
            } else {
              this.contentList.tableList[index].tableData[i].editStatus = -1
            }
          }
        }
        this.copyContentList.tableList[index].tableData.splice(rowIndex, 1)
      }
    },
    // 20200628 邓康欣 获取所有组件数据
    getComponentData(tableType, index) {
      console.log('组件数据66666')
      if (this.flgName == 'admin') {
        this.privatisation = '1'
      }
      let _this = this
      _this.opType = 'add'
      _this.componentType = tableType.toLowerCase()
      _this.componentIndex = index
      let newParams = new URLSearchParams()
      newParams.append('tableName', tableType)
      newParams.append('currentPage', 1)
      newParams.append('pageSize', 10)
      newParams.append('createUser', window.localStorage.getItem('createUser'))   //添加创建人
      newParams.append('componentFlag', window.localStorage.getItem('componentFlag'))   //1-创建 2- 复制 3- 编辑  2022-4-12 暂时去掉
      newParams.append('flag', this.privatisation)  //筛选私有化
      componentData(newParams)
        .then(res => {
          if (res.code == 200) {
            let obj = res.obj
            if (_this.componentType == 'datasensorcapabilities') {
              let data = _this.copyContentList.tableList[0].tableData
              for (var i = 0; i < data.length; i++) {
                if (data[i].columnname.toLowerCase() == 'type' && data[i].value != 3002) {
                  // 只有当传感器为“ECM电子对抗”类型时，添加能力组件时才显示“假目标”选项，其他都删除该选项
                  let comboboxData = obj.tableData[0].data
                  for (var j = 0; j < comboboxData.length; j++) {
                    if (comboboxData[j].value == 6001) {
                      comboboxData.splice(j, 1)
                      break
                    }
                  }
                }
              }
            }
            _this.componentData = obj
            _this.componentTitle = '添加' + res.obj.tableName
            _this.addComponentDialogVisible = true
          } else {
            _this.$message.error(res.message)
          }
        })
        .catch(error => {
          _this.$message.error(error.toString())
        })
    },
    // 20200628 邓康欣 下拉框中嵌套树形结构，选中树节点，更新输入框的值
    handleNodeClick(index, node) {
      // 选中下拉树中的节点后，更新下拉框的绑定值
      this.copyContentList.tableList[0].tableData[index].value = node.guid
      this.copyContentList.tableList[0].tableData[index].treeName = node.label
    },
    // 20200701 邓康欣 双击组件表格中某一行，显示组件详细信息弹框
    async getComponentDetailInfo(tableType, tableName, row, tableHead) {
      window.localStorage.setItem('opType', 'other')
      this.componentTitle = tableName + '详情'
      let detailData = await this.getDetailData(tableType, row, tableHead)
      if (detailData != null) {
        this.componentDetailData = detailData
        this.componentDetailData['componentType'] = tableType.toLowerCase()
        this.componentDetailDialogVisible = true
      }
    },
    // 20200701 邓康欣 增加组件信息
    addComponentData(data) {
      //控制武器实体武器剖面
      if (this.contentList.weaponsSection == 'dataWeapon') {
        // console.log(this.codeidid,'是否有符合条件添加武器剖面数据')
        this.codeidid = ''
        let list = data
        if (Array.isArray(list) == true) {
          list.forEach((item) => {
            if (item.codeid == '水平巡航飞行') {
              this.codeidid = '9999'
              //控制武器剖面tab显示与隐藏--用于武器-武器剖面使用
              this.setTabs()
            }
          })
        }
      }
      // console.log(this.codeidid,'参数3')
      //武器剖面结束
      // rowIndex：数组内索引、index：组件索引, componentType：组件类型
      let rowIndex = this.editComponentRowIndex, index = this.componentIndex, componentType = this.componentType
      if (this.opType === 'add') {
        if (componentType === 'dataaircraftfuel' || componentType === 'dataaircraftpropulsion'
          || componentType === 'datafacilityfuel' || componentType === 'datamountcomms') {
          // 20200701 邓康欣 对于添加组件的特殊限制——只能添加一种：飞机的燃油、飞机的推进系统、地面兵力与设施的燃油、挂架的通信数据链
          let dataLength = this.copyContentList.tableList[index].tableData.length
          // console.log(this.copyContentList.tableList[index].tableData,'选中的数据')
          if (dataLength > 0) {
            this.$message.error('该组件只能添加一个。如需更换，请先删除再添加。')
            return
          }
        } else if (componentType.match(/^\w*(signatures|wra|weapondamageability|detectability |electronicreconnaissancerability|performance|loadouts|datasensorcapabilities)$/)) {
          // 限制不能重复添加同一种
          let existComponentData = this.copyContentList.tableList[index].tableData
          let tableHead = this.copyContentList.tableList[index].tableHead
          for (var i = 0; i < existComponentData.length; i++) {
            if (this.objIsExistInComponent(existComponentData[i], data, tableHead)) {
              this.$message.error('当前组件已存在，不可重复添加。')
              return
            }
          }
          // // //信号特征开始
          if (componentType.match(/^\w*signatures$/)) {
            let id = data.typeid.toString().slice(0, 2)
            this.tips = ''
            for (let i = 0; i < existComponentData.length; i++) {
              if (id == '51' && existComponentData[i].typeid.toString().slice(0, 2) == '50') {
                this.$message.error('已存在范围波段，不能再添加细化波段,如要添加需删除范围波段')
                return
              } else if (id == '50' && existComponentData[i].typeid.toString().slice(0, 2) == '51') {
                this.$message.error('已存在细化波段，不能再添加范围波段,如要添加需删除细化波段')
                return
              }
            }
          }
          // //信号特征结束
        } else if (componentType.match(/^\w*targets|codes|capabilities|frequencyilluminate|frequencysearchandtrack$/) && componentType != 'datasensorcapabilities') {
          //先删除
          let existComponentData = this.copyContentList.tableList[index].tableData
          for (var i = existComponentData.length - 1; i >= 0; i--) {
            this.delComponent(index, i, this.copyContentList.tableList[index].tableData[i])
            /* existComponentData[i].editStatus=-1;
               this.contentList.tableList[index].tableData.splice(i, 1);*/
          }
          for (var i = 0; i < data.length; i++) {
            data[i].editStatus = 1
            this.copyContentList.tableList[index].tableData.push(data[i])
            data[i].editStatus = 1
            this.contentList.tableList[index].tableData.push(data[i])
          }
        } else if (componentType.match(/^\w*opmodefeature$/)) {
          let mData = JSON.parse(JSON.stringify(this.copyContentList.tableList[index].tableData))
          mData.push(data)
          // 辐射特征的主键为GUID和Mode，限制不可添加重复的mode。“默认工作模式”选项唯一，不可重复设置
          let hasDefaultSet = false, modeList = []
          for (var i = 0; i < mData.length; i++) {
            if (modeList.indexOf(mData[i].mode) === -1) {
              modeList.push(mData[i].mode)
            } else {
              this.$message.warning('已存在该种工作模式，不可重复设置')
              return
            }

            if (mData[i].is_used_by === true || mData[i].is_used_by === 'true' || mData[i].is_used_by === 1) {
              if (hasDefaultSet) {
                // 已有”默认...“设置
                this.$message.warning('默认工作模式只可设置一个，不可重复设置')
                return
              } else {
                hasDefaultSet = true
              }
            }
          }
        } else if (componentType.match(/^\w*loadoutmissionprofile$/)) {
          let newParams = new URLSearchParams()
          newParams.append('guid', data.componentguid)
          newParams.append('tableName', 'enumloadoutmissionprofile')
          newParams.append('componentNumber', '-1')
          entityInfo(newParams)
            .then(res => {
              this.copyContentList.tableList[index].tableData = res.obj[0].tableData
            })
            .catch(error => {
              this.$message.error(error.toString())
            })
        }
        if (!componentType.match(/^\w*(targets|codes|capabilities|frequencyilluminate|frequencysearchandtrack)$/) || componentType == 'datasensorcapabilities') {
          this.copyContentList.tableList[index].tableData.push(data)
          data.editStatus = 1
          this.contentList.tableList[index].tableData.push(data)
        }
        this.addComponentDialogVisible = false
      } else if (this.opType === 'edit') {
        // 编辑组件的情况
        if (componentType.match(/^\w*opmodefeature$/)) {
          let mData = JSON.parse(JSON.stringify(this.copyContentList.tableList[index].tableData))
          // 把修改前的旧数据删除
          mData.splice(rowIndex, 1)
          mData.push(data)
          // 辐射特征的主键为GUID和Mode，限制不可添加重复的mode。“默认工作模式”选项唯一，不可重复设置
          let hasDefaultSet = false, modeList = []
          for (var i = 0; i < mData.length; i++) {
            if (modeList.indexOf(mData[i].mode) === -1) {
              modeList.push(mData[i].mode)
            } else {
              this.$message.warning('已存在该种工作模式，不可重复设置')
              return
            }

            if (mData[i].is_used_by === true || mData[i].is_used_by === 'true' || mData[i].is_used_by === 1) {
              if (hasDefaultSet) {
                // 已有”默认...“设置
                this.$message.warning('默认工作模式只可设置一个，不可重复设置')
                return
              } else {
                hasDefaultSet = true
              }
            }
          }
        } else {
          // 限制不能重复添加同一种
          let existComponentData = JSON.parse(JSON.stringify(this.copyContentList.tableList[index].tableData))
          // 删除自身再去判重
          existComponentData.splice(rowIndex, 1)
          let tableHead = this.copyContentList.tableList[index].tableHead
          for (var i = 0; i < existComponentData.length; i++) {
            if (this.objIsExistInComponent(existComponentData[i], data, tableHead)) {
              this.$message.error('当前组件已存在，不可重复添加。')
              return
            }
          }
        }
        // 删除编辑之前的数据
        this.delComponent(index, rowIndex, this.copyContentList.tableList[index].tableData[rowIndex])
        // 在原来的位置上插入编辑好的数据
        this.copyContentList.tableList[index].tableData.splice(rowIndex - 1 === -1 ? 0 : rowIndex - 1, 0, data)
        data.editStatus = 1
        this.contentList.tableList[index].tableData.push(data)
        this.addComponentDialogVisible = false
      }
    },
    // 20200701 邓康欣 子组件调用方法取消父组件的添加弹框显示
    cancleAddDialog() {
      this.addComponentDialogVisible = false
    },
    // 20200704 邓康欣 比较2个对象是否相同
    objIsEqual(o1, o2) {
      var props1 = Object.keys(o1)
      var props2 = Object.keys(o2)
      if (props1.length != props2.length) {
        return false
      }
      for (var i = 0, max = props1.length; i < max; i++) {
        var propName = props1[i]
        if (typeof o1[propName] !== 'object' && o1[propName] !== o2[propName]) {
          // 排除数组和对象，这两种不做对比
          return false
        }
      }
      return true
    },
    // 20200706 邓康欣 设置武器名称下拉框的展示与否
    setWeaponNameSelectShow(value, index) {
      let isShow
      if (value == '5002') {
        isShow = true
      } else {
        isShow = false
      }
      let tableDate = this.copyContentList.tableList[index].tableData
      for (var i = 0; i < tableDate.length; i++) {
        if (tableDate[i].hasOwnProperty('isShow')) {
          this.copyContentList.tableList[index].tableData[i].isShow = isShow
          break
        }
      }
    },
    // 20200706 邓康欣 设置传感器名称下拉框的展示与否
    setSensorNameSelectShow(value, index) {
      let isShow
      if (value) {
        isShow = true
      } else {
        isShow = false
      }
      let tableDate = this.copyContentList.tableList[index].tableData
      for (var i = 0; i < tableDate.length; i++) {
        if (tableDate[i].hasOwnProperty('isShow')) {
          this.copyContentList.tableList[index].tableData[i].isShow = isShow
          break
        }
      }
    },
    /**
     * @author 邓康欣
     * @date 20200819
     * @description 获取组件的详情信息
     * @param tableType 组件类别
     * @param row 组件数据
     * */
    async getDetailData(tableType, row, tableHead) {
      let detailData = {
        'tableHead': [{ 'label': '序号', 'type': 'index' },
          { 'prop': 'fieldname', 'label': '属性' },
          { 'prop': 'value', 'label': '值' }]
      }
      let lowerCaseTableType = tableType.toLowerCase()
      //2021-12-19 ly 修改点击组件时不仅只显示组件的总体数据，将组件的组件也显示出来
      if (lowerCaseTableType.match(/^\w*(sensors|directors|comms|propulsion|warheads|magazines|loadouts|mounts|datasensorsensorgroups)$/)) {
        // 这些组件存在总体数据，需要去后台取值
        let _this = this
        let newParams = new URLSearchParams()
        let tableName = ''
        if (lowerCaseTableType.match(/^\w*(mounts)$/)) {
          tableName = 'datamount'
        } else if (lowerCaseTableType.match(/^\w*(loadouts)$/)) {
          tableName = 'dataloadout'
        } else if (lowerCaseTableType.match(/^\w*(magazines)$/)) {
          tableName = 'datamagazine'
        } else if (lowerCaseTableType.match(/^\w*(warheads)$/)) {
          tableName = 'datawarhead'
        } else if (lowerCaseTableType.match(/^\w*(propulsion)$/)) {
          tableName = 'datapropulsion'
        } else if (lowerCaseTableType.match(/^\w*(comms)$/)) {
          tableName = 'datacomm'
        } else if (lowerCaseTableType.match(/^\w*(sensors|directors|datasensorsensorgroups)$/)) {
          tableName = 'datasensor'
        }
        newParams.append('tableName', tableName)
        newParams.append('guid', row.componentguid)
        newParams.append('componentNumber', '-1')
        _this.contentPageObj.componentType = tableType.toLowerCase()
        entityInfo(newParams)
          .then(res => {
            _this.contentPageObj.tableList = res.obj
          })
          /*   await getData("/dashboard/basic-data/detail-data", "GET", newParams)FV
                   .then(res => {
                       if (res.code == 200) {
                           Object.assign(detailData, res.obj);
                       } else {
                           this.$message.error(res.message);
                       }
                   })*/
          .catch(error => {
            this.$message.error(error.toString())
          })
        //设置导引头
        this.contentPageObj.guidance.stealthTarget = row.stealthTarget
        this.contentPageObj.guidance.smallReflectingTarget = row.smallReflectingTarget
        this.contentPageObj.guidance.mediumReflectingTarget = row.mediumReflectingTarget
        this.contentPageObj.guidance.largeReflectingTarget = row.largeReflectingTarget
        this.contentPageObj.paramsList.componentguid = row.componentguid
        this.contentPageObj.paramsList.componentid = row.componentid
        this.contentPageObj.paramsList.componentnumber = row.componentnumber
        this.contentPageObj.paramsList.guid = row.guid

        // 对于含角度设置的组件情况
        if ((lowerCaseTableType.match(/^\w*(sensors|mounts)$/) || lowerCaseTableType == 'datamountdirectors')) {
          // 这些类的组件有相关角度的显示
          if (lowerCaseTableType.match(/^\w*(mounts)$/)) {
            // 挂架只有探测相关角度
            let detectValue = this.detectValue
            detectValue.forEach(eachValue => {
              let value = row[eachValue.name.toLowerCase()]
              if (typeof value != 'undefined') {
                // 排除row中不存在该列值的情况，那种情况不做处理
                if (value === true || value === 1) {
                  eachValue.itemStyle.color = '#00C1B3'
                } else {
                  eachValue.itemStyle.color = '#848b99'
                }
              }
            })
            _this.contentPageObj.mountDetectValue = detectValue
          } else {
            // 探测、跟踪的方位、俯仰角度设置
            // 探测方位角
            let detectValue = this.detectValue
            detectValue.forEach(eachValue => {
              let value = row[eachValue.name.toLowerCase()]
              if (typeof value != 'undefined') {
                if (value === true || value === 1) {
                  eachValue.itemStyle.color = '#00C1B3'
                } else {
                  eachValue.itemStyle.color = '#848b99'
                }
              }
            })
            _this.contentPageObj.detectValue = detectValue
            // 探测俯仰角
            let dPAValue = this.dPAValue
            dPAValue.forEach(eachValue => {
              let value = row[eachValue.name.toLowerCase()]
              if (typeof value != 'undefined') {
                if (value === true || value === 1) {
                  eachValue.itemStyle.color = '#00C1B3'
                } else {
                  eachValue.itemStyle.color = '#848b99'
                }
              }
            })
            _this.contentPageObj.dPAValue = dPAValue
            // 跟踪方位角
            let trackValue = this.trackValue
            trackValue.forEach(eachValue => {
              let value = row[eachValue.name.toLowerCase()]
              if (typeof value != 'undefined') {
                if (value === true || value === 1) {
                  eachValue.itemStyle.color = '#00C1B3'
                } else {
                  eachValue.itemStyle.color = '#848b99'
                }
              }
            })
            _this.contentPageObj.trackValue = trackValue
            // 跟踪俯仰角
            let tPAValue = this.tPAValue
            tPAValue.forEach(eachValue => {
              let value = row[eachValue.name.toLowerCase()]
              if (typeof value != 'undefined') {
                if (value === true || value === 1) {
                  eachValue.itemStyle.color = '#00C1B3'
                } else {
                  eachValue.itemStyle.color = '#848b99'
                }
              }
            })
            _this.contentPageObj.tPAValue = tPAValue
          }
        }
      } else {
        // 其余组件，直接把现有的数据拼接为详情数据的数据格式即可
        /*     let detailTableData = [];
               tableHead.forEach(eachHead => {
                   if (eachHead.hasOwnProperty("prop")) {
                       // 去除index
                       let eachData = {"fieldname":eachHead.label, "value":row[eachHead.prop]};
                       if (lowerCaseTableType == 'datasensorcapabilities' && row.hasOwnProperty("fakeTargetData")) {
                           // 传感器能力中“生成假目标”类别特殊处理,把假目标数据塞进入
                           eachData.fakeTargetData = row.fakeTargetData;
                       }
                       detailTableData.push(eachData);
                   }
               });
               detailData.tableData = detailTableData;*/
        detailData = null
      }

      return detailData
    },
    // 20200827 邓康欣 获取军标左侧树数据
    loadIconTreeData() {
      let data = {}
      getIcon(data)
        .then(res => {
          if (res.code == 200) {
            this.iconTreeData = res.obj
          } else {
            this.$message.error(res.message)
          }
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    // 20200827 邓康欣 军标设置左侧树的点击事件
    handleIconTreeNodeClick(node) {
      this.selectIconCategory = node.label
      let params = new URLSearchParams()
      params.append('type', node.label)
      getIconData(params)
        .then(res => {
          if (res.code == 200) {
            let data = res.obj
            data.forEach(eachData => {
              eachData['iconimage'] = 'data:image/png;base64,' + eachData['iconimage']
            })
            this.iconTableData = data
          } else {
            this.$message.error(res.message)
          }
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    // 20200629 邓康欣 表格选中事件,控制为单选
    handleSelectionChange(val) {
      if (val.length > 1) {
        this.$refs.iconTable.clearSelection()
        this.$refs.iconTable.toggleRowSelection(val.pop())
      } else {
        this.iconSelection = val.pop()
      }
    },
    // 20200827 邓康欣 根据icontype删除军标图片
    delIconByIcontype(category, iconType) {
      this.$confirm('此操作将永久删除该军标，如其他实体使用该军标将无法显示军标图片, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        let params = new URLSearchParams()
        params.append('iconType', iconType)
        IconDelete(params)
          .then(res => {
            if (res.code == 200) {
              this.$message.success('删除成功')
              // 刷新表格
              this.handleIconTreeNodeClick({ 'label': category })
            } else {
              this.$message.error(res.message)
            }
          })
          .catch(error => {
            this.$message.error(error.toString())
          })
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消删除'
        })
      })
    },
    // 20200827 邓康欣 编辑军标图片
    editIconData(row) {
      this.iconData = row
      if (row.isrotative == '0') {
        this.iconData.isrotative = false
      } else {
        this.iconData.isrotative = true
      }
      this.eidtIconDialogVisible = true
      this.editIconDialogTitle = '编辑军标'
      this.editIconOpType = 'edit'
    },
    // 20200827 邓康欣 添加军标
    addIconData() {
      this.iconData = {
        'iconexplain': '',
        'type': '',
        'isrotative': false,
        'iconimage': ''
      }
      this.eidtIconDialogVisible = true
      this.editIconDialogTitle = '添加军标'
      this.editIconOpType = 'add'
    },
    // 20200827 邓康欣 触发input导入军标图片
    triggerImportIconPicture() {
      $('#importIconPicture').click()
    },
    // 20200827 邓康欣 导入军标图片，展示出来
    uploadIconImg(e) {
      let _this = this
      let imageFile = e.target.files[0]
      let reader = new FileReader()
      reader.readAsDataURL(imageFile)
      reader.onload = function (read) {
        let size = read.total / 1024 / 1024
        if (size > 2) {
          _this.$message.error('上传图片大小不能超过2M,请重新上传')
        } else {
          let imgData = read.target.result
          _this.iconData.iconimage = imgData
        }
      }
    },
    // 20200827 邓康欣 更新军标信息或者新增军标数据
    saveIconData() {
      let data = this.iconData
      var newIconImage = data.iconimage
      let match = data.icontype.match(/^\d{1,9}$/)
      if (data.iconexplain === '' || data.type === '' || data.iconimage === ''
        || data.icontype == '' || !match) {
        this.$message.error('存在输入项不符合规范或者未输入，请输入')
      } else {
        // 对导入的军标图片做处理,截取掉用于显示的图片头
        let img = data.iconimage
        data.iconimage = img.substring(img.indexOf('4') + 2, img.length)
        let params = new URLSearchParams()

        params.append('icontype', data.icontype)
        params.append('iconexplain', data.iconexplain)
        params.append('type', data.type)
        params.append('isrotative', data.isrotative)
        params.append('iconimage', data.iconimage)
        if (this.editIconOpType == 'add') {
          saveIconAdd(params)
            .then(res => {
              if (res.code == 200) {
                // 选中左侧树才刷新右侧表格
                let selectCategory = this.selectIconCategory
                if (selectCategory != '') {
                  this.handleIconTreeNodeClick({ 'label': this.selectIconCategory })
                }
                this.$message.success('保存成功')
                this.eidtIconDialogVisible = false
              } else {
                this.iconData.iconimage = newIconImage
                this.$message.error(res.message)
              }
            })
            .catch(error => {
              this.$message.error(error.toString())
            })
        } else if (this.editIconOpType == 'edit') {
          saveIconEdit(params)
            .then(res => {
              if (res.code == 200) {
                // 选中左侧树才刷新右侧表格
                let selectCategory = this.selectIconCategory
                if (selectCategory != '') {
                  this.handleIconTreeNodeClick({ 'label': this.selectIconCategory })
                }
                this.$message.success('保存成功')
                this.eidtIconDialogVisible = false
              } else {
                this.iconData.iconimage = newIconImage
                this.$message.error(res.message)
              }
            })
            .catch(error => {
              this.$message.error(error.toString())
            })

        }

      }
    },
    // 20200827 邓康欣 传icontype值以及编辑页面的军标图片更新
    changeIcon() {
      let changeIconData = this.iconSelection
      if (!changeIconData || changeIconData.length == 0) {
        this.$message.error('请选择要更改的军标')
      } else {
        this.iconUrl = changeIconData.iconimage
        this.contentList.tableList[0].icontype = changeIconData.icontype
        this.iconDialogVisible = false
      }
    },
    // 20200831 邓康欣 处理下拉选类型数据的添加
    selectChange(tableIndex, rowIndex, columnname, item) {
      if (columnname === 'realsensorid') {
        this.copyContentList.tableList[tableIndex].tableData[rowIndex].value = item.label
        this.copyContentList.tableList[tableIndex].tableData[rowIndex].realsensorid = item.label
        this.copyContentList.tableList[tableIndex].tableData[rowIndex].realsensorguid = item.value
      } else if (columnname === 'realweaponid') {
        this.copyContentList.tableList[tableIndex].tableData[rowIndex].value = item.label
        this.copyContentList.tableList[tableIndex].tableData[rowIndex].realweaponid = item.label
        this.copyContentList.tableList[tableIndex].tableData[rowIndex].realweaponguid = item.value
      } else if (columnname === 'defaultmissionprofile') {
        this.copyContentList.tableList[tableIndex].tableData[rowIndex].value = item.label
        this.copyContentList.tableList[tableIndex].tableData[rowIndex].defaultmissionprofile = item.value
        this.copyContentList.tableList[tableIndex].tableData[rowIndex].defaultmissionprofileguid = item.guid
      }
    },
    // 20200915 邓康欣 判断组件数据是否已经添加过了,即组件数据中存在相同的数据
    objIsExistInComponent(componentData, obj, tableHead) {
      let existProps = Object.keys(componentData)
      let newProps = Object.keys(obj)
      // 取key的并集
      let unionKeys = existProps.filter(v => newProps.includes(v))
      for (var j = 0; j < unionKeys.length; j++) {
        for (var i = 0; i < tableHead.length; i++) {
          if (tableHead[i].prop === unionKeys[j]) {
            if (tableHead[i].iskey && String(componentData[unionKeys[j]]) !== String(obj[unionKeys[j]])) {
              // 是主键而且值不相同( 一存在不相同的情况直接返回)
              return false
            }
          }
        }
      }
      return true
    },
    // 20200918 邓康欣 针对特殊几种组件的组件数据编辑功能(探测性能、辐射特征、电子侦察、毁伤能力)
    async editComponentData(tableType, index, rowIndex, row) {
      this.editcgqDialog = false
      this.editcgqDialog1 = false
      let _this = this
      _this.opType = 'edit'
      _this.componentType = tableType.toLowerCase()
      _this.componentIndex = index
      _this.editComponentRowIndex = rowIndex

      let componentAddData
      let newParams = new URLSearchParams()
      newParams.append('tableName', tableType)
      newParams.append('currentPage', 1)
      newParams.append('pageSize', 10)
      await componentData(newParams)
        .then(res => {
          if (res.code == 200) {
            componentAddData = res.obj
          } else {
            _this.$message.error(res.message)
          }
        })
        .catch(error => {
          _this.$message.error(error.toString())
        })
      // 拼接数据；去后台取的是添加用的数据，编辑的话需要把编辑值赋上去
      _this.componentTitle = '编辑' + componentAddData.tableName
      _this.addComponentDialogVisible = true
      // 把原来row中数据赋值到对应的value中，用于编辑
      let tableData = componentAddData.tableData
      for (var i = 0; i < tableData.length; i++) {
        let columnname = tableData[i].columnname
        // 针对枚举列特殊处理——例如betid存枚举的value,bet存枚举的label；把betid存入对应列中
        let realName = columnname + 'id'
        if (row.hasOwnProperty(realName)) {
          tableData[i][realName] = row[realName]
        }

        tableData[i].value = row[columnname]

        if (tableType.toLowerCase() == 'datasensorcapabilities' && row.hasOwnProperty('fakeTargetData')) {
          // 传感器能力中“生成假目标”类别特殊处理
          tableData[i].fakeTargetData = row.fakeTargetData
        }
      }
      _this.componentData = componentAddData
    },
    //主要用于导引设置
    async editcgqComponentData(tableType, tableName, tableHead, index, rowIndex, row) {
      window.localStorage.setItem('opType', 'edit')
      this.editcgqDialog = true
      this.editcgqDialog1 = false
      this.componentTitle = '编辑' + tableName
      let detailData = await this.getDetailData(tableType, row, tableHead)
      if (detailData != null) {
        this.componentDetailData = detailData
        this.componentDetailData['componentType'] = tableType.toLowerCase()
        this.componentDetailDialogVisible = true
      }

    },
    // 20200922 邓康欣 传感器类型不同，总体数据展示的列不同、组件不同
    changeShowColumn(value) {
      let _this = this
      this.querySensorRoleList(value) //调用查询传感器配置数据
      let newParams = new URLSearchParams()
      newParams.append('typeid', value)
      setTimeout(() => {
        sensorData(newParams)
          .then(res => {
            if (res.code == 200) {
              let copyContentData = JSON.parse(JSON.stringify(_this.copyContentList.tableList))
              let contentData = JSON.parse(JSON.stringify(_this.contentList.tableList))
              let oldData = copyContentData[0].tableData
              let newData = res.obj.tableData
              // 2022-01-18 //传感器类型过滤后类别/种类重新赋值 开始
              if (this.contentList.weaponsSection == 'dataSensor') {
                newData.map((item) => {
                  if (item.columnname == 'role') {
                    item.data = this.sensorRoleList
                  }
                })
                oldData.map((item) => {
                  if (item.columnname == 'role') {
                    item.data = this.sensorRoleList
                  }
                })
              }
              // 2022-01-18//传感器类型过滤后类别/种类重新赋值 结束
              // 针对增加的情况，删除总体数据中的DBID
              if (oldData[0].columnname.toLowerCase() !== 'id') {
                newData.splice(0, 1)
              }
              // 处理总体数据，保留改变类型之前用户输入的值
              for (var j = 0; j < newData.length; j++) {
                for (var i = 0; i < oldData.length; i++) {
                  if (newData[j].columnname === oldData[i].columnname) {
                    newData[j] = oldData[i]
                    if (newData[j].columnname == 'role') {
                      newData[j].value = ''
                    }
                  }
                }
              }
              copyContentData[0].tableData = newData

              // 处理组件数据
              for (var i = 0; i < contentData.length; i++) {
                if (contentData[i].tableType.toLowerCase() !== 'datasensor'
                  && contentData[i].tableType.toLowerCase() !== 'datasensorcodes'
                  && contentData[i].tableType.toLowerCase() !== 'datasensorcapabilities'
                  && contentData[i].tableType.toLowerCase() !== 'datasensorfrequencyilluminate'
                  && contentData[i].tableType.toLowerCase() !== 'datasensorfrequencysearchandtrack') {
                  // 原对象中新增的组件直接删除
                  contentData[i].tableData = contentData[i].tableData.filter(function (item) {
                    return (!item.editStatus || item.editStatus === -1)
                  })
                  // 原对象中的已保存过的组件调整状态值为-1即删除状态
                  for (var j = 0; j < contentData[i].tableData.length; j++) {
                    contentData[i].tableData[j].editStatus = -1
                  }
                }
              }
              // 复制对象，直接删除该类型组件
              copyContentData = copyContentData.filter(function (item) {
                return (item.tableType.toLowerCase() !== 'datasensordetectability'
                  && item.tableType.toLowerCase() !== 'datasensorsensorgroups'
                  && item.tableType.toLowerCase() !== 'dataradarradiateopmodefeature'
                  && item.tableType.toLowerCase() !== 'datasensorelectronicreconnaissancerability')
              })

              // 新组件直接push进复制对象里面;对于原对象，保证插入的新组件数据的位置和复制对象一样
              let start = copyContentData.length
              let newComponentData = res.obj.componentData
              let newComponentLength = newComponentData.length
              // 先加到复制对象中
              copyContentData.push.apply(copyContentData, JSON.parse(JSON.stringify(newComponentData)))

              // 处理原数据对象
              for (var i = start, j = 0; i < start + newComponentLength, j < newComponentLength; i++, j++) {
                // 原对象 复制之前的数据并且删除该种类组件数据，避免重复添加
                for (var k = 0; k < contentData.length; k++) {
                  if (contentData[k].tableType === newComponentData[j].tableType) {
                    newComponentData[j].tableData = contentData[k].tableData
                    contentData.splice(k, 1)
                    break
                  }
                }
                contentData.splice(i, 0, newComponentData[j])
              }

              // 赋值数据
              _this.copyContentList.tableList = JSON.parse(JSON.stringify(copyContentData))
              _this.contentList.tableList = JSON.parse(JSON.stringify(contentData))

              // 传感器类型由ECM(3002)变为其他类型时，删除设置的假目标设置
              if (value != 3002) {
                let copyTableData = _this.copyContentList.tableList
                let index
                for (var i = 0; i < copyTableData.length; i++) {
                  if (copyTableData[i].tableType.toLowerCase() == 'datasensorcapabilities') {
                    index = i
                    let data = copyTableData[i].tableData
                    for (var j = 0; j < data.length; j++) {
                      if (data[j].codeidid == 6001) {
                        // "假目标数据"，因为是在副本中,所以直接删除
                        data.splice(j, 1)
                        break
                      }
                    }
                  }
                }
                let tableData = _this.contentList.tableList[index].tableData
                // 去除新增的情况
                tableData = tableData.filter(function (item) {
                  return (!item.editStatus || item.editStatus === -1)
                })
                debugger
                for (var j = 0; j < tableData.length; j++) {
                  if (tableData[j].codeidid == 6001) {
                    // "假目标数据"（6001）,标识状态为删除
                    tableData[j].editStatus = -1
                  }
                }
                _this.contentList.tableList[index].tableData = tableData
                debugger
              }
            } else {
              _this.$message.error(res.message)
            }
          })
          .catch(error => {
            _this.$message.error(error.toString())
          })
      }, 300)
    },
    // 20200921 邓康欣 编辑典型目标数据的弹框设置和初始数据获取
    setTypicalDataDialog() {
      this.editTypicalDialogVisible = true
      // 默认加载第一种tab的数据
      this.getTypicalData()
    },
    // 20200921 邓康欣 tab的点击事件
    handleTabClick(tab, event) {
      // 每次都初始化分页参数
      this.typicalCurrentPage = 1
      this.typicalPageSize = 10
      this.typicalTotalNum = 0
      this.getTypicalData()
    },
    // 20200921 邓康欣 获取典型数据
    getTypicalData() {
      let newParams = new URLSearchParams()
      newParams.append('type', this.activeTabName)
      newParams.append('currentPage', this.typicalCurrentPage)
      newParams.append('pageSize', this.typicalPageSize)
      typicalData(newParams)
        .then(res => {
          if (res.code == 200) {
            this.typicalData = res.obj.data
            this.typicalTotalNum = res.obj.num
          } else {
            this.$message.error(res.message)
          }
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    // 20200921 邓康欣 添加一条典型目标
    addTypicalData() {
      this.editTypicalOpType = 'add'
      let typicalType = this.activeTabName
      // 清空输入框中的值
      this.typicalItemValue = ''
      if (typicalType === 'rcs') {
        this.modifyTypicalDialogTitle = '添加典型RCS'
        this.typicalItemName = '典型RCS'
      } else if (typicalType === 'speed') {
        this.modifyTypicalDialogTitle = '添加典型速度'
        this.typicalItemName = '典型速度'
      } else if (typicalType === 'height') {
        this.modifyTypicalDialogTitle = '添加典型高度'
        this.typicalItemName = '典型高度'
      }
      this.modifyTypicalDialogVisible = true
    },
    // 20200921 邓康欣 编辑一条典型目标
    editTypicalData(rowIndex, row) {
      this.editTypicalOpType = 'edit'
      this.typicalItemId = row.id
      let typicalType = this.activeTabName
      if (typicalType === 'rcs') {
        this.modifyTypicalDialogTitle = '编辑典型RCS'
        this.typicalItemName = '典型RCS'
        this.typicalItemValue = row.rcs
      } else if (typicalType === 'speed') {
        this.modifyTypicalDialogTitle = '编辑典型速度'
        this.typicalItemName = '典型速度'
        this.typicalItemValue = row.speed
      } else if (typicalType === 'height') {
        this.modifyTypicalDialogTitle = '编辑典型高度'
        this.typicalItemName = '典型高度'
        this.typicalItemValue = row.height
      }
      this.modifyTypicalDialogVisible = true
    },
    // 20200921 邓康欣 删除一条典型目标
    delTypicalData(id) {
      this.$confirm('此操作将永久删除该典型数据，是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        let newParams = new URLSearchParams()
        newParams.append('type', this.activeTabName)
        newParams.append('id', id)
        newParams.append('currentPage', this.typicalCurrentPage)
        newParams.append('pageSize', this.typicalPageSize)
        typicalDelete(newParams)
          .then(res => {
            if (res.code == 200) {
              // 如果是删除最后一条，则跳转到上一页
              const totalPage = Math.ceil((this.typicalTotalNum - 1) / this.typicalPageSize)
              this.typicalCurrentPage = this.typicalCurrentPage > totalPage ? totalPage : this.typicalCurrentPage
              this.typicalCurrentPage = this.typicalCurrentPage < 1 ? 1 : this.typicalCurrentPage
              this.$message.success('删除成功')
              // 刷新数据
              this.getTypicalData()
            } else {
              this.$message.error(res.message)
            }
          })
          .catch(error => {
            this.$message.error(error.toString())
          })
      }).catch(() => {
        this.$message({
          type: 'info',
          message: '已取消删除'
        })
      })
    },
    // 每页条数修改后触发的方法
    handleTypicalSizeChange(val) {
      this.typicalPageSize = val
      this.getTypicalData()
    },
    // 当前页修改后触发的方法
    handleTypicalCurrentChange(val) {
      this.typicalCurrentPage = val
      this.getTypicalData()
    },
    // 20200921 邓康欣 保存新增/修改的典型值
    saveTypicalData() {
      let editTypicalOpType = this.editTypicalOpType
      let newParams = new URLSearchParams()
      // let type;
      newParams.append('type', this.activeTabName)
      newParams.append('value', this.typicalItemValue)

      if (editTypicalOpType === 'add') {
        // type = 'POST';
        AddtypicalData(newParams)
          .then(res => {
            if (res.code == 200) {
              this.$message.success('操作成功')
              // 刷新数据
              this.getTypicalData()
              this.modifyTypicalDialogVisible = false
            } else {
              this.$message.error(res.message)
            }
          })
          .catch(error => {
            this.$message.error(error.toString())
          })

      } else if (editTypicalOpType === 'edit') {
        // type = 'PUT';
        newParams.append('id', this.typicalItemId)
        EdittypicalData(newParams)
          .then(res => {
            if (res.code == 200) {
              this.$message.success('操作成功')
              // 刷新数据
              this.getTypicalData()
              this.modifyTypicalDialogVisible = false
            } else {
              this.$message.error(res.message)
            }
          })
          .catch(error => {
            this.$message.error(error.toString())
          })
      }

    },
    // 20201125 邓康欣
    changeTacviewValue(value) {
      console.log(value, '96969696')
      let _this = this
      //武器剖面--2022-4-14开始
      if (this.contentList.weaponsSection == 'dataWeapon' && this.selectTypeValue == '2001') {
        if (this.weaponList.length > 0) {
          this.$confirm('剖面武器已配置, 是否继续?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }).then(() => {
            this.contentList.tableList.forEach((item, index) => {
              if (item.tableName == '武器剖面数据') {
                item.tableData = [] //数据清空
              }
            })
            _this.selectTypeValue = value
            this.weaponList = [] //清空选择的数据
            //控制武器剖面tab显示与隐藏
            this.setTabs()

          }).catch(() => {
            this.$message({
              type: 'info',
              message: '已取消'
            })
            value = _this.selectTypeValue
            //控制武器剖面tab显示与隐藏
            this.setTabs()

          })
        } else {
          _this.selectTypeValue = value
          //控制武器剖面tab显示与隐藏
          this.setTabs()
        }
      } else {
        _this.selectTypeValue = value
        //控制武器剖面tab显示与隐藏
        this.setTabs()
      }

      //武器剖面--2022-4-14结束
      let newParams = new URLSearchParams()
      newParams.append('typeId', value)
      newParams.append('tableName', _this.copyContentList.tableList[0].tableType.toLowerCase())
      tacviewData(newParams)
        .then(res => {
          if (res.code == 200) {
            let value = res.obj
            if (value === 'null') {
              // 无默认值时，设置为空字符串
              value = ''
            }
            let overallData = _this.copyContentList.tableList[0].tableData
            for (let eachData of overallData) {
              // 替换tacview的值
              if (eachData.columnname === 'tacviewname') {
                eachData.value = value
              }
            }
          } else {
            _this.$message.error(res.message)
          }
        })
        .catch(error => {
          _this.$message.error(error.toString())
        })
    },
    //2021-02-05 徐佩 挂载方案展示任务剖面数据
    getEnumLoadout(tableType, index) {
      // console.log('我是性能数据')
      this.getComponentData(tableType, index)
    },
    cancelIconImg() {
      let params = new URLSearchParams()
      params.append('type', this.selectIconCategory)
      getIconData(params)
        .then(res => {
          if (res.code == 200) {
            let data = res.obj
            data.forEach(eachData => {
              eachData['iconimage'] = 'data:image/png;base64,' + eachData['iconimage']
            })
            this.iconTableData = data
          } else {
            this.$message.error(res.message)
          }
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
      this.eidtIconDialogVisible = false
    },
    //删除推进系统里的性能数据组件
    remove(row, index) {
      let params = {
        'altitudeband': row.altitudeband,
        'guid': row.guid,
        'throttle': row.throttleid
      }
      if (row.guid == '' || row.guid == null) {
        let existComponentData = this.copyContentList.tableList[1].tableData
        existComponentData.splice(index, 1)
        this.contentList.tableList[1].tableData = JSON.parse(JSON.stringify(existComponentData))
      } else {
        deletPropulsion(params)
          .then(res => {
            if (res.code == 200) {
              let existComponentData = this.copyContentList.tableList[1].tableData
              existComponentData.splice(index, 1)
              this.contentList.tableList[1].tableData = JSON.parse(JSON.stringify(existComponentData))
              this.$message.success('删除成功！')
            } else {
              this.$message.error('删除失败！')
            }
          })
          .catch(error => {
            this.$message.error(error.toString())
          })

      }

    },

    //控制列表的宽度
    cloumnWidth(index) {
      if (index == 0) {
        return 60
      }
    },
    //隐藏componentguid行
    tableRowClassName({ row, column, rowIndex, columnIndex }) {

      if (row.fieldname == 'componentguid') {
        return 'publichidden'
      }
      // if(rowIndex===0){
      //   return "publichidden"
      // }
    },
    //下拉选择数据过多造成页面卡顿，优化，下拉加载
    loadMore(n) {
      return () => (this.rangeNumber += 5)
    },
    //获取武器剖面列表
    weaponListBtn() {
      this.weaponProfileDialog = true
      this.selectedWeaponList = [] //清空已选择数据
      this.weaponcurrentPage = 1
      this.weaponpageSize = 10
      this.getweaponProfile()
    },
    //2022-4-15 高翠平 获取武器剖面列表开始
    getweaponProfile() {
      this.applyType = 'dataweaponswProfile' //主要是判断类型 用于添加武器剖面使用 --2022-4-12
      this.contentPageObj.weaponsSection = 'dataweaponswProfile' //写死数据
      this.tableData = []
      let newParams = {
        'describe': this.weapondescribe,
        'startPage': this.weaponcurrentPage,
        'pageNum': 5000  //真分页
      }
      weaponProfilesList(newParams).then(res => {
        if (res.code == 200) {
          let list = []
          let list1 = []
          let falg = false
          list = res.obj.dataweaponprofileList
          if (this.weaponList.length > 0) {
            falg = true
            let set = this.weaponList.map(item => item.componentGuid || item.guid)
            list1 = list.filter(item => !set.includes(item.componentGuid || item.guid))
          }
          if (falg == true) {
            this.weaponprofileList = list1
          } else {
            this.weaponprofileList = list
          }

          // 假分页
          //处理假分页数据-
          this.weaponcurrentPage = 1
          let result = JSON.parse(JSON.stringify(this.weaponprofileList))
          let resultLength = Math.ceil(result.length / this.weaponpageSize)
          let resultList = []
          for (let k = 0; k < resultLength; k++) {
            resultList.push(result.slice(k * this.weaponpageSize, (k + 1) * this.weaponpageSize))
          }
          this.weapontotalNum = result.length
          this.numData1 = resultList //假分页
          this.getList() //调方法
        } else {
          this.$message.warning(res.message)
        }
      })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    //假分页
    getList() {
      this.weaponprofileList = this.numData1[this.weaponcurrentPage - 1]
    },
    //分页
    weaponhandleSizeChange(val) {
      this.weaponpageSize = val
      this.weaponcurrentPage = 1
      this.getweaponProfile()

    },
    weaponhandleCurrentChange(val) {
      this.weaponcurrentPage = val
      this.getList() //假分页
    },
    //分页序号
    typeIndex(index) {
      return (this.weaponcurrentPage - 1) * this.weaponpageSize + index + 1
    },
    //预览
    weaponshow(row) {
      this.profileX = []
      this.profileY = []
      this.profileDescribe = row.description
      let unitType = ''
      if (row.formUpRangepercent != 0) {
        unitType = '距离（单位/%）'
        this.profileX.push(row.formUpRangepercent + '%', row.cruiseeFirstRangePercent + '%', row.cruiseMiddleRangePercent + '%', row.cruiseLastRangePercent + '%', row.attackRangePercent + '%')
      } else {
        unitType = '距离（单位/km）'
        this.profileX.push(row.formUpRangeValue + 'km', row.cruiseFirstRangeValue + 'km', row.cruiseMiddleRangeValue + 'km', row.cruiseLastRangeValue + 'km', row.attackRangeValue + 'km')
      }
      this.profileY.push(row.formUpAltitude, row.cruiseeFirstAltitude, row.cruiseMiddleAltitude, row.cruiseLastAltitude, row.attackDefaultAltitude)
      this.profileShow = true
      this.$nextTick(() => {
        echarts.init(document.getElementById('echartShow')).dispose()
        let myChartDrawer = echart.init(document.getElementById('echartShow'))
        let option = {
          title: {
            text: '剖面预览'
          },
          tooltip: {
            trigger: 'axis'
          },
          // legend:{
          //   data:['距离','高度',]
          // },
          grid: {
            left: '7%',
            right: '4%',
            bottom: '10%',
            containLabel: true
          },
          // toolbox:{
          //     feature:{
          //         saveAsImage:{}
          //     }
          // },
          xAxis: {
            type: 'category',
            // boundaryGap:false,
            data: this.profileX,
            name: unitType,
            // axisLabel:{
            //     formatter:'{value}km'
            // },
            nameLocation: 'middle',
            nameTextStyle: {
              padding: 20,
              fontSize: 16
            }
          },
          yAxis: {
            type: 'value',
            name: '高度（单位:m）',
            nameLocation: 'middle',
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
              type: 'line',
              smooth: true,
              stack: 'Total',
              data: this.profileY,
              itemStyle: {
                normal: {
                  color: '#1890ff',
                  label: {
                    show: true,
                    color: '#1890ff'
                  },
                  lineStyle: {
                    color: '#1890ff'
                  }
                }
              }
            }
          ]
        }
        myChartDrawer.setOption(option)
      })

    },
    //预览关闭
    closeProfileBtn() {
      this.profileShow = false
    },
    //搜索
    weaponsearchEntity() {
      this.weaponcurrentPage = 1
      this.getweaponProfile()
    },
    //选择数据
    handleSelectionChangeweapon(val) {
      this.selectedWeaponList = val
    },
    //保存已选择的数据
    saveSelected() {
      this.weaponList = this.weaponList.concat(this.selectedWeaponList)  //拼接数组--用于展示页面
      this.weapontotalNum -= this.selectedWeaponList.length  //列表总数
      //删除数据
      if (this.selectedWeaponList.length > 0) {
        this.weaponprofileList.forEach((item, index) => {
          this.selectedWeaponList.forEach((item1, index1) => {
            if (item.guid == item1.guid) {
              this.weaponprofileList.splice(index, 1)
            }
          })
        })
      }
      //判断添加的组件原来是否包含原来的组件，新添加的组件添加状态 editStatus=1
      if (this.weaponList.length > 0) {
        if (this.weaponListGuid.length > 0) {
          this.weaponList.forEach((item) => {
            this.weaponListGuid.forEach((item1) => {
              if (item.guid == item1 || item.componentGuid == item1) {

              } else {
                item.editStatus = 1
              }
            })
          })
        } else {
          this.weaponList.forEach((item) => {
            item.editStatus = 1
          })
        }
      }
      let list = []
      list = list.concat(this.weaponListcopy)
      list = list.concat(this.weaponList)
      this.contentList.tableList.forEach((item) => {
        if (item.tableName == '武器剖面数据') {
          item.tableData = list  //把数据添加到参数
        }
      })
      this.weaponProfileDialog = false
    },
    //删除武器剖面列表
    deleteWeapon(row, index) {
      if (this.weaponListGuid.length > 0) {
        this.weaponListGuid.forEach((item, index1) => {
          if (item == row.guid || item == row.componentGuid) {
            row.editStatus = '-1'
            this.weaponListcopy.push(row)
            // console.log(this.weaponListcopy,'删除数据');
            this.weaponListGuid.splice(index1, 1) //删除原来的数据componentGuid
          } else {

          }
        })
      }
      this.weaponList.splice(index, 1)
      let list = []
      list = list.concat(this.weaponListcopy)
      list = list.concat(this.weaponList)
      this.contentList.tableList.forEach((item) => {
        if (item.tableName == '武器剖面数据') {
          item.tableData = list  //把数据添加到参数
        }
      })
      this.weaponprofileList = this.weaponprofileList.concat(row)
    },
    //双击详情
    getWeaponInfoByRow(row) {
      if (row.attackAltitudeTerrainFollowing == '0') {
        row.attackAltitudeTerrainFollowing = false
      } else {
        row.attackAltitudeTerrainFollowing = true
      }
      if (row.cruiseLastAltitudeTerrainFollowing == '0') {
        row.cruiseLastAltitudeTerrainFollowing = false
      } else {
        row.cruiseLastAltitudeTerrainFollowing = true
      }
      if (row.cruiseMiddleAltitudeTerrainFollowing == '0') {
        row.cruiseMiddleAltitudeTerrainFollowing = false
      } else {
        row.cruiseMiddleAltitudeTerrainFollowing = true
      }
      if (row.cruiseeFirstAltitudeTerrainFollowing == '0') {
        row.cruiseeFirstAltitudeTerrainFollowing = false
      } else {
        row.cruiseeFirstAltitudeTerrainFollowing = true
      }
      if (row.formUpAltitudeTerrainFollowing == '0') {
        row.formUpAltitudeTerrainFollowing = false
      } else {
        row.formUpAltitudeTerrainFollowing = true
      }
      this.checkType = ''
      if (row.formUpRangeValue != 0) {
        this.checkType = '2'
      }
      if (row.formUpRangepercent != 0) {
        this.checkType = '1'
      }
      this.detailWeaponsFormDialog = true
      this.detailWeaponsForm = row
    },
    //保存数据
    savecgqedit(data) {
      console.log('测试数据，子传父', data)
      this.cgqData = data.newObj
      this.cgqData.tableType = this.contentList.weaponsSection
      // console.log(this.contentList.weaponsSection,'类型')
      this.editcgqDialog1 = data.flagType

    },

    savecgqEdit() {
      editSeekerInfo(this.cgqData).then(res => {
        if (res.code == 200) {
          this.componentDetailDialogVisible = false
          let newParams = new URLSearchParams()
          newParams.append('guid', this.cgqData.guid)
          newParams.append('tableName', this.cgqData.tableType)
          newParams.append('componentNumber', '-1')
          editData(newParams).then((res) => {
            let sensors = res.obj.filter((item) => item.tableName == '传感器/电子战数据')
            this.copyContentList.tableList.forEach((item) => {
              if (item.tableName == '传感器/电子战数据') {
                item.tableData = sensors[0].tableData
              }
            })
          })
          this.$message.success('编辑成功')
        } else {
          this.$message.error('编辑失败')
        }
      })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },

    //2023-01-17根据传感器类型不同，获取不同类别/种类，显示
    querySensorRoleList(val) {
      this.sensorRoleList = []
      let params = {
        'sensorTypeId': val
      }
      getSensorRoleList(params).then((res) => {
        if (res.code == '200') {
          this.sensorRoleList = res.obj
        }
      }).catch((err) => {
        this.$message.error(err.toString())
      })

    }

  },
  //主要优化select下拉选择数据过多时页面卡顿问题
  directives: {
    'el-select-loadmore': (el, binding) => {
      const SELECTWRAP_DOM = el.querySelector('.el-select-dropdown .el-select-dropdown__wrap')
      if (SELECTWRAP_DOM) {
        SELECTWRAP_DOM.addEventListener('scroll', function () {
          const condition = this.scrollHeight - this.scrollTop <= this.clientHeight
          if (condition) binding.value()
        })
      }
    }
  }

}
</script>

<style>
.edit-select {
  width: 243px !important;
}

.edit-select .el-select-dropdown__item {
  display: inline-block;
}

.edit-select .el-select-dropdown__item span {
  min-width: 205px;
  display: inline-block;
}

.row {
  margin-right: -8px;
  margin-left: -9px;
}

.wraper {
  height: 100vh;
  overflow-x: hidden;
}

.gcpMore {
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
  overflow: hidden;
}

.publichidden {
  display: none !important;
}

#echartShow {
  height: 400px;
  margin-left: 5%;
  margin-bottom: 30px;
}
</style>

<style scoped>
</style>

