package com.hsfw.dbmodule.entity.base.entitymodel;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:13:45
 */
public class Datafacility implements Serializable {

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
		private Integer category;
	private String mobilecategory;
		
	/**
	 * 
	 */
		private Integer operatorcountry;
		
	/**
	 * 
	 */
		private Integer operatorservice;
		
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
		private Integer area;
		
	/**
	 * 
	 */
		private Integer length;
		
	/**
	 * 
	 */
		private Integer width;
		
	/**
	 * 
	 */
		private Integer crew;
		
	/**
	 * 
	 */
		private Integer armorgeneral;
		
	/**
	 * 
	 */
		private Integer damagepoints;
		
	/**
	 * 
	 */
		private Integer mastheight;
		
	/**
	 * 
	 */
		private Integer missiledefense;
		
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
		private Integer mountsareaimpoints;
		
	/**
	 * 
	 */
		private Integer radius;
		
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
		private String model3d;
		
	/**
	 * 
	 */
		private String description;
		
	/**
	 * 
	 */
		private String icontype;
		
	/**
	 * 
	 */
		private Integer type;
		
	/**
	 * 
	 */
		private Integer parentdirid;
		
	/**
	 * 
	 */
		private String commonicontype;  /**/

		private String deprecated;

		private String tacviewname;

	private Double fueloffloadrate;

	private Double sensorthermaldefenseprobability;

	private Double thermalprotectionthreshold;

	private int thermaleffectheldtime;

	private Double thermaleffectoutflowrate;

	private int laserintermittentlaunchwaitingtime;

	private int laseronceexposureduration;

	private int quiltirradiationinterruptionmaxtime;

	private Double electromagneticaccumulationpercentage;

	private int retentiontimeofelectromagneticeffect;

	private Double lossrateofelectromagneticeffect;

	private int microwaveweaponmaxdurationofrecovery;

	private int microwaveweapononceexposureduration;

	private int microwaveweaponirradiationinterruption;

	private Double pulseemissionrate;

	private Double decodingsuccessprobability;

    public String getMobilecategory() {
        return mobilecategory;
    }

    public void setMobilecategory(String mobilecategory) {
        this.mobilecategory = mobilecategory;
    }

    public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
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
			
			
		public Integer getCategory () {
	        return category;
	    }
	
	    public void setCategory (Integer category) {
	        this.category = category;
	    }
	 
			
		public Integer getOperatorcountry () {
	        return operatorcountry;
	    }
	
	    public void setOperatorcountry (Integer operatorcountry) {
	        this.operatorcountry = operatorcountry;
	    }
	 
			
		public Integer getOperatorservice () {
	        return operatorservice;
	    }
	
