package com.hsfw.dbmodule.dao.base.entity;


import com.hsfw.dbmodule.entity.base.entitymodel.Datafacility;

import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:13:45
 */
public interface DatafacilityMapper {

    Datafacility selectByPrimaryKey(String id);

    Map<String,Object> selectDataFacilityInfo(String guid);
}