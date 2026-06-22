package com.hsfw.dbmodule.dao.base.component;


import com.hsfw.dbmodule.entity.base.component.Datapropulsion;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:12:42
 */
public interface DatapropulsionMapper {
		
    Datapropulsion selectByPrimaryKey(String id);
    int deleteByListId(@Param(value = "ids") List<String> ids);
    Map<String,Object> selectByGuid(String id);
}