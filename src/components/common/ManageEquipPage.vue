<template>
  <div style="border:1px solid #eee; padding:20px 15px; box-sizing: border-box;max-height: 720px; overflow-y:auto;">
    <div style="height: 50%;">
      <el-row>
        <el-col
          :span="4"
          style="overflow: auto;height: 513px;border: 1px solid #e0d7d7; border-right:none;"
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
              style="margin-bottom: 15px"
            ></el-tree>
          </el-scrollbar>
        </el-col>
        <el-col
          :span="20"
          style="border: 1px solid #e0d7d7; padding-top:13px; box-sizing: border-box;height: 513px;"
        >
                    <span style="float: right; margin-bottom: 1%">
                        <span>数据类型：</span>
                <el-select
                  style="width:150px; margin-right:10px;"
                  v-model="privatisation"
                  filterable
                  reserve-keyword
                  placeholder="请选择"
                  @change="privatisationBt"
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
            :row-style="{height:'33px'}"
            :cell-style="{padding:'0px'}"
            ref="entityTable"
            :data="tableData"
            tooltip-effect="dark"
            border
            stripe
            style="width: 100%"
            height="400px"
            row-key="guid"
            @select="handleSelectionChange"
            :header-cell-class-name="disableSelectionAll"
          >
            <el-table-column type="selection"></el-table-column>
            <el-table-column
              v-for="(item, index) in tableHead"
              :key="index+EntityTypeCode"
              :prop="item.prop"
              :type="item.type=='index'?'index':''"
              :label="item.label"
              :show-overflow-tooltip="true"
              :width="item.prop==='id'?80:''"
            >
            </el-table-column>
          </el-table>
          <div
            class="clearfix"
            style="margin-top: 1%"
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
    <div style="height: 50%;margin-top: 3%">
      <div style="margin-bottom: 2%">
        <span style="font-size: 18px">已选实体</span>
        <el-button
          style="float: right;margin: 0% 1%"
          type="primary"
          size="small"
          @click="exportXml"
          v-if="setExport==true || flgName == 'admin'"
        >导出装备数据
        </el-button>
        <el-button
          style="float: right;margin: 0% 0%"
          type="primary"
          size="small"
          @click="exportDoc"
          v-if="setExport==true || flgName == 'admin'"
        >导出word文档
        </el-button>
        <el-button
          style="float: right;margin: 0% 1%"
          type="primary"
          size="small"
          @click="contrastEntity"
        >装备数据对比
        </el-button>
        <el-button
          style="float: right"
          type="primary"
          size="small"
          @click="triggerImportInput()"
          v-if="setImport==true || flgName == 'admin'"
        >导入想定xml文件
        </el-button>
      </div>
      <input
        type="file"
        id="importXmlFile"
        accept=".xml"
        @change="importXmlFile($event)"
        style="display: none;"
        multiple
      />
      <el-collapse v-model="activeItems">
        <el-collapse-item
          title="飞机"
          name="1"
        >
          <el-table
            :row-style="{height:'20px'}"
            :cell-style="{padding:'0px'}"
            :data="treeTableData.aircraft"
            style="width: 100%;"
            row-key="guid"
            stripe
            border
          >
            <el-table-column
              label="序号"
              type="index"
              width="50"
            >
              <template slot-scope="scope">
                {{ scope.$index + 1 }}
              </template>
            </el-table-column>
            <el-table-column
              prop="id"
              label="#DBID"
              width="100"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="name"
              label="名称"
              align="center"
            ></el-table-column>
            <el-table-column
              label="操作"
              width="100"
              align="center"
            >
              <template slot-scope="scope">
                <el-button
                  icon="el-icon-delete"
                  type="danger"
                  class="resetCSS"
                  @click="clearSelect('aircraft', scope.row)"
                  size="small"
                >删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-collapse-item>
        <el-collapse-item
          title="水面舰艇"
          name="2"
        >
          <el-table
            :row-style="{height:'20px'}"
            :cell-style="{padding:'0px'}"
            :data="treeTableData.ship"
            style="width: 100%;"
            row-key="guid"
            stripe
            border
          >
            <el-table-column
              label="序号"
              type="index"
              width="50"
            >
              <template slot-scope="scope">
                {{ scope.$index + treeTableData.aircraft.length + 1 }}
              </template>
            </el-table-column>
            <el-table-column
              prop="id"
              label="#DBID"
              width="100"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="name"
              label="名称"
              align="center"
            ></el-table-column>
            <el-table-column
              label="操作"
              width="100"
              align="center"
            >
              <template slot-scope="scope">
                <el-button
                  icon="el-icon-delete"
                  type="danger"
                  class="resetCSS"
                  @click="clearSelect('ship', scope.row)"
                  size="small"
                >删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-collapse-item>
        <el-collapse-item
          title="潜艇"
          name="3"
        >
          <el-table
            :row-style="{height:'20px'}"
            :cell-style="{padding:'0px'}"
            :data="treeTableData.submarine"
            style="width: 100%;"
            row-key="guid"
            stripe
            border
          >
            <el-table-column
              label="序号"
              type="index"
              width="50"
            >
              <template slot-scope="scope">
                {{ scope.$index + treeTableData.aircraft.length + treeTableData.ship.length + 1 }}
              </template>
            </el-table-column>
            <el-table-column
              prop="id"
              label="#DBID"
              width="100"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="name"
              label="名称"
              align="center"
            ></el-table-column>
            <el-table-column
              label="操作"
              width="100"
              align="center"
            >
              <template slot-scope="scope">
                <el-button
                  icon="el-icon-delete"
                  type="danger"
                  class="resetCSS"
                  @click="clearSelect('submarine', scope.row)"
                  size="small"
                >删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-collapse-item>
        <el-collapse-item
          title="地面兵力与设施"
          name="4"
        >
          <el-table
            :row-style="{height:'20px'}"
            :cell-style="{padding:'0px'}"
            :data="treeTableData.facility"
            style="width: 100%;"
            row-key="guid"
            stripe
            border
          >
            <el-table-column
              label="序号"
              type="index"
              width="50"
            >
              <template slot-scope="scope">
                {{
                  scope.$index + treeTableData.aircraft.length + treeTableData.ship.length
                  + treeTableData.submarine.length + 1
                }}
              </template>
            </el-table-column>
            <el-table-column
              prop="id"
              label="#DBID"
              width="100"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="name"
              label="名称"
              align="center"
            ></el-table-column>
            <el-table-column
              label="操作"
              width="100"
              align="center"
            >
              <template slot-scope="scope">
                <el-button
                  icon="el-icon-delete"
                  type="danger"
                  class="resetCSS"
                  @click="clearSelect('facility', scope.row)"
                  size="small"
                >删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-collapse-item>
        <el-collapse-item
          title="卫星"
          name="5"
        >
          <el-table
            :row-style="{height:'20px'}"
            :cell-style="{padding:'0px'}"
            :data="treeTableData.satellite"
            style="width: 100%;"
            row-key="guid"
            stripe
            border
          >
            <el-table-column
              label="序号"
              type="index"
              width="50"
            >
              <template slot-scope="scope">
                {{
                  scope.$index + treeTableData.aircraft.length + treeTableData.ship.length
                  + treeTableData.submarine.length + treeTableData.facility.length + 1
                }}
              </template>
            </el-table-column>
            <el-table-column
              prop="id"
              label="#DBID"
              width="100"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="name"
              label="名称"
              align="center"
            ></el-table-column>
            <el-table-column
              label="操作"
              width="100"
              align="center"
            >
              <template slot-scope="scope">
                <el-button
                  icon="el-icon-delete"
                  type="danger"
                  class="resetCSS"
                  @click="clearSelect('satellite', scope.row)"
                  size="small"
                >删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-collapse-item>
        <el-collapse-item
          title="武器"
          name="6"
        >
          <el-table
            :row-style="{height:'20px'}"
            :cell-style="{padding:'0px'}"
            :data="treeTableData.weapon"
            style="width: 100%;"
            row-key="guid"
            stripe
            border
          >
            <el-table-column
              label="序号"
              type="index"
              width="50"
              align="center"
            >
              <template slot-scope="scope">
                {{
                  scope.$index + treeTableData.aircraft.length + treeTableData.ship.length
                  + treeTableData.submarine.length + treeTableData.facility.length + treeTableData.weapon.length + 1
                }}
              </template>
            </el-table-column>
            <el-table-column
              prop="id"
              label="#DBID"
              width="100"
              align="center"
            ></el-table-column>
            <el-table-column
              prop="name"
              label="名称"
              align="center"
            ></el-table-column>
            <el-table-column
              label="操作"
              width="100"
              align="center"
            >
              <template slot-scope="scope">
                <el-button
                  icon="el-icon-delete"
                  type="danger"
                  class="resetCSS"
                  @click="clearSelect('weapon', scope.row)"
                  size="small"
                >删除
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-collapse-item>
      </el-collapse>
    </div>
    <el-dialog
      center
      title="飞机装备数据对比"
      :visible.sync="contrastDialogVisible"
      top="1%"
      width="70%"
      v-if="contrastDialogVisible "
      append-to-body
      :close-on-click-modal="false"
    >
      <div>
        <div style="margin-bottom:8px;">
          <el-checkbox v-model="hideTheSame">隐藏相同数据</el-checkbox>
        </div>
        <el-tabs
          v-model="activeNameContrast"
          type="card"
          @tab-click="handleClickContrast"
          name="first"
        >
          <el-tab-pane
            label="总体数据"
            name="first"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="contrastData.tableData"
              :span-method="arraySpanMethod1"
              :row-class-name="tableRowClassNameOverAll"
              tooltip-effect="dark"
              height="730"
              border
              stripe
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in contrastData.tableHead"
                align="center"
                :key="index"
                :width="cloumnWidth(index)"
                :prop="item.prop"
                height="700"
                :type="item.type=='index'?'index':''"
                :label="item.label"
                :formatter="valueFormatter"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="second"
            label="属性数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              :row-class-name="tableRowClassName"
              class="publicbas"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="third"
            label="通信/数据链数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              @cell-dblclick="getdetails"
              :span-method="arraySpanMethod"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style=" width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                align="center"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>

          </el-tab-pane>
          <el-tab-pane
            name="fourt"
            label="航空保障设施数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              :row-class-name="tableRowClassName"
              append-to-body
              border
              stripe
              class="publicbas"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                align="center"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="fifth"
            label="燃油数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                align="center"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="sixth"
            label="挂载方案数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                align="center"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="seventh"
            label="挂架数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                align="center"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="eighth"
            label="推进系统数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                align="center"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="ninth"
            label="传感器/电子战数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              class="publicbas"
              :row-class-name="tableRowClassName"
              stripe
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                align="center"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="tenth"
            label="信号特征数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              append-to-body
              @cell-dblclick="getdetails1"
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                align="center"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="eleventh"
            label="有效目标数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              class="publicbas"
              :row-class-name="tableRowClassName"
              stripe
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                align="center"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="twelfth"
            label="战斗部数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                align="center"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
        </el-tabs>
      </div>

    </el-dialog>
    <el-dialog
      center
      title="水面舰艇装备数据对比"
      :visible.sync="shipcontrastDialogVisible"
      top="1%"
      width="70%"
      v-if="shipcontrastDialogVisible "
      append-to-body
      :close-on-click-modal="false"
    >
      <div>
        <div style="margin-bottom:8px;">
          <el-checkbox v-model="hideTheSame">隐藏相同数据</el-checkbox>
        </div>
        <el-tabs
          v-model="shipactiveNameContrast"
          type="card"
          @tab-click="shiphandleClickContrast"
          name="first"
        >
          <el-tab-pane
            label="总体数据"
            name="first"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="contrastData.tableData"
              :row-class-name="tableRowClassNameOverAll"
              tooltip-effect="dark"
              height="730"
              border
              stripe
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in contrastData.tableHead"
                align="center"
                :key="index"
                :width="cloumnWidth(index)"
                :prop="item.prop"
                height="700"
                :type="item.type=='index'?'index':''"
                :label="item.label"
                :formatter="valueFormatter"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="second"
            label="属性数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              class="publicbas"
              :row-class-name="tableRowClassName"
              stripe
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="third"
            label="通信/数据链数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="fourt"
            label="停靠设施数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="fifth"
            label="航空保障设施数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="sixth"
            label="燃油数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="seventh"
            label="弹药库数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="eighth"
            label="挂架数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="ninth"
            label="推进系统数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="tenth"
            label="传感器/电子战数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="eleventh"
            label="信号特征数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
        </el-tabs>
      </div>

    </el-dialog>
    <el-dialog
      center
      title="潜艇装备数据对比"
      :visible.sync=" submarinecontrastDialogVisible"
      top="1%"
      width="70%"
      v-if="submarinecontrastDialogVisible "
      append-to-body
      :close-on-click-modal="false"
    >
      <div>
        <div style="margin-bottom:8px;">
          <el-checkbox v-model="hideTheSame">隐藏相同数据</el-checkbox>
        </div>
        <el-tabs
          v-model=" submarineactiveNameContrast"
          type="card"
          @tab-click=" submarinehandleClickContrast"
          name="first"
        >
          <el-tab-pane
            label="总体数据"
            name="first"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="contrastData.tableData"
              tooltip-effect="dark"
              :row-class-name="tableRowClassNameOverAll"
              height="730"
              border
              stripe
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in contrastData.tableHead"
                align="center"
                :key="index"
                :width="cloumnWidth(index)"
                :prop="item.prop"
                height="700"
                :type="item.type=='index'?'index':''"
                :label="item.label"
                :formatter="valueFormatter"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="second"
            label="属性数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="third"
            label="通信/数据链数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="fourt"
            label="停靠设施数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="fifth"
            label="航空保障设施数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="sixth"
            label="燃油数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="seventh"
            label="弹药库数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="eighth"
            label="挂架数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="ninth"
            label="推进系统数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="tenth"
            label="传感器/电子战数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="eleventh"
            label="信号特征数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
        </el-tabs>
      </div>

    </el-dialog>
    <el-dialog
      center
      title="地面与兵力装备数据对比"
      :visible.sync=" facilitycontrastDialogVisible"
      top="1%"
      width="70%"
      v-if="facilitycontrastDialogVisible "
      append-to-body
      :close-on-click-modal="false"
    >
      <div>
        <div style="margin-bottom:8px;">
          <el-checkbox v-model="hideTheSame">隐藏相同数据</el-checkbox>
        </div>
        <el-tabs
          v-model=" facilityactiveNameContrast"
          type="card"
          @tab-click=" facilityhandleClickContrast"
          name="first"
        >
          <el-tab-pane
            label="总体数据"
            name="first"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="contrastData.tableData"
              tooltip-effect="dark"
              :row-class-name="tableRowClassNameOverAll"
              height="730"
              border
              stripe
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in contrastData.tableHead"
                align="center"
                :key="index"
                :width="cloumnWidth(index)"
                :prop="item.prop"
                height="700"
                :type="item.type=='index'?'index':''"
                :label="item.label"
                :formatter="valueFormatter"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="second"
            label="通信/数据链数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="third"
            label="停靠设施数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="fourt"
            label="航空保障设施数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="fifth"
            label="燃油数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="sixth"
            label="弹药库数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="seventh"
            label="挂架数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="eighth"
            label="传感器/电子战数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="ninth"
            label="信号特征数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
        </el-tabs>
      </div>

    </el-dialog>
    <el-dialog
      center
      title="卫星装备数据对比"
      :visible.sync="satellitecontrastDialogVisible"
      top="1%"
      width="70%"
      v-if="satellitecontrastDialogVisible "
      append-to-body
      :close-on-click-modal="false"
    >
      <div>
        <div style="margin-bottom:8px;">
          <el-checkbox v-model="hideTheSame">隐藏相同数据</el-checkbox>
        </div>
        <el-tabs
          v-model=" satelliteactiveNameContrast"
          type="card"
          @tab-click=" satellitehandleClickContrast"
          name="first"
        >
          <el-tab-pane
            label="总体数据"
            name="first"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="contrastData.tableData"
              tooltip-effect="dark"
              :row-class-name="tableRowClassNameOverAll"
              height="730"
              border
              stripe
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in contrastData.tableHead"
                align="center"
                :key="index"
                :width="cloumnWidth(index)"
                :prop="item.prop"
                height="700"
                :type="item.type=='index'?'index':''"
                :label="item.label"
                :formatter="valueFormatter"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="second"
            label="通信/数据链数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="third"
            label="传感器/电子战数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="fourt"
            label="信号特征数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
        </el-tabs>
      </div>

    </el-dialog>
    <el-dialog
      center
      title="武器装备数据对比"
      :visible.sync="weaponcontrastDialogVisible"
      top="1%"
      width="70%"
      v-if="weaponcontrastDialogVisible "
      append-to-body
      :close-on-click-modal="false"
    >
      <div>
        <div style="margin-bottom:8px;">
          <el-checkbox v-model="hideTheSame">隐藏相同数据</el-checkbox>
        </div>
        <el-tabs
          v-model=" weaponactiveNameContrast"
          type="card"
          @tab-click=" weaponhandleClickContrast"
          name="first"
        >
          <el-tab-pane
            label="总体数据"
            name="first"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="contrastData.tableData"
              tooltip-effect="dark"
              :row-class-name="tableRowClassNameOverAll"
              height="730"
              border
              stripe
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in contrastData.tableHead"
                align="center"
                :key="index"
                :width="cloumnWidth(index)"
                :prop="item.prop"
                height="700"
                :type="item.type=='index'?'index':''"
                :label="item.label"
                :formatter="valueFormatter"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="second"
            label="属性数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              class="publicbas"
              :row-class-name="tableRowClassName"
              stripe
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="third"
            label="通信/数据链数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="fourt"
            label="武器杀伤性能数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="fifth"
            label="目标指示器 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="sixth"
            label="燃油数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="seventh"
            label="推进系统数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="eighth"
            label="传感器/电子战数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="ninth"
            label="信号特征数据 "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="tenth"
            label="有效目标数据"
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="eleventh"
            label="战斗部数据  "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>
          <el-tab-pane
            name="twelfth"
            label="武器使用规则数据  "
          >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              :data="listOne"
              tooltip-effect="dark"
              height="650"
              :span-method="arraySpanMethod"
              @cell-dblclick="getdetails1"
              append-to-body
              border
              stripe
              class="publicbas"
              :row-class-name="tableRowClassName"
              style="width: 100%; "
            >
              <el-table-column
                v-for="(item, index) in compentList"
                align="center"
                :key="index"
                :type="item.type=='index'?'index':''"
                :prop="item.prop"
                :label="item.label"
                :width="cloumnWidth(index)"
              >
              </el-table-column>
            </el-table>
          </el-tab-pane>


        </el-tabs>
      </div>

    </el-dialog>

    <div v-if="loadingDialogVisible">
      <LoadingPage></LoadingPage>
    </div>

    <!--      //对比数据详情-->
    <el-dialog
      center
      width="70% "
      :title="entityDialogTitle"
      :visible.sync="entityDialogVisible"
      v-if="entityDialogVisible"
      top="1%"
      append-to-body
      :close-on-click-modal="false"
    >
      <!--        <EditPage1 ref="editComponent" :contentList='contentPageObj' style="max-height:710px;" ></EditPage1>-->
      <DetailPage2
        :detailData="contentPageObj"
        style="max-height:650px;"
      ></DetailPage2>
      <div
        slot="footer"
        class="dialog-footer"
        style="border-top:1px solid #eee; padding-top:15px;box-sizing: border-box;"
      >
        <el-button @click="entityDialogVisibleCancel">关 闭</el-button>
      </div>

    </el-dialog>

    <!--      其它数据详情-->
    <!--      //对比数据详情-->
    <el-dialog
      center
      width="50% "
      :title="entityDialogTitleNoGuid"
      :visible.sync="entityDialogVisibleNoGuid"
      v-if="entityDialogVisibleNoGuid"
      top="3%"
      append-to-body
      :close-on-click-modal="false"
    >
      <el-table
        :row-style="{height:'20px'}"
        :cell-style="{padding:'0px'}"
        :data="noGuidTableData"
        tooltip-effect="dark"
        height="450"
        append-to-body
        border
        stripe
        style="width: 100%; "
      >
        <el-table-column
          v-for="(item, headIndex) in noGuidableHead"
          :key="headIndex"
          :prop="item.prop"
          :type="item.type=='index'?'index':''"
          :label="item.label"
          :width="cloumnWidth(headIndex)"
          :formatter="valueFormatter"
        >
        </el-table-column>
      </el-table>

      <div
        slot="footer"
        class="dialog-footer"
        style="padding-top:15px;box-sizing: border-box;"
      >
        <el-button @click="entityDialogVisibleNoGuid=false">关 闭</el-button>
      </div>

    </el-dialog>

    <!--      其它数据详情-->

  </div>
