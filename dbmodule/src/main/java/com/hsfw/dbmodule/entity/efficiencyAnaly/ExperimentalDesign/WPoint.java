package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.List;

public class WPoint {
    private String id;
    private String lat;
    private String name;
    //day, hour,minute,second
    private String time;
    private Integer creator;
    private Integer Type;
    private Integer Category;
    private String Description;
    private Integer ThrottlePreset;
    private Integer AltitudePreset;
    private Integer DepthPreset;
    private Integer TurnRate;
    private boolean TerrainFollowing;
    private boolean DAO;
    private Integer TimeOfDay;
    private Integer TimeFixed;
    private Integer SpeedFixed;
    private Integer FlightFormation;
    private Integer TankerUsage;
    private List TankerMissionList;
    private Integer TankerMinNumber_Total;
    private Integer TankerMinNumber_Airborne;
    private Integer TankerMinNumber_Station;
    private Integer MaxReceiversInQueuePerTanker_Airborne;
    private Integer FuelQtyToStartLookingForTanker_Airborne;
    private Integer TankerMaxDistance_Airborne;
    private Integer Leg_FuelRequired;
    private Integer Leg_FuelRemaining;
    private Integer Leg_Time_Turn;
    private Integer Leg_Time_Straight;
    private Integer Leg_Time;
    private Integer Leg_TotalTime;
    private Integer Leg_Distance;
    private Integer Leg_TotalDistance;
    private Integer Hold_Time;
    private Integer Leg_FuelRemaining_LeadElementWingman;
    private Integer Leg_FuelRemaining_SecondElement;
    private Integer Leg_FuelRemaining_SecondElementWingman;
    private Integer Leg_FuelRemaining_ThirdElement;
    private Integer Leg_FuelRemaining_ThirdElementWingman;
    private Integer Leg_TotalDistance_LeadElementWingman;
    private Integer Leg_TotalDistance_SecondElement;
    private Integer Leg_TotalDistance_SecondElementWingman;
    private Integer Leg_TotalDistance_ThirdElement;
    private Integer Leg_TotalDistance_ThirdElementWingman;
    Doctrine Doctrine;


    public void setLeg_TotalDistance_ThirdElementWingman(Integer Leg_TotalDistance_ThirdElementWingman) {
        this.Leg_TotalDistance_ThirdElementWingman = Leg_TotalDistance_ThirdElementWingman;
    }

    public void setLeg_TotalDistance_SecondElementWingman(Integer Leg_TotalDistance_SecondElementWingman) {
        this.Leg_TotalDistance_SecondElementWingman = Leg_TotalDistance_SecondElementWingman;
    }

    public void setLeg_TotalDistance_LeadElementWingman(Integer Leg_TotalDistance_LeadElementWingman) {
        this.Leg_TotalDistance_LeadElementWingman = Leg_TotalDistance_LeadElementWingman;
    }

    public void setLeg_FuelRemaining_ThirdElementWingman(Integer Leg_FuelRemaining_ThirdElementWingman) {
        this.Leg_FuelRemaining_ThirdElementWingman = Leg_FuelRemaining_ThirdElementWingman;
    }

    public void setLeg_FuelRemaining_SecondElementWingman(Integer Leg_FuelRemaining_SecondElementWingman) {
        this.Leg_FuelRemaining_SecondElementWingman = Leg_FuelRemaining_SecondElementWingman;
    }

    public void setLeg_FuelRemaining_LeadElementWingman(Integer Leg_FuelRemaining_LeadElementWingman) {
        this.Leg_FuelRemaining_LeadElementWingman = Leg_FuelRemaining_LeadElementWingman;
    }

    public void setHold_Time(Integer Hold_Time) {
        this.Hold_Time = Hold_Time;
    }

    public void setLeg_Distance(Integer Leg_Distance) {
        this.Leg_Distance = Leg_Distance;
    }

    public void setLeg_TotalTime(Integer Leg_TotalTime) {
        this.Leg_TotalTime = Leg_TotalTime;
    }

    public void setLeg_Time(Integer Leg_Time) {
        this.Leg_Time = Leg_Time;
    }

    public void setLeg_Time_Straight(Integer Leg_Time_Straight) {
        this.Leg_Time_Straight = Leg_Time_Straight;
    }

    public void setLeg_Time_Turn(Integer Leg_Time_Turn) {
        this.Leg_Time_Turn = Leg_Time_Turn;
    }

