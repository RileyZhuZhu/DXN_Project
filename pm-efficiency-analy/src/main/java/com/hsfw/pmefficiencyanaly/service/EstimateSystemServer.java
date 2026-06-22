package com.hsfw.pmefficiencyanaly.service;

import com.hsfw.dbmodule.dto.efficiencyAnaly.EstimateResultParamDto;
import com.hsfw.dbmodule.dto.efficiencyAnaly.EstimateSystemDto;
import com.hsfw.dbmodule.dto.efficiencyAnaly.SystemCombatPlatformDto;
import com.hsfw.dbmodule.dto.efficiencyAnaly.SystemDirectedRelationDto;
import com.hsfw.dbmodule.entity.efficiencyAnaly.*;
import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.SensorDetectionAttempt;
import com.hsfw.dbmodule.entityext.efficiencyAnaly.EstimateSystemExt;

import java.util.List;
import java.util.Map;

public interface EstimateSystemServer {
    /**
     * 插入实验评估体系，并计算结果
     *
     * @param estimateSystem
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    EstimateSystem insertEstimateSystem(EstimateSystem estimateSystem);


    /**
     * 计算评估体系
     *@author 徐佩
     *@date 2022/10/20 10:19
     *@param
     *@return com.hsfw.dbmodule.entity.efficiencyAnaly.EstimateSystem
     */
    EstimateSystem calculateEstimateSystem(EstimateSystem estimateSystem);

    /**
     * 根据实验参数，查询相应的结果
     *
     * @param estimateResultParamDto
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    Map<String, Object> selectExperResultByParams(EstimateResultParamDto estimateResultParamDto);

    /**
     * 查询评估体系列表
     *
     * @return
     * @author Ly
     * @date 2021-04-18
     */
    List<EstimateSystemExt> getEstimateSystem();

    /**
     * 删除评估体系
     *
     * @param estimateSystem
     * @return
     * @author Ly
     * @date 2021-04-17
     */
    boolean deleteEstimateSystem(EstimateSystem estimateSystem);

    /**
     * 更新评估体系
     *
     * @param estimateSystem
     * @return
     * @author Ly
     * @date 2021-04-22
     */
    boolean updateEstimateSystem(EstimateSystem estimateSystem);

    /**
     * @param estimateSystemSet
     * @return
     * @date 2021-04-21
     * @author Ly
     * 新增区间设置
     */
    EstimateSystemSet insertEstimateSystemSet(EstimateSystemSet estimateSystemSet);

    /**
     * @param estimateSystemSet
     * @return
     * @date 2021-04-21
     * @author Ly
     * 删除区间设置
     */
    boolean deleteEstimateSystemSet(EstimateSystemSet estimateSystemSet);

    /**
     * 更新区间设置
     *
     * @param estimateSystemSet
     * @return
     * @author Ly
     * @date 2021-04-21
     */
    EstimateSystemSet updateEstimateSystemSet(EstimateSystemSet estimateSystemSet);
    /**
     * 灵敏度计算
     * @param request
     * @return
     * @author xp
     * @date 2022-2-17
     */
    Map<String,Object> getSensitivityAnalysis(String request);

    /**
     * 查询配置信息
     *@author 徐佩
     *@date 2022/10/8 15:55
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    List<Map<String,Object>> queryConfigurationInfo(String request);

    /**
     * 查询配置信息列表
     *@author 徐佩
     *@date 2022/10/9 15:09
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    boolean addConfigurationListInfo(List<Map<String,Object>> systemCombatPlatformList);

    /**
     * 查询配置信息列表
     *@author 徐佩
     *@date 2022/10/9 15:20
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemCombatPlatform>
     */
    List<SystemCombatPlatform> queryConfigurationListInfo(SystemCombatPlatform systemCombatPlatform);

    /**
     * 删除配置信息
     *@author 徐佩
     *@date 2022/10/9 15:26
     *@param
     *@return boolean
     */
    boolean deleteConfigurationListInfo(SystemCombatPlatform systemCombatPlatform);

