package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.List;

public class SideTask {
    /**
     * 推演方guid
     */
    private String sideGuid;
    /**
     * 推演方guid
     */
    private List<TaskModel> TaskModelList;

    public void setTaskModelList(List<TaskModel> TaskModelList) {
        this.TaskModelList = TaskModelList;
    }

    public void setSideGuid(String sideGuid) {
        this.sideGuid = sideGuid;
    }

    public List<TaskModel> getTaskModelList() {
        return TaskModelList;
    }

    public String getSideGuid() {
        return sideGuid;
    }
}
