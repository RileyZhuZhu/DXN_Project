package com.hsfw.dbmodule.entityext.efficiencyAnaly;

import java.util.List;

public class SystemParamExt {
    private String paramType;
    private List<SystemParamName> paramNames;

    public String getParamType() {
        return paramType;
    }

    public void setParamType(String paramType) {
        this.paramType = paramType;
    }

    public List<SystemParamName> getParamNames() {
        return paramNames;
    }

    public void setParamNames(List<SystemParamName> paramNames) {
        this.paramNames = paramNames;
    }
}
