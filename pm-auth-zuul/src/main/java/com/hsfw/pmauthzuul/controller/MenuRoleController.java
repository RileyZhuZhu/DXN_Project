package com.hsfw.pmauthzuul.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.pmauthzuul.service.MenuRoleService;
import com.hsfw.pmauthzuul.service.UserService;
import io.swagger.annotations.*;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;

@Api(tags = "用户菜单管理")
@RestController
@RequestMapping("/menuRole/")
public class MenuRoleController {

    @Autowired
    MenuRoleService menuRoleService;

    @Autowired
    UserService userService;

    /**
     * 账号信息
     * 徐佩
     * 20201113
     * @param startPage
     * @param pageSize
     * @return
     */
    @ApiOperation(value = "查询账号信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "startPage", paramType = "query", value = "开始页", dataType = "integer", defaultValue = "0", required = true),
                    @ApiImplicitParam(name = "pageSize", paramType = "query", value = "每页页数", dataType = "integer", defaultValue = "30", required = true)
            }
    )
    @RequestMapping(value = "account-data", method = RequestMethod.POST)
    public BaseResponse getAccountInfo(@RequestBody String request) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String,Object> objectMap = objectMapper.readValue(request, Map.class);
        Map<String, Object> map = userService.selectUserDaoInfo(Integer.valueOf(objectMap.get("startPage").toString()),Integer.valueOf(objectMap.get("pageSize").toString()));
        if (CollectionUtils.isEmpty(map)) {
            return BaseResponse.buildResponse().setCode(400).build();
        }
        return BaseResponse.buildResponse().setObj(map).build();
    }

    /**
     *删除账号信息
     * 徐佩
     * 20201113
     * @param id
     * @return
     */
    @ApiOperation(value = "删除账号信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "id", paramType = "query", value = "id", dataType = "string", required = true)
            }
    )
    @RequestMapping(value = "account-info", method = RequestMethod.DELETE)
    public BaseResponse deleteAccountInfo(@RequestParam(value = "id") String  id) {
        ResponseCode code = ResponseCode.DELETE_ERROR;
        try {
            int num = userService.delUserDaoInfo(id);
            if (num > 0) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     *新增账号信息
     * 徐佩
     * 20201113
     * @param userName
     * @param account
     * @param type
     * @param pwd
     * @param remark
     * @param flag
     * @return
     */
    @ApiOperation(value = "新增账号信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "userName", paramType = "query", value = "用户名", dataType = "string", required = true),
                    @ApiImplicitParam(name = "account", paramType = "query", value = "账号", dataType = "string", required = true),
                    @ApiImplicitParam(name = "pwd", paramType = "query", value = "密码", dataType = "string", required = true),
                    @ApiImplicitParam(name = "remark", paramType = "query", value = "备注", dataType = "string", required = true),
                    @ApiImplicitParam(name = "flag", paramType = "query", value = "是否启用", dataType = "string", required = true),
                    @ApiImplicitParam(name = "sign", paramType = "query", value = "是否导出导入", dataType = "string", required = true)
            }
    )
    @RequestMapping(value = "default-info", method = RequestMethod.POST)
    public BaseResponse addAccountInfo(@RequestParam(value = "userName") String userName, @RequestParam(value = "account") String account,
                                       @RequestParam(value = "pwd") String pwd,@RequestParam(value = "remark") String remark,
                                       @RequestParam(value = "flag") String flag,@RequestParam(value = "roleId") String roleId,
                                       @RequestParam(value = "sign") String sign ,@RequestParam(value = "domainProficiency") String domainProficiency) {

        ResponseCode code = ResponseCode.INSERT_ERROR;
        try {
            int userCount = userService.selectUserByAccount(account);
            //已存在的账号不能重复添加
            if(userCount > 0){
                return BaseResponse.buildResponse().setCode(code).setMessage("账号已重复，请修改").build();
            }
            int num = userService.insertUserDaoInfo(userName,account,pwd,remark,flag,roleId,sign,domainProficiency);
            if (num > 0) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     *修改账号信息
     * 徐佩
     * 202021113
     * @param userName
     * @param account
     * @param type
     * @param remark
     * @param flag
     * @param id
     * @return
     */
    @ApiOperation(value = "修改账号信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "userName", paramType = "query", value = "用户名", dataType = "string", required = true),
                    @ApiImplicitParam(name = "account", paramType = "query", value = "账号", dataType = "string", required = true),
                    @ApiImplicitParam(name = "remark", paramType = "query", value = "备注", dataType = "string", required = true),
                    @ApiImplicitParam(name = "flag", paramType = "query", value = "是否启用", dataType = "string", required = true),
                    @ApiImplicitParam(name = "id", paramType = "query", value = "主键", dataType = "string", required = true),
                    @ApiImplicitParam(name = "sign", paramType = "query", value = "是否导出导入", dataType = "string", required = true)
            }
    )
    @RequestMapping(value = "update-info", method = RequestMethod.PUT)
    public BaseResponse updateAccountInfo(@RequestParam(value = "userName") String userName, @RequestParam(value = "account") String account,
                                          @RequestParam(value = "remark") String remark, @RequestParam(value = "flag") String flag,
                                          @RequestParam(value = "id") String id,@RequestParam(value = "roleId") String roleId,
                                          @RequestParam(value = "sign") String sign ,@RequestParam(value = "domainProficiency") String domainProficiency) {
        ResponseCode code = ResponseCode.UPDATE_ERROR;
        try {
            String type = "5".equals(roleId)?"5":null;
            int num = userService.updateUserDaoInfo(userName,account,type,remark,flag,id,roleId,sign,domainProficiency);
            if (num > 0) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }




    @ApiOperation(value = "修改密码")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "pwd", paramType = "query", value = "密码", dataType = "string", required = true),
                    @ApiImplicitParam(name = "id", paramType = "query", value = "主键", dataType = "string", required = true)
            }
    )
    @RequestMapping(value = "updatepwd", method = RequestMethod.POST)
    public BaseResponse updatepwd( @RequestParam(value = "pwd") String pwd,
                                   @RequestParam(value = "id") String id) {
        ResponseCode code = ResponseCode.UPDATE_ERROR;
        try {

            int num = userService.updateUserPassWord(id,pwd);
            if (num > 0) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    @ApiOperation(value = "验证密码")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "origPwd", paramType = "query", value = "原始密码", dataType = "string", required = true),
                    @ApiImplicitParam(name = "id", paramType = "query", value = "主键", dataType = "string", required = true)
            }
    )
    @RequestMapping(value = "verifyOrigPwd", method = RequestMethod.POST)
    public BaseResponse verifyOrigPwd( @RequestParam(value = "origPwd") String origPwd,
                                   @RequestParam(value = "id") String id) {
        ResponseCode code = ResponseCode.PASS_ERROR;
        try {


            if ( userService.verifyOrigPwd(id,origPwd)) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }
    /**
     * 查询角色信息
     * 徐佩
     * 20201116
     * @param startPage
     * @param pageSize
     * @return
     */
    @ApiOperation(value = "查询角色信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "startPage", paramType = "query", value = "开始页", dataType = "integer", defaultValue = "0", required = true),
                    @ApiImplicitParam(name = "pageSize", paramType = "query", value = "每页页数", dataType = "integer", defaultValue = "30", required = true)
            }
    )
    @RequestMapping(value = "role-data", method = RequestMethod.GET)
    public BaseResponse getRoleInfo(@RequestParam(value = "startPage") Integer startPage,@RequestParam(value = "pageSize") Integer pageSize) {
        Map<String, Object> map = menuRoleService.selectRoleInfo(startPage,pageSize);
        if (CollectionUtils.isEmpty(map)) {
            return BaseResponse.buildResponse().setCode(400).build();
        }
        return BaseResponse.buildResponse().setObj(menuRoleService.selectRoleInfo(startPage,pageSize)).build();
    }

    /**
     *新增角色信息
     * 徐佩
     * 20201116
     * @param meunId
     * @param flag
     * @param childrenId
     * @param createUser
     * @return
     */
    @ApiOperation(value = "新增角色信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "meunId", paramType = "query", value = "菜单", dataType = "string", required = true),
                    @ApiImplicitParam(name = "flag", paramType = "query", value = "是否启用", dataType = "string", required = true),
                    @ApiImplicitParam(name = "childrenId", paramType = "query", value = "子菜单", dataType = "string", required = true),
                    @ApiImplicitParam(name = "createUser", paramType = "query", value = "创建人", dataType = "string", required = true),
                    @ApiImplicitParam(name = "compileOp", paramType = "query", value = "编辑", dataType = "string", required = true),
                    @ApiImplicitParam(name = "deleteOp", paramType = "query", value = "删除", dataType = "string", required = true),
                    @ApiImplicitParam(name = "addOp", paramType = "query", value = "添加", dataType = "string", required = true),
                    @ApiImplicitParam(name = "exportOp", paramType = "query", value = "导出", dataType = "string", required = true),
                    @ApiImplicitParam(name = "controlOp", paramType = "query", value = "装备管理", dataType = "string", required = true),
                    @ApiImplicitParam(name = "nodeOp", paramType = "query", value = "节点管理", dataType = "string", required = true),
                    @ApiImplicitParam(name = "importOp", paramType = "query", value = "导出", dataType = "string", required = true),
                    @ApiImplicitParam(name = "copyOp", paramType = "query", value = "复制", dataType = "string", required = true)
            }
    )
    @RequestMapping(value = "role-info", method = RequestMethod.POST)
    public BaseResponse addRoleInfo(@RequestParam(value = "meunId") String meunId, @RequestParam(value = "flag") String flag, @RequestParam(value = "name") String name,
                                    @RequestParam(value = "childrenId") String childrenId, @RequestParam(value = "createUser") String createUser,
                                    @Param("compileOp") String compileOp, @Param("deleteOp") String deleteOp, @Param("addOp") String addOp, @Param("copyOp") String copyOp,
                                    @Param("exportOp") String exportOp, @Param("controlOp") String controlOp, @Param("nodeOp") String nodeOp, @Param("importOp") String importOp) {
        ResponseCode code = ResponseCode.INSERT_ERROR;
        try {
            int userCount = menuRoleService.selectUserTypeInfo(name);
            //已存在的角色名不能重复添加
            if(userCount > 0){
                return BaseResponse.buildResponse().setCode(code).setMessage("角色名已存在，请修改角色名").build();
            }
            int num = menuRoleService.insertMenuRoleInfo(meunId,flag,childrenId,createUser, name, compileOp,deleteOp, addOp, exportOp, controlOp, nodeOp, importOp,copyOp);
            if(num > 0 ){
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * 修改角色信息
     * 徐佩
     * 20201116
     * @param meunId
     * @param flag
     * @param childrenId
     * @param updateUser
     * @param id
     * @return
     */
    @ApiOperation(value = "修改角色信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {@ApiImplicitParam(name = "meunId", paramType = "query", value = "菜单id", dataType = "string", required = true),
                    @ApiImplicitParam(name = "flag", paramType = "query", value = "是否启用", dataType = "string", required = true),
                    @ApiImplicitParam(name = "childredId", paramType = "query", value = "子菜单", dataType = "string", required = true),
                    @ApiImplicitParam(name = "updateUser", paramType = "query", value = "创建人", dataType = "string", required = true),
                    @ApiImplicitParam(name = "id", paramType = "query", value = "主键", dataType = "string", required = true),
                    @ApiImplicitParam(name = "typeId", paramType = "query", value = "类型主键", dataType = "string", required = true),
                    @ApiImplicitParam(name = "compileOp", paramType = "query", value = "编辑", dataType = "string", required = true),
                    @ApiImplicitParam(name = "deleteOp", paramType = "query", value = "删除", dataType = "string", required = true),
                    @ApiImplicitParam(name = "addOp", paramType = "query", value = "添加", dataType = "string", required = true),
                    @ApiImplicitParam(name = "exportOp", paramType = "query", value = "导出", dataType = "string", required = true),
                    @ApiImplicitParam(name = "controlOp", paramType = "query", value = "装备管理", dataType = "string", required = true),
                    @ApiImplicitParam(name = "nodeOp", paramType = "query", value = "节点管理", dataType = "string", required = true),
                    @ApiImplicitParam(name = "importOp", paramType = "query", value = "导出", dataType = "string", required = true),
                    @ApiImplicitParam(name = "copyOp", paramType = "query", value = "复制", dataType = "string", required = true)
            }
    )
    @RequestMapping(value = "updateRole-info", method = RequestMethod.PUT)
    public BaseResponse updateRoleInfo(@RequestParam(value = "meunId") String meunId, @RequestParam(value = "flag") String flag,
                                       @RequestParam(value = "childrenId") String childrenId, @RequestParam(value = "updateUser") String updateUser,
                                       @RequestParam(value = "id") String id,@RequestParam(value = "typeId") String typeId,@RequestParam(value = "name") String name,
                                       @Param("compileOp") String compileOp, @Param("deleteOp") String deleteOp, @Param("addOp") String addOp, @Param("exportOp") String exportOp,
                                       @Param("controlOp") String controlOp, @Param("nodeOp") String nodeOp, @Param("importOp") String importOp, @Param("copyOp") String copyOp) {
        ResponseCode code = ResponseCode.UPDATE_ERROR;
        try {
            int userCount = menuRoleService.selectUserTypeInfo(name);
            //已存在的角色名不能重复添加
            if(userCount > 0){
                return BaseResponse.buildResponse().setCode(code).setMessage("角色名已存在，请修改角色名").build();
            }
            int num = menuRoleService.updateMenuRoleInfo(meunId,flag,childrenId,updateUser,id,typeId,name,compileOp,deleteOp,addOp,exportOp,controlOp,nodeOp,importOp,copyOp);
            if (num > 0) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     *删除角色信息
     * 徐佩
     * 20201116
     * @param menuId
     * @param atuId
     * @param typeId
     * @return
     */
    @ApiOperation(value = "删除角色信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "menuId", paramType = "query", value = "menuId", dataType = "string", required = true),
                    @ApiImplicitParam(name = "atuId", paramType = "query", value = "atuId", dataType = "string", required = true),
                    @ApiImplicitParam(name = "typeId", paramType = "query", value = "typeId", dataType = "string", required = true)
            }
    )
    @RequestMapping(value = "menuRole-info", method = RequestMethod.DELETE)
    public BaseResponse deleteMenuRolefo(@RequestParam(value = "menuId") String  menuId,@RequestParam(value = "atuId") String  atuId,@RequestParam(value = "typeId") String  typeId) {
        ResponseCode code = ResponseCode.DELETE_ERROR;
        try {
            int num = menuRoleService.delMenuRoleInfo(menuId,atuId,typeId);
            if (num > 0 ) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }


}
