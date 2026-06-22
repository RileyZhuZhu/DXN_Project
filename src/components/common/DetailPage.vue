<template>
  <div
    class="wraper1"
    style="margin-top: 5px"
    ref="savecgqedit"
  >
    <div style="font-size: 18px;padding: 10px;background-color: #FFFFFF;">
      <!--            <el-backtop target=".wraper1" content="返回顶部">-->
      <!--                <div>-->
      <!--                    <i class="el-icon-caret-top"></i>-->
      <!--                </div>-->
      <!--            </el-backtop>-->
      <span v-if="detailData.componentType.match(/^\w*sensors$/) || detailData.componentType=='datamountdirectors'">
<!--                <div style="height: 200px;margin-left: 15%">-->
<!--                    <div id="azimuth1" style="float: left;width: 40%;height: 85%"></div>-->
<!--                    <div id="azimuth2" style="float: left;width: 40%;height: 85%"></div>-->
<!--                </div>-->
<!--                <div style="height: 200px;margin-left: 15%">-->
<!--                    <div id="pitchAngle1" style="float: left;width:40%;height: 85%"></div>-->
<!--                    <div id="pitchAngle2" style="float: left;width: 40%;height: 85%"></div>-->
<!--                </div>-->
<!--修改详情页将组件的组件也显示出来-->
            <el-tabs type="card">
              <el-tab-pane label="图表">
                <div v-if="echartType=='add' || echartType=='copy' || echartType=='edit' ">
                  <div style="height: 200px;margin-left: 15%">
                      <div
                        id="azimuth1"
                        style="float: left;width: 382px;height: 170px;"
                      ></div>
                      <div
                        id="azimuth2"
                        style="float: left;width: 382px;height: 170px;"
                      ></div>
                  </div>
                  <div style="height: 200px;margin-left: 15%">
                      <div
                        id="pitchAngle1"
                        style="float: left;width: 382px;height: 170px;"
                      ></div>
                      <div
                        id="pitchAngle2"
                        style="float: left;width: 382px;height: 170px;"
                      ></div>
                  </div>
                </div>
                <div v-if="echartType=='other'">
                  <div style="height: 200px;margin-left: 15%">
                    <div
                      id="azimuth6"
                      style="float: left;width: 382px;height: 170px;"
                    ></div>
                    <div
                      id="azimuth7"
                      style="float: left;width: 382px;height: 170px;"
                    ></div>
                  </div>
                  <div style="height: 200px;margin-left: 15%">
                    <div
                      id="pitchAngle6"
                      style="float: left;width: 382px;height: 170px;"
                    ></div>
                    <div
                      id="pitchAngle7"
                      style="float: left;width: 382px;height: 170px;"
                    ></div>
                  </div>
                </div>
                <div
                  style="font-size:16px;margin-bottom:5px; margin-top:15px;"
                  v-if="seeker=='dataWeapon'"
                >
                    <span v-if="echartType!='other'">导引头开机距离是否设置 </span>
                    <span v-if="echartType=='other'&& guidancechange=='2' ">导引头开机距离设置 </span>
                    <span
                      style="padding-left:20px; box-sizing: border-box;"
                      v-if="echartType!='other'"
                    >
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
                  style=" width:100%;height:360px;border:1px solid #cccccc;padding: 1% 0%;box-sizing: border-box;margin-bottom:10px;"
                  v-if="seeker=='dataWeapon' && guidancechange=='2'&& echartType!='other'"
                >
                <div style="padding: 1% 1%;box-sizing: border-box; ">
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
                                   @change="changeNumber"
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
                                   @change="changeNumber"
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
                                   @change="changeNumber"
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
                                   @change="changeNumber"
                                 ></el-input-number>
                             </td>
                         </tr>

                </div>
                </div>
                <div
                  style=" width:100%;height:360px;border:1px solid #cccccc;padding: 1% 0%;box-sizing: border-box;margin-bottom:10px;"
                  v-if="seeker=='dataWeapon' && guidancechange=='2'&& echartType=='other'"
                >
                <div style="padding: 1% 1%;box-sizing: border-box; ">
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
                                   disabled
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
                                   disabled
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
                                   disabled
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
                                   disabled
                                 ></el-input-number>
                             </td>
                         </tr>

                </div>

            </div>
                <div
                  style="width:100%; height:2px; background:#eee;margin-top:5px;margin-bottom:10px;"
                  v-if="seeker=='dataWeapon' && echartType!='other'"
                ></div>

              </el-tab-pane>
              <el-tab-pane
                v-for="(tableObj, index) in detailData.tableList"
                :key="index"
                :label="tableObj.tableName"
              >
                         <el-table
                           :row-style="{height:'20px'}"
                           :cell-style="{padding:'3px'}"
                           :data="tableObj.tableData"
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
                          :type="item.type=='index'?'index':''"
                          :label="item.label"
                        >
                        </el-table-column>
                </el-table>

              </el-tab-pane>

            </el-tabs>


