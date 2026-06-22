package com.hsfw.dbmodule.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class ResponseReceive {

    @JsonProperty(value = "temp")
    private String temp;

    @JsonProperty(value = "obj")
    List<CommonTemplate> obj;

    public List<CommonTemplate> getCommonTemplateList() {
        return obj;
    }

    public void setCommonTemplateList(List<CommonTemplate> commonTemplateList) {
        this.obj = commonTemplateList;
    }

    public String getTemp() {
        return temp;
    }

    public void setTemp(String temp) {
        this.temp = temp;
    }
}
