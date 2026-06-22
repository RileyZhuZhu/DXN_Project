package com.hsfw.dbmodule.dto.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.EstimateSystem;

public class EstimateSystemDto extends EstimateSystem {

    String paramId;

    Integer planId;

    public String getParamId() {
        return paramId;
    }

    public void setParamId(String paramId) {
        this.paramId = paramId;
    }

    public Integer getPlanId() {
        return planId;
    }

    public void setPlanId(Integer planId) {
        this.planId = planId;
    }
}