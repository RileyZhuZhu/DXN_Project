package com.hsfw.dbmodule.entity.base.component;

import java.io.Serializable;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:12:57
 */
public class Datasensor implements Serializable {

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
		private Integer role;
		
	/**
	 * 
	 */
		private Integer generation;
		
	/**
	 * 
	 */
		private Integer masqueradeas;
    private String masqueradeasguid;
		
	/**
	 * 
	 */
		private Double rangemin;
		
	/**
	 * 
	 */
		private Double rangemax;
		
	/**
	 * 
	 */
		private Integer altitudemin;
		
	/**
	 * 
	 */
		private Integer altitudemax;
		
	/**
	 * 
	 */
		private Integer altitudemin_asl;
		
	/**
	 * 
	 */
		private Integer altitudemax_asl;
		
	/**
	 * 
	 */
		private Integer scaninterval;
		
	/**
	 * 
	 */
		private Double resolutionrange;
		
	/**
	 * 
	 */
		private Integer resolutionheight;
		
	/**
	 * 
	 */
		private Double resolutionangle;
		
	/**
	 * 
	 */
		private Double directionfindingaccuracy;
		
	/**
	 * 
	 */
		private Integer maxcontactsair;
		
	/**
	 * 
	 */
		private Integer maxcontactssurface;
		
	/**
	 * 
	 */
		private Integer maxcontactssubmarine;
		
	/**
	 * 
	 */
		private Integer maxcontactsilluminate;
		
	/**
	 * 
	 */
		private Integer availability;
		
	/**
	 * 
	 */
		private Double frequencyupper;
		
	/**
	 * 
	 */
		private Double frequencylower;
		
	/**
	 * 
	 */
		private Double frequencylowerilluminate;
		
	/**
	 * 
	 */
		private Double frequencyupperilluminate;
		
	/**
	 * 
	 */
		private Double radarhorizontalbeamwidth;
		
	/**
	 * 
	 */
		private Double radarverticalbeamwidth;
		
	/**
	 * 
	 */
		private Double radarsystemnoiselevel;
		
	/**
	 * 
	 */
		private Double radarprocessinggainloss;
		
	/**
	 * 
	 */
		private Double radarpeakpower;
		
	/**
	 * 
	 */
		private Double radarpulsewidth;
		
	/**
	 * 
	 */
		private Double radarblindtime;
		
	/**
	 * 
	 */
		private Integer radarprf;
		
	/**
	 * 
	 */
		private Double radarhorizontalbeamwidthilluminate;
		
	/**
	 * 
	 */
		private Double radarverticalbeamwidthilluminate;
		
	/**
	 * 
	 */
		private Double radarsystemnoiselevelilluminate;
		
	/**
	 * 
	 */
		private Double radarprocessinggainlossilluminate;
		
	/**
	 * 
	 */
		private Double radarpeakpowerilluminate;
		
	/**
	 * 
	 */
		private Double radarpulsewidthilluminate;
		
	/**
	 * 
	 */
		private Double radarblindtimeilluminate;
		
	/**
	 * 
	 */
		private Integer radarprfilluminate;
		
	/**
	 * 
	 */
		private Double esmsensitivity;
		
	/**
	 * 
	 */
		private Double esmsystemloss;
		
	/**
	 * 
	 */
		private Double esmnumberofchannels;
		
	/**
	 * 
	 */
		private Integer esmpreciseemitterid;
		
	/**
	 * 
	 */
		private Double ecmgain;
		
	/**
	 * 
	 */
		private Double ecmpeakpower;
		
	/**
	 * 
	 */
		private Double ecmbandwidth;
		
	/**
	 * 
	 */
		private Integer ecmnumberoftargets;
		
	/**
	 * 
	 */
		private Double ecmpokreduction;
		
	/**
	 * 
	 */
		private Double sonarsourcelevel;
		
	/**
	 * 
	 */
		private Double sonarpulselength;
		
	/**
	 * 
	 */
		private Double sonardirectivityindex;
		
	/**
	 * 
	 */
		private Double sonarrecognitiondifferentialactive;
		
	/**
	 * 
	 */
		private Double sonarrecognitiondifferentialpassive;
		
	/**
	 * 
	 */
		private Double sonarsensortomachinerydistance;
		
	/**
	 * 
	 */
		private Double sonartowlength;
		
	/**
	 * 
	 */
		private Double sonarminimumdeploymentdepth;
		
