package com.hsfw.dbmodule.dao.base;

import com.hsfw.dbmodule.entity.base.SensorTypeRoleRelationDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface SensorTypeRoleRelationDao {

    List<Map<String,Object>> selectByPrimaryKey(SensorTypeRoleRelationDO sensorTypeRoleRelationDO);

    int insert(SensorTypeRoleRelationDO sensorTypeRoleRelationDO);

    int deleteByPrimaryKey(Integer id);
    int updateByPrimaryKey(SensorTypeRoleRelationDO sensorTypeRoleRelationDO);
    int getSensorTypeRoleRelationCount(SensorTypeRoleRelationDO sensorTypeRoleRelationDO);
}
