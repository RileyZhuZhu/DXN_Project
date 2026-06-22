package com.hsfw.dbmodule.mongodb;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import java.util.List;
import java.util.Optional;

/**
 * MongoDB基础仓库接口
 */
public interface BaseMongoRepository<T> {
    
    // ========== 默认集合操作 ==========
    
    // 保存单个文档到默认集合
    T save(T entity);
    
    // 批量保存文档到默认集合
    List<T> saveAll(List<T> entities);
    
    // 根据ID查询默认集合中文档
    Optional<T> findById(String id);
    
    // 查询默认集合中所有文档
    List<T> findAll();
    
    // 根据条件查询默认集合中文档
    List<T> findByQuery(Query query);
    
    // 分页查询默认集合中文档
    Page<T> findByQuery(Query query, Pageable pageable);
    
    // 根据条件查询默认集合中单个文档
    Optional<T> findOne(Query query);
    
    // 根据条件更新默认集合中文档
    void updateFirst(Query query, Update update);
    
    // 根据条件批量更新默认集合中文档
    void updateMulti(Query query, Update update);
    
    // 根据ID删除默认集合中文档
    void deleteById(String id);
    
    // 根据ID列表批量删除默认集合中文档
    void deleteByIds(List<String> ids);
    
    // 根据条件删除默认集合中文档
    void deleteByQuery(Query query);
    
    // 统计默认集合中文档数量
    long count(Query query);
    
    // 判断默认集合中文档是否存在
    boolean exists(Query query);
    
    // ========== 指定集合操作 ==========
    
    // 保存单个文档到指定集合
    T save(T entity, String collectionName);
    
    // 批量保存文档到指定集合
    List<T> saveAll(List<T> entities, String collectionName);
    
    // 根据ID查询指定集合中文档
    Optional<T> findById(String id, String collectionName);
    
    // 查询指定集合中所有文档
    List<T> findAll(String collectionName);
    
    // 根据条件查询指定集合中文档
    List<T> findByQuery(Query query, String collectionName);
    
    // 分页查询指定集合中文档
    Page<T> findByQuery(Query query, Pageable pageable, String collectionName);
    
    // 根据条件查询指定集合中单个文档
    Optional<T> findOne(Query query, String collectionName);
    
    // 根据条件更新指定集合中文档
    void updateFirst(Query query, Update update, String collectionName);
    
    // 根据条件批量更新指定集合中文档
    void updateMulti(Query query, Update update, String collectionName);
    
    // 根据ID删除指定集合中文档
    void deleteById(String id, String collectionName);
    
    // 根据ID列表批量删除指定集合中文档
    void deleteByIds(List<String> ids, String collectionName);
    
    // 根据条件删除指定集合中文档
    void deleteByQuery(Query query, String collectionName);
    
    // 统计指定集合中文档数量
    long count(Query query, String collectionName);
    
    // 判断指定集合中文档是否存在
    boolean exists(Query query, String collectionName);
    
    // 获取数据库中所有集合名称
    List<String> getCollectionNames();
}
