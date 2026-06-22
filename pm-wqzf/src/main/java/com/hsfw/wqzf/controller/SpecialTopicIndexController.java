package com.hsfw.wqzf.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hsfw.dbmodule.dto.wqzf.BasicCountDto;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.vo.wqzf.BasicCountVo;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;
import com.hsfw.wqzf.service.SpecialTopicIndexService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

/**
 * @title 专题指标控制器
 * @description 提供对专题指标的RESTful API接口
 * @author huangyy
 * @date 2025年12月12日
 * @version 1.0
 */
@Api(tags = "专题库相关接口")
@RestController
@RequestMapping("/wqzf/specialTopicIndex")
public class SpecialTopicIndexController {

    @Autowired
    SpecialTopicIndexService specialTopicIndexService;

    /**
     * @title 情报专题数据库统计
     * @description 统计情报专题数据库中的指标数据
     * @return 情报专题数据库统计结果
     */
    @ApiOperation("情报专题数据库统计")
    @ApiResponses({
            @ApiResponse(code = 200, message = "查询成功", response = BasicCountVo.class),
    })
    @GetMapping("/intelligenceDataCount")
    public BaseResponse intelligenceDataCount() {
        BasicCountVo basicCountVo = specialTopicIndexService.intelligenceDataCount();
        return BaseResponse.buildResponse().setObj(basicCountVo).build();
    }

     /**
     * @title 基础数据菜单列表
     * @description 基础数据菜单列表
     * @return 基础数据菜单列表
     */
    @ApiOperation("基础数据菜单")
    @ApiResponses({
            @ApiResponse(code = 200, message = "查询成功", response = BasicCountVo.class),
    })
    @GetMapping("/basicMenu")
    public BaseResponse basicMenu() {
        List<Map<String,Object>> result = specialTopicIndexService.menuTree();
        return BaseResponse.buildResponse().setObj(result).build();
    }

    /**
     * @title 装备总览
     * @description 统计装备总览
     * @return 装备总览结果
     */
    @ApiOperation("装备总览")
    @ApiResponses({
            @ApiResponse(code = 200, message = "查询成功", response = BasicCountVo.class),
    })
    @PostMapping("/basicCount")
    public BaseResponse basicCount(@RequestBody BasicCountDto basicCountDto) {
        Map<String,Object> basicCountVo = specialTopicIndexService.basicCount(basicCountDto);
        return BaseResponse.buildResponse().setObj(basicCountVo).build();
    }

    

    /**
     * @title 获取文件出处下拉
     * @description 获取文件出处下拉
     * @return 获取文件出处下拉
     */
    @ApiOperation("获取出处列表")
    @GetMapping("/getPublishers")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "type",value = "文档类型 literature：文献、patent：专利")
    })
    public BaseResponse getPublisherList(@RequestParam("type") String type) {
        List<String> result = specialTopicIndexService.getPublishers(type);
        return BaseResponse.buildResponse().setObj(result).build();
    }

    /**
     * @title 导出为Word文档
     * @description 根据传入的ID列表和类型，将专题指标数据导出为Word文档
     * @param vo 条件对象，包含需要导出的ID列表和文档类型
     * @param response HTTP响应对象，用于将导出的Word文档写入输出流
     * @throws Exception 导出过程中可能抛出的异常
     */
    @ApiOperation("导出为Word文档")
    @PostMapping("/exportToWord")
    public void exportToWord(@RequestBody ConditionVo vo, HttpServletResponse response) throws Exception {
        specialTopicIndexService.exportToWord(vo.getIds(),vo.getType(), response);
    }

    
    /**
     * @title 导出MongoDB备份格式
     * @description 根据传入的ID列表，将专题指标数据导出为MongoDB备份格式
     * @param vo 条件对象，包含需要导出的ID列表
     * @param response HTTP响应对象，用于将导出的MongoDB备份数据写入输出流
     * @throws Exception 导出过程中可能抛出的异常
     */
    @ApiOperation("导出MongoDB备份格式")
    @PostMapping("/exportDBBackup")
    public void exportMongoDBBackup(@RequestBody ConditionVo vo, HttpServletResponse response) throws Exception {
        specialTopicIndexService.exportDBBackup(vo.getIds(), vo.getType(), response);
    }


}