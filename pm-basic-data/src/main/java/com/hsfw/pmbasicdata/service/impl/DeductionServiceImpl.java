package com.hsfw.pmbasicdata.service.impl;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonArray;
import com.hsfw.dbmodule.dao.DeployDataDao;
import com.hsfw.dbmodule.dao.ScenarioActiveUnitsDao;
import com.hsfw.dbmodule.dao.ScenarioDao;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dao.base.component.*;
import com.hsfw.dbmodule.dao.base.entity.*;
import com.hsfw.dbmodule.dao.base.linetable.aircraft.*;
import com.hsfw.dbmodule.dao.base.linetable.facility.*;
import com.hsfw.dbmodule.dao.base.linetable.loadout.DataloadoutweaponsMapper;
import com.hsfw.dbmodule.dao.base.linetable.mount.DatamountcommsMapper;
import com.hsfw.dbmodule.dao.base.linetable.mount.DatamountmagazineweaponsMapper;
import com.hsfw.dbmodule.dao.base.linetable.mount.DatamountsensorsMapper;
import com.hsfw.dbmodule.dao.base.linetable.mount.DatamountweaponsMapper;
import com.hsfw.dbmodule.dao.base.linetable.satellite.DatasatellitecommsMapper;
import com.hsfw.dbmodule.dao.base.linetable.satellite.DatasatellitesensorsMapper;
import com.hsfw.dbmodule.dao.base.linetable.ship.*;
import com.hsfw.dbmodule.dao.base.linetable.submarine.*;
import com.hsfw.dbmodule.dao.deploy.DbHostedrecordsMapper;
import com.hsfw.dbmodule.dao.deploy.DeployfileMapper;
import com.hsfw.dbmodule.entity.ScenarioContent;
import com.hsfw.dbmodule.entity.ScenarioMission;
import com.hsfw.dbmodule.entity.ScenarioSearchParam;
import com.hsfw.dbmodule.entity.base.ScenarioActiveUnits;
import com.hsfw.dbmodule.entity.base.component.*;
import com.hsfw.dbmodule.entity.base.entitymodel.*;
import com.hsfw.dbmodule.entity.base.linetable.aircraft.*;
import com.hsfw.dbmodule.entity.base.linetable.facility.*;
import com.hsfw.dbmodule.entity.base.linetable.loadout.Dataloadoutweapons;
import com.hsfw.dbmodule.entity.base.linetable.mount.Datamountcomms;
import com.hsfw.dbmodule.entity.base.linetable.mount.Datamountmagazineweapons;
import com.hsfw.dbmodule.entity.base.linetable.mount.Datamountsensors;
import com.hsfw.dbmodule.entity.base.linetable.mount.Datamountweapons;
import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitecomms;
import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitesensors;
import com.hsfw.dbmodule.entity.base.linetable.ship.*;
import com.hsfw.dbmodule.entity.base.linetable.submarine.*;
import com.hsfw.dbmodule.entity.deploy.DbHostedrecords;
import com.hsfw.dbmodule.entity.deploy.Deployfile;
import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.Postures;
import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.SideUnitView;
import com.hsfw.dbmodule.entity.efficiencyAnaly.Node;
import com.hsfw.dbmodule.vo.*;
import com.hsfw.dbmodule.vo.Aircraft.*;
import com.hsfw.dbmodule.vo.Aircraft.NavigatorVo;
import com.hsfw.dbmodule.vo.Facility.*;
import com.hsfw.dbmodule.vo.Satellite.ActiveUnit_AIVo;
import com.hsfw.dbmodule.vo.Satellite.ActiveUnit_SensoryVo;
import com.hsfw.dbmodule.vo.Satellite.SatelliteVo;
import com.hsfw.dbmodule.vo.Ship.*;
import com.hsfw.dbmodule.vo.Ship.CICVo;
import com.hsfw.dbmodule.vo.Ship.RudderVo;
import com.hsfw.dbmodule.vo.Submarine.*;
import com.hsfw.pmbasicdata.service.DeductionService;
import com.hsfw.pmbasicdata.utils.*;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.aspectj.runtime.internal.Conversions;
import org.dom4j.Document;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import org.springframework.web.multipart.MultipartFile;
import cn.hutool.core.io.file.FileReader;
import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Pattern;

@Service
public class DeductionServiceImpl implements DeductionService {
    @Autowired
    ScenarioDao scenarioDao;
    @Autowired
    DesUtil desUtil;
    @Autowired
    JsonToXml jsonToXml;
    @Autowired
    XmlToJson xmlToJson;
    @Autowired
    ConcurrentHashMapCacheUtils concurrentHashMapCacheUtils;
    @Autowired
    ScenarioActiveUnitsDao scenarioActiveUnitsDao;
    @Autowired
    TreeUtils treeUtils;
    @Autowired
    DataToObject dataToObject;
    @Autowired
    DeployDataDao deployDataDao;
    @Autowired
    private DeployfileMapper deployfileMapper;
    @Autowired
    private DbHostedrecordsMapper dbHostedrecordsMapper;
    @Autowired
    DataaircraftMapper dataaircraftMapper;
    @Autowired
    DataaircraftsensorsMapper dataaircraftsensorsMapper;
    @Autowired
    DatasensorMapper datasensorMapper;
    @Autowired
    DataaircraftmountsMapper dataaircraftmountsMapper;
    @Autowired
    DatamountMapper datamountMapper;
    @Autowired
    DatamountsensorsMapper datamountsensorsMapper;
    @Autowired
    DatamountweaponsMapper datamountweaponsMapper;
    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    DatamountmagazineweaponsMapper datamountmagazineweaponsMapper;
    @Autowired
    DatamountcommsMapper datamountcommsMapper;
    @Autowired
    DatacommMapper datacommMapper;
    @Autowired
    DataaircraftloadoutsMapper dataaircraftloadoutsMapper;
    @Autowired
    DataloadoutMapper dataloadoutMapper;
    @Autowired
    DataloadoutweaponsMapper dataloadoutweaponsMapper;
    @Autowired
    DataaircraftcommsMapper dataaircraftcommsMapper;
    @Autowired
    DataaircraftsignaturesMapper dataaircraftsignaturesMapper;
    @Autowired
    DataaircraftcodesMapper dataaircraftcodesMapper;
    @Autowired
    DataaircraftpropulsionMapper dataaircraftpropulsionMapper;
    @Autowired
    DataaircraftfuelMapper dataaircraftfuelMapper;
    @Autowired
    DatahostairaircraftfacilitiesMapper datahostairaircraftfacilitiesMapper;
    @Autowired
    DataaircrafttargetsMapper dataaircrafttargetsMapper;
    @Autowired
    DatafacilityMapper datafacilityMapper;
    @Autowired
    DatafacilitysensorsMapper datafacilitysensorsMapper;
    @Autowired
    DatafacilityaircraftfacilitiesMapper datafacilityaircraftfacilitiesMapper;
    @Autowired
    DatafacilitymountsMapper datafacilitymountsMapper;
    @Autowired
    DatafacilitymagazinesMapper datafacilitymagazinesMapper;
    @Autowired
    DatamagazineMapper datamagazineMapper;
    @Autowired
    DatafacilitycommsMapper datafacilitycommsMapper;
    @Autowired
    DatafacilitysignaturesMapper datafacilitysignaturesMapper;
    @Autowired
    DatafacilityfuelMapper datafacilityfuelMapper;
    @Autowired
    DatafacilitydockingfacilitiesMapper datafacilitydockingfacilitiesMapper;
    @Autowired
    DatashipMapper datashipMapper;
    @Autowired
    DatashipsensorsMapper datashipsensorsMapper;
    @Autowired
    DatashipaircraftfacilitiesMapper datashipaircraftfacilitiesMapper;
    @Autowired
    DatashipmountsMapper datashipmountsMapper;
    @Autowired
    DatashipmagazinesMapper datashipmagazinesMapper;
    @Autowired
    DatashipcommsMapper datashipcommsMapper;
    @Autowired
    DatashipsignaturesMapper datashipsignaturesMapper;
    @Autowired
    DatashipcodesMapper datashipcodesMapper;
    @Autowired
    DatashippropulsionMapper datashippropulsionMapper;
    @Autowired
    DatashipfuelMapper datashipfuelMapper;
    @Autowired
    DatashipdockingfacilitiesMapper datashipdockingfacilitiesMapper;
    @Autowired
    DatasubmarineMapper datasubmarineMapper;
    @Autowired
    DatasubmarinesensorsMapper datasubmarinesensorsMapper;
    @Autowired
    DatasubmarineaircraftfacilitiesMapper datasubmarineaircraftfacilitiesMapper;
    @Autowired
    DatasubmarinemountsMapper datasubmarinemountsMapper;
    @Autowired
    DatasubmarinemagazinesMapper datasubmarinemagazinesMapper;
    @Autowired
    DatasubmarinecommsMapper datasubmarinecommsMapper;
    @Autowired
    DatasubmarinesignaturesMapper datasubmarinesignaturesMapper;
    @Autowired
    DatasubmarinecodesMapper datasubmarinecodesMapper;
    @Autowired
    DatasubmarinepropulsionMapper datasubmarinepropulsionMapper;
    @Autowired
    DatasubmarinefuelMapper datasubmarinefuelMapper;
    @Autowired
    DatasubmarinedockingfacilitiesMapper datasubmarinedockingfacilitiesMapper;
    @Autowired
    DatasatelliteMapper datasatelliteMapper;
    @Autowired
    DatasatellitesensorsMapper datasatellitesensorsMapper;
    @Autowired
    DatasatellitecommsMapper datasatellitecommsMapper;

    private static final String ACTIVEUNITS = "ActiveUnits";

