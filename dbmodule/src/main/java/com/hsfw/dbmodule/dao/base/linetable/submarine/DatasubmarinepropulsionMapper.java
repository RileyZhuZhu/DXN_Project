package com.hsfw.dbmodule.dao.base.linetable.submarine;


import com.hsfw.dbmodule.entity.base.linetable.submarine.Datasubmarinepropulsion;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:54:25
 */
public interface DatasubmarinepropulsionMapper {

    List<Datasubmarinepropulsion> selectByPrimaryKey(String id);

}