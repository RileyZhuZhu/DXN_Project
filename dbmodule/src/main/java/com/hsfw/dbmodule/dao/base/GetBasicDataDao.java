package com.hsfw.dbmodule.dao.base;

import com.hsfw.dbmodule.entity.base.IconsetinfoDO;
import com.hsfw.dbmodule.entity.base.ImageDO;
import com.hsfw.dbmodule.entity.base.linetable.ship.Datashipsignatures;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 秦永辉
 * @date 2020/4/9
 */
@Mapper
@Repository
public interface GetBasicDataDao {
    /**
     * 根据节点ID获取基础树形菜单数据
     *
     * @param nodeId 节点ID
     * @return 包含基础树形菜单数据的列表
     */
    List<HashMap<String, Object>> getBaseTreeMenuByNodeId(@Param("nodeId") String nodeId);

    /**
     * 根据节点ID获取基础树形菜单数据（方法1）
     *
     * @param nodeId 节点ID
     * @return 包含基础树形菜单数据的列表
     */
    List<HashMap<String, Object>> getBaseTreeMenuByNodeId1(@Param("nodeId") String nodeId);

    /**
     * 根据节点ID获取轨道树形菜单数据
     *
     * @param nodeId 节点ID
     * @return 包含轨道树形菜单数据的列表
     */
    List<HashMap<String, Object>> getOrbitTreeMenuByNodeId(@Param("nodeId") String nodeId);

