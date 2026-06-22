import request from '@/utils/request'

export function treeMenu(query) {
  return request({
    url: '/home/basic-data/tree-menu',
    method: 'get',
    params: query
  })
}

export function tableInfo(data) {
  return request({
    url: '/home/basic-data/table-info',
    method: 'post',
    data
  })
}

//初始化国家下来
export function countryInfo(query) {
  return request({
    url: '/home/basic-data/country-info',
    method: 'get',
    params: query
  })
}

//装备数据对比

export function equipData(data) {
  return request({
    url: '/home/basic-data/equip-data',
    method: 'post',
    data
  })
}

// 导出装备数据word文档

export function equipDoc(data) {
  return request({
    url: '/home/basic-data/equip-doc',
    method: 'post',
    responseType: 'blob',
    data
  })
}

// 导入想定xml文件

export function equipXml(data) {
  return request({
    url: '/home/basic-data/equip-xml',
    method: 'post',
    responseType: 'blob',
    data
  })
}

// 基础数据导出
export function equipXmlFile(data) {
  return request({
    url: '/home/basic-data/equipXmlFile',
    method: 'post',
    responseType: 'blob',
    data
  })
}

//组件对比
export function contrastCompent(data) {
  return request({
    url: '/home/basic-data/contrastCompent',
    method: 'post',
    data
  })
}

//详情
export function entityInfo(query) {
  return request({
    url: '/home/basic-data/entity-info',
    method: 'get',
    params: query
  })
}
