package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemDirectedRelation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SystemDirectedRelationDao {
    /**
     * 新增贝叶斯关系
     *@author 徐佩
     *@date 2022/10/18 16:01
     *@param
     *@return int
    */
    int insert(@Param("estimateSystemId") Integer estimateSystemId,@Param("name") String name,@Param("description") String description,@Param("param") String param);


    /**
     * 修改贝叶斯关系
     *@author 徐佩
     *@date 2022/10/18 16:01
     *@param
     *@return int
     */
    int updateByPrimaryKey(@Param("estimateSystemId") Integer estimateSystemId,@Param("name") String name,@Param("description") String description,@Param("param") String param);
    /**
     * 查询贝叶斯信息
     *@author 徐佩
     *@date 2022/10/18 16:02
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemDirectedRelation>
    */
    SystemDirectedRelation selectByPrimaryKey(SystemDirectedRelation systemDirectedRelation);

    SystemDirectedRelation selectByPrimaryKey1(SystemDirectedRelation systemDirectedRelation);
}