	/**
	 * 
	 */
		private Double sonarmaximumdeploymentdepth;
		
	/**
	 * 
	 */
		private Integer sonarcznumber;
		
	/**
	 * 
	 */
		private Double visualdetectionzoomlevel;
		
	/**
	 * 
	 */
		private Double visualclassificationzoomlevel;
		
	/**
	 * 
	 */
		private Double irdetectionzoomlevel;
		
	/**
	 * 
	 */
		private Double irclassificationzoomlevel;
		
	/**
	 * 
	 */
		private Integer minesweepwidth;
		
	/**
	 * 
	 */
		private Integer minesweepminimumdepth;
		
	/**
	 * 
	 */
		private Integer minesweepmaximumdepth;
		
	/**
	 * 
	 */
		private Integer minesweepmaximumspeed;
		
	/**
	 * 
	 */
		private Integer hypothetical;
		
	/**
	 * 
	 */
		private Double minimumsignature_radar;
		
	/**
	 * 
	 */
		private Double minimumsignature_visual;
		
	/**
	 * 
	 */
		private Double minimumsignature_ir;
		
	/**
	 * 
	 */
		private Double minimumsignature_esm;
		
	/**
	 * 
	 */
		private Double minimumsignature_activesonar;
		
	/**
	 * 
	 */
		private Double minimumsignature_passivesonar;
		
	/**
	 * 
	 */
		private Integer parentdirid;
		
	/**
	 * 烟雾干扰的持续时间
	 */
		private Integer continuetime;
		
	/**
	 * 烟雾干扰器重用次数（-1表示不做判断，1表示不可重用）
	 */
		private Integer reusingcount;

        private Double mindeploydistance;

		private Double blockingzoncoefficient;

		private Double strongblockingareacoefficient;

		private Double weakblockingareacoefficient;

		public void setMindeploydistance(Double mindeploydistance) {
			this.mindeploydistance = mindeploydistance;
		}

		public Double getMindeploydistance() {

			return mindeploydistance;
		}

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
	 
			
		public Integer getRole () {
	        return role;
	    }
	
	    public void setRole (Integer role) {
	        this.role = role;
	    }
	 
			
		public Integer getGeneration () {
	        return generation;
	    }
	
	    public void setGeneration (Integer generation) {
	        this.generation = generation;
	    }
	 
			
		public Integer getMasqueradeas () {
	        return masqueradeas;
	    }
	
	    public void setMasqueradeas (Integer masqueradeas) {
	        this.masqueradeas = masqueradeas;
	    }
	 
			
		public Double getRangemin () {
	        return rangemin;
	    }
	
	    public void setRangemin (Double rangemin) {
	        this.rangemin = rangemin;
	    }
	 
			
		public Double getRangemax () {
	        return rangemax;
	    }
	
	    public void setRangemax (Double rangemax) {
	        this.rangemax = rangemax;
	    }
	 
			
		public Integer getAltitudemin () {
	        return altitudemin;
	    }
	
	    public void setAltitudemin (Integer altitudemin) {
	        this.altitudemin = altitudemin;
	    }
	 
			
		public Integer getAltitudemax () {
	        return altitudemax;
	    }
	
	    public void setAltitudemax (Integer altitudemax) {
	        this.altitudemax = altitudemax;
	    }
	 
			
		public Integer getScaninterval () {
	        return scaninterval;
	    }
	
	    public void setScaninterval (Integer scaninterval) {
	        this.scaninterval = scaninterval;
	    }
	 
			
		public Double getResolutionrange () {
	        return resolutionrange;
	    }
	
	    public void setResolutionrange (Double resolutionrange) {
	        this.resolutionrange = resolutionrange;
	    }
	 
			
		public Integer getResolutionheight () {
	        return resolutionheight;
	    }
	
	    public void setResolutionheight (Integer resolutionheight) {
	        this.resolutionheight = resolutionheight;
	    }
	 
			
		public Double getResolutionangle () {
	        return resolutionangle;
	    }
	
	    public void setResolutionangle (Double resolutionangle) {
	        this.resolutionangle = resolutionangle;
	    }
	 
			
		public Double getDirectionfindingaccuracy () {
	        return directionfindingaccuracy;
	    }
	
	    public void setDirectionfindingaccuracy (Double directionfindingaccuracy) {
	        this.directionfindingaccuracy = directionfindingaccuracy;
	    }
	 
			
		public Integer getMaxcontactsair () {
	        return maxcontactsair;
	    }
	
