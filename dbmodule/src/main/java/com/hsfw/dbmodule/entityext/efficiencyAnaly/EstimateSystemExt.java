package com.hsfw.dbmodule.entityext.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.EstimateSystem;
import com.hsfw.dbmodule.entity.efficiencyAnaly.EstimateSystemSet;

import java.util.List;

public class EstimateSystemExt extends EstimateSystem {
    private List<EstimateSystemSet> estimateSystemSetList;

    public List<EstimateSystemSet> getEstimateSystemSetList() {
        return estimateSystemSetList;
    }

    public void setEstimateSystemSetList(List<EstimateSystemSet> estimateSystemSetList) {
        this.estimateSystemSetList = estimateSystemSetList;
    }
}
