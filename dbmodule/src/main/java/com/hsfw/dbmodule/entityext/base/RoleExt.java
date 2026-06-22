package com.hsfw.dbmodule.entityext.base;

import com.hsfw.dbmodule.entity.base.RoleAuthorityDO;
import com.hsfw.dbmodule.entity.base.RoleDO;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

public class RoleExt extends RoleDO {
    @ApiModelProperty(value = "角色人数")
    private  Integer userCount;

    public Integer getUserCount() {
        return userCount;
    }

    public void setUserCount(Integer userCount) {
        this.userCount = userCount;
    }

    private List<RoleAuthorityDO> roleAuthorityDOList;

    public List<RoleAuthorityDO> getRoleAuthorityDOList() {
        return roleAuthorityDOList;
    }

    public void setRoleAuthorityDOList(List<RoleAuthorityDO> roleAuthorityDOList) {
        this.roleAuthorityDOList = roleAuthorityDOList;
    }
}
