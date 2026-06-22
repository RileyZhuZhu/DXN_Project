package com.hsfw.dbmodule.dao.base.linetable.mount;


import com.hsfw.dbmodule.entity.base.linetable.mount.Datamountcomms;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:12:32
 */
public interface DatamountcommsMapper {

    List<Datamountcomms> selectByPrimaryKey(String id);

}