package com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly;

public class FinishOrderBattle {
    private String UnitID;
    private String UnitName;
    private String UnitDBGUID;
    private String UnitCurrentDP;
    private String UnitSide;
    private Integer ExperId;
    private Integer PlanId;
    private Integer RunSeqNo;

    public String getUnitID() {
        return UnitID;
    }

    public void setUnitID(String unitID) {
        UnitID = unitID;
    }

    public String getUnitName() {
        return UnitName;
    }

    public void setUnitName(String unitName) {
        UnitName = unitName;
    }

    public String getUnitDBGUID() {
        return UnitDBGUID;
    }

    public void setUnitDBGUID(String unitDBGUID) {
        UnitDBGUID = unitDBGUID;
    }

    public String getUnitCurrentDP() {
        return UnitCurrentDP;
    }

    public void setUnitCurrentDP(String unitCurrentDP) {
        UnitCurrentDP = unitCurrentDP;
    }

    public String getUnitSide() {
        return UnitSide;
    }

    public void setUnitSide(String unitSide) {
        UnitSide = unitSide;
    }

    public Integer getExperId() {
        return ExperId;
    }

    public void setExperId(Integer experId) {
        ExperId = experId;
    }

    public Integer getPlanId() {
        return PlanId;
    }

    public void setPlanId(Integer planId) {
        PlanId = planId;
    }

    public Integer getRunSeqNo() {
        return RunSeqNo;
    }

    public void setRunSeqNo(Integer runSeqNo) {
        RunSeqNo = runSeqNo;
    }
}
