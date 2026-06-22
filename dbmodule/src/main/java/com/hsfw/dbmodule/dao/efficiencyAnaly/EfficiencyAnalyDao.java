package com.hsfw.dbmodule.dao.efficiencyAnaly;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface EfficiencyAnalyDao {
    /**
     *查询消息信息
     *@author 徐佩
     *@date 2020/11/24 15:36
     *@param
     *@return
    */
    List<Map<String,Object>> selectExperimentLogInfo();

    /**
     * 新增消息
     *@author 徐佩
     *@date 2020/11/24 15:38
     *@param ip 计算机ip
     *@param desc 信息描述
     *@param createUser 创建人
     *@return
    */
    Integer addExperimentLogInfo(@Param("ip") String ip,@Param("record") String record,@Param("createUser") String createUser);

    /**
     * 清空消息
     *@author 徐佩
     *@date 2020/11/25 14:16
     *@param
     *@return
    */
    Integer delExperimentLogInfo();

    /**
     * 新增机器列表
     * @author Ly
     * @Date 2020-11-25
     * @param machineName
     * @param ip
     * @param statusCode
     * @param cpuUseRate
     * @param memorySurplis
     * @param simulationSchedule
     * @param maxRuns
     * @param nowRuns
     * @param createUser
     * @param updateUser
     * @return
     */
    Integer addExperimentMachine(@Param("machineName") String machineName,@Param("ip") String ip,@Param("statusCode") String statusCode,
                                 @Param("cpuUseRate") String cpuUseRate,@Param("memorySurplis") String memorySurplis,@Param("simulationSchedule") String simulationSchedule,
                                 @Param("maxRuns") String maxRuns,@Param("nowRuns") String nowRuns,@Param("createUser") String createUser,
                                 @Param("updateUser") String updateUser,@Param("runningNum") int runningNum,@Param("preparingNum") int preparingNum);


    /**
     * 根据机器名查询是否存在
     * @author Ly
     * @Date 2020-11-25
     * @param machineName
     * @return
     */
    List<Map<String,Object>> selectMachineStatus(@Param("machineName") String machineName);

    /**
     * 根据机器名更新
     * @auhtor Ly
     * @Date 2020-11-25
     * @param machineName
     * @param ip
     * @param statusCode
     * @param cpuUseRate
     * @param memorySurplis
     * @param simulationSchedule
     * @param maxRuns
     * @param nowRuns
     * @param updateUser
     * @return
     */
    Integer updateExperimentMachine(@Param("machineName") String machineName,@Param("ip") String ip,@Param("statusCode") String statusCode,
                                    @Param("cpuUseRate") String cpuUseRate,@Param("memorySurplis") String memorySurplis,@Param("simulationSchedule") String simulationSchedule,
                                    @Param("maxRuns") String maxRuns,@Param("nowRuns") String nowRuns,@Param("updateUser") String updateUser,
                                    @Param("runningNum") int runningNum,@Param("preparingNum") int preparingNum);

    /**
     * @author Ly
     * @Date 2020-11-26
     * 查询机器列表
     * @return
     */
    List<Map<String,Object>> selectExperimentMachineList(@Param("startPage") Integer startPage,@Param("pageSize") Integer pageNum);

    /**
     * @author Ly
     * @DATE 2020-11-27
     * 获取机器总数
     * @return
     */
    Integer getExperimentMachineNum();

    Map<String,Object> selectExperimentById(@Param("id")String id);

    /**
     *清除机器
     *@author xupei
     *@date 2023/12/8 9:24
     *@param
     *@return int
     */
    int deleteExperimentMachine(@Param("ids")List<String> ids);
    /**
     *修改磁盘预警值
     *@author xupei
     *@date 2023/12/12 10:26
     *@param
     *@return java.lang.Integer
     */
    Integer updateDiskAlert(@Param("diskAlert") String diskAlert,@Param("updateUser") String updateUser);
    /**
     * 更新机器信息
     *@author xupei
     *@date 2023/12/14 11:30
     *@param
     *@return int
     */
    void updateMachineStatus();
}
