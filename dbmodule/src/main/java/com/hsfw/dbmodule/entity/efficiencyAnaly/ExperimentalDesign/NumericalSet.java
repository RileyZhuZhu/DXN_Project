package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;



import java.util.List;

public class NumericalSet {
    /**
     * 推演方兵力
     */
    List<SideUnitView> SideUnitList;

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

    public String getFactorName() {
        return factorName;
    }
    public String getFactorTypeName() {
        return FactorTypeName;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public String getLevelName() {
        return LevelName;
    }
    public Integer getRelatedItemNumber() {
        return RelatedItemNumber;
    }
    public void setFactorName(String factorName) {
        this.factorName = factorName;
    }
    public void setFactorTypeName(String FactorTypeName) {
        this.FactorTypeName = FactorTypeName;
    }
    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }
    public void setLevelName(String LevelName) {
        this.LevelName = LevelName;
    }
    public void setRelatedItemNumber(Integer RelatedItemNumber) {
        this.RelatedItemNumber = RelatedItemNumber;
    }




}
