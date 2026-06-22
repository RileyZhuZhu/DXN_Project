package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class RadarradiatefeatureComponentDO {
    private Integer id;

    private String guid;

    private Integer mode;

    private Integer status;

    private Double frequency;

    private Double pluse_repetition_period;

    private Double pulse_width;

    private Double pluse_series_repetition_period;

    private Double pluse_series_width;

    private Double signal_spectral_width;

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

    public Double getFrequency() {
        return frequency;
    }

    public void setFrequency(Double frequency) {
        this.frequency = frequency;
    }

    public Double getPluse_repetition_period() {
        return pluse_repetition_period;
    }

    public void setPluse_repetition_period(Double pluse_repetition_period) {
        this.pluse_repetition_period = pluse_repetition_period;
    }

    public Double getPulse_width() {
        return pulse_width;
    }

    public void setPulse_width(Double pulse_width) {
        this.pulse_width = pulse_width;
    }

    public Double getPluse_series_repetition_period() {
        return pluse_series_repetition_period;
    }

    public void setPluse_series_repetition_period(Double pluse_series_repetition_period) {
        this.pluse_series_repetition_period = pluse_series_repetition_period;
    }

    public Double getPluse_series_width() {
        return pluse_series_width;
    }

    public void setPluse_series_width(Double pluse_series_width) {
        this.pluse_series_width = pluse_series_width;
    }

    public Double getSignal_spectral_width() {
        return signal_spectral_width;
    }

    public void setSignal_spectral_width(Double signal_spectral_width) {
        this.signal_spectral_width = signal_spectral_width;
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