package com.hsfw.dbmodule.entity.deploy;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email 
 * @date 2019-08-21 11:27:14
 */
public class DbRecordChildren implements Serializable {

	private static final long serialVersionUID = 1L;
	
		
	/**
	 * 
	 */
		private Integer id;
		private String guid;
	/**
	 * 
	 */
		private String recordsname;
		
	/**
	 * 
	 */
		private String ac_dbid;
    private String ac_guid;
	/**
	 * 
	 */
		private String loadout_id;
    private String loadout_guid;
	/**
	 * 
	 */
		private String readytimeMins;
		
	/**
	 * 
	 */
		private Integer parentrecordid;
		private String parentrecordguid;
        private String child_guid;
    private String child_type;

    public void setAc_dbid(String ac_dbid) {
        this.ac_dbid = ac_dbid;
    }

    public void setAc_guid(String ac_guid) {
        this.ac_guid = ac_guid;
    }

    public void setLoadout_id(String loadout_id) {
        this.loadout_id = loadout_id;
    }

    public void setLoadout_guid(String loadout_guid) {
        this.loadout_guid = loadout_guid;
    }

    public String getAc_dbid() {

        return ac_dbid;
    }

    public String getAc_guid() {
        return ac_guid;
    }

    public String getLoadout_id() {
        return loadout_id;
    }

    public String getLoadout_guid() {
        return loadout_guid;
    }

    public Integer getId () {
	        return id;
	    }
	
	    public void setId (Integer id) {
	        this.id = id;
	    }
	 
				
		public String getRecordsname() {
	        return recordsname;
	    }
	
	    public void setRecordsname(String recordsname){
	        this.recordsname = recordsname == null ? null : recordsname.trim();
	    }
			
				
		public String getReadytimeMins() {
	        return readytimeMins;
	    }
	
	    public void setReadytimeMins(String readytimeMins){
	        this.readytimeMins = readytimeMins == null ? null : readytimeMins.trim();
	    }
			
			
		public Integer getParentrecordid () {
	        return parentrecordid;
	    }
	
	    public void setParentrecordid (Integer parentrecordid) {
	        this.parentrecordid = parentrecordid;
	    }

    public void setGuid(String guid) {
        this.guid = guid;
    }

    public void setParentrecordguid(String parentrecordguid) {
        this.parentrecordguid = parentrecordguid;
    }

    public void setChild_guid(String child_guid) {
        this.child_guid = child_guid;
    }

    public void setChild_type(String child_type) {
        this.child_type = child_type;
    }

    public String getGuid() {

        return guid;
    }

    public String getParentrecordguid() {
        return parentrecordguid;
    }

    public String getChild_guid() {
        return child_guid;
    }

    public String getChild_type() {
        return child_type;
    }
}