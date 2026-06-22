package com.hsfw.dbmodule.entity.base;

import java.util.Date;

public class SensorComponentDO {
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

    private Boolean sb1max;

    private Boolean sb2max;

    private Boolean smf1max;

    private Boolean smf2max;

    private Boolean sma1max;

    private Boolean sma2max;

    private Boolean ss1max;

    private Boolean ss2max;

    private Boolean pb1max;

    private Boolean pb2max;

    private Boolean pmf1max;

    private Boolean pmf2max;

    private Boolean pma1max;

    private Boolean pma2max;

    private Boolean ps1max;

    private Boolean ps2max;

    private Boolean dpa1;

    private Boolean dpa2;

    private Boolean dpa3;

    private Boolean dpa4;

    private Boolean dpa5;

    private Boolean dpa6;

    private Boolean dpa7;

    private Boolean dpa8;

    private Boolean tpa1;

    private Boolean tpa2;

    private Boolean tpa3;

    private Boolean tpa4;

    private Boolean tpa5;

    private Boolean tpa6;

    private Boolean tpa7;

    private Boolean tpa8;
    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    private Double stealthTarget;

    private Double smallReflectingTarget;

    private Double mediumReflectingTarget;

    private Double largeReflectingTarget;

    private String detectAzimuthAngle;

    private String detectPitchAngle;

    private int detectAzimuthAngleMin;

    private int detectAzimuthAngleMax;

    private int detectPitchAngleMin;

    private int detectPitchAngleMax;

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

    public Boolean getSb1max() {
        return sb1max;
    }

    public void setSb1max(Boolean sb1max) {
        this.sb1max = sb1max;
    }

    public Boolean getSb2max() {
        return sb2max;
    }

    public void setSb2max(Boolean sb2max) {
        this.sb2max = sb2max;
    }

    public Boolean getSmf1max() {
        return smf1max;
    }

    public void setSmf1max(Boolean smf1max) {
        this.smf1max = smf1max;
    }

    public Boolean getSmf2max() {
        return smf2max;
    }

    public void setSmf2max(Boolean smf2max) {
        this.smf2max = smf2max;
    }

    public Boolean getSma1max() {
        return sma1max;
    }

    public void setSma1max(Boolean sma1max) {
        this.sma1max = sma1max;
    }

    public Boolean getSma2max() {
        return sma2max;
    }

    public void setSma2max(Boolean sma2max) {
        this.sma2max = sma2max;
    }

    public Boolean getSs1max() {
        return ss1max;
    }

    public void setSs1max(Boolean ss1max) {
        this.ss1max = ss1max;
    }

    public Boolean getSs2max() {
        return ss2max;
    }

    public void setSs2max(Boolean ss2max) {
        this.ss2max = ss2max;
    }

    public Boolean getPb1max() {
        return pb1max;
    }

    public void setPb1max(Boolean pb1max) {
        this.pb1max = pb1max;
    }

    public Boolean getPb2max() {
        return pb2max;
    }

    public void setPb2max(Boolean pb2max) {
        this.pb2max = pb2max;
    }

    public Boolean getPmf1max() {
        return pmf1max;
    }

    public void setPmf1max(Boolean pmf1max) {
        this.pmf1max = pmf1max;
    }

    public Boolean getPmf2max() {
        return pmf2max;
    }

    public void setPmf2max(Boolean pmf2max) {
        this.pmf2max = pmf2max;
    }

    public Boolean getPma1max() {
        return pma1max;
    }

    public void setPma1max(Boolean pma1max) {
        this.pma1max = pma1max;
    }

    public Boolean getPma2max() {
        return pma2max;
    }

    public void setPma2max(Boolean pma2max) {
        this.pma2max = pma2max;
    }

    public Boolean getPs1max() {
        return ps1max;
    }

    public void setPs1max(Boolean ps1max) {
        this.ps1max = ps1max;
    }

    public Boolean getPs2max() {
        return ps2max;
    }

