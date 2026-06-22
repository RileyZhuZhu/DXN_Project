package com.hsfw.dbmodule.dao.base.linetable.aircraft;


import com.hsfw.dbmodule.entity.base.linetable.aircraft.Dataaircraftwarheads;

import java.util.List;

public interface DataaircraftwarheadsMapper {

    List<Dataaircraftwarheads> selectByPrimaryKey(String guid);
}
