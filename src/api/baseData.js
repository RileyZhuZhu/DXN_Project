import request from "@/utils/request";

//实体模型树形结构数据
export function modelTree(query) {
  return request({
    url: "/home/basic-data/tree-menu",
    method: "get",
    params: query
  });
}

//右侧table数据

export function getTableInfos(query) {
  return request({
    url: "/home/basic-data/table-info",
    method: "post",
    params: query
  });
}

//添加数据
export function defaultInfo(query) {
  return request({
    url: "/home/basic-data/default-info",
    method: "get",
    params: query
  });
}

//保存添加数据
export function AddInfo(data) {
  return request({
    url: "/home/basic-data/default-info",
    method: "post",
    data
  });
}

//保存复制数据
export function copyInfo(data) {
  return request({
    url: "/home/basic-data/copy-data",
    method: "post",
    data
  });
}

//保存编辑数据
export function EditInfo(data) {
  return request({
    url: "/home/basic-data/edit-data",
    method: "post",
    data
  });
}

//获取详细信息

export function editData(query) {
  return request({
    url: "/home/basic-data/edit-data",
    method: "get",
    params: query
  });
}

//添加页面---添加属性
export function componentData(query) {
  return request({
    url: "/home/basic-data/component-data",
    method: "get",
    params: query
  });
}

export function entityInfo(query) {
  return request({
    url: "/home/basic-data/entity-info",
    method: "get",
    params: query
  });
}

export function entityInfoDel(data) {
  return request({
    url: "/home/basic-data/entity-info",
    method: "delete",
    data
  });
}

//获取军标类型
export function getIcon(query) {
  return request({
    url: "/home/basic-data/icon-tree-data",
    method: "get",
    params: query
  });
}

//获取军标信息列表
export function getIconData(query) {
  return request({
    url: "/home/basic-data/icon-data",
    method: "get",
    params: query
  });
}

//添加军标
export function saveIconAdd(data) {
  return request({
    url: "/home/basic-data/new-icon-data",
    method: "post",
    data
  });
}

//编辑军标
export function saveIconEdit(data) {
  return request({
    url: "/home/basic-data/icon-data",
    method: "post",
    data
  });
}

//删除军标

export function IconDelete(data) {
  return request({
    url: "/home/basic-data/icon-data",
    method: "delete",
    data
  });
}

//添加页面接口

export function getBaseEntityList(data) {
  return request({
    url: "/home/basic-data/getBaseEntityList",
    method: "post",
    data
  });
}

//传感器类型
export function sensorData(query) {
  return request({
    url: "/home/basic-data/sensor-data",
    method: "get",
    params: query
  });
}

// 获取典型数据
export function typicalData(query) {
  return request({
    url: "/home/basic-data/typical-data",
    method: "get",
    params: query
  });
}

//新增典型数据

export function AddtypicalData(data) {
  return request({
    url: "/home/basic-data/typical-data",
    method: "post",
    data
  });
}

//编辑典型数据

export function EdittypicalData(data) {
  return request({
    url: "/home/basic-data/typical-data",
    method: "put",
    data
  });
}

export function typicalDelete(data) {
  return request({
    url: "/home/basic-data/typical-data",
    method: "delete",
    data
  });
}

export function tacviewData(query) {
  return request({
    url: "/home/basic-data/tacview-data",
    method: "get",
    params: query
  });
}

//推进系统的性能组件

export function deletPropulsion(data) {
  return request({
    url: "/home/basic-data/deletPropulsion",
    method: "post",
    data
  });
}

//导入文件

export function importFile(data) {
  return request({
    url: "/home/basic-data/importFile",
    method: "post",
    data
  });
}

/**
 * 添加左侧树
 * @param data
 */
export function addTreeNode(data) {
  return request({
    url: "/home/basic-data/tree-node",
    method: "post",
    data
  });
}

/**
 * 初始化加载节点
 * @param data
 */
