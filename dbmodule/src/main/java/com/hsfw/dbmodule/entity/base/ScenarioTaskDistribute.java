package com.hsfw.dbmodule.entity.base;


import java.util.Date;

/**
 * @author xp
 * @date 2024/11/06 17:40
 */
public class ScenarioTaskDistribute {
    private Integer id;
    //想定id
    private Integer scenarioId;
    //推演方
    private String side;
    //推演方id
    private String sideId;
    //单元名称
    private String name;
    //单元guid
    private String guid;
    //单元guid
    private String unitId;
    //数据类型
    private String type;
    //父节点
    private String parentGroupGuid;

    private String parentId;
    //是否分组
    private Integer flag;
    //是否分配
    private Integer distribute;
    //任务id
    private String assignedMissionId;

    public Integer getId() {
        return id;
    }
    public Integer getScenarioId() {
        return scenarioId;
    }
    public String getSide() {
        return side;
    }
    public String getSideId() {
        return sideId;
    }
    public String getName() {
        return name;
    }
    public String getGuid() {
        return guid;
    }
    public String getUnitId() {
        return unitId;
    }
    public String getType() {
        return type;
    }
    public String getParentGroupGuid() {
        return parentGroupGuid;
    }
    public String getParentId() {
        return parentId;
    }
    public Integer getFlag() {
        return flag;
    }
    public Integer getDistribute() {
        return distribute;
    }
    public String getAssignedMissionId() {
        return assignedMissionId;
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
    public void setSideId(String sideId) {
        this.sideId = sideId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setGuid(String guid) {
        this.guid = guid;
    }
    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setParentGroupGuid(String parentGroupGuid) {
        this.parentGroupGuid = parentGroupGuid;
    }
    public void setParentId(String parentId) {
        this.parentId = parentId;
    }
    public void setFlag(Integer flag) {
        this.flag = flag;
    }
    public void setDistribute(Integer distribute) {
        this.distribute = distribute;
    }
    public void setAssignedMissionId(String assignedMissionId) {
        this.assignedMissionId = assignedMissionId;
    }




}
