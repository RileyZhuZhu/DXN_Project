package com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign;


import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.SystemDesignLevel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SystemDesignLevelDao {

    /**
     * 新增水平值
     *@author xupei
     *@date 2023/3/20 11:12
     *@param
     *@return java.lang.Integer
     */
    Integer insertSystemDesignLevel(SystemDesignLevel systemDesignLevel);
    /**
      * 查询水平值
      *@author xupei
      *@date 2023/3/20 19:15
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    String selectSystemDesignLevel(SystemDesignLevel systemDesignLevel);

    /**
      *查询水平值信息
      *@author xupei
      *@date 2023/3/21 10:10
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    String querySystemDesignLevelList(SystemDesignLevel systemDesignLevel);
    /**
      *修改水平值信息
      *@author xupei
      *@date 2023/3/21 10:14
      *@param
      *@return java.lang.Integer
    */
    Integer updateSystemDesignLevel(SystemDesignLevel systemDesignLevel);
    /**
      *
      *@author xupei
      *@date 2023/3/24 10:35
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> selectSystemDesignLevelName(SystemDesignLevel systemDesignLevel);
    /**
      * 删除水平值
      *@author xupei
      *@date 2024/8/22 15:02
      *@param
      *@return java.lang.Integer
    */
    Integer deleteSystemDesignLevelInfo(@Param("paramsId") String paramsId);
    /**
      *
      *@author xupei
      *@date 2024/8/22 15:49
      *@param
      *@return java.lang.String
    */
    String queryLeveIds(@Param("paramsId") String paramsId);

    int deleteSystemDesignLevelById(int id);
}
