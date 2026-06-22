package com.hsfw.pmbasicdata.controller;

import com.hsfw.dbmodule.entity.ScenarioContent;
import com.hsfw.dbmodule.entity.ScenarioSearchParam;
import com.hsfw.dbmodule.entity.base.ScenarioActiveUnits;
import com.hsfw.dbmodule.entity.deploy.DbHostedrecords;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.vo.DeployfileVo;
import com.hsfw.dbmodule.vo.EditEntityVo;
import com.hsfw.dbmodule.vo.EntityVo;
import com.hsfw.pmbasicdata.service.DeductionService;
import com.hsfw.pmbasicdata.service.ScenarioService;
import com.hsfw.pmbasicdata.utils.DesUtil;
import io.swagger.annotations.*;
import com.hsfw.dbmodule.utils.ResponseCode;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.multipart.MultipartFile;
import cn.hutool.core.io.file.FileReader;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Api(tags = "想定管理")
@RestController
@RequestMapping("/scena/")
public class ScenarioController {
    @Autowired
    ScenarioService scenarioService;
    @Autowired
    DesUtil desUtil;
    @Autowired
    DeductionService deductionService;


    @ApiOperation(value = "获取想定类型数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping("/scenario-type")
    public BaseResponse getScenarioTypeData() {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        List<HashMap<String, String>> scenarioTypeData = scenarioService.getScenarioTypeData();
        if (CollectionUtils.isEmpty(scenarioTypeData)) {
            BaseResponse.buildResponse().setCode(400).build();
        }
        return BaseResponse.buildResponse().setObj(scenarioService.getScenarioTypeData()).build();
    }

    @ApiOperation(value = "获取想定管理页下拉框数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "typeCode", paramType = "query", value = "想定类别ID", dataType = "integer", defaultValue = "1", required = false)
            }
    )
    @PostMapping("/dropdown-data")
    public BaseResponse getDropdownDataByTypeId(@RequestParam(required = false) String typeCode) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        HashMap<String, Object> dropdownDataByTypeId = scenarioService.getDropdownDataByTypeId(typeCode);
        if (dropdownDataByTypeId.isEmpty()) {
            BaseResponse.buildResponse().setCode(400).build();
        }
        return BaseResponse.buildResponse().setObj(dropdownDataByTypeId).build();
    }

    @ApiOperation(value = "获取想定管理页表格数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),@ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "scenarioSearchParam", paramType = "query", value = "想定信息", dataType = "ScenarioSearchParam", required = true),
                    @ApiImplicitParam(name = "startpage", paramType = "query", value = "开始页", dataType = "integer", defaultValue = "0", required = true),
                    @ApiImplicitParam(name = "pagesize", paramType = "query", value = "每页页数", dataType = "integer", defaultValue = "30", required = true)
            }
    )
    @PostMapping("/scenario-data")
    public BaseResponse getScenarioData(ScenarioSearchParam scenarioSearchParam, Integer startpage, Integer pagesize) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        HashMap<String, Object>  scenarioData = scenarioService.getScenarioData(scenarioSearchParam, startpage, pagesize);
        if (CollectionUtils.isEmpty(scenarioData)) {
            return BaseResponse.buildResponse().setCode(400).build();
        }
        return BaseResponse.buildResponse().setObj(scenarioData).build();
    }

    /**
     * @author 邓康欣
     * @date 20200201
     * @description 根据id获取特定一条想定数据的详情信息
     * @param id 想定编号
     * @return 想定数据的详情信息
     * */
    @ApiOperation(value = "获取特定一条想定数据的详情信息")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "id", paramType = "query", value = "想定编号", dataType = "Integer", required = true),
            }
    )
    @GetMapping("/scenario-detail")
    public BaseResponse getScenarioDetail(Integer id) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        if (ObjectUtils.isEmpty(id)) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        } else {
            HashMap<String, Object> scenarioData = scenarioService.getScenarioDetail(id);
            if (CollectionUtils.isEmpty(scenarioData)) {
                return BaseResponse.buildResponse().setCode(ResponseCode.OPERATE_ERROR).build();
            } else {
                return BaseResponse.buildResponse().setObj(scenarioData).build();
            }
        }
    }

    @ApiOperation(value = "编辑")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"), @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "scenarioSearchParam", paramType = "query", value = "想定基础信息", dataType = "ScenarioSearchParam", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "content", paramType = "query", value = "想定长文本信息", dataType = "ScenarioContent", defaultValue = "", required = true)
            }
    )
    @PostMapping("/scenario-edit")
    public BaseResponse updateScenario(ScenarioSearchParam scenarioSearchParam, ScenarioContent content) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        boolean b = scenarioService.updateScenario(scenarioSearchParam, content);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(400).build();
        }
    }

    @ApiOperation(value = "删除")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "ids", paramType = "String", value = "想定ID", dataType = "string", defaultValue = "", required = true)
            }
    )
    @PostMapping("/scenario-del")
    public BaseResponse deleteScenario(@RequestParam String ids) {
        if (StringUtils.isEmpty(ids)) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        boolean b = scenarioService.deleteScenario(ids);
        if (b) {
            return BaseResponse.buildResponse().setObj(true).build();
        } else {
            return BaseResponse.buildResponse().setCode(400).setObj(false).build();
        }
    }


    @ApiOperation(value = "导入想定文件")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "uploadFileArray", paramType = "MultipartFile", value = "想定ID", dataType = "MultipartFile", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "content", paramType = "query", value = "想定长文本信息", dataType = "ScenarioContent", defaultValue = "", required = true)
            }
    )
    @PostMapping("/scenario-importtext")
    public BaseResponse importScenario(ScenarioSearchParam param, ScenarioContent content, MultipartFile[] uploadFile, HttpServletRequest request) {
        ResponseCode code = ResponseCode.UPDATE_ERROR;
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            boolean b = scenarioService.saveFileUpload(param, content, uploadFile, request);
            if (b) {
                code = ResponseCode.SUCCESS;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return BaseResponse.buildResponse().setCode(code).build();
    }

    /**
     * @param typeOption 1.持续时间 2.想定规模 3.想定年代 4.做战样式 5.想定来源
     * @param typeName
     * @return
     * @name 分类添加
     */
    @ApiOperation(value = "分类添加")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "typeOption", paramType = "Integer", value = "类型标识", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "typeName", paramType = "String", value = "类型名称", dataType = "String", defaultValue = "", required = true)
            }

    )
    @PostMapping("/scenario-classificationAdd")
    public BaseResponse classificationAdd(@RequestParam String typeOption, @RequestParam String typeName) {
        try {
            if (StringUtils.isEmpty(typeOption) || StringUtils.isEmpty(typeName)) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
            }
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            boolean b = scenarioService.classificationAdd(typeOption, typeName);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(400).build();
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setCode(400).setMessage(e.getMessage()).build();
        }
    }

    /**
     * @param typeOption 1.持续时间 2.想定规模 3.想定年代 4.做战样式 5.想定来源
     * @param typeName
     * @return
     * @name 分类编辑
     */
    @ApiOperation(value = "分类编辑")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "typeOption", paramType = "Integer", value = "类型标识", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "typeName", paramType = "String", value = "类型名称", dataType = "String", defaultValue = "", required = true)
            }

    )
    @PostMapping("/scenario-classificationUpdate")
    public BaseResponse classificationUpdate(@RequestParam String typeOption, @RequestParam String typeName, @RequestParam String typeCode) {
        try{
        if (StringUtils.isEmpty(typeOption) || StringUtils.isEmpty(typeName) || StringUtils.isEmpty(typeCode)) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        boolean b = scenarioService.classificationUpdate(typeOption, typeName, typeCode);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(400).build();
        }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setCode(400).setMessage(e.getMessage()).build();
        }
    }

    /**
     * @param typeOption 1.持续时间 2.想定规模 3.想定年代 4.做战样式 5.想定来源
     * @param typeCode
     * @return
     * @name 分类删除
     */
    @ApiOperation(value = "分类删除")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "typeOption", paramType = "Integer", value = "类型标识", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "typeName", paramType = "String", value = "类型名称", dataType = "String", defaultValue = "", required = true)
            }

    )
    @PostMapping("/scenario-classificationDelete")
    public BaseResponse classificationDelete(@RequestParam String typeOption, @RequestParam String typeCode) {
        try {
            if (StringUtils.isEmpty(typeOption) || StringUtils.isEmpty(typeCode)) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
            }
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);
            boolean b = scenarioService.classificationDelete(typeOption, typeCode);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(400).build();
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setCode(ResponseCode.DELETE_OUT).build();
        }

    }

    @ApiOperation(value = "导出想定文件")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "uploadStringFileArray", paramType = "String[]", value = "想定ID", dataType = "String[]", defaultValue = "", required = true)
            }
    )
    @PostMapping("/scenario-exporttext")
    public void exportScenario(@RequestParam List<String> uploadStringFileArray, HttpServletResponse response) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        File zipfile = scenarioService.exportFile(uploadStringFileArray);
        BufferedInputStream fin = null;
        response.addHeader("requestType", "file");
        response.addHeader("Access-Control-Expose-Headers", "requestType");
        try {
            fin = new BufferedInputStream(new FileInputStream(zipfile));
            OutputStream out = response.getOutputStream();
            int len, i = 0;
            byte[] buffer = new byte[2048];
            while ((len = fin.read(buffer)) != -1) {
                out.write(buffer, i * 2048, len);
            }
            response.setHeader("Content-Disposition", "attachment; filename=\"想定资料.zip\"");
            response.setContentType("application/octet-stream; charset=UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                fin.close();
                zipfile.delete();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * @author 邓康欣
     * @date 20201023
     * @description 增加节点
     * @param treeName 新增节点的名称
     * @return 想定类别左侧树新增节点成功与否
     */
    @ApiOperation(value = "想定类别左侧树新增节点")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "treeName", paramType = "query", value = "新增节点的名称", dataType = "String", defaultValue = "", required = true),
            }
    )
    @RequestMapping(value = "type-node", method = RequestMethod.POST)
    public BaseResponse addTypeNode(String treeName) {
        try {
            if (StringUtils.isEmpty(treeName)) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
            }
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            boolean b = scenarioService.addTypeNode(treeName);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(400).build();
            }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setCode(400).setMessage(e.getMessage()).build();
        }

    }

    /**
     * @author 邓康欣
     * @date 20201023
     * @description 想定类别左侧树修改节点名称
     * @param id 选中的节点编号
     * @param treeName 编辑节点的名称
     * @return 修改节点成功与否
     */
    @ApiOperation(value = "想定类别左侧树修改节点名称")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "id", paramType = "query", value = "选中节点编号", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "treeName", paramType = "query", value = "编辑节点的新名称", dataType = "String", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "type-node", method = RequestMethod.PUT)
    public BaseResponse editTypeNode(Integer id, String treeName) {
        try {
        if (StringUtils.isEmpty(treeName) || null == id) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        boolean b = scenarioService.editTypeNode(id, treeName);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.UPDATE_ERROR).build();
        }
        } catch (Exception e) {
            return BaseResponse.buildResponse().setCode(400).setMessage(e.getMessage()).build();
        }
    }

    /**
     * @author 邓康欣
     * @date 20201023
     * @description 根据id删除想定类别左侧树节点及其子节点
     * @param id 删除节点的编号
     * @return 删除节点成功与否
     */
    @ApiOperation(value = "根据id删除节点及其子节点")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "id", paramType = "query", value = "选中的节点编号", dataType = "Integer", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "type-node", method = RequestMethod.DELETE)
    public BaseResponse deleteTypeNode(Integer id) {
        if (null == id) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            boolean b = scenarioService.deleteTypeNode(id);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setObj(ResponseCode.DELETE_ERROR).build();
            }
        } catch (RuntimeException e) {
            return BaseResponse.buildResponse().setCode(ResponseCode.DELETE_OUT).setMessage(e.getMessage()).build();
        }
    }

    @ApiOperation(value = "获取单元数据及作战编成")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @PostMapping("/queryActiveUntis")
    public BaseResponse queryActiveUntis(@RequestBody ScenarioActiveUnits ScenarioActiveUnits) {
        List<ScenarioActiveUnits> scenarioActiveUnitsList = scenarioService.queryActiveUntis(ScenarioActiveUnits);
        if (CollectionUtils.isEmpty(scenarioActiveUnitsList)) {
            BaseResponse.buildResponse().setCode(400).build();
        }
        return BaseResponse.buildResponse().setObj(scenarioActiveUnitsList).build();
    }

    /**
      *查询条令中的作战编成信息
      *@author xupei
      *@date 2023/6/7 11:25
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "查询条令中的作战编成树信息")
    @PostMapping("queryOrbatItem")
    public BaseResponse getOrbatItemInfo(@RequestBody ScenarioActiveUnits scenarioActiveUnits){
        return BaseResponse.buildResponse().setNewObj(deductionService.getOrbatItemInfo(scenarioActiveUnits)).build();
    }
    /**
      * 查询想定具体信息
      *@author xupei
      *@date 2023/6/7 14:13
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "查询想定文件信息")
    @PostMapping("queryAnalyDeductionInfo")
    public BaseResponse queryAnalyDeductionInfo(@RequestBody ScenarioSearchParam scenarioSearchParam) {
        Map<String, Object> scenarioData = deductionService.analyDeduction(scenarioSearchParam);
        if (CollectionUtils.isEmpty(scenarioData)) {
            return BaseResponse.buildResponse().setNewObj(scenarioData).build();
        }
        return BaseResponse.buildResponse().setNewObj(scenarioData).build();
    }
   /**
     *查询想定缓存
     *@author xupei
     *@date 2023/6/8 9:49
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
   */
    @ApiOperation(value = "查询想定缓存")
    @PostMapping("queryCacheInfo")
    public BaseResponse queryCacheInfo(@RequestBody String data) {
        Map<String,Object> map = deductionService.queryCacheInfo(data);
        return BaseResponse.buildResponse().setObj(map).build();
    }
    /**
      *添加想定缓存
      *@author xupei
      *@date 2023/6/8 9:49
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "添加想定缓存")
    @PostMapping("addCacheInfo")
    public BaseResponse addCacheInfo(@RequestBody String data) {
        boolean b = deductionService.addCacheInfo(data);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
        }
    }
    /**
      * 保存想定信息
      *@author xupei
      *@date 2023/6/8 9:50
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "保存想定信息")
    @PostMapping("addScenarioInfo")
    public BaseResponse addScenarioInfo(@RequestBody String data) {
        boolean b = deductionService.addScenarioInfo(data);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
        }
    }
    /**
      * 计算评分规则
      *@author xupei
      *@date 2023/6/14 9:53
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "评分规则")
    @PostMapping("scoringRule")
    public BaseResponse scoringRule(@RequestBody String data) {
        Map<String,Object> map = deductionService.scoringRule(data);
        return BaseResponse.buildResponse().setObj(map).build();
    }
    /**
      * 单元导入/导出，导入数据库
      * show-0：不展示子菜单，1-展示所有数据
      *@author xupei
      *@date 2023/6/20 14:28
      *@param 
      *@return
    */
    @ApiOperation(value = "单元导入/导出，目录树")
    @PostMapping("queryDeployTreeInfo")
    public BaseResponse queryDeployTreeInfo(@RequestParam(value = "parentId") String parentId) {
        List<HashMap<String, Object>> deployTreeList = deductionService.queryDeployTreeInfo(parentId);  
        return BaseResponse.buildResponse().setObj(deployTreeList).build();
    }
    /**
      *
      *@author xupei
      *@date 2023/7/13 15:12
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "查询部署信息")
    @PostMapping("queryDeployInfo")
    public BaseResponse queryDeployInfo(@RequestParam(value = "parentId") String parentId) {
        List<HashMap<String, Object>> deployTreeList = deductionService.queryDeployInfo(parentId);
        return BaseResponse.buildResponse().setObj(deployTreeList).build();
    }

    /**
      * 将所选单元/编组保存到数据库
      *@author xupei
      *@date 2023/6/20 15:06
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "将所选单元/编组保存到数据库")
    @PostMapping("addUnitToDataBase")
    public BaseResponse addUnitToDataBase(@RequestBody DeployfileVo deployfileVo) {
        boolean b = deductionService.addUnitToDataBase(deployfileVo);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
        }
    }
    /**
      * 导出文件
      *@author xupei
      *@date 2023/6/21 11:05
      *@param
      *@return void
    */
    @ApiOperation(value = "将所选单元/编组保存到文件")
    @PostMapping("downLoadFile")
    public void downLoadFile(@RequestBody DeployfileVo deployfileVo, HttpServletResponse response){
        String str = deductionService.downLoadFile(deployfileVo);
        String name = deployfileVo.getDeployfilename();
        InputStream is = null;
        OutputStream os = null;
        byte[] bytes = str.getBytes();
        response.addHeader("requestType", "file");
        response.addHeader("Access-Control-Expose-Headers", "requestType");
        try {
            File filepath = new File(ResourceUtils.getURL("").getPath());
            String pathStr = filepath.getAbsolutePath();
            String newPath = pathStr.substring(0, 2);
//            String path = newPath + File.separator + "/ScenarioFile/" + name.replace("/","")+".txt";
//            File txt = new File(path);
            is = new ByteArrayInputStream(bytes);
            os = response.getOutputStream();
            byte[] flush = new byte[1024];
            int len = -1;
            while ((len = is.read(flush)) != -1){
                os.write(flush,0,len);
            }
            String fileName = name +".txt";
            String formFileName = new String(fileName.getBytes("gbk"),"iso-8859-1");
            response.setHeader("Content-Disposition", String.format("attachment;filename=\"%s\"",formFileName));
            response.setContentType("application/x-msdownload");
            response.setCharacterEncoding("UTF-8");
        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            try {
                os.flush();
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                os.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    /**
      * 从文件中加载单元/编组
      *@author xupei
      *@date 2023/6/21 11:25
      *@param
      *@return void
    */
    @ApiOperation(value = "从文件中加载单元/编组")
    @PostMapping("/importFile")
    public BaseResponse importFile(MultipartFile uploadFile){
        List<Map> list = deductionService.importFile(uploadFile);
        return BaseResponse.buildResponse().setObj(list).build();
    }

    @PostMapping("/test")
    public BaseResponse test(@RequestParam(value = "guid") String guid,@RequestParam(value = "type") String type){
        List<Map<String,Object>> list = deductionService.assembleEntityData(guid,type);
        return BaseResponse.buildResponse().setObj(list).build();
    }
    /**
      * 查询货物
      *@author xupei
      *@date 2023/7/3 11:42
      *@param
      *@return
    */
    @ApiOperation(value = "查询货物")
    @PostMapping("/queryCargoInfo")
    public BaseResponse queryCargoInfo(@RequestBody EntityVo entityVo){
        List<Map<String,Object>> list = deductionService.queryCargoInfo(entityVo);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }
    /**
      *查询卫星
      *@author xupei
      *@date 2023/7/5 10:34
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "查询卫星树，按国家、类型查询")
    @PostMapping("queryDataSatelliteTreeInfo")
    public BaseResponse queryDataSatelliteTreeInfo(@RequestParam(value = "currentTime") String currentTime){
        List<Map<String,Object>> list = deductionService.queryDataSatelliteTreeInfo(currentTime);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }
    /**
     *查询卫星数据
     *@author xupei
     *@date 2023/7/5 10:34
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @ApiOperation(value = "查询卫星数据")
    @PostMapping("queryDataSatelliteInfo")
    public BaseResponse queryDataSatelliteInfo(@RequestParam(value = "guid") String guid){
        List<Map<String,Object>> list = deductionService.queryDataSatelliteInfo(guid);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }
    /**
      *编辑飞机/潜艇/舰艇查询
      *@author xupei
      *@date 2023/7/7 14:09
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "编辑飞机/潜艇/舰艇查询")
    @PostMapping("/queryEntityInfo")
    public BaseResponse queryEntityInfo(@RequestBody EditEntityVo editEntityVo){
        Map<String,Object> map = deductionService.queryEntityInfo(editEntityVo);
        return BaseResponse.buildResponse().setNewObj(map).build();
    }
    /**
      *查询想定所用的单元数据
      *@author xupei
      *@date 2023/7/11 10:22
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "查询想定所用的单元数据")
    @PostMapping("/queryScenarioUnit")
    public BaseResponse queryScenarioUnit(@RequestBody ScenarioActiveUnits scenarioActiveUnits){
        List<ScenarioActiveUnits> list = deductionService.queryScenarioUnit(scenarioActiveUnits);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }
    /**
      *将想定所用的数据升级到最新数据库版本
      *@author xupei
      *@date 2023/7/11 10:29
      *@param
      *@return
    */
    @ApiOperation(value = "查询想定所用的单元数据")
    @PostMapping("/updateScenarioUnitToDataBase")
    public BaseResponse updateScenarioUnitToDataBase(@RequestBody String data){
        boolean b = deductionService.updateScenarioUnitToDataBase(data);
        return BaseResponse.buildResponse().setNewObj(b).build();
    }
    /**
      * 导出想定报告（word）
      *@author xupei
      *@date 2023/7/17 15:46
      *@param
      *@return com.hsfw.dbmodule.utils.BaseResponse
    */
    @ApiOperation(value = "导出想定报告（word）")
    @PostMapping("exportScenarioReport")
    public BaseResponse exportScenarioReport(@RequestBody ScenarioSearchParam scenarioSearchParam){
        List<Map<String,Object>> list = deductionService.exportScenarioReport(scenarioSearchParam);
        return BaseResponse.buildResponse().setNewObj(list).build();
    }
}