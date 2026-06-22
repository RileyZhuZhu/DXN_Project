package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.InitOrderBattle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface InitorderBattleDao {
    Integer insertInitorderBattle(@Param("tableName") String tableName,
                                  @Param("unitId") String unitId,
                                  @Param("unitDbGuid") String unitDbGuid,
                                  @Param("unitType") String unitType,
                                  @Param("subType") String subType,
                                  @Param("unitCategory") String unitCategory,
                                  @Param("unitName") String unitName,
                                  @Param("unitClass") String unitClass,
                                  @Param("unitSide") String unitSide,
                                  @Param("groupId") String groupId,
                                  @Param("groupName") String groupName);

    Integer createInitorderBattle(@Param("tableName") String tableName);

    List<Map<String, Object>> selectInitorderBattle(@Param("tableName") String tableName);

    List<Map<String, Object>> runSqlStatement(@Param("sqlStatement") String sqlStatement);

    List<Map<String,Object>> selectSideInfo(@Param("experId") Integer experId);

    List<Map<String,Object>>  selectPlatFormInfo(@Param("experId") Integer experId,@Param("side") String Side);

    Integer selectPlatFormCount(InitOrderBattle initOrderBattle);
    /**
     * 查询OODA信息
     *@author 徐佩
     *@date 2022/10/26 16:18
     *@param
     *@return java.lang.String
    */
    Map<String,Object> selectOODAInfo(InitOrderBattle initOrderBattle);
    /**
     * 战损值
     *@author 徐佩
     *@date 2022/10/28 10:18
     *@param
     *@return java.lang.String
     */
    String selectBattleDamageInfo(InitOrderBattle initOrderBattle);

}
