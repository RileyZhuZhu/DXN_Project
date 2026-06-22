package com.hsfw.dbmodule.dao;

import com.hsfw.dbmodule.entity.base.ScenarioActiveUnits;
import com.hsfw.dbmodule.entity.base.ScenarioTaskDistribute;
import com.hsfw.dbmodule.entity.efficiencyAnaly.Node;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ScenarioActiveUnitsDao {
    /**
     *
     * @author xp
     * @date 2025/1/14 14:28
     * @param scenarioActiveUnits
     * @return java.lang.Integer
     */
    Integer insert(ScenarioActiveUnits scenarioActiveUnits);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:28
     * @param scenarioActiveUnits
     * @return java.lang.Integer
     */
    List<ScenarioActiveUnits> selectByKey(ScenarioActiveUnits scenarioActiveUnits);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:28
     * @param scenarioActiveUnits
     * @return java.lang.Integer
     */
    ScenarioActiveUnits selectActiveUnitsByKey(ScenarioActiveUnits scenarioActiveUnits);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:28
     * @param scenarioActiveUnits
     * @return java.lang.Integer
     */
    List<ScenarioActiveUnits> selectActiveUnitsInfo(ScenarioActiveUnits scenarioActiveUnits);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:28
     * @param scenarioActiveUnits
     * @return java.lang.Integer
     */
    List<Node> selectActiveUnitsLlist(ScenarioActiveUnits scenarioActiveUnits);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:29
     * @param scenarioTaskDistribute
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> selectActiveUnitInfoList(ScenarioTaskDistribute scenarioTaskDistribute);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:28
     * @param scenarioActiveUnits
     * @return java.lang.Integer
     */
    Integer delete(ScenarioActiveUnits scenarioActiveUnits);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:29
     * @param scenarioTaskDistribute
     * @return java.lang.Integer
     */
    Integer deleteScenarioTaskDistribute(ScenarioTaskDistribute scenarioTaskDistribute);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:28
     * @param scenarioActiveUnits
     * @return java.lang.Integer
     */
    Integer selectCount(ScenarioActiveUnits scenarioActiveUnits);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:29
     * @param scenarioActiveUnits
     * @return java.lang.Integer
     */
    Integer updateActiveUnitsById(@Param("scenarioActiveUnits") ScenarioActiveUnits scenarioActiveUnits);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:29
     * @param scenarioId
     * @param unitIds
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> selectUnitsList(@Param("scenarioId")Integer scenarioId,@Param("unitIds")List<String> unitIds);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:29
     * @param scenarioTaskDistribute
     * @return java.lang.Integer
     */
    Integer insertScenarioTaskDistribute(ScenarioTaskDistribute scenarioTaskDistribute);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:29
     * @param distribute
     * @param assignedMissionId
     * @param ids
     * @return java.lang.Integer
     */
    Integer updateTaskDistributesById(@Param("distribute")Integer distribute,@Param("assignedMissionId") String assignedMissionId, @Param("ids")List<String> ids);

}
