package com.hsfw.dbmodule.dto.armyUnits;

import com.hsfw.dbmodule.entity.armyUnits.EntityData;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

public class EntityDataDto extends EntityData {
    @ApiModelProperty(value = "页数")
    private Integer startPage = 1;
    @ApiModelProperty(value = "每页行数")
    private Integer pageSize = 15;

    private Integer fromRecord;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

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

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public String getUpdateUser() {
        return updateUser;
    }

    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }
}
