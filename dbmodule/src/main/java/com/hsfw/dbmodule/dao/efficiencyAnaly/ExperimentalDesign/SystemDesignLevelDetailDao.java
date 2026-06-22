package com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign;

import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.SystemDesignLevelDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SystemDesignLevelDetailDao {
    /**
     * 新增水平值详情
     *@author xupei
     *@date 2023/3/20 11:12
     *@param
     *@return java.lang.Integer
     */
    Integer insertSystemDesignLevelDetail(SystemDesignLevelDetail systemDesignLevelDetail);
    /**
      *查询水平值详情
      *@author xupei
      *@date 2023/3/20 19:17
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> selectSystemDesignLevelDetail(@Param("paramId") String paramId,@Param("levelIds") List<String> levelIds);
    /**
     *查询水平值详情
     *@author xupei
     *@date 2023/3/20 19:17
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> selectSystemDesignLevelDetail1(@Param("paramId") String paramId);
    /**
      *修改水平值详情
      *@author xupei
      *@date 2023/3/21 10:18
      *@param
      *@return java.lang.Integer
    */
    Integer updateSystemDesignLevelDetail(SystemDesignLevelDetail systemDesignLevelDetail);
    /**
      * 删除水平值
      *@author xupei
      *@date 2024/8/22 15:04
      *@param
      *@return java.lang.Integer
    */
    Integer delteSystemDesignLevelDetail(@Param("paramId") String paramId);
}
