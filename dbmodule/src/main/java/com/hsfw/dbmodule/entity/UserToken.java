package com.hsfw.dbmodule.entity;


/**
 * Created by RAZR on 16:22 2019/3/22.
 */
public class UserToken {
    public UserToken(String token, UserDetail userDetail) {
        this.token = token;
        this.userDetail = userDetail;
    }

    private String token;
    private UserDetail userDetail;


    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public UserDetail getUserDetail() {
        return userDetail;
    }

    public void setUserDetail(UserDetail userDetail) {
        this.userDetail = userDetail;
    }
}
