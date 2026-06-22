package com.hsfw.dbmodule.entity.base.linetable.sensor;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-11-11 10:17:14
 */
public class Datasensorelectronicreconnaissancerability implements Serializable {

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
	 * 测向精度
	 */
		private Double directionaccuracy;
		
	/**
	 * 
	 */
		private Double positionaccuracy;
	
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Double getDirectionaccuracy () {
	        return directionaccuracy;
	    }
	
	    public void setDirectionaccuracy (Double directionaccuracy) {
	        this.directionaccuracy = directionaccuracy;
	    }
	 
			
		public Double getPositionaccuracy () {
	        return positionaccuracy;
	    }
	
	    public void setPositionaccuracy (Double positionaccuracy) {
	        this.positionaccuracy = positionaccuracy;
	    }
	 
			
}