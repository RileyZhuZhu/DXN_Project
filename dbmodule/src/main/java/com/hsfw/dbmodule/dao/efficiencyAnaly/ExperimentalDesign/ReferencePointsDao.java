package com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign;


import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.RPoint;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ReferencePointsDao {

    /**
     * 新增参考点
     *@author xupei
     *@date 2023/3/20 11:12
     *@param
     *@return java.lang.Integer
     */
    Integer insertReferencePoints(RPoint rPoint);
    /**
      * 查询参考点
      *@author xupei
      *@date 2024/9/21 10:41
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> queryReferencePoints(@Param("scenarioId")Integer scenarioId,@Param("side") String side,@Param("areaGuid") String areaGuid,@Param("guids")List<String> guids);
}