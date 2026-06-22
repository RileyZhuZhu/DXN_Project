package com.hsfw.dbmodule.dao.base.component;


import com.hsfw.dbmodule.entity.base.component.Datamagazine;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:17:21
 */
public interface DatamagazineMapper {

    Datamagazine selectByPrimaryKey(String id);

    int deleteByListId(@Param(value = "ids") List<String> ids);

    Map<String,Object> selectByGuid(String id);
  	  	
}