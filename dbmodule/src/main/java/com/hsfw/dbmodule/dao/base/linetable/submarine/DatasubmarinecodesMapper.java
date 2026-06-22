package com.hsfw.dbmodule.dao.base.linetable.submarine;


import com.hsfw.dbmodule.entity.base.linetable.submarine.Datasubmarinecodes;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:55:50
 */
public interface DatasubmarinecodesMapper {

    List<Datasubmarinecodes> selectByPrimaryKey(String id);

}