<!--            <div v-for="(tableObj, index) in detailData.tableList"-->
<!--                 :key="index">-->
<!--                <span >{{tableObj.tableName}}</span>-->
<!--                <el-table-->
<!--                        :row-style="{height:'20px'}"-->
<!--                        :cell-style="{padding:'3px'}"-->
<!--                        :data="tableObj.tableData"-->
<!--                        stripe-->
<!--                        border-->
<!--                        class="edit-table"-->
<!--                        style="width: 100%;margin-bottom: 2%">-->
<!--                        <el-table-column v-for="(item, headIndex) in tableObj.tableHead"-->
<!--                                         :key="headIndex"-->
<!--                                         :prop="item.prop"-->
<!--                                         :type="item.type=='index'?'index':''"-->
<!--                                         :label="item.label">-->
<!--                        </el-table-column>-->
<!--                </el-table>-->
<!--            </div>-->
            </span>

      <span v-else-if="detailData.componentType.match(/^\w*mounts$/)">
<!--                <div style="height: 200px;margin-left: 15%">-->
<!--                    <div id="azimuth3" style="float: left;width: 40%;height: 85%"></div>-->
<!--                </div>-->
          <el-tabs type="card">
            <el-tab-pane label="图表">
               <div style="height: 200px;margin-left: 15%">
                    <div
                      id="azimuth3"
                      style="float: left;width: 382px;height: 190px;"
                    ></div>
                </div>
            </el-tab-pane>
            <el-tab-pane
              v-for="(tableObj, index) in detailData.tableList"
              :key="index"
              :label="tableObj.tableName"
            >
                <el-table
                  :row-style="{height:'20px'}"
                  :cell-style="{padding:'3px'}"
                  :data="tableObj.tableData"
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
                          :type="item.type=='index'?'index':''"
                          :label="item.label"
                        >
                        </el-table-column>
                </el-table>

            </el-tab-pane>


          </el-tabs>
