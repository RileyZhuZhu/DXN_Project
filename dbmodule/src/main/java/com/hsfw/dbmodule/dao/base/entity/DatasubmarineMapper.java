package com.hsfw.dbmodule.dao.base.entity;


import com.hsfw.dbmodule.entity.base.entitymodel.Datasubmarine;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:12:05
 */
public interface DatasubmarineMapper {
		
    Datasubmarine selectByPrimaryKey(String id);
    List<Map<String,Object>> selectDatasubmarine(@Param("name") String name, @Param("operatorCountry") Integer operatorCountry,
                                            @Param("type") Integer type, @Param("startPage") Integer startPage, @Param("pageSize") Integer pageSize);

    Integer selectDatasubmarineCount(@Param("name") String name, @Param("operatorCountry") Integer operatorCountry, @Param("type") Integer type);

    Map<String,Object> selectDatasubmarineInfo(String guid);
}