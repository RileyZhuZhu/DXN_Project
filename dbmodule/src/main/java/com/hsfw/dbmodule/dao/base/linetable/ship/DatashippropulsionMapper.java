package com.hsfw.dbmodule.dao.base.linetable.ship;


import com.hsfw.dbmodule.entity.base.linetable.ship.Datashippropulsion;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:46:53
 */
public interface DatashippropulsionMapper {

    List<Datashippropulsion> selectByPrimaryKey(String id);

}