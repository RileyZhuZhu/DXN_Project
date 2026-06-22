import request from '@/utils/request'

export function login(data) {
  return request({
    url: '/auth/login',
    method: 'post',
    data
  })
}

export function getInfo(token) {
  return request({
    url: '/vue-element-admin/user/info',
    method: 'get',
    params: { token }
  })
}

export function logout(data) {
  return request({
    url: '/auth/logout',
    method: 'post',
    data
  })

}

//获取系统管理用户账号

export function getAccount(data) {
  return request({
    url: '/menuRole/account-data',
    method: 'post',
    data

  })
}

//获取系统管理权限账号
export function getRole(data) {
  return request({
    url: '/home/role/getRoleList',
    method: 'post',
    data
  })
}

//获取用户权限
export function getpermissions(data) {
  return request({
    url: '/home/role/selectRoleByUser',
    method: 'post',
    data
  })
}

//查询系统日志
export function logList(data) {
  return request({
    url: '/systemManagement/systemLog-data',
    method: 'post',
    data
  })
}

//添加账号
export function countAdd(data) {
  return request({
    url: '/menuRole/default-info',
    method: 'post',
    data
  })
}

//编辑账号
export function countUpdate(data) {
  return request({
    url: '/menuRole/update-info',
    method: 'put',
    data
  })
}

//删除账号
export function countDelete(data) {
  return request({
    url: '/menuRole/account-info',
    method: 'delete',
    data
  })
}

//重置密码

export function restPassword(data) {
  return request({
    url: '/menuRole/updatepwd',
    method: 'post',
    data
  })
}

//添加角色
export function roleAdd(data) {
  return request({
    url: '/home/role/insertRole',
    method: 'post',
    data
  })
}

//编辑角色
export function roleUpdate(data) {
  return request({
    url: '/home/role/updateRole',
    method: 'post',
    data
  })
}

//删除角色
export function roleDelete(data) {
  return request({
    url: '/home/role/deleteRole',
    method: 'post',
    data
  })
}

//home页面接口

export function getEntityCount(query) {
  return request({
    url: '/home/basic-data/getEntityCount',
    method: 'get',
    params: query
  })
}

//查询申请公有列表
export function getApplyDataInfo(data) {
  return request({
    url: '/home/basic-data/getApplyDataInfo',
    method: 'post',
    data
  })
}

//同意
export function acceptApply(data) {
  return request({
    url: '/home/basic-data/acceptApply',
    method: 'post',
    data
  })
}

//拒绝

export function refuseApply(data) {
  return request({
    url: '/home/basic-data/refuseApply',
    method: 'post',
    data
  })
}

// 数据管理模块
//查询
export function getDbVersion(query) {
  return request({
    url: '/home/dataManagement/getDbVersion',
    method: 'get',
    params: query
  })
}

export function getDataConnectionInfo(query) {
  return request({
    url: '/home/dataManagement/getDataConnectionInfo',
    method: 'get',
    params: query
  })
}

//恢复
export function getDbRestore(query) {
  return request({
    url: '/home/dataManagement/getDbRestore',
    method: 'get',
    params: query
  })
}

//备份
export function getDbBack(query) {
  return request({
    url: '/home/dataManagement/getDbBack',
    method: 'get',
    params: query
  })
}

// 数据配置===传感器2023-1-17

// 查询传感器类型数据
export function getSensorTypeInfoList(data) {
  return request({
    url: '/home/dataRelation/getSensorTypeInfoList',
    method: 'post',
    data
  })
}

// 查询传感器种类
export function getSensorRoleInfoList(data) {
  return request({
    url: '/home/basic-data/getSensorRoleInfoList',
    method: 'post',
    data
  })
}

// 添加传感器种类
export function addSensorTypeAndRoleInfo(data) {
  return request({
    url: '/home/basic-data/addSensorTypeAndRoleInfo',
    method: 'post',
    data
  })
}






















