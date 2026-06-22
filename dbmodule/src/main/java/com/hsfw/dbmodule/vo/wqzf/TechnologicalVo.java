package com.hsfw.dbmodule.vo.wqzf;


/**
 * @title 技术点传参
 * @description         
 * @author huangyy
 * @date 2025年12月12日
 * @version 1.0
 */

public class TechnologicalVo {
    
    /**
     * 技术点ID
     */
    private Integer technologicalId;

    /**
     * 技术点名称
     */
    private String technologicalName;

    /**
     * 对比类型（0-综合分析，1-创新水平，2-成熟度，3-技术增加值）
     */
    private Integer type;

    public Integer getTechnologicalId() {
        return technologicalId;
    }
    public String getTechnologicalName() {
        return technologicalName;
    }
    public Integer getType() {
        return type;
    }
    public void setTechnologicalId(Integer technologicalId) {
        this.technologicalId = technologicalId;
    }
    public void setTechnologicalName(String technologicalName) {
        this.technologicalName = technologicalName;
    }
    public void setType(Integer type) {
        this.type = type;
    }




}
