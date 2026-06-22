package com.hsfw.dbmodule.dao.base.linetable.ship;


import com.hsfw.dbmodule.entity.base.linetable.ship.Datashipaircraftfacilities;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:49:03
 */
public interface DatashipaircraftfacilitiesMapper {

    List<Datashipaircraftfacilities> selectByPrimaryKey(String id);

}