package com.hsfw.dbmodule.dto.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorCountResult;

public class SystemIndicatorCountResultDto extends SystemIndicatorCountResult {
    private String weaponId;
    private String weaponName;
    private String SensorName;
    private String SensorId;



    public String getWeaponId() {
        return weaponId;
    }
    public String getWeaponName() {
        return weaponName;
    }
    public String getSensorName() {
        return SensorName;
    }
    public String getSensorId() {
        return SensorId;
    }
    public void setWeaponId(String weaponId) {
        this.weaponId = weaponId;
    }
    public void setWeaponName(String weaponName) {
        this.weaponName = weaponName;
    }
    public void setSensorName(String SensorName) {
        this.SensorName = SensorName;
    }
    public void setSensorId(String SensorId) {
        this.SensorId = SensorId;
    }




}
