let BELONG = null;

function judgeBelong() {
  let temp = location.href.split("/");
  BELONG = temp[temp.length - 1];
  if (!(["zh", "en"].includes(BELONG))) {
    BELONG = "zh";
  }
}

function reload() {
  setTimeout(function () {
    location.reload();
  }, 1000);
}

function downloadCsv() {
  let name = app.tree.parent.name;
  get(Url.getCreateCsv(), { "parent": name }, function (data) {
    let path = data["path"];
    if (path !== "fail") {
      let url = Url.getDownCsv() + data["path"];
      const link = document.createElement("a");
      link.href = url;
      link.download = data["path"] + ".csv";
      document.body.appendChild(link);
      link.click();
      document.body.removeChild(link);
    }
  });
}

window.onkeydown = function (e) {
  if (!app.csvLock && e.key === "d") {
    downloadCsv();
  }
};

function exportData() {
  const link = document.createElement("a");
  link.href = API_BASE_URL + "/graph/export/graph.csv";
  link.download = "graph.csv";
  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
}


//vis-network固定代码
let options = {
  edges: {
    arrows: {
      to: {
        enabled: true,
        scaleFactor: 0.5
      }
    }
  }
};
let netWork = {
  nodes: new vis.DataSet([]),
  edges: new vis.DataSet([]),
  recordId: {},
  recordName: {},
  length: 1,
  setNodes: function (nodes) {
    this.nodes.clear();
    this.recordClear();
    let _this = this;
    nodes.map(function (value) {
      if (value.label in TreeClassRecord) value.color = "gray";
      _this.nodes.add(value);
      _this.addRecord(value.label, value.id);
    });
  },
  setEdges: function (edges) {
    this.edges.clear();
    edges.map(value => this.edges.add(value));
  },
  setObject: function (parent, obj) {
    this.nodes.clear();
    this.edges.clear();
    this.recordClear();
    let id = 1;
    this.addRecord(parent, id);
    this.nodes.add({ id: id++, label: parent, color: "gray" });
    let _this = this;
    let labels = Object.keys(obj);
    let label = "";
    for (let i = 0; i < labels.length; i++) {
      label = labels[i];
      obj[label].map(function (value) {
        _this.nodes.add({ id: id, label: value });
        _this.addRecord(value, id);
        _this.edges.add({ from: 1, to: id++, label: label });
      });
    }
  },
  addRecord: function (name, id) {
    this.recordId[id] = name;
    this.recordName[name] = id;
    this.length++;
  },
  recordClear: function () {
    this.recordName = {};
    this.recordId = {};
  },
  getNameForId: function (id) {
    return this.recordId[id];
  },
  addNode: function (name, color) {
    let id = this.getNewId();
    if (color === undefined) {
      this.nodes.add({ id: id, label: name });
    } else {
      this.nodes.add({ id: id, label: name, color: color });
    }
    this.addRecord(name, id);
  },
  addEdges: function (parent, node, label) {
    let pId = this.recordName[parent];
    let nId = this.recordName[node];
    if (nId === undefined || pId === undefined) return;
    this.edges.add({ from: pId, to: nId, label: label });
  },
  getNewId() {
    let temp = this.length;
    while (true) {
      if (temp in this.recordId) {
        temp++;
      } else {
        return temp;
      }
    }
  }
};
let network = null;

function createNetwork() {
  network = new vis.Network(document.getElementById("graph"), netWork, options);

  // 2026.6.1 关闭节点点击事件
  // network.on("click", function (event) {
  //   if (event.nodes.length > 0) {
  //     let id = event.nodes[0];
  //     let name = netWork.getNameForId(id);
  //     let node = app.tree.findNode(name);
  //     if (node instanceof Node) {
  //       node.initArgs();
  //       app.clickNode = node;
  //       app.showDialog = true;
  //       app.csvLock = true;
  //     }
  //   }
  // });
}

//vis-network固定代码

// 接口基础地址配置
const API_BASE_URL = window.parent.API_PYTHON_URL; // 请修改为实际的后端接口地址

