package com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly;

public class DetectingStatus {
    private String TimeLineID;
    private String Time;
    private String UnitSide;
    private String SensorId;
    private String SensorDBID;
    private String SensorName;
    private String SensorParentId;
    private String DetectionMode;
    private String DetectionRange;
    private String DtctStatus;
    private String ExperId;
    private String PlanId;
    private String RunSeqNo;

    public String getTimeLineID() {
        return TimeLineID;
    }

    public void setTimeLineID(String timeLineID) {
        TimeLineID = timeLineID;
    }

    public void setTime(String time) {
        Time = time;
    }

    public String getUnitSide() {
        return UnitSide;
    }

    public void setUnitSide(String unitSide) {
        UnitSide = unitSide;
    }

    public String getSensorId() {
        return SensorId;
    }

    public void setSensorId(String sensorId) {
        SensorId = sensorId;
    }

    public String getSensorDBID() {
        return SensorDBID;
    }

    public void setSensorDBID(String sensorDBID) {
        SensorDBID = sensorDBID;
    }

    public String getSensorName() {
        return SensorName;
    }

    public void setSensorName(String sensorName) {
        SensorName = sensorName;
    }

    public String getSensorParentId() {
        return SensorParentId;
    }

    public void setSensorParentId(String sensorParentId) {
        SensorParentId = sensorParentId;
    }

    public String getDetectionMode() {
        return DetectionMode;
    }

    public void setDetectionMode(String detectionMode) {
        DetectionMode = detectionMode;
    }

    public String getDetectionRange() {
        return DetectionRange;
    }

    public void setDetectionRange(String detectionRange) {
        DetectionRange = detectionRange;
    }

    public String getDtctStatus() {
        return DtctStatus;
    }

    public void setDtctStatus(String dtctStatus) {
        DtctStatus = dtctStatus;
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

    public String getTime() {
        return Time;
    }
}
