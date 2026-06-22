package com.hsfw.dbmodule.entity.base.linetable.sensor;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:09:28
 */
public class Datasensorfrequencysearchandtrack implements Serializable {

	private static final long serialVersionUID = 1L;
	
		
	/**
	 * 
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
	 * 
	 */
		private Integer frequency;
	
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Integer getFrequency () {
	        return frequency;
	    }
	
	    public void setFrequency (Integer frequency) {
	        this.frequency = frequency;
	    }
	 
			
}