	    public void setMaxcontactsair (Integer maxcontactsair) {
	        this.maxcontactsair = maxcontactsair;
	    }
	 
			
		public Integer getMaxcontactssurface () {
	        return maxcontactssurface;
	    }
	
	    public void setMaxcontactssurface (Integer maxcontactssurface) {
	        this.maxcontactssurface = maxcontactssurface;
	    }
	 
			
		public Integer getMaxcontactssubmarine () {
	        return maxcontactssubmarine;
	    }
	
	    public void setMaxcontactssubmarine (Integer maxcontactssubmarine) {
	        this.maxcontactssubmarine = maxcontactssubmarine;
	    }
	 
			
		public Integer getMaxcontactsilluminate () {
	        return maxcontactsilluminate;
	    }
	
	    public void setMaxcontactsilluminate (Integer maxcontactsilluminate) {
	        this.maxcontactsilluminate = maxcontactsilluminate;
	    }
	 
			
		public Integer getAvailability () {
	        return availability;
	    }
	
	    public void setAvailability (Integer availability) {
	        this.availability = availability;
	    }
	 
			
		public Double getFrequencyupper () {
	        return frequencyupper;
	    }
	
	    public void setFrequencyupper (Double frequencyupper) {
	        this.frequencyupper = frequencyupper;
	    }
	 
			
		public Double getFrequencylower () {
	        return frequencylower;
	    }
	
	    public void setFrequencylower (Double frequencylower) {
	        this.frequencylower = frequencylower;
	    }
	 
			
		public Double getFrequencylowerilluminate () {
	        return frequencylowerilluminate;
	    }
	
	    public void setFrequencylowerilluminate (Double frequencylowerilluminate) {
	        this.frequencylowerilluminate = frequencylowerilluminate;
	    }
	 
			
		public Double getFrequencyupperilluminate () {
	        return frequencyupperilluminate;
	    }
	
	    public void setFrequencyupperilluminate (Double frequencyupperilluminate) {
	        this.frequencyupperilluminate = frequencyupperilluminate;
	    }
	 
			
		public Double getRadarhorizontalbeamwidth () {
	        return radarhorizontalbeamwidth;
	    }
	
	    public void setRadarhorizontalbeamwidth (Double radarhorizontalbeamwidth) {
	        this.radarhorizontalbeamwidth = radarhorizontalbeamwidth;
	    }
	 
			
		public Double getRadarverticalbeamwidth () {
	        return radarverticalbeamwidth;
	    }
	
	    public void setRadarverticalbeamwidth (Double radarverticalbeamwidth) {
	        this.radarverticalbeamwidth = radarverticalbeamwidth;
	    }
	 
			
		public Double getRadarsystemnoiselevel () {
	        return radarsystemnoiselevel;
	    }
	
	    public void setRadarsystemnoiselevel (Double radarsystemnoiselevel) {
	        this.radarsystemnoiselevel = radarsystemnoiselevel;
	    }
	 
			
		public Double getRadarprocessinggainloss () {
	        return radarprocessinggainloss;
	    }
	
	    public void setRadarprocessinggainloss (Double radarprocessinggainloss) {
	        this.radarprocessinggainloss = radarprocessinggainloss;
	    }
	 
			
		public Double getRadarpeakpower () {
	        return radarpeakpower;
	    }
	
	    public void setRadarpeakpower (Double radarpeakpower) {
	        this.radarpeakpower = radarpeakpower;
	    }
	 
			
		public Double getRadarpulsewidth () {
	        return radarpulsewidth;
	    }
	
	    public void setRadarpulsewidth (Double radarpulsewidth) {
	        this.radarpulsewidth = radarpulsewidth;
	    }
	 
			
		public Double getRadarblindtime () {
	        return radarblindtime;
	    }
	
	    public void setRadarblindtime (Double radarblindtime) {
	        this.radarblindtime = radarblindtime;
	    }
	 
			
		public Integer getRadarprf () {
	        return radarprf;
	    }
	
	    public void setRadarprf (Integer radarprf) {
	        this.radarprf = radarprf;
	    }
	 
			
		public Double getRadarhorizontalbeamwidthilluminate () {
	        return radarhorizontalbeamwidthilluminate;
	    }
	
