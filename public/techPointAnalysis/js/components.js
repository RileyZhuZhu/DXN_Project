Vue.component("v-mod-add", {
  props: ["addClass", "tree", "node"],
  template: "\
    <div>\
        <el-row>\
            <el-col :span=\"24\">\
                <el-input \
                    placeholder=\"请输入节点名\" \
                    v-model=\"addInfo1\">\
                    <template slot=\"prepend\">node&nbsp</template>\
                </el-input>\
            </el-col>\
        </el-row>\
        <el-row>\
            <el-col :span=\"24\">\
                <el-input v-model=\"addInfo2\" \
                type=\"textarea\" \
                placeholder=\"摘要内容\">\
                </el-input>\
            </el-col>\
        </el-row>\
        <el-row type=\"flex\" justify=\"space-around\">\
            <el-col :span=\"6\">\
                <el-autocomplete class=\"inline-input\" \
                     v-model=\"select1\" \
                     :fetch-suggestions=\"querySearchSelect1\"\
                     placeholder=\"请输入添加的上级节点名\">\
                </el-autocomplete>\
            </el-col>\
            <el-col :span=\"6\">\
                <el-autocomplete class=\"inline-input\" \
                                 v-model=\"select2\" \
                                 :fetch-suggestions=\"querySearchSelect2\"\
                                 placeholder=\"请输入关联关系\">\
                </el-autocomplete>\
            </el-col>\
            <el-eol :span=\"6\">\
                <el-button type=\"primary\" @click=\"addButtonClick\">添加节点</el-button>\
            </el-eol>\
        </el-row>\
    </div>",
  data: function () {
    return {
      tree: this.tree,
      node: this.node,
      addClass: this.addClass,
      addInfo1: "",
      addInfo2: "",
      select1: "",
      select2: "",
      addLabel: []
    };
  },
  methods: {
    addButtonClick: function () {
      if (this.addInfo1 === "") {
        this.$message({
          message: "节点名不能为空",
          type: "warning"
        });
        return;
      } else if (this.select1 === "") {
        this.$message({
          message: "请选择第一层选项",
          type: "warning"
        });
        return;
      } else if (this.select2 === "") {
        this.$message({
          message: "第二层选项不能为空"
        });
        return;
      }
      let node = this.tree.findNode(this.addInfo1);
      if (node instanceof Node) {
        this.$message({
          message: "重复的添加",
          type: "warning"
        });
        return;
      }
      let data = {
        parent: this.tree.parent.name,
        top: this.select1,
        node: this.addInfo1,
        label: this.select2,
        abstract: this.addInfo2,
        belong: BELONG
      };
      let _this = this;
      if (data.top === data.parent) {
        this.$message({
          message: "错误的上级节点",
          type: "warning"
        });
        return;
      }
      get(Url.getNodeAdd(), data, function (data) {
        if (data.status === 1) {
          _this.$message({
            message: "添加成功",
            type: "success"
          });
          _this.nodeAdd(_this.tree.parent.name, _this.select1, _this.addInfo1, _this.select2);
        } else {
          this.message.error("添加失败");
        }
      });
    },
    classChange: function () {
      let temp = [];
      wordStruct[this.select1].map(value => temp.push({ value: value }));
      this.addLabel = temp;
      this.select2 = "";
    },
    querySearchSelect2(queryString, cb) {
      cb(this.addLabel);
    },
    querySearchSelect1(queryString, cb) {
      let temp = [];
      if (this.node.name !== this.tree.parent.name) {
        temp = [{ value: this.node.name || "" }];
      }
      this.addClass.map(value => temp.push({ value: value }));
      cb(temp);
    },
    nodeAdd(parent, top, node, label) {
      /**
       * 页面显示添加节点
       */
      if (this.tree.findNode(top) !== null) {
        netWork.addNode(node);
        netWork.addEdges(top, node, label);
        this.tree.addNode({ top: top, name: node, label: label });
        return;
      }
      if (!(this.tree.getChildren().includes(top))) {
        this.tree.addNode({ top: parent, name: top, label: "类别" });
        netWork.addNode(top, "gray");
        netWork.addEdges(parent, top, "类别");
      }
      this.tree.addNode({ top: top, name: node, label: label });
      netWork.addNode(node);
      netWork.addEdges(top, node, label);
    }
  },
  watch: {
    node: function () {
      this.addInfo1 = "";
      this.addInfo2 = "";
      this.alterLabel = [];
      this.select1 = "";
      this.select2 = "";
    },
    select1: function () {
      this.classChange();
    }
  }
});

