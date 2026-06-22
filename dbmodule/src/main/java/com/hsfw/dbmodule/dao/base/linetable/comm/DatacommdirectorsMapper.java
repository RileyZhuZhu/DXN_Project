package com.hsfw.dbmodule.dao.base.linetable.comm;


import com.hsfw.dbmodule.entity.base.linetable.comm.Datacommdirectors;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:07:49
 */
public interface DatacommdirectorsMapper {

    List<Datacommdirectors> selectByPrimaryKey(String id);

}