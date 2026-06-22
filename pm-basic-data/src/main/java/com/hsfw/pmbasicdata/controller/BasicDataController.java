package com.hsfw.pmbasicdata.controller;

import cn.hutool.core.io.resource.ClassPathResource;
import cn.hutool.core.io.resource.Resource;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dto.base.EntityTypeDto;
import com.hsfw.dbmodule.entity.base.BaseentitydirDo;
import com.hsfw.dbmodule.entity.base.SensorTypeRoleRelationDO;
import com.hsfw.dbmodule.entity.base.linetable.propulsion.Datapropulsionperformance;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.pmbasicdata.aop.RolePermitted;
import com.hsfw.pmbasicdata.service.*;
import com.hsfw.pmbasicdata.utils.JsonUtils;
import com.hsfw.pmbasicdata.utils.SystemUtils;
import io.swagger.annotations.*;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.util.ObjectUtils;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Api(tags = "基础数据模块")
@RestController
@RequestMapping("/basic-data/")
public class BasicDataController {
    @Autowired
    GetBasicDataService getBasicDataService;
    @Autowired
    UpdateBasicDataService updateBasicDataService;
    @Autowired
    InsertBasicDataService insertBasicDataService;
    @Autowired
    DeleteBasicDataService deleteBasicDataService;

    @Autowired
    ImportDataService importDataService;

    @Autowired
    EquipDataService equipDataService;

    @Autowired
    TreeDataService treeDataService;

    @Autowired
    ExportDataService exportDataService;

    @Autowired
    ContrastCompentService contrastCompentService;

    @Autowired
    ApplyPrivateDateService applyPrivateDateService;
    @Autowired
    SystemUtils systemUtils;



