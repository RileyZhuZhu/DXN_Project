package com.hsfw.dbmodule.dao.base.linetable.sensor;


import com.hsfw.dbmodule.entity.base.linetable.sensor.Datasensordetectability;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-11-11 10:17:14
 */
public interface DatasensordetectabilityMapper {

    List<Datasensordetectability> selectRawByPrimaryKey(String id);

    List<Datasensordetectability> selectByPrimaryKey(String id);

    List selectByGuid(String id);
    Map<String,Object> selectDatasensordetectabilityInfo(@Param("guid") String guid, @Param("rcs") int rcs, @Param("speed") int speed, @Param("height") int height);
}