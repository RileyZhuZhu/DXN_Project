package com.hsfw.dbmodule.dao.base.component;


import com.hsfw.dbmodule.entity.base.component.Datadockingfacility;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-08-13 19:44:09
 */
public interface DatadockingfacilityMapper {

    Datadockingfacility selectByPrimaryKey(String id);

    int deleteByListId(@Param(value = "ids") List<String> ids);
}