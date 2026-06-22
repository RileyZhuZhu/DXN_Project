package com.hsfw.dbmodule.dao.base;

import com.hsfw.dbmodule.aop.SqlAnnotation;
import com.hsfw.dbmodule.entity.base.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * @author 邓康欣
 * @date 20200519
 * 基础数据中所有的插入操作
 */
@Mapper
@Repository
public interface InsertBasicDataDao {

    void directInsert(@Param("tableName") String tableName,  @Param("column")String column, @Param("value")String value);
    /**
     *把飞机的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param dataaircraftDO 飞机的实体对象
     */
    @SqlAnnotation
    Integer insertAircraftOverallData(DataaircraftDO dataaircraftDO);
    /**
     *把水面舰艇的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param datashipDO 水面舰艇的实体对象
     */
    @SqlAnnotation
    Integer insertShipOverallData(DatashipDO datashipDO);
    /**
     * 把潜艇的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param datasubmarineDO 潜艇的实体对象
     */
    @SqlAnnotation
    Integer insertSubmarineOverallData(DatasubmarineDO datasubmarineDO);
    /**
     * 把地面兵力与设施的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param datafacilityDO 地面兵力与设施的实体对象
     */
    @SqlAnnotation
    Integer insertFacilityOverallData(DatafacilityDO datafacilityDO);
    /**
     *把卫星的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param datasatelliteDO 卫星的实体对象
     */
    @SqlAnnotation
    Integer insertSatelliteOverallData(DatasatelliteDO datasatelliteDO);
    /**
     *  把武器的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param dataweaponDO 武器的实体对象
     */
    @SqlAnnotation
    Integer insertWeaponOverallData(DataweaponDO dataweaponDO);
    /**
     * 把传感器的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param datasensorDO 传感器的实体对象
     */
    @SqlAnnotation
    Integer insertSensorOverallData(DatasensorDO datasensorDO);
    /**
     * 把通信数据链的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 通信数据链的实体对象
     */
    @SqlAnnotation
    Integer insertCommOverallData(DatacommDO aircraft);
    /**
     * 把推进系统的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param datapropulsionDO 推进系统的实体对象
     */
    @SqlAnnotation
    Integer insertPropulsionOverallData(DatapropulsionDO datapropulsionDO);
    /**
     * 把战斗部的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 战斗部的实体对象
     */
    @SqlAnnotation
    Integer insertWarheadOverallData(DatawarheadDO aircraft);
    /**
     * 把弹药库的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param datamagazineDO 弹药库的实体对象
     */
    @SqlAnnotation
    Integer insertMagazineOverallData(DatamagazineDO datamagazineDO);
    /**
     * 把挂载方案的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param dataloadoutDO 挂载方案的实体对象
     */
    @SqlAnnotation
    Integer insertLoadoutOverallData(DataloadoutDO dataloadoutDO);
    /**
     * 把挂架的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param datamountDO 挂架的实体对象
     */
    @SqlAnnotation
    Integer insertMountOverallData(DatamountDO datamountDO);
    /**
     * 把传感器的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param aircraft 传感器的实体对象
     */
    @SqlAnnotation
    Integer insertSatelliteorbitOverallData(DatasatelliteorbitsDO aircraft);
    /**
     * 把传感器的实体组件关系对象数据插入数据库
     * 关联对象：1、船2、潜艇3、卫星4、飞机5、武器6、地面兵力与设施7、挂架
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param sensorComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertSensorComponentData(@Param("tableName") String tableName,
                                  @Param("record") SensorComponentDO sensorComponentDO);
    /**
     * 把通信数据链的实体组件关系对象数据插入数据库
     * 关联对象：1、船2、潜艇3、卫星4、飞机5、武器6、地面兵力与设施
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param commComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertCommComponentData(@Param("tableName") String tableName,
                                @Param("record") CommComponentDO commComponentDO);
    /**
     * 把挂架的实体组件关系对象数据插入数据库
     * 关联对象：1、船2、潜艇3、地面兵力与设施4、飞机
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param mountComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertMountComponentData(@Param("tableName") String tableName,
                                 @Param("record") MountComponentDO mountComponentDO);
    /**
     * 把挂架的实体组件关系对象数据插入数据库
     * 关联对象：1、飞机
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param loadoutComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertLoadoutComponentData(@Param("tableName") String tableName,
                                   @Param("record") LoadoutComponentDO loadoutComponentDO);
    /**
     * 把信号特征的实体组件关系对象数据插入数据库
     * 关联对象：1、船2、潜艇3、卫星4、飞机5、武器6、地面兵力与设施
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param signatureComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertSignatureComponentData(@Param("tableName") String tableName,
                                     @Param("record") SignatureComponentDO signatureComponentDO);
    /**
     * 把属性的实体组件关系对象数据插入数据库
     * 关联对象：1、船2、潜艇3、卫星4、飞机5、武器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param codeComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertCodeComponentData(@Param("tableName") String tableName,
                                @Param("record") CodeComponentDO codeComponentDO);
    /**
     * 把属性的实体组件关系对象数据插入数据库
     * 关联对象：1、推进系统
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param performanceComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertPerformanceComponentData(@Param("tableName") String tableName,
                                       @Param("record") PerformanceComponentDO performanceComponentDO);
    /**
     * 把推进系统的实体组件关系对象数据插入数据库
     * 关联对象：1、船2、潜艇3、飞机4、武器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param propulsionComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertPropulsionComponentData(@Param("tableName") String tableName,
                                      @Param("record") PropulsionComponentDO propulsionComponentDO);
    /**
     * 把燃油的实体组件关系对象数据插入数据库
     * 关联对象：1、船2、潜艇3、地面兵力与设施4、飞机5、武器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param fuelComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertFuelComponentData(@Param("tableName") String tableName,
                                @Param("record") FuelComponentDO fuelComponentDO);
    /**
     * 把航空保障设施的实体组件关系对象数据插入数据库
     * 关联对象：1、船2、潜艇3、地面兵力与设施4、飞机
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param aircraftfacilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertAircraftFacilityComponentData(@Param("tableName") String tableName,
                                            @Param("record") AircraftfacilityComponentDO aircraftfacilityComponentDO);
    /**
     * 把弹药库的实体组件关系对象数据插入数据库
     * 关联对象：1、船2、潜艇3、地面兵力与设施
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param magazineComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertMagazineComponentData(@Param("tableName") String tableName,
                                    @Param("record") MagazineComponentDO magazineComponentDO);
    /**
     * 把战斗部的实体组件关系对象数据插入数据库
     * 关联对象：1、飞机2、武器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param warheadComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertWarheadComponentData(@Param("tableName") String tableName,
                                   @Param("record") WarheadComponentDO warheadComponentDO);
    /**
     * 把目标的实体组件关系对象数据插入数据库
     * 关联对象：1、飞机2、武器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param targetComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertTargetComponentData(@Param("tableName") String tableName,
                                  @Param("record") TargetComponentDO targetComponentDO);
    /**
     * 把停靠设施的实体组件关系对象数据插入数据库
     * 关联对象：1、船2、潜艇3、地面兵力与设施
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param dockingfacilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertDockingFacilityComponentData(@Param("tableName") String tableName,
                                           @Param("record") DockingfacilityComponentDO dockingfacilityComponentDO);
    /**
     * 把使用规则的实体组件关系对象数据插入数据库
     * 关联对象：1、武器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param wraComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertWraComponentData(@Param("tableName") String tableName,
                               @Param("record") WraComponentDO wraComponentDO);
    /**
     * 把武器毁伤能力的实体组件关系对象数据插入数据库
     * 关联对象：1、武器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param damageabilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertWeapondamageabilityComponentData(@Param("tableName") String tableName,
                                               @Param("record") DamageabilityComponentDO damageabilityComponentDO);
    /**
     * 把能力的实体组件关系对象数据插入数据库
     * 关联对象：1、传感器2、通信数据链
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param capabilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertCapabilityComponentData(@Param("tableName") String tableName,
                                      @Param("record") CapabilityComponentDO capabilityComponentDO);
    @SqlAnnotation
    Integer insertFakeTargetData(DatasensorfaketargetDO fakeTargetDO);

    /**
     * 把频率的实体组件关系对象数据插入数据库
     * 关联对象：1、datasensorfrequencyilluminate 2、datasensorfrequencysearchandtrack
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param frequencyComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertFrequencyComponentData(@Param("tableName") String tableName,
                                     @Param("record") FrequencyComponentDO frequencyComponentDO);

    /**
     * 把传感器组的实体组件关系对象数据插入数据库
     * 关联对象：1、传感器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param sensorgroupComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertSensorGroupComponentData(@Param("tableName") String tableName,
                                       @Param("record") SensorgroupComponentDO sensorgroupComponentDO);
    /**
     * 把电子侦察性能的实体组件关系对象数据插入数据库
     * 关联对象：1、传感器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param eleabilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertElectronicReconnaissancerAbilityComponentData(@Param("tableName") String tableName,
                                                            @Param("record") EleabilityComponentDO eleabilityComponentDO);
    /**
     * 把探测能力的实体组件关系对象数据插入数据库
     * 关联对象：1、传感器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param detectAbilityComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertDetectAbilityComponentData(@Param("tableName") String tableName,
                                         @Param("record") DetectAbilityComponentDO detectAbilityComponentDO);
    /**
     * 把雷达辐射特征的实体组件关系对象数据插入数据库
     * 关联对象：1、传感器
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param radarradiatefeatureComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertRadarradiatefeatureComponentData(@Param("tableName") String tableName,
                                               @Param("record") RadarradiatefeatureComponentDO radarradiatefeatureComponentDO);
    /**
     * 把通信数据链辐射特征的实体组件关系对象数据插入数据库
     * 关联对象：1、通信数据链
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param commradiatefeatureComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertCommradiatefeatureComponentData(@Param("tableName") String tableName,
                                              @Param("record") CommradiatefeatureComponentDO commradiatefeatureComponentDO);
    /**
     * 把弹型弹量的实体组件关系对象数据插入数据库
     * 关联对象：1、挂载方案
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param loadoutweaponComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertLoadoutweapondComponentData(@Param("tableName") String tableName,
                                          @Param("record") LoadoutweaponComponentDO loadoutweaponComponentDO);
    /**
     * 把武器的实体组件关系对象数据插入数据库
     * 关联对象：1、弹药库2、挂架(datamountweapons)3、挂架（datamountmagazineweapons）
     * @author 邓康欣
     * @date 20200603
     * @param tableName 实体组件关系表名
     * @param weaponComponentDO 关系对象
     */
    @SqlAnnotation
    Integer insertWeaponComponentData(@Param("tableName") String tableName,
                                  @Param("record") WeaponComponentDO weaponComponentDO);

