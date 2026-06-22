package com.hsfw.dbmodule.dao.deploy;

import com.hsfw.dbmodule.entity.deploy.DbRecordChildrenExample;

import java.util.HashMap;

public interface DbRecordChildrenMapper {
    int deleteByExample(DbRecordChildrenExample example);
    HashMap<String,Object> getUnitUnderFileById(String guid);
}
