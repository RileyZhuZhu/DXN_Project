package com.hsfw.dbmodule.dao.base.linetable.comm;


import com.hsfw.dbmodule.entity.base.linetable.comm.Datacommcapabilities;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:08:04
 */
public interface DatacommcapabilitiesMapper {

    List<Datacommcapabilities> selectByPrimaryKey(String id);

}