    public void setPs2max(Boolean ps2max) {
        this.ps2max = ps2max;
    }

    public Boolean getDpa1() {
        return dpa1;
    }

    public void setDpa1(Boolean dpa1) {
        this.dpa1 = dpa1;
    }

    public Boolean getDpa2() {
        return dpa2;
    }

    public void setDpa2(Boolean dpa2) {
        this.dpa2 = dpa2;
    }

    public Boolean getDpa3() {
        return dpa3;
    }

    public void setDpa3(Boolean dpa3) {
        this.dpa3 = dpa3;
    }

    public Boolean getDpa4() {
        return dpa4;
    }

    public void setDpa4(Boolean dpa4) {
        this.dpa4 = dpa4;
    }

    public Boolean getDpa5() {
        return dpa5;
    }

    public void setDpa5(Boolean dpa5) {
        this.dpa5 = dpa5;
    }

    public Boolean getDpa6() {
        return dpa6;
    }

    public void setDpa6(Boolean dpa6) {
        this.dpa6 = dpa6;
    }

    public Boolean getDpa7() {
        return dpa7;
    }

    public void setDpa7(Boolean dpa7) {
        this.dpa7 = dpa7;
    }

    public Boolean getDpa8() {
        return dpa8;
    }

    public void setDpa8(Boolean dpa8) {
        this.dpa8 = dpa8;
    }

    public Boolean getTpa1() {
        return tpa1;
    }

    public void setTpa1(Boolean tpa1) {
        this.tpa1 = tpa1;
    }

    public Boolean getTpa2() {
        return tpa2;
    }

    public void setTpa2(Boolean tpa2) {
        this.tpa2 = tpa2;
    }

    public Boolean getTpa3() {
        return tpa3;
    }

    public void setTpa3(Boolean tpa3) {
        this.tpa3 = tpa3;
    }

    public Boolean getTpa4() {
        return tpa4;
    }

    public void setTpa4(Boolean tpa4) {
        this.tpa4 = tpa4;
    }

    public Boolean getTpa5() {
        return tpa5;
    }

    public void setTpa5(Boolean tpa5) {
        this.tpa5 = tpa5;
    }

    public Boolean getTpa6() {
        return tpa6;
    }

    public void setTpa6(Boolean tpa6) {
        this.tpa6 = tpa6;
    }

    public Boolean getTpa7() {
        return tpa7;
    }

    public void setTpa7(Boolean tpa7) {
        this.tpa7 = tpa7;
    }

    public Boolean getTpa8() {
        return tpa8;
    }

