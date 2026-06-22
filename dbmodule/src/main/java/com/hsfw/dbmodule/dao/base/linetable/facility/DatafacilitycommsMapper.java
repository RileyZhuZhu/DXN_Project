package com.hsfw.dbmodule.dao.base.linetable.facility;


import com.hsfw.dbmodule.entity.base.linetable.facility.Datafacilitycomms;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:51:56
 */
public interface DatafacilitycommsMapper {

    List<Datafacilitycomms> selectByPrimaryKey(String id);

}