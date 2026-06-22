package com.hsfw.wqzf.service.mongodb;

import org.springframework.data.mongodb.core.query.Query;

import java.util.List;
import java.util.Optional;

/**
 * MongoDB基础服务接口
 */
public interface BaseMongoService<T> {
    
    // 保存单个文档
    T save(T entity);
    
    // 批量保存文档
    List<T> saveAll(List<T> entities);
    
    // 根据ID查询文档
    Optional<T> findById(String id);
    
    // 查询所有文档
    List<T> findAll();
    
    // 根据条件查询文档
    List<T> findByQuery(Query query);
    
    // 根据条件查询单个文档
    Optional<T> findOne(Query query);
    
    // 根据条件统计文档数量
    long count(Query query);
    
    // 判断文档是否存在
    boolean exists(Query query);
    
    // 根据ID删除文档
    void deleteById(String id);
    
    // 根据ID列表批量删除文档
    void deleteByIds(List<String> ids);
    
    // 根据ID列表批量删除指定集合中的文档
    void deleteByIds(List<String> ids, String collectionName);
    
    // 根据条件删除文档
    void deleteByQuery(Query query);
}
