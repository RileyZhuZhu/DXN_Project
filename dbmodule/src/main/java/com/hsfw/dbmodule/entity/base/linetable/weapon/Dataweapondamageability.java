package com.hsfw.dbmodule.entity.base.linetable.weapon;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-11-05 17:02:37
 */
public class Dataweapondamageability implements Serializable {

	private static final long serialVersionUID = 1L;
	
		
	/**
	 * 武器编号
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
	 * 典型RCS
	 */
		private Integer rcs;
		
	/**
	 * 典型速度
	 */
		private Integer speed;
		
	/**
	 * 典型高度
	 */
		private Integer height;
		
	/**
	 * 远界
	 */
		private Double maxrange;
		
	/**
	 * 近界
	 */
		private Double minrange;
		
	/**
	 * 高界
	 */
		private Double maxheight;
		
	/**
	 * 低界
	 */
		private Double minheight;
		
	/**
	 * 最大航捷
	 */
		private Double maxapproachpoint;
		
	/**
	 * 最大航路角
	 */
		private Double maxfilghtpathangle;
		
	/**
	 * 最大高低角
	 */
		private Double maxhighlowangle;
		
	/**
	 * 弹药平均速度
	 */
		private Double averagespeed;
		
	/**
	 * 弹药数量
	 */
		private Integer ammunitionnum;
	
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Integer getRcs () {
	        return rcs;
	    }
	
	    public void setRcs (Integer rcs) {
	        this.rcs = rcs;
	    }
	 
			
		public Integer getSpeed () {
	        return speed;
	    }
	
	    public void setSpeed (Integer speed) {
	        this.speed = speed;
	    }
	 
			
		public Integer getHeight () {
	        return height;
	    }
	
	    public void setHeight (Integer height) {
	        this.height = height;
	    }
	 
			
		public Double getMaxrange () {
	        return maxrange;
	    }
	
	    public void setMaxrange (Double maxrange) {
	        this.maxrange = maxrange;
	    }
	 
			
		public Double getMinrange () {
	        return minrange;
	    }
	
	    public void setMinrange (Double minrange) {
	        this.minrange = minrange;
	    }
	 
			
		public Double getMaxheight () {
	        return maxheight;
	    }
	
	    public void setMaxheight (Double maxheight) {
	        this.maxheight = maxheight;
	    }
	 
			
		public Double getMinheight () {
	        return minheight;
	    }
	
	    public void setMinheight (Double minheight) {
	        this.minheight = minheight;
	    }
	 
			
		public Double getMaxapproachpoint () {
	        return maxapproachpoint;
	    }
	
	    public void setMaxapproachpoint (Double maxapproachpoint) {
	        this.maxapproachpoint = maxapproachpoint;
	    }
	 
			
		public Double getMaxfilghtpathangle () {
	        return maxfilghtpathangle;
	    }
	
	    public void setMaxfilghtpathangle (Double maxfilghtpathangle) {
	        this.maxfilghtpathangle = maxfilghtpathangle;
	    }
	 
			
		public Double getMaxhighlowangle () {
	        return maxhighlowangle;
	    }
	
	    public void setMaxhighlowangle (Double maxhighlowangle) {
	        this.maxhighlowangle = maxhighlowangle;
	    }
	 
			
		public Double getAveragespeed () {
	        return averagespeed;
	    }
	
	    public void setAveragespeed (Double averagespeed) {
	        this.averagespeed = averagespeed;
	    }


    public Integer getAmmunitionnum() {
        return ammunitionnum;
    }

    public void setAmmunitionnum(Integer ammunitionnum) {
        this.ammunitionnum = ammunitionnum;
    }
}