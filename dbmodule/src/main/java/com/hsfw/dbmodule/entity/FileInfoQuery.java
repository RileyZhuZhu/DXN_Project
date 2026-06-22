package com.hsfw.dbmodule.entity;

import java.io.Serializable;
import java.util.Date;

/**
 * @author 邓康欣
 * @date 20201029
 * @description 文件查询对象，接收前台的查询参数
 * */
public class FileInfoQuery implements Serializable {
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
     * 文件大小下限，单位MB
     */
    private Double minsize;
    /**
     * 文件大小上限，单位MB
     */
    private Double maxsize;

    /**
     * 上传用户id
     */
    private Integer uploadid;

    /**
     * 上传时间，下限
     */
    private Date uploadmintime;
    /**
     * 上传时间，上限
     */
    private Date uploadmaxtime;

    /**
     * 最后修改用户id
     */
    private Integer modifyid;

    /**
     * 最后修改时间,下限
     */
    private Date modifymintime;
    /**
     * 最后修改时间,上限
     */
    private Date modifymaxtime;
    /**
     * 开始页
     */
    private Integer startpage;
    /**
     * 每页条数
     */
    private Integer pagesize;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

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

    public Double getMinsize() {
        return minsize;
    }

    public void setMinsize(Double minsize) {
        this.minsize = minsize;
    }

    public Double getMaxsize() {
        return maxsize;
    }

    public void setMaxsize(Double maxsize) {
        this.maxsize = maxsize;
    }

    public Integer getUploadid() {
        return uploadid;
    }

    public void setUploadid(Integer uploadid) {
        this.uploadid = uploadid;
    }

    public Date getUploadmintime() {
        return uploadmintime;
    }

    public void setUploadmintime(Date uploadmintime) {
        this.uploadmintime = uploadmintime;
    }

    public Date getUploadmaxtime() {
        return uploadmaxtime;
    }

    public void setUploadmaxtime(Date uploadmaxtime) {
        this.uploadmaxtime = uploadmaxtime;
    }

    public Integer getModifyid() {
        return modifyid;
    }

    public void setModifyid(Integer modifyid) {
        this.modifyid = modifyid;
    }

    public Integer getStartpage() {
        return startpage;
    }

    public void setStartpage(Integer startpage) {
        this.startpage = startpage;
    }

    public Integer getPagesize() {
        return pagesize;
    }

    public void setPagesize(Integer pagesize) {
        this.pagesize = pagesize;
    }

    public Date getModifymintime() {
        return modifymintime;
    }

    public void setModifymintime(Date modifymintime) {
        this.modifymintime = modifymintime;
    }

    public Date getModifymaxtime() {
        return modifymaxtime;
    }

    public void setModifymaxtime(Date modifymaxtime) {
        this.modifymaxtime = modifymaxtime;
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