    @ApiOperation(value = "树形菜单")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "parentID", paramType = "query", value = "当前节点ID", dataType = "string", defaultValue = "-1", required = true),
                    @ApiImplicitParam(name = "ifAllNode", paramType = "query", value = "是否获取所有子节点", dataType = "string", defaultValue = "YES", required = true)
            }
    )
    @GetMapping("tree-menu")
    public BaseResponse getTreeMenuByParentId(@RequestParam(value = "parentID") String parentID,
                                              @RequestParam(value = "ifAllNode") String ifAllNode,
                                              @RequestParam(value = "treeType") String treeType) {
        return BaseResponse.buildResponse().setObj(treeDataService.getTreeMenuByNodeID(parentID, ifAllNode, treeType)).build();
    }
    /**
     *获取基础数据模块左侧目录树
     * @author xp
     * @date 2024/12/17 16:52
     * @param treeType
     * @param tableName
     * @param parentId
     * @param startPage
     * @param pagNum
     * @param countryNum
     * @param name
     * @param id
     * @param flag
     * @return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "表格数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "tableName", paramType = "query", value = "表格实体名", dataType = "string", defaultValue = "dataaircraft", required = true),
                    @ApiImplicitParam(name = "parentId", paramType = "query", value = "父类id（多个以逗号分隔）", dataType = "string", defaultValue = "16,17", required = true),
                    @ApiImplicitParam(name = "startPage", paramType = "query", value = "开始页", dataType = "int", defaultValue = "1", required = true),
                    @ApiImplicitParam(name = "pagNum", paramType = "query", value = "每页条数", dataType = "int", defaultValue = "30", required = true),
                    @ApiImplicitParam(name = "countryNum", paramType = "query", value = "搜索的武器编号", dataType = "string", defaultValue = "1001", required = true),
                    @ApiImplicitParam(name = "name", paramType = "query", value = "搜索的名称", dataType = "string", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "id", paramType = "query", value = "搜索的DBID", dataType = "int", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "flag", paramType = "query", value = "公有私有数据", dataType = "int", defaultValue = "", required = true),
            }
    )
    @PostMapping("table-info")
    public BaseResponse getTableInfoByParentId(@RequestParam(value = "treeType") String treeType,
                                               @RequestParam(value = "tableName") String tableName,
                                               @RequestParam(value = "parentId") String parentId,
                                               @RequestParam(value = "startPage") int startPage,
                                               @RequestParam(value = "pageNum") int pagNum,
                                               @RequestParam(value = "countryNum") String countryNum,
                                               @RequestParam(value = "name") String name,
                                               @RequestParam(value = "id") Integer id,
                                               @RequestParam(value = "flag") Integer flag) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        HashMap<String, Object> map = getBasicDataService.getTableInfoListByParentId(treeType, tableName,
                parentId, startPage, pagNum, countryNum, name, id,flag);
        return BaseResponse.buildResponse().setNewObj(map).build();
    }

    @ApiOperation(value = "实体详情信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "guid", paramType = "query", value = "当前节点ID", dataType = "string", defaultValue = "hsfw-dataaircraft-000000000003", required = true),
                    @ApiImplicitParam(name = "tableName", paramType = "query", value = "节点类型", dataType = "string", defaultValue = "dataaircraft", required = true),
                    @ApiImplicitParam(name = "componentNumber", paramType = "query", value = "componentNumber编号", dataType = "Integer", defaultValue = "-1", required = true)
            }
    )
    @RequestMapping(value = "entity-info", method = RequestMethod.GET)
    public BaseResponse getEntityInfoById(@RequestParam(value = "guid") String guid,
                                          @RequestParam(value = "tableName") String tableName,
                                          @RequestParam(value = "componentNumber") Integer componentNumber) throws IOException {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        return BaseResponse.buildResponse().setObj(getBasicDataService.getEntityInfoById(tableName, guid, componentNumber)).build();
    }

    @ApiOperation(value = "基础数据国家下拉框数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @GetMapping("country-info")
    public BaseResponse getCountryData() {
        return BaseResponse.buildResponse().setObj(getBasicDataService.getCountryData()).build();
    }

    /**
     * @param tableName dataaircraft-飞机 dataship-水面舰艇 datasubmarine-潜艇 datafacility-地面兵力与设施 datasatellite-卫星 dataweapon-武器
     *                  datasensor-传感器 datacomm-通信/数据链 datapropulsion-推进系统 datawarhead-战斗部 datamagazine-弹药库
     *                  dataloadout-挂载方案 datamount -挂架 datasatelliteorbits-卫星轨道
     * @return 新增操作需要的数据
     * @author 邓康欣
     * @date 20200806
     * @description 根据表名获取新增操作需要的数据（含各项数据的默认值）
     */
    @ApiOperation(value = "根据表名获取新增操作需要的数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "tableName", paramType = "String", value = "表名/类型", dataType = "String", defaultValue = "dataAircraft", required = true)
            }
    )
    @RequestMapping(value = "default-info", method = RequestMethod.GET)
    public BaseResponse getAddDataByType(@RequestParam(value = "tableName") String tableName) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        return BaseResponse.buildResponse().setObj(getBasicDataService.getAddDataByType(tableName)).build();
    }

    /**
     * @param tableName         类型 dataaircraft 飞机 dataship 水面舰艇 datasubmarine 潜艇 datafacility 地面兵力与设施 datasatellite 卫星 dataweapon 武器 datasensor 传感器 datacomm 通信/数据链等
     * @param currentPage       当前页
     * @param pageSize          每页记录数
     * @param componentName     搜索的组件名称
     * @param componentType     搜索的组件类别
     * @param componentCapacity 搜索的组件容量
     * @param componentFlag 组件类别（新增、修改、复制） 1-新增，2-复制，3-修改
     * @param createUser 当前数据所属人
     * @return 返回各组件列表页数据
     * @author 邓康欣
     * @date 20200807
     * @description 公用组件添加查询接口
     */
    @RolePermitted(roleList = {"admin","leader","employee"})
    @ApiOperation(value = "组件添加查询接口")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "tableName", paramType = "String", value = "组件表名", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "currentPage", paramType = "query", value = "开始页", dataType = "int", defaultValue = "1", required = true),
                    @ApiImplicitParam(name = "pageSize", paramType = "query", value = "每页条数", dataType = "int", defaultValue = "10", required = true),
                    @ApiImplicitParam(name = "componentName", paramType = "query", value = "用于搜索的组件名称", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "componentType", paramType = "query", value = "用于搜索的组件类型", dataType = "int", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "componentCapacity", paramType = "query", value = "用于搜索的组件容量", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "componentId", paramType = "query", value = "用于搜索的组件编号", dataType = "int", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "parentid", paramType = "query", value = "组件的所属分类", dataType = "int", defaultValue = "", required = false),
                    @ApiImplicitParam(name = "componentFlag", paramType = "query", value = "组件类别（新增、修改、复制）", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "createUser", paramType = "query", value = "当前数据所属人", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "flag", paramType = "query", value = "公有私有数据", dataType = "int", defaultValue = "", required = true),
            }
    )
    @GetMapping("/component-data")
    public BaseResponse getComponentAddData(String tableName, int currentPage, int pageSize, String componentName,
                                            Integer componentType, String componentCapacity, Integer componentId,
                                            Integer parentdirid,String componentFlag,String createUser,String flag) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        return BaseResponse.buildResponse().setObj(getBasicDataService.getComponentAddData(tableName,
                currentPage,
                pageSize,
                componentName,
                componentType,
                componentCapacity,
                componentId,
                parentdirid,
                componentFlag,
                createUser,flag)).build();
    }

    /**
     * @param tableName dataaircraft-飞机 dataship-水面舰艇 datasubmarine-潜艇 datafacility-地面兵力与设施 datasatellite-卫星 dataweapon-武器
     *                  datasensor-传感器 datacomm-通信/数据链 datapropulsion-推进系统 datawarhead-战斗部 datamagazine-弹药库
     *                  dataloadout-挂载方案 datamount -挂架 datasatelliteorbits-卫星轨道
     * @return 编辑某一条数据展示的数据
     * @author 邓康欣
     * @date 20200813
     * @description 根据表名获取编辑操作需要的数据（含各项数据的默认值）
     */
    @ApiOperation(value = "根据表名获取编辑某一条数据需要的数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "guid", paramType = "query", value = "当前节点ID", dataType = "string", defaultValue = "hsfw-dataaircraft-000000000003", required = true),
                    @ApiImplicitParam(name = "tableName", paramType = "query", value = "节点类型", dataType = "string", defaultValue = "dataaircraft", required = true),
                    @ApiImplicitParam(name = "componentNumber", paramType = "query", value = "componentNumber编号", dataType = "Integer", defaultValue = "-1", required = true)
            }
    )
    @RequestMapping(value = "edit-data", method = RequestMethod.GET)
    public BaseResponse getEditDataByType(@RequestParam(value = "tableName") String tableName,
                                          @RequestParam("guid") String guid,
                                          @RequestParam(value = "componentNumber") Integer componentNumber) {
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            List<HashMap<String, Object>> mapList = getBasicDataService.getEditDataByType(tableName, guid, componentNumber);
            return BaseResponse.buildResponse().setObj(mapList).build();
        } catch (Exception e) {
            return BaseResponse.buildResponse().setMessage(e.getMessage()).setCode(400).build();
        }

        //  return BaseResponse.buildResponse().setObj(getBasicDataService.getEditDataByType(tableName, guid, componentNumber)).build();
    }

    /**
     * @param tableName dataaircraft-飞机 dataship-水面舰艇 datasubmarine-潜艇 datafacility-地面兵力与设施 datasatellite-卫星 dataweapon-武器
     *                  datasensor-传感器 datacomm-通信/数据链 datapropulsion-推进系统 datawarhead-战斗部 datamagazine-弹药库
     *                  dataloadout-挂载方案 datamount -挂架 datasatelliteorbits-卫星轨道
     * @return 插入操作成功与否
     * @author 邓康欣
     * @date 20200813
     * @description 新增功能，根据表名和数据插入数据库
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "新增数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "tableName", paramType = "String", value = "表名/类型", dataType = "String", defaultValue = "dataAircraft", required = true),
                    @ApiImplicitParam(name = "orbitGuid", paramType = "String", value = "卫星guid编号", dataType = "String", defaultValue = "", required = false),
                    @ApiImplicitParam(name = "orbitId", paramType = "Integer", value = "卫星id编号", dataType = "Integer", defaultValue = "", required = false),
                    @ApiImplicitParam(name = "data", paramType = "String", value = "新增的数据", dataType = "String", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "default-info", method = RequestMethod.POST)
    public BaseResponse insertData(HttpServletRequest request,
                                   @RequestParam(value = "tableName") String tableName,
                                   @RequestParam(value = "orbitGuid", required = false) String orbitGuid,
                                   @RequestParam(value = "orbitId", required = false) Integer orbitId) {
        String data = request.getParameter("data");
        ResponseCode code = ResponseCode.INSERT_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            Boolean success = insertBasicDataService.insertData(tableName, orbitGuid, orbitId, data);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * @param tableName       表名
     * @param guid            编号
     * @param componentNumber 卫星轨道编号
     * @return 删除操作成功与否
     * @author 邓康欣
     * @date 20200817
     * @description 删除功能，根据表名和guid（卫星轨道还需要componentNumber）删除实体及关联数据
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "删除实体及其关联数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "guid", paramType = "query", value = "当前节点ID", dataType = "string", defaultValue = "hsfw-dataaircraft-000000000003", required = true),
                    @ApiImplicitParam(name = "tableName", paramType = "query", value = "节点类型", dataType = "string", defaultValue = "dataaircraft", required = true),
                    @ApiImplicitParam(name = "componentNumber", paramType = "query", value = "componentNumber卫星轨道编号", dataType = "Integer", defaultValue = "-1", required = true)
            }
    )
    @RequestMapping(value = "entity-info", method = RequestMethod.DELETE)
    public BaseResponse delEntityByGuid(@RequestParam(value = "guid") String guid,
                                        @RequestParam(value = "tableName") String tableName,
                                        @RequestParam(value = "componentNumber") Integer componentNumber) {
        ResponseCode code = ResponseCode.DELETE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            Boolean success = deleteBasicDataService.delEntityByGuid(tableName, guid, componentNumber);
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
     * @param request   把更新数据封装到请求对象中
     * @param tableName 表名
     * @param guid      编辑实体或者组件的guid编号
     * @param id        编辑实体或者组件的id编号
     * @return 更新操作成功与否
     * @author 邓康欣
     * @date 20200817
     * @description 更新功能，根据表名和guid（卫星轨道还需要componentNumber）更新实体及关联数据
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "更新实体及其关联数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "data", paramType = "String", value = "新增的数据", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "guid", paramType = "query", value = "编辑实体或者组件的guid编号", dataType = "string", defaultValue = "hsfw-dataaircraft-000000000003", required = true),
                    @ApiImplicitParam(name = "id", paramType = "query", value = "编辑实体或者组件的id编号", dataType = "integer", defaultValue = "-1", required = true),
                    @ApiImplicitParam(name = "orbitNumber", paramType = "Integer", value = "卫星轨道编号", dataType = "Integer", defaultValue = "", required = false),
                    @ApiImplicitParam(name = "tableName", paramType = "query", value = "节点类型", dataType = "string", defaultValue = "dataaircraft", required = true)
            }
    )
    @RequestMapping(value = "edit-data", method = RequestMethod.POST)
    public BaseResponse updateEntityByGuid(HttpServletRequest request,
                                           @RequestParam(value = "tableName") String tableName,
                                           @RequestParam(value = "guid") String guid,
                                           @RequestParam(value = "id") Integer id,
                                           @RequestParam(value = "orbitNumber", required = false) Integer orbitNumber) {
        String data = request.getParameter("data");
        ResponseCode code = ResponseCode.UPDATE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            Boolean success = updateBasicDataService.updateDataByGuid(tableName, guid, id, orbitNumber, data);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * @param request   把复制的数据封装到请求对象中
     * @param tableName 表名
     * @return 复制操作成功与否
     * @author 邓康欣
     * @date 20200818
     * @description 复制功能，根据表名把数据插入数据库
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "复制实体及其关联数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "data", paramType = "String", value = "新增的数据", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "orbitGuid", paramType = "String", value = "卫星guid编号", dataType = "String", defaultValue = "", required = false),
                    @ApiImplicitParam(name = "orbitId", paramType = "Integer", value = "卫星id编号", dataType = "Integer", defaultValue = "", required = false),
                    @ApiImplicitParam(name = "tableName", paramType = "query", value = "节点类型", dataType = "string", defaultValue = "dataaircraft", required = true)
            }
    )
    @RequestMapping(value = "copy-data", method = RequestMethod.POST)
    public BaseResponse copyEntityData(HttpServletRequest request,
                                       @RequestParam(value = "tableName") String tableName,
                                       @RequestParam(value = "orbitGuid", required = false) String orbitGuid,
                                       @RequestParam(value = "orbitId", required = false) Integer orbitId,
                                       @RequestParam(value = "flag", required = false) Integer flag) {
        String data = request.getParameter("data");
        ResponseCode code = ResponseCode.COPY_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            Boolean success = insertBasicDataService.copyEntityData(tableName, orbitGuid, orbitId, data,0);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * @param tableName 表名
     * @param guid      编号
     * @return 详情数据
     * @author 邓康欣
     * @date 20200819
     * @description 根据表名和guid取组件的详情数据
     */
    @ApiOperation(value = "取组件的详情数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "tableName", paramType = "query", value = "节点类型", dataType = "string", defaultValue = "dataaircraft", required = true),
                    @ApiImplicitParam(name = "guid", paramType = "query", value = "当前节点ID", dataType = "string", defaultValue = "hsfw-dataaircraft-000000000003", required = true)
            }
    )
    @RequestMapping(value = "detail-data", method = RequestMethod.GET)
    public BaseResponse getDetailDataByGuid(@RequestParam(value = "tableName") String tableName,
                                            @RequestParam(value = "guid") String guid) {
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            return BaseResponse.buildResponse().setObj(getBasicDataService.getDetailDataByGuid(tableName, guid)).build();
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @param data 前台选中的实体
     * @return 详情数据
     * @author 邓康欣
     * @date 20200820
     * @description 根据选中实体数据导出装备数据word文档
     */
    @ApiOperation(value = "根据选中实体导出装备数据word文档")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "data", paramType = "query", value = "选中实体数据", dataType = "String", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "equip-doc", method = RequestMethod.POST)
    public void exportEquipDoc(@RequestParam String data, HttpServletResponse response) {
        File exportFile = equipDataService.exportEquipDoc(data);
        BufferedInputStream fin = null;
        response.addHeader("requestType", "file");
        response.addHeader("Access-Control-Expose-Headers", "requestType");
        try {
            fin = new BufferedInputStream(new FileInputStream(exportFile));
            OutputStream out = response.getOutputStream();
            int len;
            byte[] buffer = new byte[2048];
            while ((len = fin.read(buffer)) != -1) {
                out.write(buffer, 0, len);
            }
            response.setHeader("Content-Disposition", "attachment; filename=\"EquipmentData.doc\"");
            response.setContentType("application/octet-stream; charset=UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (fin != null) {
                    fin.close();
                }
                exportFile.delete();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * @param uploadFile 导入的xml想定文件
     * @return 装备数据word文档
     * @author 邓康欣
     * @date 20200821
     * @description 根据导入的xml想定文件，导出装备数据word文档
     */
    @ApiOperation(value = "根据选中实体导出装备数据word文档")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "uploadFileArray", paramType = "query", value = "想定xml文件", dataType = "MultipartFile[]", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "equip-xml", method = RequestMethod.POST)
    public void exportEquipDocForXml(MultipartFile[] uploadFile, HttpServletResponse response) {
        File exportStr = equipDataService.exportEquipDocForXml(uploadFile);
        BufferedInputStream fin = null;
        response.addHeader("requestType", "file");
        response.addHeader("Access-Control-Expose-Headers", "requestType");
        try {
            fin = new BufferedInputStream(new FileInputStream(exportStr));
            OutputStream out = response.getOutputStream();
            int len;
            byte[] buffer = new byte[2048];
            while ((len = fin.read(buffer)) != -1) {
                out.write(buffer, 0, len);
            }

            response.setHeader("Content-Disposition", "attachment; filename=\"EquipmentData.doc\"");
            response.setContentType("application/octet-stream; charset=UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (fin != null) {
                    fin.close();
                }
                exportStr.delete();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * @param data 前台选中的实体
     * @return 把对比的实体数据组装成前台需要的格式
     * @author 邓康欣
     * @date 20200821
     * @description 根据选中的同类型实体数据，返回对比数据
     */
    @ApiOperation(value = "根据选中的同类型实体数据，返回对比数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "data", paramType = "query", value = "选中实体数据", dataType = "String", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "equip-data", method = RequestMethod.POST)
    public BaseResponse contrastEquip(@RequestParam String data) {
        if (StringUtils.isEmpty(data)) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        Map<String, Object> contrastData = equipDataService.contrastEquip(data);
        if (!ObjectUtils.isEmpty(contrastData)) {
            return BaseResponse.buildResponse().setObj(contrastData).build();
        } else {
            return BaseResponse.buildResponse().setCode(400).build();
        }
    }

    /**
     * @param parentId 选中的父节点
     * @param treeName 新增节点的名称
     * @param comments 新增节点的备注
     * @return 左侧树新增节点成功与否
     * @author 邓康欣
     * @date 20200824
     * @description 增加节点
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "左侧树新增节点")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "parentId", paramType = "query", value = "选中的父节点", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "treeName", paramType = "query", value = "新增节点的名称", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "entityType", paramType = "query", value = "新增节点的类型", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "defaultType", paramType = "query", value = "默认的类型", dataType = "String", defaultValue = "", required = false),
                    @ApiImplicitParam(name = "defaultCategory", paramType = "query", value = "默认的类别", dataType = "String", defaultValue = "", required = false),
                    @ApiImplicitParam(name = "comments", paramType = "query", value = "备注", dataType = "String", defaultValue = "", required = true),
            }
    )
    @RequestMapping(value = "tree-node", method = RequestMethod.POST)
    public BaseResponse addTreeNode(Integer parentId, String treeName, String entityType, String defaultType, String defaultCategory, String comments) {
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            if (StringUtils.isEmpty(treeName) || null == parentId) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
            }
            boolean b = treeDataService.addTreeNode(parentId, treeName, entityType, defaultType, defaultCategory, comments);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).setMessage(e.getMessage()).build();
        }
    }

    /**
     * @param id       选中的父节点
     * @param treeName 新增节点的名称
     * @param comments 新增节点的备注
     * @return 修改节点成功与否
     * @author 邓康欣
     * @date 20200825
     * @description 左侧树修改节点名称和注释
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "左侧树修改节点名称和注释")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "id", paramType = "query", value = "选中节点编号", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "treeName", paramType = "query", value = "编辑节点的新名称", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "defaultType", paramType = "query", value = "编辑节点的默认类型", dataType = "String", defaultValue = "", required = false),
                    @ApiImplicitParam(name = "defaultCategory", paramType = "query", value = "编辑节点的默认类别", dataType = "String", defaultValue = "", required = false),
                    @ApiImplicitParam(name = "comments", paramType = "query", value = "编辑节点的新备注", dataType = "String", defaultValue = "", required = true),
            }
    )
    @RequestMapping(value = "tree-node", method = RequestMethod.PUT)
    public BaseResponse editTreeNode(Integer id, String treeName, String defaultType, String defaultCategory, String comments) {
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            if (StringUtils.isEmpty(treeName) || null == id) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
            }
            boolean b = treeDataService.editTreeNode(id, treeName, defaultType, defaultCategory, comments);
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
     * @param id 删除节点的编号
     * @return 删除节点成功与否
     * @author 邓康欣
     * @date 20200825
     * @description 根据id删除节点及其子节点
     */
    @ApiOperation(value = "根据id删除节点及其子节点")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "id", paramType = "query", value = "选中的节点编号", dataType = "Integer", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "tree-node", method = RequestMethod.DELETE)
    public BaseResponse deleteTreeNode(Integer id) {
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            if (null == id) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
            }
            boolean b = treeDataService.deleteTreeNode(id);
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
     * @param id 节点的编号
     * @return 类型为HashMap<String       ,               Object>的详情信息
     * @author 邓康欣
     * @date 20200826
     * @description 根据id获取节点的详情信息
     */
    @ApiOperation(value = "根据id获取节点的详情信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "id", paramType = "query", value = "选中的节点编号", dataType = "Integer", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "node-detail-info", method = RequestMethod.GET)
    public BaseResponse getNodeDetailInfo(Integer id) {
        if (null == id) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        HashMap<String, Object> detailInfo = treeDataService.getNodeDetailInfo(id);
        if (!ObjectUtils.isEmpty(detailInfo)) {
            return BaseResponse.buildResponse().setObj(detailInfo).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.DELETE_ERROR).build();
        }
    }

    /**
     * @param id         选中的节点编号
     * @param parentId   选中节点的父节点编号
     * @param moveSignal 操作信号值，1代表上移，-1代表下移
     * @return 修改节点排序成功与否
     * @author 邓康欣
     * @date 20200826
     * @description 左侧树修改节点排序，上/下移
     */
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
    public BaseResponse upTreeNode(Integer id, Integer parentId, Integer moveSignal) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        if (null == id || null == moveSignal) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
        boolean b = treeDataService.editTreeNodeOrder(id, parentId, moveSignal);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.UPDATE_ERROR).build();
        }
    }

    /**
     * @return 类型为List<HashMap       <       String       ,               String>>的军标分类信息
     * @author 邓康欣
     * @date 20200827
     * @description 获取军标类别数据组装成前台树结构
     */
    @ApiOperation(value = "获取军标类别数据组装成前台树结构")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @RequestMapping(value = "icon-tree-data", method = RequestMethod.GET)
    public BaseResponse getIconTreeData() {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        List<HashMap<String, String>> data = treeDataService.getIconTreeData();
        if (!ObjectUtils.isEmpty(data)) {
            return BaseResponse.buildResponse().setObj(data).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @param type 军标分类
     * @return 类型为List<HashMap       <       String       ,               Object>>的军标数据
     * @author 邓康欣
     * @date 20200827
     * @description 根据军标分类获取该分类下所有军标信息
     */
    @ApiOperation(value = "根据军标分类获取该分类下所有军标信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),@ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams({
            @ApiImplicitParam(name = "type", paramType = "query", value = "军标类别", dataType = "string", defaultValue = "", required = true)
    })
    @RequestMapping(value = "icon-data", method = RequestMethod.GET)
    public BaseResponse getIconDataByType(String type) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        List<HashMap<String, Object>> data = treeDataService.getIconDataByType(type);
        if (!ObjectUtils.isEmpty(data)) {
            return BaseResponse.buildResponse().setObj(data).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @param iconType 军标编号
     * @return 是否删除成功
     * @author 邓康欣
     * @date 20200827
     * @description 根据军标编号删除军标
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "根据军标编号删除军标")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams({
            @ApiImplicitParam(name = "type", paramType = "query", value = "军标类别", dataType = "string", defaultValue = "", required = true)
    })
    @RequestMapping(value = "icon-data", method = RequestMethod.DELETE)
    public BaseResponse delIconDataByIcontype(String iconType) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        Boolean b = treeDataService.delIconDataByIcontype(iconType);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @param iconType    军标编号
     * @param iconexplain 军标名称
     * @param type        军标类型
     * @param isrotative  是否转向
     * @param iconimage   军标图片
     * @return 是否编辑成功
     * @author 邓康欣
     * @date 20200828
     * @description 根据军标编号更新军标信息
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "根据军标编号更新军标信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams({
            @ApiImplicitParam(name = "type", paramType = "query", value = "军标类别", dataType = "string", defaultValue = "", required = true)
    })
    @RequestMapping(value = "icon-data", method = RequestMethod.POST)
    public BaseResponse updateIconDataByIcontype(@RequestParam(value = "icontype") String iconType,
                                                 @RequestParam(value = "iconexplain") String iconexplain,
                                                 @RequestParam(value = "type") String type,
                                                 @RequestParam(value = "isrotative") Boolean isrotative,
                                                 @RequestParam(value = "iconimage") String iconimage) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        Boolean b = treeDataService.updateIconDataByIcontype(iconType, iconexplain, type, isrotative, iconimage);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @param iconType    军标编号
     * @param iconexplain 军标名称
     * @param type        军标类型
     * @param isrotative  是否转向
     * @param iconimage   军标图片
     * @return 是否新增成功
     * @author 邓康欣
     * @date 20200828
     * @description 新增军标数据
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "新增军标数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams({
            @ApiImplicitParam(name = "type", paramType = "query", value = "军标类别", dataType = "string", defaultValue = "", required = true)
    })
    @RequestMapping(value = "new-icon-data", method = RequestMethod.POST)
    public BaseResponse addIconData(@RequestParam(value = "icontype") String iconType,
                                    @RequestParam(value = "iconexplain") String iconexplain,
                                    @RequestParam(value = "type") String type,
                                    @RequestParam(value = "isrotative") Boolean isrotative,
                                    @RequestParam(value = "iconimage") String iconimage) {
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            Boolean b = treeDataService.addIconData(iconType, iconexplain, type, isrotative, iconimage);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).setMessage(e.getMessage()).build();
        }
    }

    /**
     * @param type        典型数据类型
     * @param currentPage 当前页
     * @param pageSize    每页记录数
     * @return 类型为HashMap<String       ,               Object>的典型数据
     * @author 邓康欣
     * @date 20200921
     * @description 根据典型数据类型获取典型数据
     */
    @ApiOperation(value = "根据典型数据类型获取典型数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams({
            @ApiImplicitParam(name = "type", paramType = "query", value = "典型数据类型", dataType = "string", defaultValue = "", required = true),
            @ApiImplicitParam(name = "currentPage", paramType = "query", value = "开始页", dataType = "int", defaultValue = "1", required = true),
            @ApiImplicitParam(name = "pageSize", paramType = "query", value = "每页条数", dataType = "int", defaultValue = "10", required = true)
    })
    @RequestMapping(value = "typical-data", method = RequestMethod.GET)
    public BaseResponse getTypicalData(String type, Integer currentPage, Integer pageSize) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        HashMap<String, Object> data = getBasicDataService.getTypicalData(type, currentPage, pageSize);
        if (!ObjectUtils.isEmpty(data)) {
            return BaseResponse.buildResponse().setObj(data).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @param type 典型数据类型
     * @param id   典型数据的唯一编号
     * @return 是否删除成功
     * @author 邓康欣
     * @date 20200921
     * @description 根据典型数据类型和编号删除典型数据
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "根据典型数据类型和编号删除典型数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams({
            @ApiImplicitParam(name = "type", paramType = "query", value = "典型数据类型", dataType = "string", defaultValue = "", required = true),
            @ApiImplicitParam(name = "id", paramType = "query", value = "典型数据的唯一编号", dataType = "Integer", defaultValue = "1", required = true),
    })
    @RequestMapping(value = "typical-data", method = RequestMethod.DELETE)
    public BaseResponse delTypicalData(String type, Integer id) {
        if (!ObjectUtils.isEmpty(type) && !ObjectUtils.isEmpty(id)) {
            try {
                //解决子线程获取不到用户信息
                RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
                RequestContextHolder.setRequestAttributes(requestAttributes,true);
                Boolean b = deleteBasicDataService.delTypicalData(type, id);
                if (b) {
                    return BaseResponse.buildResponse().setObj(b).build();
                } else {
                    return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
                }
            } catch (Exception e) {
                e.printStackTrace();
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).setMessage(e.getMessage()).build();
            }
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @param type  典型数据类型
     * @param value 新增的典型数据
     * @return 是否新增成功
     * @author 邓康欣
     * @date 20200921
     * @description 新增典型数据
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "新增典型数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams({
            @ApiImplicitParam(name = "type", paramType = "query", value = "典型数据类型", dataType = "string", defaultValue = "", required = true),
            @ApiImplicitParam(name = "value", paramType = "query", value = "新增典型值", dataType = "double", defaultValue = "", required = true)
    })
    @RequestMapping(value = "typical-data", method = RequestMethod.POST)
    public BaseResponse addTypicalData(String type, Double value) {
        if (!ObjectUtils.isEmpty(type) && !ObjectUtils.isEmpty(value)) {
            try {
                //解决子线程获取不到用户信息
                RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
                RequestContextHolder.setRequestAttributes(requestAttributes,true);
                Boolean b = insertBasicDataService.addTypicalData(type, value);
                if (b) {
                    return BaseResponse.buildResponse().setObj(b).build();
                } else {
                    return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
                }
            } catch (Exception e) {
                e.printStackTrace();
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).setMessage(e.getMessage()).build();
            }
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @param type  典型数据类型
     * @param value 编辑的典型数据
     * @return 是否编辑成功
     * @author 邓康欣
     * @date 20200921
     * @description 编辑典型数据
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "编辑典型数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams({
            @ApiImplicitParam(name = "type", paramType = "query", value = "典型数据类型", dataType = "string", defaultValue = "", required = true),
            @ApiImplicitParam(name = "value", paramType = "query", value = "新增典型值", dataType = "double", defaultValue = "", required = true)
    })
    @RequestMapping(value = "typical-data", method = RequestMethod.PUT)
    public BaseResponse editTypicalData(String type, Integer id, Double value) {
        if (!ObjectUtils.isEmpty(type) && !ObjectUtils.isEmpty(id) && !ObjectUtils.isEmpty(value)) {
            try {
                //解决子线程获取不到用户信息
                RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
                RequestContextHolder.setRequestAttributes(requestAttributes,true);
                Boolean b = updateBasicDataService.editTypicalData(type, id, value);
                if (b) {
                    return BaseResponse.buildResponse().setObj(b).build();
                } else {
                    return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
                }
            } catch (Exception e) {
                e.printStackTrace();
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).setMessage(e.getMessage()).build();
            }
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @param typeid 传感器类型编号
     * @return 总体数据列信息和组件信息
     * @author 邓康欣
     * @date 20200922
     * @description 根据传感器类别编号获取总体数据列和组件
     */
    @ApiOperation(value = "根据传感器类别编号获取总体数据列信息和组件信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams({
            @ApiImplicitParam(name = "typeid", paramType = "query", value = "传感器类型编号", dataType = "Integer", defaultValue = "", required = true)
    })
    @RequestMapping(value = "sensor-data", method = RequestMethod.GET)
    public BaseResponse getSensorAssociateDataByType(Integer typeid) {
        if (!ObjectUtils.isEmpty(typeid)) {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            HashMap<String, Object> data = getBasicDataService.getSensorAssociateDataByType(typeid);
            return BaseResponse.buildResponse().setObj(data).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @author 邓康欣
     * @date 20200922
     * @description 6大实体类型修改，对应的tacview值变动
     */
    @ApiOperation(value = "6大实体类型修改，对应的tacview值变动")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams({
            @ApiImplicitParam(name = "tableName", paramType = "query", value = "实体表名", dataType = "String", defaultValue = "", required = true),
            @ApiImplicitParam(name = "typeId", paramType = "query", value = "实体类型编号", dataType = "Integer", defaultValue = "", required = true)
    })
    @RequestMapping(value = "tacview-data", method = RequestMethod.GET)
    public BaseResponse getTacviewDefaultDataByType(String tableName, Integer typeId) {
        if (!ObjectUtils.isEmpty(tableName) && !ObjectUtils.isEmpty(typeId)) {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            String data = getBasicDataService.getTacviewDefaultDataByType(tableName, typeId);
            if (StringUtils.isEmpty(data)) {
                // 如果没有默认值，传一个标识符给前端用于判断
                return BaseResponse.buildResponse().setObj("null").build();
            } else {
                return BaseResponse.buildResponse().setObj(data).build();
            }
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    @ApiOperation(value = "获取实体类别类型")
    @RequestMapping(value = "getEntityCategoryType", method = RequestMethod.POST)
    @ResponseBody
    public BaseResponse getEntityCategoryType(@RequestBody @ApiParam EntityTypeDto entityTypeDto) {
        return BaseResponse.buildResponse().setCode(200).setObj(getBasicDataService.getEntityCategoryType(entityTypeDto.getEntityType())).build();
    }

    /**
     * 根据选中实体数据生成装备数据
     *
     * @param
     * @return void
     * @author 徐佩
     * @date 2021/3/15 11:13
     */
    @ApiOperation(value = "生成装备数据xml文件")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "data", paramType = "query", value = "选中实体数据", dataType = "String", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "equipXmlFile", method = RequestMethod.POST)
    public void generateEquipXmlFile(@RequestParam String data, HttpServletResponse response) {
        File exportFile = exportDataService.generateEquipXmlFile(data);
        BufferedInputStream fin = null;
        try {
            response.reset();
            response.addHeader("requestType", "file");
            response.addHeader("Access-Control-Expose-Headers", "requestType");

            File path = new File(ResourceUtils.getURL("").getPath());
            String pathStr = path.getAbsolutePath();
            File file = null;
            boolean isWindows = systemUtils.isWindows();
            boolean isKylin = systemUtils.isKylinOS();
            if(isWindows){
                pathStr = pathStr.replace("\\target\\classes", "");
                file = new File(pathStr + "\\EquipmentData.xml");
            }
            if(isKylin){
                pathStr = pathStr.replace("/target/classes", "");
                file = new File(pathStr + "/EquipmentData.xml");
            }

            OutputStream out = response.getOutputStream();
            fin = new BufferedInputStream(new FileInputStream(exportFile));
            byte[] buffer = new byte[2048];  // 缓冲区
            int bytesToRead;
            while ((bytesToRead = fin.read(buffer)) != -1) {
                out.write(buffer, 0, bytesToRead);  /*写入文件中，从头开始写*/
            }
            response.setHeader("Content-Disposition", "attachment; filename=\"EquipmentData.xml\"");
            response.setContentType("application/octet-stream; charset=UTF-8");
            file.delete();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (fin != null) {
                try {
                    fin.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * 导入
     * @param cover
     * @param uploadFiles
     * @return
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "导入实体")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "cover", paramType = "query", value = "是否覆盖", dataType = "Boolean", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "uploadFiles", paramType = "query", value = "导入实体", dataType = "MultipartFile", defaultValue = "", required = true),
            }
    )
    @RequestMapping(value = "/importFile", method = RequestMethod.POST)
    public BaseResponse importFile(Boolean cover, MultipartFile[] uploadFiles) {
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            boolean b = importDataService.processEquipmentXmlFile(cover, uploadFiles);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    @RequestMapping(value = "getBaseEntityList", method = RequestMethod.POST)
    @ApiOperation(value = "查询目录树列表", notes = "返回目录树列表")
    public BaseResponse getBaseEntityList(@RequestBody @ApiParam BaseentitydirDo baseentitydirDo) {
        return BaseResponse.buildResponse().setObj(getBasicDataService.findBaseEntityList(baseentitydirDo)).build();
    }

    /**
     * 删除推进器中性能数据
     *@author 徐佩
     *@date 2021/6/10 15:29
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "删除推进器的性能数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @RequestMapping(value = "deletPropulsion", method = RequestMethod.POST)
    public BaseResponse delPropulsionInfo(@RequestBody Datapropulsionperformance datapropulsionperformance) {
        ResponseCode code = ResponseCode.DELETE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            int num = deleteBasicDataService.delPropulsionInfo(datapropulsionperformance);
            if (num > 0) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(code).setMessage(e.getMessage()).build();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * 查询六大实体总数
     *@author 徐佩
     *@date 2021/12/2 14:47
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "查询六大实体总数")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @GetMapping(value = "getEntityCount")
    public BaseResponse getEntityCount() {
        Map<String,Object> map = getBasicDataService.getEntityCount();
        return BaseResponse.buildResponse().setNewObj(map).build();
    }

   /**
    * 对比组件
    *@author 徐佩
    *@date 2021/12/22 11:42
    *@param
    *@return com.hsfw.dbmodule.utils.BaseResponse
   */
    @ApiOperation(value = "根据选中的同类型实体数据，返回对比组件数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "data", paramType = "query", value = "选中实体数据", dataType = "String", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "contrastCompent", method = RequestMethod.POST)
    public BaseResponse contrastCompent(@RequestParam String data) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        if (StringUtils.isEmpty(data)) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
        List<Map<String, Object>> contrastData = contrastCompentService.contrastCompent(data);
        if (!ObjectUtils.isEmpty(contrastData)) {
            return BaseResponse.buildResponse().setObj(contrastData).build();
        } else {
            return BaseResponse.buildResponse().setCode(400).build();
        }
    }

    /**
     * 申请私有转公有
     *@author 徐佩
     *@date 2022/3/24 10:41
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "申请私有转公有")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "saveApply")
    public BaseResponse saveApplyData(@RequestBody String request) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        boolean b = applyPrivateDateService.insertApplyData(request);

        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
        }
    }

    /**
     * 撤销
     *@author 徐佩
     *@date 2022/3/24 10:41
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "撤销申请")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "cancelApply")
    public BaseResponse cancelApplyData(@RequestBody String request) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        boolean b = applyPrivateDateService.cancelApplyData(request);

        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.CANCEL_ERROR).build();
        }
    }
    /**
     * 更新申请
     *@author 徐佩
     *@date 2022/3/24 10:41
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "更新申请私有转公有")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "updateApply")
    public BaseResponse updateApplyData(@RequestBody String request) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        boolean b = applyPrivateDateService.updateApplyData(request);

        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.UPDATE_ERROR).build();
        }
    }

    /**
     * 查询申请信息
     *@author 徐佩
     *@date 2022/3/24 10:41
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询申请信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getApplyDataInfo")
    public BaseResponse getApplyDataInfo(@RequestBody String request) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        Map<String,Object> map = applyPrivateDateService.getApplyDataInfo(request);
        if (!map.isEmpty()) {
            return BaseResponse.buildResponse().setObj(map).build();
        } else {
            return BaseResponse.buildResponse().setCode(400).build();
        }
    }
    /**
     * 同意申请
     *@author 徐佩
     *@date 2022/3/24 10:41
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "同意申请")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "acceptApply")
    public BaseResponse acceptApplyData(@RequestBody String request) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        boolean b = applyPrivateDateService.acceptApplyData(request);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
        }
    }

    /**
     * 拒绝申请
     *@author 徐佩
     *@date 2022/3/24 10:41
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "拒绝信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "refuseApply")
    public BaseResponse refuseApplyData(@RequestBody String request) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        boolean b = applyPrivateDateService.refuseApplyData(request);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.UPDATE_ERROR).build();
        }
    }

    /**
     * 新增武器剖面
     *@author 徐佩
     *@date 2022/4/15 10:32
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "新增武器剖面")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "addWeaponProfiles")
    public BaseResponse addWeaponProfiles(@RequestBody String request) {
        ResponseCode code = ResponseCode.INSERT_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            Boolean success = insertBasicDataService.addWeaponProfiles(request);
            if (success) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * 查询武器剖面
     *@author 徐佩
     *@date 2022/4/15 10:32
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询武器剖面")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "weaponProfilesList")
    public BaseResponse getWeaponProfilesList(@RequestBody String request) {
        Map<String,Object> map = getBasicDataService.getWeaponProfilesList(request);
        return BaseResponse.buildResponse().setNewObj(map).build();
    }
    /**
     * 删除武器剖面
     *@author 徐佩
     *@date 2021/6/10 15:29
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "删除武器剖面")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "deleteWeaponProfiles")
    public BaseResponse deleteWeaponProfilesInfo(@RequestBody String request) {
        ResponseCode code = ResponseCode.DELETE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            Boolean success = deleteBasicDataService.delWeaponProfilesInfo(request);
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
     * 修改武器剖面
     *@author 徐佩
     *@date 2021/6/10 15:29
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @RolePermitted(roleList = {"admin","leader"})
    @ApiOperation(value = "修改武器剖面")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "editWeaponProfiles")
    public BaseResponse editWeaponProfilesInfo(@RequestBody String request) {
        ResponseCode code = ResponseCode.UPDATE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            Boolean success = updateBasicDataService.editWeaponProfiles(request);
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
     * 设置导引头开机距离
     *@author 徐佩
     *@date 2021/6/10 15:29
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "修改导引头开机距离")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "editSeekerInfo")
    public BaseResponse editSeekerInfo(@RequestBody String request) {
        ResponseCode code = ResponseCode.UPDATE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            Boolean success = updateBasicDataService.editSeekerInfo(request);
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
     * 导入两行根
     *@author 徐佩
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "导入两行根数txt")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "importSatelliteFileSingle")
    public BaseResponse importSatelliteFileSingle(String id ,String guid,MultipartFile[] txtFile){
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        Map<String,Object> map = insertBasicDataService.importSatelliteFileSingle(id,guid,txtFile);
        return BaseResponse.buildResponse().setObj(map).build();
    }

    /**
     * 两行根组合导入
     *@author 徐佩
     *@date 2022/7/13 9:51
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "两行根组合导入")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "importSatelliteFile")
    public BaseResponse importSatelliteFile(Integer cover,String guid,MultipartFile[] excelFile,MultipartFile[] txtFile){
        ResponseCode code = ResponseCode.BAD_REQUEST;
        //校验字段
        String validateResult = insertBasicDataService.validateImportData(excelFile);
        if(validateResult != null && !"".equals(validateResult)){
            return BaseResponse.buildResponse().setCode(code).setMessage(validateResult).build();
        }else {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            Map<String,Object> map = insertBasicDataService.importSatelliteFile(cover,guid,excelFile,txtFile);
            return BaseResponse.buildResponse().setObj(map).build();
        }
    }

    /**
     * 根据传感器类型查询传感器种类
     *@author 徐佩
     *@date 2022/8/4 15:41
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "根据传感器类型查询传感器种类")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getSensorRoleList")
    public BaseResponse getSensorRoleList(@RequestBody SensorTypeRoleRelationDO sensorTypeRoleRelationDO){
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);
        List<Map<String, Object>> list = getBasicDataService.getSensorRoleList(sensorTypeRoleRelationDO);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }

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
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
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
            map = JsonUtils.getObjectMapper().readValue(request, Map.class);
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
            map = JsonUtils.getObjectMapper().readValue(request, Map.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        String sensorRoleName = map.get("sensorRoleName").toString();
        List<Map<String, Object>> list = getBasicDataService.getSensorRoleInfoList(sensorRoleName);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }
    /**
     *
     *@author 徐佩
     *@date 2022/12/20 10:36
     *@param
     *@return void
     */
    @ApiOperation(value = "获取军标BLOB对象并显示",notes = "获取军标BLOB对象并显示")
    @PostMapping("/getArmyIconImageByIconType")
    @ResponseBody
    public void getArmyIconImageByIconType(String IconType, HttpServletResponse response, HttpServletRequest request){
        List<Object> map = getBasicDataService.getArmyIconImageByIconType(IconType);
        try {
            byte[] imgbyte;
            if(map.size() == 0){
                byte[] imgBuffer;
                Resource classPathResource = new ClassPathResource("static/img/noIcon.jpg");
                InputStream in = classPathResource.getStream();
                ByteArrayOutputStream output = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024*4];
                int n;
                while (-1 != (n = in.read(buffer))) {
                    output.write(buffer, 0, n);
                }
                imgBuffer = output.toByteArray();
                OutputStream outstream = response.getOutputStream();
                outstream.write(imgBuffer,0, imgBuffer.length);
                outstream.flush();
                in.close();
                return;
            } else {
                imgbyte = (byte[])map.toArray()[0];
            }
            OutputStream outstream = response.getOutputStream();
            outstream.write(imgbyte,0,imgbyte.length);
            response.setContentType("image/png; charset=UTF-8");
            response.setHeader("Cache-control","no-cache");
            outstream.flush();
            outstream.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    /**
      * 查询燃油数据
      *@author xupei
      *@date 2024/3/21 16:35
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "查询燃油数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "getFuelList")
    public BaseResponse getFuelList(@RequestBody String request){
        Map<String, Object> map = getBasicDataService.getFuelList(request);
        return BaseResponse.buildResponse().setNewObj(map).build();
    }
    /**
      * 添加燃油信息
      *@author xupei
      *@date 2024/3/21 16:50
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "添加燃油数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping(value = "addFuelInfo")
    public BaseResponse addFuelInfo(@RequestBody String request){
        ResponseCode code = ResponseCode.INSERT_ERROR;
        boolean success  = getBasicDataService.addFuelInfo(request);
        if (success) {
            code = ResponseCode.SUCCESS;
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }
}