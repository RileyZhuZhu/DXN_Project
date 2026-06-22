package com.hsfw.dbmodule.entityext.sys;

import com.hsfw.dbmodule.entity.sys.SysDictDO;

import java.util.List;

public class SysDictExt extends SysDictDO {
    List<SysDictExt> children;

    public List<SysDictExt> getChildren() {
        return children;
    }

    public void setChildren(List<SysDictExt> children) {
        this.children = children;
    }
}
