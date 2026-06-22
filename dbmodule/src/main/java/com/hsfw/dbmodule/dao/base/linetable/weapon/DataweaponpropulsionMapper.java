package com.hsfw.dbmodule.dao.base.linetable.weapon;


import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweaponpropulsion;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:02:51
 */
public interface DataweaponpropulsionMapper {

    List<Dataweaponpropulsion> selectByPrimaryKey(String id);
    List selectDataweaponpropulsionList(String id);
}