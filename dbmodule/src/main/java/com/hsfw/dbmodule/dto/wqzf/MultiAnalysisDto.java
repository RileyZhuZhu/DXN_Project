package com.hsfw.dbmodule.dto.wqzf;

import java.io.Serializable;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;

/**
 * @title 多指标分析参数
 * @description 请填写描述信息
 * @author huangyy
 * @date 2026年1月09日
 * @version 1.0
 */
public class MultiAnalysisDto implements Serializable {

    private Integer id;

    @ApiModelProperty(value = "场景ID")
    private Integer scenarioId;

    @ApiModelProperty(value = "技术点评分数据")
    private List<Integer> analysisId;

    @ApiModelProperty(value = "技术点评分数据ID集合")
    private List<Integer> analysisIds;

    @ApiModelProperty(value = "指标ID")
    private List<Integer> metricIds;

    @ApiModelProperty(value = "用户ID（自动获取，无需前段传）")
    private Integer userId;

    @ApiModelProperty(value = "指标得分")
    private Double score;

    @ApiModelProperty(value = "指标权重")
    private Double weight;

    public static class MultAnalysisSourceDto {
        @ApiModelProperty(value = "场景ID")
        private Integer scenarioId;
        @ApiModelProperty(value = "技术点评分集合")
        List<SourceDto> sourceDtos;

    public Integer getScenarioId() {
        return scenarioId;
    }

    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }
    }

    public static class SourceDto {
        @ApiModelProperty(value = "评分记录id")
        private Integer analysisId;
        @ApiModelProperty(value = "技术点")
        private Integer technologicalId;
        @ApiModelProperty(value = "指标得分集合")
        List<SourceChildren> childrens;

    public Integer getAnalysisId() {
        return analysisId;
    }

    public void setAnalysisId(Integer analysisId) {
        this.analysisId = analysisId;
    }

    public Integer getTechnologicalId() {
        return technologicalId;
    }

    public void setTechnologicalId(Integer technologicalId) {
        this.technologicalId = technologicalId;
    }
    }

    public static class SourceChildren {
        @ApiModelProperty(value = "指标ID")
        private Integer id;
        @ApiModelProperty(value = "指标分数")
        private Double score;
        @ApiModelProperty(value = "指标权重")
        private Double weight;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }
    }

    public List<Integer> getAnalysisIds() {
        return analysisIds;
    }
    public List<Integer> getMetricIds() {
        return metricIds;
    }
    public Integer getUserId() {
        return userId;
    }
    public void setAnalysisIds(List<Integer> analysisIds) {
        this.analysisIds = analysisIds;
    }
    public void setMetricIds(List<Integer> metricIds) {
        this.metricIds = metricIds;
    }
    public void setUserId(Integer userId) {
        this.userId = userId;
    }


}