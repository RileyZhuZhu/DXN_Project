package com.hsfw.dbmodule.dao.base.linetable.weapon;


import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweapondirectors;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:03:22
 */
public interface DataweapondirectorsMapper {

    List<Dataweapondirectors> selectByPrimaryKey(String id);
    List selectDataweapondirectorsList(String id);

}