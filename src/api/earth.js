import request from '@/utils/request'

//添加分类
export function addDir(data) {
  return request({
    url: '/home/deployfileController/addDir',
    method: 'post',
    data
  })
}

//编辑回显数据
export function getDirEditInfoById(data) {
  return request({
    url: '/home/deployfileController/getDirEditInfoById',
    method: 'post',
    data
  })
}

//编辑目录分类
export function editDir(data) {
  return request({
    url: '/home/deployfileController/editDir',
    method: 'post',
    data
  })
}

//编辑文件
export function editFile(data) {
  return request({
    url: '/home/deployfileController/edit',
    method: 'post',
    data
  })
}

//删除目录

export function deleteDir(data) {
  return request({
    url: '/home/deployfileController/deleteDir',
    method: 'post',
    data
  })
}

//是否显示
export function setNodeIsshow(data) {
  return request({
    url: '/home/deployfileController/setNodeIsshow',
    method: 'post',
    data
  })
}

//获取详情
export function getUtilInfoByIds(data) {
  return request({
    url: '/home/deployfileController/getUtilInfoById',
    method: 'post',
    data
  })
}

//编辑里面进入详情

export function entityInfo(query) {
  return request({
    url: '/home/basic-data/entity-info',
    method: 'get',
    params: query
  })
}

//获取国家数据

export function getCountryList(data) {
  return request({
    url: '/home/deployfileController/getCountryList',
    method: 'post',
    data
  })
}

//手动获取详情列表
export function getDatagridDataList(data) {
  return request({
    url: '/home/deployfileController/getDatagridDataList',
    method: 'post',
    data
  })
}

//手动添加数据

export function addFacilities(data) {
  return request({
    url: '/home/deployfileController/addFacilities',
    method: 'post',
    data
  })
}

//手动显示图标
export function showIcon(data) {
  return request({
    url: '/home/basic-data/table-info',
    method: 'post',
    data
  })
}





