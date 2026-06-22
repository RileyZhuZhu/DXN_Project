package com.hsfw.dbmodule.dao.base.linetable.facility;


import com.hsfw.dbmodule.entity.base.linetable.facility.Datafacilityaircraftfacilities;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:52:12
 */
public interface DatafacilityaircraftfacilitiesMapper {

    List<Datafacilityaircraftfacilities> selectByPrimaryKey(String id);

}