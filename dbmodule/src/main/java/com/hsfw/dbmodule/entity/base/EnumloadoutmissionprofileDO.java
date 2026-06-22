package com.hsfw.dbmodule.entity.base;

import java.io.Serializable;
import java.util.Date;

/**
 * enumloadoutmissionprofile
 * @author 
 */
public class EnumloadoutmissionprofileDO implements Serializable {
    /**
     * id编号
     */
    private Integer id;
    /**
     * guid编号
     */
    private String guid;
    /**
     * 描述了挂载的用途，任务剖面（如高高低）特征，和各类属性值。
     */
    private String description;
    /**
     * 备注
     */
    private String comment;
    /**
     * 最大集结时间，飞机从起飞到抵达进入巡航点前所需的最大时间
     */
    private Double formuptime;

    /**
     * 飞机在集结阶段结束前所需到达的高度
     */
    private Double formupaltitude;

    /**
     * 飞机在出航巡航阶段的高度
     */
    private Double cruisealtitudeingress;

    /**
     * 巡航段是否地形跟随（去程）
     */
    private Boolean cruisealtitudeingressterrainfollowing;

    /**
     * 返程巡航高度
     */
    private Double cruisealtitudeegress;

    /**
     * 巡航段是否地形跟随（返程）
     */
    private Boolean cruisealtitudeegressterrainfollowing;

    /**
     * 巡航段油门（去程）
     */
    private Double cruisethrottlesettingingress;

    /**
     * 巡航段油门（返程）
     */
    private Double cruisethrottlesettingegress;

    /**
     * 是否单程巡航（预留接口）
     */
    private Boolean cruiseonewayonly;

    /**
     * 是否巡航在最优高度，如果设置此项，则在飞机决策模型中，高度由该机型最低油门自动确定。
     */
    private Boolean cruiseatoptimumaltitude;

    /**
     * 攻击段退出高度
     */
    private Double attackaltitudeegress;

    /**
     * 攻击退出段是否地形跟随
     */
    private Boolean attackaltitudeegressterrainfollowing;

    /**
     * 攻击进入段高度
     */
    private Double attackaltitudeingress;

    /**
     * 攻击进入段是否地形跟随
     */
    private Boolean attackaltitudeingressterrainfollowing;

    /**
     * 攻击油门设置。油门取值见enumpropulsionthrottle。
     */
    private Double attackthrottlesetting;

    /**
     * 攻击进入距离
     */
    private Double attackdistanceingress;

    /**
     * 攻击退出距离
     */
    private Double attackdistanceegress;

    /**
     * 最大距离投弹
     */
    private Boolean dropbombsatmaxrange;

    /**
     * 在攻击阵位的高度
     */
    private Double stationaltitude;

    /**
     * 攻击阵位是否地形跟随
     */
    private Boolean stationaltitudeterrainfollowing;

    /**
     * 攻击阵位油门
     */
    private Double stationthrottlesetting;

    /**
     * 预留接口
     */
    private Double combataltitude;

    /**
     * 预留接口
     */
    private Double combatthrottlesetting;

    /**
     * 预留接口
     */
    private Double combatduration;

    /**
     * 储备燃油比例，飞机储备燃油量占总油量的百分比（单位：%）
     */
    private Double reservepercentage;

    /**
     * 低速飞行时间，（单位：分钟）
     */
    private Double reserveloitertime;

    /**
     * 飞机低速航行的高度
     */
    private Double reserveloiteraltitude;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    private String remark;

    private static final long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Double getFormuptime() {
        return formuptime;
    }

    public void setFormuptime(Double formuptime) {
        this.formuptime = formuptime;
    }

    public Double getFormupaltitude() {
        return formupaltitude;
    }

    public void setFormupaltitude(Double formupaltitude) {
        this.formupaltitude = formupaltitude;
    }

    public Double getCruisealtitudeingress() {
        return cruisealtitudeingress;
    }

    public void setCruisealtitudeingress(Double cruisealtitudeingress) {
        this.cruisealtitudeingress = cruisealtitudeingress;
    }

    public Boolean getCruisealtitudeingressterrainfollowing() {
        return cruisealtitudeingressterrainfollowing;
    }

    public void setCruisealtitudeingressterrainfollowing(Boolean cruisealtitudeingressterrainfollowing) {
        this.cruisealtitudeingressterrainfollowing = cruisealtitudeingressterrainfollowing;
    }

    public Double getCruisealtitudeegress() {
        return cruisealtitudeegress;
    }

    public void setCruisealtitudeegress(Double cruisealtitudeegress) {
        this.cruisealtitudeegress = cruisealtitudeegress;
    }

    public Boolean getCruisealtitudeegressterrainfollowing() {
        return cruisealtitudeegressterrainfollowing;
    }

    public void setCruisealtitudeegressterrainfollowing(Boolean cruisealtitudeegressterrainfollowing) {
        this.cruisealtitudeegressterrainfollowing = cruisealtitudeegressterrainfollowing;
    }

    public Double getCruisethrottlesettingingress() {
        return cruisethrottlesettingingress;
    }

    public void setCruisethrottlesettingingress(Double cruisethrottlesettingingress) {
        this.cruisethrottlesettingingress = cruisethrottlesettingingress;
    }

    public Double getCruisethrottlesettingegress() {
        return cruisethrottlesettingegress;
    }

    public void setCruisethrottlesettingegress(Double cruisethrottlesettingegress) {
        this.cruisethrottlesettingegress = cruisethrottlesettingegress;
    }