	    public void setRadarhorizontalbeamwidthilluminate (Double radarhorizontalbeamwidthilluminate) {
	        this.radarhorizontalbeamwidthilluminate = radarhorizontalbeamwidthilluminate;
	    }
	 
			
		public Double getRadarverticalbeamwidthilluminate () {
	        return radarverticalbeamwidthilluminate;
	    }
	
	    public void setRadarverticalbeamwidthilluminate (Double radarverticalbeamwidthilluminate) {
	        this.radarverticalbeamwidthilluminate = radarverticalbeamwidthilluminate;
	    }
	 
			
		public Double getRadarsystemnoiselevelilluminate () {
	        return radarsystemnoiselevelilluminate;
	    }
	
	    public void setRadarsystemnoiselevelilluminate (Double radarsystemnoiselevelilluminate) {
	        this.radarsystemnoiselevelilluminate = radarsystemnoiselevelilluminate;
	    }
	 
			
		public Double getRadarprocessinggainlossilluminate () {
	        return radarprocessinggainlossilluminate;
	    }
	
	    public void setRadarprocessinggainlossilluminate (Double radarprocessinggainlossilluminate) {
	        this.radarprocessinggainlossilluminate = radarprocessinggainlossilluminate;
	    }
	 
			
		public Double getRadarpeakpowerilluminate () {
	        return radarpeakpowerilluminate;
	    }
	
	    public void setRadarpeakpowerilluminate (Double radarpeakpowerilluminate) {
	        this.radarpeakpowerilluminate = radarpeakpowerilluminate;
	    }
	 
			
		public Double getRadarpulsewidthilluminate () {
	        return radarpulsewidthilluminate;
	    }
	
	    public void setRadarpulsewidthilluminate (Double radarpulsewidthilluminate) {
	        this.radarpulsewidthilluminate = radarpulsewidthilluminate;
	    }
	 
			
		public Double getRadarblindtimeilluminate () {
	        return radarblindtimeilluminate;
	    }
	
	    public void setRadarblindtimeilluminate (Double radarblindtimeilluminate) {
	        this.radarblindtimeilluminate = radarblindtimeilluminate;
	    }
	 
			
		public Integer getRadarprfilluminate () {
	        return radarprfilluminate;
	    }
	
	    public void setRadarprfilluminate (Integer radarprfilluminate) {
	        this.radarprfilluminate = radarprfilluminate;
	    }
	 
			
		public Double getEsmsensitivity () {
	        return esmsensitivity;
	    }
	
	    public void setEsmsensitivity (Double esmsensitivity) {
	        this.esmsensitivity = esmsensitivity;
	    }
	 
			
		public Double getEsmsystemloss () {
	        return esmsystemloss;
	    }
	
	    public void setEsmsystemloss (Double esmsystemloss) {
	        this.esmsystemloss = esmsystemloss;
	    }
	 
			
		public Double getEsmnumberofchannels () {
	        return esmnumberofchannels;
	    }
	
	    public void setEsmnumberofchannels (Double esmnumberofchannels) {
	        this.esmnumberofchannels = esmnumberofchannels;
	    }
	 
			
		public Integer getEsmpreciseemitterid () {
	        return esmpreciseemitterid;
	    }
	
	    public void setEsmpreciseemitterid (Integer esmpreciseemitterid) {
	        this.esmpreciseemitterid = esmpreciseemitterid;
	    }
	 
			
		public Double getEcmgain () {
	        return ecmgain;
	    }
	
	    public void setEcmgain (Double ecmgain) {
	        this.ecmgain = ecmgain;
	    }
	 
			
		public Double getEcmpeakpower () {
	        return ecmpeakpower;
	    }
	
	    public void setEcmpeakpower (Double ecmpeakpower) {
	        this.ecmpeakpower = ecmpeakpower;
	    }
	 
			
		public Double getEcmbandwidth () {
	        return ecmbandwidth;
	    }
	
	    public void setEcmbandwidth (Double ecmbandwidth) {
	        this.ecmbandwidth = ecmbandwidth;
	    }
	 
			
		public Integer getEcmnumberoftargets () {
	        return ecmnumberoftargets;
	    }
	
	    public void setEcmnumberoftargets (Integer ecmnumberoftargets) {
	        this.ecmnumberoftargets = ecmnumberoftargets;
	    }
	 
			
		public Double getEcmpokreduction () {
	        return ecmpokreduction;
	    }
	