    public void setTpa8(Boolean tpa8) {
        this.tpa8 = tpa8;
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

    public Double getStealthTarget() {
        return stealthTarget;
    }

    public void setStealthTarget(Double stealthTarget) {
        this.stealthTarget = stealthTarget;
    }

    public Double getSmallReflectingTarget() {
        return smallReflectingTarget;
    }

    public void setSmallReflectingTarget(Double smallReflectingTarget) {
        this.smallReflectingTarget = smallReflectingTarget;
    }

    public Double getMediumReflectingTarget() {
        return mediumReflectingTarget;
    }

    public void setMediumReflectingTarget(Double mediumReflectingTarget) {
        this.mediumReflectingTarget = mediumReflectingTarget;
    }

    public Double getLargeReflectingTarget() {
        return largeReflectingTarget;
    }

    public void setLargeReflectingTarget(Double largeReflectingTarget) {
        this.largeReflectingTarget = largeReflectingTarget;
    }

    public String getDetectAzimuthAngle() {
        return detectAzimuthAngle;
    }

    public void setDetectAzimuthAngle(String detectAzimuthAngle) {
        this.detectAzimuthAngle = detectAzimuthAngle;
    }

    public String getDetectPitchAngle() {
        return detectPitchAngle;
    }

    public void setDetectPitchAngle(String detectPitchAngle) {
        this.detectPitchAngle = detectPitchAngle;
    }

    public int getDetectAzimuthAngleMin() {
        return detectAzimuthAngleMin;
    }

    public void setDetectAzimuthAngleMin(int detectAzimuthAngleMin) {
        this.detectAzimuthAngleMin = detectAzimuthAngleMin;
    }

    public int getDetectAzimuthAngleMax() {
        return detectAzimuthAngleMax;
    }

    public void setDetectAzimuthAngleMax(int detectAzimuthAngleMax) {
        this.detectAzimuthAngleMax = detectAzimuthAngleMax;
    }

    public int getDetectPitchAngleMin() {
        return detectPitchAngleMin;
    }

    public void setDetectPitchAngleMin(int detectPitchAngleMin) {
        this.detectPitchAngleMin = detectPitchAngleMin;
    }

    public int getDetectPitchAngleMax() {
        return detectPitchAngleMax;
    }

    public void setDetectPitchAngleMax(int detectPitchAngleMax) {
        this.detectPitchAngleMax = detectPitchAngleMax;
    }

    public Boolean isTpa8() {
        return tpa8;
    }

    public Boolean isTpa7() {
        return tpa7;
    }

    public Boolean isTpa6() {
        return tpa6;
    }

    public Boolean isTpa5() {
        return tpa5;
    }

    public Boolean isTpa4() {
        return tpa4;
    }

    public Boolean isTpa3() {
        return tpa3;
    }

    public Boolean isTpa2() {
        return tpa2;
    }

    public Boolean isTpa1() {
        return tpa1;
    }

    public Boolean isDpa8() {
        return dpa8;
    }

    public Boolean isDpa7() {
        return dpa7;
    }

    public Boolean isDpa6() {
        return dpa6;
    }

    public Boolean isDpa5() {
        return dpa5;
    }

    public Boolean isDpa4() {
        return dpa4;
    }

    public Boolean isDpa3() {
        return dpa3;
    }

    public Boolean isDpa2() {
        return dpa2;
    }

    public Boolean isDpa1() {
        return dpa1;
    }

    public Boolean isPs2max() {
        return ps2max;
    }

    public Boolean isPs1max() {
        return ps1max;
    }

    public Boolean isPma2max() {
        return pma2max;
    }

    public Boolean isPma1max() {
        return pma1max;
    }

    public Boolean isPmf2max() {
        return pmf2max;
    }

    public Boolean isPmf1max() {
        return pmf1max;
    }

    public Boolean isPb2max() {
        return pb2max;
    }

    public Boolean isPb1max() {
        return pb1max;
    }

    public Boolean isSs2max() {
        return ss2max;
    }

    public Boolean isSs1max() {
        return ss1max;
    }

    public Boolean isSma2max() {
        return sma2max;
    }

    public Boolean isSma1max() {
        return sma1max;
    }

    public Boolean isSmf2max() {
        return smf2max;
    }

    public Boolean isSmf1max() {
        return smf1max;
    }

    public Boolean isSb2max() {
        return sb2max;
    }

    public Boolean isSb1max() {
        return sb1max;
    }

    public Boolean isSb1() {
        return sb1;
    }

    public Boolean isSb2() {
        return sb2;
    }

    public Boolean isSmf1() {
        return smf1;
    }

    public Boolean isSmf2() {
        return smf2;
    }

    public Boolean isSma1() {
        return sma1;
    }

    public Boolean isSma2() {
        return sma2;
    }

    public Boolean isSs1() {
        return ss1;
    }

    public Boolean isSs2() {
        return ss2;
    }

    public Boolean isPb1() {
        return pb1;
    }

    public Boolean isPb2() {
        return pb2;
    }

    public Boolean isPmf1() {
        return pmf1;
    }

    public Boolean isPmf2() {
        return pmf2;
    }

    public Boolean isPma1() {
        return pma1;
    }

    public Boolean isPma2() {
        return pma2;
    }

    public Boolean isPs1() {
        return ps1;
    }

    public Boolean isPs2() {
        return ps2;
    }
}