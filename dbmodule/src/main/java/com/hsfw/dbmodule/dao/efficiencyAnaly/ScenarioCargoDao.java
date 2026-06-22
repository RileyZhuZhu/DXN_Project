package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.base.ScenarioCargo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface ScenarioCargoDao {
    /**
     * 新增货物信息
     * @author xp
     * @date 2025/1/11 16:12
     * @param scenarioCargo
     * @return int
     */
    int insertScenarioCargo(ScenarioCargo scenarioCargo);
    /**
     * 根据已分配任务查询货物信息
     * @author xp
     * @date 2025/1/11 15:53
     * @param scenarioCargo
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> selectScenarioCargoList(ScenarioCargo scenarioCargo);
    /**
     * 删除货物信息
     * @author xp
     * @date 2025/1/11 15:53
     * @param scenarioCargo
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    int deleteScenarioCargo(ScenarioCargo scenarioCargo);
    /**
     * 修改货物信息
     * @author xp
     * @date 2025/1/11 16:12
     * @param scenarioCargo
     * @return int
     */
    int updateScenarioCargo(ScenarioCargo scenarioCargo);
    /**
     * 查询货物是否存在
     * @author xp
     * @date 2025/1/13 15:50
     * @param scenarioCargo
     * @return int
     */
    int selectScenarioCargoCount(ScenarioCargo scenarioCargo);
}
