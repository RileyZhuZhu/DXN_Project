package com.hsfw.dbmodule.dao.base.linetable.aircraft;


import com.hsfw.dbmodule.entity.base.linetable.aircraft.Dataaircraftcomms;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:42:02
 */
public interface DataaircraftcommsMapper {

    List<Dataaircraftcomms> selectByPrimaryKey(String id);

}