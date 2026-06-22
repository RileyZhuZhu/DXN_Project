package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;


import com.hsfw.dbmodule.entity.efficiencyAnaly.TankerFollowsReceivers;

import java.util.List;

public class Patrol {
    private String id;
    private String name;
    private Integer category;
    private Integer targetSelectMode;
    private Integer type;
    com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.Doctrine Doctrine;
    private Boolean IsUseTemporalPlanning;
    private Boolean Deactivation_UnassignUnits;
    private Boolean CheckBox_OrderRTB;
    private Boolean CheckBox_DeleteMission;
    private List<RPoint> PatrolArea;
    private Boolean OTR;
    private Boolean IOPA;
    private Boolean IWWR;
    private Boolean AEOIPA;
    private Boolean SAD;
    private Integer TransitThrottle_Aircraft;
    private Integer StationThrottle_Aircraft;
    private Boolean TransitTerrainFollowing_Aircraft;
    private Boolean StationTerrainFollowing_Aircraft;
    private Boolean AttackTerrainFollowing_Aircraft;
    private Integer TransitThrottle_Submarine;
    private Integer StationThrottle_Submarine;
    private Integer TransitThrottle_Ship;
    private Integer StationThrottle_Ship;
    private Integer TransitThrottle_Facility;
    private Integer StationThrottle_Facility;
    private Boolean SISIH;
    private Integer FlightSize;
    private Integer GroupSize;
    private Integer Formation_Cruise;
    private Integer Formation_Attack;
    private Integer MinAircraftReq;
    private Boolean UseFlightSizeHardLimit;
    private Boolean UseGroupSizeHardLimit;
    private Integer TankerUsage;
    private List<TankerFollowsReceivers> TankerMissionList;
    private Integer TankerMinNumber_Total;
    private Integer TankerMinNumber_Airborne;
    private Integer TankerMinNumber_Station;
    private Integer MaxReceiversInQueuePerTanker_Airborne;
    private Integer FuelQtyToStartLookingForTanker_Airborne;
    private Integer TankerMaxDistance_Airborne;
    private Integer DropSonobuoysType;
    private Integer ASWMode;
    private Integer PatrolLineMode;
    private String PatrolAreaGuid;
    private String ProsecutionAreaGuid;


    public void setProsecutionAreaGuid(String ProsecutionAreaGuid) {
        this.ProsecutionAreaGuid = ProsecutionAreaGuid;
    }

    public void setPatrolAreaGuid(String PatrolAreaGuid) {
        this.PatrolAreaGuid = PatrolAreaGuid;
    }

    public void setPatrolLineMode(Integer PatrolLineMode) {
        this.PatrolLineMode = PatrolLineMode;
    }

    public void setASWMode(Integer ASWMode) {
        this.ASWMode = ASWMode;
    }

    public void setDropSonobuoysType(Integer DropSonobuoysType) {
        this.DropSonobuoysType = DropSonobuoysType;
    }

    public void setTankerMaxDistance_Airborne(Integer TankerMaxDistance_Airborne) {
        this.TankerMaxDistance_Airborne = TankerMaxDistance_Airborne;
    }

    public void setFuelQtyToStartLookingForTanker_Airborne(Integer FuelQtyToStartLookingForTanker_Airborne) {
        this.FuelQtyToStartLookingForTanker_Airborne = FuelQtyToStartLookingForTanker_Airborne;
    }

    public void setMaxReceiversInQueuePerTanker_Airborne(Integer MaxReceiversInQueuePerTanker_Airborne) {
        this.MaxReceiversInQueuePerTanker_Airborne = MaxReceiversInQueuePerTanker_Airborne;
    }

    public void setTankerMinNumber_Station(Integer TankerMinNumber_Station) {
        this.TankerMinNumber_Station = TankerMinNumber_Station;
    }

    public void setTankerMinNumber_Airborne(Integer TankerMinNumber_Airborne) {
        this.TankerMinNumber_Airborne = TankerMinNumber_Airborne;
    }

    public void setTankerMinNumber_Total(Integer TankerMinNumber_Total) {
        this.TankerMinNumber_Total = TankerMinNumber_Total;
    }

    public void setTankerMissionList(List<TankerFollowsReceivers> TankerMissionList) {
        this.TankerMissionList = TankerMissionList;
    }

