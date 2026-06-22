package com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign;

import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.SystemDesignPlan;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface SystemDesignPlanDao {
    /**
     * 新增方案
     *@author xupei
     *@date 2023/3/20 11:12
     *@param
     *@return java.lang.Integer
     */
    Integer insertSystemDesignPlan(SystemDesignPlan systemDesignPlan);
    /**
      * 查询方案信息
      *@author xupei
      *@date 2023/3/24 15:26
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> selectSystemDesignPlan(SystemDesignPlan systemDesignPlan);
    /**
      * 修改方案信息
      *@author xupei
      *@date 2023/3/27 9:34
      *@param
      *@return java.lang.Integer
    */
    Integer updateSystemDesignPlan(SystemDesignPlan systemDesignPlan);
    /**
      * 删除方案
      *@author xupei
      *@date 2024/10/8 11:19
      *@param
      *@return java.lang.Integer
    */
    Integer deleteSystemDesignPlan(SystemDesignPlan systemDesignPlan);
}
