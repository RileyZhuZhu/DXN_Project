package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.SensorDetectionAttempt;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface SensorDetectionAttemptDao {
    /**
     * 发现过敌方某平台次数
     *@author 徐佩
     *@date 2022/10/13 15:08
     *@param
     *@return java.lang.Integer
    */
    int selectFindEnemyPlatform(SensorDetectionAttempt sensorDetectionAttempt);
    /**
     * 传感器不是Sonar
     *@author 徐佩
     *@date 2022/10/26 16:59
     *@param
     *@return int
    */
    int selectFindPlatform(SensorDetectionAttempt sensorDetectionAttempt);
    /**
     * 探测到目标的数量
     *@author 徐佩
     *@date 2022/10/13 15:08
     *@param
     *@return java.lang.Integer
     */
    int selectFindEnemyPlatformCount(SensorDetectionAttempt sensorDetectionAttempt);
    /**
     * 探测到目标的数量
     *@author 徐佩
     *@date 2022/10/13 15:08
     *@param
     *@return java.lang.Integer
     */
    int selectFindEnemyPlatformCount1(SensorDetectionAttempt sensorDetectionAttempt);
    /**
     * 最远探测距离
     *@author 徐佩
     *@date 2022/10/25 13:59
     *@param
     *@return java.lang.Integer
    */
    String selectMaxDetectionDistance(SensorDetectionAttempt sensorDetectionAttempt);
    /**
     * 最远被发现距离
     *@author 徐佩
     *@date 2022/10/25 13:59
     *@param
     *@return java.lang.Integer
     */
    String selectMaxDetectionBeDistance(SensorDetectionAttempt sensorDetectionAttempt);
    /**
     * 最近探测距离
     *@author 徐佩
     *@date 2022/10/25 14:00
     *@param
     *@return java.lang.String
    */
    String selectMinDetectionDistance(SensorDetectionAttempt sensorDetectionAttempt);
    /**
     * 探测时间
     *@author 徐佩
     *@date 2022/10/25 14:00
     *@param
     *@return java.lang.String
     */
    String selectDetectionTime(SensorDetectionAttempt sensorDetectionAttempt);
    /**
     * 获取持续时间
     *@author 徐佩
     *@date 2022/10/25 14:00
     *@param
     *@return java.lang.String
     */
    List<Map<String,Object>> selectMaxDuration(SensorDetectionAttempt sensorDetectionAttempt);
}
