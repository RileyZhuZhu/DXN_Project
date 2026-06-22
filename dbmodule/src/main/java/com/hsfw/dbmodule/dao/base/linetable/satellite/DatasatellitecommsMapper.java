package com.hsfw.dbmodule.dao.base.linetable.satellite;


import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitecomms;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:58:19
 */
public interface DatasatellitecommsMapper {

    List<Datasatellitecomms> selectByPrimaryKey(String id);
    List selectByGuid(String id);

}