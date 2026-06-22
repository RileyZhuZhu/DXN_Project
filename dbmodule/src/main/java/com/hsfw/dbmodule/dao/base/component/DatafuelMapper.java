package com.hsfw.dbmodule.dao.base.component;


import com.hsfw.dbmodule.entity.base.component.Datafuel;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:14:07
 */
public interface DatafuelMapper {
		
    Datafuel selectByPrimaryKey(String id);
    int deleteByListId(@Param(value = "ids") List<String> ids);
    List<Map<String,Object>>selectByType(@Param("id")String id, @Param("type")String type, @Param("startNum") int startNum,
                                         @Param("pageNum") int pageNum);
    int selectByTypeCount(@Param("id")String id, @Param("type")String type);
    int insertFuel(@Param("guid")String guid, @Param("type")String type,@Param("capacity") String capacity);
}