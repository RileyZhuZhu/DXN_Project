package com.hsfw.dbmodule.dao.base.entity;


import com.hsfw.dbmodule.entity.base.entitymodel.Dataship;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:11:31
 */
public interface DatashipMapper {
		
    Dataship selectByPrimaryKey(String id);

    List<Map<String,Object>> selectdataship(@Param("name") String name, @Param("operatorCountry") Integer operatorCountry,
                                                @Param("type") Integer type, @Param("startPage") Integer startPage, @Param("pageSize") Integer pageSize);

    Integer selectdatashipCount(@Param("name") String name, @Param("operatorCountry") Integer operatorCountry, @Param("type") Integer type);

    Map<String,Object> selectDataShipInfo(String guid);

}