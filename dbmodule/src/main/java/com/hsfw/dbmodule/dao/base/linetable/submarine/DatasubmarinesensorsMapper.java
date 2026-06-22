package com.hsfw.dbmodule.dao.base.linetable.submarine;


import com.hsfw.dbmodule.entity.base.linetable.submarine.Datasubmarinesensors;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:54:06
 */
public interface DatasubmarinesensorsMapper {

    List<Datasubmarinesensors> selectByPrimaryKey(String id);

}