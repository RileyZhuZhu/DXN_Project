package com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign;

import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.SystemDesignParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SystemDesignParamDao {
    /**
      * 新增参数
      *@author xupei
      *@date 2023/3/20 11:12
      *@param
      *@return java.lang.Integer
    */
    Integer insertSystemDesignParam(SystemDesignParam systemDesignParam);
    /**
      *查询参数信息
      *@author xupei
      *@date 2023/3/20 19:08
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> selectSystemDesignParam(@Param("scenarioId") String scenarioId,@Param("paramType") Integer paramType,@Param("ids") List<String> ids);
    /**
      *更新
      *@author xupei
      *@date 2023/3/21 10:06
      *@param
      *@return java.lang.Integer
    */
    Integer updateSystemDesignParam(SystemDesignParam systemDesignParam);
    /**
      * 查询参数
      *@author xupei
      *@date 2023/3/24 10:34
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> selectSystemDesignParamList(SystemDesignParam systemDesignParam);

    /**
      *查询参数
      *@author xupei
      *@date 2023/3/24 10:34
      *@param
      *@return
    */
    List<Map<String,Object>> selectParamAndLevelList(@Param("scenarioId") String scenarioId);
    /**
      *删除参数
      *@author xupei
      *@date 2024/8/22 14:58
      *@param
      *@return java.lang.Integer
    */
    Integer deleteSystemDesignParamByName(SystemDesignParam systemDesignParam);
    /**
      * 查询参数id
      *@author xupei
      *@date 2024/8/22 15:44
      *@param
      *@return java.lang.String
    */
    String selectParamId(SystemDesignParam systemDesignParam);
}
