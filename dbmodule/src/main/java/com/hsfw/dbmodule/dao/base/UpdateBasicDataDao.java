package com.hsfw.dbmodule.dao.base;

import com.hsfw.dbmodule.aop.SqlAnnotation;
import com.hsfw.dbmodule.entity.base.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.Map;

/**
 * @author 邓康欣
 * @date 20200519
 * 基础数据中所有的更新操作
 */
@Mapper
public interface UpdateBasicDataDao {
    /**
     * 把飞机的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 飞机的实体对象
     */
    @SqlAnnotation
    Integer updateAircraftOverallData(@Param("record") DataaircraftDO aircraft);
    /**
     *把水面舰艇的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 水面舰艇的实体对象
     */
    @SqlAnnotation
    Integer updateShipOverallData(@Param("record")DatashipDO aircraft);
    /**
     * 把潜艇的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 潜艇的实体对象
     */
    @SqlAnnotation
    Integer updateSubmarineOverallData(@Param("record") DatasubmarineDO aircraft);
    /**
     * 把地面兵力与设施的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 地面兵力与设施的实体对象
     */
    @SqlAnnotation
    Integer updateFacilityOverallData(@Param("record") DatafacilityDO aircraft);
    /**
     *把卫星的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 卫星的实体对象
     */
    @SqlAnnotation
    Integer updateSatelliteOverallData(@Param("record") DatasatelliteDO aircraft);
    /**
     *  把武器的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 武器的实体对象
     */
    @SqlAnnotation
    Integer updateWeaponOverallData(@Param("record") DataweaponDO aircraft);
    /**
     * 把传感器的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 传感器的实体对象
     */
    @SqlAnnotation
    Integer updateSensorOverallData(@Param("record") DatasensorDO aircraft);
    /**
     * 把通信数据链的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 通信数据链的实体对象
     */
    @SqlAnnotation
    Integer updateCommOverallData(@Param("record") DatacommDO aircraft);
    /**
     * 把推进系统的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 推进系统的实体对象
     */
    @SqlAnnotation
    Integer updatePropulsionOverallData(@Param("record") DatapropulsionDO aircraft);
    /**
     * 把战斗部的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 战斗部的实体对象
     */
    @SqlAnnotation
    Integer updateWarheadOverallData(@Param("record") DatawarheadDO aircraft);
    /**
     * 把弹药库的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 弹药库的实体对象
     */
    @SqlAnnotation
    Integer updateMagazineOverallData(@Param("record") DatamagazineDO aircraft);
    /**
     * 把挂载方案的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 挂载方案的实体对象
     */
    @SqlAnnotation
    Integer updateLoadoutOverallData(@Param("record") DataloadoutDO aircraft);
    /**
     * 把挂架的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param mount 挂架的实体对象
     */
    @SqlAnnotation
    Integer updateMountOverallData(@Param("record") DatamountDO mount);
    /**
     * 把传感器的实体对象数据更新到数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 传感器的实体对象
     */
    @SqlAnnotation
    Integer updateSatelliteorbitOverallData(@Param("record") DatasatelliteorbitsDO aircraft);
    /**
     * @author 邓康欣
     * @date 20200904
     * @description 更新任务剖面的总体数据
     * @param enumloadoutmissionprofileDO 任务剖面实体对象
     * @return 新增影响行数
     */
    @SqlAnnotation
    Integer updateMissionProfileOverallData(EnumloadoutmissionprofileDO enumloadoutmissionprofileDO);