    public void setTankerUsage(Integer TankerUsage) {
        this.TankerUsage = TankerUsage;
    }

    public void setUseGroupSizeHardLimit(Boolean UseGroupSizeHardLimit) {
        this.UseGroupSizeHardLimit = UseGroupSizeHardLimit;
    }

    public void setUseFlightSizeHardLimit(Boolean UseFlightSizeHardLimit) {
        this.UseFlightSizeHardLimit = UseFlightSizeHardLimit;
    }

    public void setMinAircraftReq(Integer MinAircraftReq) {
        this.MinAircraftReq = MinAircraftReq;
    }

    public void setFormation_Attack(Integer Formation_Attack) {
        this.Formation_Attack = Formation_Attack;
    }

    public void setFormation_Cruise(Integer Formation_Cruise) {
        this.Formation_Cruise = Formation_Cruise;
    }

    public void setGroupSize(Integer GroupSize) {
        this.GroupSize = GroupSize;
    }

    public void setFlightSize(Integer FlightSize) {
        this.FlightSize = FlightSize;
    }

    public void setSISIH(Boolean SISIH) {
        this.SISIH = SISIH;
    }

    public void setStationThrottle_Facility(Integer StationThrottle_Facility) {
        this.StationThrottle_Facility = StationThrottle_Facility;
    }

    public void setTransitThrottle_Facility(Integer TransitThrottle_Facility) {
        this.TransitThrottle_Facility = TransitThrottle_Facility;
    }

    public void setStationThrottle_Ship(Integer StationThrottle_Ship) {
        this.StationThrottle_Ship = StationThrottle_Ship;
    }

    public void setTransitThrottle_Ship(Integer TransitThrottle_Ship) {
        this.TransitThrottle_Ship = TransitThrottle_Ship;
    }

    public void setStationThrottle_Submarine(Integer StationThrottle_Submarine) {
        this.StationThrottle_Submarine = StationThrottle_Submarine;
    }

    public void setTransitThrottle_Submarine(Integer TransitThrottle_Submarine) {
        this.TransitThrottle_Submarine = TransitThrottle_Submarine;
    }

    public void setAttackTerrainFollowing_Aircraft(Boolean AttackTerrainFollowing_Aircraft) {
        this.AttackTerrainFollowing_Aircraft = AttackTerrainFollowing_Aircraft;
    }

    public void setStationTerrainFollowing_Aircraft(Boolean StationTerrainFollowing_Aircraft) {
        this.StationTerrainFollowing_Aircraft = StationTerrainFollowing_Aircraft;
    }

    public void setTransitTerrainFollowing_Aircraft(Boolean TransitTerrainFollowing_Aircraft) {
        this.TransitTerrainFollowing_Aircraft = TransitTerrainFollowing_Aircraft;
    }

    public void setStationThrottle_Aircraft(Integer StationThrottle_Aircraft) {
        this.StationThrottle_Aircraft = StationThrottle_Aircraft;
    }

    public void setTransitThrottle_Aircraft(Integer TransitThrottle_Aircraft) {
        this.TransitThrottle_Aircraft = TransitThrottle_Aircraft;
    }

    public void setSAD(Boolean SAD) {
        this.SAD = SAD;
    }

    public void setAEOIPA(Boolean AEOIPA) {
        this.AEOIPA = AEOIPA;
    }

    public void setIWWR(Boolean IWWR) {
        this.IWWR = IWWR;
    }

    public void setIOPA(Boolean IOPA) {
        this.IOPA = IOPA;
    }

    public void setOTR(Boolean OTR) {
        this.OTR = OTR;
    }

    public void setCheckBox_DeleteMission(Boolean CheckBox_DeleteMission) {
        this.CheckBox_DeleteMission = CheckBox_DeleteMission;
    }

    public void setCheckBox_OrderRTB(Boolean CheckBox_OrderRTB) {
        this.CheckBox_OrderRTB = CheckBox_OrderRTB;
    }

    public void setDeactivation_UnassignUnits(Boolean Deactivation_UnassignUnits) {
        this.Deactivation_UnassignUnits = Deactivation_UnassignUnits;
    }

