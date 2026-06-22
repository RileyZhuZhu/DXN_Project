package com.hsfw.dbmodule.dto.efficiencyAnaly;

import com.hsfw.dbmodule.entityext.efficiencyAnaly.SystemExperimentInfoExt;

import java.util.List;

public class SystemExperimentInfoExtDto {
    private List<SystemExperimentInfoExt> infoExts;

    public List<SystemExperimentInfoExt> getInfoExts() {
        return infoExts;
    }

    public void setInfoExts(List<SystemExperimentInfoExt> infoExts) {
        this.infoExts = infoExts;
    }
}
