package com.hsfw.dbmodule.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;

@Mapper
public interface SqlLogDao {
    void insertSqlLog(@Param("eventuser") String eventuser,
                      @Param("eventtime") Date eventtime,
                      @Param("eventtype") String eventtype,
                      @Param("eventsql") String eventsql);
}
