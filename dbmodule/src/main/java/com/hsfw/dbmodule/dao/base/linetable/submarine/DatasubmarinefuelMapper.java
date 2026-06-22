package com.hsfw.dbmodule.dao.base.linetable.submarine;


import com.hsfw.dbmodule.entity.base.linetable.submarine.Datasubmarinefuel;

import java.util.List;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:55:11
 */
public interface DatasubmarinefuelMapper {

    List<Datasubmarinefuel> selectByPrimaryKey(String id);

}