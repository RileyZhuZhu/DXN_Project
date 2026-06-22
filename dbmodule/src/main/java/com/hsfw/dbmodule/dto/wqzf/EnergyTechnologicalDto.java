/**
 * @title 
 * @description 请填写描述信息
 * @author huangyy
 * @date Dec 11, 2025
 * @version 1.0
 */
package com.hsfw.dbmodule.dto.wqzf;

import io.swagger.annotations.ApiModelProperty;

/**
 * 技术点数据传输对象（DTO）
 * 对应表: energy_technological
 */
public class EnergyTechnologicalDto {
    
    @ApiModelProperty(value = "技术点类型 innovation（创新水平）、maturity（技术成熟度）、enhance（技术增加值）")
    private String type;
    

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public EnergyTechnologicalDto(String type) {
        this.type = type;
    }



}