let Url = {
  getClassUrl: function () {
    return API_BASE_URL + "/graph/class";
  },
  getParentsUrl: function () {
    return API_BASE_URL + "/graph/parents";
  },
  getNodeUrl: function () {
    return API_BASE_URL + "/graph/node";
  },
  getNodeUpdate: function () {
    return API_BASE_URL + "/graph/node/update";
  },
  getCreateCsv: function () {
    return API_BASE_URL + "/graph/node/create/csv";
  },
  getDownCsv: function () {
    return API_BASE_URL + "/graph/node/down/csv/";
  },
  getAbstract: function () {
    return API_BASE_URL + "/graph/node/abstract";
  },
  getEn: function () {
    return API_BASE_URL + "/graph/node/en";
  },
  getNodeAdd: function () {
    return API_BASE_URL + "/graph/node/add";
  },
  getPaperSearch: function () {
    return API_BASE_URL + "/graph/paper/search";
  },
  getPaperData: function () {
    return API_BASE_URL + "/graph/paper/detailed";
  },
  getGraphCreate: function () {
    return API_BASE_URL + "/graph/tree/add";
  },
  getGraphTreeExist: function () {
    return API_BASE_URL + "/graph/tree/exist";
  },
  getGraphCreatingState: function () {
    return API_BASE_URL + "/graph/tree/add/state";
  },
  getSourcePage: function (belong) {
    return API_BASE_URL + "/graph/" + belong;
  },
  getPageNext: function () {
    return API_BASE_URL + "/graph/page/next";
  },
  getNodeDelete: function () {
    return API_BASE_URL + "/graph/node/delete";
  },
  getNodeLtpWords: function () {
    return API_BASE_URL + "/graph/node/ltp/words";
  },
  getNodeLtpLabel: function () {
    return API_BASE_URL + "/graph/node/ltp/label";
  },
  getNodeDeleteAny() {
    return API_BASE_URL + "/graph/node/delete/any";
  },
  getExportData() {
    return API_BASE_URL + "/graph/export/data";
  },
  getTechnicalTermData(){
    return API_BASE_URL + "/graph/technical-points/candidates";
  },
  toggleKeyStatus(){
    return API_BASE_URL + "/graph/technical-points/toggle-key-status";
  }
};

function _analysisParam(url, param) {
  if (param !== undefined && param.constructor !== Object) return url;
  return url + "?" + Object.keys(param).map(key => key + "=" + param[key]).join("&");
}

function get(url, param, back) {
  if (arguments.length === 3 || param.constructor === Object) {
    url = _analysisParam(url, param);
  } else {
    back = param;
  }
  let xhr = new XMLHttpRequest();
  xhr.open("GET", url, true);
  xhr.send();
  xhr.onreadystatechange = function () {
    if (xhr.readyState === 4 && xhr.status === 200) {
      let res = xhr.responseText;
      return typeof res === "string" ? back(JSON.parse(res)) : back(res);
    } else if (xhr.readyState === 4) {
      if (typeof app !== 'undefined' && app.$message) {
        app.$message({
          message: "请求失败",
          type: "error"
        });
      }
    }
  };
}

function post(url, data, back) {
  let xhr = new XMLHttpRequest();
  xhr.open("POST", url, true);
  xhr.setRequestHeader("Content-Type", "application/json");
  xhr.send(JSON.stringify(data));
  xhr.onreadystatechange = function () {
    if (xhr.readyState === 4 && xhr.status === 200) {
      let res = xhr.responseText;
      return typeof res === "string" ? back(JSON.parse(res)) : back(res);
    } else if (xhr.readyState === 4) {
      if (typeof app !== 'undefined' && app.$message) {
        app.$message({
          message: "请求失败",
          type: "error"
        });
      }
    }
  };
}

let wordStruct = {
  "子概念": ["方法", "公式", "组成", "模型", "算法", "实验", "现象", "理论", "工具", "产品"],
  "不相关": ["历史", "机构", "人", "专用数据", "事件", "应用领域"],
  "相关": ["相关"],
  "子类": [],
  "父类": [],
  "同类": ['同类'],
  "重点人员": ['重点人员'],
  "创新点": ['创新点'],
};

class Node {
  constructor(name, id, parent = null) {
    this.name = name;   // 自身节点名字
    this.id = id;       // 自身ID
    this.labels = {}; // 节点的关系记录
    this.recordChild = {}; // 子节点
    this.parent = parent;  // 父节点
    this.abstract = null; // 摘要内容
    this.en = null; //英文翻译
  }

