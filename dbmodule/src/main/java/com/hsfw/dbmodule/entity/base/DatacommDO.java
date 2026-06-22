package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DatacommDO {
    private String guid;

    private Integer id;

    private Integer type;

    private Double range;

    private Integer channels;

    private Boolean isoptional;

    private Boolean weaponlinkrequiressensor;

    private Boolean hypothetical;

    private Integer parentdirid;

    private String name;

    private String comments;
    private Double halfrangeber;
    private Double quarterrangeber;//3quarterrangeber
    private Double halfrangeplr;
    private Double quarterrangeplr;//3quarterrangeplr
    private Integer bandwidth;
    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    private String remark;

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid == null ? null : guid.trim();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Double getRange() {
        return range;
    }

    public void setRange(Double range) {
        this.range = range;
    }

    public Integer getChannels() {
        return channels;
    }

    public void setChannels(Integer channels) {
        this.channels = channels;
    }

    public Boolean getIsoptional() {
        return isoptional;
    }

    public void setIsoptional(Boolean isoptional) {
        this.isoptional = isoptional;
    }

    public Boolean getWeaponlinkrequiressensor() {
        return weaponlinkrequiressensor;
    }

    public void setWeaponlinkrequiressensor(Boolean weaponlinkrequiressensor) {
        this.weaponlinkrequiressensor = weaponlinkrequiressensor;
    }

    public Boolean getHypothetical() {
        return hypothetical;
    }

    public void setHypothetical(Boolean hypothetical) {
        this.hypothetical = hypothetical;
    }

    public Integer getParentdirid() {
        return parentdirid;
    }

    public void setParentdirid(Integer parentdirid) {
        this.parentdirid = parentdirid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments == null ? null : comments.trim();
    }


    public Double getHalfrangeber() {
        return halfrangeber;
    }

    public void setHalfrangeber(Double halfrangeber) {
        this.halfrangeber = halfrangeber;
    }

    public Double getQuarterrangeber() {
        return quarterrangeber;
    }

    public void setQuarterrangeber(Double quarterrangeber) {
        this.quarterrangeber = quarterrangeber;
    }

    public Double getHalfrangeplr() {
        return halfrangeplr;
    }

    public void setHalfrangeplr(Double halfrangeplr) {
        this.halfrangeplr = halfrangeplr;
    }

    public Double getQuarterrangeplr() {
        return quarterrangeplr;
    }

    public void setQuarterrangeplr(Double quarterrangeplr) {
        this.quarterrangeplr = quarterrangeplr;
    }

    public Integer getBandwidth() {
        return bandwidth;
    }

    public void setBandwidth(Integer bandwidth) {
        this.bandwidth = bandwidth;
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
    public String getRemark() {
        return remark;
    }
    public void setRemark(String remark) {
        this.remark = remark;
    }


    public Boolean isHypothetical() {
        return hypothetical;
    }

    public Boolean isWeaponlinkrequiressensor() {
        return weaponlinkrequiressensor;
    }
}