Vue.component("v-mod-alter", {
  props: ["alterClass", "tree", "node"],
  template: "\
    <div>\
        <el-row type=\"flex\" justify=\"center\" gutter=\"50\">\
            <el-col :span=\"8\">\
                <el-autocomplete class=\"inline-input\" \
                     v-model=\"alterInfo1\" \
                     :fetch-suggestions=\"querySearch1\"\
                     placeholder=\"请输入修改的上级节点名\">\
                </el-autocomplete>\
            </el-col>\
            <el-col :span=\"8\">\
                <el-autocomplete class=\"inline-input\" \
                                 v-model=\"alterInfo2\" \
                                 :fetch-suggestions=\"querySearch2\"\
                                 placeholder=\"请输入关联关系\">\
                </el-autocomplete>\
            </el-col>\
            <el-col :span=\"8\">\
                <el-button @click=\"confirm\" type=\"primary\">&nbsp&nbsp确认修改&nbsp&nbsp</el-button>\
            </el-col>\
        </el-row>\
    </div>",
  data: function () {
    return {
      tree: this.tree,
      node: this.node,
      alterInfo1: "",
      alterInfo2: "",
      // alterClass: this.alterClass,
      alterLabel: []
    };
  },
  methods: {
    confirm: function () {
      if (this.alterInfo1 === "" || this.alterInfo2 === "") {
        this.$message("请补全参数!");
        return;
      }
      let args = {
        name: this.node.name,
        parent: this.tree.parent.name,
        toClass: this.alterInfo1,
        toLabel: this.alterInfo2
      };
      let _this = this;
      get(Url.getPageNext(), { parent: args.parent }, function () {
        get(Url.getNodeUpdate(), args, function (data) {
          if (data.status !== undefined && data.status === 1) {
            _this.$message({
              message: "修改成功!",
              type: "success"
            });
            reload();
          } else {
            _this.$message.error("修改错误!");
          }
        });
      });
    },
    classChange: function () {
      let temp = [];
      wordStruct[this.alterInfo1].map(value => temp.push({ value: value }));
      this.alterLabel = temp;
      this.alterInfo2 = "";
    },
    querySearch2(queryString, cb) {
      cb(this.alterLabel);
    },
    querySearch1(queryString, cb) {
      let temp = [];
      this.alterClass.map(value => temp.push({ value: value }));
      cb(temp);
    }
  },
  watch: {
    node: function () {
      this.alterInfo1 = "";
      this.alterInfo2 = "";
      this.alterLabel = [];
    },
    alterInfo1() {
      this.classChange();
    }
  }
});

