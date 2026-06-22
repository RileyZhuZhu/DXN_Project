package com.hsfw.dbmodule.dao.base.linetable.propulsion;


import com.hsfw.dbmodule.entity.base.linetable.propulsion.Datapropulsionperformance;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:05:47
 */
public interface DatapropulsionperformanceMapper {

    List<Datapropulsionperformance> selectByPrimaryKey(String id);

    Integer deletePropulsionInfo(String guid,String altitudeband,String throttle,String userId);
    Map<String,Object> selectByGuid(@Param("guid") String guid,@Param("altitudeband") String altitudeband,@Param("throttle") String throttle);
}