  addChild(pos) {
    // 递归添加节点
    let top = pos.top;
    let name = pos.name;
    let id = pos.id;
    if (top === this.name) {
      this.recordChild[name] = new Node(name, id, this);
      this.labels[name] = pos.label;
      return this.id;
    } else if (top in this.recordChild) {
      return this.recordChild[top].addChild(pos);
    } else {
      let keys = Object.keys(this.recordChild);
      let res = null;
      for (let i = 0; i < keys.length; i++) {
        res = this.recordChild[keys[i]].addChild(pos);
        if (typeof res === "number") return res;
      }
      return null;
    }
  }

  findNode(name) {
    //搜索节点
    if (name === this.name) {
      return this;
    } else if (name in this.recordChild) {
      return this.recordChild[name];
    } else {
      let keys = Object.keys(this.recordChild);
      let res = null;
      for (let i = 0; i < keys.length; i++) {
        res = this.recordChild[keys[i]].findNode(name);
        if (res instanceof Node) return res;
      }
      return null;
    }
  }

  getChildrenEdges() {
    // 获取从当前节点开始的, 所有子节点的边和关系
    let keys = Object.keys(this.recordChild);
    if (keys.length === 0) return [];
    let self = {};
    self[this.name] = this.labels;
    let all = [self];
    for (let i = 0; i < keys.length; i++) {
      this.recordChild[keys[i]].getChildrenEdges().map(v => all.push(v));
    }
    return all;
  }

  initArgs() {
    if (this.root === undefined) return;
    this.initEn();
    this.initAbstract();
  }

  initAbstract() {
    if (this.abstract === null && this.abstractSpecial() === undefined) {
      let treeName = this.root;
      let _this = this;
      get(Url.getAbstract(), { "node": this.name, "parent": treeName }, function (data) {
        _this.abstract = data["abstract"];
      });
    }
  }

  abstractSpecial() {
    let status = undefined;
    if (this.name === this.root) {
      this.abstract = "根节点";
      status = true;
    } else {
      let label = this.parent.labels[this.name];
      switch (label) {
        case "类别":
          this.abstract = "概念节点";
          status = true;
          break;
        case "子类":
        case "父类":
          this.abstract = "特殊节点";
          status = true;
          break;
      }
    }
    this.special = status; //没有摘要的节点, 设置为特殊
    return status;
  }

  initEn() {
    if (this.en === null) {
      let treeName = this.root;
      let _this = this;
      get(Url.getEn(), { node: this.name, "parent": treeName }, function (data) {
        _this.en = data["en"];
      });
    }
  }

  getChildren() {
    return Object.keys(this.recordChild);
  }

  getLabels() {
    return this.labels;
  }

  getRecordChild() {
    return this.recordChild;
  }

  getNodes() {
    let values = Object.values(this.recordChild);
    if (values.length === 0) return [];
    for (let i = 0; i < values.length; i++) {
      values[i].getNodes().map(value => values.push(value));
    }
    return values;
  }
}

let TreeClassRecord = {};

class Tree {
  constructor(name) {
    this._recordNodeId = {};
    this._id = 1;
    this._saveTree = [this];
    this.finished = false;
    if (name !== undefined) {
      this._recordNodeId[name] = 0;
      this.parent = new Node(name, 0);
    }
  }

  setName(name) {
    this._recordNodeId = {};
    this._id = 1;
    this._recordNodeId[name] = 0;
    this.parent = new Node(name, 0);
  }

  getChildren() {
    return this.parent.getChildren();
  }

  getChildLabels(name) {
    if (!(name in this.parent.recordChild)) return;
    let nodeLabels = this.parent.getRecordChild()[name].getLabels();
    let labels = {};
    Object.keys(nodeLabels).map(function (k) {
      let label = nodeLabels[k];
      if (labels[label] === undefined) {
        labels[label] = [k];
      } else {
        labels[label].push(k);
      }
    });
    return labels;
  }

