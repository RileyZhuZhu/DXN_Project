package com.hsfw.wqzf.service.impl;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import com.alibaba.excel.util.FileUtils;
import com.alibaba.fastjson.JSON;
import com.esotericsoftware.minlog.Log;
import com.hsfw.dbmodule.dao.wqzf.EnergyTechnologicalDao;
import com.hsfw.dbmodule.entity.mongodb.BaseMongoEntity;
import com.hsfw.dbmodule.entity.wqzf.EnergyTechnological;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;
import com.hsfw.dbmodule.vo.wqzf.TechnologicalVo;
import com.hsfw.wqzf.service.DbService;
import com.hsfw.wqzf.service.TechnologicalAnalyseService;
import com.hsfw.wqzf.utils.FileUtiles;
import com.hsfw.wqzf.utils.IOMethod;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @title 技术点服务实现类
 * @description 实现技术点相关的业务操作
 * @author huangyy
 * @date 2025年12月12日
 * @version 1.0
 */
@Service
public class TechnologicalAnalyseServiceImpl implements TechnologicalAnalyseService {

    /**
     * 启动时一次性把 MongoDB 中的技术点数据全部加载到内存，后续复用
     */
    // 数据格式为
    // timeStr+"||"+titleStr+"||"+author+"||"+abstractStr+"||"+keyword+"||"+libNum
    private static Set<String> TECH_DATA_CACHE = null;
    private static Map<String, Set<String>> LIBNUMMAP = null;
    private static Set<String> LIBNUMSET = null;
    private static Integer YEAR = 0;
    // 查询技术点
    private static String TECHNOLOGICAL = "";

    @Autowired
    DbService dbService;
    @Autowired
    EnergyTechnologicalDao technologicalDaoService;


    DecimalFormat df = new DecimalFormat("0.00");
    /**
     * 加载数据到内存
     */
    /**
     * 加载数据到内存（懒加载，首次调用时触发）
     */
    private void loadDataToMemory(String technological) {
        // 判断是否需要初始化数据
        if (TECHNOLOGICAL.equals(technological)) {
            return;
        } else {
            TECH_DATA_CACHE = null;
        }
        TECHNOLOGICAL = technological;
        Calendar cal = Calendar.getInstance();
        YEAR = cal.get(Calendar.YEAR);
        if (LIBNUMMAP == null) {
            synchronized (TechnologicalAnalyseServiceImpl.class) {
                if (LIBNUMMAP == null) {
                    LIBNUMMAP = new HashMap<>();
                    IOMethod io = new IOMethod();
                    // 加载libNum
                    List<String> libNumList = io.readMethod("libNum.txt");
                    String num = "";
                    Set<String> libSet = new HashSet<>();
                    for (String s : libNumList) {
                        // 确保libNumSet已初始化
                        if (LIBNUMSET == null) {
                            LIBNUMSET = new HashSet<>();
                        }
                        if (s.contains("-----------")) {
                            if (!num.equals("") && Pattern.compile("^Q.*|^R.*|^S.*|^T.*|^X.*").matcher(num).find()) {
                                LIBNUMMAP.put(num, libSet);
                                LIBNUMSET.addAll(libSet);
                            }
                            num = s.replace("-----------", "");
                            libSet = new HashSet<>();
                        } else {
                            if (s.length() > 1)
                                libSet.add(s);
                        }
                    }
                }
            }
        }
        if (TECH_DATA_CACHE == null) {
            synchronized (TechnologicalAnalyseServiceImpl.class) {
                if (TECH_DATA_CACHE == null) {
                    TECH_DATA_CACHE = new HashSet<>();
                    // 2.根据技术点名称从数据库中查询相关文献id
                    List<Map<String, Object>> articleList = technologicalDaoService.selectArticleList(technological);
                    // 暂时去掉，测试代码
                    if (articleList == null || articleList.isEmpty()) {
                        return;
                    }
                    List<String> ids = new ArrayList<>();
                    for (Map<String, Object> map : articleList) {
                        ids.add(map.get("article_id").toString());
                    }
                    // 3.根据文章id列表从数据库中查询相关文献数据
                    ConditionVo vo = new ConditionVo();
                    vo.setArticleIds(ids);
                    List<Object> mongoList = dbService.serchDbAll(vo);
                    for (Object o : mongoList) {
                        BaseMongoEntity entity = (BaseMongoEntity) o;

                        String authros = entity.getAuthors() != null ? entity.getAuthors().stream()
                                .map(author -> author.getName()).collect(Collectors.joining(";")) : "";
                        String keywords = entity.getKeywords() != null
                                ? entity.getKeywords().stream().collect(Collectors.joining(";"))
                                : "";
                        String libNum = entity.getStudyField() != null
                                ? entity.getStudyField().stream().collect(Collectors.joining(";"))
                                : "";
                        String str = entity.getYear() + "||"
                                + entity.getTitle() + "||"
                                + authros + "||"
                                + entity.getAbstractContent() + "||"
                                + keywords + "||"
                                + libNum;
                        TECH_DATA_CACHE.add(str);
                    }
                }
            }
        }
    }

