/**
 * @title 定向能项目实体类
 * @description 定向能项目相关实体类，对应数据库中的energy_weapon_project表
 * @author huangyy
 * @date 2024年01月01日
 * @version 1.0
 */
package com.hsfw.dbmodule.entity.wqzf;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

import io.swagger.annotations.ApiModelProperty;

/**
 * 定向能项目实体类
 */
public class EnergyWeaponProject {
    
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date projectTime;

    /**
     * 记录创建时间
     */
    @ApiModelProperty(value = "记录创建时间")
    private Date createTime;
    
    /**
     * 创建人ID
     */
    @ApiModelProperty(value = "创建人ID")
    private Integer createUserId;
    
    /**
     * 创建人
     */
    @ApiModelProperty(value = "创建人")
    private String createUser;
    
    /**
     * 记录最后更新时间
     */
    @ApiModelProperty(value = "记录最后更新时间")
    private Date updateTime;
    
    /**
     * 修改人ID
     */
    @ApiModelProperty(value = "修改人ID")
    private Integer updateUserId;
    
    /**
     * 修改人
     */
    @ApiModelProperty(value = "修改人")
    private String updateUser;
    
    /**
     * 软删除（0-正常，1-删除）
     */
    @ApiModelProperty(value = "软删除（0-正常，1-删除）")
    private Integer deleteFlag;

    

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
    public Date getCreateTime() {
        return createTime;
    }
    public Integer getCreateUserId() {
        return createUserId;
    }
    public Date getUpdateTime() {
        return updateTime;
    }
    public Integer getUpdateUserId() {
        return updateUserId;
    }
    public Integer getDeleteFlag() {
        return deleteFlag;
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
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    public void setCreateUserId(Integer createUserId) {
        this.createUserId = createUserId;
    }
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
    public void setUpdateUserId(Integer updateUserId) {
        this.updateUserId = updateUserId;
    }
    public void setDeleteFlag(Integer deleteFlag) {
        this.deleteFlag = deleteFlag;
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