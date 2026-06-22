package com.hsfw.dbmodule.dao.wqzf;

import java.util.List;
import java.util.Map;

import com.hsfw.dbmodule.dto.wqzf.MultiAnalysisDto;
import com.hsfw.dbmodule.entity.wqzf.EnergyTechnologicalSource;

/**
 * @title 技术点指标打分数据访问接口
 * @description 对应数据库表energy_technological_source
 * @author huangyy
 * @date 2026年01月09日
 * @version 1.0
 */
public interface EnergyTechnologicalSourceDao {
    /**
     * @title 添加单个技术点指标打分
     * @description 添加单个技术点指标打分记录
     * @param source 技术点指标打分实体
     * @return 影响行数
     */
    Integer add(EnergyTechnologicalSource source);

    /**
     * @title 批量添加技术点指标打分
     * @description 批量添加多个技术点指标打分记录
     * @param sources 技术点指标打分实体列表
     * @return 影响行数
     */
    Integer addBatch(List<EnergyTechnologicalSource> sources);

    /**
     * @title 根据ID查询技术点指标打分
     * @description 根据主键ID查询技术点指标打分记录
     * @param id 主键ID
     * @return 技术点指标打分实体
     */
    EnergyTechnologicalSource selectById(Long id);

    /**
     * @title 根据技术点ID查询指标打分
     * @description 根据技术点ID查询对应的指标打分记录
     * @param technologicalId 技术点ID
     * @return 技术点指标打分实体列表
     */
    List<EnergyTechnologicalSource> queryByTechnologicalId(Integer technologicalId);

    /**
     * @title 根据场景ID查询指标打分
     * @description 根据场景ID查询对应的指标打分记录
     * @param scenarioId 场景ID
     * @return 技术点指标打分实体列表
     */
    List<EnergyTechnologicalSource> queryByScenarioId(Integer scenarioId);

    /**
     * @title 更新技术点指标打分
     * @description 更新技术点指标打分记录
     * @param source 技术点指标打分实体
     * @return 影响行数
     */
    Integer update(EnergyTechnologicalSource source);

    /**
     * @title 根据ID删除技术点指标打分
     * @description 根据主键ID删除技术点指标打分记录
     * @param id 主键ID
     * @return 影响行数
     */
    Integer deleteById(Long id);

    /**
     * @title 批量删除技术点指标打分
     * @description 根据技术点ID批量删除对应的指标打分记录
     * @param technologicalId 技术点ID
     * @return 影响行数
     */
    Integer deleteByTechnologicalId(Integer technologicalId);


    /**
     * @title 根据传入条件删除指定记录
     * @description 根据传入条件删除指定记录
     * @param source 技术点ID
     * @return 影响行数
     */
    Integer deleteByQuery(MultiAnalysisDto source);
    /**
     * 查询
     * @param source
     * @return
     */
    List<EnergyTechnologicalSource> query(MultiAnalysisDto source);

    /**
     * @title 根据分析ID查询技术点指标打分
     * @description 根据分析ID查询对应的技术点指标打分记录
     * @param analysisId 分析ID
     * @return 技术点指标打分实体列表
     */
    Map<String, Object> queryByAnalysisId(Integer analysisId);

}