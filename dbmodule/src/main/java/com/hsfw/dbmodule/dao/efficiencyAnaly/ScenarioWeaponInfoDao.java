package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.base.ScenarioWeaponInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ScenarioWeaponInfoDao {
    /**
     * 新增武器信息
     * @author xp
     * @date 2025/1/11 15:51
     * @param scenarioWeaponInfo
     * @return java.lang.Integer
     */
    Integer insert(ScenarioWeaponInfo scenarioWeaponInfo);
    /**
     * 查询武器信息
     * @author xp
     * @date 2025/1/11 15:51
     * @param scenarioId
     * @param side
     * @param unitIds
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> selectWeaponsList(@Param("scenarioId")Integer scenarioId, @Param("side")String side,@Param("unitIds")List<String> unitIds);
    /**
     * 查询武器信息总数
     * @author xp
     * @date 2025/1/11 15:51
     * @param scenarioWeaponInfo
     * @return int
     */
    int selectWeaponCount(ScenarioWeaponInfo scenarioWeaponInfo);
}
