package com.hsfw.pmbasicdata.service;

/**
 * @author 邓康欣
 * @date 20200928
 * @description 针对基础数据的相关编辑更新操作
 * */
public interface UpdateBasicDataService {
    /**
     * @author 邓康欣
     * @date 20200817
     * @description 更新功能，根据表名和数据插入数据库
     * @param tableName 表名
     * @param guid 实体guid
     * @param id 实体id
     * @param data 更新的数据
     * @return 更新操作成功与否
     */
    Boolean updateDataByGuid(String tableName, String guid, Integer id, Integer orbitNumber, String data) throws Exception;
    /**
     * @author 邓康欣
     * @date 20200921
     * @param type 典型数据类型
     * @param id 编辑的典型数据编号
     * @param value 编辑的典型数据
     * @description 编辑典型数据
     * @return 是否编辑成功
     */
    Boolean editTypicalData(String type, Integer id, Double value);
    /**
     * 修改武器剖面
     *@author 徐佩
     *@date 2022/4/15 11:48
     *@param
     *@return java.lang.Boolean
     */
    Boolean editWeaponProfiles(String request);
    /**
     * 修改导引头信息
     *@author 徐佩
     *@date 2022/4/15 11:48
     *@param
     *@return java.lang.Boolean
     */
    Boolean editSeekerInfo(String request);
}