    public void setLeg_FuelRequired(Integer Leg_FuelRequired) {
        this.Leg_FuelRequired = Leg_FuelRequired;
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

    public void setTankerMissionList(List TankerMissionList) {
        this.TankerMissionList = TankerMissionList;
    }

    public void setTankerUsage(Integer TankerUsage) {
        this.TankerUsage = TankerUsage;
    }

    public void setFlightFormation(Integer FlightFormation) {
        this.FlightFormation = FlightFormation;
    }

    public void setSpeedFixed(Integer SpeedFixed) {
        this.SpeedFixed = SpeedFixed;
    }

    public void setTimeFixed(Integer TimeFixed) {
        this.TimeFixed = TimeFixed;
    }

    public void setTimeOfDay(Integer TimeOfDay) {
        this.TimeOfDay = TimeOfDay;
    }

    public void setDAO(boolean DAO) {
        this.DAO = DAO;
    }

    public void setTerrainFollowing(boolean TerrainFollowing) {
        this.TerrainFollowing = TerrainFollowing;
    }

    public void setTurnRate(Integer TurnRate) {
        this.TurnRate = TurnRate;
    }

    public void setDepthPreset(Integer DepthPreset) {
        this.DepthPreset = DepthPreset;
    }

    public void setAltitudePreset(Integer AltitudePreset) {
        this.AltitudePreset = AltitudePreset;
    }

    public void setThrottlePreset(Integer ThrottlePreset) {
        this.ThrottlePreset = ThrottlePreset;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }

    public void setCategory(Integer Category) {
        this.Category = Category;
    }

    public void setType(Integer Type) {
        this.Type = Type;
    }

    public void setCreator(Integer creator) {
        this.creator = creator;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getLeg_TotalDistance_ThirdElementWingman() {
        return Leg_TotalDistance_ThirdElementWingman;
    }

    public Integer getLeg_TotalDistance_SecondElementWingman() {
        return Leg_TotalDistance_SecondElementWingman;
    }

    public Integer getLeg_TotalDistance_LeadElementWingman() {
        return Leg_TotalDistance_LeadElementWingman;
    }

    public Integer getLeg_FuelRemaining_ThirdElementWingman() {
        return Leg_FuelRemaining_ThirdElementWingman;
    }

    public Integer getLeg_FuelRemaining_SecondElementWingman() {
        return Leg_FuelRemaining_SecondElementWingman;
    }

    public Integer getLeg_FuelRemaining_LeadElementWingman() {
        return Leg_FuelRemaining_LeadElementWingman;
    }

    public Integer getHold_Time() {
        return Hold_Time;
    }

    public Integer getLeg_Distance() {
        return Leg_Distance;
    }

    public Integer getLeg_TotalTime() {
        return Leg_TotalTime;
    }

    public Integer getLeg_Time() {
        return Leg_Time;
    }

    public Integer getLeg_Time_Straight() {
        return Leg_Time_Straight;
    }

    public Integer getLeg_Time_Turn() {
        return Leg_Time_Turn;
    }

    public Integer getLeg_FuelRequired() {
        return Leg_FuelRequired;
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

    public List getTankerMissionList() {
        return TankerMissionList;
    }

    public Integer getTankerUsage() {
        return TankerUsage;
    }

    public Integer getFlightFormation() {
        return FlightFormation;
    }

    public Integer getSpeedFixed() {
        return SpeedFixed;
    }

    public Integer getTimeFixed() {
        return TimeFixed;
    }

    public Integer getTimeOfDay() {
        return TimeOfDay;
    }

    public boolean isDAO() {
        return DAO;
    }

    public boolean isTerrainFollowing() {
        return TerrainFollowing;
    }

    public Integer getTurnRate() {
        return TurnRate;
    }

    public Integer getDepthPreset() {
        return DepthPreset;
    }

    public Integer getAltitudePreset() {
        return AltitudePreset;
    }

    public Integer getThrottlePreset() {
        return ThrottlePreset;
    }

    public String getDescription() {
        return Description;
    }

    public Integer getCategory() {
        return Category;
    }

    public Integer getType() {
        return Type;
    }

    public Integer getCreator() {
        return creator;
    }

    public String getName() {
        return name;
    }

    public String getLat() {
        return lat;
    }

    public String getId() {
        return id;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Integer getLeg_FuelRemaining() {
        return Leg_FuelRemaining;
    }

    public void setLeg_FuelRemaining(Integer Leg_FuelRemaining) {
        this.Leg_FuelRemaining = Leg_FuelRemaining;
    }

    public Integer getLeg_TotalDistance() {
        return Leg_TotalDistance;
    }

    public void setLeg_TotalDistance(Integer Leg_TotalDistance) {
        this.Leg_TotalDistance = Leg_TotalDistance;
    }

    public Integer getLeg_FuelRemaining_SecondElement() {
        return Leg_FuelRemaining_SecondElement;
    }

    public void setLeg_FuelRemaining_SecondElement(Integer Leg_FuelRemaining_SecondElement) {
        this.Leg_FuelRemaining_SecondElement = Leg_FuelRemaining_SecondElement;
    }

    public Integer getLeg_FuelRemaining_ThirdElement() {
        return Leg_FuelRemaining_ThirdElement;
    }

    public void setLeg_FuelRemaining_ThirdElement(Integer Leg_FuelRemaining_ThirdElement) {
        this.Leg_FuelRemaining_ThirdElement = Leg_FuelRemaining_ThirdElement;
    }

    public Integer getLeg_TotalDistance_SecondElement() {
        return Leg_TotalDistance_SecondElement;
    }

    public void setLeg_TotalDistance_SecondElement(Integer Leg_TotalDistance_SecondElement) {
        this.Leg_TotalDistance_SecondElement = Leg_TotalDistance_SecondElement;
    }

    public Integer getLeg_TotalDistance_ThirdElement() {
        return Leg_TotalDistance_ThirdElement;
    }

    public void setLeg_TotalDistance_ThirdElement(Integer Leg_TotalDistance_ThirdElement) {
        this.Leg_TotalDistance_ThirdElement = Leg_TotalDistance_ThirdElement;
    }
}
