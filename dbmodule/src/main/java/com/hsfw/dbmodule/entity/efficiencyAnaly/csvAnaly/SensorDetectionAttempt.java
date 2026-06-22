package com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly;

public class SensorDetectionAttempt {
    private String TimelineID;
    private String Time;
    private String SensorID;
    private String SensorName;
    private String SensorParentID;
    private String SensorParentName;
    private String GroupID;
    private String GroupName;
    private String SensorParentLongitude;
    private String SensorParentLatitude;
    private String SensorParentAltitude_ASL;
    private String SensorParentAltitude_AGL;
    private String SensorParentSide;
    private String DetectionMode;
    private String TargetID;
    private String TargetName;
    private String TargetDBGUID;
    private String TargetSide;
    private String TargetLongitude;
    private String TargetLatitude;
    private String TargetAltitude_ASL_m;
    private String TargetAltitude_AGL_m;
    private String TargetSpeed_kms;
    private String TargetHeading;
    private String TargetRangeHoriz_km;
    private String TargetRangeSlant_km;
    private String TargetAndGroupLeaderRangeHoriz_km;
    private String TargetAndGroupLeaderRangeSlant_km;
    private String TargetDamagePts;
    private String TargetBattleDamageAssessment;
    private String DetectionResult;
    private String DetectionAOU;
    //20210413新增字段
    private String SensorType;
    private String DTargetLongitude;
    private String DTargetLatitude;
    private String DTargetAltitude_ASL_m;
    private String DTargetAltitude_AGL_m;
    private String DTargetSpeed_kmh;
    private String DTargetHeading;
    private String DTargetRangeHoriz_km;
    private String DTargetRangeSlant_km;
    private String TargetTotalJourney_nm;
    private String DLevel;
    private String ScanInterval;
    private String IdentificationStatus;
    private String SensorTypeValue;
    private String ExperId;
    private String PlanId;
    private String RunSeqNo;
    //判断声特征隐身能力和非声特征隐身能力
    private int flag;

    public String getTimelineID() {
        return TimelineID;
    }

    public void setTimelineID(String timelineID) {
        TimelineID = timelineID;
    }

    public void setTime(String time) {
        Time = time;
    }

    public String getSensorID() {
        return SensorID;
    }

    public void setSensorID(String sensorID) {
        SensorID = sensorID;
    }

    public String getSensorName() {
        return SensorName;
    }

    public void setSensorName(String sensorName) {
        SensorName = sensorName;
    }

    public String getSensorParentID() {
        return SensorParentID;
    }

    public void setSensorParentID(String sensorParentID) {
        SensorParentID = sensorParentID;
    }

    public String getSensorParentName() {
        return SensorParentName;
    }

    public void setSensorParentName(String sensorParentName) {
        SensorParentName = sensorParentName;
    }

    public String getGroupID() {
        return GroupID;
    }

    public void setGroupID(String groupID) {
        GroupID = groupID;
    }

    public String getGroupName() {
        return GroupName;
    }

    public void setGroupName(String groupName) {
        GroupName = groupName;
    }

    public String getSensorParentLongitude() {
        return SensorParentLongitude;
    }

    public void setSensorParentLongitude(String sensorParentLongitude) {
        SensorParentLongitude = sensorParentLongitude;
    }

    public String getSensorParentLatitude() {
        return SensorParentLatitude;
    }

    public void setSensorParentLatitude(String sensorParentLatitude) {
        SensorParentLatitude = sensorParentLatitude;
    }

    public String getSensorParentAltitude_ASL() {
        return SensorParentAltitude_ASL;
    }

    public void setSensorParentAltitude_ASL(String sensorParentAltitude_ASL) {
        SensorParentAltitude_ASL = sensorParentAltitude_ASL;
    }

    public String getSensorParentAltitude_AGL() {
        return SensorParentAltitude_AGL;
    }

