package com.hsfw.dbmodule.entity.efficiencyAnaly;

public class UnitTaskModel {
    private String UnitGuid;
    private Boolean IsMainTask;
    private String ParentGroupGuid;
    private Boolean IsEscort;

    public String getUnitGuid() {
        return UnitGuid;
    }
    public Boolean isIsMainTask() {
        return IsMainTask;
    }
    public String getParentGroupGuid() {
        return ParentGroupGuid;
    }
    public Boolean isIsEscort() {
        return IsEscort;
    }
    public void setUnitGuid(String UnitGuid) {
        this.UnitGuid = UnitGuid;
    }
    public void setIsMainTask(Boolean IsMainTask) {
        this.IsMainTask = IsMainTask;
    }
    public void setParentGroupGuid(String ParentGroupGuid) {
        this.ParentGroupGuid = ParentGroupGuid;
    }
    public void setIsEscort(Boolean IsEscort) {
        this.IsEscort = IsEscort;
    }




}
