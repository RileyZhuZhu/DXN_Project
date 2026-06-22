package com.hsfw.wqzf.controller;

import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;
import com.hsfw.wqzf.service.DbService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * @title 专题指标控制器
 * @description 提供对专题指标的RESTful API接口
 * @author huangyy
 * @date 2025年12月12日
 * @version 1.0
 */
@Api(tags = "数据库管理相关接口")
@RestController
@RequestMapping("/wqzf/db")
public class DbServiceController {

    @Autowired
    DbService dbService;

    @ApiOperation("数据库管理")
    @PostMapping("/db")
    public BaseResponse postMethodName(@RequestBody ConditionVo vo) {
        Map<String, Object> result = dbService.searchDb(vo);
        return BaseResponse.buildResponse().setObj(result).build();
    }

    /**
     * @title 导出为Word文档
     * @description 根据传入的ID列表和类型，将专题指标数据导出为Word文档
     * @param vo       条件对象，包含需要导出的ID列表和文档类型
     * @param response HTTP响应对象，用于将导出的Word文档写入输出流
     * @throws Exception 导出过程中可能抛出的异常
     */
    @ApiOperation("导出为Word文档")
    @PostMapping("/exportToWord")
    public void exportToWord(@RequestBody ConditionVo vo, HttpServletResponse response) throws Exception {
        dbService.exportToWord(vo, response);
    }
    
    /**
     * @title 导出为数据库
     * @description 根据传入的条件对象，将专题指标数据导出到数据库
     * @param vo       条件对象，包含导出所需的参数
     * @param response HTTP响应对象，用于返回导出结果或异常信息
     * @throws Exception 导出过程中可能抛出的异常
     */
    @ApiOperation("导出为数据库")
    @PostMapping("/exportToDb")
    public void exportToDb(@RequestBody ConditionVo vo, HttpServletResponse response) throws Exception {
        dbService.exportToDb(vo, response);
    }

    @ApiOperation("删除数据")
    @PostMapping("/del")
    public BaseResponse del(@RequestBody ConditionVo vo) {
        dbService.delDb(vo);
        return BaseResponse.buildResponse().setObj("删除成功").build();
    }
   
}
