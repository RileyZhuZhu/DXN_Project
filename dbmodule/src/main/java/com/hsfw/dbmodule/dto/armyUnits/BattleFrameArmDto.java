package com.hsfw.dbmodule.dto.armyUnits;

import com.hsfw.dbmodule.entity.armyUnits.BattleFrameArm;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

public class BattleFrameArmDto extends BattleFrameArm {
    private List<String> parentGUIDList;
    @ApiModelProperty(value = "页数")
    private Integer startPage = 1;
    @ApiModelProperty(value = "每页行数")
    private Integer pageSize = 10;

    private Integer fromRecord;
    public Integer getStartPage() {
        return startPage;
    }

    public void setStartPage(Integer startPage) {
        this.startPage = startPage;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public List<String> getParentGUIDList() {
        return parentGUIDList;
    }

    public void setParentGUIDList(List<String> parentGUIDList) {
        this.parentGUIDList = parentGUIDList;
    }

    public Integer getFromRecord() {
        return fromRecord;
    }

    public void setFromRecord(Integer fromRecord) {
        this.fromRecord = fromRecord;
    }
}
