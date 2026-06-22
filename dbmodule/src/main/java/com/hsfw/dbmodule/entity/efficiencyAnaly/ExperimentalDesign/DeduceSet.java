package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.Date;
import java.util.List;

public class DeduceSet {
    /**
     * 集体反应
     */
    private List collectResponse;
    /**
     * 认知水平
     */
    private String congnitLevel;
    /**
     * 想定当前时间
     */
    private Date currentTime;
    /**
     * 参数
     */
    private String factorName;
    /**
     * 模块类型
     */
    private String FactorTypeName;

    private int id;
    /**
     * 想定持续时间
     */
    private Date lastTime;
    /**
     * 推演方
     */
    private String side;
    /**
     * 对抗关系
     */
    private List sideRelationship;
    /**
     * 想定开始时间
     */
    private Date startTime;
    /**
     * 训练水平
     */
    private String trainLevel;
    /**
     * 想定id
     */
    private Integer scenarioId;
    /**
     * 水平值
     */
    private String LevelName;
    /**
     * 关联项
     */
    private Integer RelatedItemNumber;



    public List getCollectResponse() {
        return collectResponse;
    }
    public String getCongnitLevel() {
        return congnitLevel;
    }
    public Date getCurrentTime() {
        return currentTime;
    }
    public String getFactorName() {
        return factorName;
    }
    public String getFactorTypeName() {
        return FactorTypeName;
    }
    public int getId() {
        return id;
    }
    public Date getLastTime() {
        return lastTime;
    }
    public String getSide() {
        return side;
    }
    public List getSideRelationship() {
        return sideRelationship;
    }
    public Date getStartTime() {
        return startTime;
    }
    public String getTrainLevel() {
        return trainLevel;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public String getLevelName() {
        return LevelName;
    }
    public Integer getRelatedItemNumber() {
        return RelatedItemNumber;
    }
    public void setCollectResponse(List collectResponse) {
        this.collectResponse = collectResponse;
    }
    public void setCongnitLevel(String congnitLevel) {
        this.congnitLevel = congnitLevel;
    }
    public void setCurrentTime(Date currentTime) {
        this.currentTime = currentTime;
    }
    public void setFactorName(String factorName) {
        this.factorName = factorName;
    }
    public void setFactorTypeName(String FactorTypeName) {
        this.FactorTypeName = FactorTypeName;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setLastTime(Date lastTime) {
        this.lastTime = lastTime;
    }
    public void setSide(String side) {
        this.side = side;
    }
    public void setSideRelationship(List sideRelationship) {
        this.sideRelationship = sideRelationship;
    }
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }
    public void setTrainLevel(String trainLevel) {
        this.trainLevel = trainLevel;
    }
    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }
    public void setLevelName(String LevelName) {
        this.LevelName = LevelName;
    }
    public void setRelatedItemNumber(Integer RelatedItemNumber) {
        this.RelatedItemNumber = RelatedItemNumber;
    }




}
