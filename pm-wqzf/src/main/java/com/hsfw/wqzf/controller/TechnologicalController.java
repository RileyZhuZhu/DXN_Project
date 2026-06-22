package com.hsfw.wqzf.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.hsfw.dbmodule.dto.wqzf.EnergyTechnologicalDto;
import com.hsfw.dbmodule.dto.wqzf.MultiAnalysisDto;
import com.hsfw.dbmodule.dto.wqzf.MultiAnalysisDto.MultAnalysisSourceDto;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.vo.wqzf.EnergyTechnologicalMetricVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyTechnologicalVo;
import com.hsfw.dbmodule.vo.wqzf.TechnologicalVo;
import com.hsfw.dbmodule.vo.wqzf.TreeVo;
import com.hsfw.wqzf.service.EnergyTechnologicalService;
import com.hsfw.wqzf.service.TechnologicalAnalyseService;

/**
 * @title 技术点相关控制器
 * @description 提供对技术点相关的RESTful API接口
 * @author huangyy
 * @date 2025年12月11日
 * @version 1.0
 */
@Api(tags = "技术点相关接口")
@RestController
@RequestMapping("/wqzf/technological")
public class TechnologicalController{

    @Autowired
    TechnologicalAnalyseService technologicalAnalyseService;
    @Autowired
    EnergyTechnologicalService technologicalService;

    /**
     * @title 查询所有技术点
     * @description 查询所有技术点的信息
     * @return 所有技术点的信息列表
     */
    @ApiOperation(value = "查询所有技术点")
    @GetMapping("/getList")
    public BaseResponse getTechnologicalList() {
        List<EnergyTechnologicalVo> voList = technologicalService.getKeyTechnologicalPoints();
        return BaseResponse.buildResponse().setObj(voList).build();
    }

    @ApiOperation(value = "添加关键技术点")
    @GetMapping("/addTechnologicalPoint")
    public BaseResponse addTechnologicalPoint(@RequestParam String name) {
        if (name == null || name.isEmpty()) {
            return BaseResponse.buildResponse().setObj(null).setMessage("请输入技术点名称").build();
        }
        int id = technologicalService.addTechnologicalPoint(name);
        return BaseResponse.buildResponse().setObj(id).setMessage("添加成功").build();
    }

    /**
     * @title 技术点指标树
     * @description 查询所有技术点的指标树
     * @return 所有技术点的指标树
     */
    @ApiOperation(value = "技术点指标树")
    @PostMapping("/getMetricTree")
    public BaseResponse getMetricTree(@RequestBody TechnologicalVo vo) {
        List<EnergyTechnologicalMetricVo> metricTree = technologicalService.queryMetricTree();
        return BaseResponse.buildResponse().setObj(metricTree).build();
    }

    /**
     * @title 统计所有技术点
     * @description 展示技术点各项指标得分
     * @return 技术点各项指标得分（柱形图）
     */
    @ApiOperation(value = "统计所有技术点(Top5-柱形图)")
    @PostMapping("/selectTopFive")
    public BaseResponse countAllTechPoints(@RequestBody EnergyTechnologicalDto dto) {
        if (dto.getType() == null || dto.getType().isEmpty()) {
            return BaseResponse.buildResponse().setObj(null).setMessage("请选择技术点类型").build();
        } else if (!dto.getType().equals("innovation") && !dto.getType().equals("maturity")
                && !dto.getType().equals("enhance")) {
            return BaseResponse.buildResponse().setObj(null).setMessage("请选择正确的技术点类型").build();
        }
        Map<String, Object> chartData = technologicalService.getTopFiveForChart(dto.getType());
        if (chartData == null || chartData.isEmpty()) {
            return BaseResponse.buildResponse().setObj(null).setMessage("未查询到技术点数据").build();
        }
        return BaseResponse.buildResponse().setObj(chartData).build();
    }

    /**
     * @title 技术点占比
     * @description 查询所有技术点的占比
     * @return 所有技术点的占比(饼图)
     */
    @ApiOperation(value = "统计所有技术点(占比-饼图)")
    @PostMapping("/proportion")
    public BaseResponse techPointsProportion() {
        List<Map<String, Object>> result = technologicalService.techPointsProportion();
        return BaseResponse.buildResponse().setObj(result).build();
    }

    /**
     * @title 技术点对比分析
     * @description 对比多个技术点的指标得分
     * @param vo 技术点对比分析参数
     * @return 技术点对比分析结果（柱形图）
     */
    @ApiOperation(value = "单技术点对比分析")
    @PostMapping("/singleAnalysis")
    public BaseResponse technologicalAnalysis(@RequestBody TechnologicalVo vo) {
        Map<String,Object> result = technologicalAnalyseService.technologicalAnalysis(vo);
        return BaseResponse.buildResponse().setObj(result).build();
    }

    // /**
    // * @title 多技术点对比分析
    // * @description 对比多个技术点的指标得分
    // * @param vo 多技术点对比分析参数
    // * @return 多技术点对比分析结果（柱形图）
    // */
    // @ApiOperation(value = "多技术点对比分析")
    // @PostMapping("/addMultiAnalysis")
    // public BaseResponse multiAnalysis(@RequestBody MultiAnalysisDto vo) {
    // technologicalService.addMultiAnalysis(vo);
    // return BaseResponse.buildResponse().setObj("添加成功").build();
    // }

    /**
     * @title 多技术点对比分析
     * @description 获取对比多个技术点的默认指标得分，用户客户修改确认
     * @param vo 多技术点对比分析参数
     * @return 多个技术点的默认指标得分
     */
    @ApiOperation(value = "多技术点对比-查询评估指标")
    @PostMapping("/getAnalysisTarget")
    public BaseResponse getAnalysisTarget(@RequestBody MultiAnalysisDto dto) {
        return BaseResponse.buildResponse().setObj(technologicalService.getAnalysisTarget(dto)).build();
    }

    @ApiOperation(value = "获取应用场景中技术点")
    @PostMapping("/getScenarioTechnological")
    @ApiResponses({
         @ApiResponse(code = 200, message = "查询成功", response = TreeVo.class),
    })
    public BaseResponse getScenarioTechnological(@RequestBody MultiAnalysisDto dto){
        return BaseResponse.buildResponse().setObj(technologicalService.getScenarioTechnological(dto)).build();

    }

    @ApiOperation(value = "执行对比评估")
    @PostMapping("/getAnalysisList")
    public BaseResponse getAnalysisList(@RequestBody MultAnalysisSourceDto dto) {
        return BaseResponse.buildResponse().setObj(technologicalService.getAnalysisList(dto)).build();
    }

    @ApiOperation(value = "技术点创新水平分析")
    @PostMapping("/technologicalInnovation")
    public BaseResponse technologicalInnovation(@RequestBody TechnologicalVo vo) {
        return BaseResponse.buildResponse().setObj(technologicalAnalyseService.technologicalAnalysis(vo)).build();
    }

}
