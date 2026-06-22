package com.hsfw.dbmodule.entity.base.showmodel;

import java.io.Serializable;

public class ShowDataAircraft implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     *
     */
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
    private String category;

    /**
     *
     */
    private String type;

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
    private String icontype;

    /**
     *
     */
    private String operatorcountry;

    /**
     *
     */
    private String operatorservice;

    /**
     *
     */
    private Integer yearcommissioned;

    /**
     *
     */
    private Integer yeardecommissioned;

    /**
     *
     */
    private Double length;

    /**
     *
     */
    private Double span;

    /**
     *
     */
    private Double height;

    /**
     *
     */
    private Integer weightempty;

    /**
     *
     */
    private Integer weightmax;

    /**
     *
     */
    private Integer weightpayload;

    /**
     *
     */
    private Integer crew;

    /**
     *
     */
    private Double agility;

    /**
     *
     */
    private Double climbrate;

    /**
     *
     */
    private Integer oodadetectioncycle;

    /**
     *
     */
    private Integer oodatargetingcycle;

    /**
     *
     */
    private Integer oodaevasivecycle;

    /**
     *
     */
    private Integer totalendurance;

    /**
     *
     */
    private String physicalsizecode;

    /**
     *
     */
    private String runwaylengthcode;

    /**
     *
     */
    private Integer hypothetical;

    /**
     *
     */
    private Double cost;

    /**
     *
     */
    private Double damagepoints;

    /**
     *
     */
    private String aircraftenginearmor;

    /**
     *
     */
    private String aircraftfuselagearmor;

    /**
     *
     */
    private String aircraftcockpitarmor;

    /**
     *
     */
    private String visibility;

    /**
     *
     */
    private Integer fueloffloadrate;

    /**
     *
     */
    private String model3d;

    /**
     *
     */
    private String description;

    /**
     *
     */
    private String parentdirid;

    /**
     *
     */
    private String commonicontype;



    public Integer getId () {
        return id;
    }

    public void setId (Integer id) {
        this.id = id;
    }


    public String getCategory () {
        return category;
    }

    public void setCategory (String category) {
        this.category = category;
    }


    public String getType () {
        return type;
    }

    public void setType (String type) {
        this.type = type;
    }


    public String getName() {
        return name;
    }

    public void setName(String name){
        this.name = name == null ? null : name.trim();
    }


    public String getComments() {
        return comments;
    }

    public void setComments(String comments){
        this.comments = comments == null ? null : comments.trim();
    }


    public String getIcontype() {
        return icontype;
    }

    public void setIcontype(String icontype){
        this.icontype = icontype == null ? null : icontype.trim();
    }


    public String getOperatorcountry () {
        return operatorcountry;
    }

    public void setOperatorcountry (String operatorcountry) {
        this.operatorcountry = operatorcountry;
    }


    public String getOperatorservice () {
        return operatorservice;
    }

    public void setOperatorservice (String operatorservice) {
        this.operatorservice = operatorservice;
    }


    public Integer getYearcommissioned () {
        return yearcommissioned;
    }

    public void setYearcommissioned (Integer yearcommissioned) {
        this.yearcommissioned = yearcommissioned;
    }


    public Integer getYeardecommissioned () {
        return yeardecommissioned;
    }

    public void setYeardecommissioned (Integer yeardecommissioned) {
        this.yeardecommissioned = yeardecommissioned;
    }


    public Double getLength () {
        return length;
    }

    public void setLength (Double length) {
        this.length = length;
    }


    public Double getSpan () {
        return span;
    }

    public void setSpan (Double span) {
        this.span = span;
    }


    public Double getHeight () {
        return height;
    }

    public void setHeight (Double height) {
        this.height = height;
    }


    public Integer getWeightempty () {
        return weightempty;
    }

    public void setWeightempty (Integer weightempty) {
        this.weightempty = weightempty;
    }


    public Integer getWeightmax () {
        return weightmax;
    }

    public void setWeightmax (Integer weightmax) {
        this.weightmax = weightmax;
    }


    public Integer getWeightpayload () {
        return weightpayload;
    }

    public void setWeightpayload (Integer weightpayload) {
        this.weightpayload = weightpayload;
    }


    public Integer getCrew () {
        return crew;
    }

    public void setCrew (Integer crew) {
        this.crew = crew;
    }


    public Double getAgility () {
        return agility;
    }

    public void setAgility (Double agility) {
        this.agility = agility;
    }


    public Double getClimbrate () {
        return climbrate;
    }

    public void setClimbrate (Double climbrate) {
        this.climbrate = climbrate;
    }


    public Integer getOodadetectioncycle () {
        return oodadetectioncycle;
    }

    public void setOodadetectioncycle (Integer oodadetectioncycle) {
        this.oodadetectioncycle = oodadetectioncycle;
    }


    public Integer getOodatargetingcycle () {
        return oodatargetingcycle;
    }

    public void setOodatargetingcycle (Integer oodatargetingcycle) {
        this.oodatargetingcycle = oodatargetingcycle;
    }


    public Integer getOodaevasivecycle () {
        return oodaevasivecycle;
    }

    public void setOodaevasivecycle (Integer oodaevasivecycle) {
        this.oodaevasivecycle = oodaevasivecycle;
    }


    public Integer getTotalendurance () {
        return totalendurance;
    }

    public void setTotalendurance (Integer totalendurance) {
        this.totalendurance = totalendurance;
    }


    public String getPhysicalsizecode () {
        return physicalsizecode;
    }

    public void setPhysicalsizecode (String physicalsizecode) {
        this.physicalsizecode = physicalsizecode;
    }


    public String getRunwaylengthcode () {
        return runwaylengthcode;
    }

    public void setRunwaylengthcode (String runwaylengthcode) {
        this.runwaylengthcode = runwaylengthcode;
    }


    public Integer getHypothetical () {
        return hypothetical;
    }

    public void setHypothetical (Integer hypothetical) {
        this.hypothetical = hypothetical;
    }


    public Double getCost () {
        return cost;
    }

    public void setCost (Double cost) {
        this.cost = cost;
    }


    public Double getDamagepoints () {
        return damagepoints;
    }

    public void setDamagepoints (Double damagepoints) {
        this.damagepoints = damagepoints;
    }


    public String getAircraftenginearmor () {
        return aircraftenginearmor;
    }

    public void setAircraftenginearmor (String aircraftenginearmor) {
        this.aircraftenginearmor = aircraftenginearmor;
    }


    public String getAircraftfuselagearmor () {
        return aircraftfuselagearmor;
    }

    public void setAircraftfuselagearmor (String aircraftfuselagearmor) {
        this.aircraftfuselagearmor = aircraftfuselagearmor;
    }


    public String getAircraftcockpitarmor () {
        return aircraftcockpitarmor;
    }

    public void setAircraftcockpitarmor (String aircraftcockpitarmor) {
        this.aircraftcockpitarmor = aircraftcockpitarmor;
    }


    public String getVisibility() {
        return visibility;
    }

    public void setVisibility(String visibility){
        this.visibility = visibility == null ? null : visibility.trim();
    }


    public Integer getFueloffloadrate () {
        return fueloffloadrate;
    }

    public void setFueloffloadrate (Integer fueloffloadrate) {
        this.fueloffloadrate = fueloffloadrate;
    }


    public String getModel3d() {
        return model3d;
    }

    public void setModel3d(String model3d){
        this.model3d = model3d == null ? null : model3d.trim();
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description){
        this.description = description == null ? null : description.trim();
    }


    public String getParentdirid () {
        return parentdirid;
    }

    public void setParentdirid (String parentdirid) {
        this.parentdirid = parentdirid;
    }


    public String getCommonicontype() {
        return commonicontype;
    }

    public void setCommonicontype(String commonicontype){
        this.commonicontype = commonicontype == null ? null : commonicontype.trim();
    }


}