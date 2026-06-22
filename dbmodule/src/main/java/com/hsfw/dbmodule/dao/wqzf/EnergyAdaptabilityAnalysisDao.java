package com.hsfw.dbmodule.dao.wqzf;

import java.util.List;
import com.hsfw.dbmodule.entity.wqzf.EnergyAdaptabilityAnalysis;

/**
 * @title 技术点适配度分析数据访问接口
 * @description 对应数据库表energy_adaptability_analysis
 * @author huangyy
 * @date 2024年01月01日
 * @version 1.0
 */
public interface EnergyAdaptabilityAnalysisDao {
    /**
     * @title 添加批量技术点适配度分析
     * @description 添加多个技术点适配度分析记录
     * @param analyses 技术点适配度分析DTO列表
     * @return 影响行数
     */
   Integer addBatch(List<EnergyAdaptabilityAnalysis> analyses);

   /**
    * @title 根据ID查询技术点适配度分析
    * @description 根据ID列表查询技术点适配度分析记录
    * @param ids 技术点适配度分析ID列表
    * @return 技术点适配度分析记录列表
    */
   List<EnergyAdaptabilityAnalysis> queryByIds(List<Integer> ids);

   EnergyAdaptabilityAnalysis queryById(Integer id);
   /**
    * @title 查询场景步骤的适配度分析
    * @description 根据场景步骤ID查询适配度分析记录
    * @param stepId 场景步骤ID
    * @return 适配度分析记录列表
    */
   List<EnergyAdaptabilityAnalysis> queryByStepId(Integer stepId);

   /**
    * @title 查询场景步骤的适配度分析
    * @description 根据场景步骤ID列表查询适配度分析记录
    * @param stepIds 场景步骤ID列表
    * @return 适配度分析记录列表
    */
   List<EnergyAdaptabilityAnalysis> queryByStepIds(List<Integer> stepIds);

    /**
    * @title 删除场景步骤的适配度分析
    * @description 根据场景步骤ID查询适配度分析记录
    * @param stepId 场景步骤ID
    * @return 删除数量
    */
   Integer delAnalysisByStepId(List<Integer> stepId);
}