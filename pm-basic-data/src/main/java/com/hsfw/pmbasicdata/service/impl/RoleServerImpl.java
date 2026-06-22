package com.hsfw.pmbasicdata.service.impl;

import com.hsfw.dbmodule.dao.base.RoleDao;
import com.hsfw.dbmodule.dto.base.RoleDto;
import com.hsfw.dbmodule.entity.base.RoleAuthorityDO;
import com.hsfw.dbmodule.entity.base.RoleDO;
import com.hsfw.dbmodule.entityext.base.RoleExt;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.utils.IdGenerateUtil;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.pmbasicdata.service.RoleServer;
import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import static com.hsfw.dbmodule.utils.ResponseCode.EXIST_ROLE;
import static com.hsfw.dbmodule.utils.ResponseCode.NOT_EXIST_ROLE;

@Service
public class RoleServerImpl implements RoleServer {
    @Autowired
    RoleDao roleDao;

    /**
     * 分页查询角色列表
     * @author Ly
     * @DATE 2020-11-30
     * @param dto
     * @return
     */
    @Override
    public HashMap<String, Object> findRoleList(RoleDto dto) {
        HashMap<String, Object> res = new HashMap<>();

        dto.setFromRecord((dto.getStartPage() - 1) * dto.getPageSize());
        res.put("info", roleDao.findRoleList(dto));
        res.put("num", roleDao.getRoleCount(dto));
        return res;
        /* return roleDao.findRoleList(dto);*/
    }

    /**
     * 新增角色
     * @author Ly
     * @DATE 2020-11-30
     * @param roleExt
     * @return
     */
    public BaseResponse insertRole(RoleExt roleExt) {
            ResponseCode responseCode =null;

            String roleId = IdGenerateUtil.generateId();
            roleExt.setId(roleId);
            roleExt.setCreateDate(new Date());
            roleExt.setUpdateDate(new Date());
            roleExt.setRoleCode(roleExt.getRoleName());
            String name = roleExt.getRoleName();
            RoleDto roleDto = new RoleDto();
            roleDto.setRoleName(name);

                Integer num = roleDao.getRoleCount(roleDto);
                List<RoleAuthorityDO> roleAuthorityDOList = roleExt.getRoleAuthorityDOList();
                if (num > 0) {
                    responseCode=  EXIST_ROLE;
                    return BaseResponse.buildResponse().setObj(roleExt).setCode(responseCode.getCode()).setMessage(responseCode.getMsg()).build();
                } else {
                    roleDao.insertRole(roleExt);
                    if (roleAuthorityDOList != null && roleAuthorityDOList.size() > 0) {

                        for (RoleAuthorityDO roleAuthorityDO : roleAuthorityDOList) {
                            String roleAuthorityId = IdGenerateUtil.generateId();
                            roleAuthorityDO.setId(roleAuthorityId);
                            roleAuthorityDO.setRoleId(roleId);
                            roleAuthorityDO.setCreateDate(new Date());
                            roleAuthorityDO.setUpdateDate(new Date());
                            roleDao.insertRoleAuthority(roleAuthorityDO);
                        }
                    }
                }
            return BaseResponse.buildResponse().setObj(roleExt).setCode(200).setMessage("").build();
    }

