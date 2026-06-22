package com.hsfw.pmbasicdata.service;

import com.hsfw.dbmodule.dto.armyUnits.BattleFrameArmDto;
import com.hsfw.dbmodule.dto.armyUnits.EntityDataDto;
import com.hsfw.dbmodule.entity.armyUnits.BattleFrameArm;
import com.hsfw.dbmodule.entity.armyUnits.BattleFrameDir;

import java.util.List;
import java.util.Map;

public interface ArmyUnitsService {
    /**
     * 获取目录节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    List<BattleFrameDir> getArmyTreeMenu(BattleFrameDir battleFrameDir);

    /**
     * 获取编制数据
     *
     * @param battleFrameArmDto
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    Map<String, Object> getArmyData(BattleFrameArmDto battleFrameArmDto);

    /**
     * 新增编制目录节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    boolean insertArmyTreeNode(BattleFrameDir battleFrameDir);

    /**
     * 更新编制目录节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    boolean updateArmyTreeNode(BattleFrameDir battleFrameDir);

    /**
     * @author 邓康欣
     * @date 20210125
     * @description 左侧树修改节点排序，上/下移
     * @param guid 选中的节点编号
     * @param parentGUID 选中节点的父节点编号
     * @param moveSignal 操作信号值，1代表上移，-1代表下移
     * @return 修改节点排序成功与否
     */
    Boolean updateTreeNodeOrder(String guid, String parentGUID, Integer moveSignal) throws Exception;
    /**
     * 删除编制目录节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    boolean deleteArmyTreeNode(BattleFrameDir battleFrameDir);

    /**
     * 新增部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    boolean insertArmyData(BattleFrameArm battleFrameArm);

    /**
     * 更新部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    boolean updateArmyData(BattleFrameArm battleFrameArm);

    /**
     * 删除部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    boolean deleteArmyData(BattleFrameArm battleFrameArm);

    /**
     * 查询六大实体数据列表
     *
     * @param entityDataDto
     * @return
     * @author Ly
     * @DATE 2021-1-13
     */
    Map<String, Object> getEntityData(EntityDataDto entityDataDto);

    /**
     * 部队编制详情
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-15
     */
    Map<String, Object> getArmyDetailData(BattleFrameDir battleFrameDir);
}
