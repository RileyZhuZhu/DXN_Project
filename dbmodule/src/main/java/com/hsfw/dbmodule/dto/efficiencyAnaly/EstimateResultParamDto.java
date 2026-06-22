package com.hsfw.dbmodule.dto.efficiencyAnaly;

import java.util.List;

public class EstimateResultParamDto {
    private Integer experId;
    private Integer templateLineId;
    private Integer estimateSystemId;
    private String nodeKey;
    private List<ResultParam> paramList;

    public Integer getExperId() {
        return experId;
    }

    public void setExperId(Integer experId) {
        this.experId = experId;
    }

    public Integer getTemplateLineId() {
        return templateLineId;
    }

    public void setTemplateLineId(Integer templateLineId) {
        this.templateLineId = templateLineId;
    }

    public List<ResultParam> getParamList() {
        return paramList;
    }

    public void setParamList(List<ResultParam> paramList) {
        this.paramList = paramList;
    }

    public Integer getEstimateSystemId() {
        return estimateSystemId;
    }

    public void setEstimateSystemId(Integer estimateSystemId) {
        this.estimateSystemId = estimateSystemId;
    }

    public String getNodeKey() {
        return nodeKey;
    }

    public void setNodeKey(String nodeKey) {
        this.nodeKey = nodeKey;
    }
}
