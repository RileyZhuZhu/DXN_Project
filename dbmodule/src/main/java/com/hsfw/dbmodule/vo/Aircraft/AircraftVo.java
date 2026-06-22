package com.hsfw.dbmodule.vo.Aircraft;


public class AircraftVo{
    public String ID;
    public String ClassPrice = "0";
    public String UnitTypePrice = "0";
    public String UnitClassPrice = "0";
    public String ObjectPrice = "0";
    public String Name;
    public String CH = "0";
    public String CS = "0";
    public String CA = "0";
    public String Lon = "0";
    public String Lat = "0";
    public String LonLR = "0";
    public String LatLR = "0";
    public String Side;
    public String DBGUID;
    public String DH = "0";
    public String DS = "0";
    public String DA = "0";
    public String DT = "0";
    public String DTN = "0";
    public String DesiredAltitude_TerrainFollowing = "0";
    public String TerrainFollowing = "false";
    public String FlightRole = "0";
    //Aircraft_Sensory
    public String SubmarineFireing = "false";
    public String FlightFromSubmarine = "false";
    public String FlightFromAircraft = "false";
    public String Thr = "1";
    public String AbnTime;
    public String TargetSelectMode = "9";
    public String SetTargetSelectMode = "false";
    public String Status = "0";
    public String FuelState = "0";
    public String WeaponState = "0";
    public String SBR = "0";
    public String SBED = "0";
    public String SBEO = "0";
    public String FSBR = "0";
    public String SBR_Altitude = "0";
    public String SBR_Altitude_TF = "0";
    public String SBR_TF = "false";
    public String SBR_ThrottleSetting = "0";
    public String SBED_Altitude = "0";
    public String SBED_Altitude_TF = "0";
    public String SBED_TF = "false";
    public String SBED_ThrottleSetting = "0";
    public String SBEO_Altitude = "0";
    public String SBEO_Altitude_TF = "0";
    public String SBEO_TF = "false";
    public String SBEO_ThrottleSetting = "0";
    public String DamagePts = "110";
    public String IsFirstSetPlanWay = "true";
    public String IsFirstRTB = "true";
    //Doctrine
    //Navigator
    //AI
    //Kinematics
    //Damage
    //AirOps
    public String ObE = "true";
    public String ThreatOrEvaluationUnit = "0";
    public String IsCommandNode = "false";
    public String EquivalentDistance = "0";
    public String bFakeUnit = "false";
    public String Weaponry = "";
    public String CommStuff = "";
    public String MultiBaseGUID = "";
    public String IsAD = "false";

