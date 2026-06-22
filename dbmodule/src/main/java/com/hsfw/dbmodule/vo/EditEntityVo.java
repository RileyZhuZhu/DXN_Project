package com.hsfw.dbmodule.vo;


public class EditEntityVo {
    private String name;
    private Integer operatorCountry;
    private Integer type;
    private Integer startPage = 1;
    private Integer pageSize = 10;
    private Integer fromRecord;
    private Integer shipType;

    public String getName() {
        return name;
    }
    public Integer getOperatorCountry() {
        return operatorCountry;
    }
    public Integer getType() {
        return type;
    }
    public Integer getStartPage() {
        return startPage;
    }
    public Integer getPageSize() {
        return pageSize;
    }
    public Integer getFromRecord() {
        return fromRecord;
    }
    public Integer getShipType() {
        return shipType;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setOperatorCountry(Integer operatorCountry) {
        this.operatorCountry = operatorCountry;
    }
    public void setType(Integer type) {
        this.type = type;
    }
    public void setStartPage(Integer startPage) {
        this.startPage = startPage;
    }
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    public void setFromRecord(Integer fromRecord) {
        this.fromRecord = fromRecord;
    }
    public void setShipType(Integer shipType) {
        this.shipType = shipType;
    }




}
