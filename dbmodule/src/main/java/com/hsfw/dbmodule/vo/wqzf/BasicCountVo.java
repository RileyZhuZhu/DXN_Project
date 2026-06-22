package com.hsfw.dbmodule.vo.wqzf;

import io.swagger.annotations.ApiModelProperty;

/**
 * @title 
 * @description 基础数据库统计Vo
 * @author huangyy
 * @date 2026年1月05日
 * @version 1.0
 */
public class BasicCountVo {
    
    @ApiModelProperty(value = "文献数据数量")
    private Integer literatureNum;
    
    @ApiModelProperty(value = "专利数据数量")
    private Integer retrievePatentNum;
    
    @ApiModelProperty(value = "装备数据数量")
    private Integer equipmentNum;
    
    @ApiModelProperty(value = "编制数据数量")
    private Integer battleframearmNum;
    
    @ApiModelProperty(value = "部署数据数量")
    private Integer hostedrecordsNum;

    public Integer getLiteratureNum() {
        return literatureNum;
    }
    public Integer getRetrievePatentNum() {
        return retrievePatentNum;
    }
    public Integer getEquipmentNum() {
        return equipmentNum;
    }
    public Integer getBattleframearmNum() {
        return battleframearmNum;
    }
    public Integer getHostedrecordsNum() {
        return hostedrecordsNum;
    }
    public void setLiteratureNum(Integer literatureNum) {
        this.literatureNum = literatureNum;
    }
    public void setRetrievePatentNum(Integer retrievePatentNum) {
        this.retrievePatentNum = retrievePatentNum;
    }
    public void setEquipmentNum(Integer equipmentNum) {
        this.equipmentNum = equipmentNum;
    }
    public void setBattleframearmNum(Integer battleframearmNum) {
        this.battleframearmNum = battleframearmNum;
    }
    public void setHostedrecordsNum(Integer hostedrecordsNum) {
        this.hostedrecordsNum = hostedrecordsNum;
    }




}
