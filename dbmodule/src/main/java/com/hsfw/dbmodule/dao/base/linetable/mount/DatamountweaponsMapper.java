package com.hsfw.dbmodule.dao.base.linetable.mount;


import com.hsfw.dbmodule.entity.base.linetable.mount.Datamountweapons;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:11:35
 */
public interface DatamountweaponsMapper {

    List<Datamountweapons> selectByPrimaryKey(String id);
    Map<String,Object> selectGuid(@Param("guid") String guid, @Param("componentguid") String componentguid);
}