package com.hsfw.dbmodule.dto.wqzf;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hsfw.dbmodule.entity.wqzf.EnergyWeaponProjectFile;

import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * @title 定向能项目传参
 * @description 请填写描述信息
 * @author huangyy
 * @date 2025年12月16日
 * @version 1.0
 */

public class EnergyWeaponProjectDto implements Serializable{
    /**
     * 项目唯一ID（主键）
     */
    @ApiModelProperty(value = "项目唯一ID（主键）")
    private Integer id;
    
    /**
     * 项目名称（1-50位字母/中文/数字）
     */
    @ApiModelProperty(value = "项目名称")
    private String projectName;
    
    /**
     * 项目机构（1-50位字母/中文/数字）
     */
    @ApiModelProperty(value = "项目机构")
    private String projectOrg;
    
    /**
     * 项目类型（如下拉选择的"激光"）
     */
    @ApiModelProperty(value = "项目类型")
    private Integer projectType;
    
    /**
     * 当前研发阶段（如下拉选择的"概念设计"）
     */
    @ApiModelProperty(value = "当前研发阶段")
    private Integer developPhase;
    
    /**
     * 项目负责人（1-30位字母/中文）
     */
    @ApiModelProperty(value = "项目负责人")
    private String projectManager;
    
    /**
     * 所属国家（下拉选择）
     */
    @ApiModelProperty(value = "所属国家（下拉选择）")
    private Integer country;
    
    /**
     * 项目目标（文本描述）
     */
    @ApiModelProperty(value = "项目目标（文本描述）")
    private String projectGoal;

    /**
     * 项目时间
     */
    @ApiModelProperty(value = "项目时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date projectTime;
    // /**
    //  * 项目备案文件路径/文件名（支持doc/docx等格式）
    //  */
    // @ApiModelProperty(value = "项目备案文件路径/文件名（支持doc/docx等格式）")
    // private MultipartFile[] projectFiles;

    /**
     * 项目文件
     */
    @ApiModelProperty(value = "项目备案文件路径/文件名（支持doc/docx等格式）")
    List<EnergyWeaponProjectFile> projectFiles;

    public Integer getId() {
        return id;
    }
    public String getProjectName() {
        return projectName;
    }
    public String getProjectOrg() {
        return projectOrg;
    }
    public Integer getProjectType() {
        return projectType;
    }
    public Integer getDevelopPhase() {
        return developPhase;
    }
    public String getProjectManager() {
        return projectManager;
    }
    public Integer getCountry() {
        return country;
    }
    public String getProjectGoal() {
        return projectGoal;
    }
    public Date getProjectTime() {
        return projectTime;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    public void setProjectOrg(String projectOrg) {
        this.projectOrg = projectOrg;
    }
    public void setProjectType(Integer projectType) {
        this.projectType = projectType;
    }
    public void setDevelopPhase(Integer developPhase) {
        this.developPhase = developPhase;
    }
    public void setProjectManager(String projectManager) {
        this.projectManager = projectManager;
    }
    public void setCountry(Integer country) {
        this.country = country;
    }
    public void setProjectGoal(String projectGoal) {
        this.projectGoal = projectGoal;
    }
    public void setProjectTime(Date projectTime) {
        this.projectTime = projectTime;
    }




}
