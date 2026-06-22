package com.hsfw.dbmodule.entity.base.component;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:13:11
 */
public class Datamount implements Serializable {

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
		private String name;
		
	/**
	 * 
	 */
		private String comments;
		
	/**
	 * 
	 */
		private Integer armorgeneral;
		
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
		private Integer magazinerof;
		
	/**
	 * 
	 */
		private Integer magazinecapacity;
		
	/**
	 * 
	 */
		private Double damagepoints;
		
	/**
	 * 
	 */
		private Integer logistic;
		
	/**
	 * 
	 */
		private Integer reservetarget;
		
	/**
	 * 
	 */
		private Integer canhotreload;
		
	/**
	 * 
	 */
		private Integer availability;
		
	/**
	 * 
	 */
		private Integer trainable;
		
	/**
	 * 
	 */
		private Integer autonomous;
		
	/**
	 * 
	 */
		private Integer localcontrol;
		
	/**
	 * 
	 */
		private Integer hypothetical;
		
	/**
	 * 
	 */
		private Integer cargo_type;
		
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
		
	/**
	 * 
	 */
		private Integer cargo_paradropcapable;
		
	/**
	 * 
	 */
		private Integer mobileunitcategory;
		
	/**
	 * 
	 */
		private Integer parentdirid;


	public static long getSerialVersionUID() {
		return serialVersionUID;
	}

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getComments() {
        return comments;
    }

    public Integer getArmorgeneral() {
        return armorgeneral;
    }

    public Integer getRof() {
        return rof;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Integer getMagazinerof() {
        return magazinerof;
    }

    public Integer getMagazinecapacity() {
        return magazinecapacity;
    }

    public Double getDamagepoints() {
        return damagepoints;
    }

    public Integer getLogistic() {
        return logistic;
    }

    public Integer getReservetarget() {
        return reservetarget;
    }

    public Integer getCanhotreload() {
        return canhotreload;
    }

    public Integer getAvailability() {
        return availability;
    }

    public Integer getTrainable() {
        return trainable;
    }

    public Integer getAutonomous() {
        return autonomous;
    }

    public Integer getLocalcontrol() {
        return localcontrol;
    }

    public Integer getHypothetical() {
        return hypothetical;
    }

    public Integer getCargo_type() {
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

    public Integer getMobileunitcategory() {
        return mobileunitcategory;
    }

    public Integer getParentdirid() {
        return parentdirid;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public void setArmorgeneral(Integer armorgeneral) {
        this.armorgeneral = armorgeneral;
    }

    public void setRof(Integer rof) {
        this.rof = rof;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public void setMagazinerof(Integer magazinerof) {
        this.magazinerof = magazinerof;
    }

    public void setMagazinecapacity(Integer magazinecapacity) {
        this.magazinecapacity = magazinecapacity;
    }

    public void setDamagepoints(Double damagepoints) {
        this.damagepoints = damagepoints;
    }

    public void setLogistic(Integer logistic) {
        this.logistic = logistic;
    }

    public void setReservetarget(Integer reservetarget) {
        this.reservetarget = reservetarget;
    }

    public void setCanhotreload(Integer canhotreload) {
        this.canhotreload = canhotreload;
    }

    public void setAvailability(Integer availability) {
        this.availability = availability;
    }

    public void setTrainable(Integer trainable) {
        this.trainable = trainable;
    }

    public void setAutonomous(Integer autonomous) {
        this.autonomous = autonomous;
    }

    public void setLocalcontrol(Integer localcontrol) {
        this.localcontrol = localcontrol;
    }

    public void setHypothetical(Integer hypothetical) {
        this.hypothetical = hypothetical;
    }

    public void setCargo_type(Integer cargo_type) {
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

    public void setCargo_paradropcapable(Integer cargo_paradropcapable) {
        this.cargo_paradropcapable = cargo_paradropcapable;
    }

    public void setMobileunitcategory(Integer mobileunitcategory) {
        this.mobileunitcategory = mobileunitcategory;
    }

    public void setParentdirid(Integer parentdirid) {
        this.parentdirid = parentdirid;
    }
}