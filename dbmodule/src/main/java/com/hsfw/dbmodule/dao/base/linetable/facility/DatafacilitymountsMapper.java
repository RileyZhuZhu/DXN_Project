package com.hsfw.dbmodule.dao.base.linetable.facility;

import com.hsfw.dbmodule.entity.base.linetable.facility.Datafacilitymounts;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:50:56
 */
public interface DatafacilitymountsMapper {

    List<Datafacilitymounts> selectByPrimaryKey(String id);

}