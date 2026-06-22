package com.hsfw.pmbasicdata.service.impl;

import com.esotericsoftware.kryo.Kryo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dao.base.linetable.aircraft.*;
import com.hsfw.dbmodule.dao.base.linetable.ship.*;
import com.hsfw.dbmodule.entity.base.ImageDO;
import com.hsfw.dbmodule.entity.base.linetable.aircraft.*;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.EquipDataService;
import com.hsfw.pmbasicdata.utils.GlobalFinalData;
import com.hsfw.pmbasicdata.utils.JsonUtils;
import com.hsfw.pmbasicdata.utils.SystemUtils;
import com.hsfw.pmbasicdata.utils.TableConfigData;
import freemarker.template.Configuration;
import freemarker.template.Template;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.SerializationUtils;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;
/*import sun.misc.BASE64Encoder;*/
import org.apache.commons.codec.binary.Base64;

import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
public class EquipDataServiceImpl implements EquipDataService {
    @Autowired
    GetBasicDataDao getBasicDataDao;

    String columnname = "columnname";
    String value = "value";
    static String dataship = "dataship";
    static String dataaircraft = "dataaircraft";
    static String datasubmarine = "datasubmarine";
    static String datafacility = "datafacility";
    static String datasatellite = "datasatellite";
    static String dataweapon = "dataweapon";

    String sensors = "sensors";
    String comms = "comms";
    String mounts = "mounts";
    String loadouts = "loadouts";
    String signatures = "signatures";
    String weaponsignatures = "weaponsignatures";
    String codes = "codes";
    String propulsion = "propulsion";
    String fuel = "fuel";
    String aircraftfacilities = "aircraftfacilities";
    String magazines = "magazines";
    String warheads = "warheads";
    String targets = "targets";
    String dockingfacilities = "dockingfacilities";
    String directors = "directors";
    String wra = "wra";
    String weapondamageability = "weapondamageability";
    String capabilities = "capabilities";
    String frequencyilluminate = "frequencyilluminate";
    String frequencysearchandtrack = "frequencysearchandtrack";
    String sensorgroups = "sensorgroups";
    // 电子侦察
    String electronicreconnaissancerability = "electronicreconnaissancerability";
    String detectability = "detectability";
    String radarradiateopmodefeature = "radarradiateopmodefeature";
    String commradiateopmodefeature = "commradiateopmodefeature";
    String performance = "performance";
    // 武器
    String weapons = "weapons";
    String loadoutweapons = "loadoutweapons";
    String mobilecategory = "mobilecategory";
    String loadoutmissionprofile = "loadoutmissionprofile";
    /**
     * 组装前台数据需要的key
     */
    String tableHead = "tableHead";
    String nodes = "nodes";
    String num = "num";
    String entityImage = "entityImage";
    String iconImage = "iconImage";
    String tablename = "tablename";
    String translate = "translate";
    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    SystemUtils systemUtils;
    /**
     * 实体表名和图片表的对应关系map
     * */
    static HashMap<String, String> imageTableMap;
    private static Configuration configuration;
    static {
        configuration = new Configuration(Configuration.VERSION_2_3_23);
        configuration.setDefaultEncoding("UTF-8");
        try {
            /*打jar包，必须采用这个方式，才能获取到模板文件*/
            configuration.setClassForTemplateLoading(GetBasicDataServiceImpl.class, "/");
        } catch (Exception e) {
            e.printStackTrace();
        }

        imageTableMap = new HashMap<>();
        imageTableMap.put(dataaircraft, "aircraftimage");
        imageTableMap.put(dataship, "shipimage");
        imageTableMap.put(datasubmarine, "submarineimage");
        imageTableMap.put(datafacility, "facilityimage");
        imageTableMap.put(datasatellite, "satelliteimage");
        imageTableMap.put(dataweapon, "weaponimage");
    }


    /**
     * 配置对象
     * */
    private static TableConfigData configData = TableConfigData.getInstance();
    /**
     * 用于对配置数据进行深拷贝的对象
     * */
    private static Kryo kryo = new Kryo();

