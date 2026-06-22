package com.hsfw.dbmodule.dao.base.linetable.ship;


import com.hsfw.dbmodule.entity.base.linetable.ship.Datashipmagazines;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:47:37
 */
public interface DatashipmagazinesMapper {

    List<Datashipmagazines> selectByPrimaryKey(String id);

}