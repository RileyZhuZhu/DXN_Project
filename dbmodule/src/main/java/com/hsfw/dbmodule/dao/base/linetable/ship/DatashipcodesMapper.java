package com.hsfw.dbmodule.dao.base.linetable.ship;


import com.hsfw.dbmodule.entity.base.linetable.ship.Datashipcodes;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:48:43
 */
public interface DatashipcodesMapper {
		
    List<Datashipcodes> selectByPrimaryKey(String id);

}