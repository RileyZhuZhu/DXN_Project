package com.hsfw.dbmodule.dao.wqzf;

import com.hsfw.dbmodule.dto.wqzf.EnergyDirectedScenarioQueryDto;
import com.hsfw.dbmodule.entity.wqzf.EnergyDirectedScenario;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Map;

/**
 * @title 定向能作战场景数据访问层接口
 * @description 定义对定向能作战场景的数据库操作方法
 * @author huangyy
 * @date 2025年12月12日
 * @version 1.0
 */
@Mapper
@Repository
public interface EnergyDirectedScenarioDao {

    /**
     * @title 查询所有定向场景
     * @description 获取所有非删除状态的定向场景列表
     * @param queryDto 查询参数
     * @return 定向场景列表
     */
    List<EnergyDirectedScenario> queryAll(EnergyDirectedScenarioQueryDto queryDto);

    /**
     * @title 查询所有定向场景数量
     * @description 获取所有非删除状态的定向场景数量
     * @param queryDto 查询参数
     * @return 定向场景数量
     */
    Integer queryAllCount(EnergyDirectedScenarioQueryDto queryDto);

    /**
     * @title 添加定向场景
     * @description 添加新的定向场景
     * @param scenario 定向场景实体类
     * @return 添加结果
     */
    int addDirectedScenario(EnergyDirectedScenario scenario);
    
    /**
     * @title 根据ID查询场景
     * @description 根据主键ID查询定向场景信息
     * @param id 主键ID
     * @return 定向场景实体类
     */
    EnergyDirectedScenario getById(Integer id);
    
    /**
     * @title 查询所有场景
     * @description 查询所有未删除的定向场景信息
     * @return 定向场景列表
     */
    List<EnergyDirectedScenario> getAllScenarios();
    
    /**
     * @title 更新场景
     * @description 更新定向场景信息
     * @param scenario 定向场景实体类
     * @return 更新结果
     */
    int updateScenario(EnergyDirectedScenario scenario);
    
    /**
     * @title 删除场景
     * @description 根据ID软删除定向场景
     * @param id 主键ID
     * @return 删除结果
     */
    int deleteScenario(Integer id);
    
    /**
     * @title 分页查询场景
     * @description 根据条件分页查询定向场景信息
     * @param params 查询参数
     * @return 定向场景列表
     */
    List<EnergyDirectedScenario> getScenariosByPage(Map<String, Object> params);
    
    /**
     * @title 统计场景数量
     * @description 根据条件统计定向场景数量
     * @param params 查询参数
     * @return 场景数量
     */
    int countScenarios(Map<String, Object> params);

    /**
     * 批量删除定向能武器场景
     * @param ids 需要删除的id
     * @param userId 只能删除自己的（admin除外 admin传null）
     * @return 删除的数量
     */
    int batchDelByIds(@Param("ids") List<Integer> ids,@Param("scenario") EnergyDirectedScenario scenario);
}