    private static ObjectMapper JSONMAPPER = new ObjectMapper();
    /**
      *解析想定数据并用于推演设置
      *@author xupei
      *@date 2023/6/7 10:03
      *@param
      *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    @Override
    public Map<String, Object> analyDeduction(ScenarioSearchParam scenarioSearchParam) {
        Map<String, Object> map = new HashMap<>();
        Integer scenarioId = scenarioSearchParam.getScenarioid();
        List<String> scenarioID = new ArrayList<>();
        scenarioID.add(String.valueOf(scenarioId));
        List<ScenarioContent> fileContentList = scenarioDao.getScenarioContentByIds(scenarioID, "admin");
        try {
            InputStream inputStream = IOUtils.toInputStream(fileContentList.get(0).getScenStream(), StandardCharsets.UTF_8.name());
            String fileSubffix = fileContentList.get(0).getFileSuffix();
            map = this.analyScenarioModule(scenarioId, inputStream,fileSubffix);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return map;
    }
    /**
     * 解析想定模块里想定内容
     *
     * @param
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @author xupei
     * @date 2023/3/16 15:52
     */
    private Map<String, Object> analyScenarioModule(Integer scenarioId, InputStream inputStream,String fileSubffix) {
        Map<String, Object> map = new HashMap<>();
        // 去除html标签的正则表达式
        Pattern htmlPattern = Pattern.compile("<[^>]+>");
        //特殊处理
        String special ="p, li \\{ white-space: pre-wrap; \\}";
        try {
            String fileStr = this.convertInputStreamToString(inputStream);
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

            SimpleDateFormat sp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            //开始时间
            String dateTime = root.element("StartTime").getText();
            Date date = new Date();
            //校验是否是日期格式
            boolean b = this.isValid(dateTime);
            if(b){
                 date = sp.parse(dateTime);
            }else{
                // 2020-11-10 邓康欣 想定开始时间解析,以下都为C#解析逻辑
                Long startTime = Long.valueOf(root.element("StartTime").getText());
                if (startTime > 4611686018427400000L) {
                    startTime -= 4611686018427400000L;
                }
                // 去除后四位的“0”，变成毫秒
                startTime /= 10000;
                // java中用的是unix时间戳，是从1970年开始计算毫秒数，因此减去公元元年到1970年之间的微秒数
                startTime -= 62135596800000L;
                 date = new Date(startTime);
            }

            //想定当前时间
            String time = root.element("Time").getText();
            Date date1 = new Date();
            //校验是否是日期格式
            boolean b1 = this.isValid(time);
            if(b1){
                date1 = sp.parse(dateTime);
            }else{
                //想定当前时间
                Long Time = Long.valueOf(root.element("Time").getText());
                if (Time > 4611686018427400000L) {
                    Time -= 4611686018427400000L;
                }
                // 去除后四位的“0”，变成毫秒
                Time /= 10000;
                // java中用的是unix时间戳，是从1970年开始计算毫秒数，因此减去公元元年到1970年之间的微秒数
                Time -= 62135596800000L;
                 date1 = new Date(Time);
            }


            //想定持续时间
            Long Duration = Long.valueOf(root.element("Duration").getText());
            // c#的逻辑，除以10000得到毫秒数
            Duration /= 10000;
            // 得到分钟
            Duration /= 1000 * 60 ;

            Map<String,Object> scenarioMap = new HashMap<>();
            scenarioMap.put("duration", Duration);
            scenarioMap.put("time", sp.format(date1));
            scenarioMap.put("startTime", sp.format(date));
            scenarioMap.put("title", root.element("Title").getText());
            String scenDescription = root.element("Description").getText();
            scenDescription = htmlPattern.matcher(scenDescription).replaceAll("");
            scenarioMap.put("description", scenDescription.replaceAll("&nbsp;","").replaceAll(special,""));
            scenarioMap.put("meta_ScenSetting", root.element("Meta_ScenSetting").getText());
            scenarioMap.put("meta_Complexity", root.element("Meta_Complexity").getText());
            scenarioMap.put("meta_Difficulty", root.element("Meta_Difficulty").getText());
            if(root.element("UseKTime") != null){
                scenarioMap.put("useKTime", Boolean.valueOf(root.element("UseKTime").getText()));
            }
            if(root.element("KTime") != null){
                scenarioMap.put("kTime", root.element("KTime").getText());
            }


            scenarioMap.put("daylightSavingTime", Boolean.valueOf(root.element("DaylightSavingTime").getText()));
            scenarioMap.put("daylightSavingTime_Start", root.element("DaylightSavingTime_Start").getText());
            scenarioMap.put("daylightSavingTime_End", root.element("DaylightSavingTime_End").getText());
            if(root.element("Realism_DetailedGunFireControl") != null){
                scenarioMap.put("Realism_DetailedGunFireControl", root.element("Realism_DetailedGunFireControl").getText());
            }
            if(root.element("Realism_UnlimitedBaseMags") != null){
                scenarioMap.put("Realism_UnlimitedBaseMags", Boolean.valueOf(root.element("Realism_UnlimitedBaseMags").getText()));
            }
            if(root.element("Realism_CommsJamming") != null){
                scenarioMap.put("Realism_CommsJamming", root.element("Realism_CommsJamming").getText());
            }
            if(root.element("Realism_CommsDisruption") != null){
                scenarioMap.put("Realism_CommsDisruption", root.element("Realism_CommsDisruption").getText());
            }
            if(root.element("Realism_AircraftDamage") != null){
                scenarioMap.put("Realism_AircraftDamage", root.element("Realism_AircraftDamage").getText());
            }
            if(root.element("Realism_BallisticMissile") != null){
                scenarioMap.put("Realism_BallisticMissile", Boolean.valueOf(root.element("Realism_BallisticMissile").getText()));
            }
            if(root.element("SimPlexNetWork") != null){
                scenarioMap.put("SimPlexNetWork", root.element("SimPlexNetWork").getText());
            }
            if(root.element("UnderWaterNetWork") != null){
                scenarioMap.put("UnderWaterNetWork", root.element("UnderWaterNetWork").getText());
            }
            if(root.element("CECNetWork") != null){
                scenarioMap.put("CECNetWork", root.element("CECNetWork").getText());
            }

            // 想定推演方
            List<Element> sideList = root.element("Sides").elements("Side");
            List<Map<String, Object>> sides = new ArrayList<>();
            //作战兵力编成
            List<ScenarioActiveUnits> scenarioActiveUnitsList = new ArrayList<>();
            //实体信息
            List<Map<String, Object>> entityList = new ArrayList<>();
            //任务条令
            List<Map<String, Object>> missionList = new ArrayList<>();
            for (Element eachElement : sideList) {
                Map<String, Object> map1 = new HashMap<>();
                map1.put("id", eachElement.element("ID").getText());
                map1.put("name", eachElement.element("Name").getText());
                //认知水平
                map1.put("AwarenessLevel", eachElement.element("AwarenessLevel").getText());
                //集体反应
                map1.put("CollectiveResponsibility", eachElement.element("CollectiveResponsibility").getText());
                //训练水平
                map1.put("Prof", eachElement.element("Prof").getText());
                //只由计算机扮演
                map1.put("IsAIOnly", eachElement.element("IsAIOnly").getText());
                //推演方颜色
                map1.put("Color", eachElement.element("Color").getText());
                //友方颜色
                map1.put("FriendlyColor", eachElement.element("FriendlyColor").getText());
                //中立方颜色
                map1.put("NeutralColor", eachElement.element("NeutralColor").getText());
                //非友方颜色
                map1.put("UnfriendlyColor", eachElement.element("UnfriendlyColor").getText());
                //敌对方颜色
                map1.put("HostileColor", eachElement.element("HostileColor").getText());
                //是否自动跟踪非作战单元
                if(eachElement.element("CATC") != null){
                    map1.put("CATC", eachElement.element("CATC").getText());
                }
                //完胜
                if(eachElement.element("Scoring_Triumph") != null){
                    map1.put("Scoring_Triumph", eachElement.element("Scoring_Triumph").getText());
                }
                //完败
                if(eachElement.element("Scoring_Disaster") != null){
                    map1.put("Scoring_Disaster", eachElement.element("Scoring_Disaster").getText());
                }
                //任务简报
                if(eachElement.element("Briefing") != null){
                    String briefing = eachElement.element("Briefing").getText();
                    briefing = htmlPattern.matcher(briefing).replaceAll("");
                    map1.put("Briefing", briefing.replaceAll("&nbsp;","").replaceAll(special,""));
                }else{
                    map1.put("Briefing", "");
                }
                //对立关系
                Element posturesElement = eachElement.element("Postures");
                if(posturesElement != null){
                    Iterator<Element> it = posturesElement.elementIterator();
                    List<Postures> posturesList = new ArrayList<>();
                    if (it.hasNext()) {
                        Element el = it.next();
                        Postures postures1 = new Postures();
                        //推演方id
                        String uuid = el.getQName().getName().substring(el.getQName().getName().indexOf("_")+1);
                        for (Element eachElement1 : sideList) {
                            if(eachElement1.element("ID").getText().equals(uuid)){
                                postures1.setId(uuid);
                                postures1.setName(eachElement1.element("Name").getText());
                                postures1.setPosture(Integer.valueOf(el.getText().toString()));
                                posturesList.add(postures1);
                            }
                        }
                    }
                    map1.put("postures", posturesList);
                }

                // 获取作战编成
                Element ORBATElement = eachElement.element("ORBAT");
                if (null != ORBATElement) {
                    List<Element> ORBATItemList = ORBATElement.elements("ORBATItem");
                    if (ORBATItemList.size() > 0) {
                        for (Element ORBATItem : ORBATItemList) {
                            ScenarioActiveUnits scenarioActiveUnits = new ScenarioActiveUnits();
                            scenarioActiveUnits.setOrbatName(ORBATItem.attribute("Name").getValue());
                            scenarioActiveUnits.setSide(eachElement.elementText("Name"));
                            String activeUnitGUID = ORBATItem.attribute("ActiveUnitGUID").getValue();
                            // 获取活动单元
                            Element ActiveUnitsElement = root.element(ACTIVEUNITS);
                            if (null != ActiveUnitsElement) {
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
                                //卫星
                                List<Element> satelliteList = ActiveUnitsElement.elements("Satellite");

                                if(AircraftList.size() > 0) {
                                    for (Element aircraftElement : AircraftList) {
                                        if (activeUnitGUID.equals(aircraftElement.elementText("ID"))) {
                                            Map<String, Object> map2 = new HashMap<>();
                                            Map<String, Object> map3 = new HashMap<>();
                                            String activeUnitsName = aircraftElement.elementText("Name");
                                            //截取活动单元名称，用于类型查询
                                            if (activeUnitsName.contains("#")) {
                                                scenarioActiveUnits.setActiveUnitsName(activeUnitsName.substring(0, activeUnitsName.indexOf("#")));
                                            } else {
                                                scenarioActiveUnits.setActiveUnitsName(activeUnitsName);
                                            }
                                            scenarioActiveUnits.setPointLon(aircraftElement.elementText("Lon"));
                                            scenarioActiveUnits.setPointLat(aircraftElement.elementText("Lat"));
                                            scenarioActiveUnits.setPointCA(aircraftElement.elementText("CA"));
                                            scenarioActiveUnits.setGuid(aircraftElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitId(activeUnitGUID);
                                            //基础数据信息
                                            if (aircraftElement.element("AirPerformance") != null) {
                                                String airPerformance = xmlToJson.nodeToString(aircraftElement.element("AirPerformance"));
                                                JSONObject airPerformanceObject = xmlToJson.convert(airPerformance);
                                                map2.put("AirPerformance", airPerformanceObject.get("AirPerformance"));
                                            }

                                            //传感器
                                            if (aircraftElement.element("Sensors") != null) {
                                                String sensors = xmlToJson.nodeToString(aircraftElement.element("Sensors"));
                                                JSONObject sensorsObject = xmlToJson.convert(sensors);
                                                map2.put("Sensors", sensorsObject.get("Sensors"));
                                            }
                                            //推进器
                                            if (aircraftElement.element("Propulsion") != null) {
                                                String propulsion = xmlToJson.nodeToString(aircraftElement.element("Propulsion"));
                                                JSONObject propulsionObject = xmlToJson.convert(propulsion);
                                                map2.put("Propulsion", propulsionObject.get("Propulsion"));
                                            }
                                            //通信数据链
                                            if (aircraftElement.element("Comms") != null) {
                                                String comms = xmlToJson.nodeToString(aircraftElement.element("Comms"));
                                                JSONObject commsObject = xmlToJson.convert(comms);
                                                map2.put("Comms", commsObject.get("Comms"));
                                            }
                                            //燃油
                                            if (aircraftElement.element("Fuel") != null) {
                                                String fuel = xmlToJson.nodeToString(aircraftElement.element("Fuel"));
                                                JSONObject fuelObject = xmlToJson.convert(fuel);
                                                map2.put("Fuel", fuelObject.get("Fuel"));
                                            }
                                            //挂架
                                            if (aircraftElement.element("Mounts") != null) {
                                                String mounts = xmlToJson.nodeToString(aircraftElement.element("Mounts"));
                                                JSONObject mountsObject = xmlToJson.convert(mounts);
                                                map2.put("Mounts", mountsObject.get("Mounts"));
                                            }
                                            //挂载方案
                                            if (aircraftElement.element("Loadout") != null) {
                                                String loadout = xmlToJson.nodeToString(aircraftElement.element("Loadout"));
                                                JSONObject loadoutObject = xmlToJson.convert(loadout);
                                                map2.put("Loadout", loadoutObject.get("Loadout"));
                                            }
                                            //信号特征
                                            if (aircraftElement.element("XSections") != null) {
                                                String xsection = xmlToJson.nodeToString(aircraftElement.element("XSections"));
                                                JSONObject xsectionObject = xmlToJson.convert(xsection);
                                                map2.put("XSections", xsectionObject.get("XSections"));
                                            }
                                            //有效目标
                                            if (aircraftElement.element("CWeaponTargets") != null) {
                                                String weaponTargets = xmlToJson.nodeToString(aircraftElement.element("CWeaponTargets"));
                                                JSONObject weaponTargetsObject = xmlToJson.convert(weaponTargets);
                                                map2.put("CWeaponTargets", weaponTargetsObject.get("CWeaponTargets"));
                                            }
                                            //属性
                                            if (aircraftElement.element("AirPropertyCodes") != null) {
                                                String airPropertyCodes = xmlToJson.nodeToString(aircraftElement.element("AirPropertyCodes"));
                                                JSONObject airPropertyCodesObject = xmlToJson.convert(airPropertyCodes);
                                                map2.put("AirPropertyCodes", airPropertyCodesObject.get("AirPropertyCodes"));
                                            }
                                            //航空设施
                                            if (aircraftElement.element("AirFacilities") != null) {
                                                String airFacility = xmlToJson.nodeToString(aircraftElement.element("AirFacilities"));
                                                JSONObject airFacilityObject = xmlToJson.convert(airFacility);
                                                map2.put("AirFacilities", airFacilityObject.get("AirFacilities"));
                                            }
                                            //条令
                                            if (aircraftElement.element("Doctrine") != null) {
                                                String airDoctrine = xmlToJson.nodeToString(aircraftElement.element("Doctrine"));
                                                JSONObject airDoctrineObject = xmlToJson.convert(airDoctrine);
                                                scenarioActiveUnits.setDoctrine(airDoctrineObject.get("Doctrine").toString());
                                            }
                                            //父节点
                                            if (aircraftElement.element("ParentGroup") != null) {
                                                scenarioActiveUnits.setParentId(aircraftElement.elementText("ParentGroup"));
                                            }
                                            //父节点
                                            if (aircraftElement.element("AirOps") != null) {
                                                Element airOpsElement = aircraftElement.element("AirOps");
                                                if (airOpsElement.elementText("CHU") != null) {
                                                    scenarioActiveUnits.setParentId(airOpsElement.elementText("CHU"));
                                                }
                                            }
                                            //货物
                                            if (aircraftElement.element("OnboardCargo") != null) {
                                                String onboardCargo = xmlToJson.nodeToString(aircraftElement.element("OnboardCargo"));
                                                JSONObject onboardCargoObject = xmlToJson.convert(onboardCargo);
                                                map1.put("OnboardCargo", onboardCargoObject.get("OnboardCargo"));
                                            }
                                            map2.put("ID", activeUnitGUID);
                                            map2.put("DBGUID", aircraftElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitEntityCompoennts(JSONUtil.parseObj(map2, false).toString());
                                            scenarioActiveUnits.setType("Aircraft");

                                            entityList.add(map2);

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
                                            map3.put("Aircraft", aircraftObject.get("Aircraft"));
                                            scenarioActiveUnits.setUnitEntityOther(JSONUtil.parseObj(map3, false).toString());

                                            scenarioActiveUnitsList.add(scenarioActiveUnits);
                                        }
                                    }
                                }
                                if(shipList.size() > 0) {
                                    for (Element shipElement : shipList) {
                                        if (activeUnitGUID.equals(shipElement.elementText("ID"))) {
                                            Map<String, Object> map2 = new HashMap<>();
                                            Map<String, Object> map3 = new HashMap<>();
                                            String activeUnitsName = shipElement.elementText("Name");
                                            //截取活动单元名称，用于类型查询
                                            if (activeUnitsName.contains("#")) {
                                                scenarioActiveUnits.setActiveUnitsName(activeUnitsName.substring(0, activeUnitsName.indexOf("#")));
                                            } else {
                                                scenarioActiveUnits.setActiveUnitsName(activeUnitsName);
                                            }
                                            scenarioActiveUnits.setPointLon(shipElement.elementText("Lon"));
                                            scenarioActiveUnits.setPointLat(shipElement.elementText("Lat"));
                                            scenarioActiveUnits.setPointCA(shipElement.elementText("CA"));
                                            scenarioActiveUnits.setGuid(shipElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitId(activeUnitGUID);
                                            scenarioActiveUnits.setType("Ship");
                                            //基础数据信息
                                            if (shipElement.element("ShipPerformance") != null) {
                                                String shipPerformance = xmlToJson.nodeToString(shipElement.element("ShipPerformance"));
                                                JSONObject shipPerformanceObject = xmlToJson.convert(shipPerformance);
                                                map2.put("ShipPerformance", shipPerformanceObject.get("ShipPerformance"));
                                            }

                                            //传感器
                                            if (shipElement.element("Sensors") != null) {
                                                String sensors = xmlToJson.nodeToString(shipElement.element("Sensors"));
                                                JSONObject sensorsObject = xmlToJson.convert(sensors);
                                                map2.put("Sensors", sensorsObject.get("Sensors"));
                                            }

                                            //挂架
                                            if (shipElement.element("Mounts") != null) {
                                                String mounts = xmlToJson.nodeToString(shipElement.element("Mounts"));
                                                JSONObject mountsObject = xmlToJson.convert(mounts);
                                                map2.put("Mounts", mountsObject.get("Mounts"));
                                            }
                                            //弹药库
                                            if (shipElement.element("Magazines") != null) {
                                                String magazines = xmlToJson.nodeToString(shipElement.element("Magazines"));
                                                JSONObject magazinesObject = xmlToJson.convert(magazines);
                                                map2.put("Magazines", magazinesObject.get("Magazines"));
                                            }
                                            //信号特征
                                            if (shipElement.element("XSections") != null) {
                                                String xsection = xmlToJson.nodeToString(shipElement.element("XSections"));
                                                JSONObject xsectionObject = xmlToJson.convert(xsection);
                                                map2.put("XSections", xsectionObject.get("XSections"));
                                            }
                                            //推进器
                                            if (shipElement.element("Propulsion") != null) {
                                                String propulsion = xmlToJson.nodeToString(shipElement.element("Propulsion"));
                                                JSONObject propulsionObject = xmlToJson.convert(propulsion);
                                                map2.put("Propulsion", propulsionObject.get("Propulsion"));
                                            }
                                            //航空设施
                                            if (shipElement.element("AirFacilities") != null) {
                                                String airFacility = xmlToJson.nodeToString(shipElement.element("AirFacilities"));
                                                JSONObject airFacilityObject = xmlToJson.convert(airFacility);
                                                map2.put("AirFacilities", airFacilityObject.get("AirFacilities"));
                                            }
                                            //通信数据链
                                            if (shipElement.element("Comms") != null) {
                                                String comms = xmlToJson.nodeToString(shipElement.element("Comms"));
                                                JSONObject commsObject = xmlToJson.convert(comms);
                                                map2.put("Comms", commsObject.get("Comms"));
                                            }
                                            //停靠设施
                                            if (shipElement.element("DockFacilities") != null) {
                                                String dockFacilities = xmlToJson.nodeToString(shipElement.element("DockFacilities"));
                                                JSONObject dockFacilitiesObject = xmlToJson.convert(dockFacilities);
                                                map2.put("DockFacilities", dockFacilitiesObject.get("DockFacilities"));
                                            }
                                            //燃油
                                            if (shipElement.element("Fuel") != null) {
                                                String fuel = xmlToJson.nodeToString(shipElement.element("Fuel"));
                                                JSONObject fuelObject = xmlToJson.convert(fuel);
                                                map2.put("Fuel", fuelObject.get("Fuel"));
                                            }

                                            //属性
                                            if (shipElement.element("ShipPropertyCodes") != null) {
                                                String shipPropertyCodes = xmlToJson.nodeToString(shipElement.element("ShipPropertyCodes"));
                                                JSONObject shipPropertyCodesObject = xmlToJson.convert(shipPropertyCodes);
                                                map2.put("ShipPropertyCodes", shipPropertyCodesObject.get("ShipPropertyCodes"));
                                            }
                                            //条令
                                            if (shipElement.element("Doctrine") != null) {
                                                String shipDoctrine = xmlToJson.nodeToString(shipElement.element("Doctrine"));
                                                JSONObject shipDoctrineObject = xmlToJson.convert(shipDoctrine);
                                                scenarioActiveUnits.setDoctrine(shipDoctrineObject.get("Doctrine").toString());
                                            }
                                            //父节点
                                            if (shipElement.element("ActiveUnit_DockingOps") != null) {
                                                Element airOpsElement = shipElement.element("ActiveUnit_DockingOps");
                                                if (airOpsElement.elementText("CHU") != null) {
                                                    scenarioActiveUnits.setParentId(airOpsElement.elementText("CHU"));
                                                }
                                            }
                                            //货物
                                            if (shipElement.element("OnboardCargo") != null) {
                                                String onboardCargo = xmlToJson.nodeToString(shipElement.element("OnboardCargo"));
                                                JSONObject onboardCargoObject = xmlToJson.convert(onboardCargo);
                                                map1.put("OnboardCargo", onboardCargoObject.get("OnboardCargo"));
                                            }
                                            map2.put("ID", activeUnitGUID);
                                            map2.put("DBGUID", shipElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitEntityCompoennts(JSONUtil.parseObj(map2, false).toString());

                                            entityList.add(map2);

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
                                            map3.put("Ship", shipObject.get("Ship"));
                                            scenarioActiveUnits.setUnitEntityOther(JSONUtil.parseObj(map3, false).toString());
                                            scenarioActiveUnitsList.add(scenarioActiveUnits);
                                        }
                                    }
                                }
                                if(SubmarineList.size() > 0) {
                                    for (Element submarineElement : SubmarineList) {
                                        if (activeUnitGUID.equals(submarineElement.elementText("ID"))) {
                                            Map<String, Object> map2 = new HashMap<>();
                                            Map<String, Object> map3 = new HashMap<>();
                                            String activeUnitsName = submarineElement.elementText("Name");
                                            //截取活动单元名称，用于类型查询
                                            if (activeUnitsName.contains("#")) {
                                                scenarioActiveUnits.setActiveUnitsName(activeUnitsName.substring(0, activeUnitsName.indexOf("#")));
                                            } else {
                                                scenarioActiveUnits.setActiveUnitsName(activeUnitsName);
                                            }
                                            scenarioActiveUnits.setPointLon(submarineElement.elementText("Lon"));
                                            scenarioActiveUnits.setPointLat(submarineElement.elementText("Lat"));
                                            scenarioActiveUnits.setPointCA(submarineElement.elementText("CA"));
                                            scenarioActiveUnits.setGuid(submarineElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitId(activeUnitGUID);
                                            scenarioActiveUnits.setType("Submarine");
                                            //基础数据信息
                                            if (submarineElement.element("SubPerformance") != null) {
                                                String submarinePerformance = xmlToJson.nodeToString(submarineElement.element("SubPerformance"));
                                                JSONObject submarinePerformanceObject = xmlToJson.convert(submarinePerformance);
                                                map2.put("SubPerformance", submarinePerformanceObject.get("SubPerformance"));
                                            }

                                            //传感器
                                            if (submarineElement.element("Sensors") != null) {
                                                String sensors = xmlToJson.nodeToString(submarineElement.element("Sensors"));
                                                JSONObject sensorsObject = xmlToJson.convert(sensors);
                                                map2.put("Sensors", sensorsObject.get("Sensors"));
                                            }

                                            //挂架
                                            if (submarineElement.element("Mounts") != null) {
                                                String mounts = xmlToJson.nodeToString(submarineElement.element("Mounts"));
                                                JSONObject mountsObject = xmlToJson.convert(mounts);
                                                map2.put("Mounts", mountsObject.get("Mounts"));
                                            }
                                            //弹药库
                                            if (submarineElement.element("Magazines") != null) {
                                                String magazines = xmlToJson.nodeToString(submarineElement.element("Magazines"));
                                                JSONObject magazinesObject = xmlToJson.convert(magazines);
                                                map2.put("Magazines", magazinesObject.get("Magazines"));
                                            }
                                            //信号特征
                                            if (submarineElement.element("XSections") != null) {
                                                String xsection = xmlToJson.nodeToString(submarineElement.element("XSections"));
                                                JSONObject xsectionObject = xmlToJson.convert(xsection);
                                                map2.put("XSections", xsectionObject.get("XSections"));
                                            }
                                            //推进器
                                            if (submarineElement.element("Propulsion") != null) {
                                                String propulsion = xmlToJson.nodeToString(submarineElement.element("Propulsion"));
                                                JSONObject propulsionObject = xmlToJson.convert(propulsion);
                                                map2.put("Propulsion", propulsionObject.get("Propulsion"));
                                            }
                                            //航空设施
                                            if (submarineElement.element("AirFacilities") != null) {
                                                String airFacility = xmlToJson.nodeToString(submarineElement.element("AirFacilities"));
                                                JSONObject airFacilityObject = xmlToJson.convert(airFacility);
                                                map2.put("AirFacilities", airFacilityObject.get("AirFacilities"));
                                            }
                                            //通信数据链
                                            if (submarineElement.element("Comms") != null) {
                                                String comms = xmlToJson.nodeToString(submarineElement.element("Comms"));
                                                JSONObject commsObject = xmlToJson.convert(comms);
                                                map2.put("Comms", commsObject.get("Comms"));
                                            }
                                            //停靠设施
                                            if (submarineElement.element("DockFacilities") != null) {
                                                String dockFacilities = xmlToJson.nodeToString(submarineElement.element("DockFacilities"));
                                                JSONObject dockFacilitiesObject = xmlToJson.convert(dockFacilities);
                                                map2.put("DockFacilities", dockFacilitiesObject.get("DockFacilities"));
                                            }
                                            //燃油
                                            if (submarineElement.element("Fuel") != null) {
                                                String fuel = xmlToJson.nodeToString(submarineElement.element("Fuel"));
                                                JSONObject fuelObject = xmlToJson.convert(fuel);
                                                map2.put("Fuel", fuelObject.get("Fuel"));
                                            }
                                            //属性
                                            if (submarineElement.element("SubPropertyCodes") != null) {
                                                String submarinePropertyCodes = xmlToJson.nodeToString(submarineElement.element("SubPropertyCodes"));
                                                JSONObject submarinePropertyCodesObject = xmlToJson.convert(submarinePropertyCodes);
                                                map2.put("SubPropertyCodes", submarinePropertyCodesObject.get("SubPropertyCodes"));
                                            }
                                            //条令
                                            if (submarineElement.element("Doctrine") != null) {
                                                String submarineDoctrine = xmlToJson.nodeToString(submarineElement.element("Doctrine"));
                                                JSONObject submarineDoctrineObject = xmlToJson.convert(submarineDoctrine);
                                                scenarioActiveUnits.setDoctrine(submarineDoctrineObject.get("Doctrine").toString());
                                            }
                                            //父节点
                                            if (submarineElement.element("ActiveUnit_DockingOps") != null) {
                                                Element airOpsElement = submarineElement.element("ActiveUnit_DockingOps");
                                                if (airOpsElement.elementText("CHU") != null) {
                                                    scenarioActiveUnits.setParentId(airOpsElement.elementText("CHU"));
                                                }
                                            }
                                            //货物
                                            if (submarineElement.element("OnboardCargo") != null) {
                                                String onboardCargo = xmlToJson.nodeToString(submarineElement.element("OnboardCargo"));
                                                JSONObject onboardCargoObject = xmlToJson.convert(onboardCargo);
                                                map1.put("OnboardCargo", onboardCargoObject.get("OnboardCargo"));
                                            }
                                            map2.put("ID", activeUnitGUID);
                                            map2.put("DBGUID", submarineElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitEntityCompoennts(JSONUtil.parseObj(map2, false).toString());

                                            entityList.add(map2);

                                            //删除组件节点和基本信息节点
                                            submarineElement.remove(submarineElement.element("SubPerformance"));
                                            submarineElement.remove(submarineElement.element("Sensors"));
                                            submarineElement.remove(submarineElement.element("Mounts"));
                                            submarineElement.remove(submarineElement.element("Magazines"));
                                            submarineElement.remove(submarineElement.element("XSections"));
                                            submarineElement.remove(submarineElement.element("Propulsion"));
                                            submarineElement.remove(submarineElement.element("AirFacilities"));
                                            submarineElement.remove(submarineElement.element("Comms"));
                                            submarineElement.remove(submarineElement.element("DockFacilities"));
                                            submarineElement.remove(submarineElement.element("Fuel"));
                                            submarineElement.remove(submarineElement.element("SubPropertyCodes"));


                                            String submarine = xmlToJson.nodeToString(submarineElement);
                                            JSONObject submarineObject = xmlToJson.convert(submarine);
                                            map3.put("Submarine", submarineObject.get("Submarine"));
                                            scenarioActiveUnits.setUnitEntityOther(JSONUtil.parseObj(map3, false).toString());
                                            scenarioActiveUnitsList.add(scenarioActiveUnits);
                                        }
                                    }
                                }
                                if(FacilityList.size() > 0) {
                                    for (Element facilityElement : FacilityList) {
                                        if (activeUnitGUID.equals(facilityElement.elementText("ID"))) {
                                            Map<String, Object> map2 = new HashMap<>();
                                            Map<String, Object> map3 = new HashMap<>();
                                            String activeUnitsName = facilityElement.elementText("Name");
                                            //截取活动单元名称，用于类型查询
                                            if (activeUnitsName.contains("#")) {
                                                scenarioActiveUnits.setActiveUnitsName(activeUnitsName.substring(0, activeUnitsName.indexOf("#")));
                                            } else {
                                                scenarioActiveUnits.setActiveUnitsName(activeUnitsName);
                                            }
                                            scenarioActiveUnits.setPointLon(facilityElement.elementText("Lon"));
                                            scenarioActiveUnits.setPointLat(facilityElement.elementText("Lat"));
                                            scenarioActiveUnits.setPointCA(facilityElement.elementText("CA"));
                                            scenarioActiveUnits.setGuid(facilityElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitId(activeUnitGUID);
                                            scenarioActiveUnits.setType("Facility");
                                            //基础数据信息
                                            if (facilityElement.element("FacilityPerformance") != null) {
                                                String facilityPerformance = xmlToJson.nodeToString(facilityElement.element("FacilityPerformance"));
                                                JSONObject facilityPerformanceObject = xmlToJson.convert(facilityPerformance);
                                                map2.put("FacilityPerformance", facilityPerformanceObject.get("FacilityPerformance"));
                                            }

                                            //传感器
                                            if (facilityElement.element("Sensors") != null) {
                                                String sensors = xmlToJson.nodeToString(facilityElement.element("Sensors"));
                                                JSONObject sensorsObject = xmlToJson.convert(sensors);
                                                map2.put("Sensors", sensorsObject.get("Sensors"));
                                            }

                                            //挂架
                                            if (facilityElement.element("Mounts") != null) {
                                                String mounts = xmlToJson.nodeToString(facilityElement.element("Mounts"));
                                                JSONObject mountsObject = xmlToJson.convert(mounts);
                                                map2.put("Mounts", mountsObject.get("Mounts"));
                                            }
                                            //弹药库
                                            if (facilityElement.element("Magazines") != null) {
                                                String magazines = xmlToJson.nodeToString(facilityElement.element("Magazines"));
                                                JSONObject magazinesObject = xmlToJson.convert(magazines);
                                                map2.put("Magazines", magazinesObject.get("Magazines"));
                                            }
                                            //信号特征
                                            if (facilityElement.element("XSections") != null) {
                                                String xsection = xmlToJson.nodeToString(facilityElement.element("XSections"));
                                                JSONObject xsectionObject = xmlToJson.convert(xsection);
                                                map2.put("XSections", xsectionObject.get("XSections"));
                                            }

                                            //航空设施
                                            if (facilityElement.element("AirFacilities") != null) {
                                                String airFacility = xmlToJson.nodeToString(facilityElement.element("AirFacilities"));
                                                JSONObject airFacilityObject = xmlToJson.convert(airFacility);
                                                map2.put("AirFacilities", airFacilityObject.get("AirFacilities"));
                                            }
                                            //通信数据链
                                            if (facilityElement.element("Comms") != null) {
                                                String comms = xmlToJson.nodeToString(facilityElement.element("Comms"));
                                                JSONObject commsObject = xmlToJson.convert(comms);
                                                map2.put("Comms", commsObject.get("Comms"));
                                            }
                                            //停靠设施
                                            if (facilityElement.element("DockFacilities") != null) {
                                                String dockFacilities = xmlToJson.nodeToString(facilityElement.element("DockFacilities"));
                                                JSONObject dockFacilitiesObject = xmlToJson.convert(dockFacilities);
                                                map2.put("DockFacilities", dockFacilitiesObject.get("DockFacilities"));
                                            }
                                            //燃油
                                            if (facilityElement.element("Fuel") != null) {
                                                String fuel = xmlToJson.nodeToString(facilityElement.element("Fuel"));
                                                JSONObject fuelObject = xmlToJson.convert(fuel);
                                                map2.put("Fuel", fuelObject.get("Fuel"));
                                            }
                                            //条令
                                            if (facilityElement.element("Doctrine") != null) {
                                                String facilityDoctrine = xmlToJson.nodeToString(facilityElement.element("Doctrine"));
                                                JSONObject facilityDoctrineObject = xmlToJson.convert(facilityDoctrine);
                                                scenarioActiveUnits.setDoctrine(facilityDoctrineObject.get("Doctrine").toString());
                                            }
                                            //父节点
                                            if (facilityElement.element("ActiveUnit_DockingOps") != null) {
                                                Element airOpsElement = facilityElement.element("ActiveUnit_DockingOps");
                                                if (airOpsElement.elementText("CHU") != null) {
                                                    scenarioActiveUnits.setParentId(airOpsElement.elementText("CHU"));
                                                }
                                            }
                                            //父节点
                                            if (facilityElement.element("ActiveUnit_DockingOps") != null) {
                                                Element airOpsElement = facilityElement.element("ActiveUnit_DockingOps");
                                                if (airOpsElement.elementText("CHU") != null) {
                                                    scenarioActiveUnits.setParentId(airOpsElement.elementText("CHU"));
                                                }
                                            }
                                            //货物
                                            if (facilityElement.element("OnboardCargo") != null) {
                                                String onboardCargo = xmlToJson.nodeToString(facilityElement.element("OnboardCargo"));
                                                JSONObject onboardCargoObject = xmlToJson.convert(onboardCargo);
                                                map1.put("OnboardCargo", onboardCargoObject.get("OnboardCargo"));
                                            }
                                            map2.put("ID", activeUnitGUID);
                                            map2.put("DBGUID", facilityElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitEntityCompoennts(JSONUtil.parseObj(map2, false).toString());
                                            entityList.add(map2);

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
                                            map3.put("Facility", facilityObject.get("Facility"));
                                            scenarioActiveUnits.setUnitEntityOther(JSONUtil.parseObj(map3, false).toString());

                                            scenarioActiveUnitsList.add(scenarioActiveUnits);

                                        }
                                    }
                                }
                                //编组
                                if(groupList.size() > 0) {
                                    for (Element groupElement : groupList) {
                                        if (activeUnitGUID.equals(groupElement.elementText("ID"))) {
                                            Map<String, Object> map2 = new HashMap<>();
                                            Map<String, Object> map3 = new HashMap<>();
                                            Map<String, Object> doctrineMap = new HashMap<>();
                                            scenarioActiveUnits.setActiveUnitsName(groupElement.elementText("Name"));
                                            scenarioActiveUnits.setPointLon(groupElement.elementText("Lon"));
                                            scenarioActiveUnits.setPointLat(groupElement.elementText("Lat"));
                                            scenarioActiveUnits.setPointCA(groupElement.elementText("CA"));
                                            scenarioActiveUnits.setGuid(groupElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitId(activeUnitGUID);
                                            scenarioActiveUnits.setType("Group");
                                            scenarioActiveUnitsList.add(scenarioActiveUnits);
//                                            scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                        }
                                    }
                                }
                                if(satelliteList.size() > 0){
                                    for (Element satelliteElement : satelliteList) {
                                        if (activeUnitGUID.equals(satelliteElement.elementText("ID"))) {
                                            Map<String, Object> map2 = new HashMap<>();
                                            Map<String, Object> map3 = new HashMap<>();
                                            String activeUnitsName = satelliteElement.elementText("Name");
                                            //截取活动单元名称，用于类型查询
                                            if (activeUnitsName.contains("#")) {
                                                scenarioActiveUnits.setActiveUnitsName(activeUnitsName.substring(0, activeUnitsName.indexOf("#")));
                                            } else {
                                                scenarioActiveUnits.setActiveUnitsName(activeUnitsName);
                                            }
                                            scenarioActiveUnits.setGuid(satelliteElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitId(activeUnitGUID);
                                            scenarioActiveUnits.setType("Satellite");
                                            //传感器
                                            if (satelliteElement.element("Sensors") != null) {
                                                String sensors = xmlToJson.nodeToString(satelliteElement.element("Sensors"));
                                                JSONObject sensorsObject = xmlToJson.convert(sensors);
                                                map2.put("Sensors", sensorsObject.get("Sensors"));
                                            }
                                            //信号特征
                                            if (satelliteElement.element("XSections") != null) {
                                                String xsection = xmlToJson.nodeToString(satelliteElement.element("XSections"));
                                                JSONObject xsectionObject = xmlToJson.convert(xsection);
                                                map2.put("XSections", xsectionObject.get("XSections"));
                                            }

                                            //通信数据链
                                            if (satelliteElement.element("Comms") != null) {
                                                String comms = xmlToJson.nodeToString(satelliteElement.element("Comms"));
                                                JSONObject commsObject = xmlToJson.convert(comms);
                                                map2.put("Comms", commsObject.get("Comms"));
                                            }
                                            map2.put("ID", activeUnitGUID);
                                            map2.put("DBGUID", satelliteElement.elementText("DBGUID"));
                                            scenarioActiveUnits.setUnitEntityCompoennts(JSONUtil.parseObj(map2, false).toString());
                                            entityList.add(map2);

                                            //删除组件节点和基本信息节点
                                            satelliteElement.remove(satelliteElement.element("Sensors"));
                                            satelliteElement.remove(satelliteElement.element("XSections"));
                                            satelliteElement.remove(satelliteElement.element("Comms"));


                                            String satellite = xmlToJson.nodeToString(satelliteElement);
                                            JSONObject satelliteObject = xmlToJson.convert(satellite);
                                            map3.put("Satellite", satelliteObject.get("Satellite"));
                                            scenarioActiveUnits.setUnitEntityOther(JSONUtil.parseObj(map3, false).toString());
                                            scenarioActiveUnitsList.add(scenarioActiveUnits);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                // 任务条令
                Element missionElement = eachElement.element("Missions");
                if (missionElement != null) {
                    //任务
                    List<Map<String, Object>> missionsList = new ArrayList<>();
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
                            String strike = xmlToJson.nodeToString(eachStrike);
                            JSONObject strikeObject = xmlToJson.convert(strike);

                            Map<String, Object> strikeMap = new HashMap<>();
                            String id = eachStrike.elementText("ID");
                            String doctrine = xmlToJson.nodeToString(eachStrike.element("Doctrine"));
                            JSONObject doctrineObject = xmlToJson.convert(doctrine);
                            strikeMap.put("ID", id);
                            strikeMap.put("Doctrine", doctrineObject.get("Doctrine"));
                            missionList.add(strikeMap);
                            missionsList.add(strikeObject);
                        }
                    }
                    if (patrolList.size() > 0) {
                        for (Element eachPatrol : patrolList) {
                            String patrol = xmlToJson.nodeToString(eachPatrol);
                            JSONObject patrolObject = xmlToJson.convert(patrol);

                            Map<String, Object> patrolMap = new HashMap<>();
                            String id = eachPatrol.elementText("ID");
                            String doctrine = xmlToJson.nodeToString(eachPatrol.element("Doctrine"));
                            JSONObject doctrineObject = xmlToJson.convert(doctrine);
                            patrolMap.put("ID", id);
                            patrolMap.put("Doctrine", doctrineObject.get("Doctrine"));
                            missionList.add(patrolMap);
                            missionsList.add(patrolObject);
                        }
                    }
                    if (miningMissionList.size() > 0) {
                        for (Element eachMiningMission : miningMissionList) {
                            String miningMission = xmlToJson.nodeToString(eachMiningMission);
                            JSONObject miningMissionObject = xmlToJson.convert(miningMission);

                            Map<String, Object> miningMissionMap = new HashMap<>();
                            String id = eachMiningMission.elementText("ID");
                            String doctrine = xmlToJson.nodeToString(eachMiningMission.element("Doctrine"));
                            JSONObject doctrineObject = xmlToJson.convert(doctrine);
                            miningMissionMap.put("ID", id);
                            miningMissionMap.put("Doctrine", doctrineObject.get("Doctrine"));
                            missionList.add(miningMissionMap);
                            missionsList.add(miningMissionObject);
                        }
                    }
                    if (supportMissionList.size() > 0) {
                        for (Element eachSupportMission : supportMissionList) {
                            String support = xmlToJson.nodeToString(eachSupportMission);
                            JSONObject supportObject = xmlToJson.convert(support);

                            Map<String, Object> supportMissionMap = new HashMap<>();
                            String id = eachSupportMission.elementText("ID");
                            String doctrine = xmlToJson.nodeToString(eachSupportMission.element("Doctrine"));
                            JSONObject doctrineObject = xmlToJson.convert(doctrine);
                            supportMissionMap.put("ID", id);
                            supportMissionMap.put("Doctrine", doctrineObject.get("Doctrine"));
                            missionList.add(supportMissionMap);
                            missionsList.add(supportObject);
                        }
                    }
                    if (ferryMissionList.size() > 0) {
                        for (Element eachFerryMission : ferryMissionList) {
                            String ferryMission = xmlToJson.nodeToString(eachFerryMission);
                            JSONObject ferryMissionObject = xmlToJson.convert(ferryMission);

                            Map<String, Object> ferryMissionMap = new HashMap<>();
                            String id = eachFerryMission.elementText("ID");
                            String doctrine = xmlToJson.nodeToString(eachFerryMission.element("Doctrine"));
                            JSONObject doctrineObject = xmlToJson.convert(doctrine);
                            ferryMissionMap.put("ID", id);
                            ferryMissionMap.put("Doctrine", doctrineObject.get("Doctrine"));
                            missionList.add(ferryMissionMap);
                            missionsList.add(ferryMissionObject);
                        }
                    }
                    if (mineClearingMissionList.size() > 0) {
                        for (Element eachMineClearingMission : mineClearingMissionList) {
                            String mineClearingMission = xmlToJson.nodeToString(eachMineClearingMission);
                            JSONObject mineClearingMissionObject = xmlToJson.convert(mineClearingMission);

                            Map<String, Object> mineClearingMissionMap = new HashMap<>();
                            String id = eachMineClearingMission.elementText("ID");
                            String doctrine = xmlToJson.nodeToString(eachMineClearingMission.element("Doctrine"));
                            JSONObject doctrineObject = xmlToJson.convert(doctrine);
                            mineClearingMissionMap.put("ID", id);
                            mineClearingMissionMap.put("Doctrine", doctrineObject.get("Doctrine"));
                            missionList.add(mineClearingMissionMap);
                            missionsList.add(mineClearingMissionObject);
                        }
                    }
                    if (cargoMissionList.size() > 0) {
                        for (Element eachCargoMission : cargoMissionList) {
                            String cargoMission = xmlToJson.nodeToString(eachCargoMission);
                            JSONObject cargoMissionObject = xmlToJson.convert(cargoMission);

                            Map<String, Object> cargoMissionMap = new HashMap<>();
                            String id = eachCargoMission.elementText("ID");
                            String doctrine = xmlToJson.nodeToString(eachCargoMission.element("Doctrine"));
                            JSONObject doctrineObject = xmlToJson.convert(doctrine);
                            cargoMissionMap.put("ID", id);
                            cargoMissionMap.put("Doctrine", doctrineObject.get("Doctrine"));
                            missionList.add(cargoMissionMap);
                            missionsList.add(cargoMissionObject);
                        }
                    }
                    map1.put("missions", missionsList);
                }
                //条令
                Element DoctrineElement = eachElement.element("Doctrine");
                if (DoctrineElement != null) {
                    String doctrine = xmlToJson.nodeToString(DoctrineElement);
                    JSONObject doctrineObject = xmlToJson.convert(doctrine);
                    map1.put("Doctrine", doctrineObject.get("Doctrine"));
                }
                //坐标点
                Element referencePointsElement = eachElement.element("ReferencePoints");
                if (referencePointsElement != null) {
                    String referencePoint = xmlToJson.nodeToString(referencePointsElement);
                    JSONObject referencePointObject = xmlToJson.convert(referencePoint);
                    map1.put("ReferencePoints", referencePointObject.get("ReferencePoints"));
                }
                //任务区域
                Element areaManageZonesElement = eachElement.element("AreaManageZones");
                if(areaManageZonesElement != null){
                    List<Map<String,Object>> areaManageList = new ArrayList<>();
                    List<Element> areaManageZoneList = areaManageZonesElement.elements("AreaManageZone");
                    for (int i = 0; i < areaManageZoneList.size(); i++) {
                        Map<String,Object> areaManageZoneMap = new HashMap<>();
                        String areaManageZone = xmlToJson.nodeToString(areaManageZoneList.get(i));
                        JSONObject areaManageZoneObject = xmlToJson.convert(areaManageZone);
                        areaManageZoneMap.put("areaManageZone", areaManageZoneObject.get("AreaManageZone"));
                        areaManageList.add(areaManageZoneMap);
                    }
                    map1.put("AreaManageZones", areaManageList);
                }
                //任务航线
                Element sideWaysElement = eachElement.element("SideWays");
                if(sideWaysElement != null){
                    List<Map<String,Object>> sideWaysList = new ArrayList<>();
                    List<Element> sideWayList = sideWaysElement.elements("SideWay");
                    for (int i = 0; i < sideWayList.size(); i++) {
                        Map<String,Object> sideWayMap = new HashMap<>();
                        String sideWayZone = xmlToJson.nodeToString(sideWayList.get(i));
                        JSONObject sideWayZoneObject = xmlToJson.convert(sideWayZone);
                        sideWayMap.put("SideWay", sideWayZoneObject.get("SideWay"));
                        sideWaysList.add(sideWayMap);
                    }
                    map1.put("SideWays", sideWaysList);
                }
                sides.add(map1);
            }
            map.put("scenario", scenarioMap);
            map.put("side", sides);
            map.put("ORBAT", scenarioActiveUnitsList);
            map.put("scenarioId", scenarioId);
            map.put("entity", entityList);

            //天气
            List<Element> weatherElement = root.element("GlobalWeather").elements("WeatherProfile");
            List<Map<String, Object>> weatherList = new ArrayList<>();
            for (int i = 0; i < weatherElement.size(); i++) {
                Map<String, Object> weatherMap = new HashMap<>();
                //气温
                weatherMap.put("temp", weatherElement.get(i).element("Temp").getText());
                //降水量
                weatherMap.put("rfr", weatherElement.get(i).element("RFR").getText());
                //天空云量
                weatherMap.put("fur", weatherElement.get(i).element("FUR").getText());
                //海况
                weatherMap.put("seaState", weatherElement.get(i).element("SS").getText());
                weatherList.add(weatherMap);
            }
            map.put("globalWeather", weatherList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        concurrentHashMapCacheUtils.set(String.valueOf(scenarioId), map);
        return map;
    }
    /**
     * 查询条令设置中的作战编成树
     *
     * @param
     * @return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.Node>
     * @author xupei
     * @date 2023/5/6 14:21
     */
    @Override
    public List<Node> getOrbatItemInfo(ScenarioActiveUnits scenarioActiveUnits) {
        List<Node> list = scenarioActiveUnitsDao.selectActiveUnitsLlist(scenarioActiveUnits);
        List<Node> nodeList = treeUtils.buidTree(list);
        return nodeList;
    }

    /**
      * 查询缓存
      *@author xupei
      *@date 2023/6/8 9:35
      *@param
      *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    @Override
    public Map<String, Object> queryCacheInfo(String data) {
        Map<String, Object> cacheMap = new HashMap<>();
        try {
            Map<String, Object> map = JSONMAPPER.readValue(data, Map.class);
            Integer scenarioId = Integer.valueOf(String.valueOf(map.get("scenarioId")));
            Object object = concurrentHashMapCacheUtils.get(String.valueOf(scenarioId));
            JSONArray jsonArray = JSONUtil.parseArray(object);
            cacheMap.put("data", jsonArray.get(0));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return cacheMap;
    }

    /**
      *添加缓存
      *@author xupei
      *@date 2023/6/8 9:35
      *@param
      *@return java.lang.Boolean
    */
    @Override
    public Boolean addCacheInfo(String data) {
        boolean b = false;
        try {
            Map<String, Object> map = JSONMAPPER.readValue(data, Map.class);
            Integer scenarioId = Integer.valueOf(String.valueOf(map.get("scenarioId")));
            List<Object> list = Arrays.asList(map.get("list"));
            b = concurrentHashMapCacheUtils.set(String.valueOf(scenarioId), list);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return b;
    }
    /**
      * 保存想定信息
      *@author xupei
      *@date 2023/6/8 9:51
      *@param
      *@return java.lang.Boolean
    */
    @Override
    public Boolean addScenarioInfo(String data) {
        try {
            String fileSuffix = "";
            InputStream inputStream = null;
            List<String> scenarioID = new ArrayList<>();

            Map<String, Object> map = JSONMAPPER.readValue(data, Map.class);
            String scenarioId = map.get("scenarioId").toString();
            //想定基本信息
            JSONObject scenario = JSONUtil.parseObj(map.get("scenario"));
            List<Map<String,Object>> activeUnitsList = (List<Map<String, Object>>) map.get("ActiveUnits");
            List<Map<String,Object>> sideWaysList = null;
            List<Map<String,Object>> updateActiveUnitList = null;
            List<Map<String,Object>> deleteActiveUnitsList = null;
            //航线管理
            if(map.containsKey("routeManagement")){
                sideWaysList = (List<Map<String, Object>>) map.get("routeManagement");
            }

            if(map.containsKey("deleteActiveUnits")){
                deleteActiveUnitsList = (List<Map<String, Object>>) map.get("deleteActiveUnits");
            }
            List<String> sidesList = null;
            if(map.containsKey("sides")){
                //是否要删除推演方数据
               sidesList = (List<String>) map.get("sides");
            }
            if(map.containsKey("updateActiveUnits")){
                updateActiveUnitList = (List<Map<String, Object>>) map.get("updateActiveUnits");
            }

            String gridfsid = scenarioDao.selectScenarioOfGridfsid(scenarioId);
            scenarioID.add(String.valueOf(scenarioId));
            //获取想定文件
            List<ScenarioContent> fileContentList = scenarioDao.getScenarioContentByIds(scenarioID, "admin");
            inputStream = IOUtils.toInputStream(fileContentList.get(0).getScenStream(), StandardCharsets.UTF_8.name());
            //文件后缀
            fileSuffix = fileContentList.get(0).getFileSuffix();
            //转字符串
            String fileStr = this.convertInputStreamToString(inputStream);
            // 解密
            String decodeStr = "";
            if("scen".equals(fileSuffix)){
                decodeStr = desUtil.decode(fileStr);
            }else if("xml".equals(fileSuffix)){
                decodeStr = fileStr;
            }
            // 解析xml文件
            Document dom = DocumentHelper.parseText(decodeStr);
            Element root = dom.getRootElement();
            //战场发生地点
            if(scenario.get("Meta_ScenSetting") != null){
                root.element("Meta_ScenSetting").setText(scenario.get("Meta_ScenSetting").toString());
            }
            //想定复杂度
            if(scenario.get("Meta_Complexity") != null){
                root.element("Meta_Complexity").setText(scenario.get("Meta_Complexity").toString());
            }
            //想定难度
            if(scenario.get("Meta_Difficulty") != null){
                root.element("Meta_Difficulty").setText(scenario.get("Meta_Difficulty").toString());
            }
            //想定当前时间
            if(scenario.get("Time") != null){
                long time = ToBinary(scenario.get("Time").toString());
                root.element("Time").setText(String.valueOf(time*10000));
                root.element("ZeroHour").setText(String.valueOf(time*10000));
            }
            //想定开始时间
            if(scenario.get("StartTime") != null){
                long startTime = ToBinary(scenario.get("StartTime").toString());
                root.element("StartTime").setText(String.valueOf(startTime*10000));
                root.element("KTime").setText(String.valueOf(startTime*10000));
            }
            //想定持续时间
            if(scenario.get("Duration") != null){
                long duration = Long.valueOf(String.valueOf(scenario.get("Duration")));
                root.element("Duration").setText(String.valueOf(duration*60*1000*10000));
            }
            //是否使用K时刻
            if(scenario.get("UseKTime") != null){
                root.element("UseKTime").setText(scenario.get("UseKTime").toString());
            }
            //是否采用夏令时
            if(scenario.get("DaylightSavingTime") != null){
                root.element("DaylightSavingTime").setText(scenario.get("DaylightSavingTime").toString());
            }
            //夏令时开始时间
            if(scenario.get("DaylightSavingTime_Start") != null){
                root.element("DaylightSavingTime_Start").setText(scenario.get("DaylightSavingTime_Start").toString());
            }
            //夏令时结束时间
            if(scenario.get("DaylightSavingTime_End") != null){
                root.element("DaylightSavingTime_End").setText(scenario.get("DaylightSavingTime_End").toString());
            }
            //想定标题
            if(scenario.get("Title") != null){
                root.element("Title").setText(scenario.get("Title").toString());
            }
            //想定描述
            if(scenario.get("Description") != null){
                root.element("Description").setText(scenario.get("Description").toString());
            }
            //高精度火控算法
            if(scenario.get("Realism_DetailedGunFireControl") != null){
                if(root.element("Realism_DetailedGunFireControl") != null){
                    root.element("Realism_DetailedGunFireControl").setText(scenario.get("Realism_DetailedGunFireControl").toString());
                }else{
                    root.addElement("Realism_DetailedGunFireControl").setText(scenario.get("Realism_DetailedGunFireControl").toString());
                }
            }else{
                if(root.element("Realism_DetailedGunFireControl") != null){
                    Element element = root.element("Realism_DetailedGunFireControl");
                    root.remove(element);
                }
            }
            //海空、弹药库不受限
            if(scenario.get("Realism_UnlimitedBaseMags") != null){
                if(root.element("Realism_UnlimitedBaseMags") != null){
                    root.element("Realism_UnlimitedBaseMags").setText(scenario.get("Realism_UnlimitedBaseMags").toString());
                }else{
                    root.addElement("Realism_UnlimitedBaseMags").setText(scenario.get("Realism_UnlimitedBaseMags").toString());
                }
            }else{
                if(root.element("Realism_UnlimitedBaseMags") != null){
                    Element element = root.element("Realism_CommsJamming");
                    root.remove(element);
                }
            }
            //通信干扰
            if(scenario.get("Realism_CommsJamming") != null){
                if(root.element("Realism_CommsJamming") != null){
                    root.element("Realism_CommsJamming").setText(scenario.get("Realism_CommsJamming").toString());
                }else{
                    root.addElement("Realism_CommsJamming").setText(scenario.get("Realism_CommsJamming").toString());
                }
            }else{
                if(root.element("Realism_CommsJamming") != null){
                    Element element = root.element("Realism_CommsJamming");
                    root.remove(element);
                }
            }
            //通信摧毁
            if(scenario.get("Realism_CommsDisruption") != null){
                if(root.element("Realism_CommsDisruption") != null){
                    root.element("Realism_CommsDisruption").setText(scenario.get("Realism_CommsDisruption").toString());
                }else{
                    root.addElement("Realism_CommsDisruption").setText(scenario.get("Realism_CommsDisruption").toString());
                }
            }else{
                if(root.element("Realism_CommsDisruption") != null){
                    Element element = root.element("Realism_CommsDisruption");
                    root.remove(element);
                }
            }
            //飞机高精度毁伤模型
            if(scenario.get("Realism_AircraftDamage") != null){
                if(root.element("Realism_AircraftDamage") != null){
                    root.element("Realism_AircraftDamage").setText(scenario.get("Realism_AircraftDamage").toString());
                }else{
                    root.addElement("Realism_AircraftDamage").setText(scenario.get("Realism_AircraftDamage").toString());
                }
            }else{
                if(root.element("Realism_AircraftDamage") != null){
                    Element element = root.element("Realism_AircraftDamage");
                    root.remove(element);
                }
            }
            //CEC
            if(scenario.get("CECNetWork") != null){
                if(root.element("CECNetWork") != null){
                    root.element("CECNetWork").setText(scenario.get("CECNetWork").toString());
                }else{
                    root.addElement("CECNetWork").setText(scenario.get("CECNetWork").toString());
                }
            }else{
                if(root.element("CECNetWork") != null){
                    Element element = root.element("CECNetWork");
                    root.remove(element);
                }
            }
            //简单通信网络
            if(scenario.get("SimPlexNetWork") != null){
                if(root.element("SimPlexNetWork") != null){
                    root.element("SimPlexNetWork").setText(scenario.get("SimPlexNetWork").toString());
                }else{
                    root.addElement("SimPlexNetWork").setText(scenario.get("SimPlexNetWork").toString());
                }
            }else{
                if(root.element("SimPlexNetWork") != null){
                    Element element = root.element("SimPlexNetWork");
                    root.remove(element);
                }
            }
            //水下通信网络
            if(scenario.get("UnderWaterNetWork") != null){
                if(root.element("UnderWaterNetWork") != null){
                    root.element("UnderWaterNetWork").setText(scenario.get("UnderWaterNetWork").toString());
                }else{
                    root.addElement("UnderWaterNetWork").setText(scenario.get("UnderWaterNetWork").toString());
                }
            }else{
                if(root.element("UnderWaterNetWork") != null){
                    Element element = root.element("UnderWaterNetWork");
                    root.remove(element);
                }
            }
            //推演方
            List<Map<String,Object>> slist = (List)scenario.get("side");
            List<Element> sideList = root.element("Sides").elements("Side");
            List<String> sideId = new ArrayList<>();
            if(slist != null && slist.size() > 0){
                for(Element eachElement : sideList){
                    for (int i = 0; i < slist.size(); i++) {
                        //更新内容
                        if(eachElement.element("ID").getText().equals(slist.get(i).get("id").toString())){
                            if(slist.get(i).containsKey("Briefing")){
                                //任务简报
                                if(eachElement.element("Briefing") != null){
                                    eachElement.element("Briefing").setText(slist.get(i).get("Briefing").toString());
                                }else{
                                    eachElement.addElement("Briefing").setText(slist.get(i).get("Briefing").toString());
                                }
                            }
                            if(slist.get(i).containsKey("Scoring_Triumph")){
                                if(eachElement.element("Scoring_Triumph") != null){
                                    //完胜
                                    eachElement.element("Scoring_Triumph").setText(slist.get(i).get("Scoring_Triumph").toString());
                                }else{
                                    eachElement.addElement("Scoring_Triumph").setText(slist.get(i).get("Scoring_Triumph").toString());
                                }
                            }
                            if(slist.get(i).containsKey("Scoring_Disaster")){
                                if(eachElement.element("Scoring_Disaster") != null){
                                    //完胜
                                    eachElement.element("Scoring_Disaster").setText(slist.get(i).get("Scoring_Disaster").toString());
                                }else{
                                    eachElement.addElement("Scoring_Disaster").setText(slist.get(i).get("Scoring_Disaster").toString());
                                }
                            }
                            //名称
                            if(slist.get(i).containsKey("name")){
                                if(eachElement.element("name") != null){
                                    eachElement.element("name").setText(slist.get(i).get("name").toString());
                                }else{
                                    eachElement.addElement("name").setText(slist.get(i).get("name").toString());
                                }
                            }
                            //集体反应
                            if(slist.get(i).containsKey("CollectiveResponsibility")){
                                if(eachElement.element("CollectiveResponsibility") != null){
                                    eachElement.element("CollectiveResponsibility").setText(slist.get(i).get("CollectiveResponsibility").toString());
                                }else{
                                    eachElement.addElement("CollectiveResponsibility").setText(slist.get(i).get("CollectiveResponsibility").toString());
                                }
                            }
                            //认知水平
                            if(slist.get(i).containsKey("AwarenessLevel")){
                                if(eachElement.element("AwarenessLevel") != null){
                                    eachElement.element("AwarenessLevel").setText(slist.get(i).get("AwarenessLevel").toString());
                                }else{
                                    eachElement.addElement("AwarenessLevel").setText(slist.get(i).get("AwarenessLevel").toString());
                                }
                            }
                            //训练水平
                            if(slist.get(i).containsKey("Prof")){
                                if(eachElement.element("Prof") != null){
                                    eachElement.element("Prof").setText(slist.get(i).get("Prof").toString());
                                }else{
                                    eachElement.addElement("Prof").setText(slist.get(i).get("Prof").toString());
                                }
                            }
                            //推演方颜色
                            if(slist.get(i).containsKey("Color")){
                                if(eachElement.element("Color") != null){
                                    eachElement.element("Color").setText(slist.get(i).get("Color").toString());
                                }else{
                                    eachElement.addElement("Color").setText(slist.get(i).get("Color").toString());
                                }
                            }
                            //友方颜色
                            if(slist.get(i).containsKey("FriendlyColor")){
                                if(eachElement.element("FriendlyColor") != null){
                                    eachElement.element("FriendlyColor").setText(slist.get(i).get("FriendlyColor").toString());
                                }else{
                                    eachElement.addElement("FriendlyColor").setText(slist.get(i).get("FriendlyColor").toString());
                                }
                            }
                            //中立方颜色
                            if(slist.get(i).containsKey("NeutralColor")){
                                if(eachElement.element("NeutralColor") != null){
                                    eachElement.element("NeutralColor").setText(slist.get(i).get("NeutralColor").toString());
                                }else{
                                    eachElement.addElement("NeutralColor").setText(slist.get(i).get("NeutralColor").toString());
                                }
                            }
                            //非友方颜色
                            if(slist.get(i).containsKey("UnfriendlyColor")){
                                if(eachElement.element("UnfriendlyColor") != null){
                                    eachElement.element("UnfriendlyColor").setText(slist.get(i).get("UnfriendlyColor").toString());
                                }else{
                                    eachElement.addElement("UnfriendlyColor").setText(slist.get(i).get("UnfriendlyColor").toString());
                                }
                            }
                            //敌对方颜色
                            if(slist.get(i).containsKey("HostileColor")){
                                if(eachElement.element("HostileColor") != null){
                                    eachElement.element("HostileColor").setText(slist.get(i).get("HostileColor").toString());
                                }else{
                                    eachElement.addElement("HostileColor").setText(slist.get(i).get("HostileColor").toString());
                                }
                            }
                            //只由计算机扮演
                            if(slist.get(i).containsKey("IsAIOnly")){
                                if(eachElement.element("IsAIOnly") != null){
                                    eachElement.element("IsAIOnly").setText(slist.get(i).get("IsAIOnly").toString());
                                }else{
                                    eachElement.addElement("IsAIOnly").setText(slist.get(i).get("IsAIOnly").toString());
                                }
                            }
                            //自动跟踪单元CATC
                            if(slist.get(i).containsKey("CATC")){
                                if(eachElement.element("CATC") != null){
                                    eachElement.element("CATC").setText(slist.get(i).get("CATC").toString());
                                }else{
                                    eachElement.addElement("CATC").setText(slist.get(i).get("CATC").toString());
                                }
                            }
                            //对立关系
                            if(slist.get(i).containsKey("Postures")){
                               //移除节点
                                eachElement.remove(eachElement.element("Postures"));
                                String strJson = "["+JSONUtil.toJsonStr(slist.get(i).get("Postures"))+"]";
                                Element posturesModel = eachElement.addElement("Postures");
                               jsonToXml.jsonToXml(strJson, posturesModel);
                            }
                            //条令
                            if(slist.get(i).containsKey("Doctrine")){
                                //移除节点
                                eachElement.remove(eachElement.element("Doctrine"));
                                String strJson = "["+ JSONUtil.toJsonStr(slist.get(i).get("Doctrine"))+"]";
                                Element posturesModel = eachElement.addElement("Doctrine");
                                jsonToXml.jsonToXml(strJson, posturesModel);
                            }
                        }
                    }
                    sideId.add(eachElement.element("ID").getText());
                }
                //想定不包含的推演方要新增推演方
                addSideList(sideId,slist,root);
            }
            //气象环境
            List<Map<String,Object>> weatherProfilelist = (List)scenario.get("globalWeather");
            List<Element> weatherProfileList = root.element("GlobalWeather").elements("WeatherProfile");
            if(weatherProfilelist != null && weatherProfilelist.size() > 0){
                for (Element eachElement : weatherProfileList) {
                    for (int i = 0; i < weatherProfilelist.size(); i++) {
                        //气温
                        if(weatherProfilelist.get(i).containsKey("temp")){
                            if(eachElement.element("Temp") != null){
                                //气温
                                eachElement.element("Temp").setText(weatherProfilelist.get(i).get("temp").toString());
                            }else{
                                eachElement.addElement("Temp").setText(weatherProfilelist.get(i).get("temp").toString());
                            }
                        }
                        //降水量
                        if(weatherProfilelist.get(i).containsKey("rfr")){
                            if(eachElement.element("RFR") != null){
                                //降水量
                                eachElement.element("RFR").setText(weatherProfilelist.get(i).get("rfr").toString());
                            }else{
                                eachElement.addElement("RFR").setText(weatherProfilelist.get(i).get("rfr").toString());
                            }
                        }
                        //云量
                        if(weatherProfilelist.get(i).containsKey("fur")){
                            if(eachElement.element("FUR") != null){
                                //云量
                                eachElement.element("FUR").setText(weatherProfilelist.get(i).get("fur").toString());
                            }else{
                                eachElement.addElement("FUR").setText(weatherProfilelist.get(i).get("fur").toString());
                            }
                        }
                        //海况
                        if(weatherProfilelist.get(i).containsKey("seaState")){
                            if(eachElement.element("SS") != null){
                                //海况
                                eachElement.element("SS").setText(weatherProfilelist.get(i).get("seaState").toString());
                            }else{
                                eachElement.addElement("SS").setText(weatherProfilelist.get(i).get("seaState").toString());
                            }
                        }
                    }
                }
            }

            //删除指定推演方的活动单元
            if((sidesList != null && sidesList.size() > 0)||(deleteActiveUnitsList != null && deleteActiveUnitsList.size() > 0)){
                this.deleteActiveUnits(scenarioId,root,sidesList,sideList,deleteActiveUnitsList);
            }
            //添加装备数据
            if(activeUnitsList != null && activeUnitsList.size() > 0){
                //添加装备数据
                this.addActiveUnitsInfo(scenarioId,root,activeUnitsList,sideList);
            }
            //修改装备名称
            if(updateActiveUnitList != null && updateActiveUnitList.size() > 0){
                //修改装备名称
                this.updateActiveUnitsInfo(scenarioId,root,updateActiveUnitList,sideList);
            }
            //添加航线管理
            if(sideWaysList != null && sideWaysList.size() > 0){
                //添加装备数据
                this.addsideWaysInfo(scenarioId,root,sideWaysList,sideList);
            }
            //写入xml
            this.createScenarioXml(scenarioId,dom);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }
    /**
      *添加本方单元数据（待完善）
      * 单元数据信息
      * 编组数据信息，编组时需要把作战编成中的ParentID赋值
      *@author xupei
      *@date 2023/6/16 15:44
      *@param
      *@return void
    */
    public void addActiveUnitsInfo(String scenarioId, Element root,List<Map<String,Object>> activeUnitsList,List<Element> sideList){
      //添加作战编成
        for(Element eachElement : sideList){
            for (int i = 0; i < activeUnitsList.size(); i++) {
                Map<String,Object> map = new HashMap<>();
                //给推演方添加作战编成数据
                if(eachElement.element("Name").getText().equals(activeUnitsList.get(i).get("side"))){
                    //作战编成
                    List<Element> oRBATItems = null;
                    if(eachElement.element("ORBAT") != null){
                       oRBATItems = eachElement.element("ORBAT").elements("ORBATItem");
                    }
                    List<Integer> ids = new ArrayList<>();
                    //获取作战编成id
                    if(oRBATItems != null && oRBATItems.size() > 0){
                        for (Element element:oRBATItems) {
                            ids.add(Integer.valueOf(element.attribute("ID").getValue()));
                        }
                    }else{
                        eachElement.addElement("ORBAT");
                        ids.add(0);
                    }
                    //获取最大值
                    Integer max = Collections.max(ids);
                    String parentID = "0";
                    eachElement.element("ORBAT").addElement("ORBATItem").addAttribute("ID",String.valueOf(max+1))
                            .addAttribute("Name",activeUnitsList.get(i).get("name").toString())
                            .addAttribute("ParentID",parentID)
                            .addAttribute("ActiveUnitGUID",activeUnitsList.get(i).get("id").toString())
                            .addAttribute("VisibleIndex",String.valueOf(max+1))
                            .addAttribute("IsChecked","False");
                }
            }
        }
        //修改作战编成的父节点
        for(Element eachElement : sideList){
            for (int i = 0; i < activeUnitsList.size(); i++) {
                Map<String,Object> map = new HashMap<>();
                //给推演方添加作战编成数据
                if(eachElement.element("Name").getText().equals(activeUnitsList.get(i).get("side"))){
                    List<Element> oRBATItems = eachElement.element("ORBAT").elements("ORBATItem");
                    /**
                     * 编辑舰艇时要把作战编成的ParentID修改成地面设施的id
                     */
                    String parentID = "0";
                    if(activeUnitsList.get(i).containsKey("ActiveUnit_DockingOps")){
                        JSONObject object = (JSONObject) JSONUtil.parse(activeUnitsList.get(i).get("ActiveUnit_DockingOps"));
                        if(object.get("CHU") != null){
                            String CHU = object.get("CHU").toString();
                            for (Element element:oRBATItems) {
                                String id = activeUnitsList.get(i).get("id").toString();
                                if(element.attribute("ActiveUnitGUID").getValue().equals(CHU)){
                                    //获取父节点id
                                    parentID = element.attribute("ID").getValue();
                                }
                                if(id.equals(element.attribute("ActiveUnitGUID").getValue())){
                                    element.attribute("ParentID").setValue(parentID);
                                }
                            }
                        }
                    }
                    /**
                     * 编辑飞机时要把作战编成的ParentID修改成地面设施的id
                     */
                    if(activeUnitsList.get(i).containsKey("AirOps")){
                        JSONObject object = (JSONObject) JSONUtil.parse(activeUnitsList.get(i).get("AirOps"));
                        if(object.get("CHU") != null){
                            String CHU = object.get("CHU").toString();
                            for (Element element:oRBATItems) {
                                String id = activeUnitsList.get(i).get("id").toString();
                                if(element.attribute("ActiveUnitGUID").getValue().equals(CHU)){
                                    //获取父节点id
                                    parentID = element.attribute("ID").getValue();
                                }
                                if(id.equals(element.attribute("ActiveUnitGUID").getValue())){
                                    element.attribute("ParentID").setValue(parentID);
                                }
                            }
                        }
                    }
                }
            }
        }
      //添加活动单元
        JsonArray SideUnitView = new JsonArray();
        for (int n = 0; n < activeUnitsList.size(); n++) {
            Element aircraftElement = root.element("ActiveUnits");
            Map<String, Object> activeUnitsMap = new HashMap<>();
            String type = activeUnitsList.get(n).get("type").toString();
            //飞机
            if (type.equals("Aircraft")) {
                AircraftVo aircraftVo = new AircraftVo();
                aircraftVo.setLat(activeUnitsList.get(n).get("Lat").toString());
                aircraftVo.setLon(activeUnitsList.get(n).get("Lon").toString());
                aircraftVo.setLonLR(activeUnitsList.get(n).get("LonLR").toString());
                aircraftVo.setLatLR(activeUnitsList.get(n).get("LatLR").toString());
                if(activeUnitsList.get(n).containsKey("IsAD")){
                    if(activeUnitsList.get(n).get("IsAD").equals("true")){
                        aircraftVo.setIsAD("true");
                    }
                }else{
                    aircraftVo.setIsAD("false");
                }

                JSONObject JSONObject1 = dataToObject.strToJson(aircraftVo.toString());

                Aircraft_SensoryVo aircraft_SensoryVo = new Aircraft_SensoryVo();
                AirOpsVo airOpsVo = new AirOpsVo();
                AIVo aIVo = new AIVo();
                DamageVo damageVo= new DamageVo();
                KinematicsVo kinematicsVo = new KinematicsVo();
                NavigatorVo navigatorVo = new NavigatorVo();
                DoctrineVo doctrineVo = new DoctrineVo();

                JSONObject1.put("LonLR",activeUnitsList.get(n).get("LonLR").toString());
                JSONObject1.put("ID",activeUnitsList.get(n).get("id").toString());
                JSONObject1.put("DBGUID",activeUnitsList.get(n).get("DBGUID").toString());
                JSONObject1.put("Name",activeUnitsList.get(n).get("name").toString());
                JSONObject1.put("Side",activeUnitsList.get(n).get("side").toString());
                JSONObject1.append("Aircraft_Sensory", dataToObject.strToJson(aircraft_SensoryVo.toString()));
                JSONObject1.append("AirOps", dataToObject.strToJson(airOpsVo.toString()));
                JSONObject1.append("AI", dataToObject.strToJson(aIVo.toString()));
                JSONObject1.append("Damage", dataToObject.strToJson(damageVo.toString()));
                JSONObject1.append("Kinematics", dataToObject.strToJson(kinematicsVo.toString()));
                JSONObject1.append("Navigator", dataToObject.strToJson(navigatorVo.toString()));
                JSONObject1.append("Doctrine", dataToObject.strToJson(doctrineVo.toString()));
                JSONObject1.append("AbnTime", activeUnitsList.get(n).get("AbnTime").toString());

                if(activeUnitsList.get(n).containsKey("AirPerformance")){
                    JSONObject1.append("AirPerformance", activeUnitsList.get(n).get("AirPerformance"));
                }
                //处理属性
                if(activeUnitsList.get(n).containsKey("AirPropertyCodes")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirPropertyCodes"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("AirPropertyCodes", activeUnitsList.get(n).get("AirPropertyCodes"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理属性
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirPropertyCodes"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("CodeId"));
                        }
                        codeMap.put("CodeId", codeList);
                        JSONObject1.append("AirPropertyCodes", codeMap);
                    }
                }
                //通信
                if(activeUnitsList.get(n).containsKey("Comms")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Comms"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Comms", activeUnitsList.get(n).get("Comms"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理通信
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Comms"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("CD"));
                        }
                        codeMap.put("CD", codeList);
                        JSONObject1.append("Comms", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Fuel")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Fuel"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Fuel", activeUnitsList.get(n).get("Fuel"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理燃油
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Fuel"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("FuelRec"));
                        }
                        codeMap.put("FuelRec", codeList);
                        JSONObject1.append("Fuel", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Loadout")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Loadout"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Loadout", activeUnitsList.get(n).get("Loadout"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂载
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Loadout"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Loadout"));
                        }
                        codeMap.put("Loadout", codeList);
                        JSONObject1.append("Loadout", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Mounts")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Mounts"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Mounts", activeUnitsList.get(n).get("Mounts"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Mounts"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Mount"));
                        }
                        codeMap.put("Mount", codeList);
                        JSONObject1.append("Mounts", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Propulsion")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Propulsion"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Propulsion", activeUnitsList.get(n).get("Propulsion"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Propulsion"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Engine"));
                        }
                        codeMap.put("Engine", codeList);
                        JSONObject1.append("Propulsion", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Sensors")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Sensors"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Sensors", activeUnitsList.get(n).get("Sensors"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Sensors"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Sensor"));
                        }
                        codeMap.put("Sensor", codeList);
                        JSONObject1.append("Sensors", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("XSections")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("XSections"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("XSections", activeUnitsList.get(n).get("XSections"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("XSections"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("XSection"));
                        }
                        codeMap.put("XSection", codeList);
                        JSONObject1.append("XSections", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("AirFacilities")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirFacilities"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("AirFacilities", activeUnitsList.get(n).get("AirFacilities"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理航空设施
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirFacilities"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("AirFacility"));
                        }
                        codeMap.put("AirFacility", codeList);
                        JSONObject1.append("AirFacilities", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("AirOps")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirOps"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.put("AirOps", activeUnitsList.get(n).get("AirOps"));
                        }
                    } else if (object instanceof JSONArray) {
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirOps"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("AirOps"));
                        }
                        codeMap.put("AirOps", codeList);
                        JSONObject1.append("AirOps", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("OnboardCargo")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("OnboardCargo"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.put("OnboardCargo", activeUnitsList.get(n).get("OnboardCargo"));
                        }
                    } else if (object instanceof JSONArray) {
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("OnboardCargo"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Cargo"));
                        }
                        codeMap.put("Cargo", codeList);
                        JSONObject1.append("OnboardCargo", codeMap);
                    }
                }

                activeUnitsMap.put("Aircraft", JSONObject1);
                SideUnitView.add(JSONUtil.parseObj(activeUnitsMap, false).toString());
            }
            //水面舰艇
            if (type.equals("Ship")) {
                ShipVo shipVo = new ShipVo();
                shipVo.setLat(activeUnitsList.get(n).get("Lat").toString());
                shipVo.setLon(activeUnitsList.get(n).get("Lon").toString());
                shipVo.setLonLR(activeUnitsList.get(n).get("LonLR").toString());
                shipVo.setLatLR(activeUnitsList.get(n).get("LatLR").toString());
                if(activeUnitsList.get(n).get("IsAD").equals("true")){
                    shipVo.setIsAD("true");
                }
                JSONObject JSONObject1 = dataToObject.strToJson(shipVo.toString());

                Ship_SensoryVo ship_SensoryVo = new Ship_SensoryVo();
                Ship_NavigatorVo ship_NavigatorVo = new Ship_NavigatorVo();
                Ship_KinematicsVo ship_KinematicsVo = new Ship_KinematicsVo();
                Ship_DamageVo ship_DamageVo = new Ship_DamageVo();
                Ship_AIVo ship_AIVo = new Ship_AIVo();
                RudderVo rudderVo = new RudderVo();
                CICVo cICVo = new CICVo();

                JSONObject1.put("ID",activeUnitsList.get(n).get("id").toString());
                JSONObject1.put("Name",activeUnitsList.get(n).get("name").toString());
                JSONObject1.put("DBGUID",activeUnitsList.get(n).get("DBGUID").toString());
                JSONObject1.put("Side",activeUnitsList.get(n).get("side").toString());
                JSONObject1.append("Ship_Sensory", dataToObject.strToJson(ship_SensoryVo.toString()));
                JSONObject1.append("Ship_Navigator", dataToObject.strToJson(ship_NavigatorVo.toString()));
                JSONObject1.append("Ship_Kinematics", dataToObject.strToJson(ship_KinematicsVo.toString()));
                JSONObject1.append("Ship_Damage", dataToObject.strToJson(ship_DamageVo.toString()));
                JSONObject1.append("Ship_AI", dataToObject.strToJson(ship_AIVo.toString()));
                JSONObject1.append("Rudder", dataToObject.strToJson(rudderVo.toString()));
                JSONObject1.append("CIC", dataToObject.strToJson(cICVo.toString()));

                if(activeUnitsList.get(n).containsKey("ShipPerformance")){
                    JSONObject1.append("ShipPerformance", activeUnitsList.get(n).get("ShipPerformance"));
                }
                if(activeUnitsList.get(n).containsKey("ActiveUnit_DockingOps")){
                    JSONObject1.append("ActiveUnit_DockingOps", activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                }
                if(activeUnitsList.get(n).containsKey("ActiveUnit_AirOps")){
                    JSONObject1.append("ActiveUnit_AirOps", activeUnitsList.get(n).get("ActiveUnit_AirOps"));
                }
                //处理属性，首先判断是否是对象，再判断是否是个数组
                if(activeUnitsList.get(n).containsKey("ShipPropertyCodes")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("ShipPropertyCodes"));
                    if (object instanceof JSONObject) {
                        JSONObject1.append("ShipPropertyCodes", activeUnitsList.get(n).get("ShipPropertyCodes"));
                    } else if (object instanceof JSONArray) {
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("ShipPropertyCodes"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("CodeId"));
                        }
                        codeMap.put("CodeId", codeList);
                        JSONObject1.append("AirPropertyCodes", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Sensors")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Sensors"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Sensors", activeUnitsList.get(n).get("Sensors"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Sensors"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Sensor"));
                        }
                        codeMap.put("Sensor", codeList);
                        JSONObject1.append("Sensors", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Mounts")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Mounts"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Mounts", activeUnitsList.get(n).get("Mounts"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Mounts"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Mount"));
                        }
                        codeMap.put("Mount", codeList);
                        JSONObject1.append("Mounts", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Magazines")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Magazines"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Magazines", activeUnitsList.get(n).get("Magazines"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理燃油
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Magazines"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Magazine"));
                        }
                        codeMap.put("Magazine", codeList);
                        JSONObject1.append("Magazines", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("XSections")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("XSections"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("XSections", activeUnitsList.get(n).get("XSections"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("XSections"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("XSection"));
                        }
                        codeMap.put("XSection", codeList);
                        JSONObject1.append("XSections", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Propulsion")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Propulsion"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Propulsion", activeUnitsList.get(n).get("Propulsion"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Propulsion"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Engine"));
                        }
                        codeMap.put("Engine", codeList);
                        JSONObject1.append("Propulsion", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("AirFacilities")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirFacilities"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("AirFacilities", activeUnitsList.get(n).get("AirFacilities"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理航空设施
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirFacilities"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("AirFacility"));
                        }
                        codeMap.put("AirFacility", codeList);
                        JSONObject1.append("AirFacilities", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Comms")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Comms"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Comms", activeUnitsList.get(n).get("Comms"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理通信
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Comms"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("CD"));
                        }
                        codeMap.put("CD", codeList);
                        JSONObject1.append("Comms", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("DockFacilities")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("DockFacilities"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("DockFacilities", activeUnitsList.get(n).get("DockFacilities"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理燃油
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("DockFacilities"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("DockFacility"));
                        }
                        codeMap.put("DockFacility", codeList);
                        JSONObject1.append("DockFacilities", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Fuel")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Fuel"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Fuel", activeUnitsList.get(n).get("Fuel"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理燃油
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Fuel"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("FuelRec"));
                        }
                        codeMap.put("FuelRec", codeList);
                        JSONObject1.append("Fuel", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("ActiveUnit_DockingOps")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.put("ActiveUnit_DockingOps", activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                        }
                    } else if (object instanceof JSONArray) {
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("ActiveUnit_DockingOps"));
                        }
                        codeMap.put("ActiveUnit_DockingOps", codeList);
                        JSONObject1.append("ActiveUnit_DockingOps", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("OnboardCargo")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("OnboardCargo"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.put("OnboardCargo", activeUnitsList.get(n).get("OnboardCargo"));
                        }
                    } else if (object instanceof JSONArray) {
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("OnboardCargo"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Cargo"));
                        }
                        codeMap.put("Cargo", codeList);
                        JSONObject1.put("OnboardCargo", codeMap); 
                    }
                }
                activeUnitsMap.put("Ship", JSONObject1);
                SideUnitView.add(JSONUtil.parseObj(activeUnitsMap, false).toString());
            }
            //潜艇
            if (type.equals("Submarine")) {
                SubmarineVo submarineVo = new SubmarineVo();
                submarineVo.setLat(activeUnitsList.get(n).get("Lat").toString());
                submarineVo.setLon(activeUnitsList.get(n).get("Lon").toString());
                submarineVo.setLonLR(activeUnitsList.get(n).get("LonLR").toString());
                submarineVo.setLatLR(activeUnitsList.get(n).get("LatLR").toString());
                submarineVo.setCA(activeUnitsList.get(n).get("CA").toString());
                submarineVo.setDA(activeUnitsList.get(n).get("DA").toString());
                if(activeUnitsList.get(n).get("IsAD").equals("true")){
                    submarineVo.setIsAD("true");
                }
                JSONObject JSONObject1 = dataToObject.strToJson(submarineVo.toString());

                Submarine_SensoryVo submarine_SensoryVo = new Submarine_SensoryVo();
                Submarine_NavigatorVo submarine_NavigatorVo = new Submarine_NavigatorVo();
                Submarine_KinematicsVo submarine_KinematicsVo = new Submarine_KinematicsVo();
                Submarine_DamageVo submarine_DamageVo = new Submarine_DamageVo();
                Submarine_AIVo submarine_AIVo = new Submarine_AIVo();
                RudderVo rudderVo = new RudderVo();
                PressureHullVo pressureHullVo = new PressureHullVo();
                GPointVo gPointVo = new GPointVo();
                CICVo cICVo = new CICVo();

                JSONObject1.put("ID",activeUnitsList.get(n).get("id").toString());
                JSONObject1.put("Name",activeUnitsList.get(n).get("name").toString());
                JSONObject1.put("Side",activeUnitsList.get(n).get("side").toString());
                JSONObject1.put("DBGUID",activeUnitsList.get(n).get("DBGUID").toString());
                JSONObject1.append("Submarine_Sensory", dataToObject.strToJson(submarine_SensoryVo.toString()));
                JSONObject1.append("Submarine_Navigator", dataToObject.strToJson(submarine_NavigatorVo.toString()));
                JSONObject1.append("Submarine_Kinematics", dataToObject.strToJson(submarine_KinematicsVo.toString()));
                JSONObject1.append("Submarine_Damage", dataToObject.strToJson(submarine_DamageVo.toString()));
                JSONObject1.append("Submarine_AI", dataToObject.strToJson(submarine_AIVo.toString()));
                JSONObject1.append("Rudder", dataToObject.strToJson(rudderVo.toString()));
                JSONObject1.append("PressureHull", dataToObject.strToJson(pressureHullVo.toString()));
                JSONObject1.append("GPoint", dataToObject.strToJson(gPointVo.toString()));
                JSONObject1.append("CIC", dataToObject.strToJson(cICVo.toString()));
                if(activeUnitsList.get(n).containsKey("SubPerformance")){
                    JSONObject1.append("SubPerformance", activeUnitsList.get(n).get("SubPerformance"));
                }
                if(activeUnitsList.get(n).containsKey("ActiveUnit_DockingOps")){
                    JSONObject1.append("ActiveUnit_DockingOps", activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                }
                if(activeUnitsList.get(n).containsKey("ActiveUnit_AirOps")){
                    JSONObject1.append("ActiveUnit_AirOps", activeUnitsList.get(n).get("ActiveUnit_AirOps"));
                }
                if(activeUnitsList.get(n).containsKey("Sensors")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Sensors"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Sensors", activeUnitsList.get(n).get("Sensors"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Sensors"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Sensor"));
                        }
                        codeMap.put("Sensor", codeList);
                        JSONObject1.append("Sensors", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Mounts")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Mounts"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Mounts", activeUnitsList.get(n).get("Mounts"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Mounts"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Mount"));
                        }
                        codeMap.put("Mount", codeList);
                        JSONObject1.append("Mounts", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Magazines")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Magazines"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Magazines", activeUnitsList.get(n).get("Magazines"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理燃油
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Magazines"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Magazine"));
                        }
                        codeMap.put("Magazine", codeList);
                        JSONObject1.append("Magazines", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("XSections")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("XSections"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("XSections", activeUnitsList.get(n).get("XSections"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("XSections"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("XSection"));
                        }
                        codeMap.put("XSection", codeList);
                        JSONObject1.append("XSections", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Propulsion")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Propulsion"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Propulsion", activeUnitsList.get(n).get("Propulsion"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Propulsion"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Engine"));
                        }
                        codeMap.put("Engine", codeList);
                        JSONObject1.append("Propulsion", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("AirFacilities")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirFacilities"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("AirFacilities", activeUnitsList.get(n).get("AirFacilities"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理航空设施
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirFacilities"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("AirFacility"));
                        }
                        codeMap.put("AirFacility", codeList);
                        JSONObject1.append("AirFacilities", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Comms")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Comms"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Comms", activeUnitsList.get(n).get("Comms"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理通信
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Comms"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("CD"));
                        }
                        codeMap.put("CD", codeList);
                        JSONObject1.append("Comms", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("DockFacilities")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("DockFacilities"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("DockFacilities", activeUnitsList.get(n).get("DockFacilities"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理燃油
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("DockFacilities"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("DockFacility"));
                        }
                        codeMap.put("DockFacility", codeList);
                        JSONObject1.append("DockFacilities", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Fuel")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Fuel"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Fuel", activeUnitsList.get(n).get("Fuel"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理燃油
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Fuel"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("FuelRec"));
                        }
                        codeMap.put("FuelRec", codeList);
                        JSONObject1.append("Fuel", codeMap);
                    }
                }
                //处理属性
                if(activeUnitsList.get(n).containsKey("SubmarinePropertyCodes")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("SubmarinePropertyCodes"));
                    if (object instanceof JSONObject) {
                        JSONObject1.append("SubmarinePropertyCodes", activeUnitsList.get(n).get("SubmarinePropertyCodes"));
                    } else if (object instanceof JSONArray) {
                        //处理属性
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("SubmarinePropertyCodes"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("CodeId"));
                        }
                        codeMap.put("CodeId", codeList);
                        JSONObject1.append("SubmarinePropertyCodes", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("OnboardCargo")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("OnboardCargo"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.put("OnboardCargo", activeUnitsList.get(n).get("OnboardCargo"));
                        }
                    } else if (object instanceof JSONArray) {
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("OnboardCargo"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Cargo"));
                        }
                        codeMap.put("Cargo", codeList);
                        JSONObject1.append("OnboardCargo", codeMap);
                    }
                }
                activeUnitsMap.put("Submarine", JSONObject1);
                SideUnitView.add(JSONUtil.parseObj(activeUnitsMap, false).toString());
            }
            //地面设施
            if (type.equals("Facility")) {
                FacilityVo facilityVo = new FacilityVo();
                facilityVo.setLat(activeUnitsList.get(n).get("Lat").toString());
                facilityVo.setLon(activeUnitsList.get(n).get("Lon").toString());
                facilityVo.setLonLR(activeUnitsList.get(n).get("LonLR").toString());
                facilityVo.setLatLR(activeUnitsList.get(n).get("LatLR").toString());
                if(activeUnitsList.get(n).get("IsAD").equals("true")){
                    facilityVo.setIsAD("true");
                }
                JSONObject JSONObject1 = dataToObject.strToJson(facilityVo.toString());

                Facility_SensoryVo facility_SensoryVo = new Facility_SensoryVo();
                NavigatorVo navigatorVo = new NavigatorVo();
                Facility_KinematicsVo facility_KinematicsVo = new Facility_KinematicsVo();
                Facility_DamageVo facility_DamageVo = new Facility_DamageVo();
                Facility_AIVo facility_AIVo = new Facility_AIVo();
                CICVo cICVo = new CICVo();

                JSONObject1.put("ID",activeUnitsList.get(n).get("id").toString());
                JSONObject1.put("Name",activeUnitsList.get(n).get("name").toString());
                JSONObject1.put("Side",activeUnitsList.get(n).get("side").toString());
                JSONObject1.put("DBGUID",activeUnitsList.get(n).get("DBGUID").toString());
                JSONObject1.append("Facility_Sensory", dataToObject.strToJson(facility_SensoryVo.toString()));
                JSONObject1.append("Navigator", dataToObject.strToJson(navigatorVo.toString()));
                JSONObject1.append("Facility_Kinematics", dataToObject.strToJson(facility_KinematicsVo.toString()));
                JSONObject1.append("Facility_Damage", dataToObject.strToJson(facility_DamageVo.toString()));
                JSONObject1.append("Facility_AI", dataToObject.strToJson(facility_AIVo.toString()));
                JSONObject1.append("CIC", dataToObject.strToJson(cICVo.toString()));


                if(activeUnitsList.get(n).containsKey("FacilityPerformance")){
                    JSONObject1.append("FacilityPerformance", activeUnitsList.get(n).get("FacilityPerformance"));
                }
                if(activeUnitsList.get(n).containsKey("ActiveUnit_DockingOps")){
                    JSONObject1.append("ActiveUnit_DockingOps", activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                }
                if(activeUnitsList.get(n).containsKey("ActiveUnit_AirOps")){
                    JSONObject1.append("ActiveUnit_AirOps", activeUnitsList.get(n).get("ActiveUnit_AirOps"));
                }
                if(activeUnitsList.get(n).containsKey("Sensors")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Sensors"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Sensors", activeUnitsList.get(n).get("Sensors"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Sensors"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Sensor"));
                        }
                        codeMap.put("Sensor", codeList);
                        JSONObject1.append("Sensors", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Mounts")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Mounts"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Mounts", activeUnitsList.get(n).get("Mounts"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Mounts"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Mount"));
                        }
                        codeMap.put("Mount", codeList);
                        JSONObject1.append("Mounts", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Magazines")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Magazines"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Magazines", activeUnitsList.get(n).get("Magazines"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理燃油
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Magazines"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Magazine"));
                        }
                        codeMap.put("Magazine", codeList);
                        JSONObject1.append("Magazines", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("XSections")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("XSections"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("XSections", activeUnitsList.get(n).get("XSections"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("XSections"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("XSection"));
                        }
                        codeMap.put("XSection", codeList);
                        JSONObject1.append("XSections", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("AirFacilities")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirFacilities"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("AirFacilities", activeUnitsList.get(n).get("AirFacilities"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理航空设施
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirFacilities"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("AirFacility"));
                        }
                        codeMap.put("AirFacility", codeList);
                        JSONObject1.append("AirFacilities", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Comms")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Comms"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Comms", activeUnitsList.get(n).get("Comms"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理通信
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Comms"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("CD"));
                        }
                        codeMap.put("CD", codeList);
                        JSONObject1.append("Comms", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("DockFacilities")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("DockFacilities"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("DockFacilities", activeUnitsList.get(n).get("DockFacilities"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理燃油
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("DockFacilities"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("DockFacility"));
                        }
                        codeMap.put("DockFacility", codeList);
                        JSONObject1.append("DockFacilities", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Fuel")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Fuel"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Fuel", activeUnitsList.get(n).get("Fuel"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理燃油
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Fuel"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("FuelRec"));
                        }
                        codeMap.put("FuelRec", codeList);
                        JSONObject1.append("Fuel", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("OnboardCargo")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("OnboardCargo"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.put("OnboardCargo", activeUnitsList.get(n).get("OnboardCargo"));
                        }
                    } else if (object instanceof JSONArray) {
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("OnboardCargo"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Cargo"));
                        }
                        codeMap.put("Cargo", codeList);
                        JSONObject1.append("OnboardCargo", codeMap);
                    }
                }
                activeUnitsMap.put("Facility", JSONObject1);
                SideUnitView.add(JSONUtil.parseObj(activeUnitsMap, false).toString());
            }
            //卫星
            if (type.equals("Satellite")) {
                SatelliteVo satelliteVo = new SatelliteVo();
                JSONObject JSONObject1 = dataToObject.strToJson(satelliteVo.toString());
                ActiveUnit_SensoryVo activeUnit_SensoryVo = new ActiveUnit_SensoryVo();
                ActiveUnit_AIVo activeUnit_AIVo = new ActiveUnit_AIVo();
                DoctrineVo doctrineVo = new DoctrineVo();

                JSONObject1.put("ID",activeUnitsList.get(n).get("id").toString());
                JSONObject1.put("Name",activeUnitsList.get(n).get("name").toString());
                JSONObject1.put("Side",activeUnitsList.get(n).get("side").toString());
                JSONObject1.put("DBGUID",activeUnitsList.get(n).get("DBGUID").toString());
                JSONObject1.put("SID",activeUnitsList.get(n).get("SID").toString());
                JSONObject1.append("ActiveUnit_Sensory", dataToObject.strToJson(activeUnit_SensoryVo.toString()));
                JSONObject1.append("Doctrine", dataToObject.strToJson(doctrineVo.toString()));
                JSONObject1.append("ActiveUnit_AI", dataToObject.strToJson(activeUnit_AIVo.toString()));

                if(activeUnitsList.get(n).containsKey("Sensors")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Sensors"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Sensors", activeUnitsList.get(n).get("Sensors"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Sensors"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("Sensor"));
                        }
                        codeMap.put("Sensor", codeList);
                        JSONObject1.append("Sensors", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("XSections")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("XSections"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("XSections", activeUnitsList.get(n).get("XSections"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理挂架
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("XSections"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("XSection"));
                        }
                        codeMap.put("XSection", codeList);
                        JSONObject1.append("XSections", codeMap);
                    }
                }
                if(activeUnitsList.get(n).containsKey("Comms")){
                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Comms"));
                    if (object instanceof JSONObject) {
                        if (object != null) {
                            JSONObject1.append("Comms", activeUnitsList.get(n).get("Comms"));
                        }
                    } else if (object instanceof JSONArray) {
                        //处理通信
                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Comms"));
                        Map codeMap = new HashMap();
                        List codeList = new ArrayList();
                        for (int o = 0; o < jArray.size(); o++) {
                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                            codeList.add(JObject.get("CD"));
                        }
                        codeMap.put("CD", codeList);
                        JSONObject1.append("Comms", codeMap);
                    }
                }
                activeUnitsMap.put("Satellite", JSONObject1);
                SideUnitView.add(JSONUtil.parseObj(activeUnitsMap, false).toString());
            }
            String strJson = JSONUtil.toJsonStr(SideUnitView.toString());
            try {
                jsonToXml.jsonToXml2(strJson, aircraftElement);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
      * 添加航线管理
      * 全量新增，先删除航线管理节点，再添加航线管理
      *@author xupei
      *@date 2023/9/22 15:17
      *@param
      *@return void
    */
    public void addsideWaysInfo(String scenarioId, Element root,List<Map<String,Object>> sideWaysList,List<Element> sideList){
        JsonArray sideWayView = new JsonArray();
        for(Element eachElement : sideList){
            for (int i = 0; i < sideWaysList.size(); i++) {
                Map<String,Object> map = new HashMap<>();
                //推演方航线
                if(eachElement.element("Name").getText().equals(sideWaysList.get(i).get("side"))){
                    //如果存在航线管理先删除航线管理
                    Element sideWaysElement = eachElement.element("SideWays");
                    if(sideWaysElement != null){
                        Element element = eachElement.element("SideWays");
                        eachElement.remove(element);
                    }
                    JSONObject jsonObject = new JSONObject();
                    //添加航线管理
                    if(sideWaysList.get(i).containsKey("SideWays")){
                        Object object = JSONUtil.parse(sideWaysList.get(i).get("SideWays"));
                        if (object instanceof JSONObject) {
                            if (object != null) {
                                jsonObject.append("SideWays", sideWaysList.get(i).get("SideWays"));
                            }
                        } else if (object instanceof JSONArray) {
                            //处理属性
                            JSONArray jArray = JSONUtil.parseArray(sideWaysList.get(i).get("SideWays"));
                            Map codeMap = new HashMap();
                            List codeList = new ArrayList();
                            for (int o = 0; o < jArray.size(); o++) {
                                JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                codeList.add(JObject.get("SideWay"));
                            }
                            codeMap.put("SideWay", codeList);
                            jsonObject.append("SideWays", codeMap);
                        }
                        sideWayView.add(jsonObject.toString());
                        String strJson = JSONUtil.toJsonStr(sideWayView.toString());
                        try {
                            jsonToXml.jsonToXml(strJson, eachElement);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }
    /**
      *修改装备数据名称
      *@author xupei
      *@date 2023/6/28 17:34
      *@param
      *@return void
    */
    public void updateActiveUnitsInfo(String scenarioId, Element root,List<Map<String,Object>> updateActiveUnitList,List<Element> sideList){
        JsonArray SideUnitView = new JsonArray();
        //添加作战编成
        for(Element eachElement : sideList){
            for (int i = 0; i < updateActiveUnitList.size(); i++) {
                Map<String,Object> map = new HashMap<>();
                //给推演方添加作战编成数据
                if(eachElement.element("Name").getText().equals(updateActiveUnitList.get(i).get("side"))){
                    List<Element> oRBATItems = eachElement.element("ORBAT").elements("ORBATItem");
                    List<Integer> ids = new ArrayList<>();
                    //获取作战编成id
                    for (Element element:oRBATItems) {
                        if(element.attribute("ActiveUnitGUID").getValue().equals(updateActiveUnitList.get(i).get("id").toString())){
                            element.attribute("Name").setValue(updateActiveUnitList.get(i).get("name").toString());
                        }
                    }
                }
                String type = updateActiveUnitList.get(i).get("type").toString();
                Element aircraftElement = root.element("ActiveUnits");
               //飞机
                if (type.equals("Aircraft")) {
                    List<Element> aircraftList = aircraftElement.elements("Aircraft");
                    for (Element element: aircraftList) {
                        if(element.element("ID").getText().equals(updateActiveUnitList.get(i).get("id").toString())){
                            element.element("Name").setText(updateActiveUnitList.get(i).get("name").toString());
                            //是否自动探测到
                            if(updateActiveUnitList.get(i).containsKey("IsAD")){
                                element.element("IsAD").setText(updateActiveUnitList.get(i).get("IsAD").toString());
                            }
                            if(updateActiveUnitList.get(i).containsKey("Lon")){
                                //坐标
                                element.element("Lon").setText(updateActiveUnitList.get(i).get("Lon").toString());
                            }
                            if(updateActiveUnitList.get(i).containsKey("Lat")){
                                element.element("Lat").setText(updateActiveUnitList.get(i).get("Lat").toString());
                            }
                            //当前朝向
                            if(updateActiveUnitList.get(i).containsKey("CH")){
                                element.element("CH").setText(updateActiveUnitList.get(i).get("CH").toString());
                            }
                            //设置在空时间
                            if(updateActiveUnitList.get(i).containsKey("AbnTime")){
                                element.element("AbnTime").setText(updateActiveUnitList.get(i).get("AbnTime").toString());
                            }
                            //设置油量
                            if(updateActiveUnitList.get(i).containsKey("CQ")){
                                Element fuelElemnt = element.element("Fuel");
                                List<Element> fuelRecList = fuelElemnt.elements("FuelRec");
                                if (fuelRecList.size() > 0) {
                                    for (Element eachFuelRec : fuelRecList) {
                                        eachFuelRec.element("CQ").setText(updateActiveUnitList.get(i).get("CQ").toString());
                                    }
                                }
                            }
                            //
                            if(eachElement.element("Name").getText().equals(updateActiveUnitList.get(i).get("side").toString())){
                                //添加货物
                                JSONObject JSONObject1 = new JSONObject();
                                if(updateActiveUnitList.get(i).containsKey("OnboardCargo")){
                                    List<Element> elementList = element.elements("OnboardCargo");
                                    for (int j = 0; j < elementList.size(); j++) {
                                        //移除货物节点
                                        element.remove(elementList.get(j));
                                    }
                                    Object object = JSONUtil.parse(updateActiveUnitList.get(i).get("OnboardCargo"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("OnboardCargo", updateActiveUnitList.get(i).get("OnboardCargo"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理属性
                                        JSONArray jArray = JSONUtil.parseArray(updateActiveUnitList.get(i).get("OnboardCargo"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Cargo"));
                                        }
                                        codeMap.put("Cargo", codeList);
                                        JSONObject1.append("OnboardCargo", codeMap);
                                    }
                                }
                                //添加货物
                                SideUnitView.add(JSONObject1.toString());
                                String strJson = JSONUtil.toJsonStr(SideUnitView.toString());
                                try {
                                    jsonToXml.jsonToXml2(strJson, element);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                }
                //水面舰艇
                if (type.equals("Ship")) {
                    List<Element> shipList = aircraftElement.elements("Ship");
                    for (Element element: shipList) {
                        if(element.element("ID").getText().equals(updateActiveUnitList.get(i).get("id").toString())){
                            element.element("Name").setText(updateActiveUnitList.get(i).get("name").toString());
                            //是否自动探测到
                            if(updateActiveUnitList.get(i).containsKey("IsAD")){
                                element.element("IsAD").setText(updateActiveUnitList.get(i).get("IsAD").toString());
                            }
                            if(updateActiveUnitList.get(i).containsKey("Lon")){
                                //坐标
                                element.element("Lon").setText(updateActiveUnitList.get(i).get("Lon").toString());
                            }
                            if(updateActiveUnitList.get(i).containsKey("Lat")){
                                element.element("Lat").setText(updateActiveUnitList.get(i).get("Lat").toString());
                            }
                            //当前朝向
                            if(updateActiveUnitList.get(i).containsKey("CH")){
                                element.element("CH").setText(updateActiveUnitList.get(i).get("CH").toString());
                            }
                            //添加货物
                            if(eachElement.element("Name").getText().equals(updateActiveUnitList.get(i).get("side").toString())){
                                //添加货物
                                JSONObject JSONObject1 = new JSONObject();
                                if(updateActiveUnitList.get(i).containsKey("OnboardCargo")){
                                    List<Element> elementList = element.elements("OnboardCargo");
                                    for (int j = 0; j < elementList.size(); j++) {
                                        //移除货物节点
                                        element.remove(elementList.get(j));
                                    }
                                    Object object = JSONUtil.parse(updateActiveUnitList.get(i).get("OnboardCargo"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("OnboardCargo", updateActiveUnitList.get(i).get("OnboardCargo"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理属性
                                        JSONArray jArray = JSONUtil.parseArray(updateActiveUnitList.get(i).get("OnboardCargo"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            Map<String,Object> map1 = (Map<String, Object>) JObject.get("Cargo");
                                            Map<String,Object> map2 = (Map<String, Object>) map1.get("Mount");
                                            List<Map<String,Object>> mapList = (List<Map<String,Object>>)map2.get("Sensors");
                                            List list = new ArrayList();
                                            for (int j = 0; j < mapList.size() ; j++) {
                                                Map<String,Object> mountMap = new HashMap<>();
                                                mountMap.put("Sensor",mapList.get(j));
                                                list.add(mountMap);
                                            }
                                            map2.put("Sensors",list);
                                            map1.put("Mount",map2);
                                            codeList.add(JObject.get("Cargo"));
                                        }
                                        codeMap.put("Cargo", codeList);
                                        JSONObject1.append("OnboardCargo", codeMap);
                                    }
                                }
                                //添加货物
                                SideUnitView.add(JSONObject1.toString());
                                String strJson = JSONUtil.toJsonStr(SideUnitView.toString());
                                try {
                                    jsonToXml.jsonToXml2(strJson, element);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                }
                //潜艇
                if (type.equals("Submarine")) {
                    List<Element> submarineList = aircraftElement.elements("Submarine");
                    for (Element element: submarineList) {
                        if(element.element("ID").getText().equals(updateActiveUnitList.get(i).get("id").toString())){
                            element.element("Name").setText(updateActiveUnitList.get(i).get("name").toString());
                            //是否自动探测到
                            if(updateActiveUnitList.get(i).containsKey("IsAD")){
                                element.element("IsAD").setText(updateActiveUnitList.get(i).get("IsAD").toString());
                            }
                            if(updateActiveUnitList.get(i).containsKey("Lon")){
                                //坐标
                                element.element("Lon").setText(updateActiveUnitList.get(i).get("Lon").toString());
                            }
                            if(updateActiveUnitList.get(i).containsKey("Lat")){
                                element.element("Lat").setText(updateActiveUnitList.get(i).get("Lat").toString());
                            }
                            //当前朝向
                            if(updateActiveUnitList.get(i).containsKey("CH")){
                                element.element("CH").setText(updateActiveUnitList.get(i).get("CH").toString());
                            }
                        }
                    }
                }
                //地面设施
                if (type.equals("Facility")) {
                    List<Element> facilityList = aircraftElement.elements("Facility");
                    for (Element element: facilityList) {
                        if(element.element("ID").getText().equals(updateActiveUnitList.get(i).get("id").toString())){
                            element.element("Name").setText(updateActiveUnitList.get(i).get("name").toString());
                            //是否自动探测到
                            if(updateActiveUnitList.get(i).containsKey("IsAD")){
                                element.element("IsAD").setText(updateActiveUnitList.get(i).get("IsAD").toString());
                            }
                            if(updateActiveUnitList.get(i).containsKey("Lon")){
                                //坐标
                                element.element("Lon").setText(updateActiveUnitList.get(i).get("Lon").toString());
                            }
                            if(updateActiveUnitList.get(i).containsKey("Lat")){
                                element.element("Lat").setText(updateActiveUnitList.get(i).get("Lat").toString());
                            }
                            //当前朝向
                            if(updateActiveUnitList.get(i).containsKey("CH")){
                                element.element("CH").setText(updateActiveUnitList.get(i).get("CH").toString());
                            }
                            //添加货物
                            if(eachElement.element("Name").getText().equals(updateActiveUnitList.get(i).get("side").toString())){
                                //添加货物
                                JSONObject JSONObject1 = new JSONObject();
                                if(updateActiveUnitList.get(i).containsKey("OnboardCargo")){
                                    List<Element> elementList = element.elements("OnboardCargo");
                                    for (int j = 0; j < elementList.size(); j++) {
                                        //移除货物节点
                                        element.remove(elementList.get(j));
                                    }
                                    Object object = JSONUtil.parse(updateActiveUnitList.get(i).get("OnboardCargo"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("OnboardCargo", updateActiveUnitList.get(i).get("OnboardCargo"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理属性
                                        JSONArray jArray = JSONUtil.parseArray(updateActiveUnitList.get(i).get("OnboardCargo"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Cargo"));
                                        }
                                        codeMap.put("Cargo", codeList);
                                        JSONObject1.append("OnboardCargo", codeMap);
                                    }
                                }
                                //添加货物
                                SideUnitView.add(JSONObject1.toString());
                                String strJson = JSONUtil.toJsonStr(SideUnitView.toString());
                                try {
                                    jsonToXml.jsonToXml2(strJson, element);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                }
                //卫星
                if (type.equals("Satellite")) {
                    List<Element> facilityList = aircraftElement.elements("Satellite");
                    for (Element element: facilityList) {
                        if(element.element("ID").getText().equals(updateActiveUnitList.get(i).get("id").toString())){
                            element.element("Name").setText(updateActiveUnitList.get(i).get("name").toString());
                            //是否自动探测到
                            if(updateActiveUnitList.get(i).containsKey("IsAD")){
                                element.element("IsAD").setText(updateActiveUnitList.get(i).get("IsAD").toString());
                            }
                            //当前朝向
                            if(updateActiveUnitList.get(i).containsKey("CH")){
                                element.element("CH").setText(updateActiveUnitList.get(i).get("CH").toString());
                            }
                        }
                    }
                }
            }
        }
    }
    /**
      * 删除本方单元数据
      *@author xupei
      *@date 2023/6/16 15:39
      *@param
      *@return
    */
    public void deleteActiveUnits(String scenarioId, Element root,List<String> sidesList,List<Element> sideList,List<Map<String,Object>> deleteActiveUnitsList){
        if(deleteActiveUnitsList != null && deleteActiveUnitsList.size()>0){
            //单独删除
            for(Element eachElement : sideList){
                for (int i = 0; i < deleteActiveUnitsList.size(); i++) {
                    Map<String,Object> map = new HashMap<>();
                    if(eachElement.element("Name").getText().equals(deleteActiveUnitsList.get(i).get("side"))){
                        List<Element> oRBATItems = eachElement.element("ORBAT").elements("ORBATItem");
                        List<Integer> ids = new ArrayList<>();
                        //获取作战编成id
                        for (Element element:oRBATItems) {
                            if(element.attribute("ActiveUnitGUID").getValue().equals(deleteActiveUnitsList.get(i).get("id").toString())){
                                eachElement.element("ORBAT").remove(element);
                            }
                        }
                    }
                    String type = deleteActiveUnitsList.get(i).get("type").toString();
                    Element entityElement = root.element("ActiveUnits");
                    //飞机
                    if (type.equals("Aircraft")) {
                        List<Element> aircraftList = entityElement.elements("Aircraft");
                        for (Element element: aircraftList) {
                            if(element.element("ID").getText().equals(deleteActiveUnitsList.get(i).get("id").toString())){
                                entityElement.remove(element);
                            }
                        }
                    }
                    //水面舰艇
                    if (type.equals("Ship")) {
                        List<Element> shipList = entityElement.elements("Ship");
                        for (Element element: shipList) {
                            if(element.element("ID").getText().equals(deleteActiveUnitsList.get(i).get("id").toString())){
                                entityElement.remove(element);
                            }
                        }
                    }
                    //潜艇
                    if (type.equals("Submarine")) {
                        List<Element> submarineList = entityElement.elements("Submarine");
                        for (Element element: submarineList) {
                            if(element.element("ID").getText().equals(deleteActiveUnitsList.get(i).get("id").toString())){
                                entityElement.remove(element);
                            }
                        }
                    }
                    //地面设施
                    if (type.equals("Facility")) {
                        List<Element> facilityList = entityElement.elements("Facility");
                        for (Element element: facilityList) {
                            if(element.element("ID").getText().equals(deleteActiveUnitsList.get(i).get("id").toString())){
                                entityElement.remove(element);
                            }
                        }
                    }
                    //卫星
                    if (type.equals("Satellite")) {
                        List<Element> facilityList = entityElement.elements("Satellite");
                        for (Element element: facilityList) {
                            if(element.element("ID").getText().equals(deleteActiveUnitsList.get(i).get("id").toString())){
                                entityElement.remove(element);
                            }
                        }
                    }
                    ScenarioActiveUnits scenarioActiveUnits = new ScenarioActiveUnits();
                    scenarioActiveUnits.setScenarioId(Integer.valueOf(scenarioId));
                    scenarioActiveUnits.setSide(deleteActiveUnitsList.get(i).get("side").toString());
                    scenarioActiveUnitsDao.delete(scenarioActiveUnits);
                }
            }
        }else{
            //删除指定推演方的活动单元
            if(sidesList != null && sidesList.size() > 0){
                Element ActiveUnitsElement = root.element("ActiveUnits");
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
                //卫星
                List<Element> satelliteList = ActiveUnitsElement.elements("Satellite");
                //飞机
                for (Element aircraftElement : AircraftList) {
                    for (int i = 0; i < sidesList.size(); i++) {
                        if(aircraftElement.element("Side").getText().equals(sidesList.get(i))){
                            aircraftElement.getParent().remove(aircraftElement);
                        }
                    }
                }
                //水面舰艇
                for (Element shipElement : shipList) {
                    for (int i = 0; i < sidesList.size(); i++) {
                        if(shipElement.element("Side").getText().equals(sidesList.get(i))){
                            shipElement.getParent().remove(shipElement);
                        }
                    }
                }
                //潜艇
                for (Element submarineElement : SubmarineList) {
                    for (int i = 0; i < sidesList.size(); i++) {
                        if(submarineElement.element("Side").getText().equals(sidesList.get(i))){
                            submarineElement.getParent().remove(submarineElement);
                        }
                    }
                }
                //地面设施
                for (Element facilityElement : FacilityList) {
                    for (int i = 0; i < sidesList.size(); i++) {
                        if(facilityElement.element("Side").getText().equals(sidesList.get(i))){
                            facilityElement.getParent().remove(facilityElement);
                        }
                    }
                }
                //编组
                for (Element groupElement : groupList) {
                    for (int i = 0; i < sidesList.size(); i++) {
                        if(groupElement.element("Side").getText().equals(sidesList.get(i))){
                            groupElement.getParent().remove(groupElement);
                        }
                    }
                }
                //卫星
                for (Element satelliteElement : satelliteList) {
                    for (int i = 0; i < sidesList.size(); i++) {
                        if(satelliteElement.element("Side").getText().equals(sidesList.get(i))){
                            satelliteElement.getParent().remove(satelliteElement);
                        }
                    }
                }
                //删除作战编成
                for(Element eachElement : sideList){
                    for (int i = 0; i < sidesList.size(); i++) {
                        if(eachElement.element("Name").getText().equals(sidesList.get(i))){
                           // Element ORBATelement = eachElement.element("ORBAT");
                            List<Element> ORBATelement = eachElement.elements("ORBAT");
                            for (Element eachElement1 : ORBATelement) {
                                eachElement.remove(eachElement1);
                            }
//                            ORBATelement.setText("");
//                            eachElement.addElement("ORBAT").setText("");
                        }
                    }
                }
                //删除数据库中的作战编成 想定id,推演方
                for (int i = 0; i < sidesList.size(); i++) {
                    ScenarioActiveUnits scenarioActiveUnits = new ScenarioActiveUnits();
                    scenarioActiveUnits.setScenarioId(Integer.valueOf(scenarioId));
                    scenarioActiveUnits.setSide(sidesList.get(i));
                    scenarioActiveUnitsDao.delete(scenarioActiveUnits);
                }
            }
        }
    }
    /**
      *评分规则计算
      *@author xupei
      *@date 2023/6/14 9:49
      *@param
      *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    @Override
    public Map<String, Object> scoringRule(String data) {
        Map<String,Object> resultMap = new HashMap<>();
        try {
            Map<String, Object> map = JSONMAPPER.readValue(data, Map.class);
            //完胜
            String scoringTriumph = String.valueOf(map.get("Scoring_Triumph"));
            //完败
            String scoringDisaster = String.valueOf(map.get("Scoring_Disaster"));

            //平局 平局= 完胜-  四舍五入（（完胜-完败）/2）
            double dHeat = (Double.parseDouble(scoringTriumph) - Double.parseDouble(scoringDisaster)) / 2;
            BigDecimal deadHeatDecimal = new BigDecimal(Double.parseDouble(scoringTriumph) - dHeat);
            int deadHeat = deadHeatDecimal.setScale(0, RoundingMode.HALF_EVEN).intValue();
            //小胜 四舍五入（（完胜-平局）/3 +平局）
            double eOut = (Double.parseDouble(scoringTriumph) - Double.parseDouble(String.valueOf(deadHeat))) / 3;
            BigDecimal edgeOutDecimal = new BigDecimal(eOut + Double.parseDouble(String.valueOf(deadHeat)));
            int edgeOut = edgeOutDecimal.setScale(0, RoundingMode.HALF_EVEN).intValue();
            //大胜 四舍五入（（完胜-平局）*2）/3+平局
            double gVictory = ((Double.parseDouble(scoringTriumph) - Double.parseDouble(String.valueOf(deadHeat)))*2) / 3;
            BigDecimal greatVictoryDecimal = new BigDecimal(gVictory + Double.parseDouble(String.valueOf(deadHeat)));
            int greatVictory = greatVictoryDecimal.setScale(0, RoundingMode.HALF_EVEN).intValue();
            //小败 四舍五入（平局-（完胜-平局）/3)
            double sDefeat = (Double.parseDouble(scoringTriumph) - Double.parseDouble(String.valueOf(deadHeat))) / 3;
            BigDecimal smallDefeatDecimal = new BigDecimal(Double.parseDouble(String.valueOf(deadHeat)) - sDefeat);
            int smallDefeat = smallDefeatDecimal.setScale(0, RoundingMode.HALF_EVEN).intValue();
            //大败 四舍五入（平局-（（完胜-平局）*2）/3)
            double dUtterly = ((Double.parseDouble(scoringTriumph) - Double.parseDouble(String.valueOf(deadHeat)))*2) / 3;
            BigDecimal defeatUtterlyDecimal = new BigDecimal(Double.parseDouble(String.valueOf(deadHeat)) - dUtterly);
            int defeatUtterly = defeatUtterlyDecimal.setScale(0, RoundingMode.HALF_EVEN).intValue();

            resultMap.put("defeatUtterly",defeatUtterly);
            resultMap.put("smallDefeat",smallDefeat);
            resultMap.put("deadHeat",deadHeat);
            resultMap.put("edgeOut",edgeOut);
            resultMap.put("greatVictory",greatVictory);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return resultMap;
    }

    /**
      * 新增推演方数据
      * 条令和地图数据可以转成json写入-----待修改
      *@author xupei
      *@date 2023/6/13 14:25
      *@param
      *@return void
    */
    private void addSideList(List<String> sideId,List<Map<String,Object>> slist,Element root){
        for (int i = 0; i < slist.size(); i++) {
            //想定文件没有此推演方则新增
            if(!sideId.contains(slist.get(i).get("id").toString())){
                Element eachElement = root.element("Sides").addElement("Side");
                //新增判断是否选择条令
                if(slist.get(i).containsKey("Doctrine")){
                    String strJson = "["+JSONUtil.toJsonStr(slist.get(i).get("Doctrine"))+"]";
                    Element posturesModel = eachElement.addElement("Doctrine");
                    try {
                        jsonToXml.jsonToXml(strJson, posturesModel);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }else{
                    //条令初始化
                    DoctrineVo doctrineVo = new DoctrineVo();
                    Element doctrineElement = eachElement.addElement("Doctrine");
                    doctrineElement.addElement("Nukes").setText(String.valueOf(doctrineVo.getNukes()));
                    doctrineElement.addElement("Nukes_Player").setText(doctrineVo.getNukes_Player());
                    doctrineElement.addElement("WCS_Air").setText(String.valueOf(doctrineVo.getWCS_Air()));
                    doctrineElement.addElement("WCS_Air_Player").setText(doctrineVo.getWCS_Air_Player());
                    doctrineElement.addElement("WCS_Surface").setText(String.valueOf(doctrineVo.getWCS_Surface()));
                    doctrineElement.addElement("WCS_Surface_Player").setText(doctrineVo.getWCS_Surface_Player());
                    doctrineElement.addElement("WCS_Submarine").setText(String.valueOf(doctrineVo.getWCS_Submarine()));
                    doctrineElement.addElement("WCS_Submarine_Player").setText(doctrineVo.getWCS_Submarine_Player());
                    doctrineElement.addElement("WCS_Land").setText(String.valueOf(doctrineVo.getWCS_Land()));
                    doctrineElement.addElement("WCS_Player_Land").setText(doctrineVo.getWCS_Player_Land());
                    doctrineElement.addElement("IPCWA").setText(String.valueOf(doctrineVo.getIPCWA()));
                    doctrineElement.addElement("IPCWA_Player").setText(doctrineVo.getIPCWA_Player());
                    doctrineElement.addElement("WinchesterShotgunRTB").setText(String.valueOf(doctrineVo.getWinchesterShotgunRTB()));
                    doctrineElement.addElement("WinchesterShotgunRTB_Player").setText(doctrineVo.getWinchesterShotgunRTB_Player());
                    doctrineElement.addElement("BingoJokerRTB").setText(String.valueOf(doctrineVo.getBingoJokerRTB()));
                    doctrineElement.addElement("BingoJokerRTB_Player").setText(doctrineVo.getBingoJokerRTB_Player());
                    doctrineElement.addElement("JettisonOrdnance").setText(String.valueOf(doctrineVo.getJettisonOrdnance()));
                    doctrineElement.addElement("JettisonOrdnance_Player").setText(doctrineVo.getJettisonOrdnance_Player());
                    doctrineElement.addElement("HoldFireInADIZEdit").setText(doctrineVo.getHoldFireInADIZEdit());
                    doctrineElement.addElement("HoldFireInADIZ").setText(doctrineVo.getHoldFireInADIZ());
                    doctrineElement.addElement("HoldFireInADIZRadius").setText(String.valueOf(doctrineVo.getHoldFireInADIZRadius()));
                    doctrineElement.addElement("BTAT").setText(String.valueOf(doctrineVo.getBTAT()));
                    doctrineElement.addElement("BTAT_Player").setText(doctrineVo.getBTAT_Player());
                    doctrineElement.addElement("AE").setText(String.valueOf(doctrineVo.getAE()));
                    doctrineElement.addElement("AE_Player").setText(doctrineVo.getAE_Player());
                    doctrineElement.addElement("MS").setText(String.valueOf(doctrineVo.getMS()));
                    doctrineElement.addElement("MS_Player").setText(doctrineVo.getMS_Player());
                    doctrineElement.addElement("GS").setText(String.valueOf(doctrineVo.getGS()));
                    doctrineElement.addElement("GS_Player").setText(doctrineVo.getGS_Player());
                    doctrineElement.addElement("UR").setText(String.valueOf(doctrineVo.getUR()));
                    doctrineElement.addElement("UR_Player").setText(doctrineVo.getUR_Player());
                    doctrineElement.addElement("RS").setText(String.valueOf(doctrineVo.getRS()));
                    doctrineElement.addElement("RS_Player").setText(doctrineVo.getRS_Player());
                    doctrineElement.addElement("ST").setText(String.valueOf(doctrineVo.getST()));
                    doctrineElement.addElement("ST_Player").setText(doctrineVo.getST_Player());
                    doctrineElement.addElement("SAM_ASUW").setText(String.valueOf(doctrineVo.getSAM_ASUW()));
                    doctrineElement.addElement("SAM_ASUW_Player").setText(doctrineVo.getSAM_ASUW_Player());
                    doctrineElement.addElement("E_Radar").setText(String.valueOf(doctrineVo.getE_Radar()));
                    doctrineElement.addElement("E_Sonar").setText(String.valueOf(doctrineVo.getE_Sonar()));
                    doctrineElement.addElement("E_OECM").setText(String.valueOf(doctrineVo.getE_OECM()));
                    doctrineElement.addElement("QuickTurnAround").setText(String.valueOf(doctrineVo.getQuickTurnAround()));
                    doctrineElement.addElement("QTA_Player").setText(doctrineVo.getQTA_Player());
                    doctrineElement.addElement("AirOpsTempo").setText(String.valueOf(doctrineVo.getAirOpsTempo()));
                    doctrineElement.addElement("AirOpsTempo_Player").setText(doctrineVo.getAirOpsTempo_Player());
                    doctrineElement.addElement("BingoJoker").setText(String.valueOf(doctrineVo.getBingoJoker()));
                    doctrineElement.addElement("BingoJoker_Player").setText(doctrineVo.getBingoJoker_Player());
                    doctrineElement.addElement("WinchesterShotgun").setText(String.valueOf(doctrineVo.getWinchesterShotgun()));
                    doctrineElement.addElement("WinchesterShotgun_Player").setText(doctrineVo.getWinchesterShotgun_Player());
                    doctrineElement.addElement("WithdrawDamageThreshold").setText(String.valueOf(doctrineVo.getWithdrawDamageThreshold()));
                    doctrineElement.addElement("WithdrawFuelThreshold").setText(String.valueOf(doctrineVo.getWithdrawFuelThreshold()));
                    doctrineElement.addElement("WithdrawAttackThreshold").setText(String.valueOf(doctrineVo.getWithdrawAttackThreshold()));
                    doctrineElement.addElement("WithdrawDefenceThreshold").setText(String.valueOf(doctrineVo.getWithdrawDefenceThreshold()));
                    doctrineElement.addElement("RedeployDamageThreshold").setText(String.valueOf(doctrineVo.getRedeployDamageThreshold()));
                    doctrineElement.addElement("RedeployFuelThreshold").setText(String.valueOf(doctrineVo.getRedeployFuelThreshold()));
                    doctrineElement.addElement("RedeployAttackThreshold").setText(String.valueOf(doctrineVo.getRedeployAttackThreshold()));
                    doctrineElement.addElement("RedeployDefenceThreshold").setText(String.valueOf(doctrineVo.getRedeployDefenceThreshold()));
                    doctrineElement.addElement("IgnoreEMCONUnderAttack").setText(String.valueOf(doctrineVo.getIgnoreEMCONUnderAttack()));
                    doctrineElement.addElement("IgnoreEMCONUnderAttack_Player").setText(doctrineVo.getIgnoreEMCONUnderAttack_Player());
                    doctrineElement.addElement("UseTorpedoesKinematicRange").setText(String.valueOf(doctrineVo.getUseTorpedoesKinematicRange()));
                    doctrineElement.addElement("UseTorpedoesKinematicRange_Player").setText(doctrineVo.getUseTorpedoesKinematicRange_Player());
                    doctrineElement.addElement("RefuelAllies").setText(String.valueOf(doctrineVo.getRefuelAllies()));
                    doctrineElement.addElement("RefuelAllies_Player").setText(doctrineVo.getRefuelAllies_Player());
                    doctrineElement.addElement("AvoidContact").setText(String.valueOf(doctrineVo.getAvoidContact()));
                    doctrineElement.addElement("AvoidContact_Player").setText(doctrineVo.getAvoidContact_Player());
                    doctrineElement.addElement("DiveWhenThreatsDetected").setText(String.valueOf(doctrineVo.getDiveWhenThreatsDetected()));
                    doctrineElement.addElement("DiveWhenThreatsDetected_Player").setText(doctrineVo.getDiveWhenThreatsDetected_Player());
                    doctrineElement.addElement("RechargePercentagePatrol").setText(String.valueOf(doctrineVo.getRechargePercentagePatrol()));
                    doctrineElement.addElement("RechargePercentagePatrol_Player").setText(doctrineVo.getRechargePercentagePatrol_Player());
                    doctrineElement.addElement("RechargePercentageAttack").setText(String.valueOf(doctrineVo.getRechargePercentageAttack()));
                    doctrineElement.addElement("RechargePercentageAttack_Player").setText(doctrineVo.getRechargePercentageAttack_Player());
                    doctrineElement.addElement("AIPUsage").setText(String.valueOf(doctrineVo.getAIPUsage()));
                    doctrineElement.addElement("AIPUsage_Player").setText(doctrineVo.getAIPUsage_Player());
                    doctrineElement.addElement("DippingSonar").setText(String.valueOf(doctrineVo.getDippingSonar()));
                    doctrineElement.addElement("DippingSonar_Player").setText(doctrineVo.getDippingSonar_Player());
                    doctrineElement.addElement("WeaponryWaitTime").setText(String.valueOf(doctrineVo.getWeaponryWaitTime()));
                    doctrineElement.addElement("IsConsistenWithSuperiors").setText(doctrineVo.getIsConsistenWithSuperiors());
                }
                //地图初始化
                MapProfileVo mapProfileVo = new MapProfileVo();
                Element mapProfileElement = eachElement.addElement("MapProfile");
                mapProfileElement.addElement("Name").setText(mapProfileVo.getName());
                mapProfileElement.addElement("ShowLatLonGrid").setText(mapProfileVo.getShowLatLonGrid());
                mapProfileElement.addElement("Layer_BMNG").setText(mapProfileVo.getLayer_BMNG());
                mapProfileElement.addElement("Layer_Relief").setText(mapProfileVo.getLayer_Relief());
                mapProfileElement.addElement("Layer_Simple").setText(mapProfileVo.getLayer_Simple());
                mapProfileElement.addElement("Layer_Borders").setText(mapProfileVo.getLayer_Borders());
                mapProfileElement.addElement("Layer_Placenames").setText(mapProfileVo.getLayer_Placenames());
                mapProfileElement.addElement("DayNightLighting").setText(mapProfileVo.getDayNightLighting());
                mapProfileElement.addElement("RSVisible_AASensor").setText(String.valueOf(mapProfileVo.getRSVisible_AASensor()));
                mapProfileElement.addElement("RSVisible_ASSensor").setText(String.valueOf(mapProfileVo.getRSVisible_ASSensor()));
                mapProfileElement.addElement("RSVisible_ASWSensor").setText(String.valueOf(mapProfileVo.getRSVisible_ASWSensor()));
                mapProfileElement.addElement("RSVisible_AAWeapon").setText(String.valueOf(mapProfileVo.getRSVisible_AAWeapon()));
                mapProfileElement.addElement("RSVisible_ASWeapon").setText(String.valueOf(mapProfileVo.getRSVisible_ASWeapon()));
                mapProfileElement.addElement("RSVisible_AGWeapon").setText(String.valueOf(mapProfileVo.getRSVisible_AGWeapon()));
                mapProfileElement.addElement("RSVisible_ASWWeapon").setText(String.valueOf(mapProfileVo.getRSVisible_ASWWeapon()));
                mapProfileElement.addElement("MergeRangeSymbols").setText(mapProfileVo.getMergeRangeSymbols());
                mapProfileElement.addElement("ShowNonFriendly").setText(mapProfileVo.getShowNonFriendly());
                mapProfileElement.addElement("ShowTargetingVectors").setText(String.valueOf(mapProfileVo.getShowTargetingVectors()));
                mapProfileElement.addElement("ShowDatalinks").setText(String.valueOf(mapProfileVo.getShowDatalinks()));
                mapProfileElement.addElement("ShowDatablocks").setText(String.valueOf(mapProfileVo.getShowDatablocks()));
                mapProfileElement.addElement("ShowIlluminationVectors").setText(String.valueOf(mapProfileVo.getShowIlluminationVectors()));
                mapProfileElement.addElement("ShowContactEmissions").setText(String.valueOf(mapProfileVo.getShowContactEmissions()));
                mapProfileElement.addElement("ShowContactEmissions_Details").setText(String.valueOf(mapProfileVo.getShowContactEmissions_Details()));
                mapProfileElement.addElement("ViewMode").setText(String.valueOf(mapProfileVo.getViewMode()));
                mapProfileElement.addElement("GodsEye").setText(mapProfileVo.getGodsEye());
                //id
                eachElement.addElement("ID").setText(slist.get(i).get("id").toString());
                //名称
                eachElement.addElement("Name").setText(slist.get(i).get("name").toString());
                //集体反应
                eachElement.addElement("CollectiveResponsibility").setText(slist.get(i).get("CollectiveResponsibility").toString());
                //认知水平
                eachElement.addElement("AwarenessLevel").setText(slist.get(i).get("AwarenessLevel").toString());
                //训练水平
                eachElement.addElement("Prof").setText(slist.get(i).get("Prof").toString());
                //推演方颜色
                eachElement.addElement("Color").setText(slist.get(i).get("Color").toString());
                //友方颜色
                eachElement.addElement("FriendlyColor").setText(slist.get(i).get("FriendlyColor").toString());
                //中立方颜色
                eachElement.addElement("NeutralColor").setText(slist.get(i).get("NeutralColor").toString());
                //非友方颜色
                eachElement.addElement("UnfriendlyColor").setText(slist.get(i).get("UnfriendlyColor").toString());
                //敌对方颜色
                eachElement.addElement("HostileColor").setText(slist.get(i).get("HostileColor").toString());
                //只由计算机扮演
                eachElement.addElement("IsAIOnly").setText(slist.get(i).get("IsAIOnly").toString());
                //自动跟踪单元CATC
                eachElement.addElement("CATC").setText(slist.get(i).get("CATC").toString());
                //包ID
                eachElement.addElement("PackageID").setText("0");
                //总共探测到目标的数目
                eachElement.addElement("ContactAutoIncrement").setText("0");
                //推演方分数
                eachElement.addElement("TotalScore").setText("0");
                //相机高度
                eachElement.addElement("CameraAlt").setText("15000");
                eachElement.addElement("MultiBaseCooperateList").setText("");
                eachElement.addElement("MapLabelList").setText("");
                eachElement.addElement("NetWorks").setText("");
                eachElement.addElement("ThreatOrEvaluationSide").setText("0");
                //完胜
//                eachElement.addElement("Scoring_Triumph").setText(slist.get(i).get("Scoring_Triumph").toString());
                //完败
//                eachElement.addElement("Scoring_Disaster").setText(slist.get(i).get("Scoring_Disaster").toString());
                //对抗关系
                try {
                    String strJson = "["+JSONUtil.toJsonStr(slist.get(i).get("Postures"))+"]";
                    Element posturesModel = eachElement.addElement("Postures");
                    jsonToXml.jsonToXml(strJson, posturesModel);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
      *生成想定文件并上传文件
      *@author xupei
      *@date 2023/6/8 10:32
      *@param
      *@return void
    */
    private void createScenarioXml(String scenarioId, Document document) {
        try {
            //获取项目路径
            File filepath = new File(ResourceUtils.getURL("").getPath());
            String pathStr = filepath.getAbsolutePath();
            String newPath = pathStr.substring(0, 2);
            //创建想定目录
            File folder = new File(newPath + "/ScenarioFile");
            if(!folder.exists() && !folder.isDirectory()){
                folder.mkdirs();
            }
            // 查询想定名称
            ScenarioSearchParam scenarioSearchParam = new ScenarioSearchParam();
            scenarioSearchParam.setScenarioid(Integer.valueOf(scenarioId));
            List<HashMap<String, Object>> data = scenarioDao.getScenarioData(scenarioSearchParam, 0, 10, "admin");
            String scenarioname = data.get(0).get("scenarioname").toString();
            OutputFormat format = OutputFormat.createPrettyPrint();
            format.setEncoding("UTF-8"); // 指定XML编码
            format.setExpandEmptyElements(true);//自动添加闭合标签
            document.setXMLEncoding("UTF-8");
            //指定文件路径，名字，格式
            XMLWriter writer = new XMLWriter(new FileOutputStream(new File(newPath + File.separator + "/ScenarioFile/" + scenarioname + ".xml")), format);
            writer.write(document);
            writer.close();
            File file = new File(newPath + File.separator + "/ScenarioFile/" + scenarioname + ".xml");
            String fileStr = this.convertInputStreamToString(new FileInputStream(file));
            // File 转 MultipartFile
            MultipartFile multipartFile = new MockMultipartFile(scenarioname + ".xml",new FileInputStream(newPath + File.separator + "/ScenarioFile/" + scenarioname + ".xml"));
            //更新想定信息
            this.updateScenarioInfo(multipartFile,Integer.valueOf(scenarioId));

            ScenarioContent content = new ScenarioContent();
            content.setScenStream(fileStr);
            content.setScenarioId(Integer.valueOf(scenarioId));
            content.setFileSuffix("xml");
            int num = scenarioDao.updateScenStreamById(content);
            //更新成功后删除文件
//            if(num > 0){
//                file.delete();
//            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
      * 更新想定信息、任务简述、作战任务及作战编成
      *@author xupei
      *@date 2023/6/15 14:58
      *@param
      *@return void
    */
    public void updateScenarioInfo(MultipartFile uploadFile,Integer scenarioId){
        // 去除html标签的正则表达式
        Pattern htmlPattern = Pattern.compile("<[^>]+>");
        //特殊处理
        String special ="p, li \\{ white-space: pre-wrap; \\}";
        try {
            String fileSubffix = uploadFile.getName().substring(uploadFile.getName().lastIndexOf(".")+1);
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

            // 2020-11-10 邓康欣 想定年代解析,以下都为C#解析逻辑
            Long startTime = Long.valueOf(root.element("StartTime").getText());
            if (startTime > 4611686018427400000L) {
                startTime -= 4611686018427400000L;
            }
            // 去除后四位的“0”，变成毫秒
            startTime /= 10000;
            // java中用的是unix时间戳，是从1970年开始计算毫秒数，因此减去公元元年到1970年之间的微秒数
            startTime -= 62135596800000L;
            Date date = new Date(startTime);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            String yearStr = String.valueOf(calendar.get(Calendar.YEAR));
            String yearCode = scenarioDao.getTypecode("SCENARIOYEAR", yearStr);
            if (null == yearCode) {
                // 如果数据库中不存在同名的枚举数据，则把想定年代信息插入数据库
                scenarioDao.insertScenarioType("SCENARIOYEAR", yearStr,"1");
                scenarioSearchParam.setScenyearid(scenarioDao.getTypecode("SCENARIOYEAR", yearStr));
            } else {
                // 存在，则不插入，直接用原来的typeCode
                scenarioSearchParam.setScenyearid(yearCode);
            }
            // 想定名称
//            String title = root.element(TITLE).getText();
            String title = uploadFile.getName();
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
            Double duration = Double.valueOf(root.element("Duration").getText());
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
            scenarioSearchParam.setModifytime(new Date());

            // 插入scenarioinfo表
            scenarioDao.updateScenarById(scenarioSearchParam);
            String scenDescription = root.element("Description").getText();
            // 解析任务简报和作战任务
            List<ScenarioMission> missionList = new ArrayList<>();
            if (sideList.size() > 0) {
                for (Element eachElement : sideList) {
                    ScenarioActiveUnits scenarioActiveUnits = new ScenarioActiveUnits();
                    scenarioActiveUnits.setScenarioId(scenarioId);
                    scenarioActiveUnits.setSide(eachElement.elementText("Name"));

                    ScenarioMission eachMission = new ScenarioMission();
                    eachMission.setScenarioId(scenarioId);
                    eachMission.setSide(eachElement.elementText("Name"));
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
                                                    map2.put("AirPropertyCodes",airPropertyCodesObject.get("AirPropertyCodes"));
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

                                                Integer num = scenarioActiveUnitsDao.selectCount(scenarioActiveUnits);
                                                if(num > 0){
                                                    scenarioActiveUnitsDao.updateActiveUnitsById(scenarioActiveUnits);
                                                }else{
                                                    scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                                }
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
                                                    map2.put("ShipPropertyCodes",shipPropertyCodesObject.get("ShipPropertyCodes"));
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

                                                Integer num = scenarioActiveUnitsDao.selectCount(scenarioActiveUnits);
                                                if(num > 0){
                                                    scenarioActiveUnitsDao.updateActiveUnitsById(scenarioActiveUnits);
                                                }else{
                                                    scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                                }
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
                                                if(submarineElement.element("SubPerformance") != null){
                                                    String submarinePerformance = xmlToJson.nodeToString(submarineElement.element("SubPerformance"));
                                                    JSONObject submarinePerformanceObject = xmlToJson.convert(submarinePerformance);
                                                    map2.put("SubPerformance",submarinePerformanceObject.get("SubPerformance"));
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
                                                    map2.put("SubmarinePropertyCodes",submarinePropertyCodesObject.get("SubmarinePropertyCodes"));
                                                }
                                                //父节点
                                                if(submarineElement.element("ActiveUnit_DockingOps") != null){
                                                    Element airOpsElement = submarineElement.element("ActiveUnit_DockingOps");
                                                    if(airOpsElement.elementText("CHU") != null){
                                                        scenarioActiveUnits.setParentId(airOpsElement.elementText("CHU"));
                                                    }
                                                }
                                                map2.put("ID",activeUnitGUID);
                                                map2.put("DBGUID",submarineElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitEntityCompoennts(JSONUtil.parseObj(map2,false).toString());

                                                //删除组件节点和基本信息节点
                                                submarineElement.remove(submarineElement.element("SubPerformance"));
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

                                                Integer num = scenarioActiveUnitsDao.selectCount(scenarioActiveUnits);
                                                if(num > 0){
                                                    scenarioActiveUnitsDao.updateActiveUnitsById(scenarioActiveUnits);
                                                }else{
                                                    scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                                }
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
                                                scenarioActiveUnits.setPointCA(facilityElement.elementText("CA") == null ?"0":facilityElement.elementText("CA"));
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
                                                Integer num = scenarioActiveUnitsDao.selectCount(scenarioActiveUnits);
                                                if(num > 0){
                                                    scenarioActiveUnitsDao.updateActiveUnitsById(scenarioActiveUnits);
                                                }else{
                                                    scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                                }
                                            }
                                        }
                                    }
                                    //编组
                                    if (groupList.size() > 0) {
                                        for (Element groupElement : groupList) {
                                            if(activeUnitGUID.equals(groupElement.elementText("ID"))){
//                                                Map<String,Object> map2 = new HashMap<>();
//                                                Map<String,Object> map3 = new HashMap<>();
                                                Map<String,Object> doctrineMap = new HashMap<>();
                                                scenarioActiveUnits.setActiveUnitsName(groupElement.elementText("Name"));
                                                scenarioActiveUnits.setPointLon(groupElement.elementText("Lon"));
                                                scenarioActiveUnits.setPointLat(groupElement.elementText("Lat"));
                                                scenarioActiveUnits.setPointCA(groupElement.elementText("CA"));
                                                scenarioActiveUnits.setGuid(groupElement.elementText("DBGUID"));
                                                scenarioActiveUnits.setUnitId(activeUnitGUID);
                                                scenarioActiveUnits.setType("Group");
                                                Integer num = scenarioActiveUnitsDao.selectCount(scenarioActiveUnits);
                                                if(num > 0){
                                                    scenarioActiveUnitsDao.updateActiveUnitsById(scenarioActiveUnits);
                                                }else{
                                                    scenarioActiveUnitsDao.insert(scenarioActiveUnits);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    /**
     * 单元导入/导出，导入数据库
     *
     *@author xupei
     *@date 2023/6/20 14:28
     *@param
     *@return
     */
    @Override
    public List<HashMap<String, Object>> queryDeployTreeInfo(String nodeId) {
        List<HashMap<String, Object>> res = new ArrayList<>();
        res = deployDataDao.getDeployTreeOfDFMenuByNodeId(nodeId);
        for (int j = 0; j <res.size(); j++) {
            res.get(j).put("beDir",true);
        }
        return res;
    }
    /**
      *查询部署目录下的实体信息
      *@author xupei
      *@date 2023/7/13 15:16
      *@param
      *@return java.util.List<java.util.HashMap<java.lang.String,java.lang.Object>>
    */
    @Override
    public List<HashMap<String, Object>> queryDeployInfo(String nodeId) {
        List<HashMap<String, Object>>  list = deployDataDao.getDeployTreeOfHRMenuByNodeId(nodeId);
        return list;
    }

    /**
     *将所选单元/编组保存到数据库
     *@author xupei
     *@date 2023/6/20 15:18
     *@param
     *@return boolean
     */
    @Override
    public boolean addUnitToDataBase(DeployfileVo deployfileVo) {
        //添加目录
        Deployfile dbDeployfile1 = deployfileMapper.selectByPrimaryKey(deployfileVo.getParentdirguid());
        Deployfile dbDeployfile2 = new Deployfile();

        dbDeployfile2.setValiduntil(deployfileVo.getValiduntil());
        dbDeployfile2.setValidfrom(deployfileVo.getValidfrom());
        dbDeployfile2.setParentdirguid(deployfileVo.getParentdirguid());
        dbDeployfile2.setComments(deployfileVo.getComments());
        dbDeployfile2.setParentdirid(dbDeployfile1.getId());
        dbDeployfile2.setGuid(UUID.randomUUID().toString());
        dbDeployfile2.setDeployfilename(deployfileVo.getDeployfilename());
        dbDeployfile2.setCreateUser("admin");

        int n = deployfileMapper.addDir(dbDeployfile2);

        //添加db_hostedrecords
        DbHostedrecords record = new DbHostedrecords();

        record.setGuid(UUID.randomUUID().toString());
        record.setMember_guid(UUID.randomUUID().toString());
        Deployfile dbDeployfile = deployfileMapper.selectByPrimaryKey(dbDeployfile2.getGuid());
        record.setParentid(dbDeployfile.getId());
        record.setCreateUser("admin");
        record.setAltitude(deployfileVo.getAltitude());
        record.setIsshow(deployfileVo.getIsshow());
        record.setLatitude(deployfileVo.getLatitude());
        record.setLongitude(deployfileVo.getLongitude());
        record.setMember_dbguid(deployfileVo.getMember_dbguid());
        record.setMember_dbid(deployfileVo.getMember_dbid());
        record.setMembername(deployfileVo.getMembername());
        record.setMembertype(deployfileVo.getMembertype());
        record.setOrientation(deployfileVo.getOrientation());
        record.setParentgroupname(deployfileVo.getParentgroupname());
        record.setParentguid(dbDeployfile.getGuid());
        record.setLoadoutGuid(deployfileVo.getLoadoutguid());

        int m = dbHostedrecordsMapper.insertSelective(record);

        if(n > 0 && m > 0){
            return true;
        }else{
            return false;
        }
    }
    /**
      *将所选单元/编组保存到文件
      *@author xupei
      *@date 2023/6/21 9:23
      *@param
      *@return java.io.File
    */
    @Override
    public String downLoadFile(DeployfileVo deployfileVo) {
        List<Map<String,Object>> list = new ArrayList<>();
        //查询记录
        int id = dbHostedrecordsMapper.selectMaxId();
        Map<String,Object> dbHostedrecordsMap = new HashMap<>();
        //获取当前最大id+5
        dbHostedrecordsMap.put("Member_DBID",id + 5);
        dbHostedrecordsMap.put("Member_GUID",deployfileVo.getMember_dbguid());
        dbHostedrecordsMap.put("MemberType",deployfileVo.getMembertype());
        dbHostedrecordsMap.put("MemberName",deployfileVo.getMembername());
        dbHostedrecordsMap.put("ParentGroupName",deployfileVo.getParentgroupname());
        dbHostedrecordsMap.put("Longitude",deployfileVo.getLongitude());
        dbHostedrecordsMap.put("Latitude",deployfileVo.getLatitude());
        dbHostedrecordsMap.put("Altitude",deployfileVo.getAltitude());
        dbHostedrecordsMap.put("LoadoutID",0);
        dbHostedrecordsMap.put("LoadoutDBGUID",deployfileVo.getLoadoutguid() == null ? "0 ":deployfileVo.getLoadoutguid());
        dbHostedrecordsMap.put("Orientation",0.0);
        dbHostedrecordsMap.put("HostedAircraftRecords",new ArrayList<>());
        list.add(dbHostedrecordsMap);
        Map<String,Object> map = new HashMap<>();
        map.put("DB_ID",0);
        map.put("FormatVersion",0);
        map.put("MemberRecords",list);
        map.put("ValidFrom",deployfileVo.getValidfrom());
        map.put("ValidUntil",deployfileVo.getValiduntil());
        map.put("Name",deployfileVo.getDeployfilename());
        map.put("Comments",deployfileVo.getComments());
        String str = JSONUtil.parseObj(map, false).toString();
        return str;
    }
    /**
      *从文件中加载单元/编组
      *@author xupei
      *@date 2023/6/21 11:57
     *@return void
     * @param
    */
    @Override
    public List<Map> importFile(MultipartFile uploadFile) {
        File file = MultipartFileToFile(uploadFile);
        List<Map> list = new ArrayList<>();
        try{
            FileReader fileReader = new FileReader(file);
            String result = fileReader.readString();
            JSONObject jsonObject = JSONUtil.parseObj(result);
            JSONArray jsonArray = (JSONArray) jsonObject.get("MemberRecords");
            list = JSONUtil.toList(jsonArray,Map.class);
        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }
    /**
      * 添加实体及组件
      *@author xupei
      *@date 2023/6/21 13:57
      *@param
      *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    public List<Map<String,Object>> assembleEntityData(String guid,String type){
        List<Map<String,Object>> list = new ArrayList<>();
        //飞机
        if(type.equals("Aircraft")){
            Map<String,Object> map = new HashMap<>();
            Dataaircraft dataaircraft = dataaircraftMapper.selectByPrimaryKey(guid);
            //传感器
            List<Datasensor> datasensorList = new ArrayList<>();
            List<Dataaircraftsensors> dataaircraftsensors= dataaircraftsensorsMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < dataaircraftsensors.size(); i++) {
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(dataaircraftsensors.get(i).getComponentguid());
                datasensorList.add(datasensor);
            }
            //挂架
            List<Map<String,Object>> datamountList = new ArrayList<>();
            List<Dataaircraftmounts> dataaircraftmountsList = dataaircraftmountsMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < dataaircraftmountsList.size(); i++) {
                Map<String,Object> map1 = new HashMap<>();
                Map<String,Object> objectMap = datamountMapper.selectByGuid(dataaircraftmountsList.get(i).getComponentguid());
                //传感器
                List<Datamountsensors> datamountsensorsList= datamountsensorsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                objectMap.put("Sensors",datamountsensorsList);
                //武器
                List<Datamountweapons> datamountweaponsList = datamountweaponsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                //武器记录
                for (int j = 0; j < datamountweaponsList.size(); j++) {
                    HashMap<String,String> ww = getBasicDataDao.getWeaponRecordOverallData(datamountweaponsList.get(j).getComponentguid(),"admin");
                    objectMap.put("mw",ww);
                }
                //弹药库
                List<Datamountmagazineweapons> datamountmagazineweaponsList = datamountmagazineweaponsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                //武器记录
                for (int j = 0; j < datamountmagazineweaponsList.size(); j++) {
                    HashMap<String,String> ww = getBasicDataDao.getWeaponRecordOverallData(datamountmagazineweaponsList.get(j).getComponentguid(),"admin");
                    objectMap.put("mww",ww);
                }
                //通信数据链
                List<Datamountcomms> datamountcommsList = datamountcommsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                for (int j = 0; j < datamountcommsList.size(); j++) {
                    Datacomm datacomm = datacommMapper.selectByPrimaryKey(datamountcommsList.get(j).getComponentguid());
                    objectMap.put("CommDevices",datacomm);
                }
                datamountList.add(objectMap);
            }
            //挂载
            List<Map<String,Object>> dataloadoutList = new ArrayList<>();
            List<Dataaircraftloadouts> dataaircraftloadoutsList = dataaircraftloadoutsMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < dataaircraftloadoutsList.size(); i++) {
                Map<String,Object> objectMap = dataloadoutMapper.selectByGuid(dataaircraftloadoutsList.get(i).getComponentguid());
                List<Dataloadoutweapons> dataloadoutweaponsList= dataloadoutweaponsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                objectMap.put("Weaps",dataloadoutweaponsList);
                dataloadoutList.add(objectMap);
            }
            //通信数据链
            List<Dataaircraftcomms> dataaircraftcommsList = dataaircraftcommsMapper.selectByPrimaryKey(guid);
            //信号特征数据
            List<Dataaircraftsignatures> dataaircraftsignaturesList = dataaircraftsignaturesMapper.selectByPrimaryKey(guid);
            //属性数据
            List<Dataaircraftcodes> dataaircraftcodesList= dataaircraftcodesMapper.selectByPrimaryKey(guid);
            //推进系统数据
            List<Dataaircraftpropulsion> dataaircraftpropulsionList = dataaircraftpropulsionMapper.selectByPrimaryKey(guid);
            //燃油数据
            List<Dataaircraftfuel> dataaircraftfuelList = dataaircraftfuelMapper.selectByPrimaryKey(guid);
            //航空保障设施数据
            List<Datahostairaircraftfacilities> datahostairaircraftfacilitiesList = datahostairaircraftfacilitiesMapper.selectByPrimaryKey(guid);
            //有效目标数据
            List<Dataaircrafttargets> dataaircrafttargetsList = dataaircrafttargetsMapper.selectByPrimaryKey(guid);
            map.put("AirPerformance",dataaircraft);
            map.put("Sensors",datasensorList);
            map.put("Mounts",datamountList);
            map.put("Loadout",dataloadoutList);
            map.put("Comms",dataaircraftcommsList);
            map.put("XSections",dataaircraftsignaturesList);
            map.put("AirPropertyCodes",dataaircraftcodesList);
            map.put("Propulsion",dataaircraftpropulsionList);
            map.put("Fuel",dataaircraftfuelList);
            map.put("AirFacilities",datahostairaircraftfacilitiesList);
            map.put("CWeaponTargets",dataaircrafttargetsList);
            list.add(map);
        }
        //潜艇
        if(type.equals("Submarine")){
            Map<String,Object> map = new HashMap<>();
            Datasubmarine dataSubmarine = datasubmarineMapper.selectByPrimaryKey(guid);
            //传感器
            List<Datasensor> datasensorList = new ArrayList<>();
            List<Datasubmarinesensors> dataSubmarinesensors = datasubmarinesensorsMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < dataSubmarinesensors.size(); i++) {
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(dataSubmarinesensors.get(i).getComponentguid());
                datasensorList.add(datasensor);
            }
            //航空保障设施数据
            List<Datasubmarineaircraftfacilities> dataSubmarineaircraftfacilitiesList = datasubmarineaircraftfacilitiesMapper.selectByPrimaryKey(guid);
            //挂架
            List<Map<String,Object>> datamountList = new ArrayList<>();
            List<Datasubmarinemounts> dataSubmarinemountsList = datasubmarinemountsMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < dataSubmarinemountsList.size(); i++) {
                Map<String,Object> map1 = new HashMap<>();
                Map<String,Object> objectMap = datamountMapper.selectByGuid(dataSubmarinemountsList.get(i).getComponentguid());
                //传感器
                List<Datamountsensors> datamountsensorsList= datamountsensorsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                objectMap.put("Sensors",datamountsensorsList);
                //武器
                List<Datamountweapons> datamountweaponsList = datamountweaponsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                //武器记录
                for (int j = 0; j < datamountweaponsList.size(); j++) {
                    HashMap<String,String> ww = getBasicDataDao.getWeaponRecordOverallData(datamountweaponsList.get(j).getComponentguid(),"admin");
                    objectMap.put("mw",ww);
                }
                //弹药库
                List<Datamountmagazineweapons> datamountmagazineweaponsList = datamountmagazineweaponsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                //武器记录
                for (int j = 0; j < datamountmagazineweaponsList.size(); j++) {
                    HashMap<String,String> ww = getBasicDataDao.getWeaponRecordOverallData(datamountmagazineweaponsList.get(j).getComponentguid(),"admin");
                    objectMap.put("mww",ww);
                }
                //通信数据链
                List<Datamountcomms> datamountcommsList = datamountcommsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                for (int j = 0; j < datamountcommsList.size(); j++) {
                    Datacomm datacomm = datacommMapper.selectByPrimaryKey(datamountcommsList.get(j).getComponentguid());
                    objectMap.put("CommDevices",datacomm);
                }
                datamountList.add(objectMap);
            }
            //弹药库
            List<Datamagazine> datamagazineList = new ArrayList<>();
            List<Datasubmarinemagazines> dataSubmarinemagazinesList= datasubmarinemagazinesMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < dataSubmarinemagazinesList.size(); i++) {
                Datamagazine datamagazine = datamagazineMapper.selectByPrimaryKey(dataSubmarinemagazinesList.get(i).getComponentguid());
                datamagazineList.add(datamagazine);
            }
            //通信数据链
            List<Datasubmarinecomms> dataSubmarinecommsList= datasubmarinecommsMapper.selectByPrimaryKey(guid);
            //信号特征数据
            List<Datasubmarinesignatures> dataSubmarinesignaturesList = datasubmarinesignaturesMapper.selectByPrimaryKey(guid);
            //属性数据
            List<Datasubmarinecodes> dataSubmarinecodesList = datasubmarinecodesMapper.selectByPrimaryKey(guid);
            //推进系统数据
            List<Datasubmarinepropulsion> dataSubmarinepropulsionList = datasubmarinepropulsionMapper.selectByPrimaryKey(guid);
            //燃油数据
            List<Datasubmarinefuel> dataSubmarinefuelList = datasubmarinefuelMapper.selectByPrimaryKey(guid);
            //停靠设施
            List<Datasubmarinedockingfacilities> dataSubmarinedockingfacilitiesList = datasubmarinedockingfacilitiesMapper.selectByPrimaryKey(guid);

            map.put("SubPerformance",dataSubmarine);
            map.put("Sensors",datasensorList);
            map.put("AirFacilities",dataSubmarineaircraftfacilitiesList);
            map.put("Mounts",datamountList);
            map.put("Magazines",datamagazineList);
            map.put("Comms",dataSubmarinecommsList);
            map.put("XSections",dataSubmarinesignaturesList);
            map.put("SubPropertyCodes",dataSubmarinecodesList);
            map.put("Propulsion",dataSubmarinepropulsionList);
            map.put("Fuel",dataSubmarinefuelList);
            map.put("DockFacilities",dataSubmarinedockingfacilitiesList);
            list.add(map);
        }
        //水面舰艇
        if(type.equals("Ship")){
            Map<String,Object> map = new HashMap<>();
            Dataship dataship = datashipMapper.selectByPrimaryKey(guid);
            //传感器
            List<Datasensor> datasensorList = new ArrayList<>();
            List<Datashipsensors> datashipsensors= datashipsensorsMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < datashipsensors.size(); i++) {
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(datashipsensors.get(i).getComponentguid());
                datasensorList.add(datasensor);
            }
            //航空保障设施数据
            List<Datashipaircraftfacilities> datashipaircraftfacilitiesList = datashipaircraftfacilitiesMapper.selectByPrimaryKey(guid);
            //挂架
            List<Map<String,Object>> datamountList = new ArrayList<>();
            List<Datashipmounts> datashipmountsList = datashipmountsMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < datashipmountsList.size(); i++) {
                Map<String,Object> map1 = new HashMap<>();
                Map<String,Object> objectMap = datamountMapper.selectByGuid(datashipmountsList.get(i).getComponentguid());
                //传感器
                List<Datamountsensors> datamountsensorsList= datamountsensorsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                objectMap.put("Sensors",datamountsensorsList);
                //武器
                List<Datamountweapons> datamountweaponsList = datamountweaponsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                //武器记录
                for (int j = 0; j < datamountweaponsList.size(); j++) {
                    HashMap<String,String> ww = getBasicDataDao.getWeaponRecordOverallData(datamountweaponsList.get(j).getComponentguid(),"admin");
                    objectMap.put("mw",ww);
                }
                //弹药库
                List<Datamountmagazineweapons> datamountmagazineweaponsList = datamountmagazineweaponsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                //武器记录
                for (int j = 0; j < datamountmagazineweaponsList.size(); j++) {
                    HashMap<String,String> ww = getBasicDataDao.getWeaponRecordOverallData(datamountmagazineweaponsList.get(j).getComponentguid(),"admin");
                    objectMap.put("mww",ww);
                }
                //通信数据链
                List<Datamountcomms> datamountcommsList = datamountcommsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                for (int j = 0; j < datamountcommsList.size(); j++) {
                    Datacomm datacomm = datacommMapper.selectByPrimaryKey(datamountcommsList.get(j).getComponentguid());
                    objectMap.put("CommDevices",datacomm);
                }
                datamountList.add(objectMap);
            }
            //弹药库
            List<Datamagazine> datamagazineList = new ArrayList<>();
            List<Datashipmagazines> datashipmagazinesList= datashipmagazinesMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < datashipmagazinesList.size(); i++) {
                Datamagazine datamagazine = datamagazineMapper.selectByPrimaryKey(datashipmagazinesList.get(i).getComponentguid());
                datamagazineList.add(datamagazine);
            }
            //通信数据链
            List<Datashipcomms> datashipcommsList= datashipcommsMapper.selectByPrimaryKey(guid);
            //信号特征数据
            List<Datashipsignatures> datashipsignaturesList = datashipsignaturesMapper.selectByPrimaryKey(guid);
            //属性数据
            List<Datashipcodes> datashipcodesList = datashipcodesMapper.selectByPrimaryKey(guid);
            //推进系统数据
            List<Datashippropulsion> datashippropulsionList = datashippropulsionMapper.selectByPrimaryKey(guid);
            //燃油数据
            List<Datashipfuel> datashipfuelList = datashipfuelMapper.selectByPrimaryKey(guid);
            //停靠设施
            List<Datashipdockingfacilities> datashipdockingfacilitiesList = datashipdockingfacilitiesMapper.selectByPrimaryKey(guid);

            map.put("ShipPerformance",dataship);
            map.put("Sensors",datasensorList);
            map.put("AirFacilities",datashipaircraftfacilitiesList);
            map.put("Mounts",datamountList);
            map.put("Magazines",datamagazineList);
            map.put("Comms",datashipcommsList);
            map.put("XSections",datashipsignaturesList);
            map.put("ShipPropertyCodes",datashipcodesList);
            map.put("Propulsion",datashippropulsionList);
            map.put("Fuel",datashipfuelList);
            map.put("DockFacilities",datashipdockingfacilitiesList);
            list.add(map);
        }
        //地面设施
        if(type.equals("Facility")){
            Map<String,Object> map = new HashMap<>();
            Datafacility datafacility = datafacilityMapper.selectByPrimaryKey(guid);
            //传感器
            List<Datasensor> datasensorList = new ArrayList<>();
            List<Datafacilitysensors> datafacilitysensorsList = datafacilitysensorsMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < datafacilitysensorsList.size(); i++) {
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(datafacilitysensorsList.get(i).getComponentguid());
                datasensorList.add(datasensor);
            }
            //挂架
            List<Map<String,Object>> datamountList = new ArrayList<>();
            List<Datafacilitymounts> datafacilitymountsList = datafacilitymountsMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < datafacilitymountsList.size(); i++) {
                Map<String,Object> map1 = new HashMap<>();
                Map<String,Object> objectMap = datamountMapper.selectByGuid(datafacilitymountsList.get(i).getComponentguid());
                //传感器
                List<Datamountsensors> datamountsensorsList= datamountsensorsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                objectMap.put("Sensors",datamountsensorsList);
                //武器
                List<Datamountweapons> datamountweaponsList = datamountweaponsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                //武器记录
                for (int j = 0; j < datamountweaponsList.size(); j++) {
                    HashMap<String,String> ww = getBasicDataDao.getWeaponRecordOverallData(datamountweaponsList.get(j).getComponentguid(),"admin");
                    objectMap.put("mw",ww);
                }
                //弹药库
                List<Datamountmagazineweapons> datamountmagazineweaponsList = datamountmagazineweaponsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                //武器记录
                for (int j = 0; j < datamountmagazineweaponsList.size(); j++) {
                    HashMap<String,String> ww = getBasicDataDao.getWeaponRecordOverallData(datamountmagazineweaponsList.get(j).getComponentguid(),"admin");
                    objectMap.put("mww",ww);
                }
                //通信数据链
                List<Datamountcomms> datamountcommsList = datamountcommsMapper.selectByPrimaryKey(objectMap.get("guid").toString());
                for (int j = 0; j < datamountcommsList.size(); j++) {
                    Datacomm datacomm = datacommMapper.selectByPrimaryKey(datamountcommsList.get(j).getComponentguid());
                    objectMap.put("CommDevices",datacomm);
                }
                datamountList.add(objectMap);
            }
            //通信数据链
            List<Datafacilitycomms> datafacilitycommsList = datafacilitycommsMapper.selectByPrimaryKey(guid);
            //信号特征数据
            List<Datafacilitysignatures> datafacilitysignaturesList = datafacilitysignaturesMapper.selectByPrimaryKey(guid);
            //燃油数据
            List<Datafacilityfuel> datafacilityfuelList = datafacilityfuelMapper.selectByPrimaryKey(guid);
            //航空保障设施数据
            List<Datafacilityaircraftfacilities> datafacilityaircraftfacilitiesList = datafacilityaircraftfacilitiesMapper.selectByPrimaryKey(guid);
            //弹药库
            List<Datamagazine> datamagazineList = new ArrayList<>();
            List<Datafacilitymagazines> datafacilitymagazinesList= datafacilitymagazinesMapper.selectByPrimaryKey(guid);
            for (int i = 0; i < datafacilitymagazinesList.size(); i++) {
                Datamagazine datamagazine = datamagazineMapper.selectByPrimaryKey(datafacilitymagazinesList.get(i).getComponentguid());
                datamagazineList.add(datamagazine);
            }
            //停靠设施
            List<Datafacilitydockingfacilities> datafacilitydockingfacilitiesList = datafacilitydockingfacilitiesMapper.selectByPrimaryKey(guid);

            map.put("FacilityPerformance",datafacility);
            map.put("Sensors",datasensorList);
            map.put("Mounts",datamountList);
            map.put("Comms",datafacilitycommsList);
            map.put("XSections",datafacilitysignaturesList);
            map.put("Fuel",datafacilityfuelList);
            map.put("AirFacilities",datafacilityaircraftfacilitiesList);
            map.put("Magazines",datamagazineList);
            map.put("DockFacilities",datafacilitydockingfacilitiesList);
            list.add(map);
        }
        return list;
    }
    /**
      * 查询货物
      *@author xupei
      *@date 2023/7/3 11:46
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    @Override
    public List<Map<String, Object>> queryCargoInfo(EntityVo entityVo) {
        List<Map<String, Object>> list = null;
        String type = entityVo.getType();
        //飞机
        if(type.equals("Aircraft")){
            if(!entityVo.getGuid().equals("")){
                Dataloadout dataloadout = dataloadoutMapper.selectByPrimaryKey(entityVo.getGuid());
                list = datamountMapper.selectCargoInfo(String.valueOf(dataloadout.getCargo_type()));
            }
        }
        //舰艇
        if(type.equals("Ship")){
            if(!entityVo.getGuid().equals("")) {
                Dataship dataship = datashipMapper.selectByPrimaryKey(entityVo.getGuid());
                list = datamountMapper.selectCargoInfo(String.valueOf(dataship.getCargo_type()));
            }
        }
        //潜艇
        if(type.equals("Submarine")){

        }
        //地面设施
        if(type.equals("Facility")){
            list = datamountMapper.selectCargoInfo("");
        }
        return list;
    }
    /**
      *查询卫星信息
      * 按国家、类型展示卫星树形结构
      *@author xupei
      *@date 2023/7/5 10:34
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    @Override
    public List<Map<String, Object>> queryDataSatelliteTreeInfo(String currentTime) {
        //查询国家
        List<Map<String,Object>> countrylist = datasatelliteMapper.selectOperatorCountry();
        for (int i = 0; i < countrylist.size(); i++) {
            //查询类型
            List<Map<String,Object>> typeInfo = datasatelliteMapper.selectTypeInfo(String.valueOf(countrylist.get(i).get("OperatorCountry")));
            for (int j = 0; j < typeInfo.size(); j++) {
                //查询卫星信息
                List<Map<String,Object>> nameInfo = datasatelliteMapper.selectNameInfo(String.valueOf(countrylist.get(i).get("OperatorCountry")), String.valueOf(typeInfo.get(j).get("type")));
                for (int k = 0; k < nameInfo.size(); k++) {
                    //查询轨道信息
                    List<Map<String,Object>> datasatelliteorbitsList = datasatelliteMapper.selectdatasatelliteorbitsInfo(nameInfo.get(k).get("guid").toString());
                    for (int l = 0; l < datasatelliteorbitsList.size(); l++) {
                        String launchDate = datasatelliteorbitsList.get(l).get("launchDate").toString();
                        String deOrbitingDate = datasatelliteorbitsList.get(l).get("deOrbitingDate").toString();
                        String missonName =  datasatelliteorbitsList.get(l).get("name").toString();
                        String satelliteName = datasatelliteorbitsList.get(l).get("name").toString();
                        boolean disabled;
                        if(deOrbitingDate.compareTo(currentTime) < 0 && deOrbitingDate.compareTo("1900-01-01 00:00:00") > 0){
                            missonName = missonName + " (unavailable - already de-orbited)";
                            disabled = true;
                        }else
                            if(launchDate.compareTo(currentTime) < 0){
                            missonName = missonName + " (in orbit)";
                            disabled = false;
                        }else{
                            //计算天数
                            long day = this.getDaySub(launchDate,currentTime);
                            //剩余多少天
                            int remainderDay = Math.round(day % 7);
                            //周数
                            int week = (int) (day/7);
                            missonName = missonName + " (will launch in "+ week +"周 "+ remainderDay +" 天)";
                           disabled = false;
                        }
                        datasatelliteorbitsList.get(l).put("name",missonName);
                        datasatelliteorbitsList.get(l).put("disabled",disabled);
                        datasatelliteorbitsList.get(l).put("satelliteName",satelliteName);
                    }
                    nameInfo.get(k).put("Child",datasatelliteorbitsList);
                }
                typeInfo.get(j).put("Child",nameInfo);
            }
            countrylist.get(i).put("Child",typeInfo);
        }
        return countrylist;
    }
    /**
      *查询卫星信息
      *@author xupei
      *@date 2023/7/7 14:23
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    @Override
    public List<Map<String, Object>> queryDataSatelliteInfo(String guid) {
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String,Object> map = new HashMap<>();
        Datasatellite datasatellite = datasatelliteMapper.selectByPrimaryKey(guid);
        //传感器
        List<Datasensor> datasensorList = new ArrayList<>();
        List<Datasatellitesensors>  datasatellitesensorsList = datasatellitesensorsMapper.selectByPrimaryKey(datasatellite.getGuid());
        for (int i = 0; i < datasatellitesensorsList.size(); i++) {
            Datasensor  datasensor = datasensorMapper.selectByPrimaryKey(datasatellitesensorsList.get(i).getComponentguid());
            datasensorList.add(datasensor);
        }
        //通信数据链 datasatellitecomms
        List<Datasatellitecomms>  datasatellitecommsList = datasatellitecommsMapper.selectByPrimaryKey(datasatellite.getGuid());
        map.put("Sensors",datasensorList);
        map.put("Comms",datasatellitecommsList);
        map.put("satellite",datasatellite);
        list.add(map);
        return list;
    }
    /**
      *编辑飞机/潜艇/舰艇查询
      *@author xupei
      *@date 2023/7/7 14:24
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    @Override
    public Map<String,Object> queryEntityInfo(EditEntityVo editEntityVo) {
        Map<String,Object> map = new HashMap<>();
        String name = editEntityVo.getName();
        Integer operatorCountry = editEntityVo.getOperatorCountry();
        Integer type = editEntityVo.getType();
        Integer shipType = editEntityVo.getShipType();

        int startPage = editEntityVo.getStartPage();
        int pageSize = editEntityVo.getPageSize();
        startPage = (startPage - 1) * pageSize;
        List<Map<String,Object>> list = null ;
        Integer total = 0;
        // 飞机
        if(shipType == 0 ){
             list = dataaircraftMapper.selectdataaircraft(name,operatorCountry,type,startPage,pageSize);
             total = dataaircraftMapper.selectdataaircraftCount(name,operatorCountry,type);
        }
        // 水面舰艇
        if(shipType == 1){
            list = datashipMapper.selectdataship(name,operatorCountry,type,startPage,pageSize);
            total = datashipMapper.selectdatashipCount(name,operatorCountry,type);
        }
        //潜艇
        if(shipType == 2){
            list = datasubmarineMapper.selectDatasubmarine(name,operatorCountry,type,startPage,pageSize);
            total = datasubmarineMapper.selectDatasubmarineCount(name,operatorCountry,type);
        }
        map.put("data",list);
        map.put("total",total);
        return map;
    }
    /**
     * 查询想定所用的单元数据
     *@author xupei
     *@date 2023/7/11 10:12
     *@param
     *@return
     */
    @Override
    public List<ScenarioActiveUnits> queryScenarioUnit(ScenarioActiveUnits scenarioActiveUnits) {
        List<ScenarioActiveUnits> list = scenarioActiveUnitsDao.selectByKey(scenarioActiveUnits);
        return list;
    }
    /**
      *将想定所用的数据升级到最新数据库版本
      * 更新组件信息，并写入想定文件--->更新数据库中的活动单元信息--->更新想定文件
      * scenarioId 想定id
      * {
     *     "ActiveUnits": [
     *         {
     *             "type": "Aircraft",
     *             "AirPerformance":{},
     *             "AirPropertyCodes":{},
     *             "Comms":{},
     *             "Fuel":{},
     *             "Propulsion":{},
     *             "Sensors":{},
     *             "XSections":{},
     *             "id":"1232323"
     *         }
     *     ],
     *     "scenarioId": 285
     * }
      *@author xupei
      *@date 2023/7/11 10:34
      *@param
      *@return boolean
    */
    @Override
    public boolean updateScenarioUnitToDataBase(String data) {
        try {
            List<String> scenarioID = new ArrayList<>();
            InputStream inputStream = null;
            String fileSuffix = "";

            Map<String, Object> unitMap = JSONMAPPER.readValue(data, Map.class);
            String scenarioId = unitMap.get("scenarioId").toString();
            String gridfsid = scenarioDao.selectScenarioOfGridfsid(scenarioId);

            scenarioID.add(String.valueOf(scenarioId));
            //获取想定文件
            List<ScenarioContent> fileContentList = scenarioDao.getScenarioContentByIds(scenarioID, "admin");
            inputStream = IOUtils.toInputStream(fileContentList.get(0).getScenStream(), StandardCharsets.UTF_8.name());
            //文件后缀
            fileSuffix = fileContentList.get(0).getFileSuffix();
            //转字符串
            String fileStr = this.convertInputStreamToString(inputStream);
            // 解密
            String decodeStr = "";
            if("scen".equals(fileSuffix)){
                decodeStr = desUtil.decode(fileStr);
            }else if("xml".equals(fileSuffix)){
                decodeStr = fileStr;
            }
            // 解析xml文件
            Document dom = DocumentHelper.parseText(decodeStr);
            Element root = dom.getRootElement();
            List<Map<String,Object>> activeUnitsList = (List<Map<String, Object>>) unitMap.get("ActiveUnits");
            JsonArray SideUnitView = new JsonArray();
            for (int n = 0; n < activeUnitsList.size(); n++) {
                Element ActiveUnitsElement = root.element("ActiveUnits");
                Map<String, Object> activeUnitsMap = new HashMap<>();
                String type = activeUnitsList.get(n).get("type").toString();
                String activeUnitGUID = activeUnitsList.get(n).get("id").toString();
                if (null != ActiveUnitsElement) {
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
                    //卫星
                    List<Element> satelliteList = ActiveUnitsElement.elements("Satellite");
                    //飞机
                    if(AircraftList.size() > 0) {
                        for (Element aircraftElement : AircraftList) {
                            if (activeUnitGUID.equals(aircraftElement.elementText("DBGUID"))) {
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
                                JSONObject JSONObject1 = new JSONObject();
                                if(activeUnitsList.get(n).containsKey("AirPerformance")){
                                    JSONObject1.append("AirPerformance", activeUnitsList.get(n).get("AirPerformance"));
                                }
                                //处理属性
                                if(activeUnitsList.get(n).containsKey("AirPropertyCodes")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirPropertyCodes"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("AirPropertyCodes", activeUnitsList.get(n).get("AirPropertyCodes"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理属性
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirPropertyCodes"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("CodeId"));
                                        }
                                        codeMap.put("CodeId", codeList);
                                        JSONObject1.append("AirPropertyCodes", codeMap);
                                    }
                                }
                                //通信
                                if(activeUnitsList.get(n).containsKey("Comms")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Comms"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Comms", activeUnitsList.get(n).get("Comms"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理通信
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Comms"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("CD"));
                                        }
                                        codeMap.put("CD", codeList);
                                        JSONObject1.append("Comms", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Fuel")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Fuel"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Fuel", activeUnitsList.get(n).get("Fuel"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理燃油
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Fuel"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("FuelRec"));
                                        }
                                        codeMap.put("FuelRec", codeList);
                                        JSONObject1.append("Fuel", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Loadout")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Loadout"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Loadout", activeUnitsList.get(n).get("Loadout"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂载
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Loadout"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Loadout"));
                                        }
                                        codeMap.put("Loadout", codeList);
                                        JSONObject1.append("Loadout", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Mounts")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Mounts"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Mounts", activeUnitsList.get(n).get("Mounts"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Mounts"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Mount"));
                                        }
                                        codeMap.put("Mount", codeList);
                                        JSONObject1.append("Mounts", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Propulsion")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Propulsion"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Propulsion", activeUnitsList.get(n).get("Propulsion"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Propulsion"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Engine"));
                                        }
                                        codeMap.put("Engine", codeList);
                                        JSONObject1.append("Propulsion", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Sensors")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Sensors"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Sensors", activeUnitsList.get(n).get("Sensors"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Sensors"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Sensor"));
                                        }
                                        codeMap.put("Sensor", codeList);
                                        JSONObject1.append("Sensors", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("XSections")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("XSections"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("XSections", activeUnitsList.get(n).get("XSections"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("XSections"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("XSection"));
                                        }
                                        codeMap.put("XSection", codeList);
                                        JSONObject1.append("XSections", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("AirFacilities")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirFacilities"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("AirFacilities", activeUnitsList.get(n).get("AirFacilities"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理航空设施
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirFacilities"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("AirFacility"));
                                        }
                                        codeMap.put("AirFacility", codeList);
                                        JSONObject1.append("AirFacilities", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("AirOps")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirOps"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.put("AirOps", activeUnitsList.get(n).get("AirOps"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirOps"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("AirOps"));
                                        }
                                        codeMap.put("AirOps", codeList);
                                        JSONObject1.append("AirOps", codeMap);
                                    }
                                }

                                SideUnitView.add(JSONObject1.toString());
                                String strJson = JSONUtil.toJsonStr(SideUnitView.toString());
                                try {
                                    jsonToXml.jsonToXml(strJson, aircraftElement);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                    //水面舰艇
                    if(shipList.size() > 0) {
                        for (Element shipElement : shipList) {
                            if (activeUnitGUID.equals(shipElement.elementText("DBGUID"))) {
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

                                JSONObject JSONObject1 = new JSONObject();

                                if(activeUnitsList.get(n).containsKey("ShipPerformance")){
                                    JSONObject1.append("ShipPerformance", activeUnitsList.get(n).get("ShipPerformance"));
                                }
                                if(activeUnitsList.get(n).containsKey("ActiveUnit_DockingOps")){
                                    JSONObject1.append("ActiveUnit_DockingOps", activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                                }
                                if(activeUnitsList.get(n).containsKey("ActiveUnit_AirOps")){
                                    JSONObject1.append("ActiveUnit_AirOps", activeUnitsList.get(n).get("ActiveUnit_AirOps"));
                                }
                                //处理属性，首先判断是否是对象，再判断是否是个数组
                                if(activeUnitsList.get(n).containsKey("ShipPropertyCodes")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("ShipPropertyCodes"));
                                    if (object instanceof JSONObject) {
                                        JSONObject1.append("ShipPropertyCodes", activeUnitsList.get(n).get("ShipPropertyCodes"));
                                    } else if (object instanceof JSONArray) {
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("ShipPropertyCodes"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("CodeId"));
                                        }
                                        codeMap.put("CodeId", codeList);
                                        JSONObject1.append("AirPropertyCodes", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Sensors")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Sensors"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Sensors", activeUnitsList.get(n).get("Sensors"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Sensors"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Sensor"));
                                        }
                                        codeMap.put("Sensor", codeList);
                                        JSONObject1.append("Sensors", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Mounts")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Mounts"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Mounts", activeUnitsList.get(n).get("Mounts"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Mounts"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Mount"));
                                        }
                                        codeMap.put("Mount", codeList);
                                        JSONObject1.append("Mounts", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Magazines")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Magazines"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Magazines", activeUnitsList.get(n).get("Magazines"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理燃油
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Magazines"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Magazine"));
                                        }
                                        codeMap.put("Magazine", codeList);
                                        JSONObject1.append("Magazines", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("XSections")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("XSections"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("XSections", activeUnitsList.get(n).get("XSections"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("XSections"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("XSection"));
                                        }
                                        codeMap.put("XSection", codeList);
                                        JSONObject1.append("XSections", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Propulsion")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Propulsion"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Propulsion", activeUnitsList.get(n).get("Propulsion"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Propulsion"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Engine"));
                                        }
                                        codeMap.put("Engine", codeList);
                                        JSONObject1.append("Propulsion", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("AirFacilities")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirFacilities"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("AirFacilities", activeUnitsList.get(n).get("AirFacilities"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理航空设施
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirFacilities"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("AirFacility"));
                                        }
                                        codeMap.put("AirFacility", codeList);
                                        JSONObject1.append("AirFacilities", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Comms")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Comms"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Comms", activeUnitsList.get(n).get("Comms"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理通信
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Comms"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("CD"));
                                        }
                                        codeMap.put("CD", codeList);
                                        JSONObject1.append("Comms", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("DockFacilities")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("DockFacilities"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("DockFacilities", activeUnitsList.get(n).get("DockFacilities"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理燃油
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("DockFacilities"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("DockFacility"));
                                        }
                                        codeMap.put("DockFacility", codeList);
                                        JSONObject1.append("DockFacilities", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Fuel")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Fuel"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Fuel", activeUnitsList.get(n).get("Fuel"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理燃油
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Fuel"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("FuelRec"));
                                        }
                                        codeMap.put("FuelRec", codeList);
                                        JSONObject1.append("Fuel", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("ActiveUnit_DockingOps")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.put("ActiveUnit_DockingOps", activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("ActiveUnit_DockingOps"));
                                        }
                                        codeMap.put("ActiveUnit_DockingOps", codeList);
                                        JSONObject1.append("ActiveUnit_DockingOps", codeMap);
                                    }
                                }
                                SideUnitView.add(JSONObject1.toString());
                                String strJson = JSONUtil.toJsonStr(SideUnitView.toString());
                                try {
                                    jsonToXml.jsonToXml(strJson, shipElement);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                    //潜艇
                    if(SubmarineList.size() > 0) {
                        for (Element submarineElement : SubmarineList) {
                            if (activeUnitGUID.equals(submarineElement.elementText("DBGUID"))) {
                                //删除组件节点和基本信息节点
                                submarineElement.remove(submarineElement.element("SubPerformance"));
                                submarineElement.remove(submarineElement.element("Sensors"));
                                submarineElement.remove(submarineElement.element("Mounts"));
                                submarineElement.remove(submarineElement.element("Magazines"));
                                submarineElement.remove(submarineElement.element("XSections"));
                                submarineElement.remove(submarineElement.element("Propulsion"));
                                submarineElement.remove(submarineElement.element("AirFacilities"));
                                submarineElement.remove(submarineElement.element("Comms"));
                                submarineElement.remove(submarineElement.element("DockFacilities"));
                                submarineElement.remove(submarineElement.element("Fuel"));
                                submarineElement.remove(submarineElement.element("SubPropertyCodes"));

                                JSONObject JSONObject1 = new JSONObject();

                                if(activeUnitsList.get(n).containsKey("SubPerformance")){
                                    JSONObject1.append("SubPerformance", activeUnitsList.get(n).get("SubPerformance"));
                                }
                                if(activeUnitsList.get(n).containsKey("ActiveUnit_DockingOps")){
                                    JSONObject1.append("ActiveUnit_DockingOps", activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                                }
                                if(activeUnitsList.get(n).containsKey("ActiveUnit_AirOps")){
                                    JSONObject1.append("ActiveUnit_AirOps", activeUnitsList.get(n).get("ActiveUnit_AirOps"));
                                }
                                if(activeUnitsList.get(n).containsKey("Sensors")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Sensors"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Sensors", activeUnitsList.get(n).get("Sensors"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Sensors"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Sensor"));
                                        }
                                        codeMap.put("Sensor", codeList);
                                        JSONObject1.append("Sensors", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Mounts")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Mounts"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Mounts", activeUnitsList.get(n).get("Mounts"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Mounts"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Mount"));
                                        }
                                        codeMap.put("Mount", codeList);
                                        JSONObject1.append("Mounts", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Magazines")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Magazines"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Magazines", activeUnitsList.get(n).get("Magazines"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理燃油
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Magazines"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Magazine"));
                                        }
                                        codeMap.put("Magazine", codeList);
                                        JSONObject1.append("Magazines", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("XSections")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("XSections"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("XSections", activeUnitsList.get(n).get("XSections"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("XSections"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("XSection"));
                                        }
                                        codeMap.put("XSection", codeList);
                                        JSONObject1.append("XSections", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Propulsion")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Propulsion"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Propulsion", activeUnitsList.get(n).get("Propulsion"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Propulsion"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Engine"));
                                        }
                                        codeMap.put("Engine", codeList);
                                        JSONObject1.append("Propulsion", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("AirFacilities")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirFacilities"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("AirFacilities", activeUnitsList.get(n).get("AirFacilities"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理航空设施
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirFacilities"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("AirFacility"));
                                        }
                                        codeMap.put("AirFacility", codeList);
                                        JSONObject1.append("AirFacilities", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Comms")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Comms"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Comms", activeUnitsList.get(n).get("Comms"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理通信
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Comms"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("CD"));
                                        }
                                        codeMap.put("CD", codeList);
                                        JSONObject1.append("Comms", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("DockFacilities")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("DockFacilities"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("DockFacilities", activeUnitsList.get(n).get("DockFacilities"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理燃油
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("DockFacilities"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("DockFacility"));
                                        }
                                        codeMap.put("DockFacility", codeList);
                                        JSONObject1.append("DockFacilities", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Fuel")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Fuel"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Fuel", activeUnitsList.get(n).get("Fuel"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理燃油
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Fuel"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("FuelRec"));
                                        }
                                        codeMap.put("FuelRec", codeList);
                                        JSONObject1.append("Fuel", codeMap);
                                    }
                                }
                                //处理属性
                                if(activeUnitsList.get(n).containsKey("SubmarinePropertyCodes")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("SubmarinePropertyCodes"));
                                    if (object instanceof JSONObject) {
                                        JSONObject1.append("SubmarinePropertyCodes", activeUnitsList.get(n).get("SubmarinePropertyCodes"));
                                    } else if (object instanceof JSONArray) {
                                        //处理属性
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("SubmarinePropertyCodes"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("CodeId"));
                                        }
                                        codeMap.put("CodeId", codeList);
                                        JSONObject1.append("SubmarinePropertyCodes", codeMap);
                                    }
                                }
                                SideUnitView.add(JSONObject1.toString());
                                String strJson = JSONUtil.toJsonStr(SideUnitView.toString());
                                try {
                                    jsonToXml.jsonToXml(strJson, submarineElement);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                    //地面设施
                    if(FacilityList.size() > 0) {
                        for (Element facilityElement : FacilityList) {
                            if (activeUnitGUID.equals(facilityElement.elementText("DBGUID"))) {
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

                                JSONObject JSONObject1 = new JSONObject();

                                if(activeUnitsList.get(n).containsKey("FacilityPerformance")){
                                    JSONObject1.append("FacilityPerformance", activeUnitsList.get(n).get("FacilityPerformance"));
                                }
                                if(activeUnitsList.get(n).containsKey("ActiveUnit_DockingOps")){
                                    JSONObject1.append("ActiveUnit_DockingOps", activeUnitsList.get(n).get("ActiveUnit_DockingOps"));
                                }
                                if(activeUnitsList.get(n).containsKey("ActiveUnit_AirOps")){
                                    JSONObject1.append("ActiveUnit_AirOps", activeUnitsList.get(n).get("ActiveUnit_AirOps"));
                                }
                                if(activeUnitsList.get(n).containsKey("Sensors")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Sensors"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Sensors", activeUnitsList.get(n).get("Sensors"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Sensors"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Sensor"));
                                        }
                                        codeMap.put("Sensor", codeList);
                                        JSONObject1.append("Sensors", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Mounts")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Mounts"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Mounts", activeUnitsList.get(n).get("Mounts"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Mounts"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Mount"));
                                        }
                                        codeMap.put("Mount", codeList);
                                        JSONObject1.append("Mounts", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Magazines")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Magazines"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Magazines", activeUnitsList.get(n).get("Magazines"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理燃油
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Magazines"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Magazine"));
                                        }
                                        codeMap.put("Magazine", codeList);
                                        JSONObject1.append("Magazines", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("XSections")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("XSections"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("XSections", activeUnitsList.get(n).get("XSections"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("XSections"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("XSection"));
                                        }
                                        codeMap.put("XSection", codeList);
                                        JSONObject1.append("XSections", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("AirFacilities")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("AirFacilities"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("AirFacilities", activeUnitsList.get(n).get("AirFacilities"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理航空设施
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("AirFacilities"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("AirFacility"));
                                        }
                                        codeMap.put("AirFacility", codeList);
                                        JSONObject1.append("AirFacilities", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Comms")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Comms"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Comms", activeUnitsList.get(n).get("Comms"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理通信
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Comms"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("CD"));
                                        }
                                        codeMap.put("CD", codeList);
                                        JSONObject1.append("Comms", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("DockFacilities")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("DockFacilities"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("DockFacilities", activeUnitsList.get(n).get("DockFacilities"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理燃油
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("DockFacilities"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("DockFacility"));
                                        }
                                        codeMap.put("DockFacility", codeList);
                                        JSONObject1.append("DockFacilities", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Fuel")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Fuel"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Fuel", activeUnitsList.get(n).get("Fuel"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理燃油
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Fuel"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("FuelRec"));
                                        }
                                        codeMap.put("FuelRec", codeList);
                                        JSONObject1.append("Fuel", codeMap);
                                    }
                                }
                                SideUnitView.add(JSONObject1.toString());
                                String strJson = JSONUtil.toJsonStr(SideUnitView.toString());
                                try {
                                    jsonToXml.jsonToXml(strJson, facilityElement);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                    //卫星
                    if(satelliteList.size() > 0){
                        for (Element satelliteElement : satelliteList) {
                            if (activeUnitGUID.equals(satelliteElement.elementText("DBGUID"))) {
                                //删除组件节点和基本信息节点
                                satelliteElement.remove(satelliteElement.element("Sensors"));
                                satelliteElement.remove(satelliteElement.element("XSections"));
                                satelliteElement.remove(satelliteElement.element("Comms"));

                                JSONObject JSONObject1 = new JSONObject();

                                if(activeUnitsList.get(n).containsKey("Sensors")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Sensors"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Sensors", activeUnitsList.get(n).get("Sensors"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Sensors"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("Sensor"));
                                        }
                                        codeMap.put("Sensor", codeList);
                                        JSONObject1.append("Sensors", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("XSections")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("XSections"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("XSections", activeUnitsList.get(n).get("XSections"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理挂架
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("XSections"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("XSection"));
                                        }
                                        codeMap.put("XSection", codeList);
                                        JSONObject1.append("XSections", codeMap);
                                    }
                                }
                                if(activeUnitsList.get(n).containsKey("Comms")){
                                    Object object = JSONUtil.parse(activeUnitsList.get(n).get("Comms"));
                                    if (object instanceof JSONObject) {
                                        if (object != null) {
                                            JSONObject1.append("Comms", activeUnitsList.get(n).get("Comms"));
                                        }
                                    } else if (object instanceof JSONArray) {
                                        //处理通信
                                        JSONArray jArray = JSONUtil.parseArray(activeUnitsList.get(n).get("Comms"));
                                        Map codeMap = new HashMap();
                                        List codeList = new ArrayList();
                                        for (int o = 0; o < jArray.size(); o++) {
                                            JSONObject JObject = (cn.hutool.json.JSONObject) jArray.get(o);
                                            codeList.add(JObject.get("CD"));
                                        }
                                        codeMap.put("CD", codeList);
                                        JSONObject1.append("Comms", codeMap);
                                    }
                                }
                                SideUnitView.add(JSONObject1.toString());
                                String strJson = JSONUtil.toJsonStr(SideUnitView.toString());
                                try {
                                    jsonToXml.jsonToXml(strJson, satelliteElement);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                }
            }
            //写入xml
            this.createScenarioXml(scenarioId,dom);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }
    /**
      * 导出想定报告（word）
      *@author xupei
      *@date 2023/7/17 15:48
      *@param
      *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    @Override
    public List<Map<String, Object>> exportScenarioReport(ScenarioSearchParam scenarioSearchParam) {
        List<Map<String, Object>> scenarioList = new ArrayList<>();
        Map<String, Object> map = new HashMap<>();
        //想定id
        Integer scenarioId = scenarioSearchParam.getScenarioid();
        List<String> scenarioID = new ArrayList<>();
        scenarioID.add(String.valueOf(scenarioId));
        //查询想定文件
        List<ScenarioContent> fileContentList = scenarioDao.getScenarioContentByIds(scenarioID, "admin");
        // 去除html标签的正则表达式
        Pattern htmlPattern = Pattern.compile("<[^>]+>");
        //特殊处理
        String special ="p, li \\{ white-space: pre-wrap; \\}";
        try {
            InputStream inputStream = IOUtils.toInputStream(fileContentList.get(0).getScenStream(), StandardCharsets.UTF_8.name());
            String fileSubffix = fileContentList.get(0).getFileSuffix();
            /**
             *解析想定文件中
             *想定概述
             *作战目标
             *初始态势
             *作战条令与规则
             *作战任务
             *战场环境
             */
            String fileStr = this.convertInputStreamToString(inputStream);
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
            SimpleDateFormat sp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            // 2020-11-10 邓康欣 想定开始时间解析,以下都为C#解析逻辑
            Long startTime = Long.valueOf(root.element("StartTime").getText());
            if (startTime > 4611686018427400000L) {
                startTime -= 4611686018427400000L;
            }
            // 去除后四位的“0”，变成毫秒
            startTime /= 10000;
            // java中用的是unix时间戳，是从1970年开始计算毫秒数，因此减去公元元年到1970年之间的微秒数
            startTime -= 62135596800000L;
            Date date = new Date(startTime);


            //想定当前时间
            Long Time = Long.valueOf(root.element("Time").getText());
            if (Time > 4611686018427400000L) {
                Time -= 4611686018427400000L;
            }
            // 去除后四位的“0”，变成毫秒
            Time /= 10000;
            // java中用的是unix时间戳，是从1970年开始计算毫秒数，因此减去公元元年到1970年之间的微秒数
            Time -= 62135596800000L;
            Date date1 = new Date(Time);

            //想定持续时间
            Long Duration = Long.valueOf(root.element("Duration").getText());
            // c#的逻辑，除以10000得到毫秒数
            Duration /= 10000;
            // 得到分钟
            Duration /= 1000 * 60 ;
            //想定概述(想定基本信息)
            Map<String,Object> scenarioMap = new HashMap<>();
            scenarioMap.put("duration", Duration);
            scenarioMap.put("time", sp.format(date1));
            scenarioMap.put("startTime", sp.format(date));
            scenarioMap.put("title", root.element("Title").getText());
            String scenDescription = root.element("Description").getText();
            scenDescription = htmlPattern.matcher(scenDescription).replaceAll("");
            scenarioMap.put("description", scenDescription.replaceAll("&nbsp;","").replaceAll(special,""));
            scenarioMap.put("metaScenSetting", root.element("Meta_ScenSetting").getText());
            scenarioMap.put("metaComplexity", root.element("Meta_Complexity").getText());
            scenarioMap.put("metaDifficulty", root.element("Meta_Difficulty").getText());
            List<Element> sideList = root.element("Sides").elements("Side");
            List<String> sides = new ArrayList<>();
            for(Element eachElement : sideList){
                sides.add(eachElement.element("Name").getText());
            }
            // 转成以逗号分割的字符串
            String sideStr = org.apache.commons.lang3.StringUtils.join(sides.toArray(), ",");
            scenarioMap.put("side",sideStr);
            map.put("scenarioInfo",scenarioMap);

            //作战目标
            List<Map<String,Object>> list = new ArrayList<>();
            //作战编成
            List<Map<String,Object>> ORBATist = new ArrayList<>();
            //初始态势
//            List<Map<String,Object>> postureList = new ArrayList<>();
            //作战编组
            List<Map<String,Object>> ORBAGroupList = new ArrayList<>();
            //活动单元
            List<Map<String,Object>> activeUnitsist = new ArrayList<>();
            //推演方条令
            List<Map<String,Object>> doctrineList = new ArrayList<>();
            //任务
            List<Map<String,Object>> missionList = new ArrayList<>();
            //作战目标（推演方作战任务）
            if (sideList.size() > 0) {
                for (Element eachElement : sideList) {
                    Map<String,Object> sideMap = new HashMap<>();
                    // 任务简报
                    String briefing = eachElement.elementText("Briefing");
                    //推演方
                    String side = eachElement.elementText("Name");
                    ScenarioActiveUnits scenarioActiveUnits = new ScenarioActiveUnits();
                    // 去除html标签
                    if (null != briefing) {
                        briefing = htmlPattern.matcher(briefing).replaceAll("").replaceAll(special,"");
                    }
                    sideMap.put("side",side);
                    sideMap.put("briefing",briefing);
                    list.add(sideMap);
                    // 获取所有作战任务的名称以逗号分割
                    Element missionElement = eachElement.element("Missions");
                    if (null != missionElement) {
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
                                Map<String,Object> map4 = new HashMap<>();
                                //类型
                                String type = this.taskType("Strike",Integer.parseInt(eachStrike.elementText("Type")));
                                //查询单元和推演方,可以提出单独方法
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
                                            if (eachStrike.elementText("ID").equals(aircraftElement.elementText("AssignedMission")) && side.equals(aircraftElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",aircraftElement.elementText("Name"));
                                                //Lon
                                                String Lon = aircraftElement.elementText("Lon");
                                                //Lat
                                                String Lat = aircraftElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (shipList.size() > 0) {
                                        for (Element shipElement : shipList) {
                                            if (eachStrike.elementText("ID").equals(shipElement.elementText("AssignedMission")) && side.equals(shipElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",shipElement.elementText("Name"));
                                                //Lon
                                                String Lon = shipElement.elementText("Lon");
                                                //Lat
                                                String Lat = shipElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (SubmarineList.size() > 0) {
                                        for (Element submarineElement : SubmarineList) {
                                            if (eachStrike.elementText("ID").equals(submarineElement.elementText("AssignedMission")) && side.equals(submarineElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",submarineElement.elementText("Name"));
                                                //Lon
                                                String Lon = submarineElement.elementText("Lon");
                                                //Lat
                                                String Lat = submarineElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (FacilityList.size() > 0) {
                                        for (Element facilityElement : FacilityList) {
                                            if (eachStrike.elementText("ID").equals(facilityElement.elementText("AssignedMission")) && side.equals(facilityElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",facilityElement.elementText("Name"));
                                                //Lon
                                                String Lon = facilityElement.elementText("Lon");
                                                //Lat
                                                String Lat = facilityElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                }
                                map4.put("id",eachStrike.elementText("ID"));
                                map4.put("name",eachStrike.elementText("Name"));
                                map4.put("type",type);
                                map4.put("side",side);
                                missionList.add(map4);
                            }
                        }
                        if (patrolList.size() > 0) {
                            for (Element eachPatrol : patrolList) {
                                Map<String,Object> map4 = new HashMap<>();
                                //类型
                                String type = this.taskType("Patrol",Integer.parseInt(eachPatrol.elementText("Type")));
                                //查询单元和推演方,可以提出单独方法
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
                                            if (eachPatrol.elementText("ID").equals(aircraftElement.elementText("AssignedMission")) && side.equals(aircraftElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",aircraftElement.elementText("Name"));
                                                //Lon
                                                String Lon = aircraftElement.elementText("Lon");
                                                //Lat
                                                String Lat = aircraftElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (shipList.size() > 0) {
                                        for (Element shipElement : shipList) {
                                            if (eachPatrol.elementText("ID").equals(shipElement.elementText("AssignedMission")) && side.equals(shipElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",shipElement.elementText("Name"));
                                                //Lon
                                                String Lon = shipElement.elementText("Lon");
                                                //Lat
                                                String Lat = shipElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (SubmarineList.size() > 0) {
                                        for (Element submarineElement : SubmarineList) {
                                            if (eachPatrol.elementText("ID").equals(submarineElement.elementText("AssignedMission")) && side.equals(submarineElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",submarineElement.elementText("Name"));
                                                //Lon
                                                String Lon = submarineElement.elementText("Lon");
                                                //Lat
                                                String Lat = submarineElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (FacilityList.size() > 0) {
                                        for (Element facilityElement : FacilityList) {
                                            if (eachPatrol.elementText("ID").equals(facilityElement.elementText("AssignedMission")) && side.equals(facilityElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",facilityElement.elementText("Name"));
                                                //Lon
                                                String Lon = facilityElement.elementText("Lon");
                                                //Lat
                                                String Lat = facilityElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                }
                                map4.put("id",eachPatrol.elementText("ID"));
                                map4.put("name",eachPatrol.elementText("Name"));
                                map4.put("type",type);
                                map4.put("side",side);
                                missionList.add(map4);
                            }
                        }
                        if (miningMissionList.size() > 0) {
                            for (Element eachMiningMission : miningMissionList) {
                                Map<String,Object> map4 = new HashMap<>();
                                //类型
                                String type = this.taskType("MiningMission",0);
                                //查询单元和推演方,可以提出单独方法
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
                                            if (eachMiningMission.elementText("ID").equals(aircraftElement.elementText("AssignedMission")) && side.equals(aircraftElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",aircraftElement.elementText("Name"));
                                                //Lon
                                                String Lon = aircraftElement.elementText("Lon");
                                                //Lat
                                                String Lat = aircraftElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (shipList.size() > 0) {
                                        for (Element shipElement : shipList) {
                                            if (eachMiningMission.elementText("ID").equals(shipElement.elementText("AssignedMission")) && side.equals(shipElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",shipElement.elementText("Name"));
                                                //Lon
                                                String Lon = shipElement.elementText("Lon");
                                                //Lat
                                                String Lat = shipElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (SubmarineList.size() > 0) {
                                        for (Element submarineElement : SubmarineList) {
                                            if (eachMiningMission.elementText("ID").equals(submarineElement.elementText("AssignedMission")) && side.equals(submarineElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",submarineElement.elementText("Name"));
                                                //Lon
                                                String Lon = submarineElement.elementText("Lon");
                                                //Lat
                                                String Lat = submarineElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (FacilityList.size() > 0) {
                                        for (Element facilityElement : FacilityList) {
                                            if (eachMiningMission.elementText("ID").equals(facilityElement.elementText("AssignedMission")) && side.equals(facilityElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",facilityElement.elementText("Name"));
                                                //Lon
                                                String Lon = facilityElement.elementText("Lon");
                                                //Lat
                                                String Lat = facilityElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                }
                                map4.put("id",eachMiningMission.elementText("ID"));
                                map4.put("name",eachMiningMission.elementText("Name"));
                                map4.put("type",type);
                                map4.put("side",side);
                                missionList.add(map4);
                            }
                        }
                        if (supportMissionList.size() > 0) {
                            for (Element eachSupportMission : supportMissionList) {
                                Map<String,Object> map4 = new HashMap<>();
                                //类型
                                String type = this.taskType("SupportMission",0);
                                //查询单元和推演方,可以提出单独方法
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
                                            if (eachSupportMission.elementText("ID").equals(aircraftElement.elementText("AssignedMission")) && side.equals(aircraftElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",aircraftElement.elementText("Name"));
                                                //Lon
                                                String Lon = aircraftElement.elementText("Lon");
                                                //Lat
                                                String Lat = aircraftElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (shipList.size() > 0) {
                                        for (Element shipElement : shipList) {
                                            if (eachSupportMission.elementText("ID").equals(shipElement.elementText("AssignedMission")) && side.equals(shipElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",shipElement.elementText("Name"));
                                                //Lon
                                                String Lon = shipElement.elementText("Lon");
                                                //Lat
                                                String Lat = shipElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (SubmarineList.size() > 0) {
                                        for (Element submarineElement : SubmarineList) {
                                            if (eachSupportMission.elementText("ID").equals(submarineElement.elementText("AssignedMission")) && side.equals(submarineElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",submarineElement.elementText("Name"));
                                                //Lon
                                                String Lon = submarineElement.elementText("Lon");
                                                //Lat
                                                String Lat = submarineElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (FacilityList.size() > 0) {
                                        for (Element facilityElement : FacilityList) {
                                            if (eachSupportMission.elementText("ID").equals(facilityElement.elementText("AssignedMission")) && side.equals(facilityElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",facilityElement.elementText("Name"));
                                                //Lon
                                                String Lon = facilityElement.elementText("Lon");
                                                //Lat
                                                String Lat = facilityElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                }
                                map4.put("id",eachSupportMission.elementText("ID"));
                                map4.put("name",eachSupportMission.elementText("Name"));
                                map4.put("type",type);
                                map4.put("side",side);
                                missionList.add(map4);
                            }
                        }
                        if (ferryMissionList.size() > 0) {
                            for (Element eachFerryMission : ferryMissionList) {
                                Map<String,Object> map4 = new HashMap<>();
                                //类型
                                String type = this.taskType("FerryMission",0);
                                //查询单元和推演方,可以提出单独方法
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
                                            if (eachFerryMission.elementText("ID").equals(aircraftElement.elementText("AssignedMission")) && side.equals(aircraftElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",aircraftElement.elementText("Name"));
                                                //Lon
                                                String Lon = aircraftElement.elementText("Lon");
                                                //Lat
                                                String Lat = aircraftElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (shipList.size() > 0) {
                                        for (Element shipElement : shipList) {
                                            if (eachFerryMission.elementText("ID").equals(shipElement.elementText("AssignedMission")) && side.equals(shipElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",shipElement.elementText("Name"));
                                                //Lon
                                                String Lon = shipElement.elementText("Lon");
                                                //Lat
                                                String Lat = shipElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (SubmarineList.size() > 0) {
                                        for (Element submarineElement : SubmarineList) {
                                            if (eachFerryMission.elementText("ID").equals(submarineElement.elementText("AssignedMission")) && side.equals(submarineElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",submarineElement.elementText("Name"));
                                                //Lon
                                                String Lon = submarineElement.elementText("Lon");
                                                //Lat
                                                String Lat = submarineElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (FacilityList.size() > 0) {
                                        for (Element facilityElement : FacilityList) {
                                            if (eachFerryMission.elementText("ID").equals(facilityElement.elementText("AssignedMission")) && side.equals(facilityElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",facilityElement.elementText("Name"));
                                                //Lon
                                                String Lon = facilityElement.elementText("Lon");
                                                //Lat
                                                String Lat = facilityElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                }
                                map4.put("id",eachFerryMission.elementText("ID"));
                                map4.put("name",eachFerryMission.elementText("Name"));
                                map4.put("type",type);
                                map4.put("side",side);
                                missionList.add(map4);
                            }
                        }
                        if (mineClearingMissionList.size() > 0) {
                            for (Element eachMineClearingMission : mineClearingMissionList) {
                                Map<String,Object> map4 = new HashMap<>();
                                //类型
                                String type = this.taskType("MineClearingMission",0);
                                //查询单元和推演方,可以提出单独方法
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
                                            if (eachMineClearingMission.elementText("ID").equals(aircraftElement.elementText("AssignedMission")) && side.equals(aircraftElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",aircraftElement.elementText("Name"));
                                                //Lon
                                                String Lon = aircraftElement.elementText("Lon");
                                                //Lat
                                                String Lat = aircraftElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (shipList.size() > 0) {
                                        for (Element shipElement : shipList) {
                                            if (eachMineClearingMission.elementText("ID").equals(shipElement.elementText("AssignedMission")) && side.equals(shipElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",shipElement.elementText("Name"));
                                                //Lon
                                                String Lon = shipElement.elementText("Lon");
                                                //Lat
                                                String Lat = shipElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (SubmarineList.size() > 0) {
                                        for (Element submarineElement : SubmarineList) {
                                            if (eachMineClearingMission.elementText("ID").equals(submarineElement.elementText("AssignedMission")) && side.equals(submarineElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",submarineElement.elementText("Name"));
                                                //Lon
                                                String Lon = submarineElement.elementText("Lon");
                                                //Lat
                                                String Lat = submarineElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (FacilityList.size() > 0) {
                                        for (Element facilityElement : FacilityList) {
                                            if (eachMineClearingMission.elementText("ID").equals(facilityElement.elementText("AssignedMission")) && side.equals(facilityElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",facilityElement.elementText("Name"));
                                                //Lon
                                                String Lon = facilityElement.elementText("Lon");
                                                //Lat
                                                String Lat = facilityElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                }
                                map4.put("id",eachMineClearingMission.elementText("ID"));
                                map4.put("name",eachMineClearingMission.elementText("Name"));
                                map4.put("type",type);
                                map4.put("side",side);
                                missionList.add(map4);
                            }
                        }
                        if (miningMissionList.size() > 0) {
                            for (Element eachCargoMission : cargoMissionList) {
                                Map<String,Object> map4 = new HashMap<>();
                                //类型
                                String type = this.taskType("CargoMission",0);
                                //查询单元和推演方,可以提出单独方法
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
                                            if (eachCargoMission.elementText("ID").equals(aircraftElement.elementText("AssignedMission")) && side.equals(aircraftElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",aircraftElement.elementText("Name"));
                                                //Lon
                                                String Lon = aircraftElement.elementText("Lon");
                                                //Lat
                                                String Lat = aircraftElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (shipList.size() > 0) {
                                        for (Element shipElement : shipList) {
                                            if (eachCargoMission.elementText("ID").equals(shipElement.elementText("AssignedMission")) && side.equals(shipElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",shipElement.elementText("Name"));
                                                //Lon
                                                String Lon = shipElement.elementText("Lon");
                                                //Lat
                                                String Lat = shipElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (SubmarineList.size() > 0) {
                                        for (Element submarineElement : SubmarineList) {
                                            if (eachCargoMission.elementText("ID").equals(submarineElement.elementText("AssignedMission")) && side.equals(submarineElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",submarineElement.elementText("Name"));
                                                //Lon
                                                String Lon = submarineElement.elementText("Lon");
                                                //Lat
                                                String Lat = submarineElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                    if (FacilityList.size() > 0) {
                                        for (Element facilityElement : FacilityList) {
                                            if (eachCargoMission.elementText("ID").equals(facilityElement.elementText("AssignedMission")) && side.equals(facilityElement.elementText("Side"))) {
                                                map4.put("activeUnitsName",facilityElement.elementText("Name"));
                                                //Lon
                                                String Lon = facilityElement.elementText("Lon");
                                                //Lat
                                                String Lat = facilityElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map4.put("postion",postion);
                                            }else{
                                                map4.put("activeUnitsName","-");
                                                map4.put("postion","-");
                                            }
                                        }
                                    }
                                }
                                map4.put("id",eachCargoMission.elementText("ID"));
                                map4.put("name",eachCargoMission.elementText("Name"));
                                map4.put("type",type);
                                map4.put("side",side);
                                missionList.add(map4);
                            }
                        }
                    }
                    // 获取作战编成
                    Element ORBATElement = eachElement.element("ORBAT");
                    if (null != ORBATElement){
                        List<Element> ORBATItemList = ORBATElement.elements("ORBATItem");
                        Set<String> guidSet = new HashSet<>();
                        if (ORBATItemList.size() > 0) {
                            for (Element ORBATItem : ORBATItemList) {
                                scenarioActiveUnits.setOrbatName(ORBATItem.attribute("Name").getValue());
                                String activeUnitGUID = ORBATItem.attribute("ActiveUnitGUID").getValue();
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
                                        int count = 1;
                                        for (Element aircraftElement : AircraftList) {
                                            if (activeUnitGUID.equals(aircraftElement.elementText("ID"))) {
                                                //作战力量总编成(ActiveUnits)
                                                Map<String,Object> map2 = new HashMap<>();
                                                //作战编组
                                                Map<String,Object> map3 = new HashMap<>();

                                                String guid = aircraftElement.elementText("DBGUID");
                                                String name = aircraftElement.elementText("Name");
                                                //类型,类别,数量
                                                Map<String,Object> objectMap = dataaircraftMapper.selectDataAircraftInfo(guid);
                                                String category = String.valueOf(objectMap.get("category"));
                                                String type = String.valueOf(objectMap.get("type"));
                                                if(guidSet.size() > 0 && guidSet.contains(guid)){
                                                    if(activeUnitsist.size() >0){
                                                        for (int i = 0; i < activeUnitsist.size(); i++) {
                                                            if(activeUnitsist.get(i).get("guid").equals(guid)){
                                                                int number = (int) activeUnitsist.get(i).get("number");
                                                                activeUnitsist.get(i).put("number",number + 1 );
                                                            }
                                                        }
                                                    }
                                                }else{
                                                    map2.put("number",count);
                                                    map2.put("name",name);
                                                    map2.put("category",category);
                                                    map2.put("type",type);
                                                    map2.put("guid",guid);
                                                    map2.put("side",side);
                                                }
                                                guidSet.add(guid);

                                                if(map2.size() > 0){
                                                    activeUnitsist.add(map2);
                                                }
                                                //分组名称
                                                String parentGroup = aircraftElement.elementText("ParentGroup");
                                                if(parentGroup != null){
                                                    for (Element groupElement : groupList) {
                                                        if (parentGroup.equals(groupElement.elementText("ID"))) {
                                                            String groupName = groupElement.elementText("Name");
                                                            map3.put("groupName",groupName);
                                                            map3.put("name",name);
                                                        }
                                                    }
                                                }else{
                                                    map3.put("groupName",name);
                                                    map3.put("name","");
                                                }
                                                //Lon
                                                String Lon = aircraftElement.elementText("Lon");
                                                //Lat
                                                String Lat = aircraftElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map3.put("postion",postion);
                                                map3.put("side",side);
                                                ORBAGroupList.add(map3);
                                            }
                                        }
                                    }
                                    if (shipList.size() > 0) {
                                        int count = 1;
                                        for (Element shipElement : shipList) {
                                            if (activeUnitGUID.equals(shipElement.elementText("ID"))) {
                                                Map<String,Object> map2 = new HashMap<>();
                                                //作战编组
                                                Map<String,Object> map3 = new HashMap<>();

                                                String guid = shipElement.elementText("DBGUID");
                                                String name = shipElement.elementText("Name");
                                                //类型,类别,数量
                                                Map<String,Object> objectMap = datashipMapper.selectDataShipInfo(guid);
                                                String category = String.valueOf(objectMap.get("category"));
                                                String type = String.valueOf(objectMap.get("type"));
                                                if(guidSet != null && guidSet.contains(guid)){
                                                    if(activeUnitsist.size() >0){
                                                        for (int i = 0; i < activeUnitsist.size(); i++) {
                                                            if(activeUnitsist.get(i).get("guid").equals(guid)){
                                                                int number = (int) activeUnitsist.get(i).get("number");
                                                                activeUnitsist.get(i).put("number",number + 1 );
                                                            }
                                                        }
                                                    }
                                                }else{
                                                    map2.put("number",count);
                                                    map2.put("name",name);
                                                    map2.put("category",category);
                                                    map2.put("type",type);
                                                    map2.put("guid",guid);
                                                    map2.put("side",side);
                                                }
                                                guidSet.add(guid);

                                                if(map2.size() > 0){
                                                    activeUnitsist.add(map2);
                                                }
                                                //分组名称
                                                String parentGroup = shipElement.elementText("ParentGroup");
                                                if(parentGroup != null){
                                                    for (Element groupElement : groupList) {
                                                        if (parentGroup.equals(groupElement.elementText("ID"))) {
                                                            String groupName = groupElement.elementText("Name");
                                                            map3.put("groupName",groupName);
                                                            map3.put("name",name);
                                                        }
                                                    }
                                                }else{
                                                    map3.put("groupName",name);
                                                    map3.put("name","");
                                                }
                                                //Lon
                                                String Lon = shipElement.elementText("Lon");
                                                //Lat
                                                String Lat = shipElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map3.put("postion",postion);
                                                map3.put("side",side);
                                                ORBAGroupList.add(map3);
                                            }
                                        }
                                    }
                                    if (SubmarineList.size() > 0) {
                                        int count = 1;
                                        for (Element submarineElement : SubmarineList) {
                                            if (activeUnitGUID.equals(submarineElement.elementText("ID"))) {
                                                Map<String,Object> map2 = new HashMap<>();
                                                //作战编组
                                                Map<String,Object> map3 = new HashMap<>();

                                                String guid = submarineElement.elementText("DBGUID");
                                                String name = submarineElement.elementText("Name");
                                                //类型,类别,数量
                                                Map<String,Object> objectMap = datasubmarineMapper.selectDatasubmarineInfo(guid);
                                                String category = String.valueOf(objectMap.get("category"));
                                                String type = String.valueOf(objectMap.get("type"));
                                                if(guidSet != null && guidSet.contains(guid)){
                                                    if(activeUnitsist.size() >0){
                                                        for (int i = 0; i < activeUnitsist.size(); i++) {
                                                            if(activeUnitsist.get(i).get("guid").equals(guid)){
                                                                int number = (int) activeUnitsist.get(i).get("number");
                                                                activeUnitsist.get(i).put("number",number + 1 );
                                                            }
                                                        }
                                                    }
                                                }else{
                                                    map2.put("number",count);
                                                    map2.put("name",name);
                                                    map2.put("category",category);
                                                    map2.put("type",type);
                                                    map2.put("guid",guid);
                                                    map2.put("side",side);
                                                }
                                                guidSet.add(guid);

                                                if(map2.size() > 0){
                                                    activeUnitsist.add(map2);
                                                }

                                                //分组名称
                                                String parentGroup = submarineElement.elementText("ParentGroup");
                                                if(parentGroup != null){
                                                    for (Element groupElement : groupList) {
                                                        if (parentGroup.equals(groupElement.elementText("ID"))) {
                                                            String groupName = groupElement.elementText("Name");
                                                            map3.put("groupName",groupName);
                                                            map3.put("name",name);
                                                        }
                                                    }
                                                }else{
                                                    map3.put("groupName",name);
                                                    map3.put("name","");
                                                }
                                                //Lon
                                                String Lon = submarineElement.elementText("Lon");
                                                //Lat
                                                String Lat = submarineElement.elementText("Lat");
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map3.put("postion",postion);
                                                map3.put("side",side);
                                                ORBAGroupList.add(map3);
                                            }
                                        }
                                    }
                                    if (FacilityList.size() > 0) {
                                        int count = 1;
                                        for (Element facilityElement : FacilityList) {
                                            if (activeUnitGUID.equals(facilityElement.elementText("ID"))) {
                                                Map<String,Object> map2 = new HashMap<>();
                                                //作战编组
                                                Map<String,Object> map3 = new HashMap<>();

                                                String guid = facilityElement.elementText("DBGUID");
                                                String name = facilityElement.elementText("Name");
                                                //类型,类别,数量
                                                Map<String,Object> objectMap = datafacilityMapper.selectDataFacilityInfo(guid);
                                                String category = String.valueOf(objectMap.get("category"));
                                                String type = String.valueOf(objectMap.get("type"));
                                                if(guidSet != null && guidSet.contains(guid)){
                                                    if(activeUnitsist.size() >0){
                                                        for (int i = 0; i < activeUnitsist.size(); i++) {
                                                            if(activeUnitsist.get(i).get("guid").equals(guid)){
                                                                int number = (int) activeUnitsist.get(i).get("number");
                                                                activeUnitsist.get(i).put("number",number + 1 );
                                                            }
                                                        }
                                                    }
                                                }else{
                                                    map2.put("number",count);
                                                    map2.put("name",name);
                                                    map2.put("category",category);
                                                    map2.put("type",type);
                                                    map2.put("guid",guid);
                                                    map2.put("side",side);
                                                }
                                                guidSet.add(guid);

                                                if(map2.size() > 0){
                                                    activeUnitsist.add(map2);
                                                }

                                                //分组名称
                                                String parentGroup = facilityElement.elementText("ParentGroup");
                                                if(parentGroup != null){
                                                    for (Element groupElement : groupList) {
                                                        if (parentGroup.equals(groupElement.elementText("ID"))) {
                                                            String groupName = groupElement.elementText("Name");
                                                            map3.put("groupName",groupName);
                                                            map3.put("name",name);
                                                        }
                                                    }
                                                }else{
                                                    map3.put("groupName",name);
                                                    map3.put("name","");
                                                }
                                                //经纬度
                                                String Lon = facilityElement.elementText("Lon");
                                                String Lat = facilityElement.elementText("Lat");
                                                //经纬度转换并拼接
                                                String postion = this.getLocationString(Double.parseDouble(Lat),Double.parseDouble(Lon));
                                                map3.put("postion",postion);
                                                map3.put("side",side);
                                                ORBAGroupList.add(map3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // 推演方条令
                    Element doctrineElement = eachElement.element("Doctrine");
                    Map<String,Object> doctrineMap = this.sideDoctrine(doctrineElement,side);
                    doctrineList.add(doctrineMap);
                }
            }
            map.put("combatTarget",list);
            map.put("ActiveUnits",activeUnitsist);
            map.put("ORBAGroup",ORBAGroupList);
            map.put("sideDoctrine",doctrineList);
            map.put("mission",missionList);

            //气象条件
            List<Element> weatherElement = root.element("GlobalWeather").elements("WeatherProfile");
            List<Map<String, Object>> weatherList = new ArrayList<>();
            for (int i = 0; i < weatherElement.size(); i++) {
                Map<String, Object> weatherMap = new HashMap<>();
                //气温
                weatherMap.put("temp", weatherElement.get(i).element("Temp").getText()+"°C");
                //降水量
                int rainLeve = Integer.parseInt(weatherElement.get(i).element("RFR").getText());
                String rfr = this.getRainLevelStr(rainLeve);
                weatherMap.put("rfr", rfr);

                //天空云量
                float fur = Float.parseFloat(weatherElement.get(i).element("FUR").getText());
                String FUR = this.outPutFURMessage(fur);
                weatherMap.put("fur", FUR);
                //海况
                weatherMap.put("seaState", weatherElement.get(i).element("SS").getText()+"级海况");
                //地区
                weatherMap.put("area", root.element("Meta_ScenSetting").getText());
                weatherList.add(weatherMap);
            }
            map.put("weather",weatherList);
            scenarioList.add(map);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return scenarioList;
    }

    /**
     * 字节流转成成字符串
     *
     * @param
     * @return java.lang.String
     * @author xupei
     * @date 2023/3/16 15:42
     */
    public String convertInputStreamToString(InputStream inputStream){
        StringBuilder sb = new StringBuilder();
        String line = null;
        try {
            InputStreamReader streamReader = new InputStreamReader(inputStream, "UTF-8");
            BufferedReader reader = new BufferedReader(streamReader);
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
      * 日期格式成64位二进制
      *@author xupei
      *@date 2023/6/8 16:55
      *@param
      *@return long
    */
    private long ToBinary(String date){
        long binary = 0;
        SimpleDateFormat sdf =  new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date d = sdf.parse(date);
            long timestamp = d.getTime();
            binary = timestamp + 62135596800000L;
            if (binary > 4611686018427400000L) {
                binary += 4611686018427400000L;
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return binary;
    }

    /**
     * @description 读取文件流公共方法
     * @date 20200609
     * @author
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
     * 校验 JSONObject 是否为null(除属性外)
     * @param
     * @return cn.hutool.json.JSONObject
     * @author xupei
     * @date 2023/4/25 17:06
     */
    private JSONObject verificationComponent(Object object) {
        JSONObject jSONObject = new JSONObject();
        if (object instanceof JSONObject) {
            if (object != null) {
                jSONObject = (JSONObject) object;
            }
        } else if (object instanceof JSONArray) {
            //处理属性
            JSONArray jArray = JSONUtil.parseArray(object);
            if (jArray.size() > 0) {
                jSONObject = (JSONObject) object;
            }
        }
        return jSONObject;
    }
    /**
      * 将MultipartFile转换成File
      *@author xupei
      *@date 2023/6/21 11:33
      *@param
      *@return java.io.File
    */
    public File MultipartFileToFile(MultipartFile multipartFile){
        //获取文件名
        String fileName = multipartFile.getOriginalFilename();
        //获取文件后缀
        String prefix = fileName.substring(fileName.lastIndexOf("."));
        fileName = fileName.substring(0,fileName.lastIndexOf("."));
        try{
            File file = File.createTempFile(fileName,prefix);
            multipartFile.transferTo(file);
            return file;
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
    /**
      * 时间相减得到天数
      *@author xupei
      *@date 2023/7/5 15:23
      *@param
      *@return long
    */
    public long getDaySub(String beginDateStr,String endDateStr){
        long day = 0;
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date beginDate;
        Date endDate;
        try {
            beginDate = format.parse(beginDateStr);
            endDate = format.parse(endDateStr);
            day = (beginDate.getTime()-endDate.getTime())/(24*60*60*1000);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return day;
    }
    /**
      * 降雨量
      *@author xupei
      *@date 2023/8/28 10:31
      *@param
      *@return java.lang.String
    */
    private String getRainLevelStr(int rainLeve){
        String result;
        if (rainLeve == 0){
            result = "无雨";
        }else if (rainLeve < 5){
            result = "细雨";
        }else if (rainLeve < 10){
            result = "小雨";
        }else if (rainLeve < 20){
            result = "中雨";
        }else if (rainLeve < 30){
            result = "大雨";
        }else if (rainLeve < 40){
            result = "暴雨";
        }else{
            result = "特大暴雨";
        }
        return result;
    }
    /**
      *云量
      *@author xupei
      *@date 2023/8/28 10:36
      *@param
      *@return java.lang.String
    */
    public String outPutFURMessage(float fUR){
        String result;
        if (fUR > 0.9f){
            result = "高度为 0 - " + Math.round(0.60959994792938232 * 100.0) / 100.0+
                    "公里之间有有浓雾，高度为 "+
                    Math.round(2.1335999965667725 * 100.0) / 100.0+
                    " - "+
                    Math.round(10.972800254821777 * 100.0) / 100.0+
                    //" km"
                    "公里之间有浓厚的云覆盖";
        }else if (fUR > 0.8f) {
            result = "高度为 0 - " +Math.round(0.60959994792938232 * 100.0) / 100.0+
                    "公里之间有有薄雾，高度为 "+Math.round(2.1335999965667725 * 100.0) / 100.0+
                    " - "+Math.round(10.972800254821777 * 100.0) / 100.0+
                    //" km"
                    "公里之间有浓厚的云覆盖";
        }else if (fUR > 0.7f) {
            result = "高度为 "+Math.round(2.1335999965667725 * 100.0) / 100.0+
                    " - "+Math.round(4.8767995834350586 * 100.0) / 100.0+
                    " 公里之间有浓厚的中层云，高度为 "+Math.round(9.1440000534057617 * 100.0) / 100.0+
                    " - "+ Math.round(10.972800254821777 * 100.0) / 100.0+
                    " 公里之间有一般的高层云";
        }else if (fUR > 0.6f) {
            result = "高度为 "+Math.round(2.1335999965667725 * 100.0) / 100.0+
                    " - "+Math.round(4.8767995834350586 * 100.0) / 100.0+
                    " 公里之间有浓厚的中层云，高度为 "+Math.round(8.2295999526977539 * 100.0) / 100.0+
                    " - "+ Math.round(9.1440000534057617 * 100.0) / 100.0+
                    " 公里之间有一般的高层云";
        }else if (fUR > 0.5f) {
            result = "高度为 "+Math.round(7.619999885559082 * 100.0) / 100.0+
                    " - "+Math.round(8.53439998626709 * 100.0) / 100.0+
                    " 公里之间有一般的高层云";
        }else if (fUR > 0.4f) {
            result = "高度为 "+Math.round(2.1335999965667725 * 100.0) / 100.0+
                    " - "+Math.round(4.8767995834350586 * 100.0) / 100.0+
                    " 公里之间有一般的高层云";
        }else if (fUR > 0.3f) {
            result = "高度为 "+Math.round(0.60959994792938232 * 100.0) / 100.0+
                    " - "+Math.round(2.1335999965667725 * 100.0) / 100.0+
                    " 公里之间有一般的高层云";
        }else if (fUR > 0.2f) {
            result = "高度为 "+Math.round(6.0960001945495605 * 100.0) / 100.0+
                    " - "+Math.round(7.01039981842041 * 100.0) / 100.0+
                    " 公里之间有一般的高层云";
        }else if (fUR > 0.1f) {
            result = "高度为 "+Math.round(3.0480000972747803 * 100.0) / 100.0+
                    " - "+Math.round(4.8767995834350586 * 100.0) / 100.0+
                    " 公里之间有一般的高层云";
        }else if (fUR > 0.1f) {
            result = "高度为 "+Math.round(1.5240000486373901 * 100.0) / 100.0+
                    " - "+Math.round(2.1335999965667725 * 100.0) / 100.0+
                    " 公里之间有一般的高层云";
        }else {
            result = "晴天";
        }
        return result;
    }
    /**
      *经纬度转换度分秒
      *@author xupei
      *@date 2023/8/29 10:52
      *@param
      *@return java.lang.String
    */
    public String latLngDfm(double du){
        int du1 = (int) du;
        double tp = (du - du1)*60;
        int fen = (int) tp;
        double d = Math.abs(((tp - fen)*60));
        int miao = (int) Math.rint(d);
        return du1 + "°" + Math.abs(fen) + "'"+ miao + "\"";
    }
    /**
      *
      *@author xupei
      *@date 2023/8/29 11:14
      *@param
      *@return java.lang.String
    */
   public String getLocationString(double lat, double lon){
       String text;
       if (lat > 0.0){
           text = "N";
       }else {
           text = "S";
           lat = -lat;
       }
       String text2;
       if (lon > 0.0){
           text2 = "E";
       }else {
           text2 = "W";
           lon = -lon;
       }
       String lat1 = this.latLngDfm(lat);
       String lon1 = this.latLngDfm(lon);
        return lat1.trim() + text +","+lon1.trim() + text2;
   }
    /**
      * 推演方条令
      *@author xupei
      *@date 2023/8/30 11:41
      *@param
      *@return java.util.Map
    */
   public Map sideDoctrine(Element doctrineElement,String side){
       Map<String,Object> map = new HashMap<>();
       if (null != doctrineElement){
           map.put("side",side);
           //战略武器运用
           if(Integer.valueOf(doctrineElement.elementText("Nukes").toString()) == 0){
               map.put("nukes","授权 - 使用核武器");
           }else if (Integer.valueOf(doctrineElement.elementText("Nukes").toString()) == 1){
               map.put("nukes","不授权 - 禁止使用核武器");
           }
           //交战规则
           //武器控制状态，对空
           if(Integer.valueOf(doctrineElement.elementText("WCS_Air").toString()) == 0){
               map.put("WCSAir","自由开火 - 只要不是友方或中立方就开火");
           }else if (Integer.valueOf(doctrineElement.elementText("WCS_Air").toString()) == 1){
               map.put("WCSAir","谨慎开火 - 只有查证为敌方目标才能开火");
           }else if (Integer.valueOf(doctrineElement.elementText("WCS_Air").toString()) == 2){
               map.put("WCSAir","谨慎开火 - 只有查证为敌方目标才能开火");
           }
           //武器控制状态，对海
           if(Integer.valueOf(doctrineElement.elementText("WCS_Surface").toString()) == 0){
               map.put("WCSSurface","自由开火 - 只要不是友方或中立方就开火");
           }else if (Integer.valueOf(doctrineElement.elementText("WCS_Surface").toString()) == 1){
               map.put("WCSSurface","谨慎开火 - 只有查证为敌方目标才能开火");
           }else if (Integer.valueOf(doctrineElement.elementText("WCS_Surface").toString()) == 2){
               map.put("WCSSurface","谨慎开火 - 只有查证为敌方目标才能开火");
           }
           //武器控制状态，对潜
           if(Integer.valueOf(doctrineElement.elementText("WCS_Submarine").toString()) == 0){
               map.put("WCSSubmarine","自由开火 - 只要不是友方或中立方就开火");
           }else if (Integer.valueOf(doctrineElement.elementText("WCS_Submarine").toString()) == 1){
               map.put("WCSSubmarine","谨慎开火 - 只有查证为敌方目标才能开火");
           }else if (Integer.valueOf(doctrineElement.elementText("WCS_Submarine").toString()) == 2){
               map.put("WCSSubmarine","谨慎开火 - 只有查证为敌方目标才能开火");
           }
           //武器控制状态，对地
           if(Integer.valueOf(doctrineElement.elementText("WCS_Land").toString()) == 0){
               map.put("WCSLand","自由开火 - 只要不是友方或中立方就开火");
           }else if (Integer.valueOf(doctrineElement.elementText("WCS_Land").toString()) == 1){
               map.put("WCSLand","谨慎开火 - 只有查证为敌方目标才能开火");
           }else if (Integer.valueOf(doctrineElement.elementText("WCS_Land").toString()) == 2){
               map.put("WCSLand","谨慎开火 - 只有查证为敌方目标才能开火");
           }
           //受到攻击时忽略计划航线
           if(Integer.valueOf(doctrineElement.elementText("IPCWA").toString()) == 0){
               map.put("IPCWA","否");
           }else if (Integer.valueOf(doctrineElement.elementText("IPCWA").toString()) == 1){
               map.put("IPCWA","是");
           }
           //接战模糊位置目标
           if(Integer.valueOf(doctrineElement.elementText("BTAT").toString()) == 0){
               map.put("BTAT","忽略模糊性");
           }else if (Integer.valueOf(doctrineElement.elementText("BTAT").toString()) == 1){
               map.put("BTAT","乐观决策");
           }else if (Integer.valueOf(doctrineElement.elementText("BTAT").toString()) == 2){
               map.put("BTAT","悲观决策");
           }
           //接战临机出现目标
           if(Integer.valueOf(doctrineElement.elementText("ST").toString()) == 0){
               map.put("ST","否（只与任务相关的目标交战）");
           }else if (Integer.valueOf(doctrineElement.elementText("ST").toString()) == 1){
               map.put("ST","是（可与任何目标交战）");
           }
           //电磁管控
           //受到攻击时忽略电磁管控
           if(Integer.valueOf(doctrineElement.elementText("IgnoreEMCONUnderAttack").toString()) == 0){
               map.put("IgnoreEMCONUnderAttack","否");
           }else if (Integer.valueOf(doctrineElement.elementText("IgnoreEMCONUnderAttack").toString()) == 1){
               map.put("IgnoreEMCONUnderAttack","是");
           }
           //杂项
           //鱼雷使用动力航程
           if(Integer.valueOf(doctrineElement.elementText("UseTorpedoesKinematicRange").toString()) == 0){
               map.put("UseTorpedoesKinematicRange","自动与手动发射都使用动力航程");
           }else if (Integer.valueOf(doctrineElement.elementText("UseTorpedoesKinematicRange").toString()) == 1){
               map.put("UseTorpedoesKinematicRange","只有手动发射时使用动力航程");
           }else if (Integer.valueOf(doctrineElement.elementText("UseTorpedoesKinematicRange").toString()) == 2){
               map.put("UseTorpedoesKinematicRange","使用实际航程");
           }
           //自动规避
           if(Integer.valueOf(doctrineElement.elementText("AE").toString()) == 0){
               map.put("AE","否");
           }else if (Integer.valueOf(doctrineElement.elementText("AE").toString()) == 1){
               map.put("AE","是");
           }
           //加油/补给
           if(Integer.valueOf(doctrineElement.elementText("UR").toString()) == 0){
               map.put("UR","允许，但不允许加油机对加油机加油");
           }else if (Integer.valueOf(doctrineElement.elementText("UR").toString()) == 1){
               map.put("UR","不允许");
           }else if (Integer.valueOf(doctrineElement.elementText("UR").toString()) == 2){
               map.put("UR","允许");
           }
           //对所选单元进行加油/补给
           if(Integer.valueOf(doctrineElement.elementText("RS").toString()) == 0){
               map.put("RS","选择最近的加油机");
           }else if (Integer.valueOf(doctrineElement.elementText("RS").toString()) == 1){
               map.put("RS","选择位于我们和目标之间的加油机");
           }else if (Integer.valueOf(doctrineElement.elementText("RS").toString()) == 2){
               map.put("RS","优先考虑位于我们和目标之间的加油机, 但不允许往回飞");
           }
           //对所选单元进行加油/补给
           if(doctrineElement.elementText("RS_Player").toString().equals("True")){
               map.put("RSPlayer","是");
           }else if (doctrineElement.elementText("RS_Player").toString().equals("False")){
               map.put("RSPlayer","否");
           }
           //空中作战行动
           //空战节奏
           if(Integer.valueOf(doctrineElement.elementText("AirOpsTempo").toString()) == 0){
               map.put("AirOpsTempo","高强度出动");
           }else if (Integer.valueOf(doctrineElement.elementText("AirOpsTempo").toString()) == 1){
               map.put("AirOpsTempo","一般强度出动");
           }
           //快速出动
           if(Integer.valueOf(doctrineElement.elementText("QuickTurnAround").toString()) == 0){
               map.put("QuickTurnAround","是");
           }else if (Integer.valueOf(doctrineElement.elementText("QuickTurnAround").toString()) == 1){
               map.put("QuickTurnAround","战斗机与反潜机挂载");
           }else if (Integer.valueOf(doctrineElement.elementText("QuickTurnAround").toString()) == 2){
               map.put("QuickTurnAround","否");
           }
           //燃油状态，预先规划
           if(Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 0){
               map.put("BingoJoker","Bingo: 达到计划储备燃油状态立即终止任务返回基地");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 1){
               map.put("BingoJoker","Joker: 剩余10%任务燃油时即终止任务返回基地（即超过10%的Bingo）");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 2){
               map.put("BingoJoker","Joker: 超过Bingo状态20%");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 3){
               map.put("BingoJoker","Joker: 超过Bingo状态25%");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 4){
               map.put("BingoJoker","Joker: 超过Bingo状态30%");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 5){
               map.put("BingoJoker","Joker: 超过Bingo状态40%");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 6){
               map.put("BingoJoker","Joker: 超过Bingo状态50%");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 7){
               map.put("BingoJoker","Joker: 超过Bingo状态60%");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 8){
               map.put("BingoJoker","Joker: 超过Bingo状态70%");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 9){
               map.put("BingoJoker","Joker: 超过Bingo状态75%");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 10){
               map.put("BingoJoker","Joker: 超过Bingo状态80%");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJoker").toString()) == 11){
               map.put("BingoJoker","Joker: 超过Bingo状态90%");
           }
           //燃油状态-返航
           if(Integer.valueOf(doctrineElement.elementText("BingoJokerRTB").toString()) == 0){
               map.put("BingoJokerRTB","否, 当达到燃油状态时作战单元并不返回基地");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJokerRTB").toString()) == 1){
               map.put("BingoJokerRTB","是, 当飞行编队中最后一架飞机达到燃油状态时返回基地(警告: 并不建议!)");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJokerRTB").toString()) == 2){
               map.put("BingoJokerRTB","是, 当飞行编队中第一架飞机达到燃油状态时返回基地");
           }else if (Integer.valueOf(doctrineElement.elementText("BingoJokerRTB").toString()) == 3){
               map.put("BingoJokerRTB","是, 当飞机达到燃油状态时离开飞机编队返回机场");
           }
           //武器状态，预先规划
           if(Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 0){
               map.put("WinchesterShotgun","使用挂载设置");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 2001){
               map.put("WinchesterShotgun","任务武器已耗光，立即脱离战斗");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 2002){
               map.put("WinchesterShotgun","任务武器已耗光.允许使用航炮对临机目标进行打击（推荐）");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 3001){
               map.put("WinchesterShotgun","所有超视距与防区外打击武器已经耗光.立即脱离战斗");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 3002){
               map.put("WinchesterShotgun","所有超视距与防区外打击武器已经耗光. 允许使用视距内或防区内打击武器对较易攻击的临机出现目标进行攻击. 不使用航炮");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 3003){
               map.put("WinchesterShotgun","所有超视距与防区外打击武器已经耗光. 允许使用视距内、防区内打击武器或者航炮对较易攻击的临机出现目标进行攻击");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 5001){
               map.put("WinchesterShotgun","使用超视距或防区外打击武器进行一次交战.立即脱离战斗");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 5002){
               map.put("WinchesterShotgun","使用超视距或防区外打击武器进行一次交战. 允许使用视距内或防区内打击武器对较易攻击的临机出现目标进行攻击. 不使用航炮");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 5003){
               map.put("WinchesterShotgun","使用超视距或防区外打击武器进行一次交战. 允许使用视距内、防区内打击武器或者航炮对较易攻击的临机出现目标进行攻击");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 5005){
               map.put("WinchesterShotgun","同时使用超视距/视距内或防区外/防区内打击武器进行一次交战.不使用航炮");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 5006){
               map.put("WinchesterShotgun","同时使用超视距/视距内或防区外/防区内打击武器进行一次交战. 允许使用航炮对较易攻击的临机出现目标进行攻击");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 5011){
               map.put("WinchesterShotgun","使用视距内或防区内打击武器进行一次交战. 立即脱离战斗");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 5012){
               map.put("WinchesterShotgun","使用视距内或防区内打击武器进行一次交战. 允许使用航炮与临机出现目标格斗");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 5021){
               map.put("WinchesterShotgun","使用航炮进行一次交战");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 4001){
               map.put("WinchesterShotgun","25%相关武器已经耗光. 立即脱离战斗");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 4002){
               map.put("WinchesterShotgun","25%相关武器已经耗光. 允许与临机出现目标交战，包括航炮");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 4011){
               map.put("WinchesterShotgun","50%相关武器已经耗光. 立即脱离战斗");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 4012){
               map.put("WinchesterShotgun","50%相关武器已经耗光. 允许与临机出现目标交战，包括航炮");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 4021){
               map.put("WinchesterShotgun","75%相关武器已经耗光. 立即脱离战斗");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgun").toString()) == 4022){
               map.put("WinchesterShotgun","75%相关武器已经耗光. 允许与临机出现目标交战，包括航炮");
           }
           //武器状态-返航
           if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgunRTB").toString()) == 0){
               map.put("WinchesterShotgunRTB","否, 飞机达到武器状态时并不返回基地");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgunRTB").toString()) == 1){
               map.put("WinchesterShotgunRTB","是, 当飞行编队中最后一架飞机达到武器状态时返回基地");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgunRTB").toString()) == 2){
               map.put("WinchesterShotgunRTB","是, 当飞行编队中第一架飞机达到武器状态时返回基地");
           }else if (Integer.valueOf(doctrineElement.elementText("WinchesterShotgunRTB").toString()) == 3){
               map.put("WinchesterShotgunRTB","是, 当达到武器状态时飞机离开飞行编队返回基地");
           }
           //空对地扫射（航炮）
           if (Integer.valueOf(doctrineElement.elementText("GS").toString()) == 0){
               map.put("GS","否");
           }else if (Integer.valueOf(doctrineElement.elementText("GS").toString()) == 1){
               map.put("GS","是");
           }
           //抛弃弹药
           if (Integer.valueOf(doctrineElement.elementText("JettisonOrdnance").toString()) == 0){
               map.put("JettisonOrdnance","否");
           }else if (Integer.valueOf(doctrineElement.elementText("JettisonOrdnance").toString()) == 1){
               map.put("JettisonOrdnance","受到攻击时抛弃弹药");
           }
           //防空禁止开火
           if (doctrineElement.elementText("HoldFireInADIZ").toString().equals("False")){
               map.put("HoldFireInADIZ","否");
           }else if (doctrineElement.elementText("HoldFireInADIZ").toString().equals("True")){
               map.put("HoldFireInADIZ","是");
           }
           //防空禁止开火半径
           map.put("HoldFireInADIZRadius",doctrineElement.elementText("HoldFireInADIZRadius"));
           //反舰作战行动
           //以反舰模式使用舰空导弹
           if (Integer.valueOf(doctrineElement.elementText("SAM_ASUW").toString()) == 0){
               map.put("SAMASUW","否");
           }else if (Integer.valueOf(doctrineElement.elementText("SAM_ASUW").toString()) == 1){
               map.put("SAMASUW","是，以舰舰模式使用舰空导弹");
           }
           //与目标保持距离
           if (Integer.valueOf(doctrineElement.elementText("MS").toString()) == 0){
               map.put("MS","否");
           }else if (Integer.valueOf(doctrineElement.elementText("MS").toString()) == 1){
               map.put("MS","是");
           }
           //反潜作战行动
           //规避搜索
           if (Integer.valueOf(doctrineElement.elementText("AvoidContact").toString()) == 0){
               map.put("AvoidContact","否");
           }else if (Integer.valueOf(doctrineElement.elementText("AvoidContact").toString()) == 1){
               map.put("AvoidContact","是，除非自防御");
           }else if (Integer.valueOf(doctrineElement.elementText("AvoidContact").toString()) == 2){
               map.put("AvoidContact","是，总是如此");
           }
           //探测到威胁进行下潜
           if (Integer.valueOf(doctrineElement.elementText("DiveWhenThreatsDetected").toString()) == 0){
               map.put("DiveWhenThreatsDetected","是, 当电子侦察措施探测和目标接近时");
           }else if (Integer.valueOf(doctrineElement.elementText("DiveWhenThreatsDetected").toString()) == 1){
               map.put("DiveWhenThreatsDetected","是, 当潜望镜或能探测水面目标雷达搜索时");
           }else if (Integer.valueOf(doctrineElement.elementText("DiveWhenThreatsDetected").toString()) == 2){
               map.put("DiveWhenThreatsDetected","是, 当水面舰艇37.04公里内或飞机在55.56公里内");
           }else if (Integer.valueOf(doctrineElement.elementText("DiveWhenThreatsDetected").toString()) == 3){
               map.put("DiveWhenThreatsDetected","否");
           }
           //电池充电%，出航/阵位
           if (Integer.valueOf(doctrineElement.elementText("RechargePercentagePatrol").toString()) == -101){
               map.put("RechargePercentagePatrol","当电池耗光电量");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentagePatrol").toString()) == 10){
               map.put("RechargePercentagePatrol","当电池剩10%电量");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentagePatrol").toString()) == 20){
               map.put("RechargePercentagePatrol","20%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentagePatrol").toString()) == 30){
               map.put("RechargePercentagePatrol","30%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentagePatrol").toString()) == 40){
               map.put("RechargePercentagePatrol","40%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentagePatrol").toString()) == 50){
               map.put("RechargePercentagePatrol","50%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentagePatrol").toString()) == 60){
               map.put("RechargePercentagePatrol","60%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentagePatrol").toString()) == 70){
               map.put("RechargePercentagePatrol","70%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentagePatrol").toString()) == 80){
               map.put("RechargePercentagePatrol","80%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentagePatrol").toString()) == 90){
               map.put("RechargePercentagePatrol","90%");
           }
           //电池充电%，进攻/防御
           if (Integer.valueOf(doctrineElement.elementText("RechargePercentageAttack").toString()) == -101){
               map.put("RechargePercentageAttack","当电池耗光电量");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentageAttack").toString()) == 10){
               map.put("RechargePercentageAttack","当电池剩10%电量");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentageAttack").toString()) == 20){
               map.put("RechargePercentageAttack","20%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentageAttack").toString()) == 30){
               map.put("RechargePercentageAttack","30%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentageAttack").toString()) == 40){
               map.put("RechargePercentageAttack","40%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentageAttack").toString()) == 50){
               map.put("RechargePercentageAttack","50%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentageAttack").toString()) == 60){
               map.put("RechargePercentageAttack","60%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentageAttack").toString()) == 70){
               map.put("RechargePercentageAttack","70%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentageAttack").toString()) == 80){
               map.put("RechargePercentageAttack","80%");
           }else if (Integer.valueOf(doctrineElement.elementText("RechargePercentageAttack").toString()) == 90){
               map.put("RechargePercentageAttack","90%");
           }
           //使用AIP推进技术
           if (Integer.valueOf(doctrineElement.elementText("AIPUsage").toString()) == 0){
               map.put("AIPUsage","否");
           }else if (Integer.valueOf(doctrineElement.elementText("AIPUsage").toString()) == 1){
               map.put("AIPUsage","是，当参与进攻或防御行动时");
           }else if (Integer.valueOf(doctrineElement.elementText("AIPUsage").toString()) == 2){
               map.put("AIPUsage","是，总是如此");
           }
           //吊放声纳
           if (Integer.valueOf(doctrineElement.elementText("DippingSonar").toString()) == 0){
               map.put("DippingSonar","盘旋于46米高度时自动部署");
           }else if (Integer.valueOf(doctrineElement.elementText("DippingSonar").toString()) == 1){
               map.put("DippingSonar","只能人工部署或分配到任务");
           }
           //电磁管控设置
           //雷达
           if (Integer.valueOf(doctrineElement.elementText("E_Radar").toString()) == 0){
               map.put("ERadar","被动");
           }else if (Integer.valueOf(doctrineElement.elementText("E_Radar").toString()) == 1){
               map.put("ERadar","主动");
           }
           //声呐
           if (Integer.valueOf(doctrineElement.elementText("E_Sonar").toString()) == 0){
               map.put("ESonar","被动");
           }else if (Integer.valueOf(doctrineElement.elementText("E_Sonar").toString()) == 1){
               map.put("ESonar","主动");
           }
           //干扰
           if (Integer.valueOf(doctrineElement.elementText("E_OECM").toString()) == 0){
               map.put("EOECM","被动");
           }else if (Integer.valueOf(doctrineElement.elementText("E_OECM").toString()) == 1){
               map.put("EOECM","主动");
           }
       }
       return map;
   }
   /**
     * 任务类型
     *@author xupei
     *@date 2023/8/30 11:41
     *@param
     *@return
   */
   public String taskType(String task,int code){
       String type = "";
       //打击
       if(task.equals("Strike")){
            if(code == 0){
                type = "打击/空中截击";
            }else if(code == 1){
                type = "打击/对陆打击";
            }else if(code == 2){
                type = "打击/对海打击";
            }else if(code == 3){
                type = "打击/对潜突击";
            }
       }
       //巡逻
       if(task.equals("Patrol")){
           if(code == 0){
               type = "巡逻/反潜巡逻";
           }else if(code == 1){
               type = "巡逻/反水面战巡逻";
           }else if(code == 2){
               type = "巡逻/空战巡逻";
           }else if(code == 3){
               type = "巡逻/反地面战巡逻";
           }else if(code == 4){
               type = "巡逻/反水面及地面战巡逻";
           }else if(code == 5){
               type = "巡逻/压制敌防空巡逻";
           }else if(code == 6){
               type = "巡逻/海上控制巡逻";
           }
       }
       //支援
       if(task.equals("SupportMission")){
           type = "支援";
       }
       //转场
       if(task.equals("FerryMission")){
           type = "转场";
       }
       //布雷
       if(task.equals("MiningMission")){
           type = "布雷";
       }
       //扫雷
       if(task.equals("MineClearingMission")){
           type = "扫雷";
       }
       //投送
       if(task.equals("CargoMission")){
           type = "投送选项";
       }
       return type;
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

    public void setDbHostedrecordsMapper(DbHostedrecordsMapper dbHostedrecordsMapper) {
        this.dbHostedrecordsMapper = dbHostedrecordsMapper;
    }

    public void setDeployfileMapper(DeployfileMapper deployfileMapper) {
        this.deployfileMapper = deployfileMapper;
    }

    public DbHostedrecordsMapper getDbHostedrecordsMapper() {
        return dbHostedrecordsMapper;
    }

    public DeployfileMapper getDeployfileMapper() {
        return deployfileMapper;
    }
}