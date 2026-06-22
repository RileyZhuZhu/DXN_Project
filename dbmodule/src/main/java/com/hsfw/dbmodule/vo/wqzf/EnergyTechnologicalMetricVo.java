package com.hsfw.dbmodule.vo.wqzf;

import java.io.Serializable;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;

/**
 * 技术点指标VO类
 */
public class EnergyTechnologicalMetricVo implements Serializable {
    //id
    @ApiModelProperty(value = "指标ID")
    private Integer id;
    
    //指标名
    @ApiModelProperty(value = "指标名")
    private String name;
    
    //父级
    @ApiModelProperty(value = "父级指标ID")
    private Integer parent;
    
    //权重/打分
    @ApiModelProperty(value = "权重/打分")
    private String weight;
    
    //排序
    @ApiModelProperty(value = "排序")
    private Integer sort;
    
    //备注
    @ApiModelProperty(value = "备注")
    private String remark;

    //子指标
    @ApiModelProperty(value = "子指标列表")
    List<EnergyTechnologicalMetricVo> children;

    public Integer getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Integer getParent() {
        return parent;
    }
    public String getWeight() {
        return weight;
    }
    public Integer getSort() {
        return sort;
    }
    public String getRemark() {
        return remark;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setParent(Integer parent) {
        this.parent = parent;
    }
    public void setWeight(String weight) {
        this.weight = weight;
    }
    public void setSort(Integer sort) {
        this.sort = sort;
    }
    public void setRemark(String remark) {
        this.remark = remark;
    }




}
