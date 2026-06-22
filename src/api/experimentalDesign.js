import request from '@/utils/request'

//查询想定列表
export function queryScenarioInfo(data) {
  return request({
    url: '/analy/design/queryScenarioInfo',
    method: 'post',
    data
  })
}

//添加实验设计
export function addexperimentalDesign(data) {
  return request({
    url: '/analy/design/addexperimentalDesign',
    method: 'post',
    data
  })
}

//查询实验设计缓存
export function queryCacheInfo(data) {
  return request({
    url: '/analy/design/queryCacheInfo',
    method: 'post',
    data
  })
}

//添加实验设计缓存
export function addCacheInfo(data) {
  return request({
    url: '/analy/design/addCacheInfo',
    method: 'post',
    data
  })
}

//查询参数和水平值信息
export function queryPramaAndLevel(query) {
  return request({
    url: '/analy/design/queryPramaAndLevel',
    method: 'get',
    params: query
  })
}

//生成方案
export function generateScheme(data) {
  return request({
    url: '/analy/design/generateScheme',
    method: 'post',
    data
  })
}

//查看方案
export function queryPlanInfo(data) {
  return request({
    url: '/analy/design/queryPlanInfo',
    method: 'post',
    data
  })
}

//保存方案
export function savePlanInfo(data) {
  return request({
    url: '/analy/design/savePlanInfo',
    method: 'post',
    data
  })
}

//上传想定
export function uploadScenario(data) {
  return request({
    url: '/analy/design/uploadScenario',
    method: 'post',
    data
  })
}

//获取兵力设置
export function queryActiveUntis(data) {
  return request({
    url: '/analy/design/queryActiveUntis',
    method: 'post',
    data
  })
}

//获取组件添加数据信息
export function queryComponent(query) {
  return request({
    url: '/analy/design/queryComponent',
    method: 'get',
    params: query
  })
}

//查询作战任务及作战任务id
export function queryCombatMissionInfo(data) {
  return request({
    url: '/analy/design/queryCombatMissionInfo',
    method: 'post',
    data
  })
}

//查询作战编成
export function queryOrbatItem(data) {
  return request({
    url: '/analy/design/queryOrbatItem',
    method: 'post',
    data
  })
}

//获取图标
export function queryActiveUntisIcon(data) {
  return request({
    url: '/home/scena/queryActiveUntis',
    method: 'post',
    data
  })
}

//查询任务目标清单
export function queryTargetDetails(data) {
  return request({
    url: '/analy/design/queryTargetDetails',
    method: 'post',
    data
  })
}

// 写入方案
export function writeScenarioXml(data) {
  return request({
    url: '/analy/design/writeScenarioXml',
    method: 'post',
    data
  })
}

//删除想定列表
export function scenarioDels(data) {
  return request({
    url: '/home/scena/scenario-del',
    method: 'post',
    data
  })
}

//查询全部缓存数据

export function queryDesignParam(data) {
  return request({
    url: '/analy/design/queryDesignParam',
    method: 'post',
    data
  })
}

//查询区域
export function queryAreaManageZones(query) {
  return request({
    url: '/analy/design/queryAreaManageZones',
    method: 'get',
    params: query
  })
}

//查询参考点
export function queryReferencePoints(query) {
  return request({
    url: '/analy/design/queryReferencePoints',
    method: 'get',
    params: query
  })
}

//查询任务分配
export function queryAllocatingTaskUnits(data) {
  return request({
    url: '/analy/design/queryAllocatingTaskUnits',
    method: 'post',
    data
  })
}

//查询武器使用规则中的武器数据
export function queryWeapons(query) {
  return request({
    url: '/analy/design/queryWeapons',
    method: 'get',
    params: query
  })
}

//查询武器使用规则中的武器数据枚举值
export function queryEnumWeaponsWra(query) {
  return request({
    url: '/analy/design/queryEnumWeaponsWra',
    method: 'get',
    params: query
  })
}

//查询母舰平台及货物
export function queryCargoList(query) {
  return request({
    url: '/analy/design/queryCargoList',
    method: 'get',
    params: query
  })
}

//添加母舰平台及货物
export function addScenarioCargoDetail(data) {
  return request({
    url: '/analy/design/addScenarioCargoDetail',
    method: 'post',
    data
  })
}

//装备数据 -货物组件详情数据 （战斗部）
export function queryDataWarHeadList(query) {
  return request({
    url: '/analy/design/queryDataWarHeadList',
    method: 'get',
    params: query
  })
}