    public void setSensorParentAltitude_AGL(String sensorParentAltitude_AGL) {
        SensorParentAltitude_AGL = sensorParentAltitude_AGL;
    }

    public String getSensorParentSide() {
        return SensorParentSide;
    }

    public void setSensorParentSide(String sensorParentSide) {
        SensorParentSide = sensorParentSide;
    }

    public String getDetectionMode() {
        return DetectionMode;
    }

    public void setDetectionMode(String detectionMode) {
        DetectionMode = detectionMode;
    }

    public String getTargetID() {
        return TargetID;
    }

    public void setTargetID(String targetID) {
        TargetID = targetID;
    }

    public String getTargetName() {
        return TargetName;
    }

    public void setTargetName(String targetName) {
        TargetName = targetName;
    }

    public String getTargetDBGUID() {
        return TargetDBGUID;
    }

    public void setTargetDBGUID(String targetDBGUID) {
        TargetDBGUID = targetDBGUID;
    }

    public String getTargetSide() {
        return TargetSide;
    }

    public void setTargetSide(String targetSide) {
        TargetSide = targetSide;
    }

    public String getTargetLongitude() {
        return TargetLongitude;
    }

    public void setTargetLongitude(String targetLongitude) {
        TargetLongitude = targetLongitude;
    }

    public String getTargetLatitude() {
        return TargetLatitude;
    }

    public void setTargetLatitude(String targetLatitude) {
        TargetLatitude = targetLatitude;
    }

    public String getTargetAltitude_ASL_m() {
        return TargetAltitude_ASL_m;
    }

    public void setTargetAltitude_ASL_m(String targetAltitude_ASL_m) {
        TargetAltitude_ASL_m = targetAltitude_ASL_m;
    }

    public String getTargetAltitude_AGL_m() {
        return TargetAltitude_AGL_m;
    }

    public void setTargetAltitude_AGL_m(String targetAltitude_AGL_m) {
        TargetAltitude_AGL_m = targetAltitude_AGL_m;
    }

    public String getTargetHeading() {
        return TargetHeading;
    }

    public void setTargetHeading(String targetHeading) {
        TargetHeading = targetHeading;
    }

    public String getTargetRangeHoriz_km() {
        return TargetRangeHoriz_km;
    }

    public void setTargetRangeHoriz_km(String targetRangeHoriz_km) {
        TargetRangeHoriz_km = targetRangeHoriz_km;
    }

    public String getTargetRangeSlant_km() {
        return TargetRangeSlant_km;
    }

    public void setTargetRangeSlant_km(String targetRangeSlant_km) {
        TargetRangeSlant_km = targetRangeSlant_km;
    }

    public String getTargetAndGroupLeaderRangeHoriz_km() {
        return TargetAndGroupLeaderRangeHoriz_km;
    }

    public void setTargetAndGroupLeaderRangeHoriz_km(String targetAndGroupLeaderRangeHoriz_km) {
        TargetAndGroupLeaderRangeHoriz_km = targetAndGroupLeaderRangeHoriz_km;
    }

    public String getTargetAndGroupLeaderRangeSlant_km() {
        return TargetAndGroupLeaderRangeSlant_km;
    }

    public void setTargetAndGroupLeaderRangeSlant_km(String targetAndGroupLeaderRangeSlant_km) {
        TargetAndGroupLeaderRangeSlant_km = targetAndGroupLeaderRangeSlant_km;
    }

    public String getTargetDamagePts() {
        return TargetDamagePts;
    }

    public void setTargetDamagePts(String targetDamagePts) {
        TargetDamagePts = targetDamagePts;
    }

    public String getTargetBattleDamageAssessment() {
        return TargetBattleDamageAssessment;
    }

    public void setTargetBattleDamageAssessment(String targetBattleDamageAssessment) {
        TargetBattleDamageAssessment = targetBattleDamageAssessment;
    }

    public String getDetectionResult() {
        return DetectionResult;
    }

    public void setDetectionResult(String detectionResult) {
        DetectionResult = detectionResult;
    }

