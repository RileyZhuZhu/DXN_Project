package com.hsfw.dbmodule.dto.efficiencyAnaly;

import java.util.List;


public class SystemDirectedRelationDto{
    private Integer id;
    private Integer estimateSystemId;
    private Integer experId;
    private List name;
    private List description;
    private List param;
    private String nodeKey; //指标编号
    private Integer indicatorId;//指标id

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public List getName() {
        return name;
    }

    public void setName(List name) {
        this.name = name;
    }

    public List getDescription() {
        return description;
    }

    public void setDescription(List description) {
        this.description = description;
    }

    public List getParam() {
        return param;
    }

    public void setParam(List param) {
        this.param = param;
    }

    public Integer getEstimateSystemId() {
        return estimateSystemId;
    }

    public void setEstimateSystemId(Integer estimateSystemId) {
        this.estimateSystemId = estimateSystemId;
    }

    public Integer getExperId() {
        return experId;
    }

    public void setExperId(Integer experId) {
        this.experId = experId;
    }

    public String getNodeKey() {
        return nodeKey;
    }

    public void setNodeKey(String nodeKey) {
        this.nodeKey = nodeKey;
    }

    public Integer getIndicatorId() {
        return indicatorId;
    }

    public void setIndicatorId(Integer indicatorId) {
        this.indicatorId = indicatorId;
    }
}
