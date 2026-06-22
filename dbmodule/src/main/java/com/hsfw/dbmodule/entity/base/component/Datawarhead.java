package com.hsfw.dbmodule.entity.base.component;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:17:01
 */
public class Datawarhead implements Serializable {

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
		private Integer type;
		
	/**
	 * 
	 */
		private Double damagepoints;
    private String damagepointsguid;
	/**
	 * 
	 */
		private Integer projectilecaliber;
		
	/**
	 * 
	 */
		private Integer explosivestype;
		
	/**
	 * 
	 */
		private Double explosivesweight;
		
	/**
	 * 
	 */
		private Integer numberofwarheads;
		
	/**
	 * 
	 */
		private Integer clusterbombdispersionarealength;
		
	/**
	 * 
	 */
		private Integer clusterbombdispersionareawidth;
		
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
			
			
		public Integer getType () {
	        return type;
	    }
	
	    public void setType (Integer type) {
	        this.type = type;
	    }
	 
			
		public Double getDamagepoints () {
	        return damagepoints;
	    }
	
	    public void setDamagepoints (Double damagepoints) {
	        this.damagepoints = damagepoints;
	    }
	 
			
		public Integer getProjectilecaliber () {
	        return projectilecaliber;
	    }
	
	    public void setProjectilecaliber (Integer projectilecaliber) {
	        this.projectilecaliber = projectilecaliber;
	    }
	 
			
		public Integer getExplosivestype () {
	        return explosivestype;
	    }
	
	    public void setExplosivestype (Integer explosivestype) {
	        this.explosivestype = explosivestype;
	    }
	 
			
		public Double getExplosivesweight () {
	        return explosivesweight;
	    }
	
	    public void setExplosivesweight (Double explosivesweight) {
	        this.explosivesweight = explosivesweight;
	    }
	 
			
		public Integer getNumberofwarheads () {
	        return numberofwarheads;
	    }
	
	    public void setNumberofwarheads (Integer numberofwarheads) {
	        this.numberofwarheads = numberofwarheads;
	    }
	 
			
		public Integer getClusterbombdispersionarealength () {
	        return clusterbombdispersionarealength;
	    }
	
	    public void setClusterbombdispersionarealength (Integer clusterbombdispersionarealength) {
	        this.clusterbombdispersionarealength = clusterbombdispersionarealength;
	    }
	 
			
		public Integer getClusterbombdispersionareawidth () {
	        return clusterbombdispersionareawidth;
	    }
	
	    public void setClusterbombdispersionareawidth (Integer clusterbombdispersionareawidth) {
	        this.clusterbombdispersionareawidth = clusterbombdispersionareawidth;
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

    public String getDamagepointsguid() {
        return damagepointsguid;
    }

    public void setDamagepointsguid(String damagepointsguid) {
        this.damagepointsguid = damagepointsguid;
    }
}