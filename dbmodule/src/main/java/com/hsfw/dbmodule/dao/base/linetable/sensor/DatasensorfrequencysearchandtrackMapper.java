package com.hsfw.dbmodule.dao.base.linetable.sensor;


import com.hsfw.dbmodule.entity.base.linetable.sensor.Datasensorfrequencysearchandtrack;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:09:28
 */
public interface DatasensorfrequencysearchandtrackMapper {

    List<Datasensorfrequencysearchandtrack> selectByPrimaryKey(String id);
    List selectByGuid(String id);
}