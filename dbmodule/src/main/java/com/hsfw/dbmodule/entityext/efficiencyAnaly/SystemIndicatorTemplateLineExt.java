package com.hsfw.dbmodule.entityext.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorTemplateLine;

import java.util.List;

public class SystemIndicatorTemplateLineExt extends SystemIndicatorTemplateLine {
    private List<SystemIndicatorTemplateLineExt> children;

    public List<SystemIndicatorTemplateLineExt> getChildren() {
        return children;
    }

    public void setChildren(List<SystemIndicatorTemplateLineExt> children) {
        this.children = children;
    }
}
