package com.hsfw.dbmodule.dao.base.component;


import com.hsfw.dbmodule.entity.base.component.Dataloadout;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:13:27
 */
public interface DataloadoutMapper {
    Dataloadout selectByPrimaryKey(String id);
    Dataloadout selectRawByPrimaryKey(String id);
    int deleteByListId(@Param(value = "ids") List<String> ids);
    Map<String,Object> selectByGuid(String id);
}