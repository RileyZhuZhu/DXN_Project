package com.hsfw.pmbasicdata.service;

import com.hsfw.dbmodule.entity.base.BaseentitydirDo;
import com.hsfw.dbmodule.entity.base.SensorTypeRoleRelationDO;
import com.hsfw.dbmodule.entityext.base.BaseEntitydirExt;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 邓康欣
 * @date 20200928
 * @description 针对基础数据的相关查询操作
 */
public interface GetBasicDataService {
  /**
   * 获取基础数据模块左侧目录树
   * 
   * @author xp
   * @date 2024/12/17 16:51
   * @param treeType
   * @param tableName
   * @param parentId
   * @param startPage
   * @param pagNum
   * @param countryNum
   * @param name
   * @param id
   * @param flag
   * @return java.util.HashMap<java.lang.String,java.lang.Object>
   */
  HashMap<String, Object> getTableInfoListByParentId(String treeType,
      String tableName,
      String parentId,
      int startPage,
      int pagNum,
      String countryNum,
      String name,
      Integer id,
      Integer flag);

  /**
   * 根据表名和guid取实体的总体数据信息及挂载组件的中间信息
   * 
   * @author xp
   * @date 2024/12/17 16:49
   * @param tableName
   * @param guid
   * @param componentNumber
   * @return java.util.List
   */
  List getEntityInfoById(String tableName, String guid, Integer componentNumber);

  /**
   * 获取基础数据中，国家下拉框的数据
   * 
   * @author xp
   * @date 2024/12/17 16:51
   * @return java.util.List<java.util.HashMap<java.lang.String,java.lang.String>>
   */
  List<HashMap<String, String>> getCountryData();

  /**
   * @param tableName dataaircraft-飞机 dataship-水面舰艇 datasubmarine-潜艇
   *                  datafacility-地面兵力与设施 datasatellite-卫星 dataweapon-武器
   *                  datasensor-传感器 datacomm-通信/数据链 datapropulsion-推进系统
   *                  datawarhead-战斗部 datamagazine-弹药库
   *                  dataloadout-挂载方案 datamount -挂架 datasatelliteorbits-卫星轨道
   * @return 新增操作需要的数据
   * @author 邓康欣
   * @date 20200806
   * @description 根据表名获取新增操作需要的数据（含各项数据的默认值）
   */
  List<HashMap<String, Object>> getAddDataByType(String tableName);

  /**
   * @param tableName dataaircraft-飞机 dataship-水面舰艇 datasubmarine-潜艇
   *                  datafacility-地面兵力与设施 datasatellite-卫星 dataweapon-武器
   *                  datasensor-传感器 datacomm-通信/数据链 datapropulsion-推进系统
   *                  datawarhead-战斗部 datamagazine-弹药库
   *                  dataloadout-挂载方案 datamount -挂架 datasatelliteorbits-卫星轨道
   * @return 新增操作需要的数据
   * @author 邓康欣
   * @date 20200807
   * @description 根据表名获取新增操作需要的数据（含各项数据的默认值）
   */
  HashMap<String, Object> getComponentAddData(String tableName, int currentPage, int pageSize,
      String componentName, Integer componentType,
      String componentCapacity, Integer componentId,
      Integer parentdirid, String componentFlag, String createUser,
      String flag);

  /**
   * @param tableName dataaircraft-飞机 dataship-水面舰艇 datasubmarine-潜艇
   *                  datafacility-地面兵力与设施 datasatellite-卫星 dataweapon-武器
   *                  datasensor-传感器 datacomm-通信/数据链 datapropulsion-推进系统
   *                  datawarhead-战斗部 datamagazine-弹药库
   *                  dataloadout-挂载方案 datamount -挂架 datasatelliteorbits-卫星轨道
   * @return 编辑某一条数据展示的数据
   * @author 邓康欣
   * @date 20200813
   * @description 根据表名获取编辑操作需要的数据（含各项数据的默认值）
   */
  List<HashMap<String, Object>> getEditDataByType(String tableName, String guid, Integer componentNumber);

  /**
   * @param tableName 表名
   * @param guid      编号
   * @return 详情数据
   * @author 邓康欣
   * @date 20200819
   * @description 根据表名和guid取组件的详情数据
   */
  HashMap<String, Object> getDetailDataByGuid(String tableName, String guid) throws Exception;

  /**
   * @param type        典型数据类型
   * @param currentPage 当前页
   * @param pageSize    每页记录数
   * @return 类型为HashMap<String , Object>的典型数据
   * @author 邓康欣
   * @date 20200921
   * @description 根据典型数据类型获取典型数据
   */
  HashMap<String, Object> getTypicalData(String type, Integer currentPage, Integer pageSize);

  /**
   * @param typeid 传感器类型编号
   * @return 总体数据列信息和组件信息
   * @author 邓康欣
   * @date 20200922
   * @description 根据传感器类别编号获取总体数据列和组件
   */
  HashMap<String, Object> getSensorAssociateDataByType(Integer typeid);

