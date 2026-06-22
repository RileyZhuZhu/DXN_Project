package com.hsfw.dbmodule.vo.wqzf;

import java.util.List;
import io.swagger.annotations.ApiModelProperty;


/**
 * @title 
 * @description 枚举数据列表
 * @author huangyy
 * @date 2026年1月05日
 * @version 1.0
 */
public class EnergyEnumTreeVo {
    
    /**
     * 主键ID
     */
    @ApiModelProperty(value = "主键ID")
    private Integer id;
    
    /**
     * 枚举值
     */
    @ApiModelProperty(value = "枚举值")
    private String value;
    
    /**
     * 父级
     */
    @ApiModelProperty(value = "父级")
    private Integer parent;
    
    /**
     * 排序
     */
    @ApiModelProperty(value = "排序")
    private Integer order;
    
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "子集")
    private List<EnergyEnumTreeVo> children;

    public Integer getId() {
        return id;
    }
    public String getValue() {
        return value;
    }
    public Integer getParent() {
        return parent;
    }
    public Integer getOrder() {
        return order;
    }
    public String getRemark() {
        return remark;
    }
    public List<EnergyEnumTreeVo> getChildren() {
        return children;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setValue(String value) {
        this.value = value;
    }
    public void setParent(Integer parent) {
        this.parent = parent;
    }
    public void setOrder(Integer order) {
        this.order = order;
    }
    public void setRemark(String remark) {
        this.remark = remark;
    }
    public void setChildren(List<EnergyEnumTreeVo> children) {
        this.children = children;
    }




}
