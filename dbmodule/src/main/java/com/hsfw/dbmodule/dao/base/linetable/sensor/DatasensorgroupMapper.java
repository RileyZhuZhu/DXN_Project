package com.hsfw.dbmodule.dao.base.linetable.sensor;


import com.hsfw.dbmodule.entity.base.linetable.sensor.Datasensorgroup;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface DatasensorgroupMapper {

    List<Datasensorgroup> selectByPrimaryKey(String guid);

    Map<String,Object> selectByGuid(@Param("id")String id, @Param("componentguid") String componentguid,@Param("componentnumber") String componentnumber);
}
