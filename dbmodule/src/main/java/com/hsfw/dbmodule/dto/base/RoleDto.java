package com.hsfw.dbmodule.dto.base;

import com.hsfw.dbmodule.entity.base.RoleDO;
import io.swagger.annotations.ApiModelProperty;

public class RoleDto extends RoleDO {
    @ApiModelProperty(value = "页数")
    private Integer startPage=1;
    @ApiModelProperty(value = "每页行数")
    private Integer pageSize=10;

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

    public Integer getFromRecord() {
        return fromRecord;
    }

    public void setFromRecord(Integer fromRecord) {
        this.fromRecord = fromRecord;
    }


}