    /**
     * 查询单个指标计算结果列表
     *@author 徐佩
     *@date 2022/10/11 15:26
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorCountResult>
     */
    List<SystemIndicatorCountResult> querySingleIndexListInfo(SystemIndicatorCountResult systemIndicatorCountResult);

    /**
     * 单指标计算
     *@author 徐佩
     *@date 2022/10/13 10:44
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String,Object> singeIndexInfo(SystemCombatPlatformDto systemCombatPlatformDto);

    /**
     * 计算结果查询
     *@author 徐佩
     *@date 2022/10/13 11:11
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String,Object> calculationIndex(SystemIndicatorCountResult systemIndicatorCountResult);
    /**
     * 添加贝叶斯信息
     *@author 徐佩
     *@date 2022/10/18 16:17
     *@param
     *@return int
     */
    Map<String,Object> addBayesInfo(SystemDirectedRelationDto systemDirectedRelationDto);
    /**
     * 查询贝叶斯信息
     *@author 徐佩
     *@date 2022/10/18 16:18
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemDirectedRelation>
     */
    SystemDirectedRelationDto queryBayesInfo(SystemDirectedRelation systemDirectedRelation);
    /**
     * 计算贝叶斯网络
     *@author 徐佩
     *@date 2022/10/22 15:03
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String,Object> calculateBayes(SystemDirectedRelationDto systemDirectedRelationDto);
    /**
     * 查询贝叶斯指标计算结果
     *@author 徐佩
     *@date 2022/10/22 15:02
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    Map<String,Object> queryBayesResult(SystemBayesResult systemBayesResult);
    /**
     * 计算可信度分析
     *@author 徐佩
     *@date 2022/10/24 17:42
     *@param
     *@return
     */
    Map<String,Object> reliabilityAnalysis(SystemAnalysisOfCredibility systemAnalysisOfCredibility);
    /**
     * 获取最大持续时间（秒）
     *@author 徐佩
     *@date 2022/11/2 9:41
     *@param
     *@return int
     */
    int getMaxMunDuration(SensorDetectionAttempt sensorDetectionAttempt);
    /**
     *查询可信度分析
     *@author 徐佩
     *@date 2022/10/24 19:54
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    SystemAnalysisOfCredibility queryReliabilityAnalysisInfo(SystemAnalysisOfCredibility systemAnalysisOfCredibility);
    /**
     * 计算敏感因素
     *@author 徐佩
     *@date 2022/12/28 10:54
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String, Object> calculateAnalysisOfFactor(EstimateResultParamDto estimateResultParamDto);
    /**
     * 交互作用分析
     *@author 徐佩
     *@date 2022/12/28 10:54
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String, Object> calculateInteractive(String request);
    /**
     * 仿真结果查询
     *@author 徐佩
     *@date 2022/12/28 10:54
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String, Object> queryExperResultByParams(EstimateResultParamDto estimateResultParamDto);
    /**
     * 查询交互作用分析结果
     *@author 徐佩
     *@date 2023/1/3 14:53
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> queryInteractiveInfo(String request);

    /**
     * 查询敏感因素分析结果
     *@author 徐佩
     *@date 2023/1/3 14:52
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    Map<String,Object>queryAnalysisOfFactor(EstimateResultParamDto estimateResultParamDto);
    /**
     * 查询因素列表
     *@author 徐佩
     *@date 2023/1/3 15:20
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>>queryFactorList(EstimateResultParamDto estimateResultParamDto);

    /**
     * 查询效用曲线信息
     *@author 徐佩
     *@date 2023/1/3 15:24
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    List<Map<String,Object>> queryUtilityCurveInfo(EstimateResultParamDto estimateResultParamDto);
    /**
      * 查询方案列表信息
      *@author xupei
      *@date 2024/2/21 10:26
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Integer> queryPlanList(EstimateSystemDto estimateSystemDto);

}