Vue.component("v-mod-paper", {
  props: ["node", "localTab"],
  template: "\
    <div>\
        <div v-show=\"waitLoading\">\
            <p><strong>{{ text }}</strong></p>\
        </div>\
        <div v-show=\"!waitLoading\">\
            <div v-show=\"!showChart\">\
                <p><strong>没有该词条相对应的数据</strong></p>\
            </div>\
            <div v-show=\"showChart\">\
                <el-row>\
                    <el-col :span=\"24\">\
                        <div>\
                            <canvas id=\"chart\"></canvas>\
                        </div>\
                    </el-col>\
                </el-row>\
            </div>\
        </div>\
    </div>",
  data: function () {
    return {
      localTab: this.localTab,
      node: this.node,
      paper: { total: "", time: "", abstract: "", title: "", address: "", author: "" },
      chart: null,
      showChart: true,
      waitLoading: false,
      text: "数据加载中",
      dotLength: 1
    };
  },
  methods: {
    setPaper: function (id) {
      let _this = this;
      get(Url.getPaperData(), { id: id }, function (data) {
        let paper = data["items"][0];
        _this.paper.author = paper.author;
        _this.paper.abstract = paper.abstract;
        _this.paper.title = paper.title;
        _this.paper.address = paper.address;
      });
    },
    setChart: function (array) {
      let chartDataset = {};
      array.map(function (value) {
        if (chartDataset[value.time] === undefined) {
          chartDataset[value.time] = 1;
        } else {
          chartDataset[value.time] += 1;
        }
      });
      let ctx = document.getElementById("chart");
      let label = this.node.name;
      if (this.chart === null) {
        this.chart = new Chart(ctx, {
          type: "line",
          data: {
            datasets: [{
              label: label,
              borderColor: "pink",
              data: Object.values(chartDataset)
            }],
            labels: Object.keys(chartDataset)
          }
        });
      } else {
        this.chart.data.labels = Object.keys(chartDataset);
        this.chart.data.datasets[0].data = Object.values(chartDataset);
        this.chart.data.datasets[0].label = label;
        this.chart.update();
      }
    },
    loading: function () {
      if (this.waitLoading) {
        let dot = ".";
        dot = dot.repeat(this.dotLength);
        this.text = "数据加载中" + dot;
        this.dotLength = (this.dotLength % 5) + 1;
        setTimeout(this.loading, 300);
      }
    }
  },
  watch: {
    localTab: function () {
      if (this.localTab === "2") {
        let value = this.node.name;
        let _this = this;
        this.waitLoading = true;
        this.loading();
        get(Url.getPaperSearch(), { value: value }, function (data) {
          if (data["status"] === 1) {
            _this.showChart = true;
            let res = data["res"];
            let temp = res[res.length - 1];
            _this.paper.time = temp.time;
            _this.paper.total = res.length;
            // _this.setPaper(temp.id);
            _this.setChart(res);
          } else {
            _this.paper = { total: "", time: "", abstract: "", title: "", address: "", author: "" };
            _this.showChart = false;
          }
          _this.waitLoading = false;
        });
      }
    }
  }
});

Vue.component("v-mod-ltp", {
  props: ["node", "tree", "localTab"],
  template: "\
    <div>\
        <el-row>\
            <el-col :span=\"24\">\
                <div>\
                    keyword: <strong>{{ words }}</strong>\
                </div>\
            </el-col>\
        </el-row>\
        <el-row>\
            <el-col :span=\"24\">\
                <div>\
                    VOB: <strong>{{ labels }}</strong>\
                </div>\
            </el-col>\
        </el-row>\
    </div>",
  data: function () {
    return {
      localTab: this.localTab,
      node: this.node,
      tree: this.tree,
      words: "",
      labels: ""
    };
  },
  watch: {
    localTab: function () {
      if (this.localTab === "3") {
        let args = {
          parent: this.tree.parent.name,
          node: this.node.name
        };
        let _this = this;
        get(Url.getNodeLtpWords(), args, function (data) {
          _this.words = "[ " + data["words"].toString() + " ]";
        });
        get(Url.getNodeLtpLabel(), args, function (data) {
          _this.labels = "[ " + data["labels"].toString() + " ]";
        });
      }
    }
  }
});

Vue.component("v-dialog-mod", {
  props: ["node", "tree", "alterClass"],
  template: "\
    <div>\
        <el-tabs v-model=\"localTab\" stretch>\
            <el-tab-pane :disabled=\"node.special\" label=\"修改\" value=\"修改\">\
                <v-mod-alter :alter-class=\"alterClass\" :tree=\"tree\" :node=\"node\"></v-mod-alter>\
            </el-tab-pane>\
            <el-tab-pane label=\"添加\" value=\"添加\">\
                <v-mod-add :tree=\"tree\" :node=\"node\" :add-class=\"alterClass\"></v-mod-add>\
            </el-tab-pane>\
            <el-tab-pane label=\"相关论文\" value=\"相关论文\">\
                <v-mod-paper :node=\"node\" :local-tab=\"localTab\"></v-mod-paper>\
            </el-tab-pane>\
            <el-tab-pane :disabled=\"node.special\" label=\"LTP分类数据\" value=\"LTP分类数据\">\
                <v-mod-ltp :node=\"node\" :local-tab=\"localTab\" :tree=\"tree\"></v-mod-ltp>\
            </el-tab-pane>\
        </el-tabs>\
    </div>",
  data: function () {
    return {
      node: this.node,
      tree: this.tree,
      // alterClass: Object.keys(wordStruct),
      localTab: ""
    };
  },
  watch: {
    node: function () {
      this.localTab = this.node.special ? "1" : "0";
    }
  },
});

