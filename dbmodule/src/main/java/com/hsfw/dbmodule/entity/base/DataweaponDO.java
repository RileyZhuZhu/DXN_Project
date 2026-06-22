package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DataweaponDO {
    private String guid;

    private Integer id;

    private Integer type;

    private Integer generation;

    private Double length;

    private Double span;

    private Double diameter;

    private Integer weight;

    private Integer burnoutweight;

    private Double cruisealtitude;

    private Double cruisealtitude_asl;

    private Integer waypointnumber;

    private Integer illuminationtime;

    private Integer cep;

    private Integer cepsurface;

    private Double airpok;

    private Double surfacepok;

    private Double landpok;

    private Double subsurfacepok;

    private Double climbrate;

    private Double airrangemax;

    private Double airrangemin;

    private Double surfacerangemax;

    private Double surfacerangemin;

    private Double landrangemax;

    private Double landrangemin;

    private Double subsurfacerangemax;

    private Double subsurfacerangemin;

    private Integer launchspeedmax;

    private Integer launchspeedmin;

    private Double launchaltitudemax;

    private Double launchaltitudemin;

    private Double launchaltitudemax_asl;

    private Double launchaltitudemin_asl;

    private Integer targetspeedmax;

    private Integer targetspeedmin;

    private Double targetaltitudemax;

    private Double targetaltitudemin;

    private Double targetaltitudemax_asl;

    private Double targetaltitudemin_asl;

    private Double snapupdownaltitude;

    private Boolean canactassensor;

    private Integer maxflighttime;

    private Integer detonationdelay;

    private Integer torpedospeedcruise;

    private Double torpedorangecruise;

    private Integer torpedospeedfull;

    private Double torpedorangefull;

    private Boolean hypothetical;

    private Boolean buddyilluminationforcec;

    private Integer cargo_type;

    private Double cargo_mass;

    private Integer cargo_volume;

    private Double cargo_area;

    private Double cargo_crew;

    private Boolean cargo_paradropcapable;

    private Double cost;

    private String icontype;

    private Integer parentdirid;

    private String commonicontype;

    private String name;

    private String comments;

    private String model3d;

    private String description;

    private String operatorcountry;

    private String tacviewname;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    private String remark;

    private Double sensorthermaldefenseprobability;

    private int thermaleffectheldtime;

    private Double thermaleffectoutflowrate;

    private int laserintermittentlaunchwaitingtime;

    private int laseronceexposureduration;

    private int quiltirradiationinterruptionmaxtime;

    private Double microwavetrackingacceleration;

    private Double angleofillumination;

    private Double commdevicedamagedistance;

    private Double commdevicedamageprobality;

    private Double microwavedistanceattenuationindex;

    private Double lowerfrequencylimmit;

    private Double upperfrequencylimmit;

    private Double microwavepathattenuationdistancecoefficient;

    private Double sensoedamagedistance;

    private Double sersondamageprobality;

    private Double microwaveunitdamagedistance;

    private int beamtype;

    private Double microwaveweaponpower;

    private Double ratioofmicrowaveweaponpowertodamage;

    private Double electromagneticaccumulationpercentage;

    private int retentiontimeofelectromagneticeffect;

    private Double lossrateofelectromagneticeffect;

    private int microwaveweaponmaxdurationofrecovery;

    private int microwaveweapononceexposureduration;

    private int pulseemissionrate;

    private Float dbinertialnaverrordistance;

    private Float dbinertialnaverrorangle;

    private Double errorinertialnavangle;

    private Double targetaltitudehperror;

    private Double targetdistancehperror;

    private Double targetanglehperror;

    private Double targetspeedhperror;

    private Double targetaltitudemperror;

    private Double targetdistancemperror;

    private Double targetanglemperror;

    private Double targetspeedmperror;

    private Double targetaltitudelperror;

    private Double targetdistancelperror;

    private Double targetanglelperror;

    private Double targetspeedlperror;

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

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getGeneration() {
        return generation;
    }

    public void setGeneration(Integer generation) {
        this.generation = generation;
    }

    public Double getLength() {
        return length;
    }

    public void setLength(Double length) {
        this.length = length;
    }

    public Double getSpan() {
        return span;
    }

    public void setSpan(Double span) {
        this.span = span;
    }

    public Double getDiameter() {
        return diameter;
    }

    public void setDiameter(Double diameter) {
        this.diameter = diameter;
    }

    public Integer getWeight() {
        return weight;
    }

    public void setWeight(Integer weight) {
        this.weight = weight;
    }

    public Integer getBurnoutweight() {
        return burnoutweight;
    }

    public void setBurnoutweight(Integer burnoutweight) {
        this.burnoutweight = burnoutweight;
    }

    public Double getCruisealtitude() {
        return cruisealtitude;
    }

    public void setCruisealtitude(Double cruisealtitude) {
        this.cruisealtitude = cruisealtitude;
    }

    public Double getCruisealtitude_asl() {
        return cruisealtitude_asl;
    }

    public void setCruisealtitude_asl(Double cruisealtitude_asl) {
        this.cruisealtitude_asl = cruisealtitude_asl;
    }

    public Integer getWaypointnumber() {
        return waypointnumber;
    }

    public void setWaypointnumber(Integer waypointnumber) {
        this.waypointnumber = waypointnumber;
    }

    public Integer getIlluminationtime() {
        return illuminationtime;
    }

    public void setIlluminationtime(Integer illuminationtime) {
        this.illuminationtime = illuminationtime;
    }

    public Integer getCep() {
        return cep;
    }

    public void setCep(Integer cep) {
        this.cep = cep;
    }

    public Integer getCepsurface() {
        return cepsurface;
    }

    public void setCepsurface(Integer cepsurface) {
        this.cepsurface = cepsurface;
    }

    public Double getAirpok() {
        return airpok;
    }

    public void setAirpok(Double airpok) {
        this.airpok = airpok;
    }

    public Double getSurfacepok() {
        return surfacepok;
    }

    public void setSurfacepok(Double surfacepok) {
        this.surfacepok = surfacepok;
    }

    public Double getLandpok() {
        return landpok;
    }

    public void setLandpok(Double landpok) {
        this.landpok = landpok;
    }

    public Double getSubsurfacepok() {
        return subsurfacepok;
    }

    public void setSubsurfacepok(Double subsurfacepok) {
        this.subsurfacepok = subsurfacepok;
    }

    public Double getClimbrate() {
        return climbrate;
    }

    public void setClimbrate(Double climbrate) {
        this.climbrate = climbrate;
    }

    public Double getAirrangemax() {
        return airrangemax;
    }

    public void setAirrangemax(Double airrangemax) {
        this.airrangemax = airrangemax;
    }

    public Double getAirrangemin() {
        return airrangemin;
    }

    public void setAirrangemin(Double airrangemin) {
        this.airrangemin = airrangemin;
    }

    public Double getSurfacerangemax() {
        return surfacerangemax;
    }

    public void setSurfacerangemax(Double surfacerangemax) {
        this.surfacerangemax = surfacerangemax;
    }

    public Double getSurfacerangemin() {
        return surfacerangemin;
    }

    public void setSurfacerangemin(Double surfacerangemin) {
        this.surfacerangemin = surfacerangemin;
    }

    public Double getLandrangemax() {
        return landrangemax;
    }

    public void setLandrangemax(Double landrangemax) {
        this.landrangemax = landrangemax;
    }

    public Double getLandrangemin() {
        return landrangemin;
    }

    public void setLandrangemin(Double landrangemin) {
        this.landrangemin = landrangemin;
    }

    public Double getSubsurfacerangemax() {
        return subsurfacerangemax;
    }

    public void setSubsurfacerangemax(Double subsurfacerangemax) {
        this.subsurfacerangemax = subsurfacerangemax;
    }

    public Double getSubsurfacerangemin() {
        return subsurfacerangemin;
    }

    public void setSubsurfacerangemin(Double subsurfacerangemin) {
        this.subsurfacerangemin = subsurfacerangemin;
    }

    public Integer getLaunchspeedmax() {
        return launchspeedmax;
    }

    public void setLaunchspeedmax(Integer launchspeedmax) {
        this.launchspeedmax = launchspeedmax;
    }

    public Integer getLaunchspeedmin() {
        return launchspeedmin;
    }

    public void setLaunchspeedmin(Integer launchspeedmin) {
        this.launchspeedmin = launchspeedmin;
    }

    public Double getLaunchaltitudemax() {
        return launchaltitudemax;
    }

    public void setLaunchaltitudemax(Double launchaltitudemax) {
        this.launchaltitudemax = launchaltitudemax;
    }

    public Double getLaunchaltitudemin() {
        return launchaltitudemin;
    }

    public void setLaunchaltitudemin(Double launchaltitudemin) {
        this.launchaltitudemin = launchaltitudemin;
    }

    public Double getLaunchaltitudemax_asl() {
        return launchaltitudemax_asl;
    }

    public void setLaunchaltitudemax_asl(Double launchaltitudemax_asl) {
        this.launchaltitudemax_asl = launchaltitudemax_asl;
    }

    public Double getLaunchaltitudemin_asl() {
        return launchaltitudemin_asl;
    }

    public void setLaunchaltitudemin_asl(Double launchaltitudemin_asl) {
        this.launchaltitudemin_asl = launchaltitudemin_asl;
    }

    public Integer getTargetspeedmax() {
        return targetspeedmax;
    }

    public void setTargetspeedmax(Integer targetspeedmax) {
        this.targetspeedmax = targetspeedmax;
    }

    public Integer getTargetspeedmin() {
        return targetspeedmin;
    }

    public void setTargetspeedmin(Integer targetspeedmin) {
        this.targetspeedmin = targetspeedmin;
    }

    public Double getTargetaltitudemax() {
        return targetaltitudemax;
    }

    public void setTargetaltitudemax(Double targetaltitudemax) {
        this.targetaltitudemax = targetaltitudemax;
    }

    public Double getTargetaltitudemin() {
        return targetaltitudemin;
    }

    public void setTargetaltitudemin(Double targetaltitudemin) {
        this.targetaltitudemin = targetaltitudemin;
    }

    public Double getTargetaltitudemax_asl() {
        return targetaltitudemax_asl;
    }

    public void setTargetaltitudemax_asl(Double targetaltitudemax_asl) {
        this.targetaltitudemax_asl = targetaltitudemax_asl;
    }

    public Double getTargetaltitudemin_asl() {
        return targetaltitudemin_asl;
    }

    public void setTargetaltitudemin_asl(Double targetaltitudemin_asl) {
        this.targetaltitudemin_asl = targetaltitudemin_asl;
    }

    public Double getSnapupdownaltitude() {
        return snapupdownaltitude;
    }

    public void setSnapupdownaltitude(Double snapupdownaltitude) {
        this.snapupdownaltitude = snapupdownaltitude;
    }

    public Boolean getCanactassensor() {
        return canactassensor;
    }

    public void setCanactassensor(Boolean canactassensor) {
        this.canactassensor = canactassensor;
    }

    public Integer getMaxflighttime() {
        return maxflighttime;
    }

    public void setMaxflighttime(Integer maxflighttime) {
        this.maxflighttime = maxflighttime;
    }

    public Integer getDetonationdelay() {
        return detonationdelay;
    }

    public void setDetonationdelay(Integer detonationdelay) {
        this.detonationdelay = detonationdelay;
    }

    public Integer getTorpedospeedcruise() {
        return torpedospeedcruise;
    }

    public void setTorpedospeedcruise(Integer torpedospeedcruise) {
        this.torpedospeedcruise = torpedospeedcruise;
    }

    public Double getTorpedorangecruise() {
        return torpedorangecruise;
    }

    public void setTorpedorangecruise(Double torpedorangecruise) {
        this.torpedorangecruise = torpedorangecruise;
    }

    public Integer getTorpedospeedfull() {
        return torpedospeedfull;
    }

    public void setTorpedospeedfull(Integer torpedospeedfull) {
        this.torpedospeedfull = torpedospeedfull;
    }

    public Double getTorpedorangefull() {
        return torpedorangefull;
    }

    public void setTorpedorangefull(Double torpedorangefull) {
        this.torpedorangefull = torpedorangefull;
    }

    public Boolean getHypothetical() {
        return hypothetical;
    }

    public void setHypothetical(Boolean hypothetical) {
        this.hypothetical = hypothetical;
    }

    public Boolean getBuddyilluminationforcec() {
        return buddyilluminationforcec;
    }

    public void setBuddyilluminationforcec(Boolean buddyilluminationforcec) {
        this.buddyilluminationforcec = buddyilluminationforcec;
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

    public Integer getCargo_volume() {
        return cargo_volume;
    }

    public void setCargo_volume(Integer cargo_volume) {
        this.cargo_volume = cargo_volume;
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

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public String getIcontype() {
        return icontype;
    }

    public void setIcontype(String icontype) {
        this.icontype = icontype == null ? null : icontype.trim();
    }

    public Integer getParentdirid() {
        return parentdirid;
    }

    public void setParentdirid(Integer parentdirid) {
        this.parentdirid = parentdirid;
    }

    public String getCommonicontype() {
        return commonicontype;
    }

    public void setCommonicontype(String commonicontype) {
        this.commonicontype = commonicontype == null ? null : commonicontype.trim();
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

    public String getModel3d() {
        return model3d;
    }

    public void setModel3d(String model3d) {
        this.model3d = model3d == null ? null : model3d.trim();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    public String getOperatorcountry() {
        return operatorcountry;
    }

    public void setOperatorcountry(String operatorcountry) {
        this.operatorcountry = operatorcountry == null ? null : operatorcountry.trim();
    }

    public String getTacviewname() {
        return tacviewname;
    }

    public void setTacviewname(String tacviewname) {
        this.tacviewname = tacviewname;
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

    public Double getSensorthermaldefenseprobability() {
        return sensorthermaldefenseprobability;
    }

    public void setSensorthermaldefenseprobability(Double sensorthermaldefenseprobability) {
        this.sensorthermaldefenseprobability = sensorthermaldefenseprobability;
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

    public Double getMicrowavetrackingacceleration() {
        return microwavetrackingacceleration;
    }

    public void setMicrowavetrackingacceleration(Double microwavetrackingacceleration) {
        this.microwavetrackingacceleration = microwavetrackingacceleration;
    }

    public Double getAngleofillumination() {
        return angleofillumination;
    }

    public void setAngleofillumination(Double angleofillumination) {
        this.angleofillumination = angleofillumination;
    }

    public Double getCommdevicedamagedistance() {
        return commdevicedamagedistance;
    }

    public void setCommdevicedamagedistance(Double commdevicedamagedistance) {
        this.commdevicedamagedistance = commdevicedamagedistance;
    }

    public Double getCommdevicedamageprobality() {
        return commdevicedamageprobality;
    }

    public void setCommdevicedamageprobality(Double commdevicedamageprobality) {
        this.commdevicedamageprobality = commdevicedamageprobality;
    }

    public Double getMicrowavedistanceattenuationindex() {
        return microwavedistanceattenuationindex;
    }

    public void setMicrowavedistanceattenuationindex(Double microwavedistanceattenuationindex) {
        this.microwavedistanceattenuationindex = microwavedistanceattenuationindex;
    }

    public Double getLowerfrequencylimmit() {
        return lowerfrequencylimmit;
    }

    public void setLowerfrequencylimmit(Double lowerfrequencylimmit) {
        this.lowerfrequencylimmit = lowerfrequencylimmit;
    }

    public Double getUpperfrequencylimmit() {
        return upperfrequencylimmit;
    }

    public void setUpperfrequencylimmit(Double upperfrequencylimmit) {
        this.upperfrequencylimmit = upperfrequencylimmit;
    }

    public Double getMicrowavepathattenuationdistancecoefficient() {
        return microwavepathattenuationdistancecoefficient;
    }

    public void setMicrowavepathattenuationdistancecoefficient(Double microwavepathattenuationdistancecoefficient) {
        this.microwavepathattenuationdistancecoefficient = microwavepathattenuationdistancecoefficient;
    }

    public Double getSensoedamagedistance() {
        return sensoedamagedistance;
    }

    public void setSensoedamagedistance(Double sensoedamagedistance) {
        this.sensoedamagedistance = sensoedamagedistance;
    }

    public Double getSersondamageprobality() {
        return sersondamageprobality;
    }

    public void setSersondamageprobality(Double sersondamageprobality) {
        this.sersondamageprobality = sersondamageprobality;
    }

    public Double getMicrowaveunitdamagedistance() {
        return microwaveunitdamagedistance;
    }

    public void setMicrowaveunitdamagedistance(Double microwaveunitdamagedistance) {
        this.microwaveunitdamagedistance = microwaveunitdamagedistance;
    }

    public int getBeamtype() {
        return beamtype;
    }

    public void setBeamtype(int beamtype) {
        this.beamtype = beamtype;
    }

    public Double getMicrowaveweaponpower() {
        return microwaveweaponpower;
    }

    public void setMicrowaveweaponpower(Double microwaveweaponpower) {
        this.microwaveweaponpower = microwaveweaponpower;
    }

    public Double getRatioofmicrowaveweaponpowertodamage() {
        return ratioofmicrowaveweaponpowertodamage;
    }

    public void setRatioofmicrowaveweaponpowertodamage(Double ratioofmicrowaveweaponpowertodamage) {
        this.ratioofmicrowaveweaponpowertodamage = ratioofmicrowaveweaponpowertodamage;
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

    public int getPulseemissionrate() {
        return pulseemissionrate;
    }

    public void setPulseemissionrate(int pulseemissionrate) {
        this.pulseemissionrate = pulseemissionrate;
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

    public Double getTargetaltitudehperror() {
        return targetaltitudehperror;
    }

    public void setTargetaltitudehperror(Double targetaltitudehperror) {
        this.targetaltitudehperror = targetaltitudehperror;
    }

    public Double getTargetdistancehperror() {
        return targetdistancehperror;
    }

    public void setTargetdistancehperror(Double targetdistancehperror) {
        this.targetdistancehperror = targetdistancehperror;
    }

    public Double getTargetanglehperror() {
        return targetanglehperror;
    }

    public void setTargetanglehperror(Double targetanglehperror) {
        this.targetanglehperror = targetanglehperror;
    }

    public Double getTargetspeedhperror() {
        return targetspeedhperror;
    }

    public void setTargetspeedhperror(Double targetspeedhperror) {
        this.targetspeedhperror = targetspeedhperror;
    }

    public Double getTargetaltitudemperror() {
        return targetaltitudemperror;
    }

    public void setTargetaltitudemperror(Double targetaltitudemperror) {
        this.targetaltitudemperror = targetaltitudemperror;
    }

    public Double getTargetdistancemperror() {
        return targetdistancemperror;
    }

    public void setTargetdistancemperror(Double targetdistancemperror) {
        this.targetdistancemperror = targetdistancemperror;
    }

    public Double getTargetanglemperror() {
        return targetanglemperror;
    }

    public void setTargetanglemperror(Double targetanglemperror) {
        this.targetanglemperror = targetanglemperror;
    }

    public Double getTargetspeedmperror() {
        return targetspeedmperror;
    }

    public void setTargetspeedmperror(Double targetspeedmperror) {
        this.targetspeedmperror = targetspeedmperror;
    }

    public Double getTargetaltitudelperror() {
        return targetaltitudelperror;
    }

    public void setTargetaltitudelperror(Double targetaltitudelperror) {
        this.targetaltitudelperror = targetaltitudelperror;
    }

    public Double getTargetdistancelperror() {
        return targetdistancelperror;
    }

    public void setTargetdistancelperror(Double targetdistancelperror) {
        this.targetdistancelperror = targetdistancelperror;
    }

    public Double getTargetanglelperror() {
        return targetanglelperror;
    }

    public void setTargetanglelperror(Double targetanglelperror) {
        this.targetanglelperror = targetanglelperror;
    }

    public Double getTargetspeedlperror() {
        return targetspeedlperror;
    }

    public void setTargetspeedlperror(Double targetspeedlperror) {
        this.targetspeedlperror = targetspeedlperror;
    }

    public Boolean isCargo_paradropcapable() {
        return cargo_paradropcapable;
    }

    public Boolean isBuddyilluminationforcec() {
        return buddyilluminationforcec;
    }

    public Boolean isHypothetical() {
        return hypothetical;
    }

    public Boolean isCanactassensor() {
        return canactassensor;
    }
}