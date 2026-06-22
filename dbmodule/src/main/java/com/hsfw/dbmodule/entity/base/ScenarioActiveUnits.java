package com.hsfw.dbmodule.entity.base;


import java.util.Date;

public class ScenarioActiveUnits {
    private Integer id;
    //想定id
    private Integer scenarioId;
    //推演方
    private String side;
    //推演方id
    private String sideId;
    //作战编成名称
    private String orbatName;
    //单元名称
    private String activeUnitsName;
    //单元guid
    private String guid;
    //经度
    private String pointLon;
    //维度
    private String pointLat;
    //高度
    private String pointCA;
    //
    private String createUser;
    //
    private Date createDate;
    //
    private String updateUser;
    //
    private Date updateDate;

    private String IconType;

    private String unitId;

    private Object iconimage;
    //单元实体及组件信息
    private String unitEntityCompoennts;
    //单元其他默认信息
    private String unitEntityOther;
    //数据类型
    private String type;
    //模块类型
    private String modelType;
    //条令
    private String Doctrine;

    private String parentId;

    private Integer show;
    //是否分组
    private Integer flag;


    public Integer getId() {
        return id;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public String getSide() {
        return side;
    }
    public String getSideId() {
        return sideId;
    }
    public String getOrbatName() {
        return orbatName;
    }
    public String getActiveUnitsName() {
        return activeUnitsName;
    }
    public String getGuid() {
        return guid;
    }
    public String getPointLon() {
        return pointLon;
    }
    public String getPointLat() {
        return pointLat;
    }
    public String getPointCA() {
        return pointCA;
    }
    public String getCreateUser() {
        return createUser;
    }
    public Date getCreateDate() {
        return createDate;
    }
    public String getUpdateUser() {
        return updateUser;
    }
    public Date getUpdateDate() {
        return updateDate;
    }
    public String getIconType() {
        return IconType;
    }
    public String getUnitId() {
        return unitId;
    }
    public Object getIconimage() {
        return iconimage;
    }
    public String getUnitEntityCompoennts() {
        return unitEntityCompoennts;
    }
    public String getUnitEntityOther() {
        return unitEntityOther;
    }
    public String getType() {
        return type;
    }
    public String getModelType() {
        return modelType;
    }
    public String getDoctrine() {
        return Doctrine;
    }
    public String getParentId() {
        return parentId;
    }
    public Integer getShow() {
        return show;
    }
    public Integer getFlag() {
        return flag;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }
    public void setSide(String side) {
        this.side = side;
    }
    public void setSideId(String sideId) {
        this.sideId = sideId;
    }
    public void setOrbatName(String orbatName) {
        this.orbatName = orbatName;
    }
    public void setActiveUnitsName(String activeUnitsName) {
        this.activeUnitsName = activeUnitsName;
    }
    public void setGuid(String guid) {
        this.guid = guid;
    }
    public void setPointLon(String pointLon) {
        this.pointLon = pointLon;
    }
    public void setPointLat(String pointLat) {
        this.pointLat = pointLat;
    }
    public void setPointCA(String pointCA) {
        this.pointCA = pointCA;
    }
    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }
    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }
    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }
    public void setIconType(String IconType) {
        this.IconType = IconType;
    }
    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }
    public void setIconimage(Object iconimage) {
        this.iconimage = iconimage;
    }
    public void setUnitEntityCompoennts(String unitEntityCompoennts) {
        this.unitEntityCompoennts = unitEntityCompoennts;
    }
    public void setUnitEntityOther(String unitEntityOther) {
        this.unitEntityOther = unitEntityOther;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setModelType(String modelType) {
        this.modelType = modelType;
    }
    public void setDoctrine(String Doctrine) {
        this.Doctrine = Doctrine;
    }
    public void setParentId(String parentId) {
        this.parentId = parentId;
    }
    public void setShow(Integer show) {
        this.show = show;
    }
    public void setFlag(Integer flag) {
        this.flag = flag;
    }




}