    @Override
    public Map<String, Object> technologicalAnalysis(TechnologicalVo vo) {
        loadDataToMemory(vo.getTechnologicalName());
        Map<String, Object> result = null;
        // 1.根据传入的技术点从mongodb中查询数据
        Set<String> dataList = TECH_DATA_CACHE;
        // 根据type进行不同指标判断
        if (vo.getType() == 0) {
            // 综合分析结果
            result = theoreticalAnalysisResult(dataList, vo.getTechnologicalId(), vo.getTechnologicalName());
        } else if (vo.getType() == 1) {
            // 创新水平计算
            result = technologicalInnovation(dataList);
        } else if (vo.getType() == 2) {
            // 技术成熟度计算
            result = technologicalMaturityValue(dataList);
        } else if (vo.getType() == 3) {
            // 技术增加值计算
            result = calculateTechnologicalValueAdded(dataList);
        }
        return result;
    }

    /**
     * @title 综合分析结果
     * @description 根据传入的技术点从mongodb中查询数据，根据查询到的数据进行综合分析，返回计算结果
     * @author huangyy
     * @date 2025年12月12日
     * @version 1.0
     */
    public Map<String, Object> theoreticalAnalysisResult(Set<String> dataList, Integer technologicalId,
            String nameStr) {
        // 1.根据技术点从数据库中查询技术点信息
        Map<String, Object> result = new HashMap<>();
        Map<String, String> map = new HashMap<>();
        EnergyTechnological technological = technologicalDaoService.selectByIdAndName(technologicalId, nameStr);
        if (technological == null) {
            return null;
        }
        if (technological.getInnovation() == null || technological.getMaturity() == null
                || technological.getEnhance() == null) {
            map = getTechnologicalMap(dataList);
            technological = technologicalDaoService.selectByIdAndName(technologicalId, nameStr);
            // technological.setInnovation(Double.valueOf(map.get("innovation")));
            // technological.setMaturity(Double.valueOf(map.get("maturity")));
            // technological.setEnhance(Double.valueOf(map.get("enhance")));
            // technologicalDaoService.updateById(technological);
        }

        map.put("innovation", df.format(technological.getInnovation()));
        map.put("maturity", df.format(technological.getMaturity()));
        map.put("enhance", df.format(technological.getEnhance()));

        //Map<String, Object> netMap = JSON.parseObject(technological.getNetValue(), Map.class);
        // 计算净评估值
        double sourceValue = technological.getInnovation() / 3
                + technological.getMaturity() / 3
                + technological.getEnhance() / 3;
        map.put("source", df.format(sourceValue));
        List<String> nameList = new ArrayList<>();
        List<String> sourceList = new ArrayList<>();
        nameList.add("净评估值");
        sourceList.add(df.format(sourceValue));
        nameList.add("技术创新水平");
        sourceList.add(df.format(technological.getInnovation()));
        nameList.add("技术成熟度");
        sourceList.add(df.format(technological.getMaturity()));
        nameList.add("技术增加值");
        sourceList.add(df.format(technological.getEnhance()));
        result.put("nameList", nameList);
        result.put("dataList", sourceList);
        result.put("data", map);
        return result;

    }

