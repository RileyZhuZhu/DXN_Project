package com.hsfw.dbmodule.entity;


/**
 * Created by RAZR on 14:56 2019/3/22.
 */
public class Role {
    //英文权限名称分组
    private String id;
    //中文权限名称
    private String roleName;
    //权限代码
    private String roleCode;


    public Role(String roleCode) {
        this.roleCode = roleCode;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }
}
