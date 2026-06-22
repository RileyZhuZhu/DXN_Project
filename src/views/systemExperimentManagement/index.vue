<template>
  <div class="experiment-container">
    <div class="row">
      <div class="column">
        <div class="tableHead" style="width:100%;">
          <span class="tableTitle" style="display: inline-block; width:20%;">实验列表</span>
          <span v-if="isShow" style="display: inline-block;text-align: right;width:80%;">
            <el-button type="primary" size="small" @click="triggerImportExperimentFile()">添加实验</el-button>
            <el-button type="primary" size="small" @click="deleteExperimentData()">删除实验</el-button>
            <el-button type="primary" size="small" @click="runSimulation()">开始仿真</el-button>
            <el-button type="primary" size="small" @click="cancelSimulation()">取消仿真</el-button>
          </span>

        </div>
        <input type="file" @change="importExperimentFile($event)" id="importFileInput" accept=".scen"
               style="display: none;" multiple />
        <el-table
          class="public-table"
          size="mini"
          :height="tableHeight"
          :data="experimentTableData"
          stripe
          border
          @selection-change="handleSelectionChange">
          <el-table-column type="selection" align="center"></el-table-column>
          <el-table-column label="序号" type="index" width="50" align="center"></el-table-column>
          <el-table-column prop="experName" label="实验名称" align="center"></el-table-column>
          <el-table-column prop="planCount" label="方案总数" width="100" align="center"></el-table-column>
          <el-table-column prop="runs" label="运行次数/方案" width="130" align="center">
            <template slot-scope="scope">
              <el-input-number v-model="scope.row.runs" :min="1" :precision="0" style="width: 100px;padding:4px;box-sizing: border-box;"
                               @change="(newValue) => changeRunNum(scope.$index, newValue)" :controls="false">
              </el-input-number>
            </template>
          </el-table-column>
          <el-table-column prop="planNumber" label="样本总数" width="100" align="center"></el-table-column>
          <el-table-column label="操作" width="150" align="center" v-if="isShow">
            <template slot-scope="scope">
              <el-select v-model="scope.row.allocateType" @change="(item)=>changeAllocate(item, scope.row)">
                <el-option value="auto" label="自动分配"></el-option>
                <el-option value="manual" label="手动分配"></el-option>
              </el-select>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="column">
        <div class="tableHead">
          <div class="tableTitle">手动分配结果</div>
        </div>
        <el-table
          class="public-table"
          size="mini"
          :height="tableHeight"
          :data="allocateTableData"
          stripe
          border
          row-key="rowIndex"
          default-expand-all>
          <el-table-column label="序号" type="index" width="50" align="center"></el-table-column>
          <el-table-column prop="machineName" label="机器名称" align="center"></el-table-column>
          <el-table-column prop="runs" label="样本数" align="center"></el-table-column>
          <el-table-column label="操作" width="80" align="center" v-if="isShow">
            <template slot-scope="scope">
                            <span v-if="scope.row.runs === ''">
                                <el-button icon="el-icon-delete" type="danger" class="resetCSS" @click="deleteOneManualAllocate(scope.row)"
                                           size="small">删除</el-button>
                            </span>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
    <div class="row">
      <div class="column">
        <div class="tableTitle" style="margin: 1% 0">
          <span style="display: inline-block; width:20%;">客户机列表</span>
          <span v-if="isShow" style="display: inline-block;text-align: right;width:80%;">
            <el-button type="danger" size="small" :disabled="clientHandleSelectionList.length==0" @click="deleteMachineList">删除
          </el-button>
          </span>
        </div>
        <el-table
          class="public-table"
          size="mini"
          :height="tableHeight - 27"
          :data="machineTableData"
          stripe
          border
          @selection-change="clientHandleSelectionChange">
          <el-table-column type="selection" width="40" align="center" :selectable="selectable"></el-table-column>
          <el-table-column label="序号" type="index" width="50" align="center"></el-table-column>
          <el-table-column prop="machineName" label="计算机名称" align="center"></el-table-column>
          <el-table-column prop="ip" label="IP地址" align="center"></el-table-column>
          <el-table-column prop="statusCode" label="状态" align="center">
            <template slot-scope="scope">
              {{ machineStatusData[scope.row.statusCode] }}
            </template>
          </el-table-column>
          <el-table-column prop="cpuUseRate" label="CPU使用率" align="center"></el-table-column>
          <el-table-column prop="memorySurplis" label="内存剩余容量" align="center"></el-table-column>
          <el-table-column prop="maxRuns" label="最大进程数" align="center"></el-table-column>
          <el-table-column prop="simulationSchedule" label="仿真进度" align="center"></el-table-column>
        </el-table>
        <div class="clearfix" style="margin-top: 10px;">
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
                          :total="totalNum">
                        </el-pagination>
                    </span>
        </div>
      </div>
      <div class="column">
        <div class="tableHead tableTitle" style="margin-top: 1%; width:100%;">
          <span style="display: inline-block;width:20%;">消息列表</span>
          <span v-if="isShow" style="display: inline-block;width:80%; text-align: right;">
            <el-button type="primary" size="small" @click="emptyMessage()">清空消息</el-button>
          </span>
        </div>
        <div v-html="messageArea" :style="{height:tableHeight+'px'}" style="border: 1px #dfe6ec solid;overflow: auto;font-size:14px;"></div>
      </div>
    </div>
    <el-dialog center stretch="true" width="400px" :title="manualAllocateDialogTitle"
               :visible.sync="manualAllocateDialogVisible" v-if="manualAllocateDialogVisible"
               :close-on-click-modal="false" append-to-body :show-close="false">
      <el-table
        :row-style="{height:'20px'}"
        :cell-style="{padding:'3px'}"
        :data="eachAllocateTableData"
        stripe
        border
        style="width: 100%;">
        <el-table-column label="序号" type="index" width="50" align="center"></el-table-column>
        <el-table-column prop="machineName" label="机器名称" align="center"></el-table-column>
        <el-table-column prop="runs" label="样本数" align="center">
          <template slot-scope="scope">
            <el-input-number v-model="scope.row.runs" :min="0" :controls="false"
                             :precision="0" style="width: 100px" @change="(newValue) => changeEachManualRuns(scope.$index, newValue)">
            </el-input-number>
          </template>
        </el-table-column>
      </el-table>
      <span slot="footer" class="dialog-footer">
                <el-button type="primary" @click="eachManualAllocate()">确定</el-button>
                <el-button type="primary" @click="closeManualDialog()">取消</el-button>
            </span>
    </el-dialog>
  </div>
