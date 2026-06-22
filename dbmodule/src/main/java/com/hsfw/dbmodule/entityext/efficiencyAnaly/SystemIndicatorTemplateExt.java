package com.hsfw.dbmodule.entityext.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorTemplate;

public class SystemIndicatorTemplateExt extends SystemIndicatorTemplate {
    private SystemIndicatorTemplateLineExt lineExt;

    public SystemIndicatorTemplateLineExt getLineExt() {
        return lineExt;
    }

    public void setLineExt(SystemIndicatorTemplateLineExt lineExt) {
        this.lineExt = lineExt;
    }
}
