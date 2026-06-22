package com.hsfw.pmbasicdata.service;

import com.hsfw.dbmodule.entity.FileInfoDO;
import com.hsfw.dbmodule.entity.FileInfoQuery;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.List;
import java.util.Map;

/**
 * @author 邓康欣
 * @date 20201029
 * @description 文档管理的业务接口类
 */
public interface FileService {
    /**
     * @param typeCode 类别的code编号
     * @return 类型为HashMap<String   ,       Object>的下拉框数据
     * @author 邓康欣
     * @date 20201029
     * @description 根据文件类别获取当前类下的下拉框数据
     */
    Map<String, Object> getDropdownData(String typeCode);

    /**
     * @return 类型为HashMap<String   ,       Object>的类别数据
     * @author 邓康欣
     * @date 20201029
     * @description 获取文件类别数据
     */
    List<Map<String, Object>> getCategoryData();

    /**
     * @return 类型为List<Map   <   String   ,       Object>>的类别数据
     * @author 邓康欣
     * @date 20201104
     * @description 获取文件来源数据
     */
    List<Map<String, Object>> getSourceData();

    /**
     * @param query 文件条件筛选对象
     * @return 类型为HashMap<String   ,       Object>的文件分页数据
     * @author 邓康欣
     * @date 20201029
     * @description 根据筛选条件查询文件分页数据
     */
    Map<String, Object> getFileData(FileInfoQuery query);

    /**
     * @param ids 文件id集合
     * @return 是否删除成功
     * @author 邓康欣
     * @date 20201029
     * @description 根据id删除文件
     */
    Boolean deleteFileByIds(List<Integer> ids);

    /**
     * @param query 文件信息
     * @return 是否更新成功
     * @author 邓康欣
     * @date 20201029
     * @description 根据id更新文件
     */
    Boolean updateFileById(FileInfoQuery query);

    /**
     * @param enumType 枚举类型
     * @param enumName 新增枚举名称
     * @return 是否新增成功
     * @author 邓康欣
     * @date 20201030
     * @description 新增枚举数据
     */
    Boolean addEnumData(String enumType, String enumName);

    /**
     * @param enumType 枚举类型
     * @param enumId   枚举编号
     * @param enumName 新增枚举名称
     * @return 是否编辑成功
     * @author 邓康欣
     * @date 20201030
     * @description 编辑枚举数据
     */
    Boolean editEnumData(String enumType, Integer enumId, String enumName);

    /**
     * @param enumType 枚举类型
     * @param enumId   枚举编号
     * @param typeCode 枚举typeCode
     * @return 是否删除成功
     * @author 邓康欣
     * @date 20201030
     * @description 根据id删除枚举数据
     */
    Boolean deleteEnumData(String enumType, Integer enumId, String typeCode);

    /**
     * @param files 导入资料文件
     * @return 是否导入成功
     * @author 邓康欣
     * @date 20201103
     * @description 导入文件资料
     * @param category 文件类别
     * @param source 文件来源
     * @param objType 是否是obj对象
     * @param files 导入资料文件
     * @return 是否导入成功
     * */
    Boolean addFileData(String category, String source, Integer objType, MultipartFile[] files, HttpServletRequest request);

    /**
     * @param ids 文件编号集合
     * @return 文件的数据
     * @author 邓康欣
     * @date 20201103
     * @description 批量导出文件资料
     */
    File exportFiles(List<Integer> ids);

    /**
     * @author 邓康欣
     * @date 20201109
     * @description 获取文件预览数据
     * @param fileId 文件编号
     * @return 文件对象数据
     * */
    FileInfoDO getFileDataForView(Integer fileId);

    /**
     * 下载视频文件
     *
     * @param fileId
     * @param name
     * @author Ly
     * @DATE 2021-01-13
     */
    void downloadVideoForView(Integer fileId, String name);

}
