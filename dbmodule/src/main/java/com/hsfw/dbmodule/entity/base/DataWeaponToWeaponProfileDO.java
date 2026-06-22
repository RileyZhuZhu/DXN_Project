package com.hsfw.dbmodule.entity.base;

public class DataWeaponToWeaponProfileDO {
    private String guid;
    private Integer componentId;
    private Integer componentNumber;
    private String componentGuid;

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }

    public Integer getComponentId() {
        return componentId;
    }

    public void setComponentId(Integer componentId) {
        this.componentId = componentId;
    }

    public Integer getComponentNumber() {
        return componentNumber;
    }

    public void setComponentNumber(Integer componentNumber) {
        this.componentNumber = componentNumber;
    }

    public String getComponentGuid() {
        return componentGuid;
    }

    public void setComponentGuid(String componentGuid) {
        this.componentGuid = componentGuid;
    }
}
