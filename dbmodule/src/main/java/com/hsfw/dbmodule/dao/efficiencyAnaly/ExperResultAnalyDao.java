package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperResult;
import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ExperResultAnalyDao {

    List<SystemExperResult> selectExperResultByExperId(@Param("experId") String experId, @Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer deleteWeaponFiredByExperId(@Param("experId") String experId, @Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertWeaponFired(List<WeaponFired> weaponFiredList);

    Integer deleteEngagementCycleByExperId(@Param("experId") String experId, @Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertEngagementCycle(List<EngagementCycle> engagementCycleList);

    Integer deleteDetectingStatusByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertDetectingStatus(List<DetectingStatus> detectingStatusList);

    Integer deleteSensorDetectionAttemptByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertSensorDetectionAttempt(List<SensorDetectionAttempt> sensorDetectionAttemptList);

    Integer deleteContactDetectionRecordsAndSenseReportByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertContactDetectionRecordsAndSenseReport(List<ContactDetectionRecordsAndSenseReport> contactDetectionRecordsAndSenseReportList);

    Integer deleteContactPositionsByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertContactPositions(List<ContactPositions> contactPositionsList);


    Integer deleteUnitLoadoutWeaponsByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertUnitLoadoutWeapons(List<UnitLoadoutWeapons> unitLoadoutWeaponsList);


    Integer deleteUnitMountWeaponsByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertUnitMountWeapons(List<UnitMountWeapons> unitMountWeaponsList);


    Integer deleteWeaponEndgameByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertWeaponEndgame(List<WeaponEndgame> weaponEndgameList);


    Integer deleteInitOrderBattleByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertInitOrderBattle(List<InitOrderBattle> initOrderBattleList);

    Integer deleteUnitPositionsByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertUnitPositions(List<UnitPositions> unitPositionsList);

    Integer deleteUnitSensorsByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertUnitSensors(List<UnitSensors> unitSensorsList);

    Integer deleteFuelConsumedByExperId(@Param("experId") String experId, @Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertFuelConsumed(List<FuelConsumed> fuelConsumedList);

    Integer deleteSidesPointsByExperId(@Param("experId") String experId, @Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertSidesPoints(List<SidesPoints> sidesPointsList);

    Integer deleteFuelTransferByExperId(@Param("experId") String experId, @Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertFuelTransfer(List<FuelTransfer> fuelTransferList);

    Integer deleteInFoeAreaByExperId(@Param("experId") String experId, @Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertInFoeArea(List<InFoeArea> inFoeAreaList);

    Integer deleteUnitMissionByExperId(@Param("experId") String experId, @Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertUnitMission(List<UnitMission> unitMissionList);

    Integer deleteCommDeviceRadiateOpTypeFeatureByExperId(@Param("experId") String experId, @Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertCommDeviceRadiateOpTypeFeature(List<CommDeviceRadiateOpTypeFeature> commDeviceRadiateOpTypeFeatureList);

    Integer deleteInitRangeAnalysisByExperId(@Param("experId") String experId, @Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertInitRangeAnalysis(List<InitRangeAnalysis> initRangeAnalysisList);

    Integer deleteFinishOrderBattleByExperId(@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertFinishOrderBattle(List<FinishOrderBattle> finishOrderBattleList);

    Integer deleteDecoyTowedByExperId (@Param("experId") String experId,@Param("planId") String planId, @Param("runSeqNo") String runSeqNo);

    Integer insertDecoyTowed(List<DecoyTowed> decoyTowedList);

    Integer insertSensorDetectionAttempt1(SensorDetectionAttempt sensorDetectionAttempt);

    Integer deletePlayTimeByExperId(@Param("experId") String experId);

    Integer insertPlayTime(List<PlayTime> PlayTimeList);
    /**
      * 是否存在表
    */
    int existTable(@Param("tableName") String tableName);
    /**
     * 删除表
     */
    int dropTable(@Param("tableName") String tableName);
    /**
     * 创建表
     */
    int createTable(@Param("tableName") String tableName);
    /**
      *创建索引
      *@author xupei
      *@date 2024/1/30 14:27
      *@param
      *@return int
    */
    int createTableIndex(@Param("tableName") String tableName);
}
