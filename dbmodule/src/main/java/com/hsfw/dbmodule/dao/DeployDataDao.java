package com.hsfw.dbmodule.dao;

import com.hsfw.dbmodule.entity.base.IconsetinfoDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;

@Mapper
@Repository
public interface DeployDataDao {
    public List<HashMap<String, Object>> getDeployTreeOfDFMenuByNodeId(@Param("nodeId") String nodeId);
    public List<HashMap<String, Object>> getDeployTreeOfHRMenuByNodeId(@Param("nodeId") String nodeId);
    public List<HashMap<String, Object>> getDirDataByNodeId(@Param("nodeId") String nodeId);
    public List<HashMap<String, Object>> getFileDataByNodeId(@Param("nodeId") String nodeId);
    public List<String> getChildDirIdListByParentIdList(@Param("parentGuidStr") String parentGuidStr);
    public List<HashMap<String, Object>> getFileDataByParentId(@Param("parentGuidStr") String parentGuidStr,
                                                                    @Param("startNum") int startNum,
                                                                    @Param("pageNum") int pageNum);
    public String getFileCount(@Param("parentGuidStr") String parentGuidStr);
    IconsetinfoDO getIconImage(@Param("tableName") String tableName, @Param("guid") String guid);
    Integer getIconImage1(@Param("tableName") String tableName, @Param("guid") String guid);
}
