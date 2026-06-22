package com.hsfw.dbmodule.entity.base.showmodel;

public class ShowDataAircraftFacility {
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
    private String type;

    /**
     *
     */
    private String physicalsize;

    /**
     *
     */
    private Integer capacity;

    /**
     *
     */
    private String runwaylength;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPhysicalsize() {
        return physicalsize;
    }

    public void setPhysicalsize(String physicalsize) {
        this.physicalsize = physicalsize;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getRunwaylength() {
        return runwaylength;
    }

    public void setRunwaylength(String runwaylength) {
        this.runwaylength = runwaylength;
    }
}
