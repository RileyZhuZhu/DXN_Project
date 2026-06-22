package com.hsfw.dbmodule.mongodb;

import com.hsfw.dbmodule.entity.mongodb.PatentEntity;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 专利数据MongoDB仓库接口
 */
@Service
public interface PatentRepository extends BaseMongoRepository<PatentEntity> {
    
    // ========== 发明专利操作 ==========
    
    // 查询所有发明专利
    List<PatentEntity> findAllInventionPatents();
    
    // 根据条件查询发明专利
    List<PatentEntity> findInventionPatentsByQuery(Query query);
    
    // ========== 实用新型专利操作 ==========
    
    // 查询所有实用新型专利
    List<PatentEntity> findAllUtilityModelPatents();
    
    // 根据条件查询实用新型专利
    List<PatentEntity> findUtilityModelPatentsByQuery(Query query);
    
    // ========== 外观设计专利操作 ==========
    
    // 查询所有外观设计专利
    List<PatentEntity> findAllDesignPatents();
    
    // 根据条件查询外观设计专利
    List<PatentEntity> findDesignPatentsByQuery(Query query);
    
    // ========== 其他专利操作 ==========
    
    // 查询所有其他专利
    List<PatentEntity> findAllOtherPatents();
    
    // 根据条件查询其他专利
    List<PatentEntity> findOtherPatentsByQuery(Query query);
}
