package com.hsfw.wqzf.service.mongodb;

import com.hsfw.dbmodule.mongodb.BaseMongoRepository;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;
import java.util.Optional;

/**
 * MongoDB基础服务实现类
 */
public abstract class BaseMongoServiceImpl<T> implements BaseMongoService<T> {
    
    // 仓库接口
    protected final BaseMongoRepository<T> repository;
    
    // 构造方法
    protected BaseMongoServiceImpl(BaseMongoRepository<T> repository) {
        this.repository = repository;
    }
    
    @Override
    public T save(T entity) {
        return repository.save(entity);
    }
    
    @Override
    public List<T> saveAll(List<T> entities) {
        return repository.saveAll(entities);
    }
    
    @Override
    public Optional<T> findById(String id) {
        return repository.findById(id);
    }
    
    @Override
    public List<T> findAll() {
        return repository.findAll();
    }
    
    @Override
    public List<T> findByQuery(Query query) {
        return repository.findByQuery(query);
    }
    
    @Override
    public Optional<T> findOne(Query query) {
        return repository.findOne(query);
    }
    
    @Override
    public long count(Query query) {
        return repository.count(query);
    }
    
    @Override
    public boolean exists(Query query) {
        return repository.exists(query);
    }
    
    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }
    
    @Override
    public void deleteByIds(List<String> ids) {
        repository.deleteByIds(ids);
    }
    
    @Override
    public void deleteByIds(List<String> ids, String collectionName) {
        repository.deleteByIds(ids, collectionName);
    }
    
    @Override
    public void deleteByQuery(Query query) {
        repository.deleteByQuery(query);
    }


    public BaseMongoRepository<T> getRepository() {
        return repository;
    }
}