<!--             <div v-for="(tableObj, index) in detailData.tableList"-->
<!--                  :key="index">-->
<!--                <span >{{tableObj.tableName}}</span>-->
<!--                <el-table-->
<!--                        :row-style="{height:'20px'}"-->
<!--                        :cell-style="{padding:'3px'}"-->
<!--                        :data="tableObj.tableData"-->
<!--                        stripe-->
<!--                        border-->
<!--                        class="edit-table"-->
<!--                        style="width: 100%;margin-bottom: 2%">-->
<!--                        <el-table-column v-for="(item, headIndex) in tableObj.tableHead"-->
<!--                                         :key="headIndex"-->
<!--                                         :prop="item.prop"-->
<!--                                         :type="item.type=='index'?'index':''"-->
<!--                                         :label="item.label">-->
<!--                        </el-table-column>-->
<!--                </el-table>-->
<!--            </div>-->

            </span>
      <span v-else-if="detailData.componentType.match(/^\w*loadouts$/)">
            <div style="width:100%;height: 85%;overflow: auto;display: block;margin-bottom: 2%">
                  <el-tabs type="card">
                    <el-tab-pane
                      v-for="(tableObj, index) in detailData.tableList"
                      :key="index"
                      :label="tableObj.tableName"
                    >
                          <el-table
                            :row-style="{height:'20px'}"
                            :cell-style="{padding:'3px'}"
                            :data="tableObj.tableData"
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
                          :type="item.type=='index'?'index':''"
                          :label="item.label"
                        >
                        </el-table-column>
                </el-table>

                    </el-tab-pane>
                  </el-tabs>
              <!--                  <div v-for="(tableObj, index) in detailData.tableList"-->
              <!--                       :key="index">-->
              <!--                <span >{{tableObj.tableName}}</span>-->
              <!--                <el-table-->
              <!--                        :row-style="{height:'20px'}"-->
              <!--                        :cell-style="{padding:'3px'}"-->
              <!--                        :data="tableObj.tableData"-->
              <!--                        stripe-->
              <!--                        border-->
              <!--                        class="edit-table"-->
              <!--                        style="width: 100%;margin-bottom: 2%">-->
              <!--                        <el-table-column v-for="(item, headIndex) in tableObj.tableHead"-->
              <!--                                         :key="headIndex"-->
              <!--                                         :prop="item.prop"-->
              <!--                                         :type="item.type=='index'?'index':''"-->
              <!--                                         :label="item.label">-->
              <!--                        </el-table-column>-->
              <!--                </el-table>-->
              <!--            </div>-->
            </div>
        <!--   <div>
               <span style="font-size: 17px">弹型弹量详情</span>
               <el-table
                       :row-style="{height:'20px'}"
                       :cell-style="{padding:'3px'}"
                       :data="detailData.weaponData?detailData.weaponData:[]"
                       stripe
                       border
                       style="width: 100%;margin-bottom: 2%">
                   <el-table-column prop="id" label="#DBID" width="70"></el-table-column>
                   <el-table-column prop="name" label="武器名称"></el-table-column>
                   <el-table-column prop="defaultload" label="默认装载量" width="100"></el-table-column>
                   <el-table-column prop="maxload" label="最大装载量" width="100"></el-table-column>
                   <el-table-column prop="rof" label="发射间隔（秒）" width="120"></el-table-column>
                   <el-table-column prop="multiple" label="发射单元容量" width="120"></el-table-column>
                   <el-table-column prop="optional" label="可选" :formatter="valueFormatter"></el-table-column>
                   <el-table-column prop="internal" label="内部" :formatter="valueFormatter"></el-table-column>
               </el-table>
           </div>-->
        </span>
      <span v-else>
          <!--  <el-table
                    :row-style="{height:'20px'}"
                    :cell-style="{padding:'3px'}"
                    ref="multipleTable"
                    :data="detailData.tableData"
                    stripe
                    border
                    style="width: 100%;margin-bottom: 2%">
                <el-table-column v-for="(item, index) in detailData.tableHead"
                                 :key="index"
                                 :prop="item.prop"
                                 :type="item.type=='index'?'index':''"
                                 :label="item.label"
                                 :formatter="valueFormatter">
                </el-table-column>
            </el-table>-->
          <el-tabs type="card">
            <el-tab-pane
              v-for="(tableObj, index) in detailData.tableList"
              :key="index"
              :label="tableObj.tableName"
            >
                   <el-table
                     :row-style="{height:'20px'}"
                     :cell-style="{padding:'3px'}"
                     :data="tableObj.tableData"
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
                          :type="item.type=='index'?'index':''"
                          :label="item.label"
                        >
                        </el-table-column>
                </el-table>

            </el-tab-pane>
          </el-tabs>
          <!--            <div v-for="(tableObj, index) in detailData.tableList"-->
          <!--                 :key="index">-->
          <!--                <span >{{tableObj.tableName}}</span>-->
          <!--                <el-table-->
          <!--                        :row-style="{height:'20px'}"-->
          <!--                        :cell-style="{padding:'3px'}"-->
          <!--                        :data="tableObj.tableData"-->
          <!--                        stripe-->
          <!--                        border-->
          <!--                        class="edit-table"-->
          <!--                        style="width: 100%;margin-bottom: 2%">-->
          <!--                        <el-table-column v-for="(item, headIndex) in tableObj.tableHead"-->
          <!--                                         :key="headIndex"-->
          <!--                                         :prop="item.prop"-->
          <!--                                         :type="item.type=='index'?'index':''"-->
          <!--                                         :label="item.label">-->
          <!--                        </el-table-column>-->
          <!--                </el-table>-->
          <!--            </div>-->
        </span>
      <span v-if="fakeTargetTableVisible">
            <el-table
              :data="fakeTargetData"
              border
            >
                <el-table-column
                  label="消失距离比例"
                  prop="scale"
                ></el-table-column>
                <el-table-column
                  label="中心散布距离范围(海里)"
                  prop="centerDistance"
                ></el-table-column>
                <el-table-column
                  label="散布半径(海里)"
                  prop="spreadDistance"
                ></el-table-column>
                <el-table-column
                  label="散布高度范围(米)"
                  prop="spreadHeight"
                ></el-table-column>
                <el-table-column
                  label="数量最小值(个)"
                  prop="minNumber"
                ></el-table-column>
                <el-table-column
                  label="数量最大值(个)"
                  prop="maxNumber"
                ></el-table-column>
            </el-table>
        </span>
    </div>
  </div>
