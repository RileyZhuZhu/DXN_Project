package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;


import java.util.List;

public class SideUnitView {

    private String side;
    /**
     * 推演方guid
     */
    private String sideGuid;
    /**
     * 单元guid
     */
    private List<String> UnitGuidList;
    /**
     * 活动单元（飞机、舰艇、潜艇、地面设施、武器）
     */
    private List<String> ActiveUnits;
    /**
     * 挂载方案Guid
     */
    private String LoadoutGuid;

    public String getSide() {
        return side;
    }
    public String getSideGuid() {
        return sideGuid;
    }
    public List<String> getUnitGuidList() {
        return UnitGuidList;
    }
    public List<String> getActiveUnits() {
        return ActiveUnits;
    }
    public String getLoadoutGuid() {
        return LoadoutGuid;
    }
    public void setSide(String side) {
        this.side = side;
    }
    public void setSideGuid(String sideGuid) {
        this.sideGuid = sideGuid;
    }
    public void setUnitGuidList(List<String> UnitGuidList) {
        this.UnitGuidList = UnitGuidList;
    }
    public void setActiveUnits(List<String> ActiveUnits) {
        this.ActiveUnits = ActiveUnits;
    }
    public void setLoadoutGuid(String LoadoutGuid) {
        this.LoadoutGuid = LoadoutGuid;
    }




}
