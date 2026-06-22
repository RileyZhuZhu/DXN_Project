package com.hsfw.dbmodule.dao.base.linetable.ship;


import com.hsfw.dbmodule.entity.base.linetable.ship.Datashipcomms;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:48:27
 */
public interface DatashipcommsMapper {

    List<Datashipcomms> selectByPrimaryKey(String id);

}