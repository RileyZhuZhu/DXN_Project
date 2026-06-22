package com.hsfw.dbmodule.entity.efficiencyAnaly;


import java.util.List;

public class Node {
    public Integer pid;
    public String id;
    public String name;
    public String parentId;
    public String cName;
    public List children;

    public Integer getPid() {
        return pid;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getParentId() {
        return parentId;
    }
    public String getCName() {
        return cName;
    }
    public List getChildren() {
        return children;
    }
    public void setPid(Integer pid) {
        this.pid = pid;
    }
    public void setId(String id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setParentId(String parentId) {
        this.parentId = parentId;
    }
    public void setCName(String cName) {
        this.cName = cName;
    }
    public void setChildren(List children) {
        this.children = children;
    }




}
