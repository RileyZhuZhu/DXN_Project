package com.hsfw.pmbasicdata.service;

import com.hsfw.dbmodule.entity.ScenarioSearchParam;
import com.hsfw.dbmodule.entity.base.ScenarioActiveUnits;
import com.hsfw.dbmodule.entity.efficiencyAnaly.Node;
import com.hsfw.dbmodule.vo.DeployfileVo;
import com.hsfw.dbmodule.vo.EditEntityVo;
import com.hsfw.dbmodule.vo.EntityVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface DeductionService {
    /**
      * 解析想定数据并用于推演设置
      *@author xupei
      *@date 2023/6/7 9:45
      *@param
      *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    Map<String,Object>  analyDeduction(ScenarioSearchParam scenarioSearchParam);
    /**
      *查询条令设置中的作战编成树
      *@author xupei
      *@date 2023/6/7 11:17
      *@param
      *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.Node>
    */
    List<Node> getOrbatItemInfo(ScenarioActiveUnits scenarioActiveUnits);
    /**
      * 查询缓存
      *@author xupei
      *@date 2023/6/8 9:32
      *@param
      *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    Map<String,Object> queryCacheInfo(String data);
    /**
      *添加缓存
      *@author xupei
      *@date 2023/6/8 9:33
      *@param
      *@return java.lang.Boolean
    */
    Boolean addCacheInfo(String data);
    /**
      *保存想定信息
      *@author xupei
      *@date 2023/6/8 9:51
      *@param
      *@return java.lang.Boolean
    */
    Boolean addScenarioInfo(String data);
    /**
      * 评分规则
      *@author xupei
      *@date 2023/6/14 9:43
      *@param
      *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    Map<String,Object> scoringRule(String data);
    /**
     * 单元导入/导出，导入数据库
     *@author xupei
     *@date 2023/6/20 14:28
     *@param
     *@return
     */
    List<HashMap<String, Object>> queryDeployTreeInfo(String nodeId);
    /**
      *查询部署目录下的实体信息
      *@author xupei
      *@date 2023/7/13 15:15
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<HashMap<String,Object>>queryDeployInfo(String nodeId);
    /**
      *将所选单元/编组保存到数据库
      *@author xupei
      *@date 2023/6/20 15:18
      *@param
      *@return boolean
    */
    boolean addUnitToDataBase(DeployfileVo deployfileVo);
    /**
      * 将所选单元/编组保存到文件
      *@author xupei
      *@date 2023/6/21 9:22
      *@param
      *@return java.io.File
    */
    String downLoadFile(DeployfileVo deployfileVo);
    /**
      *将所文件导入到想定
      *@author xupei
      *@date 2023/6/21 14:21
      *@param
      *@return java.util.List<java.util.Map>
    */
    List<Map> importFile(MultipartFile uploadFile);
    /**
      *
      *@author xupei
      *@date 2023/6/21 14:22
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> assembleEntityData(String guid,String type);
    /**
      * 查询货物
      *@author xupei
      *@date 2023/7/3 11:46
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> queryCargoInfo(EntityVo entityVo);
    /**
      *查询卫星信息
      *@author xupei
      *@date 2023/7/5 10:33
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> queryDataSatelliteTreeInfo(String currentTime);
    /**
      *查询卫星信息
      *@author xupei
      *@date 2023/7/5 17:18
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> queryDataSatelliteInfo(String guid);
    /**
      * 编辑飞机/潜艇/舰艇查询
      *@author xupei
      *@date 2023/7/7 14:24
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    Map<String,Object> queryEntityInfo(EditEntityVo editEntityVo);
    /**
      * 查询想定所用的单元数据
      *@author xupei
      *@date 2023/7/11 10:12
      *@param
      *@return
    */
    List<ScenarioActiveUnits> queryScenarioUnit(ScenarioActiveUnits scenarioActiveUnits);
    /**
     *将想定所用的数据升级到最新数据库版本
     *@author xupei
     *@date 2023/7/11 10:29
     *@param
     *@return
     */
    boolean updateScenarioUnitToDataBase(String data);
    /**
      *想定报告导出（word）
      *@author xupei
      *@date 2023/7/17 15:48
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> exportScenarioReport(ScenarioSearchParam scenarioSearchParam);
}
