package com.hsfw.dbmodule.entity.base.linetable.loadout;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:13:27
 */
public class Dataloadoutweapons implements Serializable {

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
		private Integer componentnumber;
		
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
	/**
	 * 
	 */
		private Integer optional;
		
	/**
	 * 
	 */
		private Integer internal;
	
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Integer getComponentnumber () {
	        return componentnumber;
	    }
	
	    public void setComponentnumber (Integer componentnumber) {
	        this.componentnumber = componentnumber;
	    }
	 
			
		public Integer getComponentid () {
	        return componentid;
	    }
	
	    public void setComponentid (Integer componentid) {
	        this.componentid = componentid;
	    }
	 
			
		public Integer getOptional () {
	        return optional;
	    }
	
	    public void setOptional (Integer optional) {
	        this.optional = optional;
	    }
	 
			
		public Integer getInternal () {
	        return internal;
	    }
	
	    public void setInternal (Integer internal) {
	        this.internal = internal;
	    }
	 
			
}