    /**
     * @author 邓康欣
     * @date 20200820
     * @description 根据选中实体数据导出装备数据word文档
     * @param data 前台选中的实体
     * @return 详情数据
     */
    @Override
    public File exportEquipDoc(String data) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        List<HashMap<String, String>> mData = new ArrayList<>();
        try {
            mData = JsonUtils.getObjectMapper().readValue(data, ArrayList.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        Set<String> shipSet = new HashSet<>();
        Set<String> aircraftSet = new HashSet<>();
        Set<String> submarineSet = new HashSet<>();
        Set<String> facilitySet = new HashSet<>();
        Set<String> satelliteSet = new HashSet<>();
        Set<String> weaponSet = new HashSet<>();

        for(HashMap<String, String> eachData : mData){
            String type = eachData.get("entitytype");
            String guid = eachData.get("guid");
            if(type.equalsIgnoreCase("aircraft")){
                aircraftSet.add(guid);
            }else if(type.equalsIgnoreCase("ship")){
                shipSet.add(guid);
            }else if(type.equalsIgnoreCase("submarine")){
                submarineSet.add(guid);
            }else if(type.equalsIgnoreCase("facility")){
                facilitySet.add(guid);
            }else if(type.equalsIgnoreCase("satellite")){
                satelliteSet.add(guid);
            }else if(type.equalsIgnoreCase("weapon")){
                weaponSet.add(guid);
            }
        }

        /*2019/10/23 邓康欣 取数据*/
        Map<String, Object> dataMap = getData(shipSet, aircraftSet, submarineSet, facilitySet, satelliteSet, weaponSet,userId);
        /*2019/10/23 邓康欣 生成word*/
        File docFile = insertDataForWord(dataMap);

        return docFile;
    }

    /**
     * @author 邓康欣
     * @date 20200820
     * @description 从数据库中取对应实体的数据
     * @param shipSet 水面舰艇guid集合
     * @param aircraftSet 飞机guid集合
     * @param submarineSet 潜艇guid集合
     * @param facilitySet 地面兵力与设施guid集合
     * @param satelliteSet 卫星guid集合
     * @param selectedWeaponSet 武器guid集合
     * @return 类型为Map<String, Object>的特定格式的数据，用于插入word文档
     */
    private Map<String, Object> getData(Set<String> shipSet, Set<String> aircraftSet, Set<String> submarineSet, Set<String> facilitySet,
                                        Set<String> satelliteSet, Set<String> selectedWeaponSet,String userId) {
        Set<String> sensorSet = new HashSet<>(); /*传感器的set集合*/
        Set<String> weaponSet= new HashSet<>(); /*武器的set集合*/
        Map<String, Object> dataMap = new HashMap<>();

        List<Map<String, Object>> aircraftList = new ArrayList<>();
        List<Map<String, Object>> shipList = new ArrayList<>();
        List<Map<String, Object>> submarineList = new ArrayList<>();
        List<Map<String, Object>> facilityList = new ArrayList<>();
        List<Map<String, Object>> satelliteList = new ArrayList<>();
        List<Map<String, Object>> weaponList = new ArrayList<>();
        List<Map<String, Object>> sensorList = new ArrayList<>();

        try{
            /*取飞机的所有数据*/
            Iterator<String> aircraftIterator = aircraftSet.iterator();
            while (aircraftIterator.hasNext()) {
                String eachGuid = aircraftIterator.next();
                HashMap<String, String> overallData = getBasicDataDao.getAircraftOverallData(eachGuid,userId);
                if(null != overallData){
                    Map<String, Object> middleMap = new HashMap<>();

                    // 总体数据展示列
                    List<HashMap<String, Object>> overallField = kryo.copy(configData.getTableData().get(dataaircraft));
                    // 数据组装
                    for (HashMap<String, Object> eachFieldMap : overallField) {
                        String columnNameValue = String.valueOf(eachFieldMap.get(columnname)).toLowerCase();
                        // 设置值
                        if (overallData.containsKey(columnNameValue)) {
                            String dataValue = String.valueOf(overallData.get(columnNameValue));
                            eachFieldMap.put(value, dataValue.equals("null")?"":dataValue);
                        } else {
                            // 如果没有，存一个空字符
                            eachFieldMap.put(value, "");
                        }
                    }

                    middleMap.put("aircraftData", replaceSpecialCharacter(overallField));
                    ImageDO imageBytes =  getBasicDataDao.getEntityImage1(imageTableMap.get(dataaircraft), eachGuid,userId);
                    if (ObjectUtils.isNotEmpty(imageBytes)) {
                        middleMap.put("entityImage", Base64.encodeBase64String(imageBytes.getImage()));
                    }

                    /*取传感器id放入set集合中*/
                    List<HashMap<String,String>> sensorMap = getBasicDataDao.getSensorComponentDataByGuid("DATAAIRCRAFTSENSORS", eachGuid,userId);
                    for(Map<String,String> eachMap : sensorMap){
                        String sensorGuid = eachMap.get("componentguid");
                        sensorSet.add(sensorGuid);
                    }
                    /*挂架连接到武器，取武器的DBID*/
                    List<HashMap<String, String>> aircraftMount = getBasicDataDao.getMountComponentDataByGuid("DATAAIRCRAFTMOUNTS", eachGuid,userId);
                    for(Map<String, String> map : aircraftMount){
                        String mountGuid = map.get("componentguid");
                        List<HashMap<String,String>> eachWeaponData = getBasicDataDao.getWeaponComponentDataByGuid("DATAMOUNTWEAPONS", mountGuid,userId);
                        for(Map<String,String> eachMap : eachWeaponData){
                            weaponSet.add(eachMap.get("weaponguid"));
                        }
                    }

                    /*挂载方案连接到武器，取武器的DBID*/
                    List<HashMap<String, String>> aircraftLoadout = getBasicDataDao.getLoadoutComponentDataByGuid("DATAAIRCRAFTLOADOUTS", eachGuid,userId);
                    for(Map<String, String> map : aircraftLoadout){
                        String loadoutGuid = map.get("componentguid");
                        List<HashMap<String, String>> eachWeaponData = getBasicDataDao.getLoadoutweaponComponentDataByGuid("DATALOADOUTWEAPONS", loadoutGuid,userId);
                        for(HashMap<String, String> eachMap : eachWeaponData){
                            weaponSet.add(eachMap.get("weaponguid"));
                        }
                    }

                    /*加载组件信息*/
                    middleMap.put("sensor", replaceSpecialCharacter(sensorMap));
                    middleMap.put("mount", replaceSpecialCharacter(aircraftMount));
                    middleMap.put("loadout", replaceSpecialCharacter(aircraftLoadout));
                    middleMap.put("comm", replaceSpecialCharacter(getBasicDataDao.getCommComponentDataByGuid("DATAAIRCRAFTCOMMS", eachGuid,userId)));
                    middleMap.put("signature", replaceSpecialCharacter(getBasicDataDao.getSignatureComponentDataByGuid("DATAAIRCRAFTSIGNATURES", eachGuid,userId)));
                    middleMap.put("codes", replaceSpecialCharacter(getBasicDataDao.getCodeComponentDataByGuid("DATAAIRCRAFTCODES", "ENUMAIRCRAFTCODE", eachGuid,userId)));
                    middleMap.put("propulsion", replaceSpecialCharacter(getBasicDataDao.getPropulsionComponentDataByGuid("DATAAIRCRAFTPROPULSION", eachGuid,userId)));
                    middleMap.put("fuel", replaceSpecialCharacter(getBasicDataDao.getFuelComponentDataByGuid("DATAAIRCRAFTFUEL", eachGuid,userId)));
                    middleMap.put("aircraftfacility", replaceSpecialCharacter(getBasicDataDao.getAircraftFacilitiesComponentDataByGuid("DATAHOSTAIRAIRCRAFTFACILITIES", eachGuid,userId)));

                    aircraftList.add(middleMap);
                }
            }
            /*取水面舰艇的所有数据*/
            Iterator<String> shipIterator = shipSet.iterator();
            while (shipIterator.hasNext()) {
                String eachGuid = shipIterator.next();
                HashMap<String, String> overallData = getBasicDataDao.getShipOverallData(eachGuid,userId);
                if(null != overallData){
                    Map<String, Object> middleMap = new HashMap<>();

                    // 总体数据展示列
                    List<HashMap<String, Object>> overallField = kryo.copy(configData.getTableData().get(dataship));
                    // 数据组装
                    for (HashMap<String, Object> eachFieldMap : overallField) {
                        String columnNameValue = String.valueOf(eachFieldMap.get(columnname)).toLowerCase();
                        // 设置值
                        if (overallData.containsKey(columnNameValue)) {
                            String dataValue = String.valueOf(overallData.get(columnNameValue));
                            eachFieldMap.put(value, dataValue.equals("null")?"":dataValue);
                        } else {
                            // 如果没有，存一个空字符
                            eachFieldMap.put(value, "");
                        }
                    }

                    middleMap.put("shipData", replaceSpecialCharacter(overallField));
                    ImageDO imageBytes =  getBasicDataDao.getEntityImage1(imageTableMap.get(dataaircraft), eachGuid,userId);
                    if (ObjectUtils.isNotEmpty(imageBytes)) {
                        middleMap.put("entityImage", Base64.encodeBase64String(imageBytes.getImage()));
                    }

                    /*取传感器id放入set集合中*/
                    List<HashMap<String, String>> sensorMap = getBasicDataDao.getSensorComponentDataByGuid("DATASHIPSENSORS", eachGuid,userId);
                    for(HashMap<String, String> eachMap : sensorMap){
                        String sensorGuid = eachMap.get("componentguid");
                        sensorSet.add(sensorGuid);
                    }

                    /*挂架连接到武器，取武器的DBID*/
                    List<HashMap<String, String>> shipMount = getBasicDataDao.getMountComponentDataByGuid("DATASHIPMOUNTS", eachGuid,userId);
                    for(HashMap<String, String> map : shipMount){
                        String mountGuid = map.get("componentguid");
                        List<HashMap<String, String>> eachWeaponData = getBasicDataDao.getWeaponComponentDataByGuid("DATAMOUNTWEAPONS", mountGuid,userId);
                        for(HashMap<String, String> eachMap : eachWeaponData){
                            weaponSet.add(eachMap.get("weaponguid"));
                        }
                    }
                    /*弹药库连接到武器，取武器的DBID*/
                    List<HashMap<String, String>> shipMagazine = getBasicDataDao.getMagazineComponentDataByGuid("DATASHIPMAGAZINES", eachGuid,userId);
                    for(HashMap<String, String> map : shipMagazine){
                        String mountGuid = map.get("componentguid");
                        List<HashMap<String, String>> eachWeaponData = getBasicDataDao.getWeaponComponentDataByGuid("DATAMAGAZINEWEAPONS", mountGuid,userId);
                        for(HashMap<String, String> eachMap : eachWeaponData){
                            weaponSet.add(eachMap.get("weaponguid"));
                        }
                    }

                    middleMap.put("sensor", replaceSpecialCharacter(sensorMap));
                    middleMap.put("mount", replaceSpecialCharacter(shipMount));
                    middleMap.put("magazine", replaceSpecialCharacter(shipMagazine));
                    middleMap.put("comm", replaceSpecialCharacter(getBasicDataDao.getCommComponentDataByGuid("DATASHIPCOMMS", eachGuid,userId)));
                    middleMap.put("signature", replaceSpecialCharacter(getBasicDataDao.getSignatureComponentDataByGuid("DATASHIPSIGNATURES", eachGuid,userId)));
                    middleMap.put("codes", replaceSpecialCharacter(getBasicDataDao.getCodeComponentDataByGuid("DATASHIPCODES", "ENUMSHIPCODE", eachGuid,userId)));
                    middleMap.put("propulsion", replaceSpecialCharacter(getBasicDataDao.getPropulsionComponentDataByGuid("DATASHIPPROPULSION", eachGuid,userId)));
                    middleMap.put("fuel", replaceSpecialCharacter(getBasicDataDao.getFuelComponentDataByGuid("DATASHIPFUEL", eachGuid,userId)));
                    middleMap.put("aircraftfacility", replaceSpecialCharacter(getBasicDataDao.getAircraftFacilitiesComponentDataByGuid("DATASHIPAIRCRAFTFACILITIES", eachGuid,userId)));
                    middleMap.put("dockingfacility",replaceSpecialCharacter(getBasicDataDao.getDockingFacilitiesComponentDataByGuid("DATASHIPDOCKINGFACILITIES", eachGuid,userId)));

                    shipList.add(middleMap);
                }
            }

            /*取潜艇的所有数据*/
            Iterator<String> submarineIterator = submarineSet.iterator();
            while (submarineIterator.hasNext()) {
                String eachGuid = submarineIterator.next();
                HashMap<String, String> overallData = getBasicDataDao.getSubmarineOverallData(eachGuid,userId);
                if(null != overallData){
                    Map<String, Object> middleMap = new HashMap<>();

                    // 总体数据展示列
                    List<HashMap<String, Object>> overallField = kryo.copy(configData.getTableData().get(datasubmarine));
                    // 数据组装
                    for (HashMap<String, Object> eachFieldMap : overallField) {
                        String columnNameValue = String.valueOf(eachFieldMap.get(columnname)).toLowerCase();
                        // 设置值
                        if (overallData.containsKey(columnNameValue)) {
                            String dataValue = String.valueOf(overallData.get(columnNameValue));
                            eachFieldMap.put(value, dataValue.equals("null")?"":dataValue);
                        } else {
                            // 如果没有，存一个空字符
                            eachFieldMap.put(value, "");
                        }
                    }

                    middleMap.put("submarineData", replaceSpecialCharacter(overallField));
                    ImageDO imageBytes =  getBasicDataDao.getEntityImage1(imageTableMap.get(dataaircraft), eachGuid,userId);
                    if (ObjectUtils.isNotEmpty(imageBytes)) {
                        middleMap.put("entityImage", Base64.encodeBase64String(imageBytes.getImage()));
                    }

                    /*取传感器id放入set集合中*/
                    List<HashMap<String, String>> sensorMap = getBasicDataDao.getSensorComponentDataByGuid("DATASUBMARINESENSORS", eachGuid,userId);
                    for(HashMap<String, String> eachMap : sensorMap){
                        String sensorId = eachMap.get("componentguid");
                        sensorSet.add(sensorId);
                    }

                    /*挂架连接到武器，取武器的DBID*/
                    List<HashMap<String, String>> submarineMount = getBasicDataDao.getMountComponentDataByGuid("DATASUBMARINEMOUNTS", eachGuid,userId);
                    for(Map<String, String> map : submarineMount){
                        String mountGuid = map.get("componentguid");
                        List<HashMap<String, String>> eachWeaponData = getBasicDataDao.getWeaponComponentDataByGuid("DATAMOUNTWEAPONS", mountGuid,userId);
                        for(HashMap<String, String> eachMap : eachWeaponData){
                            weaponSet.add(eachMap.get("weaponguid"));
                        }
                    }
                    /*弹药库连接到武器，取武器的DBID*/
                    List<HashMap<String, String>> submarineMagazine = getBasicDataDao.getMagazineComponentDataByGuid("DATASUBMARINEMAGAZINES", eachGuid,userId);
                    for(Map<String, String> map : submarineMagazine){
                        String mountGuid = map.get("componentguid");
                        List<HashMap<String, String>> eachWeaponData = getBasicDataDao.getWeaponComponentDataByGuid("DATAMAGAZINEWEAPONS", mountGuid,userId);
                        for(HashMap<String, String> eachMap : eachWeaponData){
                            weaponSet.add(eachMap.get("weaponguid"));
                        }
                    }

                    middleMap.put("sensor", replaceSpecialCharacter(sensorMap));
                    middleMap.put("mount", replaceSpecialCharacter(submarineMount));
                    middleMap.put("magazine", replaceSpecialCharacter(submarineMagazine));
                    middleMap.put("comm", replaceSpecialCharacter(getBasicDataDao.getCommComponentDataByGuid("DATASUBMARINECOMMS", eachGuid,userId)));
                    middleMap.put("signature", replaceSpecialCharacter(getBasicDataDao.getSignatureComponentDataByGuid("DATASUBMARINESIGNATURES", eachGuid,userId)));
                    middleMap.put("codes", replaceSpecialCharacter(getBasicDataDao.getCodeComponentDataByGuid("DATASUBMARINECODES", "ENUMSUBMARINECODE", eachGuid,userId)));
                    middleMap.put("propulsion", replaceSpecialCharacter(getBasicDataDao.getPropulsionComponentDataByGuid("DATASUBMARINEPROPULSION", eachGuid,userId)));
                    middleMap.put("fuel", replaceSpecialCharacter(getBasicDataDao.getFuelComponentDataByGuid("DATASUBMARINEFUEL", eachGuid,userId)));
                    middleMap.put("aircraftfacility", replaceSpecialCharacter(getBasicDataDao.getAircraftFacilitiesComponentDataByGuid("DATASUBMARINEAIRCRAFTFACILITIES", eachGuid,userId)));
                    middleMap.put("dockingfacility", replaceSpecialCharacter(getBasicDataDao.getDockingFacilitiesComponentDataByGuid("DATASUBMARINEDOCKINGFACILITIES", eachGuid,userId)));

                    submarineList.add(middleMap);
                }
            }

            /*取兵力设施的所有数据*/
            Iterator<String> facilityIterator = facilitySet.iterator();
            while (facilityIterator.hasNext()) {
                String eachGuid = facilityIterator.next();
                HashMap<String, String> overallData = getBasicDataDao.getFacilityOverallData(eachGuid,userId);
                if(null != overallData){
                    Map<String, Object> middleMap = new HashMap<>();

                    // 总体数据展示列
                    List<HashMap<String, Object>> overallField = kryo.copy(configData.getTableData().get(datafacility));
                    // 数据组装
                    for (HashMap<String, Object> eachFieldMap : overallField) {
                        String columnNameValue = String.valueOf(eachFieldMap.get(columnname)).toLowerCase();
                        // 设置值
                        if (overallData.containsKey(columnNameValue)) {
                            if ("mobilecategory".equalsIgnoreCase(columnNameValue)) {
                                eachFieldMap.put(value, GlobalFinalData.mobileCategoryMap.get(middleMap.get("mobilecategory")));
                            } else {
                                String dataValue = String.valueOf(overallData.get(columnNameValue));
                                eachFieldMap.put(value, dataValue.equals("null")?"":dataValue);
                            }
                        } else {
                            // 如果没有，存一个空字符
                            eachFieldMap.put(value, "");
                        }
                    }

                    middleMap.put("facilityData", replaceSpecialCharacter(overallField));
                    ImageDO imageBytes =  getBasicDataDao.getEntityImage1(imageTableMap.get(dataaircraft), eachGuid,userId);
                    if (ObjectUtils.isNotEmpty(imageBytes)) {
                        middleMap.put("entityImage", Base64.encodeBase64String(imageBytes.getImage()));
                    }

                    /*取传感器id放入set集合中*/
                    List<HashMap<String, String>> sensorMap = getBasicDataDao.getSensorComponentDataByGuid("DATAFACILITYSENSORS", eachGuid,userId);
                    for(HashMap<String, String> eachMap : sensorMap){
                        String sensorGuid = eachMap.get("componentguid");
                        sensorSet.add(sensorGuid);
                    }

                    /*挂架连接到武器，取武器的DBID*/
                    List<HashMap<String, String>> facilityMount = getBasicDataDao.getMountComponentDataByGuid("DATAFACILITYMOUNTS", eachGuid,userId);
                    for(Map<String, String> map : facilityMount){
                        String mountGuid = map.get("componentguid");
                        List<HashMap<String, String>> eachWeaponData = getBasicDataDao.getWeaponComponentDataByGuid("DATAMOUNTWEAPONS", mountGuid,userId);
                        for(HashMap<String, String> eachMap : eachWeaponData){
                            weaponSet.add(eachMap.get("weaponguid"));
                        }
                    }
                    /*弹药库连接到武器，取武器的DBID*/
                    List<HashMap<String, String>> facilityMagazine = getBasicDataDao.getMagazineComponentDataByGuid("DATAFACILITYMAGAZINES", eachGuid,userId);
                    for(Map<String, String> map : facilityMagazine){
                        String mountID = map.get("componentguid");
                        List<HashMap<String, String>> eachWeaponData = getBasicDataDao.getWeaponComponentDataByGuid("DATAMAGAZINEWEAPONS", mountID,userId);
                        for(HashMap<String, String> eachMap : eachWeaponData){
                            weaponSet.add(eachMap.get("weaponguid"));
                        }
                    }

                    middleMap.put("sensor", replaceSpecialCharacter(sensorMap));
                    middleMap.put("mount", replaceSpecialCharacter(facilityMount));
                    middleMap.put("magazine", replaceSpecialCharacter(facilityMagazine));
                    middleMap.put("comm", replaceSpecialCharacter(getBasicDataDao.getCommComponentDataByGuid("DATAFACILITYCOMMS", eachGuid,userId)));
                    middleMap.put("signature", replaceSpecialCharacter(getBasicDataDao.getSignatureComponentDataByGuid("DATAFACILITYSIGNATURES", eachGuid,userId)));
                    middleMap.put("fuel", replaceSpecialCharacter(getBasicDataDao.getFuelComponentDataByGuid("DATAFACILITYFUEL", eachGuid,userId)));
                    middleMap.put("aircraftfacility", replaceSpecialCharacter(getBasicDataDao.getAircraftFacilitiesComponentDataByGuid("DATAFACILITYAIRCRAFTFACILITIES", eachGuid,userId)));
                    middleMap.put("dockingfacility", replaceSpecialCharacter(getBasicDataDao.getDockingFacilitiesComponentDataByGuid("DATAFACILITYDOCKINGFACILITIES", eachGuid,userId)));

                    facilityList.add(middleMap);
                }
            }

            /*取卫星的所有数据*/
            Iterator<String> satelliteIterator = satelliteSet.iterator();
            while (satelliteIterator.hasNext()) {
                String eachGuid = satelliteIterator.next();
                HashMap<String, String> overallData = getBasicDataDao.getSatelliteOverallData(eachGuid,userId);
                if(null != overallData){
                    Map<String, Object> middleMap = new HashMap<>();

                    // 总体数据展示列
                    List<HashMap<String, Object>> overallField = kryo.copy(configData.getTableData().get(datasatellite));
                    // 数据组装
                    for (HashMap<String, Object> eachFieldMap : overallField) {
                        String columnNameValue = String.valueOf(eachFieldMap.get(columnname)).toLowerCase();
                        // 设置值
                        if (overallData.containsKey(columnNameValue)) {
                            String dataValue = String.valueOf(overallData.get(columnNameValue));
                            eachFieldMap.put(value, dataValue.equals("null")?"":dataValue);
                        } else {
                            // 如果没有，存一个空字符
                            eachFieldMap.put(value, "");
                        }
                    }

                    middleMap.put("satelliteData", replaceSpecialCharacter(overallField));
                    ImageDO imageBytes =  getBasicDataDao.getEntityImage1(imageTableMap.get(dataaircraft), eachGuid,userId);
                    if (ObjectUtils.isNotEmpty(imageBytes)) {
                        middleMap.put("entityImage", Base64.encodeBase64String(imageBytes.getImage()));
                    }

                    /*取传感器id放入set集合中*/
                    List<HashMap<String, String>> sensorMap = getBasicDataDao.getSensorComponentDataByGuid("DATASATELLITESENSORS", eachGuid,userId);
                    for(HashMap<String, String> eachMap : sensorMap){
                        String sensorId = eachMap.get("componentguid");
                        sensorSet.add(sensorId);
                    }

                    middleMap.put("sensor", replaceSpecialCharacter(sensorMap));
                    middleMap.put("comm", replaceSpecialCharacter(getBasicDataDao.getCommComponentDataByGuid("DATASATELLITECOMMS", eachGuid,userId)));
                    middleMap.put("signature", replaceSpecialCharacter(getBasicDataDao.getSignatureComponentDataByGuid("DATASATELLITESIGNATURES", eachGuid,userId)));
                    middleMap.put("codes", replaceSpecialCharacter(getBasicDataDao.getCodeComponentDataByGuid("DATASATELLITECODES", "ENUMSATELLITECODE", eachGuid,userId)));

                    satelliteList.add(middleMap);
                }
            }

            /*取武器的所有数据*/
            weaponSet.addAll(selectedWeaponSet); /*2019/12/5 邓康欣 选择实体导出传过来的数据*/

            Iterator<String> weaponIterator = weaponSet.iterator();
            while (weaponIterator.hasNext()) {
                String eachGuid = weaponIterator.next();
                HashMap<String, String> overallData = getBasicDataDao.getWeaponOverallData(eachGuid,userId);
                if(null != overallData){
                    Map<String, Object> middleMap = new HashMap<>();

                    // 总体数据展示列
                    List<HashMap<String, Object>> overallField = kryo.copy(configData.getTableData().get(dataweapon));
                    // 数据组装
                    for (HashMap<String, Object> eachFieldMap : overallField) {
                        String columnNameValue = String.valueOf(eachFieldMap.get(columnname)).toLowerCase();
                        // 设置值
                        if (overallData.containsKey(columnNameValue)) {
                            String dataValue = String.valueOf(overallData.get(columnNameValue));
                            if ("operatorcountry".equalsIgnoreCase(columnNameValue)) {
                                // 武器的国家需要特殊处理，把多个国家名称拼接成一个以逗号分割的字符串，用于前台展示
                                if (StringUtils.isNotEmpty(dataValue)) {
                                    String[] countryNameList = getBasicDataDao.getWeaponCountryNames(dataValue);
                                    eachFieldMap.put(value, StringUtils.join(countryNameList, ","));
                                } else {
                                    eachFieldMap.put(value, "");
                                }
                            } else {
                                eachFieldMap.put(value, dataValue.equals("null")?"":dataValue);
                            }
                        } else {
                            // 如果没有，存一个空字符
                            eachFieldMap.put(value, "");
                        }
                    }

                    middleMap.put("weaponData", replaceSpecialCharacter(overallField));
                    /*2020/4/3 邓康欣 武器的国家多选，所以需要特殊处理*/
                    String operatorCountryStr = String.valueOf(middleMap.get("operatorcountry"));
                    if (StringUtils.isNotEmpty(operatorCountryStr)) {
                        String[] countryNameList = getBasicDataDao.getWeaponCountryNames(operatorCountryStr);
                        middleMap.put("operatorcountry", StringUtils.join(countryNameList, ","));
                    } else {
                        middleMap.put("operatorcountry", "");
                    }

                    ImageDO imageBytes =  getBasicDataDao.getEntityImage1(imageTableMap.get(dataaircraft), eachGuid,userId);
                    if (ObjectUtils.isNotEmpty(imageBytes)) {
                        middleMap.put("entityImage", Base64.encodeBase64String(imageBytes.getImage()));
                    }

                    /*取传感器id放入set集合中*/
                    List<HashMap<String, String>> sensorMap = getBasicDataDao.getSensorComponentDataByGuid("DATAWEAPONSENSORS", eachGuid,userId);
                    for(HashMap<String, String> eachMap : sensorMap){
                        String sensorId = eachMap.get("componentguid");
                        sensorSet.add(sensorId);
                    }
                    // 目标指示器对应组件也是传感器
                    List<HashMap<String, String>> directorMap = getBasicDataDao.getDirectorComponentDataByGuid("DATAWEAPONDIRECTORS", eachGuid,userId);
                    for(HashMap<String, String> eachMap : directorMap){
                        String sensorId = eachMap.get("componentguid");
                        sensorSet.add(sensorId);
                    }

                    middleMap.put("sensor", replaceSpecialCharacter(sensorMap));
                    middleMap.put("targets", replaceSpecialCharacter((getBasicDataDao.getTargetComponentDataByGuid("DATAWEAPONTARGETS", eachGuid,userId))));
                    middleMap.put("warheads", replaceSpecialCharacter(getBasicDataDao.getWarheadComponentDataByGuid("DATAWEAPONWARHEADS", eachGuid,userId)));
                    middleMap.put("comm", replaceSpecialCharacter(getBasicDataDao.getCommComponentDataByGuid("DATAWEAPONCOMMS", eachGuid,userId)));
                    middleMap.put("director", replaceSpecialCharacter(directorMap));
                    middleMap.put("signature", replaceSpecialCharacter(getBasicDataDao.getWeaponsignatureComponentDataByGuid("DATAWEAPONSIGNATURES", eachGuid,userId)));
                    middleMap.put("codes", replaceSpecialCharacter(getBasicDataDao.getCodeComponentDataByGuid("DATAWEAPONCODES", "ENUMWEAPONCODE", eachGuid,userId)));
                    middleMap.put("propulsion", replaceSpecialCharacter(getBasicDataDao.getPropulsionComponentDataByGuid("DATAWEAPONPROPULSION", eachGuid,userId)));
                    middleMap.put("fuel", replaceSpecialCharacter(getBasicDataDao.getFuelComponentDataByGuid("DATAWEAPONFUEL", eachGuid,userId)));
                    middleMap.put("wra", replaceSpecialCharacter(getBasicDataDao.getWraComponentDataByGuid("DATAWEAPONWRA", eachGuid,userId)));

                    weaponList.add(middleMap);
                }

            }

            /*取传感器的所有数据*/
            Iterator<String> sensorIterator = sensorSet.iterator();
            while (sensorIterator.hasNext()) {
                String eachGuid = sensorIterator.next();
                Map<String, Object> middleMap = new HashMap<>();

                // 传感器需要特殊处理，不同的传感器类型sensorType，前台展示的列不同
                HashMap<String, String> overallData = getBasicDataDao.getSensorOverallData(eachGuid,userId);
                List<HashMap<String, Object>> overallField;
                // 传感器需要特殊处理，不同的传感器类型sensorType，前台展示的列不同
                Integer sensorTypeId;
                if (overallData.containsKey("type")) {
                    // 根据名称获取类型id
                    sensorTypeId = Integer.valueOf(String.valueOf(getBasicDataDao.getSensorTypeByName(overallData.get("type")).get("id")));
                } else {
                    // 传感器默认类型为：1001——其他
                    sensorTypeId = 1001;
                }
                // 把通用列和特定列筛选出来
                Predicate<HashMap<String, Object>> withoutKey = e -> !e.containsKey("showcorrelate");
                Predicate<HashMap<String, Object>> hasId = e -> Arrays.asList(String.valueOf(e.get("showcorrelate")).split(",")).contains(sensorTypeId);
                overallField = kryo.copy(configData.getTableData().get("datasensor").stream()
                        .filter(withoutKey.or(hasId)).collect(Collectors.toList()));
                
                // 数据组装
                for (HashMap<String, Object> eachFieldMap : overallField) {
                    String columnNameValue = String.valueOf(eachFieldMap.get(columnname)).toLowerCase();
                    // 设置值
                    if (overallData.containsKey(columnNameValue)) {
                        if ("masqueradeas".equalsIgnoreCase(columnNameValue)) {
                            // 传感器的伪装这一列数据需要特殊处理
                            String masqueradeasValue = String.valueOf(overallData.get(columnNameValue));
                            if ("1001".equals(masqueradeasValue)) {
                                // 1001代表不是伪装
                                eachFieldMap.put(value, "否");
                            } else {
                                eachFieldMap.put(value, "是");
                            }
                        }else {
                            String dataValue = String.valueOf(overallData.get(columnNameValue));
                            eachFieldMap.put(value, dataValue.equals("null")?"":dataValue);
                        }
                    } else {
                        // 如果没有，存一个空字符
                        eachFieldMap.put(value, "");
                    }
                }

                middleMap.put("sensorData", replaceSpecialCharacter(overallField));

                middleMap.put("codes", replaceSpecialCharacter(getBasicDataDao.getCodeComponentDataByGuid("DATASENSORCODES", "ENUMSENSORCODE",  eachGuid,userId)));
                middleMap.put("capabilities", replaceSpecialCharacter(getBasicDataDao.getSensorCapabilityComponentDataByGuid("DATASENSORCAPABILITIES", eachGuid,userId)));
                middleMap.put("frequencyilluminate", replaceSpecialCharacter(getBasicDataDao.getFrequencyIlluminateComponentDataByGuid("DATASENSORFREQUENCYILLUMINATE", eachGuid,userId)));
                middleMap.put("frequencysearchandtrack", replaceSpecialCharacter(getBasicDataDao.getFrequencyIlluminateComponentDataByGuid("DATASENSORFREQUENCYSEARCHANDTRACK", eachGuid,userId)));

                sensorList.add(middleMap);
            }

        }catch (Exception e) {
            e.printStackTrace();
        }

        dataMap.put("aircraftList",aircraftList);
        dataMap.put("shipList",shipList);
        dataMap.put("submarineList",submarineList);
        dataMap.put("facilityList",facilityList);
        dataMap.put("satelliteList",satelliteList);
        dataMap.put("weaponList",weaponList);
        dataMap.put("sensorList",sensorList);
        return dataMap;
    }
    /**
     * @author 邓康欣
     * @date 20200820
     * @description 生成word文档并转成字符串
     * @param dataMap 特定格式的数据
     * @return 类型为String的文件字符串
     */
    private File insertDataForWord(Map<String, Object> dataMap){
        File returnFile = null;
        try {
            Template freemarkerTemplate = configuration.getTemplate("template.ftl");
            File file = new File("EquipmentData.doc");

            // 这个地方不能使用FileWriter因为需要指定编码类型否则生成的Word文档会因为有无法识别的编码而无法打开
            Writer w = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
            freemarkerTemplate.process(dataMap, w);
            w.close();

            File path = new File(ResourceUtils.getURL("").getPath());
            String pathStr = path.getAbsolutePath();
            boolean isWindows = systemUtils.isWindows();
            boolean isKylin = systemUtils.isKylinOS();
            if(isWindows){
                pathStr = pathStr.replace("\\target\\classes", "\\");
            }
            if(isKylin){
                pathStr = pathStr.replace("/target/classes", "/");
            }


            // 创建一个word对象
         /*   ActiveXComponent word  = new ActiveXComponent("Word.Application");
            word.setProperty("Visible",new Variant(false));
            Dispatch documents = word.getProperty("Documents").toDispatch();
            Dispatch doc = Dispatch.call(documents, "Open", pathStr+"\\"+"EquipmentData.doc").toDispatch();
            *//**获取目录*//*
            Dispatch tablesOfContents = Dispatch.get(doc,"TablesOfContents").toDispatch();
            Variant tablesOfContent = Dispatch.call(tablesOfContents, "Item", new Variant(1));
            Dispatch toc = tablesOfContent.toDispatch();
            Dispatch.call(toc, "Update");
            *//** 另存为 *//*
            Dispatch.call(Dispatch.call(word, "WordBasic").getDispatch(), "FileSaveAs", pathStr+"\\"+"EquipmentData.doc");
            *//** 关闭word文档 *//*
            Dispatch.call(doc, "Close", new Variant(false));
            *//**退出word进程*//*
            word.invoke("Quit", new Variant[] {});
*/
            if(isWindows){
                returnFile = new File(pathStr+"\\"+"EquipmentData.doc");
            }
            if(isKylin){
                returnFile = new File(pathStr+"/"+"EquipmentData.doc");
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        return returnFile;
    }
    /**
     * @author 邓康欣
     * @date 20200821
     * @description 去除集合中的特殊字符 &lt;对应<， &gt;对应>， &amp;对应 &
     * @param object 被处理的数据对象
     * @return 替换特殊值后的数据对象
     */
    private Object replaceSpecialCharacter(Object object){
        Object returnObject;
        if(object instanceof Map){
            Map<String, Object> map = (Map)object;
            for(Map.Entry<String,Object> entry : map.entrySet()){
                String entryValue = String.valueOf(entry.getValue());
                String replaceValue = entryValue.replace("<", "&lt;")
                        .replace(">", "&gt;")
                        .replace("&", "&amp;")
                        .replace("false", "否")
                        .replace("true", "是");
                map.put(entry.getKey(), replaceValue);
            }
            returnObject = map;
        }else {
            List<Map<String, Object>> originalData = (List<Map<String, Object>>) object;
            for (Map<String, Object> eachMap : originalData) {
                for (Map.Entry<String,Object> entry : eachMap.entrySet()) {
                    String entryValue = String.valueOf(entry.getValue());
                    String replaceValue = entryValue.replace("<", "&lt;")
                            .replace(">", "&gt;")
                            .replace("&", "&amp;")
                            .replace("false", "否")
                            .replace("true", "是");
                    eachMap.put(entry.getKey(), replaceValue);
                }
            }
            returnObject = originalData;
        }
        return returnObject;
    }

    /**
     * @author 邓康欣
     * @date 20200821
     * @description 根据导入的xml想定文件，导出装备数据word文档
     * @param uploadFileArray 导入的xml想定文件
     * @return 装备数据word文档
     */
    @Override
    public File exportEquipDocForXml(MultipartFile[] uploadFileArray) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }

        File returnFile = null;
        Set<String> shipSet = new HashSet<>();
        Set<String> aircraftSet = new HashSet<>();
        Set<String> submarineSet = new HashSet<>();
        Set<String> facilitySet = new HashSet<>();
        Set<String> satelliteSet = new HashSet<>();
        Set<String> weaponSet = new HashSet<>();
        try {
            for (MultipartFile mFile : uploadFileArray) {
                InputStream inputStream = mFile.getInputStream();

                SAXReader reader = new SAXReader();
                Document document = reader.read(inputStream);
                Element root = document.getRootElement();
                /*取Communication对象*/
                List<Element> commNodeList = root.elements("Communication");
                /*2019/11/13 moziserve 所有实体的DBID可能存在Communication或者ActiveUnits中，二者肯定有其一*/
                if(commNodeList.size() == 0){
                    commNodeList = root.elements("ActiveUnits");
                }

                shipSet.addAll(getEntityDBIDSet(commNodeList, "Ship"));
                aircraftSet.addAll(getEntityDBIDSet(commNodeList, "Aircraft"));
                submarineSet.addAll(getEntityDBIDSet(commNodeList, "Submarine"));
                facilitySet.addAll(getEntityDBIDSet(commNodeList, "Facility"));
                satelliteSet.addAll(getEntityDBIDSet(commNodeList, "Satellite"));

            }

            Map<String, Object> dataMap = getData(shipSet, aircraftSet, submarineSet, facilitySet, satelliteSet, weaponSet,userId);

            returnFile = insertDataForWord(dataMap);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return returnFile;
    }
    /**
     * @author 邓康欣
     * @date 20200821
     * @description  根据元素对象和实体名字（<?>）中的值，取非重复的实体DBID
     * @param commNodeList 存储实体的xml对象
     * @param entityName 实体类别名称
     * @return 装备数据word文档
     */
    private Set<String> getEntityDBIDSet(List<Element> commNodeList, String entityName) {
        Set<String> entitySet = new HashSet<>();
        for (int i = 0; i < commNodeList.size(); i++){
            Element eachCommEl = commNodeList.get(i);
            // 根据实体名称取实体对象
            List<Element> entityNodeList = eachCommEl.elements(entityName);
            for (int j = 0; j < entityNodeList.size(); j++) {
                // 取GUID对象
                List<Element> eachDBIDNodeList = entityNodeList.get(j).elements("DBGUID");
                if (eachDBIDNodeList.size() > 0) {
                    entitySet.add(eachDBIDNodeList.get(0).getStringValue());
                }
            }
        }
        return entitySet;
    }

    /**
     * @author 邓康欣
     * @date 20200821
     * @description 根据选中的同类型实体数据，返回对比数据
     * @param data 前台选中的实体
     * @return 把对比的实体数据组装成前台需要的格式
     */
    @Override
    public Map<String, Object> contrastEquip(String data) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        Map<String, Object> contrastData = new HashMap<>();
        List<HashMap<String, String>> overallData = new ArrayList<>();
        // 组装表头数据的前两列
        List<HashMap<String, String>> tableHead = new ArrayList<>();
        HashMap<String, String> eachHeadMap = new HashMap<>();
        eachHeadMap.put("type", "index");
        eachHeadMap.put("label", "序号");
        tableHead.add(eachHeadMap);
        eachHeadMap = new HashMap<>();
        eachHeadMap.put("prop", "fieldname");
        eachHeadMap.put("label", "属性");
        tableHead.add(eachHeadMap);
        // 根据类别对应的表名取总体数据展示的列
        String typeTableName = "";
        try {
            List<HashMap<String, String>> mData = JsonUtils.getObjectMapper().readValue(data, ArrayList.class);
            // 在controller层已经进行非空判断了，再者前台传过来的数据一定是同一类别的实体，所以直接get(0)
            String type = mData.get(0).get("entitytype");
            if(type.equalsIgnoreCase("aircraft")){
                // 赋值表名
                typeTableName = dataaircraft;
                for(HashMap<String, String> eachMap : mData){
                    String guid = eachMap.get("guid");
                    HashMap<String, String> eachOverallData = getBasicDataDao.getAircraftOverallData(guid,userId);
                    // 把每个实体的总体数据加入集合
                    overallData.add(eachOverallData);
                    // 表头数据的组装————编号和名称的方式
                    eachHeadMap = new HashMap<>();
                    eachHeadMap.put("prop", guid);
                    eachHeadMap.put("label", eachOverallData.get("name"));
                    tableHead.add(eachHeadMap);
                }
            }else if(type.equalsIgnoreCase("ship")){
                // 赋值表名
                typeTableName = dataship;
                for(HashMap<String, String> eachMap : mData){
                    String guid = eachMap.get("guid");
                    HashMap<String, String> eachOverallData = getBasicDataDao.getShipOverallData(guid,userId);
                    // 把每个实体的总体数据加入集合
                    overallData.add(eachOverallData);
                    // 表头数据的组装————编号和名称的方式
                    eachHeadMap = new HashMap<>();
                    eachHeadMap.put("prop", guid);
                    eachHeadMap.put("label", eachOverallData.get("name"));
                    tableHead.add(eachHeadMap);
                }
            }else if(type.equalsIgnoreCase("submarine")){
                // 赋值表名
                typeTableName = datasubmarine;
                for(HashMap<String, String> eachMap : mData){
                    String guid = eachMap.get("guid");
                    HashMap<String, String> eachOverallData = getBasicDataDao.getSubmarineOverallData(guid,userId);
                    // 把每个实体的总体数据加入集合
                    overallData.add(eachOverallData);
                    // 表头数据的组装————编号和名称的方式
                    eachHeadMap = new HashMap<>();
                    eachHeadMap.put("prop", guid);
                    eachHeadMap.put("label", eachOverallData.get("name"));
                    tableHead.add(eachHeadMap);
                }
            }else if(type.equalsIgnoreCase("facility")){
                // 赋值表名
                typeTableName = datafacility;
                for(HashMap<String, String> eachMap : mData){
                    String guid = eachMap.get("guid");
                    HashMap<String, String> eachOverallData = getBasicDataDao.getFacilityOverallData(guid,userId);
                    // 把每个实体的总体数据加入集合
                    overallData.add(eachOverallData);
                    // 表头数据的组装————编号和名称的方式
                    eachHeadMap = new HashMap<>();
                    eachHeadMap.put("prop", guid);
                    eachHeadMap.put("label", eachOverallData.get("name"));
                    tableHead.add(eachHeadMap);
                }
            }else if(type.equalsIgnoreCase("satellite")){
                // 赋值表名
                typeTableName = datasatellite;
                for(HashMap<String, String> eachMap : mData){
                    String guid = eachMap.get("guid");
                    HashMap<String, String> eachOverallData = getBasicDataDao.getSatelliteOverallData(guid,userId);
                    // 把每个实体的总体数据加入集合
                    overallData.add(eachOverallData);
                    // 表头数据的组装————编号和名称的方式
                    eachHeadMap = new HashMap<>();
                    eachHeadMap.put("prop", guid);
                    eachHeadMap.put("label", eachOverallData.get("name"));
                    tableHead.add(eachHeadMap);
                }
            }else if(type.equalsIgnoreCase("weapon")){
                // 赋值表名
                typeTableName = dataweapon;
                for(HashMap<String, String> eachMap : mData){
                    String guid = eachMap.get("guid");
                    HashMap<String, String> eachOverallData = getBasicDataDao.getWeaponOverallData(guid,userId);
                    // 把每个实体的总体数据加入集合
                    overallData.add(eachOverallData);
                    // 表头数据的组装————编号和名称的方式
                    eachHeadMap = new HashMap<>();
                    eachHeadMap.put("prop", guid);
                    eachHeadMap.put("label", eachOverallData.get("name"));
                    tableHead.add(eachHeadMap);
                }
            }

            List<HashMap<String, String>> tableData = new ArrayList<>();
            HashMap<String, String> eachTableData;
            // 总体数据展示列
            List<HashMap<String, Object>> overallField = kryo.copy(configData.getTableData().get(typeTableName.toLowerCase()));
            // 数据组装
            for (HashMap<String, Object> eachFieldMap : overallField) {
                eachTableData = new HashMap<>();
                String columnNameValue = String.valueOf(eachFieldMap.get(columnname)).toLowerCase();
                eachTableData.put("fieldname", String.valueOf(eachFieldMap.get("fieldname")));
                // 设置值
                for (HashMap<String, String> eachOverallData: overallData) {
                    String eachGuid = eachOverallData.get("guid");
                    if (eachOverallData.containsKey(columnNameValue)) {
                        String dataValue = String.valueOf(eachOverallData.get(columnNameValue));
                        if ("masqueradeas".equalsIgnoreCase(columnNameValue)) {
                            // 传感器的伪装这一列数据需要特殊处理
                            if ("1001".equals(dataValue)) {
                                // 1001代表不是伪装
                                eachTableData.put(eachGuid, "否");
                            } else {
                                eachTableData.put(eachGuid, "是");
                            }
                        } else if (dataweapon.equalsIgnoreCase(typeTableName) && "operatorcountry".equalsIgnoreCase(columnNameValue)) {
                            // 武器的国家需要特殊处理，把多个国家名称拼接成一个以逗号分割的字符串，用于前台展示
                            if (StringUtils.isNotEmpty(columnNameValue)) {
                                String[] countryNameList = getBasicDataDao.getWeaponCountryNames(dataValue);
                                eachTableData.put(eachGuid, StringUtils.join(countryNameList, ","));
                            } else {
                                eachTableData.put(eachGuid, "");
                            }
                        } else if ("mobilecategory".equalsIgnoreCase(columnNameValue)) {
                            if (GlobalFinalData.mobileCategoryMap.containsKey(dataValue)) {
                                eachTableData.put(eachGuid, GlobalFinalData.mobileCategoryMap.get(dataValue));
                            } else {
                                eachTableData.put(eachGuid, "未分类");
                            }
                        } else {
                            eachTableData.put(eachGuid, dataValue);
                        }
                    } else {
                        // 如果没有，存一个空字符
                        eachTableData.put(eachGuid, "");
                    }
                }
                tableData.add(eachTableData);
            }

            contrastData.put("tableHead", tableHead);
            contrastData.put("tableData", tableData);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return contrastData;
    }
}