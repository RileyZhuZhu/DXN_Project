import request from "@/utils/request";

/**
 * 获取场景列表
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/12 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function queryScenarioAll(data) {
  return request({
    url: "/wqzf/directedScenario/queryScenarioAll",
    method: "post",
    data
  });
}

/**
 * 获取选择的定向能武器和相关技术点
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/12 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getWeaponAndTechnological(data) {
  return request({
    url: "/wqzf/directedScenario/getWeaponAndTechnological",
    method: "post",
    data
  });
}

/**
 * 添加场景
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/12 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function addScenario(data) {
  return request({
    url: "/wqzf/directedScenario/addScenarioDetail",
    method: "post",
    data
  });
}

/**
 * 更新场景
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/12 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function updateScenario(data) {
  return request({
    url: "/wqzf/directedScenario/updateScenario",
    method: "post",
    data,
    showLoading: true
  });
}

/**
 * 查看场景
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/12 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function getScenarioDetail(data) {
  return request({
    url: "/wqzf/directedScenario/queryScenarioDetail",
    method: "post",
    data,
    showLoading: true
  });
}

/**
 * 计算适配度
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/14 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function calculateAdaptation(data) {
  return request({
    url: "/wqzf/directedScenario/calculateAdaptation",
    method: "post",
    data
  });
}

/**
 * 批量删除定向能场景
 * @author: { ʟɪ ᴢʜɪ ᴛᴏɴɢ }
 * @date: { 2025/1/14 }
 * @param {Object} data - 请求数据对象
 * @returns {Promise} 返回一个Promise对象，包含请求结果
 */
export function deleteScenario(data) {
  return request({
    url: "/wqzf/directedScenario/deleteScenario",
    method: "post",
    data
  });
}




