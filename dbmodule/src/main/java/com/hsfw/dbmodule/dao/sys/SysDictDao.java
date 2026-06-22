package com.hsfw.dbmodule.dao.sys;

import com.hsfw.dbmodule.entity.sys.SysAttachmentDO;
import com.hsfw.dbmodule.entity.sys.SysDictDO;
import com.hsfw.dbmodule.entityext.sys.SysDictExt;
import com.hsfw.dbmodule.vo.SysDitVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SysDictDao {

    /**
     * 查询数据字典
     * @author Ly
     * @DATE 2020-12-24
     * @param sysDictDO
     * @return
     */
    List<SysDictExt> getDict(SysDictDO sysDictDO);

    int addDict(SysDitVo sysDictVo);

    int getOrderNo();

    int updateDict(SysDitVo sysDictVo);

    int deleteDict(SysDitVo sysDictVo);

    int getMaxId();
}