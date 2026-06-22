package com.hsfw.dbmodule.entity.base.component;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:39:55
 */
public class Dataaircraftfacility implements Serializable {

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
		
	/**
	 * 
	 */
		private Integer runwaylength;
	
	
		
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
	 
			
		public Integer getRunwaylength () {
	        return runwaylength;
	    }
	
	    public void setRunwaylength (Integer runwaylength) {
	        this.runwaylength = runwaylength;
	    }
	 
			
}