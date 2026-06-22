package com.hsfw.dbmodule.dao.base.linetable.aircraft;


import com.hsfw.dbmodule.entity.base.linetable.aircraft.Dataaircraftcodes;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:42:24
 */
public interface DataaircraftcodesMapper {
		
    List<Dataaircraftcodes> selectByPrimaryKey(String id);

}