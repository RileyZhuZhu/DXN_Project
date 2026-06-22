package com.hsfw.pmefficiencyanaly.service.impl;

import cn.hutool.core.map.CaseInsensitiveMap;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.efficiencyAnaly.*;
import com.hsfw.dbmodule.dto.efficiencyAnaly.EstimateResultParamDto;
import com.hsfw.dbmodule.dto.efficiencyAnaly.EstimateSystemDto;
import com.hsfw.dbmodule.dto.efficiencyAnaly.SystemCombatPlatformDto;
import com.hsfw.dbmodule.dto.efficiencyAnaly.SystemDirectedRelationDto;
import com.hsfw.dbmodule.entity.efficiencyAnaly.*;
import com.hsfw.dbmodule.entity.efficiencyAnaly.InitOrderBattle;
import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.*;
import com.hsfw.dbmodule.entityext.efficiencyAnaly.EstimateSystemExt;
import com.hsfw.dbmodule.entityext.efficiencyAnaly.EstimateSystemResultExt;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmefficiencyanaly.service.EstimateSystemServer;
import com.hsfw.pmefficiencyanaly.service.ImportCSVManuallyService;
import com.hsfw.pmefficiencyanaly.utils.ByesUtil;
import com.hsfw.pmefficiencyanaly.utils.SystemUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

@Service
public class EstimateSystemServerImpl implements EstimateSystemServer {

    private static final Logger LOGGER = LoggerFactory.getLogger(EstimateSystemServerImpl.class);

    @Autowired
    EstimateSystemDao estimateSystemDao;
    @Autowired
    TemplateManagementDao templateManagementDao;
    @Autowired
    BasicIndicatorsDao basicIndicatorsDao;
    @Autowired
    SystemExperResultDao systemExperResultDao;
    @Autowired
    ExperimentDisDao experimentDisDao;
    @Autowired
    InitorderBattleDao initorderBattleDao;
    @Autowired
    UnitLoadoutWeaponsDao unitLoadoutWeaponsDao;
    @Autowired
    UnitMountWeaponsDao unitMountWeaponsDao;
    @Autowired
    UnitSensorsDao unitSensorsDao;
    @Autowired
    SystemCombatPlatformDao systemCombatPlatformDao;
    @Autowired
    SystemIndicatorCountResultDao systemIndicatorCountResultDao;
    @Autowired
    ExperimentInfoDao experimentInfoDao;
    @Autowired
    FinishOrderBattleDao finishOrderBattleDao;
    @Autowired
    SensorDetectionAttemptDao sensorDetectionAttemptDao;
    @Autowired
    WeaponFiredDao weaponFiredDao;
    @Autowired
    WeaponEndgameDao weaponEndgameDao;
    @Autowired
    SystemDirectedRelationDao systemDirectedRelationDao;
    @Autowired
    ByesUtil byesUtil;
    @Autowired
    SystemBayesResultDao systemBayesResultDao;
    @Autowired
    SystemAnalysisOfCredibilityDao systemAnalysisOfCredibilityDao;
    @Autowired
    DecoyTowedDao decoyTowedDao;
    @Autowired
    UnitPositionsDao unitPositionsDao;
    @Autowired
    SystemIndicatorMeanValueDao systemIndicatorMeanValueDao;
    @Autowired
    SystemIndicatorRangeValueDao systemIndicatorRangeValueDao;
    @Autowired
    SystemInteractiveValueDao systemInteractiveValueDao;
    @Autowired
    SystemExperParamsDao systemExperParamsDao;
    @Autowired
    PlayTimeDao playTimeDao;
    @Resource
    JWTUtil jwtUtil;
    @Autowired
    SystemSensitiveAnalysisResultDao systemSensitiveAnalysisResultDao;
    @Autowired
    SystemExperimentCsvDao systemExperimentCsvDao;
    @Autowired
    SystemUtils systemUtils;

    private ObjectMapper objectMapper = new ObjectMapper();
    private ExecutorService exector = Executors.newFixedThreadPool(1);

