package com.hsfw.dbmodule.dao.base.linetable.submarine;


import com.hsfw.dbmodule.entity.base.linetable.submarine.Datasubmarinemounts;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:54:39
 */
public interface DatasubmarinemountsMapper {

    List<Datasubmarinemounts> selectByPrimaryKey(String id);

}