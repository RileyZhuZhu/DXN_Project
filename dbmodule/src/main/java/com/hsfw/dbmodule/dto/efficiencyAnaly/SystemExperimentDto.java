package com.hsfw.dbmodule.dto.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperimentExperInfo;

import java.util.List;

public class SystemExperimentDto {
    List<SystemExperimentExperInfo> headerList;

    public List<SystemExperimentExperInfo> getHeaderList() {
        return headerList;
    }

    public void setHeaderList(List<SystemExperimentExperInfo> headerList) {
        this.headerList = headerList;
    }
}
