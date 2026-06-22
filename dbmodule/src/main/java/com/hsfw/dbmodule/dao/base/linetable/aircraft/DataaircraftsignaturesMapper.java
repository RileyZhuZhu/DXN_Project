package com.hsfw.dbmodule.dao.base.linetable.aircraft;


import com.hsfw.dbmodule.entity.base.linetable.aircraft.Dataaircraftsignatures;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:40:09
 */
public interface DataaircraftsignaturesMapper {

    List<Dataaircraftsignatures> selectByPrimaryKey(String id);

}