package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemBayesResult;

import java.util.List;

public interface SystemBayesResultDao {

    /**
     * 插入贝叶斯计算结果表
     *@author 徐佩
     *@date 2022/10/24 15:26
     *@param
     *@return java.lang.Integer
     */
    Integer insert(SystemBayesResult systemBayesResult);
    /**
     * 查询计算结果列表
     *@author 徐佩
     *@date 2022/10/24 16:54
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemBayesResult>
    */
    List<SystemBayesResult> selectByPrimaryKey(SystemBayesResult systemBayesResult);
    /**
     * 查询最大因素
     *@author 徐佩
     *@date 2022/10/24 16:55
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemBayesResult>
    */
    List<SystemBayesResult> selectMaxProbabilityInfo(SystemBayesResult systemBayesResult);

    List<SystemBayesResult> selectCount(SystemBayesResult systemBayesResult);

    int updateByPrimaryKey(SystemBayesResult systemBayesResult);
}
