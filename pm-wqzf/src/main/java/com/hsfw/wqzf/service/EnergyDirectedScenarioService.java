package com.hsfw.wqzf.service;

import java.util.List;
import java.util.Map;
import com.hsfw.dbmodule.dto.wqzf.EnergyDirectedScenarioDetailDto;
import com.hsfw.dbmodule.dto.wqzf.EnergyDirectedScenarioQueryDto;
import com.hsfw.dbmodule.vo.wqzf.EnergyDirectedScenarioDetailVo;
import com.hsfw.dbmodule.vo.wqzf.WeaponAndTechnologicalVo;

/**
 * @title 定向场景服务接口
 * @description 定义了对定向场景进行查询和添加操作的方法
 * @author huangyy
 * @date 2026年1月07日
 * @version 1.0
 */
public interface EnergyDirectedScenarioService {
    /**
     * @title 查询所有定向场景
     * @description 获取所有非删除状态的定向场景列表
     * @return 定向场景列表
     */
    Map<String,Object> queryAll(EnergyDirectedScenarioQueryDto queryDto);


    /**
     * @title 添加定向场景详情
     * @description 添加新的定向场景详情
     * @param dto 定向场景详情DTO
     * @return 添加结果
     */
    Map<String,Object> addScenarioDetail(EnergyDirectedScenarioDetailDto dto);



    /**
     * @title 查询定向场景详情
     * @description 根据ID查询定向场景详情
     * @param id 定向场景详情ID
     * @return 定向场景详情VO
     */
    EnergyDirectedScenarioDetailVo queryDetailById(Integer id);

    /**
     * @title 修改定向场景详情
     * @description 修改定向能场景详情
     * @param detailDto 定向场景详情DTO
     * @return 修改数据量
     */
    Map<Integer,Object> updScenarioDetail(EnergyDirectedScenarioDetailDto detailDto);


    /**
     * @title 删除定向场景
     * @description 删除定向能场景
     * @param ids ids集合
     * @return 修改数据量
     */
    Integer batchDelByIds(List<Integer> ids);


    /**
     * 获取武器和技术点下拉
     * @return
     */
    WeaponAndTechnologicalVo getWeaponAndTechnological();

     /**
     * @title 计算适配度
     * @description 计算定向场景的适配度
     * @param dto 定向场景查询DTO
     * @return 适配度结果
     */
    EnergyDirectedScenarioDetailDto calculateAdaptation(EnergyDirectedScenarioDetailDto dto);

}
