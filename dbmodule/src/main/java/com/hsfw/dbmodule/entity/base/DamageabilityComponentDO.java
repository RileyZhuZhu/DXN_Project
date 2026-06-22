package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DamageabilityComponentDO {
    private Integer id;

    private String guid;

    private Integer rcs;

    private Integer speed;

    private Integer height;

    private Double maxrange;

    private Double minrange;

    private Double maxheight;

    private Double minheight;

    private Double maxapproachpoint;

    private Double maxfilghtpathangle;

    private Double maxhighlowangle;

    private Double averagespeed;

    private Integer ammunitionnum;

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

    public Double getMaxapproachpoint() {
        return maxapproachpoint;
    }

    public void setMaxapproachpoint(Double maxapproachpoint) {
        this.maxapproachpoint = maxapproachpoint;
    }

    public Double getMaxfilghtpathangle() {
        return maxfilghtpathangle;
    }

    public void setMaxfilghtpathangle(Double maxfilghtpathangle) {
        this.maxfilghtpathangle = maxfilghtpathangle;
    }

    public Double getMaxhighlowangle() {
        return maxhighlowangle;
    }

    public void setMaxhighlowangle(Double maxhighlowangle) {
        this.maxhighlowangle = maxhighlowangle;
    }

    public Double getAveragespeed() {
        return averagespeed;
    }

    public void setAveragespeed(Double averagespeed) {
        this.averagespeed = averagespeed;
    }

    public Integer getAmmunitionnum() {
        return ammunitionnum;
    }

    public void setAmmunitionnum(Integer ammunitionnum) {
        this.ammunitionnum = ammunitionnum;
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