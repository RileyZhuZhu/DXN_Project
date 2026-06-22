package com.hsfw.dbmodule.dao.base.linetable.sensor;


import com.hsfw.dbmodule.entity.base.linetable.sensor.Datasensorelectronicreconnaissancerability;

import java.util.List;
import java.util.Map;


/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-11-11 10:17:14
 */
public interface DatasensorelectronicreconnaissancerabilityMapper {

    List<Datasensorelectronicreconnaissancerability> selectById(String id);

    List selectByGuid(String id);
    Map<String,Object> selectByGuid1(String id);

}