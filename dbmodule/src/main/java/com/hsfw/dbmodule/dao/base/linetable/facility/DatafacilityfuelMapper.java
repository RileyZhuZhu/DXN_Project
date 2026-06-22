package com.hsfw.dbmodule.dao.base.linetable.facility;


import com.hsfw.dbmodule.entity.base.linetable.facility.Datafacilityfuel;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:51:26
 */
public interface DatafacilityfuelMapper {

    List<Datafacilityfuel> selectByPrimaryKey(String id);

}