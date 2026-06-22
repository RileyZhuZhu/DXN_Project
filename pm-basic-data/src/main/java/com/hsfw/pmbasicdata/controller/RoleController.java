package com.hsfw.pmbasicdata.controller;

import com.hsfw.dbmodule.dto.base.RoleDto;
import com.hsfw.dbmodule.entity.UserDetail;
import com.hsfw.dbmodule.entityext.base.RoleExt;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.pmbasicdata.service.RoleServer;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
@Api(tags ="角色管理", description = "角色管理")
@RequestMapping("/role/")
public class RoleController {
    private Logger logger=  LoggerFactory.getLogger(this.getClass());
    @Autowired
    RoleServer roleServer;

    /**
     * @author Ly
     * @DATE 2020-11-30
     * @param roleDto
     * @return
     */
    @RequestMapping(value = "getRoleList",method = RequestMethod.POST)
    @ApiOperation(value = "查询角色列表",notes = "返回角色列表")
    public BaseResponse getRoleList(@RequestBody @ApiParam RoleDto roleDto)
    {
        Map<String, Object> map = roleServer.findRoleList(roleDto);
        if (CollectionUtils.isEmpty(map)) {
            return BaseResponse.buildResponse().setCode(400).build();
        }
        return BaseResponse.buildResponse().setObj(map).build();
    }

    /**
     * @author Ly
     * @DATE 2020-11-30
     * @param roleExt
     * @return
     */
    @RequestMapping(value = "insertRole",method = RequestMethod.POST)
    @ApiOperation(value = "新增角色",notes = "新增角色")
     public  BaseResponse insertRole(@RequestBody @ApiParam RoleExt roleExt)
    {
       return  roleServer.insertRole(roleExt);
    }

    /**
     * @author Ly
     * @DATE 2020-11-30
     * @param roleExt
     * @return
     */
    @RequestMapping(value = "updateRole",method = RequestMethod.POST)
    @ApiOperation(value = "更新角色",notes = "更新角色")
    public  BaseResponse updateRole(@RequestBody @ApiParam RoleExt roleExt)
    {
        return  roleServer.updateRole(roleExt);
    }

    /**
     * @author Ly
     * @DATE 2020-11-30
     * @param roleDto
     * @return
     */
    @RequestMapping(value = "deleteRole",method = RequestMethod.POST)
    @ApiOperation(value = "删除角色",notes = "删除角色")
    public  BaseResponse deleteRole(@RequestBody @ApiParam RoleDto roleDto)
    {
        return  BaseResponse.buildResponse().setObj(roleServer.deleteRoleById(roleDto)).build();
    }
    /**
     * @author Ly
     * @DATE 2020-11-30
     * @param roleDto
     * @return
     */
    @RequestMapping(value = "selectRoleByUser",method = RequestMethod.POST)
    @ApiOperation(value = "根据用户名查权限",notes = "根据用户名查权限")
    public  BaseResponse selectRoleByUser(@RequestBody @ApiParam UserDetail userDetail)
    {
        if(userDetail.getAccount()==null||"".equals(userDetail.getAccount()))
        {
            return BaseResponse.buildResponse().setCode(400).build();
        }else
        {
            return BaseResponse.buildResponse().setObj(roleServer.selectRoleByUser(userDetail.getAccount())).build();
        }
    }


    public Logger getLogger() {
        return logger;
    }

    public void setLogger(Logger logger) {
        this.logger = logger;
    }
}
