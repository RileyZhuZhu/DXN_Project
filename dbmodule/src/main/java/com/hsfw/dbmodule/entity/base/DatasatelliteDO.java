package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DatasatelliteDO {
    private String guid;

    private Integer id;

    private Integer category;

    private Integer type;

    private Integer operatorcountry;

    private Integer operatorservice;

    private Integer yearcommissioned;

    private Integer yeardecommissioned;

    private Double length;

    private Double span;

    private Double height;

    private Integer weightempty;

    private Integer weightmax;

    private Integer weightpayload;

    private Integer armor;

    private Integer damagepoints;

    private Integer oodadetectioncycle;

    private Integer oodatargetingcycle;

    private Integer oodaevasivecycle;

    private Boolean hypothetical;

    private Double cost;

    private String icontype;

    private Integer parentdirid;

    private String commonicontype;

    private String name;

    private String comments;

    private String model3d;

    private String description;

    private String tacviewname;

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

    public Integer getCategory() {
        return category;
    }

    public void setCategory(Integer category) {
        this.category = category;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getOperatorcountry() {
        return operatorcountry;
    }

    public void setOperatorcountry(Integer operatorcountry) {
        this.operatorcountry = operatorcountry;
    }

    public Integer getOperatorservice() {
        return operatorservice;
    }

    public void setOperatorservice(Integer operatorservice) {
        this.operatorservice = operatorservice;
    }

    public Integer getYearcommissioned() {
        return yearcommissioned;
    }

    public void setYearcommissioned(Integer yearcommissioned) {
        this.yearcommissioned = yearcommissioned;
    }

    public Integer getYeardecommissioned() {
        return yeardecommissioned;
    }

    public void setYeardecommissioned(Integer yeardecommissioned) {
        this.yeardecommissioned = yeardecommissioned;
    }

    public Double getLength() {
        return length;
    }

    public void setLength(Double length) {
        this.length = length;
    }

    public Double getSpan() {
        return span;
    }

    public void setSpan(Double span) {
        this.span = span;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    public Integer getWeightempty() {
        return weightempty;
    }

    public void setWeightempty(Integer weightempty) {
        this.weightempty = weightempty;
    }

    public Integer getWeightmax() {
        return weightmax;
    }

    public void setWeightmax(Integer weightmax) {
        this.weightmax = weightmax;
    }

    public Integer getWeightpayload() {
        return weightpayload;
    }

    public void setWeightpayload(Integer weightpayload) {
        this.weightpayload = weightpayload;
    }

    public Integer getArmor() {
        return armor;
    }

    public void setArmor(Integer armor) {
        this.armor = armor;
    }

    public Integer getDamagepoints() {
        return damagepoints;
    }

    public void setDamagepoints(Integer damagepoints) {
        this.damagepoints = damagepoints;
    }

    public Integer getOodadetectioncycle() {
        return oodadetectioncycle;
    }

    public void setOodadetectioncycle(Integer oodadetectioncycle) {
        this.oodadetectioncycle = oodadetectioncycle;
    }

    public Integer getOodatargetingcycle() {
        return oodatargetingcycle;
    }

    public void setOodatargetingcycle(Integer oodatargetingcycle) {
        this.oodatargetingcycle = oodatargetingcycle;
    }

    public Integer getOodaevasivecycle() {
        return oodaevasivecycle;
    }

    public void setOodaevasivecycle(Integer oodaevasivecycle) {
        this.oodaevasivecycle = oodaevasivecycle;
    }

    public Boolean getHypothetical() {
        return hypothetical;
    }

    public void setHypothetical(Boolean hypothetical) {
        this.hypothetical = hypothetical;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public String getIcontype() {
        return icontype;
    }

    public void setIcontype(String icontype) {
        this.icontype = icontype == null ? null : icontype.trim();
    }

    public Integer getParentdirid() {
        return parentdirid;
    }

    public void setParentdirid(Integer parentdirid) {
        this.parentdirid = parentdirid;
    }

    public String getCommonicontype() {
        return commonicontype;
    }

    public void setCommonicontype(String commonicontype) {
        this.commonicontype = commonicontype == null ? null : commonicontype.trim();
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

    public String getModel3d() {
        return model3d;
    }

    public void setModel3d(String model3d) {
        this.model3d = model3d == null ? null : model3d.trim();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    public String getTacviewname() {
        return tacviewname;
    }

    public void setTacviewname(String tacviewname) {
        this.tacviewname = tacviewname;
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