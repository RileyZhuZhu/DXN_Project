package com.hsfw.dbmodule.entityext.efficiencyAnaly;

import java.util.List;

public class SystemParamName  {
    private String paramName;
    private List<SystemParamValue> paramValues;

    public String getParamName() {
        return paramName;
    }

    public void setParamName(String paramName) {
        this.paramName = paramName;
    }

    public List<SystemParamValue> getParamValues() {
        return paramValues;
    }

    public void setParamValues(List<SystemParamValue> paramValues) {
        this.paramValues = paramValues;
    }
}
