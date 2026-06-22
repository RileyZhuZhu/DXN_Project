package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperParams;
import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemInteractiveValue;
import com.hsfw.dbmodule.entityext.efficiencyAnaly.SystemParamExt;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SystemExperParamsDao {
    /**
     * 新增数据
     *
     * @return java.lang.Integer
     * @author 徐佩
     * @date 2021/1/4 10:46
     */
    Integer addSystemExperParams(SystemExperParams systemExperParams);

    /**
     * 新增方案参数
     *
     * @param experId
     * @param planId
     * @param paramId
     * @param createUser
     * @return
     * @author Ly
     * @DATE 2020-01-06
     */
    Integer addPlanParam(@Param("experId") String experId, @Param("planId") String planId, @Param("paramId") String paramId, @Param("createUser") String createUser);

    /**
     * 根据实验ID获取实验参数列表
     *
     * @param experId
     * @return
     * @author Ly
     * @DATE 2021-01-06
     */
    List<SystemParamExt> getExperParam(@Param("experId") String experId);

    Integer deleteExperParamByexperId(@Param("experId") String experId);

    List<Map<String,Object>> getExperParamByParamName(@Param("experId") String experId,@Param("paramName") String paramName);

    /**
     * 查询参数
     *@author 徐佩
     *@date 2023/1/3 15:14
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> getExperParamList(@Param("experId") String experId);
}
