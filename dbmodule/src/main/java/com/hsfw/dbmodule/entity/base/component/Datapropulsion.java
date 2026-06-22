package com.hsfw.dbmodule.entity.base.component;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:12:42
 */
public class Datapropulsion implements Serializable {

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
		private Integer type;
		
	/**
	 * 
	 */
		private String comments;
		
	/**
	 * 
	 */
		private Integer hypothetical;
		
	/**
	 * 
	 */
		private Double numberofengines;
		
	/**
	 * 
	 */
		private Double thrustperenginemilitary;
		
	/**
	 * 
	 */
		private Double thrustperengineafterburner;
		
	/**
	 * 
	 */
		private Double sfcmilitary;
		
	/**
	 * 
	 */
		private Double sfcafterburner;
		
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
			
			
		public Integer getType () {
	        return type;
	    }
	
	    public void setType (Integer type) {
	        this.type = type;
	    }
	 
				
		public String getComments() {
	        return comments;
	    }
	
	    public void setComments(String comments){
	        this.comments = comments == null ? null : comments.trim();
	    }
			
			
		public Integer getHypothetical () {
	        return hypothetical;
	    }
	
	    public void setHypothetical (Integer hypothetical) {
	        this.hypothetical = hypothetical;
	    }
	 
			
		public Double getNumberofengines () {
	        return numberofengines;
	    }
	
	    public void setNumberofengines (Double numberofengines) {
	        this.numberofengines = numberofengines;
	    }
	 
			
		public Double getThrustperenginemilitary () {
	        return thrustperenginemilitary;
	    }
	
	    public void setThrustperenginemilitary (Double thrustperenginemilitary) {
	        this.thrustperenginemilitary = thrustperenginemilitary;
	    }
	 
			
		public Double getThrustperengineafterburner () {
	        return thrustperengineafterburner;
	    }
	
	    public void setThrustperengineafterburner (Double thrustperengineafterburner) {
	        this.thrustperengineafterburner = thrustperengineafterburner;
	    }
	 
			
		public Double getSfcmilitary () {
	        return sfcmilitary;
	    }
	
	    public void setSfcmilitary (Double sfcmilitary) {
	        this.sfcmilitary = sfcmilitary;
	    }
	 
			
		public Double getSfcafterburner () {
	        return sfcafterburner;
	    }
	
	    public void setSfcafterburner (Double sfcafterburner) {
	        this.sfcafterburner = sfcafterburner;
	    }
	 
			
		public Integer getParentdirid () {
	        return parentdirid;
	    }
	
	    public void setParentdirid (Integer parentdirid) {
	        this.parentdirid = parentdirid;
	    }
	 
			
}