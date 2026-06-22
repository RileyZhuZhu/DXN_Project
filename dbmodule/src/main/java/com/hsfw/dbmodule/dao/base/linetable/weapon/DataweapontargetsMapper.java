package com.hsfw.dbmodule.dao.base.linetable.weapon;


import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweapontargets;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:02:04
 */
public interface DataweapontargetsMapper {

    List<Dataweapontargets> selectByPrimaryKey(String id);
    List selectDataWeaponTargetsList(String id);
    /**
     * 根据guid查询武器的有效目标
     * @author xp
     * @date 2024/12/5 19:40
     * @param guid
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> selectDataWeaponTargets(String guid);
}