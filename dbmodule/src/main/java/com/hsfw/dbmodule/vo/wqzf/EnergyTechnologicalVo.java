package com.hsfw.dbmodule.vo.wqzf;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.hsfw.dbmodule.serializer.DoubleTwoDecimalSerializer;

import io.swagger.annotations.ApiModelProperty;

/**
 * @title 技术点视图类
 * @description 技术点视图实体
 * @author huangyy
 * @date 2026年01月06日
 * @version 1.0
 */
public class EnergyTechnologicalVo {
    /**
     * 技术点唯一ID（主键）
     */
    @ApiModelProperty(value = "技术点唯一ID（主键）")
    private Integer id;
    
    /**
     * 技术点名
     */
    @ApiModelProperty(value = "技术点名")
    private String name;
    /**
     * 创新水平
     */
    @ApiModelProperty(value = "创新水平")
       @JsonSerialize(using = DoubleTwoDecimalSerializer.class)
    private Double innovation;
    
    /**
     * 技术成熟度
     */
    @ApiModelProperty(value = "技术成熟度")
    @JsonSerialize(using = DoubleTwoDecimalSerializer.class)
    private Double maturity;
    
    /**
     * 技术增加值
     */
    @ApiModelProperty(value = "技术增加值")
    @JsonSerialize(using = DoubleTwoDecimalSerializer.class)
    private Double enhance;

    private Double score;
    

    public Integer getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Double getInnovation() {
        return innovation;
    }
    public Double getMaturity() {
        return maturity;
    }
    public Double getEnhance() {
        return enhance;
    }
    public Double getScore() {
        return score;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setInnovation(Double innovation) {
        this.innovation = innovation;
    }
    public void setMaturity(Double maturity) {
        this.maturity = maturity;
    }
    public void setEnhance(Double enhance) {
        this.enhance = enhance;
    }
    public void setScore(Double score) {
        this.score = score;
    }




}