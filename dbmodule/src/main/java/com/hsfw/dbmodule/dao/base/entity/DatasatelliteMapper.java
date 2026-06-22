package com.hsfw.dbmodule.dao.base.entity;


import com.hsfw.dbmodule.entity.base.entitymodel.Datasatellite;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 
 * 
 * @author fuce
 * @email
 * @date 2019-07-23 19:12:28
 */
public interface DatasatelliteMapper {

    Datasatellite selectByPrimaryKey(String id);

    Map<String,Object> selectByGuid(String id);

    List<Map<String,Object>> selectDatasatelliteByParentDirId(@Param("parentId") Integer parentId, @Param("name") String name);

    Map<String,Object> getDatasatelliteByParentDirId(@Param("parentId") Integer parentId,@Param("name") String name);
    List<Map<String,Object>> selectDataSatelliteInfo1();
    List<Map<String,Object>> selectOperatorCountry();
    List<Map<String,Object>> selectTypeInfo(String operatorCountry);
    List<Map<String,Object>> selectNameInfo(@Param("operatorCountry") String operatorCountry, @Param("type") String type);
    List<Map<String,Object>> selectdatasatelliteorbitsInfo(String guid);

}