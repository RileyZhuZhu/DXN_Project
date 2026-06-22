import request from "@/utils/request";

/**
 * 统计所有技术点(Top5-柱形图)
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function selectTopFive(data) {
  return request({
    url: "/wqzf/technological/selectTopFive",
    method: "post",
    data
  });
}

/**
 * 统计所有技术点(占比-饼图)
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/12/29 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function proportion(data) {
  return request({
    url: "/wqzf/technological/proportion",
    method: "post",
    data
  });
}

/**
 * 获取应用场景中技术点
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/16 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getTechPointOptions(data) {
  return request({
    url: "/wqzf/technological/getScenarioTechnological",
    method: "post",
    data
  });
}

/**
 * 多技术点对比-查询评估指标
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/16 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getAnalysisTarget(data) {
  return request({
    url: "/wqzf/technological/getAnalysisTarget",
    method: "post",
    data,
    showLoading: true
  });
}

/**
 * 执行对比评估
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/16 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getAnalysisList(data) {
  return request({
    url: "/wqzf/technological/getAnalysisList",
    method: "post",
    data,
    showLoading: true
  });
}

/**
 * 执行对比评估
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/16 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getTechPointList(params) {
  return request({
    url: "/wqzf/technological/getList",
    method: "get",
    params
  });
}

/**
 * 单技术点对比分析
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/16 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function singleAnalysis(data) {
  return request({
    url: "/wqzf/technological/singleAnalysis",
    method: "post",
    data,
    showLoading: true
  });
}




