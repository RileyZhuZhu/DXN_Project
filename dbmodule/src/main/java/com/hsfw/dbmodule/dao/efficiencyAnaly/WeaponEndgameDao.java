package com.hsfw.dbmodule.dao.efficiencyAnaly;


import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.WeaponEndgame;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


@Mapper
public interface WeaponEndgameDao {
    /**
     * 查询武器命中数量
     *@author 徐佩
     *@date 2022/10/14 10:17
     *@param
     *@return java.util.List<java.lang.Integer>
     */
    Integer selectWeaponHitCount(WeaponEndgame weaponEndgame);
    /**
     * 查询武器命中(kill或hit)数量
     *@author 徐佩
     *@date 2022/10/14 10:17
     *@param
     *@return java.util.List<java.lang.Integer>
     */
    Integer selectWeaponHitOrKillCount(WeaponEndgame weaponEndgame);

    /**
     * 查询损伤值
     *@author 徐佩
     *@date 2022/10/26 10:55
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> selectWeaponHitOrKillList(WeaponEndgame weaponEndgame);
    /**
     * 拦截数量
     *@author 徐佩
     *@date 2022/10/27 12:13
     *@param
     *@return int
    */
    Integer selectInterceptNumber(WeaponEndgame weaponEndgame);
}
