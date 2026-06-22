package com.hsfw.dbmodule.vo.wqzf;
/**
 * 定向能应用场景，步骤三：武器定向能武器和技术点列表
 *
 * @author huangyy
 * @date 2026年01月12日
 * @version 1.0
 */

import java.util.List;
import java.util.Map;

import io.swagger.annotations.ApiModelProperty;

public class WeaponAndTechnologicalVo {
    
    @ApiModelProperty(value = "技术点列表")
    private Map<String, List<EnergyTechnologicalVo>> technologicalList;
    
    @ApiModelProperty(value = "武器列表")
    private List<Weapon> weaponList;
    

    public static class Weapon {
        
        @ApiModelProperty(value = "武器ID")
        private Integer id;
        
        @ApiModelProperty(value = "武器名")
        private String name;
        

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    } 


    public Map<String, List<EnergyTechnologicalVo>> getTechnologicalList() {
        return technologicalList;
    }
    public List<Weapon> getWeaponList() {
        return weaponList;
    }
    public void setTechnologicalList(Map<String, List<EnergyTechnologicalVo>> technologicalList) {
        this.technologicalList = technologicalList;
    }
    public void setWeaponList(List<Weapon> weaponList) {
        this.weaponList = weaponList;
    }


}
