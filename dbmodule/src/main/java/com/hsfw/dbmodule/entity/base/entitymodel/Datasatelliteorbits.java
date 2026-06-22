package com.hsfw.dbmodule.entity.base.entitymodel;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:15:56
 */
public class Datasatelliteorbits implements Serializable {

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
		private String missonid;
		
	/**
	 * 
	 */
		private String missonname;
		
	/**
	 * 
	 */
		private Integer orbitnumber;
		
	/**
	 * 
	 */
		//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
		private String launchdate;
		
	/**
	 * 
	 */
		//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
		private String commissioningdate;
		
	/**
	 * 
	 */
		//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
		private String decommissioningdate;
		
	/**
	 * 
	 */
		//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
		private String deorbitingdate;
		
	/**
	 * 
	 */
		private Double satellitenumber;
		
	/**
	 * 
	 */
		private String internationaldesignator1;
		
	/**
	 * 
	 */
		private String internationaldesignator2;
		
	/**
	 * 
	 */
		private String internationaldesignator3;
		
	/**
	 * 
	 */
		private Double epochyear;
		
	/**
	 * 
	 */
		private Double epochday;
		
	/**
	 * 
	 */
		private String firsttimederivativeofthemeanmotiondividedbytwo;
		
	/**
	 * 
	 */
		private String secondtimederivativeofthemeanmotiondividedbysix;
		
	/**
	 * 
	 */
		private Double bstar;
		
	/**
	 * 
	 */
		private Double elementnumber;
		
	/**
	 * 
	 */
		private Double inclination;
		
	/**
	 * 
	 */
		private Double rightascensionoftheascendingnode;
		
	/**
	 * 
	 */
		private Double eccentricity;
		
	/**
	 * 
	 */
		private Double argumentofperigee;
		
	/**
	 * 
	 */
		private Double meananomaly;
		
	/**
	 * 
	 */
		private Double meanmotion;
		
	/**
	 * 
	 */
		private Double revolutionnumberatepoch;
		
	/**
	 * 
	 */
		private String comments;
		
	/**
	 * 
	 */
		private Double perigee;
		
	/**
	 * 
	 */
		private Double apogee;
		
	/**
	 * 
	 */
		private Double orbitalperiod;
		
	/**
	 * 
	 */
		private Integer plane;
		
	/**
	 * 
	 */
		private Integer operational;
		
	/**
	 * 
	 */
		private String tle;
	
	
		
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
	 
				
		public String getMissonid() {
	        return missonid;
	    }
	
	    public void setMissonid(String missonid){
	        this.missonid = missonid == null ? null : missonid.trim();
	    }
			
				
		public String getMissonname() {
	        return missonname;
	    }
	
	    public void setMissonname(String missonname){
	        this.missonname = missonname == null ? null : missonname.trim();
	    }
			
			
		public Integer getOrbitnumber () {
	        return orbitnumber;
	    }
	
	    public void setOrbitnumber (Integer orbitnumber) {
	        this.orbitnumber = orbitnumber;
	    }
	 
			
		public String getLaunchdate () {
	        return launchdate;
	    }
	
	    public void setLaunchdate (String launchdate) {
	        this.launchdate = launchdate;
	    }
	 
			
		public String getCommissioningdate () {
	        return commissioningdate;
	    }
	
	    public void setCommissioningdate (String commissioningdate) {
	        this.commissioningdate = commissioningdate;
	    }
	 
			
		public String getDecommissioningdate () {
	        return decommissioningdate;
	    }
	
	    public void setDecommissioningdate (String decommissioningdate) {
	        this.decommissioningdate = decommissioningdate;
	    }
	 
			
		public String getDeorbitingdate () {
	        return deorbitingdate;
	    }
	
	    public void setDeorbitingdate (String deorbitingdate) {
	        this.deorbitingdate = deorbitingdate;
	    }
	 
			
		public Double getSatellitenumber () {
	        return satellitenumber;
	    }
	
	    public void setSatellitenumber (Double satellitenumber) {
	        this.satellitenumber = satellitenumber;
	    }
	 
				
		public String getInternationaldesignator1() {
	        return internationaldesignator1;
	    }
	
	    public void setInternationaldesignator1(String internationaldesignator1){
	        this.internationaldesignator1 = internationaldesignator1 == null ? null : internationaldesignator1.trim();
	    }
			
				
		public String getInternationaldesignator2() {
	        return internationaldesignator2;
	    }
	
	    public void setInternationaldesignator2(String internationaldesignator2){
	        this.internationaldesignator2 = internationaldesignator2 == null ? null : internationaldesignator2.trim();
	    }
			
				
		public String getInternationaldesignator3() {
	        return internationaldesignator3;
	    }
	
