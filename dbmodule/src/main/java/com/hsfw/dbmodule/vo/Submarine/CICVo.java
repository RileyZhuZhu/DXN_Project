package com.hsfw.dbmodule.vo.Submarine;


public class CICVo {
    public String ID;
    public String Status = "0";
    public String DamageSeverity = "0";
    public String Name = "指挥舱/控制中心";

    public String getID() {
        return ID;
    }
    public String getStatus() {
        return Status;
    }
    public String getDamageSeverity() {
        return DamageSeverity;
    }
    public String getName() {
        return Name;
    }
    public void setID(String ID) {
        this.ID = ID;
    }
    public void setStatus(String Status) {
        this.Status = Status;
    }
    public void setDamageSeverity(String DamageSeverity) {
        this.DamageSeverity = DamageSeverity;
    }
    public void setName(String Name) {
        this.Name = Name;
    }




}