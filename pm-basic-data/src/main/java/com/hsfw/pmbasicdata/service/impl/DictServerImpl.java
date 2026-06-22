package com.hsfw.pmbasicdata.service.impl;

import com.hsfw.dbmodule.dao.sys.SysDictDao;
import com.hsfw.dbmodule.entity.sys.SysDictDO;
import com.hsfw.dbmodule.entityext.sys.SysDictExt;
import com.hsfw.pmbasicdata.service.DictServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
/**
 * 查询字典实验类
 * @author xp
 * @date 2024/12/17 17:01
 * @param null
 * @return null
 */
@Service
public class DictServerImpl implements DictServer {
    @Autowired
    SysDictDao dictDao;

    /**
     * 查询字段表
     * @author xp
     * @date 2024/12/17 17:01
     * @param sysDictDO
     * @return java.util.List<com.hsfw.dbmodule.entityext.sys.SysDictExt>
     */
    @Override
    public List<SysDictExt> findDictList(SysDictDO sysDictDO) {

        return dictDao.getDict(sysDictDO);
    }
}
