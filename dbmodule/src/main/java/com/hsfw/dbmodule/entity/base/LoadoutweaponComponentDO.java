package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class LoadoutweaponComponentDO {
    private Integer id;

    private String guid;

    private Integer componentnumber;

    private Integer componentid;

    private String componentguid;

    private Boolean optional;

    private Boolean internal;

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

    public Integer getComponentnumber() {
        return componentnumber;
    }

    public void setComponentnumber(Integer componentnumber) {
        this.componentnumber = componentnumber;
    }

    public Integer getComponentid() {
        return componentid;
    }

    public void setComponentid(Integer componentid) {
        this.componentid = componentid;
    }

    public String getComponentguid() {
        return componentguid;
    }

    public void setComponentguid(String componentguid) {
        this.componentguid = componentguid == null ? null : componentguid.trim();
    }

    public Boolean getOptional() {
        return optional;
    }

    public void setOptional(Boolean optional) {
        this.optional = optional;
    }

    public Boolean getInternal() {
        return internal;
    }

    public void setInternal(Boolean internal) {
        this.internal = internal;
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

    public Boolean isInternal() {
        return internal;
    }

    public Boolean isOptional() {
        return optional;
    }
}