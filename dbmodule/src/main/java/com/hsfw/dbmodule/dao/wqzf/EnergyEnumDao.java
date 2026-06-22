package com.hsfw.dbmodule.dao.wqzf;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import com.hsfw.dbmodule.entity.wqzf.EnergyEnum;

/**
 * @title 枚举数据访问接口
 * @description 枚举相关数据访问接口
 * @author huangyy
 * @date 2024年01月01日
 * @version 1.0
 */
@Mapper
public interface EnergyEnumDao {
    
    /**
     * @title 新增枚举
     * @description 添加一个新的枚举
     * @param energyEnum 枚举对象
     * @return 添加结果
     */
    int insert(EnergyEnum energyEnum);

    /**
     * @title 更新枚举
     * @description 更新枚举信息
     * @param energyEnum 枚举对象
     * @return 更新结果
     */
    int update(EnergyEnum energyEnum);

    /**
     * @title 删除枚举
     * @description 根据ID删除枚举
     * @param id 枚举ID
     * @return 删除结果
     */
    int delete(Integer id);

    /**
     * @title 批量删除枚举
     * @description 批量删除多个枚举
     * @param ids 枚举ID列表
     * @return 删除结果
     */
    int batchDelete(List<Integer> ids);

    /**
     * @title 查询枚举
     * @description 根据ID查询枚举信息
     * @param id 枚举ID
     * @return 枚举对象
     */
    EnergyEnum selectById(Integer id);

    /**
     * @title 查询所有枚举
     * @description 查询所有枚举信息
     * @return 枚举列表
     */
    List<EnergyEnum> selectAll();

    /**
     * @title 根据父级查询枚举
     * @description 根据父级查询枚举列表
     * @param parent 父级
     * @return 枚举列表
     */
    List<EnergyEnum> selectByParent(String parent);

    /**
     * @title 根据ID查询国家
     * @description 根据ID查询国家信息
     * @param id 枚举ID
     * @return 国家信息
     */
    List<Map<String, Object>> getCountry();

    /**
     * 获取军种信息
     */
    List<Map<String,Object>> getEnumoperatorService();

}
