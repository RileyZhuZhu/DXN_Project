package com.hsfw.dbmodule.dao.base.linetable.sensor;


import com.hsfw.dbmodule.entity.base.linetable.sensor.Datasensorcapabilities;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:10:23
 */
public interface DatasensorcapabilitiesMapper {

    List<Datasensorcapabilities> selectByPrimaryKey(String id);
    List selectByGuid(String id);

}