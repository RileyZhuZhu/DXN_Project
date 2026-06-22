package com.hsfw.dbmodule.entity.base.component;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:17:21
 */
public class Datamagazine implements Serializable {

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
		private String name;
		
	/**
	 * 
	 */
		private String comments;
		
	/**
	 * 
	 */
		private Integer armorgeneral;
		
	/**
	 * 
	 */
		private Integer rof;
		
	/**
	 * 
	 */
		private Integer capacity;
		
	/**
	 * 
	 */
		private Integer aviationmagazine;
		
	/**
	 * 
	 */
		private Integer hypothetical;
		
	/**
	 * 
	 */
		private Integer parentdirid;
	
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
				
		public String getName() {
	        return name;
	    }
	
	    public void setName(String name){
	        this.name = name == null ? null : name.trim();
	    }
			
				
		public String getComments() {
	        return comments;
	    }
	
	    public void setComments(String comments){
	        this.comments = comments == null ? null : comments.trim();
	    }
			
			
		public Integer getArmorgeneral () {
	        return armorgeneral;
	    }
	
	    public void setArmorgeneral (Integer armorgeneral) {
	        this.armorgeneral = armorgeneral;
	    }
	 
			
		public Integer getRof () {
	        return rof;
	    }
	
	    public void setRof (Integer rof) {
	        this.rof = rof;
	    }
	 
			
		public Integer getCapacity () {
	        return capacity;
	    }
	
	    public void setCapacity (Integer capacity) {
	        this.capacity = capacity;
	    }
	 
			
		public Integer getAviationmagazine () {
	        return aviationmagazine;
	    }
	
	    public void setAviationmagazine (Integer aviationmagazine) {
	        this.aviationmagazine = aviationmagazine;
	    }
	 
			
		public Integer getHypothetical () {
	        return hypothetical;
	    }
	
	    public void setHypothetical (Integer hypothetical) {
	        this.hypothetical = hypothetical;
	    }
	 
			
		public Integer getParentdirid () {
	        return parentdirid;
	    }
	
	    public void setParentdirid (Integer parentdirid) {
	        this.parentdirid = parentdirid;
	    }
	 
			
}