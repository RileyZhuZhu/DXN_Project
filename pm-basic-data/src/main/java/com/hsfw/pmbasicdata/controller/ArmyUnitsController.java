package com.hsfw.pmbasicdata.controller;

import com.hsfw.dbmodule.dto.armyUnits.BattleFrameArmDto;
import com.hsfw.dbmodule.dto.armyUnits.EntityDataDto;
import com.hsfw.dbmodule.entity.armyUnits.BattleFrameArm;
import com.hsfw.dbmodule.entity.armyUnits.BattleFrameDir;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.pmbasicdata.aop.RolePermitted;
import com.hsfw.pmbasicdata.service.ArmyUnitsService;
import io.swagger.annotations.*;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;

@Api(tags = "部队编制")
@RestController
@RequestMapping("/armyUnits/")
public class ArmyUnitsController {

    @Autowired
    ArmyUnitsService armyUnitsService;

    /**
     * 查询部队编制树
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @RequestMapping(value = "getArmyTreeMenu", method = RequestMethod.POST)
    @ApiOperation(value = "查询部队编制树", notes = "返回部队编制树节点")
    public BaseResponse getArmyTreeMenu(@RequestBody @ApiParam BattleFrameDir battleFrameDir) { 
        return BaseResponse.buildResponse().setObj(armyUnitsService.getArmyTreeMenu(battleFrameDir)).build();
    }

    /**
     * 查询编制数据
     *
     * @param battleFrameArmDto
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @RequestMapping(value = "getArmyData", method = RequestMethod.POST)
    @ApiOperation(value = "查询编制数据", notes = "返回部队编制数据")
    public BaseResponse getArmyData(@RequestBody @ApiParam BattleFrameArmDto battleFrameArmDto) {
        return BaseResponse.buildResponse().setObj(armyUnitsService.getArmyData(battleFrameArmDto)).build();
    }

    /**
     * 新增部队编制节点数据
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @RolePermitted(roleList = {"admin","leader"})
    @RequestMapping(value = "insertArmyTreeNode", method = RequestMethod.POST)
    @ApiOperation(value = "新增部队编制节点", notes = "")
    public BaseResponse insertArmyTreeNode(@RequestBody @ApiParam BattleFrameDir battleFrameDir) {
        ResponseCode code = ResponseCode.INSERT_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            Boolean success = armyUnitsService.insertArmyTreeNode(battleFrameDir);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setMessage(e.getMessage()).setCode(409).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * 更新部队编制节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @RolePermitted(roleList = {"admin","leader"})
    @RequestMapping(value = "updateArmyTreeNode", method = RequestMethod.POST)
    @ApiOperation(value = "更新部队编制节点", notes = "")
    public BaseResponse updateArmyTreeNode(@RequestBody @ApiParam BattleFrameDir battleFrameDir) {
        ResponseCode code = ResponseCode.UPDATE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            Boolean success = armyUnitsService.updateArmyTreeNode(battleFrameDir);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setMessage(e.getMessage()).setCode(411).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * @author 邓康欣
     * @date 20200125
     * @description 左侧树修改节点排序，上/下移
     * @param guid 选中的节点编号
     * @param parentGUID 选中节点的父节点编号
     * @param moveSignal 操作信号值，1代表上移，-1代表下移
     * @return 修改节点排序成功与否
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "左侧树修改节点排序，上/下移")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "id", paramType = "query", value = "选中节点编号", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "parentId", paramType = "query", value = "选中节点的父节点编号", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "moveSignal", paramType = "query", value = "操作信号值", dataType = "Integer", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "tree-node-order", method = RequestMethod.PUT)
    public BaseResponse updateTreeNodeOrder(String guid, String parentGUID, Integer moveSignal) {
        if (StringUtils.isEmpty(guid)|| ObjectUtils.isEmpty(moveSignal) || StringUtils.isEmpty(parentGUID)) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            boolean b = armyUnitsService.updateTreeNodeOrder(guid, parentGUID, moveSignal);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(ResponseCode.UPDATE_ERROR).build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(ResponseCode.UPDATE_ERROR).setMessage(e.getMessage()).build();
        }
    }

    /**
     * 删除部队编制节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @RolePermitted(roleList = {"admin","leader"})
    @RequestMapping(value = "deleteArmyTreeNode", method = RequestMethod.POST)
    @ApiOperation(value = "删除部队编制节点", notes = "")
    public BaseResponse deleteArmyTreeNode(@RequestBody @ApiParam BattleFrameDir battleFrameDir) {
        ResponseCode code = ResponseCode.DELETE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            Boolean success = armyUnitsService.deleteArmyTreeNode(battleFrameDir);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setMessage(e.getMessage()).setCode(410).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * 新增部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @RolePermitted(roleList = {"admin","leader"})
    @RequestMapping(value = "insertArmyData", method = RequestMethod.POST)
    @ApiOperation(value = "新增部队编制数据", notes = "")
    public BaseResponse insertArmyData(@RequestBody @ApiParam BattleFrameArm battleFrameArm) {
        ResponseCode code = ResponseCode.INSERT_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            Boolean success = armyUnitsService.insertArmyData(battleFrameArm);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setMessage(e.getMessage()).setCode(409).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * 更新部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @RolePermitted(roleList = {"admin","leader"})
    @RequestMapping(value = "updateArmyData", method = RequestMethod.POST)
    @ApiOperation(value = "更新部队编制数据", notes = "")
    public BaseResponse updateArmData(@RequestBody @ApiParam BattleFrameArm battleFrameArm) {
        ResponseCode code = ResponseCode.UPDATE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            Boolean success = armyUnitsService.updateArmyData(battleFrameArm);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setMessage(e.getMessage()).setCode(411).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * 删除部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @RolePermitted(roleList = {"admin","leader"})
    @RequestMapping(value = "deleteArmyData", method = RequestMethod.POST)
    @ApiOperation(value = "删除部队编制数据", notes = "")
    public BaseResponse deleteArmData(@RequestBody @ApiParam BattleFrameArm battleFrameArm) {
        ResponseCode code = ResponseCode.DELETE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            Boolean success = armyUnitsService.deleteArmyData(battleFrameArm);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setMessage(e.getMessage()).setCode(410).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * 查询六大实体数据列表
     *
     * @param entityDataDto
     * @return
     * @author Ly
     * @DATE 2021-01-13
     */
    @RequestMapping(value = "getEntityData", method = RequestMethod.POST)
    @ApiOperation(value = "查询六大实体数据列表", notes = "返回六大实体数据列表")
    public BaseResponse getEntityData(@RequestBody @ApiParam EntityDataDto entityDataDto) {
        return BaseResponse.buildResponse().setObj(armyUnitsService.getEntityData(entityDataDto)).build();
    }

    /**
     * 查询编制详情
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-15
     */
    @RequestMapping(value = "getArmyDetailData", method = RequestMethod.POST)
    @ApiOperation(value = "查询查询编制详情", notes = "返回查询编制详情")
    public BaseResponse getArmyDetailData(@RequestBody @ApiParam BattleFrameDir battleFrameDir) {
        return BaseResponse.buildResponse().setObj(armyUnitsService.getArmyDetailData(battleFrameDir)).build();
    }


}
