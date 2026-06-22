import request from '@/utils/request'

/*实验管理*/
/**
 * 添加实验
 * @param data
 */
export function addExperimentFile(data) {
  return request({
    url: '/analy/experiment/experiment-importtext',
    method: 'post',
    data
  })
}

/**
 * 查询实验列表信息
 * @param query
 */
export function experimentInfo(query) {
  return request({
    url: '/analy/experiment/experimentInfo',
    method: 'get',
    params: query
  })
}

/**
 * 获取机器信息
 * @param data
 */
export function getMachineList(data) {
  return request({
    url: '/analy/experiment/getMachineList',
    method: 'post',
    data
  })
}

/**
 * 获取消息列表
 * @param
 */
export function getMessageList() {
  return request({
    url: '/analy/experiment/experimentLogInfo',
    method: 'get'
  })
}

/**
 * 删除实验
 * @param data
 */
export function deleteExperInfo(data) {
  return request({
    url: '/analy/experiment/deleteExper',
    method: 'post',
    data
  })
}

/**
 * 开始仿真
 * @param data
 */
export function startSimulation(data) {
  return request({
    url: '/analy/experiment/startSimulation',
    method: 'post',
    data
  })
}

/**
 * 取消仿真
 * @param data
 */
export function cancelSimulation(data) {
  return request({
    url: '/analy/experiment/cancelSimulation',
    method: 'post',
    data
  })
}

/**
 * 手动分配
 * @param data
 */
export function manualdistribution(data) {
  return request({
    url: '/analy/experiment/manualdistribution',
    method: 'post',
    data
  })
}

/**
 * 自动分配
 * @param data
 */
export function autodistribution(data) {
  return request({
    url: '/analy/experiment/autodistribution',
    method: 'post',
    data
  })
}

/**
 * 清空消息
 * @param
 */
export function delExperimentLogInfo() {
  return request({
    url: '/analy/experiment/delExperimentLogInfo',
    method: 'delete'
  })
}
/*数据项目*/
/**
 * 查询项目项目列表
 * @param data
 */
export function getExperimentInfo(data) {
  return request({
    url: '/analy/dataProjet/experimentInfo',
    method: 'post',
    data
  })
}

/**
 * 查询水平值
 * @param data
 */
export function getExperParam(data) {
  return request({
    url: '/analy/dataProjet/getExperParam',
    method: 'post',
    data
  })
}

/**
 * 筛选方案
 * @param data
 */
export function selectExperResultByParams(data) {
  return request({
    url: '/analy/dataProjet/selectExperResultByParams',
    method: 'post',
    data
  })
}

/**
 * 修改数据项目列表名称
 * @param data
 */
export function updateExperimentInfo(data) {
  return request({
    url: '/analy/dataProjet/updateExperimentInfo',
    method: 'post',
    data
  })
}

/**
 * 下载实验结果
 * @param data
 */
export function downLoadResult(data) {
  return request({
    url: '/analy/dataProjet/downLoadResult',
    method: 'post',
    responseType:'blob',
    headers:{'Content-Type':'application/json;application/octet-stream'},
    data
  })
}

/**
 * 下载实验文件
 * @param data
 */
export function downLoadExper(data) {
  return request({
    url: '/analy/dataProjet/downLoadExper',
    method: 'post',
    data
  })
}

/**
 * 添加数据项目
 * @param data
 */
export function addExperimentInfo(data) {
  return request({
    url: '/analy/dataProjet/addExperimentInfo',
    method: 'post',
    data
  })
}

/**
 * 删除数据项目
 * @param data
 */
export function deleteExperimentInfo(data) {
  return request({
    url: '/analy/dataProjet/deleteExperimentInfo',
    method: 'post',
    data
  })
}
/*指标模板*/
/**
 * 指标新增
 * @param data
 */
export function addIndicator(data) {
  return request({
    url: '/analy/indicators/insertIndicator',
    method: 'post',
    data
  })
}

/**
 * 指标更新
 * @param data
 */
export function updateIndicator(data) {
  return request({
    url: '/analy/indicators/updateIndicator',
    method: 'post',
    data
  })
}

/**
 * 复制指标
 * @param data
 */
export function copyIndicator(data) {
  return request({
    url: '/analy/indicators/copyIndicator',
    method: 'post',
    data
  })
}

/**
 * 查询指标
 * @param data
 */
