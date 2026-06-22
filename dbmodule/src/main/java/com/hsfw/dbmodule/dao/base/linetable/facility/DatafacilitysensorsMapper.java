package com.hsfw.dbmodule.dao.base.linetable.facility;


import com.hsfw.dbmodule.entity.base.linetable.facility.Datafacilitysensors;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:50:42
 */
public interface DatafacilitysensorsMapper {

    List<Datafacilitysensors> selectByPrimaryKey(String id);

}