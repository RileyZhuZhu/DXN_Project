package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class DatasubmarineDO {
    private String guid;

    private Integer id;

    private Integer category;

    private Integer type;

    private Integer operatorcountry;

    private Integer operatorservice;

    private Integer yearcommissioned;

    private Integer yeardecommissioned;

    private Integer maxdepth;

    private Integer damagepoints;

    private Double length;

    private Double beam;

    private Double draft;

    private Double height;

    private Integer displacementempty;

    private Integer displacementstandard;

    private Integer displacementfull;

    private Integer crew;

    private Integer oodadetectioncycle;

    private Integer oodatargetingcycle;

    private Integer oodaevasivecycle;

    private Double rovradius;

    private Integer physicalsizecode;

    private Boolean hypothetical;

    private Double cost;

    private Integer cargo_volume;

    private String icontype;

    private Integer parentdirid;

    private String commonicontype;

    private String name;

    private String comments;

    private String model3d;

    private String description;

    private String tacviewname;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    private String remark;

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

    public Integer getCategory() {
        return category;
    }

    public void setCategory(Integer category) {
        this.category = category;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getOperatorcountry() {
        return operatorcountry;
    }

    public void setOperatorcountry(Integer operatorcountry) {
        this.operatorcountry = operatorcountry;
    }

    public Integer getOperatorservice() {
        return operatorservice;
    }

    public void setOperatorservice(Integer operatorservice) {
        this.operatorservice = operatorservice;
    }

    public Integer getYearcommissioned() {
        return yearcommissioned;
    }

    public void setYearcommissioned(Integer yearcommissioned) {
        this.yearcommissioned = yearcommissioned;
    }

    public Integer getYeardecommissioned() {
        return yeardecommissioned;
    }

    public void setYeardecommissioned(Integer yeardecommissioned) {
        this.yeardecommissioned = yeardecommissioned;
    }

    public Integer getMaxdepth() {
        return maxdepth;
    }

    public void setMaxdepth(Integer maxdepth) {
        this.maxdepth = maxdepth;
    }

    public Integer getDamagepoints() {
        return damagepoints;
    }

    public void setDamagepoints(Integer damagepoints) {
        this.damagepoints = damagepoints;
    }

    public Double getLength() {
        return length;
    }

    public void setLength(Double length) {
        this.length = length;
    }

    public Double getBeam() {
        return beam;
    }

    public void setBeam(Double beam) {
        this.beam = beam;
    }

    public Double getDraft() {
        return draft;
    }

    public void setDraft(Double draft) {
        this.draft = draft;
    }

    public Double getHeight() {
        return height;
    }

    public void setHeight(Double height) {
        this.height = height;
    }

    public Integer getDisplacementempty() {
        return displacementempty;
    }

    public void setDisplacementempty(Integer displacementempty) {
        this.displacementempty = displacementempty;
    }

    public Integer getDisplacementstandard() {
        return displacementstandard;
    }

    public void setDisplacementstandard(Integer displacementstandard) {
        this.displacementstandard = displacementstandard;
    }

    public Integer getDisplacementfull() {
        return displacementfull;
    }

    public void setDisplacementfull(Integer displacementfull) {
        this.displacementfull = displacementfull;
    }

    public Integer getCrew() {
        return crew;
    }

    public void setCrew(Integer crew) {
        this.crew = crew;
    }

    public Integer getOodadetectioncycle() {
        return oodadetectioncycle;
    }

    public void setOodadetectioncycle(Integer oodadetectioncycle) {
        this.oodadetectioncycle = oodadetectioncycle;
    }

    public Integer getOodatargetingcycle() {
        return oodatargetingcycle;
    }

    public void setOodatargetingcycle(Integer oodatargetingcycle) {
        this.oodatargetingcycle = oodatargetingcycle;
    }

    public Integer getOodaevasivecycle() {
        return oodaevasivecycle;
    }

    public void setOodaevasivecycle(Integer oodaevasivecycle) {
        this.oodaevasivecycle = oodaevasivecycle;
    }

    public Double getRovradius() {
        return rovradius;
    }

    public void setRovradius(Double rovradius) {
        this.rovradius = rovradius;
    }

    public Integer getPhysicalsizecode() {
        return physicalsizecode;
    }

    public void setPhysicalsizecode(Integer physicalsizecode) {
        this.physicalsizecode = physicalsizecode;
    }

    public Boolean getHypothetical() {
        return hypothetical;
    }

    public void setHypothetical(Boolean hypothetical) {
        this.hypothetical = hypothetical;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public Integer getCargo_volume() {
        return cargo_volume;
    }

    public void setCargo_volume(Integer cargo_volume) {
        this.cargo_volume = cargo_volume;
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

    public Boolean isHypothetical() {
        return hypothetical;
    }
}