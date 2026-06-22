package com.hsfw.wqzf.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hsfw.wqzf.service.mongodb.PatentService;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@Api(tags = "专利库相关接口")
@RestController
@RequestMapping("/wqzf/patents")
public class PatentController {

    @Autowired
    PatentService patentService;

    /**
     * @title 高级检索专利数据
     * @description 根据专题指标进行高级检索专利数据（mongodb数据）
     * @return 符合条件的专利数据
     */
    @ApiOperation("高级检索专利数据")
    @PostMapping("/advancedRetrievePatentData")
    public BaseResponse advancedRetrievePatentData(@RequestBody ConditionVo conditionVO) {
        Map<String, Object> result = patentService.queryPatent(conditionVO);
        return BaseResponse.buildResponse().setObj(result).build();
    }

    /**
     * @title 删除专利
     * @description 删除专利（mongodb数据）
     * @return 删除结果
     */
    @ApiOperation("删除专利")
    @PostMapping("/delRetrievePatent")
    public BaseResponse delRetrievePatent(@RequestBody ConditionVo vo) {
        patentService.deleteByIds(vo.getIds());
        return BaseResponse.buildResponse().setObj("删除成功").build();
    }
}
