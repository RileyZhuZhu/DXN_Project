package com.hsfw.dbmodule.dao;

import com.hsfw.dbmodule.aop.SqlAnnotation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;

@Mapper
@Repository
public interface ArmyDataDao {
    List<HashMap<String, Object>> getArmyTreeMenuByNodeId(@Param("nodeId") String nodeId);
    List<HashMap<String, Object>> getArmyDataByNodeId(@Param("nodeGuidStr") String nodeGuidStr,
                                                                    @Param("startNum") int startNum,
                                                                    @Param("pageNum") int pageNum);
    List<String> getChildIdListByParentIdList(@Param("parentGuidStr") String parentGuidStr);
    String getTableNum(@Param("parentGuidStr") String parentGuidStr);
    @SqlAnnotation
    Integer updateArmyTreeNodeName(@Param("nodeId") String nodeId, @Param("name") String name);
    @SqlAnnotation
    Integer updateArmyTreeNodeOrder(@Param("nodeId") String nodeId, @Param("newOrderNum") Integer newOrderNum);
    @SqlAnnotation
    Integer removeArmyTreeNodeByNodeID(@Param("nodeIdList") String nodeIdList);
    @SqlAnnotation
    Integer updateArmyTreeNodeComments(@Param("nodeId") String nodeId, @Param("comments") String comments);
    List<HashMap<String, Object>> getArmyDataByNodeIDAndName(@Param("nodeIdList") String nodeIdList,
                                                                    @Param("name") String name);
    /**
     * @author 邓康欣
     * @date 20210112
     * @description 根据guid集合删除多条编制数据
     * @param guidList 删除的编制数据编号集合
     * @return 删除节点成功与否
     */
    @SqlAnnotation
    Integer removeArmyDataByNodeID(@Param("guidList") List<String> guidList);
}
