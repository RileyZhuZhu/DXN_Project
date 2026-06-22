package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import java.util.List;

public class DoctrineSet {
    private String id;

    /**
     * 任务集合
     */
    private List<Item> SideDoctrine;
    /**
     * 参数
     */
    private String factorName;
    /**
     * 模块类型
     */
    private String FactorTypeName;
    /**
     * 想定id
     */
    private Integer scenarioId;
    /**
     * 水平值
     */
    private String LevelName;

    /**
     * 关联项
     */
    private Integer RelatedItemNumber;

    private String MissionDoctrine;

    private String UnitDoctrine;

    public void setUnitDoctrine(String UnitDoctrine) {
        this.UnitDoctrine = UnitDoctrine;
    }

    public void setMissionDoctrine(String MissionDoctrine) {
        this.MissionDoctrine = MissionDoctrine;
    }

    public void setRelatedItemNumber(Integer RelatedItemNumber) {
        this.RelatedItemNumber = RelatedItemNumber;
    }

    public void setLevelName(String LevelName) {
        this.LevelName = LevelName;
    }

    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }

    public void setFactorTypeName(String FactorTypeName) {
        this.FactorTypeName = FactorTypeName;
    }

    public void setFactorName(String factorName) {
        this.factorName = factorName;
    }

    public void setSideDoctrine(List<Item> SideDoctrine) {
        this.SideDoctrine = SideDoctrine;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUnitDoctrine() {
        return UnitDoctrine;
    }

    public String getMissionDoctrine() {
        return MissionDoctrine;
    }

    public Integer getRelatedItemNumber() {
        return RelatedItemNumber;
    }

    public String getLevelName() {
        return LevelName;
    }

    public Integer getScenarioId() {
        return scenarioId;
    }

    public String getFactorTypeName() {
        return FactorTypeName;
    }

    public String getFactorName() {
        return factorName;
    }

    public List<Item> getSideDoctrine() {
        return SideDoctrine;
    }

    public String getId() {
        return id;
    }
}
