package com.hsfw.dbmodule.entity.wqzf;

import java.util.Date;

/**
 * @title 技术点适配度分析表实体类
 * @description 对应数据库表energy_adaptability_analysis
 * @author huangyy
 * @date 2024年01月01日
 * @version 1.0
 */
public class EnergyAdaptabilityAnalysis {

    /**
     * 分析ID
     */
    private Integer id;

    /**
     * 步骤ID
     */
    private Integer stepId;

    /**
     * 类型（0-武器，1-技术点）
     */
    private Short type;

    /**
     * 排序
     */
    private Integer order;

    /**
     * 武器ID
     */
    private Integer weaponId;

    /**
     * 技术点ID
     */
    private Integer technologicalId;

    /**
     * 适配度分数（0-10）
     */
    private Double adaptabilityScore;

    /**
     * 计算时间
     */
    private Date calculateTime;

    /**
     * 创新水平
     */
    private Double innovation;

    /**
     * 成熟度
     */
    private Double maturity;

    /**
     * 计算增加值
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

    public Integer getId() {
        return id;
    }
    public Integer getStepId() {
        return stepId;
    }
    public Short getType() {
        return type;
    }
    public Integer getOrder() {
        return order;
    }
    public Integer getWeaponId() {
        return weaponId;
    }
    public Integer getTechnologicalId() {
        return technologicalId;
    }
    public Double getAdaptabilityScore() {
        return adaptabilityScore;
    }
    public Date getCalculateTime() {
        return calculateTime;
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
    public void setId(Integer id) {
        this.id = id;
    }
    public void setStepId(Integer stepId) {
        this.stepId = stepId;
    }
    public void setType(Short type) {
        this.type = type;
    }
    public void setOrder(Integer order) {
        this.order = order;
    }
    public void setWeaponId(Integer weaponId) {
        this.weaponId = weaponId;
    }
    public void setTechnologicalId(Integer technologicalId) {
        this.technologicalId = technologicalId;
    }
    public void setAdaptabilityScore(Double adaptabilityScore) {
        this.adaptabilityScore = adaptabilityScore;
    }
    public void setCalculateTime(Date calculateTime) {
        this.calculateTime = calculateTime;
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




}