package com.hsfw.dbmodule.dao;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface DataPrivateApplicationDao {
    /**
     * 添加申请表
     *@author 徐佩
     *@date 2022/3/24 10:26
     *@param
     *@return java.lang.Integer
    */
    Integer saveApplyData(Map<String,Object> map);
    /**
     * 撤销申请
     *@author 徐佩
     *@date 2022/3/24 11:39
     *@param
     *@return java.lang.Integer
    */
    Integer updateApplyData(Map<String,Object> map);
    /**
     * 获取当前数据最新数据id
     *@author 徐佩
     *@date 2022/3/24 11:53
     *@param
     *@return java.lang.Integer
    */
    Integer getDataprivateApplicationOfId(Map<String,Object> map);
    /**
     * 获取申请数据
     *@author 徐佩
     *@date 2022/3/24 11:53
     *@param
     *@return java.lang.Integer
     */
    List<Map<String,Object>> selectDataprivateApplicationList(Map<String,Object> map);
    /**
     * 获取申请数据总数
     *@author 徐佩
     *@date 2022/3/24 11:53
     *@param
     *@return java.lang.Integer
     */
    Integer selectDataprivateApplicationListCount(Map<String,Object> map);
}
