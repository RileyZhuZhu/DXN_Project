package com.hsfw.dbmodule.entity;

import java.util.Date;

public class ScenarioContent {
    Integer scenarioId;
    String scenarioName;
    String scenarioDescription;
    String scenStream;
    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;
    /**
     * 对抗过程
     * */
    String confrontationProcess;
    //文件后缀
    private String fileSuffix;

    public String getConfrontationProcess() {
        return confrontationProcess;
    }

    public void setConfrontationProcess(String confrontationProcess) {
        this.confrontationProcess = confrontationProcess;
    }

    public Integer getScenarioId() {
        return scenarioId;
    }

    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }

    public String getScenarioDescription() {
        return scenarioDescription;
    }

    public void setScenarioDescription(String scenarioDescription) {
        this.scenarioDescription = scenarioDescription;
    }

    public String getScenStream() {
        return scenStream;
    }

    public void setScenStream(String scenStream) {
        this.scenStream = scenStream;
    }

    public String getScenarioName() {
        return scenarioName;
    }

    public void setScenarioName(String scenarioName) {
        this.scenarioName = scenarioName;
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

    public String getFileSuffix() {
        return fileSuffix;
    }

    public void setFileSuffix(String fileSuffix) {
        this.fileSuffix = fileSuffix;
    }


}
