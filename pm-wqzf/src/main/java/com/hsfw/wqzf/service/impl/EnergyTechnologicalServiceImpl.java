package com.hsfw.wqzf.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import com.alibaba.excel.util.CollectionUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.hsfw.dbmodule.dao.wqzf.EnergyAdaptabilityAnalysisDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyScenarioStepDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyTechnologicalDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyTechnologicalMetricDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyTechnologicalSourceDao;
import com.hsfw.dbmodule.dto.wqzf.MultiAnalysisDto;
import com.hsfw.dbmodule.dto.wqzf.MultiAnalysisDto.MultAnalysisSourceDto;
import com.hsfw.dbmodule.dto.wqzf.MultiAnalysisDto.SourceChildren;
import com.hsfw.dbmodule.dto.wqzf.MultiAnalysisDto.SourceDto;
import com.hsfw.dbmodule.entity.UserDetail;
import com.hsfw.dbmodule.entity.wqzf.EnergyAdaptabilityAnalysis;
import com.hsfw.dbmodule.entity.wqzf.EnergyTechnological;
import com.hsfw.dbmodule.entity.wqzf.EnergyTechnologicalMetric;
import com.hsfw.dbmodule.entity.wqzf.EnergyTechnologicalSource;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo.BarChart;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo.BarChartItem;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo.Indicator;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo.RadarChart;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo.RadarChartItem;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo.SeriesData;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo.Table;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo.TableItem;
import com.hsfw.dbmodule.vo.wqzf.AnalysisResultVo.TableName;
import com.hsfw.dbmodule.vo.wqzf.EnergyDirectedScenarioDetailVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyDirectedScenarioDetailVo.EnergyAdaptabilityAnalysisVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyDirectedScenarioDetailVo.EnergyScenarioStepVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyTechnologicalMetricVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyTechnologicalVo;
import com.hsfw.dbmodule.vo.wqzf.InnerEvaluationScoreVo;
import com.hsfw.dbmodule.vo.wqzf.InnerEvaluationScoreVo.EvaluationScoreVo;
import com.hsfw.dbmodule.vo.wqzf.InnerEvaluationScoreVo.EvaluationScoreVo.Children;
import com.hsfw.dbmodule.vo.wqzf.TreeVo;
import com.hsfw.wqzf.service.EnergyDirectedScenarioService;
import com.hsfw.wqzf.service.EnergyTechnologicalService;

/**
 * @title 技术点服务实现类
 * @description 提供新增技术点的服务
 * @author huangyy
 * @date 2026年01月06日
 * @version 1.0
 */
@Service
public class EnergyTechnologicalServiceImpl implements EnergyTechnologicalService {

    @Autowired
    EnergyTechnologicalDao technologicalDao;
    @Autowired
    EnergyTechnologicalMetricDao metricDao;
    @Autowired
    EnergyTechnologicalSourceDao sourceDao;
    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    EnergyDirectedScenarioService scenarioService;
    @Autowired
    EnergyScenarioStepDao stepDao;
    @Autowired
    EnergyAdaptabilityAnalysisDao analysisDao;

    DecimalFormat df = new DecimalFormat("0.00");

    @Override
    public List<EnergyTechnologicalVo> getKeyTechnologicalPoints() {
        /**
         * @description 获取关键技术点
         * @return List<EnergyTechnologicalVo> 关键技术点列表
         */
        List<EnergyTechnological> list = technologicalDao.selectKeyList();
        List<EnergyTechnologicalVo> voList = new ArrayList<>();
        voList = list.stream().map(item -> {
            EnergyTechnologicalVo vo = new EnergyTechnologicalVo();
            BeanUtils.copyProperties(item, vo);
            return vo;
        }).collect(Collectors.toList());
        return voList;
    }

    @Override
    public List<EnergyTechnologicalVo> getTopFiveByCriteria(String criteria) {
        /**
         * @description 根据不同评判标准获取前五名技术点
         * @param criteria 评判标准：innovation（创新水平）、maturity（技术成熟度）、enhance（技术增加值）
         * @return List<EnergyTechnologicalVo> 前五名技术点列表
         */
        List<EnergyTechnological> list = technologicalDao.selectTopFiveByCriteria(criteria);
        List<EnergyTechnologicalVo> voList = new ArrayList<>();
        voList = list.stream().map(item -> {
            EnergyTechnologicalVo vo = new EnergyTechnologicalVo();
            BeanUtils.copyProperties(item, vo);
            return vo;
        }).collect(Collectors.toList());
        return voList;
    }

