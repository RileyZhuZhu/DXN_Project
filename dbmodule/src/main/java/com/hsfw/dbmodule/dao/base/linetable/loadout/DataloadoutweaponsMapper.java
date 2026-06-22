package com.hsfw.dbmodule.dao.base.linetable.loadout;


import com.hsfw.dbmodule.entity.base.linetable.loadout.Dataloadoutweapons;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:13:27
 */
public interface DataloadoutweaponsMapper {

    List<Dataloadoutweapons> selectByPrimaryKey(String id);
    Map<String,Object> selectGuid(@Param("guid") String guid, @Param("componentguid") String componentguid);
}