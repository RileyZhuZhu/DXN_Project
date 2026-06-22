package com.hsfw.pmauthzuul.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.pmauthzuul.service.SystemManagementService;
import io.swagger.annotations.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Date;
import java.util.Map;

@Api(tags = "系统管理")
@RestController
@RequestMapping("/systemManagement/")
public class SystemManagementController {

    @Autowired
    SystemManagementService systemManagementService;

    private static final Logger logger =LoggerFactory.getLogger(SystemManagementController.class);

    /**
     * 系统日志
     * 徐佩
     * 20201111
     * @param startTime
     * @param endTime
     * @param name
     * @param startPage
     * @param pageSize
     * @return
     */
    @ApiOperation(value = "根据所选时间和关键字查询系统日志")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "startTime", paramType = "query", value = "开始时间", dataType = "string", required = true),
                    @ApiImplicitParam(name = "endTime", paramType = "query", value = "截至时间", dataType = "string", required = true),
                    @ApiImplicitParam(name = "name", paramType = "query", value = "名称", dataType = "string", required = true),
                    @ApiImplicitParam(name = "startPage", paramType = "query", value = "开始页", dataType = "integer", defaultValue = "0", required = true),
                    @ApiImplicitParam(name = "pageSize", paramType = "query", value = "每页页数", dataType = "integer", defaultValue = "30", required = true)
            }
    )
    @RequestMapping(value = "systemLog-data", method = RequestMethod.POST)
    public BaseResponse getSystemLogInfo(@RequestBody String request) {
        ObjectMapper obj = new ObjectMapper();
        String startTime="";
        String endTime="";
        String name="";
        String flag="";
        int startPage = 0;
        int pageSize = 0;
        try {
            Map<String,Object> objectMap = obj.readValue(request, Map.class);
            startTime = objectMap.get("startTime").toString();
            endTime = objectMap.get("endTime").toString();
            name = objectMap.get("name").toString();
            flag = objectMap.get("flag").toString();
            startPage = Integer.valueOf(objectMap.get("startPage").toString());
            pageSize = Integer.valueOf(objectMap.get("pageSize").toString());
            Map<String, Object> map = systemManagementService.getSystemManagementInfo(startTime,endTime,name,flag,startPage, pageSize);
            if (CollectionUtils.isEmpty(map)) {
                return BaseResponse.buildResponse().setCode(400).build();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return BaseResponse.buildResponse().setObj(systemManagementService.getSystemManagementInfo(startTime,endTime,name,flag,startPage, pageSize)).build();
    }
}