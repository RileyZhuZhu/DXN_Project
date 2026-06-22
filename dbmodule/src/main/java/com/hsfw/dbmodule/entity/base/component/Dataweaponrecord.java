package com.hsfw.dbmodule.entity.base.component;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:00:55
 */
public class Dataweaponrecord implements Serializable {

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
	/**
	 * 
	 */
		private Integer defaultload;
		
	/**
	 * 
	 */
		private Integer maxload;
		
	/**
	 * 
	 */
		private Integer rof;
		
	/**
	 * 
	 */
		private Integer multiple;


    public void setComponentguid(String componentguid) {
        this.componentguid = componentguid;
    }

    public String getComponentguid() {

        return componentguid;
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
	 
			
		public Integer getDefaultload () {
	        return defaultload;
	    }
	
	    public void setDefaultload (Integer defaultload) {
	        this.defaultload = defaultload;
	    }
	 
			
		public Integer getMaxload () {
	        return maxload;
	    }
	
	    public void setMaxload (Integer maxload) {
	        this.maxload = maxload;
	    }
	 
			
		public Integer getRof () {
	        return rof;
	    }
	
	    public void setRof (Integer rof) {
	        this.rof = rof;
	    }
	 
			
		public Integer getMultiple () {
	        return multiple;
	    }
	
	    public void setMultiple (Integer multiple) {
	        this.multiple = multiple;
	    }
	 
			
}