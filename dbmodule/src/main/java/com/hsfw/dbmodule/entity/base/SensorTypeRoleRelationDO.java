package com.hsfw.dbmodule.entity.base;


import java.util.Date;

public class SensorTypeRoleRelationDO {
    private Integer id;
    private Integer sensorTypeId;
    private Integer sensorRoleId;
    private String createUser;
    private String updateUser;
    private Date createDate;
    private Date updateDate;

    public Integer getId() {
        return id;
    }
    public Integer getSensorTypeId() {
        return sensorTypeId;
    }
    public Integer getSensorRoleId() {
        return sensorRoleId;
    }
    public String getCreateUser() {
        return createUser;
    }
    public String getUpdateUser() {
        return updateUser;
    }
    public Date getCreateDate() {
        return createDate;
    }
    public Date getUpdateDate() {
        return updateDate;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setSensorTypeId(Integer sensorTypeId) {
        this.sensorTypeId = sensorTypeId;
    }
    public void setSensorRoleId(Integer sensorRoleId) {
        this.sensorRoleId = sensorRoleId;
    }
    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }
    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }
    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }




}
