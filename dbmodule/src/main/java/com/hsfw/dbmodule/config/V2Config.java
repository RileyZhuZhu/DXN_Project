package com.hsfw.dbmodule.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 读取项目相关配置
 *
 * @author fuce
 */
@Component
@ConfigurationProperties(prefix = "fuce")
public class V2Config
{
    /** 项目名称 */
    private String name;
    /** 版本 */
    private static String toolsVersion;
    /**数据库版本*/
    private static String dbVersion;

    public static void setDbVersion(String dbVersion) {
       V2Config.dbVersion = dbVersion;
    }

    public static String getDbVersion() {

        return dbVersion;
    }

    /** 版权年份 */
    private String copyrightYear;
    /** 上传路径 */
    private static String profile;
    /** 样本文件插入数据库地址 **/
    private static String dbname;
    /** 是否为客户使用===》设置表中自增为200万 **/
    private static Boolean setAutoIncrementColumn;


    public static String getDbname() {
        return dbname;
    }

    public void setDbname(String dbname) {
        this.dbname = dbname;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public static String getToolsVersion()
    {
        return toolsVersion;
    }

    public void setToolsVersion(String toolsVersion)
    {
        this.toolsVersion = toolsVersion;
    }

    public String getCopyrightYear()
    {
        return copyrightYear;
    }

    public void setCopyrightYear(String copyrightYear)
    {
        this.copyrightYear = copyrightYear;
    }

    public static String getProfile()
    {
        return profile;
    }

    public void setProfile(String profile)
    {
       V2Config.profile = profile;
    }

    public static Boolean getSetAutoIncrementColumn() {
        return setAutoIncrementColumn;
    }

    public static void setSetAutoIncrementColumn(Boolean setAutoIncrementColumn) {
       V2Config.setAutoIncrementColumn = setAutoIncrementColumn;
    }
}