</template>

<script>

import { treeMenu, tableInfo, countryInfo, equipData, equipDoc, equipXml, equipXmlFile, contrastCompent, entityInfo } from '@/api/equip'
import LoadingPage from './LoadingPage'
import EditPage1 from '@/components/common/EditPage1'
import DetailPage2 from './DetailPage2'
import $ from 'jquery'

export default {
  name: 'ManageEquipPage',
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
      // 装备对比框显示控制
      contrastDialogVisible: false,  //飞机
      shipcontrastDialogVisible: false,//水面舰艇
      submarinecontrastDialogVisible: false,//潜艇
      facilitycontrastDialogVisible: false,//地面与兵力
      satellitecontrastDialogVisible: false,//卫星
      weaponcontrastDialogVisible: false,//武器
      contrastData: [],
      // 等待弹框的显示控制
      loadingDialogVisible: false,
      // 默认展开的
      activeItems: [],
      // activeItems:['1', '2', '3', '4', '5', '6']
      activeNameContrast: 'first',
      shipactiveNameContrast: 'first',
      submarineactiveNameContrast: 'first',
      facilityactiveNameContrast: 'first',
      satelliteactiveNameContrast: 'first',
      weaponactiveNameContrast: 'first',
      nowType: '',//用于显示或者隐藏对比数据的弹窗
      contrastCompentType: '', //组件对比类型
      saveParams: [], //用于组件对比
      compentList: [], //对比数据表头
      listTotal: [],//获取六大实体对比数据
      listOne: [],//对比数据---展示数据表格数据
      contrastList: [],//用户获取组件对比传参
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
      copyContentList1: [],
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
      rowlist: {},//用于挂架/传感器
      noGuidTableData: [],//详情信息
      noGuidableHead: [],//详情信息
      entityDialogTitleNoGuid: '', //名称
      entityDialogVisibleNoGuid: false,
      privatisation: '', //筛选
      //设置导入导出权限
      flgName: '',
      setImport: false,
      setExport: false,
      hideTheSame: false //组件对比隐藏相同项（同行）
    }
  },
  created() {
    this.flgName = window.localStorage.getItem('username') //获取当前登录用户；
    //导入导出
    if (window.localStorage.getItem('setType') == '' || window.localStorage.getItem('setType') == null || window.localStorage.getItem('setType') == 0) {
      this.setImport = false
      this.setExport = false
    }
    if (window.localStorage.getItem('setType') == 1) {
      this.setImport = true
      this.setExport = false
    }
    if (window.localStorage.getItem('setType') == 2) {
      this.setImport = false
      this.setExport = true
    }
    if (window.localStorage.getItem('setType') == 3) {
      this.setImport = true
      this.setExport = true
    }

  },

  mounted() {
    // 加载国家下拉框数据
    this.loadCountryOptions()
    // this.setColSpan();
    // this.$nextTick(()=>{
    //   let box =document.getElementsByClassName("publicbas");
    //   for(let i = 0; i < box.length; i++){
    //     this.spanHead(box[i] ,this.getPorsiont());
    //   }
    // })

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
    //表格复选框选中事件
    handleSelectionChange(selection, row) {
      // 每次选中时，把左边树节点的类别拼接到选中数据中
      let currentNodeType = this.$refs.entityTree.getCurrentNode().entitytype.toLowerCase()
      row['entitytype'] = currentNodeType
      let deleted = this.selectedGuids.includes(row.guid)

      if (!deleted) {
        // 勾选一条实体数据的情况
        // 把新选中数据加进来
        this.multipleSelection.push(row)
        this.selectedGuids.push(row.guid)
        if (currentNodeType === 'aircraft') {
          this.treeTableData.aircraft.push(row)
        } else if (currentNodeType === 'ship') {
          this.treeTableData.ship.push(row)
        } else if (currentNodeType === 'submarine') {
          this.treeTableData.submarine.push(row)
        } else if (currentNodeType === 'facility') {
          this.treeTableData.facility.push(row)
        } else if (currentNodeType === 'satellite') {
          this.treeTableData.satellite.push(row)
        } else if (currentNodeType === 'weapon') {
          this.treeTableData.weapon.push(row)
        }

        //控制展示框  显示与隐藏
        if (this.treeTableData.aircraft.length == '1') {
          this.activeItems.push('1')
        }
        if (this.treeTableData.ship.length == '1') {
          this.activeItems.push('2')
        }
        if (this.treeTableData.submarine.length == '1') {
          this.activeItems.push('3')
        }
        if (this.treeTableData.facility.length == '1') {
          this.activeItems.push('4')
        }
        if (this.treeTableData.satellite.length == '1') {
          this.activeItems.push('5')
        }
        if (this.treeTableData.weapon.length == '1') {
          this.activeItems.push('6')
        }

      } else {
        // 用户取消勾选的情况
        // 从选中集合中删除
        this.selectedGuids.splice(this.selectedGuids.indexOf(row.guid), 1)

        let selections = this.multipleSelection
        for (var i = 0; i < selections.length; i++) {
          if (this.objIsEqual(selections[i], row)) {
            // 相同则在选中数据中删除该条数据
            this.multipleSelection.splice(i, 1)
          }
        }
        //控制展示框  显示与隐藏
        if (this.treeTableData.aircraft.length - 1 == '0') {
          this.activeItems.splice(this.activeItems.indexOf('1'), 1)
        }
        if (this.treeTableData.ship.length - 1 == '0') {
          this.activeItems.splice(this.activeItems.indexOf('2'), 1)
        }
        if (this.treeTableData.submarine.length - 1 == '0') {
          this.activeItems.splice(this.activeItems.indexOf('3'), 1)
        }
        if (this.treeTableData.facility.length - 1 == '0') {
          this.activeItems.splice(this.activeItems.indexOf('4'), 1)
        }
        if (this.treeTableData.satellite.length - 1 == '0') {
          this.activeItems.splice(this.activeItems.indexOf('5'), 1)
        }
        if (this.treeTableData.weapon.length - 1 == '0') {
          this.activeItems.splice(this.activeItems.indexOf('6'), 1)
        }
        let treeData = this.treeTableData
        let props = Object.keys(treeData)
        for (var i = 0; i < props.length; i++) {
          let eachData = treeData[props[i]]
          for (var j = 0; j < eachData.length; j++) {
            if (this.objIsEqual(eachData[j], row)) {
              eachData.splice(j, 1)
            }
          }
        }
      }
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
      countryInfo(data)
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
    // 20200703 邓康欣 清除选中，删除操作
    clearSelect(type, row) {

      let selections = this.multipleSelection
      for (var i = 0; i < selections.length; i++) {
        if (this.objIsEqual(selections[i], row)) {
          // 相同则在选中数据中删除该条数据
          this.multipleSelection.splice(i, 1)
        }
      }

      let treeData = this.treeTableData[type]
      for (var j = 0; j < treeData.length; j++) {
        if (this.objIsEqual(treeData[j], row)) {
          treeData.splice(j, 1)
        }
      }

      // 取消上半部分表格中的复选框选中效果
      this.selectedGuids.splice(this.selectedGuids.indexOf(row.guid), 1)
      this.$refs.entityTable.toggleRowSelection(row, false)
      if (this.treeTableData[type].length == '0') {
        if (type == 'aircraft') {
          this.activeItems.splice(this.activeItems.indexOf('1'), 1)
        }
        if (type == 'ship') {
          this.activeItems.splice(this.activeItems.indexOf('2'), 1)
        }
        if (type == 'submarine') {
          this.activeItems.splice(this.activeItems.indexOf('3'), 1)
        }
        if (type == 'facility') {
          this.activeItems.splice(this.activeItems.indexOf('4'), 1)
        }
        if (type == 'satellite') {
          this.activeItems.splice(this.activeItems.indexOf('5'), 1)
        }
        if (type == 'weapon') {
          this.activeItems.splice(this.activeItems.indexOf('6'), 1)
        }

      }

    },
    // 20200703 邓康欣 装备数据对比
    contrastEntity() {
      let _this = this
      this.hideTheSame = false  //组件对比相同数据隐藏
      let selections = this.multipleSelection
      if (selections.length < 2) {
        _this.$message.warning('请选择至少两个装备进行对比')
      } else {
        let type = selections[0].entitytype
        for (var i = 1; i < selections.length; i++) {
          if (selections[i].entitytype != type) {
            _this.$message.error('该功能只能支持同类型的装备进行对比')
            return
          }
        }
        let data = new Array()
        selections.forEach(each => {
          let mData = {}
          mData.entitytype = each.entitytype
          mData.guid = each.guid
          data.push(mData)
        })
        this.nowType = selections[0].entitytype
        this.contrastCompentType = selections[0].entitytype
        let params = new URLSearchParams()
        params.append('data', JSON.stringify(data))
        this.saveParams = params //保存数据用于组件对比
        equipData(params)
          .then(res => {
            if (res.code == 200) {
              this.contrastData = res.obj
              if (this.contrastCompentType == 'aircraft') {
                this.activeNameContrast = 'first'
                this.contrastDialogVisible = true
              }
              if (this.contrastCompentType == 'ship') {
                this.shipcontrastDialogVisible = true
                this.shipactiveNameContrast = 'first'
              }
              if (this.contrastCompentType == 'submarine') {
                this.submarinecontrastDialogVisible = true
                this.submarineactiveNameContrast = 'first'
              }
              if (this.contrastCompentType == 'facility') {
                this.facilitycontrastDialogVisible = true
                this.facilityactiveNameContrast = 'first'
              }
              if (this.contrastCompentType == 'satellite') {
                this.satellitecontrastDialogVisible = true
                this.satelliteactiveNameContrast = 'first'
              }
              if (this.contrastCompentType == 'weapon') {
                this.weaponcontrastDialogVisible = true
                this.weaponactiveNameContrast = 'first'
              }
              this.getcontrastCompentNow()

            } else {
              _this.$message.error(res.message)
            }
          })
          .catch(error => {
            _this.$message.error(error.toString())
          })
      }
    },
    // 20200703 邓康欣 导出装备数据word文档
    exportDoc() {
      let _this = this
      let selections = this.multipleSelection
      if (selections.length == 0) {
        this.$message.warning('请选择需要导出的数据')
      } else {
        let data = new Array()
        selections.forEach(each => {
          let mData = {}
          mData.entitytype = each.entitytype
          mData.guid = each.guid
          data.push(mData)
        })
        this.loadingDialogVisible = true

        let params = new URLSearchParams()
        params.append('data', JSON.stringify(data))
        equipDoc(params)
          .then(res => {
            this.loadingDialogVisible = false
            let blob = new Blob([res], {
              type: 'application/msword'
            })
            let blobUrl = window.URL.createObjectURL(blob)
            let a = document.createElement('a')
            a.style.display = 'none'
            a.download = 'EquipmentData.doc'
            a.href = blobUrl
            a.click()
            a.remove()
          })
          .catch(error => {
            // _this.$message.error(error.toString());
            _this.$message.error('下载失败')
          })
      }
    },
    // 20200704 邓康欣 导入想定xml文件
    importXmlFile(e) {
      var files = e.target.files
      let params = new FormData()
      for (let eachFile of files) {
        params.append('uploadFile', eachFile)
      }
      this.loadingDialogVisible = true
      equipXml(params)
        .then(res => {
          this.loadingDialogVisible = false
          let blob = new Blob([res], {
            type: 'application/msword'
          })
          let blobUrl = window.URL.createObjectURL(blob)
          let a = document.createElement('a')
          a.style.display = 'none'
          a.download = 'EquipmentData.doc'
          a.href = blobUrl
          a.click()
          a.remove()
        })
        .catch(error => {
          this.$message.error(error.toString())
        })
    },
    // 20200704 邓康欣 触发导入文件的input
    triggerImportInput() {
      $('#importXmlFile').click()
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
        if (o1[propName] !== o2[propName]) {
          return false
        }
      }
      return true
    },
    //20210316 基础数据导出
    exportXml() {
      let _this = this
      let selections = this.multipleSelection
      this.$message.info('导出不含图片数据')
      if (selections.length == 0) {
        this.$message.warning('请选择需要导出的数据')
      } else {
        let data = new Array()
        selections.forEach(each => {
          let mData = {}
          if (each.entitytype == 'aircraft') {
            mData.group = '飞机'
          } else if (each.entitytype == 'ship') {
            mData.group = '水面舰艇'
          } else if (each.entitytype == 'submarine') {
            mData.group = '潜艇'
          } else if (each.entitytype == 'satellite') {
            mData.group = '卫星'
          } else if (each.entitytype == 'weapon') {
            mData.group = '武器'
          } else if (each.entitytype == 'facility') {
            mData.group = '地面兵力与设施'
          }
          mData.guid = each.guid
          mData.id = each.id
          mData.name = each.name
          mData.value = each.name
          data.push(mData)
        })
        this.loadingDialogVisible = true

        let params = new URLSearchParams()
        params.append('data', JSON.stringify(data))
        equipXmlFile(params)
          .then(res => {
            this.loadingDialogVisible = false
            let blob = new Blob([res], {
              type: 'application/xml'
            })
            let blobUrl = window.URL.createObjectURL(blob)
            let a = document.createElement('a')
            a.style.display = 'none'
            a.download = 'EquipmentData.xml'
            a.href = blobUrl
            a.click()
            a.remove()
          })
          .catch(error => {
            _this.$message.error(error.toString())
          })
      }
    },
    //控制列表的宽度
    cloumnWidth(index) {
      if (index == 0) {
        return 70
      }
    },
    //数据详情对比----飞机
    handleClickContrast(tab, event) {
      if (tab.name == 'second') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].codes[1], this.listTotal[1].codes[0], '属性数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'third') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].comms[1], this.listTotal[1].comms[0], '通信/数据链数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fourt') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].facilities[1], this.listTotal[1].facilities[0], '航空保障设施数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fifth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].fuel[1], this.listTotal[1].fuel[0], '燃油数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'sixth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].loadouts[1], this.listTotal[1].loadouts[0], '挂载方案数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'seventh') {
        this.listOne = []
        this.planeDataNew1(this.listTotal[0].tableHead, this.listTotal[1].mount[1], this.listTotal[1].mount[0], '挂架数据', this.listTotal[1].mount[2])
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'eighth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].propulsion[1], this.listTotal[1].propulsion[0], '推进系统数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'ninth') {
        this.listOne = []
        this.planeDataNew1(this.listTotal[0].tableHead, this.listTotal[1].sensors[1], this.listTotal[1].sensors[0], '传感器/电子战数据', this.listTotal[1].sensors[2])
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'tenth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].signatures[1], this.listTotal[1].signatures[0], '信号特征数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'eleventh') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].targets[1], this.listTotal[1].targets[0], '有效目标数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'twelfth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].warheads[1], this.listTotal[1].warheads[0], '战斗部数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }

    },
    //水面舰艇---数据详情对比
    shiphandleClickContrast(tab, event) {
      if (tab.name == 'second') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].codes[1], this.listTotal[1].codes[0], '属性数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'third') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].comms[1], this.listTotal[1].comms[0], '通信/数据链数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fourt') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].docking[1], this.listTotal[1].docking[0], '停靠设施')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fifth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].facilities[1], this.listTotal[1].facilities[0], '航空保障设施数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'sixth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].fuel[1], this.listTotal[1].fuel[0], '燃油数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'seventh') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].magazines[1], this.listTotal[1].magazines[0], '弹药库数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'eighth') {
        this.listOne = []
        this.planeDataNew1(this.listTotal[0].tableHead, this.listTotal[1].mount[1], this.listTotal[1].mount[0], '挂架数据', this.listTotal[1].mount[2])
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'ninth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].propulsion[1], this.listTotal[1].propulsion[0], '推进系统数据 ')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'tenth') {
        this.listOne = []
        this.planeDataNew1(this.listTotal[0].tableHead, this.listTotal[1].sensors[1], this.listTotal[1].sensors[0], '传感器/电子战数据', this.listTotal[1].sensors[2])
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'eleventh') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].signatures[1], this.listTotal[1].signatures[0], '信号特征数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }

    },
    //潜艇---组件对比详情
    submarinehandleClickContrast(tab, event) {
      if (tab.name == 'second') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].codes[1], this.listTotal[1].codes[0], '属性数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'third') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].comms[1], this.listTotal[1].comms[0], '通信/数据链数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fourt') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].docking[1], this.listTotal[1].docking[0], '停靠设施数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fifth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].facilities[1], this.listTotal[1].facilities[0], '航空保障设施数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'sixth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].fuel[1], this.listTotal[1].fuel[0], '燃油数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'seventh') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].magazines[1], this.listTotal[1].magazines[0], '弹药库数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'eighth') {
        this.listOne = []
        this.planeDataNew1(this.listTotal[0].tableHead, this.listTotal[1].mount[1], this.listTotal[1].mount[0], '挂架数据', this.listTotal[1].mount[2])
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'ninth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].propulsion[1], this.listTotal[1].propulsion[0], '推进系统数据 ')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'tenth') {
        this.listOne = []
        this.planeDataNew1(this.listTotal[0].tableHead, this.listTotal[1].sensors[1], this.listTotal[1].sensors[0], '传感器/电子战数据', this.listTotal[1].sensors[2])
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'eleventh') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].signatures[1], this.listTotal[1].signatures[0], '信号特征数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }

    },
    //地面与兵力
    facilityhandleClickContrast(tab, event) {
      if (tab.name == 'second') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].comms[1], this.listTotal[1].comms[0], '通信/数据链数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'third') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].docking[1], this.listTotal[1].docking[0], '停靠设施数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fourt') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].facilities[1], this.listTotal[1].facilities[0], '航空保障设施数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fifth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].fuel[1], this.listTotal[1].fuel[0], '燃油数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'sixth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].magazines[1], this.listTotal[1].magazines[0], '弹药库数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'seventh') {
        this.listOne = []
        this.planeDataNew1(this.listTotal[0].tableHead, this.listTotal[1].mount[1], this.listTotal[1].mount[0], '挂架数据', this.listTotal[1].mount[2])
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'eighth') {
        this.listOne = []
        this.planeDataNew1(this.listTotal[0].tableHead, this.listTotal[1].sensors[1], this.listTotal[1].sensors[0], '传感器/电子战数据', this.listTotal[1].sensors[2])
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'ninth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].signatures[1], this.listTotal[1].signatures[0], '信号特征数据 ')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }

    },
    //卫星
    satellitehandleClickContrast(tab, event) {
      if (tab.name == 'second') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].comms[1], this.listTotal[1].comms[0], '通信/数据链数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'third') {
        this.listOne = []
        this.planeDataNew1(this.listTotal[0].tableHead, this.listTotal[1].sensors[1], this.listTotal[1].sensors[0], '传感器/电子战数据', this.listTotal[1].sensors[2])
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fourt') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].signatures[1], this.listTotal[1].signatures[0], '信号特征数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
    },
    //武器
    weaponhandleClickContrast(tab, event) {
      if (tab.name == 'second') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].codes[1], this.listTotal[1].codes[0], '属性数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'third') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].comms[1], this.listTotal[1].comms[0], '通信/数据链数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fourt') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].damageability[1], this.listTotal[1].damageability[0], '武器杀伤性能数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'fifth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].directors[1], this.listTotal[1].directors[0], '目标指示器')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'sixth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].fuel[1], this.listTotal[1].fuel[0], '燃油数据')
      }
      if (tab.name == 'seventh') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].propulsion[1], this.listTotal[1].propulsion[0], '推进系统数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'eighth') {
        this.listOne = []
        this.planeDataNew1(this.listTotal[0].tableHead, this.listTotal[1].sensors[1], this.listTotal[1].sensors[0], '传感器/电子战数据', this.listTotal[1].sensors[2])
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'ninth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].signatures[1], this.listTotal[1].signatures[0], '信号特征数据 ')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'tenth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].targets[1], this.listTotal[1].targets[0], '有效目标数据')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'eleventh') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].warheads[1], this.listTotal[1].warheads[0], '战斗部数据 ')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
      if (tab.name == 'twelfth') {
        this.listOne = []
        this.planeDataNew(this.listTotal[0].tableHead, this.listTotal[1].weaponWra[1], this.listTotal[1].weaponWra[0], '武器使用规则数据 ')
        this.$nextTick(() => {
          let box = document.getElementsByClassName('publicbas')
          for (let i = 0; i < box.length; i++) {
            this.spanHead(box[i], this.getPorsiont())
          }
        })
      }
    },

    //排序
    numSort(a, b) {
      return b - a
    },
    //组件对比
    getcontrastCompentNow() {
      contrastCompent(this.saveParams).then((res) => {
        this.listTotal = res.obj
      })
    },
    // 2023/6/1===修改
    planeDataNew(val1, val2, val3, val4) {
      let data = val1
      data = data.filter((item) => item.label != '属性') //删除属性表头
      let data1 = []
      data.forEach((item1, index) => {
        if (item1.label != '序号') {
          data1.push(item1)
          data1.splice(index * 2, 0, { 'label': item1.label, 'prop': item1.prop + 'A' })
        } else {
          data1.push(item1)
        }
      })
      this.contrastList = val2 //主要用于详情获取参数使用
      this.compentList = data1  //表头数据

      //表数据
      let list1 = val3
      let num = []
      let maxNum = ''
      let newArr = []
      let table = ''
      for (var p in list1) {
        if (p == 'table') {
          table = list1[p]
        }
        if (typeof (list1[p]) == 'object') {
          num.push(list1[p].length)
          let obj1 = {}
          obj1[p] = list1[p]
          for (let j in obj1) {
            newArr.push({ nums: j, val: obj1[j] }, { name: j + 'A', val: obj1[j] })
            // newArr.push({names:j,val:obj1[j]})
          }
        }
      }

      maxNum = num.sort(this.numSort)[0]  //最多循环次数
      let arr2 = []
      newArr.map((item, index) => {
        if (maxNum > 0) {
          for (let i = 0; i < maxNum; i++) {
            arr2[i] = arr2[i] || {}
            // arr2[i][item.names]= item.val[i]|| ""
            if (item.val[i] == null || item.val[i] === undefined) {
              arr2[i][item.name] = ''
              arr2[i][item.nums] = ''
            } else {
              arr2[i][item.nums] = item.val[i].substr(0, item.val[i].indexOf('-'))
              arr2[i][item.name] = item.val[i].substr(item.val[i].indexOf('-') + 1)
            }
            // arr2[i].fieldname='DBID';
            arr2[i].table = table
            arr2[i].name = val4
          }
        }
      })
      this.listOne = arr2
    },
    //数据处理===原来方法
    planeData(val1, val2, val3, val4) {
      let data = val1
      data = data.filter((item) => item.label != '属性') //删除属性表头
      let data1 = []
      data.forEach((item1, index) => {
        if (item1.label != '序号') {
          data1.push(item1)
          data1.splice(index * 2, 0, { 'label': item1.label, 'prop': item1.prop + 'A' })
        } else {
          data1.push(item1)
        }
      })

      // console.log(data)
      this.contrastList = val2 //主要用于详情获取参数使用
      // data=data.concat({
      //   prop: 'table', label: 'table'
      // })
      this.compentList = data1  //表头数据
      //表数据
      let list1 = val3
      let num = []
      let maxNum = ''
      let newArr = []
      let table = ''
      for (var p in list1) {
        if (p == 'table') {
          table = list1[p]
        }
        if (typeof (list1[p]) == 'object') {
          num.push(list1[p].length)
          let obj1 = {}
          obj1[p] = list1[p]
          for (let j in obj1) {
            newArr.push({ nums: j, val: obj1[j] }, { name: j + 'A', val: obj1[j] })
            // newArr.push({names:j,val:obj1[j]})
          }
        }
      }

      maxNum = num.sort(this.numSort)[0]  //最多循环次数
      let arr2 = []
      newArr.map((item, index) => {
        if (maxNum > 0) {
          for (let i = 0; i < maxNum; i++) {
            arr2[i] = arr2[i] || {}
            // arr2[i][item.names]= item.val[i]|| ""
            if (item.val[i] === undefined) {
              arr2[i][item.name] = ''
              arr2[i][item.nums] = ''
            } else {
              arr2[i][item.nums] = item.val[i].substr(0, item.val[i].indexOf('-'))
              arr2[i][item.name] = item.val[i].substr(item.val[i].indexOf('-') + 1)
            }
            // arr2[i].fieldname='DBID';
            arr2[i].table = table
            arr2[i].name = val4
          }
        }
      })

      this.listOne = arr2
    },
    //只处理挂架/传感器===2023/6/2 修改
    planeDataNew1(val1, val2, val3, val4, val5) {
      let data = val1
      data = data.filter((item) => item.label != '属性') //删除属性表头
      let data1 = []
      data.forEach((item1, index) => {
        if (item1.label != '序号') {
          data1.push(item1)
          data1.splice(index * 2, 0, { 'label': item1.label, 'prop': item1.prop + 'A' })
        } else {
          data1.push(item1)
        }
      })

      this.contrastList = val2 //主要用于详情获取参数使用
      // data=data.concat({
      //   prop: 'table', label: 'table'
      // })
      this.compentList = data1  //表头数据
      //表数据
      let list1 = val3
      let list2 = val5
      let num = []
      let maxNum = ''
      let newArr = []
      let table = ''
      for (var p in list1) {
        if (p == 'table') {
          table = list1[p]
        }
        if (typeof (list1[p]) == 'object') {
          num.push(list1[p].length)
          let obj1 = {}
          obj1[p] = list1[p]
          for (let j in obj1) {
            newArr.push({ nums: j, val2: obj1[j] }, { name: j + 'A', val2: obj1[j] })
            // newArr.push({name:j,val:obj1[j]})
          }
        }
      }

      newArr.forEach((item2) => {
        for (let p in list2) {
          if (item2.name == p) {
            // console.log(list2[p])
            item2.val1 = list2[p]
            item2.num = ''
          }
        }
      })
      maxNum = num.sort(this.numSort)[0]  //最多循环次数
      let arr2 = []
      newArr.map((item) => {
        // console.log(item)
        if (maxNum > 0) {
          for (let i = 0; i < maxNum; i++) {
            arr2[i] = arr2[i] || {}
            if (item.val2[i] == null || item.val2[i] === undefined) {
              arr2[i][item.name] = ''
              arr2[i][item.nums] = ''
            } else {
              arr2[i][item.name] = item.val2[i].substr(item.val2[i].indexOf('-') + 1)
              arr2[i][item.nums] = item.val2[i].substr(0, item.val2[i].indexOf('-'))
            }
            // arr2[i].fieldname='DBID';
            arr2[i].table = table
            arr2[i].name = val4
            //主要是用于传感器和挂架图表【判断
            arr2[i].arr = arr2[i].arr || []
            arr2[i].arr.push(item.val2[i])
          }
        }
      })
      this.listOne = arr2
    },
    //点击表格获取详情数据---有详情
    getdetails(row, column, cell, event) {
      let tableProperty = column.property
      if (column.property == 'fieldname') {
        return
      }
      if (column.property == 'table') {
        return
      }
      if (column.property.indexOf('A') != '-1') {
        return
      }
      if (cell.innerText == '' || cell.innerText == null) {
        return
      }
      // text=cell.innerText;//获取选中的文本
      let key = ''
      key = column.property //列的属性
      let tableName = row.table
      let text = row[key]//选中表格内容
      //便利数组，获取相对应的key
      let contrastNum = ''
      for (let t in row) {
        if (t == 'arr') {
          row.arr.forEach((item1) => {
            for (var j in item1) {
              if (text == j) {
                contrastNum = item1[j]
              }
            }
          })
        }
      }
      let titleName = row.name
      let arr = []
      // console.log(this.contrastList,'11')
      for (let j in this.contrastList) {
        if (j == key) {
          arr = this.contrastList[j]
        }
      }
      let guid = ''

      // console.log(arr,'22')
      // arr.forEach((item)=>{
      //   console.log(item,'33');
      //   if(item.indexOf(text)!=-1){
      //     guid=item
      //   }
      // })
      this.rowlist = {}  //用于挂架/传感器图表数据
      //转换首字母大写并转换
      let characters = [...this.contrastCompentType]
      characters[0] = characters[0].toLocaleUpperCase()
      this.contrastCompentType = characters.join('')
      //获取带有图表数据
      // console.log(tableProperty,'99999处理数据以后的')
      let newParams1 = new URLSearchParams()
      newParams1.append('guid', tableProperty)
      newParams1.append('tableName', 'data' + this.contrastCompentType)
      newParams1.append('componentNumber', '-1')
      entityInfo(newParams1).then((res) => {
        let list = res.obj.filter(item2 => item2.tableName.trim() == titleName.trim())
        let Arr = []
        list.forEach((item) => {
          if (item.tableName == '传感器/电子战数据' || item.tableName == '挂架数据') {
            item.tableData.forEach((item1) => {
              if (item1.componentid == text) {
                guid = item1.componentguid
                Arr.push(item1)
              }
            })
          } else {
            let getguid = item.tableData.filter(item3 => item3.componentid == text)
            guid = getguid[0].componentguid
          }
        })
        if (Arr.length > 1) {
          Arr.forEach((item2) => {
            if (item2.componentnumber == contrastNum) {
              this.rowlist = item2
            }
          })
        } else {
          this.rowlist = Arr[0]
        }
      })
      //--请求详情数据
      setTimeout(() => {
        let detailData = {
          'tableHead': [{ 'label': '序号', 'type': 'index' },
            { 'prop': 'fieldname', 'label': '属性' },
            { 'prop': 'value', 'label': '值' }]
        }
        let lowerCaseTableType = tableName.toLowerCase()

        this.componentDetailData['componentType'] = tableName.toLowerCase()
        this.contentPageObj.componentType = tableName.toLowerCase()

        //获取详情接口
        let newParams = new URLSearchParams()
        newParams.append('guid', guid)
        newParams.append('tableName', tableName)
        newParams.append('componentNumber', '-1')
        entityInfo(newParams).then((res) => {
          if (res.code == '200') {
            let list = res.obj
            this.contentPageObj.tableList = list
            this.entityDialogVisible = true
            this.entityDialogTitle = titleName + '详情'
            // 对于含角度设置的组件情况
            if ((lowerCaseTableType.indexOf('sensor') != -1 || lowerCaseTableType.indexOf('mount') != -1 || lowerCaseTableType == 'datamountdirectors')) {
              // 这些类的组件有相关角度的显示
              if (lowerCaseTableType.indexOf('mount') != -1) {
                // 挂架只有探测相关角度
                let detectValue = this.detectValue
                detectValue.forEach(eachValue => {
                  let value = this.rowlist[eachValue.name.toLowerCase()]
                  if (typeof value != 'undefined') {
                    // 排除row中不存在该列值的情况，那种情况不做处理
                    if (value === true || value === 1) {
                      eachValue.itemStyle.color = '#00C1B3'
                    } else {
                      eachValue.itemStyle.color = '#848b99'
                    }
                  }
                })
                this.contentPageObj.mountDetectValue = detectValue
              } else {
                // 探测、跟踪的方位、俯仰角度设置
                // 探测方位角
                let detectValue = this.detectValue
                detectValue.forEach(eachValue => {
                  let value = this.rowlist[eachValue.name.toLowerCase()]
                  if (typeof value != 'undefined') {
                    if (value === true || value === 1) {
                      eachValue.itemStyle.color = '#00C1B3'
                    } else {
                      eachValue.itemStyle.color = '#848b99'
                    }
                  }
                })
                this.contentPageObj.detectValue = detectValue
                // 探测俯仰角
                let dPAValue = this.dPAValue
                dPAValue.forEach(eachValue => {
                  let value = this.rowlist[eachValue.name.toLowerCase()]
                  if (typeof value != 'undefined') {
                    if (value === true || value === 1) {
                      eachValue.itemStyle.color = '#00C1B3'
                    } else {
                      eachValue.itemStyle.color = '#848b99'
                    }
                  }
                })
                this.contentPageObj.dPAValue = dPAValue
                // 跟踪方位角
                let trackValue = this.trackValue
                trackValue.forEach(eachValue => {
                  let value = this.rowlist[eachValue.name.toLowerCase()]
                  if (typeof value != 'undefined') {
                    if (value === true || value === 1) {
                      eachValue.itemStyle.color = '#00C1B3'
                    } else {
                      eachValue.itemStyle.color = '#848b99'
                    }
                  }
                })
                this.contentPageObj.trackValue = trackValue
                // 跟踪俯仰角
                let tPAValue = this.tPAValue
                tPAValue.forEach(eachValue => {
                  let value = this.rowlist[eachValue.name.toLowerCase()]
                  if (typeof value != 'undefined') {
                    if (value === true || value === 1) {
                      eachValue.itemStyle.color = '#00C1B3'
                    } else {
                      eachValue.itemStyle.color = '#848b99'
                    }
                  }
                })
                this.contentPageObj.tPAValue = tPAValue
              }

            } else {
              detailData = null
            }
            return detailData

          } else {
            this.$message.error(res.message)
          }
        }).catch(error => {
          this.$message.error(error.toString())
        })

      }, 500)
    },
    //点击表格获取详情数据  ---没有详情
    getdetails1(row, column, cell, event) {
      let tableProperty = column.property
      if (column.property == 'fieldname') {
        return
      }
      if (column.property == 'table') {
        return
      }
      if (column.property.indexOf('A') != '-1') {
        return
      }
      if (cell.innerText == '' || cell.innerText == null) {
        return
      }
      // text=cell.innerText;//获取选中的文本
      let key = ''
      key = column.property //列的属性
      let tableName = row.table
      let text = row[key]//选中表格内容
      //便利数组，获取相对应的key
      let contrastNum = ''
      for (let t in row) {
        if (t == 'arr') {
          row.arr.forEach((item1) => {
            for (var j in item1) {
              if (text == j) {
                contrastNum = item1[j]
              }
            }
          })
        }
      }
      let titleName = row.name
      let arr = []
      for (let j in this.contrastList) {
        if (j.trim() == key.trim()) {
          let list = this.contrastList[j]
          list.forEach((item) => {
            if (item != null) {
              arr.push(item)
            }
          })
        }
      }
      let guid = ''
      arr.forEach((item) => {
        if (item.indexOf(text) != -1) {
          guid = item
        }
      })
      let characters = [...this.contrastCompentType]
      characters[0] = characters[0].toLocaleUpperCase()
      this.contrastCompentType = characters.join('')
      //获取带有总数据
      let newParams1 = new URLSearchParams()
      newParams1.append('guid', tableProperty)
      newParams1.append('tableName', 'data' + this.contrastCompentType)
      newParams1.append('componentNumber', '-1')
      entityInfo(newParams1).then((res) => {
        this.noGuidableHead = []
        this.noGuidTableData = []
        this.entityDialogVisibleNoGuid = true
        this.entityDialogTitleNoGuid = ''
        let list = res.obj.filter(item => item.tableName != '总体数据')
        list.forEach((item) => {
          if (item.tableType == tableName) {
            if (item.tableName == '属性数据' || item.tableName == '有效目标数据' || item.tableName == '武器使用规则数据') {
              this.entityDialogTitleNoGuid = item.tableName + '详情'
              this.noGuidableHead = item.tableHead
              item.tableData.forEach((item1) => {
                if (item1.codeidid == text) {
                  this.noGuidTableData.push(item1)
                }
              })
            } else if (item.tableName == '信号特征数据') {
              this.entityDialogTitleNoGuid = '信号特征数据详情'
              this.noGuidableHead = item.tableHead
              item.tableData.forEach((item1) => {
                if (item1.typeid == text) {
                  this.noGuidTableData.push(item1)
                }
              })

            } else if (item.tableName == '武器杀伤性能数据') {
              this.entityDialogTitleNoGuid = '武器杀伤性能数据详情'
              this.noGuidableHead = item.tableHead
              item.tableData.forEach((item1) => {
                if (item1.id == text) {
                  this.noGuidTableData.push(item1)
                }
              })

            } else {
              this.noGuidableHead = item.tableHead
              item.tableData.forEach((item1) => {
                this.entityDialogTitleNoGuid = item.tableName + '详情'
                if (item1.componentid == text) {
                  this.noGuidTableData.push(item1)
                }
              })
            }

          }
        })
      })

    },

    entityDialogVisibleCancel() {
      this.entityDialogVisible = false  //组件对比详情
    },

    //合并lie
    arraySpanMethod1({ row, column, rowIndex, columnIndex }) {

    },
    arraySpanMethod({ row, column, rowIndex, columnIndex }) {

      // console.log(row[0],columnIndex)
      //  new Set(Object.values(row)).size == 1;  //判断一行数据属性值是否 相等
      //   let flg=undefined;
      //     for( let i in row){
      //       if(i.indexOf('A')== "-1"){
      //         flg= new Set(Object.values(row)).size == 1;  //判断一行数据属性值是否 相等
      //       }
      //     }
      //
      //     if(flg==true){
      //       return "red";
      //     }
    },
    //合并表头--测试
    setColSpan() {
      var x = document.getElementsByClassName('el-table__header')[0].rows[0].cells //获取表头数据
      x[1].colSpan = 2 //将第二列表头单元格的colSpan 设为2
      x[2].style.display = 'none'  //将第三列的表头单元格设置维display :none;

    },
    //获取重复label的位置，长度
    getPorsiont() {
      let arr = this.compentList //表头数据
      for (let i = 1; i < arr.length; i++) {
        if (arr[i].label == arr[i - 1].label) {
          arr[i].startIndex = i - 1 //标记当前label开始的位置；
          arr[i].sameLength = 2  //标记至当前条目，该label 的相同的长度
          if (arr[i - 1].startIndex) {
            arr[i].startIndex = arr[i - 1].startIndex //更新当前条目的startIndex
            arr[i].sameLength = arr[i - 1].sameLength + 1 //
            delete arr[i - 1].startIndex
            delete arr[i - 1].sameLength
          }
        }
      }
      return arr
    },
    //合并表头
    spanHead(dom, arr) {
      var cells = dom.getElementsByClassName('el-table__header')[0].rows[0].cells
      arr.map((item) => {
        if (item.startIndex) {
          cells[item.startIndex].colSpan = item.sameLength //合并
          for (let i = 1; i < item.sameLength; i++) {
            cells[item.startIndex + i].style.display = 'none'
          }
        }
      })
    },
    //给行添加颜色
    tableRowClassName(row, column, rowIndex, columnIndex) {
      let obj = JSON.parse(JSON.stringify(row.row))
      let list = []
      var reg = /^[0-9]+.?[0-9]*$/
      for (let i in obj) {
        if (reg.test(obj[i])) {
          list.push(obj[i])
        }
        if (obj[i] == '') {
          list.push('')
        }
      }
      if (new Set(Object.values(list)).size == 1) {
        if (this.hideTheSame == false) {
          return 'publicstyle'
        } else {
          return 'publicstyle1'
        }
      } else {
        return 'otherstyle'
      }
    },
    tableRowClassNameOverAll(row, column, rowIndex, columnIndex) {
      let obj = JSON.parse(JSON.stringify(row.row))
      let list = []
      var reg = /^[0-9]+.?[0-9]*$/
      for (let i in obj) {
        // if(reg.test(obj[i]) ){
        //     list.push(obj[i] )
        // }
        if (obj[i] == '') {
          list.push('')
        } else {
          list.push(obj[i])
        }
      }
      let list1 = []
      list1 = list.splice(1, list.length - 1)
      if (new Set(Object.values(list1)).size == 1) {
        if (this.hideTheSame == false) {
          return 'publicstyle'
        } else {
          return 'publicstyle1'
        }
      } else {
        return 'otherstyle'
      }
    },
    //赛选
    privatisationBt() {
      this.getTableInfo(this.EntityTypeCode, this.nodeGuid, 1, 10)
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
