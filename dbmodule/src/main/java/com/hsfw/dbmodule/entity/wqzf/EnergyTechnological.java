package com.hsfw.dbmodule.entity.wqzf;

import java.util.Date;

/**
 * @title 技术点表实体类
 * @description 对应数据库表energy_technological
 * @author huangyy
 * @date 2026年01月06日
 * @version 1.0
 */
public class EnergyTechnological {

    /** 
     * id
     */
    private Integer id;

    /**
     * 技术点名
     */
    private String name;

    /**
     * 是否关键技术点（0-否，1-是）
     */
    private Short isImportant;

    /**
     * 创新水平
     */
    private Double innovation;

    /**
     * 技术成熟度
     */
    private Double maturity;

    /**
     * 技术增加值
     */
    private Double enhance;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 分析ID
     */
    private Integer analysisId;

    /**
     * 净评估值
     */
    private String netValue;

    private Double score;

    public Integer getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Short getIsImportant() {
        return isImportant;
    }
    public Double getInnovation() {
        return innovation;
    }
    public Double getMaturity() {
        return maturity;
    }
    public Double getEnhance() {
        return enhance;
    }
    public Date getCreateTime() {
        return createTime;
    }
    public Date getUpdateTime() {
        return updateTime;
    }
    public Integer getAnalysisId() {
        return analysisId;
    }
    public String getNetValue() {
        return netValue;
    }
    public Double getScore() {
        return score;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setIsImportant(Short isImportant) {
        this.isImportant = isImportant;
    }
    public void setInnovation(Double innovation) {
        this.innovation = innovation;
    }
    public void setMaturity(Double maturity) {
        this.maturity = maturity;
    }
    public void setEnhance(Double enhance) {
        this.enhance = enhance;
    }
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    public void setAnalysisId(Integer analysisId) {
        this.analysisId = analysisId;
    }
    public void setNetValue(String netValue) {
        this.netValue = netValue;
    }
    public void setScore(Double score) {
        this.score = score;
    }




}