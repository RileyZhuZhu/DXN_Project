package com.hsfw.dbmodule.dao.base.linetable.weapon;


import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweaponwarheads;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:01:50
 */
public interface DataweaponwarheadsMapper {

    List<Dataweaponwarheads> selectByPrimaryKey(String id);
    List selectDataWeaponWarHeadsList(String id);

}