export function getDictList(data) {
  return request({
    // url: '/home/dict/getDictList',
    url: '/analy/indicators/getDictList',
    method: 'post',
    data
  })
}

/**
 * 查询指标是否可用
 * @param data
 */
export function queryIndicatorIsUse(data) {
  return request({
    url: '/analy/indicators/queryIndicatorIsUse',
    method: 'post',
    data
  })
}

/**
 * 删除指标
 * @param data
 */
export function deleteIndicatorInfo(data) {
  return request({
    url: '/analy/indicators/deleteIndicator',
    method: 'post',
    data
  })
}

/**
 * 验证指标
 * @param data
 */
export function verifySql(data) {
  return request({
    url: '/analy/indicators/verifySql',
    method: 'post',
    data
  })
}
/*指标体系模板*/
/**
 * 查询指标
 * @param data
 */
export function selectIndicator(data) {
  return request({
    url: '/analy/indicators/selectIndicator',
    method: 'post',
    data
  })
}
/**
 * 获取指标分类数据
 * @param data
 */
export function getIndicatorCategory() {
  return request({
    url: '/analy/systemTemplate/getIndicatorCategory',
    method: 'get'
  })
}

/**
 * 初始化指标模板
 * @param data
 */
export function getTemplateInfo(data) {
  return request({
    url: '/analy/systemTemplate/getTemplateInfo',
    method: 'post',
    data
  })
}

/**
 * 加载右侧树
 * @param data
 */
export function getTemplateIndicator(data) {
  return request({
    url: '/analy/systemTemplate/getTemplateIndicator',
    method: 'post',
    data
  })
}

/**
 * 删除指标
 * @param data
 */
export function deleteTemplateInfo(data) {
  return request({
    url: '/analy/systemTemplate/deleteTemplateInfo',
    method: 'delete',
    data
  })
}

/**
 * 修改指标模板
 * @param data
 */
export function updateTemplateInfo(data) {
  return request({
    url: '/analy/systemTemplate/updateTemplateInfo',
    method: 'post',
    data
  })
}

/**
 * 获取子节点
 * @param data
 */
export function getChildNodeInfo( data) {
  return request({
    url: '/analy/systemTemplate/getChildNodeInfo',
    method: 'get',
    data
  })
}

/**
 * 添加指标模板
 * @param data
 */
export function insertSystemIndicatorTemplate(data) {
  return request({
    url: '/analy/systemTemplate/insertSystemIndicatorTemplate',
    method: 'post',
    data
  })
}

/**
 * 添加指标模板
 * @param data
 */
export function updateSystemIndicatorTemplate(data) {
  return request({
    url: '/analy/systemTemplate/updateSystemIndicatorTemplate',
    method: 'post',
    data
  })
}

/**
 * 复制指标模板
 * @param data
 */
export function copySystemIndicatorTemplate(data) {
  return request({
    url: '/analy/systemTemplate/copySystemIndicatorTemplate',
    method: 'post',
    data
  })
}

/**
 * 删除指标表
 * @param data
 */
export function deleteIndicatorTemplateNode(data) {
  return request({
    url: '/analy/systemTemplate/deleteIndicatorTemplateNode',
    method: 'post',
    data
  })
}

/**
 * 删除指标关系
 * @param data
 */
export function deleteTemplateLineNode(data) {
  return request({
    url: '/analy/systemTemplate/deleteTemplateLineNode',
    method: 'post',
    data
  })
}
/*评估分析*/
/**
 * 修改区间设置
 * @param data
 */
export function updateEstimateSystemSet(data) {
  return request({
    url: '/analy/estimate/updateEstimateSystemSet',
    method: 'post',
    data
  })
}

/**
 * 新增区间设置
 * @param data
 */
export function insertEstimateSystemSet(data) {
  return request({
    url: '/analy/estimate/insertEstimateSystemSet',
    method: 'post',
    data
  })
}

/**
 * 删除区间设置
 * @param data
 */
export function deleteEstimateSystemSet(data) {
  return request({
    url: '/analy/estimate/deleteEstimateSystemSet',
    method: 'post',
    data
  })
}
/**
 * 新增评估体系列表
 * @param data
 */
export function insertEstimateSystem(data) {
  return request({
    url: '/analy/estimate/insertEstimateSystem',
    method: 'post',
    data
  })
}

/**
 * 新增评估体系列表
 * @param data
 */
