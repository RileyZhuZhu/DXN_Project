package com.hsfw.dbmodule.dao.base.linetable.weapon;


import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweaponwra;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:01:19
 */
public interface DataweaponwraMapper {

    List<Dataweaponwra> selectByPrimaryKey(String id);
    List selectDataweaponwraList(String id);
    /**
     * 查询武器使用规则
     * @author xp
     * @date 2024/12/5 19:50
     * @param guid
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> selectDataweaponwras(String guid);
}