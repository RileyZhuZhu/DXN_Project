import request from "@/utils/request";

/**
 * 情报专题库数据统计
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function intelligenceDataCount(params) {
  return request({
    url: "/wqzf/specialTopicIndex/intelligenceDataCount",
    method: "get",
    params
  });
}

/**
 * 获取出处列表
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/22 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getPublishers(params) {
  return request({
    url: "/wqzf/specialTopicIndex/getPublishers",
    method: "get",
    params
  });
}

/**
 * 获取文献数据
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/21 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getLiteratureData(data) {
  return request({
    url: "/wqzf/literature/advancedRetrieveLiteratureData",
    method: "post",
    data
  });
}

/**
 * 批量删除文献数据
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/21 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function batchDeleteLiterature(data) {
  return request({
    url: "/wqzf/literature/delRetrieveLiterature",
    method: "post",
    data
  });
}


/**
 * 导出文献数据为Word文档
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function exportToWord(data) {
  return request({
    url: "/wqzf/specialTopicIndex/exportToWord",
    method: "post",
    responseType: "blob",
    data,
    showLoading: true
  });
}

/**
 * 导出MongoDB备份格式
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function exportDBBackup(data) {
  return request({
    url: "/wqzf/specialTopicIndex/exportDBBackup",
    method: "post",
    responseType: "blob",
    data,
    showLoading: true
  });
}

/**
 * 导出MongoDB备份格式
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getPatentData(data) {
  return request({
    url: "/wqzf/patents/advancedRetrievePatentData",
    method: "post",
    data
  });
}

/**
 * 导出MongoDB备份格式
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function batchDeletePatent(data) {
  return request({
    url: "/wqzf/patents/delRetrievePatent",
    method: "post",
    data
  });
}

/**
 * 获取数据库管理数据
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/23 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getDbData(data) {
  return request({
    url: "/wqzf/db/db",
    method: "post",
    data
  });
}

/**
 * 导出为数据库
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/23 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function exportToDb(data) {
  return request({
    url: "/wqzf/db/exportToDb",
    method: "post",
    responseType: "blob",
    data
  });
}

/**
 * 导出为Word文档
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/23 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function exportDbToWord(data) {
  return request({
    url: "/wqzf/db/exportToWord",
    method: "post",
    responseType: "blob",
    data
  });
}

/**
 * 导出为Word文档
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/23 }
 * @param {Object} params - 项目数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function batchDeleteDb(data) {
  return request({
    url: "/wqzf/db/del",
    method: "post",
    data
  });
}