    /**
     * @title 创新水平计算
     * @description 根据传入的技术点从mongodb中查询数据，根据查询到的数据进行创新水平计算，返回计算结果
     * @author huangyy
     * @date 2025年12月12日
     * @version 1.0
     */
    public Map<String, Object> technologicalInnovation(Set<String> dataList) {
        Set<String> paperList = dataList;
        //Set<String> libNumSet = LIBNUMSET;
        int year = YEAR;
        Map<String, Object> result = new HashMap<>();
        // 2000年至当前年，每年的论文数量统计
        Map<String, Double> paperRelationNumMap = setDefaultMapYears();
        // 2000年至当前年，每年的创新论文数
        Map<String, Double> innovationPaperNumMap = setDefaultMapYears();
        // 2000年至当前年,每年创新论文占比
        Map<String, String> innovationPaperRelationPercentMap = new HashMap<>();
        // 2000年至当前年，各学科的创新论文数
        Map<String, Double> innovationPaperFieldNumMap = new HashMap<>();
        // 2000年至当前年的创新论文数（每个应用领域）
        float innovationNum = 0;
        float paperNum = 0;
        for (String s : paperList) {
            // System.out.println(s);
            String[] strings = s.split("\\|\\|");
            if (strings.length < 5 || strings[1].equals(""))
                continue;
            // 获取论文发表时间 排查2000年之前的论文
            int paperTime = getPaperTime(strings[0]);
            if (paperTime < 2000)
                continue;
            // 判断文献是否与创新性相关
            boolean isInnovation = false;
            // 判断有无应用领域
            if (strings.length > 5 && !strings[5].equals("") && !isInnovation) {
                isInnovation = FileUtiles.isBigFileContainsAnyField("libNumNew.txt",
                        Arrays.asList(strings[5].split(";")), "libNumNew.txt");
            }
            // 标题中包含指定学科关键字-标记为创新性
            if (!isInnovation) {
                isInnovation = FileUtiles.isBigFileContainsAnyField("libNumNew.txt",
                        Arrays.asList(strings[1].split(";")), "libNumNew.txt");
            }
            // 创新性文章
            if (isInnovation) {
                // 文章发表年份越晚,innovationNum值越大
                float yearNum = (float) Math.pow((((float) year - (float) paperTime) + 2000) / (float) year, 100);
                innovationNum += yearNum;
                // 统计具有创新性文献数量 key:年份,value:数量
                innovationPaperNumMap = addValueMap(innovationPaperNumMap, String.valueOf(paperTime));
                // 统计各领域具有创新性文献数量 key:领域,value:数量
                if (strings.length > 5) {
                    innovationPaperFieldNumMap = addFieldMap(innovationPaperFieldNumMap, strings[5]);
                }
            }
            // 统计每年的论文数量
            paperRelationNumMap = addValueMap(paperRelationNumMap, String.valueOf(paperTime));
            // 论文总量
            paperNum++;
        }
        // 排除误差，每年文献数低于5篇则排除
        innovationPaperNumMap = judgeErrorNumMap(innovationPaperNumMap);
        // 创建一个数值格式化对象
        NumberFormat numberFormat = NumberFormat.getInstance();
        // 设置精确到小数点后2位
        numberFormat.setMaximumFractionDigits(2);
        // 计算创新水平
        String innovationResult = paperNum > 0 ? numberFormat.format((float) innovationNum / (float) paperNum) : "0.00";
        // 计算每年创新论文占比
        innovationPaperRelationPercentMap = getInnovationPaperPercentMap(innovationPaperNumMap,
                paperRelationNumMap);
        // 获得排行前2的应用领域
        List<String> maxField = getMaxField(innovationPaperFieldNumMap);
        result.put("result", innovationResult);/// 创新性值
        // 改为双list结构
        // result.put("innovationPaperNum", innovationPaperNumMap);/// 每年具有创新性文献数量
        List<String> timeList = new ArrayList<>();
        List<Double> valueList = new ArrayList<>();
        innovationPaperNumMap.forEach((key, value) -> {
            timeList.add(key);
            valueList.add(value);
        });
        result.put("timeList", timeList);
        result.put("valueList", valueList);
        // 暂时不需要
        // result.put("innovationPaperRelationPercent",
        // innovationPaperRelationPercentMap);/// 每年含创新性文献所占技术点相关文献百分比
        // result.put("innovationPaperFieldNum", innovationPaperFieldNumMap);///
        // 各领域具有创新性文献数
        String innovationDescribe = getInnovationDescribe(result.get("result"), maxField);
        result.put("describe", innovationDescribe);//////// 创新水平描述
        double evaluationValue = getDecimal(
                getEvaluationValue(innovationDescribe, Double.parseDouble(innovationResult))
                        * ((double) 3 / (double) 7),
                2);
        result.put("netValue", df.format(evaluationValue));//////// 竞评估值
        // 更新得分数据库
        EnergyTechnological technological = technologicalDaoService.selectByName(TECHNOLOGICAL).get(0);
        // technological.set.setName(TECHNOLOGICAL);
        technological.setInnovation(Double.parseDouble(innovationResult));
        Map<String, Object> resultMap = technological.getNetValue() == null ? new HashMap()
                : JSON.parseObject(technological.getNetValue(), Map.class);
        resultMap.put("innovation", evaluationValue);
        technological.setNetValue(JSON.toJSONString(resultMap));
        // Map<String,Object> netMap = technological.getNetValue();
        technologicalDaoService.update(technological);
        return result;
    }