  /**
   * @param tableName 实体表名
   * @param typeId    实体类型编号
   * @return tacview默认值
   * @author 邓康欣
   * @date 20201125
   * @description 6大实体类型修改，对应的tacview值变动
   */
  String getTacviewDefaultDataByType(String tableName, Integer typeId);

  /**
   * @param entityType
   * @return
   * @author Ly
   * @DATE 2020-12-17
   */
  HashMap<String, Object> getEntityCategoryType(String entityType);

  /**
   * 获取目录树型结构
   *
   * @param baseentitydirDo
   * @return
   * @author Ly
   * @date 2021-05-08
   */
  List<BaseEntitydirExt> findBaseEntityList(BaseentitydirDo baseentitydirDo);

  /**
   * 获取六大实体总数
   * 
   * @author 徐佩
   * @date 2021/12/2 14:43
   * @param
   * @return java.util.Map<java.lang.String,java.lang.Object>
   */
  Map<String, Object> getEntityCount();

  /**
   *
   * @author xp
   * @date 2024/12/17 16:51
   * @param requset
   * @return java.util.Map<java.lang.String,java.lang.Object>
   */
  Map<String, Object> getWeaponProfilesList(String requset);

  /**
   * 根据传感器分类查询传感器种类
   * 
   * @author 徐佩
   * @date 2022/8/4 15:47
   * @param
   * @return java.util.Map<java.lang.String,java.lang.Object>
   */
  List<Map<String, Object>> getSensorRoleList(SensorTypeRoleRelationDO sensorTypeRoleRelationDO);

  /**
   * 查询传感器分类
   * 
   * @author 徐佩
   * @date 2022/8/5 14:43
   * @param
   * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
   */
  List<Map<String, Object>> getSensorTypeInfoList(String sensorTypeName);

  /**
   * 查询传感器种类
   * 
   * @author 徐佩
   * @date 2022/8/5 14:43
   * @param
   * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
   */
  List<Map<String, Object>> getSensorRoleInfoList(String sensorRoleName);

  /**
   * 查询飞机类型
   * 
   * @author 徐佩
   * @date 2022/8/5 14:43
   * @param
   * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
   */
  List<Map<String, Object>> getAircraftTypeInfoList(String aircraftTypeName);

  /**
   * 查询飞机类别
   * 
   * @author 徐佩
   * @date 2022/8/5 14:43
   * @param
   * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
   */
  List<Map<String, Object>> getAircraftCategoryInfoList(String aircraftCategoryName);

  /**
   * 查询水面舰艇类型
   * 
   * @author 徐佩
   * @date 2022/8/5 14:43
   * @param
   * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
   */
  List<Map<String, Object>> getShipTypeInfoList(String shipTypeName);

  /**
   * 查询水面舰艇类别
   * 
   * @author 徐佩
   * @date 2022/8/5 14:43
   * @param
   * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
   */
  List<Map<String, Object>> getShipCategoryInfoList(String shipCategoryName);

  /**
   * 查询潜艇类型
   * 
   * @author 徐佩
   * @date 2022/8/5 14:43
   * @param
   * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
   */
  List<Map<String, Object>> getSubmarineTypeInfoList(String submarineTypeName);

  /**
   * 查询潜艇类别
   * 
   * @author 徐佩
   * @date 2022/8/5 14:43
   * @param
   * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
   */
  List<Map<String, Object>> getSubmarineCategoryInfoList(String submarineCategoryName);

  /**
   * 查询卫星类型
   * 
   * @author 徐佩
   * @date 2022/8/5 14:45
   * @param
   */
  List<Map<String, Object>> getSatelliteTypeInfoList(String satelliteTypeName);

  /**
   * 查询卫星类别
   * 
   * @author 徐佩
   * @date 2022/8/5 14:46
   * @param
   */
  List<Map<String, Object>> getSatelliteCategoryInfoList(String satelliteCategoryName);

  /**
   * 查询卫星类型
   * 
   * @author 徐佩
   * @date 2022/8/5 14:45
   * @param
   */
  List<Map<String, Object>> getFacilityTypeInfoList(String facilityTypeName);

  /**
   * 查询卫星类别
   * 
   * @author 徐佩
   * @date 2022/8/5 14:46
   * @param
   */
  List<Map<String, Object>> getFacilityCategoryInfoList(String facilityCategoryName);

  /**
   * 查询军标
   * 
   * @author 徐佩
   * @date 2022/12/26 15:03
   * @param
   * @return java.util.List<java.lang.Object>
   */
  List<Object> getArmyIconImageByIconType(String IconType);

  /**
   * 查询燃油信息
   * 
   * @author xupei
   * @date 2024/3/21 16:37
   * @param
   * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
   */
  Map<String, Object> getFuelList(String request);

  /**
   * 添加燃油信息
   * 
   * @author xupei
   * @date 2024/3/21 16:50
   * @param
   * @return int
   */
  boolean addFuelInfo(String request);


}
