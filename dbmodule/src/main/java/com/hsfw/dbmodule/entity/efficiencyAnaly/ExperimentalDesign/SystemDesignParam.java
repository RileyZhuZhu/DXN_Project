package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.Date;

public class SystemDesignParam {
    private Integer id;
    private String name;
    private String paramId;
    private Integer paramType;
    private Integer relatedItems;
    private Integer levelNum;
    private Integer scenarioId;
    private String correlationName;
    private String createUser;
    private Date createDate;
    private String updateUser;
    private Date updateDate;
    private String levelIds;

    public Integer getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getParamId() {
        return paramId;
    }
    public Integer getParamType() {
        return paramType;
    }
    public Integer getRelatedItems() {
        return relatedItems;
    }
    public Integer getLevelNum() {
        return levelNum;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public String getCorrelationName() {
        return correlationName;
    }
    public String getCreateUser() {
        return createUser;
    }
    public Date getCreateDate() {
        return createDate;
    }
    public String getUpdateUser() {
        return updateUser;
    }
    public Date getUpdateDate() {
        return updateDate;
    }
    public String getLevelIds() {
        return levelIds;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setParamId(String paramId) {
        this.paramId = paramId;
    }
    public void setParamType(Integer paramType) {
        this.paramType = paramType;
    }
    public void setRelatedItems(Integer relatedItems) {
        this.relatedItems = relatedItems;
    }
    public void setLevelNum(Integer levelNum) {
        this.levelNum = levelNum;
    }
    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }
    public void setCorrelationName(String correlationName) {
        this.correlationName = correlationName;
    }
    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }
    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }
    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }
    public void setLevelIds(String levelIds) {
        this.levelIds = levelIds;
    }




}