    //// 取小数点后几位
    private Double getDecimal(Double num, int decimalNum) {
        BigDecimal bd = new BigDecimal(num);
        bd = bd.setScale(decimalNum, BigDecimal.ROUND_HALF_UP);
        return Double.parseDouble(String.valueOf(bd));
    }

    private int getPaperTime(String str) {
        int paperTime = 0;
        try {
            if (!str.equals(""))
            paperTime = Integer.parseInt(str.substring(0, 4));
        } catch (Exception e) {
            return 0;
        }
        return paperTime;
    }

    /**
     * map中对应key的value值加1
     * 
     * @param map
     * @param key
     * @return
     */
    // private Map<String, Double> addFieldMap(Map<String, Double> map, String key)
    // {
    // List<String> fieldList = Arrays.asList(key.split(";"));
    // for (String field : fieldList) {
    // if (field.equals(""))
    // continue;
    // char c = field.charAt(0);
    // if (String.valueOf(c).equals("E"))
    // map = addValueMap(map, "军事");
    // else if (String.valueOf(c).equals("G"))
    // map = addValueMap(map, "文化教育");
    // else if (String.valueOf(c).equals("H"))
    // map = addValueMap(map, "语言");
    // else if (String.valueOf(c).equals("I"))
    // map = addValueMap(map, "文学");
    // else if (String.valueOf(c).equals("J"))
    // map = addValueMap(map, "艺术");
    // else if (String.valueOf(c).equals("K"))
    // map = addValueMap(map, "历史");
    // else if (String.valueOf(c).equals("N"))
    // map = addValueMap(map, "自然");
    // else if (String.valueOf(c).equals("O"))
    // map = addValueMap(map, "数理");
    // else if (String.valueOf(c).equals("P"))
    // map = addValueMap(map, "天文学");
    // else if (String.valueOf(c).equals("Q"))
    // map = addValueMap(map, "生物");
    // else if (String.valueOf(c).equals("R"))
    // map = addValueMap(map, "医药");
    // else if (String.valueOf(c).equals("S"))
    // map = addValueMap(map, "农业");
    // else if (String.valueOf(c).equals("T"))
    // map = addValueMap(map, "工业技术");
    // else if (String.valueOf(c).equals("U"))
    // map = addValueMap(map, "交通运输");
    // else if (String.valueOf(c).equals("V"))
    // map = addValueMap(map, "航空");
    // else if (String.valueOf(c).equals("X"))
    // map = addValueMap(map, "环境科学");
    // }
    // return map;
    // }

    private Map<String, Double> addFieldMap(Map<String, Double> map, String key) {
        List<String> fieldList = Arrays.asList(key.split(";"));
        for (String field : fieldList) {
            if (field.equals("") || "Unclassified".equals(field))
                continue;
            map = addValueMap(map, field);
        }
        return map;
    }

    /**
     * map中对应key的value值加1
     * 
     * @param map
     * @param key
     * @return
     */
    private Map<String, Double> addValueMap(Map<String, Double> map, String key) {
        if (map.get(key) == null)
            map.put(String.valueOf(key), 1.0);
        else
            map.put(String.valueOf(key), map.get(key) + 1);
        return map;
    }

    /**
     * 对map中value值小于5的key，将其value设为0
     * 
     * @param map
     * @return
     */
    private Map<String, Double> judgeErrorNumMap(Map<String, Double> map) {
        Map<String, Double> result = map;
        for (Map.Entry<String, Double> m : map.entrySet()) {
            if (m.getValue() < 5.0)
                result.put(m.getKey(), 0.0);
        }
        return result;
    }

    private Map<String, String> getInnovationPaperPercentMap(Map<String, Double> innovationPaperNumMap,
            Map<String, Double> paperNumMap) {
        Map<String, String> map = new HashMap<>();
        DecimalFormat df = new DecimalFormat("0.00");
        for (Map.Entry<String, Double> m : paperNumMap.entrySet()) {
            if (innovationPaperNumMap.get(m.getKey()) == null || m.getValue() == 0) {
                map.put(m.getKey(), "0.00");
            } else {
                double f1 = (double) innovationPaperNumMap.get(m.getKey()) / (double) m.getValue();
                map.put(m.getKey(), String.valueOf(df.format(f1)));
            }
        }
        return map;
    }

