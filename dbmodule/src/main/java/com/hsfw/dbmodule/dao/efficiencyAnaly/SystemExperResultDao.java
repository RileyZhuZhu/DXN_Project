package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.dto.efficiencyAnaly.ResultParamDto;
import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface SystemExperResultDao {
    /**
     * 新增实验结果表
     *
     * @param
     * @return java.lang.Integer
     * @author 徐佩
     * @date 2021/1/4 14:27
     */
    Integer addSystemExperResult(SystemExperResult systemExperResult);

    Integer deleteExperResultByExperId(@Param("experId") String experId);

    List<SystemExperResult> selectSystemExperResultByIds(@Param("ids") List<String> ids);

    /**
     * 根据参数列表查询方案结果列表
     *
     * @param resultParamDto
     * @return
     * @author Ly
     * @DATE 2021-01-05
     */
    List<SystemExperResult> selectExperResultByParams(ResultParamDto resultParamDto);

    /**
     * 根据参数列表查询方案结果总数
     *
     * @param resultParamDto
     * @return
     * @author Ly
     * @DATE 2021-01-05
     */
    Integer selectExperResultCountByParams(ResultParamDto resultParamDto);

    /**
     * 根据实验参数查询方案总数
     * @author Ly
     * @DATE 2021-03-24
     * @param resultParamDto
     * @return
     */
    Map<String,Object> selectExperPlanCountByParams(ResultParamDto resultParamDto);
    /**
     * 查询上传结果
     *@author 徐佩
     *@date 2021/6/3 15:43
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperResult>
    */
    List<Map<String,Object>> selectSystemExperResultInfo(SystemExperResult systemExperResult);
    /**
     * 修改上传结果
     *@author 徐佩
     *@date 2021/6/3 15:43
     *@param
     *@return java.lang.Integer
    */
    Integer updateSystemExperResult(SystemExperResult systemExperResult);

    Integer getResultCountByStatus(@Param("experId") Integer experId);

    int selectPlanNumber(ResultParamDto resultParamDto);

    int selectRunsNumber(ResultParamDto resultParamDto);
    /**
     * 查询实验运行次数、样本总数、方案数
     *@author xupei
     *@date 2024/1/24 9:27
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String,Object> selectExperPlanCountByExperId(ResultParamDto resultParamDto);
}
