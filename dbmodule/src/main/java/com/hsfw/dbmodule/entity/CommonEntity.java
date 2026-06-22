package com.hsfw.dbmodule.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

public class CommonEntity {

    @JsonProperty(value = "fieldname")
    private String fieldname;

    @JsonProperty(value = "value")
    private String value;

    @JsonProperty(value = "name")
    private String name;

    @JsonProperty(value = "valuetype")
    private String valuetype;

    @JsonProperty(value = "data")
    private List<Map<String,Object>> data;

    public String getFieldname() {
        return fieldname;
    }

    public void setFieldname(String fieldname) {
        this.fieldname = fieldname;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValuetype() {
        return valuetype;
    }

    public void setValuetype(String valuetype) {
        this.valuetype = valuetype;
    }

    public List<Map<String, Object>> getData() {
        return data;
    }

    public void setData(List<Map<String, Object>> data) {
        this.data = data;
    }
}
