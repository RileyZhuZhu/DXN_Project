package com.hsfw.dbmodule.dao.base;

import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.HashMap;
import java.util.List;

public interface ImportDao {
    String getSignatureTypeDescription(Integer sId);
    String getTargetDescription(Integer tId);
    String getWraDescription(Integer wId);
    String getRcsDescription(Integer rId);
    String selectIsExist(@Param("tableName") String tableName, @Param("guid") String guid);

    void directInsert(@Param("tableName") String tableName, @Param("column") String column, @Param("value") String value,@Param("isAoutIncrement") String isAoutIncrement);
    Integer selectNewID(@Param("tableName") String tableName);
    Integer selectMiddleNewID(@Param("tableName") String tableName);
    List<HashMap<String,String>> selectRsByGuid(@Param("tableName") String tableName, @Param("guid") String guid, @Param("componentguid")String componentguid);

    String selectIsAoutIncrement(@Param("tableName") String tableName);
}
