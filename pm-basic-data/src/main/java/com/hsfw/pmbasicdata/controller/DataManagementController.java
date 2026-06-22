package com.hsfw.pmbasicdata.controller;

import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.pmbasicdata.service.DataManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dataManagement/")
public class DataManagementController {

    @Autowired
    DataManagementService dataManagementService;

    /**
     * 查询数据库连接
     *@author 徐佩
     *@date 2022/6/9 16:39
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @GetMapping("getDataConnectionInfo")
    public BaseResponse getDataConnectionInfo() {
        return BaseResponse.buildResponse().setObj(dataManagementService.getDataManagementInfo()).build();
    }

    /**
     * 查询数据库版本
     *@author 徐佩
     *@date 2022/6/9 16:41
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @GetMapping("getDbVersion")
    public BaseResponse getDbVersion() {
        return BaseResponse.buildResponse().setObj(dataManagementService.getDbVersion()).build();
    }
    /**
     * 数据备份
     *@author 徐佩
     *@date 2022/6/10 10:47
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @GetMapping("getDbBack")
    public BaseResponse getDbBack() {
        Map<String,Object> map = new HashMap<>();
        try {
            map = dataManagementService.dbBackUp();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BaseResponse.buildResponse().setObj(map).build();
    }
    /**
     * 数据库恢复数据
     *@author 徐佩
     *@date 2022/6/10 11:22
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @GetMapping("getDbRestore")
    public BaseResponse getDbRestore() {
        Map<String,Object> map = new HashMap<>();
        try {
            map = dataManagementService.dbRestore();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BaseResponse.buildResponse().setObj(map).build();
    }
}