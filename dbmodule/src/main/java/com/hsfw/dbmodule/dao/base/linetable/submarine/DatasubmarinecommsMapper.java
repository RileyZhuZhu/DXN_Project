package com.hsfw.dbmodule.dao.base.linetable.submarine;


import com.hsfw.dbmodule.entity.base.linetable.submarine.Datasubmarinecomms;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:55:36
 */
public interface DatasubmarinecommsMapper {

    List<Datasubmarinecomms> selectByPrimaryKey(String id);

}