    /**
     * 把实体图片数据插入数据库
     * 关联对象：六大实体
     * @author 邓康欣
     * @date 20200818
     * @param tableName 实体组件关系表名
     * @param imageDO 图片对象
     * @return 插入影响行数
     */
    @SqlAnnotation
    Integer insertImage(@Param("tableName") String tableName, @Param("record") ImageDO imageDO);

    /**
     * @author 邓康欣
     * @date 20200825
     * @description 根据父节点的id取EntityType和最大OrderNum值
     * @param baseentitydirDo 树节点
     * @return 返回类型为HashMap<String, String>的数据
     */
    @SqlAnnotation
    Integer insertBaseDirData(BaseentitydirDo baseentitydirDo);

    /**
     * @author 邓康欣
     * @date 20200828
     * @param iconType 军标编号
     * @param iconexplain 军标名称
     * @param type 军标类型
     * @param isrotative 是否转向
     * @param iconimage 军标图片
     * @description 新增军标数据
     * @return 是否新增成功
     */
    @SqlAnnotation
    Integer insertIconData(@Param("iconType") String iconType,
                       @Param("iconexplain") String iconexplain,
                       @Param("type") String type,
                       @Param("isrotative") Boolean isrotative,
                       @Param("iconimage") byte[] iconimage);