    @Override
    public Map<String, Object> getTopFiveForChart(String criteria) {
        /**
         * @description 根据不同评判标准获取前五名技术点，用于前端图表展示
         * @param criteria 评判标准：innovation（创新水平）、maturity（技术成熟度）、enhance（技术增加值）
         * @return Map<String, Object> 包含技术点名称列表和数值列表的Map
         */
        List<EnergyTechnological> list = technologicalDao.selectTopFiveByCriteria(criteria);

        // Prepare data for chart display
        List<String> names = new ArrayList<>();
        List<String> values = new ArrayList<>();

        list.forEach(item -> {
            names.add(item.getName());
            switch (criteria) {
                case "innovation":
                    values.add(df.format(item.getInnovation()));
                    break;
                case "maturity":
                    values.add(df.format(item.getMaturity()));
                    break;
                case "enhance":
                    values.add(df.format(item.getEnhance()));
                    break;
                default:
                    values.add(df.format(0));
            }
        });

        Map<String, Object> chartData = new java.util.HashMap<>();
        chartData.put("names", names);
        chartData.put("values", values);

        return chartData;
    }

    /**
     * @description 查询技术点指标树
     * @return List<EnergyTechnologicalMetricVo> 技术点指标树
     */
    @Override
    public List<EnergyTechnologicalMetricVo> queryMetricTree() {
        List<EnergyTechnologicalMetric> metricList = metricDao.queryAll();
        List<EnergyTechnologicalMetricVo> voList = new ArrayList<>();
        voList = metricList.stream().map(item -> {
            EnergyTechnologicalMetricVo vo = new EnergyTechnologicalMetricVo();
            BeanUtils.copyProperties(item, vo);
            return vo;
        }).collect(Collectors.toList());
        // 子集分组
        Map<Integer, List<EnergyTechnologicalMetricVo>> childrenList = voList.stream()
                .filter(metric -> metric.getParent() != 0)
                .collect(Collectors.groupingBy(EnergyTechnologicalMetricVo::getParent));
        // 获取父亲节点
        List<EnergyTechnologicalMetricVo> returnVoList = voList.stream()
                .filter(metric -> metric.getParent() == 0)
                .map(metric -> {
                    EnergyTechnologicalMetricVo dto = new EnergyTechnologicalMetricVo();
                    BeanUtils.copyProperties(metric, dto);
                    return dto;
                })
                .collect(Collectors.toList());
        returnVoList.forEach(dto -> {
            dto.setChildren(childrenList.get(dto.getId().intValue()));
        });
        return returnVoList;
    }

    @Override
    public void addMultiAnalysis(MultiAnalysisDto vo) {
        // 获取当前登陆的用户名
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        UserDetail userDetail = jwtUtil.getUserFromToken(request);
        // 场景ID
        Integer scenarioId = vo.getScenarioId();
        // 技术点ID(场景适配度评分表id)
        List<Integer> technologicalIdList = vo.getAnalysisIds();
        //
        List<EnergyTechnologicalSource> sourceList = sourceDao.queryByScenarioId(scenarioId);
        // 获取初始化指标数据
        List<EnergyTechnologicalMetric> metricList = metricDao.queryAll();
        metricList = metricList.stream().filter(item -> item.getParent() != 0).collect(Collectors.toList());
        // 初始化技术点指标打分
        // List<EnergyTechnologicalSource> sourceList = new ArrayList<>();
        for (Integer technologicalId : technologicalIdList) {
            for (EnergyTechnologicalMetric metric : metricList) {
                EnergyTechnologicalSource source = new EnergyTechnologicalSource();
                source.setScenarioId(scenarioId);
                source.setTechnologicalId(technologicalId);
                source.setMetricId(metric.getId());
                source.setWeight(Double.valueOf(metric.getWeight()));
                source.setUserId(userDetail.getId());
                source.setMetricName(metric.getName());
                source.setCreateTime(new Date());
                sourceList.add(source);
            }
        }

        // 获取适配度评分表中的评分
        List<EnergyAdaptabilityAnalysis> analysis = analysisDao.queryByIds(technologicalIdList);
        Map<Integer, EnergyAdaptabilityAnalysis> analysisMap = analysis.stream()
                .collect(Collectors.toMap(EnergyAdaptabilityAnalysis::getId, item -> item));

        for (EnergyTechnologicalSource source : sourceList) {
            if (analysisMap.containsKey(source.getTechnologicalId())) {
                if ("技术创新水平".equals(source.getMetricName())) {
                    source.setScore(analysisMap.get(source.getTechnologicalId()).getInnovation());
                }
                if ("技术成熟度".equals(source.getMetricName())) {
                    source.setScore(analysisMap.get(source.getTechnologicalId()).getMaturity());
                }
                if ("技术增加值".equals(source.getMetricName())) {
                    source.setScore(analysisMap.get(source.getTechnologicalId()).getEnhance());
                }
            }
        }
        sourceDao.addBatch(sourceList);

    }

    // 常量定义
    private static final int ROOT_PARENT_ID = 0;
    private static final String KEY_SEPARATOR = "-";

