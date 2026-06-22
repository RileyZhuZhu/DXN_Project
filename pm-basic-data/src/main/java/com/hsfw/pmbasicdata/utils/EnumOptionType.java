package com.hsfw.pmbasicdata.utils;

public enum EnumOptionType {
    SCENARIORUNTIME("runtime", "scenarioruntime","RunTimeID"),//持续时间
    SCENARIOSCALE("scale", "scenarioscale","ScenScaleID"),//想定规模
    SCENARIOYEAR("year", "scenarioyear","ScenYearID"),//想定年代
    SCENARIOWARTYPE("wartype", "scenariowartype","WarTypeID"),//作战样式
    SCENARIOSOURCE("scenariosource", "scenariosource","ScenSourceID"),//想定来源
    // 文件来源
    FILESOURCE("source","file_source","source"),
    FILECATEGORY("category", "file_category", "category");

    /**
     * 返回状态码
     */
    private String statusCode;
    /**
     * 返回状态信息
     */
    private String statusMsg;
    /**
     * 分类类别信息
     */
    private String statusType;

    EnumOptionType(String statusCode, String statusMsg,String statusType) {
        this.statusCode = statusCode;
        this.statusMsg = statusMsg;
        this.statusType = statusType;
    }

    /**
     * @return the statusCode
     */
    public String getStatusCode() {
        return statusCode;
    }

    /**
     * @return the statusMsg
     */
    public String getStatusMsg() {
        return statusMsg;
    }

    /**
     * @return the statusType
     */
    public String getStatusType() {
        return statusType;
    }

    public void setStatusType(String statusType) {
        this.statusType = statusType;
    }

    public void setStatusMsg(String statusMsg) {
        this.statusMsg = statusMsg;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }
}
