package com.hsfw.dbmodule.dao.base.linetable.aircraft;


import com.hsfw.dbmodule.entity.base.linetable.aircraft.Dataaircraftloadouts;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:41:21
 */
public interface DataaircraftloadoutsMapper {

    List<Dataaircraftloadouts> selectByPrimaryKey(String id);

}