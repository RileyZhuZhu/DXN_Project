package com.hsfw.dbmodule.dao.base;

import com.hsfw.dbmodule.dto.base.RoleDto;
import com.hsfw.dbmodule.entity.base.RoleAuthorityDO;
import com.hsfw.dbmodule.entity.base.RoleDO;
import com.hsfw.dbmodule.entityext.base.RoleExt;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface RoleDao {
    /**
     * 获取角色列表
     * @author Ly
     * @DATE 2020-11-30
     * @param dto
     * @return
     */
    List<RoleExt> findRoleList(RoleDto dto);

    /**
     * 获取角色总数
     * @author Ly
     * @DATE 2020-11-30
     * @param dto
     * @return
     */
    Integer getRoleCount(RoleDto dto);

    /**
     * 新增角色
     * @author Ly
     * @DATE 2020-11-30
     * @param roleDO
     * @return
     */
    Integer  insertRole(RoleDO roleDO);

    /**
     * 新增角色权限
     * @author Ly
     * @DATE 2020-11-30
     * @param roleAuthorityDO
     * @return
     */
    Integer insertRoleAuthority(RoleAuthorityDO roleAuthorityDO);

    /**
     * 更新角色
     * @author Ly
     * @DATE 2020-11-30
     * @param roleDO
     * @return
     */
    Integer updateRole(RoleDO roleDO);

    /**
     * 更新角色权限
     * @author Ly
     * @DATE 2020-11-30
     * @param roleAuthorityDO
     * @return
     */
    Integer updateRoleAuthority(RoleAuthorityDO roleAuthorityDO);

    /**
     * 根据角色权限ID查询权限数据
     * @author Ly
     * @DATE  2020-11-30
     * @param roleId
     * @param roleAuthorityId
     * @return
     */
    RoleAuthorityDO selectRoleAuthorityId(@Param("roleId") String roleId,@Param("roleAuthorityId") String roleAuthorityId);

    /**
     * 删除不在id列表里的角色权限数据
     * @author Ly
     * @DATE 2020-11-30
     * @param idList
     * @param roleId
     * @return
     */
    int deleteRoleAuthority(@Param("idList")List<String> idList,@Param("roleId") String roleId);

    /**
     * 根据角色ID删除角色数据
     * @author Ly
     * @DATE 2020-11-30
     * @param id
     * @return
     */
    int deleteRoleById(@Param("id")String id);

    /**
     * 根据角色ID删除角色权限数据
     * @author Ly
     * @DATE 2020-11-30
     * @param roleId
     * @return
     */
    int deleteRoleAuthorityByRoleId(@Param("roleId") String roleId);

    /**
     * 根据用户ID查询角色权限
     * @author Ly
     * @DATE 2020-11-30
     * @param userId
     * @return
     */
    RoleExt selectRoleByUserId(@Param("userName") String userName);

}
