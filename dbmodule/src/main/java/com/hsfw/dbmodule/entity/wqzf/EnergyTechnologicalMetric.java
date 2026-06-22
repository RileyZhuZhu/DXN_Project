package com.hsfw.dbmodule.entity.wqzf;

import java.io.Serializable;


/**
 * 技术点指标实体类
 * 对应表: energy_technological_metric
 */
public class EnergyTechnologicalMetric implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    //id
    private Integer id;
    
    //指标名
    private String name;
    
    //父级
    private Integer parent;
    
    //权重/打分
    private String weight;
    
    //排序
    private Integer sort;
    
    //备注
    private String remark;
    

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public void setParent(Integer parent) {
        this.parent = parent;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRemark() {
        return remark;
    }

    public Integer getSort() {
        return sort;
    }

    public String getWeight() {
        return weight;
    }

    public Integer getParent() {
        return parent;
    }

    public String getName() {
        return name;
    }

    public Integer getId() {
        return id;
    }
}