	    public void setEcmpokreduction (Double ecmpokreduction) {
	        this.ecmpokreduction = ecmpokreduction;
	    }
	 
			
		public Double getSonarsourcelevel () {
	        return sonarsourcelevel;
	    }
	
	    public void setSonarsourcelevel (Double sonarsourcelevel) {
	        this.sonarsourcelevel = sonarsourcelevel;
	    }
	 
			
		public Double getSonarpulselength () {
	        return sonarpulselength;
	    }
	
	    public void setSonarpulselength (Double sonarpulselength) {
	        this.sonarpulselength = sonarpulselength;
	    }
	 
			
		public Double getSonardirectivityindex () {
	        return sonardirectivityindex;
	    }
	
	    public void setSonardirectivityindex (Double sonardirectivityindex) {
	        this.sonardirectivityindex = sonardirectivityindex;
	    }
	 
			
		public Double getSonarrecognitiondifferentialactive () {
	        return sonarrecognitiondifferentialactive;
	    }
	
	    public void setSonarrecognitiondifferentialactive (Double sonarrecognitiondifferentialactive) {
	        this.sonarrecognitiondifferentialactive = sonarrecognitiondifferentialactive;
	    }
	 
			
		public Double getSonarrecognitiondifferentialpassive () {
	        return sonarrecognitiondifferentialpassive;
	    }
	
	    public void setSonarrecognitiondifferentialpassive (Double sonarrecognitiondifferentialpassive) {
	        this.sonarrecognitiondifferentialpassive = sonarrecognitiondifferentialpassive;
	    }
	 
			
		public Double getSonarsensortomachinerydistance () {
	        return sonarsensortomachinerydistance;
	    }
	
	    public void setSonarsensortomachinerydistance (Double sonarsensortomachinerydistance) {
	        this.sonarsensortomachinerydistance = sonarsensortomachinerydistance;
	    }
	 
			
		public Double getSonartowlength () {
	        return sonartowlength;
	    }
	
	    public void setSonartowlength (Double sonartowlength) {
	        this.sonartowlength = sonartowlength;
	    }
	 
			
		public Double getSonarminimumdeploymentdepth () {
	        return sonarminimumdeploymentdepth;
	    }
	
	    public void setSonarminimumdeploymentdepth (Double sonarminimumdeploymentdepth) {
	        this.sonarminimumdeploymentdepth = sonarminimumdeploymentdepth;
	    }
	 
			
		public Double getSonarmaximumdeploymentdepth () {
	        return sonarmaximumdeploymentdepth;
	    }
	
	    public void setSonarmaximumdeploymentdepth (Double sonarmaximumdeploymentdepth) {
	        this.sonarmaximumdeploymentdepth = sonarmaximumdeploymentdepth;
	    }
	 
			
		public Integer getSonarcznumber () {
	        return sonarcznumber;
	    }
	
	    public void setSonarcznumber (Integer sonarcznumber) {
	        this.sonarcznumber = sonarcznumber;
	    }
	 
			
		public Double getVisualdetectionzoomlevel () {
	        return visualdetectionzoomlevel;
	    }
	
	    public void setVisualdetectionzoomlevel (Double visualdetectionzoomlevel) {
	        this.visualdetectionzoomlevel = visualdetectionzoomlevel;
	    }
	 
			
		public Double getVisualclassificationzoomlevel () {
	        return visualclassificationzoomlevel;
	    }
	
	    public void setVisualclassificationzoomlevel (Double visualclassificationzoomlevel) {
	        this.visualclassificationzoomlevel = visualclassificationzoomlevel;
	    }
	 
			
		public Double getIrdetectionzoomlevel () {
	        return irdetectionzoomlevel;
	    }
	
	    public void setIrdetectionzoomlevel (Double irdetectionzoomlevel) {
	        this.irdetectionzoomlevel = irdetectionzoomlevel;
	    }
	 
			
		public Double getIrclassificationzoomlevel () {
	        return irclassificationzoomlevel;
	    }
	
	    public void setIrclassificationzoomlevel (Double irclassificationzoomlevel) {
	        this.irclassificationzoomlevel = irclassificationzoomlevel;
	    }
	 
			
		public Integer getMinesweepwidth () {
	        return minesweepwidth;
	    }
	
	    public void setMinesweepwidth (Integer minesweepwidth) {
	        this.minesweepwidth = minesweepwidth;
	    }
	 
			
		public Integer getMinesweepminimumdepth () {
	        return minesweepminimumdepth;
	    }
	
