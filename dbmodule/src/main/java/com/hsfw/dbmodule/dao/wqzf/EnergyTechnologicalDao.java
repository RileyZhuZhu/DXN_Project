package com.hsfw.dbmodule.dao.wqzf;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.hsfw.dbmodule.entity.wqzf.EnergyTechnological;

/**
 * @title 技术点数据访问接口
 * @description 技术点相关数据访问接口
 * @author huangyy
 * @date 2026年01月06日
 * @version 1.0
 */
@Mapper
public interface EnergyTechnologicalDao {
    /**
     * @title 新增技术点
     * @description 添加一个新的技术点
     * @param technological 技术点对象
     * @return 添加结果
     */
    int insert(EnergyTechnological technological);

     /**
      * @title 更新技术点
      * @description 更新技术点信息
      * @param technological 技术点对象
      * @return 更新结果
      */
    int update(EnergyTechnological technological);

     /**
      * @title 删除技术点
      * @description 根据ID删除技术点
      * @param id 技术点ID
      * @return 删除结果
      */
    int delete(Long id);

     /**
      * @title 批量删除技术点
      * @description 批量删除多个技术点
      * @param ids 技术点ID列表
      * @return 删除结果
      */
    int batchDelete(List<Long> ids);

     /**
      * @title 查询技术点
      * @description 根据ID查询技术点信息
      * @param id 技术点ID
      * @return 技术点对象
      */
    EnergyTechnological selectByIdAndName(Integer id, String name);

     /**
      * @title 批量查询技术点
      * @description 根据ID列表批量查询技术点信息
      * @param ids 技术点ID列表
      * @return 技术点列表
      */
    List<EnergyTechnological> queryByIds(List<Integer> ids);

    /**
     * @title 查询所有技术点
     * @description 查询所有技术点信息
     * @return 技术点列表
     */
    List<EnergyTechnological> selectAll();

    /**
     * @title 查询技术点
     * @description 根据名称查询技术点信息
     * @param name 技术点名称
     * @return 技术点列表
     */
    List<EnergyTechnological> selectByName(String name);
        
    /**
     * @title 查询关键技术点列表
     * @description 查询所有关键技术点信息
     * @return 关键技术点列表
     */
    List<EnergyTechnological> selectKeyList();

    /**
     * @title 查询技术点总数
     * @description 查询技术点总数
     * @return 总数
     */
    Integer selectCount();

    /**
     * @title 根据评判标准查询前五名技术点
     * @description 根据创新水平、技术成熟度或技术增加值查询前五名技术点
     * @param criteria 评判标准：innovation（创新水平）、maturity（技术成熟度）、enhance（技术增加值）
     * @return 前五名技术点列表
     */
    List<EnergyTechnological> selectTopFiveByCriteria(String criteria);

    /**
     * 通过场景评分表中的id获取技术点信息
     * 用于：多技术点对比获取技术点
     * @param ids
     * @return
     */
    List<EnergyTechnological> queryTechnologicalByAnalysisId(List<Integer> ids);

    /**
     * @title 通过技术点查询相关文献id-技术点表为 technical_point (张杰创建python)
     * @description 查询所有技术点的相关文献id
     * @param name 技术点名称
     * @return 所有技术点的相关文献id列表
     */
    List<Map<String, Object>> selectArticleList(@Param("name") String name);


    /**
     * @title 更新技术点竞评估值
     * @description 更新技术点的竞评估值
     * @param name 技术点名称
     * @param evaluationValue 竞评估值
     * @return 更新结果
     */
    int updateTechnologicalPoint(EnergyTechnological technological);

    /**
     * @title 查询所有技术点的占比
     * @description 查询所有技术点的占比
     * @return 所有技术点的占比(饼图)
     */
    List<Map<String, Object>> selectProportion();

    /**
     * @title 查询所有技术点top10
     * @description 查询所有技术点的top10，根据创新水平、技术成熟度、技术增加值计算
     * @param enhance 技术增加值权重
     * @param maturity 技术成熟度权重
     * @param total 文献数量权重
     * @return 所有技术点的
     * 通过权重计算技术点，文献数量、技术成熟度、技术增加值的权重为动态获取参数
     * 技术成熟度计算数据为越小越成熟，所以累计时减去
     */
    List<EnergyTechnological> selectProportionNew(@Param("enhance") Double enhance, @Param("maturity") Double maturity, @Param("total") Double total);


    /**
     * @title 查询需要更新分析数据的技术点
     * @description 查询满足以下条件的技术点：
     *              1. innovation、maturity、enhance 任意一个值为空
     *              2. 或者 update_time 早于 technical_point 表内对应技术点 created_at 最晚时间
     * @return 需要更新的技术点列表
     * @author hyy
     * @time 2026-05-27
     */
    List<EnergyTechnological> selectNeedUpdateTechnological();


}