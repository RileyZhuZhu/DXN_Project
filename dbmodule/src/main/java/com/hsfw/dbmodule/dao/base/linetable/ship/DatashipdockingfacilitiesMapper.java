package com.hsfw.dbmodule.dao.base.linetable.ship;


import com.hsfw.dbmodule.entity.base.linetable.ship.Datashipdockingfacilities;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:48:07
 */
public interface DatashipdockingfacilitiesMapper {

    List<Datashipdockingfacilities> selectByPrimaryKey(String id);

}