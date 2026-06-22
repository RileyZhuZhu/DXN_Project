package com.hsfw.dbmodule.dto.wqzf;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;

public class BasicCountDto {
    List<BasicTable> bases;
    @ApiModelProperty(value = "开始时间")
    @JsonFormat(pattern = "yyyy",timezone = "GMT+8")
    Integer startTime;
    @ApiModelProperty(value = "结束时间")
    @JsonFormat(pattern = "yyyy",timezone = "GMT+8")
    Integer endTime;
    @ApiModelProperty(value = "国家")
    String countryNums;
    @ApiModelProperty(value = "归属")
    String operatorServices;

    public static class BasicTable {
        @ApiModelProperty(value = "装备类型")
        String DirName;
        @ApiModelProperty(value = "表名")
        String tableName;
        @ApiModelProperty(value = "菜单ID")
        String parentId;
    }

}
