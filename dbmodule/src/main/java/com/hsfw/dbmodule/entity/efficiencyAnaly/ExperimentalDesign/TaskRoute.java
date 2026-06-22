package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.List;

public class TaskRoute {
    private String TaskGuid;
    //任务区域
    private List MissionTypes;
    //任务航线
    private List<TaskRoutModel> TaskRoutes;

    public void setTaskRoutes(List<TaskRoutModel> TaskRoutes) {
        this.TaskRoutes = TaskRoutes;
    }

    public void setMissionTypes(List MissionTypes) {
        this.MissionTypes = MissionTypes;
    }

    public void setTaskGuid(String TaskGuid) {
        this.TaskGuid = TaskGuid;
    }

    public List<TaskRoutModel> getTaskRoutes() {
        return TaskRoutes;
    }

    public List getMissionTypes() {
        return MissionTypes;
    }

    public String getTaskGuid() {
        return TaskGuid;
    }
}
