package com.hsfw.pmbasicdata.controller;

import com.hsfw.dbmodule.entity.sys.SysDictDO;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.pmbasicdata.service.DictServer;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * 数据字典管理
 * @author xp
 * @date 2024/12/17 16:59
 * @param null
 * @return null
 */
@RestController
@Api(tags = "数据字典管理", description = "数据字典管理")
@RequestMapping("/dict/")
public class DictController {
    private Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    DictServer dictServer;

    /**
     * 查询字典列表
     * @author xp
     * @date 2024/12/17 16:59
     * @param sysDictDO
     * @return com.hsfw.dbmodule.utils.BaseResponse
     */
    @RequestMapping(value = "getDictList", method = RequestMethod.POST)
    @ApiOperation(value = "查询字典列表", notes = "返回字典列表")
    public BaseResponse getDictList(@RequestBody @ApiParam SysDictDO sysDictDO) {
        return BaseResponse.buildResponse().setNewObj(dictServer.findDictList(sysDictDO)).build();
    }



    public Logger getLogger() {
        return logger;
    }

    public void setLogger(Logger logger) {
        this.logger = logger;
    }
}
