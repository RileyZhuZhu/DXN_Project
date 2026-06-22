package com.hsfw.dbmodule.dao.base.linetable.aircraft;


import com.hsfw.dbmodule.entity.base.linetable.aircraft.Datahostairaircraftfacilities;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:43:17
 */
public interface DatahostairaircraftfacilitiesMapper {

    List<Datahostairaircraftfacilities> selectByPrimaryKey(String guid);

}