    /**
     * 更新角色
     * @author Ly
     * @DATE 2020-11-30
     * @param roleExt
     * @return
     */
    public BaseResponse  updateRole(RoleExt roleExt) {
        ResponseCode responseCode =null;


        String roleId = roleExt.getId();
        String roleName = roleExt.getRoleName();
        String roleCode = roleExt.getRoleCode();
        RoleDto roleDto = new RoleDto();
        roleDto.setId(roleId);
        RoleDto roleDto1 = new RoleDto();
        roleDto1.setRoleName(roleName);
        roleDto1.setRoleCode(roleCode);

        List<RoleAuthorityDO> roleAuthorityDOList = roleExt.getRoleAuthorityDOList();
        List<String> roleAuthorityIds = new ArrayList<>();
        //根据角色ID获取数据
        //     RoleExt roleDO=roleDao.findRoleList(roleDto).get(0);
        roleDto.setFromRecord(0);
        List<RoleExt> roleExtList = roleDao.findRoleList(roleDto);
        //根据角色名称获取数据
        //   RoleExt roleDO1=roleDao.findRoleList(roleDto1).get(0);
        roleDto1.setFromRecord(0);
        List<RoleExt> roleExtList1 = roleDao.findRoleList(roleDto1);
        if (roleExtList == null || roleExtList.size() == 0) {
         /*   map.put("messageCode", "E");
            map.put("message", "角色ID不存在不能更新");
            map.put("data", roleExt);
            return map;*/
            responseCode=  NOT_EXIST_ROLE;
            return BaseResponse.buildResponse().setObj(roleExt).setCode(responseCode.getCode()).setMessage(responseCode.getMsg()).build();
        }
        if (roleExtList1 != null && roleExtList1.size() > 0 && !roleExtList1.get(0).getId().equals(roleId)) {
         /*   map.put("messageCode", "E");
            map.put("message", "角色名称已存在不能更新");
            map.put("data", roleExt);
            return map;*/
            responseCode=  EXIST_ROLE;
            return BaseResponse.buildResponse().setObj(roleExt).setCode(responseCode.getCode()).setMessage(responseCode.getMsg()).build();
        }
        //更新头数据
        roleExt.setUpdateDate(new Date());
        roleExt.setRoleCode(roleExt.getRoleName());
        roleDao.updateRole(roleExt);
        if (roleAuthorityDOList != null && roleAuthorityDOList.size() > 0) {
            for (RoleAuthorityDO roleAuthorityDO : roleAuthorityDOList) {
                String roleAuthorityId = roleAuthorityDO.getId();
                //Id 为空时插入数据
                if (StringUtils.isBlank(roleAuthorityId)) {
                    roleAuthorityId = IdGenerateUtil.generateId();
                    roleAuthorityDO.setId(roleAuthorityId);
                    roleAuthorityDO.setRoleId(roleId);
                    roleAuthorityDO.setCreateDate(new Date());
                    roleAuthorityDO.setUpdateDate(new Date());
                    roleDao.insertRoleAuthority(roleAuthorityDO);
                    roleAuthorityIds.add(roleAuthorityId);
                } else {
                 //   RoleAuthorityDO roleAuthorityDO1 = roleDao.selectRoleAuthorityId(roleId, roleAuthorityId);
                   /* if (roleAuthorityDO1 == null) {
                        map.put("messageCode", "E");
                        map.put("message", "权限ID有误");
                        map.put("data", roleExt);
                        return map;
                    }
                    if (StringUtils.isBlank(roleAuthorityDO.getMenuCode())) {
                        map.put("messageCode", "E");
                        map.put("message", "menuCode不能为空");
                        map.put("data", roleExt);
                        return map;
                    }*/
                    roleAuthorityDO.setUpdateDate(new Date());
                    roleDao.updateRoleAuthority(roleAuthorityDO);
                    roleAuthorityIds.add(roleAuthorityId);
                }
            }
        }
        if(roleAuthorityIds.size()>0) {
            roleDao.deleteRoleAuthority(roleAuthorityIds, roleId);
        }

        return BaseResponse.buildResponse().setObj(roleExt).setCode(200).setMessage("").build();
    }

    /**
     * 删除角色
     * @author Ly
     * @DATE 2020-11-30
     * @param roleDto
     * @return
     */
    @Override
    public Integer deleteRoleById(RoleDto roleDto) {
        HashMap<String, Object> map = new HashMap<>();
         roleDto.setPageSize(1);
         roleDto.setFromRecord(0);
        //根据角色ID获取数据
        List<RoleExt> roleList = roleDao.findRoleList(roleDto);
       /* if (roleList == null || roleList.size() == 0) {
            map.put("messageCode", "E");
            map.put("message", "角色数据不存在");
            return map;
        }*/

        RoleExt roleExt = roleList.get(0);
        Integer userCount = roleExt.getUserCount();
       /* if (userCount > 0)
        {
            map.put("messageCode", "E");
            map.put("message", "该角色下存在用户不能删除");
            return map;
        }*/

        roleDao.deleteRoleAuthorityByRoleId(roleDto.getId());
    return    roleDao.deleteRoleById(roleDto.getId());
      /*  map.put("messageCode","S");
        map.put("message","");*/
      /*  return map;*/
    }
    @Override
    public   HashMap<String, Object> selectRoleByUser( String userName)
    {
        HashMap<String, Object> map = new HashMap<>();
        map.put("data",roleDao.selectRoleByUserId(userName));
        return map;

    };
}
