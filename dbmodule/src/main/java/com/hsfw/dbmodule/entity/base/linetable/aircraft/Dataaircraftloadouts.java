package com.hsfw.dbmodule.entity.base.linetable.aircraft;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:41:21
 */
public class Dataaircraftloadouts implements Serializable {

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
		private Integer componentid;
    private String componentguid;

    public String getComponentguid() {
        return componentguid;
    }

    public void setComponentguid(String componentguid) {
        this.componentguid = componentguid;
    }
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Integer getComponentid () {
	        return componentid;
	    }
	
	    public void setComponentid (Integer componentid) {
	        this.componentid = componentid;
	    }
	 
			
}