Vue.component("v-dialog", {
  props: ["showDialog", "node", "alterClass", "tree"],
  template: "\
    <div>\
        <el-dialog :visible.sync=\"showDialog\" \
                    width=\"50%\"\
                    :before-close=\"handleClose\"\
                    center>\
            <h3 slot=\"title\">{{ node.name }}[{{ node.en }}]</h3>\
            <div>\
                <div>\
                    <el-row type=\"flex\">\
                        <el-col :span=\"6\" offset=\"18\">\
                            <el-button @click=\"openNewPage(node.name)\">使用新页面分析该节点</el-button>\
                        </el-col>\
                    </el-row>\
                </div>\
                <el-row>\
                    <el-col :span=\"6\" offset=\"18\">\
                        <el-button @click=\"deleteNode\">删除该节点</el-button>\
                    </el-col>\
                </el-row>\
                <el-row v-show=\"!(tree.getChildren().includes(node.name)) || node.name === tree.parent.name\">\
                    <el-col :span=\"6\" offset=\"18\">\
                        <el-switch v-model=\"switchValue\" \
                                   inactive-text=\"显示子节点\" \
                                   @change=\"switchChange\">\
                        </el-switch>\
                    </el-col>\
                </el-row>\
                <el-row>\
                    <el-col :span=\"24\">\
                        <div>{{node.abstract}}</div>\
                    </el-col>\
                </el-row>\
            </div>\
            <v-dialog-mod slot=\"footer\" \
                            :node=\"node\" \
                            :alter-class=\"alterClass\" \
                            :tree=\"tree\">\
            </v-dialog-mod>\
        </el-dialog>\
    </div>",
  data: function () {
    return {
      special: ["子类", "父类"],
      tree: this.tree,
      node: this.node,
      switchValue: false
    };
  },
  methods: {
    handleClose: function () {
      this.$emit("close");
    },
    openNewPage: function (name) {
      let _this = this;
      get(Url.getPageNext(), { parent: name }, function () {
        window.open(Url.getSourcePage(app.belong));
        _this.$emit("close");
      });
    },
    switchChange(value) {
      let parent = this.tree.parent.name;
      let node = this.node.name;
      let _this = this;
      if (value) {
        get(Url.getNodeUrl(), { parent: parent, class: node }, function (data) {
          let nodes = data.nodes;
          Object.keys(nodes).map(function (value) {
            nodes[value].map(function (name) {
              _this.tree.addNode({ top: node, name: name, label: value });
              netWork.addNode(name);
              netWork.addEdges(node, name, value);
            });
          });
        });
      }
    },
    deleteNode: function () {
      let parent = this.tree.parent.name;
      let node = this.node.name;
      let _this = this;
      if (this.tree.parent === this.node) {
        this.deleteTree();
      } else if (this.tree.getChildren().includes(node)) {
        this.deleteClass();
      } else {
        get(Url.getPageNext(), { parent: parent }, function () {
          get(Url.getNodeDelete(), { parent: parent, node: node }, function (data) {
            _this.handleStatue(data);
          });
        });
      }
    },
    deleteTree() {
      let parent = this.tree.parent.name;
      let _this = this;
      get(Url.getNodeDeleteAny(), { parent: parent }, function (data) {
        _this.handleStatue(data);
      });
    },
    deleteClass() {
      let parent = this.tree.parent.name;
      let node = this.node.name;
      let _this = this;
      get(Url.getPageNext(), { parent: parent }, function () {
        get(Url.getNodeDeleteAny(), { parent: parent, top: node }, function (data) {
          _this.handleStatue(data);
        });
      });

    },
    handleStatue(data) {
      if (data.status === 1) {
        this.$message({
          type: "success",
          message: "删除成功"
        });
        reload();
      } else {
        this.$message({
          type: "warning",
          message: "删除失败"
        });
      }
    }
  },
  watch: {
    node(new_, old) {
      this.switchValue = Object.keys(new_.recordChild).length !== 0;
    }
  }
});


