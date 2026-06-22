package com.hsfw.dbmodule.dao.base.linetable.weapon;


import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweaponfuel;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:03:04
 */
public interface DataweaponfuelMapper {

    List<Dataweaponfuel> selectByPrimaryKey(String id);
    List selectDataweaponfuelList(String id);
}