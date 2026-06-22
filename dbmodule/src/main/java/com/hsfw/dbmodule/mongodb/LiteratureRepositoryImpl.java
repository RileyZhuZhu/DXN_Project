package com.hsfw.dbmodule.mongodb;

import com.hsfw.dbmodule.entity.mongodb.LiteratureEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 文献数据MongoDB仓库实现类
 */
@Repository
public class LiteratureRepositoryImpl extends BaseMongoRepositoryImpl<LiteratureEntity> implements LiteratureRepository {
    
    // 文献集合名称常量
    private static final String COLLECTION_BOOK_CHAPTERS = "book_chapters";
    private static final String COLLECTION_JOURNAL_ARTICLES = "journal_articles";
    private static final String COLLECTION_CONFERENCE_PROCEEDINGS = "conference_proceedings";
    private static final String COLLECTION_BOOK_REFERENCE_ENTRIES = "book_reference_entries";
    private static final String COLLECTION_OTHER_LITERATURE = "other_literature";
    
    // 注入文献数据库的MongoTemplate
    @Autowired
    @Qualifier("literatureMongoTemplate")
    @Override
    protected void setMongoTemplate(MongoTemplate mongoTemplate) {
        super.setMongoTemplate(mongoTemplate);
    }
    
    // 构造方法
    public LiteratureRepositoryImpl() {
        super(LiteratureEntity.class);
    }
    
    // ========== 章节文献操作实现 ==========
    
    @Override
    public List<LiteratureEntity> findAllBookChapters() {
        return findAll(COLLECTION_BOOK_CHAPTERS);
    }
    
    @Override
    public List<LiteratureEntity> findBookChaptersByQuery(Query query) {
        return findByQuery(query, COLLECTION_BOOK_CHAPTERS);
    }
    
    // ========== 期刊文章操作实现 ==========
    
    @Override
    public List<LiteratureEntity> findAllJournalArticles() {
        return findAll(COLLECTION_JOURNAL_ARTICLES);
    }
    
    @Override
    public List<LiteratureEntity> findJournalArticlesByQuery(Query query) {
        return findByQuery(query, COLLECTION_JOURNAL_ARTICLES);
    }
    
    // ========== 会议论文操作实现 ==========
    
    @Override
    public List<LiteratureEntity> findAllConferenceProceedings() {
        return findAll(COLLECTION_CONFERENCE_PROCEEDINGS);
    }
    
    @Override
    public List<LiteratureEntity> findConferenceProceedingsByQuery(Query query) {
        return findByQuery(query, COLLECTION_CONFERENCE_PROCEEDINGS);
    }
    
    // ========== 图书参考条目操作实现 ==========
    
    @Override
    public List<LiteratureEntity> findAllBookReferenceEntries() {
        return findAll(COLLECTION_BOOK_REFERENCE_ENTRIES);
    }
    
    @Override
    public List<LiteratureEntity> findBookReferenceEntriesByQuery(Query query) {
        return findByQuery(query, COLLECTION_BOOK_REFERENCE_ENTRIES);
    }
    
    // ========== 其他文献操作实现 ==========
    
    @Override
    public List<LiteratureEntity> findAllOtherLiterature() {
        return findAll(COLLECTION_OTHER_LITERATURE);
    }
    
    @Override
    public List<LiteratureEntity> findOtherLiteratureByQuery(Query query) {
        return findByQuery(query, COLLECTION_OTHER_LITERATURE);
    }

    @Override
    public boolean exists(Query query, String collectionName) {
        try {
            return mongoTemplate.exists(query, entityClass, collectionName);
        } catch (Exception e) {
            return false;
        }
    }

}
