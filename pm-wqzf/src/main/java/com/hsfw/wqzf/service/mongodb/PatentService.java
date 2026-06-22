package com.hsfw.wqzf.service.mongodb;

import com.hsfw.dbmodule.entity.mongodb.PatentEntity;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;

import org.springframework.data.mongodb.core.query.Query;

import java.util.List;
import java.util.Map;

/**
 * 专利数据MongoDB服务接口
 */
public interface PatentService extends BaseMongoService<PatentEntity> {
    
    // ========== 通用专利操作 ==========
    // 根据关键词查询专利
    List<PatentEntity> findByKeywords(String[] keywords);
    
    // 根据专题ID查询专利
    List<PatentEntity> findByTopicId(Integer topicId);
    
    // 根据专利类型查询
    List<PatentEntity> findByType(String type);
    
    // 高级检索
    List<PatentEntity> advancedSearch(Query query);
    
    // ========== 发明专利操作 ==========
    List<PatentEntity> findAllInventionPatents();
    List<PatentEntity> findInventionPatentsByQuery(Query query);
    
    // ========== 实用新型专利操作 ==========
    List<PatentEntity> findAllUtilityModelPatents();
    List<PatentEntity> findUtilityModelPatentsByQuery(Query query);
    
    // ========== 外观设计专利操作 ==========
    List<PatentEntity> findAllDesignPatents();
    List<PatentEntity> findDesignPatentsByQuery(Query query);
    
    // ========== 统计操作 ==========
    /**
     * 统计patent_db中所有集合的专利总数
     * @return 专利总数
     */
    Integer countAllPatents();
    
    // ========== 全局查询操作 ==========
    /**
     * 根据title模糊查询patent_db中所有集合的数据
     * @param title 模糊查询的标题关键字
     * @return 所有匹配的专利列表
     */
    List<PatentEntity> searchAllCollectionsByQuery(ConditionVo vo);
    
    /**
     * 根据title模糊查询patent_db中所有集合的数据（支持分页）
     * @param title 模糊查询的标题关键字
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页数量
     * @return 分页匹配的专利列表
     */
    List<PatentEntity> searchAllCollectionsByQuery(ConditionVo conditionVo, Integer pageNum, Integer pageSize);
    
    /**
     * 根据title模糊查询patent_db中所有集合的总记录数
     * @param title 模糊查询的标题关键字
     * @return 匹配的总记录数
     */
    long countAllCollectionsByQuery(ConditionVo conditionVo, String collection);
    
    /**
     * 查询patent_db库中所有集合的publisher字段，返回去重后的结果
     * @return 去重后的publisher列表
     */
    List<String> getAllUniquePublishers();
    
    
    /**
     * 根据ID列表批量查询专利
     * @param ids 专利ID列表
     * @return 匹配的专利实体列表
     */
    List<PatentEntity> searchByIds(List<String> ids);

        /**
     * 查询专利数据库
     * 
     * @param conditionVo
     * @return
     */
    Map<String, Object> queryPatent(ConditionVo conditionVo);

    /**
     * @title 带限制的查询
     * @description 查询专利数据，限制返回数量，避免OOM
     * @param vo 查询条件对象
     * @param limit 最大返回数量
     * @return List<PatentEntity> 专利列表
     * @author hyy
     * @time 2026-06-01
     */
    List<PatentEntity> searchWithLimit(ConditionVo vo, int limit);

    /**
     * 构建专利查询条件
     */
    Query buildPatentQuery(ConditionVo vo);


}
