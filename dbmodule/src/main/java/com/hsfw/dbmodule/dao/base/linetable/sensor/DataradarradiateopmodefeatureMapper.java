package com.hsfw.dbmodule.dao.base.linetable.sensor;

import com.hsfw.dbmodule.entity.base.linetable.sensor.Dataradarradiateopmodefeature;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-12-31 10:33:35
 */
public interface DataradarradiateopmodefeatureMapper {

    List<Dataradarradiateopmodefeature> selectByPrimaryKey(String id);
    List selectByGuid(String id);
    Map<String,Object> selectDatasensordetectabilityInfo(@Param("id")String id, @Param("mode")int mode);
}