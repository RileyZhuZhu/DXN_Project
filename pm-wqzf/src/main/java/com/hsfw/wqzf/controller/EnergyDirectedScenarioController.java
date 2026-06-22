package com.hsfw.wqzf.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hsfw.dbmodule.dto.wqzf.EnergyDirectedScenarioDetailDto;
import com.hsfw.dbmodule.dto.wqzf.EnergyDirectedScenarioQueryDto;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.vo.wqzf.EnergyDirectedScenarioDetailVo;
import com.hsfw.dbmodule.vo.wqzf.WeaponAndTechnologicalVo;
import com.hsfw.wqzf.service.EnergyDirectedScenarioService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * @title 定向场景控制器
 * @description 提供对定向场景相关的RESTful API接口
 * @author huangyy
 * @date 2025年12月12日
 * @version 1.0
 */
@Api(tags = "定向场景-适配度接口")
@RestController 
@RequestMapping("/wqzf/directedScenario")
public class EnergyDirectedScenarioController {

    @Autowired
    private EnergyDirectedScenarioService scenarioService;

    /**
     * @title 查询定向场景
     * @description 查询所有定向场景
     * @return 定向场景列表
     */
    @ApiOperation(value = "查询所有定向场景")
    @PostMapping("/queryScenarioAll")
    public BaseResponse queryAllDirectedScenarios(@RequestBody EnergyDirectedScenarioQueryDto dto) {
        Map<String,Object> result = scenarioService.queryAll(dto);
        return BaseResponse.buildResponse().setObj(result).build();
    }


    /**
     * @title 添加定向场景详情
     * @description 添加新的定向场景详情
     * @param dto 定向场景DTO
     * @return 添加结果
     */
    @ApiOperation(value = "添加定向场景详情")
    @PostMapping("/addScenarioDetail")
    public BaseResponse addScenarioDetail(@RequestBody EnergyDirectedScenarioDetailDto dto) {
        Map<String,Object> result = scenarioService.addScenarioDetail(dto);
        return BaseResponse.buildResponse().setObj(result).build();
    }

    /**
     * @title 查询定向场景详情
     * @description 查询指定定向场景的详细信息
     * @param scenarioId 定向场景ID
     * @return 定向场景详情
     */
    @ApiOperation(value = "查询指定定向场景详情")
    @PostMapping("/queryScenarioDetail")
    @ApiResponses({
        @ApiResponse(code = 200, message = "操作成功", response = EnergyDirectedScenarioDetailVo.class),
    })
    public BaseResponse queryDirectedScenarioDetail(@RequestBody EnergyDirectedScenarioQueryDto dto) {
        EnergyDirectedScenarioDetailVo detailVo = scenarioService.queryDetailById(dto.getId());
        return BaseResponse.buildResponse().setObj(detailVo).build();
    }

    @ApiOperation(value = "计算适配度")
    @ApiResponses({
        @ApiResponse(code = 200, message = "操作成功", response = EnergyDirectedScenarioDetailDto.class),
    })
    @PostMapping("calculateAdaptation")
    public BaseResponse calculateAdaptation(@RequestBody EnergyDirectedScenarioDetailDto dto) {
        EnergyDirectedScenarioDetailDto detailDto = scenarioService.calculateAdaptation(dto);
        return BaseResponse.buildResponse().setObj(detailDto).build();
    }

     /**
     * @title 更新定向场景
     * @description 更新指定定向场景的信息
     * @param dto 定向场景DTO
     * @return 更新结果
     */
    @ApiOperation(value = "更新定向场景")
    @PostMapping("/updateScenario")
    public BaseResponse updateDirectedScenario(@RequestBody EnergyDirectedScenarioDetailDto dto) {
        Map<Integer,Object> resulMap =  scenarioService.updScenarioDetail(dto);
        return BaseResponse.buildResponse().setObj(resulMap).build();
    }

     /**
     * @title 删除定向场景
     * @description 删除指定定向场景
     * @param scenarioId 定向场景ID
     * @return 删除结果
     */
    @ApiOperation(value = "删除定向场景")
    @PostMapping("/deleteScenario")
    public BaseResponse deleteDirectedScenario(@RequestBody EnergyDirectedScenarioQueryDto dto) {
        Integer num = scenarioService.batchDelByIds(dto.getIds());
        return BaseResponse.buildResponse().setObj(num).setMessage("成功删除【"+num+"】条记录").build();
    }

    @ApiOperation(value = "选择定向能武器和相关技术点")
    @ApiResponses({
        @ApiResponse(code = 200, message = "查询成功",response = WeaponAndTechnologicalVo.class)
    })
    @PostMapping("/getWeaponAndTechnological")
    public BaseResponse getWeaponAndTechnological() {
        WeaponAndTechnologicalVo  vo = scenarioService.getWeaponAndTechnological();
        return BaseResponse.buildResponse().setObj(vo).build();
    }
    


    public void setScenarioService(EnergyDirectedScenarioService scenarioService) {
        this.scenarioService = scenarioService;
    }

    public EnergyDirectedScenarioService getScenarioService() {
        return scenarioService;
    }
}
