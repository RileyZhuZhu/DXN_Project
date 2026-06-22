package com.hsfw.dbmodule.entity.efficiencyAnaly;


import java.util.Date;

public class SystemDirectedRelation {

    private Integer id;
    private Integer experId;
    private Integer runSeqNo;
    private Integer estimateSystemId;
    private String name;
    private String description;
    private String createUser;
    private String param;
    private Date createDate;
    private String updateUser;
    private Date updateDate;



    public Integer getId() {
        return id;
    }
    public Integer getExperId() {
        return experId;
    }
    public Integer getRunSeqNo() {
        return runSeqNo;
    }
    public Integer getEstimateSystemId() {
        return estimateSystemId;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public String getCreateUser() {
        return createUser;
    }
    public String getParam() {
        return param;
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
    public void setId(Integer id) {
        this.id = id;
    }
    public void setExperId(Integer experId) {
        this.experId = experId;
    }
    public void setRunSeqNo(Integer runSeqNo) {
        this.runSeqNo = runSeqNo;
    }
    public void setEstimateSystemId(Integer estimateSystemId) {
        this.estimateSystemId = estimateSystemId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }
    public void setParam(String param) {
        this.param = param;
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




}
