package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperimentExperDis;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ExperimentDisDao {

    /**
     * 求已连接的机器最大允许次数之和及 现在允许次数
     *
     * @return
     * @author Ly
     * @DATE 2020-11-27
     */
    Map<String, Object> selectSystemRuns();

    /**
     * 求待分配数量
     *
     * @param idList
     * @return
     * @author Ly
     * @DATE 2020-11-27
     */
    Integer selectNeedDis(@Param("idList") List<String> idList);

    /**
     * 有效的机器列表
     *
     * @return
     * @author Ly
     * @DATE 2020-11-27
     */
    List<Map<String, Object>> selectEnableMachine();

    /**
     * 根据实验Id更新单方案运行次数
     *
     * @param runs
     * @param experId
     * @return
     * @author Ly
     * @DATE 2020-11-27
     */
    Integer updateExperById(@Param("runs") String runs, @Param("experId") String experId,@Param("status") String status);

    /**
     * 根据实验ID查询方案
     *
     * @param experId
     * @return
     * @author Ly
     * @DATE 2020-11-27
     */
    List<Map<String, Object>> getInitDisData(@Param("experId") String experId);

    /**
     * 根据实验单方案运行次数初始化分配数据
     *
     * @param experId
     * @param experPlanId
     * @param experName
     * @param planId
     * @param runSeqNo
     * @param createUser
     * @return
     * @author Ly
     * @DATE 2020-11-27
     */
   /* Integer insertExperDis(@Param("experId") String experId, @Param("experPlanId") String experPlanId, @Param("experName") String experName, @Param("planId") String planId,
                           @Param("runSeqNo") String runSeqNo,
                           @Param("createUser") String createUser);*/
    Integer insertExperDis(List<SystemExperimentExperDis> disList);
    /**
     * 根据实验ID查询分配表是否已启动仿真
     *
     * @param experId
     * @return
     * @author Ly
     * @DATE 2020-11-27
     */
    Integer getSendDisCount(@Param("experId") String experId);

    /**
     * 根据实验ID查询分配列表
     *
     * @param experId
     * @return
     * @author Ly
     * @DATE 2020-11-27
     */
    List<Map<String, Object>> selectExperDisByexperId(@Param("experId") String experId);

    /**
     * 根据实验ID删除分配
     *
     * @param experId
     * @return
     */
    Integer deleteExperDisByexperId(@Param("experId") String experId);

    /**
     * 根据分配ID更新分配机器，状态
     *
     * @param machineName
     * @param status
     * @param disId
     * @return
     * @author Ly
     * @DATE 2020-11-27
     */
    Integer updateExperDis(@Param("machineName") String machineName, @Param("status") String status,@Param("startFlag")String startFlag, @Param("disId") String disId);


    /**
     * 根据实验ID查询实验是否未发送
     * @author Ly
     * @DATE 2020-12-01
     * @param experId
     * @return
     */
    Integer getIsNoSendById(@Param("experId") String experId);

    /**
     * 查询仿真数据
     * @author Ly
     * @DATE 2020-12-03
     * @param experId
     * @param createUser
     * @param startFlag
     * @param status
     * @return
     */
    List<Map<String,Object>> selectDis(@Param("experId")String experId,@Param("createUser") String createUser,@Param("startFlag") String startFlag,@Param("status") String status,@Param("id")String id);
    /**
     * 查询取消仿真数据
     * @author Ly
     * @DATE 2020-12-03
     * @param experId
     * @param createUser
     * @param startFlag
     * @param status
     * @return
     */
    List<Map<String,Object>> selectDisStatus(@Param("experId")String experId,@Param("createUser") String createUser,@Param("startFlag") String startFlag,@Param("status") String status);
    /**
     * 按实验ID查询实验状态
     * @param experId
     * @return
     */
    Map<String,Object> selectExperStatuById(@Param("experId")String experId);

    /**
     * 按实验ID删除实验
     * @author Ly
     * @DATE 2020-12-10
     * @param experId
     * @return
     */
    Integer deleteExperById(@Param("experId")String experId);

    /**
     * 按实验ID删除方案数据
     * @author Ly
     * @DATE 2020-12-10
     * @param experId
     * @return
     */
    Integer deletePlanByExperId(@Param("experId")String experId);

    /**
     * 按实验ID查询未完成的仿真次数
     * @author Ly
     * @DATE 2020-12-10
     * @param experId
     * @return
     */
    Integer getUnCompleteCount(@Param("experId")String experId);
    /**
     * 查询下发任务id并拼接,{1,2}
     *@author xupei
     *@date 2024/3/14 10:33
     *@param
     *@return java.lang.String
     */
    String selectDisId(@Param("experId")String experId,@Param("createUser") String createUser,@Param("startFlag") String startFlag,@Param("status") String status);
    /**
     *根据ID删除分配
     *@author xupei
     *@date 2024/3/13 17:53
     *@param
     *@return int
     */
    int deleteExperDisById(@Param("id") int id);
}
