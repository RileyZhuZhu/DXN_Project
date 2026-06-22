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
            <div v-if="componentFlag=='add'|| componentFlag=='replace'">
                <span style="float: right;margin: 1% 0%">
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
                       >
                   </el-pagination>
               </span>
           </div>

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
            <div v-if="componentFlag=='add'|| componentFlag=='replace'">
                <span style="float: right;margin: 1% 0%">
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
            </div>

        </span>
    <span v-else-if="componentType.match(/^\w*loadouts$/)">
            <div>
               <span style="float: right;margin: 1% 0%">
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

                          :prop="item.prop"
                          :type="item.type=='index'?'index':''"
                          :label="item.label"
                          :show-overflow-tooltip="true"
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
                <span style="font-size: 14px;display: inline-block; margin-bottom:10px;font-weight:bold;">弹型弹量详情</span>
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
                      prop="Name"
                      label="武器名称"
                    ></el-table-column>
                    <el-table-column
                      prop="DL"
                      label="默认武器装载数量"
                      width="100"
                    ></el-table-column>
                    <el-table-column
                      prop="ML"
                      label="最大武器装载数量"
                      width="100"
                    ></el-table-column>
                  <!-- <el-table-column prop="rof" label="发射间隔（秒）" width="120"></el-table-column>
                    <el-table-column prop="multiple" label="发射单元容量" width="120"></el-table-column>
                    <el-table-column prop="optional" label="可选" :formatter="valueFormatter"></el-table-column>
                    <el-table-column prop="internal" label="内部" :formatter="valueFormatter"></el-table-column> -->
                </el-table>
            </div>
        </span>
    <span v-else-if="componentType.match(/^\w*comms$/)">
            <span style="float: right;margin: 1% 0%">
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
                     <el-checkbox
                       v-model="commsPS"
                       style="margin-left:15px;"
                     >通信支持协同作战</el-checkbox>
                </span>

                <el-table
                  :row-style="{height:'20px'}"
                  :cell-style="{padding:'0px'}"
                  S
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
    <span v-else-if="componentType.match(/^\w*(wra|weapondamageability|detectability|opmodefeature|electronicreconnaissancerability|performance|datasensorcapabilities$)$/)">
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
    <span v-else-if="componentType.match(/^\w*(signatures)$/)">
            <el-form
              ref="XSections"
              :model="XSections"
              label-width="100px"
            >
                <el-form-item
                  label="类型 :"
                  prop="Type"
                >
                  <el-select
                    v-model="XSections.Type"
                    style="width:80%;"
                  >
                      <el-option
                        v-for="(item , index) in signaturesData"
                        :label="item.Description"
                        :value="item.Type"
                        :key="index"
                      ></el-option>
                  </el-select>
                </el-form-item>
                <el-form-item
                  label="正面 :"
                  prop="Front"
                >
                    <el-input
                      v-model="XSections.Front"
                      placeholder="请输入"
                      style="width:80%;"
                    ></el-input>
                </el-form-item>
                <el-form-item
                  label="侧面 :"
                  prop="Side"
                >
                   <el-input
                     v-model="XSections.Side"
                     placeholder="请输入"
                     style="width:80%;"
                   ></el-input>
                </el-form-item>
                <el-form-item
                  label="后面 :"
                  prop="Rear"
                >
                   <el-input
                     v-model="XSections.Rear"
                     placeholder="请输入"
                     style="width:80%;"
                   ></el-input>
                </el-form-item>
                <el-form-item
                  label="前面 :"
                  prop="Top"
                >
                    <el-input
                      v-model="XSections.Top"
                      placeholder="请输入"
                      style="width:80%;"
                    ></el-input>
                 </el-form-item>

              </el-form>
        </span>
    <span v-else-if="componentType.match(/^\w*(propulsion|warheads|magazines|directors|sensorgroups|fuel|aircraftfacilities|dockingfacilities)$/)">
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
                    <span>所属分类888: </span>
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
          style="width: 100%;margin-bottom: 3%;padding-left:120px; box-sizing: border-box;"
        >
            <el-checkbox-group
              v-model="targets.checkList"
              @change="handleChange"
            >
                    <el-col :span="10">
                        <div style="width:630px;">
                            <el-checkbox
                              style="width:45%; display: inline-block; "
                              v-for="data in copyComponentData.tableData"
                              :label="data.CodeId"
                              :key="data.CodeId"
                            >
                                {{ data.Name }}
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
          style="width: 100%;margin-bottom: 3%;"
        >
            <el-checkbox-group
              v-model="codes.checkList"
              @change="handleChange"
            >
                    <el-col :span="12">
                        <div style="width:930px; ">
                            <el-checkbox
                              style="min-width:45%; display: inline-block; "
                              v-for="data in copyComponentData.tableData"
                              :label="data.CodeId"
                              :key="data.CodeId"
                            >
                                {{ data.Description }}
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
import { componentData, getBaseEntityList, entityInfo } from '@/api/baseData'
import { queryComponent, queryDataWarHeadList } from '@/api/experimentalDesign'

