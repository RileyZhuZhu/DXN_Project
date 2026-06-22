package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.Date;

public class SystemDesignLevel {
    private Integer id;
    private String name;
    private String standardId;
    private Integer paramId;
    private String createUser;
    private Date createDate;
    private String updateUser;
    private Date updateDate;

    public Integer getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getStandardId() {
        return standardId;
    }
    public Integer getParamId() {
        return paramId;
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
    public void setName(String name) {
        this.name = name;
    }
    public void setStandardId(String standardId) {
        this.standardId = standardId;
    }
    public void setParamId(Integer paramId) {
        this.paramId = paramId;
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