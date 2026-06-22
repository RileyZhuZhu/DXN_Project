package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class CommComponentDO {
    private Integer id;

    private String guid;

    private Integer componentnumber;

    private Integer componentid;

    private String componentguid;

    private Boolean parentspecific;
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

    public Boolean getParentspecific() {
        return parentspecific;
    }

    public void setParentspecific(Boolean parentspecific) {
        this.parentspecific = parentspecific;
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

    public Boolean isParentspecific() {
        return parentspecific;
    }
}