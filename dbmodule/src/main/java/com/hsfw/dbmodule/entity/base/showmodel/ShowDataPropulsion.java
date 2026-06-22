package com.hsfw.dbmodule.entity.base.showmodel;

public class ShowDataPropulsion {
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
    private String name;

    /**
     *
     */
    private String type;

    /**
     *
     */
    private String comments;

    /**
     *
     */
    private Integer hypothetical;

    /**
     *
     */
    private Double numberofengines;

    /**
     *
     */
    private Double thrustperenginemilitary;

    /**
     *
     */
    private Double thrustperengineafterburner;

    /**
     *
     */
    private Double sfcmilitary;

    /**
     *
     */
    private Double sfcafterburner;

    /**
     *
     */
    private String parentdirid;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public Integer getHypothetical() {
        return hypothetical;
    }

    public void setHypothetical(Integer hypothetical) {
        this.hypothetical = hypothetical;
    }

    public Double getNumberofengines() {
        return numberofengines;
    }

    public void setNumberofengines(Double numberofengines) {
        this.numberofengines = numberofengines;
    }

    public Double getThrustperenginemilitary() {
        return thrustperenginemilitary;
    }

    public void setThrustperenginemilitary(Double thrustperenginemilitary) {
        this.thrustperenginemilitary = thrustperenginemilitary;
    }

    public Double getThrustperengineafterburner() {
        return thrustperengineafterburner;
    }

    public void setThrustperengineafterburner(Double thrustperengineafterburner) {
        this.thrustperengineafterburner = thrustperengineafterburner;
    }

    public Double getSfcmilitary() {
        return sfcmilitary;
    }

    public void setSfcmilitary(Double sfcmilitary) {
        this.sfcmilitary = sfcmilitary;
    }

    public Double getSfcafterburner() {
        return sfcafterburner;
    }

    public void setSfcafterburner(Double sfcafterburner) {
        this.sfcafterburner = sfcafterburner;
    }

    public String getParentdirid() {
        return parentdirid;
    }

    public void setParentdirid(String parentdirid) {
        this.parentdirid = parentdirid;
    }
}
