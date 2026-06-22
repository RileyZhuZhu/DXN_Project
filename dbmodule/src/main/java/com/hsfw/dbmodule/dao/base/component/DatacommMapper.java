package com.hsfw.dbmodule.dao.base.component;


import com.hsfw.dbmodule.entity.base.component.Datacomm;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:14:19
 */
public interface DatacommMapper {

    Datacomm selectRawByPrimaryKey(String id);
    Datacomm selectByPrimaryKey(String id);
//int deleteByListId(@Param(value = "ids") List<String> ids,@Param("userId") String userId);
    int deleteByListId(@Param(value = "ids") List<String> ids);
    Map<String,Object> selectByGuid(String id);
}