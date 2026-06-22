package com.hsfw.dbmodule.dao.base.linetable.weapon;


import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweaponcodes;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:03:49
 */
public interface DataweaponcodesMapper {

    List<Dataweaponcodes> selectByPrimaryKey(String id);
    Map<String,Object> selectByGuid(String id);
    List selectDataweaponcodesList(String id);
}