    public Boolean getCruiseonewayonly() {
        return cruiseonewayonly;
    }

    public void setCruiseonewayonly(Boolean cruiseonewayonly) {
        this.cruiseonewayonly = cruiseonewayonly;
    }

    public Boolean getCruiseatoptimumaltitude() {
        return cruiseatoptimumaltitude;
    }

    public void setCruiseatoptimumaltitude(Boolean cruiseatoptimumaltitude) {
        this.cruiseatoptimumaltitude = cruiseatoptimumaltitude;
    }

    public Double getAttackaltitudeegress() {
        return attackaltitudeegress;
    }

    public void setAttackaltitudeegress(Double attackaltitudeegress) {
        this.attackaltitudeegress = attackaltitudeegress;
    }

    public Boolean getAttackaltitudeegressterrainfollowing() {
        return attackaltitudeegressterrainfollowing;
    }

    public void setAttackaltitudeegressterrainfollowing(Boolean attackaltitudeegressterrainfollowing) {
        this.attackaltitudeegressterrainfollowing = attackaltitudeegressterrainfollowing;
    }

    public Double getAttackaltitudeingress() {
        return attackaltitudeingress;
    }

    public void setAttackaltitudeingress(Double attackaltitudeingress) {
        this.attackaltitudeingress = attackaltitudeingress;
    }

    public Boolean getAttackaltitudeingressterrainfollowing() {
        return attackaltitudeingressterrainfollowing;
    }

    public void setAttackaltitudeingressterrainfollowing(Boolean attackaltitudeingressterrainfollowing) {
        this.attackaltitudeingressterrainfollowing = attackaltitudeingressterrainfollowing;
    }

    public Double getAttackthrottlesetting() {
        return attackthrottlesetting;
    }

    public void setAttackthrottlesetting(Double attackthrottlesetting) {
        this.attackthrottlesetting = attackthrottlesetting;
    }

    public Double getAttackdistanceingress() {
        return attackdistanceingress;
    }

    public void setAttackdistanceingress(Double attackdistanceingress) {
        this.attackdistanceingress = attackdistanceingress;
    }

    public Double getAttackdistanceegress() {
        return attackdistanceegress;
    }

    public void setAttackdistanceegress(Double attackdistanceegress) {
        this.attackdistanceegress = attackdistanceegress;
    }

    public Boolean getDropbombsatmaxrange() {
        return dropbombsatmaxrange;
    }

    public void setDropbombsatmaxrange(Boolean dropbombsatmaxrange) {
        this.dropbombsatmaxrange = dropbombsatmaxrange;
    }

    public Double getStationaltitude() {
        return stationaltitude;
    }

    public void setStationaltitude(Double stationaltitude) {
        this.stationaltitude = stationaltitude;
    }

    public Boolean getStationaltitudeterrainfollowing() {
        return stationaltitudeterrainfollowing;
    }

    public void setStationaltitudeterrainfollowing(Boolean stationaltitudeterrainfollowing) {
        this.stationaltitudeterrainfollowing = stationaltitudeterrainfollowing;
    }

    public Double getStationthrottlesetting() {
        return stationthrottlesetting;
    }

    public void setStationthrottlesetting(Double stationthrottlesetting) {
        this.stationthrottlesetting = stationthrottlesetting;
    }

    public Double getCombataltitude() {
        return combataltitude;
    }

    public void setCombataltitude(Double combataltitude) {
        this.combataltitude = combataltitude;
    }

    public Double getCombatthrottlesetting() {
        return combatthrottlesetting;
    }

    public void setCombatthrottlesetting(Double combatthrottlesetting) {
        this.combatthrottlesetting = combatthrottlesetting;
    }

    public Double getCombatduration() {
        return combatduration;
    }

    public void setCombatduration(Double combatduration) {
        this.combatduration = combatduration;
    }

    public Double getReservepercentage() {
        return reservepercentage;
    }

    public void setReservepercentage(Double reservepercentage) {
        this.reservepercentage = reservepercentage;
    }

    public Double getReserveloitertime() {
        return reserveloitertime;
    }

    public void setReserveloitertime(Double reserveloitertime) {
        this.reserveloitertime = reserveloitertime;
    }

    public Double getReserveloiteraltitude() {
        return reserveloiteraltitude;
    }

    public void setReserveloiteraltitude(Double reserveloiteraltitude) {
        this.reserveloiteraltitude = reserveloiteraltitude;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public String getUpdateUser() {
        return updateUser;
    }

    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Boolean isStationaltitudeterrainfollowing() {
        return stationaltitudeterrainfollowing;
    }

    public Boolean isDropbombsatmaxrange() {
        return dropbombsatmaxrange;
    }

    public Boolean isAttackaltitudeingressterrainfollowing() {
        return attackaltitudeingressterrainfollowing;
    }

    public Boolean isAttackaltitudeegressterrainfollowing() {
        return attackaltitudeegressterrainfollowing;
    }

    public Boolean isCruiseatoptimumaltitude() {
        return cruiseatoptimumaltitude;
    }

    public Boolean isCruiseonewayonly() {
        return cruiseonewayonly;
    }

    public Boolean isCruisealtitudeegressterrainfollowing() {
        return cruisealtitudeegressterrainfollowing;
    }

    public Boolean isCruisealtitudeingressterrainfollowing() {
        return cruisealtitudeingressterrainfollowing;
    }
}