    /**
     * @author 邓康欣
     * @date 20200901
     * @description 武器记录的组件数据插入数据库
     * @param recordComponentDO 武器记录的组件对象
     * @return 新增影响行数
     */
    @SqlAnnotation
    Integer insertWeaponRecordComponentData(WeaponRecordComponentDO recordComponentDO);

    /**
     * @author 邓康欣
     * @date 20200904
     * @description 插入任务剖面的总体数据
     * @param enumloadoutmissionprofileDO 任务剖面实体对象
     * @return 新增影响行数
     */
    @SqlAnnotation
    Integer insertMissionProfileOverallData(EnumloadoutmissionprofileDO enumloadoutmissionprofileDO);

    /**
     * @author 邓康欣
     * @date 20200921
     * @param value 新增的典型数据
     * @description 新增典型RCS数据
     * @return 是否新增成功
     */
    @SqlAnnotation
    Integer insertRcsData(@Param("value") Double value);

    /**
     * @author 邓康欣
     * @date 20200921
     * @param value 新增的典型数据
     * @description 新增典型速度数据
     * @return 是否新增成功
     */
    @SqlAnnotation
    Integer insertSpeedData(@Param("value") Double value);

    /**
     * @author 邓康欣
     * @date 20200921
     * @param value 新增的典型数据
     * @description 新增典型高度数据
     * @return 是否新增成功
     */
    @SqlAnnotation
    Integer insertHeightData(@Param("value") Double value);
    /**
     * 武器与武器剖面关系
     *@author 徐佩
     *@date 2022/4/15 15:09
     *@param
     *@return java.lang.Integer
     */
    @SqlAnnotation
    Integer insertWeaponProfileComponentData(@Param("record") DataWeaponToWeaponProfileDO record);

    int insertSatelliteorbitBatch(List<DatasatelliteorbitsDO> list);
}
