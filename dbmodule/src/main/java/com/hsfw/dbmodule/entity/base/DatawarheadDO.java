package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DatawarheadDO {
    private String guid;

    private Integer id;

    private Integer type;

    private Double damagepoints;

    private String damagepointsguid;

    private Integer projectilecaliber;

    private Integer explosivestype;

    private Double explosivesweight;

    private Integer numberofwarheads;

    private Integer clusterbombdispersionarealength;

    private Integer clusterbombdispersionareawidth;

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

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Double getDamagepoints() {
        return damagepoints;
    }

    public void setDamagepoints(Double damagepoints) {
        this.damagepoints = damagepoints;
    }

    public String getDamagepointsguid() {
        return damagepointsguid;
    }

    public void setDamagepointsguid(String damagepointsguid) {
        this.damagepointsguid = damagepointsguid == null ? null : damagepointsguid.trim();
    }

    public Integer getProjectilecaliber() {
        return projectilecaliber;
    }

    public void setProjectilecaliber(Integer projectilecaliber) {
        this.projectilecaliber = projectilecaliber;
    }

    public Integer getExplosivestype() {
        return explosivestype;
    }

    public void setExplosivestype(Integer explosivestype) {
        this.explosivestype = explosivestype;
    }

    public Double getExplosivesweight() {
        return explosivesweight;
    }

    public void setExplosivesweight(Double explosivesweight) {
        this.explosivesweight = explosivesweight;
    }

    public Integer getNumberofwarheads() {
        return numberofwarheads;
    }

    public void setNumberofwarheads(Integer numberofwarheads) {
        this.numberofwarheads = numberofwarheads;
    }

    public Integer getClusterbombdispersionarealength() {
        return clusterbombdispersionarealength;
    }

    public void setClusterbombdispersionarealength(Integer clusterbombdispersionarealength) {
        this.clusterbombdispersionarealength = clusterbombdispersionarealength;
    }

    public Integer getClusterbombdispersionareawidth() {
        return clusterbombdispersionareawidth;
    }

    public void setClusterbombdispersionareawidth(Integer clusterbombdispersionareawidth) {
        this.clusterbombdispersionareawidth = clusterbombdispersionareawidth;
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
}