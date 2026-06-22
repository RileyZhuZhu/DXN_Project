package com.hsfw.dbmodule.dao.base.linetable.aircraft;

import com.hsfw.dbmodule.entity.base.linetable.aircraft.Dataaircrafttargets;

import java.util.List;

public interface DataaircrafttargetsMapper {

    List<Dataaircrafttargets> selectByPrimaryKey(String guid);
}