    private List<String> getMaxField(Map<String, Double> map) {
        List<String> result = new ArrayList<>();
        List<Map.Entry<String, Double>> sotrList = IOMethod.sortByValueFloatDescByVaule(map);
        int num = 0;
        for (Map.Entry<String, Double> m : sotrList) {
            if (m.getValue() >= 100)
                result.add(m.getKey());
            num++;
            if (num >= 3)
                break;
        }
        return result;
    }

    private String getInnovationDescribe(Object innovationResult, List<String> list) {
        String result = "经分析该技术点的创新水平";
        try {
            double num = Double.parseDouble(String.valueOf(innovationResult));
            if (num >= 0.45)
                result += "较高";
            else if (num >= 0.35)
                result += "略高";
            else if (num >= 0.3)
                result += "一般";
            else if (num >= 0.2)
                result += "较低";
            else
                result += "非常低";
        } catch (NumberFormatException e) {
           Log.error("无法将创新水平值" + String.valueOf(innovationResult) + "转换为double类型", e);
        }
        return result;
    }

    private double getEvaluationValue(String addvauleDescribe, double vaule) {
        if (addvauleDescribe.contains("较高")) {
            double num = 0.75 + (vaule - 0.45) / 0.1 * 0.25;
            if (num >= 1)
                return 0.99;
            else
                return num;
        } else if (addvauleDescribe.contains("略高"))
            return 0.50 + (vaule - 0.35) / 0.1 * 0.25;
        else if (addvauleDescribe.contains("一般"))
            return 0.25 + (vaule - 0.3) / 0.05 * 0.25;
        else if (addvauleDescribe.contains("较低"))
            return (vaule - 0.2) / 0.1 * 0.25;
        else
            return 0;
    }

    /*
     * ====================================技术成熟度计算==================================
     */

    /**
     * @title 技术成熟度计算
     * @description 根据传入的技术点从mongodb中查询数据，根据查询到的数据进行技术成熟度计算，返回计算结果
     * @author huangyy
     * @date 2025年12月12日
     * @version 1.0
     */
    public Map<String, Object> technologicalMaturityValue(Set<String> dataList) {
        Map<String, Object> result = new HashMap<>();
        // 同年份的论文集合
        Map<Integer, Set<String>> paperByTimeMap = new HashMap<>();
        Set<String> paperList = dataList;
        // 默认年份map集合
        Map<String, Double> maturityByTimeMap = setDefaultMapYears();

        for (String s : paperList) {
            String[] strings = s.split("\\|\\|");
            // 论文发表时间
            int paperTime = getPaperTime(strings[0]);
            if (paperTime < 2000)// 年份低于2000年
                continue;
            Set<String> set = new HashSet<>();
            set.add(s);
            if (paperByTimeMap.get(paperTime) != null)
                set.addAll(paperByTimeMap.get(paperTime));
            paperByTimeMap.put(paperTime, set);
        }

        for (int i = 2001; i <= YEAR; i++) {
            Set<String> set = new HashSet<>();
            if (paperByTimeMap.get(i - 1) != null)
                set.addAll(paperByTimeMap.get(i - 1));
            if (paperByTimeMap.get(i) != null)
                set.addAll(paperByTimeMap.get(i));
            paperByTimeMap.put(i, set);
        }

        Double maturityResult = getDecimal(getMaturity(paperList), 4);///////////// 总成熟度
        for (Map.Entry<Integer, Set<String>> m : paperByTimeMap.entrySet()) {///////// 每年成熟度计算
            Double maturityNum = getMaturity(m.getValue());
            if (maturityNum != 0)
                maturityNum = getDecimal(maturityNum - 0.6079, 4);
            maturityByTimeMap.put(m.getKey().toString(), maturityNum);
        }
        result.put("result", df.format(maturityResult));//////// 总成熟度
        // result.put("maturityByTime", maturityByTimeMap);//////// 每年成熟度
        List<String> timeList = new ArrayList<>();
        List<String> valueList = new ArrayList<>();
        maturityByTimeMap.forEach((key, value) -> {
            timeList.add(key);
            valueList.add(df.format(value));    
        });
        result.put("timeList", timeList);
        result.put("valueList", valueList);
        String maturityDescribe = getMaturityDescribe(result.get("result"));
        result.put("describe", maturityDescribe);//////// 成熟度描述
        double maturityValue = getDecimal(
                getMaturityValue(maturityDescribe, maturityResult) * ((double) 2 / (double) 7), 2);
        result.put("netValue", df.format(maturityValue));//////// 成熟度值

        // 更新得分数据库
        EnergyTechnological technological = technologicalDaoService.selectByName(TECHNOLOGICAL).get(0);
        // technological.setName(TECHNOLOGICAL);
        technological.setMaturity(maturityResult);
        Map<String, Object> resultMap = technological.getNetValue() == null ? new HashMap<>()
                : JSON.parseObject(technological.getNetValue(), Map.class);
        resultMap.put("maturity", maturityValue);
        technological.setNetValue(JSON.toJSONString(resultMap));
        technologicalDaoService.update(technological);
        return result;
    }

