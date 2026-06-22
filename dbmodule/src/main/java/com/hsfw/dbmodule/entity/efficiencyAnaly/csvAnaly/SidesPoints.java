package com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly;

public class SidesPoints {
    private String TimelineID;
    private String Time;
    private String SideName;
    private String Points;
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

    public String getSideName() {
        return SideName;
    }

    public void setSideName(String sideName) {
        SideName = sideName;
    }

    public String getPoints() {
        return Points;
    }

    public void setPoints(String points) {
        Points = points;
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
