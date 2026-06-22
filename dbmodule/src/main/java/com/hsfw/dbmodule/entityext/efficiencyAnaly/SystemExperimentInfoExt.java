package com.hsfw.dbmodule.entityext.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperimentExperDis;
import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperimentExperInfo;

import java.util.List;

public class SystemExperimentInfoExt extends SystemExperimentExperInfo {

    private List<SystemExperimentExperDis> disList;

    public List<SystemExperimentExperDis> getDisList() {
        return disList;
    }

    public void setDisList(List<SystemExperimentExperDis> disList) {
        this.disList = disList;
    }
}
