package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DatamountDO {
    private String guid;

    private Integer id;

    private Integer armorgeneral;

    private Integer rof;

    private Integer capacity;

    private Integer magazinerof;

    private Integer magazinecapacity;

    private Double damagepoints;

    private Boolean logistic;

    private Boolean reservetarget;

    private Boolean canhotreload;

    private Integer availability;

    private Boolean trainable;

    private Boolean autonomous;

    private Boolean localcontrol;

    private Boolean hypothetical;

    private Integer cargo_type;

    private Double cargo_mass;

    private Double cargo_area;

    private Double cargo_crew;

    private Boolean cargo_paradropcapable;

    private Integer mobileunitcategory;

    private Integer parentdirid;

    private String name;

    private String comments;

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

    public Integer getArmorgeneral() {
        return armorgeneral;
    }

    public void setArmorgeneral(Integer armorgeneral) {
        this.armorgeneral = armorgeneral;
    }

    public Integer getRof() {
        return rof;
    }

    public void setRof(Integer rof) {
        this.rof = rof;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getMagazinerof() {
        return magazinerof;
    }

    public void setMagazinerof(Integer magazinerof) {
        this.magazinerof = magazinerof;
    }

    public Integer getMagazinecapacity() {
        return magazinecapacity;
    }

    public void setMagazinecapacity(Integer magazinecapacity) {
        this.magazinecapacity = magazinecapacity;
    }

    public Double getDamagepoints() {
        return damagepoints;
    }

    public void setDamagepoints(Double damagepoints) {
        this.damagepoints = damagepoints;
    }

    public Boolean getLogistic() {
        return logistic;
    }

    public void setLogistic(Boolean logistic) {
        this.logistic = logistic;
    }

    public Boolean getReservetarget() {
        return reservetarget;
    }

    public void setReservetarget(Boolean reservetarget) {
        this.reservetarget = reservetarget;
    }

    public Boolean getCanhotreload() {
        return canhotreload;
    }

    public void setCanhotreload(Boolean canhotreload) {
        this.canhotreload = canhotreload;
    }

    public Integer getAvailability() {
        return availability;
    }

    public void setAvailability(Integer availability) {
        this.availability = availability;
    }

    public Boolean getTrainable() {
        return trainable;
    }

    public void setTrainable(Boolean trainable) {
        this.trainable = trainable;
    }

    public Boolean getAutonomous() {
        return autonomous;
    }

    public void setAutonomous(Boolean autonomous) {
        this.autonomous = autonomous;
    }

    public Boolean getLocalcontrol() {
        return localcontrol;
    }

    public void setLocalcontrol(Boolean localcontrol) {
        this.localcontrol = localcontrol;
    }

    public Boolean getHypothetical() {
        return hypothetical;
    }

    public void setHypothetical(Boolean hypothetical) {
        this.hypothetical = hypothetical;
    }

    public Integer getCargo_type() {
        return cargo_type;
    }

    public void setCargo_type(Integer cargo_type) {
        this.cargo_type = cargo_type;
    }

    public Double getCargo_mass() {
        return cargo_mass;
    }

    public void setCargo_mass(Double cargo_mass) {
        this.cargo_mass = cargo_mass;
    }

    public Double getCargo_area() {
        return cargo_area;
    }

    public void setCargo_area(Double cargo_area) {
        this.cargo_area = cargo_area;
    }

    public Double getCargo_crew() {
        return cargo_crew;
    }

    public void setCargo_crew(Double cargo_crew) {
        this.cargo_crew = cargo_crew;
    }

    public Boolean getCargo_paradropcapable() {
        return cargo_paradropcapable;
    }

    public void setCargo_paradropcapable(Boolean cargo_paradropcapable) {
        this.cargo_paradropcapable = cargo_paradropcapable;
    }

    public Integer getMobileunitcategory() {
        return mobileunitcategory;
    }

    public void setMobileunitcategory(Integer mobileunitcategory) {
        this.mobileunitcategory = mobileunitcategory;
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

    public Boolean isCargo_paradropcapable() {
        return cargo_paradropcapable;
    }

    public Boolean isHypothetical() {
        return hypothetical;
    }

    public Boolean isLocalcontrol() {
        return localcontrol;
    }

    public Boolean isAutonomous() {
        return autonomous;
    }

    public Boolean isTrainable() {
        return trainable;
    }

    public Boolean isCanhotreload() {
        return canhotreload;
    }

    public Boolean isReservetarget() {
        return reservetarget;
    }

    public Boolean isLogistic() {
        return logistic;
    }
}