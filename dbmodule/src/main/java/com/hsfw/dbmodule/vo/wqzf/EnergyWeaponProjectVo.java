package com.hsfw.dbmodule.vo.wqzf;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hsfw.dbmodule.entity.wqzf.EnergyWeaponProjectFile;

import io.swagger.annotations.ApiModelProperty;

/**
 * @title 定向能项目视图类
 * @description 定向能项目视图实体
 * @author huangyy
 * @date 2026年1月04日
 * @version 1.0
 */
public class EnergyWeaponProjectVo {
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

    @ApiModelProperty(value = "项目类型值")
    private String projectTypeValue;
    
    /**
     * 当前研发阶段（如下拉选择的"概念设计"）
     */
    @ApiModelProperty(value = "当前研发阶段")
    private Integer developPhase;
    
    @ApiModelProperty(value = "当前研发阶段值")
    private String developPhaseValue;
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
    
    @ApiModelProperty(value = "所属国家值")
    private String countryValue;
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
    private Date projectTime;

    /**
     * 记录创建时间
     */
    @ApiModelProperty(value = "记录创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    
    /**
     * 创建人ID
     */
    @ApiModelProperty(value = "创建人ID")
    private String createUserId;
    
    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createUser;
    
    /**
     * 记录最后更新时间
     */
    @ApiModelProperty(value = "记录最后更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
    
    /**
     * 修改人ID
     */
    @ApiModelProperty(value = "修改人ID")
    private String updateUserId;
    
    /**
     * 修改人
     */
    @ApiModelProperty(value = "修改人")
    private String updateUser;
    
    /**
     * 项目文件列表
     */
    @ApiModelProperty(value = "项目文件列表")
    private List<EnergyWeaponProjectFile> projectFiles;

    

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
    public String getProjectTypeValue() {
        return projectTypeValue;
    }
    public Integer getDevelopPhase() {
        return developPhase;
    }
    public String getDevelopPhaseValue() {
        return developPhaseValue;
    }
    public String getProjectManager() {
        return projectManager;
    }
    public Integer getCountry() {
        return country;
    }
    public String getCountryValue() {
        return countryValue;
    }
    public String getProjectGoal() {
        return projectGoal;
    }
    public Date getProjectTime() {
        return projectTime;
    }
    public Date getCreateTime() {
        return createTime;
    }
    public String getCreateUserId() {
        return createUserId;
    }
    public Date getUpdateTime() {
        return updateTime;
    }
    public String getUpdateUserId() {
        return updateUserId;
    }
    public List<EnergyWeaponProjectFile> getProjectFiles() {
        return projectFiles;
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
    public void setProjectTypeValue(String projectTypeValue) {
        this.projectTypeValue = projectTypeValue;
    }
    public void setDevelopPhase(Integer developPhase) {
        this.developPhase = developPhase;
    }
    public void setDevelopPhaseValue(String developPhaseValue) {
        this.developPhaseValue = developPhaseValue;
    }
    public void setProjectManager(String projectManager) {
        this.projectManager = projectManager;
    }
    public void setCountry(Integer country) {
        this.country = country;
    }
    public void setCountryValue(String countryValue) {
        this.countryValue = countryValue;
    }
    public void setProjectGoal(String projectGoal) {
        this.projectGoal = projectGoal;
    }
    public void setProjectTime(Date projectTime) {
        this.projectTime = projectTime;
    }
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    public void setUpdateUserId(String updateUserId) {
        this.updateUserId = updateUserId;
    }
    public void setProjectFiles(List<EnergyWeaponProjectFile> projectFiles) {
        this.projectFiles = projectFiles;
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
}
