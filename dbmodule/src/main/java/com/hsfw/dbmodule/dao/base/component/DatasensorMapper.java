package com.hsfw.dbmodule.dao.base.component;


import com.hsfw.dbmodule.entity.base.component.Datasensor;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:12:57
 */
public interface DatasensorMapper {

    Datasensor selectRawByPrimaryKey(String id);
    Datasensor selectByPrimaryKey(String id);
    Map<String,Object> selectByGuid(String id);
//  int deleteByListId(@Param(value = "ids") List<String> ids,@Param("userId") String userId);
    int deleteByListId(@Param(value = "ids") List<String> ids);
}