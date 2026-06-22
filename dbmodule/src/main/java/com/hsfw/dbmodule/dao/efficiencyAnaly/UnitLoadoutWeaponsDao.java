package com.hsfw.dbmodule.dao.efficiencyAnaly;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface UnitLoadoutWeaponsDao {

    List<Map<String,Object>> selectWeaponsInfo(@Param("experId") Integer experId,@Param("side") String side,@Param("unitID") String unitID);
}
