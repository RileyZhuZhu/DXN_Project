package com.hsfw.dbmodule.dao.wqzf;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import com.hsfw.dbmodule.dto.wqzf.EnergyWeaponProjectQueryDto;
import com.hsfw.dbmodule.entity.wqzf.EnergyWeaponProject;

/**
 * @title 定向能项目数据访问接口
 * @description 定向能项目相关数据访问接口
 * @author huangyy
 * @date 2024年01月01日
 * @version 1.0
 */
@Mapper
public interface EnergyWeaponProjectDao {
    /**
     * @title 新增定向能项目
     * @description 添加一个新的定向能项目
     * @param project 定向能项目对象
     * @return 添加结果
     */
    int insert(EnergyWeaponProject project);

     /**
      * @title 更新定向能项目
      * @description 更新定向能项目信息
      * @param project 定向能项目对象
      * @return 更新结果
      */
    int update(EnergyWeaponProject project);

     /**
      * @title 软删除定向能项目
      * @description 根据ID软删除定向能项目（标记为删除状态）
      * @param id 项目ID
      * @return 软删除结果
      */
    int delete(Integer id);

     /**
      * @title 批量软删除定向能项目
      * @description 批量软删除多个定向能项目（标记为删除状态）
      * @param ids 项目ID列表
      * @return 软删除结果
      */
    int batchDelete(List<Integer> ids);

     /**
      * @title 查询定向能项目
      * @description 根据ID查询定向能项目信息
      * @param id 项目ID
      * @return 定向能项目对象
      */
    EnergyWeaponProject selectById(Integer id);

    /**
     * @title 分页查询定向能项目
     * @description 分页查询所有定向能项目信息
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return 分页结果
     */
    List<EnergyWeaponProject> selectAll(EnergyWeaponProjectQueryDto weaponProjectDto);

    /**
     * @title 查询定向能项目总数
     * @description 根据查询条件查询定向能项目总数
     * @param weaponProjectDto 查询条件
     * @return 总数
     */
    Integer selectCount(EnergyWeaponProjectQueryDto weaponProjectDto);

}