package com.hsfw.dbmodule.entity.wqzf;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * @title 定向能作战场景实体类
 * @description 定义定向能作战场景的属性和行为
 * @author huangyy
 * @date 2025年12月12日
 * @version 1.0
 */
public class EnergyDirectedScenario {
    /**
     * 主键ID
     */
    private Integer id;
    
    /**
     * 作战场景名称
     */
    private String scenarioName;
    
    /**
     * 作战域（枚举：空中、天空等）
     */
    private Integer combatDomain;
    
    /**
     * 任务类型（枚举：防御、进攻等）
     */
    private Integer missionType;
    
    /**
     * 战法训法策略
     */
    private String tactic;
    
    /**
     * 场景描述
     */
    private String scenarioDesc;
    
    /**
     * 图片
     */
    private String image;
    
    /**
     * 其他条件（天气、地形等）
     */
    private String otherConditions;
    
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    
    /**
     * 创建人ID
     */
    private Integer createUserId;
    
    /**
     * 创建人
     */
    private String createUser;
    
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
    
    /**
     * 更新人ID
     */
    private Integer updateUserId;
    
    /**
     * 更新人
     */
    private String updateUser;
    
    /**
     * 软删除（0-正常，1-删除）
     */
    private Short deleteFlag;
    
    /**
     * 是否为典型场景（1-是，0-否）
     */
    private Integer isTypical;
    
    @Override
    public String toString() {
        return "EnergyDirectedScenario{" +
                "id=" + id +
                ", scenarioName='" + scenarioName + '\'' +
                ", combatDomain='" + combatDomain + '\'' +
                ", missionType='" + missionType + '\'' +
                ", tactic='" + tactic + '\'' +
                ", scenarioDesc='" + scenarioDesc + '\'' +
                ", image='" + image + '\'' +
                ", otherConditions='" + otherConditions + '\'' +
                ", createTime=" + createTime +
                ", createUserId=" + createUserId +
                ", createUser='" + createUser + '\'' +
                ", updateTime=" + updateTime +
                ", updateUserId=" + updateUserId +
                ", updateUser='" + updateUser + '\'' +
                ", deleteFlag=" + deleteFlag +
                ", isTypical=" + isTypical +
                '}';
    }

    public Integer getId() {
        return id;
    }
    public String getScenarioName() {
        return scenarioName;
    }
    public Integer getCombatDomain() {
        return combatDomain;
    }
    public Integer getMissionType() {
        return missionType;
    }
    public String getTactic() {
        return tactic;
    }
    public String getScenarioDesc() {
        return scenarioDesc;
    }
    public String getImage() {
        return image;
    }
    public String getOtherConditions() {
        return otherConditions;
    }
    public Date getCreateTime() {
        return createTime;
    }
    public Integer getCreateUserId() {
        return createUserId;
    }
    public Date getUpdateTime() {
        return updateTime;
    }
    public Integer getUpdateUserId() {
        return updateUserId;
    }
    public Short getDeleteFlag() {
        return deleteFlag;
    }
    public Integer getIsTypical() {
        return isTypical;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setScenarioName(String scenarioName) {
        this.scenarioName = scenarioName;
    }
    public void setCombatDomain(Integer combatDomain) {
        this.combatDomain = combatDomain;
    }
    public void setMissionType(Integer missionType) {
        this.missionType = missionType;
    }
    public void setTactic(String tactic) {
        this.tactic = tactic;
    }
    public void setScenarioDesc(String scenarioDesc) {
        this.scenarioDesc = scenarioDesc;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public void setOtherConditions(String otherConditions) {
        this.otherConditions = otherConditions;
    }
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    public void setCreateUserId(Integer createUserId) {
        this.createUserId = createUserId;
    }
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    public void setUpdateUserId(Integer updateUserId) {
        this.updateUserId = updateUserId;
    }
    public void setDeleteFlag(Short deleteFlag) {
        this.deleteFlag = deleteFlag;
    }
    public void setIsTypical(Integer isTypical) {
        this.isTypical = isTypical;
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
}
