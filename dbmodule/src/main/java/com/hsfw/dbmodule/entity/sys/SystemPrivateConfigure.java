package com.hsfw.dbmodule.entity.sys;

public class SystemPrivateConfigure {
    private int id;
    //是否开启私有化
    private int type;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
