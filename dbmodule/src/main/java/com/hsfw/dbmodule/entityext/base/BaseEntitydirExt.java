package com.hsfw.dbmodule.entityext.base;

import com.hsfw.dbmodule.entity.base.BaseentitydirDo;

import java.util.List;

public class BaseEntitydirExt extends BaseentitydirDo {
    List<BaseentitydirDo> children;

    public List<BaseentitydirDo> getChildren() {
        return children;
    }

    public void setChildren(List<BaseentitydirDo> children) {
        this.children = children;
    }
}
