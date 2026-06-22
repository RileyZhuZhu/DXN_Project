package com.hsfw.dbmodule.entity;

import com.alibaba.excel.annotation.ExcelProperty;

public class SatelliteRootsDO {

    @ExcelProperty("类型")
    private String type;
    @ExcelProperty("实体名称")
    private String entityName;
    @ExcelProperty("名称")
    private String name;
    @ExcelProperty("代号")
    private String satelliteCode;
    @ExcelProperty("国际编号")
    private String internationalNumber;
    @ExcelProperty("发射时间")
    private String launchDate;
    @ExcelProperty("退役时间")
    private String decommissioningDate;
    @ExcelProperty("备注")
    private String remark;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEntityName() {
        return entityName;
    }

    public void setEntityName(String entityName) {
        this.entityName = entityName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSatelliteCode() {
        return satelliteCode;
    }

    public void setSatelliteCode(String satelliteCode) {
        this.satelliteCode = satelliteCode;
    }

    public String getInternationalNumber() {
        return internationalNumber;
    }

    public void setInternationalNumber(String internationalNumber) {
        this.internationalNumber = internationalNumber;
    }

    public String getLaunchDate() {
        return launchDate;
    }

    public void setLaunchDate(String launchDate) {
        this.launchDate = launchDate;
    }

    public String getDecommissioningDate() {
        return decommissioningDate;
    }

    public void setDecommissioningDate(String decommissioningDate) {
        this.decommissioningDate = decommissioningDate;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "SatelliteRootsDO{" +
                "type='" + type + '\'' +
                ", entityName='" + entityName + '\'' +
                ", name='" + name + '\'' +
                ", satelliteCode='" + satelliteCode + '\'' +
                ", internationalNumber='" + internationalNumber + '\'' +
                ", launchDate='" + launchDate + '\'' +
                ", decommissioningDate='" + decommissioningDate + '\'' +
                ", remark='" + remark + '\'' +
                '}';
    }
}
