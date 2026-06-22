package com.hsfw.dbmodule.dao.base.linetable.satellite;


import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitesignatures;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:56:55
 */
public interface DatasatellitesignaturesMapper {

    List<Datasatellitesignatures> selectByPrimaryKey(String id);
    List selectByGuid(String id);
}