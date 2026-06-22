package com.hsfw.dbmodule.dao.base;

import com.hsfw.dbmodule.aop.SqlAnnotation;
import com.hsfw.dbmodule.entity.base.DatasatelliteorbitsDO;
import com.hsfw.dbmodule.entity.base.EnumloadoutmissionprofileDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author 邓康欣
 * @date 20200519
 * 基础数据中所有的删除操作
 */
@Mapper
public interface DeleteBasicDataDao {

    @SqlAnnotation
    Integer deleteImgByGuid(@Param("tablename")String tablename, @Param("guid")String guid,@Param("userId") String userId);

    /**
     * 根据飞机的guid删除飞机相关的所有数据（飞机总体数据、飞机和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteAircraftAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * 根据水面舰艇的guid删除水面舰艇相关的所有数据（水面舰艇总体数据、水面舰艇和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteShipAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * 根据潜艇的guid删除潜艇相关的所有数据（潜艇总体数据、潜艇和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteSubmarineAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * 根据地面兵力与设施的guid删除地面兵力与设施相关的所有数据（地面兵力与设施总体数据、地面兵力与设施和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteFacilityAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * 根据卫星的guid删除卫星相关的所有数据（卫星总体数据、卫星和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteSatelliteAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);

    /**
     * 把卫星的实体对象数据插入数据库
     * @author 邓康欣
     * @date 20200519
     * @param guid 卫星的guid
     * @param componentNumber 卫星轨道的编号
     */
    @SqlAnnotation
    Integer deleteSatelliteorbitAssociatedDataByGuid(@Param("guid") String guid,
                                                 @Param("componentNumber") Integer componentNumber,@Param("userId") String userId);

