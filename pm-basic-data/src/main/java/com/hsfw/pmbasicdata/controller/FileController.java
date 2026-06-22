package com.hsfw.pmbasicdata.controller;

import com.hsfw.dbmodule.entity.FileInfoDO;
import com.hsfw.dbmodule.entity.FileInfoQuery;
import com.hsfw.dbmodule.utils.BaseResponse;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.pmbasicdata.service.FileService;
import io.swagger.annotations.*;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;

/**
 * @author 邓康欣
 * @date 20201029
 * @description 文档管理的控制类
 */
@Api(tags = "文档管理控制类")
@RestController
@RequestMapping("/file/")
public class FileController {
    @Autowired
    FileService fileService;

    /**
     * @author 邓康欣
     * @date 20201029
     * @description 根据文件类别获取当前类下的下拉框数据
     * @param typeCode 类别的code编号
     * @return 类型为HashMap<String, Object>的下拉框数据
     * */
    @ApiOperation(value = "根据文件类别获取当前类下的下拉框数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"), @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "typeCode", paramType = "query", value = "类别的typeCode", dataType = "string", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "dropdown-data", method = RequestMethod.GET)
    public BaseResponse getDropdownData(String typeCode) {
        Map<String, Object> obj = fileService.getDropdownData(typeCode);
        return BaseResponse.buildResponse().setObj(obj).build();
    }

    /**
     * @author 邓康欣
     * @date 20201029
     * @description 获取文件类别数据
     * @return 类型为HashMap<String, Object>的类别数据
     * */
    @ApiOperation(value = "获取文件类别数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"), @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @RequestMapping(value = "category-data", method = RequestMethod.GET)
    public BaseResponse getCategoryData() {
        List<Map<String, Object>> obj = fileService.getCategoryData();
        return BaseResponse.buildResponse().setObj(obj).build();
    }

    /**
     * @author 邓康欣
     * @date 20201104
     * @description 获取文件来源数据
     * @return 类型为List<Map<String, Object>>的类别数据
     * */
    @ApiOperation(value = "获取文件来源数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"), @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @RequestMapping(value = "source-data", method = RequestMethod.GET)
    public BaseResponse getSourceData() {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        List<Map<String, Object>> obj = fileService.getSourceData();
        return BaseResponse.buildResponse().setObj(obj).build();
    }

    /**
     * @author 邓康欣
     * @date 20201029
     * @description 根据筛选条件查询文件分页数据
     * @param query 文件条件筛选对象
     * @return 类型为HashMap<String, Object>的文件分页数据
     * */
    @ApiOperation(value = "根据筛选条件获取文件分页数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"), @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "query", paramType = "query", value = "类别的typeCode", dataType = "FileInfoQuery", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "file-table-data", method = RequestMethod.GET)
    public BaseResponse getFileData(FileInfoQuery query) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        Map<String, Object> obj = fileService.getFileData(query);
        return BaseResponse.buildResponse().setObj(obj).build();
    }

    /**
     * @author 邓康欣
     * @date 20201029
     * @description 根据id删除文件
     * @param ids 文件id集合
     * @return 是否删除成功
     * */
    @ApiOperation(value = "根据id集合删除文件")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"), @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "ids", paramType = "query", value = "文件的id集合", dataType = "List<Integer>", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "file-data", method = RequestMethod.DELETE)
    public BaseResponse deleteFileData(@RequestParam List<Integer> ids) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        if (ObjectUtils.isEmpty(ids)) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        } else {
            Boolean b = fileService.deleteFileByIds(ids);
            if (b) {
                return BaseResponse.buildResponse().setObj(b).build();
            } else {
                return BaseResponse.buildResponse().setCode(ResponseCode.DELETE_ERROR).build();
            }
        }
    }

    /**
     * @author 邓康欣
     * @date 20201029
     * @description 根据id更新文件
     * @param query 文件信息
     * @return 是否更新成功
     * */
    @ApiOperation(value = "根据id更新文件数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"), @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "query", paramType = "query", value = "类别的typeCode", dataType = "FileInfoQuery", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "file-data", method = RequestMethod.PUT)
    public BaseResponse updateFileData(FileInfoQuery query) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        Boolean b = fileService.updateFileById(query);
        if (b) {
            return BaseResponse.buildResponse().setObj(b).build();
        } else {
            return BaseResponse.buildResponse().setCode(ResponseCode.UPDATE_ERROR).build();
        }
    }

    /**
     * @author 邓康欣
     * @date 20201030
     * @description 新增枚举数据
     * @param enumType 枚举类型
     * @param enumName 新增枚举名称
     * @return 是否新增成功
     * */
    @ApiOperation(value = "添加枚举数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "enumType", paramType = "String", value = "类型标识", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "enumName", paramType = "String", value = "要添加的枚举名称", dataType = "String", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "enum-data", method = RequestMethod.POST)
    public BaseResponse addEnumData(String enumType, String enumName) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        if (StringUtils.isEmpty(enumType) || StringUtils.isEmpty(enumName)) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        } else {
            try {
                boolean b = fileService.addEnumData(enumType, enumName);
                if (b) {
                    return BaseResponse.buildResponse().setObj(b).build();
                } else {
                    return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
                }
            } catch (Exception e) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).setMessage(e.getMessage()).build();
            }
        }
    }

    /**
     * @author 邓康欣
     * @date 20201030
     * @description 编辑枚举数据
     * @param enumType 枚举类型
     * @param enumId 枚举编号
     * @param enumName 新增枚举名称
     * @return 是否编辑成功
     * */
    @ApiOperation(value = "编辑枚举数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "enumType", paramType = "Integer", value = "枚举标识", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "enumId", paramType = "Integer", value = "枚举数据编号", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "enumName", paramType = "String", value = "枚举数据名称", dataType = "String", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "/enum-data", method = RequestMethod.PUT)
    public BaseResponse editEnumData(String enumType, Integer enumId, String enumName) {
        if (StringUtils.isEmpty(enumType) || ObjectUtils.isEmpty(enumId) || StringUtils.isEmpty(enumName)) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        } else {
            try {
                //解决子线程获取不到用户信息
                RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
                RequestContextHolder.setRequestAttributes(requestAttributes,true);

                boolean b = fileService.editEnumData(enumType, enumId, enumName);
                if (b) {
                    return BaseResponse.buildResponse().setObj(b).build();
                } else {
                    return BaseResponse.buildResponse().setCode(ResponseCode.UPDATE_ERROR).build();
                }
            } catch (Exception e) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).setMessage(e.getMessage()).build();
            }
        }
    }

    /**
     * @author 邓康欣
     * @date 20201030
     * @description 根据id删除枚举数据
     * @param enumType 枚举类型
     * @param enumId 枚举编号
     * @param typeCode 枚举typeCode
     * @return 是否删除成功
     * */
    @ApiOperation(value = "删除枚举数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "enumType", paramType = "String", value = "枚举类型标识", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "enumId", paramType = "Integer", value = "枚举数据编号", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "typeCode", paramType = "String", value = "枚举数据typeCode", dataType = "String", defaultValue = "", required = true),
            }

    )
    @RequestMapping(value = "/enum-data", method = RequestMethod.DELETE)
    public BaseResponse deleteEnumData(String enumType, Integer enumId, String typeCode) {
        if (StringUtils.isEmpty(enumType) || ObjectUtils.isEmpty(typeCode) || ObjectUtils.isEmpty(enumId)) {
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        } else {
            try {
                //解决子线程获取不到用户信息
                RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
                RequestContextHolder.setRequestAttributes(requestAttributes,true);

                boolean b = fileService.deleteEnumData(enumType, enumId, typeCode);
                if (b) {
                    return BaseResponse.buildResponse().setObj(b).build();
                } else {
                    return BaseResponse.buildResponse().setCode(ResponseCode.DELETE_ERROR).build();
                }
            } catch (Exception e) {
                return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).setMessage(e.getMessage()).build();
            }
        }
    }

    /**
     * @author 邓康欣
     * @date 20201103
     * @description 导入文件资料
     * @param category 文件类别
     * @param source 文件来源
     * @param objType 是否是obj对象
     * @param uploadFiles 导入资料文件
     * @return 是否导入成功
     * */
    @ApiOperation(value = "导入资料文件")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "category", paramType = "query", value = "文件类别", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "source", paramType = "query", value = "文件来源", dataType = "String", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "objType", paramType = "query", value = "是否是obj对象", dataType = "Integer", defaultValue = "0", required = true),
                    @ApiImplicitParam(name = "uploadFileArray", paramType = "query", value = "资料文件", dataType = "MultipartFile", defaultValue = "", required = true),
            }
    )
    @RequestMapping(value = "/file-data", method = RequestMethod.POST)
    public BaseResponse importFile(String category, String source, Integer objType, MultipartFile[] uploadFiles, HttpServletRequest request) {
        try {
            if (StringUtils.isEmpty(category) || StringUtils.isEmpty(source) || ObjectUtils.isEmpty(objType)
                    || !(objType == 1 || objType == 0)) {
                // objType只可能有两种值，0：不是三维模型obj格式的文件，1：是；
                return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
            } else {
                //解决子线程获取不到用户信息
                RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
                RequestContextHolder.setRequestAttributes(requestAttributes,true);

                boolean b = fileService.addFileData(category, source, objType, uploadFiles, request);
                if (b) {
                    return BaseResponse.buildResponse().setObj(b).build();
                } else {
                    return BaseResponse.buildResponse().setCode(ResponseCode.INSERT_ERROR).build();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
    }

    /**
     * @author 邓康欣
     * @date 20201103
     * @description 批量导出文件资料
     * @param ids 文件编号集合
     * @return 文件的数据
     * */
    @ApiOperation(value = "导出资料文件")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "ids", paramType = "query", value = "资料文件", dataType = "List<Integer>", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "/export-data", method = RequestMethod.POST)
    public void exportFile(@RequestParam List<Integer> ids, HttpServletResponse response) {
        //解决子线程获取不到用户信息
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        RequestContextHolder.setRequestAttributes(requestAttributes,true);

        File zipfile = fileService.exportFiles(ids);
        BufferedInputStream fin = null;
        response.addHeader("requestType", "file");
        response.addHeader("Access-Control-Expose-Headers", "requestType");
        try {
            fin = new BufferedInputStream(new FileInputStream(zipfile));
            OutputStream out = response.getOutputStream();
            int len;
            byte[] buffer = new byte[2048];
            while ((len = fin.read(buffer)) != -1) {
                out.write(buffer, 0, len);
            }
            response.setHeader("Content-Disposition", "attachment; filename=\"文档资料.zip\"");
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
     * @date 20201109
     * @description 获取文件预览数据
     * @param fileId 文件编号
     * @return 文件对象数据
     * */
    @ApiOperation(value = "文件预览数据")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "fileId", paramType = "query", value = "预览文件", dataType = "Integer", defaultValue = "", required = true),
            }
    )
    @RequestMapping(value = "/file-view-data", method = RequestMethod.POST)
    public void previewFile(@RequestParam Integer fileId, HttpServletResponse response) {
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            FileInfoDO fileData = fileService.getFileDataForView(fileId);
            String suffix = fileData.getFormat();
            String fileName = fileData.getName() + "." + suffix;
            response.addHeader("requestType", "file");
            response.addHeader("Access-Control-Expose-Headers", "requestType");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
            response.addHeader("Content-Length", "" + fileData.getContent().length);
            response.setContentType(fileData.getContentType());
            IOUtils.write(fileData.getContent(), response.getOutputStream());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 视频下载
     *
     * @param fileId
     * @param name
     * @param filePath
     * @return
     * @throws Exception
     * @author Ly
     * @DATE 2021-01-13
     */
    @ApiOperation(value = "视频预览")
    @ApiResponses(value = {@ApiResponse(code = 200, message = "数据正常"),
            @ApiResponse(code = 404, message = "程序正常，但是没有数据")})
    @ApiImplicitParams(
            {
                    @ApiImplicitParam(name = "fileId", paramType = "query", value = "预览文件", dataType = "Integer", defaultValue = "", required = true),
                    @ApiImplicitParam(name = "name", paramType = "query", value = "文件名", dataType = "String", defaultValue = "", required = true)
            }
    )
    @RequestMapping(value = "/video", method = RequestMethod.POST)
    public BaseResponse videoPreview(@RequestParam Integer fileId, @RequestParam String name) throws Exception {
        try {
            //解决子线程获取不到用户信息
            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            RequestContextHolder.setRequestAttributes(requestAttributes,true);

            fileService.downloadVideoForView(fileId, name);
        } catch (Exception e) {
            BaseResponse.buildResponse().setCode(ResponseCode.BAD_REQUEST).build();
        }
        return BaseResponse.buildResponse().setCode(ResponseCode.SUCCESS).build();
    }
}