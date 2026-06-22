package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.SideTask;

import java.util.List;

public class TaskSet {
    /**
     * 任务集合
     */
   private List<SideTask> SideTaskList;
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

    public void setSideTaskList(List<SideTask> SideTaskList) {
        this.SideTaskList = SideTaskList;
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

    public List<SideTask> getSideTaskList() {
        return SideTaskList;
    }
}
