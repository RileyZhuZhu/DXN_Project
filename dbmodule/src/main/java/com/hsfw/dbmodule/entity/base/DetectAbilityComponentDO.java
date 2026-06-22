package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DetectAbilityComponentDO {
    private Integer id;

    private String guid;

    private Integer rcs;

    private Integer speed;

    private Integer height;

    private Double maxrange;

    private Double minrange;

    private Double maxheight;

    private Double minheight;

    private Double maxheightangle;

    private Double minheightangle;

    private Double maxheadingangle;

    private Double minheadingangle;

    private Double frameheight;

    private Double accuracy;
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

    public Integer getRcs() {
        return rcs;
    }

    public void setRcs(Integer rcs) {
        this.rcs = rcs;
    }

    public Integer getSpeed() {
        return speed;
    }

    public void setSpeed(Integer speed) {
        this.speed = speed;
    }

    public Integer getHeight() {
        return height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    public Double getMaxrange() {
        return maxrange;
    }

    public void setMaxrange(Double maxrange) {
        this.maxrange = maxrange;
    }

    public Double getMinrange() {
        return minrange;
    }

    public void setMinrange(Double minrange) {
        this.minrange = minrange;
    }

    public Double getMaxheight() {
        return maxheight;
    }

    public void setMaxheight(Double maxheight) {
        this.maxheight = maxheight;
    }

    public Double getMinheight() {
        return minheight;
    }

    public void setMinheight(Double minheight) {
        this.minheight = minheight;
    }

    public Double getMaxheightangle() {
        return maxheightangle;
    }

    public void setMaxheightangle(Double maxheightangle) {
        this.maxheightangle = maxheightangle;
    }

    public Double getMinheightangle() {
        return minheightangle;
    }

    public void setMinheightangle(Double minheightangle) {
        this.minheightangle = minheightangle;
    }

    public Double getMaxheadingangle() {
        return maxheadingangle;
    }

    public void setMaxheadingangle(Double maxheadingangle) {
        this.maxheadingangle = maxheadingangle;
    }

    public Double getMinheadingangle() {
        return minheadingangle;
    }

    public void setMinheadingangle(Double minheadingangle) {
        this.minheadingangle = minheadingangle;
    }

    public Double getFrameheight() {
        return frameheight;
    }

    public void setFrameheight(Double frameheight) {
        this.frameheight = frameheight;
    }

    public Double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(Double accuracy) {
        this.accuracy = accuracy;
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