    public double getMaturity(Set<String> paperList) {
        // key：作者，value：生产的论文数
        Map<String, Double> authorMap = new HashMap<>();
        double maturityResult;
        double addNum = 0;
        for (String s : paperList) {
            String[] strings = s.split("\\|\\|");
            if (strings.length < 5 || strings[1].equals("") || strings[2].equals(""))
                continue;
            // todo 后续根据mongodb作者 获取作者信息
            List<String> authors = Arrays.asList(strings[2].split(","));
            for (String author : authors) {
                addValueMap(authorMap, author);
                addNum += authorMap.get(author);
            }
        }
        System.out.println("已加载作者" + authorMap.size());
        if (authorMap.size() == 0)
            return 0.0;
        // key：同一作者生产的论文数，value：生产该论文数的作者数
        Map<String, Double> paperNumMap = new HashMap<>();
        for (Map.Entry<String, Double> m : authorMap.entrySet()) {
            addValueMap(paperNumMap, String.valueOf(m.getValue().intValue()));
        }
        double X;
        double Y;
        List<Double> X_all = new ArrayList<Double>();
        List<Double> Y_all = new ArrayList<Double>();
        double VlachNum = Math.sqrt(addNum);
        Map<String, Double> sotrMap = sortMapByKey(paperNumMap);
        for (Map.Entry<String, Double> m : sotrMap.entrySet()) {
            int paperCount = Integer.valueOf(m.getKey());
            if (paperCount < VlachNum)
                continue;
            X = Math.log(paperCount);
            Y = Math.log(m.getValue());
            X_all.add(X);
            Y_all.add(Y);
        }
        if (X_all.size() < 3) {
            X_all.clear();
            Y_all.clear();
            for (Map.Entry<String, Double> m : sotrMap.entrySet()) {
                X = Math.log(Integer.valueOf(m.getKey()));
                Y = Math.log(m.getValue());
                X_all.add(X);
                Y_all.add(Y);
            }
        }
        maturityResult = Lotka(X_all, Y_all, Y_all.size());
        return maturityResult;
    }

    private double Lotka(List<Double> X_all, List<Double> Y_all, int N) {
        double n_fenzil = 0;
        double n_fenzi2 = 0;
        double n_fenmul = 0;
        double n_fenmu2 = 0;
        int num = 0;
        num = X_all.size();
        for (int i = 0; i < num; i++) {
            double xy = X_all.get(i) * Y_all.get(i);
            n_fenzil += xy;
        }
        n_fenzil = n_fenzil * N;
        double x_sum = 0;
        double y_sum = 0;
        for (int i = 0; i < num; i++) {
            x_sum += X_all.get(i);
            y_sum += Y_all.get(i);
        }
        n_fenzi2 = x_sum * y_sum;
        double x2 = 0;
        for (int i = 0; i < num; i++) {
            x2 = X_all.get(i) * X_all.get(i);
            n_fenmul += x2;
        }
        n_fenmul = n_fenmul * N;
        for (int i = 0; i < num; i++) {
            n_fenmu2 += X_all.get(i);
        }
        n_fenmu2 = n_fenmu2 * n_fenmu2;
        if ((n_fenmul - n_fenmu2) == 0)
            return 0;
        double n = (n_fenzil - n_fenzi2) / (n_fenmul - n_fenmu2);
        n = Math.abs(n);

        double C_fenmul = 0;
        double C_fenmu2 = 0;
        double C_fenmu3 = 0;
        double C_fenmu4 = 0;
        double fenm_sum = 0;
        for (int i = 0; i < num; i++) {
            C_fenmul = 1 / (Math.pow(i + 1, n));
            C_fenmu2 = 0.5 * Math.pow(0.05, n);
            C_fenmu3 = (1 / (n - 1)) * (1 / (Math.pow(20, n - 1)));
            C_fenmu4 = n / (24 * Math.pow(19, n + 1));
            double sum = C_fenmul + C_fenmu2 + C_fenmu3 + C_fenmu4;
            fenm_sum += sum;
        }
        double C;
        if (fenm_sum == 0)
            return 0;
        C = 1 / fenm_sum;
        return C;
    }

