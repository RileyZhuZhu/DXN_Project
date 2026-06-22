package com.hsfw.pmbasicdata.service.impl;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.hsfw.dbmodule.dao.LoginDao;
import com.hsfw.dbmodule.dao.ScenarioActiveUnitsDao;
import com.hsfw.dbmodule.dao.ScenarioDao;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dao.base.entity.*;
import com.hsfw.dbmodule.dao.base.linetable.satellite.DatasatellitecommsMapper;
import com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign.SystemDesignLevelDao;
import com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign.SystemDesignLevelDetailDao;
import com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign.SystemDesignParamDao;
import com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign.SystemDesignPlanDao;
import com.hsfw.dbmodule.entity.ScenarioContent;
import com.hsfw.dbmodule.entity.ScenarioMission;
import com.hsfw.dbmodule.entity.ScenarioSearchParam;
import com.hsfw.dbmodule.entity.UserDetail;
import com.hsfw.dbmodule.entity.base.ImageDO;
import com.hsfw.dbmodule.entity.base.ScenarioActiveUnits;
import com.hsfw.dbmodule.entity.base.ScenarioTaskDistribute;
import com.hsfw.dbmodule.entity.base.entitymodel.*;
import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.SystemDesignLevel;
import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.SystemDesignParam;
import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.SystemDesignPlan;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.ScenarioService;
import com.hsfw.pmbasicdata.utils.DesUtil;
import com.hsfw.pmbasicdata.utils.EnumOptionType;
import com.hsfw.pmbasicdata.utils.XmlToJson;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Service
public class ScenarioServiceImpl implements ScenarioService {

    @Autowired
    ScenarioDao scenarioDao;
    @Autowired
    DesUtil desUtil;
    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    LoginDao loginDao;
    @Autowired
    ScenarioActiveUnitsDao scenarioActiveUnitsDao;
    @Autowired
    DataaircraftMapper dataaircraftMapper;
    @Autowired
    DatashipMapper datashipMapper;
    @Autowired
    DatasubmarineMapper datasubmarineMapper;
    @Autowired
    DatafacilityMapper datafacilityMapper;
    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    XmlToJson xmlToJson;
    @Autowired
    DatasatelliteMapper datasatelliteMapper;
    @Autowired
    SystemDesignPlanDao systemDesignPlanDao;
    @Autowired
    SystemDesignParamDao systemDesignParamDao;
    @Autowired
    SystemDesignLevelDao systemDesignLevelDao;
    @Autowired
    SystemDesignLevelDetailDao systemDesignLevelDetailDao;

    private String active;

