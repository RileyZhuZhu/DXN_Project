package com.hsfw.dbmodule.dao.base.linetable.sensor;


import com.hsfw.dbmodule.entity.base.linetable.sensor.Datasensorcodes;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:10:03
 */
public interface DatasensorcodesMapper {

    List<Datasensorcodes> selectByPrimaryKey(String id);
    List selectByGuid(String id);
}