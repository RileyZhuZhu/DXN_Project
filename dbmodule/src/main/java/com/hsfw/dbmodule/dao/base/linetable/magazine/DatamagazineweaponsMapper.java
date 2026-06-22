package com.hsfw.dbmodule.dao.base.linetable.magazine;


import com.hsfw.dbmodule.entity.base.linetable.magazine.Datamagazineweapons;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:14:08
 */
public interface DatamagazineweaponsMapper {

    List<Datamagazineweapons> selectByPrimaryKey(String id);
    Map<String,Object> selectGuid(@Param("guid") String guid, @Param("componentguid") String componentguid);
}