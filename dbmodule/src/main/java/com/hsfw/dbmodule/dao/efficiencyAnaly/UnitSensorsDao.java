package com.hsfw.dbmodule.dao.efficiencyAnaly;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface UnitSensorsDao {
    List<Map<String,Object>> selectSensorsInfo(@Param("experId") Integer experId, @Param("side") String side, @Param("unitID") String unitID);
}
