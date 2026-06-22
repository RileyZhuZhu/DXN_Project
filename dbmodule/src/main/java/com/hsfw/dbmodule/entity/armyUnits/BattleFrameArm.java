package com.hsfw.dbmodule.entity.armyUnits;

import java.util.Date;

public class BattleFrameArm {
    private Integer id;
    private String guid;
    private String armName;
    private Integer parentId;
    private String parentGuid;
    private Integer armCount;
    private String armType;
    private Integer armId;
    private String armGuid;
    private Integer loadoutId;
    private String loadoutGuid;
    private String path;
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

    public String getArmName() {
        return armName;
    }

    public void setArmName(String armName) {
        this.armName = armName;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public String getParentGuid() {
        return parentGuid;
    }

    public void setParentGuid(String parentGuid) {
        this.parentGuid = parentGuid;
    }

    public Integer getArmCount() {
        return armCount;
    }

    public void setArmCount(Integer armCount) {
        this.armCount = armCount;
    }

    public String getArmType() {
        return armType;
    }

    public void setArmType(String armType) {
        this.armType = armType;
    }

    public Integer getArmId() {
        return armId;
    }

    public void setArmId(Integer armId) {
        this.armId = armId;
    }

    public String getArmGuid() {
        return armGuid;
    }

    public void setArmGuid(String armGuid) {
        this.armGuid = armGuid;
    }

    public Integer getLoadoutId() {
        return loadoutId;
    }

    public void setLoadoutId(Integer loadoutId) {
        this.loadoutId = loadoutId;
    }

    public String getLoadoutGuid() {
        return loadoutGuid;
    }

    public void setLoadoutGuid(String loadoutGuid) {
        this.loadoutGuid = loadoutGuid;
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
}