    public void setIsUseTemporalPlanning(Boolean IsUseTemporalPlanning) {
        this.IsUseTemporalPlanning = IsUseTemporalPlanning;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setTargetSelectMode(Integer targetSelectMode) {
        this.targetSelectMode = targetSelectMode;
    }

    public void setCategory(Integer category) {
        this.category = category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProsecutionAreaGuid() {
        return ProsecutionAreaGuid;
    }

    public String getPatrolAreaGuid() {
        return PatrolAreaGuid;
    }

    public Integer getPatrolLineMode() {
        return PatrolLineMode;
    }

    public Integer getASWMode() {
        return ASWMode;
    }

    public Integer getDropSonobuoysType() {
        return DropSonobuoysType;
    }

    public Integer getTankerMaxDistance_Airborne() {
        return TankerMaxDistance_Airborne;
    }

    public Integer getFuelQtyToStartLookingForTanker_Airborne() {
        return FuelQtyToStartLookingForTanker_Airborne;
    }

    public Integer getMaxReceiversInQueuePerTanker_Airborne() {
        return MaxReceiversInQueuePerTanker_Airborne;
    }

    public Integer getTankerMinNumber_Station() {
        return TankerMinNumber_Station;
    }

    public Integer getTankerMinNumber_Airborne() {
        return TankerMinNumber_Airborne;
    }

    public Integer getTankerMinNumber_Total() {
        return TankerMinNumber_Total;
    }

    public List<TankerFollowsReceivers> getTankerMissionList() {
        return TankerMissionList;
    }

    public Integer getTankerUsage() {
        return TankerUsage;
    }

    public Boolean isUseGroupSizeHardLimit() {
        return UseGroupSizeHardLimit;
    }

    public Boolean isUseFlightSizeHardLimit() {
        return UseFlightSizeHardLimit;
    }

    public Integer getMinAircraftReq() {
        return MinAircraftReq;
    }

    public Integer getFormation_Attack() {
        return Formation_Attack;
    }

    public Integer getFormation_Cruise() {
        return Formation_Cruise;
    }

    public Integer getGroupSize() {
        return GroupSize;
    }

    public Integer getFlightSize() {
        return FlightSize;
    }

    public Boolean isSISIH() {
        return SISIH;
    }

    public Integer getStationThrottle_Facility() {
        return StationThrottle_Facility;
    }

    public Integer getTransitThrottle_Facility() {
        return TransitThrottle_Facility;
    }

    public Integer getStationThrottle_Ship() {
        return StationThrottle_Ship;
    }

    public Integer getTransitThrottle_Ship() {
        return TransitThrottle_Ship;
    }

    public Integer getStationThrottle_Submarine() {
        return StationThrottle_Submarine;
    }

    public Integer getTransitThrottle_Submarine() {
        return TransitThrottle_Submarine;
    }

    public Boolean isAttackTerrainFollowing_Aircraft() {
        return AttackTerrainFollowing_Aircraft;
    }

    public Boolean isStationTerrainFollowing_Aircraft() {
        return StationTerrainFollowing_Aircraft;
    }

    public Boolean isTransitTerrainFollowing_Aircraft() {
        return TransitTerrainFollowing_Aircraft;
    }

    public Integer getStationThrottle_Aircraft() {
        return StationThrottle_Aircraft;
    }

    public Integer getTransitThrottle_Aircraft() {
        return TransitThrottle_Aircraft;
    }

    public Boolean isSAD() {
        return SAD;
    }

    public Boolean isAEOIPA() {
        return AEOIPA;
    }

    public Boolean isIWWR() {
        return IWWR;
    }

    public Boolean isIOPA() {
        return IOPA;
    }

    public Boolean isOTR() {
        return OTR;
    }

    public Boolean isCheckBox_DeleteMission() {
        return CheckBox_DeleteMission;
    }

    public Boolean isCheckBox_OrderRTB() {
        return CheckBox_OrderRTB;
    }

    public Boolean isDeactivation_UnassignUnits() {
        return Deactivation_UnassignUnits;
    }

    public Boolean isIsUseTemporalPlanning() {
        return IsUseTemporalPlanning;
    }

    public Integer getType() {
        return type;
    }

    public Integer getTargetSelectMode() {
        return targetSelectMode;
    }

    public Integer getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public List<RPoint> getPatrolArea() {
        return PatrolArea;
    }

    public void setPatrolArea(List<RPoint> PatrolArea) {
        this.PatrolArea = PatrolArea;
    }
}
