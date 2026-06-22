package com.hsfw.dbmodule.entity;

public class NodeParms {
    String nodeTable;
    String nodeName;
    String nodeCode;
    String[] nodeCodeS;
    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public String getNodeCode() {
        return nodeCode;
    }

    public void setNodeCode(String nodeCode) {
        this.nodeCode = nodeCode;
    }

    public String getNodeTable() {
        return nodeTable;
    }

    public void setNodeTable(String nodeTable) {
        this.nodeTable = nodeTable;
    }

    public String[] getNodeCodeS() {
        return nodeCodeS;
    }

    public void setNodeCodeS(String[] nodeCodeS) {
        this.nodeCodeS = nodeCodeS;
    }
}
