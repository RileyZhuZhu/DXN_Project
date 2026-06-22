package com.hsfw.dbmodule.entity.base.entitymodel;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 *
 *
 * @author fuce
 * @email
 * @date 2019-07-02 15:28:51
 */
public class Dataaircraft implements Serializable {

	private static final long serialVersionUID = 1L;


	/**
	 *
	 */
	private Integer id;
	private String guid;

	/**
	 *
	 */
	private Integer category;

	/**
	 *
	 */
	private Integer type;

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
	private Integer physicalsizecode;

	/**
	 *
	 */
	private Integer runwaylengthcode;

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
	private Integer aircraftenginearmor;

	/**
	 *
	 */
	private Integer aircraftfuselagearmor;

	/**
	 *
	 */
	private Integer aircraftcockpitarmor;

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
	private Integer parentdirid;

	/**
	 *
	 */
	private String commonicontype;
	private String deprecated;
	private String tacviewname;
	private Double refuelingincapability;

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

	private int jammedactiontimedelay;

	private Float dbinertialnaverrordistance;

	private Float dbinertialnaverrorangle;

	private Double errorinertialnavangle;

	public String getGuid() {
		return guid;
	}

	public void setGuid(String guid) {
		this.guid = guid;
	}

	public Integer getId () {
		return id;
	}

	public void setId (Integer id) {
		this.id = id;
	}


	public Integer getCategory () {
		return category;
	}

	public void setCategory (Integer category) {
		this.category = category;
	}


	public Integer getType () {
		return type;
	}

	public void setType (Integer type) {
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


	public Integer getPhysicalsizecode () {
		return physicalsizecode;
	}

	public void setPhysicalsizecode (Integer physicalsizecode) {
		this.physicalsizecode = physicalsizecode;
	}


	public Integer getRunwaylengthcode () {
		return runwaylengthcode;
	}

	public void setRunwaylengthcode (Integer runwaylengthcode) {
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


	public Integer getAircraftenginearmor () {
		return aircraftenginearmor;
	}

	public void setAircraftenginearmor (Integer aircraftenginearmor) {
		this.aircraftenginearmor = aircraftenginearmor;
	}


	public Integer getAircraftfuselagearmor () {
		return aircraftfuselagearmor;
	}

	public void setAircraftfuselagearmor (Integer aircraftfuselagearmor) {
		this.aircraftfuselagearmor = aircraftfuselagearmor;
	}


	public Integer getAircraftcockpitarmor () {
		return aircraftcockpitarmor;
	}

	public void setAircraftcockpitarmor (Integer aircraftcockpitarmor) {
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

	public Double getRefuelingincapability() {
		return refuelingincapability;
	}

	public void setRefuelingincapability(Double refuelingincapability) {
		this.refuelingincapability = refuelingincapability;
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

	public int getJammedactiontimedelay() {
		return jammedactiontimedelay;
	}

	public void setJammedactiontimedelay(int jammedactiontimedelay) {
		this.jammedactiontimedelay = jammedactiontimedelay;
	}

	public Float getDbinertialnaverrordistance() {
		return dbinertialnaverrordistance;
	}

	public void setDbinertialnaverrordistance(Float dbinertialnaverrordistance) {
		this.dbinertialnaverrordistance = dbinertialnaverrordistance;
	}

	public Float getDbinertialnaverrorangle() {
		return dbinertialnaverrorangle;
	}

	public void setDbinertialnaverrorangle(Float dbinertialnaverrorangle) {
		this.dbinertialnaverrorangle = dbinertialnaverrorangle;
	}

	public Double getErrorinertialnavangle() {
		return errorinertialnavangle;
	}

	public void setErrorinertialnavangle(Double errorinertialnavangle) {
		this.errorinertialnavangle = errorinertialnavangle;
	}

	public Map<String,Object> toMap(){
		Map<String,Object> mmp = new HashMap<>();
		//mmp.put();
		mmp.put("id",id);
		mmp.put("category",category);
		mmp.put("type",type);
		mmp.put("name",name);
		mmp.put("comments",comments);
		mmp.put("icontype",icontype);
		mmp.put("operatorcountry",operatorcountry);
		mmp.put("operatorservice",operatorservice);
		mmp.put("yearcommissioned",yearcommissioned);
		mmp.put("yeardecommissioned",yeardecommissioned);
		mmp.put("length",length);
		mmp.put("span",span);
		mmp.put("height",height);
		mmp.put("weightempty",weightempty);
		mmp.put("weightmax",weightmax);
		mmp.put("weightpayload",weightpayload);
		mmp.put("crew",crew);
		mmp.put("agility",agility);
		mmp.put("climbrate",climbrate);
		mmp.put("oodadetectioncycle",oodadetectioncycle);
		mmp.put("oodatargetingcycle",oodatargetingcycle);
		mmp.put("oodaevasivecycle",oodaevasivecycle);
		mmp.put("totalendurance",totalendurance);
		mmp.put("physicalsizecode",physicalsizecode);
		mmp.put("runwaylengthcode",runwaylengthcode);
		mmp.put("hypothetical",hypothetical);
		mmp.put("cost",cost);
		mmp.put("damagepoints",damagepoints);
		mmp.put("aircraftenginearmor",aircraftenginearmor);
		mmp.put("aircraftfuselagearmor",aircraftfuselagearmor);
		mmp.put("aircraftcockpitarmor",aircraftcockpitarmor);
		mmp.put("visibility",visibility);
		mmp.put("fueloffloadrate",fueloffloadrate);
		mmp.put("model3d",model3d);
		mmp.put("description",description);
		mmp.put("parentdirid",parentdirid);
		mmp.put("commonicontype",commonicontype);
		mmp.put("deprecated",deprecated);
		mmp.put("tacviewname",tacviewname);
		return mmp;
	}
}