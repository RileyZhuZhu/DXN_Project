package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.Date;

public class SystemDesignLevelDetail {
    private Integer id;
    private String name;
    private String side;
    private String modify;
    private String sideId;
    private Integer levelId;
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
    public String getSide() {
        return side;
    }
    public String getModify() {
        return modify;
    }
    public String getSideId() {
        return sideId;
    }
    public Integer getLevelId() {
        return levelId;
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
    public void setSide(String side) {
        this.side = side;
    }
    public void setModify(String modify) {
        this.modify = modify;
    }
    public void setSideId(String sideId) {
        this.sideId = sideId;
    }
    public void setLevelId(Integer levelId) {
        this.levelId = levelId;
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