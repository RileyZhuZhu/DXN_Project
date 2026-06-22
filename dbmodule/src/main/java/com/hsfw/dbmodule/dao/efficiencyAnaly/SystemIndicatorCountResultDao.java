package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorCountResult;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SystemIndicatorCountResultDao {
    /**
     * 查询单指标计算结果
     *@author 徐佩
     *@date 2022/10/9 12:01
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorCountResult>
     */
    List<SystemIndicatorCountResult> selectByPrimaryKey(SystemIndicatorCountResult systemIndicatorCountResult);

    /**
     *新增单指标计算结果
     *@author 徐佩
     *@date 2022/10/11 11:29
     *@param
     *@return int
    */
    int insert(SystemIndicatorCountResult systemIndicatorCountResult);
    /**
     *查询指标计算结果
     *@author 徐佩
     *@date 2022/10/11 11:29
     *@param
     *@return int
     */
    SystemIndicatorCountResult selectSingleIndicatorResultByParams(SystemIndicatorCountResult systemIndicatorCountResult);
    /**
     * 删除单指标计算列表
     *@author 徐佩
     *@date 2022/10/17 10:31
     *@param
     *@return int
    */
    int deleteSystemIndicatorCountResultformById(SystemIndicatorCountResult systemIndicatorCountResult);
}
