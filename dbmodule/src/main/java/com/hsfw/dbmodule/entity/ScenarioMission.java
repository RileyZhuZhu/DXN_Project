package com.hsfw.dbmodule.entity;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 邓康欣
 * @date 20210203
 * @description 想定任务实体类
 */
public class ScenarioMission implements Serializable {
    /**
     * 想定编号
     */
    private Integer scenarioId;

    /**
     * 想定中某一方名
     */
    private String side;

    /**
     * 任务简报
     */
    private String missionBrief;

    /**
     * 作战任务
     */
    private String combatMission;
    /**
      * 作战任务id
    */
    private String combatMissionId;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;


    private static final long serialVersionUID = 1L;

    public Integer getScenarioId() {
        return scenarioId;
    }

    public void setScenarioId(Integer scenarioId) {
        this.scenarioId = scenarioId;
    }

    public String getSide() {
        return side;
    }

    public void setSide(String side) {
        this.side = side;
    }

    public String getMissionBrief() {
        return missionBrief;
    }

    public void setMissionBrief(String missionBrief) {
        this.missionBrief = missionBrief;
    }

    public String getCombatMission() {
        return combatMission;
    }

    public void setCombatMission(String combatMission) {
        this.combatMission = combatMission;
    }

    public String getCombatMissionId() {
        return combatMissionId;
    }

    public void setCombatMissionId(String combatMissionId) {
        this.combatMissionId = combatMissionId;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public String getUpdateUser() {
        return updateUser;
    }

    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }
}