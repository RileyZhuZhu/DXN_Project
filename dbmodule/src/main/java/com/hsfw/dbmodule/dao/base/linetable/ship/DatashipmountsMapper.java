package com.hsfw.dbmodule.dao.base.linetable.ship;


import com.hsfw.dbmodule.entity.base.linetable.ship.Datashipmounts;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:47:23
 */
public interface DatashipmountsMapper {

    List<Datashipmounts> selectByPrimaryKey(String id);

}