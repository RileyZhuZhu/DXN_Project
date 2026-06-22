package com.hsfw.dbmodule.entity.base.linetable.submarine;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 16:53:41
 */
public class Datasubmarinesignatures implements Serializable {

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
		private Integer type;
		
	/**
	 * 
	 */
		private Double front;
		
	/**
	 * 
	 */
		private Double side;
		
	/**
	 * 
	 */
		private Double rear;
		
	/**
	 * 
	 */
		private Double top;
	
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Integer getType () {
	        return type;
	    }
	
	    public void setType (Integer type) {
	        this.type = type;
	    }
	 
			
		public Double getFront () {
	        return front;
	    }
	
	    public void setFront (Double front) {
	        this.front = front;
	    }
	 
			
		public Double getSide () {
	        return side;
	    }
	
	    public void setSide (Double side) {
	        this.side = side;
	    }
	 
			
		public Double getRear () {
	        return rear;
	    }
	
	    public void setRear (Double rear) {
	        this.rear = rear;
	    }
	 
			
		public Double getTop () {
	        return top;
	    }
	
	    public void setTop (Double top) {
	        this.top = top;
	    }
	 
			
}