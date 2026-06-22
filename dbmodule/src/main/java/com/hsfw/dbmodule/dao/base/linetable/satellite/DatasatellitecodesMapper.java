package com.hsfw.dbmodule.dao.base.linetable.satellite;


import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitecodes;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:58:32
 */
public interface DatasatellitecodesMapper {

    List<Datasatellitecodes> selectByPrimaryKey(String id);

}