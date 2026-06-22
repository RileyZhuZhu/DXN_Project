package com.hsfw.dbmodule.dao.efficiencyAnaly;


import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemCombatPlatform;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SystemCombatPlatformDao {
    /**
     * 删除平台/目标数据
     *@author 徐佩
     *@date 2022/10/9 12:00
     *@param
     *@return java.lang.Integer
    */
    Integer deleteSystemCombatPlatformById(SystemCombatPlatform systemCombatPlatform);
    /**
     * 新增平台/目标数据
     *@author 徐佩
     *@date 2022/10/9 12:00
     *@param
     *@return java.lang.Integer
    */
    Integer insert(SystemCombatPlatform systemCombatPlatform);
    /**
     * 修改平台/目标数据
     *@author 徐佩
     *@date 2022/10/9 12:03
     *@param
     *@return java.lang.Integer
    */
    Integer updateByPrimaryKey(SystemCombatPlatform systemCombatPlatform);
    /**
     * 查询平台/目标数据
     *@author 徐佩
     *@date 2022/10/9 12:01
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemCombatPlatform>
    */
    List<SystemCombatPlatform> selectByPrimaryKey(SystemCombatPlatform systemCombatPlatform);
    /**
     * 查询指标配置信息
     *@author 徐佩
     *@date 2022/10/17 15:05
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemCombatPlatform>
    */
    List<SystemCombatPlatform> selectSystemCombatPlatformByNodeKey(SystemCombatPlatform systemCombatPlatform);
    /**
     * 查询是否已配置
     *@author 徐佩
     *@date 2022/11/4 11:55
     *@param
     *@return int
    */
    int selectSystemCombatPlatformCount(SystemCombatPlatform systemCombatPlatform);
}
