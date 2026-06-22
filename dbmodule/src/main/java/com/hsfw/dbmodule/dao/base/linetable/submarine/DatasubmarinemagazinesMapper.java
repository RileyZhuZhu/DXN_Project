package com.hsfw.dbmodule.dao.base.linetable.submarine;


import com.hsfw.dbmodule.entity.base.linetable.submarine.Datasubmarinemagazines;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:54:57
 */
public interface DatasubmarinemagazinesMapper {

    List<Datasubmarinemagazines> selectByPrimaryKey(String id);

}