    /**
     * 把传感器的实体组件关系对象数据更新到数据库
     * 关联对象：1、船2、潜艇3、卫星4、飞机5、武器6、地面兵力与设施7、挂架
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param sensorComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateSensorComponentData(@Param("tableName") String tableName,
                                   @Param("record") SensorComponentDO sensorComponentDO);
    /**
     * 把通信数据链的实体组件关系对象数据更新到数据库
     * 关联对象：1、船2、潜艇3、卫星4、飞机5、武器6、地面兵力与设施
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param commComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateCommComponentData(@Param("tableName") String tableName,
                                 @Param("record") CommComponentDO commComponentDO);
    /**
     * 把挂架的实体组件关系对象数据更新到数据库
     * 关联对象：1、船2、潜艇3、地面兵力与设施4、飞机
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param mountComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateMountComponentData(@Param("tableName") String tableName,
                                  @Param("record") MountComponentDO mountComponentDO);
    /**
     * 把挂架的实体组件关系对象数据更新到数据库
     * 关联对象：1、飞机
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param loadoutComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateLoadoutComponentData(@Param("tableName") String tableName,
                                    @Param("record") LoadoutComponentDO loadoutComponentDO);
    /**
     * 把信号特征的实体组件关系对象数据更新到数据库
     * 关联对象：1、船2、潜艇3、卫星4、飞机5、武器6、地面兵力与设施
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param signatureComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateSignatureComponentData(@Param("tableName") String tableName,
                                      @Param("record") SignatureComponentDO signatureComponentDO);
    /**
     * 把属性的实体组件关系对象数据更新到数据库
     * 关联对象：1、船2、潜艇3、卫星4、飞机5、武器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param codeComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateCodeComponentData(@Param("tableName") String tableName,
                                 @Param("record") CodeComponentDO codeComponentDO);
    /**
     * 把属性的实体组件关系对象数据更新到数据库
     * 关联对象：1、推进系统
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param performanceComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updatePerformanceComponentData(@Param("tableName") String tableName,
                                        @Param("record") PerformanceComponentDO performanceComponentDO);
    /**
     * 把推进系统的实体组件关系对象数据更新到数据库
     * 关联对象：1、船2、潜艇3、飞机4、武器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param propulsionComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updatePropulsionComponentData(@Param("tableName") String tableName,
                                       @Param("record") PropulsionComponentDO propulsionComponentDO);
    /**
     * 把燃油的实体组件关系对象数据更新到数据库
     * 关联对象：1、船2、潜艇3、地面兵力与设施4、飞机5、武器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param fuelComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateFuelComponentData(@Param("tableName") String tableName,
                                 @Param("record") FuelComponentDO fuelComponentDO);
    /**
     * 把航空保障设施的实体组件关系对象数据更新到数据库
     * 关联对象：1、船2、潜艇3、地面兵力与设施4、飞机
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param aircraftfacilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateAircraftFacilityComponentData(@Param("tableName") String tableName,
                                               @Param("record") AircraftfacilityComponentDO aircraftfacilityComponentDO);
    /**
     * 把弹药库的实体组件关系对象数据更新到数据库
     * 关联对象：1、船2、潜艇3、地面兵力与设施
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param magazineComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateMagazineComponentData(@Param("tableName") String tableName,
                                     @Param("record") MagazineComponentDO magazineComponentDO);
    /**
     * 把战斗部的实体组件关系对象数据更新到数据库
     * 关联对象：1、飞机2、武器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param warheadComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateWarheadComponentData(@Param("tableName") String tableName,
                                    @Param("record") WarheadComponentDO warheadComponentDO);
    /**
     * 把目标的实体组件关系对象数据更新到数据库
     * 关联对象：1、飞机2、武器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param targetComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateTargetComponentData(@Param("tableName") String tableName,
                                   @Param("record") TargetComponentDO targetComponentDO);
    /**
     * 把停靠设施的实体组件关系对象数据更新到数据库
     * 关联对象：1、船2、潜艇3、地面兵力与设施
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param dockingfacilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateDockingFacilityComponentData(@Param("tableName") String tableName,
                                            @Param("record") DockingfacilityComponentDO dockingfacilityComponentDO);
    /**
     * 把使用规则的实体组件关系对象数据更新到数据库
     * 关联对象：1、武器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param wraComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateWraComponentData(@Param("tableName") String tableName,
                                @Param("record") WraComponentDO wraComponentDO);
    /**
     * 把武器毁伤能力的实体组件关系对象数据更新到数据库
     * 关联对象：1、武器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param damageabilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateWeapondamageabilityComponentData(@Param("tableName") String tableName,
                                                @Param("record") DamageabilityComponentDO damageabilityComponentDO);
    /**
     * 把能力的实体组件关系对象数据更新到数据库
     * 关联对象：1、传感器2、通信数据链
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param capabilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateCapabilityComponentData(@Param("tableName") String tableName,
                                       @Param("record") CapabilityComponentDO capabilityComponentDO);
    /**
     * 把频率的实体组件关系对象数据更新到数据库
     * 关联对象：1、datasensorfrequencyilluminate 2、datasensorfrequencysearchandtrack
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param frequencyComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateFrequencyComponentData(@Param("tableName") String tableName,
                                      @Param("record") FrequencyComponentDO frequencyComponentDO);
    /**
     * 把传感器组的实体组件关系对象数据更新到数据库
     * 关联对象：1、传感器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param sensorgroupComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateSensorGroupComponentData(@Param("tableName") String tableName,
                                        @Param("record") SensorgroupComponentDO sensorgroupComponentDO);
    /**
     * 把电子侦察性能的实体组件关系对象数据更新到数据库
     * 关联对象：1、传感器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param eleabilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateElectronicReconnaissancerAbilityComponentData(@Param("tableName") String tableName,
                                                             @Param("record") EleabilityComponentDO eleabilityComponentDO);
    /**
     * 把探测能力的实体组件关系对象数据更新到数据库
     * 关联对象：1、传感器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param detectAbilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateDetectAbilityComponentData(@Param("tableName") String tableName,
                                          @Param("record") DetectAbilityComponentDO detectAbilityComponentDO);
    /**
     * 把雷达辐射特征的实体组件关系对象数据更新到数据库
     * 关联对象：1、传感器
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param radarradiatefeatureComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateRadarradiatefeatureComponentData(@Param("tableName") String tableName,
                                                @Param("record") RadarradiatefeatureComponentDO radarradiatefeatureComponentDO);
    /**
     * 把通信数据链辐射特征的实体组件关系对象数据更新到数据库
     * 关联对象：1、通信数据链
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param commradiatefeatureComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateCommradiatefeatureComponentData(@Param("tableName") String tableName,
                                               @Param("record") CommradiatefeatureComponentDO commradiatefeatureComponentDO);
    /**
     * 把弹型弹量的实体组件关系对象数据更新到数据库
     * 关联对象：1、挂载方案
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param loadoutweaponComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateLoadoutweapondComponentData(@Param("tableName") String tableName,
                                        @Param("record") LoadoutweaponComponentDO loadoutweaponComponentDO);
    /**
     * 把武器的实体组件关系对象数据更新到数据库
     * 关联对象：1、弹药库2、挂架(datamountweapons)3、挂架（datamountmagazineweapons）
     * @author 邓康欣
     * @date 20200604
     * @param tableName 实体组件关系表名
     * @param weaponComponentDO 关系对象
     */
    @SqlAnnotation
    Integer updateWeapondComponentData(@Param("tableName") String tableName,
                                    @Param("record") WeaponComponentDO weaponComponentDO);
    /**
     * @author 邓康欣
     * @date 20200817
     * @description 更新表名、主键guid、图片数据更新实体图片
     * @param tableName 表名
     * @param guid 实体guid
     * @param image 图片的字节码数组
     * @return 更新图片操作影响行数
     */
    @SqlAnnotation
    Integer updateImageByGuid(@Param("tableName") String tableName,
                          @Param("guid") String guid,
                          @Param("image") byte[] image,@Param("userId") String userId);
    /**
     * 更新图片
     *@author 徐佩
     *@date 2023/2/8 11:18
     *@param
     *@return java.lang.Integer
    */
    Integer updateImageById(@Param("tableName") String tableName,
                              @Param("id") String id,
                              @Param("image") byte[] image,@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20200825
     * @description 左侧树修改节点名称和注释
     * @param baseentitydirDo 左侧树对象
     * @return 修改节点成功与否
     */
    @SqlAnnotation
    Integer updateTreeNode(BaseentitydirDo baseentitydirDo);
    /**
     * @author 邓康欣
     * @date 20200826
     * @description 左侧树修改节点排序，上/下移
     * @param id 选中的节点编号
     * @param newOrderNum 新的排序值
     * @param changeId 被交换的那个节点编号
     * @param oldOrderNum 被交换的节点排序值
     * @return 修改节点排序的影响行数
     */
    @SqlAnnotation
    Integer updateTreeNodeOrder(@Param("id") Integer id,
                            @Param("newOrderNum") Integer newOrderNum,
                            @Param("changeId") Integer changeId,
                            @Param("oldOrderNum") Integer oldOrderNum);

    /**
     * @author 邓康欣
     * @date 20200828
     * @param iconType 军标编号
     * @param iconexplain 军标名称
     * @param type 军标类型
     * @param isrotative 是否转向
     * @param iconimage 军标图片
     * @description 根据军标编号更新军标信息
     * @return 是否编辑成功
     */
    @SqlAnnotation
    Integer updateIconDataByIcontype(@Param("iconType") String iconType,
                                 @Param("iconexplain") String iconexplain,
                                 @Param("type") String type,
                                 @Param("isrotative") Boolean isrotative,
                                 @Param("iconimage") byte[] iconimage);
    /**
     * @author 邓康欣
     * @date 20200903
     * @description 根据表名设置id的自增值为200万
     * @param tableName 表名
     * @return 更新图片操作影响行数
     */
    Integer updateIdAutoColumnValue(@Param("tableName") String tableName, @Param("value") Integer value,@Param("isAoutIncrement") String isAoutIncrement);
    /**
     * 查询是否存在自增列
     *@author xupei
     *@date 2023/12/28 16:27
     *@param
     *@return java.lang.String
     */
    String selectIsAoutIncrement(@Param("tableName") String tableName);
    /**
     * @author 邓康欣
     * @date 20200912
     * @description 更新实体/组件的ParentId值
     * @param tableName 要更新数据的实体/组件表名
     * @param parentId 用于更新的父节点id编号
     * @param ids 被更新的节点id编号集合
     * @return 更新操作影响行数
     */
    @SqlAnnotation
    Integer updateDirParentId(@Param("tableName") String tableName, @Param("parentId") Integer parentId, @Param("ids") String ids);

    /**
     * @author 邓康欣
     * @date 20200921
     * @param id 编辑的典型数据编号
     * @param value 编辑的典型数据
     * @description 更新典型RCS数据
     * @return 是否更新成功
     */
    @SqlAnnotation
    Integer updateRcsData(@Param("id") Integer id, @Param("value") Double value);

    /**
     * @author 邓康欣
     * @date 20200921
     * @param id 编辑的典型数据编号
     * @param value 编辑的典型数据
     * @description 更新典型速度数据
     * @return 是否更新成功
     */
    @SqlAnnotation
    Integer updateSpeedData(@Param("id") Integer id, @Param("value") Double value);

    /**
     * @author 邓康欣
     * @date 20200921
     * @param id 编辑的典型数据编号
     * @param value 编辑的典型数据
     * @description 更新典型高度数据
     * @return 是否更新成功
     */
    @SqlAnnotation
    Integer updateHeightData(@Param("id") Integer id, @Param("value") Double value);

    @SqlAnnotation
    Integer updateDatasensorfaketarget(DatasensorfaketargetDO fakeTargetDO);

   Integer updateWeaponRecordComponentData(WeaponRecordComponentDO weaponRecordComponentDO);
    @SqlAnnotation
    Integer updateSeekerInfo(Map<String,Object> map);
    @SqlAnnotation
    Integer updateDataAircraftSeekerInfo(Map<String,Object> map);
    @SqlAnnotation
    Integer updateDataShipSeekerInfo(Map<String,Object> map);
    @SqlAnnotation
    Integer updateDataSubmarineSeekerInfo(Map<String,Object> map);
    @SqlAnnotation
    Integer updateDataFacilitySeekerInfo(Map<String,Object> map);
    @SqlAnnotation
    Integer updateDataSatellitesensorsSeekerInfo(Map<String,Object> map);
    @SqlAnnotation
    Integer updateDatamountsensorsSeekerInfo(Map<String,Object> map);
}
