package com.hsfw.pmefficiencyanaly.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dto.efficiencyAnaly.EstimateResultParamDto;
import com.hsfw.dbmodule.dto.efficiencyAnaly.EstimateSystemDto;
import com.hsfw.dbmodule.dto.efficiencyAnaly.SystemCombatPlatformDto;
import com.hsfw.dbmodule.dto.efficiencyAnaly.SystemDirectedRelationDto;
import com.hsfw.dbmodule.entity.efficiencyAnaly.*;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.pmefficiencyanaly.service.EstimateSystemServer;
import com.hsfw.pmefficiencyanaly.service.ImportCSVManuallyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Api(tags = "评估体系")
@RestController
@RequestMapping("/estimate")
public class EstimateSystemController {
    @Autowired
    EstimateSystemServer estimateSystemServer;
    @Autowired
    ImportCSVManuallyService importCSVManuallyService;
    ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 新增并计算评估体系结果
     *
     * @param estimateSystem
     * @return
     * @date 2021-04-27
     * @author Ly
     */
    @ApiOperation(value = "评估体系新增")
    @RequestMapping(value = "insertEstimateSystem", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse insertEstimateSystem(@RequestBody @ApiParam EstimateSystem estimateSystem) {
        EstimateSystem estimateSystem1 = new EstimateSystem();
        try {
            estimateSystem1 = estimateSystemServer.insertEstimateSystem(estimateSystem);
        } catch (Exception e) {
            return BaseResponse.buildResponse().setMessage(e.getMessage()).setCode(409).build();
        }
        return BaseResponse.buildResponse().setCode(200).setObj(estimateSystem1).build();
    }

    /**
     * 计算评估体系
     *@author 徐佩
     *@date 2022/10/20 10:18
     *@param
     *@return
     */
    @ApiOperation(value = "计算评估体系")
    @RequestMapping(value = "calculateEstimateSystem", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse calculateEstimateSystem(@RequestBody @ApiParam EstimateSystem estimateSystem) {
        EstimateSystem estimateSystem1 = new EstimateSystem();
        try {
            estimateSystem1 = estimateSystemServer.calculateEstimateSystem(estimateSystem);
        } catch (Exception e) {
            return BaseResponse.buildResponse().setMessage(e.getMessage()).setCode(409).build();
        }
        return BaseResponse.buildResponse().setCode(200).setObj(estimateSystem1).build();
    }


    /**
     * 根据实验参数筛选评估体系结果
     *
     * @param estimateResultParamDto
     * @return
     * @author ly
     * @date 2021-04-27
     */
    @ApiOperation(value = "评估体系结果筛选")
    @RequestMapping(value = "getExperResultByParams", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse getExperResultByParams(@RequestBody @ApiParam EstimateResultParamDto estimateResultParamDto) {
        return BaseResponse.buildResponse().setObj(estimateSystemServer.selectExperResultByParams(estimateResultParamDto)).build();
    }

    /**
     * 查询评估体系信息
     *
     * @param
     * @return com.hsfw.dbmodule.utils.BaseResponse
     * @author 徐佩
     * @date 2021/4/16 15:24
     */
    @ApiOperation(value = "评估体系信息")
    @RequestMapping(value = "getEstimateSystem", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse getEstimateSystem() {
        return BaseResponse.buildResponse().setNewObj(estimateSystemServer.getEstimateSystem()).build();
    }

    /**
     * 删除评估体系，软删除
     *
     * @param estimateSystem
     * @return
     * @author Ly
     * @date 2021-04-17
     */
    @ApiOperation(value = "删除评估体系")
    @RequestMapping(value = "deleteEstimateSystem", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse deleteEstimateSystem(@RequestBody @ApiParam EstimateSystem estimateSystem) {

        try {
            if (null == estimateSystem.getId()) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
            }
            boolean b = estimateSystemServer.deleteEstimateSystem(estimateSystem);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(ResponseCode.DELETE_ERROR).build();
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setCode(ResponseCode.DELETE_ERROR).setMessage(e.getMessage()).build();
        }
    }


    /**
     * 更新评估体系
     *
     * @param estimateSystem
     * @return
     * @author Ly
     * @date 2021-04-22
     */
    @ApiOperation(value = "更新评估体系")
    @RequestMapping(value = "updateEstimateSystem", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse updateEstimateSystem(@RequestBody @ApiParam EstimateSystem estimateSystem) {

        try {
            if (null == estimateSystem.getId()) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
            }
            boolean b = estimateSystemServer.updateEstimateSystem(estimateSystem);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(ResponseCode.UPDATE_ERROR).build();
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setCode(ResponseCode.UPDATE_ERROR).setMessage(e.getMessage()).build();
        }
    }

    /**
     * @param estimateSystemSet
     * @return
     * @date 2021-04-22
     * @author Ly
     */
    @ApiOperation(value = "评估体系设置区域新增")
    @RequestMapping(value = "insertEstimateSystemSet", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse insertEstimateSystemSet(@RequestBody @ApiParam EstimateSystemSet estimateSystemSet) {

        return BaseResponse.buildResponse().setObj(estimateSystemServer.insertEstimateSystemSet(estimateSystemSet)).build();
    }

    /**
     * 删除评估体系区域设置
     *
     * @param estimateSystemSet
     * @return
     * @author Ly
     * @date 2021-04-17
     */
    @ApiOperation(value = "删除评估体系区域设置")
    @RequestMapping(value = "deleteEstimateSystemSet", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse deleteEstimateSystemSet(@RequestBody @ApiParam EstimateSystemSet estimateSystemSet) {

        try {
            if (null == estimateSystemSet.getId()) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
            }
            boolean b = estimateSystemServer.deleteEstimateSystemSet(estimateSystemSet);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(ResponseCode.DELETE_ERROR).build();
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setCode(ResponseCode.DELETE_ERROR).setMessage(e.getMessage()).build();
        }
    }

    /**
     * 更新评估体系区域
     *
     * @param estimateSystemSet
     * @return
     * @author Ly
     * @date 2021-04-17
     */
    @ApiOperation(value = "更新评估体系区域")
    @RequestMapping(value = "updateEstimateSystemSet", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse updateEstimateSystemSet(@RequestBody @ApiParam EstimateSystemSet estimateSystemSet) {


        return BaseResponse.buildResponse().setObj(estimateSystemServer.updateEstimateSystemSet(estimateSystemSet)).build();

    }

    /**
     * 手动导入蒙特卡洛数据
     * @return
     * @author xp
     * @date 2022-5-30
     */
    @ApiOperation(value = "保存蒙特卡洛数据到实验表")
    @RequestMapping(value = "experimentUpLoadFile", method = RequestMethod.POST)
    public BaseResponse experUpLoadFile(@RequestParam(value = "uploadFiles") MultipartFile uploadFiles, @RequestParam(value = "name") String name){
        return BaseResponse.buildResponse().setObj(importCSVManuallyService.upLoadFile(uploadFiles,name)).build();
    }

    /**
     *
     *@author 徐佩
     *@date 2022/6/1 9:14
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "手动导入蒙特卡洛数据")
    @RequestMapping(value = "importCSVManually", method = RequestMethod.POST)
    public BaseResponse importCSVManually(@RequestParam(value = "uploadFiles") MultipartFile uploadFiles, @RequestParam(value = "name") String name,@RequestParam(value = "experId") String experId){
        importCSVManuallyService.importCSVManually(uploadFiles,name,experId);
        return BaseResponse.buildResponse().setObj(200).build();
    }
    /**
     * 查询配置信息
     *@author 徐佩
     *@date 2022/6/1 9:14
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询配置信息")
    @PostMapping("queryConfigurationInfo")
    public BaseResponse queryConfigurationInfo(@RequestBody String request){
        List<Map<String,Object>> list = estimateSystemServer.queryConfigurationInfo(request);
        return BaseResponse.buildResponse().setObj(list).build();
    }

    /**
     * 修改配置对象列表
     *@author 徐佩
     *@date 2022/10/9 15:04
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "修改配置对象列表")
    @PostMapping("addConfigurationListInfo")
    public BaseResponse addConfigurationListInfo(@RequestBody String request ){
        List<Map<String,Object>> systemCombatPlatformList = null;
        try {
            systemCombatPlatformList = objectMapper.readValue(request, List.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        boolean b = estimateSystemServer.addConfigurationListInfo(systemCombatPlatformList);
        if (b) {
            return BaseResponse.buildResponse().setCode(ResponseCode.SUCCESS).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
        }
    }

    /**
     * 查询配置对象列表
     *@author 徐佩
     *@date 2022/10/9 15:23
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询配置对象列表")
    @PostMapping("queryConfigurationListInfo")
    public BaseResponse queryConfigurationListInfo(@RequestBody @ApiParam SystemCombatPlatform systemCombatPlatform){
        List<SystemCombatPlatform> list = estimateSystemServer.queryConfigurationListInfo(systemCombatPlatform);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

    /**
     * 删除配置对象列表
     *@author 徐佩
     *@date 2022/10/9 15:24
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "删除配置对象列表")
    @PostMapping("deleteConfigurationListInfo")
    public BaseResponse deleteConfigurationListInfo(@RequestBody @ApiParam SystemCombatPlatform systemCombatPlatform){
        boolean b = estimateSystemServer.deleteConfigurationListInfo(systemCombatPlatform);
        if (b) {
            return BaseResponse.buildResponse().setCode(ResponseCode.SUCCESS).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.DELETE_ERROR).build();
        }
    }

    /**
     * 查询单个指标计算结果
     *@author 徐佩
     *@date 2022/10/9 15:23
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询单个指标计算结果列表")
    @PostMapping("querySingleIndexListInfo")
    public BaseResponse querySingleIndexListInfo(@RequestBody @ApiParam SystemIndicatorCountResult systemIndicatorCountResult){
        List<SystemIndicatorCountResult> list = estimateSystemServer.querySingleIndexListInfo(systemIndicatorCountResult);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }
    /**
     * 保存单指标计算结果
     *@author 徐佩
     *@date 2022/10/13 11:12
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "保存单指标计算结果")
    @PostMapping("saveSingeIndexInfo")
    public BaseResponse saveSingeIndexInfo(@RequestBody @ApiParam SystemCombatPlatformDto systemCombatPlatformDto){
        Map<String,Object> map = estimateSystemServer.singeIndexInfo(systemCombatPlatformDto);
        return BaseResponse.buildResponse().setNewObj(map).build();
    }

    /**
     * 查询指标计算结果
     *@author 徐佩
     *@date 2022/10/13 11:13
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询指标计算后结果")
    @PostMapping("querySingeIndexResult")
    public BaseResponse querySingeIndexResult(@RequestBody @ApiParam SystemIndicatorCountResult systemIndicatorCountResult){
        Map<String,Object> map = estimateSystemServer.calculationIndex(systemIndicatorCountResult);
        return BaseResponse.buildResponse().setNewObj(map).build();
    }

    /**
     * 贝叶斯关系网络
     *@author 徐佩
     *@date 2022/10/18 15:50
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "新增贝叶斯关系网络")
    @PostMapping("addBayesInfo")
    public BaseResponse addBayesInfo(@RequestBody @ApiParam SystemDirectedRelationDto systemDirectedRelationDto){
        Map<String,Object> map = estimateSystemServer.addBayesInfo(systemDirectedRelationDto);
        return BaseResponse.buildResponse().setNewObj(map).build();
    }

    /**
     * 查询贝叶斯关系网络
     *@author 徐佩
     *@date 2022/10/18 15:50
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询贝叶斯关系网络")
    @PostMapping("queryBayesInfo")
    public BaseResponse queryBayesInfo(@RequestBody @ApiParam SystemDirectedRelation systemDirectedRelation){
        SystemDirectedRelationDto systemDirectedRelationDto = estimateSystemServer.queryBayesInfo(systemDirectedRelation);
        return BaseResponse.buildResponse().setNewObj(systemDirectedRelationDto).build();
    }
    /**
     * 计算贝叶斯网络
     *@author 徐佩
     *@date 2022/10/22 15:02
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "计算贝叶斯关系网络")
    @PostMapping("calculateBayes")
    public BaseResponse calculateBayes(@RequestBody @ApiParam SystemDirectedRelationDto systemDirectedRelationDto){
        Map<String,Object> map = estimateSystemServer.calculateBayes(systemDirectedRelationDto);
        return BaseResponse.buildResponse().setNewObj(map).build();
    }
    /**
     * 查询贝叶斯指标计算结果
     *@author 徐佩
     *@date 2022/10/22 15:02
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询贝叶斯指标计算结果")
    @PostMapping("queryBayesResult")
    public BaseResponse queryBayesResult(@RequestBody @ApiParam SystemBayesResult systemBayesResult){
        Map<String,Object> map = estimateSystemServer.queryBayesResult(systemBayesResult);
        return BaseResponse.buildResponse().setNewObj(map).build();
    }

    /**
     *计算可信度
     *@author 徐佩
     *@date 2022/10/24 19:54
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "计算可信度")
    @PostMapping("queryReliabilityAnalysis")
    public BaseResponse queryReliabilityAnalysis(@RequestBody @ApiParam SystemAnalysisOfCredibility systemAnalysisOfCredibility){
        Map<String,Object> map = estimateSystemServer.reliabilityAnalysis(systemAnalysisOfCredibility);
        return BaseResponse.buildResponse().setNewObj(map).build();
    }

    /**
     *查询可信度分析
     *@author 徐佩
     *@date 2022/10/24 19:54
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "可信度分析")
    @PostMapping("queryReliabilityAnalysisInfo")
    public BaseResponse queryReliabilityAnalysisInfo(@RequestBody @ApiParam SystemAnalysisOfCredibility systemAnalysisOfCredibility){
        SystemAnalysisOfCredibility systemAnalysisOfCredibility1 = estimateSystemServer.queryReliabilityAnalysisInfo(systemAnalysisOfCredibility);
        return BaseResponse.buildResponse().setNewObj(systemAnalysisOfCredibility1).build();
    }

    /**
     * 计算敏感因素分析
     *@author 徐佩
     *@date 2022/12/28 10:53
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "计算敏感因素分析")
    @PostMapping("calculateAnalysisOfFactor")
    public BaseResponse calculateAnalysisOfFactor(@RequestBody @ApiParam EstimateResultParamDto estimateResultParamDto) {
        return BaseResponse.buildResponse().setNewObj(estimateSystemServer.calculateAnalysisOfFactor(estimateResultParamDto)).build();
    }

    /**
     * 查询敏感因素分析结果
     *@author 徐佩
     *@date 2023/1/3 14:52
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询敏感因素分析结果")
    @PostMapping("queryAnalysisOfFactor")
    public BaseResponse queryAnalysisOfFactor(@RequestBody @ApiParam EstimateResultParamDto estimateResultParamDto) {
        return BaseResponse.buildResponse().setNewObj(estimateSystemServer.queryAnalysisOfFactor(estimateResultParamDto)).build();
    }
    /**
     * 交互作用分析
     *@author 徐佩
     *@date 2022/12/28 10:53
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "交互作用分析")
    @PostMapping("calculateInteractive")
    public BaseResponse calculateInteractive(@RequestBody @ApiParam String request) {
        return BaseResponse.buildResponse().setNewObj(estimateSystemServer.calculateInteractive(request)).build();
    }

    /**
     * 仿真结果
     *@author 徐佩
     *@date 2022/12/28 10:53
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "仿真结果")
    @PostMapping("queryExperResultByParams")
    public BaseResponse queryExperResultByParams(@RequestBody @ApiParam EstimateResultParamDto estimateResultParamDto) {
        return BaseResponse.buildResponse().setNewObj(estimateSystemServer.queryExperResultByParams(estimateResultParamDto)).build();
    }
    /**
     * 查询交互作用分析结果
     *@author 徐佩
     *@date 2022/12/30 16:38
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询交互作用分析结果")
    @PostMapping("queryInteractiveInfo")
    public BaseResponse queryInteractiveInfo(@RequestBody @ApiParam String request) {
        return BaseResponse.buildResponse().setNewObj(estimateSystemServer.queryInteractiveInfo(request)).build();
    }
    /**
     * 查询因素列表
     *@author 徐佩
     *@date 2023/1/3 15:19
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询因素列表")
    @PostMapping("queryFactorList")
    public BaseResponse queryFactorList(@RequestBody @ApiParam EstimateResultParamDto estimateResultParamDto) {
        return BaseResponse.buildResponse().setNewObj(estimateSystemServer.queryFactorList(estimateResultParamDto)).build();
    }

    /**
     * 查询效用曲线图
     *@author 徐佩
     *@date 2023/1/3 15:23
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询效用曲线")
    @PostMapping("queryUtilityCurveInfo")
    public BaseResponse queryUtilityCurveInfo(@RequestBody @ApiParam EstimateResultParamDto estimateResultParamDto) {
        return BaseResponse.buildResponse().setNewObj(estimateSystemServer.queryUtilityCurveInfo(estimateResultParamDto)).build();
    }
    /**
      * 查询方案列表
      *@author xupei
      *@date 2024/2/21 10:25
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "查询方案列表")
    @GetMapping("queryPlanList")
    public BaseResponse queryPlanList(@ApiParam EstimateSystemDto estimateSystemDto) {
        return BaseResponse.buildResponse().setNewObj(estimateSystemServer.queryPlanList(estimateSystemDto)).build();
    }
}