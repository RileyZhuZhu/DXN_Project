package com.hsfw.dbmodule.vo.Submarine;


public class GPointVo {
    public String ID;
    public String Lon = "0";
    public String Lat = "0";
    public String Alt = "0";
    public String Name;

    public String getID() {
        return ID;
    }
    public String getLon() {
        return Lon;
    }
    public String getLat() {
        return Lat;
    }
    public String getAlt() {
        return Alt;
    }
    public String getName() {
        return Name;
    }
    public void setID(String ID) {
        this.ID = ID;
    }
    public void setLon(String Lon) {
        this.Lon = Lon;
    }
    public void setLat(String Lat) {
        this.Lat = Lat;
    }
    public void setAlt(String Alt) {
        this.Alt = Alt;
    }
    public void setName(String Name) {
        this.Name = Name;
    }




}
