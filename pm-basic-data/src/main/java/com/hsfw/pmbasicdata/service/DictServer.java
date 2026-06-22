package com.hsfw.pmbasicdata.service;

import com.hsfw.dbmodule.entity.sys.SysDictDO;
import com.hsfw.dbmodule.entityext.sys.SysDictExt;

import java.util.List;

public interface DictServer {
    /**
     * 查询数据字典
     * @param sysDictDO
     * @return
     */
   List<SysDictExt> findDictList(SysDictDO sysDictDO);


}
