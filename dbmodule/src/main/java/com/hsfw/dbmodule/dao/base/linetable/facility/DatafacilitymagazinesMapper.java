package com.hsfw.dbmodule.dao.base.linetable.facility;


import com.hsfw.dbmodule.entity.base.linetable.facility.Datafacilitymagazines;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:51:12
 */
public interface DatafacilitymagazinesMapper {

    List<Datafacilitymagazines> selectByPrimaryKey(String id);

}