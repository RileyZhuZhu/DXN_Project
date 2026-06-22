package com.hsfw.pmbasicdata.service;

import com.hsfw.dbmodule.dto.base.RoleDto;
import com.hsfw.dbmodule.entityext.base.RoleExt;
import com.hsfw.dbmodule.utils.BaseResponse;

import java.util.HashMap;

public interface RoleServer  {
    /**
     * 查询角色列表
     * @author Ly
     * @DATE 2020-11-30
     * @param dto
     * @return
     */
    HashMap<String, Object> findRoleList(RoleDto dto);

    /**
     * 新增角色
     * @author Ly
     * @param roleExt
     * @return
     */
    BaseResponse insertRole(RoleExt roleExt);

    /**
     * 更新角色
     * @author Ly
     * @DATE 2020-11-30
     * @param roleExt
     * @return
     */
    BaseResponse updateRole(RoleExt roleExt);

    /**
     * 删除角色
     * @author Ly
     * @DATE 2020-11-30
     * @param roleDto
     * @return
     */
    Integer deleteRoleById(RoleDto roleDto);

    HashMap<String, Object> selectRoleByUser( String userName);
}
