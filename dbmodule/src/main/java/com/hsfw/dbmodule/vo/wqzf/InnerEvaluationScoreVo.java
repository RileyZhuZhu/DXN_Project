package com.hsfw.dbmodule.vo.wqzf;

import java.util.List;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.hsfw.dbmodule.serializer.DoubleTwoDecimalSerializer;

import io.swagger.annotations.ApiModelProperty;

/**
 * @title 评估指标分数VO
 * @description 请填写描述信息
 * @author huangyy
 * @date 2026年1月09日
 * @version 1.0
 */
public class InnerEvaluationScoreVo {

    private String analysisId;

    private List<EvaluationScoreVo> scores;

    public static class EvaluationScoreVo {
        @ApiModelProperty(value = "评估指标ID")
        private Integer id;
        @ApiModelProperty(value = "评估指标名称")
        private String label;
        @ApiModelProperty(value = "子项列表")
        List<Children> children;

        public static class Children {
            @ApiModelProperty(value = "子项ID")
            private Integer id;
            @ApiModelProperty(value = "子项名称")
            private String label;
            @ApiModelProperty(value = "子项分数")
            @JsonSerialize(using = DoubleTwoDecimalSerializer.class)
            private Double score;
            @ApiModelProperty(value = "子项权重")
            @JsonSerialize(using = DoubleTwoDecimalSerializer.class)
            private Double weight;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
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
    }


    public String getAnalysisId() {
        return analysisId;
    }
    public List<EvaluationScoreVo> getScores() {
        return scores;
    }
    public void setAnalysisId(String analysisId) {
        this.analysisId = analysisId;
    }
    public void setScores(List<EvaluationScoreVo> scores) {
        this.scores = scores;
    }


}