    private String getMaturityDescribe(Object maturityResult) {
        String result = "经分析该技术点的成熟度";
        double num = Double.parseDouble(String.valueOf(maturityResult));
        if (num == 0)
            result += "非常低";
        else if (num - 0.6079 <= 0.25)
            result += "较高";
        else if (num - 0.6079 <= 0.32)
            result += "略高";
        else if (num - 0.6079 <= 0.4)
            result += "一般";
        else if (num - 0.6079 <= 0.46)
            result += "较低";
        else
            result += "非常低";
        return result;
    }

    private double getMaturityValue(String addvauleDescribe, double vaule) {
        if (addvauleDescribe.contains("较高")) {
            double num = 0.75 + 0.25 - (vaule - 0.6079) / 0.25 * 0.25;
            if (num >= 1)
                return 0.99;
            else
                return num;
        } else if (addvauleDescribe.contains("略高"))
            return 0.5 + 0.25 - (vaule - 0.6079) / 0.32 * 0.25;
        else if (addvauleDescribe.contains("一般"))
            return 0.25 + 0.25 - (vaule - 0.6079) / 0.4 * 0.25;
        else if (addvauleDescribe.contains("较低"))
            return 0.25 - (vaule - 0.6079) / 0.46 * 0.25;
        else
            return 0;
    }

    /////////////// 倒序排序，按key
    public Map<String, Double> sortMapByKey(Map<String, Double> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        Map<String, Double> sortMap = new TreeMap<String, Double>(
                new MapKeyComparator());
        sortMap.putAll(map);
        return sortMap;
    }

    class MapKeyComparator implements Comparator<String> {
        @Override
        public int compare(String str1, String str2) {
            return str2.compareTo(str1);
        }
    }

    /*
     * ====================================技术增加值计算==================================
     */

    /**
     * @title 技术增加值计算
     * @description 根据传入的技术点从mongodb中查询数据，根据查询到的数据进行技术增加值计算，返回计算结果
     * @author huangyy
     * @date 2025年12月12日
     * @version 1.0
     */
    public Map<String, Object> calculateTechnologicalValueAdded(Set<String> dataList) {
        Set<String> paperList = dataList;
        Map<String, Object> result = new HashMap<>();
        Map<String, Double> paperNumMap = setDefaultMapYears();
        Map<String, Double> paperRelationNumMap = setDefaultMapYears();
        Map<String, Double> addVaulePaperNumMap = setDefaultMapYears();
        Map<String, String> addVaulePaperRelationPercentMap = new HashMap<>();
        Map<String, Double> addVaulePaperFieldNumMap = new HashMap<>();
        float addvauleNum = 0;
        float paperNum = 0;
        for (String s : paperList) {
            // System.out.println(s);
            String[] strings = s.split("\\|\\|");
            if (strings.length < 4 || strings[1].equals("") || strings[3].equals(""))
                continue;
            int paperTime = getPaperTime(strings[0]);
            if (paperTime < 2000)/////////// 年份低于2000年
                continue;
            ///// 统计每年的论文数
            paperNumMap = addValueMap(paperNumMap, String.valueOf(paperTime));
            //////////////////////// 判断文献是否具有附加值
            boolean isAddVaule = false;
            if (strings[3].contains("提升") || strings[3].contains("增强") || strings[3].contains("提高")
                    || strings[3].contains("改善"))
                isAddVaule = true;
            paperRelationNumMap = addValueMap(paperRelationNumMap, String.valueOf(paperTime));

            if (isAddVaule) {
                addvauleNum++;
                ///////////////// 统计具有附加值文献数量 key:年份,value:数量
                addVaulePaperNumMap = addValueMap(addVaulePaperNumMap, String.valueOf(paperTime));
                if (strings.length > 5)
                    addVaulePaperFieldNumMap = addFieldMap(addVaulePaperFieldNumMap, strings[5]);
            }
            paperNum++;
        }
        String addVauleResult = paperNum == 0 ? "0.00" : addVauleResultPercent(addvauleNum / paperNum);
        addVaulePaperNumMap = judgeErrorNumMap(addVaulePaperNumMap);///////// 排除误差，每年文献数低于5篇则排除
        addVaulePaperRelationPercentMap = getAddVaulePaperPercentMap(addVaulePaperNumMap, paperRelationNumMap);
        // 获得排行前2的应用领域
        List<String> maxField = getMaxField(addVaulePaperFieldNumMap);

        result.put("result", addVauleResult);//////// 附加值
        // result.put("addVaulePaperNum", addVaulePaperNumMap);//////// 每年具有附加值文献数量
        List<String> timeList = new ArrayList<>();
        List<Double> valueList = new ArrayList<>();
        addVaulePaperNumMap.forEach((key, value) -> {
            timeList.add(key);
            valueList.add(value);
        });
        result.put("timeList", timeList);
        result.put("valueList", valueList);
        // result.put("addVaulePaperRelationPercent",
        // addVaulePaperRelationPercentMap);//////// 每年含附加值文献所占技术点相关文献百分比
        // result.put("addVaulePaperFieldNum", addVaulePaperFieldNumMap);/// 各领域具有附加值文献数
        String addvauleDescribe = getAddVauleDescribe(result.get("result"), maxField);
        result.put("describe", addvauleDescribe);//////// 附加值描述
        double evaluationValue = getDecimal(
                getEvaluationValue(addvauleDescribe, Double.parseDouble(addVauleResult.replace("%", "")))
                        * ((double) 2 / (double) 7),
                2);
        result.put("netValue", evaluationValue);//////// 竞评估值
        // 更新得分数据库
        EnergyTechnological technological = technologicalDaoService.selectByName(TECHNOLOGICAL).get(0);
        // technological.setName(TECHNOLOGICAL);
        technological.setEnhance(Double.parseDouble(addVauleResult));
        Map<String, Object> resultMap = technological.getNetValue() == null ? new HashMap<>()
                : JSON.parseObject(technological.getNetValue(), Map.class);
        resultMap.put("enhance", evaluationValue);
        technological.setNetValue(JSON.toJSONString(resultMap));
        technologicalDaoService.update(technological);
        return result;
    }

