package com.hsfw.dbmodule.entity;


import java.util.Date;

public class ScenarioSearchParam {
    // 想定编号
    Integer scenarioid;
    //想定提交人账户
    Integer userid;
    //想定名称
    String scenarioname;
    //想定类型 想定类别
    String scenariotypeid;
    //想定创建时间
    Date createtime;
    //想定作者
    String author;
    //想定状态
    String scenariostateid;
    //想定是否支持ai
    Boolean supportai;
    //想定推演方
    String actorcountry;
    //想定推演时间  持续时间
    String runtimeid;
    //想定规模
    String scenscaleid;
    //想定年代
    String scenyearid;
    //想定作战区域
    String wararea;
    //想定作战类型  作战样式
    String wartypeid;
    //想定数据来源
    String scensourceid;
    //最后修改时间
    Date modifytime;
    // 最后修改用户
    Integer modifyuserid;
    //是否是体系实验设计
    Integer flag;

    /**
     * 文档数据在mongodb中的编号
     */
    private String gridfsid;

    private  String createUser;

    private  String updateUser;

    private Date createDate;

    private Date updateDate;

    public Integer getScenarioid() {
        return scenarioid;
    }

    public void setScenarioid(Integer scenarioid) {
        this.scenarioid = scenarioid;
    }

    public Integer getUserid() {
        return userid;
    }

    public void setUserid(Integer userid) {
        this.userid = userid;
    }

    public String getScenarioname() {
        return scenarioname;
    }

    public void setScenarioname(String scenarioname) {
        this.scenarioname = scenarioname;
    }

    public String getScenariotypeid() {
        return scenariotypeid;
    }

    public void setScenariotypeid(String scenariotypeid) {
        this.scenariotypeid = scenariotypeid;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getScenariostateid() {
        return scenariostateid;
    }

    public void setScenariostateid(String scenariostateid) {
        this.scenariostateid = scenariostateid;
    }

    public Boolean getSupportai() {
        return supportai;
    }

    public void setSupportai(Boolean supportai) {
        this.supportai = supportai;
    }

    public String getActorcountry() {
        return actorcountry;
    }

    public void setActorcountry(String actorcountry) {
        this.actorcountry = actorcountry;
    }

    public String getRuntimeid() {
        return runtimeid;
    }

    public void setRuntimeid(String runtimeid) {
        this.runtimeid = runtimeid;
    }

    public String getScenscaleid() {
        return scenscaleid;
    }

    public void setScenscaleid(String scenscaleid) {
        this.scenscaleid = scenscaleid;
    }

    public String getScenyearid() {
        return scenyearid;
    }

    public void setScenyearid(String scenyearid) {
        this.scenyearid = scenyearid;
    }

    public String getWararea() {
        return wararea;
    }

    public void setWararea(String wararea) {
        this.wararea = wararea;
    }

    public String getWartypeid() {
        return wartypeid;
    }

    public void setWartypeid(String wartypeid) {
        this.wartypeid = wartypeid;
    }

    public String getScensourceid() {
        return scensourceid;
    }

    public void setScensourceid(String scensourceid) {
        this.scensourceid = scensourceid;
    }

    public Date getModifytime() {
        return modifytime;
    }

    public void setModifytime(Date modifytime) {
        this.modifytime = modifytime;
    }

    public Integer getModifyuserid() {
        return modifyuserid;
    }

    public void setModifyuserid(Integer modifyuserid) {
        this.modifyuserid = modifyuserid;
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

    public Integer getFlag() {
        return flag;
    }

    public void setFlag(Integer flag) {
        this.flag = flag;
    }

    public String getGridfsid() {
        return gridfsid;
    }

    public void setGridfsid(String gridfsid) {
        this.gridfsid = gridfsid;
    }
}