</template>

<script>
import $ from "jquery";
import {
  addExperimentFile,
  autodistribution,
  cancelSimulation,
  deleteExperInfo,
  deleteMachine,
  delExperimentLogInfo,
  experimentInfo,
  getMachineList,
  getMessageList,
  manualdistribution,
  startSimulation
} from "@/api/experiment";

export default {
  name: "AnalyManagePage",
  data() {
    return {
      // 权限相关
      menuCode: "",
      authorType: "",
      roleAuth: "",
      // 存储计算出的表格高度，初始值为0
      tableHeight: 0,
      // 实验数据
      experimentTableData: [],
      // 分配结果数据
      allocateTableData: [],
      // 手动分配弹框显示设置
      manualAllocateDialogVisible: false,
      // 手动分配弹框名称
      manualAllocateDialogTitle: "",
      // 针对每个方案的手动分配结果
      eachAllocateTableData: [],
      // 分配实验
      selectedExperiment: {},
      // 客户机表格数据
      machineTableData: [],
      // 客户机状态值
      machineStatusData: { 1: "已连接", 2: "已移除", 3: "未连接" },
      // 获取机器列表定时器对象
      machineTimer: "",
      // 查询消息定时器对象
      messageTimer: "",
      //当前页数
      currentPage: 1,
      //每页条数
      pageSize: 10,
      //每页条数下拉框
      pageList: [10, 20, 30, 100],
      //总条数
      totalNum: 0,
      // 消息框的数据
      messageArea: "",
      // 手动分配数据表格的唯一key
      rowIndex: 0,
      // 选中的实验
      multipleSelection: [],
      // 是否分配成功
      allocateSuccess: true,
      list: [],
      //客户机来表========
      diskSettingDialog: false,
      diskNum: 1,
      clientHandleSelectionList: [], //选中的客户机器列表
    };
  },

  mounted() {  // 组件挂载后立即计算表格高度
    this.getTableHeight();
    // 创建防抖函数
    // this.debouncedGetTableHeight = debounce(this.getTableHeight, 300)
    // 监听窗口大小变化事件，当窗口大小改变时重新计算表格高度
    window.addEventListener("resize", this.getTableHeight);
    // 页面加载完初始调用一次
    this.getMachineList();
    this.getMessageList();
    this.getExperimentInfo();
    // 半分钟调用一次获取机器列表
    this.machineTimer = setInterval(this.getMachineList, 1000 * 30);
    this.messageTimer = setInterval(this.getMessageList, 1000 * 30);
  },
  beforeDestroy() {
    // 组件销毁前移除事件监听，防止内存泄漏
    window.removeEventListener("resize", this.getTableHeight);
    clearInterval(this.machineTimer);
    clearInterval(this.messageTimer);
  },
  computed: {
    // 判断当前用户是否为管理员
    isShow() {
      return (this.roleAuth == "管理员" && this.menuCode == "") || (this.menuCode == "patent" && this.authorType == "2");
    }
  },
  //高翠萍
  created() {
    // 2026/5/6, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 权限
    if (window.localStorage.getItem("roleAuth") == "其他") {
      this.menuCode = window.localStorage.getItem("systemExperimentManagementMenuCode");
      this.authorType = window.localStorage.getItem("systemExperimentManagementAuthorType");
      this.roleAuth = window.localStorage.getItem("roleAuth");
    } else if (window.localStorage.getItem("roleAuth") == "管理员") {
      this.roleAuth = window.localStorage.getItem("roleAuth");
    }
    if (sessionStorage.getItem("distribution") == null || sessionStorage.getItem("distribution") == []) {
      this.list = [];
    } else {
      this.list = JSON.parse(sessionStorage.getItem("distribution"));
    }
    if (sessionStorage.getItem("mes") == null || sessionStorage.getItem("mes") == []) {

    } else {
      this.allocateTableData = JSON.parse(sessionStorage.getItem("mes"));
    }

  },
  //高翠萍
  methods: {
    // 2026/4/8, ʟɪ ᴢʜɪ ᴛᴏɴɢ · 动态设置表格高度
    getTableHeight() {
      this.$nextTick(_ => {
        // 获取第一个.column元素的高度（实验列表所在的列）
        const columnElement = document.querySelector(".column");
        if (columnElement) {
          // 获取表头元素的高度
          const tableHeadElement = document.querySelector(".tableHead");
          const tableHeadHeight = tableHeadElement ? tableHeadElement.offsetHeight : 44; // 默认表头高度为44px

          // 计算表格高度 = 列高度 - 表头高度 - 内边距(10px*2) - 间距(10px)
          this.tableHeight = columnElement.clientHeight - tableHeadHeight - 30;
        }
      });
    },
    // 20201202 邓康欣 点击添加按钮，触发文件上传
    triggerImportExperimentFile() {
      $("#importFileInput").click();
    },
    // 20201202 邓康欣 批量上传实验文件
    importExperimentFile(e) {
      let _this = this;
      let files = e.target.files;

      let size = 0;
      for (let eachFile of files) {
        size += eachFile.size;
      }

      let n = size / 1024 / 1024;
      if (n > 1024) {
        _this.$message.error("上传实验文档大小不能超过1GB,请重新上传");
      } else {
        let params = new FormData();
        for (let eachFile of files) {
          params.append("uploadFile", eachFile);
        }
        addExperimentFile(params)
          .then(res => {
            if (res.code == 200) {
              _this.$message.success({
                message: "导入成功!",
                offset: 200,
              });
              // 刷新数据
              res.obj.forEach(each => each.allocateType = "auto");
              let data = _this.experimentTableData;
              _this.experimentTableData.push.apply(data, res.obj);

            } else {
              _this.$message.error({
                message: res.message + "导入失败!",
                offset: 200,
              });
            }
            // 清空输入框
            $("#importFileInput").val("");
          }).catch(error => {
          _this.$message.error(error.toString());
        });
      }
    },
    // 20201202 邓康欣 删除选中的实验
    deleteExperimentData() {
      let _this = this;
      let data = _this.multipleSelection;  //选中的实验
      if (data.length === 0) {
        _this.$message.error({
          message: "请选择需要删除的实验",
          offset: 200,
        });
      } else {
        let experimentData = _this.experimentTableData;  //实验列表

        let headerList = [];
        // 删除存在的手动分配数据
        for (let i = 0; i < data.length; i++) {
          // _this.deleteOneManualAllocate(data[i]);
          headerList.push({ id: data[i].id });
        }
        let params = { headerList: headerList };   //从这到New Array  只是获取选中的id
        deleteExperInfo(params)
          .then(res => {
            if (res.code == 200) {
              // 刷新数据
              _this.$message.success({
                message: "移除成功",
                offset: 200,
              });

              //高翠萍
              for (let i = 0; i < data.length; i++) {
                let result = this.list.findIndex(item2 => data[i].id == item2.id);
                if (result == 1) {
                  this.list.splice(result, 1);  //删除存入的信息
                  sessionStorage.setItem("distribution", JSON.stringify(this.list));
                  this.list = JSON.parse(sessionStorage.getItem("distribution"));
                }
                let result1 = this.allocateTableData.findIndex(item3 => data[i].id == item3.id);
                if (result1 == 1) {
                  this.allocateTableData.splice(result1, 1);  //删除存入的信息
                  sessionStorage.setItem("mes", JSON.stringify(this.allocateTableData));
                  this.allocateTableData = JSON.parse(sessionStorage.getItem("mes"));
                }
              }
              //高翠萍
              _this.experimentTableData = experimentData.filter(item => {
                let exist = false;
                for (let i = 0; i < data.length; i++) {
                  if (data[i].id === item.id) {
                    exist = true;
                    break;
                  }
                }
                if (!exist) {
                  return item;
                }
              });
            } else {
              if (res.code == "410" && res.message == null) {
                _this.$message.error("删除失败");
              } else {
                _this.$message.error(res.message);
              }
            }
          }).catch(error => {
          // _this.$message.error(error.toString());
        });
      }
    },
    // 20201202 邓康欣 手动分配
    async manualAllocate() {
      let _this = this;
      let selectionData = _this.multipleSelection;
      let manualAllocateData = _this.allocateTableData;

      let headerList = [];
      for (let eachSelection of selectionData) {
        if (eachSelection.allocateType === "manual") {
          let eachObj = { "id": eachSelection.id, "runs": eachSelection.runs };
          for (let eachAllocate of manualAllocateData) {
            if (eachAllocate.id === eachSelection.id) {
              let allocateData = [], childrenData = eachAllocate.children;
              for (let eachChildren of childrenData) {
                allocateData.push({ machineId: eachChildren.id, runs: eachChildren.runs });
              }
              eachObj.disList = allocateData;
              break;
            }
          }
          headerList.push(eachObj);
        }
      }

      if (headerList.length > 0) {
        // 存在手动分配的数据
        let params = { infoExts: headerList };
        await manualdistribution(params)
          .then(res => {
            if (res.code !== 200) {
              _this.$message.error({
                message: "手动分配失败！" + res.message,
                offset: 200,
              });
              _this.allocateSuccess = false;
            }
          }).catch(error => {
            _this.$message.error(error.toString());
            _this.allocateSuccess = false;
          });
      }
    },
    // 20201202 邓康欣 自动分配
    async autoAllocate() {
      let _this = this;
      let data = _this.multipleSelection;

      let headerList = [];
      for (let eachData of data) {
        if (eachData.allocateType === "auto") {
          headerList.push({ "id": eachData.id, "runs": eachData.runs });
        }
      }
      if (headerList.length > 0) {
        // 存在自动分配的数据
        let params = { headerList: headerList };
        await autodistribution(params)
          .then(res => {
            if (res.code !== 200) {
              _this.$message.error({
                message: "自动分配失败！" + res.message,
                offset: 200,
              });
              _this.allocateSuccess = false;
            }
          }).catch(error => {
            // _this.$message.error(error.toString());
            _this.allocateSuccess = false;
          });
      }
    },
    // 20201202 邓康欣 启动仿真
    async runSimulation() {
      let _this = this;
      let data = _this.experimentTableData;
      let selections = _this.multipleSelection;
      if (data.length === 0) {
        _this.$message.error({
          message: "请先添加实验文件",
          offset: 200,
        });
      } else if (selections.length === 0) {
        _this.$message.error({
          message: "请选择需要仿真的实验",
          offset: 200,
        });
      } else {
        await this.autoAllocate();
        await this.manualAllocate();
        if (_this.allocateSuccess) {
          let headerList = [];
          for (let eachData of selections) {
            headerList.push({ id: eachData.id });
          }
          let params = { headerList: headerList };
          startSimulation(params)
            .then(res => {
              if (res.code == 200) {
                _this.$message.success({
                  message: "启动成功，请在客户机列表中查看仿真进度",
                  offset: 200,
                });
              } else {
                _this.$message.error({
                  message: "启动失败",
                  offset: 200,
                });
              }
            }).catch(error => {
            _this.$message.error({
              message: error.toString(),
              offset: 200,
            });
          });
        }
        _this.allocateSuccess = true;
      }
    },
    // 20201202 邓康欣 手动分配
    trigerManualAllocateDialog(row) {
      this.selectedExperiment = row;
      let _this = this;
      let params = { startPage: 1, pageSize: 1000 };
      getMachineList(params)
        .then(res => {
          if (res.code == 200) {
            // 刷新数据
            let data = res.obj.info;
            data = data.filter(item => {
              if (item.statusCode === 1) {
                item.runs = 0;
                return item;
              }
            });
            _this.eachAllocateTableData = data;
            _this.manualAllocateDialogTitle = "手动分配" + row.experName;
            _this.manualAllocateDialogVisible = true;
          } else {
            _this.$message.error({
              message: "获取机器列表失败!",
              offset: 200,
            });
          }
        }).catch(error => {
        _this.$message.error(error.toString());
      });
    },
    // 20201202 邓康欣 修改运行次数，联动样本数
    changeRunNum(index, currentValue) {
      let data = this.experimentTableData[index];

      if (!currentValue || currentValue === "") {
        data.runs = 1;
      }
      data.planNumber = data.runs * data.planCount;
    },
    // 20201202 邓康欣 针对每个方案的手动分配
    eachManualAllocate() {

      let manualData = this.eachAllocateTableData;
      let selectedExperiment = this.selectedExperiment;
      let totalRunNum = 0;
      for (let eachData of manualData) {
        totalRunNum += eachData.runs;
      }
      if (totalRunNum > selectedExperiment.planNumber) {
        this.$message.error({
          message: "手动分配结果超过该试验的样本总数，请重新分配",
          offset: 200,
        });
      } else if (totalRunNum < selectedExperiment.planNumber) {
        this.$message.error({
          message: "手动分配结果小于该试验的样本总数，请重新分配",
          offset: 200,
        });
      } else {
        //高翠萍===2021.8.11
        let obj = {
          id: selectedExperiment.id,
          allocateType: selectedExperiment.allocateType,
        };
        if (this.list.length == 0) {
          this.list.push(obj);
        } else {
          let result = this.list.findIndex(item2 => obj.id == item2.id);
          if (result == -1) {
            this.list.push(obj);
          }
        }
        sessionStorage.setItem("distribution", JSON.stringify(this.list));
        this.list = JSON.parse(sessionStorage.getItem("distribution"));

        //高翠萍

        // 对于没设置方案数的机器（即方案数为0），作为废数据删除
        manualData = manualData.filter(function (item) {
          return item.runs !== 0;
        });
        for (let i = 0; i < manualData.length; i++) {
          this.rowIndex += 1;
          manualData[i].rowIndex = this.rowIndex;
        }
        let allManualData = this.allocateTableData, exist = false;
        for (let eachData of allManualData) {
          // 已经手动分配过了，替换分配方案
          if (eachData.id === selectedExperiment.id) {
            eachData.children = manualData;
            exist = true;
            break;
          }
        }
        if (!exist) {

          // 没有手动分配过，添加一项数据
          this.rowIndex += 1;
          allManualData.push({
            id: selectedExperiment.id,
            machineName: selectedExperiment.experName,
            runs: "",
            children: manualData,
            rowIndex: this.rowIndex
          });
          //高翠萍
          sessionStorage.setItem("mes", JSON.stringify(allManualData));
          //高翠萍
        }

        this.manualAllocateDialogVisible = false;
      }
    },
    // 20201202 邓康欣 获取机器列表
    getMachineList() {
      let _this = this;
      let params = { startPage: _this.currentPage, pageSize: _this.pageSize };
      getMachineList(params)
        .then(res => {
          if (res.code == 200) {
            // 刷新数据
            _this.totalNum = res.obj.num;
            _this.machineTableData = res.obj.info;
          } else {
            _this.$message.error({
              message: "刷新失败!",
              offset: 200,
            });
          }
        });
    },
    //2024/9/18 选中的机器列表
    clientHandleSelectionChange(val) {
      this.clientHandleSelectionList = val;
    },
    //删除选中的客户列表
    deleteMachineList() {
      let ids = [];
      this.clientHandleSelectionList.forEach((item) => {
        ids.push(item.id);
      });
      let str = ids.join(",");
      let params = { id: str };
      deleteMachine(params).then((res) => {
        if (res.code == "200") {
          this.$message.success("删除成功");
          this.currentPage = 1;//从第一页开始查询
          this.getMachineList();
        }
      }).catch(error => {
        _this.$message.error(error.toString());
      });
    },

    // 20201202 邓康欣 每页条数修改后触发的方法
    handleSizeChange(val) {
      this.pageSize = val;
      this.getMachineList();
    },
    // 20201202 邓康欣 当前页修改后触发的方法
    handleCurrentChange(val) {
      this.currentPage = val;
      this.getMachineList();
    },
    // 20201202 邓康欣 获取消息列表
    getMessageList() {
      let _this = this;
      getMessageList()
        .then(res => {
          if (res.code == 200) {
            // 刷新数据
            let data = res.obj, dealArray = [];
            data.forEach(item => dealArray.push("<p>" + item.create_date + ": " + item.record + "</p>"));
            this.messageArea = dealArray.join("");
          } else {
            _this.$message.error({
              message: "获取消息失败!",
              offset: 200,
            });
          }
        });
    },
    // 20201202 邓康欣 清空消息
    emptyMessage() {
      let _this = this;
      delExperimentLogInfo()
        .then(res => {
          if (res.code == 200) {
            // 刷新数据
            _this.$message.success({
              message: "清空成功",
              offset: 200,
            });
            this.messageArea = "";
          } else {
            _this.$message.error({
              message: "清空失败!",
              offset: 200,
            });
          }
        }).catch(error => {
        _this.$message.error(error.toString());
      });
    },
    // 20201203 邓康欣 删除一条手动分配的数据
    deleteOneManualAllocate(row) {
      let experimentId = row.id;
      let data = this.allocateTableData;
      let experimentData = this.experimentTableData;
      //高翠萍
      experimentData.forEach((item) => {
        if (item.id == experimentId) {
          item.allocateType = "auto";
          let result = this.list.findIndex(item2 => experimentId == item2.id);
          this.list.splice(result, 1);  //删除存入的信息
          sessionStorage.setItem("distribution", JSON.stringify(this.list));
          this.list = JSON.parse(sessionStorage.getItem("distribution"));

          let result1 = data.findIndex(item3 => experimentId == item3.id);

          this.allocateTableData.splice(result1, 1);  //删除存入的信息
          sessionStorage.setItem("mes", JSON.stringify(this.allocateTableData));
          this.allocateTableData = JSON.parse(sessionStorage.getItem("mes"));
        }
      });

      //高翠萍
    },
    // 20201210 邓康欣 运行次数改变联动样本总数的改变
    changeEachManualRuns(index, newValue) {
      if (!newValue || newValue === "") {
        this.eachAllocateTableData[index].runs = 0;
      }
    },
    // 20201210 邓康欣 选中的实验
    handleSelectionChange(val) {
      this.multipleSelection = val;
    },
    // 20201210 邓康欣 响应用户的分配操作
    changeAllocate(item, row) {

      if (item === "manual") {
        // 手动分配
        this.trigerManualAllocateDialog(row);
      } else {
        //高翠萍
        this.deleteOneManualAllocate(row);

      }
    },
    // 20201210 邓康欣 取消仿真
    cancelSimulation() {
      let _this = this;
      let data = this.multipleSelection;
      if (data.length === 0) {
        this.$message.error({
          message: "请选择需要取消仿真的实验",
          offset: 200,
        });
      } else {
        let headerList = new Array();
        // 删除存在的手动分配数据
        for (let i = 0; i < data.length; i++) {
          this.deleteOneManualAllocate(data[i]);
          headerList.push({ id: data[i].id });
        }

        let params = { headerList: headerList };
        cancelSimulation(params)
          .then(res => {
            if (res.code == 200) {
              // 刷新数据
              _this.$message.success({
                message: "取消仿真成功",
                offset: 200,
              });
            } else {
              _this.$message.error({
                message: "取消仿真失败!",
                offset: 200,
              });
            }
          }).catch(error => {
          _this.$message.error(error.toString());
        });
      }
    },
    // 20201211 邓康欣 取消弹框时，设置为自动分配
    closeManualDialog() {
      let selectedExperiment = this.selectedExperiment;
      selectedExperiment.allocateType = "auto";
      this.manualAllocateDialogVisible = false;
    },
    //进入页面获取的数据
    getExperimentInfo() {
      let _this = this;
      var query = {};
      experimentInfo(query)
        .then(res => {
          if (res.code == 200) {
            if (sessionStorage.getItem("distribution") == null || sessionStorage.getItem("distribution") == []) {
              res.obj.forEach(each => each.allocateType = "auto");
              let data = _this.experimentTableData;
              _this.experimentTableData.push.apply(data, res.obj);
            } else {
              res.obj.forEach((item) => {
                item.allocateType = "auto";
                let result = this.list.find(item2 => item.id == item2.id);
                if (result) item.allocateType = result.allocateType;
              });
              _this.experimentTableData = res.obj;
            }
          }
        });
    },

    //客户机列表============2024.9.18

    //禁止选择
    selectable(row, index) {
      return row.statusCode != 1;
    },

  }
};
</script>

<style scoped lang="scss">
.experiment-container {
  padding: 20px;
  height: 100%;
  display: flex;
  flex-direction: column;
  gap: 10px;


  .row {
    flex: 1;
    display: flex;
    gap: 10px;

    .column {
      background-color: #013A48;
      padding: 5px 10px;
      flex: 1;

      &:first-child {
        flex: 1.4;
      }
    }
  }
}

.tableTitle {
  font-size: 16px;
}

.tableHead {
  display: flex;
  height: 34px;
  line-height: 34px;
  flex-direction: row;
  margin-bottom: 10px;
}

</style>
