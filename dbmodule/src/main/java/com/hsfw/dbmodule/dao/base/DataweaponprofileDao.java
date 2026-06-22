package com.hsfw.dbmodule.dao.base;


import com.hsfw.dbmodule.aop.SqlAnnotation;

import java.util.List;
import java.util.Map;

public interface DataweaponprofileDao {
    @SqlAnnotation
    Integer insertWeaponProfiles(Map<String,Object> map);
    List<Map<String,Object>> getWeaponProfilesTable(Map<String,Object> map);
    Integer getWeaponProfilesCount(Map<String,Object> map);
    @SqlAnnotation
    Integer updateWeaponProfilesTable(Map<String,Object> map);
    @SqlAnnotation
    Integer deleteWeaponProfilesByGuid(Map<String,Object> map);
    Map<String,Object> selectByGuid(String id);
}
