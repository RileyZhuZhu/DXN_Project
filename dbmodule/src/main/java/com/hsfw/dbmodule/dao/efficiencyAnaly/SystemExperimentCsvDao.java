package com.hsfw.dbmodule.dao.efficiencyAnaly;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SystemExperimentCsvDao {

    List<String> selectAll();
}
