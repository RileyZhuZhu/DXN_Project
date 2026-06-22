package com.hsfw.dbmodule.dao.base.linetable.ship;


import com.hsfw.dbmodule.entity.base.linetable.ship.Datashipsignatures;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:46:27
 */
public interface DatashipsignaturesMapper {

    List<Datashipsignatures> selectByPrimaryKey(String id);
    List<Datashipsignatures> selectBytype(@Param("guid") String guid, @Param("userId") String userId,@Param("type") String type);
}