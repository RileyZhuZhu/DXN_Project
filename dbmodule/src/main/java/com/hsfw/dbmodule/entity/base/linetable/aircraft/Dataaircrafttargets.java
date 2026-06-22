package com.hsfw.dbmodule.entity.base.linetable.aircraft;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-12-17 10:16:22
 */
public class Dataaircrafttargets implements Serializable {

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
		private Integer codeid;
	
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Integer getCodeid () {
	        return codeid;
	    }
	
	    public void setCodeid (Integer codeid) {
	        this.codeid = codeid;
	    }
	 
			
}