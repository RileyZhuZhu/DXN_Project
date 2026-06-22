package com.hsfw.dbmodule.dao.base.linetable.facility;


import com.hsfw.dbmodule.entity.base.linetable.facility.Datafacilitysignatures;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:50:28
 */
public interface DatafacilitysignaturesMapper {

    List<Datafacilitysignatures> selectByPrimaryKey(String id);

}