<template>
  <div>
        <span v-if="componentType.match(/^\w*sensors$/) || componentType=='datamountdirectors'">
            <span style="font-size: 16px">范围标注</span>
            <div style="border:1px dashed #cccccc;padding: 1% 0%">
                <div style="height: 200px;margin-left: 15%">
                    <div style="width: 100%">
                        <el-checkbox
                          @change="checkAllAzimuth1"
                          :value="azimuth1Value"
                          style="margin-left: 5%"
                        >全选 / 全不选</el-checkbox>
                        <el-checkbox
                          @change="checkAllAzimuth2"
                          :value="azimuth2Value"
                          style="margin-left: 30%"
                        >全选 / 全不选</el-checkbox>
                    </div>
                    <div
                      id="azimuth1"
                      style="float: left;width: 40%;height: 85%"
                    ></div>
                    <div
                      id="azimuth2"
                      style="float: left;width: 40%;height: 85%"
                    ></div>
                </div>
                <div style="height: 200px;margin-left: 15%">
                    <div style="width: 100%">
                        <el-checkbox
                          @change="checkAllPA1"
                          :value="PA1Value"
                          style="margin-left: 5%"
                        >全选 / 全不选</el-checkbox>
                        <el-checkbox
                          @change="checkAllPA2"
                          :value="PA2Value"
                          style="margin-left: 30%"
                        >全选 / 全不选</el-checkbox>
                    </div>
                    <div
                      id="pitchAngle1"
                      style="float: left;width:40%;height: 85%"
                    ></div>
                    <div
                      id="pitchAngle2"
                      style="float: left;width: 40%;height: 85%"
                    ></div>
                </div>
            </div>
             <div
               style="font-size:16px;margin-bottom:5px; margin-top:15px;"
               v-if="seeker=='dataWeapon'"
             >
                <span>导引头开机距离是否设置 </span>
                <span style="padding-left:20px; box-sizing: border-box;">
                       <el-radio
                         label="1"
                         v-model="guidancechange"
                         @change.native="setUp"
                       >否</el-radio>
                       <el-radio
                         label="2"
                         v-model="guidancechange"
                         @change.native="setUp"
                       >是</el-radio>
                </span>
            </div>
            <div
              style=" width:100%;height:360px;border:1px solid #cccccc;padding: 1% 0%;box-sizing: border-box;"
              v-if="seeker=='dataWeapon' && guidancechange=='2'"
            >
                  <div style="padding: 1% 1%;box-sizing: border-box;">
                      <tr class="tr1">
                             <td class="td1">序号</td>
                             <td class="td2">属性</td>
                             <td class="td3">值</td>
                         </tr>
                       <tr class="tr2">
                             <td class="td1">1</td>
                             <td class="td2">导引头开机距离（隐身目标）千米</td>
                             <td class="td3">
                                 <el-input-number
                                   :min="0"
                                   :max="999999999"
                                   :precision="3"
                                   :step="1"
                                   v-model="guidance.stealthTarget"
                                 ></el-input-number>
                             </td>
                         </tr>
                       <tr class="tr2">
                             <td class="td1">2</td>
                             <td class="td2">导引头开机距离（小型反射目标）千米</td>
                             <td class="td3">
                                 <el-input-number
                                   :min="0"
                                   :max="999999999"
                                   :precision="3"
                                   :step="1"
                                   v-model="guidance.smallReflectingTarget"
                                 ></el-input-number>
                             </td>
                         </tr>
                       <tr class="tr2">
                             <td class="td1">3</td>
                             <td class="td2">导引头开机距离（中型反射目标）千米</td>
                             <td class="td3">
                                 <el-input-number
                                   :min="0"
                                   :max="999999999"
                                   :precision="3"
                                   :step="1"
                                   v-model="guidance.mediumReflectingTarget"
                                 ></el-input-number>
                             </td>
                         </tr>
                        <tr class="tr2">
                             <td class="td1">4</td>
                             <td class="td2">导引头开机距离（大型反射目标）千米</td>
                             <td class="td3">
                                 <el-input-number
                                   :min="0"
                                   :max="999999999"
                                   :precision="3"
                                   :step="1"
                                   v-model="guidance.largeReflectingTarget"
                                 ></el-input-number>
                             </td>
                         </tr>
                 </div>
            </div>
               <span style="float: right;margin: 1% 0%">
                 <span v-if="flgName != 'admin' ">数据类型：</span>
              <el-select
                v-if="flgName != 'admin' "
                style="width:180px; margin-right:10px;"
                v-model="privatisation"
                filterable
                reserve-keyword
                placeholder="请选择"
                @change="searchComponent"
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
                    <span>所属分类: </span>
                      <el-select
                        v-model="DirName"
                        placeholder="请选择"
                        ref="selectTree1"
                      >
                        <el-option
                          :value="id"
                          :label="dirname"
                          style="height:200px;overflow: auto;background-color:#fff"
                        >
                          <el-tree
                            :data="baseEntityDirList"
                            :props="defaultProps"
                            @node-click="(value)=> handleNodeClick1(value)"
                          ></el-tree>
                        </el-option>
                        </el-select>
                    <span style="margin-left: 10px">名称: </span>
                    <el-input
                      placeholder="名称"
                      v-model="componentSearchName"
                      clearable
                      style="width: 150px"
                      @keydown.enter.native="searchComponent"
                    ></el-input>
                    <span style="margin-left: 10px">DBID: </span>
                    <el-input
                      type="number"
                      v-model="componentSearchId"
                      placeholder="DBID"
                      clearable
                      style="width: 150px"
                      @keydown.enter.native="searchComponent()"
                    >
                    </el-input>
                    <el-button
                      icon="el-icon-search"
                      @click.native="searchComponent()"
                    ></el-button>
                </span>
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              ref="multipleTable"
              :data="copyComponentData.tableData"
              row-key="guid"
              stripe
              border
              style="width: 100%;margin-bottom: 2%"
              @selection-change="handleSelectionChange"
              :header-cell-class-name="disableSelectionAll"
            >
                <el-table-column
                  type="selection"
                  reserve-selection
                  width="50"
                >
                </el-table-column>
                <el-table-column
                  v-for="(item, index) in copyComponentData.tableHead"
                  :key="index"
                  :prop="item.prop"
                  :type="item.type=='index'?'index':''"
                  :label="item.label"
                  :width="item.prop==='id'?80:''"
                >
                </el-table-column>
            </el-table>
            <div
              class="clearfix"
              style="margin: 1% 0%"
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
                  ></el-pagination>
                </span>
            </div>
        </span>
    <span v-else-if="componentType.match(/^\w*mounts$/)">
            <span style="font-size: 16px">范围标注</span>
            <div style="border:1px dashed #cccccc;padding: 1% 0%;">
                <div style="height: 200px;margin-left: 15%">
                    <div style="width: 100%">
                        <el-checkbox
                          @change="checkAllAzimuth3"
                          :value="azimuth3Value"
                          style="margin-left: 5%"
                        >全选 / 全不选</el-checkbox>
                    </div>
                    <div
                      id="azimuth3"
                      style="float: left;width: 40%;height: 85%"
                    ></div>
                </div>
            </div>
            <span style="float: right;margin: 1% 0%">
                  <span v-if="flgName != 'admin' ">数据类型：</span>
              <el-select
                v-if="flgName != 'admin' "
                style="width:180px; margin-right:10px;"
                v-model="privatisation"
                filterable
                reserve-keyword
                placeholder="请选择"
                @change="searchComponent"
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
              <span>所属分类: </span>
              <el-select
                v-model="DirName"
                placeholder="请选择"
                ref="selectTree1"
              >
                <el-option
                  :value="id"
                  :label="dirname"
                  style="height:200px;overflow: auto;background-color:#fff"
                >
                  <el-tree
                    :data="baseEntityDirList"
                    :props="defaultProps"
                    @node-click="(value)=> handleNodeClick1(value)"
                  ></el-tree>
                </el-option>
              </el-select>
              <span style="margin-left: 10px">名称: </span>
              <el-input
                placeholder="名称"
                v-model="componentSearchName"
                clearable
                style="width: 150px"
                @keydown.enter.native="searchComponent"
              ></el-input>
              <span style="margin-left: 10px">DBID: </span>
              <el-input
                type="number"
                v-model="componentSearchId"
                placeholder="DBID"
                clearable
                style="width: 150px"
                @keydown.enter.native="searchComponent()"
              >
              </el-input>
              <el-button
                icon="el-icon-search"
                @click.native="searchComponent()"
              ></el-button>
            </span>
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'0px'}"
              ref="multipleTable"
              :data="copyComponentData.tableData"
              row-key="guid"
              stripe
              border
              style="width: 100%;margin-bottom: 2%"
              @selection-change="handleSelectionChange"
              :header-cell-class-name="disableSelectionAll"
            >
                <el-table-column
                  type="selection"
                  reserve-selection
                  width="55"
                >
                </el-table-column>
                <el-table-column
                  v-for="(item, index) in copyComponentData.tableHead"
                  :key="index"
                  :prop="item.prop"
                  :type="item.type=='index'?'index':''"
                  :label="item.label"
                  :width="item.prop==='id'?80:''"
                >
                </el-table-column>
            </el-table>
            <div
              class="clearfix"
              style="margin: 1% 0%"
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
        </span>
    <span v-else-if="componentType.match(/^\w*loadouts$/)">
            <div>
               <span style="float: right;margin: 1% 0%">
                     <span v-if="flgName != 'admin' ">数据类型：</span>
              <el-select
                v-if="flgName != 'admin' "
                style="width:180px; margin-right:10px;"
                v-model="privatisation"
                filterable
                reserve-keyword
                placeholder="请选择"
                @change="searchComponent"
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
                    <span>所属分类: </span>
                      <el-select
                        v-model="DirName"
                        placeholder="请选择"
                        ref="selectTree1"
                      >
                                        <el-option
                                          :value="id"
                                          :label="dirname"
                                          style="height:200px;overflow: auto;background-color:#fff"
                                        >
                                            <el-tree
                                              :data="baseEntityDirList"
                                              :props="defaultProps"
                                              @node-click="(value)=> handleNodeClick1(value)"
                                            ></el-tree>
                                        </el-option>
                        </el-select>
                    <span style="margin-left: 10px">名称: </span>
                    <el-input
                      placeholder="名称"
                      v-model="componentSearchName"
                      clearable
                      style="width: 150px"
                      @keydown.enter.native="searchComponent"
                    ></el-input>
                    <span style="margin-left: 10px">DBID: </span>
                    <el-input
                      type="number"
                      v-model="componentSearchId"
                      placeholder="DBID"
                      clearable
                      style="width: 150px"
                      @keydown.enter.native="searchComponent()"
                    >
                    </el-input>
                    <el-button
                      icon="el-icon-search"
                      @click.native="searchComponent()"
                    ></el-button>
                </span>

                <span style="width:100%;height: 400px;overflow: auto;display: block">
                    <el-table
                      :row-style="{height:'20px'}"
                      :cell-style="{padding:'0px'}"
                      ref="multipleTable"
                      :data="copyComponentData.tableData"
                      row-key="guid"
                      stripe
                      border
                      style="width: 100%;"
                      @selection-change="handleSelectionChange"
                      :header-cell-class-name="disableSelectionAll"
                    >
                        <el-table-column
                          type="selection"
                          reserve-selection
                          width="55"
                        >
                        </el-table-column>
                        <el-table-column
                          v-for="(item, index) in copyComponentData.tableHead"
                          :key="index"
                          :width="cloumnWidth(index)"
                          :prop="item.prop"
                          :type="item.type=='index'?'index':''"
                          :label="item.label"
                        >
                        </el-table-column>
                    </el-table>
                </span>
                <div
                  class="clearfix"
                  style="margin: 1% 0% 2% 0%"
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
            </div>
            <div>
                <span
                  style="font-size: 14px;display: inline-block; margin-bottom:10px;font-weight:bold;"
                >弹型弹量详情</span>
                <el-table
                  :data="(multipleSelection&&multipleSelection.weaponData)?multipleSelection.weaponData:[]"
                  stripe
                  border
                  style="width: 100%;"
                >
                    <el-table-column
                      prop="id"
                      label="#DBID"
                      width="80"
                    ></el-table-column>
                    <el-table-column
                      prop="name"
                      label="武器名称"
                    ></el-table-column>
                    <el-table-column
                      prop="defaultload"
                      label="默认装载量"
                      width="100"
                    ></el-table-column>
                    <el-table-column
                      prop="maxload"
                      label="最大装载量"
                      width="100"
                    ></el-table-column>
                    <el-table-column
                      prop="rof"
                      label="发射间隔（秒）"
                      width="120"
                    ></el-table-column>
                    <el-table-column
                      prop="multiple"
                      label="发射单元容量"
                      width="120"
                    ></el-table-column>
                    <el-table-column
                      prop="optional"
                      label="可选"
                      :formatter="valueFormatter"
                    ></el-table-column>
                    <el-table-column
                      prop="internal"
                      label="内部"
                      :formatter="valueFormatter"
                    ></el-table-column>
                </el-table>
            </div>
        </span>
    <span v-else-if="componentType.match(/^\w*comms$/)">
                <span style="float: right;margin: 1% 0%">
                      <span v-if="flgName != 'admin' ">数据类型：</span>
              <el-select
                v-if="flgName != 'admin' "
                style="width:180px; margin-right:10px;"
                v-model="privatisation"
                filterable
                reserve-keyword
                placeholder="请选择"
                @change="searchComponent"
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
                    <span>所属分类: </span>
                      <el-select
                        v-model="DirName"
                        placeholder="请选择"
                        ref="selectTree1"
                      >
                                        <el-option
                                          :value="id"
                                          :label="dirname"
                                          style="height:200px;overflow: auto;background-color:#fff"
                                        >
                                            <el-tree
                                              :data="baseEntityDirList"
                                              :props="defaultProps"
                                              @node-click="(value)=> handleNodeClick1(value)"
                                            ></el-tree>
                                        </el-option>
                        </el-select>
                    <span style="margin-left: 10px">名称: </span>
                    <el-input
                      placeholder="名称"
                      v-model="componentSearchName"
                      clearable
                      style="width: 150px"
                      @keydown.enter.native="searchComponent"
                    ></el-input>
                    <span style="margin-left: 10px">DBID: </span>
                    <el-input
                      type="number"
                      v-model="componentSearchId"
                      placeholder="DBID"
                      clearable
                      style="width: 150px"
                      @keydown.enter.native="searchComponent()"
                    >
                    </el-input>
                    <el-button
                      icon="el-icon-search"
                      @click.native="searchComponent()"
                    ></el-button>
                </span>

                <el-table
                  :row-style="{height:'20px'}"
                  :cell-style="{padding:'0px'}"
                  ref="multipleTable"
                  :data="copyComponentData.tableData"
                  row-key="guid"
                  stripe
                  border
                  style="width: 100%;margin-bottom: 2%"
                  @selection-change="handleSelectionChange"
                  :header-cell-class-name="disableSelectionAll"
                >
                    <el-table-column
                      type="selection"
                      reserve-selection
                      width="55"
                    >
                    </el-table-column>
                    <el-table-column
                      v-for="(item, index) in copyComponentData.tableHead"
                      :key="index"
                      :prop="item.prop"
                      :type="item.type=='index'?'index':''"
                      :label="item.label"
                      :width="cloumnWidth(index)"
                    >
                        <template slot-scope="scope">
                            <span v-if="!scope.column.type">
                                <span v-if="scope.column.property=='parentspecific'">
                                    <el-checkbox v-model="scope.row.parentspecific"></el-checkbox>
                                </span>
                                <span v-else>
                                    {{ scope.row[scope.column.property] }}
                                </span>
                            </span>
                            <span v-else>
                                {{ scope.$index + 1 }}
                            </span>
                        </template>
                    </el-table-column>
                </el-table>
                <div
                  class="clearfix"
                  style="margin: 1% 0%"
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
            </span>
    <span
      v-else-if="componentType.match(/^\w*(signatures|wra|weapondamageability|detectability|opmodefeature|electronicreconnaissancerability|performance|datasensorcapabilities$)$/)"
    >
            <el-table
              :row-style="{height:'20px'}"
              :cell-style="{padding:'3px'}"
              :data="copyComponentData.tableData"
              stripe
              border
              style="width: 100%;margin-bottom: 2%"
            >
                    <el-table-column
                      v-for="(item, index) in copyComponentData.tableHead"
                      :key="index"
                      :width="cloumnWidth(index)"
                      :prop="item.prop"
                      :type="item.type=='index'?'index':''"
                      :label="item.label"
                    >
                        <template slot-scope="scope">
                            <span v-if="!scope.column.type">
                                <span v-if="scope.column.property!='fieldname'">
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
                                         <span v-if="copyComponentData.tableData[0].codeidid == 6001 ">
                                            <el-select
                                              v-model="scope.row[scope.column.property]"
                                              @change="(item)=>selectChange(scope.$index, item)"
                                              placeholder="请选择"
                                              :disabled="copyComponentData.tableData[0].fakeTargetData == undefined?false:true"
                                            >
                                            <el-option
                                              v-for="item in scope.row.data"
                                              :key="item.value"
                                              :label="item.label"
                                              :value="item"
                                            >
                                            </el-option>
                                          </el-select>
                                        </span>
                                        <span v-else>
                                            <el-select
                                              v-model="scope.row[scope.column.property]"
                                              @change="(item)=>selectChange(scope.$index, item)"
                                              placeholder="请选择"
                                            >
                                            <el-option
                                              v-for="item in scope.row.data"
                                              :key="item.value"
                                              :label="item.label"
                                              :value="item"
                                            >
                                            </el-option>
                                          </el-select>
                                        </span>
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
                                    <span v-else-if="scope.row.valuetype == 'checkbox'">
                                        <el-checkbox v-model="scope.row[scope.column.property]"></el-checkbox>
                                    </span>
                                    <span v-else>
                                        <el-input
                                          placeholder="请输入"
                                          v-model="scope.row[scope.column.property]"
                                        ></el-input>
                                    </span>
                                </span>
                                <span v-else>
                                    {{ scope.row[scope.column.property] }}
                                </span>
                            </span>
                            <span v-else>
                                {{ scope.$index + 1 }}
                            </span>
                        </template>
                    </el-table-column>
            </el-table>
        </span>
    <span
      v-else-if="componentType.match(/^\w*(propulsion|warheads|magazines|directors|sensorgroups|fuel|aircraftfacilities|dockingfacilities)$/)"
    >
                <span v-if="componentType.match(/^\w*fuel$/)">
                    <div style="float: right;margin: 1% 0%;display: flex;">
                        <span style="width: 80px;margin-top: 10px">燃油类型：</span>
                        <el-select
                          v-model="componentSearchType"
                          placeholder="请选择"
                        >
                            <el-option
                              v-for="item in copyComponentData.typeData"
                              :key="item.value"
                              :label="item.label"
                              :value="item.value"
                            >
                            </el-option>
                        </el-select>
                        <span style="margin-left: 2%;width: 50px;margin-top: 10px">容量：</span>
                            <el-select
                              v-model="componentSearchCapacity"
                              placeholder="请选择"
                            >
                                <el-option
                                  v-for="item in copyComponentData.capacityData"
                                  :key="item.value"
                                  :label="item.label"
                                  :value="item.value"
                                >
                            </el-option>
                        </el-select>
                        <el-button
                          icon="el-icon-search"
                          style="margin-left: 2%"
                          @click.native="searchComponent()"
                        ></el-button>
                    </div>
                </span>
                <span v-else-if="componentType.match(/^\w*(aircraftfacilities|dockingfacilities)$/)">
                    <div style="float: right;margin: 1% 0%;">
                        <span>类型：</span>
                        <el-select
                          v-model="componentSearchType"
                          placeholder="请选择"
                        >
                            <el-option
                              v-for="item in copyComponentData.typeData"
                              :key="item.value"
                              :label="item.label"
                              :value="item.value"
                            >
                            </el-option>
                        </el-select>
                        <el-button
                          icon="el-icon-search"
                          @click.native="searchComponent()"
                        ></el-button>
                    </div>
                </span>
             <span v-else-if="componentType.match(/^\w*propulsion|warheads$/)">
                             <span style="float: right;margin: 1% 0%">
                                   <span v-if="flgName != 'admin' ">数据类型：</span>
              <el-select
                v-if="flgName != 'admin' "
                style="width:180px; margin-right:10px;"
                v-model="privatisation"
                filterable
                reserve-keyword
                placeholder="请选择"
                @change="searchComponent"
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
                    <span>所属分类: </span>
                      <el-select
                        v-model="DirName"
                        placeholder="请选择"
                        ref="selectTree1"
                      >
                                        <el-option
                                          :value="id"
                                          :label="dirname"
                                          style="height:200px;overflow: auto;background-color:#fff"
                                        >
                                            <el-tree
                                              :data="baseEntityDirList"
                                              :props="defaultProps"
                                              @node-click="(value)=> handleNodeClick1(value)"
                                            ></el-tree>
                                        </el-option>
                        </el-select>
                    <span style="margin-left: 10px">名称: </span>
                    <el-input
                      placeholder="名称"
                      v-model="componentSearchName"
                      clearable
                      style="width: 150px"
                      @keydown.enter.native="searchComponent"
                    ></el-input>
                    <span style="margin-left: 10px">DBID: </span>
                    <el-input
                      type="number"
                      v-model="componentSearchId"
                      placeholder="DBID"
                      clearable
                      style="width: 150px"
                      @keydown.enter.native="searchComponent()"
                    >
                    </el-input>
                    <el-button
                      icon="el-icon-search"
                      @click.native="searchComponent()"
                    ></el-button>
                </span>

                </span>
                <span v-else>
                    <span style="float: right;margin: 1% 0%">
                      <span v-if="flgName != 'admin' ">数据类型：</span>
              <el-select
                v-if="flgName != 'admin' "
                style="width:180px; margin-right:10px;"
                v-model="privatisation"
                filterable
                reserve-keyword
                placeholder="请选择"
                @change="searchComponent"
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

                        <span style="margin-left: 10px">名称：</span>
                        <el-input
                          placeholder="名称"
                          v-model="componentSearchName"
                          clearable
                          style="width: 200px"
                          @keydown.enter.native="searchComponent"
                        ></el-input>
                        <span style="margin-left: 10px">DBID：</span>
                        <el-input
                          type="number"
                          v-model="componentSearchId"
                          placeholder="DBID"
                          clearable
                          style="width: 200px"
                          @keydown.enter.native="searchComponent()"
                        >
                        </el-input>
                        <el-button
                          icon="el-icon-search"
                          @click.native="searchComponent()"
                        ></el-button>
                    </span>
                </span>

      <!--               修改选择错误后数据消失-------------------------------------------------------------------------------------->
                <el-table
                  :row-style="{height:'20px'}"
                  :cell-style="{padding:'0px'}"
                  ref="multipleTable"
                  :data="copyComponentData.tableData"
                  row-key="guid"
                  stripe
                  border
                  style="width: 100%;margin-bottom: 2%"
                  @selection-change="handleSelectionChange"
                  :header-cell-class-name="disableSelectionAll"
                >
                    <el-table-column
                      type="selection"
                      reserve-selection
                      width="50"
                    >
                    </el-table-column>
                    <el-table-column
                      v-for="(item, index) in copyComponentData.tableHead"
                      :key="index"
                      :prop="item.prop"
                      :type="item.type=='index'?'index':''"
                      :label="item.label"
                      :width="item.prop==='id'?80:''"
                    >
                    </el-table-column>
                </el-table>
                <div
                  class="clearfix"
                  style="margin: 1% 0%"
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
            </span>
    <span v-else-if="componentType.match(/^\w*weapons$/)">
            <div>
                 <span style="float: right;margin: 1% 0%">
                       <span v-if="flgName != 'admin' ">数据类型：</span>
              <el-select
                v-if="flgName != 'admin' "
                style="width:180px; margin-right:10px;"
                v-model="privatisation"
                filterable
                reserve-keyword
                placeholder="请选择"
                @change="searchComponent"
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
                    <span>所属分类: </span>
                      <el-select
                        v-model="DirName"
                        placeholder="请选择"
                        ref="selectTree1"
                      >
                                        <el-option
                                          :value="id"
                                          :label="dirname"
                                          style="height:200px;overflow: auto;background-color:#fff"
                                        >
                                            <el-tree
                                              :data="baseEntityDirList"
                                              :props="defaultProps"
                                              @node-click="(value)=> handleNodeClick1(value)"
                                            ></el-tree>
                                        </el-option>
                        </el-select>
                    <span style="margin-left: 10px">名称: </span>
                    <el-input
                      placeholder="名称"
                      v-model="componentSearchName"
                      clearable
                      style="width: 150px"
                      @keydown.enter.native="searchComponent"
                    ></el-input>
                    <span style="margin-left: 10px">DBID: </span>
                    <el-input
                      type="number"
                      v-model="componentSearchId"
                      placeholder="DBID"
                      clearable
                      style="width: 150px"
                      @keydown.enter.native="searchComponent()"
                    >
                    </el-input>
                    <el-button
                      icon="el-icon-search"
                      @click.native="searchComponent()"
                    ></el-button>
                </span>

                <span style="width:100%;height: 360px;overflow: auto;display: block; ">
                    <el-table
                      :row-style="{height:'20px'}"
                      :cell-style="{padding:'0px'}"
                      ref="multipleTable"
                      :data="copyComponentData.tableData"
                      row-key="guid"
                      stripe
                      border
                      style="width: 100%"
                      @selection-change="handleSelectionChange"
                      :header-cell-class-name="disableSelectionAll"
                    >
                        <el-table-column
                          type="selection"
                          reserve-selection
                          width="55"
                        >
                        </el-table-column>
                        <el-table-column
                          v-for="(item, index) in copyComponentData.tableHead"
                          :key="index"
                          :prop="item.prop"
                          :type="item.type=='index'?'index':''"
                          :label="item.label"
                          :width="item.prop==='id'?80:''"
                        >
                        </el-table-column>
                    </el-table>
                </span>
                <div
                  class="clearfix"
                  style="margin: 1% 0% 2% 0%"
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
            </div>
            <div style="display: flex;justify-content: center;">
                <table style="border-collapse:separate;border-spacing: 0px 10px">
                    <tr>
                        <td>
                            默认装载量 ：
                          <el-input-number
                            style="width: 50%"
                            v-model="defaultLoadQuantity"
                            :controls="false"
                            :precision="0"
                            :min="0"
                            :max="99999"
                          ></el-input-number>
                        </td>
                        <td>
                            最大装载量 ：
                            <el-input-number
                              style="width: 50%"
                              v-model="maxLoadQuantity"
                              :controls="false"
                              :precision="0"
                              :min="0"
                              :max="1000"
                            ></el-input-number>
                        </td>
                        <td>
                            发射间隔（秒）：
                            <el-input-number
                              style="width: 50%"
                              v-model="dispensedInterval"
                              :controls="false"
                              :precision="0"
                              :min="0"
                              :max="10000"
                            ></el-input-number>
                        </td>
                        <td>
                            发射单元容量 ：
                            <el-input-number
                              style="width: 58%"
                              v-model="ammunitionBase"
                              :controls="false"
                              :precision="0"
                              :min="1"
                              :max="10"
                            ></el-input-number>
                        </td>
                    </tr>
                    <tr v-if="componentType.match(/^\w*loadoutweapons$/)">
                        <td>
                            可选：
                            <el-checkbox v-model="optional"></el-checkbox>
                        </td>
                        <td>
                            内部：
                            <el-checkbox v-model="internal"></el-checkbox>
                        </td>
                        <td></td>
                        <td></td>
                    </tr>
                </table>
            </div>
        </span>
    <span v-else-if="componentType.match(/^\w*targets$/)">
        <div
          class="clearfix"
          v-for="(item,index) in copyComponentData.tableData"
          :key="index"
          style="width: 100%;margin-bottom: 3%;padding-left:120px; box-sizing: border-box;"
        >
            <el-checkbox-group
              v-model="targets.checkList"
              @change="handleChange(index)"
            >
                    <el-col :span="10">
                        <div style="width:630px;">
                            <el-checkbox
                              style="width:45%; display: inline-block; "
                              v-for="data in item.data"
                              :label="data.value"
                              :key="data.label"
                            >
                                {{ data.label }}
                            </el-checkbox>
                        </div>
                    </el-col>
            </el-checkbox-group>
        </div>
        </span>
    <!--属性-->
    <span v-else-if="componentType.match(/^\w*codes$/)">
        <div
          class="clearfix"
          v-for="(item,index) in copyComponentData.tableData"
          :key="index"
          style="width: 100%;margin-bottom: 3%;"
        >
            <el-checkbox-group
              v-model="codes.checkList"
              @change="handleChange(index)"
            >
                    <el-col :span="12">
                        <div style="width:930px; ">
                            <el-checkbox
                              style="min-width:45%; display: inline-block; "
                              v-for="data in item.data"
                              :label="data.value"
                              :key="data.label"
                            >
                                {{ data.label }}
                            </el-checkbox>
                        </div>
                    </el-col>
            </el-checkbox-group>
        </div>
        </span>

    <span v-else-if="componentType.match(/^\w*capabilities$/) &&componentType!='datasensorcapabilities'">
        <div
          class="clearfix"
          v-for="(item,index) in copyComponentData.tableData"
          :key="index"
          style="width: 100%;margin-bottom: 3%"
        >
            <el-checkbox-group
              v-model="capabilities.checkList"
              @change="handleChange(index)"
            >
                    <el-col :span="10">
                        <div style="width:780px; ">
                            <el-checkbox
                              style="min-width:360px; display: inline-block; "
                              v-for="data in item.data"
                              :label="data.value"
                              :key="data.label"
                            >
                                {{ data.label }}
                            </el-checkbox>
                        </div>
                    </el-col>
            </el-checkbox-group>
        </div>
        </span>

    <span v-else-if="componentType.match(/^\w*frequencyilluminate$/)">
        <div
          class="clearfix"
          v-for="(item,index) in copyComponentData.tableData"
          :key="index"
          style="width: 100%;margin-bottom: 3%"
        >
            <el-checkbox-group
              v-model="frequencyilluminate.checkList"
              @change="handleChange(index)"
            >
                    <el-col :span="12">
                        <div style="width:780px; ">
                            <el-checkbox
                              style="min-width:355px; display: inline-block; "
                              v-for="data in item.data"
                              :label="data.value"
                              :key="data.label"
                            >
                                {{ data.label }}
                            </el-checkbox>
                        </div>
                    </el-col>
            </el-checkbox-group>
        </div>
        </span>

    <span v-else-if="componentType.match(/^\w*frequencysearchandtrack$/)">
        <div
          class="clearfix"
          v-for="(item,index) in copyComponentData.tableData"
          :key="index"
          style="width: 100%;margin-bottom: 3%"
        >
            <el-checkbox-group
              v-model="frequencysearchandtrack.checkList"
              @change="handleChange(index)"
            >
                    <el-col :span="12">
                        <div style="width:780px; ">
                            <el-checkbox
                              style="min-width:355px; display: inline-block; "
                              v-for="data in item.data"
                              :label="data.value"
                              :key="data.label"
                            >
                                {{ data.label }}
                            </el-checkbox>
                        </div>
                    </el-col>
            </el-checkbox-group>
        </div>
        </span>

    <span v-else-if="componentType.match(/^\w*loadoutmissionprofile$/)">
            <div>
                <span style="float: right;margin: 1% 0%">
                  <span v-if="flgName != 'admin' ">数据类型：</span>
              <el-select
                v-if="flgName != 'admin' "
                style="width:180px; margin-right:10px;"
                v-model="privatisation"
                filterable
                reserve-keyword
                placeholder="请选择"
                @change="searchComponent"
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
                    <span style="margin-left: 10px">名称：</span>
                    <el-input
                      placeholder="名称"
                      v-model="componentSearchName"
                      clearable
                      style="width: 200px"
                      @keydown.enter.native="searchComponent"
                    >
                    </el-input>
                    <span style="margin-left: 10px">DBID：</span>
                    <el-input
                      type="number"
                      v-model="componentSearchId"
                      placeholder="DBID"
                      clearable
                      style="width: 200px"
                      @keydown.enter.native="searchComponent()"
                    >
                    </el-input>
                    <el-button
                      icon="el-icon-search"
                      @click.native="searchComponent()"
                    ></el-button>
                </span>
                <span style="width:100%;height: 360px;overflow: auto;display: block">
                    <el-table
                      :row-style="{height:'20px'}"
                      :cell-style="{padding:'0px'}"
                      ref="multipleTable"
                      :data="copyComponentData.tableData"
                      row-key="guid"
                      stripe
                      border
                      style="width: 100%"
                      @selection-change="handleSelectionChange"
                      :header-cell-class-name="disableSelectionAll"
                    >
                        <el-table-column
                          type="selection"
                          reserve-selection
                          width="100"
                        >
                        </el-table-column>
                        <el-table-column
                          v-for="(item, index) in copyComponentData.tableHead"
                          :key="index"
                          :prop="item.prop"
                          :type="item.type=='index'?'index':''"
                          :label="item.label"
                          :width="item.prop==='id'?80:''"
                        >
                        </el-table-column>
                    </el-table>
                </span>
                <div
                  class="clearfix"
                  style="margin: 1% 0% 2% 0%"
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
            </div>
        </span>
    <span v-if="fakeTargetTableVisible">
            <el-table
              :data="fakeTargetData"
              border
            >
                <el-table-column
                  label="消失距离比例"
                  prop="scale"
                >
                    <template slot-scope="scope">
                        <el-input-number
                          class="inputStyle"
                          v-model="scope.row.scale"
                          :precision="2"
                          :controls="false"
                          :min="0.01"
                          :max="1"
                        ></el-input-number>
                    </template>
                </el-table-column>
                <el-table-column
                  label="中心散布距离范围(海里)"
                  prop="centerDistance"
                >
                    <template slot-scope="scope">
                        <el-input-number
                          class="inputStyle"
                          v-model="scope.row.centerDistance"
                          :precision="2"
                          :controls="false"
                          :min="0.01"
                        ></el-input-number>
                    </template>
                </el-table-column>
                <el-table-column
                  label="散布半径(海里)"
                  prop="spreadDistance"
                >
                    <template slot-scope="scope">
                        <el-input-number
                          class="inputStyle"
                          v-model="scope.row.spreadDistance"
                          :precision="2"
                          :controls="false"
                          :min="0.01"
                        ></el-input-number>
                    </template>
                </el-table-column>
                <el-table-column
                  label="散布高度范围(米)"
                  prop="spreadHeight"
                >
                    <template slot-scope="scope">
                        <el-input-number
                          class="inputStyle"
                          v-model="scope.row.spreadHeight"
                          :precision="2"
                          :controls="false"
                          :min="0.01"
                        ></el-input-number>
                    </template>
                </el-table-column>
                <el-table-column
                  label="数量最小值(个)"
                  prop="minNumber"
                >
                    <template slot-scope="scope">
                        <el-input-number
                          class="inputStyle"
                          v-model="scope.row.minNumber"
                          :precision="0"
                          :controls="false"
                          :min="0"
                        ></el-input-number>
                    </template>
                </el-table-column>
                <el-table-column
                  label="数量最大值(个)"
                  prop="maxNumber"
                >
                    <template slot-scope="scope">
                        <el-input-number
                          class="inputStyle"
                          v-model="scope.row.maxNumber"
                          :precision="0"
                          :controls="false"
                          :min="0"
                        ></el-input-number>
                    </template>
                </el-table-column>
              <el-table-column
                label="干扰起效距离比例系数"
                prop="effectiveDistanceRadio"
              >
                    <template slot-scope="scope">
                        <el-input-number
                          class="inputStyle"
                          v-model="scope.row.effectiveDistanceRadio"
                          :precision="1"
                          :controls="false"
                          :min="0.0"
                        ></el-input-number>
                    </template>
                </el-table-column>
              <el-table-column
                label="烧穿距离系数"
                prop="burnThroughDistance"
              >
                    <template slot-scope="scope">
                        <el-input-number
                          class="inputStyle"
                          v-model="scope.row.burnThroughDistance"
                          :precision="0"
                          :controls="false"
                          :min="0"
                        ></el-input-number>
                    </template>
                </el-table-column>
              <el-table-column
                label="欺骗干扰能力可干扰数量"
                prop="deceptionCapability"
              >
                    <template slot-scope="scope">
                        <el-input-number
                          class="inputStyle"
                          v-model="scope.row.deceptionCapability"
                          :precision="0"
                          :controls="false"
                          :min="0"
                        ></el-input-number>
                    </template>
                </el-table-column>
            </el-table>
        </span>
    <div style="margin-top:4%;text-align: center;padding-bottom:20px; box-sizing: border-box">
      <el-button
        type="primary"
        @click="addComponentOp()"
      >确定
      </el-button>
      <el-button @click="cancleOp()">取 消</el-button>
    </div>
  </div>
