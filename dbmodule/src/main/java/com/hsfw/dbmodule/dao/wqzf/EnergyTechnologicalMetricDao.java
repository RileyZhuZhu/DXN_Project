/**
 * @title 技术点指标数据访问对象（DAO）
 * @description 提供对技术点指标表的数据库操作
 * @author huangyy
 * @date 2025年12月11日
 * @version 1.0
 */
package com.hsfw.dbmodule.dao.wqzf;

import java.util.List;

import com.hsfw.dbmodule.entity.wqzf.EnergyTechnologicalMetric;

public interface EnergyTechnologicalMetricDao {
    
    /**
     * 查询所有技术点指标数据
     * @return 技术点指标数据列表
     */
    List<EnergyTechnologicalMetric> queryAll();

    /**
     * 根据父级ID查询技术点指标数据
     * @param parentId 父级ID
     * @return 对应父级的技术点指标数据列表
     */
    List<EnergyTechnologicalMetric> queryByParentId(Integer parentId);

    /**
     * 根据ID列表批量查询技术点指标数据
     * @param childId ID列表
     * @return 对应ID的技术点指标数据列表
     */
    List<EnergyTechnologicalMetric> queryByIds(List<Integer> childId);

}
