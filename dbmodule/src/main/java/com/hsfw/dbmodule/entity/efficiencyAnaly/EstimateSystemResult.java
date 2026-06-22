package com.hsfw.dbmodule.entity.efficiencyAnaly;

import java.math.BigDecimal;
import java.util.Date;

public class EstimateSystemResult {
    private int id;
    private int estimateSystemId;
    private int experId;
    private int planId;
    private int templateLineId;
    private int runSeqNo;
    private BigDecimal weight;
    private BigDecimal score;
    private String createUser;
    private Date createDate;
    private String updateUser;
    private Date updateDate;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEstimateSystemId() {
        return estimateSystemId;
    }

    public void setEstimateSystemId(int estimateSystemId) {
        this.estimateSystemId = estimateSystemId;
    }

    public int getExperId() {
        return experId;
    }

    public void setExperId(int experId) {
        this.experId = experId;
    }

    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public int getTemplateLineId() {
        return templateLineId;
    }

    public void setTemplateLineId(int templateLineId) {
        this.templateLineId = templateLineId;
    }

    public int getRunSeqNo() {
        return runSeqNo;
    }

    public void setRunSeqNo(int runSeqNo) {
        this.runSeqNo = runSeqNo;
    }

    public BigDecimal getScore() {
        return score;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public String getUpdateUser() {
        return updateUser;
    }

    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }
}