	    public void setOperatorservice (Integer operatorservice) {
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
	 
			
		public Integer getArea () {
	        return area;
	    }
	
	    public void setArea (Integer area) {
	        this.area = area;
	    }
	 
			
		public Integer getLength () {
	        return length;
	    }
	
	    public void setLength (Integer length) {
	        this.length = length;
	    }
	 
			
		public Integer getWidth () {
	        return width;
	    }
	
	    public void setWidth (Integer width) {
	        this.width = width;
	    }
	 
			
		public Integer getCrew () {
	        return crew;
	    }
	
	    public void setCrew (Integer crew) {
	        this.crew = crew;
	    }
	 
			
		public Integer getArmorgeneral () {
	        return armorgeneral;
	    }
	
	    public void setArmorgeneral (Integer armorgeneral) {
	        this.armorgeneral = armorgeneral;
	    }
	 
			
		public Integer getDamagepoints () {
	        return damagepoints;
	    }
	
	    public void setDamagepoints (Integer damagepoints) {
	        this.damagepoints = damagepoints;
	    }
	 
			
		public Integer getMastheight () {
	        return mastheight;
	    }
	
	    public void setMastheight (Integer mastheight) {
	        this.mastheight = mastheight;
	    }
	 
			
		public Integer getMissiledefense () {
	        return missiledefense;
	    }
	
	    public void setMissiledefense (Integer missiledefense) {
	        this.missiledefense = missiledefense;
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
	 
			
		public Integer getMountsareaimpoints () {
	        return mountsareaimpoints;
	    }
	
	    public void setMountsareaimpoints (Integer mountsareaimpoints) {
	        this.mountsareaimpoints = mountsareaimpoints;
	    }
	 
			
		public Integer getRadius () {
	        return radius;
	    }
	
	    public void setRadius (Integer radius) {
	        this.radius = radius;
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
			
				
		public String getIcontype() {
	        return icontype;
	    }
	
	    public void setIcontype(String icontype){
	        this.icontype = icontype == null ? null : icontype.trim();
	    }
			
			
		public Integer getType () {
	        return type;
	    }
	
	    public void setType (Integer type) {
	        this.type = type;
	    }
	 
			
		public Integer getParentdirid () {
	        return parentdirid;
	    }
	
	    public void setParentdirid (Integer parentdirid) {
	        this.parentdirid = parentdirid;
	    }
	 
				
		public String getCommonicontype() {
	        return commonicontype;
	    }
	
	    public void setCommonicontype(String commonicontype){
	        this.commonicontype = commonicontype == null ? null : commonicontype.trim();
	    }

	public String getDeprecated() {
		return deprecated;
	}

	public void setDeprecated(String deprecated) {
		this.deprecated = deprecated;
	}

	public String getTacviewname() {
		return tacviewname;
	}

	public void setTacviewname(String tacviewname) {
		this.tacviewname = tacviewname;
	}

	public Double getFueloffloadrate() {
		return fueloffloadrate;
	}

	public void setFueloffloadrate(Double fueloffloadrate) {
		this.fueloffloadrate = fueloffloadrate;
	}

	public Double getSensorthermaldefenseprobability() {
		return sensorthermaldefenseprobability;
	}

	public void setSensorthermaldefenseprobability(Double sensorthermaldefenseprobability) {
		this.sensorthermaldefenseprobability = sensorthermaldefenseprobability;
	}

	public Double getThermalprotectionthreshold() {
		return thermalprotectionthreshold;
	}

	public void setThermalprotectionthreshold(Double thermalprotectionthreshold) {
		this.thermalprotectionthreshold = thermalprotectionthreshold;
	}

	public int getThermaleffectheldtime() {
		return thermaleffectheldtime;
	}

	public void setThermaleffectheldtime(int thermaleffectheldtime) {
		this.thermaleffectheldtime = thermaleffectheldtime;
	}

	public Double getThermaleffectoutflowrate() {
		return thermaleffectoutflowrate;
	}

	public void setThermaleffectoutflowrate(Double thermaleffectoutflowrate) {
		this.thermaleffectoutflowrate = thermaleffectoutflowrate;
	}

	public int getLaserintermittentlaunchwaitingtime() {
		return laserintermittentlaunchwaitingtime;
	}

	public void setLaserintermittentlaunchwaitingtime(int laserintermittentlaunchwaitingtime) {
		this.laserintermittentlaunchwaitingtime = laserintermittentlaunchwaitingtime;
	}

	public int getLaseronceexposureduration() {
		return laseronceexposureduration;
	}

	public void setLaseronceexposureduration(int laseronceexposureduration) {
		this.laseronceexposureduration = laseronceexposureduration;
	}

	public int getQuiltirradiationinterruptionmaxtime() {
		return quiltirradiationinterruptionmaxtime;
	}

	public void setQuiltirradiationinterruptionmaxtime(int quiltirradiationinterruptionmaxtime) {
		this.quiltirradiationinterruptionmaxtime = quiltirradiationinterruptionmaxtime;
	}

	public Double getElectromagneticaccumulationpercentage() {
		return electromagneticaccumulationpercentage;
	}

	public void setElectromagneticaccumulationpercentage(Double electromagneticaccumulationpercentage) {
		this.electromagneticaccumulationpercentage = electromagneticaccumulationpercentage;
	}

	public int getRetentiontimeofelectromagneticeffect() {
		return retentiontimeofelectromagneticeffect;
	}

	public void setRetentiontimeofelectromagneticeffect(int retentiontimeofelectromagneticeffect) {
		this.retentiontimeofelectromagneticeffect = retentiontimeofelectromagneticeffect;
	}

	public Double getLossrateofelectromagneticeffect() {
		return lossrateofelectromagneticeffect;
	}

	public void setLossrateofelectromagneticeffect(Double lossrateofelectromagneticeffect) {
		this.lossrateofelectromagneticeffect = lossrateofelectromagneticeffect;
	}

	public int getMicrowaveweaponmaxdurationofrecovery() {
		return microwaveweaponmaxdurationofrecovery;
	}

	public void setMicrowaveweaponmaxdurationofrecovery(int microwaveweaponmaxdurationofrecovery) {
		this.microwaveweaponmaxdurationofrecovery = microwaveweaponmaxdurationofrecovery;
	}

	public int getMicrowaveweapononceexposureduration() {
		return microwaveweapononceexposureduration;
	}

	public void setMicrowaveweapononceexposureduration(int microwaveweapononceexposureduration) {
		this.microwaveweapononceexposureduration = microwaveweapononceexposureduration;
	}

	public int getMicrowaveweaponirradiationinterruption() {
		return microwaveweaponirradiationinterruption;
	}

	public void setMicrowaveweaponirradiationinterruption(int microwaveweaponirradiationinterruption) {
		this.microwaveweaponirradiationinterruption = microwaveweaponirradiationinterruption;
	}

	public Double getPulseemissionrate() {
		return pulseemissionrate;
	}

	public void setPulseemissionrate(Double pulseemissionrate) {
		this.pulseemissionrate = pulseemissionrate;
	}

	public Double getDecodingsuccessprobability() {
		return decodingsuccessprobability;
	}

	public void setDecodingsuccessprobability(Double decodingsuccessprobability) {
		this.decodingsuccessprobability = decodingsuccessprobability;
	}
}