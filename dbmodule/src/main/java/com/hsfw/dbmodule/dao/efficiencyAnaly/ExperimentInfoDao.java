package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperimentExperInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface ExperimentInfoDao {

    /**
     *新增实验列表信息
     *@author 徐佩
     *@date 2020/11/25 15:11
     *@return java.lang.Integer
    */
    Integer addSystemExperimentInfo(SystemExperimentExperInfo systemExperimentExperInfo);

    /**
     *新增方案信息
     *@author 徐佩
     *@date 2020/12/3 14:17
     *@param experId 实验id
     *@param planId 方案id
     *@param createUser 创建人
     *@return java.lang.Integer
    */
    Integer addsystemExperimentPlanInfo(@Param("experId") String experId, @Param("planId") String planId,@Param("createUser") String createUser);
    /**
     * 查询实验id
     *@author 徐佩
     *@date 2020/12/3 14:24
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    Map<String,Object> selectSystemExperimentInfo(@Param("experName") String experName,@Param("id") String id);
    /**
     * 查询实验id
     *@author 徐佩
     *@date 2020/12/3 14:24
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    List<Map<String,Object>> getSystemExperimentInfo(SystemExperimentExperInfo systemExperimentExperInfo);
    /**
     *修改数据项目列表中想定名称
     *@author 徐佩
     *@date 2021/8/13 10:27
     *@param
     *@return java.lang.Integer
    */
    Integer updateSystemExperimentInfo(SystemExperimentExperInfo systemExperimentExperInfo);
    /**
     * 查询实验信息
     *@author 徐佩
     *@date 2020/12/3 14:24
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    List<Map<String,Object>> getSystemExperimentInfo1(SystemExperimentExperInfo systemExperimentExperInfo);
}
