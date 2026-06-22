package com.hsfw.dbmodule.entity.base.linetable.sensor;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-11-11 10:17:14
 */
public class Datasensordetectability implements Serializable {

	private static final long serialVersionUID = 1L;
	
		
	/**
	 * 传感器编号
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
	 * 最大角
	 */
		private Double maxheightangle;
		
	/**
	 * 最小角
	 */
		private Double minheightangle;
		
	/**
	 * 最大方位角（度）
	 */
		private Double maxheadingangle;
		
	/**
	 * 最小方位角（度）
	 */
		private Double minheadingangle;
		
	/**
	 * 架高
	 */
		private Double frameheight;
		
	/**
	 * 精度
	 */
		private Double accuracy;
	
	
		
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
	 
			
		public Double getMaxheightangle () {
	        return maxheightangle;
	    }
	
	    public void setMaxheightangle (Double maxheightangle) {
	        this.maxheightangle = maxheightangle;
	    }
	 
			
		public Double getMinheightangle () {
	        return minheightangle;
	    }
	
	    public void setMinheightangle (Double minheightangle) {
	        this.minheightangle = minheightangle;
	    }
	 
			
		public Double getMaxheadingangle () {
	        return maxheadingangle;
	    }
	
	    public void setMaxheadingangle (Double maxheadingangle) {
	        this.maxheadingangle = maxheadingangle;
	    }
	 
			
		public Double getMinheadingangle () {
	        return minheadingangle;
	    }
	
	    public void setMinheadingangle (Double minheadingangle) {
	        this.minheadingangle = minheadingangle;
	    }
	 
			
		public Double getFrameheight () {
	        return frameheight;
	    }
	
	    public void setFrameheight (Double frameheight) {
	        this.frameheight = frameheight;
	    }
	 
			
		public Double getAccuracy () {
	        return accuracy;
	    }
	
	    public void setAccuracy (Double accuracy) {
	        this.accuracy = accuracy;
	    }
	 
			
}