package com.hsfw.dbmodule.dao.base.entity;


import com.hsfw.dbmodule.entity.base.entitymodel.Dataaircraft;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-02 15:28:51
 */
public interface DataaircraftMapper {
    Dataaircraft selectByPrimaryKey(String id);

    List<Map<String,Object>> selectdataaircraft(@Param("name") String name, @Param("operatorCountry") Integer operatorCountry,
                                                @Param("type") Integer type,@Param("startPage") Integer startPage,@Param("pageSize") Integer pageSize);

    Integer selectdataaircraftCount(@Param("name") String name, @Param("operatorCountry") Integer operatorCountry, @Param("type") Integer type);
    /**
      * 查询飞机的类别，类型
      *@author xupei
      *@date 2023/8/25 15:49
      *@param
    */
    Map<String,Object>selectDataAircraftInfo(String guid);
}