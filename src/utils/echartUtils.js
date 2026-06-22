// 初始化echarts
export function echartInit(domId, themeId) {
  var echarts = require('echarts')
  if (themeId && themeId != '') {
    return echarts.init(document.getElementById(domId), themeId)
  } else {
    return echarts.init(document.getElementById(domId), 'macarons')
  }
  return echarts
}
