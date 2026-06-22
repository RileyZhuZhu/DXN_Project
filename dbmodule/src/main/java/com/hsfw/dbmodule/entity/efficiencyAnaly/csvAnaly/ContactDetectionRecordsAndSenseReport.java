package com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly;

public class ContactDetectionRecordsAndSenseReport {
    private String TimelineID;
    private String Time;
    private String ContactGuid;
    private String ContactOriginalDetectorSide;
    private String ElectromagnetismEradiateTitle;
    private String ElectromagnetismEradiate;
    private String MatchingTitle;
    private String MatchingDBIDList;
    private String RadiantPoint;
    private String DetectionRecord;
    private String ExperId;
    private String PlanId;
    private String RunSeqNo;

    public String getTimelineID() {
        return TimelineID;
    }

    public void setTimelineID(String timelineID) {
        TimelineID = timelineID;
    }

    public void setTime(String time) {
        Time = time;
    }

    public String getContactGuid() {
        return ContactGuid;
    }

    public void setContactGuid(String contactGuid) {
        ContactGuid = contactGuid;
    }

    public String getContactOriginalDetectorSide() {
        return ContactOriginalDetectorSide;
    }

    public void setContactOriginalDetectorSide(String contactOriginalDetectorSide) {
        ContactOriginalDetectorSide = contactOriginalDetectorSide;
    }

    public String getElectromagnetismEradiateTitle() {
        return ElectromagnetismEradiateTitle;
    }

    public void setElectromagnetismEradiateTitle(String electromagnetismEradiateTitle) {
        ElectromagnetismEradiateTitle = electromagnetismEradiateTitle;
    }

    public void setElectromagnetismEradiate(String electromagnetismEradiate) {
        ElectromagnetismEradiate = electromagnetismEradiate;
    }

    public String getMatchingTitle() {
        return MatchingTitle;
    }

    public void setMatchingTitle(String matchingTitle) {
        MatchingTitle = matchingTitle;
    }

    public String getMatchingDBIDList() {
        return MatchingDBIDList;
    }

    public void setMatchingDBIDList(String matchingDBIDList) {
        MatchingDBIDList = matchingDBIDList;
    }

    public String getRadiantPoint() {
        return RadiantPoint;
    }

    public void setRadiantPoint(String radiantPoint) {
        RadiantPoint = radiantPoint;
    }

    public String getDetectionRecord() {
        return DetectionRecord;
    }

    public void setDetectionRecord(String detectionRecord) {
        DetectionRecord = detectionRecord;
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

    public String getElectromagnetismEradiate() {
        return ElectromagnetismEradiate;
    }
}
