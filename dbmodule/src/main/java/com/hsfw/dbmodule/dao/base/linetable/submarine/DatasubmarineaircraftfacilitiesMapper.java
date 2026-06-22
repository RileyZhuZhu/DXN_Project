package com.hsfw.dbmodule.dao.base.linetable.submarine;


import com.hsfw.dbmodule.entity.base.linetable.submarine.Datasubmarineaircraftfacilities;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:56:06
 */
public interface DatasubmarineaircraftfacilitiesMapper {

    List<Datasubmarineaircraftfacilities> selectByPrimaryKey(String id);

}