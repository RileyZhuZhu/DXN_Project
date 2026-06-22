package com.hsfw.dbmodule.dao.base.linetable.mount;

import com.hsfw.dbmodule.entity.base.linetable.mount.Datamountsensors;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:11:48
 */
public interface DatamountsensorsMapper {

    List<Datamountsensors> selectByPrimaryKey(String id);

}