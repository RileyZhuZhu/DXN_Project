package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class MountComponentDO {
    private Integer id;

    private String guid;

    private Integer componentnumber;

    private Integer componentid;

    private String componentguid;

    private Boolean sb1;

    private Boolean sb2;

    private Boolean smf1;

    private Boolean smf2;

    private Boolean sma1;

    private Boolean sma2;

    private Boolean ss1;

    private Boolean ss2;

    private Boolean pb1;

    private Boolean pb2;

    private Boolean pmf1;

    private Boolean pmf2;

    private Boolean pma1;

    private Boolean pma2;

    private Boolean ps1;

    private Boolean ps2;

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
        this.guid = guid == null ? null : guid.trim();
    }

    public Integer getComponentnumber() {
        return componentnumber;
    }

    public void setComponentnumber(Integer componentnumber) {
        this.componentnumber = componentnumber;
    }

    public Integer getComponentid() {
        return componentid;
    }

    public void setComponentid(Integer componentid) {
        this.componentid = componentid;
    }

    public String getComponentguid() {
        return componentguid;
    }

    public void setComponentguid(String componentguid) {
        this.componentguid = componentguid == null ? null : componentguid.trim();
    }

    public Boolean getSb1() {
        return sb1;
    }

    public void setSb1(Boolean sb1) {
        this.sb1 = sb1;
    }

    public Boolean getSb2() {
        return sb2;
    }

    public void setSb2(Boolean sb2) {
        this.sb2 = sb2;
    }

    public Boolean getSmf1() {
        return smf1;
    }

    public void setSmf1(Boolean smf1) {
        this.smf1 = smf1;
    }

    public Boolean getSmf2() {
        return smf2;
    }

    public void setSmf2(Boolean smf2) {
        this.smf2 = smf2;
    }

    public Boolean getSma1() {
        return sma1;
    }

    public void setSma1(Boolean sma1) {
        this.sma1 = sma1;
    }

    public Boolean getSma2() {
        return sma2;
    }

    public void setSma2(Boolean sma2) {
        this.sma2 = sma2;
    }

    public Boolean getSs1() {
        return ss1;
    }

    public void setSs1(Boolean ss1) {
        this.ss1 = ss1;
    }

    public Boolean getSs2() {
        return ss2;
    }

    public void setSs2(Boolean ss2) {
        this.ss2 = ss2;
    }

    public Boolean getPb1() {
        return pb1;
    }

    public void setPb1(Boolean pb1) {
        this.pb1 = pb1;
    }

    public Boolean getPb2() {
        return pb2;
    }

    public void setPb2(Boolean pb2) {
        this.pb2 = pb2;
    }

    public Boolean getPmf1() {
        return pmf1;
    }

    public void setPmf1(Boolean pmf1) {
        this.pmf1 = pmf1;
    }

    public Boolean getPmf2() {
        return pmf2;
    }

    public void setPmf2(Boolean pmf2) {
        this.pmf2 = pmf2;
    }

    public Boolean getPma1() {
        return pma1;
    }

    public void setPma1(Boolean pma1) {
        this.pma1 = pma1;
    }

    public Boolean getPma2() {
        return pma2;
    }

    public void setPma2(Boolean pma2) {
        this.pma2 = pma2;
    }

    public Boolean getPs1() {
        return ps1;
    }

    public void setPs1(Boolean ps1) {
        this.ps1 = ps1;
    }

    public Boolean getPs2() {
        return ps2;
    }

    public void setPs2(Boolean ps2) {
        this.ps2 = ps2;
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

    public Boolean isPs2() {
        return ps2;
    }

    public Boolean isPs1() {
        return ps1;
    }

    public Boolean isPma2() {
        return pma2;
    }

    public Boolean isPma1() {
        return pma1;
    }

    public Boolean isPmf2() {
        return pmf2;
    }

    public Boolean isPmf1() {
        return pmf1;
    }

    public Boolean isPb2() {
        return pb2;
    }

    public Boolean isPb1() {
        return pb1;
    }

    public Boolean isSs2() {
        return ss2;
    }

    public Boolean isSs1() {
        return ss1;
    }

    public Boolean isSma2() {
        return sma2;
    }

    public Boolean isSma1() {
        return sma1;
    }

    public Boolean isSmf2() {
        return smf2;
    }

    public Boolean isSmf1() {
        return smf1;
    }

    public Boolean isSb2() {
        return sb2;
    }

    public Boolean isSb1() {
        return sb1;
    }
}