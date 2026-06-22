package com.hsfw.dbmodule.dao.base;


import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface DataRelationDao {
    List<Map<String,Object>> selectByPrimaryKey(@Param("guid") String guid);
    Integer insertDataRelationData(Map<String,Object> map);
}
