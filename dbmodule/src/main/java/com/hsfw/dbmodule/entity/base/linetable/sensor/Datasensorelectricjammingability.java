package com.hsfw.dbmodule.entity.base.linetable.sensor;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-11-11 10:17:14
 */
public class Datasensorelectricjammingability implements Serializable {

	private static final long serialVersionUID = 1L;
	
		
	/**
	 * 传感器编号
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
	 * 最大干扰距离
	 */
		private Double maxjamingrange;
	
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Double getMaxjamingrange () {
	        return maxjamingrange;
	    }
	
	    public void setMaxjamingrange (Double maxjamingrange) {
	        this.maxjamingrange = maxjamingrange;
	    }
	 
			
}