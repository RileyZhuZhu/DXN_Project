package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.DecoyTowed;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DecoyTowedDao {

    /**
     * 查询诱饵价值
     *@author 徐佩
     *@date 2022/10/27 10:34
     *@param
     *@return java.lang.String
     */
    String selectDecoyTowedInfo(DecoyTowed decoyTowed);
    /**
     * 查询诱饵数量
     *@author 徐佩
     *@date 2022/10/27 15:24
     *@param
     *@return int
    */
    int selectDecoyTowedCount(DecoyTowed decoyTowed);
}