	    public void setMinesweepminimumdepth (Integer minesweepminimumdepth) {
	        this.minesweepminimumdepth = minesweepminimumdepth;
	    }
	 
			
		public Integer getMinesweepmaximumdepth () {
	        return minesweepmaximumdepth;
	    }
	
	    public void setMinesweepmaximumdepth (Integer minesweepmaximumdepth) {
	        this.minesweepmaximumdepth = minesweepmaximumdepth;
	    }
	 
			
		public Integer getMinesweepmaximumspeed () {
	        return minesweepmaximumspeed;
	    }
	
	    public void setMinesweepmaximumspeed (Integer minesweepmaximumspeed) {
	        this.minesweepmaximumspeed = minesweepmaximumspeed;
	    }
	 
			
		public Integer getHypothetical () {
	        return hypothetical;
	    }
	
	    public void setHypothetical (Integer hypothetical) {
	        this.hypothetical = hypothetical;
	    }


		public void setAltitudemin_asl(Integer altitudemin_asl) {
			this.altitudemin_asl = altitudemin_asl;
		}

		public void setAltitudemax_asl(Integer altitudemax_asl) {
			this.altitudemax_asl = altitudemax_asl;
		}

		public Integer getAltitudemin_asl() {
			return altitudemin_asl;
		}

		public Integer getAltitudemax_asl() {
			return altitudemax_asl;
		}

		public static long getSerialVersionUID() {
			return serialVersionUID;
		}

		public void setMinimumsignature_visual(Double minimumsignature_visual) {
			this.minimumsignature_visual = minimumsignature_visual;
		}

		public void setMinimumsignature_radar(Double minimumsignature_radar) {
			this.minimumsignature_radar = minimumsignature_radar;
		}

		public void setMinimumsignature_passivesonar(Double minimumsignature_passivesonar) {
			this.minimumsignature_passivesonar = minimumsignature_passivesonar;
		}

		public void setMinimumsignature_ir(Double minimumsignature_ir) {
			this.minimumsignature_ir = minimumsignature_ir;
		}

		public void setMinimumsignature_esm(Double minimumsignature_esm) {
			this.minimumsignature_esm = minimumsignature_esm;
		}

		public void setMinimumsignature_activesonar(Double minimumsignature_activesonar) {
			this.minimumsignature_activesonar = minimumsignature_activesonar;
		}

		public Double getMinimumsignature_visual() {
			return minimumsignature_visual;
		}

		public Double getMinimumsignature_radar() {
			return minimumsignature_radar;
		}

		public Double getMinimumsignature_passivesonar() {
			return minimumsignature_passivesonar;
		}

		public Double getMinimumsignature_ir() {
			return minimumsignature_ir;
		}

		public Double getMinimumsignature_esm() {
			return minimumsignature_esm;
		}

		public Double getMinimumsignature_activesonar() {
			return minimumsignature_activesonar;
		}

		public Integer getParentdirid () {
				return parentdirid;
			}
	
	    public void setParentdirid (Integer parentdirid) {
	        this.parentdirid = parentdirid;
	    }
	 
			
		public Integer getContinuetime () {
	        return continuetime;
	    }
	
	    public void setContinuetime (Integer continuetime) {
	        this.continuetime = continuetime;
	    }
	 
			
		public Integer getReusingcount () {
	        return reusingcount;
	    }
	
	    public void setReusingcount (Integer reusingcount) {
	        this.reusingcount = reusingcount;
	    }

		public String getMasqueradeasguid() {
			return masqueradeasguid;
		}

		public void setMasqueradeasguid(String masqueradeasguid) {
			this.masqueradeasguid = masqueradeasguid;
		}

		public Double getBlockingzoncoefficient() {
			return blockingzoncoefficient;
		}

		public void setBlockingzoncoefficient(Double blockingzoncoefficient) {
			this.blockingzoncoefficient = blockingzoncoefficient;
		}

		public Double getStrongblockingareacoefficient() {
			return strongblockingareacoefficient;
		}

		public void setStrongblockingareacoefficient(Double strongblockingareacoefficient) {
			this.strongblockingareacoefficient = strongblockingareacoefficient;
		}

		public Double getWeakblockingareacoefficient() {
			return weakblockingareacoefficient;
		}

		public void setWeakblockingareacoefficient(Double weakblockingareacoefficient) {
			this.weakblockingareacoefficient = weakblockingareacoefficient;
		}
}