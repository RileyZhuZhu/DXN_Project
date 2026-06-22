/**
 * @title 枚举实体类
 * @description 枚举相关实体类，对应数据库中的energy_enum表
 * @author huangyy
 * @date 2024年01月01日
 * @version 1.0
 */
package com.hsfw.dbmodule.entity.wqzf;

import io.swagger.annotations.ApiModelProperty;

/**
 * 枚举实体类
 */
public class EnergyEnum {
    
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




}
