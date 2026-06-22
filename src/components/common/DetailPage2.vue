<template>
  <div
    class="wraper1"
    style="margin-top: 5px"
  >
    <div style="font-size: 18px;padding: 10px;background-color: #FFFFFF;">
      <el-backtop
        target=".wraper1"
        content="返回顶部"
      >
        <div>
          <i class="el-icon-caret-top"></i>
        </div>
      </el-backtop>
      <span v-if="detailData.componentType.indexOf('sensor')!=-1 || detailData.componentType=='datamountdirectors'">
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

      <span v-else-if="detailData.componentType.indexOf('mount')!=-1">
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
      <span v-else-if="detailData.componentType.indexOf('loadouts')!=-1">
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
  name: 'DetailPage2',
  props: {
    detailData: {
      type: Object,
      required: true
    }
  },
  mounted() {
    this.initAngleEcharts()
    let data = this.detailData
    if (data.componentType == 'datasensorcapabilities' && data.tableData[0].hasOwnProperty('fakeTargetData')) {
      // 传感器能力中“生成假目标”类别特殊处理
      this.fakeTargetTableVisible = true
      this.fakeTargetData.push(data.tableData[0].fakeTargetData)
    } else {
      this.fakeTargetTableVisible = false
    }
  },
  watch: {},
  data() {
    return {
      // 假目标配置表格显示设置
      fakeTargetTableVisible: false,
      // 假目标配置数据
      fakeTargetData: []
    }
  },
  methods: {
    // 20200701 邓康欣 初始化图表
    initAngleEcharts() {
      if (this.detailData.componentType.indexOf('sensor') != -1 || this.detailData.componentType == 'datamountdirectors') {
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
      } else if (this.detailData.componentType.indexOf('mount') != -1) {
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
</style>
<style scoped>

</style>

