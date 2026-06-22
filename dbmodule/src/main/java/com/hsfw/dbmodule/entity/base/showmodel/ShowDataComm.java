package com.hsfw.dbmodule.entity.base.showmodel;

public class ShowDataComm {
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
    private String comments;

    /**
     *
     */
    private String type;

    /**
     *
     */
    private Double range;

    /**
     *
     */
    private Integer channels;

    /**
     *
     */
    private Integer isoptional;

    /**
     *
     */
    private Integer weaponlinkrequiressensor;

    /**
     *
     */
    private Integer hypothetical;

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

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setRange(Double range) {
        this.range = range;
    }

    public Double getRange() {
        return range;
    }

    public Integer getChannels() {
        return channels;
    }

    public void setChannels(Integer channels) {
        this.channels = channels;
    }

    public Integer getIsoptional() {
        return isoptional;
    }

    public void setIsoptional(Integer isoptional) {
        this.isoptional = isoptional;
    }

    public Integer getWeaponlinkrequiressensor() {
        return weaponlinkrequiressensor;
    }

    public void setWeaponlinkrequiressensor(Integer weaponlinkrequiressensor) {
        this.weaponlinkrequiressensor = weaponlinkrequiressensor;
    }

    public Integer getHypothetical() {
        return hypothetical;
    }

    public void setHypothetical(Integer hypothetical) {
        this.hypothetical = hypothetical;
    }

    public String getParentdirid() {
        return parentdirid;
    }

    public void setParentdirid(String parentdirid) {
        this.parentdirid = parentdirid;
    }
}
