package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class WraComponentDO {
    private Integer id;

    private String guid;

    private Integer codeid;

    private Integer weaponqty;

    private Integer shooterqty;

    private Integer selfdefencerange;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid == null ? null : guid.trim();
    }

    public Integer getCodeid() {
        return codeid;
    }

    public void setCodeid(Integer codeid) {
        this.codeid = codeid;
    }

    public Integer getWeaponqty() {
        return weaponqty;
    }

    public void setWeaponqty(Integer weaponqty) {
        this.weaponqty = weaponqty;
    }

    public Integer getShooterqty() {
        return shooterqty;
    }

    public void setShooterqty(Integer shooterqty) {
        this.shooterqty = shooterqty;
    }

    public Integer getSelfdefencerange() {
        return selfdefencerange;
    }

    public void setSelfdefencerange(Integer selfdefencerange) {
        this.selfdefencerange = selfdefencerange;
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
}