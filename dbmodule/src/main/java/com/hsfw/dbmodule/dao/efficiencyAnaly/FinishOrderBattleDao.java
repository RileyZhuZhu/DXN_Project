package com.hsfw.dbmodule.dao.efficiencyAnaly;


import com.hsfw.dbmodule.entity.efficiencyAnaly.InitOrderBattle;
import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.FinishOrderBattle;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FinishOrderBattleDao {
    /**
     * 查询平台被摧毁的数量
     *@author 徐佩
     *@date 2022/10/12 11:51
     *@param
     *@return int
    */
    int selectPlatformDestroyCount(FinishOrderBattle finishOrderBattle);
    /**
     * 推演方死亡数量
     *@author 徐佩
     *@date 2022/10/13 10:23
     *@param
     *@return int
    */
    int selectSideDestroyCount(FinishOrderBattle finishOrderBattle);
    /**
     * 目标方死亡数量
     *@author 徐佩
     *@date 2022/10/13 10:23
     *@param
     *@return int
     */
    int selectTargetDestroyCount(FinishOrderBattle finishOrderBattle);
    /**
     * 敌方被摧毁的平台数量
     *@author 徐佩
     *@date 2022/10/13 11:29
     *@param
     *@return java.lang.Integer
    */
    Integer selectDestroyPlatFormCount(InitOrderBattle initOrderBattle);
}
