package com.hsfw.dbmodule.entity;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Created by RAZR on 10:36 2018/12/4.
 */
public class UserDetail implements UserDetails {
    private Integer id;
    //账号
    private String account;
    //密码
    private String pwd;
    //用户名
    private String userName;
    //邮箱
    //private String email;
    //注册时间
    private Timestamp registerTime;
    //用户权限
    private int userJurisdiction;
    //禁言状态
    private int forbiddenSpeechState;
    private String img;
    private String birthday;
    //性别0:保密1:男2:女
    private String sex;
    private String mobile;
    private String qianming;
    private String lastlogintime;
    private String zhuceip;
    private String loginip;
    private String flag;
    private int jifen;
    private int onlinetime;
    private String cookieid;
    //用户类型
    private int type;
    //权限信息
    private Role role;
    //账号类型，1-未来指挥官
    private String accountType;
    private Integer sign;
    //是否开启私有化
    private int isOpen;
    private String roleId;

    private Integer domainProficiency;

    public UserDetail(Integer id, String account, String pwd, String userName, Role role) {
        this.id = id;
        this.account = account;
        this.pwd = pwd;
        this.userName = userName;
        this.role = role;
    }

    public Integer getDomainProficiency() {
        return domainProficiency;
    }

    public void setDomainProficiency(Integer domainProficiency) {
        this.domainProficiency = domainProficiency;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }


    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public void setIsOpen(int isOpen) {
        this.isOpen = isOpen;
    }

    public void setSign(Integer sign) {
        this.sign = sign;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setCookieid(String cookieid) {
        this.cookieid = cookieid;
    }

    public void setOnlinetime(int onlinetime) {
        this.onlinetime = onlinetime;
    }

    public void setJifen(int jifen) {
        this.jifen = jifen;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public void setLoginip(String loginip) {
        this.loginip = loginip;
    }

    public void setZhuceip(String zhuceip) {
        this.zhuceip = zhuceip;
    }

    public void setLastlogintime(String lastlogintime) {
        this.lastlogintime = lastlogintime;
    }

    public void setQianming(String qianming) {
        this.qianming = qianming;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public void setForbiddenSpeechState(int forbiddenSpeechState) {
        this.forbiddenSpeechState = forbiddenSpeechState;
    }

    public void setUserJurisdiction(int userJurisdiction) {
        this.userJurisdiction = userJurisdiction;
    }

    public void setRegisterTime(Timestamp registerTime) {
        this.registerTime = registerTime;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    public String getRoleId() {
        return roleId;
    }

    public int getIsOpen() {
        return isOpen;
    }

    public Integer getSign() {
        return sign;
    }

    public String getAccountType() {
        return accountType;
    }

    public int getType() {
        return type;
    }

    public String getCookieid() {
        return cookieid;
    }

    public int getOnlinetime() {
        return onlinetime;
    }

    public int getJifen() {
        return jifen;
    }

    public String getFlag() {
        return flag;
    }

    public String getLoginip() {
        return loginip;
    }

    public String getZhuceip() {
        return zhuceip;
    }

    public String getLastlogintime() {
        return lastlogintime;
    }

    public String getQianming() {
        return qianming;
    }

    public String getMobile() {
        return mobile;
    }

    public String getSex() {
        return sex;
    }

    public String getBirthday() {
        return birthday;
    }

    public String getImg() {
        return img;
    }

    public int getForbiddenSpeechState() {
        return forbiddenSpeechState;
    }

    public int getUserJurisdiction() {
        return userJurisdiction;
    }

    public Timestamp getRegisterTime() {
        return registerTime;
    }

    public String getUserName() {
        return userName;
    }

    public String getPwd() {
        return pwd;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> authorities = new ArrayList<>();
        if (role != null && role.getRoleCode() != null) {
            authorities.add(new SimpleGrantedAuthority(role.getRoleCode()));
        }
        return authorities;
    }

    @Override
    public String getPassword() {
        return pwd;
    }

    @Override
    public String getUsername() {
        return account;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
