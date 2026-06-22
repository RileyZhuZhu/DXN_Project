package com.hsfw.dbmodule.vo.wqzf;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * @title 定向能场景VO
 * @description 用于表示定向能场景的VO类
 * @author huangyy
 * @date 2026年1月07日
 * @version 1.0
 */
@ApiModel(description = "定向能场景VO")
public class EnergyDirectedScenarioVo implements Serializable {
     /**
     * 主键ID
     */
    @ApiModelProperty(value = "主键ID")
    private Integer id;
    
    /**
     * 作战场景名称
     */
    @ApiModelProperty(value = "作战场景名称")
    private String scenarioName;
    
    /**
     * 作战域（枚举：空中、天空等）
     */
    @ApiModelProperty(value = "作战域")
    private Integer combatDomain;

    /**
     * 作战域值
     */
    @ApiModelProperty(value = "作战域值")
    private String combatDomainValue;
    
    /**
     * 任务类型（枚举：防御、进攻等）
     */
    @ApiModelProperty(value = "任务类型")
    private Integer missionType;

    /**
     * 任务类型值
     */
    @ApiModelProperty(value = "任务类型值")
    private String missionTypeValue;
    
    /**
     * 战法训法策略
     */
    @ApiModelProperty(value = "战法训法策略")
    private String tactic;
    
    /**
     * 战法训法策略
     */
    @ApiModelProperty(value = "战法训法策略值")
    private String tacticValue;
    
    /**
     * 场景描述
     */
    @ApiModelProperty(value = "场景描述")
    private String scenarioDesc;
    
    /**
     * 图片
     */
    @ApiModelProperty(value = "图片")
    private String image;
    
    /**
     * 其他条件（天气、地形等）
     */
    @ApiModelProperty(value = "其他条件")
    private String otherConditions;
    
    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    
    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createUser;
    
    /**
     * 更新时间
     */
    @ApiModelProperty(value = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
    
    
    /**
     * 更新人
     */
    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty(value = "是否可编辑/删除 0:可，1：不可")
    private Integer isUpd = 0;

    @ApiModelProperty(value = "是否典型场景")
    private Integer isTypical;

    @Override
    public String toString() {
        return "EnergyDirectedScenario{" +
                "id=" + id +
                ", scenarioName='" + scenarioName + '\'' +
                ", combatDomain='" + combatDomain + '\'' +
                ", combatDomainValue='" + combatDomainValue + '\'' +
                ", missionType='" + missionType + '\'' +
                ", missionTypeValue='" + missionTypeValue + '\'' +
                ", scenarioDesc='" + scenarioDesc + '\'' +
                ", image='" + image + '\'' +
                ", otherConditions='" + otherConditions + '\'' +
                ", createTime=" + createTime +
                ", createUser='" + createUser + '\'' +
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
    public String getCombatDomainValue() {
        return combatDomainValue;
    }
    public Integer getMissionType() {
        return missionType;
    }
    public String getMissionTypeValue() {
        return missionTypeValue;
    }
    public String getTactic() {
        return tactic;
    }
    public String getTacticValue() {
        return tacticValue;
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
    public String getCreateUser() {
        return createUser;
    }
    public Date getUpdateTime() {
        return updateTime;
    }
    public String getUpdateUser() {
        return updateUser;
    }
    public Integer getIsUpd() {
        return isUpd;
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
    public void setCombatDomainValue(String combatDomainValue) {
        this.combatDomainValue = combatDomainValue;
    }
    public void setMissionType(Integer missionType) {
        this.missionType = missionType;
    }
    public void setMissionTypeValue(String missionTypeValue) {
        this.missionTypeValue = missionTypeValue;
    }
    public void setTactic(String tactic) {
        this.tactic = tactic;
    }
    public void setTacticValue(String tacticValue) {
        this.tacticValue = tacticValue;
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
    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }
    public void setIsUpd(Integer isUpd) {
        this.isUpd = isUpd;
    }
    public void setIsTypical(Integer isTypical) {
        this.isTypical = isTypical;
    }




}

