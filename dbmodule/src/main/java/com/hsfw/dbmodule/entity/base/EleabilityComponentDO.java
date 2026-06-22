package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class EleabilityComponentDO {
    private String guid;

    private Integer id;

    private Double directionaccuracy;

    private Double positionaccuracy;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid == null ? null : guid.trim();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getDirectionaccuracy() {
        return directionaccuracy;
    }

    public void setDirectionaccuracy(Double directionaccuracy) {
        this.directionaccuracy = directionaccuracy;
    }

    public Double getPositionaccuracy() {
        return positionaccuracy;
    }

    public void setPositionaccuracy(Double positionaccuracy) {
        this.positionaccuracy = positionaccuracy;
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