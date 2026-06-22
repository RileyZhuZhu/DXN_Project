package com.hsfw.dbmodule.dao.base;


import java.util.List;
import java.util.Map;

public interface EnumDao {
    /**
     * 根据ID选择信号特征数据。
     * @param id 信号特征数据的ID。
     * @return 信号特征数据的字符串表示。
     */
    String selectSignatureData(String id);
    /**
     * 根据ID选择飞机代码。
     * @param id 飞机代码的ID。
     * @return 飞机代码的字符串表示。
     */
    String selectEnumaircraftcode(String id);
    /**
     * 根据ID选择燃料类型。
     * @param id 燃料类型的ID。
     * @return 燃料类型的字符串表示。
     */
    String selectFueltype(String id);
    /**
     * 根据ID选择飞机设施类型。
     * @param id 飞机设施类型的ID。
     * @return 飞机设施类型的字符串表示。
     */
    String selectEnumaircraftfacilitytype(String id);
    /**
     * 根据ID选择武器目标。
     * @param id 武器目标的ID。
     * @return 武器目标的字符串表示。
     */
    String selectEnumweapontarget(String id);
    /**
     * 根据ID选择停靠设施类型。
     * @param id 停靠设施类型的ID。
     * @return 停靠设施类型的字符串表示。
     */
    String selectEnumdockingfacilitytype(String id);
    /**
     * 根据ID选择潜艇代码。
     * @param id 潜艇代码的ID。
     * @return 潜艇代码的字符串表示。
     */
    String selectEnumsubmarinecode(String id);
    /**
     * 根据ID选择武器WRA（武器射程区域）。
     * @param id 武器WRA的ID。
     * @return 武器WRA的字符串表示。
     */
    String selectEnumweaponwra(String id);
    /**
     * 根据ID选择RCS（雷达截面）。
     * @param id RCS的ID。
     * @return RCS的字符串表示。
     */
    String selectEnumrcs(String id);
    /**
     * 根据ID选择武器代码。
     * @param id 武器代码的ID。
     * @return 武器代码的字符串表示。
     */
    String selectEnumweaponcode(String id);
    /**
     * 根据ID选择舰船代码。
     * @param id 舰船代码的ID。
     * @return 舰船代码的字符串表示。
     */
    String selectEnumshipcode(String id);

    /**
     * 根据ID范围选择武器WRA列表。
     * @param id 起始ID。
     * @param endId 结束ID。
     * @return 包含武器WRA信息的列表，每个元素是一个Map，键值对表示WRA的属性。
     */
    List<Map<String,Object>> selectEnumweaponwraList(int id, int endId);
    /**
     * 选择所有武器WRA的武器数量列表。
     * @return 包含武器数量信息的列表，每个元素是一个Map，键值对表示武器数量的属性。
     */
    List<Map<String,Object>> selectEnumWeaponWraWeaponQtyList();
    /**
     * 选择所有武器WRA的发射器数量列表。
     * @return 包含发射器数量信息的列表，每个元素是一个Map，键值对表示发射器数量的属性。
     */
    List<Map<String,Object>> selectEnumWeaponWraShooterQtyList();
    /**
     * 选择所有武器WRA的自卫范围列表。
     * @return 包含自卫范围信息的列表，每个元素是一个Map，键值对表示自卫范围的属性。
     */
    List<Map<String,Object>> selectEnumWeaponWraSelfDefenceRangeList();
}
