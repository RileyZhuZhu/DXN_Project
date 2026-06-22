package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DataloadoutDO {
    private String guid;

    private Integer id;

    private Integer rof;

    private Integer capacity;

    private Integer readytime;

    private Integer readytime_sustained;

    private Integer loadoutrole;

    private Integer timeofday;

    private Integer weather;

    private Double payloadweightdragmodifier;

    private Double defaultcombatradius;

    private Integer defaulttimeonstation;

    private Integer defaultmissionprofile;

    private String defaultmissionprofileguid;

    private Boolean requiresbuddyillumination;

    private Boolean hypothetical;

    private Boolean quickturnaround;

    private Integer quickturnaround_readytime;

    private Integer quickturnaround_maxsorties;

    private Integer quickturnaround_additionaltimepenalty;

    private Integer quickturnaround_airbornetime;

    private Integer quickturnaround_timeofday;

    private Integer winchestershotgun;

    private Integer cargo_type;

    private Double cargo_mass;

    private Double cargo_area;

    private Double cargo_crew;

    private Boolean cargo_paradropcapable;

    private Integer cargo_volume;

    private Integer parentdirid;

    private String name;

    private String comments;
    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    private String remark;

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid == null ? null : guid.trim();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getRof() {
        return rof;
    }

    public void setRof(Integer rof) {
        this.rof = rof;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getReadytime() {
        return readytime;
    }

    public void setReadytime(Integer readytime) {
        this.readytime = readytime;
    }

    public Integer getReadytime_sustained() {
        return readytime_sustained;
    }

    public void setReadytime_sustained(Integer readytime_sustained) {
        this.readytime_sustained = readytime_sustained;
    }

    public Integer getLoadoutrole() {
        return loadoutrole;
    }

    public void setLoadoutrole(Integer loadoutrole) {
        this.loadoutrole = loadoutrole;
    }

    public Integer getTimeofday() {
        return timeofday;
    }

    public void setTimeofday(Integer timeofday) {
        this.timeofday = timeofday;
    }

    public Integer getWeather() {
        return weather;
    }

    public void setWeather(Integer weather) {
        this.weather = weather;
    }

    public Double getPayloadweightdragmodifier() {
        return payloadweightdragmodifier;
    }

    public void setPayloadweightdragmodifier(Double payloadweightdragmodifier) {
        this.payloadweightdragmodifier = payloadweightdragmodifier;
    }

    public Double getDefaultcombatradius() {
        return defaultcombatradius;
    }

    public void setDefaultcombatradius(Double defaultcombatradius) {
        this.defaultcombatradius = defaultcombatradius;
    }

    public Integer getDefaulttimeonstation() {
        return defaulttimeonstation;
    }

    public void setDefaulttimeonstation(Integer defaulttimeonstation) {
        this.defaulttimeonstation = defaulttimeonstation;
    }

    public Integer getDefaultmissionprofile() {
        return defaultmissionprofile;
    }

    public void setDefaultmissionprofile(Integer defaultmissionprofile) {
        this.defaultmissionprofile = defaultmissionprofile;
    }

    public String getDefaultmissionprofileguid() {
        return defaultmissionprofileguid;
    }

    public void setDefaultmissionprofileguid(String defaultmissionprofileguid) {
        this.defaultmissionprofileguid = defaultmissionprofileguid;
    }

    public Boolean getRequiresbuddyillumination() {
        return requiresbuddyillumination;
    }

    public void setRequiresbuddyillumination(Boolean requiresbuddyillumination) {
        this.requiresbuddyillumination = requiresbuddyillumination;
    }

    public Boolean getHypothetical() {
        return hypothetical;
    }

    public void setHypothetical(Boolean hypothetical) {
        this.hypothetical = hypothetical;
    }

    public Boolean getQuickturnaround() {
        return quickturnaround;
    }

    public void setQuickturnaround(Boolean quickturnaround) {
        this.quickturnaround = quickturnaround;
    }

    public Integer getQuickturnaround_readytime() {
        return quickturnaround_readytime;
    }

    public void setQuickturnaround_readytime(Integer quickturnaround_readytime) {
        this.quickturnaround_readytime = quickturnaround_readytime;
    }

    public Integer getQuickturnaround_maxsorties() {
        return quickturnaround_maxsorties;
    }

    public void setQuickturnaround_maxsorties(Integer quickturnaround_maxsorties) {
        this.quickturnaround_maxsorties = quickturnaround_maxsorties;
    }

    public Integer getQuickturnaround_additionaltimepenalty() {
        return quickturnaround_additionaltimepenalty;
    }

    public void setQuickturnaround_additionaltimepenalty(Integer quickturnaround_additionaltimepenalty) {
        this.quickturnaround_additionaltimepenalty = quickturnaround_additionaltimepenalty;
    }

    public Integer getQuickturnaround_airbornetime() {
        return quickturnaround_airbornetime;
    }

    public void setQuickturnaround_airbornetime(Integer quickturnaround_airbornetime) {
        this.quickturnaround_airbornetime = quickturnaround_airbornetime;
    }

    public Integer getQuickturnaround_timeofday() {
        return quickturnaround_timeofday;
    }

    public void setQuickturnaround_timeofday(Integer quickturnaround_timeofday) {
        this.quickturnaround_timeofday = quickturnaround_timeofday;
    }

    public Integer getWinchestershotgun() {
        return winchestershotgun;
    }

    public void setWinchestershotgun(Integer winchestershotgun) {
        this.winchestershotgun = winchestershotgun;
    }

    public Integer getCargo_type() {
        return cargo_type;
    }

    public void setCargo_type(Integer cargo_type) {
        this.cargo_type = cargo_type;
    }

    public Double getCargo_mass() {
        return cargo_mass;
    }

    public void setCargo_mass(Double cargo_mass) {
        this.cargo_mass = cargo_mass;
    }

    public Double getCargo_area() {
        return cargo_area;
    }

    public void setCargo_area(Double cargo_area) {
        this.cargo_area = cargo_area;
    }

    public Double getCargo_crew() {
        return cargo_crew;
    }

    public void setCargo_crew(Double cargo_crew) {
        this.cargo_crew = cargo_crew;
    }

    public Boolean getCargo_paradropcapable() {
        return cargo_paradropcapable;
    }

    public void setCargo_paradropcapable(Boolean cargo_paradropcapable) {
        this.cargo_paradropcapable = cargo_paradropcapable;
    }

    public Integer getCargo_volume() {
        return cargo_volume;
    }

    public void setCargo_volume(Integer cargo_volume) {
        this.cargo_volume = cargo_volume;
    }

    public Integer getParentdirid() {
        return parentdirid;
    }

    public void setParentdirid(Integer parentdirid) {
        this.parentdirid = parentdirid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments == null ? null : comments.trim();
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public String getUpdateUser() {
        return updateUser;
    }

    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Boolean isCargo_paradropcapable() {
        return cargo_paradropcapable;
    }

    public Boolean isQuickturnaround() {
        return quickturnaround;
    }

    public Boolean isHypothetical() {
        return hypothetical;
    }

    public Boolean isRequiresbuddyillumination() {
        return requiresbuddyillumination;
    }
}