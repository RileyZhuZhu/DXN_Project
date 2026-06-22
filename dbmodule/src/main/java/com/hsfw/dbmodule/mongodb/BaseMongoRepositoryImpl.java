package com.hsfw.dbmodule.mongodb;

import com.mongodb.client.MongoDatabase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;


/**
 * MongoDB基础仓库实现类
 */
public abstract class BaseMongoRepositoryImpl<T> implements BaseMongoRepository<T> {
    
    protected MongoTemplate mongoTemplate;
    
    // 实体类类型
    protected Class<T> entityClass;
    
    // 构造方法，传入实体类类型
    protected BaseMongoRepositoryImpl(Class<T> entityClass) {
        this.entityClass = entityClass;
    }
    
    // 注入MongoTemplate的方法
    @Autowired
    protected void setMongoTemplate(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }
    
    /**
     * 获取默认集合名称
     */
    protected String getCollectionName() {
        return mongoTemplate.getCollectionName(entityClass);
    }
    
    // ========== 默认集合操作实现 ==========
    
    @Override
    public T save(T entity) {
        return mongoTemplate.save(entity);
    }
    
    @Override
    public List<T> saveAll(List<T> entities) {
        Collection<T> result = mongoTemplate.insertAll(entities);
        return new ArrayList<>(result);
    }
    
    @Override
    public Optional<T> findById(String id) {
        T entity = mongoTemplate.findById(id, entityClass);
        return Optional.ofNullable(entity);
    }
    
    @Override
    public List<T> findAll() {
        return mongoTemplate.findAll(entityClass);
    }
    
    @Override
    public List<T> findByQuery(Query query) {
        return mongoTemplate.find(query, entityClass);
    }
    
    @Override
    public Page<T> findByQuery(Query query, Pageable pageable) {
        // 设置分页参数
        query.with(pageable);
        // 查询当前页数据
        List<T> content = mongoTemplate.find(query, entityClass);
        // 查询总数
        long total = mongoTemplate.count(query, entityClass);
        // 返回分页结果
        return new PageImpl<>(content, pageable, total);
    }
    
    @Override
    public Optional<T> findOne(Query query) {
        T entity = mongoTemplate.findOne(query, entityClass);
        return Optional.ofNullable(entity);
    }
    
    @Override
    public void updateFirst(Query query, Update update) {
        mongoTemplate.updateFirst(query, update, entityClass);
    }
    
    @Override
    public void updateMulti(Query query, Update update) {
        mongoTemplate.updateMulti(query, update, entityClass);
    }
    
    @Override
    public void deleteById(String id) {
        mongoTemplate.remove(mongoTemplate.findById(id, entityClass));
    }
    
    @Override
    public void deleteByIds(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        Query query = new Query();
        query.addCriteria(Criteria.where("_id").in(ids));
        mongoTemplate.remove(query, entityClass);
    }
    
    @Override
    public void deleteByQuery(Query query) {
        mongoTemplate.remove(query, entityClass);
    }
    
    @Override
    public long count(Query query) {
        return mongoTemplate.count(query, entityClass);
    }
    
    @Override
    public boolean exists(Query query) {
        return mongoTemplate.exists(query, entityClass);
    }
    
    // ========== 指定集合操作实现 ==========
    
    
    @Override
    public List<T> saveAll(List<T> entities, String collectionName) {
        List<T> result = new ArrayList<>();
        for (T entity : entities) {
            result.add(mongoTemplate.save(entity, collectionName));
        }
        return result;
    }
    
    @Override
    public Optional<T> findById(String id, String collectionName) {
        T entity = mongoTemplate.findById(id, entityClass, collectionName);
        return Optional.ofNullable(entity);
    }
    
    
    
    @Override
    public Page<T> findByQuery(Query query, Pageable pageable, String collectionName) {
        // 设置分页参数
        query.with(pageable);
        // 查询当前页数据
        List<T> content = mongoTemplate.find(query, entityClass, collectionName);
        // 查询总数
        long total = mongoTemplate.count(query, entityClass, collectionName);
        // 返回分页结果
        return new PageImpl<>(content, pageable, total);
    }
    
    @Override
    public Optional<T> findOne(Query query, String collectionName) {
        T entity = mongoTemplate.findOne(query, entityClass, collectionName);
        return Optional.ofNullable(entity);
    }
    
    @Override
    public void updateFirst(Query query, Update update, String collectionName) {
        mongoTemplate.updateFirst(query, update, entityClass, collectionName);
    }
    
    @Override
    public void updateMulti(Query query, Update update, String collectionName) {
        mongoTemplate.updateMulti(query, update, entityClass, collectionName);
    }
    
    @Override
    public void deleteById(String id, String collectionName) {
        T entity = mongoTemplate.findById(id, entityClass, collectionName);
        if (entity != null) {
            mongoTemplate.remove(entity, collectionName);
        }
    }
    
    @Override
    public void deleteByIds(List<String> ids, String collectionName) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        Query query = new Query();
        query.addCriteria(Criteria.where("_id").in(ids));
        mongoTemplate.remove(query, entityClass, collectionName);
    }
    
    @Override
    public void deleteByQuery(Query query, String collectionName) {
        mongoTemplate.remove(query, entityClass, collectionName);
    }
    
    @Override
    public long count(Query query, String collectionName) {
        //mongoTemplate.
        return mongoTemplate.count(query, entityClass, collectionName);
    }
    
    
    @Override
    public List<String> getCollectionNames() {
        MongoDatabase db = mongoTemplate.getDb();
        return db.listCollectionNames().into(new ArrayList<>());
    }

    public void setEntityClass(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public Class<T> getEntityClass() {
        return entityClass;
    }

    public MongoTemplate getMongoTemplate() {
        return mongoTemplate;
    }

    @Override
    public T save(T entity, String collectionName) {
        return mongoTemplate.save(entity, collectionName);
    }

    @Override
    public List<T> findAll(String collectionName) {
        return mongoTemplate.findAll(entityClass, collectionName);
    }

    @Override
    public List<T> findByQuery(Query query, String collectionName) {
        return mongoTemplate.find(query, entityClass, collectionName);
    }

    @Override
    public boolean exists(Query query, String collectionName) {
        return mongoTemplate.exists(query, entityClass, collectionName);
    }
}
