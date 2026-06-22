package com.hsfw.dbmodule.entity;

import java.io.Serializable;
import java.util.Date;

/**
 * file_info
 * @author 
 */
public class FileInfoDO implements Serializable {
    private Integer id;

    /**
     * 文件名称
     */
    private String name;

    /**
     * 文件格式
     */
    private String format;

    /**
     * 文件类别
     */
    private String category;

    /**
     * 文件来源
     */
    private String source;

    /**
     * 文件大小，单位MB
     */
    private Double size;

    /**
     * 上传用户id
     */
    private Integer uploadId;

    /**
     * 上传时间
     */
    private Date uploadTime;

    /**
     * 最后修改用户id
     */
    private Integer modifyId;

    /**
     * 最后修改时间
     */
    private Date modifyTime;

    /**
     * 文件数据
     */
    private byte[] content;

    /**
     * 文档数据在mongodb中的编号
     */
    private String gridfsid;

    private String path;
    /**
     * 文件返回头类型
     * */
    private String contentType;
    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;
    /**
     * 文件路径
     * */
    private String filePath;

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    private static final long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Double getSize() {
        return size;
    }

    public void setSize(Double size) {
        this.size = size;
    }

    public Integer getUploadId() {
        return uploadId;
    }

    public void setUploadId(Integer uploadId) {
        this.uploadId = uploadId;
    }

    public Date getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(Date uploadTime) {
        this.uploadTime = uploadTime;
    }

    public Integer getModifyId() {
        return modifyId;
    }

    public void setModifyId(Integer modifyId) {
        this.modifyId = modifyId;
    }

    public Date getModifyTime() {
        return modifyTime;
    }

    public void setModifyTime(Date modifyTime) {
        this.modifyTime = modifyTime;
    }

    public String getGridfsid() {
        return gridfsid;
    }

    public void setGridfsid(String gridfsid) {
        this.gridfsid = gridfsid;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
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

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public byte[] getContent() {
        return content;
    }

    public void setContent(byte[] content) {
        this.content = content;
    }
}