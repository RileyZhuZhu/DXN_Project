package com.hsfw.dbmodule.dao.base.linetable.aircraft;


import com.hsfw.dbmodule.entity.base.linetable.aircraft.Dataaircraftpropulsion;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:40:46
 */
public interface DataaircraftpropulsionMapper {
		
    List<Dataaircraftpropulsion> selectByPrimaryKey(String id);
  	  	
}