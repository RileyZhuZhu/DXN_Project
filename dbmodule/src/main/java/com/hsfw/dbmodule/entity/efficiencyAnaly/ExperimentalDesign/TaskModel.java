package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import com.hsfw.dbmodule.entity.efficiencyAnaly.UnitTaskModel;

import java.util.List;

public class TaskModel {

    private List<UnitTaskModel> UnitTaskModelist;
    private com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.Patrol Patrol;

    public void setPatrol(com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.Patrol Patrol) {
        this.Patrol = Patrol;
    }

    public void setUnitTaskModelist(List<UnitTaskModel> UnitTaskModelist) {
        this.UnitTaskModelist = UnitTaskModelist;
    }

    public com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.Patrol getPatrol() {
        return Patrol;
    }

    public List<UnitTaskModel> getUnitTaskModelist() {
        return UnitTaskModelist;
    }
}
