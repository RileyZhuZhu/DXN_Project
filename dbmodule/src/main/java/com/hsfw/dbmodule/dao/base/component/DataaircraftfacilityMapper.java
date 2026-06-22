package com.hsfw.dbmodule.dao.base.component;


import com.hsfw.dbmodule.entity.base.component.Dataaircraftfacility;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:39:55
 */
public interface DataaircraftfacilityMapper {

    Dataaircraftfacility selectByPrimaryKey(String id);

    int deleteByListId(@Param(value = "ids") List<String> ids);
}