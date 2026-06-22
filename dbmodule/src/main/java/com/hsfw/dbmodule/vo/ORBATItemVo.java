package com.hsfw.dbmodule.vo;


public class ORBATItemVo {
    private String ID;
    private String Name;
    private String ParentID;
    private String ActiveUnitGUID;
    private String VisibleIndex;
    private String IsChecked;

    public String getID() {
        return ID;
    }
    public String getName() {
        return Name;
    }
    public String getParentID() {
        return ParentID;
    }
    public String getActiveUnitGUID() {
        return ActiveUnitGUID;
    }
    public String getVisibleIndex() {
        return VisibleIndex;
    }
    public String getIsChecked() {
        return IsChecked;
    }
    public void setID(String ID) {
        this.ID = ID;
    }
    public void setName(String Name) {
        this.Name = Name;
    }
    public void setParentID(String ParentID) {
        this.ParentID = ParentID;
    }
    public void setActiveUnitGUID(String ActiveUnitGUID) {
        this.ActiveUnitGUID = ActiveUnitGUID;
    }
    public void setVisibleIndex(String VisibleIndex) {
        this.VisibleIndex = VisibleIndex;
    }
    public void setIsChecked(String IsChecked) {
        this.IsChecked = IsChecked;
    }




}
