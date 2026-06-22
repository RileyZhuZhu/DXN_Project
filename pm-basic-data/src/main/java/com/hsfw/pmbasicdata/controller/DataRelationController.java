package com.hsfw.pmbasicdata.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.pmbasicdata.service.GetBasicDataService;
import com.hsfw.pmbasicdata.service.InsertBasicDataService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Api(tags = "基础数据枚举与关系表")
@RestController
@RequestMapping("/dataRelation/")
public class DataRelationController {

    @Autowired
    GetBasicDataService getBasicDataService;

    @Autowired
    InsertBasicDataService insertBasicDataService;

    private static ObjectMapper JSONMAPPER = new ObjectMapper();

    /**
     * 添加传感器类型与种类关系
     *@author 徐佩
     *@date 2022/8/4 15:41
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "添加传感器类型和种类关系")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "addSensorTypeAndRoleInfo")
    public BaseResponse addSensorTypeAndRoleInfo(@RequestBody String request){
        ResponseCode code = ResponseCode.INSERT_ERROR;
        try {
            Boolean success = insertBasicDataService.addSensorTypeAndRoleInfo(request);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * 查询传感器分类
     *@author 徐佩
     *@date 2022/8/5 14:45
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询传感器分类")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getSensorTypeInfoList")
    public BaseResponse getSensorTypeInfoList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String sensorTypeName = map.get("sensorTypeName").toString();
        List<Map<String, Object>> list = getBasicDataService.getSensorTypeInfoList(sensorTypeName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     *查询传感器种类
     *@author 徐佩
     *@date 2022/8/5 14:46
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询传感器种类")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getSensorRoleInfoList")
    public BaseResponse getSensorRoleInfoList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String sensorRoleName = map.get("sensorRoleName").toString();
        List<Map<String, Object>> list = getBasicDataService.getSensorRoleInfoList(sensorRoleName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     * 查询飞机类型
     *@author 徐佩
     *@date 2022/8/5 14:45
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询飞机类型")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getAircraftTypeInfoList")
    public BaseResponse getAircraftTypeInfoList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String aircraftTypeName = map.get("aircraftTypeName").toString();
        List<Map<String, Object>> list = getBasicDataService.getAircraftTypeInfoList(aircraftTypeName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     *查询飞机类别
     *@author 徐佩
     *@date 2022/8/5 14:46
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询飞机类别")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getAircraftCategoryList")
    public BaseResponse getAircraftCategoryList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String aircraftCategoryName = map.get("aircraftCategoryName").toString();
        List<Map<String, Object>> list = getBasicDataService.getAircraftCategoryInfoList(aircraftCategoryName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     * 添加飞机类型和种类关系
     *@author 徐佩
     *@date 2022/8/18 10:06
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
//    @ApiOperation(value = "添加飞机类型和种类关系")
//    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
//            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
//    @PostMapping(value = "addAircraftTypeAndCategoryInfo")
//    public BaseResponse addAircraftTypeAndCategoryInfo(@RequestBody String request){
//        ResponseCode code = ResponseCode.INSERT_ERROR;
//        try {
//            Boolean success = insertBasicDataService.addAircraftTypeAndCategoryInfo(request);
//            if (success) {
//                code = ResponseCode.SUCCESS;
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
//        }
//        return BaseResponse.buildResponse().setCode(code).build();
//    }

    /**
     * 查询水面舰艇类型
     *@author 徐佩
     *@date 2022/8/5 14:45
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询水面舰艇类型")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getShipTypeInfoList")
    public BaseResponse getShipTypeInfoList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String shipTypeName = map.get("shipTypeName").toString();
        List<Map<String, Object>> list = getBasicDataService.getShipTypeInfoList(shipTypeName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     *查询水面舰艇类别
     *@author 徐佩
     *@date 2022/8/5 14:46
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询水面舰艇类别")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getShipCategoryList")
    public BaseResponse getShipCategoryList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String shipCategoryName = map.get("shipCategoryName").toString();
        List<Map<String, Object>> list = getBasicDataService.getShipCategoryInfoList(shipCategoryName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     * 添加水面舰艇类型和种类关系
     *@author 徐佩
     *@date 2022/8/18 10:06
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
//    @ApiOperation(value = "添加水面舰艇类型和种类关系")
//    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
//            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
//    @PostMapping(value = "addShipTypeAndCategoryInfo")
//    public BaseResponse addShipTypeAndCategoryInfo(@RequestBody String request){
//        ResponseCode code = ResponseCode.INSERT_ERROR;
//        try {
//            Boolean success = insertBasicDataService.addShipTypeAndCategoryInfo(request);
//            if (success) {
//                code = ResponseCode.SUCCESS;
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
//        }
//        return BaseResponse.buildResponse().setCode(code).build();
//    }

    /**
     * 查询潜艇类型
     *@author 徐佩
     *@date 2022/8/5 14:45
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询潜艇类型")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getSubmarineTypeInfoList")
    public BaseResponse getSubmarineTypeInfoList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String submarineTypeName = map.get("submarineTypeName").toString();
        List<Map<String, Object>> list = getBasicDataService.getSubmarineTypeInfoList(submarineTypeName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     *查询水面舰艇类别
     *@author 徐佩
     *@date 2022/8/5 14:46
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询水面舰艇类别")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getSubmarineCategoryList")
    public BaseResponse getSubmarineCategoryList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String submarineCategoryName = map.get("submarineCategoryName").toString();
        List<Map<String, Object>> list = getBasicDataService.getSubmarineCategoryInfoList(submarineCategoryName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     * 添加水面舰艇类型和种类关系
     *@author 徐佩
     *@date 2022/8/18 10:06
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
//    @ApiOperation(value = "添加水面舰艇类型和种类关系")
//    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
//            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
//    @PostMapping(value = "addSubmarineTypeAndCategoryInfo")
//    public BaseResponse addSubmarineTypeAndCategoryInfo(@RequestBody String request){
//        ResponseCode code = ResponseCode.INSERT_ERROR;
//        try {
//            Boolean success = insertBasicDataService.addSubmarineTypeAndCategoryInfo(request);
//            if (success) {
//                code = ResponseCode.SUCCESS;
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
//        }
//        return BaseResponse.buildResponse().setCode(code).build();
//    }

    /**
     * 查询卫星类型
     *@author 徐佩
     *@date 2022/8/5 14:45
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询卫星类型")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getSatelliteTypeInfoList")
    public BaseResponse getSatelliteTypeInfoList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String satelliteTypeName = map.get("satelliteTypeName").toString();
        List<Map<String, Object>> list = getBasicDataService.getSatelliteTypeInfoList(satelliteTypeName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     *查询卫星类别
     *@author 徐佩
     *@date 2022/8/5 14:46
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询卫星类别")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getSatelliteCategoryList")
    public BaseResponse getSatelliteCategoryList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String satelliteCategoryName = map.get("satelliteCategoryName").toString();
        List<Map<String, Object>> list = getBasicDataService.getSatelliteCategoryInfoList(satelliteCategoryName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     * 添加卫星类型和种类关系
     *@author 徐佩
     *@date 2022/8/18 10:06
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
//    @ApiOperation(value = "添加卫星类型和种类关系")
//    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
//            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
//    @PostMapping(value = "addSatelliteTypeAndCategoryInfo")
//    public BaseResponse addSatelliteTypeAndCategoryInfo(@RequestBody String request){
//        ResponseCode code = ResponseCode.INSERT_ERROR;
//        try {
//            Boolean success = insertBasicDataService.addSatelliteTypeAndCategoryInfo(request);
//            if (success) {
//                code = ResponseCode.SUCCESS;
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
//        }
//        return BaseResponse.buildResponse().setCode(code).build();
//    }

    /**
     * 查询地面设施类型
     *@author 徐佩
     *@date 2022/8/5 14:45
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询地面设施类型")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getFacilityTypeInfoList")
    public BaseResponse getFacilityTypeInfoList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String facilityTypeName = map.get("facilityTypeName").toString();
        List<Map<String, Object>> list = getBasicDataService.getFacilityTypeInfoList(facilityTypeName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     *查询水面舰艇类别
     *@author 徐佩
     *@date 2022/8/5 14:46
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询水面舰艇类别")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getFacilityCategoryList")
    public BaseResponse getFacilityCategoryList(@RequestBody String request){
        Map<String,Object> map = null;
        try {
            map = JSONMAPPER.readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String facilityCategoryName = map.get("facilityCategoryName").toString();
        List<Map<String, Object>> list = getBasicDataService.getFacilityCategoryInfoList(facilityCategoryName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     * 添加水面舰艇类型和种类关系
     *@author 徐佩
     *@date 2022/8/18 10:06
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
//    @ApiOperation(value = "添加水面舰艇类型和种类关系")
//    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
//            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
//    @PostMapping(value = "addFacilityTypeAndCategoryInfo")
//    public BaseResponse addFacilityTypeAndCategoryInfo(@RequestBody String request){
//        ResponseCode code = ResponseCode.INSERT_ERROR;
//        try {
//            Boolean success = insertBasicDataService.addFacilityTypeAndCategoryInfo(request);
//            if (success) {
//                code = ResponseCode.SUCCESS;
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
//        }
//        return BaseResponse.buildResponse().setCode(code).build();
//    }
}