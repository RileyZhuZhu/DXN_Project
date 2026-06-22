package com.hsfw.wqzf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.hsfw.dbmodule.dto.wqzf.EnergyWeaponProjectDto;
import com.hsfw.dbmodule.dto.wqzf.EnergyWeaponProjectQueryDto;
import com.hsfw.dbmodule.entity.wqzf.EnergyWeaponProject;
import com.hsfw.dbmodule.entity.wqzf.EnergyWeaponProjectFile;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.vo.wqzf.EnergyEnumTreeVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyWeaponProjectVo;
import com.hsfw.wqzf.service.EnergyWeaponProjectService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;
import java.io.IOException;

/**
 * @title 定向能项目相关控制器
 * @description 提供对定向能项目相关的RESTful API接口
 * @author huangyy
 * @date 2025年12月12日
 * @version 1.0
 */
@Api(tags = "定向能项目相关接口")
@RestController 
@RequestMapping("/wqzf/energyWeaponProject")
public class EnergyWeaponProjectController {

    @Autowired
    EnergyWeaponProjectService energyWeaponProjectService;

    /**
     * @title 查询所有定向能项目
     * @description 获取所有非删除状态的定向能项目列表
     * @return 定向能项目列表
     */
    @ApiOperation("查询所有定向能项目")
    @PostMapping("/queryAll")
    @ApiResponses({
        @ApiResponse(code = 200, message = "新增成功", response = EnergyWeaponProjectVo.class),
    })
    public BaseResponse queryAllEnergyWeaponProjects(@RequestBody EnergyWeaponProjectQueryDto queryDto) {
        Map<String,Object> resultMap = energyWeaponProjectService.queryAll(queryDto);
        if (resultMap == null) {
            return BaseResponse.buildResponse().setObj(null).setMessage("未查询到定向能项目").build();
        }
        return BaseResponse.buildResponse().setObj(resultMap).setMessage("查询成功").build();
    }
    
    /**
     * @title 新增定向能项目
     * @description 添加新的定向能项目
     * @param project 定向能项目对象
     * @return 添加结果
     */
    @ApiOperation(value = "新增定向能项目", notes = "成功时返回新增的项目实体，失败时返回错误信息")
    @ApiResponses({
        @ApiResponse(code = 200, message = "新增成功", response = EnergyWeaponProjectVo.class),
    })
    @PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public BaseResponse addEnergyWeaponProject(EnergyWeaponProjectDto project) {
       EnergyWeaponProject result = energyWeaponProjectService.addEnergyWeaponProject(project);
        return BaseResponse.buildResponse().setObj(result).setMessage("新增成功").build();
    }
    
    /**
     * @title 修改定向能项目
     * @description 更新定向能项目信息
     * @param project 定向能项目对象
     * @return 更新结果
     */
    @ApiOperation("修改定向能项目")
    @PostMapping("/update")
    public BaseResponse updateEnergyWeaponProject( EnergyWeaponProjectDto project) {
       EnergyWeaponProject result = energyWeaponProjectService.updateEnergyWeaponProject(project);
       return BaseResponse.buildResponse().setObj(result).setMessage("更新成功").build();
    }
    
    
    /**
     * @title 批量软删除定向能项目
     * @description 批量软删除多个定向能项目（标记为删除状态）
     * @param ids 项目ID列表
     * @return 软删除结果
     */
    @ApiOperation("批量除定向能项目")
    @PostMapping("/batchDelete")
    public BaseResponse batchDeleteEnergyWeaponProjects( @RequestBody EnergyWeaponProjectQueryDto dto) {
        Integer count = energyWeaponProjectService.batchDeleteEnergyWeaponProjects(dto.getIds());
        return BaseResponse.buildResponse().setObj(count).setMessage("成功删除"+count+"条记录").build();
    }
    
    /**
     * @title 导入定向能项目数据
     * @description 从Excel文件导入定向能项目数据
     * @param files 上传的Excel文件（支持多个文件）
     * @return 导入结果
     */
    @ApiOperation("导入定向能项目数据(swagger不支持多文件上传，该接口仅用于postman测试)")
    @PostMapping(value = "/import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public BaseResponse importEnergyWeaponProjects(
            @ApiParam(value = "上传的Excel文件", required = true)
            List<MultipartFile> files) {
        List<EnergyWeaponProjectFile> weaponProjectFiles = energyWeaponProjectService.addFiles(files);
        if (weaponProjectFiles == null || weaponProjectFiles.isEmpty()) {
            return BaseResponse.buildResponse().setObj(null).setMessage("文件上传失败").build();
        }
       return BaseResponse.buildResponse().setObj(weaponProjectFiles).setMessage("文件上传成功").build();
    }

    @ApiOperation("导出定向能项目为Word文档")
    @PostMapping("/export")
    public void exportToWord(@RequestBody EnergyWeaponProjectQueryDto dto, HttpServletResponse response) throws Exception {
        energyWeaponProjectService.exportToWord(dto.getIds(), response);
    }
    
    /**
     * 下载定向能项目文件
     * 根据文件ID下载定向能项目文件
     *
     * @param fileId 文件ID
     * @param response HTTP响应对象
     * @throws Exception 文件不存在或读取失败时抛出异常
     * @author hyy
     * @time 2026-06-01
     */
    @ApiOperation("下载定向能项目文件")
    @GetMapping("/downloadFile")
    public void downloadFile(
            @ApiParam(value = "文件ID", required = true)
            Integer fileId,
            HttpServletResponse response) throws Exception {
        energyWeaponProjectService.downloadFile(fileId, response);
    }
    /**
     * @title 获取枚举下拉列表
     * @description 获取定向能项目相关枚举字段的下拉选项
     * @return 枚举键值对列表
     */
    @ApiOperation("获取枚举下拉列表")
    @GetMapping("/getEnumOptions")
    @ApiResponses({
        @ApiResponse(code = 200, message = "查询成功", response = EnergyEnumTreeVo.class),
    })
    public BaseResponse getEnumOptions() {
        return BaseResponse.buildResponse()
                .setObj(energyWeaponProjectService.getEnergyEnumTree())
                .setMessage("获取枚举下拉列表成功")
                .build();
    }
}
