package com.hsfw.dbmodule.dao;

import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

@Mapper
public interface DataProcessDao {
    /**
     * 流程表
     *@author 徐佩
     *@date 2022/3/24 10:27
     *@param
     *@return java.lang.Integer
    */
    Integer saveProcessData(Map<String,Object> map);

    /**
     * 更新流程状态
     *@author 徐佩
     *@date 2022/3/24 11:39
     *@param
     *@return java.lang.Integer
    */
    Integer updateProcessData(Map<String,Object> map);
    /**
     * 查询流程信息表
     *@author 徐佩
     *@date 2022/3/24 11:39
     *@param
     *@return java.lang.Integer
     */
    Map<String,Object> getDataDrocessInfo(Map<String,Object> map);
}