    private static final String TITLE = "Title";
    private static final String DURATION = "Duration";
    private static final String ACTIVEUNITS = "ActiveUnits";
    /**
     * @description 获取想定类别数据
     * @date 20200609
     * @author 邓康欣
     * @return 格式为List<HashMap<Integer, String>>的获取想定类别数据
     */
    @Override
    public List<HashMap<String, String>> getScenarioTypeData() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        return scenarioDao.getScenarioTypeData(userId);
    }

    /**
     * @description 根据想定类别ID取推演方的下拉框数据
     * @date 20200609
     * @author 邓康欣
     * @param typeCode 想定类别ID
     */
    @Override
    public HashMap<String, Object> getDropdownDataByTypeId(String typeCode) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        HashMap<String, Object> dataMap = new HashMap<>();
        dataMap.put("cxsjOptions", scenarioDao.getRuntimeDataByTypeCode(typeCode));
        dataMap.put("xdgmOptions", scenarioDao.getScaleDataByTypeCode(typeCode));
        dataMap.put("xdndOptions", scenarioDao.getYearDataByTypeCode(typeCode));
        dataMap.put("zzysOptions", scenarioDao.getWarTypeDataByTypeCode(typeCode,userId));
        dataMap.put("xdlyOptions", scenarioDao.getSourceDataByTypeCode(typeCode,userId));
        dataMap.put("scenarioTypeOptions", scenarioDao.getScenarioTypeData(userId));
        return dataMap;
    }

    /**
     * @description 根据筛选条件，分页获取想定信息
     * @date 20200611
     * @author 邓康欣
     * @param scenarioSearchParam 想定筛选条件对象
     * @param startPage 开始页
     * @param pageSize 每页大小
     * @return 格式为List<HashMap<String, Object>>的想定数据
     */
    @Override
    public HashMap<String, Object> getScenarioData(ScenarioSearchParam scenarioSearchParam,
                                                         Integer startPage,
                                                         Integer pageSize) {
        HashMap<String, Object> res=new HashMap<>();
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        scenarioSearchParam.setFlag(0);
        // 想定状态、是否支持AI暂不做处理
        List<HashMap<String, Object>> data = scenarioDao.getScenarioData(scenarioSearchParam, (startPage-1)*pageSize, pageSize,userId);
        List<String> scenarioIds = new ArrayList<>();
        List<String> strings = null;
        for (HashMap<String, Object> map : data) {
            scenarioIds.add(String.valueOf(map.get("scenarioid")));
            String warTypeid = String.valueOf(map.get("warTypeid"));
            if(!StringUtils.isEmpty(warTypeid)&&!warTypeid.contains(",")){
                strings = new ArrayList<>();
                strings.add(warTypeid);
            }
            String[] split = warTypeid.split(",");
            strings = Arrays.asList(split);
            Map<String,Object> map1 = scenarioDao.getWarTypeByTypeCode(strings);
            if(map1 != null){
                map.put("wartype",map1.get("typeName"));
            }
        }
        // scenariocontent表数据量很大，故不做左连接，改为两次查询,这里做数据的拼接
        List<ScenarioContent> contentList = scenarioDao.getScenarioContentByIds(scenarioIds,userId);
        for (HashMap<String, Object> map : data) {
            for (ScenarioContent content : contentList) {
                if (Integer.valueOf(String.valueOf(map.get("scenarioid"))).equals(content.getScenarioId())) {
                    map.put("scenarioDescription", content.getScenarioDescription());
                    map.put("confrontationProcess", content.getConfrontationProcess());
                }
            }
        }
        scenarioSearchParam.setCreateUser(String.valueOf(userId));
        res.put("info", data);
        res.put("num", scenarioDao.getScenarioDataNum(scenarioSearchParam));
        return res;
    }
    /**
     * @author 邓康欣
     * @date 20200201
     * @description 根据id获取特定一条想定数据的详情信息
     * @param id 想定编号
     * @return 想定数据的详情信息
     * */
    @Override
    public HashMap<String, Object> getScenarioDetail(Integer id) {
        HashMap<String, Object> map = new HashMap<>();
        List<ScenarioMission> missionData = scenarioDao.selectMissionDataById(id);
        List<Map<String, String>> missionBriefList = new ArrayList<>();
        List<Map<String, String>> combatMissionList = new ArrayList<>();
        // 对数据进行处理，返回前台需要的数据格式
        int i = 1;
        for (ScenarioMission eachMission : missionData) {
            Map<String, String> briefMap = new HashMap<>();
            briefMap.put("title", eachMission.getSide());
            briefMap.put("name", String.valueOf(i));
            briefMap.put("content", eachMission.getMissionBrief());
            missionBriefList.add(briefMap);

            Map<String, String> missionMap = new HashMap<>();
            missionMap.put("title", eachMission.getSide());
            missionMap.put("name", String.valueOf(i));
            missionMap.put("content", eachMission.getCombatMission());
            combatMissionList.add(missionMap);

            i++;
        }
        map.put("missionBriefs", missionBriefList);
        map.put("combatMissions", combatMissionList);
        return map;
    }

    /**
     * @description 编辑想定界面
     * @date 20200609
     * @author 王哲禹
     * @param scenarioSearchParam scenarioSearchParam
     */
    @Override
    public boolean updateScenario(ScenarioSearchParam scenarioSearchParam, ScenarioContent content) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        Integer userId = 1;
        String account = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            account = jwtUtil.getUserFromToken(request).getAccount();
            userId = jwtUtil.getUserFromToken(request).getId();
        }
        scenarioSearchParam.setModifyuserid(userId);
        scenarioSearchParam.setModifytime(new Date());
        scenarioSearchParam.setUpdateUser(account);
        // 分别更新想定的基础信息和长文本信息
        int i = scenarioDao.updateScenarById(scenarioSearchParam);
        content.setScenarioId(scenarioSearchParam.getScenarioid());
        content.setUpdateUser(account);
        int j = scenarioDao.updateScenarioContentById(content);
        if (i == 1 && j == 1) {
            return true;
        }
        return false;
    }

    /**
     * @description 删除想定界面
     * @date 20200609
     * @author 王哲禹
     * @param ids ids
     */
    @Override
    public boolean deleteScenario(String ids) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        List<String> strings = null;
        if(!StringUtils.isEmpty(ids)&&!ids.contains(",")){
            strings = new ArrayList<>();
            strings.add(ids);
        }
        String[] split = ids.split(",");
        strings = Arrays.asList(split);
        int i = scenarioDao.deleteScenarById(strings,userId);
        if(i > 0){
            //删除单元信息
//            for (int j = 0; j < strings.size(); j++) {
//                ScenarioActiveUnits scenarioActiveUnits = new ScenarioActiveUnits();
//                scenarioActiveUnits.setScenarioId(Integer.valueOf(strings.get(j)));
//                scenarioActiveUnitsDao.delete(scenarioActiveUnits);
//                ScenarioTaskDistribute scenarioTaskDistribute = new ScenarioTaskDistribute();
//                scenarioTaskDistribute.setScenarioId(Integer.valueOf(strings.get(j)));
//                scenarioActiveUnitsDao.deleteScenarioTaskDistribute(scenarioTaskDistribute);
//                //删除方案
//                SystemDesignPlan systemDesignPlan = new SystemDesignPlan();
//                systemDesignPlan.setScenarioId(Integer.valueOf(strings.get(j)));
//                systemDesignPlanDao.deleteSystemDesignPlan(systemDesignPlan);
//                //删除参数
//                SystemDesignParam systemDesignParam = new SystemDesignParam();
//                systemDesignParam.setScenarioId(Integer.valueOf(strings.get(j)));
//                //查询参数
//                List<Map<String, Object>> maps = systemDesignParamDao.selectParamAndLevelList(strings.get(j));
//                for (int k = 0; k < maps.size(); k++) {
//                    SystemDesignLevel systemDesignLevel = new SystemDesignLevel();
//                    systemDesignLevel.setParamId(Integer.valueOf(maps.get(k).get("id").toString()));
//                    //查询水平值
//                    List<Map<String, Object>> maps1 = systemDesignLevelDao.selectSystemDesignLevelName(systemDesignLevel);
//                    for (int l = 0; l < maps1.size(); l++) {
//                        //删除水平值详情
//                        systemDesignLevelDetailDao.delteSystemDesignLevelDetail(maps1.get(l).get("id").toString());
//                    }
//                    //删除水平值
//                    systemDesignLevelDao.deleteSystemDesignLevelById(Integer.valueOf(maps.get(k).get("id").toString()));
//                }
//                systemDesignParamDao.deleteSystemDesignParamByName(systemDesignParam);
//
//            }
            return true;
        }else {
            return false;
        }
    }

    /**
     * @description 导入时上传文件
     * @date 20200609
     * @author 王哲禹
     * @param uploadFileArray uploadFileArray
     */
    @Override
    public boolean saveFileUpload(ScenarioSearchParam param, ScenarioContent content, MultipartFile[] uploadFileArray, HttpServletRequest request) throws Exception {
        HttpServletRequest request1 = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = jwtUtil.getUserFromToken(request1).getAccount();
        int x = 0;
        // 去除html标签的正则表达式
        Pattern htmlPattern = Pattern.compile("<[^>]+>");
        //特殊处理
        String special ="p, li \\{ white-space: pre-wrap; \\}";
        for (MultipartFile uploadFile : uploadFileArray) {
            String fileSubffix = uploadFile.getOriginalFilename().substring(uploadFile.getOriginalFilename().lastIndexOf(".")+1);
            String fileStr = convertStreamToString(uploadFile);
            String decodeStr = "";
            //想定文件支持scen和xml格式
            if("scen".equals(fileSubffix)){
                // 解密
               decodeStr = desUtil.decode(fileStr);
            }else if("xml".equals(fileSubffix)){
                decodeStr = fileStr;
                int index = decodeStr.indexOf('<');
                decodeStr = decodeStr.substring(index);
            }
            // 解析xml文件
            Document dom = DocumentHelper.parseText(decodeStr);
            Element root = dom.getRootElement();
            ScenarioSearchParam scenarioSearchParam = new ScenarioSearchParam();

            String dateTime = root.element("StartTime").getText();
            //校验是否是日期格式
            boolean b = this.isValid(dateTime);

            Calendar calendar = Calendar.getInstance();
            if(b){
                 SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                 Date date = sdf.parse(dateTime);
                 calendar.setTime(date);
            }else{
                // 2020-11-10 邓康欣 想定年代解析,以下都为C#解析逻辑
                Long startTime = Long.valueOf(dateTime);
                if (startTime > 4611686018427400000L) {
                    startTime -= 4611686018427400000L;
                }
                // 去除后四位的“0”，变成毫秒
                startTime /= 10000;
                // java中用的是unix时间戳，是从1970年开始计算毫秒数，因此减去公元元年到1970年之间的微秒数
                startTime -= 62135596800000L;
                Date date = new Date(startTime);
                calendar.setTime(date);
            }
            String yearStr = String.valueOf(calendar.get(Calendar.YEAR));
            String yearCode = scenarioDao.getTypecode("SCENARIOYEAR", yearStr);
            if (null == yearCode) {
                // 如果数据库中不存在同名的枚举数据，则把想定年代信息插入数据库
                scenarioDao.insertScenarioType("SCENARIOYEAR", yearStr,userId);
                scenarioSearchParam.setScenyearid(scenarioDao.getTypecode("SCENARIOYEAR", yearStr));
            } else {
                // 存在，则不插入，直接用原来的typeCode
                scenarioSearchParam.setScenyearid(yearCode);
            }
            // 想定名称
//            String title = root.element(TITLE).getText();
            String title = uploadFile.getOriginalFilename();
            scenarioSearchParam.setScenarioname(title.substring(0, title.lastIndexOf(".")));
            // 想定推演方
            List<Element> sideList = root.element("Sides").elements("Side");
            List<String> sides = new ArrayList<>();
            for(Element eachElement : sideList){
                sides.add(eachElement.element("Name").getText());
            }
            // 转成以逗号分割的字符串
            String sideStr = org.apache.commons.lang3.StringUtils.join(sides.toArray(), ",");
            scenarioSearchParam.setActorcountry(sideStr);

            // 想定规模 1:小型 2:中型 3:大型 4:巨型
            Element activeUnits = root.element(ACTIVEUNITS);
            String caleId;
            int count = activeUnits.nodeCount();
            if(count >0 && count <=25){
                caleId = "1";
            }else if(count > 25 &&count <=100){
                caleId = "2";
            }else if(count >100 && count <=200){
                caleId = "3";
            }else{
                caleId = "4";
            }
            scenarioSearchParam.setScenscaleid(caleId);

            // 想定持续时间
            String durationCode;
            Double duration = Double.valueOf(root.element(DURATION).getText());
            // c#方的逻辑，除以10000得到毫秒数
            duration /= 10000;
            // 得到小时数
            duration /= 1000*60*60;
            if (duration > 0 && duration <= 6) {
                durationCode = "1";
            } else if (duration > 6 && duration <= 12) {
                durationCode = "2";
            } else if (duration > 12 && duration <= 24) {
                durationCode = "3";
            } else if (duration > 24 && duration <= 48) {
                durationCode = "4";
            } else if (duration > 48 && duration <= 96) {
                durationCode = "5";
            } else {
                durationCode = "6";
            }
            scenarioSearchParam.setRuntimeid(durationCode);

            scenarioSearchParam.setCreatetime(new Date());
            scenarioSearchParam.setUserid(jwtUtil.getUserFromToken(request).getId());
            scenarioSearchParam.setModifytime(new Date());
            scenarioSearchParam.setModifyuserid(jwtUtil.getUserFromToken(request).getId());
            // 前台传过来的值进行赋值
            scenarioSearchParam.setAuthor(param.getAuthor());
            scenarioSearchParam.setWararea(param.getWararea());
            scenarioSearchParam.setScenariotypeid(param.getScenariotypeid());
            scenarioSearchParam.setWartypeid(param.getWartypeid());
            scenarioSearchParam.setScensourceid(param.getScensourceid());
            scenarioSearchParam.setCreateUser(userId);
            scenarioSearchParam.setUpdateUser(userId);
            // 插入scenarioinfo表
            x += scenarioDao.insertScenario(scenarioSearchParam);
            // 插入scenariocontent表
            content.setScenarioId(scenarioSearchParam.getScenarioid());
            String scenDescription = root.element("Description").getText();
            // 把描述信息中的html标签去除
            scenDescription = htmlPattern.matcher(scenDescription).replaceAll("");
            content.setScenarioDescription(scenDescription.replaceAll("&nbsp;","").replaceAll(special,""));
            content.setScenStream(fileStr);
            content.setCreateUser(userId);
            content.setUpdateUser(userId);
            content.setFileSuffix(fileSubffix);
            x += scenarioDao.insertScenarioContent(content);

            // 解析任务简报和作战任务
            Integer scenarioId = scenarioSearchParam.getScenarioid();
            List<ScenarioMission> missionList = new ArrayList<>();
            if (sideList.size() > 0) {
                for (Element eachElement : sideList) {
                    ScenarioActiveUnits scenarioActiveUnits = new ScenarioActiveUnits();
                    scenarioActiveUnits.setScenarioId(scenarioId);
                    scenarioActiveUnits.setSide(eachElement.elementText("Name"));
                    scenarioActiveUnits.setCreateUser(jwtUtil.getUserFromToken(request).getAccount());
                    scenarioActiveUnits.setUpdateUser(jwtUtil.getUserFromToken(request).getAccount());

                    ScenarioMission eachMission = new ScenarioMission();
                    eachMission.setScenarioId(scenarioId);
                    eachMission.setSide(eachElement.elementText("Name"));
                    eachMission.setCreateUser(userId);
                    // 任务简报
                    String briefing = eachElement.elementText("Briefing");
                    // 去除html标签
                    if (null != briefing) {
                        eachMission.setMissionBrief(htmlPattern.matcher(briefing).replaceAll("").replaceAll(special,""));
                    }
                    // 获取所有作战任务的名称以逗号分割
                    Element missionElement = eachElement.element("Missions");
                    if (null != missionElement) {
                        List<String> missionNameList = new ArrayList<>();
                        List<String> missionIdList = new ArrayList<>();
                        //打击/拦截
                        List<Element> strikeList = missionElement.elements("Strike");
                        //巡逻
                        List<Element> patrolList = missionElement.elements("Patrol");
                        //布雷
                        List<Element> miningMissionList = missionElement.elements("MiningMission");
                         //支援
                        List<Element> supportMissionList = missionElement.elements("SupportMission");
                        //转场
                        List<Element> ferryMissionList = missionElement.elements("FerryMission");
                        //扫雷
                        List<Element> mineClearingMissionList = missionElement.elements("MineClearingMission");
                        //投送
                        List<Element> cargoMissionList = missionElement.elements("CargoMission");
                        if (strikeList.size() > 0) {
                            for (Element eachStrike : strikeList) {
                                missionIdList.add(eachStrike.elementText("ID"));
                                missionNameList.add(eachStrike.elementText("Name"));
                            }
                        }
                        if (patrolList.size() > 0) {
                            for (Element eachPatrol : patrolList) {
                                missionIdList.add(eachPatrol.elementText("ID"));
                                missionNameList.add(eachPatrol.elementText("Name"));
                            }
                        }
                        if (miningMissionList.size() > 0) {
                            for (Element eachMiningMission : miningMissionList) {
                                missionIdList.add(eachMiningMission.elementText("ID"));
                                missionNameList.add(eachMiningMission.elementText("Name"));
                            }
                        }
                        if (supportMissionList.size() > 0) {
                            for (Element eachSupportMission : supportMissionList) {
                                missionIdList.add(eachSupportMission.elementText("ID"));
                                missionNameList.add(eachSupportMission.elementText("Name"));
                            }
                        }
                        if (ferryMissionList.size() > 0) {
                            for (Element eachFerryMission : ferryMissionList) {
                                missionIdList.add(eachFerryMission.elementText("ID"));
                                missionNameList.add(eachFerryMission.elementText("Name"));
                            }
                        }
                        if (mineClearingMissionList.size() > 0) {
                            for (Element eachMineClearingMission : mineClearingMissionList) {
                                missionIdList.add(eachMineClearingMission.elementText("ID"));
                                missionNameList.add(eachMineClearingMission.elementText("Name"));
                            }
                        }
                        if (miningMissionList.size() > 0) {
                            for (Element eachCargoMission : cargoMissionList) {
                                missionIdList.add(eachCargoMission.elementText("ID"));
                                missionNameList.add(eachCargoMission.elementText("Name"));
                            }
                        }
                        eachMission.setCombatMission(StringUtils.join(missionNameList, ","));
                        eachMission.setCombatMissionId(StringUtils.join(missionIdList, ","));
                    }
                    missionList.add(eachMission);
                    // 获取作战编成
                    Element ORBATElement = eachElement.element("ORBAT");
                    if (null != ORBATElement){
                        List<Element> ORBATItemList = ORBATElement.elements("ORBATItem");
                        if (ORBATItemList.size() > 0) {
                            for (Element ORBATItem : ORBATItemList) {
                                scenarioActiveUnits.setOrbatName(ORBATItem.attribute("Name").getValue());
                                String activeUnitGUID=ORBATItem.attribute("ActiveUnitGUID").getValue();
                                // 获取活动单元
                                Element ActiveUnitsElement = root.element(ACTIVEUNITS);
                                if (null != ActiveUnitsElement){
                                    //飞机
                                    List<Element> AircraftList = ActiveUnitsElement.elements("Aircraft");
                                    //水面舰艇
                                    List<Element> shipList = ActiveUnitsElement.elements("Ship");
                                    //潜艇
                                    List<Element> SubmarineList = ActiveUnitsElement.elements("Submarine");
                                    //地面设施
                                    List<Element> FacilityList = ActiveUnitsElement.elements("Facility");
                                    //编组
                                    List<Element> groupList = ActiveUnitsElement.elements("Group");
                                    if (AircraftList.size() > 0) {
                                        for (Element aircraftElement : AircraftList) {
                                            if(activeUnitGUID.equals(aircraftElement.elementText("ID"))){
                                                Map<String,Object> map2 = new HashMap<>();
                                                Map<String,Object> map3 = new HashMap<>();
                                                String activeUnitsName = aircraftElement.elementText("Name");
                                                //截取活动单元名称，用于类型查询
                                                if(activeUnitsName.contains("#")){
                                                    scenarioActiveUnits.setActiveUnitsName(activeUnitsName.substring(0,activeUnitsName.indexOf("#")));
                                                }else{
                                                    scenarioActiveUnits.setActiveUnitsName(activeUnitsName);
                                                }
                                                scenarioActiveUnits.setPointLon(aircraftElement.elementText("Lon"));
                                                scenarioActiveUnits.setPointLat(aircraftElement.elementText("Lat"));
                                                scenarioActiveUnits.setPointCA(aircraftElement.elementText("CA"));
                                                scenarioActiveUnits.setGuid(aircraftElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitId(activeUnitGUID);
                                                //基础数据信息
                                                if(aircraftElement.element("AirPerformance") != null){
                                                    String airPerformance = xmlToJson.nodeToString(aircraftElement.element("AirPerformance"));
                                                    JSONObject airPerformanceObject = xmlToJson.convert(airPerformance);
                                                    map2.put("AirPerformance",airPerformanceObject.get("AirPerformance"));
                                                }
                                                //传感器
                                                if(aircraftElement.element("Sensors") != null){
                                                    String sensors = xmlToJson.nodeToString(aircraftElement.element("Sensors"));
                                                    JSONObject sensorsObject = xmlToJson.convert(sensors);
                                                    map2.put("Sensors",sensorsObject.get("Sensors"));
                                                }
                                                //推进器
                                                if(aircraftElement.element("Propulsion") != null){
                                                    String propulsion = xmlToJson.nodeToString(aircraftElement.element("Propulsion"));
                                                    JSONObject propulsionObject = xmlToJson.convert(propulsion);
                                                    map2.put("Propulsion",propulsionObject.get("Propulsion"));
                                                }
                                                //通信数据链
                                                if(aircraftElement.element("Comms") != null){
                                                    String comms = xmlToJson.nodeToString(aircraftElement.element("Comms"));
                                                    JSONObject commsObject = xmlToJson.convert(comms);
                                                    map2.put("Comms",commsObject.get("Comms"));
                                                }
                                                //燃油
                                                if(aircraftElement.element("Fuel") != null){
                                                    String fuel = xmlToJson.nodeToString(aircraftElement.element("Fuel"));
                                                    JSONObject fuelObject = xmlToJson.convert(fuel);
                                                    map2.put("Fuel",fuelObject.get("Fuel"));
                                                }
                                                //挂架
                                                if(aircraftElement.element("Mounts") != null){
                                                    String mounts = xmlToJson.nodeToString(aircraftElement.element("Mounts"));
                                                    JSONObject mountsObject = xmlToJson.convert(mounts);
                                                    map2.put("Mounts",mountsObject.get("Mounts"));
                                                }
                                                //挂载方案
                                                if(aircraftElement.element("Loadout") != null){
                                                    String loadout = xmlToJson.nodeToString(aircraftElement.element("Loadout"));
                                                    JSONObject loadoutObject = xmlToJson.convert(loadout);
                                                    map2.put("Loadout",loadoutObject.get("Loadout"));
                                                }
                                                //信号特征
                                                if(aircraftElement.element("XSections") != null){
                                                    String xsection = xmlToJson.nodeToString(aircraftElement.element("XSections"));
                                                    JSONObject xsectionObject = xmlToJson.convert(xsection);
                                                    map2.put("XSections",xsectionObject.get("XSections"));
                                                }
                                                //有效目标
                                                if(aircraftElement.element("CWeaponTargets") != null){
                                                    String weaponTargets = xmlToJson.nodeToString(aircraftElement.element("CWeaponTargets"));
                                                    JSONObject weaponTargetsObject = xmlToJson.convert(weaponTargets);
                                                    map2.put("CWeaponTargets",weaponTargetsObject.get("CWeaponTargets"));
                                                }
                                                //属性
                                                if(aircraftElement.element("AirPropertyCodes") != null){
                                                    String airPropertyCodes = xmlToJson.nodeToString(aircraftElement.element("AirPropertyCodes"));
                                                    JSONObject airPropertyCodesObject = xmlToJson.convert(airPropertyCodes);
                                                    if(airPropertyCodesObject.get("AirPropertyCodes") != ""){
                                                        Object codeId = JSONUtil.parseObj(airPropertyCodesObject.get("AirPropertyCodes")).get("CodeId");
                                                        Map codeMap = new HashMap();
                                                        List codeList = new ArrayList();
                                                        if (codeId instanceof Integer) {
                                                            codeList.add(codeId);
                                                            codeMap.put("CodeId", codeList);
                                                        } else if (codeId instanceof JSONArray) {
                                                            JSONArray jArray = JSONUtil.parseArray(codeId);
                                                            for (int o = 0; o < jArray.size(); o++) {
                                                                codeList.add(jArray.get(o));
                                                            }
                                                            codeMap.put("CodeId", codeList);
                                                        }
                                                        map2.put("AirPropertyCodes", codeMap);
                                                    }
                                                }
                                                //航空设施
                                                if(aircraftElement.element("AirFacilities") != null){
                                                    String airFacility = xmlToJson.nodeToString(aircraftElement.element("AirFacilities"));
                                                    JSONObject airFacilityObject = xmlToJson.convert(airFacility);
                                                    map2.put("AirFacilities",airFacilityObject.get("AirFacilities"));
                                                }
                                                //父节点
                                                if(aircraftElement.element("ParentGroup") != null){
                                                    scenarioActiveUnits.setParentId(aircraftElement.elementText("ParentGroup"));
                                                }
                                                //父节点
                                                if(aircraftElement.element("AirOps") != null){
                                                    Element airOpsElement = aircraftElement.element("AirOps");
                                                    if(airOpsElement.elementText("CHU") != null){
                                                        scenarioActiveUnits.setParentId(airOpsElement.elementText("CHU"));
                                                    }
                                                }
                                                map2.put("ID",activeUnitGUID);
                                                map2.put("DBGUID",aircraftElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitEntityCompoennts(JSONUtil.parseObj(map2,false).toString());
                                                scenarioActiveUnits.setType("Aircraft");

                                                //删除组件节点和基本信息节点
                                                aircraftElement.remove(aircraftElement.element("AirPerformance"));
                                                aircraftElement.remove(aircraftElement.element("Sensors"));
                                                aircraftElement.remove(aircraftElement.element("Propulsion"));
                                                aircraftElement.remove(aircraftElement.element("Comms"));
                                                aircraftElement.remove(aircraftElement.element("Fuel"));
                                                aircraftElement.remove(aircraftElement.element("Mounts"));
                                                aircraftElement.remove(aircraftElement.element("Loadout"));
                                                aircraftElement.remove(aircraftElement.element("WeaponTargets"));
                                                aircraftElement.remove(aircraftElement.element("AirPropertyCodes"));
                                                aircraftElement.remove(aircraftElement.element("AirFacilities"));
                                                aircraftElement.remove(aircraftElement.element("XSections"));
                                                String aircraft = xmlToJson.nodeToString(aircraftElement);
                                                JSONObject aircraftObject = xmlToJson.convert(aircraft);
                                                map3.put("Aircraft",aircraftObject.get("Aircraft"));
                                                scenarioActiveUnits.setUnitEntityOther(JSONUtil.parseObj(map3,false).toString());

                                                scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                            }
                                        }
                                    }
                                    if (shipList.size() > 0) {
                                        for (Element shipElement : shipList) {
                                            if(activeUnitGUID.equals(shipElement.elementText("ID"))){
                                                Map<String,Object> map2 = new HashMap<>();
                                                Map<String,Object> map3 = new HashMap<>();
                                                String activeUnitsName = shipElement.elementText("Name");
                                                //截取活动单元名称，用于类型查询
                                                if(activeUnitsName.contains("#")){
                                                    scenarioActiveUnits.setActiveUnitsName(activeUnitsName.substring(0,activeUnitsName.indexOf("#")));
                                                }else{
                                                    scenarioActiveUnits.setActiveUnitsName(activeUnitsName);
                                                }
                                                scenarioActiveUnits.setPointLon(shipElement.elementText("Lon"));
                                                scenarioActiveUnits.setPointLat(shipElement.elementText("Lat"));
                                                scenarioActiveUnits.setPointCA(shipElement.elementText("CA"));
                                                scenarioActiveUnits.setGuid(shipElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitId(activeUnitGUID);
                                                scenarioActiveUnits.setType("Ship");
                                                //基础数据信息
                                                if(shipElement.element("ShipPerformance") != null){
                                                    String shipPerformance = xmlToJson.nodeToString(shipElement.element("ShipPerformance"));
                                                    JSONObject shipPerformanceObject = xmlToJson.convert(shipPerformance);
                                                    map2.put("ShipPerformance",shipPerformanceObject.get("ShipPerformance"));
                                                }

                                                //传感器
                                                if(shipElement.element("Sensors") != null){
                                                    String sensors = xmlToJson.nodeToString(shipElement.element("Sensors"));
                                                    JSONObject sensorsObject = xmlToJson.convert(sensors);
                                                    map2.put("Sensors",sensorsObject.get("Sensors"));
                                                }

                                                //挂架
                                                if(shipElement.element("Mounts") != null){
                                                    String mounts = xmlToJson.nodeToString(shipElement.element("Mounts"));
                                                    JSONObject mountsObject = xmlToJson.convert(mounts);
                                                    map2.put("Mounts",mountsObject.get("Mounts"));
                                                }
                                                //弹药库
                                                if(shipElement.element("Magazines") != null){
                                                    String magazines = xmlToJson.nodeToString(shipElement.element("Magazines"));
                                                    JSONObject magazinesObject = xmlToJson.convert(magazines);
                                                    map2.put("Magazines",magazinesObject.get("Magazines"));
                                                }
                                                //信号特征
                                                if(shipElement.element("XSections") != null){
                                                    String xsection = xmlToJson.nodeToString(shipElement.element("XSections"));
                                                    JSONObject xsectionObject = xmlToJson.convert(xsection);
                                                    map2.put("XSections",xsectionObject.get("XSections"));
                                                }
                                                //推进器
                                                if(shipElement.element("Propulsion") != null){
                                                    String propulsion = xmlToJson.nodeToString(shipElement.element("Propulsion"));
                                                    JSONObject propulsionObject = xmlToJson.convert(propulsion);
                                                    map2.put("Propulsion",propulsionObject.get("Propulsion"));
                                                }
                                                //航空设施
                                                if(shipElement.element("AirFacilities") != null){
                                                    String airFacility = xmlToJson.nodeToString(shipElement.element("AirFacilities"));
                                                    JSONObject airFacilityObject = xmlToJson.convert(airFacility);
                                                    map2.put("AirFacilities",airFacilityObject.get("AirFacilities"));
                                                }
                                                //通信数据链
                                                if(shipElement.element("Comms") != null){
                                                    String comms = xmlToJson.nodeToString(shipElement.element("Comms"));
                                                    JSONObject commsObject = xmlToJson.convert(comms);
                                                    map2.put("Comms",commsObject.get("Comms"));
                                                }
                                                //停靠设施
                                                if(shipElement.element("DockFacilities") != null){
                                                    String dockFacilities = xmlToJson.nodeToString(shipElement.element("DockFacilities"));
                                                    JSONObject dockFacilitiesObject = xmlToJson.convert(dockFacilities);
                                                    map2.put("DockFacilities",dockFacilitiesObject.get("DockFacilities"));
                                                }
                                                //燃油
                                                if(shipElement.element("Fuel") != null){
                                                    String fuel = xmlToJson.nodeToString(shipElement.element("Fuel"));
                                                    JSONObject fuelObject = xmlToJson.convert(fuel);
                                                    map2.put("Fuel",fuelObject.get("Fuel"));
                                                }
                                                //属性
                                                if(shipElement.element("ShipPropertyCodes") != null){
                                                    String shipPropertyCodes = xmlToJson.nodeToString(shipElement.element("ShipPropertyCodes"));
                                                    JSONObject shipPropertyCodesObject = xmlToJson.convert(shipPropertyCodes);
                                                    if(shipPropertyCodesObject.get("ShipPropertyCodes") != ""){
                                                        Object codeId = JSONUtil.parseObj(shipPropertyCodesObject.get("ShipPropertyCodes")).get("CodeId");
                                                        Map codeMap = new HashMap();
                                                        List codeList = new ArrayList();
                                                        if (codeId instanceof Integer) {
                                                            codeList.add(codeId);
                                                            codeMap.put("CodeId", codeList);
                                                        } else if (codeId instanceof JSONArray) {
                                                            JSONArray jArray = JSONUtil.parseArray(codeId);
                                                            for (int o = 0; o < jArray.size(); o++) {
                                                                codeList.add(jArray.get(o));
                                                            }
                                                            codeMap.put("CodeId", codeList);
                                                        }
                                                        map2.put("ShipPropertyCodes", codeMap);
                                                    }
                                                }
                                                //父节点
                                                if(shipElement.element("ActiveUnit_DockingOps") != null){
                                                    Element airOpsElement = shipElement.element("ActiveUnit_DockingOps");
                                                    if(airOpsElement.elementText("CHU") != null){
                                                        scenarioActiveUnits.setParentId(airOpsElement.elementText("CHU"));
                                                    }
                                                }
                                                map2.put("ID",activeUnitGUID);
                                                map2.put("ID",shipElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitEntityCompoennts(JSONUtil.parseObj(map2,false).toString());

                                                //删除组件节点和基本信息节点
                                                shipElement.remove(shipElement.element("ShipPerformance"));
                                                shipElement.remove(shipElement.element("Sensors"));
                                                shipElement.remove(shipElement.element("Mounts"));
                                                shipElement.remove(shipElement.element("Magazines"));
                                                shipElement.remove(shipElement.element("XSections"));
                                                shipElement.remove(shipElement.element("Propulsion"));
                                                shipElement.remove(shipElement.element("AirFacilities"));
                                                shipElement.remove(shipElement.element("Comms"));
                                                shipElement.remove(shipElement.element("DockFacilities"));
                                                shipElement.remove(shipElement.element("Fuel"));
                                                shipElement.remove(shipElement.element("ShipPropertyCodes"));

                                                String ship = xmlToJson.nodeToString(shipElement);
                                                JSONObject shipObject = xmlToJson.convert(ship);
                                                map3.put("Ship",shipObject.get("Ship"));
                                                scenarioActiveUnits.setUnitEntityOther(JSONUtil.parseObj(map3,false).toString());

                                                scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                            }
                                        }
                                    }
                                    if (SubmarineList.size() > 0) {
                                        for (Element submarineElement : SubmarineList) {
                                            if(activeUnitGUID.equals(submarineElement.elementText("ID"))){
                                                Map<String,Object> map2 = new HashMap<>();
                                                Map<String,Object> map3 = new HashMap<>();
                                                String activeUnitsName = submarineElement.elementText("Name");
                                                //截取活动单元名称，用于类型查询
                                                if(activeUnitsName.contains("#")){
                                                    scenarioActiveUnits.setActiveUnitsName(activeUnitsName.substring(0,activeUnitsName.indexOf("#")));
                                                }else{
                                                    scenarioActiveUnits.setActiveUnitsName(activeUnitsName);
                                                }
                                                scenarioActiveUnits.setPointLon(submarineElement.elementText("Lon"));
                                                scenarioActiveUnits.setPointLat(submarineElement.elementText("Lat"));
                                                scenarioActiveUnits.setPointCA(submarineElement.elementText("CA"));
                                                scenarioActiveUnits.setGuid(submarineElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitId(activeUnitGUID);
                                                scenarioActiveUnits.setType("Submarine");
                                                //基础数据信息
                                                if(submarineElement.element("SubmarinePerformance") != null){
                                                    String submarinePerformance = xmlToJson.nodeToString(submarineElement.element("SubmarinePerformance"));
                                                    JSONObject submarinePerformanceObject = xmlToJson.convert(submarinePerformance);
                                                    map2.put("SubmarinePerformance",submarinePerformanceObject.get("SubmarinePerformance"));
                                                }
                                                //传感器
                                                if(submarineElement.element("Sensors") != null){
                                                    String sensors = xmlToJson.nodeToString(submarineElement.element("Sensors"));
                                                    JSONObject sensorsObject = xmlToJson.convert(sensors);
                                                    map2.put("Sensors",sensorsObject.get("Sensors"));
                                                }

                                                //挂架
                                                if(submarineElement.element("Mounts") != null){
                                                    String mounts = xmlToJson.nodeToString(submarineElement.element("Mounts"));
                                                    JSONObject mountsObject = xmlToJson.convert(mounts);
                                                    map2.put("Mounts",mountsObject.get("Mounts"));
                                                }
                                                //弹药库
                                                if(submarineElement.element("Magazines") != null){
                                                    String magazines = xmlToJson.nodeToString(submarineElement.element("Magazines"));
                                                    JSONObject magazinesObject = xmlToJson.convert(magazines);
                                                    map2.put("Magazines",magazinesObject.get("Magazines"));
                                                }
                                                //信号特征
                                                if(submarineElement.element("XSections") != null){
                                                    String xsection = xmlToJson.nodeToString(submarineElement.element("XSections"));
                                                    JSONObject xsectionObject = xmlToJson.convert(xsection);
                                                    map2.put("XSections",xsectionObject.get("XSections"));
                                                }
                                                //推进器
                                                if(submarineElement.element("Propulsion") != null){
                                                    String propulsion = xmlToJson.nodeToString(submarineElement.element("Propulsion"));
                                                    JSONObject propulsionObject = xmlToJson.convert(propulsion);
                                                    map2.put("Propulsion",propulsionObject.get("Propulsion"));
                                                }
                                                //航空设施
                                                if(submarineElement.element("AirFacilities") != null){
                                                    String airFacility = xmlToJson.nodeToString(submarineElement.element("AirFacilities"));
                                                    JSONObject airFacilityObject = xmlToJson.convert(airFacility);
                                                    map2.put("AirFacilities",airFacilityObject.get("AirFacilities"));
                                                }
                                                //通信数据链
                                                if(submarineElement.element("Comms") != null){
                                                    String comms = xmlToJson.nodeToString(submarineElement.element("Comms"));
                                                    JSONObject commsObject = xmlToJson.convert(comms);
                                                    map2.put("Comms",commsObject.get("Comms"));
                                                }
                                                //停靠设施
                                                if(submarineElement.element("DockFacilities") != null){
                                                    String dockFacilities = xmlToJson.nodeToString(submarineElement.element("DockFacilities"));
                                                    JSONObject dockFacilitiesObject = xmlToJson.convert(dockFacilities);
                                                    map2.put("DockFacilities",dockFacilitiesObject.get("DockFacilities"));
                                                }
                                                //燃油
                                                if(submarineElement.element("Fuel") != null){
                                                    String fuel = xmlToJson.nodeToString(submarineElement.element("Fuel"));
                                                    JSONObject fuelObject = xmlToJson.convert(fuel);
                                                    map2.put("Fuel",fuelObject.get("Fuel"));
                                                }
                                                //属性
                                                if(submarineElement.element("SubmarinePropertyCodes") != null){
                                                    String submarinePropertyCodes = xmlToJson.nodeToString(submarineElement.element("SubmarinePropertyCodes"));
                                                    JSONObject submarinePropertyCodesObject = xmlToJson.convert(submarinePropertyCodes);
                                                    if(submarinePropertyCodesObject.get("SubPropertyCodes") != ""){
                                                        Object codeId = JSONUtil.parseObj(submarinePropertyCodesObject.get("SubPropertyCodes")).get("CodeId");
                                                        Map codeMap = new HashMap();
                                                        List codeList = new ArrayList();
                                                        if (codeId instanceof Integer) {
                                                            codeList.add(codeId);
                                                            codeMap.put("CodeId", codeList);
                                                        } else if (codeId instanceof JSONArray) {
                                                            JSONArray jArray = JSONUtil.parseArray(codeId);
                                                            for (int o = 0; o < jArray.size(); o++) {
                                                                codeList.add(jArray.get(o));
                                                            }
                                                            codeMap.put("CodeId", codeList);
                                                        }
                                                        map2.put("SubPropertyCodes", codeMap);
                                                    }
                                                }
                                                //父节点
                                                if(submarineElement.element("ActiveUnit_DockingOps") != null){
                                                    Element airOpsElement = submarineElement.element("ActiveUnit_DockingOps");
                                                    if(airOpsElement.elementText("CHU") != null){
                                                        scenarioActiveUnits.setParentId(airOpsElement.elementText("CHU"));
                                                    }
                                                }
                                                map2.put("ID",activeUnitGUID);
                                                map2.put("ID",submarineElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitEntityCompoennts(JSONUtil.parseObj(map2,false).toString());

                                                //删除组件节点和基本信息节点
                                                submarineElement.remove(submarineElement.element("SubmarinePerformance"));
                                                submarineElement.remove(submarineElement.element("Sensors"));
                                                submarineElement.remove(submarineElement.element("Mounts"));
                                                submarineElement.remove(submarineElement.element("Magazines"));
                                                submarineElement.remove(submarineElement.element("XSections"));
                                                submarineElement.remove(submarineElement.element("Propulsion"));
                                                submarineElement.remove(submarineElement.element("AirFacilities"));
                                                submarineElement.remove(submarineElement.element("Comms"));
                                                submarineElement.remove(submarineElement.element("DockFacilities"));
                                                submarineElement.remove(submarineElement.element("Fuel"));
                                                submarineElement.remove(submarineElement.element("SubmarinePropertyCodes"));

                                                String submarine = xmlToJson.nodeToString(submarineElement);
                                                JSONObject submarineObject = xmlToJson.convert(submarine);
                                                map3.put("Submarine",submarineObject.get("Submarine"));
                                                scenarioActiveUnits.setUnitEntityOther(JSONUtil.parseObj(map3,false).toString());

                                                scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                            }
                                        }
                                    }
                                    if (FacilityList.size() > 0) {
                                        for (Element facilityElement : FacilityList) {
                                            if(activeUnitGUID.equals(facilityElement.elementText("ID"))){
                                                Map<String,Object> map2 = new HashMap<>();
                                                Map<String,Object> map3 = new HashMap<>();
                                                String activeUnitsName = facilityElement.elementText("Name");
                                                //截取活动单元名称，用于类型查询
                                                if(activeUnitsName.contains("#")){
                                                    scenarioActiveUnits.setActiveUnitsName(activeUnitsName.substring(0,activeUnitsName.indexOf("#")));
                                                }else{
                                                    scenarioActiveUnits.setActiveUnitsName(activeUnitsName);
                                                }
                                                scenarioActiveUnits.setPointLon(facilityElement.elementText("Lon"));
                                                scenarioActiveUnits.setPointLat(facilityElement.elementText("Lat"));
                                                scenarioActiveUnits.setPointCA(facilityElement.elementText("CA"));
                                                scenarioActiveUnits.setGuid(facilityElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitId(activeUnitGUID);
                                                scenarioActiveUnits.setType("Facility");
                                                //基础数据信息
                                                if(facilityElement.element("FacilityPerformance") != null){
                                                    String facilityPerformance = xmlToJson.nodeToString(facilityElement.element("FacilityPerformance"));
                                                    JSONObject facilityPerformanceObject = xmlToJson.convert(facilityPerformance);
                                                    map2.put("FacilityPerformance",facilityPerformanceObject.get("FacilityPerformance"));
                                                }
                                                //传感器
                                                if(facilityElement.element("Sensors") != null){
                                                    String sensors = xmlToJson.nodeToString(facilityElement.element("Sensors"));
                                                    JSONObject sensorsObject = xmlToJson.convert(sensors);
                                                    map2.put("Sensors",sensorsObject.get("Sensors"));
                                                }

                                                //挂架
                                                if(facilityElement.element("Mounts") != null){
                                                    String mounts = xmlToJson.nodeToString(facilityElement.element("Mounts"));
                                                    JSONObject mountsObject = xmlToJson.convert(mounts);
                                                    map2.put("Mounts",mountsObject.get("Mounts"));
                                                }
                                                //弹药库
                                                if(facilityElement.element("Magazines") != null){
                                                    String magazines = xmlToJson.nodeToString(facilityElement.element("Magazines"));
                                                    JSONObject magazinesObject = xmlToJson.convert(magazines);
                                                    map2.put("Magazines",magazinesObject.get("Magazines"));
                                                }
                                                //信号特征
                                                if(facilityElement.element("XSections") != null){
                                                    String xsection = xmlToJson.nodeToString(facilityElement.element("XSections"));
                                                    JSONObject xsectionObject = xmlToJson.convert(xsection);
                                                    map2.put("XSections",xsectionObject.get("XSections"));
                                                }

                                                //航空设施
                                                if(facilityElement.element("AirFacilities") != null){
                                                    String airFacility = xmlToJson.nodeToString(facilityElement.element("AirFacilities"));
                                                    JSONObject airFacilityObject = xmlToJson.convert(airFacility);
                                                    map2.put("AirFacilities",airFacilityObject.get("AirFacilities"));
                                                }
                                                //通信数据链
                                                if(facilityElement.element("Comms") != null){
                                                    String comms = xmlToJson.nodeToString(facilityElement.element("Comms"));
                                                    JSONObject commsObject = xmlToJson.convert(comms);
                                                    map2.put("Comms",commsObject.get("Comms"));
                                                }
                                                //停靠设施
                                                if(facilityElement.element("DockFacilities") != null){
                                                    String dockFacilities = xmlToJson.nodeToString(facilityElement.element("DockFacilities"));
                                                    JSONObject dockFacilitiesObject = xmlToJson.convert(dockFacilities);
                                                    map2.put("DockFacilities",dockFacilitiesObject.get("DockFacilities"));
                                                }
                                                //燃油
                                                if(facilityElement.element("Fuel") != null){
                                                    String fuel = xmlToJson.nodeToString(facilityElement.element("Fuel"));
                                                    JSONObject fuelObject = xmlToJson.convert(fuel);
                                                    map2.put("Fuel",fuelObject.get("Fuel"));
                                                }
                                                //父节点
                                                if(facilityElement.element("ActiveUnit_DockingOps") != null){
                                                    Element airOpsElement =  facilityElement.element("ActiveUnit_DockingOps");
                                                    if(airOpsElement.elementText("CHU") != null){
                                                        scenarioActiveUnits.setParentId(airOpsElement.elementText("CHU"));
                                                    }
                                                }
                                                map2.put("ID",activeUnitGUID);
                                                map2.put("ID",facilityElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitEntityCompoennts(JSONUtil.parseObj(map2,false).toString());


                                                //删除组件节点和基本信息节点
                                                facilityElement.remove(facilityElement.element("FacilityPerformance"));
                                                facilityElement.remove(facilityElement.element("Sensors"));
                                                facilityElement.remove(facilityElement.element("Mounts"));
                                                facilityElement.remove(facilityElement.element("Magazines"));
                                                facilityElement.remove(facilityElement.element("XSections"));
                                                facilityElement.remove(facilityElement.element("AirFacilities"));
                                                facilityElement.remove(facilityElement.element("Comms"));
                                                facilityElement.remove(facilityElement.element("DockFacilities"));
                                                facilityElement.remove(facilityElement.element("Fuel"));

                                                String facility = xmlToJson.nodeToString(facilityElement);
                                                JSONObject facilityObject = xmlToJson.convert(facility);
                                                map3.put("Facility",facilityObject.get("Facility"));
                                                scenarioActiveUnits.setUnitEntityOther(JSONUtil.parseObj(map3,false).toString());

                                                scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                            }
                                        }
                                    }
                                    //编组
                                    if (groupList.size() > 0) {
                                        for (Element groupElement : groupList) {
                                            if(activeUnitGUID.equals(groupElement.elementText("ID"))){
                                                Map<String,Object> map2 = new HashMap<>();
                                                Map<String,Object> map3 = new HashMap<>();
                                                Map<String,Object> doctrineMap = new HashMap<>();
                                                scenarioActiveUnits.setActiveUnitsName(groupElement.elementText("Name"));
                                                scenarioActiveUnits.setPointLon(groupElement.elementText("Lon"));
                                                scenarioActiveUnits.setPointLat(groupElement.elementText("Lat"));
                                                scenarioActiveUnits.setPointCA(groupElement.elementText("CA"));
                                                scenarioActiveUnits.setGuid(groupElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitId(activeUnitGUID);
                                                scenarioActiveUnits.setType("Group");
                                                scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                // 插入数据库
                scenarioDao.insertMissionData(missionList);
            }
        }
        if (x == uploadFileArray.length * 2) {
            return true;
        }else {
            return false;
        }
    }

    /**
     * @description 导出文件
     * @date 20200609
     * @author 王哲禹
     * @param exportFileArray exportFileArray
     */
    @Override
    public File exportFile(List<String> exportFileArray) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        File zipFile = new File("想定资料.zip");
        ZipOutputStream zipOutputStream = null;
        try{
            zipOutputStream = new ZipOutputStream(new FileOutputStream(zipFile));
            List<ScenarioContent> fileContentList = scenarioDao.getScenarioContentByIds(exportFileArray,userId);
            for (ScenarioContent scenarioContent : fileContentList) {
                ZipEntry entry = new ZipEntry(scenarioContent.getScenarioName() + "." + scenarioContent.getFileSuffix());
                BufferedInputStream bufferedInputStream = new BufferedInputStream(
                        IOUtils.toInputStream(scenarioContent.getScenStream(), StandardCharsets.UTF_8.name())
                );
                zipOutputStream.putNextEntry(entry);
                //文件流循环写入ZipOutputStream
                int len;
                byte[] buffer = new byte[1024];
                while ((len = bufferedInputStream.read(buffer)) != -1) {
                    zipOutputStream.write(buffer, 0, len);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        } finally {
            try {
                // 输入流必须关闭，否则zip解压出错
                zipOutputStream.flush();
                zipOutputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return zipFile;
    }

    /**
     * @description 分类添加
     * @date 20200615
     * @author 王哲禹
     * @param typeOption typeOption
     * @param typeName typeName
     */
    @Override
    public boolean classificationAdd(String typeOption, String typeName) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        String tableName = "";
        EnumOptionType[] enumOptionTypeValues = EnumOptionType.values();
        for (EnumOptionType enumOptionType:enumOptionTypeValues) {
            if(enumOptionType.getStatusCode().equals(typeOption)){
                tableName = enumOptionType.getStatusMsg();
            };
        }

        String typeCode = scenarioDao.getTypecode(tableName.toUpperCase(),typeName);
        if (null == typeCode) {
            // 如果数据库中不存在同名的枚举数据，则把信息插入数据库
            int i = scenarioDao.insertScenarioType(tableName.toUpperCase(),typeName,userId);
            if(i > 0){
                return true;
            }
        } else {
            // 否则，提示用户已存在不可插入
            throw new RuntimeException("已存在该类型，不可重复插入");
        }
        return false;
    }

    /**
     * @description 分类编辑
     * @date 20200615
     * @author 王哲禹
     * @param typeOption typeOption
     * @param typeName typeName
     * @param typeCode typeCode
     */
    @Override
    public boolean classificationUpdate(String typeOption, String typeName,String typeCode) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        String tableName = "";
        EnumOptionType[] enumOptionTypeValues = EnumOptionType.values();
        for (EnumOptionType enumOptionType:enumOptionTypeValues) {
            if(enumOptionType.getStatusCode().equals(typeOption)){
                tableName = enumOptionType.getStatusMsg();
            };
        }
        if("wartype".equals(typeOption))
        {
            List <HashMap<String,Object>> mapList =scenarioDao.getWarTypeDataByTypeCode(null,userId);

            for(int i=0;i<mapList.size();i++)
            {
                String label =mapList.get(i).get("label").toString();
                String id=mapList.get(i).get("id").toString();
                if(!id.equals(typeCode)&&label.equals(typeName))
                {
                    throw new RuntimeException("已存在该类型，不可重复");
                }
            }
        }
        if("scenariosource".equals(typeOption))
        {
            List <HashMap<String,Object>> mapList = scenarioDao.getSourceDataByTypeCode(null,userId);

            for(int i=0;i<mapList.size();i++)
            {
                String label =mapList.get(i).get("label").toString();
                String id=mapList.get(i).get("id").toString();
                if(!id.equals(typeCode)&&label.equals(typeName))
                {
                    throw new RuntimeException("已存在该类型，不可重复");
                }
            }
        }

      /*  Map<String ,Object> map= scenarioDao;
        String mapId="";
        if(map!=null)
        {
            mapId=map.get("id").toString();
            if(!mapId.equals(id+""))
            {
                throw new RuntimeException("已存在该类型，不可重复");
            }
        }*/
        int i = scenarioDao.updateScenarioType(tableName.toUpperCase(),typeName,typeCode,userId);
        if(i > 0){
            return true;
        }
        return false;
    }

    /**
     * @description 分类删除
     * @date 20200615
     * @author 王哲禹
     * @param typeOption typeOption
     * @param typeCode typeCode
     */
    @Override
    public boolean classificationDelete(String typeOption, String typeCode) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        String statusType = "";
        String tableName = "";
        EnumOptionType[] enumOptionTypeValues = EnumOptionType.values();
        for (EnumOptionType enumOptionType:enumOptionTypeValues) {
            if(enumOptionType.getStatusCode().equals(typeOption)){
                tableName = enumOptionType.getStatusMsg();
                statusType = enumOptionType.getStatusType();
            };
        }
        int i = scenarioDao.selectIsExistsType(statusType.toUpperCase(), typeCode);
        if(i > 0){
            throw new RuntimeException("此类型有关联信息,不能删除");
        }
        List<String> strings = null;
        if(!StringUtils.isEmpty(typeCode)&&!typeCode.contains(",")){
            strings = new ArrayList<>();
            strings.add(typeCode);
        }
        String[] split = typeCode.split(",");
        strings = Arrays.asList(split);

        int k = scenarioDao.deleteScenarioType(tableName.toUpperCase(), strings,userId);
        if(k > 0){
            return true;
        }
        return false;
    }

    /**
     * @description 读取文件流公共方法
     * @date 20200609
     * @author 王哲禹
     * @param file file
     */
    public String convertStreamToString(MultipartFile file) throws IOException {
        StringBuilder sb ;
        InputStream inputStream = file.getInputStream();
        InputStreamReader streamReader = new InputStreamReader(inputStream, "UTF-8");
        BufferedReader reader = new BufferedReader(streamReader);
        sb = new StringBuilder();

        String line = null;
        try {
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return sb.toString();
    }

    /**
     * @author 邓康欣
     * @date 20201023
     * @description 增加节点
     * @param treeName 新增节点的名称
     * @return 想定类别左侧树新增节点成功与否
     */
    @Override
    public Boolean addTypeNode(String treeName) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        if(scenarioDao.selectTypeNodeByName(treeName,userId)!=null)
        {
            throw new RuntimeException("已存在该类型，不可重复插入");
        }
        Integer insertDo = scenarioDao.insertTypeNode(treeName.toUpperCase(),userId);
        if (insertDo == 1) {
            return true;
        }
        return false;
    }
    /**
     * @author 邓康欣
     * @date 20201023
     * @description 想定类别左侧树修改节点名称
     * @param id 选中的节点编号
     * @param treeName 编辑节点的名称
     * @return 修改节点成功与否
     */
    @Override
    public Boolean editTypeNode(Integer id, String treeName) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        Map<String ,Object> map= scenarioDao.selectTypeNodeByName(treeName,userId);
        String mapId="";
        if(map!=null)
        {
            mapId=map.get("id").toString();
            if(!mapId.equals(id+""))
            {
                throw new RuntimeException("已存在该类型，不可重复");
            }
        }

        Integer editDo = scenarioDao.updateTypeNode(id, treeName,userId);
        if (editDo == 1) {
            return true;
        }
        return false;
    }
    /**
     * @author 邓康欣
     * @date 20201023
     * @description 根据id删除想定类别左侧树节点及其子节点
     * @param id 删除节点的编号
     * @return 删除节点成功与否
     */
    @Override
    public Boolean deleteTypeNode(Integer id) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        Integer count =scenarioDao.getSumScenarioType(userId);
        if(count<=1)
        {
            throw new RuntimeException("至少需有一个想定类型！");
        }
       List< Map<String,Object>> exist = scenarioDao.typeNodeIsUsed(id);
        if (exist!=null&&exist.size()>0) {
            throw new RuntimeException("该想定类型下存在关联的想定，请先删除！");
        } else {
            Integer deleteDo = scenarioDao.deleteTypeNode(id,userId);
            if (deleteDo == 1) {
                return true;
            }
        }
        return false;
    }

    /**
     * 获取活动单元及作战编成数据(图片)
     *@author 徐佩
     *@date 2022/12/21 20:10
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public List<ScenarioActiveUnits> queryActiveUntis(ScenarioActiveUnits ScenarioActiveUnits) {
        List<ScenarioActiveUnits> list = scenarioActiveUnitsDao.selectByKey(ScenarioActiveUnits);

        if(!list.isEmpty()){
            for (ScenarioActiveUnits scenarioActiveUnits:list) {
                //查询单元军标id
                String guid = scenarioActiveUnits.getGuid();
                String type = scenarioActiveUnits.getType();
                if(type.equals("Aircraft")){
                    Dataaircraft dataaircraft = dataaircraftMapper.selectByPrimaryKey(guid);
                    Map<String, Object> scenarioActiveUnitMap = JSONUtil.parseObj(scenarioActiveUnits.getUnitEntityOther());
                    JSONObject JSONObject1 = (cn.hutool.json.JSONObject) scenarioActiveUnitMap.get("Aircraft");
                    JSONObject JSONObject2 = (cn.hutool.json.JSONObject)JSONObject1.get("AirOps");
                    if(JSONObject2.get("CHU") != null){
                        //隐藏
                        scenarioActiveUnits.setShow(1);
                    }else{
                        //显示
                        scenarioActiveUnits.setShow(0);
                    }
                    if(dataaircraft.getIcontype() == null){
                        scenarioActiveUnits.setIconType("101180001");
                        if(active.equals("dm")){
                            ImageDO imageDO = getBasicDataDao.getIconImageByIcontype1("101180001");
                            scenarioActiveUnits.setIconimage(imageDO.getImage());
                        }else {
                            scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype("101180001"));
                        }
                    }else{
                        //默认军标
                        if(dataaircraft.getIcontype().toString().equals("null")){
                            scenarioActiveUnits.setIconType("101180001");
                            if(active.equals("dm")){
                                ImageDO imageDO = getBasicDataDao.getIconImageByIcontype1("101180001");
                                scenarioActiveUnits.setIconimage(imageDO.getImage());
                            }else {
                                scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype("101180001"));
                            }
                        }else{
                            scenarioActiveUnits.setIconType(dataaircraft.getIcontype());
                            if(active.equals("dm")){
                                ImageDO imageDO = getBasicDataDao.getIconImageByIcontype1(dataaircraft.getIcontype());
                                if(imageDO == null){
                                    ImageDO imageDO1 = getBasicDataDao.getIconImageByIcontype1("101180001");
                                    scenarioActiveUnits.setIconimage(imageDO1.getImage());
                                }else{
                                    scenarioActiveUnits.setIconimage(imageDO.getImage());
                                }
                            }else {
                                scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype(dataaircraft.getIcontype()));
                            }
                        }
                    }
                }
                if(type.equals("Ship")){
                    Dataship dataship = datashipMapper.selectByPrimaryKey(guid);
                    Map<String, Object> scenarioActiveUnitMap = JSONUtil.parseObj(scenarioActiveUnits.getUnitEntityOther());
                    JSONObject JSONObject1 = (cn.hutool.json.JSONObject) scenarioActiveUnitMap.get("Ship");
                    JSONObject JSONObject2 = (cn.hutool.json.JSONObject)JSONObject1.get("ActiveUnit_DockingOps");
                    if(JSONObject2.get("CHU") != null){
                        //隐藏
                        scenarioActiveUnits.setShow(1);
                    }else{
                        //显示
                        scenarioActiveUnits.setShow(0);
                    }
                    if(dataship.getIcontype() == null){
                        scenarioActiveUnits.setIconType("100860001");
                        scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype("100860001"));
                    }else{
                        //默认军标
                        if(dataship.getIcontype().toString().equals("null")){
                            scenarioActiveUnits.setIconType("100860001");
                            scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype("100860001"));
                        }else{
                            scenarioActiveUnits.setIconType(dataship.getIcontype());
                            if(active.equals("dm")){
                                ImageDO imageDO = getBasicDataDao.getIconImageByIcontype1(dataship.getIcontype());
                                if(imageDO == null){
                                    ImageDO imageDO1 = getBasicDataDao.getIconImageByIcontype1("100860001");
                                    scenarioActiveUnits.setIconimage(imageDO1.getImage());
                                }else{
                                    scenarioActiveUnits.setIconimage(imageDO.getImage());
                                }
                            }else {
                                scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype(dataship.getIcontype()));
                            }
                        }
                    }
                }
                if(type.equals("Submarine") ){
                    Datasubmarine datasubmarine = datasubmarineMapper.selectByPrimaryKey(guid);
                    Map<String, Object> scenarioActiveUnitMap = JSONUtil.parseObj(scenarioActiveUnits.getUnitEntityOther());
                    JSONObject JSONObject1 = (cn.hutool.json.JSONObject) scenarioActiveUnitMap.get("Submarine");
                    JSONObject JSONObject2 = (cn.hutool.json.JSONObject)JSONObject1.get("ActiveUnit_DockingOps");
                    if(JSONObject2.get("CHU") != null){
                        //隐藏
                        scenarioActiveUnits.setShow(1);
                    }else{
                        //显示
                        scenarioActiveUnits.setShow(0);
                    }
                    if(datasubmarine.getIcontype() == null){
                        scenarioActiveUnits.setIconType("100980001");
                        scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype("100980001"));
                    }else{
                        //默认军标
                        if(datasubmarine.getIcontype().toString().equals("null")){
                            scenarioActiveUnits.setIconType("100980001");
                            scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype("100980001"));
                        }else{
                            scenarioActiveUnits.setIconType(datasubmarine.getIcontype());
                            if(active.equals("dm")){
                                ImageDO imageDO = getBasicDataDao.getIconImageByIcontype1(datasubmarine.getIcontype());
                                if(imageDO == null){
                                    ImageDO imageDO1 = getBasicDataDao.getIconImageByIcontype1("100980001");
                                    scenarioActiveUnits.setIconimage(imageDO1.getImage());
                                }else{
                                    scenarioActiveUnits.setIconimage(imageDO.getImage());
                                }
                            }else {
                                scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype(datasubmarine.getIcontype()));
                            }
                        }
                    }
                }
                if(type.equals("Facility")){
                    Datafacility datafacility = datafacilityMapper.selectByPrimaryKey(guid);
                    Map<String, Object> scenarioActiveUnitMap = JSONUtil.parseObj(scenarioActiveUnits.getUnitEntityOther());
                    JSONObject JSONObject1 = (cn.hutool.json.JSONObject) scenarioActiveUnitMap.get("Facility");
                    JSONObject JSONObject2 = (cn.hutool.json.JSONObject)JSONObject1.get("ActiveUnit_DockingOps");
                    if(JSONObject2.get("CHU") != null){
                        //隐藏
                        scenarioActiveUnits.setShow(1);
                    }else{
                        //显示
                        scenarioActiveUnits.setShow(0);
                    }
                    if(datafacility.getIcontype() == null){
                        scenarioActiveUnits.setIconType("110610001");
                        scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype("110610001"));
                    }else{
                        //默认军标
                        if(datafacility.getIcontype().toString().equals("null")){
                            scenarioActiveUnits.setIconType("110610001");
                            scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype("110610001"));
                        }else{
                            scenarioActiveUnits.setIconType(datafacility.getIcontype());
                            if(active.equals("dm")){
                                ImageDO imageDO = getBasicDataDao.getIconImageByIcontype1(datafacility.getIcontype());
                                if(imageDO == null){
                                    ImageDO imageDO1 = getBasicDataDao.getIconImageByIcontype1("110610001");
                                    scenarioActiveUnits.setIconimage(imageDO1.getImage());
                                }else{
                                    scenarioActiveUnits.setIconimage(imageDO.getImage());
                                }
                            }else {
                                scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype(datafacility.getIcontype()));
                            }
                        }
                    }
                }
                if(type.equals("Satellite")){
                    Datasatellite datasatellite = datasatelliteMapper.selectByPrimaryKey(guid);
//                    Map<String, Object> scenarioActiveUnitMap = JSONUtil.parseObj(scenarioActiveUnits.getUnitEntityOther());
//                    JSONObject JSONObject1 = (cn.hutool.json.JSONObject) scenarioActiveUnitMap.get("Satellite");
//                    JSONObject JSONObject2 = (cn.hutool.json.JSONObject)JSONObject1.get("ActiveUnit_DockingOps");
//                    if(JSONObject2.get("CHU") != null){
//                        //隐藏
//                        scenarioActiveUnits.setShow(1);
//                    }else{
//                        //显示
//                        scenarioActiveUnits.setShow(0);
//                    }
                    //显示
                    scenarioActiveUnits.setShow(0);
                    if(datasatellite.getIcontype() == null){
                        scenarioActiveUnits.setIconType("102120001");
                        scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype("102120001"));
                    }else{
                        //默认军标
                        if(datasatellite.getIcontype().toString().equals("null")){
                            scenarioActiveUnits.setIconType("102120001");
                            scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype("102120001"));
                        }else{
                            scenarioActiveUnits.setIconType(datasatellite.getIcontype());
                            if(active.equals("dm")){
                                ImageDO imageDO = getBasicDataDao.getIconImageByIcontype1(datasatellite.getIcontype());
                                if(imageDO == null){
                                    ImageDO imageDO1 = getBasicDataDao.getIconImageByIcontype1("102120001");
                                    scenarioActiveUnits.setIconimage(imageDO1.getImage());
                                }else{
                                    scenarioActiveUnits.setIconimage(imageDO.getImage());
                                }
                            }else {
                                scenarioActiveUnits.setIconimage(getBasicDataDao.getIconImageByIcontype(datasatellite.getIcontype()));
                            }
                        }
                    }
                }
            }
        }
        return list;
    }

    /**
      * 校验是否是日期格式
      *@author xupei
      *@date 2024/3/26 12:11
      *@param
      *@return boolean
    */
    private boolean isValid(String date){
        final String DATE_PATTERN = "yyyy-MM-dd HH:mm:ss";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_PATTERN);
        try{
            LocalDate.parse(date,formatter);
            return true;
        }catch (DateTimeException e){
            return false;
        }
    }



    public void setActive(String active) {
        this.active = active;
    }

    public String getActive() {
        return active;
    }
}