</template>

<script>
import { echartInit } from '../../utils/echartUtils'
import { componentData, getBaseEntityList } from '@/api/baseData'

export default {
  name: 'AddComponentPage',
  props: {
    componentData: {
      type: Object,
      required: true
    },
    componentIndex: '',
    copyContentList: undefined
  },
  data() {
    return {
      // 组件数据的副本
      copyComponentData: {},
      //20200628 邓康欣 搜索的组件名称
      componentSearchName: '',
      // 搜索的组件编号
      componentSearchId: '',
      // 搜索的组件类型
      componentSearchType: '',
      // 搜索的组件容量
      componentSearchCapacity: '',
      //当前页数
      currentPage: 1,
      //每页条数
      pageSize: 10,
      //每页条数下拉框
      pageList: [10, 20, 30, 100],
      //总条数
      totalNum: 0,
      // 组件类型
      componentType: '',
      DirName: '',
      DirId: '',
      baseEntityDirList: [],
      defaultProps: {
        children: 'children',
        label: 'dirname',
        value: 'id'
      },
      // 选中的组件集合
      multipleSelection: [],
      // 探测方位角名称
      detectName: ['SB1', 'SB2', 'SMF1', 'SMF2', 'SMA1', 'SMA2', 'SS1', 'SS2', 'PS1', 'PS2', 'PMA1', 'PMA2', 'PMF1', 'PMF2', 'PB1', 'PB2'],
      // 探测方位角数据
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
      // 跟踪照射方位角名称
      trackName: ['SB1Max', 'SB2Max', 'SMF1Max', 'SMF2Max', 'SMA1Max', 'SMA2Max', 'SS1Max', 'SS2Max', 'PS1Max', 'PS2Max', 'PMA1Max', 'PMA2Max', 'PMF1Max', 'PMF2Max', 'PB1Max', 'PB2Max'],
      // 跟踪照射方位角数据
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
      // 探测俯仰角名称
      dPAName: ['DPA1', 'DPA2', 'DPA3', 'DPA4', 'DPA5', 'DPA6', 'DPA7', 'DPA8'],
      // 探测俯仰角数据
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
      // 跟踪照射俯仰角名称
      tPAName: ['TPA1', 'TPA2', 'TPA3', 'TPA4', 'TPA5', 'TPA6', 'TPA7', 'TPA8'],
      // 跟踪照射俯仰角数据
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
      // 挂架探测方位角名称
      mountDetectName: ['SB1', 'SB2', 'SMF1', 'SMF2', 'SMA1', 'SMA2', 'SS1', 'SS2', 'PS1', 'PS2', 'PMA1', 'PMA2', 'PMF1', 'PMF2', 'PB1', 'PB2'],
      // 挂架探测方位角设置
      mountDetectValue: [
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
      azimuth1Value: true,
      azimuth2Value: true,
      PA1Value: true,
      PA2Value: true,
      azimuth3Value: true,
      //四个echart设置时的数据组装
      fourEchartData: {
        'sb1': 1,
        'sb2': 1,
        'smf1': 1,
        'smf2': 1,
        'sma1': 1,
        'sma2': 1,
        'ss1': 1,
        'ss2': 1,
        'ps1': 1,
        'ps2': 1,
        'pma1': 1,
        'pma2': 1,
        'pmf1': 1,
        'pmf2': 1,
        'pb1': 1,
        'pb2': 1,
        'sb1max': 1,
        'sb2max': 1,
        'smf1max': 1,
        'smf2max': 1,
        'sma1max': 1,
        'sma2max': 1,
        'ss1max': 1,
        'ss2max': 1,
        'ps1max': 1,
        'ps2max': 1,
        'pma1max': 1,
        'pma2max': 1,
        'pmf1max': 1,
        'pmf2max': 1,
        'pb1max': 1,
        'pb2max': 1,
        'dpa1': 1,
        'dpa2': 1,
        'dpa3': 1,
        'dpa4': 1,
        'dpa5': 1,
        'dpa6': 1,
        'dpa7': 1,
        'dpa8': 1,
        'tpa1': 1,
        'tpa2': 1,
        'tpa3': 1,
        'tpa4': 1,
        'tpa5': 1,
        'tpa6': 1,
        'tpa7': 1,
        'tpa8': 1
      },
      //一个echart设置时的数据组装
      oneEchartData: {
        'sb1': 1,
        'sb2': 1,
        'smf1': 1,
        'smf2': 1,
        'sma1': 1,
        'sma2': 1,
        'ss1': 1,
        'ss2': 1,
        'ps1': 1,
        'ps2': 1,
        'pma1': 1,
        'pma2': 1,
        'pmf1': 1,
        'pmf2': 1,
        'pb1': 1,
        'pb2': 1
      },
      // 默认装载数量
      defaultLoadQuantity: 1,
      // 最大装载数量
      maxLoadQuantity: 1,
      //发射时间间隔
      dispensedInterval: 1,
      // 弹药基数
      ammunitionBase: 1,
      // 可选
      optional: false,
      // 内部
      internal: false,
      // 假目标配置表格显示设置
      fakeTargetTableVisible: false,
      // 假目标配置数据
      fakeTargetData: [{
        scale: 0.5,
        centerDistance: 1,
        spreadDistance: 20,
        spreadHeight: 3000,
        minNumber: 5,
        maxNumber: 100,
        effectiveDistanceRadio: 1.2,
        burnThroughDistance: 1,
        deceptionCapability: 0
      }],
      targets: {
        checkList: []
      },
      //属性
      codes: {
        checkList: []
      },
      capabilities: {
        checkList: []
      },
      frequencyilluminate: {
        checkList: []
      },
      frequencysearchandtrack: {
        checkList: []
      },
      checkedEquipments: [], //随意修改后的checked项（即要传到后台的变更数据）
      equipments: [   // 所有数据
      ],
      checkEquip: [  //模拟后台获取的数据（各el-checkbox-group默认checked项）
        {
          childMenu: []
        }
      ],
      id: '',
      dirname: '',
      privatisation: '',
      flgName: '',
      seeker: '', //导引头
      //2022-4-15 导引
      guidance: {
        stealthTarget: '0', //隐身目标
        smallReflectingTarget: '0', //小型反射目标
        mediumReflectingTarget: '0', //中型反射目标
        largeReflectingTarget: '0' //大型反射目标
      },
      guidancechange: '1'
    }
  },
  created() {
    this.seeker = window.localStorage.getItem('applyType')
    this.copyComponentData = JSON.parse(JSON.stringify(this.componentData))
    let index = this.componentIndex
    let checked = this.copyContentList.tableList[index].tableData
    this.totalNum = parseInt(this.copyComponentData.num)
    this.componentType = this.copyComponentData.tableType.toLowerCase()
    this.equipments = this.copyComponentData.tableData[0].data
    if (checked.length > 0) {
      // 初始化默认选中状态

      let checkArr = []

      for (let j = 0; j < checked.length; j++) {
        checkArr.push(checked[j].frequencyid)
        //初始化有效目标 2021-12-23 Ly
        if (this.componentType.match(/^\w*targets$/)) {
          this.targets.checkList.push(checked[j].codeidid)
        } else if (this.componentType.match(/^\w*(codes)$/)) {
          this.codes.checkList.push(checked[j].codeidid)
        } else if (this.componentType.match(/^\w*(capabilities)$/) && this.componentType != 'datasensorcapabilities') {
          this.capabilities.checkList.push(checked[j].codeidid)
        } else if (this.componentType.match(/^\w*(frequencyilluminate)$/)) {
          this.frequencyilluminate.checkList.push(checked[j].frequencyid)
        } else if (this.componentType.match(/^\w*(frequencysearchandtrack)$/)) {
          this.frequencysearchandtrack.checkList.push(checked[j].frequencyid)
        }

      }

      //  this.targets.checkList.push(checkArr);

    }
    if (this.componentType.match(/^\w*comms$/)) {
      this.getBaseEntityDir(null, null, 252)//通信/数据链
    } else if (this.componentType.match(/^\w*sensors$/)) {
      this.getBaseEntityDir(null, null, 251)//传感器
    } else if (this.componentType.match(/^\w*mounts$/)) {
      this.getBaseEntityDir(null, null, 254)//挂架
    } else if (this.componentType.match(/^\w*loadouts$/)) {
      this.getBaseEntityDir(null, null, 256)//挂载方案
    } else if (this.componentType.match(/^\w*weapons$/)) {
      this.getBaseEntityDir(null, null, 6)//武器
    } else if (this.componentType.match(/^\w*propulsion$/)) {
      this.getBaseEntityDir(null, null, 253)//推进系统
    } else if (this.componentType.match(/^\w*warheads$/)) {
      this.getBaseEntityDir(null, null, 257)//推进系统
    }

    this.flgName = window.localStorage.getItem('username') //获取当前登录用户；
  },
  mounted() {
    this.initAngleEcharts()
    let data = this.componentData
    if (data.tableType.toLowerCase() == 'datasensorcapabilities' && data.tableData[0].hasOwnProperty('fakeTargetData')) {
      // 传感器能力中“生成假目标”类别特殊处理
      this.fakeTargetTableVisible = true
      let fakeData = []
      fakeData.push(data.tableData[0].fakeTargetData)
      this.fakeTargetData = fakeData
    } else {
      this.fakeTargetTableVisible = false
    }

  },

  methods: {
    // 20200628 邓康欣 下拉框中嵌套树形结构，选中树节点，更新输入框的值
    handleNodeClick(index, node) {
      // 选中下拉树中的节点后，更新下拉框的绑定值
      this.contentList.tableList[0].tableData[index].value = node.label
      this.contentList.tableList[0].tableData[index].treeId = node.id
    },
    // 20200628 邓康欣 根据组件名称查询组件信息
    searchComponent() {
      this.currentPage = 1
      this.pageSize = 10
      this.getComponentData()
    },
    // 获取组件数据
    getComponentData() {
      //数据类型如果是管理员admin选择默认为公有，普通角色为所有
      if (this.flgName == 'admin') {
        this.privatisation = '1'
      }
      let _this = this
      let newParams = new URLSearchParams()
      newParams.append('tableName', _this.componentType)
      newParams.append('currentPage', _this.currentPage)
      newParams.append('pageSize', _this.pageSize)
      newParams.append('createUser', window.localStorage.getItem('createUser'))   //添加创建人
      newParams.append('componentFlag', window.localStorage.getItem('componentFlag'))   //1-创建 2- 复制 3- 编辑 2022-4-22 暂时去掉
      newParams.append('flag', this.privatisation)  //筛选私有化

      // 搜索条件
      let componentId = this.componentSearchId
      newParams.append('componentId', typeof componentId === 'undefined' ? '' : componentId)
      if (_this.componentType.match(/^\w*fuel$/)) {
        newParams.append('componentType', _this.componentSearchType)
        newParams.append('componentCapacity', _this.componentSearchCapacity)
      } else if (_this.componentType.match(/^\w*(aircraftfacilities|dockingfacilities)$/)) {
        newParams.append('componentType', _this.componentSearchType)
      } else {
        newParams.append('componentName', _this.componentSearchName)
      }
      // console.info(_this.DirName);
      if (_this.DirName != undefined && _this.DirName != null && _this.DirName != '') {
        newParams.append('parentdirid', _this.DirId)
      }
      componentData(newParams)
        .then(res => {
          if (res.code == 200) {
            _this.copyComponentData = res.obj
            _this.totalNum = parseInt(res.obj.num)
            this.$nextTick(function () {
              this.initAngleEcharts()
            })
          } else {
            _this.$message.error(res.message)
          }
        })
        .catch(error => {
          _this.$message.error(error.toString())
        })
    },
    //每页条数修改后触发的方法
    handleSizeChange(val) {
      this.currentPage = 1
      this.pageSize = val
      // this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, this.currentPage, this.pageSize);
      //  this.getTableInfo(this.menuType, this.EntityTypeCode, this.nodeGuid, 1, this.pageSize);
      this.getComponentData()
    },
    //当前页修改后触发的方法
    handleCurrentChange(val) {
      this.currentPage = val
      this.getComponentData()
    },
    // 20200629 邓康欣 表格选中事件,控制为单选
    handleSelectionChange(val) {
      if (val.length > 1) {
        this.$refs.multipleTable.clearSelection()
        this.$refs.multipleTable.toggleRowSelection(val.pop())
        // console.log(val)
      } else {
        this.multipleSelection = val.pop()
      }
    },

    getBaseEntityDir(dirname, parentid, id) {
      let params = {
        'id': id,
        'parentid': parentid,
        'dirname': dirname
      }
      getBaseEntityList(params).then(res => {
        let obj = res.obj
        if (obj != null) {
          this.baseEntityDirList = obj
        }

      })
    },
    handleNodeClick1(val) {
      this.DirName = val.dirname
      this.DirId = val.id
      this.$refs.selectTree1.blur()
    },

    // 20200629 邓康欣 添加组件（前台增加，未提交后台）
    addComponentOp() {
      let componentType = this.componentType
      if (componentType == 'datasensorcapabilities' && this.copyComponentData.tableData[0].codeidid == 6001) {
        if (this.fakeTargetData[0].minNumber > this.fakeTargetData[0].maxNumber) {
          // 传感器能力中“生成假目标”类别特殊处理，限制输入值
          this.$message.error('数量最大值必须大于等于数量最小值')
          return
        }
      }
      // 前台对于添加的数据进行的组装
      if (componentType.match(/^\w*(signatures|wra|weapondamageability|detectability|opmodefeature|electronicreconnaissancerability|performance|codes|capabilities|frequencyilluminate|frequencysearchandtrack|targets|datasensorcapabilities)$/)) {
        let data = this.copyComponentData.tableData
        // console.log(this.copyComponentData.tableData,'888')
        if (componentType.match(/^\w*(targets)$/)) {
          let checkArr = this.targets.checkList
          let targetsdata = []
          for (var i = 0; i < checkArr.length; i++) {
            let pushData = {}
            pushData['codeidid'] = checkArr[i]
            for (var j = 0; j < data[0].data.length; j++) {
              if (data[0].data[j].value === checkArr[i]) {
                pushData['codeid'] = data[0].data[j].label
              }
            }
            console.info(checkArr[i])
            targetsdata.push(pushData)
          }
          this.$emit('addComponentData', targetsdata)
        } else if (componentType.match(/^\w*(codes)$/)) {
          let checkArr = this.codes.checkList
          let codesdata = []
          for (var i = 0; i < checkArr.length; i++) {
            let pushData = {}
            pushData['codeidid'] = checkArr[i]
            for (var j = 0; j < data[0].data.length; j++) {
              if (data[0].data[j].value === checkArr[i]) {
                pushData['codeid'] = data[0].data[j].label
              }
            }
            console.info(checkArr[i])
            codesdata.push(pushData)
          }
          this.$emit('addComponentData', codesdata)
        } else if (componentType.match(/^\w*(capabilities)$/) && componentType != 'datasensorcapabilities') {
          let checkArr = this.capabilities.checkList
          let capabilitiesdata = []
          for (var i = 0; i < checkArr.length; i++) {
            let pushData = {}
            pushData['codeidid'] = checkArr[i]
            for (var j = 0; j < data[0].data.length; j++) {
              if (data[0].data[j].value === checkArr[i]) {
                pushData['codeid'] = data[0].data[j].label
              }
            }
            console.info(checkArr[i])
            capabilitiesdata.push(pushData)

          }
          this.$emit('addComponentData', capabilitiesdata)
        } else if (componentType.match(/^\w*(frequencyilluminate)$/)) {
          let checkArr = this.frequencyilluminate.checkList
          let frequencyilluminatedata = []
          for (var i = 0; i < checkArr.length; i++) {
            let pushData = {}
            pushData['frequencyid'] = checkArr[i]
            for (var j = 0; j < data[0].data.length; j++) {
              if (data[0].data[j].value === checkArr[i]) {
                pushData['frequency'] = data[0].data[j].label
              }
            }
            console.info(checkArr[i])
            frequencyilluminatedata.push(pushData)
          }
          this.$emit('addComponentData', frequencyilluminatedata)
        } else if (componentType.match(/^\w*(frequencysearchandtrack)$/)) {
          let checkArr = this.frequencysearchandtrack.checkList
          let frequencysearchandtrackdata = []
          for (var i = 0; i < checkArr.length; i++) {
            let pushData = {}
            pushData['frequencyid'] = checkArr[i]
            for (var j = 0; j < data[0].data.length; j++) {
              if (data[0].data[j].value === checkArr[i]) {
                pushData['frequency'] = data[0].data[j].label
              }
            }
            console.info(checkArr[i])
            frequencysearchandtrackdata.push(pushData)

          }
          this.$emit('addComponentData', frequencysearchandtrackdata)
        } else {
          let pushData = {}
          for (var i = 0; i < data.length; i++) {
            if (data[i].valuetype === 'checkbox' || ('' !== data[i].value && null !== data[i].value)) {
              let columnName = data[i].columnname.toLowerCase()
              if (data[i].valuetype === 'checkbox' && data[i].value !== true) {
                pushData[columnName] = false
              } else {
                pushData[columnName] = data[i].value
                if (data[i].valuetype == 'combobox') {
                  columnName += 'id'
                  pushData[columnName] = data[i][columnName]
                  if (componentType == 'datasensorcapabilities' && pushData[columnName] == 6001) {
                    // 传感器能力中“生成假目标”类别特殊处理，放入假目标配置数据
                    // console.log('我是最后进行的判断数据')
                    // console.log(this.fakeTargetData[0])

                    pushData.fakeTargetData = this.fakeTargetData[0]
                  }
                }
              }
            } else {
              this.$message.warning('选项不能为空，请输入或者选择数据')
              return
            }
          }
          this.$emit('addComponentData', pushData)
        }

      } else {
        let selections = this.multipleSelection
        if (!selections || selections.length == 0) {
          this.$message.error('请选择要添加的组件')
        } else {
          // 添加组件页，属性对应关系：id(组件的id)—componentid，guid(组件的guid)—componentguid
          if (componentType.match(/^\w*loadoutweapons$/) || componentType.match(/^\w*weapons$/)) {
            selections.weaponid = selections.id
            selections.weaponguid = selections.guid
          } else {
            selections.componentid = selections.id
            selections.componentguid = selections.guid
          }

          if (componentType.match(/^\w*sensors$/) || componentType == 'datamountdirectors') {  //传感器添加走的是这里面
            let hasAngle = false
            let props = Object.keys(this.fourEchartData)
            for (var i = 0; i < props.length; i++) {
              if (this.fourEchartData[props[i]] === 1) {
                hasAngle = true
              }
            }
            if (hasAngle) {
              Object.assign(selections, this.fourEchartData)
            } else {
              this.$message.error('请设置探测或者跟踪照射的相关角度')
              return
            }
          } else if (componentType.match(/^\w*mounts$/)) {
            Object.assign(selections, this.oneEchartData)
          } else if (componentType.match(/^\w*loadoutweapons$/)) {
            if (this.defaultLoadQuantity > this.maxLoadQuantity) {
              this.$message.error('默认装载数量不能大于最大装载数量')
              return
            }
            selections['defaultload'] = this.defaultLoadQuantity
            selections['maxload'] = this.maxLoadQuantity
            selections['rof'] = this.dispensedInterval
            selections['multiple'] = this.ammunitionBase
            selections['optional'] = this.optional
            selections['internal'] = this.internal
          } else if (componentType.match(/^\w*loadoutmissionprofile$/)) {
            if (this.defaultLoadQuantity > this.maxLoadQuantity) {
              this.$message.error('默认装载数量不能大于最大装载数量')
              return
            }
            selections['defaultload'] = this.defaultLoadQuantity
            selections['maxload'] = this.maxLoadQuantity
            selections['rof'] = this.dispensedInterval
            selections['multiple'] = this.ammunitionBase
            selections['optional'] = this.optional
            selections['internal'] = this.internal

          } else if (componentType.match(/^\w*weapons$/)) {
            if (this.defaultLoadQuantity > this.maxLoadQuantity) {
              this.$message.error('默认装载数量不能大于最大装载数量')
              return
            }
            selections['defaultload'] = this.defaultLoadQuantity
            selections['maxload'] = this.maxLoadQuantity
            selections['rof'] = this.dispensedInterval
            selections['multiple'] = this.ammunitionBase
          } else if (componentType.match(/^\w*comms$/)) {
            if (!selections.parentspecific) {
              // 当这列值不存在时，赋值为false
              selections.parentspecific = false
            }
          }

          // 把不需要的数据删除，避免引起误解
          selections['stealthTarget'] = this.guidance.stealthTarget
          selections['smallReflectingTarget'] = this.guidance.smallReflectingTarget
          selections['mediumReflectingTarget'] = this.guidance.mediumReflectingTarget
          selections['largeReflectingTarget'] = this.guidance.largeReflectingTarget

          // delete selections.id;  //2022.1.4  删除的id 的后果是选中后再取消查不到id， 列表选项#DBID为空
          delete selections.guid
          console.log(selections, '123456789')
          this.$emit('addComponentData', selections)
        }
      }
    },
    // 20200629 邓康欣 初始化图表
    initAngleEcharts() {
      let _this = this
      if (_this.componentType.match(/^\w*sensors$/) || _this.componentType == 'datamountdirectors') {
        let azimuth1Chart = echartInit('azimuth1')
        azimuth1Chart.setOption({
          backgroundColor: 'white',
          title: {
            text: '探测方位角',
            x: 'center',
            top: 0
          },
          tooltip: {
            trigger: 'item',
            formatter: '{a}<br/>{b}:{d}%'
          },
          series: [
            {
              name: '探测',
              type: 'pie',
              radius: '50%',
              center: ['50%', '50%'],
              data: this.detectValue
            }
          ]
        })
        azimuth1Chart.on('click', this.clickAzimuth1)
        let azimuth2Chart = echartInit('azimuth2')
        azimuth2Chart.setOption({
          backgroundColor: 'white',
          title: {
            text: '跟踪/照射方位角',
            x: 'center',
            top: 0
          },
          tooltip: {
            trigger: 'item',
            formatter: '{a}<br/>{b}:{d}%'
          },
          series: [
            {
              name: '跟踪/照射',
              type: 'pie',
              radius: '50%',
              center: ['50%', '50%'],
              data: this.trackValue
            }
          ]
        })
        azimuth2Chart.on('click', this.clickAzimuth2)
        let pitchAngle1Chart = echartInit('pitchAngle1')
        pitchAngle1Chart.setOption({
          backgroundColor: 'white',
          title: {
            text: '探测俯仰角',
            x: 'center',
            top: 0
          },
          tooltip: {
            trigger: 'item',
            formatter: '{a}<br/>{b}:{d}%'
          },
          series: [
            {
              name: '探测',
              type: 'pie',
              radius: '50%',
              center: ['50%', '50%'],
              data: this.dPAValue
            }
          ]
        })
        pitchAngle1Chart.on('click', this.clickPitchAngle1)
        let pitchAngle2Chart = echartInit('pitchAngle2')
        pitchAngle2Chart.setOption({
          backgroundColor: 'white',
          title: {
            text: '跟踪/照射俯仰角',
            x: 'center',
            top: 0
          },
          tooltip: {
            trigger: 'item',
            formatter: '{a}<br/>{b}:{d}%'
          },
          series: [
            {
              name: '跟踪/照射',
              type: 'pie',
              radius: '50%',
              center: ['50%', '50%'],
              data: this.tPAValue
            }
          ]
        })
        pitchAngle2Chart.on('click', this.clickPitchAngle2)
      } else if (_this.componentType.match(/^\w*mounts$/)) {
        let azimuth3Chart = echartInit('azimuth3')
        azimuth3Chart.setOption({
          backgroundColor: 'white',
          title: {
            text: '探测方位角',
            x: 'center',
            top: 0
          },
          tooltip: {
            trigger: 'item',
            formatter: '{a}<br/>{b}:{d}%'
          },
          series: [
            {
              name: '探测',
              type: 'pie',
              radius: '50%',
              center: ['50%', '50%'],
              data: this.mountDetectValue
            }
          ]
        })
        azimuth3Chart.on('click', this.clickAzimuth3)
      }
    },
    // 20200629 邓康欣 全选探测方位角（val为checkbox的更新值）
    checkAllAzimuth1(val) {
      if (val) {
        // 全选
        for (var i = 0; i < 16; i++) {
          this.detectValue[i].itemStyle = { color: '#00C1B3' }
          this.detectValue[i].value = 1
          this.fourEchartData[this.detectValue[i].name.toLowerCase()] = 1
        }
        this.azimuth1Value = true
        this.initAngleEcharts()
      } else {
        // 取消全选
        for (var i = 0; i < 16; i++) {
          this.detectValue[i].itemStyle = { color: '#848b99' }
          this.detectValue[i].value = 0
          this.fourEchartData[this.detectValue[i].name.toLowerCase()] = 0
        }
        this.azimuth1Value = false
        this.initAngleEcharts()
      }
    },
    // 20200629 邓康欣 全选跟踪照射方位角
    checkAllAzimuth2(val) {
      if (val) {
        // 全选
        for (var i = 0; i < 16; i++) {
          this.trackValue[i].itemStyle = { color: '#00C1B3' }
          this.trackValue[i].value = 1
          this.fourEchartData[this.trackValue[i].name.toLowerCase()] = 1
        }
        this.azimuth2Value = true
        this.initAngleEcharts()
      } else {
        // 取消全选
        for (var i = 0; i < 16; i++) {
          this.trackValue[i].itemStyle = { color: '#848b99' }
          this.trackValue[i].value = 0
          this.fourEchartData[this.trackValue[i].name.toLowerCase()] = 0
        }
        this.azimuth2Value = false
        this.initAngleEcharts()
      }
    },
    // 20200629 邓康欣 全选探测俯仰角
    checkAllPA1(val) {
      if (val) {
        // 全选
        for (var i = 0; i < 8; i++) {
          this.dPAValue[i].itemStyle = { color: '#00C1B3' }
          this.dPAValue[i].value = 1
          this.fourEchartData[this.dPAValue[i].name.toLowerCase()] = 1
        }
        for (var i = 8; i < 16; i++) {
          this.dPAValue[i].value = 1
        }
        this.PA1Value = true
        this.initAngleEcharts()
      } else {
        // 取消全选
        for (var i = 0; i < 8; i++) {
          this.dPAValue[i].itemStyle = { color: '#848b99' }
          this.dPAValue[i].value = 0
          this.fourEchartData[this.dPAValue[i].name.toLowerCase()] = 0
        }
        for (var i = 8; i < 16; i++) {
          this.dPAValue[i].value = 0
        }
        this.PA1Value = false
        this.initAngleEcharts()
      }
    },
    // 20200629 邓康欣 全选跟踪照射俯仰角
    checkAllPA2(val) {
      if (val) {
        // 全选
        for (var i = 0; i < 8; i++) {
          this.tPAValue[i].itemStyle = { color: '#00C1B3' }
          this.tPAValue[i].value = 1
          this.fourEchartData[this.tPAValue[i].name.toLowerCase()] = 1
        }
        for (var i = 8; i < 16; i++) {
          this.tPAValue[i].value = 1
        }
        this.PA2Value = true
        this.initAngleEcharts()
      } else {
        // 取消全选
        for (var i = 0; i < 8; i++) {
          this.tPAValue[i].itemStyle = { color: '#848b99' }
          this.tPAValue[i].value = 0
          this.fourEchartData[this.tPAValue[i].name.toLowerCase()] = 0
        }
        for (var i = 8; i < 16; i++) {
          this.tPAValue[i].value = 0
        }
        this.PA2Value = false
        this.initAngleEcharts()
      }
    },
    // 20200629 邓康欣 挂架的探测角度设置
    checkAllAzimuth3(val) {
      if (val) {
        // 全选
        for (var i = 0; i < 16; i++) {
          this.mountDetectValue[i].itemStyle = { color: '#00C1B3' }
          this.mountDetectValue[i].value = 1
          this.oneEchartData[this.mountDetectValue[i].name.toLowerCase()] = 1
        }
        this.azimuth3Value = true
        this.initAngleEcharts()
      } else {
        // 取消全选
        for (var i = 0; i < 16; i++) {
          this.mountDetectValue[i].itemStyle = { color: '#848b99' }
          this.mountDetectValue[i].value = 0
          this.oneEchartData[this.mountDetectValue[i].name.toLowerCase()] = 0
        }
        this.azimuth3Value = false
        this.initAngleEcharts()
      }
    },
    // 20200629 邓康欣 点击饼状图的某一块，显示和值变化
    clickAzimuth1(param) {
      this.azimuth1Value = false
      if (this.detectValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.detectValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.fourEchartData[this.detectValue[param.dataIndex].name.toLowerCase()] = 0
      } else {
        this.detectValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.fourEchartData[this.detectValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
    },
    clickAzimuth2(param) {
      if (this.trackValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.trackValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.fourEchartData[this.trackValue[param.dataIndex].name.toLowerCase()] = 0
      } else {
        this.trackValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.fourEchartData[this.trackValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
    },
    clickPitchAngle1(param) {
      if (this.dPAValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.dPAValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.fourEchartData[this.dPAValue[param.dataIndex].name.toLowerCase()] = 0
      } else if (this.dPAValue[param.dataIndex].itemStyle.color == '#848b99') {
        this.dPAValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.fourEchartData[this.dPAValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
    },
    clickPitchAngle2(param) {
      if (this.tPAValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.tPAValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.fourEchartData[this.tPAValue[param.dataIndex].name.toLowerCase()] = 0
      } else if (this.tPAValue[param.dataIndex].itemStyle.color == '#848b99') {
        this.tPAValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.fourEchartData[this.tPAValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
    },
    clickAzimuth3(param) {
      if (this.mountDetectValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.mountDetectValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.oneEchartData[this.mountDetectValue[param.dataIndex].name.toLowerCase()] = 0
      } else {
        this.mountDetectValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.oneEchartData[this.mountDetectValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
    },
    // 取消操作，设置添加弹框消失
    cancleOp() {
      this.$emit('cancleAddDialog')
    },
    // 20200702 邓康欣 处理下拉选类型数据的添加
    selectChange(index, item) {
      this.copyComponentData.tableData[index].value = item.label
      let name = this.copyComponentData.tableData[index].columnname.toLowerCase() + 'id'
      this.copyComponentData.tableData[index][name] = item.value
      if (this.componentType == 'datasensorcapabilities' && item.value == 6001) {
        // 传感器能力中“生成假目标”类别特殊处理
        this.fakeTargetTableVisible = true
      } else {
        this.fakeTargetTableVisible = false
      }
    },
    handleChange(index) {
      console.info(this.checkedEquipments[index])
      this.checkEquipArr = []
      let arr = this.checkedEquipments

    },
    //控制列表的宽度
    cloumnWidth(index) {
      if (index == 0) {
        return 60
      }
    },
    //选择是否设置
    setUp() {
      if (this.guidancechange == '1') {
        this.guidance.stealthTarget = 0 //导引头
        this.guidance.smallReflectingTarget = 0 //导引头
        this.guidance.mediumReflectingTarget = 0 //导引头
        this.guidance.largeReflectingTarget = 0 //导引头
      }
    }
  }
}
</script>

<style scoped>
.inputStyle {
  width: 100px;
}

.tr1 {
  width: 700px;
  line-height: 45px;
}

.tr2 {
  width: 700px;
  /*line-height:45px;*/
}

.tr1 .td1 {
  width: 100px;
  text-align: center;
  border-bottom: 1px solid #eee;
  border-left: 1px solid #eee;
  border-top: 1px solid #eee;
  background: #FAFAFA;
}

.tr1 .td2 {
  width: 600px;
  text-align: center;
  border-bottom: 1px solid #eee;
  border-left: 1px solid #eee;
  border-top: 1px solid #eee;
  background: #FAFAFA;
}

.tr1 .td3 {
  width: 500px;
  border-bottom: 1px solid #eee;
  border-right: 1px solid #eee;
  border-top: 1px solid #eee;
  background: #FAFAFA;
}

.tr2 .td1 {
  width: 100px;
  text-align: center;
  border-right: 1px solid #eee;
  border-bottom: 1px solid #eee;
  border-left: 1px solid #eee;
}

.td2 {
  width: 400px;
  text-align: center;
  border-right: 1px solid #eee;
  border-bottom: 1px solid #eee;
}

.td3 {
  width: 700px;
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
