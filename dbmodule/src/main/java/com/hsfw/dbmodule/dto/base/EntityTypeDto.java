package com.hsfw.dbmodule.dto.base;

import io.swagger.annotations.ApiModelProperty;

public class EntityTypeDto {
    @ApiModelProperty(value = "实体类型，六大实体")
    private String entityType;

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }
}
