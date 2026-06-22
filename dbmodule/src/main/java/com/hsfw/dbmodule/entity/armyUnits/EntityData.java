package com.hsfw.dbmodule.entity.armyUnits;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel
public class EntityData {
    @ApiModelProperty(value = "id")
    private Integer id;
    @ApiModelProperty(value = "guid")
    private String guid;
    @ApiModelProperty(value = "类型")
    private String type;
    @ApiModelProperty(value = "名称")
    private String name;
    @ApiModelProperty(value = "国家")
    private String operatorCountry;
    @ApiModelProperty(value = "服役")
    private String yearCommissioned;
    @ApiModelProperty(value = "退役")
    private String yearDecommissioned;
    @ApiModelProperty(value = "假想")
    private String hypothetical;
    @ApiModelProperty(value = "国家id")
    private String countryId;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOperatorCountry() {
        return operatorCountry;
    }

    public void setOperatorCountry(String operatorCountry) {
        this.operatorCountry = operatorCountry;
    }

    public String getYearCommissioned() {
        return yearCommissioned;
    }

    public void setYearCommissioned(String yearCommissioned) {
        this.yearCommissioned = yearCommissioned;
    }

    public String getYearDecommissioned() {
        return yearDecommissioned;
    }

    public void setYearDecommissioned(String yearDecommissioned) {
        this.yearDecommissioned = yearDecommissioned;
    }

    public String getHypothetical() {
        return hypothetical;
    }

    public void setHypothetical(String hypothetical) {
        this.hypothetical = hypothetical;
    }

    public String getCountryId() {
        return countryId;
    }

    public void setCountryId(String countryId) {
        this.countryId = countryId;
    }
}
