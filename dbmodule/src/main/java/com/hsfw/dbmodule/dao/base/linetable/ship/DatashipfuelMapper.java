package com.hsfw.dbmodule.dao.base.linetable.ship;


import com.hsfw.dbmodule.entity.base.linetable.ship.Datashipfuel;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:47:55
 */
public interface DatashipfuelMapper {

    List<Datashipfuel> selectByPrimaryKey(String id);

}