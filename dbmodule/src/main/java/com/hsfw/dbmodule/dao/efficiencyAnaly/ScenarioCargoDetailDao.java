package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.base.ScenarioCargoDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ScenarioCargoDetailDao {
    /**
     * 新增货物与母舰平台信息
     * @author xp
     * @date 2025/1/11 16:12
     * @param scenarioCargoDetail
     * @return int
     */
    int insertScenarioCargoDetail(ScenarioCargoDetail scenarioCargoDetail);
    /**
     * 根据已分配任务查询货物与母舰平台信息
     * @author xp
     * @date 2025/1/11 15:53
     * @param
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> selectScenarioCargoDetailList(@Param("scenarioId")Integer scenarioId, @Param("side")String side,
                                                           @Param("taskId")String taskId,
                                                           @Param("unitIds")List<String> unitIds);
    /**
     * 删除货物与母舰平台信息
     * @author xp
     * @date 2025/1/11 15:53
     * @param scenarioCargoDetail
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    int deleteScenarioCargoDetail(ScenarioCargoDetail scenarioCargoDetail);
    /**
     * 修改货物与母舰平台信息
     * @author xp
     * @date 2025/1/11 16:12
     * @param scenarioCargoDetail
     * @return int
     */
    int updateScenarioCargoDetail(ScenarioCargoDetail scenarioCargoDetail);
    /**
     * 查询货物与母舰平台数量
     * @author xp
     * @date 2025/1/14 11:52
     * @param scenarioCargoDetail
     * @return int
     */
    int selectScenarioCargoDetailCount(ScenarioCargoDetail scenarioCargoDetail);
}
