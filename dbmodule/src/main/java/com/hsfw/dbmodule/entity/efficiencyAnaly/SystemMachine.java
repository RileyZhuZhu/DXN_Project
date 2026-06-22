package com.hsfw.dbmodule.entity.efficiencyAnaly;

import java.util.Date;

public class SystemMachine {
    private Integer id;
    private String  machineName;
    private String ip;
    private String statusCode;
    private String cpuUseRate;
    private String memorySurplis;
    private Integer simulationSchedule;
    private Integer maxRuns;
    private  Integer nowRuns;
    private String remark;
    private  Date createDate;
    private String createUser;
    private Date updateDate;
    private String updateUser;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMachineName() {
        return machineName;
    }

    public void setMachineName(String machineName) {
        this.machineName = machineName;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getCpuUseRate() {
        return cpuUseRate;
    }

    public void setCpuUseRate(String cpuUseRate) {
        this.cpuUseRate = cpuUseRate;
    }

    public String getMemorySurplis() {
        return memorySurplis;
    }

    public void setMemorySurplis(String memorySurplis) {
        this.memorySurplis = memorySurplis;
    }

    public Integer getSimulationSchedule() {
        return simulationSchedule;
    }

    public void setSimulationSchedule(Integer simulationSchedule) {
        this.simulationSchedule = simulationSchedule;
    }

    public Integer getMaxRuns() {
        return maxRuns;
    }

    public void setMaxRuns(Integer maxRuns) {
        this.maxRuns = maxRuns;
    }

    public Integer getNowRuns() {
        return nowRuns;
    }

    public void setNowRuns(Integer nowRuns) {
        this.nowRuns = nowRuns;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public String getUpdateUser() {
        return updateUser;
    }

    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }
}
