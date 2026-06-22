import request from '@/utils/request'

/**
 * 查询部队编制信息
 * @param data
 */
export function getArmyData(data) {
  return request({
    url: '/home/armyUnits/getArmyData',
    method: 'post',
    data
  })
}

/**
 * 删除部队编制信息
 * @param data
 */
export function deleteArmyData(data) {
  return request({
    url: '/home/armyUnits/deleteArmyData',
    method: 'post',
    data
  })
}

/**
 * 查看详情信息
 * @param data
 */
export function getEntityDetailInfo(query) {
  return request({
    url: '/home/basic-data/entity-info',
    method: 'get',
    params: query
  })
}

/**
 * 查询部队实体信息
 * @param data
 */
export function getEntityData(data) {
  return request({
    url: '/home/armyUnits/getEntityData',
    method: 'post',
    data
  })
}

/**
 * 查询部队实体信息
 * @param data
 */
export function getCountryInfo() {
  return request({
    url: '/home/basic-data/country-info',
    method: 'get'
  })
}

/**
 * 查询实体数据
 * @param data
 */
export function getTableInfo(data) {
  return request({
    url: '/home/basic-data/table-info',
    method: 'post',
    data
  })
}

/**
 * 查询实体数据
 * @param data
 */
export function addArmyData(data) {
  return request({
    url: '/home/armyUnits/insertArmyData',
    method: 'post',
    data
  })
}

/**
 * 部队树
 * @param data
 */
export function getArmyTreeMenu(data) {
  return request({
    url: '/home/armyUnits/getArmyTreeMenu',
    method: 'post',
    data
  })
}

/**
 * 添加左侧树
 * @param data
 */
export function addArmyTreeNode(data) {
  return request({
    url: '/home/armyUnits/insertArmyTreeNode',
    method: 'post',
    data
  })
}

/**
 * 查询左侧树详情
 * @param data
 */
export function getArmyTreeNodeData(data) {
  return request({
    url: '/home/armyUnits/getArmyDetailData',
    method: 'post',
    data
  })
}

/**
 * 修改左侧树
 * @param data
 */
export function updateArmyTreeNode(data) {
  return request({
    url: '/home/armyUnits/updateArmyTreeNode',
    method: 'post',
    data
  })
}

/**
 * 删除左侧树
 * @param data
 */
export function deleteArmyTreeNode(data) {
  return request({
    url: '/home/armyUnits/deleteArmyTreeNode',
    method: 'post',
    data
  })
}

/**
 * 上移左侧树
 * @param data
 */
export function upArmyTreeNode(data) {
  return request({
    url: '/home/armyUnits/tree-node-order',
    method: 'put',
    data
  })
}

/**
 * 上移左侧树
 * @param data
 */
export function downArmyTreeNode(data) {
  return request({
    url: '/home/armyUnits/tree-node-order',
    method: 'put',
    data
  })
}








