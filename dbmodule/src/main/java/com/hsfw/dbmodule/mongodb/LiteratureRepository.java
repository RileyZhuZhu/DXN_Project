package com.hsfw.dbmodule.mongodb;

import com.hsfw.dbmodule.entity.mongodb.LiteratureEntity;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 文献数据MongoDB仓库接口
 */
@Service
public interface LiteratureRepository extends BaseMongoRepository<LiteratureEntity> {
    
    // ========== 章节文献操作 ==========
    
    // 查询所有章节文献
    List<LiteratureEntity> findAllBookChapters();
    
    // 根据条件查询章节文献
    List<LiteratureEntity> findBookChaptersByQuery(Query query);
    
    // ========== 期刊文章操作 ==========
    
    // 查询所有期刊文章
    List<LiteratureEntity> findAllJournalArticles();
    
    // 根据条件查询期刊文章
    List<LiteratureEntity> findJournalArticlesByQuery(Query query);
    
    // ========== 会议论文操作 ==========
    
    // 查询所有会议论文
    List<LiteratureEntity> findAllConferenceProceedings();
    
    // 根据条件查询会议论文
    List<LiteratureEntity> findConferenceProceedingsByQuery(Query query);
    
    // ========== 图书参考条目操作 ==========
    
    // 查询所有图书参考条目
    List<LiteratureEntity> findAllBookReferenceEntries();
    
    // 根据条件查询图书参考条目
    List<LiteratureEntity> findBookReferenceEntriesByQuery(Query query);
    
    // ========== 其他文献操作 ==========
    
    // 查询所有其他文献
    List<LiteratureEntity> findAllOtherLiterature();
    
    // 根据条件查询其他文献
    List<LiteratureEntity> findOtherLiteratureByQuery(Query query);
}
