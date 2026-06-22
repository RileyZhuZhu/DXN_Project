package com.hsfw.dbmodule.entity.efficiencyAnaly;

import java.util.Date;

public class SystemIndicatorCountResult {
    private Integer id;
    private Integer experId;
    private Integer planId;
    private Integer runSeqNo;
    private Integer indicatorId;
    private String target;
    private Integer targetPlatformNum;
    private Integer targetDestroyedPlatformNum;
    private Integer sideDestroyedPlatformNum;
    private String taskComplete;
    private String platformName;
    private String enemyPlatform;
    private String side;
    private String strikePlatform;
    private Integer targetWeaponNum;
    private String attackedPlatform;
    private Integer hitTargetWeaponNum;
    private String probabilityOfDetetion;
    private String probabilityOfDestroyed;
    private String nodeKey;
    private String createUser;
    private Date createDate;
    private String updateUser;
    private Date updateDate;
    private String targetWeaponTime;
    private String sideEconomicLosses;
    private String targetEconomicLosses;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getExperId() {
        return experId;
    }

    public void setExperId(Integer experId) {
        this.experId = experId;
    }

    public Integer getRunSeqNo() {
        return runSeqNo;
    }

    public void setRunSeqNo(Integer runSeqNo) {
        this.runSeqNo = runSeqNo;
    }

    public Integer getIndicatorId() {
        return indicatorId;
    }

    public void setIndicatorId(Integer indicatorId) {
        this.indicatorId = indicatorId;
    }

    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public Integer getTargetPlatformNum() {
        return targetPlatformNum;
    }

    public void setTargetPlatformNum(Integer targetPlatformNum) {
        this.targetPlatformNum = targetPlatformNum;
    }

    public Integer getTargetDestroyedPlatformNum() {
        return targetDestroyedPlatformNum;
    }

    public void setTargetDestroyedPlatformNum(Integer targetDestroyedPlatformNum) {
        this.targetDestroyedPlatformNum = targetDestroyedPlatformNum;
    }

    public String getTaskComplete() {
        return taskComplete;
    }

    public void setTaskComplete(String taskComplete) {
        this.taskComplete = taskComplete;
    }

    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }

    public String getEnemyPlatform() {
        return enemyPlatform;
    }

    public void setEnemyPlatform(String enemyPlatform) {
        this.enemyPlatform = enemyPlatform;
    }

    public String getSide() {
        return side;
    }

    public void setSide(String side) {
        this.side = side;
    }

    public String getStrikePlatform() {
        return strikePlatform;
    }

    public void setStrikePlatform(String strikePlatform) {
        this.strikePlatform = strikePlatform;
    }

    public Integer getTargetWeaponNum() {
        return targetWeaponNum;
    }

    public void setTargetWeaponNum(Integer targetWeaponNum) {
        this.targetWeaponNum = targetWeaponNum;
    }

    public String getAttackedPlatform() {
        return attackedPlatform;
    }

    public void setAttackedPlatform(String attackedPlatform) {
        this.attackedPlatform = attackedPlatform;
    }

    public Integer getHitTargetWeaponNum() {
        return hitTargetWeaponNum;
    }

    public void setHitTargetWeaponNum(Integer hitTargetWeaponNum) {
        this.hitTargetWeaponNum = hitTargetWeaponNum;
    }

    public String getProbabilityOfDetetion() {
        return probabilityOfDetetion;
    }

    public void setProbabilityOfDetetion(String probabilityOfDetetion) {
        this.probabilityOfDetetion = probabilityOfDetetion;
    }

    public String getProbabilityOfDestroyed() {
        return probabilityOfDestroyed;
    }

    public void setProbabilityOfDestroyed(String probabilityOfDestroyed) {
        this.probabilityOfDestroyed = probabilityOfDestroyed;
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

    public Integer getPlanId() {
        return planId;
    }

    public void setPlanId(Integer planId) {
        this.planId = planId;
    }

    public Integer getSideDestroyedPlatformNum() {
        return sideDestroyedPlatformNum;
    }

    public void setSideDestroyedPlatformNum(Integer sideDestroyedPlatformNum) {
        this.sideDestroyedPlatformNum = sideDestroyedPlatformNum;
    }

    public String getNodeKey() {
        return nodeKey;
    }

    public void setNodeKey(String nodeKey) {
        this.nodeKey = nodeKey;
    }

    public String getTargetWeaponTime() {
        return targetWeaponTime;
    }

    public void setTargetWeaponTime(String targetWeaponTime) {
        this.targetWeaponTime = targetWeaponTime;
    }

    public String getSideEconomicLosses() {
        return sideEconomicLosses;
    }

    public void setSideEconomicLosses(String sideEconomicLosses) {
        this.sideEconomicLosses = sideEconomicLosses;
    }

    public String getTargetEconomicLosses() {
        return targetEconomicLosses;
    }

    public void setTargetEconomicLosses(String targetEconomicLosses) {
        this.targetEconomicLosses = targetEconomicLosses;
    }
}
