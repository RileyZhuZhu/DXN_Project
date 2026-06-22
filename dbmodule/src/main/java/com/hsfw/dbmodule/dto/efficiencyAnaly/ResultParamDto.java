package com.hsfw.dbmodule.dto.efficiencyAnaly;

import io.swagger.annotations.ApiModelProperty;

import java.util.List;

public class ResultParamDto {
    @ApiModelProperty(value = "页数")
    private Integer startPage = 1;
    @ApiModelProperty(value = "每页行数")
    private Integer pageSize = 10;

    private Integer fromRecord;

    private Integer experId;
    private String planId;
    private String runSeqNo;

    private List<ResultParam> paramList;

    public Integer getStartPage() {
        return startPage;
    }

    public void setStartPage(Integer startPage) {
        this.startPage = startPage;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getFromRecord() {
        return fromRecord;
    }

    public void setFromRecord(Integer fromRecord) {
        this.fromRecord = fromRecord;
    }

    public Integer getExperId() {
        return experId;
    }

    public void setExperId(Integer experId) {
        this.experId = experId;
    }

    public List<ResultParam> getParamList() {
        return paramList;
    }

    public void setParamList(List<ResultParam> paramList) {
        this.paramList = paramList;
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
}
