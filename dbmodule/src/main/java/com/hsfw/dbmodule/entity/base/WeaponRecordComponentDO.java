package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class WeaponRecordComponentDO {
    private Integer id;

    private String guid;

    private Integer componentid;

    private String componentguid;

    private Integer defaultload;
    private Integer maxload;
    private Integer rof;
    private Integer multiple;
    private Integer deprecated;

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
        this.componentguid = componentguid;
    }

    public Integer getDefaultload() {
        return defaultload;
    }

    public void setDefaultload(Integer defaultload) {
        this.defaultload = defaultload;
    }

    public Integer getMaxload() {
        return maxload;
    }

    public void setMaxload(Integer maxload) {
        this.maxload = maxload;
    }

    public Integer getRof() {
        return rof;
    }

    public void setRof(Integer rof) {
        this.rof = rof;
    }

    public Integer getMultiple() {
        return multiple;
    }

    public void setMultiple(Integer multiple) {
        this.multiple = multiple;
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

    public Integer getDeprecated() {
        return deprecated;
    }

    public void setDeprecated(Integer deprecated) {
        this.deprecated = deprecated;
    }
}