    @Override
    public List<InnerEvaluationScoreVo> getAnalysisTarget(MultiAnalysisDto dto) {
        // 初始化结果集合
        List<InnerEvaluationScoreVo> result = new ArrayList<>();
        try {
            // 获取当前登录用户信息
            UserDetail currentUser = getCurrentUser();
            if (currentUser == null) {
                return result;
            }
            // 解析请求参数
            Integer scenarioId = dto.getScenarioId();
            List<Integer> analysisIds = dto.getAnalysisIds();
            // 验证必填参数
            if (scenarioId == null || CollectionUtils.isEmpty(analysisIds)) {
                return result;
            }
            // 获取所有非根节点指标数据
            List<EnergyTechnologicalMetric> metricList = getNonRootMetrics();
            // 初始化技术点指标得分数据
            Map<String, EnergyTechnologicalSource> sourceMap = initializeSourceMap(scenarioId, analysisIds, metricList,
                    currentUser);
            // 获取数据库中已有的得分数据
            Map<String, EnergyTechnologicalSource> existingSourceMap = getExistingSourceMap(scenarioId, currentUser);
            // 合并数据：用现有数据覆盖初始化数据
            mergeSourceMaps(sourceMap, existingSourceMap);
            // 获取指标树结构
            List<EnergyTechnologicalMetricVo> metricTree = queryMetricTree();
            // 为每个技术点生成评估得分结果
            for (Integer analysisId : analysisIds) {
                String technologyKey = scenarioId + KEY_SEPARATOR + analysisId;
                List<EvaluationScoreVo> scoreVoList = format(technologyKey, metricTree, sourceMap);
                InnerEvaluationScoreVo vo = new InnerEvaluationScoreVo();
                vo.setAnalysisId(String.valueOf(analysisId));
                vo.setScores(scoreVoList);
                result.add(vo);
            }
        } catch (Exception e) {
            throw new RuntimeException("数据查询解析失败");
        }
        return result;
    }

