package com.hsfw.dbmodule.dao.base.linetable.facility;


import com.hsfw.dbmodule.entity.base.linetable.facility.Datafacilitydockingfacilities;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:51:41
 */
public interface DatafacilitydockingfacilitiesMapper {

    List<Datafacilitydockingfacilities> selectByPrimaryKey(String id);

}