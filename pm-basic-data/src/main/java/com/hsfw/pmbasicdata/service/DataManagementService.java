package com.hsfw.pmbasicdata.service;

import java.util.Map;

public interface DataManagementService {
    /**
     * 获取数据库连接状态
     *@author 徐佩
     *@date 2022/6/9 16:34
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    Map<String,Object> getDataManagementInfo();
    /**
     * 查询数据库版本
     *@author 徐佩
     *@date 2022/6/9 16:45
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    Map<String,Object> getDbVersion();
    /**
     * 数据库备份
     *@author 徐佩
     *@date 2022/6/10 11:10
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    Map<String,Object> dbBackUp()throws Exception ;
    /**
     * 数据库恢复数据
     *@author 徐佩
     *@date 2022/6/10 11:10
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    Map<String,Object> dbRestore()throws Exception ;
}