</template>

<script>
import { echartInit } from '../../utils/echartUtils'

export default {
  name: 'DetailPage',
  props: {
    detailData: {
      type: Object,
      required: true
    }
  },
  created() {
    this.seeker = window.localStorage.getItem('applyType')
    this.echartType = window.localStorage.getItem('opType')
  },
  mounted() {
    if (this.echartType == 'other') {
      this.initAngleEcharts1()
    } else {
      this.initAngleEcharts()
    }

    // console.log(this.detailData,'传参数据');
    let data = this.detailData
    this.guidance.stealthTarget = data.guidance.stealthTarget //导引头
    this.guidance.smallReflectingTarget = data.guidance.smallReflectingTarget //导引头
    this.guidance.mediumReflectingTarget = data.guidance.mediumReflectingTarget //导引头
    this.guidance.largeReflectingTarget = data.guidance.largeReflectingTarget //导引头
    if (this.guidance.stealthTarget != '0' || this.guidance.smallReflectingTarget != '0' || this.guidance.mediumReflectingTarget != '0' || this.guidance.largeReflectingTarget != '0') {
      this.guidancechange = '2'
    } else {
      this.guidancechange = '1'
    }

    this.paramsList = data.paramsList //修改传感器

    if (data.componentType == 'datasensorcapabilities' && data.tableData[0].hasOwnProperty('fakeTargetData')) {
      // 传感器能力中“生成假目标”类别特殊处理
      this.fakeTargetTableVisible = true
      this.fakeTargetData.push(data.tableData[0].fakeTargetData)
    } else {
      this.fakeTargetTableVisible = false
    }

    //初始图表数据
    for (let i = 0; i < this.detailData.dPAValue.length; i++) {
      if (this.detailData.dPAValue[i].itemStyle.color == '#00C1B3') {
        this.fourEchartData[this.detailData.dPAValue[i].name.toLowerCase()] = 1
      } else {
        this.fourEchartData[this.detailData.dPAValue[i].name.toLowerCase()] = 0
      }
    }
    for (let j = 0; j < this.detailData.trackValue.length; j++) {
      if (this.detailData.trackValue[j].itemStyle.color == '#00C1B3') {
        this.fourEchartData[this.detailData.trackValue[j].name.toLowerCase()] = 1
      } else {
        this.fourEchartData[this.detailData.trackValue[j].name.toLowerCase()] = 0
      }
    }
    for (let k = 0; k < this.detailData.detectValue.length; k++) {
      if (this.detailData.detectValue[k].itemStyle.color == '#00C1B3') {
        this.fourEchartData[this.detailData.detectValue[k].name.toLowerCase()] = 1
      } else {
        this.fourEchartData[this.detailData.detectValue[k].name.toLowerCase()] = 0
      }
    }
    for (let q = 0; q < this.detailData.tPAValue.length; q++) {
      if (this.detailData.tPAValue[q].itemStyle.color == '#00C1B3') {
        this.fourEchartData[this.detailData.tPAValue[q].name.toLowerCase()] = 1
      } else {
        this.fourEchartData[this.detailData.tPAValue[q].name.toLowerCase()] = 0
      }
    }

  },
  data() {
    return {
      // 假目标配置表格显示设置
      fakeTargetTableVisible: false,
      // 假目标配置数据
      fakeTargetData: [],
      //传感器--详情配置图表
      seeker: '',//引导头
      //2022-4-15 导引
      guidance: {
        stealthTarget: 0, //隐身目标
        smallReflectingTarget: 0, //小型反射目标
        mediumReflectingTarget: 0, //中型反射目标
        largeReflectingTarget: 0 //大型反射目标
      },
      paramsList: {
        componentguid: '',
        componentid: '',
        componentnumber: '',
        guid: ''

      },
      echartType: '',
      guidancechange: '1',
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
      newObj: {
        newObj: '',
        flagType: ''
      }
    }
  },
  methods: {
    // 20200701 邓康欣 初始化图表
    initAngleEcharts() {
      if (this.detailData.componentType.match(/^\w*sensors$/) || this.detailData.componentType == 'datamountdirectors') {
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
              data: this.detailData.detectValue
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
              data: this.detailData.trackValue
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
              data: this.detailData.dPAValue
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
              data: this.detailData.tPAValue
            }
          ]
        })
        pitchAngle2Chart.on('click', this.clickPitchAngle2)
      } else if (this.detailData.componentType.match(/^\w*mounts$/)) {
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
              data: this.detailData.mountDetectValue
            }
          ]
        })
      }
    },
    // 编辑图表及编辑导引头
    initAngleEcharts1() {
      if (this.detailData.componentType.match(/^\w*sensors$/) || this.detailData.componentType == 'datamountdirectors') {
        let azimuth1Chart = echartInit('azimuth6')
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
              data: this.detailData.detectValue
            }
          ]
        })
        let azimuth2Chart = echartInit('azimuth7')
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
              data: this.detailData.trackValue
            }
          ]
        })
        let pitchAngle1Chart = echartInit('pitchAngle6')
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
              data: this.detailData.dPAValue
            }
          ]
        })
        let pitchAngle2Chart = echartInit('pitchAngle7')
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
              data: this.detailData.tPAValue
            }
          ]
        })
      } else if (this.detailData.componentType.match(/^\w*mounts$/)) {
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
              data: this.detailData.mountDetectValue
            }
          ]
        })
      }
    },
    clickAzimuth1(param) {
      if (this.detailData.detectValue[param.dataIndex].itemStyle.color == '#848b99') {
        this.detailData.detectValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.fourEchartData[this.detailData.detectValue[param.dataIndex].name.toLowerCase()] = 1
      } else {
        this.detailData.detectValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.fourEchartData[this.detailData.detectValue[param.dataIndex].name.toLowerCase()] = 0
      }
      this.initAngleEcharts()
      this.newObj.flagType = true
      this.savecgqedit()
    },
    clickAzimuth2(param) {
      if (this.detailData.trackValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.detailData.trackValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.fourEchartData[this.detailData.trackValue[param.dataIndex].name.toLowerCase()] = 0
      } else {
        this.detailData.trackValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.fourEchartData[this.detailData.trackValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
      this.newObj.flagType = true
      this.savecgqedit()
    },
    clickPitchAngle1(param) {
      if (this.detailData.dPAValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.detailData.dPAValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.fourEchartData[this.detailData.dPAValue[param.dataIndex].name.toLowerCase()] = 0
      } else {
        this.detailData.dPAValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.fourEchartData[this.detailData.dPAValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
      this.newObj.flagType = true
      this.savecgqedit()
    },
    clickPitchAngle2(param) {
      if (this.detailData.tPAValue[param.dataIndex].itemStyle.color == '#00C1B3') {
        this.detailData.tPAValue[param.dataIndex].itemStyle = { color: '#848b99' }
        this.fourEchartData[this.detailData.tPAValue[param.dataIndex].name.toLowerCase()] = 0
      } else {
        this.detailData.tPAValue[param.dataIndex].itemStyle = { color: '#00C1B3' }
        this.fourEchartData[this.detailData.tPAValue[param.dataIndex].name.toLowerCase()] = 1
      }
      this.initAngleEcharts()
      this.newObj.flagType = true
      this.savecgqedit()
    },
    savecgqedit() {
      let newObj = { ...this.fourEchartData, ...this.guidance, ...this.paramsList }
      delete newObj['无设置']
      this.newObj.newObj = newObj
      this.$emit('savecgqedit', this.newObj)
      // console.log(this.newObj);
    },
    changeNumber(newval, oldval) {
      if (newval != oldval) {
        this.newObj.flagType = true
        this.savecgqedit()
      }
    },
    //选择是否设置
    setUp() {
      if (this.guidancechange == '1') {
        this.guidance.stealthTarget = 0 //导引头
        this.guidance.smallReflectingTarget = 0 //导引头
        this.guidance.mediumReflectingTarget = 0 //导引头
        this.guidance.largeReflectingTarget = 0 //导引头
        this.newObj.flagType = true
        this.savecgqedit()
      }
      // console.log(this.guidance,'对象')
    },
    cloumnWidth(index) {
      if (index == 0) {
        return 60
      }
    }
  }
}
</script>
<style>
.wraper1 {
  height: 100vh;
  overflow-x: hidden;
}

.tr1 {
  width: 700px;
  line-height: 45px;
  font-size: 16px;
}

.tr2 {
  width: 700px;
  /*line-height:45px;*/
  font-size: 14px;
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
<style scoped>

</style>
