package com.hsfw.dbmodule.entity.base;


/**
 * @author xp
 * @date 2024/11/19 14:14
 */
public class ScenarioWeaponInfo {
    private Integer id;
    //想定id
    private Integer scenarioId;
    //推演方
    private String side;
    //武器名称
    private String name;
    //单元guid
    private String guid;
    //数据类型
    private Integer type;
    //单元
    private String unitId;
    //单元类型
    private String unitType;

    public Integer getId() {
        return id;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public String getSide() {
        return side;
    }
    public String getName() {
        return name;
    }
    public String getGuid() {
        return guid;
    }
    public Integer getType() {
        return type;
    }
    public String getUnitId() {
        return unitId;
    }
    public String getUnitType() {
        return unitType;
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
    public void setName(String name) {
        this.name = name;
    }
    public void setGuid(String guid) {
        this.guid = guid;
    }
    public void setType(Integer type) {
        this.type = type;
    }
    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }
    public void setUnitType(String unitType) {
        this.unitType = unitType;
    }




}