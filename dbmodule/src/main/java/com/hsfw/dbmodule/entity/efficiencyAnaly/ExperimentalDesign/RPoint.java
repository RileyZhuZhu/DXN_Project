package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;


public class RPoint {
    private Integer id;
    private String side;
    private Integer scenarioId;
    private String name;
    private String guid;
    private String lon;
    private String lat;
    private String alt;
    private String ih;
    private Integer bt;
    private String isShow;
    private String areaGuid;

    public Integer getId() {
        return id;
    }
    public String getSide() {
        return side;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public String getName() {
        return name;
    }
    public String getGuid() {
        return guid;
    }
    public String getLon() {
        return lon;
    }
    public String getLat() {
        return lat;
    }
    public String getAlt() {
        return alt;
    }
    public String getIh() {
        return ih;
    }
    public Integer getBt() {
        return bt;
    }
    public String getIsShow() {
        return isShow;
    }
    public String getAreaGuid() {
        return areaGuid;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setSide(String side) {
        this.side = side;
    }
    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setGuid(String guid) {
        this.guid = guid;
    }
    public void setLon(String lon) {
        this.lon = lon;
    }
    public void setLat(String lat) {
        this.lat = lat;
    }
    public void setAlt(String alt) {
        this.alt = alt;
    }
    public void setIh(String ih) {
        this.ih = ih;
    }
    public void setBt(Integer bt) {
        this.bt = bt;
    }
    public void setIsShow(String isShow) {
        this.isShow = isShow;
    }
    public void setAreaGuid(String areaGuid) {
        this.areaGuid = areaGuid;
    }




}