export function getEstimateSystem() {
  return request({
    url: '/analy/estimate/getEstimateSystem',
    method: 'post'
  })
}
/**
 * 方案总数
 * @param data
 */
export function getPlanCount(data) {
  return request({
    url: '/analy/experiment/getPlanCount',
    method: 'post',
    data
  })
}

/**
 * 获取评估节点信息
 * @param data
 */
export function getSystemIndicatorTemplate(data) {
  return request({
    url: '/analy/systemTemplate/getSystemIndicatorTemplate',
    method: 'post',
    data
  })
}
/**
 * 删除评估体系
 * @param data
 */
export function deleteEstimateSystem(data) {
  return request({
    url: '/analy/estimate/deleteEstimateSystem',
    method: 'post',
    data
  })
}

/**
 * 修改评估体系
 * @param data
 */
export function updateEstimateSystem(data) {
  return request({
    url: '/analy/estimate/updateEstimateSystem',
    method: 'post',
    data
  })
}

/**
 * 实验结果参数
 * @param data
 */
export function getExperResultByParams(data) {
  return request({
    url: '/analy/estimate/getExperResultByParams',
    method: 'post',
    data
  })
}

/**
 * 导出pdf
 * @param data
 */
export function transformPdf(data) {
  return request({
    url: '/analy/wordToPdf/transformPdf',
    method: 'post',
    responseType:'blob',
    headers:{'Content-Type':'application/json;application/octet-stream'},
    data
  })
}

/**
 * 查询样本方案数
 * @param data
 */
export function selectPlanAndRunsNumber(data) {
  return request({
    url: '/analy/dataProjet/selectPlanAndRunsNumber',
    method: 'post',
    data
  })
}

/**
 * 数据项目左侧树拖拽
 * @param data
 */
export function moveExperimentInfo(data) {
  return request({
    url: '/analy/dataProjet/moveExperimentInfo',
    method: 'post',
    data
  })
}

/**
 * 数据项目左侧树目录添加文件夹
 * @param data
 */
export function newAddExperimentInfo(data) {
  return request({
    url: '/analy/dataProjet/newAddExperimentInfo',
    method: 'post',
    data
  })
}

/**
 * 数据项目导入蒙特卡洛数据
 * @param data
 */
export function experimentUpLoadFile(data) {
  return request({
    url: '/analy/estimate/experimentUpLoadFile',
    method: 'post',
    data
  })
}

/**
 * 数据项目导入蒙特卡洛数据===解析文件
 * @param data
 */
export function importCSVManually(data) {
  return request({
    url: '/analy/estimate/importCSVManually',
    method: 'post',
    data
  })
}

/**
 * 查询固定指标
 * @param data
 */
export function selectFixedTemplateList(data) {
  return request({
    url: '/analy/indicators/selectFixedTemplateList',
    method: 'post',
    data
  })
}

/**
 * 查询配置评估对象数据列表
 * @param data
 */
export function queryConfigurationInfo(data) {
  return request({
    url: '/analy/estimate/queryConfigurationInfo',
    method: 'post',
    data
  })
}
/**
 * 查询已配置评估对象列表
 * @param data
 */
export function queryConfigurationListInfo(data) {
  return request({
    url: '/analy/estimate/queryConfigurationListInfo',
    method: 'post',
    data
  })
}

/**
 * 添加配置评估对象
 * @param data
 */
export function addConfigurationListInfo(data) {
  return request({
    url: '/analy/estimate/addConfigurationListInfo',
    method: 'post',
    data
  })
}

/**
 * 删除配置评估对象
 * @param data
 */
export function deleteConfigurationListInfo(data) {
  return request({
    url: '/analy/estimate/deleteConfigurationListInfo',
    method: 'post',
    data
  })
}

/**
 * 计算单个指标
 * @param data
 */
export function saveSingeIndexInfo(data) {
  return request({
    url: '/analy/estimate/saveSingeIndexInfo',
    method: 'post',
    data
  })
}

/**
 * 查询单个指标计算列表
 * @param data
 */
export function querySingleIndexListInfo(data) {
  return request({
    url: '/analy/estimate/querySingleIndexListInfo',
    method: 'post',
    data
  })
}

/**
 * 查询单指标计算均值
 * @param data
 */
export function querySingeIndexResult(data) {
  return request({
    url: '/analy/estimate/querySingeIndexResult',
    method: 'post',
    data
  })
}

