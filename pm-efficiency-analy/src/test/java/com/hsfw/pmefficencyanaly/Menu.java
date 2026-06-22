package com.hsfw.pmefficencyanaly;

import java.util.List;

public class Menu {
    //id
    private String id;
    //菜单名
    private String name;
    //父节点id
    private String pid;
    //子节点信息
    private List<Menu> children;
    //无参构造
    public Menu() {}
    //带参构造
    public Menu(String id, String name, String pid) {
        this.id = id;
        this.name = name;
        this.pid= pid;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public List<Menu> getChildren() {
        return children;
    }

    public void setChildren(List<Menu> children) {
        this.children = children;
    }
}