    /**
     * 获取当前登录用户
     * 
     * @return 当前登录用户信息
     */
    private UserDetail getCurrentUser() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        return jwtUtil.getUserFromToken(request);
    }

    /**
     * 获取所有非根节点指标数据
     * 
     * @return 非根节点指标列表
     */
    private List<EnergyTechnologicalMetric> getNonRootMetrics() {
        List<EnergyTechnologicalMetric> metricList = metricDao.queryAll();
        if (metricList != null) {
            return metricList.stream()
                    .filter(metric -> metric != null && metric.getParent() != ROOT_PARENT_ID)
                    .collect(Collectors.toList());
        } else {
            return Collections.emptyList();
        }
    }

    /**
     * 初始化技术点指标得分数据
     * 
     * @param scenarioId  场景ID
     * @param analysisIds 技术点ID列表
     * @param metricList  指标列表
     * @param currentUser 当前用户
     * @return 初始化后的得分数据映射
     */
    private Map<String, EnergyTechnologicalSource> initializeSourceMap(
            Integer scenarioId,
            List<Integer> analysisIds,
            List<EnergyTechnologicalMetric> metricList,
            UserDetail currentUser) {
        Map<String, EnergyTechnologicalSource> sourceMap = new HashMap<>();
        Date currentTime = new Date();
        for (Integer analysisId : analysisIds) {
            for (EnergyTechnologicalMetric metric : metricList) {
                EnergyTechnologicalSource source = new EnergyTechnologicalSource();
                source.setScenarioId(scenarioId);
                source.setAnalysisId(analysisId);
                source.setMetricId(metric.getId());
                source.setWeight(Double.valueOf(metric.getWeight()));
                source.setUserId(currentUser.getId());
                source.setMetricName(metric.getName());
                EnergyAdaptabilityAnalysis analysis = analysisDao.queryById(analysisId);
                if ("技术创新水平".equals(metric.getName())) {
                    source.setScore(analysis.getInnovation());
                }
                if ("技术成熟度".equals(metric.getName())) {
                    source.setScore(analysis.getMaturity());
                }
                if ("技术增加值".equals(metric.getName())) {
                    source.setScore(analysis.getEnhance());
                }
                source.setCreateTime(currentTime);
                String key = scenarioId + KEY_SEPARATOR + analysisId + KEY_SEPARATOR + metric.getId();
                sourceMap.put(key, source);
            }
        }

        // 场景中不包含的技术点，默认指标值
        //List<EnergyTechnological> technologicalList = technologicalDao.queryTechnologicalByAnalysisId(analysisIds);
        // Map<Integer, Map<String, Double>> technologicalMap = technologicalList.stream()
        //         .collect(Collectors.toMap(EnergyTechnological::getId, technological -> {
        //             Map<String, Double> metricMap = new HashMap<>();
        //             metricMap.put("innovation", technological.getInnovation());
        //             metricMap.put("maturity", technological.getMaturity());
        //             metricMap.put("enhance", technological.getEnhance());
        //             return metricMap;
        //         }));

        return sourceMap;
    }

    /**
     * 获取数据库中已有的得分数据
     * 
     * @param scenarioId  场景ID
     * @param currentUser 当前用户
     * @return 已有得分数据映射
     */
    private Map<String, EnergyTechnologicalSource> getExistingSourceMap(
            Integer scenarioId, UserDetail currentUser) {
        MultiAnalysisDto queryParam = new MultiAnalysisDto();
        queryParam.setScenarioId(scenarioId);
        queryParam.setUserId(currentUser.getId());
        List<EnergyTechnologicalSource> existingSources = sourceDao.query(queryParam);
        Map<String, EnergyTechnologicalSource> existingSourceMap = new HashMap<>();
        for (EnergyTechnologicalSource source : existingSources) {
            String key = source.getScenarioId() + KEY_SEPARATOR + source.getAnalysisId() + KEY_SEPARATOR
                    + source.getMetricId();
            existingSourceMap.put(key, source);
        }
        return existingSourceMap;
    }

    /**
     * 合并得分数据：用现有数据覆盖初始化数据
     * 
     * @param sourceMap         初始化数据映射
     * @param existingSourceMap 现有数据映射
     */
    private void mergeSourceMaps(
            Map<String, EnergyTechnologicalSource> sourceMap,
            Map<String, EnergyTechnologicalSource> existingSourceMap) {
        for (Map.Entry<String, EnergyTechnologicalSource> entry : sourceMap.entrySet()) {
            String key = entry.getKey();
            if (existingSourceMap.containsKey(key)) {
                sourceMap.put(key, existingSourceMap.get(key));
            }
        }
    }

    List<EvaluationScoreVo> format(String key, List<EnergyTechnologicalMetricVo> metricTree,
            Map<String, EnergyTechnologicalSource> sourceMap) {
        List<EvaluationScoreVo> result = new ArrayList<>();
        for (EnergyTechnologicalMetricVo metricVo : metricTree) {
            EvaluationScoreVo scoreVo = new EvaluationScoreVo();
            scoreVo.setId(metricVo.getId());
            scoreVo.setLabel(metricVo.getName());
            List<Children> childrens = new ArrayList<>();
            List<EnergyTechnologicalMetricVo> chils = metricVo.getChildren();
            for (EnergyTechnologicalMetricVo vo : chils) {
                Children children = new Children();
                String childrenKey = key + "-" + vo.getId();
                if (sourceMap.containsKey(childrenKey)) {
                    EnergyTechnologicalSource source = sourceMap.get(childrenKey);
                    children.setId(vo.getId());
                    children.setLabel(vo.getName());
                    children.setScore(source.getScore());
                    children.setWeight(source.getWeight());
                    childrens.add(children);
                }
            }
            scoreVo.setChildren(childrens);
            result.add(scoreVo);
        }
        return result;
    }

    @Override
    public AnalysisResultVo getAnalysisList(MultAnalysisSourceDto dto) {
        // 获取当前登录用户信息
        UserDetail currentUser = getCurrentUser();
        // 场景ID
        Integer scenarioId = dto.getScenarioId();
        // 技术点评分
        List<SourceDto> sourceDtos = dto.getSourceDtos();
        List<EnergyTechnologicalSource> sourceList = new ArrayList<>();
        // 新增数据
        List<Integer> analysisIds = new ArrayList<>();
        for (SourceDto source : sourceDtos) {
            analysisIds.add(source.getAnalysisId());
            List<SourceChildren> childrens = source.getChildrens();
            childrens.forEach(item -> {
                EnergyTechnologicalSource technologicalSource = new EnergyTechnologicalSource();
                technologicalSource.setScenarioId(scenarioId);
                technologicalSource.setAnalysisId(source.getAnalysisId());
                EnergyAdaptabilityAnalysis analysis = analysisDao.queryById(source.getAnalysisId());
                technologicalSource.setTechnologicalId(analysis.getTechnologicalId());
                technologicalSource.setMetricId(item.getId());
                technologicalSource.setScore(item.getScore());
                technologicalSource.setWeight(item.getWeight());
                technologicalSource.setUserId(currentUser.getId());
                technologicalSource.setCreateTime(new Date());
                sourceList.add(technologicalSource);
            });
        }
        // 删除操作人的旧记录 -通过 场景ID，技术点ID，用户Id
        MultiAnalysisDto query = new MultiAnalysisDto();
        query.setUserId(currentUser.getId());
        query.setScenarioId(scenarioId);
        query.setAnalysisIds(analysisIds);
        sourceDao.deleteByQuery(query);
        // 插入新的结果评分
        sourceDao.addBatch(sourceList);
        // 查询列表数据返给前端-todo
        return getAnalysisResult(scenarioId, analysisIds, currentUser.getId());
    }

    public AnalysisResultVo getAnalysisResult(Integer scenarioId, List<Integer> analysisIds, Integer userId) {
        MultiAnalysisDto dto = new MultiAnalysisDto();
        dto.setScenarioId(scenarioId);
        dto.setAnalysisIds(analysisIds);
        dto.setUserId(userId);
        List<EnergyTechnologicalSource> sourceList = sourceDao.query(dto);
        AnalysisResultVo result = new AnalysisResultVo();
        // 获取表格数据
        Table table = getTableResult(sourceList, dto);
        // 获取雷达图数据
        List<RadarChart> radarChart = getRadarChartResult(sourceList, dto);
        // 获取柱状图数据
        List<BarChart> barChart = getBarChartResult(table, dto);

        result.setTable(table);
        result.setRadarChart(radarChart);
        result.setBarChart(barChart);
        return result;
    }

    private Table getTableResult(List<EnergyTechnologicalSource> sourceList, MultiAnalysisDto dto) {
        // 查询原始打分数据
        Map<Integer, List<EnergyTechnologicalSource>> sourceMap = sourceList.stream()
                .filter(source -> source.getMetricId() != null)
                .collect(Collectors.groupingBy(EnergyTechnologicalSource::getMetricId));
        // 技术点数据
        List<EnergyTechnological> technologicals = technologicalDao
                .queryTechnologicalByAnalysisId(dto.getAnalysisIds());
        List<TableName> nameList = new ArrayList<TableName>();
        List<String> efficiencyList = new ArrayList<String>();
        for (int i = 0; i < technologicals.size(); i++) {
            EnergyTechnological item = technologicals.get(i);
            TableName tableName = new TableName();
            tableName.setLabel(item.getName());
            tableName.setProp("score" + (i + 1));
            nameList.add(tableName);
            Map<String, Object> scoreMap = sourceDao.queryByAnalysisId(item.getAnalysisId());
            efficiencyList.add(getEfficiencyValue(scoreMap));
        }
        // 获取指标映射
        Map<Integer, List<EnergyTechnologicalMetric>> metricMap = getMetricMap();
        // 使用Stream API构建指标树
        List<Object> level1List = buildIndicatorTree(nameList, metricMap, sourceMap,efficiencyList);
        Table table = new Table();
        table.setData(level1List);
        table.setNameList(nameList);
        //table.setEfficiencyList(efficiencyList);
        return table;
    }

    private String getEfficiencyValue(Map<String, Object> scoreMap) {
        Double source = (Double) scoreMap.get("adaptability_score");
        String value = "";
        if (source < 20) {
            value = "非常低";
        } else if (source < 60) {
            value = "较低";
        } else if (source < 75) {
            value = "一般";
        } else if (source < 85) {
            value = "略高";
        } else {
            value = "较高";
        }
        return scoreMap.get("name") + "在" + scoreMap.get("scenario_name") + "军事需求应用场景中的" +
                scoreMap.get("step_name") + "环节适配度为" + value + "，其作战效能在该场景中的" +
                scoreMap.get("step_name") + "环节中的可能性也较高。";
    }

    /**
     * 获取雷达图数据结果
     * 
     * @param sourceList 原始打分数据源列表，包含各技术点在不同指标下的得分和权重
     * @param dto        多分析数据传输对象，包含分析ID等参数
     * @return 雷达图数据列表，每个雷达图对应一个主指标维度
     */
    private List<RadarChart> getRadarChartResult(List<EnergyTechnologicalSource> sourceList, MultiAnalysisDto dto) {
        // 1. 将原始打分数据按技术点ID分组，便于后续处理
        Map<Integer, List<EnergyTechnologicalSource>> sourceMap = sourceList.stream()
                .filter(source -> source.getAnalysisId() != null) // 过滤掉技术点ID为空的数据
                .collect(Collectors.groupingBy(EnergyTechnologicalSource::getAnalysisId));
        // 2. 获取技术点基本信息，并转换为Map以提高查询效率
        List<EnergyTechnological> technologicals = technologicalDao
                .queryTechnologicalByAnalysisId(dto.getAnalysisIds());
        Map<Integer, String> technologicalMap = technologicals.stream()
                .collect(Collectors.toMap(
                        EnergyTechnological::getAnalysisId,
                        EnergyTechnological::getName,
                        (existing, replacement) -> existing));
        // 3. 查询指标树结构，用于构建雷达图的指标维度
        List<EnergyTechnologicalMetricVo> metricTree = queryMetricTree();
        List<RadarChart> radarChartList = new ArrayList<>();
        // 4. 遍历每个主指标，为其构建一个雷达图
        for (EnergyTechnologicalMetricVo metricVo : metricTree) {
            RadarChart radarChart = new RadarChart();
            radarChart.setKey(metricVo.getName()); // 设置雷达图的主指标名称
            // List<RadarChartItem> itemList = new
            // ArrayList<>(metricVo.getChildren().size());
            // 5. 只处理有子指标的主指标
            if (metricVo.getChildren() != null && !metricVo.getChildren().isEmpty()) {
                RadarChartItem itemVo = new RadarChartItem();
                // 6. 预创建指标数组，大小等于子指标数量
                Indicator[] indicators = new Indicator[metricVo.getChildren().size()];
                // 用于存储每个技术点的雷达图系列数据
                Map<Integer, SeriesData> seriesDataMap = new HashMap<>();
                // 7. 遍历每个子指标，构建雷达图的指标维度
                for (int i = 0; i < metricVo.getChildren().size(); i++) {
                    EnergyTechnologicalMetricVo childVo = metricVo.getChildren().get(i);
                    Indicator indicator = new Indicator();
                    indicator.setName(childVo.getName()); // 设置指标名称
                    indicators[i] = indicator;
                    // 8. 为每个技术点构建该指标下的系列数据
                    for (Map.Entry<Integer, List<EnergyTechnologicalSource>> entry : sourceMap.entrySet()) {
                        Integer analysisId = entry.getKey();
                        List<EnergyTechnologicalSource> sources = entry.getValue();
                        // 9. 获取或创建该技术点的系列数据对象
                        SeriesData seriesData = seriesDataMap.get(analysisId);
                        if (seriesData == null) {
                            seriesData = new SeriesData();
                            seriesData.setName(technologicalMap.get(analysisId)); // 设置技术点名称
                            seriesData.setData(new ArrayList<>()); // 初始化数据列表
                        }
                        // 10. 查找该技术点在当前指标下的打分数据
                        for (EnergyTechnologicalSource source : sources) {
                            if (source.getMetricId().equals(childVo.getId())) {
                                // 11. 计算加权分数（分数 * 权重）并添加到系列数据中
                                Double weightedScore = source.getScore() * source.getWeight();
                                // 保留两位小数
                                BigDecimal bd = new BigDecimal(weightedScore);
                                bd = bd.setScale(2, BigDecimal.ROUND_HALF_UP);
                                seriesData.getData().add(bd.doubleValue());
                            }
                        }
                        // 12. 更新系列数据映射
                        seriesDataMap.put(analysisId, seriesData); 
                    }
                }
                // 13. 将指标数组转换为List并设置到雷达图项中
                itemVo.setIndicator(Arrays.asList(indicators));
                // 14. 将系列数据映射转换为List并设置到雷达图项中
                List<SeriesData> seriesDataList = new ArrayList<>(seriesDataMap.values());
                itemVo.setSeriesData(seriesDataList);
                // 15. 将雷达图项添加到雷达图数据列表中
                // itemList.add(itemVo);
                radarChart.setData(itemVo);
            }
            // 16. 设置雷达图数据并添加到结果列表中
            // radarChart.setData(itemVo);
            radarChartList.add(radarChart);
        }
        return radarChartList;
    }

    /**
     * 获取柱状图数据结果
     * 
     * @param table 表格数据对象，包含原始分析数据和名称列表
     * @param dto   多分析数据传输对象，包含分析ID等参数
     * @return 柱状图数据列表，每个柱状图对应一个指标维度
     */
    private List<BarChart> getBarChartResult(Table table, MultiAnalysisDto dto) {
        List<Object> data = table.getData(); // 获取表格的原始数据
        List<TableName> nameList = table.getNameList(); // 获取表格的名称列表（技术点名称）
        List<BarChart> barChartItems = new ArrayList<>(); // 初始化柱状图数据列表

        // 遍历表格中的每个数据项，为其创建一个柱状图
        for (Object obj : data) {
            BarChart barChart = new BarChart();
            BarChartItem items = new BarChartItem();

            // 提取技术点名称列表（柱状图的X轴标签）
            List<String> names = nameList.stream()
                    .map(TableName::getLabel) // 从TableName对象中提取标签
                    .collect(Collectors.toList());

            List<Double> valueList = new ArrayList<>(); // 初始化柱状图的值列表（Y轴数据）

            // 检查对象类型
            if (obj instanceof Map) {
                // 处理Map类型对象（如作战效能）
                Map<String, Object> itemMap = (Map<String, Object>) obj;
                String itemName = (String) itemMap.get("name");
                barChart.setKey(itemName); // 设置柱状图的指标名称
                
                // 为每个技术点提取对应的值
                for (TableName name : nameList) {
                    String prop = name.getProp(); // 获取属性名
                    Object value = itemMap.get(prop); // 获取对应属性的值
                    if (value != null) {
                        // 对于作战效能，值是字符串描述，需要特殊处理
                        // 这里我们可以添加一个默认值，或者根据实际需求进行处理
                        // 暂时添加一个默认值0.0
                        valueList.add(0.0);
                    }
                }
            } else {
                // 处理TableItem类型对象
                TableItem item = JSONObject.parseObject(JSON.toJSONString(obj), TableItem.class);
                barChart.setKey(item.getName()); // 设置柱状图的指标名称
                
                // 处理有子项的数据（即有综合评分数据的项）
                if (item.getChildren() != null && !item.getChildren().isEmpty()) {
                    // 遍历子项，查找"综合评分"数据
                    for (Map<String, Object> child : item.getChildren()) {
                        if ("综合评分".equals(child.get("name").toString())) {
                            // 为每个技术点提取对应的综合评分值
                            for (TableName name : nameList) {
                                String prop = name.getProp(); // 获取属性名
                                Object value = child.get(prop); // 获取对应属性的值
                                if (value != null) {
                                    Double doubleValue = Double.valueOf(value.toString());
                                    doubleValue = Math.round(doubleValue * 100.0) / 100.0;
                                    valueList.add(doubleValue);// 转换为Double并添加到值列表
                                }
                            }
                        }
                    }
                }
            }

            // 设置柱状图项的名称和值
            items.setName(names);
            items.setValue(valueList);
            barChart.setData(items);
            barChartItems.add(barChart); // 将柱状图添加到结果列表
        }

        return barChartItems; // 返回最终的柱状图数据列表
    }

    /**
     * 获取指标映射
     * 
     * @return 按父指标ID分组的指标映射，键为父指标ID，值为该父指标下的子指标列表
     */
    private Map<Integer, List<EnergyTechnologicalMetric>> getMetricMap() {
        return metricDao.queryAll().stream()
                .collect(Collectors.groupingBy(EnergyTechnologicalMetric::getParent));
    }

    /**
     * 构建指标树结构
     * 
     * @param metricMap 指标映射，包含所有指标的层级关系
     * @param sourceMap 数据源映射，包含所有数据源的指标分组
     * @return 构建完成的一级指标列表，包含完整的指标树结构
     */
    private List<Object> buildIndicatorTree(
            List<TableName> tableNames,
            Map<Integer, List<EnergyTechnologicalMetric>> metricMap,
            Map<Integer, List<EnergyTechnologicalSource>> sourceMap,
            List<String> efficiencyList) {
        List<Object> level1List = metricMap.getOrDefault(0, Collections.emptyList()).stream()
                .map(level1Metric -> buildLevel1Indicator(level1Metric, metricMap, sourceMap, tableNames))
                .collect(Collectors.toList());
        Map<String,Object> efficiency = new HashMap<>();
        efficiency.put("id", 2001);
        efficiency.put("name", "作战效能");
        efficiency.put("children", null);
        for (int i = 0; i < tableNames.size(); i++) {
            efficiency.put(tableNames.get(i).getProp(), efficiencyList.get(i));
        }
        level1List.add(efficiency);
        return level1List;
    }

    /**
     * 构建一级指标
     * 
     * @param level1Metric 一级指标对象
     * @param metricMap    指标映射，包含所有指标的层级关系
     * @param sourceMap    数据源映射，包含所有数据源的指标分组
     * @return 构建完成的一级指标对象，包含其下的二级指标列表
     */
    private TableItem buildLevel1Indicator(
            EnergyTechnologicalMetric level1Metric,
            Map<Integer, List<EnergyTechnologicalMetric>> metricMap,
            Map<Integer, List<EnergyTechnologicalSource>> sourceMap,
            List<TableName> tableNames) {
        TableItem level1 = new TableItem();
        level1.setId(level1Metric.getId());
        level1.setName(level1Metric.getName());
        // 构建二级指标列表
        List<Map<String, Object>> level2List = metricMap.getOrDefault(level1Metric.getId(), Collections.emptyList())
                .stream()
                .map(level2Metric -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", level2Metric.getId());
                    map.put("name", level2Metric.getName());
                    map.putAll(buildLevel2Indicator(level2Metric, sourceMap));
                    return map;
                })
                .collect(Collectors.toList());
        Map<String, Object> totalMap = new HashMap<>();
        totalMap.put("id", 1000+level1Metric.getId());
        totalMap.put("name", "综合评分");

        for (Map<String, Object> map : level2List) {
            for (TableName tableName : tableNames) {
                if (!totalMap.containsKey(tableName.getProp())) {
                    totalMap.put(tableName.getProp(), df.format(Double.valueOf(map.get(tableName.getProp()).toString())));
                } else {
                    totalMap.put(tableName.getProp(),
                            df.format(Double.valueOf(totalMap.get(tableName.getProp()).toString())
                                    + Double.valueOf(map.get(tableName.getProp()).toString()).doubleValue()));
                }
            }
        }
        level2List.add(totalMap);
        level1.setChildren(level2List);
        return level1;
    }

    /**
     * 构建二级指标
     * 
     * @param level2Metric 二级指标对象
     * @param sourceMap    数据源映射，包含所有数据源的指标分组
     * @return 构建完成的二级指标对象，包含其对应的加权分数列表
     */
    private Map<String, Object> buildLevel2Indicator(
            EnergyTechnologicalMetric level2Metric,
            Map<Integer, List<EnergyTechnologicalSource>> sourceMap) {
        List<EnergyTechnologicalSource> sources = sourceMap.getOrDefault(level2Metric.getId(), Collections.emptyList());
        Map<String, Object> map = new HashMap();
        for (int i = 0; i < sources.size(); i++) {
            map.put("score" + (i + 1), calculateWeightedScore(sources.get(i)));
        }
        return map;
    }

    /**
     * 计算单个数据源的加权分数
     * 
     * @param source 数据源对象，包含权重和分数信息
     * @return 计算得到的加权分数（权重 * 分数）
     */
    private String calculateWeightedScore(EnergyTechnologicalSource source) {
        double weight = Optional.ofNullable(source.getWeight()).orElse(0.0);
        double score = Optional.ofNullable(source.getScore()).orElse(0.0);
        BigDecimal result = BigDecimal.valueOf(weight)
                .multiply(BigDecimal.valueOf(score))
                .setScale(2, RoundingMode.HALF_UP);
        return df.format(result.doubleValue());
    }

    /**
     * 根据场景ID获取该场景下的所有技术点，并以树形结构返回
     * 树形结构：一级节点为场景步骤，二级节点为该步骤下已适配的技术点
     *
     * @param dto 包含场景ID的查询参数
     * @return 树形结构列表，每个节点包含步骤或技术点的ID与名称
     */
    @Override
    public List<TreeVo> getScenarioTechnological(MultiAnalysisDto dto) {
        Integer scenarioId = dto.getScenarioId();
        // 查询场景详情，包含所有步骤信息
        EnergyDirectedScenarioDetailVo detailVo = scenarioService.queryDetailById(scenarioId);
        List<EnergyScenarioStepVo> steps = detailVo.getScenarioSteps();
        // 最终返回的树形结构列表
        List<TreeVo> result = new ArrayList<TreeVo>();
        for (EnergyScenarioStepVo stepVo : steps) {
            TreeVo treeVo = new TreeVo();
            treeVo.setKey(stepVo.getId());          // 步骤ID作为树节点key
            treeVo.setValue(stepVo.getStepName());  // 步骤名称作为树节点显示文本
            // 获取该步骤下已完成的适配性分析列表
            List<EnergyAdaptabilityAnalysisVo> analysisVos = stepVo.getAdaptabilityAnalyses();
            // 若当前步骤无技术点，直接加入结果并跳过
            if (analysisVos == null || analysisVos.size() == 0) {
                result.add(treeVo);
                continue;
            }
            // 过滤出类型为1（技术点）的分析记录，并转换为子节点
            List<TreeVo> children = analysisVos.stream()
                    .filter(item -> item.getType() == 1)
                    .map(item -> {
                        TreeVo vo = new TreeVo();
                        vo.setKey(item.getId());                // 技术点分析ID作为子节点key
                        vo.setValue(item.getTechnologicalValue()); // 技术点名称作为子节点显示文本
                        return vo;
                    })
                    .collect(Collectors.toList());
            // 将子节点挂载到当前步骤节点
            treeVo.setChildren(children);
            result.add(treeVo);
        }
        return result;
    }

    @Override
    public int addTechnologicalPoint(String name) {
        EnergyTechnological technology = new EnergyTechnological();
        technology.setName(name);
        // 检查是否存在相同名称的技术点
        List<EnergyTechnological> existingTechnologies = technologicalDao.selectByName(name);
        if (!existingTechnologies.isEmpty() && existingTechnologies.size() > 0) {
            return existingTechnologies.get(0).getId();
        }
        technologicalDao.insert(technology);
        return technology.getId();
    }

    @Override
    public List<Map<String, Object>> techPointsProportion() {
        List<Map<String, Object>> list = technologicalDao.selectProportion();
        List<Map<String, Object>> result = new ArrayList<>();
        // 计算占比
        for (Map<String, Object> map : list) {
           if(map.get("total") != null && map.get("total").toString() != null){
               Map<String, Object> temp = new HashMap<>();
               temp.put("name", map.get("name"));
               temp.put("value", Double.valueOf(map.get("total").toString()));
               result.add(temp);
           }
        }
        return result;
    }


}