    private String addVauleResultPercent(float num) {
        Map<String, String> map = new HashMap<>();
        DecimalFormat df = new DecimalFormat("0.00");
        String result = df.format(num);
        return result;
    }

    private Map<String, String> getAddVaulePaperPercentMap(Map<String, Double> innovationPaperNumMap,
            Map<String, Double> paperNumMap) {
        Map<String, String> map = new HashMap<>();
        DecimalFormat df = new DecimalFormat("0.0000%");
        for (Map.Entry<String, Double> m : paperNumMap.entrySet()) {
            if (innovationPaperNumMap.get(m.getKey()) == null || m.getValue() == 0) {
                map.put(m.getKey(), "0.0000%");
            } else {
                double f1 = (double) innovationPaperNumMap.get(m.getKey()) / (double) m.getValue();
                map.put(m.getKey(), String.valueOf(df.format(f1)));
            }
        }
        return map;
    }

    private String getAddVauleDescribe(Object addVauleResult, List<String> list) {
        String result = "经分析该技术点的增加值";
        double num = Double.parseDouble(String.valueOf(addVauleResult).replace("%", ""));
        if (num >= 22)
            result += "较高";
        else if (num >= 18)
            result += "略高";
        else if (num >= 14)
            result += "一般";
        else if (num >= 10)
            result += "较低";
        else
            result += "非常低";
        return result;
    }

    private Map<String, Double> setDefaultMapYears() {
        Map<String, Double> map = new LinkedHashMap<>();
        for (int i = 2000; i <= YEAR; i++) {
            map.put(String.valueOf(i), 0.0);
        }
        return map;
    }

    /**
     * @title 计算技术点-创新水平、成熟度、新增点
     * @description 计算多个技术点的创新水平、成熟度、新增点
     * @param dataList 技术点数据列表
     * @return 技术点指标得分（创新水平、成熟度、新增点）
     */
    @Override
    public Map<String, String> getTechnologicalMap(Set<String> dataList) {
        Map<String, String> map = new HashMap<>();
        // 计算创新水平
        Map<String, Object> technologicalInnovationMap = technologicalInnovation(dataList);
        String innovationResult = (String) technologicalInnovationMap.get("innovationResult");
        // 成熟度
        Map<String, Object> technologicalMaturityValueMap = technologicalMaturityValue(dataList);
        String maturityResult = (String) technologicalMaturityValueMap.get("maturityResult");
        // 计算新增点
        Map<String, Object> technologicalAddPointMap = calculateTechnologicalValueAdded(dataList);
        String addPointResult = (String) technologicalAddPointMap.get("addvauleNum");
        // 计算技术点-创新水平、成熟度、新增点
        map.put("innovationResult", innovationResult);
        map.put("maturityResult", maturityResult);
        map.put("addPointResult", addPointResult);
        return map;
    }

}
