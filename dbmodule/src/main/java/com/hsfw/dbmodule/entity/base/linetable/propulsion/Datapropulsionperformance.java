package com.hsfw.dbmodule.entity.base.linetable.propulsion;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:05:47
 */
public class Datapropulsionperformance implements Serializable {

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
		private Integer altitudeband;
		
	/**
	 * 
	 */
		private Integer throttle;
		
	/**
	 * 
	 */
		private Integer speed;
		
	/**
	 * 
	 */
		private Double altitudemin;
		
	/**
	 * 
	 */
		private Double altitudemax;
		
	/**
	 * 
	 */
		private Double consumption;

		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Integer getAltitudeband () {
	        return altitudeband;
	    }
	
	    public void setAltitudeband (Integer altitudeband) {
	        this.altitudeband = altitudeband;
	    }
	 
			
		public Integer getThrottle () {
	        return throttle;
	    }
	
	    public void setThrottle (Integer throttle) {
	        this.throttle = throttle;
	    }
	 
			
		public Integer getSpeed () {
	        return speed;
	    }
	
	    public void setSpeed (Integer speed) {
	        this.speed = speed;
	    }
	 
			
		public Double getAltitudemin () {
	        return altitudemin;
	    }
	
	    public void setAltitudemin (Double altitudemin) {
	        this.altitudemin = altitudemin;
	    }
	 
			
		public Double getAltitudemax () {
	        return altitudemax;
	    }
	
	    public void setAltitudemax (Double altitudemax) {
	        this.altitudemax = altitudemax;
	    }
	 
			
		public Double getConsumption () {
	        return consumption;
	    }
	
	    public void setConsumption (Double consumption) {
	        this.consumption = consumption;
	    }

		public static long getSerialVersionUID() {
		return serialVersionUID;
	}

}