/**
 * 计算评估体系
 * @param data
 */
export function calculateEstimateSystem(data) {
  return request({
    url: '/analy/estimate/calculateEstimateSystem',
    method: 'post',
    data
  })
}

/**
 * 指标关联分析--大样本分析
 * @param data
 */
export function addBayesInfo(data) {
  return request({
    url: '/analy/estimate/addBayesInfo',
    method: 'post',
    data
  })
}
/**
 * 查询大样本分析数据
 * @param data
 */
export function queryBayesInfo(data) {
  return request({
    url: '/analy/estimate/queryBayesInfo',
    method: 'post',
    data
  })
}

/**
 * 计算结果分析
 * @param data
 */
export function calculateBayes(data) {
  return request({
    url: '/analy/estimate/calculateBayes',
    method: 'post',
    data
  })
}
/**
 * 查询计算结果分析
 * @param data
 */
export function queryBayesResult(data) {
  return request({
    url: '/analy/estimate/queryBayesResult',
    method: 'post',
    data
  })
}
/**
 * 可信度分析 --选择关注的指标查询已运行的次数
 * @param data
 */
export function querySystemExperimentRuns(data) {
  return request({
    url: '/analy/experiment/querySystemExperimentRuns',
    method: 'post',
    data
  })
}
/**
 * 计算可信度分析
 * @param data
 */
export function queryReliabilityAnalysis(data) {
  return request({
    url: '/analy/estimate/queryReliabilityAnalysis',
    method: 'post',
    data
  })
}

/**
 * 查询可信度分析列表
 * @param data
 */
export function queryReliabilityAnalysisInfo(data) {
  return request({
    url: '/analy/estimate/queryReliabilityAnalysisInfo',
    method: 'post',
    data
  })
}

/**
 * 指标关联分析==仿真结果计算
 * @param data
 */
export function queryExperResultByParams(data) {
  return request({
    url: '/analy/estimate/queryExperResultByParams',
    method: 'post',
    data
  })
}

/**
 * 指标关联分析==因素分析计算
 * @param data
 */
export function calculateAnalysisOfFactor(data) {
  return request({
    url: '/analy/estimate/calculateAnalysisOfFactor',
    method: 'post',
    data
  })
}
/**
 * 指标关联分析==查询直观分析表
 * @param data
 */
export function queryAnalysisOfFactor(data) {
  return request({
    url: '/analy/estimate/queryAnalysisOfFactor',
    method: 'post',
    data
  })
}

/**
 * 指标关联分析==查询直观分析表
 * @param data
 */
export function queryFactorList(data) {
  return request({
    url: '/analy/estimate/queryFactorList',
    method: 'post',
    data
  })
}
/**
 * 指标关联分析==交互计算分析
 * @param data
 */
export function calculateInteractive(data) {
  return request({
    url: '/analy/estimate/calculateInteractive',
    method: 'post',
    data
  })
}
/**
 * 指标关联分析==查询交互结果
 * @param data
 */
export function queryInteractiveInfo(data) {
  return request({
    url: '/analy/estimate/queryInteractiveInfo',
    method: 'post',
    data
  })
}
/**
 * 指标关联分析==查询效用曲线
 * @param data
 */
export function queryUtilityCurveInfo(data) {
  return request({
    url: '/analy/estimate/queryUtilityCurveInfo',
    method: 'post',
    data
  })
}

/**
 * 删除客户机列表
 * @param data
 */
export function deleteMachine(data) {
  return request({
    url: '/analy/experiment/deleteMachine',
    method: 'post',
    data
  })
}
/**
 * 指标树分析筛选接口查询
 * @param data
 */
export function queryPlanList(query) {
  return request({
    url: '/analy/estimate/queryPlanList',
    method: 'get',
    params: query
  })
}

/**
 * 自定义指标添加目录
 * @param data
 */
export function addDictInfo(data) {
  return request({
    url: '/analy/indicators/addDictInfo',
    method: 'post',
    data
  })
}
/**
 * 自定义指标编辑目录
 * @param data
 */
export function updateDictInfo(data) {
  return request({
    url: '/analy/indicators/updateDictInfo',
    method: 'post',
    data
  })
}
/**
 * 自定义指标删除目录
 * @param data
 */
export function deleteDictInfo(data) {
  return request({
    url: '/analy/indicators/deleteDictInfo',
    method: 'post',
    data
  })
}








