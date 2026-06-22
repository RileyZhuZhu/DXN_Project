package com.hsfw.dbmodule.entity.wqzf;

import java.util.Date;

/**
 * @title 技术点指标打分表实体类
 * @description 对应数据库表energy_technological_source
 * @author huangyy
 * @date 2026年01月09日
 * @version 1.0
 */
public class EnergyTechnologicalSource {

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 操作人ID
     */
    private Integer userId;

    /**
     * 场景ID
     */
    private Integer scenarioId;

    /**
     * 场景评分记录
     */
    private Integer analysisId;

    /**
     * 技术点ID
     */
    private Integer technologicalId;

    /**
     * 指标ID
     */
    private Integer metricId;

    private String metricName;

    /**
     * 得分
     */
    private Double score;

    /**
     * 权重/打分
     */
    private Double weight;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新人
     */
    private String updateUser;

    /**
     * 更新时间
     */
    private Date updateTime;

    public Integer getId() {
        return id;
    }
    public Integer getUserId() {
        return userId;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public Integer getAnalysisId() {
        return analysisId;
    }
    public Integer getTechnologicalId() {
        return technologicalId;
    }
    public Integer getMetricId() {
        return metricId;
    }
    public String getMetricName() {
        return metricName;
    }
    public Double getScore() {
        return score;
    }
    public Double getWeight() {
        return weight;
    }
    public Date getCreateTime() {
        return createTime;
    }
    public String getUpdateUser() {
        return updateUser;
    }
    public Date getUpdateTime() {
        return updateTime;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }
    public void setAnalysisId(Integer analysisId) {
        this.analysisId = analysisId;
    }
    public void setTechnologicalId(Integer technologicalId) {
        this.technologicalId = technologicalId;
    }
    public void setMetricId(Integer metricId) {
        this.metricId = metricId;
    }
    public void setMetricName(String metricName) {
        this.metricName = metricName;
    }
    public void setScore(Double score) {
        this.score = score;
    }
    public void setWeight(Double weight) {
        this.weight = weight;
    }
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }




}