  findNode(name) {
    let tree = null;
    let node = null;
    for (let i = 0; i < this._saveTree.length; i++) {
      tree = this._saveTree[i];
      if (!(name in tree._recordNodeId)) continue;
      node = tree.parent.findNode(name);
      node.root = tree.parent.name;
    }
    return node;
  }

  addNode(pos) {
    // 增加节点
    // {top: 父节点, name: 节点名, label: 与父节点关系}
    let top = pos.top;
    let name = pos.name;
    if (this._recordNodeId[top] === undefined) return;
    if (this._recordNodeId[name] !== undefined) return;
    if (pos.label === "类别") TreeClassRecord[name] = null;
    this._recordNodeId[name] = this._id;
    pos.id = this._id++;
    this.parent.addChild(pos);
  }

  addTree(tree) {
    if (!(tree instanceof Tree)) return;
    if (tree.parent.name === this.parent.name) return;
    if (!(tree.parent.name in this._recordNodeId)) return;
    let nodes = tree.parent.getNodes();
    nodes.map(function (node) {
      netWork.addNode(node.name);
      let label = node.parent.labels[node.name];
      netWork.addEdges(node.parent.name, node.name, label);
    });
    this._saveTree.push(tree);
  }

  getNodesAndEdges(name, back) {
    if (typeof name === "function") {
      back = name;
      name = this.parent.name;
    }
    if (!(name in this._recordNodeId)) return;
    let edges = [];
    let nodes = [];
    let startNode = this.parent.findNode(name);
    let nodeEdges = startNode.getChildrenEdges();
    if (name === this.parent.name) {
      let temp = nodeEdges[0][name]; // 创建整课树时要去掉首节点,不然会出错
      let tempParentId = this._recordNodeId[name];
      let _this = this;
      Object.keys(temp).map(k => edges.push({
        from: tempParentId,
        to: _this._recordNodeId[k],
        label: temp[k]
      }));
      nodeEdges[0][name] = {};
    }
    for (let i = 0; i < nodeEdges.length; i++) {
      this._mappingNode(nodeEdges[i], nodes, edges);
    }
    if (nodes.length === 1 && nodes[0].label === this.parent.name) {
      let _this = this;
      Object.keys(this.parent.recordChild).map(v => nodes.push({
        id: _this._recordNodeId[v],
        label: v
      }));
    }
    back(nodes, edges, startNode);
  }

  _mappingNode(names, nodes, edges) {
    let n = "";
    let intoKeys = Object.keys(names);
    for (let i = 0; i < intoKeys.length; i++) {
      n = intoKeys[i];
      let from = this._recordNodeId[n];
      nodes.push({ id: from, label: n });
      this._mappingEdge(from, names[n], nodes, edges);
    }
  }

  _mappingEdge(from, labels, nodes, edges) {
    let intoKeys = Object.keys(labels);
    for (let i = 0; i < intoKeys.length; i++) {
      let n = intoKeys[i];
      nodes.push({ id: this._recordNodeId[n], label: n });
      edges.push({ from: from, label: labels[n], to: this._recordNodeId[n] });
    }
  }
}


function createTree(root) {
  let myTree = { exist: -1, tree: new Tree(root) };
  get(Url.getGraphTreeExist(), { "word": root }, function (d) {
    myTree.exist = d.exist;
    if (myTree.exist === 1) {
      let parentName = myTree.tree.parent.name;
      get(Url.getClassUrl(), { "parent": parentName }, function (data) {
        let keys = data["class"];
        let end = keys[keys.length - 1];
        keys.map(function (key) {
          myTree.tree.addNode({ top: parentName, name: key, label: "类别" });
          _createTreeNode(parentName, key, end, myTree);
        });
      });
    }
  });
  return myTree;
}

function _createTreeNode(parent, class_, end, myTree) {
  get(Url.getNodeUrl(), { "parent": parent, "class": class_ }, function (data) {
    let nodes = data["nodes"];
    let keys = Object.keys(nodes);
    keys.map(function (key) {
      nodes[key].map(k => myTree.tree.addNode({ "top": class_, "name": k, "label": key }));
    });
    if (end === class_) myTree.tree.finished = true;
  });
}


