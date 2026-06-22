package com.hsfw.dbmodule.dao;

import com.hsfw.dbmodule.entity.FileInfoDO;
import com.hsfw.dbmodule.entity.FileInfoQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface FileDao {
    /**
     * @author 邓康欣
     * @date 20201029
     * @description 根据文件类别typeCode,获取当前类下的来源下拉框数据
     * @param typeCode 文件类别的code编号
     * */
    List<Map<String, Object>> selectSourceDataByCategory(@Param("typeCode") String typeCode);
    /**
     * @author 邓康欣
     * @date 20201029
     * @description 根据文件类别typeCode,获取当前类下的格式下拉框数据
     * @param typeCode 文件类别的code编号
     * */
    List<Map<String, Object>> selectFormatDataByCategory(@Param("typeCode") String typeCode);
    /**
     * @author 邓康欣
     * @date 20201029
     * @description 获取文件类别数据
     * */
    List<Map<String, Object>> selectCategoryData(@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20201029
     * @description 根据筛选条件查询文件总条数
     * @param query 文件条件筛选对象
     * @return 类型为Integer的文件总数据
     * */
    Integer selectFileDataCount(FileInfoQuery query);
    /**
     * @author 邓康欣
     * @date 20201029
     * @description 根据筛选条件查询文件分页数据
     * @param query 文件条件筛选对象
     * @return 类型为HashMap<String, Object>的文件分页数据
     * */
    List<Map<String, Object>> selectFileData(FileInfoQuery query);

    List<String> getGridfsidByIds(@Param("ids") List<Integer> ids,@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20201029
     * @description 根据id删除文件
     * @param ids 文件id集合
     * @return 删除影响行数
     * */
    Integer deleteFileByIds(@Param("ids") List<Integer> ids,@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20201029
     * @description 根据id更新文件
     * @param query 文件信息
     * @return 更新影响行数
     * */
    Integer updateFileById(FileInfoQuery query);
    /**
     * @author 邓康欣
     * @date 20201030
     * @description 判断枚举值是否存在
     * @param tableName 枚举表名
     * @param enumName 新增枚举名称
     * @return 枚举值的typeCode
     * */
    String enumIsExist(@Param("tableName") String tableName, @Param("enumName") String enumName);
    /**
     * @author 邓康欣
     * @date 20201030
     * @description 新增枚举数据
     * @param tableName 枚举表名
     * @param enumName 新增枚举名称
     * @return 新增影响行数
     * */
    Integer insertEnumData(@Param("tableName") String tableName, @Param("enumName") String enumName,@Param("userId") String userId);

    /**
     * @author 邓康欣
     * @date 20201030
     * @description 新增枚举数据
     * @param tableName 枚举表名
     * @param enumName 新增枚举名称
     * @return 编辑影响行数
     * */
    Integer updateEnumDataById(@Param("tableName") String tableName, @Param("enumId") Integer enumId, @Param("enumName") String enumName,@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20201030
     * @description 根据id删除枚举数据
     * @param tableName 枚举表名
     * @param enumId 枚举编号
     * @return 删除影响行数
     * */
    Integer deleteEnumDataById(@Param("tableName") String tableName, @Param("enumId") Integer enumId,@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20201030
     * @description 判断枚举数据是否被使用
     * @param tableName 枚举表名
     * @param typeCode 枚举typeCode
     * @return 使用条数
     * */
    Integer enumIsUsed(@Param("tableName") String tableName, @Param("typeCode") String typeCode);
    /**
     * @author 邓康欣
     * @date 20201103
     * @description 插入文档数据
     * @param entity 文档对象
     * @return 插入影响行数
     * */
    Integer insertFileData(FileInfoDO entity);

    List<FileInfoDO> selectFilesByIds(@Param("ids") List<Integer> ids,@Param("userId") String userId);

}