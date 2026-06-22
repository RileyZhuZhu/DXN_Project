package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class CommradiatefeatureComponentDO {
    private Integer id;

    private String guid;

    private Integer mode;

    private Integer status;

    private Integer type_mode;

    private Integer type_sent;

    private Double frequency;

    private Double pulse_width;

    private Boolean is_used_by;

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

    public Integer getMode() {
        return mode;
    }

    public void setMode(Integer mode) {
        this.mode = mode;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getType_mode() {
        return type_mode;
    }

    public void setType_mode(Integer type_mode) {
        this.type_mode = type_mode;
    }

    public Integer getType_sent() {
        return type_sent;
    }

    public void setType_sent(Integer type_sent) {
        this.type_sent = type_sent;
    }

    public Double getFrequency() {
        return frequency;
    }

    public void setFrequency(Double frequency) {
        this.frequency = frequency;
    }

    public Double getPulse_width() {
        return pulse_width;
    }

    public void setPulse_width(Double pulse_width) {
        this.pulse_width = pulse_width;
    }

    public Boolean getIs_used_by() {
        return is_used_by;
    }

    public void setIs_used_by(Boolean is_used_by) {
        this.is_used_by = is_used_by;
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