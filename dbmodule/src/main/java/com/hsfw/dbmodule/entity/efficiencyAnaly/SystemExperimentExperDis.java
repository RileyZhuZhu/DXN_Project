package com.hsfw.dbmodule.entity.efficiencyAnaly;

public class SystemExperimentExperDis {
    private Integer experId ;
    private String experPlanId;
    private String experName;
    private String planId;
    private String runSeqNo;
    private String createUser;
    private String machineName;
    private String machineId;
    private Integer runs;

    public Integer getExperId() {
        return experId;
    }

    public void setExperId(Integer experId) {
        this.experId = experId;
    }

    public String getMachineName() {
        return machineName;
    }

    public void setMachineName(String machineName) {
        this.machineName = machineName;
    }

    public Integer getRuns() {
        return runs;
    }

    public void setRuns(Integer runs) {
        this.runs = runs;
    }

    public String getMachineId() {
        return machineId;
    }

    public void setMachineId(String machineId) {
        this.machineId = machineId;
    }

    public String getExperPlanId() {
        return experPlanId;
    }

    public void setExperPlanId(String experPlanId) {
        this.experPlanId = experPlanId;
    }

    public String getExperName() {
        return experName;
    }

    public void setExperName(String experName) {
        this.experName = experName;
    }

    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public String getRunSeqNo() {
        return runSeqNo;
    }

    public void setRunSeqNo(String runSeqNo) {
        this.runSeqNo = runSeqNo;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }
}
