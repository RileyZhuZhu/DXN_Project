package com.hsfw.dbmodule.dao.base.entity;


import com.hsfw.dbmodule.entity.base.entitymodel.Dataweapon;

import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:22:14
 */
public interface DataweaponMapper {

    Dataweapon selectRawByPrimaryKey(String id);

    Dataweapon selectByPrimaryKey(String id);

    Map<String,Object> selectByGuid(String id);

    Dataweapon selectByIdAndType(String guid);

    Map<String,Object> selectAutoFireRange(String guid);
}