    /**
     * 根据武器的guid删除武器相关的所有数据（武器总体数据、武器和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteWeaponAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * 根据传感器的guid删除传感器相关的所有数据（传感器总体数据、传感器和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteSensorAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * 根据通信数据链的guid删除通信数据链相关的所有数据（通信数据链总体数据、通信数据链和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param ids 实体的guid
     */
    @SqlAnnotation
    Integer deleteCommAssociatedDataByGuid(@Param("ids") List<String> ids,@Param("userId") String userId);
    /**
     * 根据推进系统的guid删除推进系统相关的所有数据（推进系统总体数据、推进系统和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deletePropulsionAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * 根据战斗部的guid删除战斗部相关的所有数据（战斗部总体数据、战斗部和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteWarheadAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * 根据弹药库的guid删除弹药库相关的所有数据（弹药库总体数据、弹药库和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteMagazineAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * 根据挂载方案的guid删除挂载方案相关的所有数据（挂载方案总体数据、挂载方案和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteLoadoutAssociatedDataByGuid(@Param("ids") List<String>  guid,@Param("userId") String userId);
    /**
     * 根据挂架的guid删除挂架相关的所有数据（挂架总体数据、挂架和组件的关系数据）
     * @author 邓康欣
     * @date 20200519
     * @param guid 实体的guid
     */
    @SqlAnnotation
    Integer deleteMountAssociatedDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20200904
     * @description 根据guid集合删除任务剖面的数据
     * @param guid 任务剖面guid集合
     * @return 删除影响行数
     */
    @SqlAnnotation
    Integer deleteMissionProfileDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);


    /**
     * 根据三个参数，删除实体组件关联表的数据
     * 调用该接口要求关联表主键为guid+componentNumber
     * 关联对象：除以下几种情况都调用该方法删除
     * @author 邓康欣
     * @date 20200603
     * @param tableName 表名
     * @param guid 实体编号
     * @param componentNumber 组件中间编号
     */
    @SqlAnnotation
    Integer deleteComponentDataByComponentNumber(@Param("tableName") String tableName,
                                             @Param("guid") String guid,
                                             @Param("componentNumber") Integer componentNumber);
    /**
     * 根据三个参数，删除实体组件关联表的数据
     * 调用该接口要求关联表主键为guid+codeId
     * 关联对象：code、Target、capablity、wra
     * @author 邓康欣
     * @date 20200603
     * @param tableName 表名
     * @param guid 实体编号
     * @param codeId 组件编号
     */
    @SqlAnnotation
    Integer deleteComponentDataBycodeId(@Param("tableName") String tableName,
                                    @Param("guid") String guid,
                                    @Param("codeId") Integer codeId);
    /**
     * 根据三个参数，删除实体组件关联表的数据
     * 调用该接口要求关联表主键为guid+type
     * 关联对象：signature
     * @author 邓康欣
     * @date 20200603
     * @param tableName 表名
     * @param guid 实体编号
     * @param type 组件编号
     */
    @SqlAnnotation
    Integer deleteComponentDataByType(@Param("tableName") String tableName,
                                  @Param("guid") String guid,
                                  @Param("type") Integer type);
    /**
     * 根据三个参数，删除实体组件关联表的数据
     * 调用该接口要求关联表主键为guid+mode
     * 关联对象：radiateopmodefeature辐射特征
     * @author 邓康欣
     * @date 20200603
     * @param tableName 表名
     * @param guid 实体编号
     * @param mode 组件编号
     */
    @SqlAnnotation
    Integer deleteComponentDataByMode(@Param("tableName") String tableName,
                                  @Param("guid") String guid,
                                  @Param("mode") Integer mode);
    /**
     * 根据三个参数，删除实体组件关联表的数据
     * 调用该接口要求关联表主键为guid+frequency
     * 关联对象：frequencyilluminate、frequencysearchandtrack
     * @author 邓康欣
     * @date 20200603
     * @param tableName 表名
     * @param guid 实体编号
     * @param frequency 组件编号
     */
    @SqlAnnotation
    Integer deleteComponentDataByFrequency(@Param("tableName") String tableName,
                                       @Param("guid") String guid,
                                       @Param("frequency") Integer frequency);
    /**
     * 根据三个参数，删除实体组件关联表的数据
     * 调用该接口要求关联表主键为guid+componentGuid
     * 关联对象：loadout
     * @author 邓康欣
     * @date 20200603
     * @param tableName 表名
     * @param guid 实体编号
     * @param componentGuid 组件编号
     */
    @SqlAnnotation
    Integer deleteComponentDataByComponentGuid(@Param("tableName") String tableName,
                                           @Param("guid") String guid,
                                           @Param("componentGuid") String componentGuid);
    /**
     * 根据三个参数，删除datapropulsionperformance表的数据
     * 关联对象：propulsion
     * @author 邓康欣
     * @date 20200603
     * @param guid 实体编号
     * @param altitudeBand 工作高度带序号
     * @param throttle 油门类型
     */
    @SqlAnnotation
    Integer deletePerformanceData(@Param("guid") String guid,
                              @Param("altitudeBand") Integer altitudeBand,
                              @Param("throttle") Integer throttle);
    /**
     * 根据五个参数，删除实体组件关联表的数据
     * 调用该接口要求关联表主键为guid+rcs+speed+height
     * 关联对象：detectablity、damageability
     * @author 邓康欣
     * @date 20200603
     * @param tableName 表名
     * @param guid 实体编号
     * @param rcs 典型RCS编号
     * @param speed 典型速度编号
     * @param height 典型高度编号
     */
    @SqlAnnotation
    Integer deleteComponentDataByRcs(@Param("tableName") String tableName,
                                 @Param("guid") String guid,
                                 @Param("rcs") Integer rcs,
                                 @Param("speed") Integer speed,
                                 @Param("height") Integer height);

    /**
     * 根据实体guid，删除实体组件关联表的数据
     * 调用该接口要求关联表主键为guid
     * 关联对象：datasensorelectronicreconnaissancerability 电子侦察
     * @author 邓康欣
     * @date 20200818
     * @param tableName 表名
     * @param guid 实体编号
     */
    @SqlAnnotation
    Integer deleteComponentDataByGuid(@Param("tableName") String tableName,
                                  @Param("guid") String guid);
    /**
     * @author 邓康欣
     * @date 20200825
     * @description 根据id删除节点及其子节点
     * @param ids 节点及节点下所有节点的guid集合，组装成以逗号分割的字符串
     * @return 删除节点的影响行数
     */
    @SqlAnnotation
    Integer deleteTreeNodeByIds(@Param("ids") String ids);
    /**
     * @author 邓康欣
     * @date 20200827
     * @param iconType 军标编号
     * @description 根据军标编号删除军标
     * @return 删除数据影响行数
     */
    @SqlAnnotation
    Integer delIconDataByIcontype(@Param("iconType") String iconType);
    /**
     * @author 邓康欣
     * @date 20200901
     * @description 根据guid数组删除武器记录数据
     * @param guid guid数组
     */
    @SqlAnnotation
    Integer deleteWeaponRecordDataByGuid(@Param("ids") List<String> guid,@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20200921
     * @param id 典型RCS的唯一编号
     * @description 根据编号删除典型RCS数据
     * @return 删除影响行数
     */
    @SqlAnnotation
    Integer deleteRcsDataById(@Param("id") Integer id);
    /**
     * @author 邓康欣
     * @date 20200921
     * @param id 典型速度的唯一编号
     * @description 根据编号删除典型速度数据
     * @return 删除影响行数
     */
    @SqlAnnotation
    Integer deleteSpeedDataById(@Param("id") Integer id);
    /**
     * @author 邓康欣
     * @date 20200921
     * @param id 典型高度的唯一编号
     * @description 根据编号删除典型高度数据
     * @return 删除影响行数
     */
    @SqlAnnotation
    Integer deleteHeightDataById(@Param("id") Integer id);
    @SqlAnnotation
    Integer deleteExtendAttributeById(@Param("guid") String guid,@Param("userId") String userId);
    /**
     * 删除武器与武器剖面关系数据
     *@author 徐佩
     *@date 2022/4/15 15:20
     *@param
     *@return java.lang.Integer
     */
    @SqlAnnotation
    Integer deleteWeaponProfileData(@Param("guid") String guid,@Param("componentNumber") String componentNumber,@Param("componentGuid") String componentGuid);
}
