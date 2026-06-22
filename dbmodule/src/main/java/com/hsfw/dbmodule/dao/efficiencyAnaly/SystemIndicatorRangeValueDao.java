package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorRangeValue;

import java.util.List;

public interface SystemIndicatorRangeValueDao {
    /**
     * 新增
     *@author 徐佩
     *@date 2022/12/29 17:06
     *@param
     *@return int
     */
    int insert(SystemIndicatorRangeValue systemIndicatorRangeValue);

    /**
     * 查询
     *@author 徐佩
     *@date 2022/12/29 17:07
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorRangeValue>
     */
    List<SystemIndicatorRangeValue> selectByPrimaryKey(SystemIndicatorRangeValue systemIndicatorRangeValue);

    /**
     *修改
     *@author 徐佩
     *@date 2022/12/29 17:07
     *@param
     *@return int
     */
    int update(SystemIndicatorRangeValue systemIndicatorRangeValue);

}
