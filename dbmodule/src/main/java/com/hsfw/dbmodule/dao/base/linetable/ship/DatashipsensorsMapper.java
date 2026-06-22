package com.hsfw.dbmodule.dao.base.linetable.ship;


import com.hsfw.dbmodule.entity.base.linetable.ship.Datashipsensors;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:46:40
 */
public interface DatashipsensorsMapper {

    List<Datashipsensors> selectByPrimaryKey(String id);

}