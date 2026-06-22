package com.hsfw.dbmodule.dao.efficiencyAnaly;


import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.WeaponFired;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface WeaponFiredDao {
    /**
     * 查询平台对目标发射武器
     *@author 徐佩
     *@date 2022/10/14 10:17
     *@param
     *@return java.util.List<java.lang.Integer>
    */
    List<String> selectLaunchingWeapons(WeaponFired weaponFired);
    /**
     * 对目标最远打击距离
     *@author 徐佩
     *@date 2022/10/25 17:33
     *@param
     *@return java.lang.String
    */
    String selectMaxStrikeRangeOfTheTarget(WeaponFired weaponFired);
    /**
     * 对目标最近打击距离
     *@author 徐佩
     *@date 2022/10/25 17:33
     *@param
     *@return java.lang.String
     */
    String selectMinStrikeRangeOfTheTarget(WeaponFired weaponFired);
    /**
     * 武器开火时间
     *@author 徐佩
     *@date 2022/10/25 17:33
     *@param
     *@return java.lang.String
     */
    String selectFiringTime(WeaponFired weaponFired);
    /**
     * 武器损耗
     *@author 徐佩
     *@date 2022/10/27 10:34
     *@param
     *@return java.lang.String
    */
    String selectWeaponsConsumption(WeaponFired weaponFired);
}
