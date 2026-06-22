package com.hsfw.dbmodule.dao.base.linetable.submarine;


import com.hsfw.dbmodule.entity.base.linetable.submarine.Datasubmarinedockingfacilities;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:55:23
 */
public interface DatasubmarinedockingfacilitiesMapper {

    List<Datasubmarinedockingfacilities> selectByPrimaryKey(String id);

}