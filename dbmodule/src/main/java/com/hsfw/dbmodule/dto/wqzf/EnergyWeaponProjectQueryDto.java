package com.hsfw.dbmodule.dto.wqzf;

import java.io.Serializable;
import java.util.List;
import io.swagger.annotations.ApiModelProperty;

/**
 * @title 查询定向能项目传参
 * @description 请填写描述信息
 * @author huangyy
 * @date 2025年12月16日
 * @version 1.0
 */

public class EnergyWeaponProjectQueryDto implements Serializable{
    @ApiModelProperty(value = "页数")
    private Integer startPage=1;
    @ApiModelProperty(value = "每页行数")
    private Integer pageSize=10;

    /**
     * 项目名称（1-50位字母/中文/数字）
     */
    @ApiModelProperty(value = "项目名称")
    private String projectName;

      /**
     * 项目负责人（1-30位字母/中文）
     */
    @ApiModelProperty(value = "项目负责人")
    private String projectManager;

    /**
     * 查询的项目类型列表
     */
    @ApiModelProperty(value = "项目类型列表")
    private List<String> projectTypes;

    private String projectType;
    /**
     * 查询的开发阶段列表
     */
    @ApiModelProperty(value = "研发阶段列表")
    private List<String> developPhases;

    private String developPhase;
    /**
     * 查询的项目状态列表
     */
    @ApiModelProperty(value = "国家列表")
    private List<String> countries;

    private String country;

    /** 
     * 项目id列表
     */
    @ApiModelProperty(value = "项目ID列表")
    private List<Integer> ids;

    private String projectTime;

    public Integer getStartPage() {
        return startPage;
    }
    public Integer getPageSize() {
        return pageSize;
    }
    public String getProjectName() {
        return projectName;
    }
    public String getProjectManager() {
        return projectManager;
    }
    public List<String> getProjectTypes() {
        return projectTypes;
    }
    public List<String> getDevelopPhases() {
        return developPhases;
    }
    public List<String> getCountries() {
        return countries;
    }
    public String getCountry() {
        return country;
    }
    public List<Integer> getIds() {
        return ids;
    }
    public String getProjectTime() {
        return projectTime;
    }
    public void setStartPage(Integer startPage) {
        this.startPage = startPage;
    }
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    public void setProjectManager(String projectManager) {
        this.projectManager = projectManager;
    }
    public void setProjectTypes(List<String> projectTypes) {
        this.projectTypes = projectTypes;
    }
    public void setDevelopPhases(List<String> developPhases) {
        this.developPhases = developPhases;
    }
    public void setCountries(List<String> countries) {
        this.countries = countries;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public void setIds(List<Integer> ids) {
        this.ids = ids;
    }
    public void setProjectTime(String projectTime) {
        this.projectTime = projectTime;
    }





    public String getProjectType() {
        return projectType;
    }

    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }

    public String getDevelopPhase() {
        return developPhase;
    }

    public void setDevelopPhase(String developPhase) {
        this.developPhase = developPhase;
    }
}
