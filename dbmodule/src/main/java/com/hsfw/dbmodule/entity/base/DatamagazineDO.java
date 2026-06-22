package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DatamagazineDO {
    private String guid;

    private Integer id;

    private Integer armorgeneral;

    private Integer rof;

    private Integer capacity;

    private Boolean aviationmagazine;

    private Boolean hypothetical;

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

    public Boolean getAviationmagazine() {
        return aviationmagazine;
    }

    public void setAviationmagazine(Boolean aviationmagazine) {
        this.aviationmagazine = aviationmagazine;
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

    public Boolean isAviationmagazine() {
        return aviationmagazine;
    }
}