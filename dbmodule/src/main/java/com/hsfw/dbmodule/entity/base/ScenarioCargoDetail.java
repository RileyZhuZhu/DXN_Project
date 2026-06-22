package com.hsfw.dbmodule.entity.base;


/**
 * @author xp
 * @date 2025/01/11 16:01
 */
public class ScenarioCargoDetail {
    private Integer id;
    //想定id
    private Integer scenarioId;
    //推演方
    private String side;
    //任务id
    private String taskId;
    //单元id
    private String unitId;
    //母舰平台id
    private String motherShipId;
    //母舰平台guid
    private String motherShipGuid;
    //母舰平台名称
    private String motherShipName;
    //'货物guid'
    private String cargoGuid;
    //已分配数量
    private Integer allocatedAmount;

    public Integer getId() {
        return id;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public String getSide() {
        return side;
    }
    public String getTaskId() {
        return taskId;
    }
    public String getUnitId() {
        return unitId;
    }
    public String getMotherShipId() {
        return motherShipId;
    }
    public String getMotherShipGuid() {
        return motherShipGuid;
    }
    public String getMotherShipName() {
        return motherShipName;
    }
    public String getCargoGuid() {
        return cargoGuid;
    }
    public Integer getAllocatedAmount() {
        return allocatedAmount;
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
    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }
    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }
    public void setMotherShipId(String motherShipId) {
        this.motherShipId = motherShipId;
    }
    public void setMotherShipGuid(String motherShipGuid) {
        this.motherShipGuid = motherShipGuid;
    }
    public void setMotherShipName(String motherShipName) {
        this.motherShipName = motherShipName;
    }
    public void setCargoGuid(String cargoGuid) {
        this.cargoGuid = cargoGuid;
    }
    public void setAllocatedAmount(Integer allocatedAmount) {
        this.allocatedAmount = allocatedAmount;
    }




}
