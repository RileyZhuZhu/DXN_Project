package com.hsfw.dbmodule.dao.armyUnits;

import com.hsfw.dbmodule.dto.armyUnits.BattleFrameArmDto;
import com.hsfw.dbmodule.dto.armyUnits.EntityDataDto;
import com.hsfw.dbmodule.entity.armyUnits.BattleFrameArm;
import com.hsfw.dbmodule.entity.armyUnits.BattleFrameDir;
import com.hsfw.dbmodule.entity.armyUnits.EntityData;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface ArmyUnitsDao {
    /**
     * 查询部队编制目录树
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    List<BattleFrameDir> getArmyTreeMenu(BattleFrameDir battleFrameDir);

    /**
     * 根据父ID查询子ID
     *
     * @param guidList
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    List<String> getChildIdListByIdList(@Param("guidList") List<String> guidList);

    /**
     * 更新部队编制目录树节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    Integer updateArmyTreeNode(BattleFrameDir battleFrameDir);

    /**
     * @author 邓康欣
     * @date 20200125
     * @description 左侧树修改节点排序，上/下移
     * @param guid 选中的节点编号
     * @param newOrderNum 新的排序值
     * @param changeGUID 被交换的那个节点编号
     * @param oldOrderNum 被交换的节点排序值
     * @return 修改节点排序的影响行数
     */
    Integer updateTreeNodeOrder(@Param("guid") String guid,
                                @Param("newOrderNum") Integer newOrderNum,
                                @Param("changeGUID") String changeGUID,
                                @Param("oldOrderNum") Integer oldOrderNum,
                                @Param("userId") String userId);
    /**
     * 新增目录树节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    Integer insertArmyTreeNode(BattleFrameDir battleFrameDir);

    /**
     * 删除部队编制目录树节点
     *
     * @param idList
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    Integer deleteArmyTreeNode(@Param("idList") List<String> idList,@Param("userId") String userId);

    /**
     * 查询部队编制数据
     *
     * @param battleFrameArmDto
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    List<BattleFrameArm> getArmyData(BattleFrameArmDto battleFrameArmDto);

    /**
     * 获取部队编制数量
     *
     * @param battleFrameArmDto
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    Integer getArmyDataCount(BattleFrameArmDto battleFrameArmDto);

    /**
     * 新增部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    Integer insertArmyData(BattleFrameArm battleFrameArm);

    /**
     * 更新部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    Integer updateArmyData(BattleFrameArm battleFrameArm);

    /**
     * 删除部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    Integer deleteArmyData(BattleFrameArm battleFrameArm);

    /**
     * 获取部队编制数据，新增修改判断重复使用
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    List<BattleFrameArm> getArmyDataById(BattleFrameArm battleFrameArm);

    /**
     * 查询六大实体列表数据
     *
     * @param entityDataDto
     * @return
     * @author Ly
     * @DATE 2021-01-13
     */
    List<EntityData> getEntityData(EntityDataDto entityDataDto);

    /**
     * 查询六大实体总数
     *
     * @param entityDataDto
     * @return
     * @author Ly
     * @DATE 2021-01-13
     */
    Integer getEntityDataCount(EntityDataDto entityDataDto);

    /**
     * 统计包含的所有装备和设置种类
     *
     * @param parentGUIDList
     * @return
     * @author Ly
     * @DATE 2021-01-15
     */
    Integer getArmyTypeNum(@Param("parentGUIDList") List<String> parentGUIDList);

    /**
     * 统计包含所有的装备和设施个数
     *
     * @param parentGUIDList
     * @return
     * @author Ly
     * @DATE 2021-01-15
     */
    Integer getArmyEquipSum(@Param("parentGUIDList") List<String> parentGUIDList);
    /**
     * @author 邓康欣
     * @date 20210121
     * @description 获取父节点下最大orderNum值
     * @param parentGUID 父节点GUID
     * @return 父节点下最大orderNum值
     */
    Integer selectMaxOrderNumByParentGUID(@Param("parentGUID") String parentGUID);

    BattleFrameDir selectByPrimaryKey(Integer id);
}