const uuidv4 = require('uuid/v4')

export default {
  name: 'AddComponentPage1',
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
      commsPS: false, //通信支持协同作战
      //当前页数
      currentPage: 1,
      //每页条数
      pageSize: 10,
      //每页条数下拉框
      pageList: [10, 20, 30, 100],
      //总条数
      totalNum: 0,
      XSections: {  //信号特证
        Type: '',
        Front: '', //正面
        Side: '', //侧面R
        Rear: '', //后面T
        Top: '', //前面
        Description: ''
      },
      signaturesData: [], //信号特征类型数据
      GUID: '',//接收选中的武器装备id
      componentFlag: '', //操作类型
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
      trackName: ['SB1', 'SB2', 'SMF1', 'SMF2', 'SMA1', 'SMA2', 'SS1', 'SS2', 'PS1', 'PS2', 'PMA1', 'PMA2', 'PMF1', 'PMF2', 'PB1', 'PB2'],
      // 跟踪照射方位角数据
      trackValue: [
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
      // 探测俯仰角名称
      dPAName: ['PA1', 'PA2', 'PA3', 'PA4', 'PA5', 'PA6', 'PA7', 'PA8'],
      // 探测俯仰角数据
      dPAValue: [
        { name: 'PA1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA3', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA4', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA5', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA6', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA7', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA8', value: 1, itemStyle: { color: '#00C1B3' } },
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
      tPAName: ['PA1', 'PA2', 'PA3', 'PA4', 'PA5', 'PA6', 'PA7', 'PA8'],
      // 跟踪照射俯仰角数据
      tPAValue: [
        { name: 'PA1', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA2', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA3', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA4', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA5', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA6', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA7', value: 1, itemStyle: { color: '#00C1B3' } },
        { name: 'PA8', value: 1, itemStyle: { color: '#00C1B3' } },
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
      CovData: {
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
      Cov_IllData: {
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
      PtcData: {
        'pa1': 1,
        'pa2': 1,
        'pa3': 1,
        'pa4': 1,
        'pa5': 1,
        'pa6': 1,
        'pa7': 1,
        'pa8': 1
      },
      Ptc_Track: {
        'pa1': 1,
        'pa2': 1,
        'pa3': 1,
        'pa4': 1,
        'pa5': 1,
        'pa6': 1,
        'pa7': 1,
        'pa8': 1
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
      guidancechange: '1',
      cWeapontargets: [
        { 'CodeId': 1001, 'type': 'IsAircraft' },//飞机
        { 'CodeId': 2001, 'type': 'IsSurfaceShip' },//水面舰艇
        { 'CodeId': 2002, 'type': 'IsSubsurface' },//潜艇
        { 'CodeId': 1003, 'type': 'IsGuidedWeapon' },//导弹与制导炸弹
        { 'CodeId': 1004, 'type': 'IsSatellite' },//卫星
        { 'CodeId': 3004, 'type': 'IsRadar' },//雷达
        { 'CodeId': 3003, 'type': 'IsRunway' },//跑道
        { 'CodeId': 3001, 'type': 'IsSoftLandStructures' },//地面建筑物(软)
        { 'CodeId': 3002, 'type': 'IsHardLandStructures' },// 地面建筑物(硬)
        { 'CodeId': 2004, 'type': 'IsTorpedoe' },//鱼雷
        { 'CodeId': 2003, 'type': 'IsMine' },//水雷
        { 'CodeId': 1002, 'type': 'IsHelicopter' },//直升机
        { 'CodeId': 4001, 'type': 'IsSoftMobileUnit' },// 机动平台(软)
        { 'CodeId': 4002, 'type': 'IsHardMobileUnit' },//机动平台(硬)
        { 'CodeId': 5001, 'type': 'IsUnderwaterStructure' },//水下目标
        { 'CodeId': 1005, 'type': 'IsCounterRAM' },//C-RAM
        { 'CodeId': 9001, 'type': 'IsAirfield' }//空军基地
      ]
    }
  },
  created() {
    this.seeker = window.localStorage.getItem('applyType')
    this.copyComponentData = JSON.parse(JSON.stringify(this.componentData))
    let index = this.componentIndex
    let checked = this.copyContentList
    this.componentFlag = this.copyComponentData.componentFlag//判断是什么类型 add edit
    this.totalNum = parseInt(this.copyComponentData.count)
    this.componentType = this.copyComponentData.componentType.toLowerCase()
    this.commsPS = false
    this.GUID = this.copyComponentData.guid
    if (checked.length > 0) {
      // 初始化默认选中状态
      let checkArr = []
      for (let j = 0; j < checked.length; j++) {
        checkArr.push(checked[j].frequencyid)
        // 初始化有效目标 2021-12-23 Ly
        if (this.componentType.match(/^\w*targets$/)) {
          this.targets.checkList.push(checked[j].CodeId)
        } else if (this.componentType.match(/^\w*(codes)$/)) {
          this.codes.checkList.push(checked[j].CodeId)
        } else if (this.componentType.match(/^\w*(capabilities)$/) && this.componentType != 'datasensorcapabilities') {
          this.capabilities.checkList.push(checked[j].codeidid)
        } else if (this.componentType.match(/^\w*(frequencyilluminate)$/)) {
          this.frequencyilluminate.checkList.push(checked[j].frequencyid)
        } else if (this.componentType.match(/^\w*(frequencysearchandtrack)$/)) {
          this.frequencysearchandtrack.checkList.push(checked[j].frequencyid)
        } else if (this.componentType.match(/^\w*(signatures)$/)) {  //信号特征去重
          //信号特征类型去重显示
          this.copyComponentData.tableData.forEach((item, index) => {
            if (item.Type == checked[j].Type) {
              this.copyComponentData.tableData.splice(index, 1)
            }
          })
          this.XSections = {  //信号特证
            Type: '',
            Front: '', //正面
            Side: '', //侧面R
            Rear: '', //后面T
            Top: '', //前面
            Description: ''
          }
          this.signaturesData = this.copyComponentData.tableData
        }
      }
      if (this.componentFlag == 'edit' || this.componentFlag == 'replace') {
        if (this.componentType.match(/^\w*(mounts)$/)) {
          console.log(checked[0])
          let str = checked[0].Cov.Seg
          if (str == '360') {
            for (var i = 0; i < 16; i++) {
              this.mountDetectValue[i].itemStyle = { color: '#00C1B3' }
              this.mountDetectValue[i].value = 1
              this.oneEchartData[this.mountDetectValue[i].name.toLowerCase()] = 1
            }
            this.azimuth3Value = true
            this.$nextTick(() => {
              this.initAngleEcharts()
            })
          } else {
            this.azimuth3Value = false
            let list = []
            list = str.split(',')
            this.mountDetectValue.forEach((item) => {
              let flag = list.filter((item1) => item1 == item.name)
              if (flag.length == 1) {
                item.itemStyle = { color: '#00C1B3' }
                item.value = 1
                this.oneEchartData[item.name.toLowerCase()] = 1
              } else {
                item.itemStyle = { color: '#848b99' }
                item.value = 1
                this.oneEchartData[item.name.toLowerCase()] = 0
              }
            })
            this.$nextTick(() => {
              this.initAngleEcharts()
            })
          }
        } else if (this.componentType.match(/^\w*(sensors)$/)) {
          let str = checked[0].Cov.Seg
          if (str == '360') {
            for (var i = 0; i < 16; i++) {
              this.detectValue[i].itemStyle = { color: '#00C1B3' }
              this.detectValue[i].value = 1
              this.CovData[this.detectValue[i].name.toLowerCase()] = 1
            }
            this.azimuth1Value = true
            this.$nextTick(() => {
              this.initAngleEcharts()
            })
          } else {
            this.azimuth1Value = false
            let list = []
            list = str.split(',')
            this.detectValue.forEach((item) => {
              let flag = list.filter((item1) => item1 == item.name)
              if (flag.length == 1) {
                item.itemStyle = { color: '#00C1B3' }
                item.value = 1
                this.CovData[item.name.toLowerCase()] = 1
              } else {
                item.itemStyle = { color: '#848b99' }
                item.value = 1
                this.CovData[item.name.toLowerCase()] = 0
              }
            })
            this.$nextTick(() => {
              this.initAngleEcharts()
            })
          }
          let str1 = checked[0].Cov_Ill.Seg
          if (str1 == '360') {
            for (var i = 0; i < 16; i++) {
              this.trackValue[i].itemStyle = { color: '#00C1B3' }
              this.trackValue[i].value = 1
              this.Cov_IllData[this.trackValue[i].name.toLowerCase()] = 1
            }
            this.azimuth2Value = true
            this.$nextTick(() => {
              this.initAngleEcharts()
            })
          } else {
            this.azimuth2Value = false
            let list = []
            list = str1.split(',')
            this.trackValue.forEach((item) => {
              let flag = list.filter((item1) => item1 == item.name)
              if (flag.length == 1) {
                item.itemStyle = { color: '#00C1B3' }
                item.value = 1
                this.Cov_IllData[item.name.toLowerCase()] = 1
              } else {
                item.itemStyle = { color: '#848b99' }
                item.value = 1
                this.Cov_IllData[item.name.toLowerCase()] = 0
              }
            })
            this.$nextTick(() => {
              this.initAngleEcharts()
            })
          }
          let str2 = checked[0].Ptc.Seg
          if (str2 == '180') {
            for (var i = 0; i < 8; i++) {
              this.dPAValue[i].itemStyle = { color: '#00C1B3' }
              this.dPAValue[i].value = 1
              this.PtcData[this.dPAValue[i].name.toLowerCase()] = 1
            }
            for (var i = 8; i < 16; i++) {
              this.dPAValue[i].value = 1
            }
            this.PA1Value = true
            this.$nextTick(() => {
              this.initAngleEcharts()
            })
          } else {
            this.PA1Value = false
            let list = []
            list = str2.split(',')
            this.dPAValue.forEach((item) => {
              let flag = list.filter((item1) => item1 == item.name)
              if (flag.length == 1) {
                item.itemStyle = { color: '#00C1B3' }
                item.value = 1
                this.PtcData[item.name.toLowerCase()] = 1
              } else {
                if (item.itemStyle.color == '#fff') {
                  for (var i = 8; i < 16; i++) {
                    this.dPAValue[i].value = 1
                  }
                } else {
                  item.itemStyle = { color: '#848b99' }
                  item.value = 1
                  this.PtcData[item.name.toLowerCase()] = 0
                }

              }
            })
            this.$nextTick(() => {
              this.initAngleEcharts()
            })
          }
          let str3 = checked[0].Ptc_Track.Seg
          if (str3 == '180') {
            for (var i = 0; i < 8; i++) {
              this.tPAValue[i].itemStyle = { color: '#00C1B3' }
              this.tPAValue[i].value = 1
              this.Ptc_Track[this.tPAValue[i].name.toLowerCase()] = 1
            }
            for (var i = 8; i < 16; i++) {
              this.tPAValue[i].value = 1
            }
            this.PA2Value = true
            this.$nextTick(() => {
              this.initAngleEcharts()
            })
          } else {
            this.PA2Value = false
            let list = []
            list = str3.split(',')
            this.tPAValue.forEach((item) => {
              let flag = list.filter((item1) => item1 == item.name)
              if (flag.length == 1) {
                item.itemStyle = { color: '#00C1B3' }
                item.value = 1
                this.Ptc_Track[item.name.toLowerCase()] = 1
              } else {
                if (item.itemStyle.color == '#fff') {
                  for (var i = 8; i < 16; i++) {
                    this.tPAValue[i].value = 1
                  }
                } else {
                  item.itemStyle = { color: '#848b99' }
                  item.value = 1
                  this.Ptc_Track[item.name.toLowerCase()] = 0
                }
              }
            })
            this.$nextTick(() => {
              this.initAngleEcharts()
            })
          }
        }
      }
      //  this.targets.checkList.push(checkArr);
    } else {
      this.signaturesData = this.copyComponentData.tableData
    }

  },
  mounted() {
    this.initAngleEcharts()
    let data = this.componentData
    // if (data.tableType.toLowerCase() == 'datasensorcapabilities' && data.tableData[0].hasOwnProperty("fakeTargetData")) {
    //     // 传感器能力中“生成假目标”类别特殊处理
    //     this.fakeTargetTableVisible = true;
    //     let fakeData = [];
    //     fakeData.push(data.tableData[0].fakeTargetData);
    //     this.fakeTargetData = fakeData;
    //     console.log(this.fakeTargetData,'123456')
    // } else {
    //     this.fakeTargetTableVisible = false;
    // }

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
      console.log(componentType, 'componentType')
      //数据类型如果是管理员admin选择默认为公有，普通角色为所有
      if (this.flgName == 'admin') {
        this.privatisation = '1'
      }
      let _this = this
      let newParams = new URLSearchParams()
      newParams.append('tableName', _this.componentType)
      newParams.append('currentPage', _this.currentPage)
      newParams.append('pageSize', _this.pageSize)
      newParams.append('componentId ', '')  //筛选私有化
      newParams.append('componentName ', '')  //筛选私有化
      // newParams.append("createUser", window.localStorage.getItem('createUser'));   //添加创建人
      // newParams.append("componentFlag", window.localStorage.getItem('componentFlag'));   //1-创建 2- 复制 3- 编辑 2022-4-22 暂时去掉
      // newParams.append("flag", this.privatisation);  //筛选私有化
      if (_this.componentType.match(/^\w*(loadouts)$/)) {// 只用于挂载方案
        newParams.append('guid', this.GUID)  //
      }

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
      queryComponent(newParams)
        .then(res => {
          if (res.code == 200) {
            _this.copyComponentData = res.obj
            _this.totalNum = parseInt(res.obj.count)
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
    //2023-4-17 装备设置-添加数据
    addComponentOp() {
      let componentType = this.componentType
      console.log(componentType, ' 类型')
      //属性数据
      if (componentType.match(/^\w*(codes)$/)) {
        let data = this.copyComponentData.tableData
        let checkArr = this.codes.checkList
        let codesdata = []
        for (var i = 0; i < checkArr.length; i++) {
          let pushData = {}
          pushData['CodeId'] = checkArr[i]
          for (var j = 0; j < data.length; j++) {
            if (data[j].CodeId === checkArr[i]) {
              pushData['CodeId'] = data[j].CodeId
              pushData['Description'] = data[j].Description
            }
          }
          codesdata.push(pushData)
        }
        this.$emit('addComponentData', codesdata)
      } else if (componentType.match(/^\w*(fuel)$/)) {
        let selections = this.multipleSelection
        if (!selections || selections.length == 0) {
          this.$message.error('请选择要添加的组件')
        } else {
          let uuid = uuidv4()
          selections['ID'] = uuid
          this.$emit('addComponentData', selections)
        }
      } else if (componentType.match(/^\w*(targets)$/)) {
        let checkArr = this.targets.checkList
        let data = this.copyComponentData.tableData
        let targetsdata = []
        for (var i = 0; i < checkArr.length; i++) {
          let pushData = {}
          pushData['CodeId'] = checkArr[i]
          for (var j = 0; j < data.length; j++) {
            if (data[j].CodeId === checkArr[i]) {
              pushData['CodeId'] = data[j].CodeId
              pushData['Name'] = data[j].Name
              let obj = this.cWeapontargets.find((item) => item.CodeId == data[j].CodeId)
              if (Object.keys(obj).length != 0) {
                let str = obj.type
                pushData[str] = true
              }
            }
          }
          targetsdata.push(pushData)
        }
        this.$emit('addComponentData', targetsdata)
      } else if (componentType.match(/^\w*(comms)$/)) {
        let selections = this.multipleSelection
        if (!selections || selections.length == 0) {
          this.$message.error('请选择要添加的组件')
        } else {
          let uuid = uuidv4()
          selections['ID'] = uuid
          selections['St'] = 0
          selections['PS'] = this.commsPS
          selections['IsActive'] = false
          selections['IsShowComm'] = false
          this.$emit('addComponentData', selections)
        }
      } else if (componentType.match(/^\w*(aircraftfacilities)$/)) {  //aircraftfacilities|dockingfacilities
        let selections = this.multipleSelection
        if (!selections || selections.length == 0) {
          this.$message.error('请选择要添加的组件')
        } else {
          let uuid = uuidv4()
          selections['ID'] = uuid
          this.$emit('addComponentData', selections)
        }
      } else if (componentType.match(/^\w*(propulsion)$/)) {
        let selections = this.multipleSelection
        // console.log(selections,'selections')
        if (!selections || selections.length == 0) {
          this.$message.error('请选择要添加的组件')
        } else {
          let uuid = uuidv4()
          selections['ID'] = uuid
          selections['DamageSeverity'] = 0
          selections['Status'] = 0
          selections['Name'] = selections.name
          selections['DBID'] = selections.componentid
          selections['Type'] = selections.type

          delete selections.name
          delete selections.componentid
          delete selections.type
          this.$emit('addComponentData', selections)
        }
      } else if (componentType.match(/^\w*(signatures)$/)) {
        if (this.XSections.Type == '') {
          this.$message.error('请选择类型')
          return
        }
        if (this.XSections.Front == '') {
          this.$message.error('正面数据不能为空')
          return
        }
        if (this.XSections.Side == '') {
          this.$message.error('侧面数据不能为空')
          return
        }
        if (this.XSections.Rear == '') {
          this.$message.error('后面数据不能为空')
          return
        }
        if (this.XSections.Top == '') {
          this.$message.error('前面面数据不能为空')
          return
        }
        let Description = this.signaturesData.filter((item) => item.Type == this.XSections.Type)
        this.XSections['Description'] = Description[0].Description
        this.$emit('addComponentData', this.XSections)
      } else if (componentType.match(/^\w*(loadouts)$/)) {
        let selections = this.multipleSelection

        if (!selections || selections.length == 0) {
          this.$message.error('请选择要添加的组件')
        } else {
          // console.log(selections,'选中的数据')
          let uuids = uuidv4()
          selections['ID'] = uuids
          if (selections.weaponData.length > 0) {
            selections.weaponData.forEach((item) => {
              let uuid = uuidv4()
              item['ID'] = uuid
            })
          }
          let Weaps = {}
          Weaps['WRec'] = selections.weaponData
          Object.assign(selections, { 'Weaps': Weaps })
          delete selections.weaponData
          delete selections.weaponHead
          this.$emit('addComponentData', selections)
        }
      } else if (componentType.match(/^\w*mounts$/)) {
        let selections = ''
        if (this.componentFlag == 'add') {
          selections = this.multipleSelection
          if (!selections || selections.length == 0) {
            this.$message.error('请选择要添加的组件')
            return
          }
        }
        if (this.componentFlag == 'edit') {
          selections = this.copyContentList[0]
        }
        if (this.componentFlag == 'replace') {
          selections = this.multipleSelection
          if (!selections || selections.length == 0) {
            this.$message.error('请选择组件')
            return
          }
          if (selections.DBID == this.copyContentList[0].DBID) {
            this.$message.error(`原组件DBID为${ this.copyContentList[0].DBID };请选择要更换的组件`)
            return
          }
        }
        let list = []
        for (let i in this.oneEchartData) {
          if (this.oneEchartData[i] == 1) {
            list.push(i.toUpperCase())
          }
        }
        if (list.length == 0) {
          this.$message.error('这个挂件必须选择一个覆盖角')
          return
        }
        let Cov = {}
        if (list.length == 16) {
          Cov['Seg'] = 360
        } else {
          Cov['Seg'] = list.join(',')
        }
        Object.assign(selections, { 'Cov': Cov })
        if (this.componentFlag == 'replace' || this.componentFlag == 'add') {
          let uuid = uuidv4()
          selections['ID'] = uuid
          //获取挂架武器
          let newParams = {
            'guid': selections.DBGUID,
            'tableName': 'dataMount',
            'componentNumber': '-1'
          }
          entityInfo(newParams)
            .then(res => {
              if (res.code == 200) {
                if (res.obj.length > 0) {
                  let flag = res.obj.filter((item) => item.tableName == '武器数据')
                  if (flag[0].tableData.length > 0) {
                    let arr = flag[0].tableData
                    let WRec = []
                    arr.forEach((item) => {
                      let uuid = uuidv4()
                      let val = {
                        'CL': 0, //数据不知道哪里获取
                        'DL': item.defaultload,
                        'ML': item.maxload,
                        'Mult': item.multiple,
                        'ROF': item.rof,
                        'ID': uuid,
                        'WeapDBGUID': item.weaponguid
                      }
                      WRec.push(val)
                    })
                    selections['MW'] = {}
                    selections.MW.WRec = WRec
                  }
                }
              }
            }).catch(error => {
          })
        }
        this.$emit('addComponentData', selections)
      } else if (componentType.match(/^\w*sensors$/)) {
        let selections = ''
        if (this.componentFlag == 'add') {
          selections = this.multipleSelection
          if (!selections || selections.length == 0) {
            this.$message.error('请选择要添加的组件')
            return
          }
        }
        if (this.componentFlag == 'edit') {
          selections = this.copyContentList[0]
        }
        if (this.componentFlag == 'replace') {
          selections = this.multipleSelection
          if (!selections || selections.length == 0) {
            this.$message.error('请选择组件')
            return
          }
          if (selections.DBID == this.copyContentList[0].DBID) {
            this.$message.error(`原组件DBID为${ this.copyContentList[0].DBID };请选择要更换的组件`)
            return
          }
        }
        let list = []
        for (let i in this.CovData) {
          if (this.CovData[i] == 1) {
            list.push(i.toUpperCase())
          }
        }
        let Cov = {}
        if (list.length == 16) {
          Cov['Seg'] = 360
        } else {
          Cov['Seg'] = list.join(',')
        }
        let list1 = []
        for (let i in this.Cov_IllData) {
          if (this.Cov_IllData[i] == 1) {
            list1.push(i.toUpperCase())
          }
        }
        let Cov_Ill = {}
        if (list1.length == 16) {
          Cov_Ill['Seg'] = 360
        } else {
          Cov_Ill['Seg'] = list1.join(',')
        }
        let list2 = []
        for (let i in this.PtcData) {
          if (this.PtcData[i] == 1) {
            list2.push(i.toUpperCase())
          }
        }
        let Ptc = {}
        if (list2.length == 8) {
          Ptc['Seg'] = 180
        } else {
          Ptc['Seg'] = list2.join(',')
        }
        let list3 = []
        for (let i in this.Ptc_Track) {
          if (this.Ptc_Track[i] == 1) {
            list3.push(i.toUpperCase())
          }
        }
        let Ptc_Track = {}
        if (list3.length == 8) {
          Ptc_Track['Seg'] = 180
        } else {
          Ptc_Track['Seg'] = list3.join(',')
        }
        let uuid = uuidv4()
        selections['ID'] = uuid
        Object.assign(selections, { 'Cov': Cov }, { 'Cov_Ill': Cov_Ill }, { 'Ptc': Ptc }, { 'Ptc_Track': Ptc_Track })
        this.$emit('addComponentData', selections)
      } else if (componentType.match(/^\w*magazines$/)) {
        let selections = this.multipleSelection
        if (!selections || selections.length == 0) {
          this.$message.error('请选择要添加的组件')
        } else {
          let uuid = uuidv4()
          selections['ID'] = uuid
          this.$emit('addComponentData', selections)
        }
      } else if (componentType.match(/^\w*dockingfacilities$/)) {
        let selections = this.multipleSelection
        if (!selections || selections.length == 0) {
          this.$message.error('请选择要添加的组件')
        } else {
          let uuid = uuidv4()
          selections['ID'] = uuid
          this.$emit('addComponentData', selections)
        }
      } else if (componentType.match(/^\w*dataweaponwarheads$/)) {  //武器战斗部
        let selections = this.multipleSelection
        if (!selections || selections.length == 0) {
          this.$message.error('请选择要添加的组件')
        } else {
          //获取组件详情接口
          let newParams = new URLSearchParams()
          newParams.append('guid', selections.guid)
          queryDataWarHeadList(newParams).then((res) => {
            if (res.code == '200') {
              let data = res.obj
              let uuid = uuidv4()
              let obj = {}
              obj['DBGUID'] = selections.guid
              obj['ID'] = uuid
              obj['Name'] = selections.name
              obj['DBID'] = selections.componentid
              obj['DP'] = data.damagepoints
              obj['Type'] = data.type
              obj['ExpType'] = data.explosivestype
              obj['Cal'] = data.projectilecaliber
              obj['NOW'] = data.numberofwarheads
              obj['CBDAL'] = data.clusterbombdispersionarealength
              obj['CBDAW'] = data.clusterbombdispersionareawidth
              this.$emit('addComponentData', obj)
            }
          })
        }
      } else if (componentType.match(/^\w*weapondirectors$/)) {  //武器目标指示器
        let selections = this.multipleSelection
        if (!selections || selections.length == 0) {
          this.$message.error('请选择要添加的组件')
        } else {
          selections['TargetDesignator'] = selections.DBGUID
          delete selections.DBGUID
          delete selections.comments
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
          this.CovData[this.detectValue[i].name.toLowerCase()] = 1
        }
        this.azimuth1Value = true
        this.initAngleEcharts()
      } else {
        // 取消全选
        for (var i = 0; i < 16; i++) {
          this.detectValue[i].itemStyle = { color: '#848b99' }
          this.detectValue[i].value = 0
          this.CovData[this.detectValue[i].name.toLowerCase()] = 0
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
          this.Cov_IllData[this.trackValue[i].name.toLowerCase()] = 1
        }
        this.azimuth2Value = true
        this.initAngleEcharts()
      } else {
        // 取消全选
        for (var i = 0; i < 16; i++) {
          this.trackValue[i].itemStyle = { color: '#848b99' }
          this.trackValue[i].value = 0
          this.Cov_IllData[this.trackValue[i].name.toLowerCase()] = 0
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
          this.PtcData[this.dPAValue[i].name.toLowerCase()] = 1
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
          this.PtcData[this.dPAValue[i].name.toLowerCase()] = 0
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
          this.Ptc_Track[this.tPAValue[i].name.toLowerCase()] = 1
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
          this.Ptc_Track[this.tPAValue[i].name.toLowerCase()] = 0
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
        this.CovData[this.detectValue[param.dataIndex].name.toLowerCase()] = 0
      } else {
        this.detectValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.CovData[this.detectValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
    },
    clickAzimuth2(param) {
      if (this.trackValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.trackValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.Cov_IllData[this.trackValue[param.dataIndex].name.toLowerCase()] = 0
      } else {
        this.trackValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.Cov_IllData[this.trackValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
    },
    clickPitchAngle1(param) {
      if (this.dPAValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.dPAValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.PtcData[this.dPAValue[param.dataIndex].name.toLowerCase()] = 0
      } else if (this.dPAValue[param.dataIndex].itemStyle.color == '#848b99') {
        this.dPAValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.PtcData[this.dPAValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
    },
    clickPitchAngle2(param) {
      if (this.tPAValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.tPAValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.Ptc_Track[this.tPAValue[param.dataIndex].name.toLowerCase()] = 0
      } else if (this.tPAValue[param.dataIndex].itemStyle.color == '#848b99') {
        this.tPAValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.Ptc_Track[this.tPAValue[param.dataIndex].name.toLowerCase()] = 1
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
    handleChange() {
      // console.info(this.checkedEquipments[index]);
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
