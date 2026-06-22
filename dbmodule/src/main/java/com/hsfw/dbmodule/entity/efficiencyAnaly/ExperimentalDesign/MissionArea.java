package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.List;

public class MissionArea {
    private String SideGuid;
    private List MissionTypes;
    private List MissionAreas;

    public void setMissionAreas(List MissionAreas) {
        this.MissionAreas = MissionAreas;
    }

    public void setMissionTypes(List MissionTypes) {
        this.MissionTypes = MissionTypes;
    }

    public void setSideGuid(String SideGuid) {
        this.SideGuid = SideGuid;
    }

    public List getMissionAreas() {
        return MissionAreas;
    }

    public List getMissionTypes() {
        return MissionTypes;
    }

    public String getSideGuid() {
        return SideGuid;
    }
}
