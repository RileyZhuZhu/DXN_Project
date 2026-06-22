package com.hsfw.dbmodule.dao.base.linetable.satellite;


import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitesensors;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:57:10
 */
public interface DatasatellitesensorsMapper {

    List<Datasatellitesensors> selectByPrimaryKey(String id);
    List selectByGuid(@Param("guid") String guid,@Param("componentguid") String componentguid);
}