package com.hsfw.wqzf.service;

import java.util.List;
import java.util.Map;

import com.hsfw.dbmodule.dto.wqzf.MultiAnalysisDto;
import com.hsfw.dbmodule.dto.wqzf.MultiAnalysisDto.MultAnalysisSourceDto;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyTechnologicalMetricVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyTechnologicalVo;
import com.hsfw.dbmodule.vo.wqzf.InnerEvaluationScoreVo;
import com.hsfw.dbmodule.vo.wqzf.TreeVo;

/**
* @title 技术点服务接口
* @description 提供新增技术点的服务
* @author huangyy
* @date 2026年01月06日
* @version 1.0
*/
public interface EnergyTechnologicalService {
    /**
     * 获取关键技术点列表
     * @return 关键技术点列表
     */
    List<EnergyTechnologicalVo> getKeyTechnologicalPoints();

    /**
     * 根据不同评判标准获取前五名技术点
     * @param criteria 评判标准：innovation（创新水平）、maturity（技术成熟度）、enhance（技术增加值）
     * @return 前五名技术点列表
     */
    List<EnergyTechnologicalVo> getTopFiveByCriteria(String criteria);

    /**
     * 根据不同评判标准获取前五名技术点，用于前端图表展示
     * @param criteria 评判标准：innovation（创新水平）、maturity（技术成熟度）、enhance（技术增加值）
     * @return 包含技术点名称列表和数值列表的Map
     */
    Map<String, Object> getTopFiveForChart(String criteria);


    /**
     * 查询所有技术点的占比
     * @return 所有技术点的占比(饼图)
     */
    List<Map<String, Object>> techPointsProportion();


    /**
     * 查询技术点指标树
     * @return 技术点指标树
     */
    List<EnergyTechnologicalMetricVo> queryMetricTree();

     /**
      * 新增技术点
      * @param vo 技术点新增参数
      */
     void addMultiAnalysis(MultiAnalysisDto vo);

     /**
      * 获取技术点指标默认得分
      * @param dto
      * @return
      */
     List<InnerEvaluationScoreVo> getAnalysisTarget(MultiAnalysisDto dto);

    /**
     * 完成技术点评分记录，汇总得分返给前端
     * @param dto
     * @return
     */
    AnalysisResultVo getAnalysisList(MultAnalysisSourceDto dto);

    // /**
    //  * 获取对比评估结果
    //  * @param dto
    //  * @return
    //  */
    // Map<String,Object> getAnalysisResult(MultiAnalysisDto dto);

    /**
     * 通过场景id或下属技术点
     * @param dto
     * @return
     */
    List<TreeVo> getScenarioTechnological(MultiAnalysisDto dto);

    /**
     * 新增关键技术点
     * @param name 技术点名称
     * @return 新增的ID
     */
    int addTechnologicalPoint(String name);

}
