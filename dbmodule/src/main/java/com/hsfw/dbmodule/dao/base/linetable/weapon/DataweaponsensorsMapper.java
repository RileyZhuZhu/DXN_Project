package com.hsfw.dbmodule.dao.base.linetable.weapon;


import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweaponsensors;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:02:34
 */
public interface DataweaponsensorsMapper {

    List<Dataweaponsensors> selectByPrimaryKey(String id);
    Map<String,Object> selectByGuid(String id);
    List selectDataweaponsensorsList(String id);
}