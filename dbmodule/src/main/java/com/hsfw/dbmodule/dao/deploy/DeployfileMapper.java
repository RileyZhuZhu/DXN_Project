package com.hsfw.dbmodule.dao.deploy;

import com.hsfw.dbmodule.entity.deploy.DbDeployfileExample;
import com.hsfw.dbmodule.entity.deploy.Deployfile;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * @author fuce
 * @email 
 * @date 2019-08-21 11:27:31
 */
public interface DeployfileMapper {
    Deployfile selectByPrimaryKey(String guid);
    /*2019/8/23 邓康欣 增加节点*/
    int addDir(Deployfile deployfile);

    int updateByPrimaryKeySelective(Deployfile record);

    Integer getDirIsShowValue(String guid);

    List<String> getChildrenCatalogIdsById(String guid);

    int updateDirIsshowValue(@Param("idList") List<String> idList, @Param("value") Integer value,@Param("userId") String userId);

    int deleteByExample(DbDeployfileExample example);

    List<HashMap<String, Object>> getCountryList();
    HashMap<String,Object> getDirInfoById(String guid,String userId);
    HashMap<String, Object> getDirEditInfoById(String guid);
    String getTableName(String type);
    List<HashMap<String, Object>> getDatagridDataList(@Param("fromRecord") Integer fromRecord,@Param("pageSize") Integer pageSize,@Param("tablename") String tablename, @Param("isJX") int isJX, @Param("searchName") String searchName, @Param("countryId") int countryId, @Param("userId") String userId);
    int  getDatagridDataCount(@Param("fromRecord") Integer fromRecord,@Param("pageSize") Integer pageSize,@Param("tablename") String tablename, @Param("isJX") int isJX, @Param("searchName") String searchName, @Param("countryId") int countryId, @Param("userId") String userId);
}