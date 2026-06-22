package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;



public class AtmosphereSet {

    private int id;
    /**
     * 云量
     */
    private int cloud;
    /**
     * 雨量
     */
    private int rain;
    /**
     * 温度
     */
    private String temperature;
    /**
     * 风力/海况
     */
    private int windPower;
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

    public int getId() {
        return id;
    }
    public int getCloud() {
        return cloud;
    }
    public int getRain() {
        return rain;
    }
    public String getTemperature() {
        return temperature;
    }
    public int getWindPower() {
        return windPower;
    }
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
    public void setId(int id) {
        this.id = id;
    }
    public void setCloud(int cloud) {
        this.cloud = cloud;
    }
    public void setRain(int rain) {
        this.rain = rain;
    }
    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }
    public void setWindPower(int windPower) {
        this.windPower = windPower;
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
