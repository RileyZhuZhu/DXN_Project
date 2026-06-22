package com.hsfw.dbmodule.dao.base.linetable.aircraft;


import com.hsfw.dbmodule.entity.base.linetable.aircraft.Dataaircraftsensors;

import java.util.HashMap;
import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:40:29
 */
public interface DataaircraftsensorsMapper {

    List<Dataaircraftsensors> selectByPrimaryKey(String id);
    List<HashMap<String, String>> selectByPrimaryKey1(String id);

}