package com.hsfw.dbmodule.entity.base;


import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class DatasatelliteorbitsDO {
    private Integer id;

    private Integer orbitnumber;

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date launchdate;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date commissioningdate;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date decommissioningdate;
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date deorbitingdate;

    private Double satellitenumber;

    private Double epochyear;

    private Double epochday;

    private Double bstar;

    private Double elementnumber;

    private Double inclination;

    private Double rightascensionoftheascendingnode;

    private Double eccentricity;

    private Double argumentofperigee;

    private Double meananomaly;

    private Double meanmotion;

    private Double revolutionnumberatepoch;

    private Double perigee;

    private Double apogee;

    private Double orbitalperiod;

    private Integer plane;

    private Boolean operational;

    private String guid;

    private Integer componentnumber;

    private String missonid;

    private String missonname;

    private String internationaldesignator1;

    private String internationaldesignator2;

    private String internationaldesignator3;

    private String firsttimederivativeofthemeanmotiondividedbytwo;

    private String secondtimederivativeofthemeanmotiondividedbysix;

    private String comments;

    private String tle;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    private String remark;

    private String internationalnumber;

    private String satellitecode;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getOrbitnumber() {
        return orbitnumber;
    }

    public void setOrbitnumber(Integer orbitnumber) {
        this.orbitnumber = orbitnumber;
    }

    public Date getLaunchdate() {
        return launchdate;
    }

    public void setLaunchdate(Date launchdate) {
        this.launchdate = launchdate;
    }

    public Date getCommissioningdate() {
        return commissioningdate;
    }

    public void setCommissioningdate(Date commissioningdate) {
        this.commissioningdate = commissioningdate;
    }

    public Date getDecommissioningdate() {
        return decommissioningdate;
    }

    public void setDecommissioningdate(Date decommissioningdate) {
        this.decommissioningdate = decommissioningdate;
    }

    public Date getDeorbitingdate() {
        return deorbitingdate;
    }

    public void setDeorbitingdate(Date deorbitingdate) {
        this.deorbitingdate = deorbitingdate;
    }

    public Double getSatellitenumber() {
        return satellitenumber;
    }

    public void setSatellitenumber(Double satellitenumber) {
        this.satellitenumber = satellitenumber;
    }

    public Double getEpochyear() {
        return epochyear;
    }

    public void setEpochyear(Double epochyear) {
        this.epochyear = epochyear;
    }

    public Double getEpochday() {
        return epochday;
    }

    public void setEpochday(Double epochday) {
        this.epochday = epochday;
    }

    public Double getBstar() {
        return bstar;
    }

    public void setBstar(Double bstar) {
        this.bstar = bstar;
    }

    public Double getElementnumber() {
        return elementnumber;
    }

    public void setElementnumber(Double elementnumber) {
        this.elementnumber = elementnumber;
    }

    public Double getInclination() {
        return inclination;
    }

    public void setInclination(Double inclination) {
        this.inclination = inclination;
    }

    public Double getRightascensionoftheascendingnode() {
        return rightascensionoftheascendingnode;
    }

    public void setRightascensionoftheascendingnode(Double rightascensionoftheascendingnode) {
        this.rightascensionoftheascendingnode = rightascensionoftheascendingnode;
    }

    public Double getEccentricity() {
        return eccentricity;
    }

    public void setEccentricity(Double eccentricity) {
        this.eccentricity = eccentricity;
    }

    public Double getArgumentofperigee() {
        return argumentofperigee;
    }

    public void setArgumentofperigee(Double argumentofperigee) {
        this.argumentofperigee = argumentofperigee;
    }

    public Double getMeananomaly() {
        return meananomaly;
    }

    public void setMeananomaly(Double meananomaly) {
        this.meananomaly = meananomaly;
    }

    public Double getMeanmotion() {
        return meanmotion;
    }

    public void setMeanmotion(Double meanmotion) {
        this.meanmotion = meanmotion;
    }

    public Double getRevolutionnumberatepoch() {
        return revolutionnumberatepoch;
    }

    public void setRevolutionnumberatepoch(Double revolutionnumberatepoch) {
        this.revolutionnumberatepoch = revolutionnumberatepoch;
    }

    public Double getPerigee() {
        return perigee;
    }

    public void setPerigee(Double perigee) {
        this.perigee = perigee;
    }

    public Double getApogee() {
        return apogee;
    }

    public void setApogee(Double apogee) {
        this.apogee = apogee;
    }

    public Double getOrbitalperiod() {
        return orbitalperiod;
    }

    public void setOrbitalperiod(Double orbitalperiod) {
        this.orbitalperiod = orbitalperiod;
    }

    public Integer getPlane() {
        return plane;
    }

    public void setPlane(Integer plane) {
        this.plane = plane;
    }

    public Boolean getOperational() {
        return operational;
    }

    public void setOperational(Boolean operational) {
        this.operational = operational;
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

    public String getMissonid() {
        return missonid;
    }

    public void setMissonid(String missonid) {
        this.missonid = missonid == null ? null : missonid.trim();
    }

    public String getMissonname() {
        return missonname;
    }

    public void setMissonname(String missonname) {
        this.missonname = missonname == null ? null : missonname.trim();
    }

    public String getInternationaldesignator1() {
        return internationaldesignator1;
    }

    public void setInternationaldesignator1(String internationaldesignator1) {
        this.internationaldesignator1 = internationaldesignator1 == null ? null : internationaldesignator1.trim();
    }

    public String getInternationaldesignator2() {
        return internationaldesignator2;
    }

    public void setInternationaldesignator2(String internationaldesignator2) {
        this.internationaldesignator2 = internationaldesignator2 == null ? null : internationaldesignator2.trim();
    }

    public String getInternationaldesignator3() {
        return internationaldesignator3;
    }

    public void setInternationaldesignator3(String internationaldesignator3) {
        this.internationaldesignator3 = internationaldesignator3 == null ? null : internationaldesignator3.trim();
    }

    public String getFirsttimederivativeofthemeanmotiondividedbytwo() {
        return firsttimederivativeofthemeanmotiondividedbytwo;
    }

    public void setFirsttimederivativeofthemeanmotiondividedbytwo(String firsttimederivativeofthemeanmotiondividedbytwo) {
        this.firsttimederivativeofthemeanmotiondividedbytwo = firsttimederivativeofthemeanmotiondividedbytwo == null ? null : firsttimederivativeofthemeanmotiondividedbytwo.trim();
    }

    public String getSecondtimederivativeofthemeanmotiondividedbysix() {
        return secondtimederivativeofthemeanmotiondividedbysix;
    }

    public void setSecondtimederivativeofthemeanmotiondividedbysix(String secondtimederivativeofthemeanmotiondividedbysix) {
        this.secondtimederivativeofthemeanmotiondividedbysix = secondtimederivativeofthemeanmotiondividedbysix == null ? null : secondtimederivativeofthemeanmotiondividedbysix.trim();
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments == null ? null : comments.trim();
    }

    public String getTle() {
        return tle;
    }

    public void setTle(String tle) {
        this.tle = tle == null ? null : tle.trim();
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

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getInternationalnumber() {
        return internationalnumber;
    }

    public void setInternationalnumber(String internationalnumber) {
        this.internationalnumber = internationalnumber;
    }

    public String getSatellitecode() {
        return satellitecode;
    }

    public void setSatellitecode(String satellitecode) {
        this.satellitecode = satellitecode;
    }

    public Boolean isOperational() {
        return operational;
    }
}