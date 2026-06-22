package com.hsfw.pmefficiencyanaly.utils;

import org.springframework.stereotype.Component;

@Component
public class SystemUtils {
    /**
      * 判断操作系统是否是 windows
      *@author xupei
      *@date 2024/1/8 11:56
      *@param
      *@return boolean true：操作系统是windows
      *                false：其他操作系统
    */
    public  boolean isWindows(){
        String osName = getOsName();
        return osName != null && osName.startsWith("Windows");
    }

    /**
     * 判断操作系统是否是 麒麟系统
     *@author xupei
     *@date 2024/1/8 11:56
     *@param
     *@return boolean true：操作系统是kylin
     *                false：其他操作系统
     */
    public  boolean isKylinOS(){
        String osName = getOsName();
        return osName != null && osName.startsWith("Linux");
    }
    /**
      * 获取操作系统名称
      *@author xupei
      *@date 2024/1/8 11:58
      *@param
      *@return os.name 属性值
    */
    public String getOsName(){
        return System.getProperty("os.name");
    }
}