Vue.component("v-dialog-keywords", {
  props: ["showKeywordsDialog"],
  template: `
    <div>
      <el-dialog
        :visible.sync="showKeywordsDialog"
        width="50%"
        top="5vh"
        :before-close="handleClose"
        title="领域技术词候选集"
        center>
        <!-- 双栏布局 -->
        <el-row :gutter="20">
          <!-- 左侧：领域技术词候选集 -->
          <el-col :span="12">
            <div class="candidate-panel">
              <h4>领域技术词候选集
<!--                <el-input size="mini" style="width: 200px;float: right;border-radius: 5px" placeholder="搜索领域技术词"></el-input>-->
              </h4>
              <div class="tag-list">
                <!-- 用 div + 自定义样式实现可点击标签 -->
                <div
                  v-for="item in candidateList"
                  :key="item"
                  class="tag-item"
                  :class="{ 'active-tag': selectedIds.includes(item) }"
                  @click="toggleItem(item)"
                >
                  {{ item }}
                </div>
              </div>
            </div>
          </el-col>

          <!-- 右侧：已选关键技术 -->
          <el-col :span="12">
            <div class="selected-panel">
              <h4>关键技术</h4>
              <el-table border :data="selectedList" style="width: 100%" :height="470" :show-header="false" :cell-style="{padding: '0'}" :row-style="{height: '30px'}">
                <el-table-column label="技术名称" align="center">
                  <template slot-scope="scope">{{ scope.row }}</template>
                </el-table-column>
                <el-table-column label="操作" width="120px" align="center">
                  <template slot-scope="scope">
                    <el-button type="text" @click="toggleItem(scope.row)">取消选择</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </el-col>
        </el-row>
        <div
          slot="footer"
          class="dialog-footer"
        >
          <el-button type="primary" @click="$emit('close')">关闭</el-button>
        </div>
      </el-dialog>
    </div>
  `,
  data: function () {
    return {
      candidateList: [],
      selectedList: [],
      selectedIds: [],
      toggleItemTimer: null
    };
  },
  watch: {
    showKeywordsDialog: {
      handler(newValue, oldValue) {
        if (newValue) {
          this.getData();
        } else {
          // 清除防抖定时器
          if (this.toggleItemTimer) {
            clearTimeout(this.toggleItemTimer);
            this.toggleItemTimer = null;
          }
          this.candidateList = [];
          this.selectedList = [];
          this.selectedIds = [];
        }
      }
    }
  },
  methods: {
    handleClose: function () {
      // 清除防抖定时器
      if (this.toggleItemTimer) {
        clearTimeout(this.toggleItemTimer);
        this.toggleItemTimer = null;
      }
      this.$emit("close");
    },

    /**
     * @description { 获取技术词候选集 }
     * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
     * @date { 2026/1/27 }
     * @param { Null }
     * @return { Null }
     */
    getData() {
      let _this = this;
      post(Url.getTechnicalTermData(), {}, function (data) {
        if (data.status !== 1) {
          _this.$message.error(data.message);
          return;
        }
        _this.candidateList = data.all_technical_points;
        _this.selectedList = data.key_technical_points;
        _this.candidateList.forEach(item => {
          _this.selectedList.forEach(item1 => {
            if (item === item1) {
              _this.selectedIds.push(item);
            }
          });
        });
      });
    },
    toggleItem: function () {
      return function (item) {
        let _this = this;
        // 清除之前的定时器
        if (this.toggleItemTimer) {
          clearTimeout(this.toggleItemTimer);
        }
        // 设置新的定时器，300ms后执行
        this.toggleItemTimer = setTimeout(() => {
          const index = this.selectedIds.indexOf(item);
          if (index === -1) {
            post(Url.toggleKeyStatus(), { entity_text: item }, function (data) {
              if (data.status !== 1) {
                _this.$message.error(data.message);
                return;
              }
              // 未选中，添加到选中列表
              _this.selectedIds.push(item);
              _this.selectedList.push(item);
              _this.$message.success(data.message);
            });

          } else {
            post(Url.toggleKeyStatus(), { entity_text: item }, function (data) {
              if (data.status !== 1) {
                _this.$message.error(data.message);
                return;
              }
              // 已选中，从选中列表移除
              _this.selectedIds.splice(index, 1);
              _this.selectedList = _this.selectedList.filter(selectedItem => selectedItem !== item);
              _this.$message.success(data.message);
            });
          }
        }, 300);
      };
    }()
  },
});
