package com.hsfw.dbmodule.entity.base.showmodel;

public class ShowDataLoadout {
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
    private Integer rof;

    /**
     *
     */
    private Integer capacity;

    /**
     *
     */
    private Integer readytime;

    /**
     *
     */
    private Integer  readytime_sustained;

    /**
     *
     */
    private String loadoutrole;

    /**
     *
     */
    private String timeofday;

    /**
     *
     */
    private String weather;

    /**
     *
     */
    private Double payloadweightdragmodifier;

    /**
     *
     */
    private Double defaultcombatradius;

    /**
     *
     */
    private Integer defaulttimeonstation;

    /**
     *
     */
    private String defaultmissionprofile;

    /**
     *
     */
    private Integer requiresbuddyillumination;

    /**
     *
     */
    private Integer hypothetical;

    /**
     *
     */
    private Integer quickturnaround;

    /**
     *
     */
    private Integer quickturnaround_readytime;

    /**
     *
     */
    private Integer quickturnaround_maxsorties;

    /**
     *
     */
    private Integer quickturnaround_additionaltimepenalty;

    /**
     *
     */
    private Integer quickturnaround_airbornetime;

    /**
     *
     */
    private String quickturnaround_timeofday;

    /**
     *
     */
    private String winchestershotgun;

    /**
     *
     */
    private String cargo_type;

    /**
     *
     */
    private Double cargo_mass;

    /**
     *
     */
    private Double cargo_area;

    /**
     *
     */
    private Double cargo_crew;
    private Integer cargo_volume;
    /**
     *
     */
    private Integer cargo_paradropcapable;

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

    public Integer getReadytimeSustained() {
        return readytime_sustained;
    }

    public void setReadytimeSustained(Integer readytime_sustained) {
        this.readytime_sustained = readytime_sustained;
    }

    public String getLoadoutrole() {
        return loadoutrole;
    }

    public void setLoadoutrole(String loadoutrole) {
        this.loadoutrole = loadoutrole;
    }

    public String getTimeofday() {
        return timeofday;
    }

    public void setTimeofday(String timeofday) {
        this.timeofday = timeofday;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public Double getPayloadweightdragmodifier() {
        return payloadweightdragmodifier;
    }

    public void setPayloadweightdragmodifier(Double payloadweightdragmodifier) {
        this.payloadweightdragmodifier = payloadweightdragmodifier;
    }

    public void setDefaultcombatradius(Double defaultcombatradius) {
        this.defaultcombatradius = defaultcombatradius;
    }

    public Double getDefaultcombatradius() {
        return defaultcombatradius;
    }

    public Integer getDefaulttimeonstation() {
        return defaulttimeonstation;
    }

    public void setDefaulttimeonstation(Integer defaulttimeonstation) {
        this.defaulttimeonstation = defaulttimeonstation;
    }

    public String getDefaultmissionprofile() {
        return defaultmissionprofile;
    }

    public void setDefaultmissionprofile(String defaultmissionprofile) {
        this.defaultmissionprofile = defaultmissionprofile;
    }

    public Integer getRequiresbuddyillumination() {
        return requiresbuddyillumination;
    }

    public void setRequiresbuddyillumination(Integer requiresbuddyillumination) {
        this.requiresbuddyillumination = requiresbuddyillumination;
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
    public Integer getCargo_volume() {
        return cargo_volume;
    }

    public void setCargo_volume(Integer cargo_volume) {
        this.cargo_volume = cargo_volume;
    }

    public void setCargo_paradropcapable(Integer cargo_paradropcapable) {
        this.cargo_paradropcapable = cargo_paradropcapable;
    }

    public Integer getReadytime_sustained() {
        return readytime_sustained;
    }

    public Integer getQuickturnaround() {
        return quickturnaround;
    }

    public Integer getQuickturnaround_readytime() {
        return quickturnaround_readytime;
    }

    public Integer getQuickturnaround_maxsorties() {
        return quickturnaround_maxsorties;
    }

    public Integer getQuickturnaround_additionaltimepenalty() {
        return quickturnaround_additionaltimepenalty;
    }

    public Integer getQuickturnaround_airbornetime() {
        return quickturnaround_airbornetime;
    }

    public String getQuickturnaround_timeofday() {
        return quickturnaround_timeofday;
    }

    public String getWinchestershotgun() {
        return winchestershotgun;
    }

    public String getCargo_type() {
        return cargo_type;
    }

    public Double getCargo_mass() {
        return cargo_mass;
    }

    public Double getCargo_area() {
        return cargo_area;
    }

    public Double getCargo_crew() {
        return cargo_crew;
    }

    public Integer getCargo_paradropcapable() {
        return cargo_paradropcapable;
    }

    public void setReadytime_sustained(Integer readytime_sustained) {
        this.readytime_sustained = readytime_sustained;
    }

    public void setQuickturnaround(Integer quickturnaround) {
        this.quickturnaround = quickturnaround;
    }

    public void setQuickturnaround_readytime(Integer quickturnaround_readytime) {
        this.quickturnaround_readytime = quickturnaround_readytime;
    }

    public void setQuickturnaround_maxsorties(Integer quickturnaround_maxsorties) {
        this.quickturnaround_maxsorties = quickturnaround_maxsorties;
    }

    public void setQuickturnaround_additionaltimepenalty(Integer quickturnaround_additionaltimepenalty) {
        this.quickturnaround_additionaltimepenalty = quickturnaround_additionaltimepenalty;
    }

    public void setQuickturnaround_airbornetime(Integer quickturnaround_airbornetime) {
        this.quickturnaround_airbornetime = quickturnaround_airbornetime;
    }

    public void setQuickturnaround_timeofday(String quickturnaround_timeofday) {
        this.quickturnaround_timeofday = quickturnaround_timeofday;
    }

    public void setWinchestershotgun(String winchestershotgun) {
        this.winchestershotgun = winchestershotgun;
    }

    public void setCargo_type(String cargo_type) {
        this.cargo_type = cargo_type;
    }

    public void setCargo_mass(Double cargo_mass) {
        this.cargo_mass = cargo_mass;
    }

    public void setCargo_area(Double cargo_area) {
        this.cargo_area = cargo_area;
    }

    public void setCargo_crew(Double cargo_crew) {
        this.cargo_crew = cargo_crew;
    }
}
