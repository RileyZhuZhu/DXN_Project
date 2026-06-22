
package com.hsfw.dbmodule.entity.wqzf;

import java.util.Date;

/**
 * @title 作战场景分解环节  
 * @description 对应数据库表energy_scenario_step
 * @author huangyy
 * @date 2024年01月01日
 * @version 1.0
 */
public class EnergyScenarioStep {

    /**
     * 步骤ID
     */
    private Integer id;

    /**
     * 关联作战场景ID
     */
    private Integer scenarioId;

    /**
     * 步骤序号
     */
    private Integer stepOrder;

    /**
     * 步骤名称
     */
    private String stepName;

    /**
     * 步骤描述
     */
    private String stepDesc;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    public Integer getId() {
        return id;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public Integer getStepOrder() {
        return stepOrder;
    }
    public String getStepName() {
        return stepName;
    }
    public String getStepDesc() {
        return stepDesc;
    }
    public Date getCreateTime() {
        return createTime;
    }
    public Date getUpdateTime() {
        return updateTime;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }
    public void setStepOrder(Integer stepOrder) {
        this.stepOrder = stepOrder;
    }
    public void setStepName(String stepName) {
        this.stepName = stepName;
    }
    public void setStepDesc(String stepDesc) {
        this.stepDesc = stepDesc;
    }
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }




}