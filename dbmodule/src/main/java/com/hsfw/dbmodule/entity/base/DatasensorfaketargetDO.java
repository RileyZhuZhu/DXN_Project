package com.hsfw.dbmodule.entity.base;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 邓康欣
 * @date 20210207
 * @description 表datasensorfaketarget的实体类
 */
public class DatasensorfaketargetDO implements Serializable {
    /**
     * 主键
     */
    private String guid;

    /**
     * 假目标过近消失距离比例：乘以探测雷达的对空最大探测范围
     */
    private Double scale;

    /**
     * 假目标中心散布距离范围：默认值：1海里
     */
    private Double centerDistance;

    /**
     * 假目标散布距离范围：默认值为20海里
     */
    private Double spreadDistance;

    /**
     * 假目标散布距离高度范围：3000米
     */
    private Double spreadHeight;

    /**
     * 生成假目标最少数量，默认值为5
     */
    private Integer minNumber;

    /**
     * 生成假目标最大数量，默认值为100
     */
    private Integer maxNumber;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    private Double effectiveDistanceRadio;

    private Double burnThroughDistance;

    private Integer deceptionCapability;

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }

    public Double getScale() {
        return scale;
    }

    public void setScale(Double scale) {
        this.scale = scale;
    }

    public Double getCenterDistance() {
        return centerDistance;
    }

    public void setCenterDistance(Double centerDistance) {
        this.centerDistance = centerDistance;
    }

    public Double getSpreadDistance() {
        return spreadDistance;
    }

    public void setSpreadDistance(Double spreadDistance) {
        this.spreadDistance = spreadDistance;
    }

    public Double getSpreadHeight() {
        return spreadHeight;
    }

    public void setSpreadHeight(Double spreadHeight) {
        this.spreadHeight = spreadHeight;
    }

    public Integer getMinNumber() {
        return minNumber;
    }

    public void setMinNumber(Integer minNumber) {
        this.minNumber = minNumber;
    }

    public Integer getMaxNumber() {
        return maxNumber;
    }

    public void setMaxNumber(Integer maxNumber) {
        this.maxNumber = maxNumber;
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

    public Double getEffectiveDistanceRadio() {
        return effectiveDistanceRadio;
    }

    public void setEffectiveDistanceRadio(Double effectiveDistanceRadio) {
        this.effectiveDistanceRadio = effectiveDistanceRadio;
    }

    public Double getBurnThroughDistance() {
        return burnThroughDistance;
    }

    public void setBurnThroughDistance(Double burnThroughDistance) {
        this.burnThroughDistance = burnThroughDistance;
    }

    public Integer getDeceptionCapability() {
        return deceptionCapability;
    }

    public void setDeceptionCapability(Integer deceptionCapability) {
        this.deceptionCapability = deceptionCapability;
    }
}