export function getEntityCategoryType(data) {
  return request({
    url: "/home/basic-data/getEntityCategoryType",
    method: "post",
    data
  });
}

/**
 * 修改左侧树
 * @param data
 */
export function updateTreeNode(data) {
  return request({
    url: "/home/basic-data/tree-node",
    method: "put",
    data
  });
}

/**
 * 删除左侧树
 * @param data
 */
export function deleteTreeNode(data) {
  return request({
    url: "/home/basic-data/tree-node",
    method: "delete",
    data
  });
}

/**
 * 查询左侧树详情
 * @param query
 */
export function getNodeDetailInfo(query) {
  return request({
    url: "/home/basic-data/node-detail-info",
    method: "get",
    params: query
  });
}

/**
 * 左侧树上移
 * @param data
 */
export function upTreeNodeOrder(data) {
  return request({
    url: "/home/basic-data/tree-node-order",
    method: "put",
    data
  });
}

/**
 * 左侧树下移
 * @param data
 */
export function downTreeNodeOrder(data) {
  return request({
    url: "/home/basic-data/tree-node-order",
    method: "put",
    data
  });
}

//申请成公有数据

export function saveApply(data) {
  return request({
    url: "/home/basic-data/saveApply",
    method: "post",
    data
  });
}

//撤销申请成公有
export function cancelApply(data) {
  return request({
    url: "/home/basic-data/cancelApply",
    method: "post",
    data
  });
}

//更新
export function updateApply(data) {
  return request({
    url: "/home/basic-data/updateApply",
    method: "post",
    data
  });
}

//查询武器剖面
export function weaponProfilesList(data) {
  return request({
    url: "/home/basic-data/weaponProfilesList",
    method: "post",
    data
  });
}

//添加武器剖面--复制
export function addWeaponProfiles(data) {
  return request({
    url: "/home/basic-data/addWeaponProfiles",
    method: "post",
    data
  });
}

//编辑武器剖面
export function editWeaponProfiles(data) {
  return request({
    url: "/home/basic-data/editWeaponProfiles",
    method: "post",
    data
  });
}

//删除武器剖面
export function deleteWeaponProfiles(data) {
  return request({
    url: "/home/basic-data/deleteWeaponProfiles",
    method: "post",
    data
  });
}

//编辑导引头
export function editSeekerInfo(data) {
  return request({
    url: "/home/basic-data/editSeekerInfo",
    method: "post",
    data
  });
}

//航天五院批量删除及数据导入

// 卫星组合导入接口

export function importSatelliteFile(data) {
  return request({
    url: "/home/basic-data/importSatelliteFile",
    method: "post",
    data
  });
}

//卫星轨道单节点导入
export function importSatelliteFileSingle(data) {
  return request({
    url: "/home/basic-data/importSatelliteFileSingle",
    method: "post",
    data
  });
}

//传感器筛选
export function getSensorRoleList(data) {
  return request({
    url: "/home/basic-data/getSensorRoleList",
    method: "post",
    data
  });
}

/**
 * @description { 总览- 获取装备树形数据 }
 * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date { 2026/1/29 }
 * @param { Null }
 * @return { Null }
 */
export function basicMenu(params) {
  return request({
    url: "/wqzf/specialTopicIndex/basicMenu",
    method: "get",
    params
  });
}

/**
 * @description { 装备总览 }
 * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date { 2026/1/29 }
 * @param { Null }
 * @return { Null }
 */
export function basicCount(data) {
  return request({
    url: "/wqzf/specialTopicIndex/basicCount",
    method: "post",
    data,
    showLoading: true,
  });
}

/**
 * @description { 装备总览 }
 * @author { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date { 2026/1/29 }
 * @param { Null }
 * @return { Null }
 */
/*export function defaultInfo(params) {
  return request({
    url: '/dashboard/basic-data/default-info',
    method: 'get',
    params
  })
}*/






















