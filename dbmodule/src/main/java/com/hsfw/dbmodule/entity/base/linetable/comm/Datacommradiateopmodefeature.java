package com.hsfw.dbmodule.entity.base.linetable.comm;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-12-31 10:33:35
 */
public class Datacommradiateopmodefeature implements Serializable {

	private static final long serialVersionUID = 1L;
	
		
	/**
	 * 通信设备ID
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
	 * 辐射源调制方式
	 */
		private Integer type_mode;
		
	/**
	 * 数据传输类型
	 */
		private Integer type_sent;
		
	/**
	 * 频率
	 */
		private Double frequency;
		
	/**
	 * 脉宽
	 */
		private Double pulse_width;
		
	/**
	 * 是否默认使用该工作模式
	 */
		private Integer is_used_by;
	

		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
			
		public Integer getMode () {
	        return mode;
	    }
	
	    public void setMode (Integer mode) {
	        this.mode = mode;
	    }

		public Integer getStatus () {
	        return status;
	    }
	
	    public void setStatus (Integer status) {
	        this.status = status;
	    }
			
		public Double getFrequency () {
	        return frequency;
	    }
	
	    public void setFrequency (Double frequency) {
	        this.frequency = frequency;
	    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public void setType_mode(Integer type_mode) {
        this.type_mode = type_mode;
    }

    public void setType_sent(Integer type_sent) {
        this.type_sent = type_sent;
    }

    public void setPulse_width(Double pulse_width) {
        this.pulse_width = pulse_width;
    }

    public void setIs_used_by(Integer is_used_by) {
        this.is_used_by = is_used_by;
    }

    public Integer getType_mode() {
        return type_mode;
    }

    public Integer getType_sent() {
        return type_sent;
    }

    public Double getPulse_width() {
        return pulse_width;
    }

    public Integer getIs_used_by() {
        return is_used_by;
    }
}