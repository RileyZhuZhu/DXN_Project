package com.hsfw.pmbasicdata.service;

import com.hsfw.dbmodule.entity.deploy.DbHostedrecords;
import com.hsfw.dbmodule.entity.deploy.Deployfile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface DeployfileService {
    /**
     * 增加一个分类
     *@author 徐佩
     *@date 2021/12/20 9:56
     *@param
     *@return java.lang.String
    */
    String addDir(Deployfile deployfile);

    /**
     * 编辑一个分类
     *@author 徐佩
     *@date 2021/12/20 9:56
     *@param
     *@return java.lang.String
     */
    int editDir(Deployfile deployfile);

    /**
     * 是否显示
     *@author 徐佩
     *@date 2021/12/20 10:25
     *@param
     *@return int
    */
    int setNodeIsshow(String guid, Boolean beDir);

    /**
     * 删除目录
     *@author 徐佩
     *@date 2021/12/20 10:44
     *@param
     *@return java.util.List<java.lang.String>
    */
    List<String> deleteDir(String guid, Boolean beDir);
    /**
     * 获取国家信息
     *@author 徐佩
     *@date 2021/12/20 10:44
     *@param
     *@return java.util.List<java.lang.String>
     */
    List<HashMap<String, Object>> getCountryList();
    /**
     * 获取详细信息
     *@author 徐佩
     *@date 2021/12/20 10:44
     *@param
     *@return java.util.List<java.lang.String>
     */
    HashMap<String,Object> getUtilInfoById(String guid, Boolean beDir);

    HashMap<String, Object> getDirEditInfoById(String guid);

    int updateByPrimaryKeySelective(DbHostedrecords record);

    Map<String, Object> getDatagridDataList(String request) throws IOException;
    /**
     * 添加设施
     *@author 徐佩
     *@date 2021/12/21 10:59
     *@param
     *@return java.lang.String
    */
    String insertSelective(DbHostedrecords record);
}
