package com.hsfw.dbmodule.mongodb;

import com.hsfw.dbmodule.entity.mongodb.PatentEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 专利数据MongoDB仓库实现类
 */
@Repository
public class PatentRepositoryImpl extends BaseMongoRepositoryImpl<PatentEntity> implements PatentRepository {
    
    // 专利集合名称常量
    private static final String COLLECTION_INVENTION_PATENTS = "invention_patents";
    private static final String COLLECTION_OTHER_PATENTS = "other_patents";
    private static final String COLLECTION_UTILITY_MODEL_PATENTS = "utility_model_patents"; // 保留用于兼容性
    private static final String COLLECTION_DESIGN_PATENTS = "design_patents"; // 保留用于兼容性
    
    // 注入专利数据库的MongoTemplate
    @Autowired
    @Qualifier("patentMongoTemplate")
    @Override
    protected void setMongoTemplate(MongoTemplate mongoTemplate) {
        super.setMongoTemplate(mongoTemplate);
    }
    
    // 构造方法
    public PatentRepositoryImpl() {
        super(PatentEntity.class);
    }
    
    // ========== 发明专利操作实现 ==========
    
    @Override
    public List<PatentEntity> findAllInventionPatents() {
        return findAll(COLLECTION_INVENTION_PATENTS);
    }
    
    @Override
    public List<PatentEntity> findInventionPatentsByQuery(Query query) {
        return findByQuery(query, COLLECTION_INVENTION_PATENTS);
    }
    
    // ========== 实用新型专利操作实现 ==========
    
    @Override
    public List<PatentEntity> findAllUtilityModelPatents() {
        return findAll(COLLECTION_UTILITY_MODEL_PATENTS);
    }
    
    @Override
    public List<PatentEntity> findUtilityModelPatentsByQuery(Query query) {
        return findByQuery(query, COLLECTION_UTILITY_MODEL_PATENTS);
    }
    
    // ========== 外观设计专利操作实现 ==========
    
    @Override
    public List<PatentEntity> findAllDesignPatents() {
        return findAll(COLLECTION_DESIGN_PATENTS);
    }
    
    @Override
    public List<PatentEntity> findDesignPatentsByQuery(Query query) {
        return findByQuery(query, COLLECTION_DESIGN_PATENTS);
    }
    
    // ========== 其他专利操作实现 ==========
    
    @Override
    public List<PatentEntity> findAllOtherPatents() {
        return findAll(COLLECTION_OTHER_PATENTS);
    }
    
    @Override
    public List<PatentEntity> findOtherPatentsByQuery(Query query) {
        return findByQuery(query, COLLECTION_OTHER_PATENTS);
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
