package com.hsfw.dbmodule.dao.base.linetable.mount;


import com.hsfw.dbmodule.entity.base.linetable.mount.Datamountdirectors;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:12:18
 */
public interface DatamountdirectorsMapper {

    List<Datamountdirectors> selectByPrimaryKey(String id);

}