let app = new Vue({
  el: "#app",
  data: {
    tree: null,
    parents: [],
    nodeClass: [],
    nodeClassLabel: [],
    csvLock: false, // 在进行其他操作时, 不触发csv文件下载
    localParent: "",
    localClass: "all",
    localNodeMethod: "",
    localLabelNode: null,
    tempSaveNode: [], // 辅助检查异步请求是否完成
    clickNode: "",
    showDialog: false,
    createParent: "",
    isCreating: false,
    creatingWord: "",
    dotLength: 0,
    showKeywordsDialog:false,
    // 权限相关
    menuCode: "",
    authorType: "",
    roleAuth: "",
  },
  created() {
    if (window.localStorage.getItem("roleAuth") == "其他") {
      this.menuCode = window.localStorage.getItem("techPointCalculateMenuCode");
      this.authorType = window.localStorage.getItem("techPointCalculateAuthorType");
      this.roleAuth = window.localStorage.getItem("roleAuth");
    } else if (window.localStorage.getItem("roleAuth") == "管理员") {
      this.roleAuth = window.localStorage.getItem("roleAuth");
    }
  },
  methods: {
    createTree: function (name) {
      let _this = this;
      this.tree.setName(name);
      this.localParent = name;
      get(Url.getClassUrl(), { "parent": name }, function (data) {
        data["class"].map(value => _this.tree.addNode(
          { top: name, name: value, label: "类别" }
        ));
        _this._requestTreeNode();
      });
    },
    createButtonClick: function () {
      let _this = this;
      if (this.createParent !== "") {
        get(Url.getPageNext(), { parent: _this.createParent }, function () {
          window.open(Url.getSourcePage(BELONG));
        });
      }
    },
    _requestTreeNode: function () {
      let children = this.tree.getChildren();
      this.nodeClass = ["all"].concat(children); // 第二个下拉框创建
      let _this = this;
      for (let i = 0; i < children.length; i++) {
        get(Url.getNodeUrl(), { "parent": this.localParent, "class": children[i] }, function (data) {
          let _class = children[i];
          let nodes = data["nodes"];
          let keys = Object.keys(nodes);
          let key = "";
          for (let i = 0; i < keys.length; i++) {
            key = keys[i];
            nodes[key].map(value => _this.tree.addNode({
              top: _class,
              name: value,
              label: key
            }));
          }
          _this.tempSaveNode.push(_class);
        });
      }
      this._createTreeNode();
    },
    _createTreeNode: function () {
      if (this.tempSaveNode.length === (this.nodeClass.length - 1)) {
        this.tree.getNodesAndEdges(function (nodes, edges) {
          netWork.setNodes(nodes);
          netWork.setEdges(edges);
        });
        this.tempSaveNode = [];
      } else {
        setTimeout(this._createTreeNode, 100);
      }
    },
    changeParent: function (value) {
      if (this.isCreating) {
        this.$message({
          message: "正在创建节点中, 请不要切换节点. \n如需查看其他节点请重新打开一个网页页面",
          type: "warning"
        });
        return;
      }
      this._reset();
      this.createTree(value);
    },
    _reset: function () {
      this.localClass = "all";
      this.localLabelNode = null;
      this.nodeClassLabel = [];
    },
    changeClass: function (value) {
      if (value === "all") {
        this.nodeClassLabel = [];
        this.tree.getNodesAndEdges(function (nodes, edges) {
          netWork.setNodes(nodes);
          netWork.setEdges(edges);
        });
      } else {
        let specialClass = ["子类", "父类"];
        this.localLabelNode = this.tree.getChildLabels(value); // 第三个下拉框
        if (specialClass.includes(value)) {
          let temp = [...new Array(2).keys()];
          this.nodeClassLabel = temp.map(value => value + "层");
          this.localNodeMethod = this.nodeClassLabel[0];
        } else {
          let labels = Object.keys(this.localLabelNode);
          this.nodeClassLabel = labels.length > 1 ? ["all"].concat(labels) : labels;
        }
        netWork.setObject(value, this.localLabelNode);
      }
    },
    createLayer: function (number) {
      if (number > 0) {
        let classObject = this.tree.getChildLabels(this.localClass);
        let nextTrees = classObject[this.localClass].map(value => createTree(value));
        this.autoCreateTree(nextTrees);
      }
    },
    autoCreateTree: function (trees) {
      let length = trees.length;
      if (length > 0) {
        let localTree = trees[length - 1];
        if (localTree.exist !== -1) {
          if (localTree.exist === 0) {
            trees.pop();
          } else {
            if (localTree.tree.finished) {
              this.tree.addTree(localTree.tree);
              trees.pop();
            }
          }
        }
        setTimeout(this.autoCreateTree, 500, trees);
      }
    },
    changeLabel: function (value) {
      if (/\d+层/.test(value)) {
        this.createLayer(parseInt(value[0]));
      } else {
        if (value === "all") {
          netWork.setObject(this.localClass, this.localLabelNode);
        } else {
          let obj = {};
          obj[value] = this.localLabelNode[value];
          netWork.setObject(value, obj);
        }
      }
    },
    creatingWordHandle: function () {
      if (this.isCreating) {
        let dot = ".";
        dot = dot.repeat(this.dotLength);
        this.creatingWord = "正在创建中" + dot;
        this.dotLength = (this.dotLength % 5) + 1;
        setTimeout(this.creatingWordHandle, 300);
      }
    },
    creatingTree: function (parent) {
      let tree = new Tree(parent);
      let _this = this;
      this.localParent = parent;
      netWork.addNode(parent);
      get(Url.getGraphCreate(), { word: parent, belong: BELONG }, function (data) {
        if (data["status"] === 0) {
          _this.$message({
            message: data["message"] + "---请手动添加相关数据",
            type: "warning"
          });
          _this.tree = tree;
        } else if (data["status"] === -9999) {
          _this.$message({
            message: data["message"],
            type: "warning"
          });
          netWork.nodes.clear();
        } else if (data["status"] === 1) {
          _this.creatingPipeMonitor(tree);
          _this.isCreating = true;
          _this.creatingWordHandle();
        }
      });
    },
    creatingPipeMonitor: function (tree) {
      let _this = this;
      get(Url.getGraphCreatingState(), function (data) {
        if (data["type"] === "complete") {
          _this.$message({
            message: "已创建完成",
            type: "success"
          });
          _this.tree = tree;
          _this.nodeClass = Object.keys(tree.parent.recordChild);
          _this.isCreating = false;
        } else if (data["type"] === "pipe") {
          let nodeData = data["data"];
          if (!(nodeData.top in netWork.recordName)) {
            tree.addNode({ top: tree.parent.name, name: nodeData.top, label: "类别" });
            netWork.addNode(nodeData.top, "gray");
            netWork.addEdges(tree.parent.name, nodeData.top, "类别");
          }
          nodeData.name = nodeData.node;
          tree.addNode(nodeData);
          netWork.addNode(nodeData.node);
          netWork.addEdges(nodeData.top, nodeData.node, nodeData.label);
          setTimeout(_this.creatingPipeMonitor, 500, tree);
        } else {
          setTimeout(_this.creatingPipeMonitor, 500, tree);
        }
      });
    },
    importSuccess(response) {
      this.$message({
        message: "已成功导入" + response["length"] + "条数据",
        type: "success"
      });
      reload();
    }
  },
  mounted: function () {
    createNetwork();
    judgeBelong();
    this.tree = new Tree();
    let _this = this;
    get(Url.getParentsUrl(), { belong: BELONG }, function (data) {
      _this.parents = data["parents"];
     
      //2026.6.1 不默认选择第一个父节点数据，不加载知识图谱， 只有主动选择才开始请勿
      // document.title = _this.parents[0];
      // if (data["type"] !== undefined && data["type"] === "not") {
      //   _this.creatingTree(_this.parents[0]);
      // } else {
      //   _this.createTree(_this.parents[0]);
      // }
    });
  },
  computed: {
    dialogClass: function () {
      let save = [];
      let throwNode = { "all": null, "子类": null, "父类": null };
      this.nodeClass.map(function (value) {
        if (!(value in throwNode)) save.push(value);
      });
      return save;
    },
    // 判断当前用户是否为管理员
    isShow() {
      return (this.roleAuth == "管理员" && this.menuCode == "") || (this.menuCode == "techPointCalculate" && this.authorType == "2")
    }
  },
  watch: {
    nodeClassLabel(new_, old) {
      this.localNodeMethod = new_[0] || '';
    }
  }
})

