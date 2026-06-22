package com.hsfw.dbmodule.entity.base.linetable.submarine;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:55:36
 */
public class Datasubmarinecomms implements Serializable {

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
		private Integer parentspecific;
	
	
		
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
	 
			
		public Integer getParentspecific () {
	        return parentspecific;
	    }
	
	    public void setParentspecific (Integer parentspecific) {
	        this.parentspecific = parentspecific;
	    }
	 
			
}