package com.hsfw.pmbasicdata.utils;

import com.hsfw.dbmodule.entity.efficiencyAnaly.Node;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
  * 转树形结构
  *@author xupei
  *@date 2023/5/6 14:15
  *@param
  *@return
*/
@Component
public class TreeUtils {

    // 把一个list转成树
    public List<Node> buidTree(List<Node> list){
        List<Node> tree = new ArrayList<>();
        for (Node node: list) {
            if(node.getParentId().equals("0")){
                tree.add(findChild(node,list));
            }
        }
        return tree;
    }

    public Node findChild(Node node,List<Node> list){
        for (Node n:list) {
            if(n.getParentId().equals(node.getId())){
                if(node.getChildren() == null){
                    node.setChildren(new ArrayList<Node>());
                }
                n.setPid(node.getPid());
                node.getChildren().add(findChild(n,list));
            }
        }
        return node;
    }
}