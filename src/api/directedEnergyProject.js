import request from "@/utils/request";

/**
 * 获取项目列表
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getProject(data) {
  return request({
    url: '/wqzf/energyWeaponProject/queryAll',
    method: 'post',
    data
  })
}

/**
 * 添加定向能武器项目
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} data - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function addProject(data) {
  return request({
    url: '/wqzf/energyWeaponProject/add',
    method: 'post',
    data
  })
}

/**
 * 修改定向能武器项目
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} data - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function updateProject(data) {
  return request({
    url: '/wqzf/energyWeaponProject/update',
    method: 'post',
    data
  })
}

/**
 * 批量删除定向能武器项目
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} data - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function batchDeleteProject(data) {
  return request({
    url: '/wqzf/energyWeaponProject/batchDelete',
    method: 'post',
    data
  })
}

/**
 * 导出定向能武器项目
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function exportProject(data) {
  return request({
    url: '/wqzf/energyWeaponProject/export',
    method: 'post',
    responseType: 'blob',
    data
  })
}

/**
 * 获取枚举下拉列表
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getEnumOptions(params) {
  return request({
    url: '/wqzf/energyWeaponProject/getEnumOptions',
    method: 'get',
    params
  })
}

/**
 * 获取枚举下拉列表
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function downloadFile(params) {
  return request({
    url: '/wqzf/energyWeaponProject/downloadFile',
    method: 'get',
    responseType: 'blob',
    params
  })
}
