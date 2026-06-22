package com.hsfw.dbmodule.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

public class CommonTemplate<T> {

    @JsonProperty(value = "guid")
    private String guid;

    @JsonProperty(value = "entityImage")
    private String entityImage;

    @JsonProperty(value = "iconImage")
    private String iconImage;

    @JsonProperty(value = "tableData")
    private List<T> tableData;

    @JsonProperty(value = "tableHead")
    private List<Map<String,Object>> tableHead;

    private String tableName;

    private String type;

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }

    public String getEntityImage() {
        return entityImage;
    }

    public void setEntityImage(String entityImage) {
        this.entityImage = entityImage;
    }

    public String getIconImage() {
        return iconImage;
    }

    public void setIconImage(String iconImage) {
        this.iconImage = iconImage;
    }

    public List<T> getTableData() {
        return tableData;
    }

    public void setTableData(List<T> tableData) {
        this.tableData = tableData;
    }

    public List<Map<String, Object>> getTableHead() {
        return tableHead;
    }

    public void setTableHead(List<Map<String, Object>> tableHead) {
        this.tableHead = tableHead;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