    public String getID() {
        return ID;
    }
    public String getClassPrice() {
        return ClassPrice;
    }
    public String getUnitTypePrice() {
        return UnitTypePrice;
    }
    public String getUnitClassPrice() {
        return UnitClassPrice;
    }
    public String getObjectPrice() {
        return ObjectPrice;
    }
    public String getName() {
        return Name;
    }
    public String getCH() {
        return CH;
    }
    public String getCS() {
        return CS;
    }
    public String getCA() {
        return CA;
    }
    public String getLon() {
        return Lon;
    }
    public String getLat() {
        return Lat;
    }
    public String getLonLR() {
        return LonLR;
    }
    public String getLatLR() {
        return LatLR;
    }
    public String getSide() {
        return Side;
    }
    public String getDBGUID() {
        return DBGUID;
    }
    public String getDH() {
        return DH;
    }
    public String getDS() {
        return DS;
    }
    public String getDA() {
        return DA;
    }
    public String getDT() {
        return DT;
    }
    public String getDTN() {
        return DTN;
    }
    public String getDesiredAltitude_TerrainFollowing() {
        return DesiredAltitude_TerrainFollowing;
    }
    public String getTerrainFollowing() {
        return TerrainFollowing;
    }
    public String getFlightRole() {
        return FlightRole;
    }
    public String getSubmarineFireing() {
        return SubmarineFireing;
    }
    public String getFlightFromSubmarine() {
        return FlightFromSubmarine;
    }
    public String getFlightFromAircraft() {
        return FlightFromAircraft;
    }
    public String getThr() {
        return Thr;
    }
    public String getAbnTime() {
        return AbnTime;
    }
    public String getTargetSelectMode() {
        return TargetSelectMode;
    }
    public String getSetTargetSelectMode() {
        return SetTargetSelectMode;
    }
    public String getStatus() {
        return Status;
    }
    public String getFuelState() {
        return FuelState;
    }
    public String getWeaponState() {
        return WeaponState;
    }
    public String getSBR() {
        return SBR;
    }
    public String getSBED() {
        return SBED;
    }
    public String getSBEO() {
        return SBEO;
    }
    public String getFSBR() {
        return FSBR;
    }
    public String getSBR_Altitude() {
        return SBR_Altitude;
    }
    public String getSBR_Altitude_TF() {
        return SBR_Altitude_TF;
    }
    public String getSBR_TF() {
        return SBR_TF;
    }
    public String getSBR_ThrottleSetting() {
        return SBR_ThrottleSetting;
    }
    public String getSBED_Altitude() {
        return SBED_Altitude;
    }
    public String getSBED_Altitude_TF() {
        return SBED_Altitude_TF;
    }
    public String getSBED_TF() {
        return SBED_TF;
    }
    public String getSBED_ThrottleSetting() {
        return SBED_ThrottleSetting;
    }
    public String getSBEO_Altitude() {
        return SBEO_Altitude;
    }
    public String getSBEO_Altitude_TF() {
        return SBEO_Altitude_TF;
    }
    public String getSBEO_TF() {
        return SBEO_TF;
    }
    public String getSBEO_ThrottleSetting() {
        return SBEO_ThrottleSetting;
    }
    public String getDamagePts() {
        return DamagePts;
    }
    public String getIsFirstSetPlanWay() {
        return IsFirstSetPlanWay;
    }
    public String getIsFirstRTB() {
        return IsFirstRTB;
    }
    public String getObE() {
        return ObE;
    }
    public String getThreatOrEvaluationUnit() {
        return ThreatOrEvaluationUnit;
    }
    public String getIsCommandNode() {
        return IsCommandNode;
    }
    public String getEquivalentDistance() {
        return EquivalentDistance;
    }
    public String getBFakeUnit() {
        return bFakeUnit;
    }
    public String getWeaponry() {
        return Weaponry;
    }
    public String getCommStuff() {
        return CommStuff;
    }
    public String getMultiBaseGUID() {
        return MultiBaseGUID;
    }
    public String getIsAD() {
        return IsAD;
    }
    public void setID(String ID) {
        this.ID = ID;
    }
    public void setClassPrice(String ClassPrice) {
        this.ClassPrice = ClassPrice;
    }
    public void setUnitTypePrice(String UnitTypePrice) {
        this.UnitTypePrice = UnitTypePrice;
    }
    public void setUnitClassPrice(String UnitClassPrice) {
        this.UnitClassPrice = UnitClassPrice;
    }
    public void setObjectPrice(String ObjectPrice) {
        this.ObjectPrice = ObjectPrice;
    }
    public void setName(String Name) {
        this.Name = Name;
    }
    public void setCH(String CH) {
        this.CH = CH;
    }
    public void setCS(String CS) {
        this.CS = CS;
    }
    public void setCA(String CA) {
        this.CA = CA;
    }
    public void setLon(String Lon) {
        this.Lon = Lon;
    }
    public void setLat(String Lat) {
        this.Lat = Lat;
    }
    public void setLonLR(String LonLR) {
        this.LonLR = LonLR;
    }
    public void setLatLR(String LatLR) {
        this.LatLR = LatLR;
    }
    public void setSide(String Side) {
        this.Side = Side;
    }
    public void setDBGUID(String DBGUID) {
        this.DBGUID = DBGUID;
    }
    public void setDH(String DH) {
        this.DH = DH;
    }
    public void setDS(String DS) {
        this.DS = DS;
    }
    public void setDA(String DA) {
        this.DA = DA;
    }
    public void setDT(String DT) {
        this.DT = DT;
    }
    public void setDTN(String DTN) {
        this.DTN = DTN;
    }
    public void setDesiredAltitude_TerrainFollowing(String DesiredAltitude_TerrainFollowing) {
        this.DesiredAltitude_TerrainFollowing = DesiredAltitude_TerrainFollowing;
    }
    public void setTerrainFollowing(String TerrainFollowing) {
        this.TerrainFollowing = TerrainFollowing;
    }
    public void setFlightRole(String FlightRole) {
        this.FlightRole = FlightRole;
    }
    public void setSubmarineFireing(String SubmarineFireing) {
        this.SubmarineFireing = SubmarineFireing;
    }
    public void setFlightFromSubmarine(String FlightFromSubmarine) {
        this.FlightFromSubmarine = FlightFromSubmarine;
    }
    public void setFlightFromAircraft(String FlightFromAircraft) {
        this.FlightFromAircraft = FlightFromAircraft;
    }
    public void setThr(String Thr) {
        this.Thr = Thr;
    }
    public void setAbnTime(String AbnTime) {
        this.AbnTime = AbnTime;
    }
    public void setTargetSelectMode(String TargetSelectMode) {
        this.TargetSelectMode = TargetSelectMode;
    }
    public void setSetTargetSelectMode(String SetTargetSelectMode) {
        this.SetTargetSelectMode = SetTargetSelectMode;
    }
    public void setStatus(String Status) {
        this.Status = Status;
    }
    public void setFuelState(String FuelState) {
        this.FuelState = FuelState;
    }
    public void setWeaponState(String WeaponState) {
        this.WeaponState = WeaponState;
    }
    public void setSBR(String SBR) {
        this.SBR = SBR;
    }
    public void setSBED(String SBED) {
        this.SBED = SBED;
    }
    public void setSBEO(String SBEO) {
        this.SBEO = SBEO;
    }
    public void setFSBR(String FSBR) {
        this.FSBR = FSBR;
    }
    public void setSBR_Altitude(String SBR_Altitude) {
        this.SBR_Altitude = SBR_Altitude;
    }
    public void setSBR_Altitude_TF(String SBR_Altitude_TF) {
        this.SBR_Altitude_TF = SBR_Altitude_TF;
    }
    public void setSBR_TF(String SBR_TF) {
        this.SBR_TF = SBR_TF;
    }
    public void setSBR_ThrottleSetting(String SBR_ThrottleSetting) {
        this.SBR_ThrottleSetting = SBR_ThrottleSetting;
    }
    public void setSBED_Altitude(String SBED_Altitude) {
        this.SBED_Altitude = SBED_Altitude;
    }
    public void setSBED_Altitude_TF(String SBED_Altitude_TF) {
        this.SBED_Altitude_TF = SBED_Altitude_TF;
    }
    public void setSBED_TF(String SBED_TF) {
        this.SBED_TF = SBED_TF;
    }
    public void setSBED_ThrottleSetting(String SBED_ThrottleSetting) {
        this.SBED_ThrottleSetting = SBED_ThrottleSetting;
    }
    public void setSBEO_Altitude(String SBEO_Altitude) {
        this.SBEO_Altitude = SBEO_Altitude;
    }
    public void setSBEO_Altitude_TF(String SBEO_Altitude_TF) {
        this.SBEO_Altitude_TF = SBEO_Altitude_TF;
    }
    public void setSBEO_TF(String SBEO_TF) {
        this.SBEO_TF = SBEO_TF;
    }
    public void setSBEO_ThrottleSetting(String SBEO_ThrottleSetting) {
        this.SBEO_ThrottleSetting = SBEO_ThrottleSetting;
    }
    public void setDamagePts(String DamagePts) {
        this.DamagePts = DamagePts;
    }
    public void setIsFirstSetPlanWay(String IsFirstSetPlanWay) {
        this.IsFirstSetPlanWay = IsFirstSetPlanWay;
    }
    public void setIsFirstRTB(String IsFirstRTB) {
        this.IsFirstRTB = IsFirstRTB;
    }
    public void setObE(String ObE) {
        this.ObE = ObE;
    }
    public void setThreatOrEvaluationUnit(String ThreatOrEvaluationUnit) {
        this.ThreatOrEvaluationUnit = ThreatOrEvaluationUnit;
    }
    public void setIsCommandNode(String IsCommandNode) {
        this.IsCommandNode = IsCommandNode;
    }
    public void setEquivalentDistance(String EquivalentDistance) {
        this.EquivalentDistance = EquivalentDistance;
    }
    public void setBFakeUnit(String bFakeUnit) {
        this.bFakeUnit = bFakeUnit;
    }
    public void setWeaponry(String Weaponry) {
        this.Weaponry = Weaponry;
    }
    public void setCommStuff(String CommStuff) {
        this.CommStuff = CommStuff;
    }
    public void setMultiBaseGUID(String MultiBaseGUID) {
        this.MultiBaseGUID = MultiBaseGUID;
    }
    public void setIsAD(String IsAD) {
        this.IsAD = IsAD;
    }




}
