package com.hsfw.dbmodule.dto.wqzf;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * @title 定向场景查询参数
 * @description 请填写描述信息
 * @author huangyy
 * @date 2026年1月07日
 * @version 1.0
 */
@ApiModel(value = "定向场景查询参数")
public class EnergyDirectedScenarioQueryDto {
    /**
     * 页数
     */
    @ApiModelProperty(value = "页数")
    private Integer startPage;
    /**
     * 每页行数
     */
    @ApiModelProperty(value = "每页行数")
    private Integer pageSize = 10;

    /**
     * 主键ID
     */
    @ApiModelProperty(value = "主键ID（用于查询单条记录）")
    private Integer id;

    /**
     * 作战场景名称
     */
    @ApiModelProperty(value = "作战场景名称")
    private String scenarioName;

    /**
     * 场景ID列表
     */
    @ApiModelProperty(value = "场景ID列表（用于批量删除）")
    private List<Integer> ids;

    /**
     * 作战域
     */
    @ApiModelProperty(value = "作战域")
    private String combatDomain;
    /**
     * 任务类型
     */
    @ApiModelProperty(value = "任务类型")
    private String missionType;


    public Integer getStartPage() {
        return startPage;
    }
    public Integer getPageSize() {
        return pageSize;
    }
    public Integer getId() {
        return id;
    }
    public String getScenarioName() {
        return scenarioName;
    }
    public List<Integer> getIds() {
        return ids;
    }
    public String getCombatDomain() {
        return combatDomain;
    }
    public String getMissionType() {
        return missionType;
    }
    public void setStartPage(Integer startPage) {
        this.startPage = startPage;
    }
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setScenarioName(String scenarioName) {
        this.scenarioName = scenarioName;
    }
    public void setIds(List<Integer> ids) {
        this.ids = ids;
    }
    public void setCombatDomain(String combatDomain) {
        this.combatDomain = combatDomain;
    }
    public void setMissionType(String missionType) {
        this.missionType = missionType;
    }




}
