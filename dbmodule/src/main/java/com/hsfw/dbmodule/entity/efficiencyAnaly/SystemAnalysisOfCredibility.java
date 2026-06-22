package com.hsfw.dbmodule.entity.efficiencyAnaly;

public class SystemAnalysisOfCredibility {
    private int id;
    private Integer experId;
    private Integer runSeqNo;
    private Integer indicatorId;
    private Double confidenceLevel;//置信水平值
    private Double confidenceRedius;//置信区间半径
    private Integer runNum;
    private String result;//结果结论
    private Integer evaluateExperimentNum;//评估实验次数预测值
    private Integer needToTxperimentNum;//还需进行实验次数
    private Integer estimateSystemId;
    private String nodeKey;

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public Double getConfidenceLevel() {
        return confidenceLevel;
    }

    public void setConfidenceLevel(Double confidenceLevel) {
        this.confidenceLevel = confidenceLevel;
    }

    public Double getConfidenceRedius() {
        return confidenceRedius;
    }

    public void setConfidenceRedius(Double confidenceRedius) {
        this.confidenceRedius = confidenceRedius;
    }

    public Integer getRunNum() {
        return runNum;
    }

    public void setRunNum(Integer runNum) {
        this.runNum = runNum;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Integer getEvaluateExperimentNum() {
        return evaluateExperimentNum;
    }

    public void setEvaluateExperimentNum(Integer evaluateExperimentNum) {
        this.evaluateExperimentNum = evaluateExperimentNum;
    }

    public Integer getNeedToTxperimentNum() {
        return needToTxperimentNum;
    }

    public void setNeedToTxperimentNum(Integer needToTxperimentNum) {
        this.needToTxperimentNum = needToTxperimentNum;
    }

    public Integer getEstimateSystemId() {
        return estimateSystemId;
    }

    public void setEstimateSystemId(Integer estimateSystemId) {
        this.estimateSystemId = estimateSystemId;
    }

    public String getNodeKey() {
        return nodeKey;
    }

    public void setNodeKey(String nodeKey) {
        this.nodeKey = nodeKey;
    }
}
