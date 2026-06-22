package com.hsfw.dbmodule.entityext.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.EstimateSystemSet;
import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperParams;

import java.util.List;

public class EstimateSystemResultExt {
    private String id;
    private String experId;
    private String planId;
    private String score;
    private String estimateSystemId;
    private List<SystemExperParams> paramsList;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getExperId() {
        return experId;
    }

    public void setExperId(String experId) {
        this.experId = experId;
    }

    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public List<SystemExperParams> getParamsList() {
        return paramsList;
    }

    public void setParamsList(List<SystemExperParams> paramsList) {
        this.paramsList = paramsList;
    }

    public String getEstimateSystemId() {
        return estimateSystemId;
    }

    public void setEstimateSystemId(String estimateSystemId) {
        this.estimateSystemId = estimateSystemId;
    }

}
