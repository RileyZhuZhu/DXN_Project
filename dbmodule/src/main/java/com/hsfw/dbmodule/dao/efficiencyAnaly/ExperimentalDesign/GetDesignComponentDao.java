package com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Mapper
public interface GetDesignComponentDao {
    //传感器
    List<Map<String, Object>> getSensorData(@Param("startNum") int startNum,
                                            @Param("pageNum") int pageNum,
                                            @Param("name") String name,
                                            @Param("id") Integer id);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:41
     * @param tableName
     * @param name
     * @param id
     * @return int
     */
    int getTableCount(@Param("tableName") String tableName,
                            @Param("name") String name,
                            @Param("id") Integer id);

    //挂架
    List<Map<String, Object>> getMountData(@Param("startNum") int startNum,
                                                        @Param("pageNum") int pageNum,
                                                        @Param("name") String name,
                                                        @Param("id") Integer id);
    //挂载方案
    List<Map<String, Object>> getLoadoutData(@Param("startNum") int startNum,
                                                          @Param("pageNum") int pageNum,
                                                          @Param("guid") String guid);

    //挂载方案
    int getLoadoutCount(@Param("guid") String guid);
    //推进器
    List<Map<String, Object>> getPropulsionData(@Param("startNum") int startNum,
                                                             @Param("pageNum") int pageNum,
                                                             @Param("name") String name,
                                                             @Param("id") Integer id);
    //航空设施
    List<Map<String, Object>> getAircraftFacilitiesData(@Param("startNum") int startNum,
                                                                     @Param("pageNum") int pageNum,
                                                                     @Param("componentType") Integer componentType);
    //通信数据链
    List<Map<String, Object>> getCommData(@Param("startNum") int startNum, @Param("pageNum") int pageNum,
                                          @Param("name") String name, @Param("id") Integer id,@Param("parentdirid") Integer parentdirid);
    //燃油
    List<Map<String, Object>> getFuelData(@Param("startNum") int startNum,
                                                       @Param("pageNum") int pageNum,
                                                       @Param("componentType") Integer componentType);
    //目标
    List<Map<String, Object>> getTargetComponentData(@Param("tableName") String tableName);

    //属性
    List<Map<String,Object>> getCodeData(@Param("tableName") String tableName, @Param("enumTableName") String enumTableName);
    //信号特征
    List<Map<String, Object>> getSignatureComponentData(@Param("tableName") String tableName);
    //弹药库
    List<Map<String, Object>> getMagazineData(@Param("startNum") int startNum,
                                                           @Param("pageNum") int pageNum,
                                                           @Param("name") String name,
                                                           @Param("id") Integer id);
    //燃油
    int getFuelComponentCount(@Param("componentType") Integer componentType);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:41
     * @param tableName
     * @param componentType
     * @return int
     */
    int getFacilitiesCount(@Param("tableName") String tableName, @Param("componentType") Integer componentType);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:41
     * @param tableName
     * @param guid
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String, Object>> getLoadoutweaponDataByGuid(@Param("tableName") String tableName, @Param("guid") String guid);

    /**
     *
     * @param startNum
     * @param pageNum
     * @param componentType
     * @return
     */
    List<Map<String, Object>> getDockingFacilitiesData(@Param("startNum") int startNum,
                                                                    @Param("pageNum") int pageNum,
                                                                    @Param("componentType") Integer componentType);
    /**
     *
     * @author xp
     * @date 2025/1/14 14:42
     * @param tableName
     * @param guid
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.String>>
     */
    List<Map<String, String>> getWeaponDataByGuid(@Param("tableName") String tableName,@Param("guid") String guid);

    /**
     *
     * @date 20200812
     * @description 获取战斗部组件分页查询数据
     * @param startNum  当前页
     * @param pageNum 每页记录数
     * @param name 搜索的组件名称
     * @return 返回类型为List<HashMap<String, Object>>的组件数据
     */
    List<Map<String, Object>> getWarheadComponentData(@Param("startNum") int startNum,
                                                      @Param("pageNum") int pageNum,
                                                      @Param("name") String name,
                                                      @Param("id") Integer id);
    /**
     * 根据名称查询传感器类型
     * @author xp
     * @date 2025/1/14 15:16
     * @param sensorTypeName
     * @return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String, Object> getSensorTypeByName(@Param("sensorTypeName") String sensorTypeName);
    /**
     *
     * @author xp
     * @date 2025/1/14 15:19
     * @param tableName
     * @param name
     * @param id
     * @param type
     * @param parentdirid
     * @return int
     */
    int getCommonTableCount(@Param("tableName") String tableName,
                            @Param("name") String name,
                            @Param("id") Integer id,
                            @Param("type") String type,
                            @Param("parentdirid")Integer parentdirid);
}