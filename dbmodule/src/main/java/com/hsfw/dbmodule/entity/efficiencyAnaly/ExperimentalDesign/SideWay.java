package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.List;

public class SideWay {
    private String id;
    private String name;
    //坐标点
    private List<WPoint> sideWayPointList;
    private boolean m_bShow;
    private Integer sideWayType;

    public void setSideWayType(Integer sideWayType) {
        this.sideWayType = sideWayType;
    }

    public void setM_bShow(boolean m_bShow) {
        this.m_bShow = m_bShow;
    }

    public void setSideWayPointList(List<WPoint> sideWayPointList) {
        this.sideWayPointList = sideWayPointList;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getSideWayType() {
        return sideWayType;
    }

    public boolean isM_bShow() {
        return m_bShow;
    }

    public List<WPoint> getSideWayPointList() {
        return sideWayPointList;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }
}
