/**
 * @title 定向能项目文件实体类
 * @description 定向能项目文件信息实体
 * @author huangyy
 * @date 2026年1月04日
 * @version 1.0
 */
package com.hsfw.dbmodule.entity.wqzf;

import java.io.Serializable;
import java.util.Date;

import org.springframework.web.multipart.MultipartFile;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 定向能项目文件实体类
 */
@ApiModel(description = "定向能项目文件信息")
public class EnergyWeaponProjectFile implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 主键ID
     */
    @ApiModelProperty(value = "主键ID")
    private Integer id;
    
    /**
     * 文件名
     */
    @ApiModelProperty(value = "文件名")
    private String fileName;
    
    /**
     * 文件类型
     */
    @ApiModelProperty(value = "文件类型")
    private String type;
    
    /**
     * 文件路径
     */
    @ApiModelProperty(value = "文件路径")
    private String fileUrl;
    
    /**
     * 项目ID
     */
    @ApiModelProperty(value = "项目ID")
    private Integer projectId;
    
    /**
     * 上传人ID
     */
    @ApiModelProperty(value = "上传人ID")
    private String createUser;
    
    /**
     * 上传时间
     */
    @ApiModelProperty(value = "上传时间")
    private Date createTime;
    
    /**
     * 文件大小（字节）
     */
    @ApiModelProperty(value = "文件大小（字节）")
    private Double fileSize;

    /** 
     * 原始文件
     */
    @ApiModelProperty(value = "原始文件")
    private MultipartFile file;

    @Override
    public String toString() {
        return "EnergyWeaponProjectFile{" +
                "id=" + id +
                ", fileName='" + fileName + '\'' +
                ", type='" + type + '\'' +
                ", fileUrl='" + fileUrl + '\'' +
                ", projectId=" + projectId +
                ", createUser='" + createUser + '\'' +
                ", createTime=" + createTime +
                ", fileSize=" + fileSize +
                '}';
    }

    public long getSerialVersionUID() {
        return serialVersionUID;
    }
    public Integer getId() {
        return id;
    }
    public String getFileName() {
        return fileName;
    }
    public String getType() {
        return type;
    }
    public String getFileUrl() {
        return fileUrl;
    }
    public Integer getProjectId() {
        return projectId;
    }
    public String getCreateUser() {
        return createUser;
    }
    public Date getCreateTime() {
        return createTime;
    }
    public Double getFileSize() {
        return fileSize;
    }
    public void setSerialVersionUID(long serialVersionUID) {
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }
    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }
    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    public void setFileSize(Double fileSize) {
        this.fileSize = fileSize;
    }





    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}