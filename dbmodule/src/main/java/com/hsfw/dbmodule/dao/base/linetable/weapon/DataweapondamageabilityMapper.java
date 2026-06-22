package com.hsfw.dbmodule.dao.base.linetable.weapon;

import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweapondamageability;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-11-05 17:02:37
 */
public interface DataweapondamageabilityMapper {

    List<Dataweapondamageability> selectRawByPrimaryKey(String id);
    List<Dataweapondamageability> selectByPrimaryKey(String id);
    void deleteExtendAttributeById(String id);
    List selectDataweapondamageabilityList(String id);
}