    public String getDetectionAOU() {
        return DetectionAOU;
    }

    public void setDetectionAOU(String detectionAOU) {
        DetectionAOU = detectionAOU;
    }

    public String getExperId() {
        return ExperId;
    }

    public void setExperId(String experId) {
        ExperId = experId;
    }

    public String getPlanId() {
        return PlanId;
    }

    public void setPlanId(String planId) {
        PlanId = planId;
    }

    public String getRunSeqNo() {
        return RunSeqNo;
    }

    public void setRunSeqNo(String runSeqNo) {
        RunSeqNo = runSeqNo;
    }

    public String getTargetSpeed_kms() {
        return TargetSpeed_kms;
    }

    public void setTargetSpeed_kms(String targetSpeed_kms) {
        TargetSpeed_kms = targetSpeed_kms;
    }

    public String getDTargetLongitude() {
        return DTargetLongitude;
    }

    public void setDTargetLongitude(String DTargetLongitude) {
        this.DTargetLongitude = DTargetLongitude;
    }

    public String getDTargetLatitude() {
        return DTargetLatitude;
    }

    public void setDTargetLatitude(String DTargetLatitude) {
        this.DTargetLatitude = DTargetLatitude;
    }

    public String getDTargetAltitude_ASL_m() {
        return DTargetAltitude_ASL_m;
    }

    public void setDTargetAltitude_ASL_m(String DTargetAltitude_ASL_m) {
        this.DTargetAltitude_ASL_m = DTargetAltitude_ASL_m;
    }

    public String getDTargetAltitude_AGL_m() {
        return DTargetAltitude_AGL_m;
    }

    public void setDTargetAltitude_AGL_m(String DTargetAltitude_AGL_m) {
        this.DTargetAltitude_AGL_m = DTargetAltitude_AGL_m;
    }

    public String getDTargetSpeed_kmh() {
        return DTargetSpeed_kmh;
    }

    public void setDTargetSpeed_kmh(String DTargetSpeed_kmh) {
        this.DTargetSpeed_kmh = DTargetSpeed_kmh;
    }

    public String getDTargetHeading() {
        return DTargetHeading;
    }

    public void setDTargetHeading(String DTargetHeading) {
        this.DTargetHeading = DTargetHeading;
    }

    public String getDTargetRangeHoriz_km() {
        return DTargetRangeHoriz_km;
    }

    public void setDTargetRangeHoriz_km(String DTargetRangeHoriz_km) {
        this.DTargetRangeHoriz_km = DTargetRangeHoriz_km;
    }

    public String getDTargetRangeSlant_km() {
        return DTargetRangeSlant_km;
    }

    public void setDTargetRangeSlant_km(String DTargetRangeSlant_km) {
        this.DTargetRangeSlant_km = DTargetRangeSlant_km;
    }

    public String getTargetTotalJourney_nm() {
        return TargetTotalJourney_nm;
    }

    public void setTargetTotalJourney_nm(String targetTotalJourney_nm) {
        TargetTotalJourney_nm = targetTotalJourney_nm;
    }

    public String getDLevel() {
        return DLevel;
    }

    public void setDLevel(String DLevel) {
        this.DLevel = DLevel;
    }

    public String getSensorType() {
        return SensorType;
    }

    public void setSensorType(String sensorType) {
        SensorType = sensorType;
    }

    public String getScanInterval() {
        return ScanInterval;
    }

    public void setScanInterval(String scanInterval) {
        ScanInterval = scanInterval;
    }

    public String getIdentificationStatus() {
        return IdentificationStatus;
    }

    public void setIdentificationStatus(String identificationStatus) {
        IdentificationStatus = identificationStatus;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public String getSensorTypeValue() {
        return SensorTypeValue;
    }

    public void setSensorTypeValue(String sensorTypeValue) {
        SensorTypeValue = sensorTypeValue;
    }

    public String getTime() {
        return Time;
    }
}
