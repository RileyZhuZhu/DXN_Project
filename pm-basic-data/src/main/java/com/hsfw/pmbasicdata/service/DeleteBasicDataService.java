package com.hsfw.pmbasicdata.service;

import com.hsfw.dbmodule.entity.base.linetable.propulsion.Datapropulsionperformance;

/**
 * @author 邓康欣
 * @date 20200928
 * @description 针对基础数据的相关删除操作
 * */
public interface DeleteBasicDataService {
    /**
     * @author 邓康欣
     * @date 20200817
     * @description 删除功能，根据表名和guid（卫星轨道还需要componentNumber）删除实体及关联数据
     * @param tableName 表名
     * @param guid 编号
     * @param componentNumber 卫星轨道编号
     * @return 删除操作成功与否
     */
    Boolean delEntityByGuid(String tableName, String guid, Integer componentNumber) throws Exception;
    /**
     * @author 邓康欣
     * @date 20200921
     * @param type 典型数据类型
     * @param id 典型数据的唯一编号
     * @description 根据典型数据类型和编号删除典型数据
     * @return 是否删除成功
     */
    Boolean delTypicalData(String type, Integer id) throws Exception;
    /**
     * 删除推进系统中的性能数据项
     *@author 徐佩
     *@date 2021/6/10 15:33
     *@param
     *@return java.lang.Boolean
    */
    Integer delPropulsionInfo(Datapropulsionperformance datapropulsionperformance);
    /**
     * 删除武器剖面
     *@author 徐佩
     *@date 2022/4/15 11:39
     *@param
     *@return java.lang.Integer
     */
    Boolean delWeaponProfilesInfo(String request);
}
