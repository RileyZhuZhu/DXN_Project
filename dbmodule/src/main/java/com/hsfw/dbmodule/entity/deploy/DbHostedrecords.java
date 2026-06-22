package com.hsfw.dbmodule.entity.deploy;

import java.util.Date;

public class DbHostedrecords {

    /**
     *
     */
    private Integer id;
    private String guid;
    /**
     *
     */
    private String member_dbid;

    /**
     *
     */
    private String member_dbguid;
    private String member_guid;

    /**
     *
     */
    private String membertype;

    /**
     *
     */
    private String membername;

    /**
     *
     */
    private String parentgroupname;

    /**
     *
     */
    private String longitude;

    /**
     *
     */
    private String latitude;

    /**
     *
     */
    private String altitude;

    /**
     *
     */
    private String loadoutid;
    private String loadoutGuid;
    /**
     *
     */
    private String orientation;

    /**
     *
     */
    private Integer parentid;
    private String parentguid;

    /**
     *
     */
    private Integer isshow;

    /**
     *
     */
    private Integer parentgroupid;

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

    public String getMember_dbid() {
        return member_dbid;
    }

    public void setMember_dbid(String member_dbid) {
        this.member_dbid = member_dbid;
    }

    public String getMember_dbguid() {
        return member_dbguid;
    }

    public void setMember_dbguid(String member_dbguid) {
        this.member_dbguid = member_dbguid;
    }

    public String getMember_guid() {
        return member_guid;
    }

    public void setMember_guid(String member_guid) {
        this.member_guid = member_guid;
    }

    public String getMembertype() {
        return membertype;
    }

    public void setMembertype(String membertype) {
        this.membertype = membertype;
    }

    public String getMembername() {
        return membername;
    }

    public void setMembername(String membername) {
        this.membername = membername;
    }

    public String getParentgroupname() {
        return parentgroupname;
    }

    public void setParentgroupname(String parentgroupname) {
        this.parentgroupname = parentgroupname;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getAltitude() {
        return altitude;
    }

    public void setAltitude(String altitude) {
        this.altitude = altitude;
    }

    public String getLoadoutid() {
        return loadoutid;
    }

    public void setLoadoutid(String loadoutid) {
        this.loadoutid = loadoutid;
    }

    public String getLoadoutGuid() {
        return loadoutGuid;
    }

    public void setLoadoutGuid(String loadoutGuid) {
        this.loadoutGuid = loadoutGuid;
    }

    public String getOrientation() {
        return orientation;
    }

    public void setOrientation(String orientation) {
        this.orientation = orientation;
    }

    public Integer getParentid() {
        return parentid;
    }

    public void setParentid(Integer parentid) {
        this.parentid = parentid;
    }

    public String getParentguid() {
        return parentguid;
    }

    public void setParentguid(String parentguid) {
        this.parentguid = parentguid;
    }

    public Integer getIsshow() {
        return isshow;
    }

    public void setIsshow(Integer isshow) {
        this.isshow = isshow;
    }

    public Integer getParentgroupid() {
        return parentgroupid;
    }

    public void setParentgroupid(Integer parentgroupid) {
        this.parentgroupid = parentgroupid;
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
