package com.hsfw.dbmodule.dao.wqzf;

import com.hsfw.dbmodule.entity.wqzf.EnergyScenarioStep;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @title 作战场景分解环节数据访问接口
 * @description 对应数据库表energy_scenario_step
 * @author huangyy
 * @date 2024年01月01日
 * @version 1.0
 */
public interface EnergyScenarioStepDao {

    /**
     * @title 批量添加作战场景步骤
     * @description 批量新增作战场景步骤
     * @param list 作战场景步骤列表
     * @return 影响行数
     */
    Integer addBatch(List<EnergyScenarioStep> list);

    /**
     * 新增作战场景步骤
     * @param energyScenarioStep 作战场景步骤实体
     * @return 影响行数
     */
    int addStep(EnergyScenarioStep energyScenarioStep);
    
    
    /**
     * 查询所有作战场景步骤(非删除状态)
     * @return 作战场景步骤列表
     */
    List<EnergyScenarioStep> queryAll();
    
    /**
     * 根据ID查询作战场景步骤
     * @param id 步骤ID
     * @return 作战场景步骤实体
     */
    EnergyScenarioStep queryById(Long id);
    
    /**
     * 根据场景ID查询作战场景步骤
     * @param scenarioId 场景ID
     * @return 作战场景步骤列表
     */
    List<EnergyScenarioStep> queryByScenarioId(Integer scenarioId);
    
    /**
     * 分页查询作战场景步骤
     * @param params 查询参数
     * @return 作战场景步骤列表
     */
    List<EnergyScenarioStep> queryByPage(Map<String, Object> params);
    
    /**
     * 查询总数
     * @param params 查询参数
     * @return 总数
     */
    int count(Map<String, Object> params);
    

    /**
     * 更新作战场景步骤
     * @param energyScenarioStep 作战场景步骤实体
     * @return 影响行数
     */
    int update(EnergyScenarioStep energyScenarioStep);
    
    /**
     * 批量更新作战场景步骤
     * @param list 作战场景步骤列表
     * @return 影响行数
     */
    int batchUpdate(@Param("list") List<EnergyScenarioStep> list);


    /**
     * 批量删除步骤
     * @param ids
     * @return
     */
    int batchDelById(@Param("list") List<Integer> ids);
}