    /**
     * 获取飞机表数据
     *
     * @param parentId   父级ID
     * @param startNum   起始编号
     * @param pageNum    每页的数量
     * @param countryNum 国家编号
     * @param name       名称
     * @param id         ID
     * @param userId     用户ID
     * @param flag       标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getAircraftTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("countryNum") String countryNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取飞机表数据
     *
     * @param parentId         父级ID
     * @param countryNums      国家编号
     * @param startTime        开始时间
     * @param endTime          结束时间
     * @param operatorServices 服务类型列表
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getAircraftTableInfoAll(@Param("parentId") String parentId,
            @Param("startTime") Integer startTime,
            @Param("endTime") Integer endTime,
            @Param("countryNums") String countryNums,
            @Param("operatorServices") String operatorServices);

    /**
     * 获取舰船表数据
     *
     * @param parentId   父级ID
     * @param startNum   起始编号
     * @param pageNum    每页的数量
     * @param countryNum 国家编号
     * @param name       名称
     * @param id         ID
     * @param userId     用户ID
     * @param flag       标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getShipTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("countryNum") String countryNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取舰船表数据
     *
     * @param parentId         父级ID
     * @param countryNums      国家编号
     * @param startTime        开始时间
     * @param endTime          结束时间
     * @param operatorServices 服务类型列表
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getShipTableInfoAll(@Param("parentId") String parentId,
            @Param("startTime") Integer startTime,
            @Param("endTime") Integer endTime,
            @Param("countryNums") String countryNums,
            @Param("operatorServices") String operatorServices);

    /**
     * 获取潜艇表数据
     *
     * @param parentId   父级ID
     * @param startNum   起始编号
     * @param pageNum    每页的数量
     * @param countryNum 国家编号
     * @param name       名称
     * @param id         ID
     * @param userId     用户ID
     * @param flag       标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getSubmarineTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("countryNum") String countryNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取潜艇表数据
     *
     * @param parentId         父级ID
     * @param countryNums      国家编号
     * @param startTime        开始时间
     * @param endTime          结束时间
     * @param operatorServices 服务类型列表
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getSubmarineTableInfoAll(@Param("parentId") String parentId,
            @Param("startTime") Integer startTime,
            @Param("endTime") Integer endTime,
            @Param("countryNums") String countryNums,
            @Param("operatorServices") String operatorServices);

    /**
     * 获取地面设施数据表
     *
     * @param parentId   父级ID
     * @param startNum   起始编号
     * @param pageNum    每页的数量
     * @param countryNum 国家编号
     * @param name       名称
     * @param id         ID
     * @param userId     用户ID
     * @param flag       标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getFacilityTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("countryNum") String countryNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

/**
     * 获取地面设施数据表
     *
     * @param parentId         父级ID
     * @param countryNums      国家编号
     * @param startTime        开始时间
     * @param endTime          结束时间
     * @param operatorServices 服务类型列表
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getFacilityTableInfoAll(@Param("parentId") String parentId,
            @Param("startTime") Integer startTime,
            @Param("endTime") Integer endTime,
            @Param("countryNums") String countryNums,
            @Param("operatorServices") String operatorServices);
            
    /**
     * 获取武器表数据
     *
     * @param parentId   父级ID
     * @param startNum   起始编号
     * @param pageNum    每页的数量
     * @param countryNum 国家编号
     * @param name       名称
     * @param id         ID
     * @param userId     用户ID
     * @param flag       标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getWeaponTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("countryNum") String countryNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

            /**
     * 获取武器表数据
     *
     * @param parentId         父级ID
     * @param countryNums      国家编号
     * @param startTime        开始时间
     * @param endTime          结束时间
     * @param operatorServices 服务类型列表
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getWeaponTableInfoAll(@Param("parentId") String parentId,
            @Param("startTime") Integer startTime,
            @Param("endTime") Integer endTime,
            @Param("countryNums") List<String> countryNums,
            @Param("operatorServices") String operatorServices);
            
    /**
     * 获取卫星表数据
     *
     * @param parentId   父级ID
     * @param startNum   起始编号
     * @param pageNum    每页的数量
     * @param countryNum 国家编号
     * @param name       名称
     * @param id         ID
     * @param userId     用户ID
     * @param flag       标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getSatelliteTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("countryNum") String countryNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

/**
     * 获取卫星表数据
     *
     * @param parentId         父级ID
     * @param countryNums      国家编号
     * @param startTime        开始时间
     * @param endTime          结束时间
     * @param operatorServices 服务类型列表
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getSatelliteTableInfoAll(@Param("parentId") String parentId,
            @Param("startTime") Integer startTime,
            @Param("endTime") Integer endTime,
            @Param("countryNums") String countryNums,
            @Param("operatorServices") String operatorServices);

    /**
     * 获取传感器表数据
     *
     * @param parentId 父级ID
     * @param startNum 起始编号
     * @param pageNum  每页的数量
     * @param name     名称
     * @param id       ID
     * @param userId   用户ID
     * @param flag     标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getSensorTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取通信数据量表数据
     *
     * @param parentId 父级ID
     * @param startNum 起始编号
     * @param pageNum  每页的数量
     * @param name     名称
     * @param id       ID
     * @param userId   用户ID
     * @param flag     标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getCommTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取推进系统表数据
     *
     * @param parentId 父级ID
     * @param startNum 起始编号
     * @param pageNum  每页的数量
     * @param name     名称
     * @param id       ID
     * @param userId   用户ID
     * @param flag     标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getPropulsionTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取武器头表数据
     *
     * @param parentId 父级ID
     * @param startNum 起始编号
     * @param pageNum  每页的数量
     * @param name     名称
     * @param id       ID
     * @param userId   用户ID
     * @param flag     标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getWarheadTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取弹药库表数据
     *
     * @param parentId 父级ID
     * @param startNum 起始编号
     * @param pageNum  每页的数量
     * @param name     名称
     * @param id       ID
     * @param userId   用户ID
     * @param flag     标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getMagazineTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取挂载表数据
     *
     * @param parentId 父级ID
     * @param startNum 起始编号
     * @param pageNum  每页的数量
     * @param name     名称
     * @param id       ID
     * @param userId   用户ID
     * @param flag     标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getLoadoutTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取挂架表数据
     *
     * @param parentId 父级ID
     * @param startNum 起始编号
     * @param pageNum  每页的数量
     * @param name     名称
     * @param id       ID
     * @param userId   用户ID
     * @param flag     标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getMountTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取卫星轨道表数据
     *
     * @param parentId   父级ID
     * @param startNum   起始编号
     * @param pageNum    每页的数量
     * @param countryNum 国家编号
     * @param name       名称
     * @param id         ID
     * @param userId     用户ID
     * @param flag       标志
     * @return 一个包含多个记录的列表，每个记录是一个 HashMap
     */
    List<HashMap<String, Object>> getSatelliteorbitTable(@Param("parentId") String parentId,
            @Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("countryNum") String countryNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * @author 邓康欣
     * @date 20200904
     * @description 获取任务剖面的表格数据
     * @param startNum 当前页
     * @param pageNum  每页记录数
     * @return 返回类型为List<HashMap<String, Object>>的任务剖面数据
     */
    List<HashMap<String, Object>> getMissionProfileTable(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 任务剖面
     * 
     * @author xp
     * @date 2024/12/19 10:13
     * @param startNum
     * @param pageNum
     * @param name
     * @param id
     * @param userId
     * @param flag
     * @return java.util.List<java.util.HashMap<java.lang.String,java.lang.Object>>
     */
    List<HashMap<String, Object>> getMissionProfileTable1(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * 获取实体表的记录数量
     *
     * @param parentId   父级ID
     * @param tableName  表名
     * @param countryNum 国家编号
     * @param name       名称
     * @param id         ID
     * @param userId     用户ID
     * @param flag       标志
     * @return 实体表的记录数量
     */
    Integer getEntityTableNum(@Param("parentId") String parentId, @Param("tableName") String tableName,
            @Param("countryNum") String countryNum, @Param("name") String name,
            @Param("id") Integer id, @Param("userId") String userId, @Param("flag") Integer flag);

    /**
     * 获取组件表的记录数量
     *
     * @param parentId  父级ID
     * @param tableName 表名
     * @param name      名称
     * @param id        ID
     * @param userId    用户ID
     * @param flag      标志
     * @return 组件表的记录数量
     */
    Integer getComponentTableNum(@Param("parentId") String parentId, @Param("tableName") String tableName,
            @Param("name") String name, @Param("id") Integer id, @Param("userId") String userId,
            @Param("flag") Integer flag);

    /**
     * 获取武器表的记录数量
     *
     * @param parentId   父级ID
     * @param tableName  表名
     * @param countryNum 国家编号
     * @param name       名称
     * @param id         ID
     * @param userId     用户ID
     * @param flag       标志
     * @return 武器表的记录数量
     */
    Integer getWeaponTableNum(@Param("parentId") String parentId, @Param("tableName") String tableName,
            @Param("countryNum") String countryNum, @Param("name") String name,
            @Param("id") Integer id, @Param("userId") String userId, @Param("flag") Integer flag);

    /**
     * 获取卫星轨道表的特定信息
     *
     * @param parentId   父级ID
     * @param tableName  表名
     * @param countryNum 国家编号
     * @param name       名称
     * @param id         ID
     * @param userId     用户ID
     * @param flag       标志
     * @return 卫星轨道表的特定信息
     */
    String getSatelliteorbitTableNum(@Param("parentId") String parentId, @Param("tableName") String tableName,
            @Param("countryNum") String countryNum, @Param("name") String name,
            @Param("id") Integer id, @Param("userId") String userId, @Param("flag") Integer flag);

    /**
     * @author 邓康欣
     * @date 20200904
     * @description 获取任务剖面的数据总记录数
     * @param tableName 表名
     * @return 返回类型为Integer的总记录数
     */
    Integer getMissionProfileTableNum(@Param("tableName") String tableName,
            @Param("name") String name,
            @Param("id") Integer id, @Param("userId") String userId, @Param("flag") Integer flag);

    /**
     * 任务剖面
     * 
     * @author xp
     * @date 2024/12/19 10:15
     * @param tableName
     * @param name
     * @param id
     * @param userId
     * @param flag
     * @return java.lang.Integer
     */
    Integer getMissionProfileTableNum1(@Param("tableName") String tableName,
            @Param("name") String name,
            @Param("id") Integer id, @Param("userId") String userId, @Param("flag") String flag);

    // 武器设置导引头
    List<HashMap<String, String>> getWeaponSensorComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取武器国家名称列表
     *
     * @param operatorCountrys 操作国家列表，多个国家用逗号分隔
     * @return 包含武器国家名称的字符串数组
     */
    String[] getWeaponCountryNames(@Param("operatorCountrys") String operatorCountrys);

    /**
     * 根据父级ID列表获取子ID列表
     *
     * @param parentId 父级ID列表，多个ID用逗号分隔
     * @param userId   用户ID
     * @return 包含子ID的字符串列表
     */
    List<String> getChildIdListByParentIdList(@Param("parentIdList") String parentId, @Param("userId") String userId);

    /**
     * 根据父级ID列表获取子ID列表（方法1）
     *
     * @param parentId 父级ID列表，多个ID用逗号分隔
     * @param userId   用户ID
     * @return 包含子ID的字符串列表
     */
    List<String> getChildIdListByParentIdList1(@Param("parentIdList") String parentId, @Param("userId") String userId);

    /**
     * 根据传感器类型ID获取传感器类型名称
     *
     * @param sensorTypeId 传感器类型ID
     * @return 包含传感器类型名称的映射
     */
    Map<String, Object> getSensorTypeNameById(@Param("sensorTypeId") Integer sensorTypeId);

    /**
     * 根据传感器类型名称获取传感器类型ID
     *
     * @param sensorTypeName 传感器类型名称
     * @return 包含传感器类型ID的映射
     */
    Map<String, Object> getSensorTypeByName(@Param("sensorTypeName") String sensorTypeName);

    /**
     * 根据表名和GUID获取实体图像
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @return 实体图像对象
     */
    Object getEntityImage(@Param("tableName") String tableName, @Param("guid") String guid);

    /**
     * 根据图标类型获取图标图像
     *
     * @param iconType 图标类型
     * @return 图标图像对象
     */
    Object getIconImageByIcontype(@Param("iconType") String iconType);

    /**
     * 根据图标类型获取图标图像（方法1）
     *
     * @param iconType 图标类型
     * @return 图标图像对象
     */
    ImageDO getIconImageByIcontype1(@Param("iconType") String iconType);

    /**
     * 根据表名和GUID获取实体图像（方法1）
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 实体图像对象
     */
    ImageDO getEntityImage1(@Param("tableName") String tableName, @Param("guid") String guid,
            @Param("userId") String userId);

    /**
     * 获取飞机的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含飞机总体数据的 HashMap
     */
    HashMap<String, String> getAircraftOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取舰船的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含舰船总体数据的 HashMap
     */
    HashMap<String, String> getShipOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取潜艇的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含潜艇总体数据的 HashMap
     */
    HashMap<String, String> getSubmarineOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取设施的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含设施总体数据的 HashMap
     */
    HashMap<String, String> getFacilityOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取卫星的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含卫星总体数据的 HashMap
     */
    HashMap<String, String> getSatelliteOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取武器的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含武器总体数据的 HashMap
     */
    HashMap<String, String> getWeaponOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取传感器的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含传感器总体数据的 HashMap
     */
    HashMap<String, String> getSensorOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取通信系统的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含通信系统总体数据的 HashMap
     */
    HashMap<String, String> getCommOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取推进系统的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含推进系统总体数据的 HashMap
     */
    HashMap<String, String> getPropulsionOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取弹头的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含弹头总体数据的 HashMap
     */
    HashMap<String, String> getWarheadOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取弹药库的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含弹药库总体数据的 HashMap
     */
    HashMap<String, String> getMagazineOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取挂载的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含挂载总体数据的 HashMap
     */
    HashMap<String, String> getLoadoutOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取挂架的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含安装总体数据的 HashMap
     */
    HashMap<String, String> getMountOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取燃料的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含燃料总体数据的 HashMap
     */
    HashMap<String, String> getFuelOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取飞机设施的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含飞机设施总体数据的 HashMap
     */
    HashMap<String, String> getAircraftFacilitiesOverallData(@Param("guid") String guid,
            @Param("userId") String userId);

    /**
     * 获取停靠设施的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含对接设施总体数据的 HashMap
     */
    HashMap<String, String> getDockingFacilitiesOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取武器记录的总体数据
     *
     * @param guid   唯一标识符
     * @param userId 用户ID
     * @return 包含武器记录总体数据的 HashMap
     */
    HashMap<String, String> getWeaponRecordOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取卫星轨道的总体数据
     *
     * @param guid            唯一标识符
     * @param componentNumber 组件编号
     * @param userId          用户ID
     * @return 包含卫星轨道总体数据的 HashMap
     */
    HashMap<String, String> getSatelliteorbitsOverallData(@Param("guid") String guid,
            @Param("componentNumber") Integer componentNumber, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200904
     * @description 获取任务剖面的总体查看数据
     * @param guid 任务剖面的guid编号
     * @return 返回类型为HashMap<String, String>>的任务剖面的总体查看数据
     */
    HashMap<String, String> getMissionProfileOverallData(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取传感器组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含传感器组件数据的列表
     */
    List<HashMap<String, String>> getSensorComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取目标指示器组件数据（武器）
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含定向器组件数据的列表
     */
    List<HashMap<String, String>> getDirectorComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取通信数据链组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含通信系统组件数据的列表
     */
    List<HashMap<String, String>> getCommComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取挂架组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含安装组件数据的列表
     */
    List<HashMap<String, String>> getMountComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取挂载组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含挂载组件数据的列表
     */
    List<HashMap<String, String>> getLoadoutComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取信号特征组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含签名组件数据的列表
     */
    List<HashMap<String, String>> getSignatureComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取武器信号特征组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含武器签名组件数据的列表
     */
    List<HashMap<String, String>> getWeaponsignatureComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取属性组件数据
     *
     * @param tableName     表名
     * @param enumTableName 枚举表名
     * @param guid          唯一标识符
     * @param userId        用户ID
     * @return 包含编码组件数据的列表
     */
    List<HashMap<String, String>> getCodeComponentDataByGuid(@Param("tableName") String tableName,
            @Param("enumTableName") String enumTableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取推进系统组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含推进系统组件数据的列表
     */
    List<HashMap<String, String>> getPropulsionComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取燃油组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含燃料组件数据的列表
     */
    List<HashMap<String, String>> getFuelComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取飞机设施组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含飞机设施组件数据的列表
     */
    List<HashMap<String, String>> getAircraftFacilitiesComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取弹药库组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含弹药库组件数据的列表
     */
    List<HashMap<String, String>> getMagazineComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取战斗部组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含弹头组件数据的列表
     */
    List<HashMap<String, String>> getWarheadComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取目标指示器组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含目标组件数据的列表
     */
    List<HashMap<String, String>> getTargetComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取停靠设施组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含对接设施组件数据的列表
     */
    List<HashMap<String, String>> getDockingFacilitiesComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取战斗部组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含WRA组件数据的列表
     */
    List<HashMap<String, String>> getWraComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 武器毁伤能力
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @return 包含武器损伤能力组件数据的列表
     */
    List<HashMap<String, String>> getWeapondamageabilityComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid);

    /**
     * 获取传感器能力组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含传感器能力组件数据的列表
     */
    List<HashMap<String, String>> getSensorCapabilityComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20210208
     * @description 根据guid获取假目标设置数据
     * @param guid 传感器guid
     * @return 假目标设置数据
     */
    HashMap<String, String> getFakeTargetDataByGuid(@Param("guid") String guid);

    /**
     * 获取通信能力组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @return 包含通信能力组件数据的列表
     */
    List<HashMap<String, String>> getCommCapabilityComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid);

    /**
     * 获取频率照射组件数据
     * 雷达照射频率、搜索和跟踪频率
     * 
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含频率照射组件数据的列表
     */
    List<HashMap<String, String>> getFrequencyIlluminateComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取传感器组组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含传感器组组件数据的列表
     */
    List<HashMap<String, String>> getSensorGroupComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取电子侦察能力组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含电子侦察能力组件数据的列表
     */
    List<HashMap<String, String>> getElectReconAbilityComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取探测能力组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含探测能力组件数据的列表
     */
    List<HashMap<String, String>> getDetectAbilityComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取雷达辐射特征组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含雷达辐射特征组件数据的列表
     */
    List<HashMap<String, String>> getRadarradiatefeatureComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取通信数据链的辐射特征组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含通信辐射特征组件数据的列表
     */
    List<HashMap<String, String>> getCommradiatefeatureComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取性能组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含性能组件数据的列表
     */
    List<HashMap<String, String>> getPerformanceComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取挂载武器组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含挂载武器组件数据的列表
     */
    List<HashMap<String, String>> getLoadoutweaponComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 获取武器组件数据
     *
     * @param tableName 表名
     * @param guid      唯一标识符
     * @param userId    用户ID
     * @return 包含武器组件数据的列表
     */
    List<HashMap<String, String>> getWeaponComponentDataByGuid(@Param("tableName") String tableName,
            @Param("guid") String guid, @Param("userId") String userId);

    /**
     * 武器剖面表
     * 
     * @author 徐佩
     * @date 2022/4/18 15:03
     * @param
     * @return java.util.List<java.util.HashMap<java.lang.String,java.lang.String>>
     */
    List<HashMap<String, String>> getWeaponprofileDataByGuid(@Param("guid") String guid);

    /**
     * 国家数据
     * 
     * @author xp
     * @date 2024/12/19 10:44
     * @return java.util.List<java.util.HashMap<java.lang.String,java.lang.String>>
     */
    List<HashMap<String, String>> getCountryData();

    /**
     * 目录树
     * 
     * @author xp
     * @date 2024/12/19 10:45
     * @param id
     * @return java.lang.String
     */
    String getTreeNameById(Integer id);

    /**
     * 枚举值
     * 
     * @author xp
     * @date 2024/12/19 10:45
     * @param tablename
     * @param relatedfield
     * @param showfield
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String, Object>> getEnumData(@Param("tablename") String tablename,
            @Param("relatedfield") String relatedfield,
            @Param("showfield") String showfield);

    /**
     * 枚举值 方法1
     * 
     * @author xp
     * @date 2024/12/19 10:45
     * @param tablename
     * @param relatedfield
     * @param showfield
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String, Object>> getEnumData1(@Param("tablename") String tablename,
            @Param("relatedfield") String relatedfield,
            @Param("showfield") String showfield,
            @Param("userId") String userId);

    /**
     * 组件数量
     * 
     * @author xp
     * @date 2024/12/19 10:48
     * @param tableName
     * @param name
     * @param id
     * @param type
     * @param parentdirid
     * @param userId
     * @param flag
     * @return int
     */
    int getCommonTableCount(@Param("tableName") String tableName,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("type") String type,
            @Param("parentdirid") Integer parentdirid,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * 组件数量
     * 
     * @author xp
     * @date 2024/12/19 10:48
     * @param tableName
     * @param name
     * @param id
     * @param type
     * @param parentdirid
     * @param userId
     * @param flag
     * @return int
     */
    int getCommonTableCount1(@Param("tableName") String tableName,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("type") String type,
            @Param("parentdirid") Integer parentdirid);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取传感器组件分页查询数据
     * @param startNum 当前页
     * @param pageNum  每页记录数
     * @param name     搜索的组件名称
     * @param type     类型，不查询该类型的数据，解决子母循环问题2020-12-09 Ly
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getSensorComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("type") String type,
            @Param("parentdirid") Integer parentdirid,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取挂架组件分页查询数据
     * @param startNum 当前页
     * @param pageNum  每页记录数
     * @param name     搜索的组件名称
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getMountComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("parentdirid") Integer parentdirid,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取挂载方案组件分页查询数据
     * @param startNum 当前页
     * @param pageNum  每页记录数
     * @param name     搜索的组件名称
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getLoadoutComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("parentdirid") Integer parentdirid,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取通信数据链组件分页查询数据
     * @param startNum 当前页
     * @param pageNum  每页记录数
     * @param name     搜索的组件名称
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getCommComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("parentdirid") Integer parentdirid,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取推进系统组件分页查询数据
     * @param startNum 当前页
     * @param pageNum  每页记录数
     * @param name     搜索的组件名称
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getPropulsionComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("parentdirid") Integer parentdirid,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取战斗部组件分页查询数据
     * @param startNum 当前页
     * @param pageNum  每页记录数
     * @param name     搜索的组件名称
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getWarheadComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("parentdirid") Integer parentdirid,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取弹药库组件分页查询数据
     * @param startNum 当前页
     * @param pageNum  每页记录数
     * @param name     搜索的组件名称
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getMagazineComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取武器/弹药库武器组件分页查询数据
     * @param startNum 当前页
     * @param pageNum  每页记录数
     * @param name     搜索的组件名称
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getWeaponComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("name") String name,
            @Param("id") Integer id,
            @Param("parentdirid") Integer parentdirid,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取燃油组件分页查询数据
     * @param startNum      当前页
     * @param pageNum       每页记录数
     * @param componentType 搜索的组件类型
     * @param capacityMin   容量最小值
     * @param capacityMax   容量最大值
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getFuelComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("componentType") Integer componentType,
            @Param("capacityMin") Integer capacityMin,
            @Param("capacityMax") Integer capacityMax,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取燃油组件查询总记录数
     * @param componentType 搜索的组件类型
     * @param capacityMin   容量最小值
     * @param capacityMax   容量最大值
     * @return 返回类型为int的总记录数
     */
    int getFuelComponentCount(@Param("componentType") Integer componentType,
            @Param("capacityMin") Integer capacityMin,
            @Param("capacityMax") Integer capacityMax,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取航空保障设施组件分页查询数据
     * @param startNum      当前页
     * @param pageNum       每页记录数
     * @param componentType 搜索的组件类型
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getAircraftFacilitiesComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("componentType") Integer componentType,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取停靠设施组件分页查询数据
     * @param startNum      当前页
     * @param pageNum       每页记录数
     * @param componentType 搜索的组件类型
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<HashMap<String, Object>> getDockingFacilitiesComponentData(@Param("startNum") int startNum,
            @Param("pageNum") int pageNum,
            @Param("componentType") Integer componentType,
            @Param("userId") String userId,
            @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200812
     * @description 获取设施（航空/停靠）组件分页查询数据
     * @param tableName     表名
     * @param componentType 搜索的组件类型
     * @return 返回类型为int的总记录数
     */
    int getFacilitiesComponentCount(@Param("tableName") String tableName, @Param("componentType") Integer componentType,
            @Param("userId") String userId, @Param("flag") String flag);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取飞机总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getAircraftOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取水面舰艇总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getShipOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取潜艇总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getSubmarineOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取地面兵力与设施总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getFacilityOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取卫星总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getSatelliteOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取武器总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getWeaponOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取传感器总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getSensorOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取通信数据链总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getCommOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取推进系统总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getPropulsionOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取战斗部总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getWarheadOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取弹药库总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getMagazineOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取挂载方案总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getLoadoutOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取挂架总体数据的编辑数据
     * @param guid 主键编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getMountOverallDataForEdit(@Param("guid") String guid, @Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20200813
     * @description 获取卫星轨道总体数据的编辑数据
     * @param guid            卫星编号
     * @param componentNumber 轨道编号
     * @return 返回类型为HashMap<String, String>的编辑数据
     */
    HashMap<String, String> getSatelliteorbitsOverallDataForEdit(@Param("guid") String guid,
            @Param("componentNumber") Integer componentNumber);

    /**
     * @author 邓康欣
     * @date 20200814
     * @description 根据guid获取关系表中最大componentNumber
     * @param tableName 关系表表名
     * @param guid      主键编号
     * @return 返回类型为int的最大ComponentNumber值
     */
    Integer getMaxComponentNumber(@Param("tableName") String tableName, @Param("guid") String guid);

    /**
     * @author 邓康欣
     * @date 20200819
     * @description 根据表名取表中所有列的注释，用于前台显示
     * @param tableName 表名
     * @return 返回类型为List<HashMap<String, String>>的表格列注释数据
     */
    List<HashMap<String, String>> getOverallColumnTip(@Param("tableName") String tableName);

    /**
     * @author 邓康欣
     * @date 20200825
     * @description 根据父节点的id取EntityType和最大OrderNum值
     * @param parentId 父节点的id
     * @return 返回类型为HashMap<String, String>的数据
     */
    HashMap<String, Object> getBaseDirDataById(@Param("parentId") Integer parentId);

    /**
     * @author 邓康欣
     * @date 20200825
     * @description 根据节点的id取树节点的类型、最大orderNum值
     * @param id 节点的id
     * @return 返回类型为HashMap<String, String>的数据
     */
    HashMap<String, String> getBaseTreeDataById(@Param("id") Integer id);

    /**
     * @author 邓康欣
     * @date 20200827
     * @description 获取军标类别数据组装成前台树结构
     * @return 类型为List<HashMap<String, String>>的军标类别数据
     */
    List<HashMap<String, String>> getIconCategory();

    /**
     * @author 邓康欣
     * @date 20200827
     * @param type 军标分类
     * @description 根据军标分类获取该分类下所有军标信息
     * @return 类型为List<HashMap<String, Object>>的军标数据
     */
    List<IconsetinfoDO> getIconDataByType(@Param("type") String type);

    /**
     * @author 邓康欣
     * @date 20200828
     * @param iconType 军标编号
     * @description 根据军标编号判断表中是否存在该军标编号
     * @return 类型为int的军标个数
     */
    int getIcontypeIsExist(@Param("iconType") String iconType);

    /**
     * @author 邓康欣
     * @date 20200825
     * @description 根据节点的id取树节点的所有信息
     * @param id 节点的id
     * @return 返回类型为HashMap<String, String>的数据
     */
    Map<String, Object> getOneTreeDataById(@Param("id") Integer id);

    /**
     * @author 邓康欣
     * @date 20200905
     * @description 获取任务剖面的枚举数据
     * @return 返回类型为List<Map<String, Object>>的任务剖面的枚举数据
     */
    List<Map<String, Object>> getMissionProfileEnumData();

    /**
     * @author 邓康欣
     * @date 20200903
     * @description 根据表名取表中最大id值
     * @param tableName 表名
     * @return 表中最大id值
     */
    Integer getMaxId(@Param("tableName") String tableName);

    /**
     * @author 邓康欣
     * @date 20200910
     * @description 获取国家按权重排序的枚举数据
     * @return 返回类型为List<Map<String, Object>>的国家的枚举数据
     */
    List<Map<String, Object>> getOperatorCountryEnumData();

    /**
     * @author 邓康欣
     * @date 20200921
     * @param currentPage 当前页
     * @param pageSize    每页记录数
     * @description 获取典型RCS数据
     * @return 类型为List<Map<String, Object>>的典型RCS数据
     */
    List<Map<String, Object>> getRcsData(@Param("currentPage") Integer currentPage,
            @Param("pageSize") Integer pageSize);

    /**
     * @author 邓康欣
     * @date 20200921
     * @param currentPage 当前页
     * @param pageSize    每页记录数
     * @description 获取典型速度数据
     * @return 类型为List<Map<String, Object>>的典型速度数据
     */
    List<Map<String, Object>> getSpeedData(@Param("currentPage") Integer currentPage,
            @Param("pageSize") Integer pageSize);

    /**
     * @author 邓康欣
     * @date 20200921
     * @param currentPage 当前页
     * @param pageSize    每页记录数
     * @description 获取典型高度数据
     * @return 类型为List<Map<String, Object>>的典型高度数据
     */
    List<Map<String, Object>> getHeightData(@Param("currentPage") Integer currentPage,
            @Param("pageSize") Integer pageSize);

    /**
     * @author 邓康欣
     * @date 20200921
     * @param type 典型数据类型
     * @param id   典型数据编号
     * @description 根据id判断典型数据是否存在
     * @return 类型为Object的典型数据
     */
    Object typicalDataIsUsed(@Param("type") String type, @Param("id") Integer id);

    /**
     * @author 邓康欣
     * @date 20200921
     * @param type  典型数据类型
     * @param value 典型数据值
     * @description 判断是否存在相同的典型数据值
     * @return 类型为Object的典型数据/空
     */
    Object typicalValueIsExist(@Param("type") String type, @Param("value") Double value);

    /**
     * @author 邓康欣
     * @date 20201027
     * @param guid 任务剖面guid
     * @description 判断任务剖面是否被使用
     */
    Integer missionProfileIsUsed(@Param("guid") String guid);

    /**
     * @author 邓康欣
     * @date 20201124
     * @description 获取tacview三维模型目录
     * @return 返回类型为List<HashMap<String, String>>的数据
     */
    List<HashMap<String, Object>> selectTacviewType();

    /**
     * @author 邓康欣
     * @date 20201124
     * @description 根据类型获取tacview树结构数据
     * @param type 类型
     * @return 类型为List<HashMap<String, Object>>的树结构数据
     */
    List<HashMap<String, Object>> selectTacviewTreeDataByType(@Param("type") String type);

    /**
     * 获取实体类别
     * 
     * @@author Ly
     * @Date 2020-12-17
     * @param entityType
     * @return
     */
    List<HashMap<String, Object>> getEntityCategory(@Param("entityType") String entityType);

    /**
     * 获取实体类型
     * 
     * @author Ly
     * @Date 2020-12-17
     * @param entityType
     * @return
     */
    List<HashMap<String, Object>> getEntityType(@Param("entityType") String entityType);

    /**
     * 根据名称，目录名，ID，父ID查询
     * 
     * @author Ly
     * @Date 2020-12-17
     * @param dirName
     * @param id
     * @param entityType
     * @param parentId
     * @return
     */
    List<HashMap<String, Object>> getEntityDir(@Param("dirName") String dirName, @Param("id") String id,
            @Param("entityType") String entityType, @Param("parentId") String parentId);

    /**
     * 查询舰船的数量
     *
     * @return 舰船的数量
     */
    /**
     * 查询飞机的数量
     *
     * @return 飞机的数量
     */
    Integer queryAircraftCount();

    /**
     * 查询舰船的数量
     *
     * @return 舰船的数量
     */
    Integer queryShipCount();

    /**
     * 查询潜艇的数量
     *
     * @return 潜艇的数量
     */
    Integer querySubmarineCount();

    /**
     * 查询设施的数量
     *
     * @return 设施的数量
     */
    Integer queryFacilityCount();

    /**
     * 查询卫星的数量
     *
     * @return 卫星的数量
     */
    Integer querySatelliteCount();

    /**
     * 查询武器的数量
     *
     * @return 武器的数量
     */
    Integer queryWeaponCount();

    /**
     * 查询传感器的数量
     *
     * @return 传感器的数量
     */
    Integer querySensorCount();

    /**
     * 查询通信系统的数量
     *
     * @return 通信系统的数量
     */
    Integer queryCommCount();

    /**
     * 查询推进系统的数量
     *
     * @return 推进系统的数量
     */
    Integer queryPropulsionCount();

    /**
     * 查询战斗部的数量
     *
     * @return 战斗部的数量
     */
    Integer queryWarheadCount();

    /**
     * 查询弹药库的数量
     *
     * @return 弹药库的数量
     */
    Integer queryMagazineCount();

    /**
     * 查询挂载的数量
     *
     * @return 挂载的数量
     */
    Integer queryLoadoutCount();

    /**
     * 查询挂架的数量
     *
     * @return 挂架的数量
     */
    Integer queryMountCount();

    /**
     * 查询任务剖面的数量
     *
     * @return 任务剖面的数量
     */
    Integer queryMissionprofileCount();

    /**
     * 信号特征
     * 
     * @author 徐佩
     * @date 2022/4/11 19:31
     * @param
     * @return java.util.List<java.util.HashMap<java.lang.String,java.lang.Object>>
     */
    int selectBytype(@Param("tableName") String tableName, @Param("guid") String guid, @Param("userId") String userId,
            @Param("type") String type);

    /**
     * 组件数量
     * 
     * @author xp
     * @date 2024/12/19 10:53
     * @param tableName
     * @param guid
     * @param userId
     * @return int
     */
    int selectcommCount(@Param("tableName") String tableName, @Param("guid") String guid,
            @Param("userId") String userId);

    /**
     * 查询创建用户信息
     *
     * @param tableName       表名
     * @param guid            唯一标识符
     * @param componentguid   组件唯一标识符
     * @param componentnumber 组件编号
     * @param type            类型
     * @param codeid          代码ID
     * @param frequency       频率
     * @param altitudeband    高度带
     * @param throttle        油门
     * @param mode            模式
     * @return 创建用户信息的字符串
     */
    String selectCreateUserInfo(@Param("tableName") String tableName, @Param("guid") String guid,
            @Param("componentguid") String componentguid,
            @Param("componentnumber") String componentnumber, @Param("type") String type,
            @Param("codeid") String codeid,
            @Param("frequency") String frequency, @Param("altitudeband") String altitudeband,
            @Param("throttle") String throttle, @Param("mode") String mode);

    /**
     * 根据国际编号和名称获取卫星轨道数据
     *
     * @param internationalNumber 国际编号
     * @param name                名称
     * @return 包含卫星轨道数据的列表
     */
    List<Map<String, Object>> getDatasatelliteorbitsByinternationalNumber(
            @Param("internationalNumber") String internationalNumber, @Param("name") String name);

    /**
     * 获取卫星轨道的最大编号
     *
     * @param internationalNumber 国际编号
     * @param name                名称
     * @return 卫星轨道的最大编号
     */
    Integer getDataSatelliteorbitsMaxNumber(@Param("internationalNumber") String internationalNumber,
            @Param("name") String name);

    /**
     * 根据图标类型获取军用图标图像
     *
     * @param IconType 图标类型
     * @return 包含军用图标图像的列表
     */
    List<Object> getArmyIconImageByIconType(@Param("IconType") String IconType);

    /**
     * 查询传感器种类
     *
     * @param IconType 图标类型
     * @return 包含军用图标图像的列表
     */
    List<Map<String, Object>> getSensorRoleList(@Param("sensorRoleName") String sensorRoleName);

    /**
     * 获取传感器类型列表
     *
     * @param sensorTypeName 传感器类型名称
     * @return 包含传感器类型数据的列表
     */
    List<Map<String, Object>> getSensorTypeList(@Param("sensorTypeName") String sensorTypeName);

    /**
     * 获取指定表中的数据数量
     *
     * @param tableName 表名
     * @return 表中的数据数量
     */
    Integer getDataCount(@Param("tableName") String tableName);

    /**
     * 获取指定表中的所有数据
     *
     * @param tableName 表名
     * @param parentId  父节点的id
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @param countryNums 国家编号
     * @param operatorServices 服务服务
     * @return 包含所有数据的列表
     */
    List<Map<String, Object>> getBaseTableAllInfo(@Param("tableName") String tableName, @Param("parentId") String parentId, @Param("startTime") Date startTime, @Param("endTime") Date endTime, @Param("countryNums") String countryNums, @Param("operatorServices") String operatorServices);

    /**
     * 获取基础数据菜单一二级
     * @return
     */
    List<Map<String,Object>> getBaseMenuTree();
}
