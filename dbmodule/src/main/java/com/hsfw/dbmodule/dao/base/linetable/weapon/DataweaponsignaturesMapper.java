package com.hsfw.dbmodule.dao.base.linetable.weapon;


import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweaponsignatures;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:02:20
 */
public interface DataweaponsignaturesMapper {

    List<Dataweaponsignatures> selectByPrimaryKey(String id);

    List selectDataweaponsignaturesList(String id);

}