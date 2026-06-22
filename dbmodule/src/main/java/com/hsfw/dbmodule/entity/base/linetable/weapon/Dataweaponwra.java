package com.hsfw.dbmodule.entity.base.linetable.weapon;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-25 17:01:19
 */
public class Dataweaponwra implements Serializable {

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
		private Integer codeid;
		
	/**
	 * 
	 */
		private Integer weaponqty;
		
	/**
	 * 
	 */
		private Integer shooterqty;
		
	/**
	 * 
	 */
		private Integer selfdefencerange;
	
	
		
		public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
			
		public Integer getCodeid () {
	        return codeid;
	    }
	
	    public void setCodeid (Integer codeid) {
	        this.codeid = codeid;
	    }
	 
			
		public Integer getWeaponqty () {
	        return weaponqty;
	    }
	
	    public void setWeaponqty (Integer weaponqty) {
	        this.weaponqty = weaponqty;
	    }
	 
			
		public Integer getShooterqty () {
	        return shooterqty;
	    }
	
	    public void setShooterqty (Integer shooterqty) {
	        this.shooterqty = shooterqty;
	    }
	 
			
		public Integer getSelfdefencerange () {
	        return selfdefencerange;
	    }
	
	    public void setSelfdefencerange (Integer selfdefencerange) {
	        this.selfdefencerange = selfdefencerange;
	    }
	 
			
}