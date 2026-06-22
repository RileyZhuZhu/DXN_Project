package com.hsfw.dbmodule.entityext.armyUnits;

import com.hsfw.dbmodule.entity.armyUnits.BattleFrameDir;

import java.util.List;

public class BattleFrameDirExt extends BattleFrameDir {
    private List<BattleFrameDirExt> children;

    public List<BattleFrameDirExt> getChildren() {
        return children;
    }

    public void setChildren(List<BattleFrameDirExt> children) {
        this.children = children;
    }
}
