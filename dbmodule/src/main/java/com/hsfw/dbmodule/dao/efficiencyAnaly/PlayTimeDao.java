package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.PlayTime;

public interface PlayTimeDao {
    /**
     * 查询想定时间
     *@author 徐佩
     *@date 2022/11/1 16:21
     *@param
     *@return java.lang.String
     */
    String selectMaxTime(PlayTime playTime);

    /**
     * 查询是否存在想定时间
     *@author 徐佩
     *@date 2023/1/6 10:59
     *@param
     *@return int
    */
    int selectCount(PlayTime playTime);
}
