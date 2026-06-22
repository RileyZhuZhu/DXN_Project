package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DatapropulsionDO {
    private String guid;

    private Integer id;

    private Integer type;

    private Boolean hypothetical;

    private Double numberofengines;

    private Double thrustperenginemilitary;

    private Double thrustperengineafterburner;

    private Double sfcmilitary;

    private Double sfcafterburner;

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

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Boolean getHypothetical() {
        return hypothetical;
    }

    public void setHypothetical(Boolean hypothetical) {
        this.hypothetical = hypothetical;
    }

    public Double getNumberofengines() {
        return numberofengines;
    }

    public void setNumberofengines(Double numberofengines) {
        this.numberofengines = numberofengines;
    }

    public Double getThrustperenginemilitary() {
        return thrustperenginemilitary;
    }

    public void setThrustperenginemilitary(Double thrustperenginemilitary) {
        this.thrustperenginemilitary = thrustperenginemilitary;
    }

    public Double getThrustperengineafterburner() {
        return thrustperengineafterburner;
    }

    public void setThrustperengineafterburner(Double thrustperengineafterburner) {
        this.thrustperengineafterburner = thrustperengineafterburner;
    }

    public Double getSfcmilitary() {
        return sfcmilitary;
    }

    public void setSfcmilitary(Double sfcmilitary) {
        this.sfcmilitary = sfcmilitary;
    }

    public Double getSfcafterburner() {
        return sfcafterburner;
    }

    public void setSfcafterburner(Double sfcafterburner) {
        this.sfcafterburner = sfcafterburner;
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
}