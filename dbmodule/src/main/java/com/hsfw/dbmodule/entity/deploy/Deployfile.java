package com.hsfw.dbmodule.entity.deploy;

import java.util.Date;

public class Deployfile {
    /**
     *
     */
    private Integer id;
    private String guid;

    /**
     *
     */
    private Integer parentdirid;
    private String parentdirguid;

    /**
     *
     */
    private String deployfilename;

    /**
     *
     */
    private String formatversion;

    /**
     *
     */
    private String validfrom;

    /**
     *
     */
    private String validuntil;

    /**
     *
     */
    private String allname;

    /**
     *
     */
    private String comments;

    /**
     *
     */
    private Integer isshow;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }

    public Integer getParentdirid() {
        return parentdirid;
    }

    public void setParentdirid(Integer parentdirid) {
        this.parentdirid = parentdirid;
    }

    public String getParentdirguid() {
        return parentdirguid;
    }

    public void setParentdirguid(String parentdirguid) {
        this.parentdirguid = parentdirguid;
    }

    public String getDeployfilename() {
        return deployfilename;
    }

    public void setDeployfilename(String deployfilename) {
        this.deployfilename = deployfilename;
    }

    public String getFormatversion() {
        return formatversion;
    }

    public void setFormatversion(String formatversion) {
        this.formatversion = formatversion;
    }

    public String getValidfrom() {
        return validfrom;
    }

    public void setValidfrom(String validfrom) {
        this.validfrom = validfrom;
    }

    public String getValiduntil() {
        return validuntil;
    }

    public void setValiduntil(String validuntil) {
        this.validuntil = validuntil;
    }

    public String getAllname() {
        return allname;
    }

    public void setAllname(String allname) {
        this.allname = allname;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public Integer getIsshow() {
        return isshow;
    }

    public void setIsshow(Integer isshow) {
        this.isshow = isshow;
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
