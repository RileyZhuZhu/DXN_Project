package com.hsfw.dbmodule.dao.base.linetable.aircraft;


import com.hsfw.dbmodule.entity.base.linetable.aircraft.Dataaircraftmounts;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:41:04
 */
public interface DataaircraftmountsMapper {

    List<Dataaircraftmounts> selectByPrimaryKey(String id);
}
