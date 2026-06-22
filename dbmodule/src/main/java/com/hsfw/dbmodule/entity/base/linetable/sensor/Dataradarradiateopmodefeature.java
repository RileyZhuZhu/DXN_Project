package com.hsfw.dbmodule.entity.base.linetable.sensor;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-12-31 10:33:35
 */
public class Dataradarradiateopmodefeature implements Serializable {

	private static final long serialVersionUID = 1L;
	
		
	/**
	 * 传感器ID
	 */
		private Integer id;
    private String guid;

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }
	/**
	 * 工作模式
	 */
		private Integer mode;
		
	/**
	 * 工作状态
	 */
		private Integer status;
		
	/**
	 * 频率
	 */
		private Double frequency;
		
	/**
	 * 脉冲重复周期
	 */
		private Double pluse_repetition_period;
		
	/**
	 * 脉宽
	 */
		private Double pulse_width;
		
	/**
	 * 脉冲串重复周期
	 */
		private Double pluse_series_repetition_period;
		
	/**
	 * 脉冲串脉宽
	 */
		private Double pluse_series_width;
		
	/**
	 * 信号谱宽
	 */
		private Double signal_spectral_width;
		
	/**
	 * 是否默认使用该工作模式
	 */
		private Integer is_used_by;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Integer getId() {
        return id;
    }

    public Integer getMode() {
        return mode;
    }

    public Integer getStatus() {
        return status;
    }

    public Double getFrequency() {
        return frequency;
    }

    public Double getPluse_repetition_period() {
        return pluse_repetition_period;
    }

    public Double getPulse_width() {
        return pulse_width;
    }

    public Double getPluse_series_repetition_period() {
        return pluse_series_repetition_period;
    }

    public Double getPluse_series_width() {
        return pluse_series_width;
    }

    public Double getSignal_spectral_width() {
        return signal_spectral_width;
    }

    public Integer getIs_used_by() {
        return is_used_by;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setMode(Integer mode) {
        this.mode = mode;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setFrequency(Double frequency) {
        this.frequency = frequency;
    }

    public void setPluse_repetition_period(Double pluse_repetition_period) {
        this.pluse_repetition_period = pluse_repetition_period;
    }

    public void setPulse_width(Double pulse_width) {
        this.pulse_width = pulse_width;
    }

    public void setPluse_series_repetition_period(Double pluse_series_repetition_period) {
        this.pluse_series_repetition_period = pluse_series_repetition_period;
    }

    public void setPluse_series_width(Double pluse_series_width) {
        this.pluse_series_width = pluse_series_width;
    }

    public void setSignal_spectral_width(Double signal_spectral_width) {
        this.signal_spectral_width = signal_spectral_width;
    }

    public void setIs_used_by(Integer is_used_by) {
        this.is_used_by = is_used_by;
    }
}