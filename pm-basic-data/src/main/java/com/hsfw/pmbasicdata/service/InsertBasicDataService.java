package com.hsfw.pmbasicdata.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * @author 邓康欣
 * @date 20200928
 * @description 针对基础数据的相关增加操作
 * */
public interface InsertBasicDataService {
    /**
     * @author 邓康欣
     * @date 20200813
     * @description 新增功能，根据表名和数据插入数据库
     * @param tableName 表名
     * @param orbitGuid 卫星guid
     * @param orbitId 卫星id
     * @param data 插入的数据
     * @return 插入操作成功与否
     */
    Boolean insertData(String tableName, String orbitGuid, Integer orbitId, String data) throws Exception;
    /**
     * @author 邓康欣
     * @date 20200818
     * @description 复制功能，根据表名把数据插入数据库
     * @param data 复制的数据
     * @param tableName 表名
     * @return 复制操作成功与否
     */
    Boolean copyEntityData(String tableName, String orbitGuid, Integer orbitId, String data,Integer flag) throws Exception;
    /**
     * @author 邓康欣
     * @date 20200921
     * @param type 典型数据类型
     * @param value 新增的典型数据
     * @description 新增典型数据
     * @return 是否新增成功
     */
    Boolean addTypicalData(String type, Double value);
    /**
     * 添加武器剖面信息
     *@author 徐佩
     *@date 2022/4/15 11:21
     *@param
     *@return java.lang.Boolean
     */
    Boolean addWeaponProfiles(String request);

    /**
     * 复制武器剖面
     *@author 徐佩
     *@date 2022/7/7 19:19
     *@param
     *@return java.lang.Boolean
    */
    Boolean copyWeaponProfiles(String request,String guid);

    /**
     * 导入weaponName == null || "".equals(weaponName)数txt
     *@author 徐佩
     *@date 2022/7/12 10:31
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String,Object> importSatelliteFileSingle(String id, String guid, MultipartFile[] txtFile);

    /**
     * 组合导入两行根
     *@author 徐佩
     *@date 2022/7/13 9:53
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String,Object> importSatelliteFile(Integer cover,String guid,MultipartFile[] excelFile,MultipartFile[] txtFile);
    /**
     *校验字段
     *@author 徐佩
     *@date 2022/7/19 14:04
     *@param
     *@return java.lang.String
     */
    String validateImportData(MultipartFile[] excelFile);

    /**
     *添加传感器类型与种类关系
     *@author 徐佩
     *@date 2022/8/4 16:43
     *@param
     *@return boolean
     */
    boolean addSensorTypeAndRoleInfo(String request);
}