	    public void setInternationaldesignator3(String internationaldesignator3){
	        this.internationaldesignator3 = internationaldesignator3 == null ? null : internationaldesignator3.trim();
	    }
			
			
		public Double getEpochyear () {
	        return epochyear;
	    }
	
	    public void setEpochyear (Double epochyear) {
	        this.epochyear = epochyear;
	    }
	 
			
		public Double getEpochday () {
	        return epochday;
	    }
	
	    public void setEpochday (Double epochday) {
	        this.epochday = epochday;
	    }
	 
				
		public String getFirsttimederivativeofthemeanmotiondividedbytwo() {
	        return firsttimederivativeofthemeanmotiondividedbytwo;
	    }
	
	    public void setFirsttimederivativeofthemeanmotiondividedbytwo(String firsttimederivativeofthemeanmotiondividedbytwo){
	        this.firsttimederivativeofthemeanmotiondividedbytwo = firsttimederivativeofthemeanmotiondividedbytwo == null ? null : firsttimederivativeofthemeanmotiondividedbytwo.trim();
	    }
			
				
		public String getSecondtimederivativeofthemeanmotiondividedbysix() {
	        return secondtimederivativeofthemeanmotiondividedbysix;
	    }
	
	    public void setSecondtimederivativeofthemeanmotiondividedbysix(String secondtimederivativeofthemeanmotiondividedbysix){
	        this.secondtimederivativeofthemeanmotiondividedbysix = secondtimederivativeofthemeanmotiondividedbysix == null ? null : secondtimederivativeofthemeanmotiondividedbysix.trim();
	    }
			
			
		public Double getBstar () {
	        return bstar;
	    }
	
	    public void setBstar (Double bstar) {
	        this.bstar = bstar;
	    }
	 
			
		public Double getElementnumber () {
	        return elementnumber;
	    }
	
	    public void setElementnumber (Double elementnumber) {
	        this.elementnumber = elementnumber;
	    }
	 
			
		public Double getInclination () {
	        return inclination;
	    }
	
	    public void setInclination (Double inclination) {
	        this.inclination = inclination;
	    }
	 
			
		public Double getRightascensionoftheascendingnode () {
	        return rightascensionoftheascendingnode;
	    }
	
	    public void setRightascensionoftheascendingnode (Double rightascensionoftheascendingnode) {
	        this.rightascensionoftheascendingnode = rightascensionoftheascendingnode;
	    }
	 
			
		public Double getEccentricity () {
	        return eccentricity;
	    }
	
	    public void setEccentricity (Double eccentricity) {
	        this.eccentricity = eccentricity;
	    }
	 
			
		public Double getArgumentofperigee () {
	        return argumentofperigee;
	    }
	
	    public void setArgumentofperigee (Double argumentofperigee) {
	        this.argumentofperigee = argumentofperigee;
	    }
	 
			
		public Double getMeananomaly () {
	        return meananomaly;
	    }
	
	    public void setMeananomaly (Double meananomaly) {
	        this.meananomaly = meananomaly;
	    }
	 
			
		public Double getMeanmotion () {
	        return meanmotion;
	    }
	
	    public void setMeanmotion (Double meanmotion) {
	        this.meanmotion = meanmotion;
	    }
	 
			
		public Double getRevolutionnumberatepoch () {
	        return revolutionnumberatepoch;
	    }
	
	    public void setRevolutionnumberatepoch (Double revolutionnumberatepoch) {
	        this.revolutionnumberatepoch = revolutionnumberatepoch;
	    }
	 
				
		public String getComments() {
	        return comments;
	    }
	
	    public void setComments(String comments){
	        this.comments = comments == null ? null : comments.trim();
	    }
			
			
		public Double getPerigee () {
	        return perigee;
	    }
	
	    public void setPerigee (Double perigee) {
	        this.perigee = perigee;
	    }
	 
			
		public Double getApogee () {
	        return apogee;
	    }
	
	    public void setApogee (Double apogee) {
	        this.apogee = apogee;
	    }
	 
			
		public Double getOrbitalperiod () {
	        return orbitalperiod;
	    }
	
	    public void setOrbitalperiod (Double orbitalperiod) {
	        this.orbitalperiod = orbitalperiod;
	    }
	 
			
		public Integer getPlane () {
	        return plane;
	    }
	
	    public void setPlane (Integer plane) {
	        this.plane = plane;
	    }
	 
			
		public Integer getOperational () {
	        return operational;
	    }
	
	    public void setOperational (Integer operational) {
	        this.operational = operational;
	    }
	 
				
		public String getTle() {
	        return tle;
	    }
	
	    public void setTle(String tle){
	        this.tle = tle == null ? null : tle.trim();
	    }
			
			
}