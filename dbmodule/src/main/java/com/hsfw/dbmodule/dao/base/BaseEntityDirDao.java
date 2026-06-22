package com.hsfw.dbmodule.dao.base;

import com.hsfw.dbmodule.entity.base.BaseentitydirDo;
import com.hsfw.dbmodule.entityext.base.BaseEntitydirExt;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface BaseEntityDirDao {
    List<BaseEntitydirExt> getEntityDir(BaseentitydirDo baseentitydirDo);
    List<Map<String,Object>> getBaseentitydirInfo(String dirname, String parentid);

    Map<String,Object>getBaseentitydirdetail(String guid);
}
