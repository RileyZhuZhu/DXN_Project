package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.Date;

public class SystemDesignPlan {
    private Integer id;
    private Integer scenarioId;
    private String title;
    private String line;
    private String planDetail;
    private String createUser;
    private Date createDate;
    private String updateUser;
    private Date updateDate;

    public Integer getId() {
        return id;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public String getTitle() {
        return title;
    }
    public String getLine() {
        return line;
    }
    public String getPlanDetail() {
        return planDetail;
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
    public void setId(Integer id) {
        this.id = id;
    }
    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setLine(String line) {
        this.line = line;
    }
    public void setPlanDetail(String planDetail) {
        this.planDetail = planDetail;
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




}