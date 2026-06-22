package com.hsfw.dbmodule.entity.base.component;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-08-13 19:44:09
 */
public class Datadockingfacility implements Serializable {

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
		private Integer type;
		
	/**
	 * 
	 */
		private Integer physicalsize;
		
	/**
	 * 
	 */
		private Integer capacity;
	
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Integer getType () {
	        return type;
	    }
	
	    public void setType (Integer type) {
	        this.type = type;
	    }
	 
			
		public Integer getPhysicalsize () {
	        return physicalsize;
	    }
	
	    public void setPhysicalsize (Integer physicalsize) {
	        this.physicalsize = physicalsize;
	    }
	 
			
		public Integer getCapacity () {
	        return capacity;
	    }
	
	    public void setCapacity (Integer capacity) {
	        this.capacity = capacity;
	    }
	 
			
}