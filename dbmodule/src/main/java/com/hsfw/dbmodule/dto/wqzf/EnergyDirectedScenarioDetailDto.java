package com.hsfw.dbmodule.dto.wqzf;

import java.io.Serializable;
import java.util.List;
import io.swagger.annotations.ApiModelProperty;

/**
 * @title 定向能场景详情DTO
 * @description 用于表示定向能场景详情的DTO类
 * @author huangyy
 * @date 2026年1月07日
 * @version 1.0
 */
public class EnergyDirectedScenarioDetailDto implements Serializable {

    /**
     * 主键ID
     */
    @ApiModelProperty(value = "主键ID")
    private Integer id;

    /**
     * 作战场景名称
     */
    @ApiModelProperty(value = "作战场景名称")
    private String scenarioName;

    /**
     * 作战域（枚举）
     */
    @ApiModelProperty(value = "作战域")
    private Integer combatDomain;

    /**
     * 任务类型（枚举）
     */
    @ApiModelProperty(value = "任务类型")
    private Integer missionType;

    /**
     * 战法训法策略
     */
    @ApiModelProperty(value = "战法训法策略")
    private String tactic;

    
    /**
     * 场景描述
     */
    @ApiModelProperty(value = "场景描述")
    private String scenarioDesc;

    /**
     * 图片
     */
    @ApiModelProperty(value = "图片")
    private String image;

    /**
     * 其他条件（天气、地形等）
     */
    @ApiModelProperty(value = "其他条件")       
    private String otherConditions;

    @ApiModelProperty(value = "是否典型场景")
    private Integer isTypical;

    /**
     * 场景步骤列表
     */
    @ApiModelProperty(value = "场景步骤列表")
    private List<EnergyScenarioStepDto> scenarioSteps;

    /**
     * @title 定向能场景步骤DTO
     * @description 用于表示定向能场景步骤的DTO类
     * @author huangyy
     * @date 2026年1月07日
     * @version 1.0
     */
    public static class EnergyScenarioStepDto {

        @ApiModelProperty(value = "步骤id")
        private Integer id;

        /**
         * 步骤序号
         */
        @ApiModelProperty(value = "步骤序号")
        private Integer stepOrder;

        /**
         * 步骤名称
         */
        @ApiModelProperty(value = "步骤名称")
        private String stepName;

        /**
         * 适配度分析列表
         */
        @ApiModelProperty(value = "适配度分析列表")
        List<EnergyAdaptabilityAnalysisDto> adaptabilityAnalyses;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getStepOrder() {
        return stepOrder;
    }

    public void setStepOrder(Integer stepOrder) {
        this.stepOrder = stepOrder;
    }

    public String getStepName() {
        return stepName;
    }

    public void setStepName(String stepName) {
        this.stepName = stepName;
    }
    }

    /**
     * @title 适配度分析DTO
     * @description 用于表示适配度分析的DTO类
     * @author huangyy
     * @date 2026年1月07日
     * @version 1.0
     */
    public static class EnergyAdaptabilityAnalysisDto {

        @ApiModelProperty(value = "id")
        private String id;

        @ApiModelProperty(value = "name")
        private String name;
        /**
         * 类型（0-武器，1-技术点）
         */
        @ApiModelProperty(value = "类型（0-武器，1-技术点）")
        private Short type;

        /**
         * 排序
         */
        @ApiModelProperty(value = "排序")
        private Integer order;

        /**
         * 武器ID
         */
        @ApiModelProperty(value = "武器ID")
        private Integer weaponId;

        /**
         * 技术点ID
         */
        @ApiModelProperty(value = "技术点ID")
        private Integer technologicalId;

        /**
         * 步骤ID
         */
        @ApiModelProperty(value = "步骤ID")
        private Integer stepId;

        /**
         * 创新水平
         */
        @ApiModelProperty(value = "创新水平")
        private Double innovation;

        /**
         * 成熟度
         */
        @ApiModelProperty(value = "成熟度")
        private Double maturity;

        /**
         * 计算增加值
         */
        @ApiModelProperty(value = "计算增加值")
        private Double enhance;

        /**
         * 适配度分数
         */
        @ApiModelProperty(value = "适配度分数")
        private Double adaptabilityScore;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Short getType() {
        return type;
    }

    public void setType(Short type) {
        this.type = type;
    }

    public Integer getOrder() {
        return order;
    }

    public void setOrder(Integer order) {
        this.order = order;
    }

    public Integer getWeaponId() {
        return weaponId;
    }

    public void setWeaponId(Integer weaponId) {
        this.weaponId = weaponId;
    }

    public Integer getTechnologicalId() {
        return technologicalId;
    }

    public void setTechnologicalId(Integer technologicalId) {
        this.technologicalId = technologicalId;
    }

    public Integer getStepId() {
        return stepId;
    }

    public void setStepId(Integer stepId) {
        this.stepId = stepId;
    }

    public Double getInnovation() {
        return innovation;
    }

    public void setInnovation(Double innovation) {
        this.innovation = innovation;
    }

    public Double getMaturity() {
        return maturity;
    }

    public void setMaturity(Double maturity) {
        this.maturity = maturity;
    }

    public Double getEnhance() {
        return enhance;
    }

    public void setEnhance(Double enhance) {
        this.enhance = enhance;
    }

    public Double getAdaptabilityScore() {
        return adaptabilityScore;
    }

    public void setAdaptabilityScore(Double adaptabilityScore) {
        this.adaptabilityScore = adaptabilityScore;
    }
    }
    public String getScenarioName() {
        return scenarioName;
    }
    public Integer getCombatDomain() {
        return combatDomain;
    }
    public Integer getMissionType() {
        return missionType;
    }
    public String getTactic() {
        return tactic;
    }
    public String getScenarioDesc() {
        return scenarioDesc;
    }
    public String getImage() {
        return image;
    }
    public String getOtherConditions() {
        return otherConditions;
    }
    public Integer getIsTypical() {
        return isTypical;
    }
    public List<EnergyScenarioStepDto> getScenarioSteps() {
        return scenarioSteps;
    }
    public void setScenarioName(String scenarioName) {
        this.scenarioName = scenarioName;
    }
    public void setCombatDomain(Integer combatDomain) {
        this.combatDomain = combatDomain;
    }
    public void setMissionType(Integer missionType) {
        this.missionType = missionType;
    }
    public void setTactic(String tactic) {
        this.tactic = tactic;
    }
    public void setScenarioDesc(String scenarioDesc) {
        this.scenarioDesc = scenarioDesc;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public void setOtherConditions(String otherConditions) {
        this.otherConditions = otherConditions;
    }
    public void setIsTypical(Integer isTypical) {
        this.isTypical = isTypical;
    }
    public void setScenarioSteps(List<EnergyScenarioStepDto> scenarioSteps) {
        this.scenarioSteps = scenarioSteps;
    }


}
