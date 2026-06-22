package com.hsfw.dbmodule.entity.base.common;

import java.util.ArrayList;
import java.util.List;

public class BattleEtreeNode {
    private String id;
    private String text;
    private String pid;
    private String iconCls = "";
    private String state = "closed";
    private Object attributes = null;  /*目录的type，如aircraft，必须设置的项*/
    private Boolean beDir = true;  /*是否为目录，用于部署数据部分区分文件和目录*/
    private List<BattleEtreeNode> children;



    public void setChildren(List<BattleEtreeNode> children) {
        this.children = children;
    }

    public void setBeDir(Boolean beDir) {
        this.beDir = beDir;
    }

    public void setAttributes(Object attributes) {
        this.attributes = attributes;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setIconCls(String iconCls) {
        this.iconCls = iconCls;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<BattleEtreeNode> getChildren() {
        return children;
    }

    public Boolean isBeDir() {
        return beDir;
    }

    public Object getAttributes() {
        return attributes;
    }

    public String getState() {
        return state;
    }

    public String getIconCls() {
        return iconCls;
    }

    public String getPid() {
        return pid;
    }

    public String getText() {
        return text;
    }

    public String getId() {
        return id;
    }
}
