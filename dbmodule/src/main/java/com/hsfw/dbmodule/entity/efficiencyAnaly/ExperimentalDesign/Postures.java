package com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign;

public class Postures {

  public String id;

  public String name;
  /**
    * 敌对关系
  */
  public int posture;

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

    public int getPosture() {
        return posture;
    }

    public void setPosture(int posture) {
        this.posture = posture;
    }
}
