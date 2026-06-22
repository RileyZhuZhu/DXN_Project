package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.UnitPositions;

public interface UnitPositionsDao {
    /**
     * 查询想定时间
     *@author 徐佩
     *@date 2022/11/1 16:21
     *@param
     *@return java.lang.String
    */
    String selectMaxTime(UnitPositions unitPositions);
    /**
     * 是否有數據
     *@author 徐佩
     *@date 2022/11/1 16:21
     *@param
     *@return java.lang.String
     */
    int selectCount(UnitPositions unitPositions);
}
