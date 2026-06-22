package com.hsfw.dbmodule.dao.base.linetable.weapon;

import java.util.Map;

public interface DataWeaponToWeaponProfileMapper {
    Map<String,Object> selectByGuid(String id);
}
