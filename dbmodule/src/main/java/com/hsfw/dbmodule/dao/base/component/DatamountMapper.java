package com.hsfw.dbmodule.dao.base.component;


import com.hsfw.dbmodule.entity.base.component.Datamount;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:13:11
 */
public interface DatamountMapper {

    Datamount selectByPrimaryKey(String id);
    int deleteByListId(@Param(value = "ids") List<String> ids);
    Map<String,Object> selectByGuid(String id);
    List<Map<String,Object>> selectCargoInfo(String cargoType);
}