package com.hsfw.dbmodule.dao.wqzf;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.hsfw.dbmodule.entity.wqzf.EnergyWeaponProjectFile;

/**
 * @title 定向能项目文件数据访问接口
 * @description 定向能项目文件相关数据访问接口
 * @author huangyy
 * @date 2026年1月04日
 * @version 1.0
 */
@Mapper
public interface EnergyWeaponProjectFileDao {
    
    /**
     * @title 新增项目文件
     * @description 添加一个新的项目文件
     * @param file 项目文件对象
     * @return 添加结果
     */
    int insert(EnergyWeaponProjectFile file);
    
    /**
     * @title 批量新增项目文件
     * @description 批量添加多个项目文件
     * @param files 项目文件对象列表
     * @return 添加结果
     */
    int batchInsert(List<EnergyWeaponProjectFile> files);
    
    /**
     * @title 更新项目文件
     * @description 更新项目文件信息
     * @param file 项目文件对象
     * @return 更新结果
     */
    int update(EnergyWeaponProjectFile file);
    
    /**
     * @title 删除项目文件
     * @description 根据ID删除项目文件
     * @param id 文件ID
     * @return 删除结果
     */
    int delete(Long id);
    
    /**
     * @title 批量删除项目文件
     * @description 批量删除多个项目文件
     * @param ids 文件ID列表
     * @return 删除结果
     */
    int batchDelete(List<Long> ids);
    
    /**
     * @title 查询项目文件
     * @description 根据ID查询项目文件信息
     * @param id 文件ID
     * @return 项目文件对象
     */
    List<EnergyWeaponProjectFile> selectByProjectId(Integer id);

    /**
     * @title 根据项目id 删除文件
     * @description 根据项目id 删除文件
     * @param id
     * @return 删除文件数量
     */
    Integer deleteByProject(@Param("projectId") Integer project_id,@Param("ids") List<Integer> ids);
    
    /**
     * @title 查询所有项目文件
     * @description 查询所有项目文件信息
     * @return 项目文件列表
     */
    List<EnergyWeaponProjectFile> selectAll();
    
    /**
     * @title 根据文件ID查询项目文件
     * @description 根据文件ID查询项目文件信息
     * @param id 文件ID
     * @return 项目文件对象
     */
    EnergyWeaponProjectFile selectById(Integer id);

    
}
