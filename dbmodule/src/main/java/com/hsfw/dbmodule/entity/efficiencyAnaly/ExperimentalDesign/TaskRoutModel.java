package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.List;

public class TaskRoutModel {
    private String TaskGuid;
    private Integer SideWayType;
    private List<SideWay> sideWayList;

    public void setSideWayList(List<SideWay> sideWayList) {
        this.sideWayList = sideWayList;
    }

    public void setSideWayType(Integer SideWayType) {
        this.SideWayType = SideWayType;
    }

    public void setTaskGuid(String TaskGuid) {
        this.TaskGuid = TaskGuid;
    }

    public List<SideWay> getSideWayList() {
        return sideWayList;
    }

    public Integer getSideWayType() {
        return SideWayType;
    }

    public String getTaskGuid() {
        return TaskGuid;
    }
}
