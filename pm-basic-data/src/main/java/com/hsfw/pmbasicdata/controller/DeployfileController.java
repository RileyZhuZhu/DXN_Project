package com.hsfw.pmbasicdata.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.entity.deploy.DbHostedrecords;
import com.hsfw.dbmodule.entity.deploy.Deployfile;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.pmbasicdata.aop.RolePermitted;
import com.hsfw.pmbasicdata.service.DeployfileService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


@Api(tags = "部署数据")
@RestController
@RequestMapping("/deployfileController")
public class DeployfileController {
    @Autowired
    private DeployfileService deployfileService;
    /**
     * 添加分类
     *@author 徐佩
     *@date 2021/12/21 11:32
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "增加一个目录(分类)")
    @PostMapping("/addDir")
    public BaseResponse addDir(@RequestBody Deployfile dbDeployfile){
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        return BaseResponse.buildResponse().setObj(deployfileService.addDir(dbDeployfile)).build();
    }
    /**
     * 编辑分类
     *@author 徐佩
     *@date 2021/12/21 11:32
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "编辑一个目录(分类)")
    @PostMapping("/editDir")
    public BaseResponse editDir(@RequestBody Deployfile dbDeployfile){
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        return BaseResponse.buildResponse().setObj(deployfileService.editDir(dbDeployfile)).build();
    }
    /**
     * 是否显示
     *@author 徐佩
     *@date 2021/12/21 11:33
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "是否显示")
    @PostMapping("/setNodeIsshow")
    public BaseResponse setNodeIsshow(@RequestBody String request) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String,Object> requstMap = objectMapper.readValue(request, Map.class);
        Boolean beDir = (Boolean) requstMap.get("beDir");
        String guid = requstMap.get("guid").toString();
        return BaseResponse.buildResponse().setObj(deployfileService.setNodeIsshow(guid,beDir)).build();
    }
    /**
     * 删除目录
     *@author 徐佩
     *@date 2021/12/21 11:33
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "删除目录下所有数据，含文件和设施")
    @PostMapping("/deleteDir")
    public BaseResponse deleteDir(@RequestBody String request) throws IOException {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        ObjectMapper objectMapper = new ObjectMapper();
        Map<String,Object> requstMap = objectMapper.readValue(request, Map.class);
        Boolean beDir = (Boolean) requstMap.get("beDir");
        String guid = requstMap.get("guid").toString();
        return BaseResponse.buildResponse().setNewObj(deployfileService.deleteDir(guid,beDir)).build();
    }
    /**
     * 获取国家信息
     *@author 徐佩
     *@date 2021/12/21 11:33
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "获取所有的国家数据id和text")
    @PostMapping("/getCountryList")
    public BaseResponse getCountryList() {
        return BaseResponse.buildResponse().setObj(deployfileService.getCountryList()).build();
    }
    /**
     * 手动添加
     *@author 徐佩
     *@date 2021/12/21 11:04
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "取手动添加设施时类型列表数据",notes = "取手动添加设施时类型列表数据")
    @PostMapping("/getDatagridDataList")
    public BaseResponse getDatagridDataList(@RequestBody String request) throws IOException {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        Map<String,Object> map = deployfileService.getDatagridDataList(request);
        return  BaseResponse.buildResponse().setObj(map).build();
    }
    /**
     * 查询详情
     *@author 徐佩
     *@date 2021/12/21 11:33
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "取部署数据分类的树节点的属性数据，用于前台展示")
    @PostMapping("/getUtilInfoById")
    public BaseResponse getUtilInfoById(@RequestBody String request) throws IOException {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        ObjectMapper objectMapper = new ObjectMapper();
        Map<String,Object> requstMap = objectMapper.readValue(request, Map.class);
        Boolean beDir = (Boolean) requstMap.get("beDir");
        String guid = requstMap.get("guid").toString();
        HashMap<String,Object> map =  deployfileService.getUtilInfoById(guid,beDir);
        return BaseResponse.buildResponse().setObj(map).build();
    }
    /**
     * 获取编辑详情数据
     *@author 徐佩
     *@date 2021/12/21 11:34
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "根据dir的id获取编辑所需要的数据")
    @PostMapping("/getDirEditInfoById")
    public BaseResponse getDirEditInfoById(@RequestBody String request) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String,Object> requstMap = objectMapper.readValue(request, Map.class);
        String guid = requstMap.get("guid").toString();
        return BaseResponse.buildResponse().setObj(deployfileService.getDirEditInfoById(guid)).build();
    }
    /**
     * 编辑
     *@author 徐佩
     *@date 2021/12/21 11:34
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "编辑")
    @PostMapping("/edit")
    public BaseResponse editSave(@RequestBody DbHostedrecords record){
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        return BaseResponse.buildResponse().setObj(deployfileService.updateByPrimaryKeySelective(record)).build();
    }
    /**
     * 添加设施
     *@author 徐佩
     *@date 2021/12/21 10:56
     *@param
     *@return java.lang.String
    */
    @RolePermitted(roleList = {"admin","leader"})
    @PostMapping("/addFacilities")
    @ResponseBody
    public BaseResponse addFacilities(@RequestBody DbHostedrecords dbHostedrecords){
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        String b = deployfileService.insertSelective(dbHostedrecords);
        return BaseResponse.buildResponse().setObj(b).build();
    }


    public void setDeployfileService(DeployfileService deployfileService) {
        this.deployfileService = deployfileService;
    }

    public DeployfileService getDeployfileService() {
        return deployfileService;
    }
}