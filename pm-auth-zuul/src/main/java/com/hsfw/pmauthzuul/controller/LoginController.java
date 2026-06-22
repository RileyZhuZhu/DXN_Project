package com.hsfw.pmauthzuul.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.entity.UserDetail;
import com.hsfw.dbmodule.entity.UserToken;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.pmauthzuul.service.impl.AuthServiceImpl;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class LoginController {
    private String toolVersion;
    private String dbVersion;

    @Autowired
    AuthServiceImpl authService;

    @PostMapping("/login")
    public BaseResponse login(@RequestBody String request) throws IOException {
        ObjectMapper obj = new ObjectMapper();
        Map<String,Object> map = obj.readValue(request, Map.class);
//        Map<String,Object> authCode = authService.verificationAuth();
//        String mcode = authCode.get("code").toString();
//        if(Integer.valueOf(mcode) == 700){
//            BaseResponse baseResponse = new BaseResponse();
//            baseResponse.setCode(Integer.valueOf(mcode));
//            baseResponse.setMessage(authCode.get("message").toString());
//            return baseResponse;
//        }
        UserToken uk = authService.login(map.get("uname").toString(), map.get("pwd").toString());
        if("2".equals(uk.getUserDetail().getFlag())){
            return BaseResponse.buildResponse().setCode(ResponseCode.LOGIN_ERROR).build();
        }else{
            BaseResponse baseResponse = BaseResponse.buildResponse().setObj(uk).build();
            // 验证数据库版本
            ResponseCode code = authService.checkVersion();
            if (code.getCode() == 413) {
                baseResponse.setCode(code.getCode());
                baseResponse.setMessage(code.getMsg());
            }
            return baseResponse;
        }
    }

    @PostMapping("/register")
    public BaseResponse register(@RequestBody UserDetail userDetail){

        BaseResponse baseResponse;
        baseResponse=BaseResponse.buildResponse().setObj("").build();
        return baseResponse;
    }

    @PostMapping("/logout")
    public BaseResponse logout(HttpServletRequest request) {
        authService.logout(request);
        BaseResponse baseResponse;
        baseResponse=BaseResponse.buildResponse().setObj("退出成功").build();
        return baseResponse;
    }

    /**
     * @author 邓康欣
     * @date 20200918
     * @description 获取工具和数据的版本号
     * @return 获取工具和数据的版本号map格式数据
     */
    @ApiOperation(value = "获取工具和数据的版本号")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @GetMapping("/version")
    public BaseResponse getVersion() {
        HashMap<String, String> versionMap = new HashMap<>();
        versionMap.put("toolVersion", toolVersion);
        versionMap.put("dbVersion", dbVersion);
        BaseResponse baseResponse = BaseResponse.buildResponse().setObj(versionMap).build();
        return baseResponse;
    }



    public void setDbVersion(String dbVersion) {
        this.dbVersion = dbVersion;
    }

    public void setToolVersion(String toolVersion) {
        this.toolVersion = toolVersion;
    }

    public String getDbVersion() {
        return dbVersion;
    }

    public String getToolVersion() {
        return toolVersion;
    }
}
