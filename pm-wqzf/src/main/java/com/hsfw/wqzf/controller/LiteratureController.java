package com.hsfw.wqzf.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hsfw.wqzf.service.mongodb.LiteratureService;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;
import com.hsfw.wqzf.service.SpecialTopicIndexService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * @title 文献相关接口
 * @description 提供对文献相关接口的RESTful API接口
 * @author huangyy
 * @date 2026年1月21日
 * @version 1.0
 */
@Api(tags = "文献库相关接口")
@RestController
@RequestMapping("/wqzf/literature")
public class LiteratureController {

    @Autowired
    LiteratureService literatureService;
    @Autowired
    SpecialTopicIndexService specialTopicIndexService;


    /**
     * @title 高级检索文献数据
     * @description 根据专题指标进行高级检索文献数据（mongodb数据）
     * @return 符合条件的文献数据
     */
    @ApiOperation("高级检索文献数据")
    @PostMapping("/advancedRetrieveLiteratureData")
    public BaseResponse advancedRetrieveLiteratureData(@RequestBody ConditionVo conditionVO) {
        Map<String, Object> result = literatureService.queryLiterature(conditionVO);
        return BaseResponse.buildResponse().setObj(result).build();
    }

    /**
     * @title 删除文献
     * @description 删除文献（mongodb数据）
     * @return 删除结果
     */
    @ApiOperation("删除文献")
    @PostMapping("/delRetrieveLiterature")
    public BaseResponse delRetrieveLiterature(@RequestBody ConditionVo vo) {
        literatureService.deleteByIds(vo.getIds());
        return BaseResponse.buildResponse().setObj("删除成功").build();
    }

}
