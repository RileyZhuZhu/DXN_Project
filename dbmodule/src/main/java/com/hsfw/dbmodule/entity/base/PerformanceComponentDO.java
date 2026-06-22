package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class PerformanceComponentDO {
    private Integer id;

    private String guid;

    private Integer altitudeband;

    private Integer throttle;

    private Integer speed;

    private Double altitudemin;

    private Double altitudemax;

    private Double consumption;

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

    public Integer getSpeed() {
        return speed;
    }

    public void setSpeed(Integer speed) {
        this.speed = speed;
    }

    public Double getAltitudemin() {
        return altitudemin;
    }

    public void setAltitudemin(Double altitudemin) {
        this.altitudemin = altitudemin;
    }

    public Double getAltitudemax() {
        return altitudemax;
    }

    public void setAltitudemax(Double altitudemax) {
        this.altitudemax = altitudemax;
    }

    public Double getConsumption() {
        return consumption;
    }

    public void setConsumption(Double consumption) {
        this.consumption = consumption;
    }

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid == null ? null : guid.trim();
    }

    public Integer getAltitudeband() {
        return altitudeband;
    }

    public void setAltitudeband(Integer altitudeband) {
        this.altitudeband = altitudeband;
    }

    public Integer getThrottle() {
        return throttle;
    }

    public void setThrottle(Integer throttle) {
        this.throttle = throttle;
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