    /**
     * 插入评估体系，并根据模板，实验 计算
     *
     * @param estimateSystem
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    public EstimateSystem insertEstimateSystem(EstimateSystem estimateSystem) {

        if (estimateSystem.getExperId() == null) {
            throw new RuntimeException("数据项目不能为空");
        } else {
            Integer unAnalyNum = systemExperResultDao.getResultCountByStatus(estimateSystem.getExperId());
            if (unAnalyNum != 0) {
                throw new RuntimeException("存在未解析完成的数据，请耐心等待解析完成");
            }
        }
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        if (jwtUtil.getUserFromToken(request) != null) {
            Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
            if(isOpen == 1){
                userId = jwtUtil.getUserFromToken(request).getAccount();
            }
        }
        estimateSystem.setCreateUser(userId);
        estimateSystem.setUpdateUser(userId);
        //保存评估体系
        estimateSystem.setStatus("0");
        estimateSystemDao.insertEstimateSystem(estimateSystem);
        return estimateSystem;
    }
    /**
     * 体系实验计算逻辑（单独作为一个方法）
     *@author 徐佩
     *@date 2022/7/29 11:22
     *@param
     *@return void
    */
    public EstimateSystem calculateEstimateSystem(EstimateSystem estimateSystem){
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        if (jwtUtil.getUserFromToken(request) != null) {
            Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
            if(isOpen == 1){
                userId = jwtUtil.getUserFromToken(request).getAccount();
            }
        }
        int estimateSystemId = estimateSystem.getId();
        int experId = estimateSystem.getExperId();
        //重复计算删除冗余数据
        estimateSystemDao.deleteEstimateSystemResult(estimateSystem);
        SystemIndicatorTemplateLine systemIndicatorTemplateLine = new SystemIndicatorTemplateLine();
        systemIndicatorTemplateLine.setTemplateId(estimateSystem.getTemplateId());
        EstimateSystemServerImpl estimateSystemServerImpl = new EstimateSystemServerImpl();
        exector.submit(new Runnable() {
                           @Override
                           public void run() {
                               try {
                                   //根据模板ID查询模板行数据
                                   List<Map<String, Object>> mapList = templateManagementDao.listIndicatorDataByTemplateID(systemIndicatorTemplateLine);
                                   //获取实验数据
                                   List<Map<String, Object>> experDisList = experimentDisDao.selectExperDisByexperId(experId + "");
                                   //查询所有的csv表名
                                   List<String> nameList = systemExperimentCsvDao.selectAll();
                                   for (int i = 0; i < mapList.size(); i++) {
                                       Integer templateLineId = Integer.parseInt(mapList.get(i).get("id") + "");
                                       if (mapList.get(i).get("expression") != null)  //模板节点为指标，运行SQL计算
                                       {
                                           String indicatorType = mapList.get(i).get("indicatorType") + "";
                                           String expression = mapList.get(i).get("expression") + "";
                                           //indicatorType，1-变量，2-常量
                                           if (indicatorType.equals("2")) {
                                               for(int k=0;k<experDisList.size();k++)
                                               {
                                                   EstimateSystemResult estimateSystemResult = new EstimateSystemResult();
                                                   estimateSystemResult.setTemplateLineId((Integer) mapList.get(i).get("id"));
                                                   estimateSystemResult.setExperId(experId);
                                                   Integer planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                                                   estimateSystemResult.setPlanId(planId);
                                                   Integer runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                                                   estimateSystemResult.setRunSeqNo(runSeqNo);
                                                   if (mapList.get(i).get("weight") != null) {
                                                       estimateSystemResult.setWeight(new BigDecimal(mapList.get(i).get("weight") + ""));
                                                   }
                                                   BigDecimal result = new BigDecimal(expression);
                                                   BigDecimal score =result;
                                                   //效用函数
                                                   if (mapList.get(i).get("nodeFunction") != null) {
                                                       if (mapList.get(i).get("nodeFunction").toString().equals("2")) {
                                                           BigDecimal badValue = new BigDecimal("0");
                                                           BigDecimal goodValue = new BigDecimal("100");
                                                           if (mapList.get(i).get("badValue") != null) {
                                                               badValue = new BigDecimal(mapList.get(i).get("badValue").toString());
                                                           }
                                                           if (mapList.get(i).get("goodValue") != null) {
                                                               goodValue = new BigDecimal(mapList.get(i).get("goodValue").toString());
                                                           }
                                                           //满意值大于不满意值
                                                           if (goodValue.compareTo(badValue) == 1) {
                                                               //计算出来的结果大于等于满意值则为100，小于等于不满意值则为0,否则根据斜率计算
                                                               if (result.compareTo(goodValue) == 1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == -1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else {
                                                                   //分数=（计算出来的结果-不满意值）*100/（满意值-不满意值）
                                                                   score = ((result.subtract(badValue)).multiply(new BigDecimal(100))).divide((goodValue.subtract(badValue)), 4);
                                                               }
                                                           }
                                                           //满意值小于不满意值
                                                           else if (goodValue.compareTo(badValue) == -1) {
                                                               //计算出来的结果小于等于满意值则为满意值，大于等于不满意值则为不满意值,否则根据斜率计算
                                                               if (result.compareTo(goodValue) == -1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == 1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else {
                                                                   //分数=（计算出来的结果-不满意值）*100/（满意值-不满意值）
                                                                   score = ((result.subtract(badValue)).multiply(new BigDecimal(100))).divide((goodValue.subtract(badValue)), 4);
                                                               }
                                                           } else {
                                                               score = goodValue;
                                                           }

                                                       } else if (mapList.get(i).get("nodeFunction").toString().equals("1")) {
                                                           BigDecimal badValue = new BigDecimal("0");
                                                           BigDecimal goodValue = new BigDecimal("100");
                                                           BigDecimal turnValue = new BigDecimal("50");
                                                           BigDecimal turnWorkValue = new BigDecimal("50");
                                                           if (mapList.get(i).get("badValue") != null) {
                                                               badValue = new BigDecimal(mapList.get(i).get("badValue").toString());
                                                           }
                                                           if (mapList.get(i).get("goodValue") != null) {
                                                               goodValue = new BigDecimal(mapList.get(i).get("goodValue").toString());
                                                           }
                                                           if (mapList.get(i).get("turnValue") != null) {
                                                               turnValue = new BigDecimal(mapList.get(i).get("turnValue").toString());
                                                           }
                                                           if (mapList.get(i).get("turnWorkValue") != null) {
                                                               turnWorkValue = new BigDecimal(mapList.get(i).get("turnWorkValue").toString());
                                                           }
                                                           //满意值大于不满意值
                                                           if (goodValue.compareTo(badValue) == 1) {
                                                               //计算出来的结果大于等于满意值则为满意值，小于等于不满意值则为不满意值,然后和折点比较，根据斜率计算
                                                               if (result.compareTo(goodValue) == 1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == -1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else if (result.compareTo(turnValue) == 0) {
                                                                   score = turnWorkValue;
                                                               } else if (result.compareTo(turnValue) == -1) {
                                                                   //小于折点则用不满意和折点之间的斜率计算
                                                                   //折点效能值*(计算出来的结果-不满意值)/(折点值-不满意值)
                                                                   score = (turnWorkValue.multiply(result.subtract(badValue))).divide(turnValue.subtract(badValue), 4);
                                                               } else {
                                                                   //(100-turnWork)*(result-turnValue)/(goodValue-turnValue) +turnValue
                                                                   score = (((new BigDecimal(100).subtract(turnWorkValue)).multiply((result.subtract(turnValue)))).divide(goodValue.subtract(turnValue), 4)).add(turnWorkValue);
                                                               }
                                                           }  //满意值小于不满意值
                                                           else if (goodValue.compareTo(badValue) == -1) {
                                                               //计算出来的结果大于等于满意值则为满意值，小于等于不满意值则为不满意值,然后和折点比较，根据斜率计算
                                                               if (result.compareTo(goodValue) == 1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == -1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else if (result.compareTo(turnValue) == 0) {
                                                                   score = turnWorkValue;
                                                               } else if (result.compareTo(turnValue) == -1) {
                                                                   //小于折点则用满意值和折点之间的斜率计算
                                                                   //(turnValue-result)*(100-turnWork)/(turnValue-goodValue)+turnWork
                                                                   score = turnValue.subtract(result).multiply(new BigDecimal(100).subtract(turnWorkValue)).divide(turnValue.subtract(goodValue), 4).add(turnWorkValue);
                                                               } else {
                                                                   //(badValue-result)*turnWork/(badValue-turnValue)
                                                                   score = badValue.subtract(result).multiply(turnWorkValue).divide(badValue.subtract(turnValue), 4);
                                                               }
                                                           } else {
                                                               score = goodValue;
                                                           }
                                                       }
                                                   }
                                                   estimateSystemResult.setScore(score);
                                                   estimateSystemResult.setEstimateSystemId(estimateSystemId);
                                                   estimateSystemResult.setTemplateLineId(templateLineId);
                                                   estimateSystemDao.insertEstimateSystemResult(estimateSystemResult);
                                                   //保存敏感因素计算结果，不要权重和效用函数
                                                   SystemSensitiveAnalysisResult systemSensitiveAnalysisResult = new SystemSensitiveAnalysisResult();
                                                   systemSensitiveAnalysisResult.setTemplateLineId((Integer) mapList.get(i).get("id"));
                                                   systemSensitiveAnalysisResult.setExperId(experId);
                                                   systemSensitiveAnalysisResult.setPlanId(planId);
                                                   systemSensitiveAnalysisResult.setRunSeqNo(runSeqNo);
                                                   systemSensitiveAnalysisResult.setScore(score);
                                                   systemSensitiveAnalysisResult.setEstimateSystemId(estimateSystemId);
                                                   systemSensitiveAnalysisResult.setTemplateLineId(templateLineId);
                                                   systemSensitiveAnalysisResultDao.insertSystemSensitiveAnalysisResult(systemSensitiveAnalysisResult);
                                               }
                                           } else {

                                               for (int m = 0; m < nameList.size(); m++) {
                                                   String csvName = nameList.get(m);
                                                   String tableName = subSqlString(expression.toLowerCase(), "from", "where");
                                                   String expression12 = expression.toLowerCase();
//                                                   if(tableName.contains(csvName)){
//                                                       //替换表名，需要把原来的表名修改成csv名称+实验id
//                                                       expression = expression.toLowerCase().replace(csvName,csvName+"_"+experId);
//                                                   }
                                                     if(expression12.contains(csvName)){
                                                       //替换表名，需要把原来的表名修改成csv名称+实验id
                                                       expression = expression12.replace(csvName,csvName+"_"+experId);
                                                    }
                                               }
                                               subSqlString(expression.toLowerCase(), "select", "from");
                                               // 查找 最后一次出现group by的位置，插入实验ID
                                               int index = StringUtils.lastIndexOf(expression.toUpperCase(), "GROUP BY");
                                               StringBuffer stringBuffer = new StringBuffer(expression);
                                               stringBuffer.insert(index, "and main.experId=" + experId + " ");
                                               List<CaseInsensitiveMap<String, Object>> resultList = basicIndicatorsDao.runSqlStatement(stringBuffer.toString().toUpperCase());
                                               for (int k = 0; k < resultList.size(); k++) {
                                                   EstimateSystemResult estimateSystemResult = new EstimateSystemResult();
                                                   estimateSystemResult.setTemplateLineId((Integer) mapList.get(i).get("id"));
                                                   estimateSystemResult.setExperId(experId);

                                                   BigDecimal result = new BigDecimal(0);
                                                   if (resultList.get(k).get("result") != null) {
                                                       result = new BigDecimal(resultList.get(k).get("result") + "");
                                                   }
                                                   BigDecimal score = result;
                                                   Integer planId = Integer.parseInt(String.valueOf(resultList.get(k).get("planId")));
                                                   Integer runSeqNo = Integer.parseInt(String.valueOf(resultList.get(k).get("runSeqNo")));
                                                   estimateSystemResult.setPlanId(planId);
                                                   estimateSystemResult.setRunSeqNo(runSeqNo);
                                                   if (mapList.get(i).get("weight") != null) {
                                                       estimateSystemResult.setWeight(new BigDecimal(mapList.get(i).get("weight") + ""));
                                                   }
                                                   //效用函数
                                                   if (mapList.get(i).get("nodeFunction") != null) {
                                                       if (mapList.get(i).get("nodeFunction").toString().equals("2")) {
                                                           BigDecimal badValue = new BigDecimal("0");
                                                           BigDecimal goodValue = new BigDecimal("100");
                                                           if (mapList.get(i).get("badValue") != null) {
                                                               badValue = new BigDecimal(mapList.get(i).get("badValue").toString());
                                                           }
                                                           if (mapList.get(i).get("goodValue") != null) {
                                                               goodValue = new BigDecimal(mapList.get(i).get("goodValue").toString());
                                                           }
                                                           //满意值大于不满意值
                                                           if (goodValue.compareTo(badValue) == 1) {
                                                               //计算出来的结果大于等于满意值则为100，小于等于不满意值则为0,否则根据斜率计算
                                                               if (result.compareTo(goodValue) == 1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == -1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else {
                                                                   //分数=（计算出来的结果-不满意值）*100/（满意值-不满意值）
                                                                   score = ((result.subtract(badValue)).multiply(new BigDecimal(100))).divide((goodValue.subtract(badValue)), 4);
                                                               }
                                                           }
                                                           //满意值小于不满意值
                                                           else if (goodValue.compareTo(badValue) == -1) {
                                                               //计算出来的结果小于等于满意值则为满意值，大于等于不满意值则为不满意值,否则根据斜率计算
                                                               if (result.compareTo(goodValue) == -1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == 1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else {
                                                                   //分数=（计算出来的结果-不满意值）*100/（满意值-不满意值）
                                                                   score = ((result.subtract(badValue)).multiply(new BigDecimal(100))).divide((goodValue.subtract(badValue)), 4);
                                                               }
                                                           } else {
                                                               score = goodValue;
                                                           }

                                                       } else if (mapList.get(i).get("nodeFunction").toString().equals("1")) {
                                                           BigDecimal badValue = new BigDecimal("0");
                                                           BigDecimal goodValue = new BigDecimal("100");
                                                           BigDecimal turnValue = new BigDecimal("50");
                                                           BigDecimal turnWorkValue = new BigDecimal("50");
                                                           if (mapList.get(i).get("badValue") != null) {
                                                               badValue = new BigDecimal(mapList.get(i).get("badValue").toString());
                                                           }
                                                           if (mapList.get(i).get("goodValue") != null) {
                                                               goodValue = new BigDecimal(mapList.get(i).get("goodValue").toString());
                                                           }
                                                           if (mapList.get(i).get("turnValue") != null) {
                                                               turnValue = new BigDecimal(mapList.get(i).get("turnValue").toString());
                                                           }
                                                           if (mapList.get(i).get("turnWorkValue") != null) {
                                                               turnWorkValue = new BigDecimal(mapList.get(i).get("turnWorkValue").toString());
                                                           }
                                                           //满意值大于不满意值
                                                           if (goodValue.compareTo(badValue) == 1) {
                                                               //计算出来的结果大于等于满意值则为满意值，小于等于不满意值则为不满意值,然后和折点比较，根据斜率计算
                                                               if (result.compareTo(goodValue) == 1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == -1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else if (result.compareTo(turnValue) == 0) {
                                                                   score = turnWorkValue;
                                                               } else if (result.compareTo(turnValue) == -1) {
                                                                   //小于折点则用不满意和折点之间的斜率计算
                                                                   //折点效能值*(计算出来的结果-不满意值)/(折点值-不满意值)
                                                                   score = (turnWorkValue.multiply(result.subtract(badValue))).divide(turnValue.subtract(badValue), 4);
                                                               } else {
                                                                   //(100-turnWork)*(result-turnValue)/(goodValue-turnValue) +turnValue
                                                                   score = (((new BigDecimal(100).subtract(turnWorkValue)).multiply((result.subtract(turnValue)))).divide(goodValue.subtract(turnValue), 4)).add(turnWorkValue);
                                                               }
                                                           }  //满意值小于不满意值
                                                           else if (goodValue.compareTo(badValue) == -1) {
                                                               //计算出来的结果大于等于满意值则为满意值，小于等于不满意值则为不满意值,然后和折点比较，根据斜率计算
                                                               if (result.compareTo(goodValue) == 1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == -1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else if (result.compareTo(turnValue) == 0) {
                                                                   score = turnWorkValue;
                                                               } else if (result.compareTo(turnValue) == -1) {
                                                                   //小于折点则用满意值和折点之间的斜率计算
                                                                   //(turnValue-result)*(100-turnWork)/(turnValue-goodValue)+turnWork
                                                                   score = turnValue.subtract(result).multiply(new BigDecimal(100).subtract(turnWorkValue)).divide(turnValue.subtract(goodValue), 4).add(turnWorkValue);
                                                               } else {
                                                                   //(badValue-result)*turnWork/(badValue-turnValue)
                                                                   score = badValue.subtract(result).multiply(turnWorkValue).divide(badValue.subtract(turnValue), 4);
                                                               }
                                                           } else {
                                                               score = goodValue;
                                                           }
                                                       }
                                                   }
                                                   estimateSystemResult.setScore(score);
                                                   estimateSystemResult.setEstimateSystemId(estimateSystemId);
                                                   estimateSystemResult.setTemplateLineId(templateLineId);
                                                   List<EstimateSystemResult> estimateSystemResultList = estimateSystemDao.getEstimateSystemResult(estimateSystemResult);
                                                   if(estimateSystemResultList.size() > 0){
                                                       estimateSystemDao.updateEstimateSystemResult(estimateSystemResultList.get(0).getId(),estimateSystemResult.getScore());
                                                   }else{
                                                       estimateSystemDao.insertEstimateSystemResult(estimateSystemResult);
                                                   }

                                                   //保存敏感因素计算结果，不要权重和效用函数
                                                   SystemSensitiveAnalysisResult systemSensitiveAnalysisResult = new SystemSensitiveAnalysisResult();
                                                   systemSensitiveAnalysisResult.setTemplateLineId((Integer) mapList.get(i).get("id"));
                                                   systemSensitiveAnalysisResult.setExperId(experId);
                                                   systemSensitiveAnalysisResult.setPlanId(planId);
                                                   systemSensitiveAnalysisResult.setRunSeqNo(runSeqNo);
                                                   systemSensitiveAnalysisResult.setScore(score);
                                                   systemSensitiveAnalysisResult.setEstimateSystemId(estimateSystemId);
                                                   systemSensitiveAnalysisResult.setTemplateLineId(templateLineId);
                                                   systemSensitiveAnalysisResultDao.insertSystemSensitiveAnalysisResult(systemSensitiveAnalysisResult);
                                               }
                                           }
                                       }else{
                                           //固定指标
                                           String indicatorCategory = mapList.get(i).get("indicatorCategory") + "";
                                           if("2".equals(indicatorCategory)){
                                               for(int k=0;k<experDisList.size();k++)
                                               {
                                                   //指标节点
                                                   String key = String.valueOf(mapList.get(i).get("key"));
                                                   //固定指标id
                                                   Integer indicatorId = Integer.parseInt(String.valueOf(mapList.get(i).get("indicatorId")));
                                                   String taskCompletion = "0.000";
                                                   SystemCombatPlatform systemCombatPlatform = new SystemCombatPlatform();
                                                   systemCombatPlatform.setIndicatorId(indicatorId);
                                                   systemCombatPlatform.setNodeKey(key);
                                                   systemCombatPlatform.setExperId(experId);
                                                   //查询配置信息
                                                   List<SystemCombatPlatform>  systemCombatPlatformList = systemCombatPlatformDao.selectSystemCombatPlatformByNodeKey(systemCombatPlatform);
                                                   int planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                                                   int runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                                                   //任务完成度
                                                   if(indicatorId == 24){
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置推演方
                                                           String side = systemCombatPlatformList.get(0).getSideName();
                                                           //配置目标方
                                                           String target = systemCombatPlatformList.get(1).getSideName();
                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           InitOrderBattle initOrderBattle = new InitOrderBattle();
                                                           initOrderBattle.setExperId(experId);
                                                           initOrderBattle.setPlanId(planId);
                                                           initOrderBattle.setRunSeqNo(runSeqNo);
                                                           initOrderBattle.setUnitSide(target);
                                                           //计算敌方初始单元数量
                                                           int platFormCount = initorderBattleDao.selectPlatFormCount(initOrderBattle);
                                                           //敌方被摧毁的平台数量
                                                           Integer destroyPlatFormCount = finishOrderBattleDao.selectDestroyPlatFormCount(initOrderBattle);

                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if(platFormCount ==0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) destroyPlatFormCount / platFormCount);
                                                           }
                                                       }else{
                                                           taskCompletion ="0";
                                                       }
                                                   }
                                                   //自主发现概率
                                                   if(indicatorId == 25){
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置推演方
                                                           String side = systemCombatPlatformList.get(0).getSideName();
                                                           String platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sensorName = systemCombatPlatformList.get(0).getSensorName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           //配置目标方
                                                           String target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           String weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setTargetID(targetID);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);

                                                           //发现过敌方某平台数量
                                                           int count = sensorDetectionAttemptDao.selectFindEnemyPlatform(sensorDetectionAttempt);
                                                           int number = 0;
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetID);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   StringBuffer sb = new StringBuffer();
                                                                   for (int n = 0; n < weaponIds.size(); n++) {
                                                                       sb.append(weaponIds.get(n)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //探测到目标的数量
                                                                   number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                               }else{
                                                                   //探测到目标的数量
                                                                   number = 0;
                                                               }
                                                           }else{
                                                               sensorDetectionAttempt.setTargetID(targetID);
                                                               //探测到目标的数量
                                                               number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                           }

                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if((("".equals(sensorName) || sensorName == null) && ( "".equals(weaponName) || weaponName == null)) || number ==0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) number / count);
                                                           }
                                                       }else{
                                                           taskCompletion ="0";
                                                       }

                                                   }
                                                   //被敌方发现概率
                                                   if(indicatorId == 26){
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置推演方
                                                           String side = systemCombatPlatformList.get(0).getSideName();
                                                           String platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sensorName = systemCombatPlatformList.get(0).getSensorName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           //配置目标方
                                                           String target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           String weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setTargetID(targetID);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);

                                                           //发现过敌方某平台数量
                                                           int count = sensorDetectionAttemptDao.selectFindEnemyPlatform(sensorDetectionAttempt);
                                                           int number = 0;
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetID);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               if(weaponIds !=null && weaponIds.size() > 0){
                                                                   StringBuilder sb = new StringBuilder();
                                                                   for (int t = 0; t < weaponIds.size();  t++) {
                                                                    sb.append(weaponIds.get(t)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //探测到目标的数量
                                                                   number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                               }else{
                                                                   number = 0;
                                                               }

                                                           }else{
                                                               sensorDetectionAttempt.setTargetID(targetID);
                                                               //探测到目标的数量
                                                               number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                           }

                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if((("".equals(sensorName) || sensorName == null) && ( "".equals(weaponName) || weaponName == null)) || number ==0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) number / count);
                                                           }
                                                       }else{
                                                           taskCompletion ="0";
                                                       }
                                                   }
                                                   //打击成功率
                                                   if(indicatorId == 27){
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //打击方 打击方配置到平台
                                                           String side = systemCombatPlatformList.get(0).getSideName();
                                                           String platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sensorName = systemCombatPlatformList.get(0).getSensorName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标方 目标方配置到武器
                                                           String target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           String weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           weaponFired.setFiringUnitSide(side);
                                                           weaponFired.setFiringUnitID(sidePlatformId);
                                                           weaponFired.setWeaponClass(weaponName);
                                                           weaponFired.setTargetContactActualUnitSide(target);

                                                           //平台对目标发射武器
                                                           List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                                                           //武器命中数量
                                                           WeaponEndgame weaponEndgame = new WeaponEndgame();
                                                           weaponEndgame.setParentFiringUnitID(sidePlatformId);
                                                           weaponEndgame.setWeaponName(weaponName);
                                                           weaponEndgame.setTargetSide(side);
                                                           weaponEndgame.setWeaponSide(target);
                                                           weaponEndgame.setExperId(experId + "");
                                                           StringBuffer sb = new StringBuffer();
                                                           int number = 0;
                                                           //武器命中数量
                                                           Integer hitCount = null;
                                                           if(weaponIds != null && weaponIds.size() > 0){
                                                               number = weaponIds.size();
                                                               for (int n = 0; n < number; n++) {
                                                                   sb.append(weaponIds.get(n)).append(",");
                                                               }
                                                               String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                               weaponEndgame.setWeaponID(weaponId);
                                                               hitCount = weaponEndgameDao.selectWeaponHitCount(weaponEndgame);
                                                           }else{
                                                               hitCount = 0;
                                                           }
                                                           //武器命中数量
                                                           if(hitCount == null){
                                                               hitCount = 0;
                                                           }
                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if((("".equals(platformName) || platformName == null) && ( "".equals(weaponName) || weaponName == null)) || number ==0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) hitCount / number);
                                                           }
                                                       }else{
                                                           taskCompletion ="0";
                                                       }
                                                   }
                                                   //防御成本
                                                   if(indicatorId == 28){
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置打击平台 打击方配置到武器
                                                           String side = systemCombatPlatformList.get(0).getSideName();
                                                           String platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           String weaponName = systemCombatPlatformList.get(0).getWeaponName();

                                                           //配置防御方信息 目标方配置到平台
                                                           String target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           weaponFired.setFiringUnitSide(side);
                                                           weaponFired.setFiringUnitID(sidePlatformId);
                                                           weaponFired.setWeaponClass(weaponName);
                                                           weaponFired.setTargetContactActualUnitID(targetID);

                                                           //平台对目标发射武器
                                                           List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                                                           //武器命中数量
                                                           WeaponEndgame weaponEndgame = new WeaponEndgame();
                                                           weaponEndgame.setParentFiringUnitID(sidePlatformId);
                                                           weaponEndgame.setWeaponName(weaponName);
                                                           weaponEndgame.setTargetID(targetID);

                                                           StringBuffer sb = new StringBuffer();
                                                           int number = 0;
                                                           Integer hitCount = null;
                                                           if(weaponIds != null && weaponIds.size() > 0){
                                                               number = weaponIds.size();
                                                               for (int n = 0; n < number; n++) {
                                                                   sb.append(weaponIds.get(n)).append(",");
                                                               }
                                                               String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                               weaponEndgame.setWeaponID(weaponId);
                                                               //武器命中数量
                                                               hitCount = weaponEndgameDao.selectWeaponHitCount(weaponEndgame);
                                                           }else{
                                                               hitCount = 0;
                                                           }

                                                           if(hitCount == null){
                                                               hitCount = 0;
                                                           }

                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           taskCompletion = df.format((float) (number - hitCount)/number);
                                                           if((("".equals(targetID) || targetID == null) && ( "".equals(weaponName) || weaponName == null)) || number ==0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) hitCount / number);
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //规避摆脱概率
                                                   if(indicatorId == 29){
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >2){
                                                           //配置被打击和探测平台 打击方配置到平台
                                                           String side = systemCombatPlatformList.get(0).getSideName();
                                                           String platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           String weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //配置打击平台 配置到平台
                                                           String target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                                                           //配置探测平台 配置到平台
                                                           String probeTarget = systemCombatPlatformList.get(2).getSideName();
                                                           String probeTargetID = systemCombatPlatformList.get(2).getPlatformId();//平台

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetID);
                                                           //发现过敌方某平台数量
                                                           int count = sensorDetectionAttemptDao.selectFindEnemyPlatform(sensorDetectionAttempt);
                                                           int number = 0;
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(side);
                                                               weaponFired.setFiringUnitID(sidePlatformId);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               //查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               StringBuffer sb = new StringBuffer();
                                                               if(weaponIds != null && weaponIds.size() >0){
                                                                   for (int n = 0; n < weaponIds.size(); n++) {
                                                                       sb.append(weaponIds.get(n)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //探测到目标的数量
                                                                   number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                               }else{
                                                                   number = 0;
                                                               }
                                                           }else{
                                                               sensorDetectionAttempt.setTargetID(targetID);
                                                               //探测到目标的数量
                                                               number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                           }

                                                           DecimalFormat df = new DecimalFormat("0.000");

                                                           //被探测概率
//                                                           String detectionProbability = df.format((float) count / number);

                                                           FinishOrderBattle finishOrderBattle = new FinishOrderBattle();
                                                           finishOrderBattle.setExperId(experId);
                                                           finishOrderBattle.setPlanId(planId);
                                                           finishOrderBattle.setRunSeqNo(runSeqNo);
                                                           //被打击平台
                                                           finishOrderBattle.setUnitID(targetID);
                                                           // 平台数量
                                                           String [] pNuber = platformName.split(",");
                                                           int platformNum = 0;
                                                           if( pNuber != null){
                                                               platformNum = pNuber.length;
                                                           }

                                                           //平台被摧毁的次数
                                                           int platFormCount = finishOrderBattleDao.selectPlatformDestroyCount(finishOrderBattle);
                                                           //被摧毁概率
                                                           String destroyProbability = df.format((float) platFormCount / platformNum);
                                                           if( platformNum == 0){
                                                               destroyProbability = "0";
                                                           }else{
                                                               destroyProbability = df.format((float) platFormCount / platformNum);
                                                           }
                                                           //被发现概率
                                                           float fx = (float)0;
                                                           if(number !=0){
                                                               fx = (float) count / number;
                                                           }
                                                           //摧毁次数
                                                           float ch = (float)0;
                                                           if(platformNum !=0){
                                                               ch = (float) platFormCount / platformNum;
                                                           }
                                                           if(fx == 0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               //规避摆脱概率
                                                               taskCompletion = df.format((float) (fx-ch)/fx);
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //生存概率
                                                   if(indicatorId == 30){
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           // 查询运行次数
                                                           Map<String,Object> map = experimentInfoDao.selectSystemExperimentInfo("",String.valueOf(experId));
                                                           //运行次数
                                                           int planNum = Integer.parseInt(map.get("plan_sum").toString());
                                                           //配置打击平台 打击方配置到平台
                                                           String side = systemCombatPlatformList.get(0).getSideName();
                                                           String platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置被打击平台 配置到平台
                                                           String target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           FinishOrderBattle finishOrderBattle = new FinishOrderBattle();
                                                           finishOrderBattle.setExperId(experId);
                                                           finishOrderBattle.setPlanId(planId);
                                                           finishOrderBattle.setRunSeqNo(runSeqNo);
                                                           //被打击平台
                                                           finishOrderBattle.setUnitID(targetID);
                                                           finishOrderBattle.setUnitSide(target);

                                                           String[] targetIdSize = targetID.split(",");
                                                           int number = targetIdSize.length;
                                                           //平台被摧毁的次数
                                                           int platFormCount = finishOrderBattleDao.selectPlatformDestroyCount(finishOrderBattle);
                                                           //生存概率
                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if( number > 0){
                                                               taskCompletion = df.format((float) 1 - (platFormCount/ number));
                                                           }else{
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //交换率
                                                   if(indicatorId == 31){
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置平台到推演方
                                                           String side = systemCombatPlatformList.get(0).getSideName();
                                                           //配置平台到推演方
                                                           String target = systemCombatPlatformList.get(1).getSideName();
                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           FinishOrderBattle finishOrderBattle = new FinishOrderBattle();
                                                           finishOrderBattle.setExperId(experId);
                                                           finishOrderBattle.setPlanId(planId);
                                                           finishOrderBattle.setRunSeqNo(runSeqNo);
                                                           finishOrderBattle.setUnitSide(side);
                                                           //我方死亡数量
                                                           int platFormCount = finishOrderBattleDao.selectSideDestroyCount(finishOrderBattle);
                                                           finishOrderBattle.setUnitSide(target);
                                                           //敌方死亡数量
                                                           int destroyPlatFormCount = finishOrderBattleDao.selectTargetDestroyCount(finishOrderBattle);
                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if(destroyPlatFormCount == 0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) platFormCount / destroyPlatFormCount);
                                                           }

                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //最远探测距离
                                                   if(indicatorId == 32){
                                                       String side = "";
                                                       String target = "";

                                                       String sidePlatformId = "";
                                                       String sidePlatformName = "";
                                                       String sensorId = "";
                                                       String sensorName = "";
                                                       int platFormCount = 0;
                                                       int destroyPlatFormCount =0;

                                                       String targetPlatformId = "";
                                                       String targetPlatformName = "";
                                                       String weaponName = "" ;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置目标：可以配置到武器级别
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorId = systemCombatPlatformList.get(0).getSensorId();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();

                                                           //配置探测方：可以配置到传感器级别
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                                                           targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetPlatformId);
                                                           sensorDetectionAttempt.setSensorType("");
                                                           //探测最远距离
                                                           taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionDistance(sensorDetectionAttempt);
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetPlatformId);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               StringBuffer sb = new StringBuffer();
                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   for (int j = 0; j < weaponIds.size(); j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //配置目标到武器
                                                                   taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionDistance(sensorDetectionAttempt);
                                                               }else{
                                                                   taskCompletion = "0.000";
                                                               }
                                                           }
                                                           if("".equals(taskCompletion) || taskCompletion == null){
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //最近探测距离
                                                   if(indicatorId == 33){
                                                       String side = "";
                                                       String target = "";
                                                       String sidePlatformId = "";
                                                       String sidePlatformName = "";
                                                       String sensorId = "";
                                                       String sensorName = "";
                                                       int platFormCount = 0;
                                                       int destroyPlatFormCount =0;
                                                       String targetPlatformId = "";
                                                       String targetPlatformName = "";
                                                       String weaponName = "" ;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置目标：可以配置到武器级别
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorId = systemCombatPlatformList.get(0).getSensorId();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();

                                                           //配置探测方：可以配置到传感器级别
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                                                           targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetPlatformId);
                                                           //探测最远距离
                                                           taskCompletion  = sensorDetectionAttemptDao.selectMinDetectionDistance(sensorDetectionAttempt);
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetPlatformId);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               StringBuffer sb = new StringBuffer();
                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   for (int n = 0; n < weaponIds.size(); n++) {
                                                                       sb.append(weaponIds.get(n)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //配置目标到武器
                                                                   taskCompletion  = sensorDetectionAttemptDao.selectMinDetectionDistance(sensorDetectionAttempt);
                                                               }else{
                                                                   taskCompletion = "0.000";
                                                               }
                                                           }
                                                           if("".equals(taskCompletion) || taskCompletion == null){
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //对目标发现概率
                                                   if(indicatorId == 34){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String targetID = "";
                                                       Integer destroyPlatFormCount = null;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置推演方
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           //配置目标方
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           String weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetID);
                                                           sensorDetectionAttempt.setSensorType("");
                                                           //发现过敌方某平台数量
                                                           int count  = sensorDetectionAttemptDao.selectFindEnemyPlatform(sensorDetectionAttempt);
                                                           int number = 0;
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetID);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                                                               StringBuffer sb = new StringBuffer();
                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   for (int j = 0; j < weaponIds.size(); j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //探测到目标的数量
                                                                   number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                               }else{
                                                                   number = 0;
                                                               }
                                                           }else{
                                                               sensorDetectionAttempt.setTargetID(targetID);
                                                               //探测到目标的数量
                                                               number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                           }

                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if(count == 0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) number/count);
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //最大持续接触时间
                                                   if(indicatorId == 35){
                                                       String side = "";
                                                       String target = "";
                                                       String sidePlatformId = "";
                                                       String sidePlatformName = "";
                                                       String sensorId = "";
                                                       String sensorName = "";
                                                       String targetPlatformId = "";
                                                       String targetPlatformName = "";
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方：单平台单目标单传感器
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorId = systemCombatPlatformList.get(0).getSensorId();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();

                                                           //配置目标：到平台
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                                                           targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetPlatformId);
                                                           //
                                                           sensorDetectionAttempt.setFlag(0);
                                                           // 查询最大持续时间
                                                           List<Map<String,Object>> durationList = sensorDetectionAttemptDao.selectMaxDuration(sensorDetectionAttempt);
                                                           List reslutList = new ArrayList<>();
                                                           boolean isFirstSuccess = true;
                                                           int minTime=0;
                                                           int maxTime=0;
                                                           for (int j = 0; j < durationList.size(); j++) {
                                                               String result = durationList.get(j).get("DetectionResult").toString();//当前元素
                                                               if("SUCCESS".equals(result)){
                                                                   //找到Success
                                                                   if(isFirstSuccess){
                                                                       //第一个Sucess
                                                                       maxTime = Math.round(Float.parseFloat(durationList.get(j).get("time").toString()));
                                                                       minTime = maxTime;
                                                                       isFirstSuccess = false;
                                                                   }
                                                                   else
                                                                   {
                                                                       maxTime = Math.round(Float.parseFloat(durationList.get(j).get("time").toString()));
                                                                   }
                                                                   if(j == durationList.size()-1){
                                                                       reslutList.add(maxTime - minTime);
                                                                   }
                                                               }
                                                               else
                                                               {
                                                                   //Flase
                                                                   isFirstSuccess=true;
                                                                   reslutList.add(maxTime - minTime);
                                                                   maxTime=0;
                                                                   minTime=0;
                                                               }
                                                           }
                                                           int max = 0;
                                                           if(reslutList != null && reslutList.size() > 0){
                                                               max = (int) Collections.max(reslutList);
                                                           }
                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           taskCompletion = df.format((float) max / 60);
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //探测概率
                                                   if(indicatorId == 36){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String targetID = "";
                                                       Integer destroyPlatFormCount = null;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置推演方
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           //配置目标方
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           String weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetID);
                                                           sensorDetectionAttempt.setSensorType("");
                                                           //发现过敌方某平台数量
                                                           int count  = sensorDetectionAttemptDao.selectFindEnemyPlatform(sensorDetectionAttempt);

                                                           int number = 0;
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetID);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                                                               StringBuffer sb = new StringBuffer();
                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   for (int j = 0; j < weaponIds.size(); j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //探测到目标的数量
                                                                   number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                               }else{
                                                                   number = 0;
                                                               }
                                                           }else{
                                                               sensorDetectionAttempt.setTargetID(targetID);
                                                               //探测到目标的数量
                                                               number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                           }

                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if(number == 0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) number / count);
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //对目标最远打击距离
                                                   if(indicatorId == 37){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String weaponName = "";
                                                       Integer destroyPlatFormCount = null;
                                                       Integer hitCount = null;
                                                       int number = 0;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方 探测方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           weaponFired.setFiringUnitSide(side);
                                                           weaponFired.setFiringUnitID(sidePlatformId);
                                                           weaponFired.setTargetContactActualUnitID(targetID);

                                                           if(!"".equals(weaponName)){
                                                               weaponFired.setWeaponClass(weaponName);
                                                               taskCompletion = weaponFiredDao.selectMaxStrikeRangeOfTheTarget(weaponFired);
                                                           }else{
                                                               taskCompletion = weaponFiredDao.selectMaxStrikeRangeOfTheTarget(weaponFired);
                                                           }
                                                           if("".equals(taskCompletion) || taskCompletion == null){
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //对目标的最近打击距离
                                                   if(indicatorId == 38){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String weaponName = "";
                                                       Integer destroyPlatFormCount = null;
                                                       Integer hitCount = null;
                                                       int number = 0;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方 探测方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           weaponFired.setFiringUnitSide(side);
                                                           weaponFired.setFiringUnitID(sidePlatformId);
                                                           weaponFired.setTargetContactActualUnitID(targetID);

                                                           if(!"".equals(weaponName)){
                                                               weaponFired.setWeaponClass(weaponName);
                                                               taskCompletion = weaponFiredDao.selectMinStrikeRangeOfTheTarget(weaponFired);
                                                           }else{
                                                               taskCompletion = weaponFiredDao.selectMinStrikeRangeOfTheTarget(weaponFired);
                                                           }
                                                           if("".equals(taskCompletion) || taskCompletion == null){
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //对目标的毁伤效能
                                                   if(indicatorId == 39){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String weaponName = "";
                                                       Integer destroyPlatFormCount = null;
                                                       Integer hitCount = null;
                                                       String sidePlatformId = "";
                                                       String targetID = "";
                                                       int number = 0;
                                                       String percent = "";
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方 探测方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           weaponName = systemCombatPlatformList.get(0).getWeaponName();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           weaponFired.setFiringUnitSide(side);
                                                           weaponFired.setFiringUnitID(sidePlatformId);

                                                           if(!"".equals(weaponName)){

                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                                                               WeaponEndgame weaponEndgame = new WeaponEndgame();
                                                               weaponEndgame.setParentFiringUnitID(sidePlatformId);
//                                                               weaponEndgame.setWeaponName(weaponName);
                                                               weaponEndgame.setTargetSide(target);
                                                               weaponEndgame.setWeaponSide(side);
                                                               weaponEndgame.setExperId(experId + "");
                                                               weaponEndgame.setPlanId(planId + "");
                                                               weaponEndgame.setRunSeqNo(runSeqNo + "");
                                                               StringBuffer sb = new StringBuffer();

                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   number = weaponIds.size();
                                                                   for (int j = 0; j < number; j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   weaponEndgame.setWeaponID(weaponId);
                                                                   hitCount = weaponEndgameDao.selectWeaponHitOrKillCount(weaponEndgame);
                                                               }else{
                                                                   hitCount = 0;
                                                               }
                                                               System.out.println(">>>>>>>>>>>>>对目标的毁伤效能<<<<<<<<<<<<<<<<<<<<");
                                                               //查询损伤伤值
                                                               List<Map<String,Object>> list = weaponEndgameDao.selectWeaponHitOrKillList(weaponEndgame);
                                                               if(list != null && list.size() > 0){
                                                                   double damageVaule = 0.00;
                                                                   for (int m = 0; m < list.size(); m++) {
                                                                       if(list.size() == 1){
                                                                           percent = String.valueOf(Double.parseDouble(list.get(0).get("TargetDamagePts").toString().replace("%",""))*0.01);
                                                                       }else{
                                                                           String percent1 = "0.00";
                                                                           if(m == 0){
                                                                               percent1 = "0";
                                                                           }else{
                                                                               percent1 = list.get(m-1).get("TargetDamagePts").toString();
                                                                           }
                                                                           String percent2 = list.get(m).get("TargetDamagePts").toString();
                                                                           double a = Double.parseDouble(percent1.replace("%",""))*0.01;
                                                                           double b = Double.parseDouble(percent2.replace("%",""))*0.01;
                                                                           BigDecimal b1 = new BigDecimal(a);
                                                                           BigDecimal b2 = new BigDecimal(b);
                                                                           damageVaule += b2.subtract(b1).doubleValue();
                                                                       }
                                                                   }
                                                                   DecimalFormat df = new DecimalFormat("0.000");
                                                                   if(list.size() >1){
                                                                       percent = df.format((float) damageVaule / number);
                                                                   }else{
                                                                       percent = df.format(Double.parseDouble(percent));
                                                                   }
                                                               }
                                                               DecimalFormat df = new DecimalFormat("0.000");
                                                               if(hitCount == null){
                                                                   taskCompletion = "0.000";
                                                               }else{
                                                                   if(percent == ""){
                                                                       taskCompletion = "0.000";
                                                                   }else{
                                                                       taskCompletion = df.format((float)Float.parseFloat(percent) / hitCount);
                                                                   }
                                                               }
                                                           }else{
                                                               //只选择平台
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //打击时间
                                                   if(indicatorId == 40){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String sensorId = "";
                                                       String platformName = "";
                                                       String weaponName = "";
                                                       Integer destroyPlatFormCount = null;
                                                       Integer hitCount = null;
                                                       String sidePlatformId = "";
                                                       String targetID = "";
                                                       String detecTime = "";
                                                       String firingTime = "";
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方 探测方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();
                                                           sensorId = systemCombatPlatformList.get(0).getSensorId();
                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetID);
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           //获取首次探测时间
                                                           detecTime = sensorDetectionAttemptDao.selectDetectionTime(sensorDetectionAttempt);

                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setFiringUnitID(sidePlatformId);
                                                           weaponFired.setTargetContactActualUnitID(targetID);
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           //开火时间
                                                           firingTime = weaponFiredDao.selectFiringTime(weaponFired);
                                                           DecimalFormat df = new DecimalFormat("0.000");

                                                           //该样本取想定时间（想定开始到结束花费的时间）为本次样本打击时间
                                                           if("".equals(detecTime)|| detecTime == null){

                                                               UnitPositions unitPositions = new UnitPositions();
                                                               unitPositions.setExperId(experId +"");
                                                               unitPositions.setUnitSide(side);
                                                               int num = unitPositionsDao.selectCount(unitPositions);
                                                               String maxTime = "";
                                                               if(num > 0){
                                                                   maxTime = unitPositionsDao.selectMaxTime(unitPositions);
                                                               }else{
                                                                   PlayTime playTime = new PlayTime();
                                                                   playTime.setExperId(experId +"");
                                                                   maxTime = playTimeDao.selectMaxTime(playTime);
                                                               }
                                                               taskCompletion = maxTime;
                                                           }else{
                                                               if(firingTime == null && detecTime != null){
                                                                   float time = estimateSystemServerImpl.conversionTimeSpanToMinutes(detecTime);
                                                                   taskCompletion = String.valueOf(time);
                                                               }
                                                               if(firingTime == null && detecTime ==null){
                                                                   taskCompletion = "0.000";
                                                               }else{
                                                                   if(firingTime != null){
                                                                       float startDate = estimateSystemServerImpl.conversionTimeSpanToMinutes(firingTime);
                                                                       Float endDate = 0.000F;
                                                                       if(detecTime == null){
                                                                           taskCompletion =df.format(startDate);
                                                                       }else{
                                                                           endDate = estimateSystemServerImpl.conversionTimeSpanToMinutes(detecTime);
                                                                           if(startDate < endDate){
                                                                               taskCompletion =df.format(startDate - 0);
                                                                           }else{
                                                                               taskCompletion =df.format(startDate-endDate);
                                                                           }
                                                                       }
                                                                   }else{
                                                                       taskCompletion = "0.000";
                                                                   }
                                                               }
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //命中概率
                                                   if(indicatorId == 41){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String weaponName = "";
                                                       Integer destroyPlatFormCount = null;
                                                       Integer hitCount = null;
                                                       int number = 0;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //打击方 打击方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           weaponFired.setFiringUnitSide(side);
                                                           weaponFired.setFiringUnitID(sidePlatformId);
//                                                           weaponFired.setWeaponClass(weaponName);
                                                           weaponFired.setTargetContactActualUnitSide(target);

                                                           //平台对目标发射武器
                                                           List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                                                           //武器命中数量
                                                           WeaponEndgame weaponEndgame = new WeaponEndgame();
                                                           weaponEndgame.setExperId(experId + "");
                                                           weaponEndgame.setPlanId(planId + "");
                                                           weaponEndgame.setRunSeqNo(runSeqNo + "");
                                                           weaponEndgame.setParentFiringUnitID(sidePlatformId);
                                                           weaponEndgame.setWeaponName(weaponName);
//                                                           weaponEndgame.setTargetSide(target);
//                                                           weaponEndgame.setWeaponSide(side);
                                                           StringBuffer sb = new StringBuffer();

                                                           if(weaponIds != null && weaponIds.size() > 0){
                                                               number = weaponIds.size();
                                                               for (int n = 0; n < number; n++) {
                                                                   sb.append(weaponIds.get(n)).append(",");
                                                               }
                                                               String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                               weaponEndgame.setWeaponID(weaponId);
                                                               //武器命中数量
                                                               hitCount = weaponEndgameDao.selectWeaponHitOrKillCount(weaponEndgame);
                                                           }else{
                                                               hitCount = 0;
                                                           }

                                                           if(hitCount == null){
                                                               hitCount = 0;
                                                           }
                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if(number == 0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) hitCount / number);
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //OODA探测时间
                                                   if(indicatorId == 42){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String platformName = "";

                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //打击方 打击方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           InitOrderBattle initOrderBattle = new InitOrderBattle();
                                                           initOrderBattle.setExperId(experId);
                                                           initOrderBattle.setPlanId(planId);
                                                           initOrderBattle.setRunSeqNo(runSeqNo);
                                                           initOrderBattle.setUnitId(sidePlatformId);
                                                           initOrderBattle.setUnitSide(side);
                                                           Map<String,Object> oodaMap = initorderBattleDao.selectOODAInfo(initOrderBattle);
                                                           //OODA
                                                           taskCompletion = oodaMap.get("oODADetectionCycle").toString();
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //OODA瞄准时间
                                                   if(indicatorId == 43){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String platformName = "";

                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //打击方 打击方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           InitOrderBattle initOrderBattle = new InitOrderBattle();
                                                           initOrderBattle.setExperId(experId);
                                                           initOrderBattle.setPlanId(planId);
                                                           initOrderBattle.setRunSeqNo(runSeqNo);
                                                           initOrderBattle.setUnitId(sidePlatformId);
                                                           initOrderBattle.setUnitSide(side);
                                                           Map<String,Object> oodaMap = initorderBattleDao.selectOODAInfo(initOrderBattle);
                                                           //OODA
                                                           taskCompletion = oodaMap.get("oODATargetingCycle").toString();
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //OODA规避时间
                                                   if(indicatorId == 44){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String platformName = "";

                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //打击方 打击方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           InitOrderBattle initOrderBattle = new InitOrderBattle();
                                                           initOrderBattle.setExperId(experId);
                                                           initOrderBattle.setPlanId(planId);
                                                           initOrderBattle.setRunSeqNo(runSeqNo);
                                                           initOrderBattle.setUnitId(sidePlatformId);
                                                           initOrderBattle.setUnitSide(side);
                                                           Map<String,Object> oodaMap = initorderBattleDao.selectOODAInfo(initOrderBattle);
                                                           //OODA
                                                           taskCompletion = oodaMap.get("oODAEvasiveCycle").toString();
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //被发现的概率
                                                   if(indicatorId == 45){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String targetID = "";
                                                       Integer destroyPlatFormCount = null;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置推演方
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           //配置目标方
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           String weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetID);
                                                           sensorDetectionAttempt.setSensorType("Sonar");
                                                           //发现过敌方某平台数量
                                                           int count  = sensorDetectionAttemptDao.selectFindEnemyPlatform(sensorDetectionAttempt);
                                                           int number = 0;
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetID);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               StringBuffer sb = new StringBuffer();
                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   for (int j = 0; j < weaponIds.size(); j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //探测到目标的数量
                                                                   number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                               }else{
                                                                   number = 0;
                                                               }
                                                           }else{
                                                               sensorDetectionAttempt.setTargetID(targetID);
                                                               //探测到目标的数量
                                                               number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                           }

                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if(number == 0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) number/count);
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //最大被持续接触时间(逻辑未定)
                                                   if(indicatorId == 46){
                                                       String side = "";
                                                       String target = "";
                                                       String sidePlatformId = "";
                                                       String sidePlatformName = "";
                                                       String sensorId = "";
                                                       String sensorName = "";
                                                       String targetPlatformId = "";
                                                       String targetPlatformName = "";
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方：单平台单目标单传感器
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorId = systemCombatPlatformList.get(0).getSensorId();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();

                                                           //配置目标：到平台
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                                                           targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetPlatformId);
                                                           //声特征隐身能力
                                                           sensorDetectionAttempt.setFlag(1);
                                                           // 查询最大持续时间
                                                           List<Map<String,Object>> durationList = sensorDetectionAttemptDao.selectMaxDuration(sensorDetectionAttempt);
                                                           List reslutList = new ArrayList<>();
                                                           boolean isFirstSuccess = true;
                                                           int minTime=0;
                                                           int maxTime=0;
                                                           for (int j = 0; j < durationList.size(); j++) {
                                                               String result=durationList.get(j).get("DetectionResult").toString();//当前元素
                                                               if("SUCCESS".equals(result)){
                                                                   //找到Success
                                                                   if(isFirstSuccess){
                                                                       //第一个Sucess
                                                                       minTime=maxTime= Math.round(Float.parseFloat(durationList.get(j).get("time").toString()));
                                                                       isFirstSuccess = false;
                                                                   }
                                                                   else
                                                                   {
                                                                       maxTime=Math.round(Float.parseFloat(durationList.get(j).get("time").toString()));
                                                                   }
                                                                   if(j==durationList.size()-1){
                                                                       reslutList.add(maxTime - minTime);
                                                                   }
                                                               }
                                                               else
                                                               {
                                                                   //Flase
                                                                   isFirstSuccess=true;
                                                                   reslutList.add(maxTime - minTime);
                                                                   minTime=maxTime=0;
                                                               }
                                                           }
                                                           int max = 0;
                                                           if(reslutList != null && reslutList.size() > 0){
                                                               max = (int) Collections.max(reslutList);
                                                           }
                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           taskCompletion = df.format((float) max / 60);
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //最大被发现距离
                                                   if(indicatorId == 47){
                                                       String side = "";
                                                       String target = "";
                                                       String sidePlatformId = "";
                                                       String sidePlatformName = "";
                                                       String sensorId = "";
                                                       String sensorName = "";
                                                       int platFormCount = 0;
                                                       int destroyPlatFormCount =0;
                                                       String targetPlatformId = "";
                                                       String targetPlatformName = "";
                                                       String weaponName = "" ;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置目标：可以配置到武器级别
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorId = systemCombatPlatformList.get(0).getSensorId();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();

                                                           //配置探测方：可以配置到传感器级别
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                                                           targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetPlatformId);
                                                           sensorDetectionAttempt.setSensorType("Sonar");
                                                           //探测最远距离
                                                           taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionDistance(sensorDetectionAttempt);
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetPlatformId);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               StringBuffer sb = new StringBuffer();
                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   for (int j = 0; j < weaponIds.size(); j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //配置目标到武器
                                                                   taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionDistance(sensorDetectionAttempt);
                                                               }else{
                                                                   taskCompletion = "0.000";
                                                               }
                                                           }
                                                           if(taskCompletion == null || "".equals(taskCompletion)){
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //被发现的概率
                                                   if(indicatorId == 48){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String targetID = "";
                                                       Integer destroyPlatFormCount = null;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置推演方
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           //配置目标方
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           String weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetID);
                                                           //发现过敌方某平台数量
                                                           int count = 0;
                                                           Integer n  = sensorDetectionAttemptDao.selectFindPlatform(sensorDetectionAttempt);
                                                           if(n != null){
                                                               count = n;
                                                           }
                                                           int number = 0;
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetID);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                                                               StringBuffer sb = new StringBuffer();
                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   for (int j = 0; j < weaponIds.size(); j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //探测到目标的数量
                                                                   number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                               }else{
                                                                   number = 0;
                                                               }
                                                           }else{
                                                               sensorDetectionAttempt.setTargetID(targetID);
                                                               //探测到目标的数量
                                                               number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                                                           }
                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           if(number == 0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format((float) count / number);
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //最大被持续接触时间
                                                   if(indicatorId == 49){
                                                       String side = "";
                                                       String target = "";
                                                       String sidePlatformId = "";
                                                       String sidePlatformName = "";
                                                       String sensorId = "";
                                                       String sensorName = "";
                                                       String targetPlatformId = "";
                                                       String targetPlatformName = "";
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方：单平台单目标单传感器
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorId = systemCombatPlatformList.get(0).getSensorId();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();

                                                           //配置目标：到平台
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                                                           targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetPlatformId);
                                                           //非声特征隐身能力
                                                           sensorDetectionAttempt.setFlag(2);
                                                           // 查询最大持续时间
                                                           List<Map<String,Object>> durationList = sensorDetectionAttemptDao.selectMaxDuration(sensorDetectionAttempt);
                                                           List reslutList = new ArrayList<>();
                                                           boolean isFirstSuccess = true;
                                                           int minTime=0;
                                                           int maxTime=0;
                                                           for (int j = 0; j < durationList.size(); j++) {
                                                               String result=durationList.get(j).get("DetectionResult").toString();//当前元素
                                                               if("SUCCESS".equals(result)){
                                                                   //找到Success
                                                                   if(isFirstSuccess){
                                                                       //第一个Sucess
                                                                       minTime=maxTime= Math.round(Float.parseFloat(durationList.get(j).get("time").toString()));
                                                                       isFirstSuccess = false;
                                                                   }
                                                                   else
                                                                   {
                                                                       maxTime=Math.round(Float.parseFloat(durationList.get(j).get("time").toString()));
                                                                   }
                                                                   if(j==durationList.size()-1){
                                                                       reslutList.add(maxTime - minTime);
                                                                   }
                                                               }
                                                               else
                                                               {
                                                                   //Flase
                                                                   isFirstSuccess=true;
                                                                   reslutList.add(maxTime - minTime);
                                                                   minTime=maxTime=0;
                                                               }
                                                           }
                                                           int max = 0;
                                                           if(reslutList != null && reslutList.size() > 0){
                                                               max = (int) Collections.max(reslutList);
                                                           }
                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           taskCompletion = df.format((float) max / 60);
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //最大被发现距离
                                                   if(indicatorId == 50){
                                                       String side = "";
                                                       String target = "";
                                                       String sidePlatformId = "";
                                                       String sidePlatformName = "";
                                                       String sensorId = "";
                                                       String sensorName = "";
                                                       int platFormCount = 0;
                                                       int destroyPlatFormCount =0;
                                                       String targetPlatformId = "";
                                                       String targetPlatformName = "";
                                                       String weaponName = "" ;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置目标：可以配置到武器级别
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sensorId = systemCombatPlatformList.get(0).getSensorId();
                                                           sensorName = systemCombatPlatformList.get(0).getSensorName();

                                                           //配置探测方：可以配置到传感器级别
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                                                           targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorName(sensorName);
                                                           sensorDetectionAttempt.setSensorParentSide(side);
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetPlatformId);
                                                           sensorDetectionAttempt.setSensorType("Sonar");
                                                           //探测最远距离
                                                           taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionBeDistance(sensorDetectionAttempt);
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetPlatformId);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               StringBuffer sb = new StringBuffer();
                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   for (int j = 0; j < weaponIds.size(); j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //配置目标到武器
                                                                   taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionBeDistance(sensorDetectionAttempt);
                                                               }else{
                                                                   taskCompletion = "0.000";
                                                               }
                                                           }
                                                           if(taskCompletion == null || "".equals(taskCompletion)){
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //平台抗毁伤能力
                                                   if(indicatorId == 51){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String weaponName = "";
                                                       Integer destroyPlatFormCount = null;
                                                       Integer hitCount = null;
                                                       String sidePlatformId = "";
                                                       String targetID = "";
                                                       int number = 0;
                                                       String percent = "0.00";
                                                       String targetPlatformName ="";
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方 探测方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                                                           weaponName = systemCombatPlatformList.get(0).getWeaponName();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();


                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           weaponFired.setFiringUnitSide(side);
                                                           weaponFired.setFiringUnitID(sidePlatformId);

                                                           if(!"".equals(weaponName)){

                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                                                               WeaponEndgame weaponEndgame = new WeaponEndgame();
                                                               weaponEndgame.setExperId(experId + "");
                                                               weaponEndgame.setPlanId(planId + "");
                                                               weaponEndgame.setRunSeqNo(runSeqNo + "");
                                                               weaponEndgame.setParentFiringUnitID(sidePlatformId);
                                                               weaponEndgame.setWeaponName(weaponName);
                                                               weaponEndgame.setTargetSide(target);
                                                               weaponEndgame.setWeaponSide(side);
                                                               StringBuffer sb = new StringBuffer();

                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   number = weaponIds.size();
                                                                   for (int j = 0; j < number; j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   weaponEndgame.setWeaponID(weaponId);
                                                               }
                                                               hitCount = weaponEndgameDao.selectWeaponHitOrKillCount(weaponEndgame);
                                                               System.out.println(">>>>>>>>>>>>>平台抗毁伤能力<<<<<<<<<<<<<<<<<<<<");
                                                               //查询损伤伤值
                                                               List<Map<String,Object>> list = weaponEndgameDao.selectWeaponHitOrKillList(weaponEndgame);
                                                               if(list != null && list.size() > 0){
                                                                   double damageVaule = 0.00;
                                                                   for (int m = 0; m < list.size(); m++) {
//                                                                       if(list.size() == 1){
//                                                                           System.out.println("TargetDamagePts>>>>>>>>>>" + list.get(0).get("TargetDamagePts").toString());
//                                                                           percent = String.valueOf(Double.parseDouble(list.get(0).get("TargetDamagePts").toString().replace("%",""))*0.01);
//                                                                       }else{
//                                                                           String percent1 = "0.00";
//                                                                           double a = 0.00;
//                                                                           if(i != 0){
//                                                                               if(i > 0){
//                                                                                   percent1 = list.get(i-1).get("TargetDamagePts").toString();
//                                                                               }
//                                                                               a = Double.parseDouble(percent1.replace("%",""))*0.01;
//                                                                               String percent2 = list.get(i).get("TargetDamagePts").toString();
//                                                                               double b = Double.parseDouble(percent2.replace("%",""))*0.01;
//                                                                               BigDecimal b1 = new BigDecimal(a);
//                                                                               BigDecimal b2 = new BigDecimal(b);
//                                                                               damageVaule += b2.subtract(b1).doubleValue();
//                                                                           }
//                                                                       }
                                                                       if(list.size() == 1){
                                                                           percent = String.valueOf(Double.parseDouble(list.get(0).get("TargetDamagePts").toString().replace("%",""))*0.01);
                                                                       }else{
                                                                           String percent1 = "0.00";
                                                                           double a = 0.00;
                                                                           if(m != 0){
                                                                               if(m > 0){
                                                                                   percent1 = list.get(m-1).get("TargetDamagePts").toString();
                                                                               }
                                                                               a = Double.parseDouble(percent1.replace("%",""))*0.01;
                                                                               String percent2 = list.get(m).get("TargetDamagePts").toString();
                                                                               double b = Double.parseDouble(percent2.replace("%",""))*0.01;
                                                                               BigDecimal b1 = new BigDecimal(a);
                                                                               BigDecimal b2 = new BigDecimal(b);
                                                                               damageVaule += b2.subtract(b1).doubleValue();
                                                                           }
//                                                                           if(m == 0){
//                                                                               percent1 = "0";
//                                                                           }else{
//                                                                               percent1 = list.get(m-1).get("TargetDamagePts").toString();
//                                                                           }
//                                                                           String percent2 = list.get(m).get("TargetDamagePts").toString();
//                                                                           double a = Double.parseDouble(percent1.replace("%",""))*0.01;
//                                                                           double b = Double.parseDouble(percent2.replace("%",""))*0.01;
//                                                                           BigDecimal b1 = new BigDecimal(a);
//                                                                           BigDecimal b2 = new BigDecimal(b);
//                                                                           damageVaule += b2.subtract(b1).doubleValue();
                                                                       }
                                                                   }

                                                                   DecimalFormat df = new DecimalFormat("0.000");
                                                                   percent = df.format((float) (1 - damageVaule) / number);
                                                               }
                                                               DecimalFormat df = new DecimalFormat("0.000");
                                                               if(hitCount == null || hitCount == 0){
                                                                   taskCompletion = "0.000";
                                                               }else{
                                                                   if(percent == ""){
                                                                       taskCompletion = "0.000";
                                                                   }else{
                                                                       taskCompletion = df.format((float)Float.parseFloat(percent) / hitCount);
                                                                   }
                                                               }
                                                           }else{
                                                               //只选择平台
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //对目标最远拦截距离
                                                   if(indicatorId == 52){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String weaponName = "";
                                                       Integer destroyPlatFormCount = null;
                                                       Integer hitCount = null;
                                                       int number = 0;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方 探测方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           weaponFired.setFiringUnitSide(target);
                                                           weaponFired.setFiringUnitID(targetID);
                                                           weaponFired.setTargetContactActualUnitID(sidePlatformId);

                                                           if(!"".equals(weaponName)){
                                                               weaponFired.setWeaponClass(weaponName);
                                                               taskCompletion = weaponFiredDao.selectMaxStrikeRangeOfTheTarget(weaponFired);
                                                           }else{
                                                               taskCompletion = weaponFiredDao.selectMaxStrikeRangeOfTheTarget(weaponFired);
                                                           }
                                                           if(taskCompletion == null || "".equals(taskCompletion)){
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //对目标最近拦截距离
                                                   if(indicatorId == 53){
                                                       String side = "";
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       String sensorName = "";
                                                       String platformName = "";
                                                       String weaponName = "";
                                                       Integer destroyPlatFormCount = null;
                                                       Integer hitCount = null;
                                                       int number = 0;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方 探测方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           weaponFired.setFiringUnitSide(target);
                                                           weaponFired.setFiringUnitID(targetID);
                                                           weaponFired.setTargetContactActualUnitID(sidePlatformId);

                                                           if(!"".equals(weaponName)){
                                                               weaponFired.setWeaponClass(weaponName);
                                                               taskCompletion = weaponFiredDao.selectMinStrikeRangeOfTheTarget(weaponFired);
                                                           }else{
                                                               taskCompletion = weaponFiredDao.selectMinStrikeRangeOfTheTarget(weaponFired);
                                                           }
                                                           if(taskCompletion == null || "".equals(taskCompletion)){
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //对目标成功拦截数量
                                                   if(indicatorId == 54){
                                                       String side = "";
                                                       String platformName ="";
                                                       String sidePlatformId = "";
                                                       String target = "";
                                                       String targetID = "";
                                                       String targetPlatformName = "";
                                                       String weaponName = "";
                                                       int number = 0;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置探测方 探测方配置到平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           platformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标方 目标方配置到武器
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();//平台
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();

                                                           WeaponEndgame weaponEndgame = new WeaponEndgame();
                                                           weaponEndgame.setExperId(experId + "");
                                                           weaponEndgame.setPlanId(planId + "");
                                                           weaponEndgame.setRunSeqNo(runSeqNo + "");
                                                           weaponEndgame.setWeaponSide(side);
                                                           weaponEndgame.setTargetSide(target);
                                                           weaponEndgame.setParentFiringUnitID(sidePlatformId);
                                                           weaponEndgame.setTargetID(targetID);
                                                           //目标为平台
                                                           Integer a = weaponEndgameDao.selectInterceptNumber(weaponEndgame);
                                                           taskCompletion = String.valueOf(a==null?0:a);
                                                           //目标为武器
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetID);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               StringBuffer sb = new StringBuffer();
                                                               Integer b = 0;
                                                               if(weaponIds != null && weaponIds.size() > 0){
                                                                   number = weaponIds.size();
                                                                   for (int j = 0; j < number; j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   weaponEndgame.setTargetID(weaponId);
                                                                   b = weaponEndgameDao.selectInterceptNumber(weaponEndgame);
                                                               }else{
                                                                   b = 0;
                                                               }
                                                               taskCompletion = String.valueOf(b==null?0:b);
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //对目标漏防数量
                                                   if(indicatorId == 55){
                                                       int number = 0 ;
                                                       String side = "";
                                                       String sidePlatformName = "";
                                                       String sidePlatformId = "";
                                                       String target = "";
                                                       String targetID = "";
                                                       String targetplatformName = "";
                                                       String weaponName = "";
                                                       int hitCount = 0;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置拦截平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置来袭目标
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           targetplatformName = systemCombatPlatformList.get(1).getPlatformName();//平台
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();//武器

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                                           sensorDetectionAttempt.setExperId(experId + "");
                                                           sensorDetectionAttempt.setPlanId(planId + "");
                                                           sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                                                           sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                                                           sensorDetectionAttempt.setTargetID(targetID);

                                                           WeaponEndgame weaponEndgame = new WeaponEndgame();
                                                           weaponEndgame.setTargetID(targetID);
                                                           weaponEndgame.setParentFiringUnitID(sidePlatformId);
                                                           weaponEndgame.setExperId(experId + "");
                                                           weaponEndgame.setPlanId(planId + "");
                                                           weaponEndgame.setRunSeqNo(runSeqNo + "");
                                                           //选择到武器
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetID);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               StringBuffer sb = new StringBuffer();

                                                               if(weaponIds != null && weaponIds.size() > 1){
                                                                   number = weaponIds.size();
                                                                   for (int j = 0; j < number; j++) {
                                                                       sb.append(weaponIds.get(j)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   weaponEndgame.setTargetID(weaponId);
                                                                   sensorDetectionAttempt.setTargetID(weaponId);
                                                                   //发现目标数量
                                                                   number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount1(sensorDetectionAttempt);
                                                                   //拦截目标数量
                                                                   hitCount = weaponEndgameDao.selectWeaponHitCount(weaponEndgame);
                                                               }else{
                                                                   number = 0;
                                                                   hitCount = 0;
                                                               }
                                                           }else{
                                                               //发现目标数量
                                                               number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount1(sensorDetectionAttempt);
                                                               //拦截目标数量
                                                               hitCount = weaponEndgameDao.selectWeaponHitCount(weaponEndgame);
                                                           }
                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           taskCompletion = df.format(number - hitCount);
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //诱骗成功率
                                                   if(indicatorId == 56){
                                                       String side = "";
                                                       String sidePlatformName = "";
                                                       String sidePlatformId = "";
                                                       String target = "";
                                                       String targetID = "";
                                                       String targetplatformName = "";
                                                       String weaponName = "";
                                                       int platformCount = 0;
                                                       int interceptionsSuccessfulNumber = 0 ;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置诱骗平台
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                                                           sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                                                           //配置目标
                                                           target = systemCombatPlatformList.get(1).getSideName();
                                                           targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                                                           targetplatformName = systemCombatPlatformList.get(1).getPlatformName();//平台
                                                           weaponName = systemCombatPlatformList.get(1).getWeaponName();//武器

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           DecoyTowed decoyTowed = new DecoyTowed();
                                                           decoyTowed.setExperId(experId + "");
                                                           decoyTowed.setPlanId(planId + "");
                                                           decoyTowed.setRunSeqNo(runSeqNo + "");
                                                           decoyTowed.setFiringUnitID(sidePlatformId);
                                                           decoyTowed.setFiringUnitName(sidePlatformName);
                                                           decoyTowed.setFiringUnitSide(side);
                                                           decoyTowed.setbSuccess("");
                                                           if(!"".equals(weaponName)){
                                                               WeaponFired weaponFired = new WeaponFired();
                                                               weaponFired.setExperId(experId + "");
                                                               weaponFired.setPlanId(planId + "");
                                                               weaponFired.setRunSeqNo(runSeqNo + "");
                                                               weaponFired.setFiringUnitSide(target);
                                                               weaponFired.setFiringUnitID(targetID);
                                                               weaponFired.setWeaponClass(weaponName);
                                                               // 查询武器WeaponID
                                                               List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                                                               StringBuffer sb = new StringBuffer();
                                                               int number = 0;
                                                               if(weaponIds != null && weaponIds.size() > 1){
                                                                   number = weaponIds.size();
                                                                   for (int n = 0; n < number; n++) {
                                                                       sb.append(weaponIds.get(n)).append(",");
                                                                   }
                                                                   String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                                                                   decoyTowed.setTargetContactID(weaponId);
                                                               }
                                                           }
                                                           //平台释放数
                                                           platformCount = decoyTowedDao.selectDecoyTowedCount(decoyTowed);
                                                           decoyTowed.setbSuccess("True");
                                                           //拦截成功数量
                                                           interceptionsSuccessfulNumber  = decoyTowedDao.selectDecoyTowedCount(decoyTowed);
                                                           if(platformCount == 0){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               DecimalFormat df = new DecimalFormat("0.000");
                                                               taskCompletion = df.format(interceptionsSuccessfulNumber / platformCount);
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //效费比
                                                   if(indicatorId == 57){
                                                       String side = "";
                                                       String target = "";
                                                       float sideValue = 0;
                                                       float targetValue = 0;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           //配置推演方
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           //配置目标方
                                                           target = systemCombatPlatformList.get(1).getSideName();

                                                           InitOrderBattle initOrderBattle = new InitOrderBattle();
                                                           initOrderBattle.setExperId(experId);
                                                           initOrderBattle.setPlanId(planId);
                                                           initOrderBattle.setRunSeqNo(runSeqNo);
                                                           initOrderBattle.setUnitSide(side);

                                                           WeaponFired weaponFired = new WeaponFired();
                                                           weaponFired.setExperId(experId + "");
                                                           weaponFired.setPlanId(planId + "");
                                                           weaponFired.setRunSeqNo(runSeqNo + "");
                                                           weaponFired.setFiringUnitSide(side);

                                                           DecoyTowed decoyTowed = new DecoyTowed();
                                                           decoyTowed.setExperId(experId + "");
                                                           decoyTowed.setPlanId(planId + "");
                                                           decoyTowed.setRunSeqNo(runSeqNo + "");
                                                           decoyTowed.setFiringUnitSide(side);

                                                           //我方战损
                                                           String sideUnitValue = initorderBattleDao.selectBattleDamageInfo(initOrderBattle);
                                                           //我方武器消耗费用
                                                           String sideWeaponValue = weaponFiredDao.selectWeaponsConsumption(weaponFired);
                                                           //我方诱饵
                                                           String sideBaitValue = decoyTowedDao.selectDecoyTowedInfo(decoyTowed);

                                                           //敌方
                                                           initOrderBattle.setUnitSide(target);
                                                           weaponFired.setFiringUnitSide(target);
                                                           decoyTowed.setFiringUnitSide(target);
                                                           //敌方战损
                                                           String targetUnitValue = initorderBattleDao.selectBattleDamageInfo(initOrderBattle);
                                                           //敌方武器消耗费用
                                                           String targetWeaponValue = weaponFiredDao.selectWeaponsConsumption(weaponFired);
                                                           //敌方诱饵
                                                           String targetBaitValue = decoyTowedDao.selectDecoyTowedInfo(decoyTowed);
                                                           DecimalFormat df = new DecimalFormat("0.000");
                                                           sideValue = Float.valueOf(sideUnitValue == null ? "0": sideUnitValue) + Float.valueOf(sideWeaponValue  == null ? "0": sideWeaponValue) + Float.valueOf(sideBaitValue  == null ? "0": sideBaitValue);
                                                           targetValue = Float.valueOf(targetUnitValue  == null ? "0": targetUnitValue) + Float.valueOf(targetWeaponValue  == null ? "0": targetWeaponValue) + Float.valueOf(targetBaitValue  == null ? "0": targetBaitValue);
                                                           if(String.valueOf(sideValue).equals("0.0")){
                                                               taskCompletion = "0.000";
                                                           }else{
                                                               taskCompletion = df.format(targetValue / sideValue);
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }
                                                   //交换比
                                                   if(indicatorId == 58){
                                                       String side = "";
                                                       //配置被打击平台 配置到平台
                                                       String target = "";
                                                       int platFormCount = 0;
                                                       int destroyPlatFormCount =0;
                                                       if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                                                           side = systemCombatPlatformList.get(0).getSideName();
                                                           //配置被打击平台 配置到平台
                                                           target = systemCombatPlatformList.get(1).getSideName();

                                                           //按项目、方案、运行次数 计算每个方案的值
                                                           FinishOrderBattle finishOrderBattle = new FinishOrderBattle();
                                                           finishOrderBattle.setExperId(experId);
                                                           finishOrderBattle.setPlanId(planId);
                                                           finishOrderBattle.setRunSeqNo(runSeqNo);
                                                           finishOrderBattle.setUnitSide(side);
                                                           //我方死亡数量
                                                           platFormCount = finishOrderBattleDao.selectSideDestroyCount(finishOrderBattle);
                                                           finishOrderBattle.setUnitSide(target);
                                                           //敌方死亡数量
                                                           destroyPlatFormCount = finishOrderBattleDao.selectTargetDestroyCount(finishOrderBattle);
                                                           DecimalFormat df = new DecimalFormat("0.000");

                                                           if(destroyPlatFormCount != 0){
                                                               taskCompletion = df.format((float) platFormCount / destroyPlatFormCount);
                                                           }else{
                                                               taskCompletion = "0.000";
                                                           }
                                                       }else{
                                                           taskCompletion = "0.000";
                                                       }
                                                   }

                                                   BigDecimal result = new BigDecimal(0);
                                                   result = new BigDecimal(taskCompletion);
                                                   BigDecimal score = result;

                                                   //保存敏感因素计算结果，不要权重和效用函数
                                                   SystemSensitiveAnalysisResult systemSensitiveAnalysisResult = new SystemSensitiveAnalysisResult();
                                                   systemSensitiveAnalysisResult.setTemplateLineId((Integer) mapList.get(i).get("id"));
                                                   systemSensitiveAnalysisResult.setExperId(experId);
                                                   systemSensitiveAnalysisResult.setPlanId(planId);
                                                   systemSensitiveAnalysisResult.setRunSeqNo(runSeqNo);
                                                   systemSensitiveAnalysisResult.setScore(score);
                                                   systemSensitiveAnalysisResult.setEstimateSystemId(estimateSystemId);
                                                   systemSensitiveAnalysisResult.setTemplateLineId(templateLineId);

                                                   systemSensitiveAnalysisResultDao.insertSystemSensitiveAnalysisResult(systemSensitiveAnalysisResult);

                                                   EstimateSystemResult estimateSystemResult = new EstimateSystemResult();
                                                   estimateSystemResult.setTemplateLineId((Integer) mapList.get(i).get("id"));
                                                   estimateSystemResult.setExperId(experId);
                                                   estimateSystemResult.setPlanId(planId);
                                                   estimateSystemResult.setRunSeqNo(runSeqNo);
                                                   if (mapList.get(i).get("weight") != null) {
                                                       estimateSystemResult.setWeight(new BigDecimal(mapList.get(i).get("weight") + ""));
                                                   }
                                                   //效用函数
                                                   if (mapList.get(i).get("nodeFunction") != null) {
                                                       if (mapList.get(i).get("nodeFunction").toString().equals("2")) {
                                                           BigDecimal badValue = new BigDecimal("0");
                                                           BigDecimal goodValue = new BigDecimal("100");
                                                           if (mapList.get(i).get("badValue") != null) {
                                                               badValue = new BigDecimal(mapList.get(i).get("badValue").toString());
                                                           }
                                                           if (mapList.get(i).get("goodValue") != null) {
                                                               goodValue = new BigDecimal(mapList.get(i).get("goodValue").toString());
                                                           }
                                                           //满意值大于不满意值
                                                           if (goodValue.compareTo(badValue) == 1) {
                                                               //计算出来的结果大于等于满意值则为100，小于等于不满意值则为0,否则根据斜率计算
                                                               if (result.compareTo(goodValue) == 1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == -1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else {
                                                                   //分数=（计算出来的结果-不满意值）*100/（满意值-不满意值）
                                                                   score = ((result.subtract(badValue)).multiply(new BigDecimal(100))).divide((goodValue.subtract(badValue)), 4);
                                                               }
                                                           }
                                                           //满意值小于不满意值
                                                           else if (goodValue.compareTo(badValue) == -1) {
                                                               //计算出来的结果小于等于满意值则为满意值，大于等于不满意值则为不满意值,否则根据斜率计算
                                                               if (result.compareTo(goodValue) == -1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == 1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else {
                                                                   //分数=（计算出来的结果-不满意值）*100/（满意值-不满意值）
                                                                   score = ((result.subtract(badValue)).multiply(new BigDecimal(100))).divide((goodValue.subtract(badValue)), 4);
                                                               }
                                                           } else {
                                                               score = goodValue;
                                                           }

                                                       } else if (mapList.get(i).get("nodeFunction").toString().equals("1")) {
                                                           BigDecimal badValue = new BigDecimal("0");
                                                           BigDecimal goodValue = new BigDecimal("100");
                                                           BigDecimal turnValue = new BigDecimal("50");
                                                           BigDecimal turnWorkValue = new BigDecimal("50");
                                                           if (mapList.get(i).get("badValue") != null) {
                                                               badValue = new BigDecimal(mapList.get(i).get("badValue").toString());
                                                           }
                                                           if (mapList.get(i).get("goodValue") != null) {
                                                               goodValue = new BigDecimal(mapList.get(i).get("goodValue").toString());
                                                           }
                                                           if (mapList.get(i).get("turnValue") != null) {
                                                               turnValue = new BigDecimal(mapList.get(i).get("turnValue").toString());
                                                           }
                                                           if (mapList.get(i).get("turnWorkValue") != null) {
                                                               turnWorkValue = new BigDecimal(mapList.get(i).get("turnWorkValue").toString());
                                                           }
                                                           //满意值大于不满意值
                                                           if (goodValue.compareTo(badValue) == 1) {
                                                               //计算出来的结果大于等于满意值则为满意值，小于等于不满意值则为不满意值,然后和折点比较，根据斜率计算
                                                               if (result.compareTo(goodValue) == 1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == -1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else if (result.compareTo(turnValue) == 0) {
                                                                   score = turnWorkValue;
                                                               } else if (result.compareTo(turnValue) == -1) {
                                                                   //小于折点则用不满意和折点之间的斜率计算
                                                                   //折点效能值*(计算出来的结果-不满意值)/(折点值-不满意值)
                                                                   score = (turnWorkValue.multiply(result.subtract(badValue))).divide(turnValue.subtract(badValue), 4);
                                                               } else {
                                                                   //(100-turnWork)*(result-turnValue)/(goodValue-turnValue) +turnValue
                                                                   score = (((new BigDecimal(100).subtract(turnWorkValue)).multiply((result.subtract(turnValue)))).divide(goodValue.subtract(turnValue), 4)).add(turnWorkValue);
                                                               }
                                                           }  //满意值小于不满意值
                                                           else if (goodValue.compareTo(badValue) == -1) {
                                                               //计算出来的结果大于等于满意值则为满意值，小于等于不满意值则为不满意值,然后和折点比较，根据斜率计算
                                                               if (result.compareTo(goodValue) == 1 || result.compareTo(goodValue) == 0) {
                                                                   score = new BigDecimal(100);
                                                               } else if (result.compareTo(badValue) == -1 || result.compareTo(badValue) == 0) {
                                                                   score = new BigDecimal(0);
                                                               } else if (result.compareTo(turnValue) == 0) {
                                                                   score = turnWorkValue;
                                                               } else if (result.compareTo(turnValue) == -1) {
                                                                   //小于折点则用满意值和折点之间的斜率计算
                                                                   //(turnValue-result)*(100-turnWork)/(turnValue-goodValue)+turnWork
                                                                   score = turnValue.subtract(result).multiply(new BigDecimal(100).subtract(turnWorkValue)).divide(turnValue.subtract(goodValue), 4).add(turnWorkValue);
                                                               } else {
                                                                   //(badValue-result)*turnWork/(badValue-turnValue)
                                                                   score = badValue.subtract(result).multiply(turnWorkValue).divide(badValue.subtract(turnValue), 4);
                                                               }
                                                           } else {
                                                               score = goodValue;
                                                           }
                                                       }
                                                   }
                                                   estimateSystemResult.setScore(score);
                                                   estimateSystemResult.setEstimateSystemId(estimateSystemId);
                                                   estimateSystemResult.setTemplateLineId(templateLineId);
                                                   estimateSystemDao.insertEstimateSystemResult(estimateSystemResult);
                                               }
                                           }
                                       }
                                   }
                                   for (int i = 0; i < mapList.size(); i++) {
                                       if (mapList.get(i).get("expression") == null) {
                                           BigDecimal weight = null;
                                           if (mapList.get(i).get("weight") != null) {
                                               weight = new BigDecimal(mapList.get(i).get("weight") + "");
                                           }
                                           getNodeScore((Integer) mapList.get(i).get("id"), estimateSystemId, weight,experId);
                                       }
                                   }
                               } catch (Exception e) {
                                   estimateSystem.setStatus("-1");
                               }
                               estimateSystem.setStatus("1");
                               estimateSystemDao.updateEstimateSystem(estimateSystem);
                           }
                       }

        );
        return estimateSystem;
    }

    /**
     * 根据实验参数查询筛选对应的实验结果
     *
     * @param estimateResultParamDto
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    @Override
    public Map<String, Object> selectExperResultByParams(EstimateResultParamDto estimateResultParamDto) {
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("info", estimateSystemDao.selectExperResultByParams(estimateResultParamDto));
        resultMap.put("statistics", estimateSystemDao.selectExperResultByParamsCount(estimateResultParamDto));

        return resultMap;
    }

    /**
     * 递归将没有指标的结点根据子节点写入值
     *
     * @param templateLineId
     * @author Ly
     * @date 2021-04-27
     */
    public void getNodeScore(Integer templateLineId, Integer estimateSystemId, BigDecimal weight,int experId) {
        EstimateSystemResult estimateSystemResult = new EstimateSystemResult();
        estimateSystemResult.setTemplateLineId(templateLineId);
        estimateSystemResult.setEstimateSystemId(estimateSystemId);
        estimateSystemResult.setExperId(experId);
        List<EstimateSystemResult> resultList = estimateSystemDao.getEstimateSystemResult(estimateSystemResult);

        //根据模板行ID，查找是否已插入，没有插入则递归获取分数
        if (resultList == null || resultList.size() == 0) {
            //查找子节点
            SystemIndicatorTemplateLine systemIndicatorTemplateLine = new SystemIndicatorTemplateLine();
            systemIndicatorTemplateLine.setParentId(templateLineId);
            List<Map<String, Object>> mapList = templateManagementDao.listIndicatorDataByTemplateID(systemIndicatorTemplateLine);
            if (mapList != null && mapList.size() > 0) {
                for (int i = 0; i < mapList.size(); i++) {
                    boolean loop = true;
                    //查找子节点是否写入，写入则根据子节点算他应该写入的值
                    while (loop) {
                        estimateSystemResult = new EstimateSystemResult();
                        estimateSystemResult.setTemplateLineId(Integer.parseInt(mapList.get(i).get("id").toString()));
                        estimateSystemResult.setEstimateSystemId(estimateSystemId);
                        resultList = estimateSystemDao.getEstimateSystemResult(estimateSystemResult);
                        SystemIndicatorTemplateLine systemIndicatorTemplateLine1 = new SystemIndicatorTemplateLine();
                        systemIndicatorTemplateLine1.setId(templateLineId);
                        List<Map<String, Object>> mapList1 = templateManagementDao.listIndicatorDataByTemplateID(systemIndicatorTemplateLine1);
                        if (mapList1.get(0).get("weight") != null) {
                            weight = new BigDecimal(mapList1.get(0).get("weight") + "");
                        }
                        if ((resultList == null || resultList.size() == 0) && mapList.get(i).get("indicatorId") == null) {
                            getNodeScore(Integer.parseInt(mapList.get(i).get("id").toString()), estimateSystemId, weight,experId);
                        } else if ((resultList == null || resultList.size() == 0) && mapList.get(i).get("indicatorId") != null) {
                            loop = false;
                        } else {
                            for (int k = 0; k < resultList.size(); k++) {
                                estimateSystemResult.setPlanId(resultList.get(k).getPlanId());
                                estimateSystemResult.setExperId(resultList.get(k).getExperId());
                                estimateSystemResult.setRunSeqNo(resultList.get(k).getRunSeqNo());
                                estimateSystemResult.setTemplateLineId(templateLineId);
                                //根据模板行ID，实验、方案、运行次数查询是否存在，存在则更新，不存在插入
                                List<EstimateSystemResult> resultList1 = estimateSystemDao.getEstimateSystemResult(estimateSystemResult);
                                if (resultList1 == null || resultList1.size() == 0) {
                                    EstimateSystemResult estimateSystemResult1 = new EstimateSystemResult();
                                    estimateSystemResult1.setRunSeqNo(resultList.get(k).getRunSeqNo());
                                    estimateSystemResult1.setPlanId(resultList.get(k).getPlanId());
                                    estimateSystemResult1.setExperId(resultList.get(k).getExperId());
                                    estimateSystemResult1.setTemplateLineId(templateLineId);
                                    estimateSystemResult1.setScore(resultList.get(k).getScore().multiply(resultList.get(k).getWeight()));
                                    estimateSystemResult1.setWeight(weight);
                                    estimateSystemResult1.setEstimateSystemId(estimateSystemId);
//                                    estimateSystemResult1.setCreateUser(userId);
                                    estimateSystemDao.insertEstimateSystemResult(estimateSystemResult1);
                                } else {
                                    BigDecimal score = resultList1.get(0).getScore();
                                    BigDecimal score1 = resultList.get(k).getScore().setScale(3, RoundingMode.HALF_UP).multiply(resultList.get(k).getWeight());
                                    estimateSystemDao.updateEstimateSystemResult(resultList1.get(0).getId(),  score.add(score1));
                                }
                            }
                            loop = false;
                        }
                    }

                }
            }
        }
    }

    /**
     * 截取2个字符串中间的字符
     *
     * @param str
     * @param strStart
     * @param strEnd
     * @return
     */
    public static String subSqlString(String str, String strStart, String strEnd) {
        int strStartIndex = str.indexOf(strStart);
        int strEndIndex = str.indexOf(strEnd);
        String result = str.substring(strStartIndex, strEndIndex).substring(strStart.length());
        return result;
    }

    /**
     * 查询评估体系列表
     *
     * @return
     * @date 2021-04-18
     * @author Ly
     */
    @Override
    public List<EstimateSystemExt> getEstimateSystem() {
        return estimateSystemDao.getEstimateSystem();
    }

    /**
     * 删除评估体系，软删除
     *
     * @param estimateSystem
     * @return
     * @author Ly
     * @date 2021-04-16
     */
    @Override
    public boolean deleteEstimateSystem(EstimateSystem estimateSystem) {
        try {
            estimateSystemDao.deleteEstimateSystem(estimateSystem.getId());
            estimateSystemDao.deleteEstimateSystemResult(estimateSystem);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * 更新评估体系
     *
     * @param estimateSystem
     * @return
     * @author Ly
     * @date 2021-04-27
     */
    @Override
    public boolean updateEstimateSystem(EstimateSystem estimateSystem) {
        try {
            int num = estimateSystemDao.updateEstimateSystem(estimateSystem);
            if(num > 0){
//                estimateSystemDao.deleteEstimateSystemResult(estimateSystem);
                systemSensitiveAnalysisResultDao.deleteSystemSensitiveAnalysisResult(estimateSystem);
//                this.calculateEstimateSystem(estimateSystem);
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * 新增体系分析设置
     *
     * @param estimateSystemSet
     * @return
     * @author Ly
     * @date 2021-04-18
     */
    @Override
    public EstimateSystemSet insertEstimateSystemSet(EstimateSystemSet estimateSystemSet) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        if (jwtUtil.getUserFromToken(request) != null) {
            Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
            if(isOpen == 1){
                userId = jwtUtil.getUserFromToken(request).getAccount();
            }
        }
        estimateSystemSet.setCreateUser(userId);
        estimateSystemDao.insertEstimateSystemSet(estimateSystemSet);
        return estimateSystemSet;
    }

    /**
     * 删除体系分析设置
     *
     * @param estimateSystemSet
     * @return
     * @author Ly
     * @date 2021-04-18
     */
    @Override
    public boolean deleteEstimateSystemSet(EstimateSystemSet estimateSystemSet) {
        try {
            estimateSystemDao.deleteEstimateSystemSet(estimateSystemSet);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * 更新体系分析设置
     *
     * @param estimateSystemSet
     * @return
     * @author Ly
     * @date 2021-04-18
     */
    @Override
    public EstimateSystemSet updateEstimateSystemSet(EstimateSystemSet estimateSystemSet) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        if (jwtUtil.getUserFromToken(request) != null) {
            Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
            if(isOpen == 1){
                userId = jwtUtil.getUserFromToken(request).getAccount();
            }
        }
        estimateSystemSet.setUpdateUser(userId);
        estimateSystemDao.updateEstimateSystemSet(estimateSystemSet);
        return estimateSystemSet;
    }

    /**
     * 灵敏度分析计算
     *@author 徐佩
     *@date 2022/2/15 14:40
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public Map<String, Object> getSensitivityAnalysis(String request) {
        Map<String, Object> map = new HashMap<>();
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            //获取所有方案中参数的效能值
            List<Map<String,Object>> list = objectMapper.readValue(request, List.class);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                //todo 计算规则
            }
            map.put("sensitiveNumber","");
        }catch (Exception e){
            e.printStackTrace();
        }
        return map;
    }

    @Override
    public List<Map<String,Object>> queryConfigurationInfo(String request) {
        List<Map<String,Object>> list = new ArrayList<>();
        List<Map<String,Object>> listTemp = new ArrayList<Map<String,Object>>();
        try {
            //获取实验id
            Map<String, Object> map1 = objectMapper.readValue(request, Map.class);
            Integer type = Integer.valueOf(map1.get("type").toString());
            Integer experId = Integer.valueOf(map1.get("experId").toString());
            String side = map1.get("side").toString();
//            String unitType = map1.get("unitType").toString();
            String unitID = map1.get("unitID").toString();
            //查询推演方
            if(type == 1){
                list = initorderBattleDao.selectSideInfo(experId);
            }
            //查询平台
            if(type == 2){
                list = initorderBattleDao.selectPlatFormInfo(experId,side);
            }
            //查询武器
            if(type == 3){
                listTemp = unitLoadoutWeaponsDao.selectWeaponsInfo(experId,side,unitID);
                for (int i = 0; i < listTemp.size(); i++) {
                    if(listTemp.get(i) != null){
                        list.add(listTemp.get(i));
                    }
                }
            }
            //查询传感器
            if(type == 4){
                list = unitSensorsDao.selectSensorsInfo(experId,side,unitID);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }
    /**
     * 修改配置信息列表
     *@author 徐佩
     *@date 2022/10/9 15:10
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    @Override
    public boolean addConfigurationListInfo(List<Map<String,Object>> systemCombatPlatformList) {
        int num = 0;
        for (int i = 0; i < systemCombatPlatformList.size(); i++) {
            SystemCombatPlatform systemCombatPlatform = new SystemCombatPlatform();
            int id = Integer.valueOf(systemCombatPlatformList.get(i).get("id").toString());
            systemCombatPlatform.setExperId(Integer.valueOf(systemCombatPlatformList.get(i).get("experId").toString()));
            systemCombatPlatform.setIndicatorId(Integer.valueOf(systemCombatPlatformList.get(i).get("indicatorId").toString()));
            systemCombatPlatform.setSideName(systemCombatPlatformList.get(i).get("sideName").toString());
            systemCombatPlatform.setWeaponId(systemCombatPlatformList.get(i).get("weaponId").toString());
            systemCombatPlatform.setWeaponName(systemCombatPlatformList.get(i).get("weaponName").toString());
            systemCombatPlatform.setPlatformId(systemCombatPlatformList.get(i).get("platformId").toString());
            systemCombatPlatform.setPlatformName(systemCombatPlatformList.get(i).get("platformName").toString());
            systemCombatPlatform.setSensorId(systemCombatPlatformList.get(i).get("sensorId").toString() == null ? "":systemCombatPlatformList.get(i).get("sensorId").toString());
            systemCombatPlatform.setSensorName(systemCombatPlatformList.get(i).get("sensorName").toString() == null ? "":systemCombatPlatformList.get(i).get("sensorName").toString());
            systemCombatPlatform.setType(Integer.valueOf(systemCombatPlatformList.get(i).get("type").toString()));
            systemCombatPlatform.setNodeKey(systemCombatPlatformList.get(i).get("nodeKey").toString());
            if(id == -1 ){
                num = systemCombatPlatformDao.insert(systemCombatPlatform);
            }else{
                systemCombatPlatform.setId(id);
                num = systemCombatPlatformDao.updateByPrimaryKey(systemCombatPlatform);
            }
        }
        return num > 0;
    }
    /**
     * 修改配置列表信息
     *@author 徐佩
     *@date 2022/10/9 15:22
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemCombatPlatform>
     */
    @Override
    public List<SystemCombatPlatform> queryConfigurationListInfo(SystemCombatPlatform systemCombatPlatform) {
        return systemCombatPlatformDao.selectByPrimaryKey(systemCombatPlatform);
    }

    /**
     * 删除配置列表信息
     *@author 徐佩
     *@date 2022/10/9 15:27
     *@param
     *@return boolean
     */
    @Override
    public boolean deleteConfigurationListInfo(SystemCombatPlatform systemCombatPlatform) {
        int num = systemCombatPlatformDao.deleteSystemCombatPlatformById(systemCombatPlatform);
        return num > 0;
    }
    /**
     * 查询单个指标计算结果列表
     *@author 徐佩
     *@date 2022/10/11 15:27
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorCountResult>
     */
    @Override
    public List<SystemIndicatorCountResult> querySingleIndexListInfo(SystemIndicatorCountResult systemIndicatorCountResult) {
        return systemIndicatorCountResultDao.selectByPrimaryKey(systemIndicatorCountResult);
    }

    /**
     * 单指标计算
     *@author 徐佩
     *@date 2022/10/11 19:48
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public Map<String, Object> singeIndexInfo(SystemCombatPlatformDto systemCombatPlatformDto) {
        Map<String, Object> resultMap = new HashMap<>();
        int id = systemCombatPlatformDto.getIndicatorId();
        int experId = systemCombatPlatformDto.getExperId();
        String nodeKey = systemCombatPlatformDto.getNodeKey();
        List<Map<String, Object>> experDisList = experimentDisDao.selectExperDisByexperId(experId + "");

        SystemCombatPlatform systemCombatPlatform = new SystemCombatPlatform();
        systemCombatPlatform.setIndicatorId(id);
        systemCombatPlatform.setNodeKey(nodeKey);
        systemCombatPlatform.setExperId(experId);
        SystemIndicatorCountResult systemIndicatorCountResult = new SystemIndicatorCountResult();
        systemIndicatorCountResult.setNodeKey(nodeKey);
        systemIndicatorCountResult.setExperId(experId);
        systemIndicatorCountResult.setIndicatorId(id);
        //删除指标计算结果
        systemIndicatorCountResultDao.deleteSystemIndicatorCountResultformById(systemIndicatorCountResult);
        //查询配置信息
        List<SystemCombatPlatform>  systemCombatPlatformList = systemCombatPlatformDao.selectSystemCombatPlatformByNodeKey(systemCombatPlatform);
        // 任务完成度
        if(id == 24){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "";
                int platFormCount = 0;
                Integer destroyPlatFormCount = null;
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //按项目、方案、运行次数 计算每个方案的值
                    //配置推演方
                    side = systemCombatPlatformList.get(0).getSideName();
                    //配置目标方
                    target = systemCombatPlatformList.get(1).getSideName();
                    //按项目、方案、运行次数 计算每个方案的值
                    InitOrderBattle initOrderBattle = new InitOrderBattle();
                    initOrderBattle.setExperId(experId);
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    initOrderBattle.setPlanId(planId);
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    initOrderBattle.setRunSeqNo(runSeqNo);
                    initOrderBattle.setUnitSide(target);
                    //计算敌方初始单元数量
                    platFormCount = initorderBattleDao.selectPlatFormCount(initOrderBattle);
                    //敌方被摧毁的平台数量
                    destroyPlatFormCount = finishOrderBattleDao.selectDestroyPlatFormCount(initOrderBattle);
                    DecimalFormat df = new DecimalFormat("0.000");

                    if(platFormCount ==0){
                        platFormCount = 0;
                        taskCompletion = "0.000";
                    }else{
                        taskCompletion = df.format((float) destroyPlatFormCount / platFormCount);
                    }
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                systemIndicatorCountResult1.setTarget(target);
                systemIndicatorCountResult1.setTargetPlatformNum(platFormCount);
                systemIndicatorCountResult1.setTargetDestroyedPlatformNum(destroyPlatFormCount);
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //自主发现概率
        if(id == 25){
            this.probabilityOfDiscovery(experDisList,id,experId,nodeKey,systemCombatPlatformList,"");
        }
        //被敌发现概率
        if(id == 26){
            this.probabilityOfDiscovery(experDisList,id,experId,nodeKey,systemCombatPlatformList,"");
        }
        //打击成功率
        if(id == 27){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "";
                int platFormCount = 0;
                String sensorName = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                Integer hitCount = null;
                int number = 0;
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //打击方 打击方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    sensorName = systemCombatPlatformList.get(0).getSensorName();
                    String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponFired.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    if(!"".equals(weaponName)){
                        weaponFired.setRunSeqNo(runSeqNo + "");
                        weaponFired.setFiringUnitSide(target);
                        weaponFired.setFiringUnitID(targetID);
                        weaponFired.setWeaponClass(weaponName);
                        weaponFired.setTargetContactActualUnitSide(side);

                        //平台对目标发射武器
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                        //武器命中数量
                        WeaponEndgame weaponEndgame = new WeaponEndgame();
                        weaponEndgame.setParentFiringUnitID(sidePlatformId);
                        weaponEndgame.setWeaponName(weaponName);
                        weaponEndgame.setTargetSide(target);
                        weaponEndgame.setWeaponSide(side);
                        weaponEndgame.setExperId(experId + "");
                        StringBuffer sb = new StringBuffer();

                        if(weaponIds != null && weaponIds.size() > 0){
                            number = weaponIds.size();
                            for (int i = 0; i < number; i++) {
                                sb.append(weaponIds.get(i)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            weaponEndgame.setWeaponID(weaponId);
                            //武器命中数量
                            hitCount = weaponEndgameDao.selectWeaponHitCount(weaponEndgame);
                            if(hitCount == null){
                                hitCount = 0;
                            }
                        }else{
                            hitCount = 0;
                        }
                    }
                    DecimalFormat df = new DecimalFormat("0.000");
                    if(number == 0){
                        taskCompletion = "0.000";
                    }else{
                        taskCompletion = df.format((float) hitCount / number);
                    }
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //打击目标用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                //朝目标发射的武器数量
                systemIndicatorCountResult1.setTargetWeaponNum(number);
                //命中目标的武器数量
                systemIndicatorCountResult1.setHitTargetWeaponNum(hitCount);
                if(weaponName == null || "".equals(weaponName)){
                    //目标名称
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    //目标名称
                    systemIndicatorCountResult1.setTarget(weaponName);
                }
                //打击成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //防御成本
        if(id == 28){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "";
                int platFormCount = 0;
                String sensorName = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                Integer hitCount = null;
                int number = 0;
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置打击平台 打击方配置到武器
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    weaponName = systemCombatPlatformList.get(0).getWeaponName();

                    //配置防御方信息 目标方配置到平台
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponFired.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(side);
                    weaponFired.setFiringUnitID(sidePlatformId);
                    weaponFired.setWeaponClass(weaponName);
                    weaponFired.setTargetContactActualUnitID(targetID);

                    //平台对目标发射武器
                    List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                    //武器命中数量
                    WeaponEndgame weaponEndgame = new WeaponEndgame();
                    weaponEndgame.setParentFiringUnitID(sidePlatformId);
                    weaponEndgame.setWeaponName(weaponName);
                    weaponEndgame.setTargetID(targetID);
                    weaponEndgame.setExperId(experId + "");

                    StringBuffer sb = new StringBuffer();
                    if(weaponIds.size() > 0){
                        number = weaponIds.size();
                        for (int i = 0; i < number; i++) {
                            sb.append(weaponIds.get(i)).append(",");
                        }
                        String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                        weaponEndgame.setWeaponID(weaponId);
                        //武器命中数量
                        hitCount = weaponEndgameDao.selectWeaponHitCount(weaponEndgame);
                        if(hitCount == null){
                            hitCount = 0;
                        }
                    }else{
                        hitCount = 0;
                    }

                    DecimalFormat df = new DecimalFormat("0.000");
                    if(number == 0){
                        taskCompletion = "0.000";
                    }else{
                        taskCompletion = df.format((float) (number - hitCount)/number);
                    }
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //打击目标用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                //朝目标发射的武器数量
                systemIndicatorCountResult1.setTargetWeaponNum(number);
                //命中目标的武器数量
                systemIndicatorCountResult1.setHitTargetWeaponNum(hitCount);
                //目标名称
                systemIndicatorCountResult1.setTarget(targetPlatformName);
                //打击成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //规避摆脱概率
        if(id == 29){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                int platFormCount = 0;
                String sensorName = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                int number = 0;
                String taskComplete = "0";
                String targetplatformName = "";
                String destroyProbability = "";
                String detectionProbability = "";
                String sidePlatformId ="";
                String probeTargetName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >2){
                    //配置被打击和探测平台 打击方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    weaponName = systemCombatPlatformList.get(0).getWeaponName();

                    //配置打击平台 配置到平台
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetplatformName  = systemCombatPlatformList.get(1).getPlatformName();//平台

                    //配置探测平台 配置到平台
                    String probeTarget = systemCombatPlatformList.get(2).getSideName();
                    String probeTargetID = systemCombatPlatformList.get(2).getPlatformId();//平台
                    probeTargetName = systemCombatPlatformList.get(2).getPlatformName();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    sensorDetectionAttempt.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    sensorDetectionAttempt.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                    sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                    sensorDetectionAttempt.setTargetID(targetID);
                    //发现过敌方某平台数量
                    int count = sensorDetectionAttemptDao.selectFindEnemyPlatform(sensorDetectionAttempt);

                    if(!"".equals(weaponName)){
                        WeaponFired weaponFired = new WeaponFired();
                        weaponFired.setExperId(experId + "");
                        weaponFired.setPlanId(planId + "");
                        weaponFired.setRunSeqNo(runSeqNo + "");
                        weaponFired.setFiringUnitSide(side);
                        weaponFired.setFiringUnitID(sidePlatformId);
                        weaponFired.setWeaponClass(weaponName);
                        //查询武器WeaponID
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                        StringBuffer sb = new StringBuffer();
                        if(weaponIds != null && weaponIds.size() > 0){
                            for (int n = 0; n < weaponIds.size(); n++) {
                                sb.append(weaponIds.get(n)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            sensorDetectionAttempt.setTargetID(weaponId);
                            //探测到目标的数量
                            number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                        }else{
                            number = 0;
                        }
                    }else{
                        sensorDetectionAttempt.setTargetID(targetID);
                        //探测到目标的数量
                        number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                    }

                    DecimalFormat df = new DecimalFormat("0.000");

                    //被探测概率
                    if(number == 0){
                        detectionProbability = "0";
                    }else{
                        detectionProbability =  df.format((float) number / count);
                    }

                    FinishOrderBattle finishOrderBattle = new FinishOrderBattle();
                    finishOrderBattle.setExperId(experId);
                    finishOrderBattle.setPlanId(planId);
                    finishOrderBattle.setRunSeqNo(runSeqNo);
                    //被打击平台
                    finishOrderBattle.setUnitID(targetID);
                    // 平台数量
                    String [] pNuber = platformName.split(",");
                    int platformNum = pNuber.length;
                    //平台被摧毁的次数
                    platFormCount = finishOrderBattleDao.selectPlatformDestroyCount(finishOrderBattle);

                    //被摧毁概率
                    if(platformNum == 0){
                        destroyProbability = "0";
                    }else{
                        destroyProbability =  df.format((float) platFormCount / platformNum);
                    }
                    float fx = (float) 0;
                    if(number != 0){
                        //被发现概率
                        fx = (float) count / number;
                    }
                    float ch = (float) 0;
                    if(platformNum != 0){
                        //摧毁次数
                        ch = (float) platFormCount / platformNum;
                    }

                    if(fx != 0){
                        //规避摆脱概率
                        taskComplete = df.format((float) (fx-ch)/fx);
                    }else{
                        taskComplete = "0";
                    }
                }else{
                    taskComplete = "0";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //敌方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //敌方探测平台
                systemIndicatorCountResult1.setEnemyPlatform(probeTargetName);
                //打击平台
                systemIndicatorCountResult1.setStrikePlatform(targetplatformName);
                //目标名称
                systemIndicatorCountResult1.setTarget(target);
                //被打击平台名称
                systemIndicatorCountResult1.setAttackedPlatform(platformName);
                //被探测到概率
                systemIndicatorCountResult1.setProbabilityOfDetetion(detectionProbability);
                //被摧毁概率
                systemIndicatorCountResult1.setProbabilityOfDestroyed(destroyProbability);
                //规避摆脱概率
                systemIndicatorCountResult1.setTaskComplete(taskComplete);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //生存概率
        if(id == 30){
            // 查询运行次数
            Map<String,Object> map = experimentInfoDao.selectSystemExperimentInfo("",String.valueOf(experId));
            //运行次数
            int planNum = Integer.parseInt(map.get("plan_sum").toString());
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String platformName = "";
                String sidePlatformId = "";
                String weaponName = "";

                //配置被打击平台 配置到平台
                String target = "";
                String targetID = "";//平台
                String targetPlatformName = "";//平台
                String taskCompletion = "0.000";
                Integer planId = 0;
                Integer runSeqNo = 0;
                int platFormCount = 0;
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置打击平台 打击方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置被打击平台 配置到平台
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    FinishOrderBattle finishOrderBattle = new FinishOrderBattle();
                    finishOrderBattle.setExperId(experId);
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    finishOrderBattle.setPlanId(planId);
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    finishOrderBattle.setRunSeqNo(runSeqNo);
                    //被打击平台
                    finishOrderBattle.setUnitID(targetID);
                    finishOrderBattle.setUnitSide(target);
                    String[] targetIdSize = targetID.split(",");
                    int number = targetIdSize.length;
                    //平台被摧毁的次数
                    platFormCount = finishOrderBattleDao.selectPlatformDestroyCount(finishOrderBattle);
                    //生存概率
                    DecimalFormat df = new DecimalFormat("0.000");
                    if( number > 0){
                        taskCompletion = df.format((float) 1 - (platFormCount/ number));
                    }else{
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //敌方
                systemIndicatorCountResult1.setSide(side);
                //敌方打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //敌方打击目标用的武器名称
//                systemIndicatorCountResult1.setStrikePlatform(strikePlatform);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //被打击推演方
                systemIndicatorCountResult1.setTarget(target);
                //被打击平台名称
                systemIndicatorCountResult1.setAttackedPlatform(targetPlatformName);
                //被打击平台被摧毁概率
                systemIndicatorCountResult1.setProbabilityOfDestroyed(String.valueOf(platFormCount));
                //被打击平台生存概率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //交换率
        if(id == 31){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                //配置被打击平台 配置到平台
                String target = "";
                Integer planId = 0;
                Integer runSeqNo = 0;
                int platFormCount = 0;
                int destroyPlatFormCount =0;
                String taskCompletion = "0.000";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    side = systemCombatPlatformList.get(0).getSideName();
                    //配置被打击平台 配置到平台
                    target = systemCombatPlatformList.get(1).getSideName();

                    //按项目、方案、运行次数 计算每个方案的值
                    FinishOrderBattle finishOrderBattle = new FinishOrderBattle();
                    finishOrderBattle.setExperId(experId);
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    finishOrderBattle.setPlanId(planId);
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    finishOrderBattle.setRunSeqNo(runSeqNo);
                    finishOrderBattle.setUnitSide(side);
                    //我方死亡数量
                    platFormCount = finishOrderBattleDao.selectSideDestroyCount(finishOrderBattle);
                    finishOrderBattle.setUnitSide(target);
                    //敌方死亡数量
                    destroyPlatFormCount = finishOrderBattleDao.selectTargetDestroyCount(finishOrderBattle);
                    DecimalFormat df = new DecimalFormat("0.000");

                    if(destroyPlatFormCount != 0){
                        taskCompletion = df.format((float) platFormCount / destroyPlatFormCount);
                    }else{
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }
                //配置打击平台 打击方配置到平台
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //目标方
                systemIndicatorCountResult1.setTarget(target);
                //推演方被摧毁平台数量
                systemIndicatorCountResult1.setSideDestroyedPlatformNum(platFormCount);
                //目标方被摧毁平台数量
                systemIndicatorCountResult1.setTargetDestroyedPlatformNum(destroyPlatFormCount);
                //交换比
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //最远探测距离
        if(id == 32){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = 0;
                Integer runSeqNo = 0;
                String sidePlatformId = "";
                String sidePlatformName = "";
                String sensorId = "";
                String sensorName = "";
                int platFormCount = 0;
                int destroyPlatFormCount =0;
                String taskCompletion = "0.000";
                String targetPlatformId = "";
                String targetPlatformName = "";
                String weaponName = "" ;
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置目标：可以配置到武器级别
                    side = systemCombatPlatformList.get(0).getSideName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                    sensorId = systemCombatPlatformList.get(0).getSensorId();
                    sensorName = systemCombatPlatformList.get(0).getSensorName();

                    //配置探测方：可以配置到传感器级别
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    sensorDetectionAttempt.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    sensorDetectionAttempt.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                    sensorDetectionAttempt.setSensorName(sensorName);
                    sensorDetectionAttempt.setSensorParentSide(side);
                    sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                    sensorDetectionAttempt.setTargetID(targetPlatformId);
                    sensorDetectionAttempt.setSensorType("");
                    //探测最远距离
                    taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionDistance(sensorDetectionAttempt);
                    if(!"".equals(weaponName)){
                        WeaponFired weaponFired = new WeaponFired();
                        weaponFired.setExperId(experId + "");
                        weaponFired.setPlanId(planId + "");
                        weaponFired.setRunSeqNo(runSeqNo + "");
                        weaponFired.setFiringUnitSide(target);
                        weaponFired.setFiringUnitID(targetPlatformId);
                        weaponFired.setWeaponClass(weaponName);
                        // 查询武器WeaponID
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                        StringBuffer sb = new StringBuffer();
                        if(weaponIds != null && weaponIds.size() > 0){
                            for (int i = 0; i < weaponIds.size(); i++) {
                                sb.append(weaponIds.get(i)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            sensorDetectionAttempt.setTargetID(weaponId);
                            //配置目标到武器
                            taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionDistance(sensorDetectionAttempt);
                        }else{
                            taskCompletion = "0.000";
                        }
                    }
                    if("".equals(taskCompletion) || taskCompletion == null){
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                systemIndicatorCountResult1.setEnemyPlatform(sidePlatformName);
                systemIndicatorCountResult1.setStrikePlatform(sensorName);
                if(weaponName == null || "".equals(weaponName)){
                    //目标方
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    //目标方
                    systemIndicatorCountResult1.setTarget(weaponName);
                }

                //探测最远距离
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //最近探测距离
        if(id == 33){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = 0;
                Integer runSeqNo = 0;
                String sidePlatformId = "";
                String sidePlatformName = "";
                String sensorId = "";
                String sensorName = "";
                int platFormCount = 0;
                int destroyPlatFormCount =0;
                String taskCompletion = "0.000";
                String targetPlatformId = "";
                String targetPlatformName = "";
                String weaponName = "" ;
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置目标：可以配置到武器级别
                    side = systemCombatPlatformList.get(0).getSideName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                    sensorId = systemCombatPlatformList.get(0).getSensorId();
                    sensorName = systemCombatPlatformList.get(0).getSensorName();

                    //配置探测方：可以配置到传感器级别
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    sensorDetectionAttempt.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    sensorDetectionAttempt.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                    sensorDetectionAttempt.setSensorName(sensorName);
                    sensorDetectionAttempt.setSensorParentSide(side);
                    sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                    sensorDetectionAttempt.setTargetID(targetPlatformId);
                    //探测最远距离
                    taskCompletion  = sensorDetectionAttemptDao.selectMinDetectionDistance(sensorDetectionAttempt);
                    if(!"".equals(weaponName)){
                        WeaponFired weaponFired = new WeaponFired();
                        weaponFired.setExperId(experId + "");
                        weaponFired.setPlanId(planId + "");
                        weaponFired.setRunSeqNo(runSeqNo + "");
                        weaponFired.setFiringUnitSide(target);
                        weaponFired.setFiringUnitID(targetPlatformId);
                        weaponFired.setWeaponClass(weaponName);
                        // 查询武器WeaponID
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                        StringBuffer sb = new StringBuffer();
                        if(weaponIds != null && weaponIds.size() > 0){
                            for (int i = 0; i < weaponIds.size(); i++) {
                                sb.append(weaponIds.get(i)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            sensorDetectionAttempt.setTargetID(weaponId);
                            //配置目标到武器
                            taskCompletion  = sensorDetectionAttemptDao.selectMinDetectionDistance(sensorDetectionAttempt);
                        }else{
                            taskCompletion = "0.000";
                        }
                    }
                    if("".equals(taskCompletion) || taskCompletion == null){
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                systemIndicatorCountResult1.setEnemyPlatform(sidePlatformName);
                systemIndicatorCountResult1.setStrikePlatform(sensorName);
                if(weaponName == null || "".equals(weaponName)){
                    //目标方
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    //目标方
                    systemIndicatorCountResult1.setTarget(weaponName);
                }
                //探测最远距离
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //对目标发现概率
        if(id == 34){
            this.probabilityOfDiscovery(experDisList,id,experId,nodeKey,systemCombatPlatformList,"");
        }
        //最大持续接触时间
        if(id == 35){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = 0;
                Integer runSeqNo = 0;
                String sidePlatformId = "";
                String sidePlatformName = "";
                String sensorId = "";
                String sensorName = "";
                String taskCompletion = "0.000";
                String targetPlatformId = "";
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置探测方：单平台单目标单传感器
                    side = systemCombatPlatformList.get(0).getSideName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                    sensorId = systemCombatPlatformList.get(0).getSensorId();
                    sensorName = systemCombatPlatformList.get(0).getSensorName();

                    //配置目标：到平台
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    sensorDetectionAttempt.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    sensorDetectionAttempt.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                    sensorDetectionAttempt.setSensorName(sensorName);
                    sensorDetectionAttempt.setSensorParentSide(side);
                    sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                    sensorDetectionAttempt.setTargetID(targetPlatformId);
                    sensorDetectionAttempt.setFlag(0);
                    int max = this.getMaxMunDuration(sensorDetectionAttempt);
                    DecimalFormat df = new DecimalFormat("0.000");
                    taskCompletion = df.format((float) max / 60);
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                systemIndicatorCountResult1.setEnemyPlatform(sidePlatformName);
                systemIndicatorCountResult1.setStrikePlatform(sensorName);
                //目标方
                systemIndicatorCountResult1.setTarget(targetPlatformName);
                //探测最远距离
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //探测概率
        if(id == 36){
            this.probabilityOfDiscovery(experDisList,id,experId,nodeKey,systemCombatPlatformList,"");
        }
        //对目标最远打击距离
        if(id == 37){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "0.000";
                int platFormCount = 0;
                String sensorName = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                Integer hitCount = null;
                int number = 0;
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置探测方 探测方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponFired.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(side);
                    weaponFired.setFiringUnitID(sidePlatformId);
                    weaponFired.setTargetContactActualUnitID(targetID);

                    if(!"".equals(weaponName)){
                        weaponFired.setWeaponClass(weaponName);
                        taskCompletion = weaponFiredDao.selectMaxStrikeRangeOfTheTarget(weaponFired);
                    }else{
                        taskCompletion = weaponFiredDao.selectMaxStrikeRangeOfTheTarget(weaponFired);
                    }
                    if("".equals(taskCompletion) || taskCompletion == null){
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //打击用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                if(weaponName == null || "".equals(weaponName)){
                    //目标名称
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    //目标名称
                    systemIndicatorCountResult1.setTarget(weaponName);
                }

                //打击成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //对目标的最近打击距离
        if(id == 38){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "0.000";
                int platFormCount = 0;
                String sensorName = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                Integer hitCount = null;
                int number = 0;
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置探测方 探测方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponFired.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(side);
                    weaponFired.setFiringUnitID(sidePlatformId);

                    weaponFired.setTargetContactActualUnitID(targetID);

                    if(!"".equals(weaponName)){
                        weaponFired.setWeaponClass(weaponName);
                        taskCompletion = weaponFiredDao.selectMinStrikeRangeOfTheTarget(weaponFired);
                    }else{
                        taskCompletion = weaponFiredDao.selectMinStrikeRangeOfTheTarget(weaponFired);
                    }
                    if("".equals(taskCompletion) || taskCompletion == null){
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //打击用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                if(weaponName == null || "".equals(weaponName)){
                    //目标名称
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    //目标名称
                    systemIndicatorCountResult1.setTarget(weaponName);
                }
                //打击成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //对目标的毁伤效能
        if(id == 39){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "0.000";
                int platFormCount = 0;
                String sensorName = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                Integer hitCount = null;
                String sidePlatformId = "";
                String targetID = "";
                int number = 0;
                String percent = "0.000";
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置打击平台 配置打击平台配置到武器
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    weaponName = systemCombatPlatformList.get(0).getWeaponName();

                    //配置被打击平台 配置被打击平台到平台
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponFired.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(side);
                    weaponFired.setFiringUnitID(sidePlatformId);

                    if(!"".equals(weaponName)){
                        weaponFired.setWeaponClass(weaponName);
                        // 查询武器WeaponID
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                        WeaponEndgame weaponEndgame = new WeaponEndgame();
                        weaponEndgame.setParentFiringUnitID(sidePlatformId);
//                        weaponEndgame.setWeaponName(weaponName);
                        weaponEndgame.setTargetSide(target);
                        weaponEndgame.setWeaponSide(side);
                        weaponEndgame.setExperId(experId + "");
                        StringBuffer sb = new StringBuffer();

                        if(weaponIds != null && weaponIds.size() > 0){
                            number = weaponIds.size();
                            for (int i = 0; i < number; i++) {
                                sb.append(weaponIds.get(i)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            weaponEndgame.setWeaponID(weaponId);
                            hitCount = weaponEndgameDao.selectWeaponHitOrKillCount(weaponEndgame);
                        }else{
                            hitCount = 0;
                        }

                        //查询损伤伤值
                        List<Map<String,Object>> list = weaponEndgameDao.selectWeaponHitOrKillList(weaponEndgame);
                        if(list != null && list.size() > 0){
                            double damageVaule = 0.00;
                            for (int i = 0; i < list.size(); i++) {
                                if(list.size() == 1){
                                    percent = String.valueOf(Double.parseDouble(list.get(0).get("TargetDamagePts").toString().replace("%",""))*0.01);
                                }else{
                                    String percent1 = "0.00";
                                    double a = 0.00;
                                    if(i != 0){
                                        if(i > 0){
                                            percent1 = list.get(i-1).get("TargetDamagePts").toString();
                                        }
                                        a = Double.parseDouble(percent1.replace("%",""))*0.01;
                                        String percent2 = list.get(i).get("TargetDamagePts").toString();
                                        double b = Double.parseDouble(percent2.replace("%",""))*0.01;
                                        BigDecimal b1 = new BigDecimal(a);
                                        BigDecimal b2 = new BigDecimal(b);
                                        damageVaule += b2.subtract(b1).doubleValue();
                                    }
                                }
                            }
                            DecimalFormat df = new DecimalFormat("0.000");
                            if(list.size() >1){
                                if (number == 0){
                                    percent  = "0.000";
                                }else{
                                    percent = df.format((float) damageVaule / number);
                                }
                            }else{
                                percent = df.format(Double.parseDouble(percent));
                            }
                        }
                        DecimalFormat df = new DecimalFormat("0.000");
                        if(hitCount == null || hitCount ==0){
                            taskCompletion = "0.000";
                        }else{
                            taskCompletion = df.format((float)Float.parseFloat(percent) / hitCount);
                        }
                    }else{
                        //只选择平台
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //打击用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                //打击用的武器数量
                systemIndicatorCountResult1.setTargetWeaponNum(number);
                //目标名称
                systemIndicatorCountResult1.setTarget(targetPlatformName);
                //目标毁伤程度
                systemIndicatorCountResult1.setProbabilityOfDestroyed(percent);
                //打击成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //打击时间
        if(id == 40){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "";
                int platFormCount = 0;
                String sensorName = "";
                String sensorId = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                Integer hitCount = null;
                String sidePlatformId = "";
                String targetID = "";
                String detecTime = "";
                String firingTime = "";
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置探测方 探测方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    sensorName = systemCombatPlatformList.get(0).getSensorName();
                    sensorId = systemCombatPlatformList.get(0).getSensorId();
                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    sensorDetectionAttempt.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    sensorDetectionAttempt.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                    sensorDetectionAttempt.setSensorParentSide(side);
                    sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                    sensorDetectionAttempt.setTargetID(targetID);
                    sensorDetectionAttempt.setSensorName(sensorName);
                    //获取首次探测时间
                    detecTime = sensorDetectionAttemptDao.selectDetectionTime(sensorDetectionAttempt);
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setFiringUnitID(sidePlatformId);
                    weaponFired.setTargetContactActualUnitID(targetID);
                    weaponFired.setExperId(experId + "");
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setPlanId(planId + "");
                    //开火时间
                    firingTime = weaponFiredDao.selectFiringTime(weaponFired);
                    DecimalFormat df = new DecimalFormat("0.000");

                    //该样本取想定时间（想定开始到结束花费的时间）为本次样本打击时间
                    if("".equals(detecTime) || detecTime == null){
                        UnitPositions unitPositions = new UnitPositions();
                        unitPositions.setExperId(experId +"");
                        unitPositions.setUnitSide(side);
                        int num = unitPositionsDao.selectCount(unitPositions);
                        String maxTime = "";
                        if(num > 0){
                            maxTime = unitPositionsDao.selectMaxTime(unitPositions);
                        }else{
                            PlayTime playTime = new PlayTime();
                            playTime.setExperId(experId +"");
                            maxTime = playTimeDao.selectMaxTime(playTime);
                        }
                        taskCompletion = maxTime;
                    }else{
                        if(firingTime == null && detecTime != null){
                            float time = this.conversionTimeSpanToMinutes(detecTime);
                            taskCompletion = String.valueOf(time);
                        }
                        if(firingTime == null && detecTime ==null){
                            taskCompletion = "0.000";
                        }else{
                            float startDate = 0.000F;
                            if(firingTime == null){
                                startDate = 0.000F;
                            }else{
                                startDate = this.conversionTimeSpanToMinutes(firingTime);
                            }
                            Float endDate = 0.000F;
                            if(detecTime == null){
                                taskCompletion =df.format(startDate);
                            }else{
                                endDate = this.conversionTimeSpanToMinutes(detecTime);
                                if(startDate < endDate){
                                    taskCompletion =df.format(startDate - 0);
                                }else{
                                    taskCompletion =df.format(startDate-endDate);
                                }
                            }
                        }
                    }
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //打击用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(sensorName);

                //朝目标发射武器时间
                systemIndicatorCountResult1.setTargetWeaponTime(firingTime == null?"0":firingTime);
                //目标名称
                systemIndicatorCountResult1.setTarget(targetPlatformName);
                //打击成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //命中概率
        if(id == 41){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "0.000";
                int platFormCount = 0;
                String sensorName = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                Integer hitCount = null;
                int number = 0;
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //打击方 打击方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    sensorName = systemCombatPlatformList.get(0).getSensorName();
                    String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponFired.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(side);
                    weaponFired.setFiringUnitID(sidePlatformId);
//                    if(!"".equals(weaponName)){
//                        weaponFired.setWeaponClass(weaponName);
//                    }
//                    weaponFired.setWeaponClass(weaponName);
                    weaponFired.setTargetContactActualUnitSide(target);

                    //平台对目标发射武器
                    List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                    //武器命中数量
                    WeaponEndgame weaponEndgame = new WeaponEndgame();
                    weaponEndgame.setExperId(experId + "");
                    weaponEndgame.setPlanId(planId + "");
                    weaponEndgame.setRunSeqNo(runSeqNo + "");
                    weaponEndgame.setParentFiringUnitID(sidePlatformId);
                    weaponEndgame.setWeaponName(weaponName);
//                    weaponEndgame.setTargetSide(target);
//                    weaponEndgame.setWeaponSide(side);
                    StringBuffer sb = new StringBuffer();

                    if(weaponIds != null && weaponIds.size() > 0){
                        number = weaponIds.size();
                        for (int i = 0; i < number; i++) {
                            sb.append(weaponIds.get(i)).append(",");
                        }
                        String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                        weaponEndgame.setWeaponID(weaponId);
                        //武器命中数量
                        hitCount = weaponEndgameDao.selectWeaponHitOrKillCount(weaponEndgame);
                        if(hitCount == null){
                            hitCount = 0;
                        }
                    }else{
                        hitCount = 0;
                    }
                    DecimalFormat df = new DecimalFormat("0.000");
                    if(number == 0){
                        taskCompletion = "0.000";
                    }else{
                        taskCompletion = df.format((float) hitCount / number);
                    }
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //打击目标用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                //朝目标发射的武器数量
                systemIndicatorCountResult1.setTargetWeaponNum(number);
                //命中目标的武器数量
                systemIndicatorCountResult1.setHitTargetWeaponNum(hitCount);
                if(weaponName == null || "".equals(weaponName)){
                    //目标名称
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    //目标名称
                    systemIndicatorCountResult1.setTarget(weaponName);
                }

                //打击成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //OODA探测时间
        if(id == 42){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "";
                int platFormCount = 0;
                String platformName = "";

                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //打击方 打击方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    InitOrderBattle initOrderBattle = new InitOrderBattle();
                    initOrderBattle.setExperId(experId);
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    initOrderBattle.setPlanId(planId);
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    initOrderBattle.setRunSeqNo(runSeqNo);
                    initOrderBattle.setUnitId(sidePlatformId);
                    initOrderBattle.setUnitSide(side);
                    Map<String,Object> oodaMap = initorderBattleDao.selectOODAInfo(initOrderBattle);
                    //OODA
                    taskCompletion = oodaMap.get("oODADetectionCycle").toString();
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //数据库中平台OODA探测时间
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //OODA瞄准时间
        if(id == 43){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "";
                int platFormCount = 0;
                String platformName = "";

                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //打击方 打击方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    InitOrderBattle initOrderBattle = new InitOrderBattle();
                    initOrderBattle.setExperId(experId);
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    initOrderBattle.setPlanId(planId);
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    initOrderBattle.setRunSeqNo(runSeqNo);
                    initOrderBattle.setUnitId(sidePlatformId);
                    initOrderBattle.setUnitSide(side);
                    Map<String,Object> oodaMap = initorderBattleDao.selectOODAInfo(initOrderBattle);
                    //OODA
                    taskCompletion = oodaMap.get("oODATargetingCycle").toString();
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //数据库中平台OODA瞄准时间
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //OODA规避时间
        if(id == 44){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "";
                int platFormCount = 0;
                String platformName = "";

                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //打击方 打击方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台

                    //按项目、方案、运行次数 计算每个方案的值
                    InitOrderBattle initOrderBattle = new InitOrderBattle();
                    initOrderBattle.setExperId(experId);
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    initOrderBattle.setPlanId(planId);
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    initOrderBattle.setRunSeqNo(runSeqNo);
                    initOrderBattle.setUnitId(sidePlatformId);
                    initOrderBattle.setUnitSide(side);
                    Map<String,Object> oodaMap = initorderBattleDao.selectOODAInfo(initOrderBattle);
                    //OODA
                    taskCompletion = oodaMap.get("oODAEvasiveCycle").toString();
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //数据库中平台OODA规避时间
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //被发现的概率
        if(id == 45){
            this.probabilityOfDiscovery(experDisList,id,experId,nodeKey,systemCombatPlatformList,"Sonar");
        }
        //最大被持续接触时间
        if(id == 46){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = 0;
                Integer runSeqNo = 0;
                String sidePlatformId = "";
                String sidePlatformName = "";
                String sensorId = "";
                String sensorName = "";
                String taskCompletion = "0.000";
                String targetPlatformId = "";
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置探测方：单平台单目标单传感器
                    side = systemCombatPlatformList.get(0).getSideName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                    sensorId = systemCombatPlatformList.get(0).getSensorId();
                    sensorName = systemCombatPlatformList.get(0).getSensorName();

                    //配置目标：到平台
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    sensorDetectionAttempt.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    sensorDetectionAttempt.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                    sensorDetectionAttempt.setSensorName(sensorName);
                    sensorDetectionAttempt.setSensorParentSide(side);
                    sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                    sensorDetectionAttempt.setTargetID(targetPlatformId);
                    //声特征隐身能力
                    sensorDetectionAttempt.setFlag(1);
                    int max = this.getMaxMunDuration(sensorDetectionAttempt);
                    DecimalFormat df = new DecimalFormat("0.000");
                    taskCompletion = df.format((float) max / 60);
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                systemIndicatorCountResult1.setEnemyPlatform(sidePlatformName);
                systemIndicatorCountResult1.setStrikePlatform(sensorName);
                //目标方
                systemIndicatorCountResult1.setTarget(targetPlatformName);
                //探测最远距离
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //最大被发现距离
        if(id == 47){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = 0;
                Integer runSeqNo = 0;
                String sidePlatformId = "";
                String sidePlatformName = "";
                String sensorId = "";
                String sensorName = "";
                int platFormCount = 0;
                int destroyPlatFormCount =0;
                String taskCompletion = "0.000";
                String targetPlatformId = "";
                String targetPlatformName = "";
                String weaponName = "" ;
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置目标：可以配置到武器级别
                    side = systemCombatPlatformList.get(0).getSideName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                    sensorId = systemCombatPlatformList.get(0).getSensorId();
                    sensorName = systemCombatPlatformList.get(0).getSensorName();

                    //配置探测方：可以配置到传感器级别
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    sensorDetectionAttempt.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    sensorDetectionAttempt.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                    sensorDetectionAttempt.setSensorName(sensorName);
                    sensorDetectionAttempt.setSensorParentSide(side);
                    sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                    sensorDetectionAttempt.setTargetID(targetPlatformId);
                    sensorDetectionAttempt.setSensorType("Sonar");
                    //探测最远距离
                    taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionDistance(sensorDetectionAttempt);
                    if(!"".equals(weaponName)){
                        WeaponFired weaponFired = new WeaponFired();
                        weaponFired.setExperId(experId + "");
                        weaponFired.setPlanId(planId + "");
                        weaponFired.setRunSeqNo(runSeqNo + "");
                        weaponFired.setFiringUnitSide(target);
                        weaponFired.setFiringUnitID(targetPlatformId);
                        weaponFired.setWeaponClass(weaponName);
                        // 查询武器WeaponID
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                        StringBuffer sb = new StringBuffer();
                        if(weaponIds != null && weaponIds.size() > 0){
                            for (int i = 0; i < weaponIds.size(); i++) {
                                sb.append(weaponIds.get(i)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            sensorDetectionAttempt.setTargetID(weaponId);
                            //配置目标到武器
                            taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionDistance(sensorDetectionAttempt);
                        }else{
                            taskCompletion = "0.000";
                        }
                    }
                    if(taskCompletion == null || "".equals(taskCompletion)){
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                systemIndicatorCountResult1.setEnemyPlatform(sidePlatformName);
                systemIndicatorCountResult1.setStrikePlatform(sensorName);
                if(weaponName == null || "".equals(weaponName)){
                    //目标方
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    systemIndicatorCountResult1.setTarget(weaponName);
                }

                //探测最远距离
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //被发现的概率
        if(id == 48){
            this.probabilityOfDtection(experDisList,id,experId,nodeKey,systemCombatPlatformList);
        }
        //最大被持续接触时间
        if(id == 49){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = 0;
                Integer runSeqNo = 0;
                String sidePlatformId = "";
                String sidePlatformName = "";
                String sensorId = "";
                String sensorName = "";
                String taskCompletion = "0.000";
                String targetPlatformId = "";
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置探测方：单平台单目标单传感器
                    side = systemCombatPlatformList.get(0).getSideName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                    sensorId = systemCombatPlatformList.get(0).getSensorId();
                    sensorName = systemCombatPlatformList.get(0).getSensorName();

                    //配置目标：到平台
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    sensorDetectionAttempt.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    sensorDetectionAttempt.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                    sensorDetectionAttempt.setSensorName(sensorName);
                    sensorDetectionAttempt.setSensorParentSide(side);
                    sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                    sensorDetectionAttempt.setTargetID(targetPlatformId);
                    //非声特征隐身能力
                    sensorDetectionAttempt.setFlag(2);
                    int max = this.getMaxMunDuration(sensorDetectionAttempt);
                    DecimalFormat df = new DecimalFormat("0.000");
                    taskCompletion = df.format((float) max / 60);
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                systemIndicatorCountResult1.setEnemyPlatform(sidePlatformName);
                systemIndicatorCountResult1.setStrikePlatform(sensorName);
                //目标方
                systemIndicatorCountResult1.setTarget(targetPlatformName);
                //探测最远距离
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //最大被发现距离
        if(id == 50){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = 0;
                Integer runSeqNo = 0;
                String sidePlatformId = "";
                String sidePlatformName = "";
                String sensorId = "";
                String sensorName = "";
                int platFormCount = 0;
                int destroyPlatFormCount =0;
                String taskCompletion = "0.000";
                String targetPlatformId = "";
                String targetPlatformName = "";
                String weaponName = "" ;
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置目标：可以配置到武器级别
                    side = systemCombatPlatformList.get(0).getSideName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                    sensorId = systemCombatPlatformList.get(0).getSensorId();
                    sensorName = systemCombatPlatformList.get(0).getSensorName();

                    //配置探测方：可以配置到传感器级别
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetPlatformId = systemCombatPlatformList.get(1).getPlatformId();
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    sensorDetectionAttempt.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    sensorDetectionAttempt.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                    sensorDetectionAttempt.setSensorName(sensorName);
                    sensorDetectionAttempt.setSensorParentSide(side);
                    sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                    sensorDetectionAttempt.setTargetID(targetPlatformId);
                    sensorDetectionAttempt.setSensorType("Sonar");
                    //探测最远距离
                    taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionBeDistance(sensorDetectionAttempt);
                    if(!"".equals(weaponName)){
                        WeaponFired weaponFired = new WeaponFired();
                        weaponFired.setExperId(experId + "");
                        weaponFired.setPlanId(planId + "");
                        weaponFired.setRunSeqNo(runSeqNo + "");
                        weaponFired.setFiringUnitSide(target);
                        weaponFired.setFiringUnitID(targetPlatformId);
                        weaponFired.setWeaponClass(weaponName);
                        // 查询武器WeaponID
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                        StringBuffer sb = new StringBuffer();
                        if(weaponIds != null && weaponIds.size() > 0){
                            for (int i = 0; i < weaponIds.size(); i++) {
                                sb.append(weaponIds.get(i)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            sensorDetectionAttempt.setTargetID(weaponId);
                            //配置目标到武器
                            taskCompletion  = sensorDetectionAttemptDao.selectMaxDetectionBeDistance(sensorDetectionAttempt);
                        }else{
                            taskCompletion = "0.000";
                        }
                    }
                    if(taskCompletion == null || "".equals(taskCompletion)){
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                systemIndicatorCountResult1.setEnemyPlatform(sidePlatformName);
                systemIndicatorCountResult1.setStrikePlatform(sensorName);
                if(weaponName == null || "".equals(weaponName)){
                    //目标方
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    //目标方
                    systemIndicatorCountResult1.setTarget(weaponName);
                }

                //探测最远距离
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //平台抗毁伤能力
        if(id == 51){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "0.000";
                int platFormCount = 0;
                String sensorName = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                Integer hitCount = null;
                String sidePlatformId = "";
                String targetID = "";
                int number = 0;
                String percent = "0";
                String targetPlatformName ="";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置打击平台 到武器
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                    weaponName = systemCombatPlatformList.get(0).getWeaponName();

                    //配置被打击平台
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();


                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponFired.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(side);
                    weaponFired.setFiringUnitID(sidePlatformId);

                    if(!"".equals(weaponName)){
                        weaponFired.setWeaponClass(weaponName);
                        // 查询武器WeaponID
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                        WeaponEndgame weaponEndgame = new WeaponEndgame();
                        weaponEndgame.setExperId(experId + "");
                        weaponEndgame.setPlanId(planId + "");
                        weaponEndgame.setRunSeqNo(runSeqNo + "");
                        weaponEndgame.setParentFiringUnitID(sidePlatformId);
                        weaponEndgame.setWeaponName(weaponName);
                        weaponEndgame.setTargetSide(target);
                        weaponEndgame.setWeaponSide(side);
                        StringBuffer sb = new StringBuffer();

                        if(weaponIds != null && weaponIds.size() > 0){
                            number = weaponIds.size();
                            for (int i = 0; i < number; i++) {
                                sb.append(weaponIds.get(i)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            weaponEndgame.setWeaponID(weaponId);
                            hitCount = weaponEndgameDao.selectWeaponHitOrKillCount(weaponEndgame);
                        }else{
                            hitCount = 0;
                        }
                        //查询损伤伤值
                        List<Map<String,Object>> list = weaponEndgameDao.selectWeaponHitOrKillList(weaponEndgame);
                        if(list != null && list.size() > 0){
                            double damageVaule = 0.00;
                            for (int i = 0; i < list.size(); i++) {
                                if(list.size() == 1){
                                    percent = String.valueOf(Double.parseDouble(list.get(0).get("TargetDamagePts").toString().replace("%",""))*0.01);
                                }else{
                                    String percent1 = "0.00";
                                    double a = 0.00;
                                    if(i != 0){
                                        if(i > 0){
                                            percent1 = list.get(i-1).get("TargetDamagePts").toString();
                                        }
                                        a = Double.parseDouble(percent1.replace("%",""))*0.01;
                                        String percent2 = list.get(i).get("TargetDamagePts").toString();
                                        double b = Double.parseDouble(percent2.replace("%",""))*0.01;
                                        BigDecimal b1 = new BigDecimal(a);
                                        BigDecimal b2 = new BigDecimal(b);
                                        damageVaule += b2.subtract(b1).doubleValue();
                                    }
                                }
                            }
                            DecimalFormat df = new DecimalFormat("0.000");
                            percent = df.format((float) (1 - damageVaule) / number);
                        }
                        DecimalFormat df = new DecimalFormat("0.000");
                        if(hitCount == null || hitCount == 0){
                            taskCompletion = "0.000";
                        }else{
                            taskCompletion = df.format((float)Float.parseFloat(percent) / hitCount);
                        }
                    }else{
                        //只选择平台
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //打击用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                //命中武器数量
                systemIndicatorCountResult1.setHitTargetWeaponNum(hitCount);
                //目标名称
                systemIndicatorCountResult1.setTarget(targetPlatformName);
                //被打击平台名称
                systemIndicatorCountResult1.setAttackedPlatform(targetPlatformName);
                //目标毁伤程度
                systemIndicatorCountResult1.setProbabilityOfDestroyed(percent);
                //打击成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //对目标最远拦截距离
        if(id == 52){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "0.000";
                int platFormCount = 0;
                String sensorName = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                Integer hitCount = null;
                int number = 0;
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置探测方 探测方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();

                    //按项目、方案、运行次数 计算每个方案的值
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponFired.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(target);
                    weaponFired.setFiringUnitID(targetID);

                    weaponFired.setTargetContactActualUnitID(sidePlatformId);

                    if(!"".equals(weaponName)){
                        weaponFired.setWeaponClass(weaponName);
                        taskCompletion = weaponFiredDao.selectMaxStrikeRangeOfTheTarget(weaponFired);
                    }else{
                        taskCompletion = weaponFiredDao.selectMaxStrikeRangeOfTheTarget(weaponFired);
                    }
                    if(taskCompletion == null || "".equals(taskCompletion)){
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //打击用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                if(weaponName == null || "".equals(weaponName)){
                    //目标名称
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    //目标名称
                    systemIndicatorCountResult1.setTarget(weaponName);
                }

                //打击成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //对目标最近拦截距离
        if(id == 53){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = null;
                Integer runSeqNo = null;
                String taskCompletion = "0.000";
                int platFormCount = 0;
                String sensorName = "";
                String platformName = "";
                String weaponName = "";
                Integer destroyPlatFormCount = null;
                Integer hitCount = null;
                int number = 0;
                String targetPlatformName = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置探测方 探测方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    String targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponFired.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(target);
                    weaponFired.setFiringUnitID(targetID);

                    weaponFired.setTargetContactActualUnitID(sidePlatformId);

                    if(!"".equals(weaponName)){
                        weaponFired.setWeaponClass(weaponName);
                        taskCompletion = weaponFiredDao.selectMinStrikeRangeOfTheTarget(weaponFired);
                    }else{
                        taskCompletion = weaponFiredDao.selectMinStrikeRangeOfTheTarget(weaponFired);
                    }
                    if(taskCompletion == null || "".equals(taskCompletion)){
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //打击用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                if(weaponName == null || "".equals(weaponName)){
                    //目标名称
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    //目标名称
                    systemIndicatorCountResult1.setTarget(weaponName);
                }
                //打击成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //对目标成功拦截数量
        if(id == 54){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String platformName ="";
                String sidePlatformId = "";
                String target = "";
                String targetID = "";
                String targetPlatformName = "";
                String weaponName = "";
                int planId = 0;
                int runSeqNo = 0;
                int number = 0;
                String taskCompletion = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置探测方 探测方配置到平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    platformName = systemCombatPlatformList.get(0).getPlatformName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标方 目标方配置到武器
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();//平台
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();

                    WeaponEndgame weaponEndgame = new WeaponEndgame();
                    weaponEndgame.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponEndgame.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    weaponEndgame.setRunSeqNo(String.valueOf(runSeqNo));
                    weaponEndgame.setWeaponSide(side);
                    weaponEndgame.setTargetSide(target);
                    weaponEndgame.setParentFiringUnitID(sidePlatformId);
                    weaponEndgame.setTargetID(targetID);
                    //目标为平台
                    Integer a = weaponEndgameDao.selectInterceptNumber(weaponEndgame);
                    taskCompletion = String.valueOf(a==null?0:a);
                    //目标为武器
                    if(!"".equals(weaponName)){
                        WeaponFired weaponFired = new WeaponFired();
                        weaponFired.setExperId(experId + "");
                        weaponFired.setPlanId(planId + "");
                        weaponFired.setRunSeqNo(runSeqNo + "");
                        weaponFired.setFiringUnitSide(target);
                        weaponFired.setFiringUnitID(targetID);
                        weaponFired.setWeaponClass(weaponName);
                        // 查询武器WeaponID
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                        StringBuffer sb = new StringBuffer();
                        Integer b = null;
                        if(weaponIds != null && weaponIds.size() > 0){
                            number = weaponIds.size();
                            for (int i = 0; i < number; i++) {
                                sb.append(weaponIds.get(i)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            weaponEndgame.setTargetID(weaponId);
                            b = weaponEndgameDao.selectInterceptNumber(weaponEndgame);
                        }else{
                            b = 0;
                        }
                        taskCompletion = String.valueOf(b==null?0:b);
                    }
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //拦截方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //拦截平台
                systemIndicatorCountResult1.setEnemyPlatform(platformName);
                //拦截用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                if(weaponName == null || "".equals(weaponName)){
                    //目标名称
                    systemIndicatorCountResult1.setTarget(targetPlatformName);
                }else{
                    //目标名称
                    systemIndicatorCountResult1.setTarget(weaponName);
                }
                //目标被拦截数量（个）
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //对目标漏防数量
        if(id == 55){
            for(int k=0;k<experDisList.size();k++){
                int number = 0 ;
                String side = "";
                String sidePlatformName = "";
                String sidePlatformId = "";
                String target = "";
                String targetID = "";
                String targetplatformName = "";
                String weaponName = "";
                int planId = 0;
                int runSeqNo = 0;
                int hitCount = 0;
                String taskCompletion = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置拦截平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置来袭目标
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetplatformName = systemCombatPlatformList.get(1).getPlatformName();//平台
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();//武器

                    //按项目、方案、运行次数 计算每个方案的值
                    SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                    sensorDetectionAttempt.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    sensorDetectionAttempt.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                    sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                    sensorDetectionAttempt.setTargetID(targetID);

                    WeaponEndgame weaponEndgame = new WeaponEndgame();
                    weaponEndgame.setTargetID(targetID);
                    weaponEndgame.setParentFiringUnitID(sidePlatformId);
                    weaponEndgame.setExperId(experId + "");
                    weaponEndgame.setPlanId(planId + "");
                    weaponEndgame.setRunSeqNo(runSeqNo + "");
                    //选择到武器
                    if(!"".equals(weaponName)){
                        WeaponFired weaponFired = new WeaponFired();
                        weaponFired.setExperId(experId + "");
                        weaponFired.setPlanId(planId + "");
                        weaponFired.setRunSeqNo(runSeqNo + "");
                        weaponFired.setFiringUnitSide(target);
                        weaponFired.setFiringUnitID(targetID);
                        weaponFired.setWeaponClass(weaponName);
                        // 查询武器WeaponID
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                        StringBuffer sb = new StringBuffer();

                        if(weaponIds != null && weaponIds.size() > 1){
                            number = weaponIds.size();
                            for (int i = 0; i < number; i++) {
                                sb.append(weaponIds.get(i)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            weaponEndgame.setTargetID(weaponId);
                            weaponEndgame.setParentFiringUnitID(targetID);
                            sensorDetectionAttempt.setTargetID(weaponId);
                            //发现目标数量
                            number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount1(sensorDetectionAttempt);
                            //拦截目标数量
                            hitCount = weaponEndgameDao.selectWeaponHitCount(weaponEndgame);
                        }else{
                            number = 0;
                            hitCount = 0;
                        }
                    }else{
                        //发现目标数量
                        number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount1(sensorDetectionAttempt);
                        //拦截目标数量
                        hitCount = weaponEndgameDao.selectWeaponHitCount(weaponEndgame);
                    }
                    DecimalFormat df = new DecimalFormat("0.000");
                    taskCompletion = df.format(number - hitCount);
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //打击方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(sidePlatformName);
                //拦截用的武器名称
                systemIndicatorCountResult1.setStrikePlatform(weaponName);
                if(weaponName == null || "".equals(weaponName)){
                    //目标名称
                    systemIndicatorCountResult1.setTarget(targetplatformName);
                }else{
                    //目标名称
                    systemIndicatorCountResult1.setTarget(weaponName);
                }
                //来袭目标数量（个）
                systemIndicatorCountResult1.setTargetWeaponNum(number);
                //目标被拦截数量（个）
                systemIndicatorCountResult1.setHitTargetWeaponNum(hitCount);
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //诱骗成功率
        if(id == 56){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String sidePlatformName = "";
                String sidePlatformId = "";
                String target = "";
                String targetID = "";
                String targetplatformName = "";
                String weaponName = "";
                int planId = 0;
                int runSeqNo = 0;
                int platformCount = 0;
                int interceptionsSuccessfulNumber = 0 ;
                String taskCompletion = "";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置诱骗平台
                    side = systemCombatPlatformList.get(0).getSideName();
                    sidePlatformName = systemCombatPlatformList.get(0).getPlatformName();
                    sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();

                    //配置目标
                    target = systemCombatPlatformList.get(1).getSideName();
                    targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                    targetplatformName = systemCombatPlatformList.get(1).getPlatformName();//平台
                    weaponName = systemCombatPlatformList.get(1).getWeaponName();//武器

                    //按项目、方案、运行次数 计算每个方案的值
                    DecoyTowed decoyTowed = new DecoyTowed();
                    decoyTowed.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    decoyTowed.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    decoyTowed.setRunSeqNo(runSeqNo + "");
                    decoyTowed.setFiringUnitID(sidePlatformId);
                    decoyTowed.setFiringUnitName(sidePlatformName);
                    decoyTowed.setFiringUnitSide(side);
//                    decoyTowed.setTargetContactID(target);
                    decoyTowed.setbSuccess("");
                    //平台释放数
                    platformCount = decoyTowedDao.selectDecoyTowedCount(decoyTowed);
                    if(!"".equals(weaponName)){
                        WeaponFired weaponFired = new WeaponFired();
                        weaponFired.setExperId(experId + "");
                        weaponFired.setPlanId(planId + "");
                        weaponFired.setRunSeqNo(runSeqNo + "");
                        weaponFired.setFiringUnitSide(target);
                        weaponFired.setFiringUnitID(targetID);
                        weaponFired.setWeaponClass(weaponName);
                        // 查询武器WeaponID
                        List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);
                        StringBuffer sb = new StringBuffer();
                        int number = 0;
                        if(weaponIds != null && weaponIds.size() > 1){
                            number = weaponIds.size();
                            for (int i = 0; i < number; i++) {
                                sb.append(weaponIds.get(i)).append(",");
                            }
                            String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                            decoyTowed.setTargetContactID(weaponId);
                            //平台释放数(武器)
                            platformCount = decoyTowedDao.selectDecoyTowedCount(decoyTowed);
                        }else{
                            platformCount =0;
                        }
                    }

                    decoyTowed.setbSuccess("True");
                    //拦截成功数量
                    interceptionsSuccessfulNumber  = decoyTowedDao.selectDecoyTowedCount(decoyTowed);
                    if(platformCount == 0){
                        taskCompletion = "0.000";
                    }else{
                        DecimalFormat df = new DecimalFormat("0.000");
                        taskCompletion = df.format((float)interceptionsSuccessfulNumber / platformCount);
                    }
                }else{
                    taskCompletion = "0.000";
                }

                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //打击平台
                systemIndicatorCountResult1.setEnemyPlatform(sidePlatformName);
                //诱骗成功率
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //效费比
        if(id == 57){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                String target = "";
                Integer planId = 0;
                Integer runSeqNo = 0;
                String taskCompletion = "0.000";
                float sideValue = 0;
                float targetValue = 0;
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    //配置推演方
                    side = systemCombatPlatformList.get(0).getSideName();
                    //配置目标方
                    target = systemCombatPlatformList.get(1).getSideName();

                    InitOrderBattle initOrderBattle = new InitOrderBattle();
                    initOrderBattle.setExperId(experId);
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    initOrderBattle.setPlanId(planId);
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    initOrderBattle.setRunSeqNo(runSeqNo);
                    initOrderBattle.setUnitSide(side);

                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    weaponFired.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(side);

                    DecoyTowed decoyTowed = new DecoyTowed();
                    decoyTowed.setExperId(experId + "");
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    decoyTowed.setPlanId(planId + "");
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    decoyTowed.setRunSeqNo(runSeqNo + "");
                    decoyTowed.setFiringUnitSide(side);

                    //我方战损
                    String sideUnitValue = initorderBattleDao.selectBattleDamageInfo(initOrderBattle);
                    //我方武器消耗费用
                    String sideWeaponValue = weaponFiredDao.selectWeaponsConsumption(weaponFired);
                    //我方诱饵
                    String sideBaitValue = decoyTowedDao.selectDecoyTowedInfo(decoyTowed);

                    //敌方
                    initOrderBattle.setUnitSide(target);
                    weaponFired.setFiringUnitSide(target);
                    decoyTowed.setFiringUnitSide(target);
                    //敌方战损
                    String targetUnitValue = initorderBattleDao.selectBattleDamageInfo(initOrderBattle);
                    //敌方武器消耗费用
                    String targetWeaponValue = weaponFiredDao.selectWeaponsConsumption(weaponFired);
                    //敌方诱饵
                    String targetBaitValue = decoyTowedDao.selectDecoyTowedInfo(decoyTowed);
                    DecimalFormat df = new DecimalFormat("0.000");
                    sideValue = Float.valueOf(sideUnitValue == null ? "0" : sideUnitValue) + Float.valueOf(sideWeaponValue == null ? "0" : sideWeaponValue) + Float.valueOf(sideBaitValue == null ? "0" : sideBaitValue);
                    targetValue = Float.valueOf(targetUnitValue == null ? "0" : targetUnitValue) + Float.valueOf(targetWeaponValue == null ? "0" : targetWeaponValue) + Float.valueOf(targetBaitValue == null ? "0" : targetBaitValue);
                    if(String.valueOf(sideValue).equals("0.0")){
                        taskCompletion = "0.000";
                    }else{
                        taskCompletion = df.format(targetValue / sideValue);
                    }
                }else{
                    taskCompletion = "0.000";
                }
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                systemIndicatorCountResult1.setSideEconomicLosses(String.valueOf(sideValue));
                //目标方
                systemIndicatorCountResult1.setTarget(target);
                systemIndicatorCountResult1.setTargetEconomicLosses(String.valueOf(targetValue));
                //探测最远距离
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        //交换比
        if(id == 58){
            for(int k=0;k<experDisList.size();k++){
                String side = "";
                //配置被打击平台 配置到平台
                String target = "";
                Integer planId = 0;
                Integer runSeqNo = 0;
                int platFormCount = 0;
                int destroyPlatFormCount =0;
                String taskCompletion = "0.000";
                if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                    side = systemCombatPlatformList.get(0).getSideName();
                    //配置被打击平台 配置到平台
                    target = systemCombatPlatformList.get(1).getSideName();

                    //按项目、方案、运行次数 计算每个方案的值
                    FinishOrderBattle finishOrderBattle = new FinishOrderBattle();
                    finishOrderBattle.setExperId(experId);
                    planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                    finishOrderBattle.setPlanId(planId);
                    runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                    finishOrderBattle.setRunSeqNo(runSeqNo);
                    finishOrderBattle.setUnitSide(side);
                    //我方死亡数量
                    platFormCount = finishOrderBattleDao.selectSideDestroyCount(finishOrderBattle);
                    finishOrderBattle.setUnitSide(target);
                    //敌方死亡数量
                    destroyPlatFormCount = finishOrderBattleDao.selectTargetDestroyCount(finishOrderBattle);
                    DecimalFormat df = new DecimalFormat("0.000");

                    if(destroyPlatFormCount != 0){
                        taskCompletion = df.format((float) platFormCount / destroyPlatFormCount);
                    }else{
                        taskCompletion = "0.000";
                    }
                }else{
                    taskCompletion = "0.000";
                }
                //配置打击平台 打击方配置到平台
                SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
                systemIndicatorCountResult1.setIndicatorId(id);
                //推演方
                systemIndicatorCountResult1.setSide(side);
                systemIndicatorCountResult1.setExperId(experId);
                systemIndicatorCountResult1.setPlanId(planId);
                systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
                //目标方
                systemIndicatorCountResult1.setTarget(target);
                //推演方被摧毁平台数量
                systemIndicatorCountResult1.setSideDestroyedPlatformNum(platFormCount);
                //目标方被摧毁平台数量
                systemIndicatorCountResult1.setTargetDestroyedPlatformNum(destroyPlatFormCount);
                //交换比
                systemIndicatorCountResult1.setTaskComplete(taskCompletion);
                systemIndicatorCountResult1.setNodeKey(nodeKey);
                systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
            }
        }
        return resultMap;
    }
    /**
     * 发现概率
     *@author 徐佩
     *@date 2022/10/25 14:33
     *@param
     *@return void
     */
    private void probabilityOfDiscovery(List<Map<String, Object>> experDisList,int id,int experId,String nodeKey, List<SystemCombatPlatform>  systemCombatPlatformList,String sensorType){
        for(int k=0;k<experDisList.size();k++){
            String side = "";
            String target = "";
            Integer planId = null;
            Integer runSeqNo = null;
            String taskCompletion = "";
            int platFormCount = 0;
            String sensorName = "";
            String platformName = "";
            String targetID = "";
            String targetPlatformName = "";
            String weaponName = "";
            Integer destroyPlatFormCount = null;
            if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                //配置推演方
                side = systemCombatPlatformList.get(0).getSideName();
                platformName = systemCombatPlatformList.get(0).getPlatformName();
                sensorName = systemCombatPlatformList.get(0).getSensorName();
                String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                //配置目标方
                target = systemCombatPlatformList.get(1).getSideName();
                targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                weaponName = systemCombatPlatformList.get(1).getWeaponName();

                //按项目、方案、运行次数 计算每个方案的值
                SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                sensorDetectionAttempt.setExperId(experId + "");
                planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                sensorDetectionAttempt.setPlanId(planId + "");
                runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                sensorDetectionAttempt.setSensorName(sensorName);
                sensorDetectionAttempt.setSensorParentSide(side);
                sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                sensorDetectionAttempt.setTargetID(targetID);
                sensorDetectionAttempt.setSensorType(sensorType);

                //发现过敌方某平台数量
                int count  = sensorDetectionAttemptDao.selectFindEnemyPlatform(sensorDetectionAttempt);

                int number = 0;
                if(!"".equals(weaponName)){
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    weaponFired.setPlanId(planId + "");
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(target);
                    weaponFired.setFiringUnitID(targetID);
                    weaponFired.setWeaponClass(weaponName);
                    // 查询武器WeaponID
                    List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                    StringBuffer sb = new StringBuffer();
                    if(weaponIds != null && weaponIds.size() > 0){
                        for (int i = 0; i < weaponIds.size(); i++) {
                            sb.append(weaponIds.get(i)).append(",");
                        }
                        String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                        sensorDetectionAttempt.setTargetID(weaponId);
                        //探测到目标的数量
                        number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                    }else{
                        number = 0;
                    }
                }else{
                    sensorDetectionAttempt.setTargetID(targetID);
                    //探测到目标的数量
                    number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                }

                DecimalFormat df = new DecimalFormat("0.000");
                if(count == 0){
                    taskCompletion = "0.000";
                }else{
                    taskCompletion = df.format((float) number/count);
                }
            }else{
                taskCompletion = "0.000";
            }
            SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
            systemIndicatorCountResult1.setIndicatorId(id);
            //探测方
            systemIndicatorCountResult1.setSide(side);
            systemIndicatorCountResult1.setExperId(experId);
            systemIndicatorCountResult1.setPlanId(planId);
            systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
            //探测平台
            systemIndicatorCountResult1.setEnemyPlatform(platformName);
            //探测用的传感器名称
            systemIndicatorCountResult1.setStrikePlatform(sensorName);

            if(weaponName != null && !"".equals(weaponName)){
                //目标名称
                systemIndicatorCountResult1.setTarget(weaponName);
            }else{
                //目标名称
                systemIndicatorCountResult1.setTarget(targetPlatformName);
            }

            //发现概率
            systemIndicatorCountResult1.setTaskComplete(taskCompletion);
            systemIndicatorCountResult1.setNodeKey(nodeKey);
            systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
        }
    }
    /**
     *非声特征隐身能力（红外、雷达、磁） 发现概率
     *@author 徐佩
     *@date 2022/10/26 16:57
     *@param
     *@return void
     */
    private void probabilityOfDtection(List<Map<String, Object>> experDisList,int id,int experId,String nodeKey, List<SystemCombatPlatform>  systemCombatPlatformList){
        for(int k=0;k<experDisList.size();k++){
            String side = "";
            String target = "";
            Integer planId = null;
            Integer runSeqNo = null;
            String taskCompletion = "";
            int platFormCount = 0;
            String sensorName = "";
            String platformName = "";
            String targetID = "";
            String weaponName = "";
            String targetPlatformName = "";
            Integer destroyPlatFormCount = null;
            if(systemCombatPlatformList != null && systemCombatPlatformList.size() >1){
                //配置推演方
                side = systemCombatPlatformList.get(0).getSideName();
                platformName = systemCombatPlatformList.get(0).getPlatformName();
                sensorName = systemCombatPlatformList.get(0).getSensorName();
                String sidePlatformId = systemCombatPlatformList.get(0).getPlatformId();
                //配置目标方
                target = systemCombatPlatformList.get(1).getSideName();
                targetID = systemCombatPlatformList.get(1).getPlatformId();//平台
                targetPlatformName = systemCombatPlatformList.get(1).getPlatformName();
                weaponName = systemCombatPlatformList.get(1).getWeaponName();

                //按项目、方案、运行次数 计算每个方案的值
                SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                sensorDetectionAttempt.setExperId(experId + "");
                planId = Integer.parseInt(String.valueOf(experDisList.get(k).get("planId")));
                sensorDetectionAttempt.setPlanId(planId + "");
                runSeqNo = Integer.parseInt(String.valueOf(experDisList.get(k).get("runSeqNo")));
                sensorDetectionAttempt.setRunSeqNo(runSeqNo + "");
                sensorDetectionAttempt.setSensorName(sensorName);
                sensorDetectionAttempt.setSensorParentSide(side);
                sensorDetectionAttempt.setSensorParentID(sidePlatformId);
                sensorDetectionAttempt.setTargetID(targetID);
                //发现过敌方某平台数量
                int count = 0;
                Integer n  = sensorDetectionAttemptDao.selectFindPlatform(sensorDetectionAttempt);
                if(n != null){
                    count = n;
                }
                int number = 0;
                if(!"".equals(weaponName)){
                    WeaponFired weaponFired = new WeaponFired();
                    weaponFired.setExperId(experId + "");
                    weaponFired.setPlanId(planId + "");
                    weaponFired.setRunSeqNo(runSeqNo + "");
                    weaponFired.setFiringUnitSide(target);
                    weaponFired.setFiringUnitID(targetID);
                    weaponFired.setWeaponClass(weaponName);
                    // 查询武器WeaponID
                    List<String> weaponIds = weaponFiredDao.selectLaunchingWeapons(weaponFired);

                    StringBuffer sb = new StringBuffer();
                    if(weaponIds != null && weaponIds.size() > 0){
                        for (int i = 0; i < weaponIds.size(); i++) {
                            sb.append(weaponIds.get(i)).append(",");
                        }
                        String weaponId = sb.deleteCharAt(sb.length()-1).toString();
                        sensorDetectionAttempt.setTargetID(weaponId);
                        //探测到目标的数量
                        number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                    }else{
                        number = 0;
                    }
                }else{
                    sensorDetectionAttempt.setTargetID(targetID);
                    //探测到目标的数量
                    number = sensorDetectionAttemptDao.selectFindEnemyPlatformCount(sensorDetectionAttempt);
                }

                DecimalFormat df = new DecimalFormat("0.000");
                if(number == 0){
                    taskCompletion = "0.000";
                }else{
                    taskCompletion = df.format((float) count / number);
                }
            }else{
                taskCompletion = "0.000";
            }
            SystemIndicatorCountResult systemIndicatorCountResult1 = new SystemIndicatorCountResult();
            systemIndicatorCountResult1.setIndicatorId(id);
            //探测方
            systemIndicatorCountResult1.setSide(side);
            systemIndicatorCountResult1.setExperId(experId);
            systemIndicatorCountResult1.setPlanId(planId);
            systemIndicatorCountResult1.setRunSeqNo(runSeqNo);
            //探测平台
            systemIndicatorCountResult1.setEnemyPlatform(platformName);
            //探测用的传感器名称
            systemIndicatorCountResult1.setStrikePlatform(sensorName);
            if(weaponName == null || "".equals(weaponName)){
                //目标名称
                systemIndicatorCountResult1.setTarget(targetPlatformName);
            }else{
                //目标名称
                systemIndicatorCountResult1.setTarget(weaponName);
            }

            //发现概率
            systemIndicatorCountResult1.setTaskComplete(taskCompletion);
            systemIndicatorCountResult1.setNodeKey(nodeKey);
            systemIndicatorCountResultDao.insert(systemIndicatorCountResult1);
        }
    }
    /**
     * 单计算结果查询
     *@author 徐佩
     *@date 2022/10/11 20:21
     *@param
     *@return
     */
    public Map<String,Object> calculationIndex(SystemIndicatorCountResult systemIndicatorCountResult){
        Map<String,Object> map = new HashMap<>();
        SystemIndicatorCountResult systemIndicatorCountResult1 = systemIndicatorCountResultDao.selectSingleIndicatorResultByParams(systemIndicatorCountResult);
        if(systemIndicatorCountResult1 != null){
            map.put("number",systemIndicatorCountResult1.getTaskComplete());
        }else{
            map.put("number",0);
        }
        return map;
    }

    /**
     * 添加贝叶斯信息
     *@author 徐佩
     *@date 2022/10/18 16:19
     *@param
     *@return int
     */
    @Override
    public Map<String,Object> addBayesInfo(SystemDirectedRelationDto systemDirectedRelationDto) {
        Map<String,Object> map =  new HashMap<>();
        int num = 0;
        int estimateSystemId = systemDirectedRelationDto.getEstimateSystemId();
        String name = JSONUtil.toJsonPrettyStr(systemDirectedRelationDto.getName());
        String description =JSONUtil.toJsonPrettyStr(systemDirectedRelationDto.getDescription());
        String param = JSONUtil.toJsonStr(systemDirectedRelationDto.getParam());
        int experId =  systemDirectedRelationDto.getExperId();
        try {
            File middleFile = new File(ResourceUtils.getURL("").getPath());
            String pathStr = middleFile.getAbsolutePath();
            String exePath = "";
            String comd1 = "";
            boolean isWindows = systemUtils.isWindows();
            boolean isKylin = systemUtils.isKylinOS();
            if(isWindows){
                pathStr = pathStr.replace("\\target\\classes", "");
                exePath = pathStr + "\\bayes\\bayes.exe";
                comd1 = " -t "+ pathStr + "\\bayes\\bayesFile -d 5";
            }
            if(isKylin){
                pathStr = pathStr.replace("/target/classes", "");
                exePath = pathStr + "/bayes/bayes";
                comd1 = " -t "+ pathStr + "/bayes/bayesFile -d 5";
            }
            String params = JSONObject.toJSONString(JSONObject.toJSONString(systemDirectedRelationDto.getParam()));
            String comd = " 0 --est_sys_id " + estimateSystemId +"  --exper_id " + experId + " -n ";
            String cm = exePath + comd + params + comd1;
            String result = byesUtil.decode(cm);
            if("initialize_success".equals(result)){
                //初始化成功返回
                SystemDirectedRelation systemDirectedRelation = new SystemDirectedRelation();
                systemDirectedRelation.setEstimateSystemId(estimateSystemId);
                SystemDirectedRelation SystemDirectedRelation1 = systemDirectedRelationDao.selectByPrimaryKey(systemDirectedRelation);
                if(SystemDirectedRelation1 == null ){
                    //新增
                    num = systemDirectedRelationDao.insert(estimateSystemId,name,description,param);
                }else{
                    num = systemDirectedRelationDao.updateByPrimaryKey(estimateSystemId,name,description,param);
                }
                map.put("msg","成功");
                map.put("code",200);
            }else{
                if("Input is not a valid edge list".equals(result)){
                    map.put("msg","网络无效（有环）");
                    map.put("code",400);
                    LOGGER.info("贝叶斯>>>>>>>网络无效（有环）");
                }else{
                    if("".equals(result)){
                        LOGGER.info("贝叶斯>>>>>>>初始化结果为空");
                    }
                    map.put("msg","初始化失败");
                    map.put("code",401);
                    LOGGER.info("贝叶斯>>>>>>>初始化失败");
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return map;
    }

    /**
     * 查询贝叶斯信息
     *@author 徐佩
     *@date 2022/10/18 16:32
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemDirectedRelation>
     */
    @Override
    public SystemDirectedRelationDto queryBayesInfo(SystemDirectedRelation systemDirectedRelation) {
        SystemDirectedRelation tt = systemDirectedRelationDao.selectByPrimaryKey(systemDirectedRelation);
        SystemDirectedRelationDto systemDirectedRelationDto1 = new SystemDirectedRelationDto();
        if(tt != null){
            //        systemDirectedRelationDto1.setEstimateSystemId(tt.getEstimateSystemId());
            systemDirectedRelationDto1.setName(JSONUtil.parseArray(tt.getName()));
            systemDirectedRelationDto1.setParam(JSONUtil.parseArray(tt.getParam()));
            systemDirectedRelationDto1.setDescription(JSONUtil.parseArray(tt.getDescription()));
        }
        return systemDirectedRelationDto1;
    }
    /**
     * 计算贝叶斯网络
     *@author 徐佩
     *@date 2022/10/22 15:04
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public Map<String, Object> calculateBayes(SystemDirectedRelationDto systemDirectedRelationDto) {
        Map<String, Object> map = new HashMap<>();
        try {
            int estimateSystemId = systemDirectedRelationDto.getEstimateSystemId();
            File middleFile = new File(ResourceUtils.getURL("").getPath());
            String pathStr = middleFile.getAbsolutePath();
            boolean isWindows = systemUtils.isWindows();
            boolean isKylin = systemUtils.isKylinOS();
            String exePath = "";
            String comd1 = "";
            if(isWindows){
                pathStr = pathStr.replace("\\target\\classes", "");
                exePath = pathStr + "\\bayes\\bayes.exe";
                comd1 = " --est_sys_id " + estimateSystemId +" -t "+ pathStr + "\\bayes\\bayesFile";
            }
            if(isKylin){
                pathStr = pathStr.replace("/target/classes", "");
                exePath = pathStr + "/bayes/bayes";
                comd1 = " -t "+ pathStr + "/bayes/bayesFile -d 5";
            }
            String params = JSONObject.toJSONString(JSONObject.toJSONString(systemDirectedRelationDto.getParam()));
            String comd = " 1 -e ";
            String cm = exePath + comd + params + comd1;
            String result = byesUtil.decode(cm);
            int num = 0;
            if(result.contains("is not in list") || result.contains("out of bounds") || "".equals(result)){
                map.put("code",400);
                map.put("msg","查询值不在离散样本中");
                LOGGER.info("贝叶斯计算>>>>>>查询值不在离散样本中");
                if("".equals(result)){
                    LOGGER.info("贝叶斯计算>>>>>>贝叶斯计算结果是空");
                    map.put("msg","贝叶斯计算结果是空");
                }
                return map;
            }else{
                List<Map<String,Object>> mapList  = objectMapper.readValue(result, List.class);
                if(mapList != null && mapList.size() > 0){
                    for (int i = 0; i < mapList.size(); i++) {
                        SystemBayesResult systemBayesResult = new SystemBayesResult();
                        //关键性因素存在空
                        if(i == mapList.size()-1){
                            Map map1 = mapList.get(i);
                            if(!map1.isEmpty()){
                                systemBayesResult.setFlag(1);
                                //指标模板id
                                int id = Integer.valueOf(mapList.get(i).get("node").toString());
                                Map<String,Object> idMap = templateManagementDao.selectByPrimaryKey(id);
                                systemBayesResult.setNodeId(Integer.valueOf(mapList.get(i).get("node").toString()));
                                systemBayesResult.setExperId(systemDirectedRelationDto.getExperId());
                                systemBayesResult.setNodeKey(systemDirectedRelationDto.getNodeKey());
                                systemBayesResult.setNode(idMap.get("nodeName").toString());
                                systemBayesResult.setIndexValue(mapList.get(i).get("range").toString());
                                systemBayesResult.setProbability(mapList.get(i).get("value").toString());
                                systemBayesResult.setIndicatorId(systemDirectedRelationDto.getIndicatorId());
                                systemBayesResult.setFlag(1);
                            }
                        }else{
                            //指标模板id
                            int id = Integer.valueOf(mapList.get(i).get("node").toString());
                            Map<String,Object> idMap = templateManagementDao.selectByPrimaryKey(id);
                            systemBayesResult.setNodeId(Integer.valueOf(mapList.get(i).get("node").toString()));
                            systemBayesResult.setExperId(systemDirectedRelationDto.getExperId());
                            systemBayesResult.setNodeKey(systemDirectedRelationDto.getNodeKey());
                            systemBayesResult.setNode(idMap.get("nodeName").toString());
                            systemBayesResult.setIndicatorId(systemDirectedRelationDto.getIndicatorId());
                            systemBayesResult.setFlag(0);
                            systemBayesResult.setIndexValue(mapList.get(i).get("range").toString());
                            systemBayesResult.setProbability(mapList.get(i).get("value").toString());
                        }
                        List<SystemBayesResult> systemBayesResultList = systemBayesResultDao.selectCount(systemBayesResult);
                        if(systemBayesResultList != null && systemBayesResultList.size() >0){
                            systemBayesResult.setId(systemBayesResultList.get(0).getId());
                            num = systemBayesResultDao.updateByPrimaryKey(systemBayesResult);
                        }else{
                            num = systemBayesResultDao.insert(systemBayesResult);
                        }
                    }
                }
            }
            if(num > 0 ){
                map.put("code",200);
                map.put("msg","计算成功");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }
    /**
     * 查询贝叶斯指标计算结果
     *@author 徐佩
     *@date 2022/10/22 15:02
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @Override
    public Map<String, Object> queryBayesResult(SystemBayesResult systemBayesResult) {
        Map<String, Object> map = new HashMap<>();
        List<SystemBayesResult> bayesResultList = systemBayesResultDao.selectByPrimaryKey(systemBayesResult);
        List<SystemBayesResult> maxProbability = systemBayesResultDao.selectMaxProbabilityInfo(systemBayesResult);
        map.put("bayesResultList",bayesResultList);
        map.put("maxProbability",maxProbability);
        return map;
    }
    /**
     * 可信度分析
     *@author 徐佩
     *@date 2022/10/24 17:44
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public Map<String, Object> reliabilityAnalysis(SystemAnalysisOfCredibility systemAnalysisOfCredibility) {
        Map<String, Object> map1 = new HashMap<>();
        EstimateSystemResult estimateSystemResult = new EstimateSystemResult();
        estimateSystemResult.setExperId(systemAnalysisOfCredibility.getExperId());
        estimateSystemResult.setEstimateSystemId(systemAnalysisOfCredibility.getEstimateSystemId());
        estimateSystemResult.setTemplateLineId(systemAnalysisOfCredibility.getIndicatorId());
        Map<String,Object> map = estimateSystemDao.selectEstimateSystemResultInfo(estimateSystemResult);
        if(map == null){
            map1.put("msg","指标未计算，请先计算指标！");
            map1.put("code",409);
            return map1;
        }
        String score = map.get("score").toString();
        String[] stringOfMarks = score.split(",");
        double[] marks = new double[stringOfMarks.length];
        for (int i = 0; i < stringOfMarks.length ; i++) {
            marks[i] = Double.parseDouble(stringOfMarks[i]);
        }
        double standardResult = this.standardDiviation(marks);

        Integer experId = systemAnalysisOfCredibility.getExperId();
        Integer estimateSystemId = systemAnalysisOfCredibility.getEstimateSystemId();
        Integer indicatorId = systemAnalysisOfCredibility.getIndicatorId();
        String nodeKey = systemAnalysisOfCredibility.getNodeKey();
        //置信水平值
        Double confidenceLevel = systemAnalysisOfCredibility.getConfidenceLevel();
        //置信区间半径
        Double confidenceRedius = systemAnalysisOfCredibility.getConfidenceRedius();
        //实验次数
        Integer runNum = systemAnalysisOfCredibility.getRunNum();
        int num = 0;
        try {
            File middleFile = new File(ResourceUtils.getURL("").getPath());
            String pathStr = middleFile.getAbsolutePath();
            String exePath = "";
            boolean isWindows = systemUtils.isWindows();
            boolean isKylin = systemUtils.isKylinOS();
            if(isWindows){
                pathStr = pathStr.replace("\\target\\classes", "");
                exePath = pathStr + "\\bayes\\estimator.exe ";
            }
            if(isKylin){
                pathStr = pathStr.replace("/target/classes", "");
                exePath = pathStr + "/bayes/estimator.exe ";
            }
            String params = exePath + confidenceRedius+ " " + runNum + " " + standardResult + " -a " + confidenceLevel;
            String result = byesUtil.decode(params);
            if(result == null || "".equals(result)){
                LOGGER.info("可信度分析计算结果：" + result);
                map1.put("msg","可信度分析计算结果为空");
                map1.put("code",410);
                return map1;
            }

            JSONArray jsonArray = JSONUtil.parseArray(result);
            ArrayList<Map> mapList  = jsonArray.toList(Map.class);
            if(mapList != null && mapList.size() > 0){
                for (int i = 0; i < mapList.size(); i++) {
                    SystemAnalysisOfCredibility systemAnalysisOfCredibility1 = new SystemAnalysisOfCredibility();
                    systemAnalysisOfCredibility1.setExperId(experId);
                    systemAnalysisOfCredibility1.setEstimateSystemId(estimateSystemId);
                    systemAnalysisOfCredibility1.setIndicatorId(indicatorId);
                    systemAnalysisOfCredibility1.setNodeKey(nodeKey);
                    systemAnalysisOfCredibility1.setConfidenceLevel(confidenceLevel);
                    systemAnalysisOfCredibility1.setConfidenceRedius(confidenceRedius);
                    systemAnalysisOfCredibility1.setRunNum(runNum);
                    systemAnalysisOfCredibility1.setEvaluateExperimentNum(Integer.valueOf(mapList.get(i).get("est_counts").toString()));
                    systemAnalysisOfCredibility1.setNeedToTxperimentNum(Integer.valueOf(mapList.get(i).get("remain_counts").toString()));
                    systemAnalysisOfCredibility1.setResult(mapList.get(i).get("is_enough").toString());
                    List<SystemAnalysisOfCredibility> systemAnalysisOfCredibilityList = systemAnalysisOfCredibilityDao.selectByPrimaryKey(systemAnalysisOfCredibility1);
                    if(systemAnalysisOfCredibilityList != null && systemAnalysisOfCredibilityList.size() > 0){
                        systemAnalysisOfCredibility1.setId(systemAnalysisOfCredibilityList.get(0).getId());
                        num = systemAnalysisOfCredibilityDao.updateByPrimaryKey(systemAnalysisOfCredibility1);
                    }else{
                        num = systemAnalysisOfCredibilityDao.insert(systemAnalysisOfCredibility1);
                    }
                    systemAnalysisOfCredibility.setEvaluateExperimentNum(Integer.valueOf(mapList.get(i).get("est_counts").toString()));
                    systemAnalysisOfCredibility.setNeedToTxperimentNum(Integer.valueOf(mapList.get(i).get("remain_counts").toString()));
                    //   systemAnalysisOfCredibility.setId(num);
                    systemAnalysisOfCredibility.setResult(mapList.get(i).get("is_enough").toString());
                    map1.put("systemAnalysisOfCredibility",systemAnalysisOfCredibility);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return map1;
    }

    /**
     * 标准方差
     *@author 徐佩
     *@date 2022/11/2 9:41
     *@param
     *@return double
     */
    private double standardDiviation(double[] x){
        int m = x.length;
        double sum = 0;
        //求和
        for (int i = 0; i < m; i++) {
            sum += x[i];
        }
        //求平均值
        double dAve = sum / m;
        double dVar = 0;
        for (int i = 0; i < m; i++) {
            dVar += (x[i] - dAve) * (x[i] - dAve);
        }
        return Math.sqrt(dVar / m);
    };

    /**
     * C#中的时间（timespan）转成成分钟
     *@author 徐佩
     *@date 2022/10/26 15:17
     *@param
     *@return float
     */
    public float conversionTimeSpanToMinutes(String time){
        String day = time.substring(0,time.indexOf("."));
        String timeSpan = time.substring(day.length()+1,time.length());
        String[] arrminutes = timeSpan.split(":");
        float second = Integer.parseInt(arrminutes[2])/60f;
        float minutes = Integer.parseInt(day)*24*60 + Integer.parseInt(arrminutes[0])*60+Integer.parseInt(arrminutes[1]) + second;
        return minutes;
    }
    /**
     * 获取最大持续时间（秒）
     *@author 徐佩
     *@date 2022/11/2 9:35
     *@param
     *@return int
     */
    @Override
    public int getMaxMunDuration(SensorDetectionAttempt sensorDetectionAttempt) {
        List<Map<String,Object>> durationList = sensorDetectionAttemptDao.selectMaxDuration(sensorDetectionAttempt);
        List reslutList = new ArrayList<>();
        boolean isFirstSuccess = true;
        int minTime=0;
        int maxTime=0;
        for (int j = 0; j < durationList.size(); j++) {
            String result=durationList.get(j).get("DetectionResult").toString();//当前元素
            if("SUCCESS".equals(result)){
                //找到Success
                if(isFirstSuccess){
                    //第一个Sucess
                    maxTime= Math.round(Float.parseFloat(durationList.get(j).get("time").toString()));
                    minTime = maxTime;
                    isFirstSuccess = false;
                }else{
                    maxTime=Math.round(Float.parseFloat(durationList.get(j).get("time").toString()));
                }
                if(j == durationList.size()-1){
                    reslutList.add(maxTime - minTime);
                }
            }else{
                //Flase
                isFirstSuccess = true;
                reslutList.add(maxTime - minTime);
                maxTime = 0;
                minTime = 0;
            }
        }
        int max = 0;
        if(reslutList != null && reslutList.size() > 0){
            max = (int) Collections.max(reslutList);
        }
        return max;
    }
    /**
     *查询可信度分析
     *@author 徐佩
     *@date 2022/10/24 19:54
     *@param
     *@return com.hsfw.dbmodule.utils.BaseResponse
     */
    @Override
    public SystemAnalysisOfCredibility queryReliabilityAnalysisInfo(SystemAnalysisOfCredibility systemAnalysisOfCredibility) {
        return systemAnalysisOfCredibilityDao.selectByEstimateSystemId(systemAnalysisOfCredibility);
    }
    /**
     * 计算敏感因素
     *@author 徐佩
     *@date 2022/12/28 10:54
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public Map<String, Object> calculateAnalysisOfFactor(EstimateResultParamDto estimateResultParamDto) {
        String experId = estimateResultParamDto.getExperId().toString();
        String templateLineId = estimateResultParamDto.getTemplateLineId().toString();
        String estimateSystemId = estimateResultParamDto.getEstimateSystemId().toString();
        String nodeKey = estimateResultParamDto.getNodeKey();
        List<Map<String,Object>> list = estimateSystemDao.selectResultParamList(experId);
        List<String> strings = null;
        for (int i = 0; i < list.size(); i++) {
            String paramValue = list.get(i).get("paramId").toString();
            Map<String,Object> paramValueMap = estimateSystemDao.selectResultParamList1(experId,paramValue);
            String planId = paramValueMap.get("planId").toString();
            String[] split = planId.split(",");
            strings = Arrays.asList(split);
            Map<String,Object> paramScoreMap = estimateSystemDao.selectParamScoreList(experId,templateLineId,estimateSystemId,strings);
            if(paramScoreMap != null) {
                SystemIndicatorMeanValue systemIndicatorMeanValue = new SystemIndicatorMeanValue();
                systemIndicatorMeanValue.setExperId(Integer.valueOf(experId));
                systemIndicatorMeanValue.setEstimateSystemId(Integer.valueOf(estimateSystemId));
                systemIndicatorMeanValue.setIndicatorId(Integer.valueOf(templateLineId));
                systemIndicatorMeanValue.setNodeKey(nodeKey);
                systemIndicatorMeanValue.setParamId(list.get(i).get("paramId").toString());
                systemIndicatorMeanValue.setMeanValue(String.valueOf(paramScoreMap.get("score")));
                List<SystemIndicatorMeanValue> list1 = systemIndicatorMeanValueDao.selectByPrimaryKey(systemIndicatorMeanValue);
                if (list1 != null && list1.size() > 0) {
                    systemIndicatorMeanValueDao.update(systemIndicatorMeanValue);
                } else {
                    systemIndicatorMeanValueDao.insert(systemIndicatorMeanValue);
                }
            }
        }
        //查询均值的最大值和最小值
        List<Map<String,Object>> mList = systemIndicatorMeanValueDao.selectMaxAndMinValue(experId,templateLineId,estimateSystemId,nodeKey);
        if(mList !=null && mList.size() > 0){
            DecimalFormat df = new DecimalFormat("0.000");
            for (int i = 0; i < mList.size(); i++) {
                float mValue = Float.parseFloat(mList.get(i).get("mValue").toString());
                float sValue = Float.parseFloat(mList.get(i).get("sValue").toString());
                String rangeValue= df.format((float) mValue - sValue);
                SystemIndicatorRangeValue systemIndicatorRangeValue = new SystemIndicatorRangeValue();
                systemIndicatorRangeValue.setExperId(Integer.valueOf(experId));
                systemIndicatorRangeValue.setEstimateSystemId(Integer.valueOf(estimateSystemId));
                systemIndicatorRangeValue.setIndicatorId(Integer.valueOf(templateLineId));
                systemIndicatorRangeValue.setNodeKey(nodeKey);
                systemIndicatorRangeValue.setRangeValue(rangeValue);
                systemIndicatorRangeValue.setParamName(mList.get(i).get("paramName").toString());
                List<SystemIndicatorRangeValue> list1 = systemIndicatorRangeValueDao.selectByPrimaryKey(systemIndicatorRangeValue);
                if(list1 !=null && list1.size() > 0){
                    systemIndicatorRangeValueDao.update(systemIndicatorRangeValue);
                }else{
                    systemIndicatorRangeValueDao.insert(systemIndicatorRangeValue);
                }
            }
        }
        return null;
    }
    /**
     *交互作用分析
     *@author 徐佩
     *@date 2022/12/28 11:01
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public Map<String, Object> calculateInteractive(String request) {
        try {
            Map<String, Object> map1 = objectMapper.readValue(request, Map.class);
            String experId = map1.get("experId").toString();
            String templateLineId = map1.get("templateLineId").toString();
            String estimateSystemId = map1.get("estimateSystemId").toString();
            String nodeKey = map1.get("nodeKey").toString();
            String param1 = map1.get("param1").toString();
            String param2 = map1.get("param2").toString();
            //根据因素查询水平值
            List<Map<String,Object>> param1List = systemExperParamsDao.getExperParamByParamName(experId,param1);
            //表头
            List<Map<String,Object>> param2List = systemExperParamsDao.getExperParamByParamName(experId,param2);
            for (int i = 0; i < param2List.size(); i++) {
                SystemInteractiveValue systemInteractiveValue = new SystemInteractiveValue();
                systemInteractiveValue.setExperId(Integer.valueOf(experId));
                systemInteractiveValue.setEstimateSystemId(Integer.valueOf(estimateSystemId));
                systemInteractiveValue.setIndicatorId(Integer.valueOf(templateLineId));
                systemInteractiveValue.setNodeKey(nodeKey);
                systemInteractiveValue.setTitleId(param1);
                systemInteractiveValue.setParamId(param2);
                List<Map<String,Object>> list = new ArrayList<>();
                systemInteractiveValue.setName(param2List.get(i).get("param_value").toString());
                for (int j = 0; j < param1List.size(); j++) {
                    Map<String,Object> map2 = new HashMap<>();
                    //根据水平值查询方案数
                    Map<String,Object> planIdMap = estimateSystemDao.selectPlanIdByParam(experId,param2List.get(i).get("param_id").toString(),param1List.get(j).get("param_id").toString());
                    if(planIdMap !=null){
                        //查询方案和实验指标查询交互结果值
                        Map<String,Object> paramScoreMap = estimateSystemDao.selectParamScoreList(experId,templateLineId,estimateSystemId, Collections.singletonList(planIdMap.get("planId").toString()));
                        map2.put(param1List.get(j).get("param_value").toString(),paramScoreMap.get("score").toString());
                        map2.put("levelName",param2List.get(i).get("param_value").toString());
                        list.add(map2);
                    }else{
                        map2.put(param1List.get(j).get("param_value").toString(),"");
                        map2.put("levelName",param2List.get(i).get("param_value").toString());
                        list.add(map2);
                    }
                }
                String des = JSONUtil.toJsonStr(list);
                systemInteractiveValue.setDescription(des);
                List<SystemInteractiveValue> systemInteractiveValueList= systemInteractiveValueDao.selectByPrimaryKey(systemInteractiveValue);
                if(systemInteractiveValueList != null && systemInteractiveValueList.size() >0){
                    systemInteractiveValueDao.update(systemInteractiveValue);
                }else{
                    systemInteractiveValueDao.insert(systemInteractiveValue);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    /**
     * 仿真结果查询
     *@author 徐佩
     *@date 2022/12/29 14:10
     *@param
     *@return
     */
    @Override
    public Map<String, Object> queryExperResultByParams(EstimateResultParamDto estimateResultParamDto) {
        Map<String, Object> resultMap = new HashMap<>();
        List<EstimateSystemResultExt> list = estimateSystemDao.selectSensitiveAnalysisResultByParams(estimateResultParamDto);
        List<Map<String,Object>> mapList = this.dataConversion(list);
        resultMap.put("data",mapList);
        return resultMap;
    }
    /**
     * 查询交互分析结果
     *@author 徐佩
     *@date 2022/12/30 16:57
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemInteractiveValue>
     */
    @Override
    public List<Map<String,Object>> queryInteractiveInfo(String request) {
        List<Map<String,Object>> list3 = new ArrayList<>();
        try {
            Map<String, Object> map1 = objectMapper.readValue(request, Map.class);
            String experId = map1.get("experId").toString();
            String templateLineId = map1.get("templateLineId").toString();
            String estimateSystemId = map1.get("estimateSystemId").toString();
            String nodeKey = map1.get("nodeKey").toString();
            String param1 = map1.get("param1").toString();
            String param2 = map1.get("param2").toString();
            //根据因素查询水平值
            List<Map<String, Object>> param1List = systemExperParamsDao.getExperParamByParamName(experId, param1);
            //表头
            List<Map<String,Object>> param2List = systemExperParamsDao.getExperParamByParamName(experId,param2);

            SystemInteractiveValue systemInteractiveValue = new SystemInteractiveValue();
            systemInteractiveValue.setExperId(Integer.valueOf(experId));
            systemInteractiveValue.setEstimateSystemId(Integer.valueOf(estimateSystemId));
            systemInteractiveValue.setIndicatorId(Integer.valueOf(templateLineId));
            systemInteractiveValue.setNodeKey(nodeKey);
            systemInteractiveValue.setTitleId(param1);
            systemInteractiveValue.setParamId(param2);
            List<Map<String,Object>> list = systemInteractiveValueDao.selectSystemInteractiveValueList(systemInteractiveValue);
            //查询表头
            Map<String,Object> map3 = systemInteractiveValueDao.selectSystemInteractiveValueList1(systemInteractiveValue);
            for (int i = 0; i < param1List.size(); i++) {
                Map<String,Object> map2 =new HashMap<>();
                List<String> list1 = new ArrayList<>();
                String name1 ="";
                String  paramValue = param1List.get(i).get("param_value").toString();
                for (int j = 0; j < list.size(); j++) {
                    String description = (String) list.get(j).get("description");
                    String name = (String) list.get(j).get("name");
                    if(!list1.contains(paramValue)){
                        list1.add(paramValue);
                    }
                    List<Map<String, Object>> list2 = objectMapper.readValue(description, List.class);
                    for (int k = 0; k < list2.size(); k++) {
                        if(name.equals(list2.get(k).get("levelName")) && list2.get(k).get(paramValue) !=null){
                            if(list2.get(k).containsKey(paramValue)){
                                list1.add(list2.get(k).get(paramValue).toString());
                            }
                        }
                    }
                    map2.put("data",list1);
                }
                list3.add(map2);
            }
            list3.add(map3);
        }catch (Exception e){
            e.printStackTrace();
        }
        return list3;
    }
    /**
     * 查询敏感因素分析结果（均值和极差）
     *@author 徐佩
     *@date 2023/1/3 14:54
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    @Override
    public Map<String, Object> queryAnalysisOfFactor(EstimateResultParamDto estimateResultParamDto) {
        Map<String,Object> map = new HashMap<>();
        String experId = estimateResultParamDto.getExperId().toString();
        String templateLineId = estimateResultParamDto.getTemplateLineId().toString();
        String estimateSystemId = estimateResultParamDto.getEstimateSystemId().toString();
        String nodeKey = estimateResultParamDto.getNodeKey();

        SystemIndicatorRangeValue systemIndicatorRangeValue = new SystemIndicatorRangeValue();
        systemIndicatorRangeValue.setExperId(Integer.valueOf(experId));
        systemIndicatorRangeValue.setEstimateSystemId(Integer.valueOf(estimateSystemId));
        systemIndicatorRangeValue.setIndicatorId(Integer.valueOf(templateLineId));
        systemIndicatorRangeValue.setNodeKey(nodeKey);
        //查询极差
        List<SystemIndicatorRangeValue> list1 = systemIndicatorRangeValueDao.selectByPrimaryKey(systemIndicatorRangeValue);

        SystemInteractiveValue systemInteractiveValue = new SystemInteractiveValue();
        systemInteractiveValue.setExperId(Integer.valueOf(experId));
        systemInteractiveValue.setEstimateSystemId(Integer.valueOf(estimateSystemId));
        systemInteractiveValue.setIndicatorId(Integer.valueOf(templateLineId));
        systemInteractiveValue.setNodeKey(nodeKey);
        // 查询均值
        List<Map<String,Object>> list = systemInteractiveValueDao.selectInteractiveValueList1(systemInteractiveValue);
        //查询均值中的参数个数
        Integer num = systemInteractiveValueDao.selectInteractiveValueCount(systemInteractiveValue);
        map.put("meanValue",list);
        map.put("rangeValue",list1);
        map.put("meanNumber",num == null?0:num);
        return map;
    }

    /**
     * 查询因素列表
     *@author 徐佩
     *@date 2023/1/3 15:22
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    @Override
    public List<Map<String, Object>> queryFactorList(EstimateResultParamDto estimateResultParamDto) {
        return systemExperParamsDao.getExperParamList(String.valueOf(estimateResultParamDto.getExperId()));
    }

    /**
     * 查询效用曲线信息
     *@author 徐佩
     *@date 2023/1/3 15:25
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public List<Map<String,Object>> queryUtilityCurveInfo(EstimateResultParamDto estimateResultParamDto) {
        String experId = estimateResultParamDto.getExperId().toString();
        String templateLineId = estimateResultParamDto.getTemplateLineId().toString();
        String estimateSystemId = estimateResultParamDto.getEstimateSystemId().toString();
        String nodeKey = estimateResultParamDto.getNodeKey();

        SystemInteractiveValue systemInteractiveValue = new SystemInteractiveValue();
        systemInteractiveValue.setExperId(Integer.valueOf(experId));
        systemInteractiveValue.setEstimateSystemId(Integer.valueOf(estimateSystemId));
        systemInteractiveValue.setIndicatorId(Integer.valueOf(templateLineId));
        systemInteractiveValue.setNodeKey(nodeKey);
        // 查询均值
        List<Map<String,Object>> list = systemInteractiveValueDao.selectInteractiveValueList(systemInteractiveValue);
        return list;
    }

    /**
      * 查询方案列表信息
      *@author xupei
      *@date 2024/2/21 10:27
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    @Override
    public List<Integer> queryPlanList(EstimateSystemDto estimateSystemDto) {
        String paramIds = estimateSystemDto.getParamId();
        List<Integer> paramIdList = new ArrayList<>();
        List<Map<String,Object>> list = estimateSystemDao.selectPlanListByexperId(estimateSystemDto.getExperId(),paramIds);
        for (int i = 0; i < list.size(); i++) {
            int count = 0;
            String paramId = list.get(i).get("paramId").toString();
            if(!"".equals(paramIds)){
                String[] paramId1 = paramIds.split(",");
                //处理传参和参数列表比对，如果存在就加1
                for (int j = 0; j < paramId1.length; j++) {
                    if(paramId.contains(paramId1[j])){
                        count++;
                    }
                }
                //参数列表包含参数的存到集合中，如果传参比对完成，确定参数长度和比对结果计数是否相等，如果相等说明同一个方案包含所选参数，并记录下来
                if(count == paramId1.length){
                    paramIdList.add(Integer.valueOf(list.get(i).get("planId").toString()));
                }
            }else{
                paramIdList.add(Integer.valueOf(list.get(i).get("planId").toString()));
            }

        }
        List<Integer> list1 = paramIdList.stream().distinct().collect(Collectors.toList());
        return list1;
    }

    /**
     * 组装列表
     *@author 徐佩
     *@date 2022/12/29 12:28
     *@param
     *@return
     */
    private List<Map<String,Object>> dataConversion (List<EstimateSystemResultExt> list){
        List<Map<String,Object>> mapList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            Map<String,Object> map = new HashMap<>();
            map.put("planId",list.get(i).getPlanId());
            map.put("score",list.get(i).getScore());
            List<SystemExperParams> paramsList = list.get(i).getParamsList();
            for (int j = 0; j < paramsList.size(); j++) {
                Map<String,Object> map2 = (Map<String, Object>) paramsList.get(j);
                String paramName = map2.get("paramName").toString();
                String paramValue = map2.get("paramValue").toString();
                map.put(paramName,paramValue);
            }
            mapList.add(map);
        }
        return mapList;
    }

    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }

    public void setObjectMapper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public ExecutorService getExector() {
        return exector;
    }

    public void setExector(ExecutorService exector) {
        this.exector = exector;
    }
}