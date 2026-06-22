package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.dto.efficiencyAnaly.EstimateResultParamDto;
import com.hsfw.dbmodule.entity.efficiencyAnaly.EstimateSystem;
import com.hsfw.dbmodule.entity.efficiencyAnaly.EstimateSystemResult;
import com.hsfw.dbmodule.entity.efficiencyAnaly.EstimateSystemSet;
import com.hsfw.dbmodule.entityext.efficiencyAnaly.EstimateSystemExt;
import com.hsfw.dbmodule.entityext.efficiencyAnaly.EstimateSystemResultExt;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
public interface EstimateSystemDao {
    /**
     * 新增评估体系
     *
     * @param estimateSystem
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    int insertEstimateSystem(EstimateSystem estimateSystem);

    /**
     * 更新评估体系
     *
     * @param estimateSystem
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    int updateEstimateSystem(EstimateSystem estimateSystem);

    /**
     * 插入评估体系结果
     *
     * @param estimateSystemResult
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    int insertEstimateSystemResult(EstimateSystemResult estimateSystemResult);

    /**
     * 获取评估体系结果列表
     *
     * @param estimateSystemResult
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    List<EstimateSystemResult> getEstimateSystemResult(EstimateSystemResult estimateSystemResult);

    /**
     * 更新评估体系结果
     *
     * @param id
     * @param score
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    int updateEstimateSystemResult(@Param("id") Integer id, @Param("score") BigDecimal score);
    /**
     * 删除计算结果
     *@author 徐佩
     *@date 2023/1/13 11:38
     *@param
     *@return int
    */
    int deleteEstimateSystemResult(EstimateSystem estimateSystem);

    /**
     * 根据参数筛选结果
     *
     * @param estimateResultParamDto
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    List<EstimateSystemResultExt> selectExperResultByParams(EstimateResultParamDto estimateResultParamDto);

    /**
     * 根据参数查询评估体系统计结果
     *
     * @param estimateResultParamDto
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    Map<String, Object> selectExperResultByParamsCount(EstimateResultParamDto estimateResultParamDto);

    /**
     * 查询评估体系列表
     *
     * @return
     * @date 2021-04-27
     * @author Ly
     */
    List<EstimateSystemExt> getEstimateSystem();

    /**
     * 删除评估体系
     *
     * @param id
     * @return
     * @author Ly
     * @date 2021-04-17
     */
    Integer deleteEstimateSystem(@Param("id") Integer id);

    /**
     * 新增评估体系区间
     *
     * @param estimateSystemSet
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    Integer insertEstimateSystemSet(EstimateSystemSet estimateSystemSet);

    /**
     * 更新评估体系区间
     *
     * @param estimateSystemSet
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    Integer updateEstimateSystemSet(EstimateSystemSet estimateSystemSet);

    /**
     * 获取评估体系区间列表
     *
     * @param estimateSystemSet
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    List<EstimateSystemSet> getEstimateSystemSet(EstimateSystemSet estimateSystemSet);

    /**
     * 删除评估区间
     *
     * @param estimateSystemSet
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    Integer deleteEstimateSystemSet(EstimateSystemSet estimateSystemSet);

    /**
     * 查询运行次数
     *@author 徐佩
     *@date 2022/10/24 19:01
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    Map<String,Object> selectEstimateSystemResultInfo(EstimateSystemResult estimateSystemResult);
    /**
     * 根据实验和参数查询
     *@author 徐佩
     *@date 2022/12/29 15:58
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> selectResultParamList(@Param("experId")String experId);
    /**
     * 根据实验和参数查询
     *@author 徐佩
     *@date 2022/12/29 15:58
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    Map<String,Object> selectResultParamList1(@Param("experId")String experId,@Param("paramValue")String paramValue);

    /**
     * 查询参数均值
     *@author 徐佩
     *@date 2022/12/29 15:58
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    Map<String,Object> selectParamScoreList (@Param("experId")String experId,@Param("templateLineId")String templateLineId,@Param("estimateSystemId")String estimateSystemId,@Param("planId")List<String> planId);

    /**
     * 根据参数查询方案
     *@author 徐佩
     *@date 2022/12/30 11:01
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    Map<String,Object> selectPlanIdByParam(@Param("experId")String experId,@Param("paramValue1")String paramValue1,@Param("paramValue2")String paramValue2);

    /**
     * 仿真结果查询
     *@author 徐佩
     *@date 2023/1/30 11:18
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entityext.efficiencyAnaly.EstimateSystemResultExt>
     */
    List<EstimateSystemResultExt> selectSensitiveAnalysisResultByParams(EstimateResultParamDto estimateResultParamDto);
    /**
      * 查询方案列表信息
      *@author xupei
      *@date 2024/2/21 10:33
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> selectPlanListByexperId(@Param("experId") Integer experId,@Param("paramIds") String paramIds);
}
