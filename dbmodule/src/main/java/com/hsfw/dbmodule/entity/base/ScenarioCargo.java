package com.hsfw.dbmodule.entity.base;


/**
 * @author xp
 * @date 2025/01/11 16:36
 */
public class ScenarioCargo {
    private Integer id;
    //想定id
    private Integer scenarioId;
    //推演方
    private String side;
    //单元id
    private String unitId;
    //货物名称
    private String cargoName;
    //货物guid
    private String cargoGuid;


    public Integer getId() {
        return id;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public String getSide() {
        return side;
    }
    public String getUnitId() {
        return unitId;
    }
    public String getCargoName() {
        return cargoName;
    }
    public String getCargoGuid() {
        return cargoGuid;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }
    public void setSide(String side) {
        this.side = side;
    }
    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }
    public void setCargoName(String cargoName) {
        this.cargoName = cargoName;
    }
    public void setCargoGuid(String cargoGuid) {
        this.cargoGuid = cargoGuid;
    }




}