package com.hsfw.wqzf.service.mongodb;

import com.hsfw.dbmodule.entity.mongodb.LiteratureEntity;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;

import org.springframework.data.mongodb.core.query.Query;

import java.util.List;
import java.util.Map;

/**
 * 文献数据MongoDB服务接口
 */
public interface LiteratureService extends BaseMongoService<LiteratureEntity> {
    
    // ========== 通用文献操作 ==========
    // 根据关键词查询文献
    List<LiteratureEntity> findByKeywords(String[] keywords);
    
    // 根据专题ID查询文献
    List<LiteratureEntity> findByTopicId(Integer topicId);
    
    // 根据文献类型查询
    List<LiteratureEntity> findByType(String type);
    
    // 高级检索
    List<LiteratureEntity> advancedSearch(Query query);
    
    // ========== 章节文献操作 ==========
    List<LiteratureEntity> findAllBookChapters();
    List<LiteratureEntity> findBookChaptersByQuery(Query query);
    
    // ========== 期刊文章操作 ==========
    List<LiteratureEntity> findAllJournalArticles();
    List<LiteratureEntity> findJournalArticlesByQuery(Query query);
    
    // ========== 会议论文操作 ==========
    List<LiteratureEntity> findAllConferenceProceedings();
    List<LiteratureEntity> findConferenceProceedingsByQuery(Query query);
    
    // ========== 图书参考条目操作 ==========
    List<LiteratureEntity> findAllBookReferenceEntries();
    List<LiteratureEntity> findBookReferenceEntriesByQuery(Query query);
    
    // ========== 其他文献操作 ==========
    List<LiteratureEntity> findAllOtherLiterature();
    List<LiteratureEntity> findOtherLiteratureByQuery(Query query);
    
    // ========== 统计操作 ==========
    /**
     * 统计literature_db中所有集合的文献总数
     * @return 文献总数
     */
    Integer countAllLiterature();
    
    // ========== 全局查询操作 ==========
    /**
     * 根据title模糊查询literature_db中所有集合的数据
     * @param title 模糊查询的标题关键字
     * @return 所有匹配的文献列表
     */
    List<LiteratureEntity> searchAllCollectionsByQuery(ConditionVo vo);
    
    /**
     * 根据title模糊查询literature_db中所有集合的数据（支持分页）
     * @param title 模糊查询的标题关键字
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页数量
     * @return 分页匹配的文献列表
     */
    List<LiteratureEntity> searchAllCollectionsByQuery(ConditionVo conditionVo, Integer pageNum, Integer pageSize);
    
    /**
     * 根据title模糊查询literature_db中所有集合的总记录数
     * @param title 模糊查询的标题关键字
     * @return 匹配的总记录数
     */
    long countAllCollectionsByQuery(ConditionVo conditionVo, String table);
    
    /**
     * 查询literature_db库中所有集合的publisher字段，返回去重后的结果
     * @return 去重后的publisher列表
     */
    List<String> getAllUniquePublishers();


    /**
     * 根据ID列表批量查询文献
     * @param ids 文献ID列表
     * @return 匹配的文献实体列表
     */
    List<LiteratureEntity> searchByIds(List<String> ids);

        /**
     * 查询文献数据库
     * 
     * @param conditionVO
     * @return
     */
    Map<String, Object> queryLiterature(ConditionVo conditionVO);

    
    /**
     * @title 带限制的查询
     * @description 查询文献数据，限制返回数量，避免OOM
     * @param vo 查询条件对象
     * @param limit 最大返回数量
     * @return List<LiteratureEntity> 文献列表
     * @author hyy
     * @time 2026-06-01
     */
    List<LiteratureEntity> searchWithLimit(ConditionVo vo, int limit);

    /**
     * 构建专利查询条件
     */
    Query buildLiteratureQuery(ConditionVo vo);    
}
