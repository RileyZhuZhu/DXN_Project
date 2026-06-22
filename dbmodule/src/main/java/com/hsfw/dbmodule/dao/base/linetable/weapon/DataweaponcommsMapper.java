package com.hsfw.dbmodule.dao.base.linetable.weapon;


import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweaponcomms;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:03:36
 */
public interface DataweaponcommsMapper {

    List<Dataweaponcomms> selectByPrimaryKey(String guid);
    List selectDataweaponcommsList(String id);
}