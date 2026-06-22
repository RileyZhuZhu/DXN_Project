package com.hsfw.dbmodule.entity.base.showmodel;

public class ShowDataWeaponRecord {
    private Integer id;
    private String guid;

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }
    /**
     *
     */
    private String componentid;

    /**
     *
     */
    private Integer defaultload;

    /**
     *
     */
    private Integer maxload;

    /**
     *
     */
    private Integer rof;

    /**
     *
     */
    private Integer multiple;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getComponentid() {
        return componentid;
    }

    public void setComponentid(String componentid) {
        this.componentid = componentid;
    }

    public Integer getDefaultload() {
        return defaultload;
    }

    public void setDefaultload(Integer defaultload) {
        this.defaultload = defaultload;
    }

    public Integer getMaxload() {
        return maxload;
    }

    public void setMaxload(Integer maxload) {
        this.maxload = maxload;
    }

    public Integer getRof() {
        return rof;
    }

    public void setRof(Integer rof) {
        this.rof = rof;
    }

    public Integer getMultiple() {
        return multiple;
    }

    public void setMultiple(Integer multiple) {
        this.multiple = multiple;
    }
}
