package com.hsfw.dbmodule.dao.base.linetable.submarine;


import com.hsfw.dbmodule.entity.base.linetable.submarine.Datasubmarinesignatures;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:53:41
 */
public interface DatasubmarinesignaturesMapper {

    List<Datasubmarinesignatures> selectByPrimaryKey(String guid);

}