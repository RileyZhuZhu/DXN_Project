package com.hsfw.dbmodule.dao.base.component;


import com.hsfw.dbmodule.entity.base.component.Dataweaponrecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:00:55
 */
public interface DataweaponrecordMapper {

    Dataweaponrecord selectByPrimaryKey(String id);
//int deleteByListId(@Param(value = "ids") List<String> ids,@Param("userId") String userId);
    int deleteByListId(@Param(value = "ids") List<String> ids);
    Map<String,Object> selectByGuid(String id);
}