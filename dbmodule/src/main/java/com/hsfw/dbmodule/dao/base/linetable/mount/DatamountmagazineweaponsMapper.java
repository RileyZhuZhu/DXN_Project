package com.hsfw.dbmodule.dao.base.linetable.mount;


import com.hsfw.dbmodule.entity.base.linetable.mount.Datamountmagazineweapons;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:12:04
 */
public interface DatamountmagazineweaponsMapper {

    List<Datamountmagazineweapons> selectByPrimaryKey(String id);
    Map<String,Object> selectGuid(@Param("guid") String guid, @Param("componentguid") String componentguid);
}