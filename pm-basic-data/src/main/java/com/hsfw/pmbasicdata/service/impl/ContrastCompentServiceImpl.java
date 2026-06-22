package com.hsfw.pmbasicdata.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.base.EnumDao;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dao.base.component.*;
import com.hsfw.dbmodule.dao.base.linetable.aircraft.*;
import com.hsfw.dbmodule.dao.base.linetable.facility.*;
import com.hsfw.dbmodule.dao.base.linetable.satellite.*;
import com.hsfw.dbmodule.dao.base.linetable.ship.*;
import com.hsfw.dbmodule.dao.base.linetable.submarine.*;
import com.hsfw.dbmodule.dao.base.linetable.weapon.*;
import com.hsfw.dbmodule.entity.base.component.*;
import com.hsfw.dbmodule.entity.base.linetable.aircraft.*;
import com.hsfw.dbmodule.entity.base.linetable.facility.*;
import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitecomms;
import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitesensors;
import com.hsfw.dbmodule.entity.base.linetable.satellite.Datasatellitesignatures;
import com.hsfw.dbmodule.entity.base.linetable.ship.*;
import com.hsfw.dbmodule.entity.base.linetable.submarine.*;
import com.hsfw.dbmodule.entity.base.linetable.weapon.*;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.ContrastCompentService;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.apache.commons.lang.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ContrastCompentServiceImpl implements ContrastCompentService {

    private static ObjectMapper JSONMAPPER = new ObjectMapper();
    // 飞机
    @Resource
    DataaircraftsensorsMapper dataaircraftsensorsMapper;
    @Resource
    DataaircraftmountsMapper dataaircraftmountsMapper;
    @Resource
    DataaircraftloadoutsMapper dataaircraftloadoutsMapper;
    @Resource
    DataaircraftcommsMapper dataaircraftcommsMapper;
    @Resource
    DataaircraftsignaturesMapper dataaircraftsignaturesMapper;
    @Resource
    DataaircraftcodesMapper dataaircraftcodesMapper;
    @Resource
    DataaircraftpropulsionMapper dataaircraftpropulsionMapper;
    @Resource
    DataaircraftfuelMapper dataaircraftfuelMapper;
    @Resource
    DatahostairaircraftfacilitiesMapper datahostairaircraftfacilitiesMapper;
    @Resource
    DataaircrafttargetsMapper dataaircrafttargetsMapper;
    @Resource
    DataaircraftwarheadsMapper dataaircraftwarheadsMapper;
   // 水面舰艇
    @Resource
    DatashipaircraftfacilitiesMapper datashipaircraftfacilitiesMapper;
    @Resource
    DatashipcodesMapper datashipcodesMapper;
    @Resource
    DatashipcommsMapper datashipcommsMapper;
    @Resource
    DatashipdockingfacilitiesMapper datashipdockingfacilitiesMapper;
    @Resource
    DatashipfuelMapper datashipfuelMapper;
    @Resource
    DatashipmagazinesMapper datashipmagazinesMapper;
    @Resource
    DatashipmountsMapper datashipmountsMapper;
    @Resource
    DatashippropulsionMapper datashippropulsionMapper;
    @Resource
    DatashipsensorsMapper datashipsensorsMapper;
    @Resource
    DatashipsignaturesMapper datashipsignaturesMapper;
    // 潜艇
    @Resource
    DatasubmarineaircraftfacilitiesMapper datasubmarineaircraftfacilitiesMapper;
    @Resource
    DatasubmarinecodesMapper datasubmarinecodesMapper;
    @Resource
    DatasubmarinecommsMapper datasubmarinecommsMapper;
    @Resource
    DatasubmarinedockingfacilitiesMapper datasubmarinedockingfacilitiesMapper;
    @Resource
    DatasubmarinefuelMapper datasubmarinefuelMapper;
    @Resource
    DatasubmarinemagazinesMapper datasubmarinemagazinesMapper;
    @Resource
    DatasubmarinemountsMapper datasubmarinemountsMapper;
    @Resource
    DatasubmarinepropulsionMapper datasubmarinepropulsionMapper;
    @Resource
    DatasubmarinesensorsMapper datasubmarinesensorsMapper;
    @Resource
    DatasubmarinesignaturesMapper datasubmarinesignaturesMapper;
    //地面设施
    @Resource
    DatafacilityaircraftfacilitiesMapper datafacilityaircraftfacilitiesMapper;
    @Resource
    DatafacilitycommsMapper datafacilitycommsMapper;
    @Resource
    DatafacilitydockingfacilitiesMapper datafacilitydockingfacilitiesMapper;
    @Resource
    DatafacilityfuelMapper datafacilityfuelMapper;
    @Resource
    DatafacilitymagazinesMapper datafacilitymagazinesMapper;
    @Resource
    DatafacilitymountsMapper datafacilitymountsMapper;
    @Resource
    DatafacilitysensorsMapper datafacilitysensorsMapper;
    @Resource
    DatafacilitysignaturesMapper datafacilitysignaturesMapper;
    //武器
    @Resource
    DataweaponcodesMapper dataweaponcodesMapper;
    @Resource
    DataweaponcommsMapper dataweaponcommsMapper;
    @Resource
    DataweapondamageabilityMapper dataweapondamageabilityMapper;
    @Resource
    DataweapondirectorsMapper dataweapondirectorsMapper;
    @Resource
    DataweaponfuelMapper dataweaponfuelMapper;
    @Resource
    DataweaponpropulsionMapper dataweaponpropulsionMapper;
    @Resource
    DataweaponsensorsMapper dataweaponsensorsMapper;
    @Resource
    DataweaponsignaturesMapper dataweaponsignaturesMapper;
    @Resource
    DataweapontargetsMapper dataweapontargetsMapper;
    @Resource
    DataweaponwarheadsMapper dataweaponwarheadsMapper;
    @Resource
    DataweaponwraMapper dataweaponwraMapper;
    //卫星
    @Resource
    DatasatellitecodesMapper datasatellitecodesMapper;
    @Resource
    DatasatellitecommsMapper datasatellitecommsMapper;
    @Resource
    DatasatellitemountsMapper datasatellitemountsMapper;
    @Resource
    DatasatellitesensorsMapper datasatellitesensorsMapper;
    @Resource
    DatasatellitesignaturesMapper datasatellitesignaturesMapper;
    @Resource
    GetBasicDataDao getBasicDataDao;
    @Resource
    DatasensorMapper datasensorMapper;
    @Resource
    DatamountMapper datamountMapper;
    @Resource
    DataloadoutMapper dataloadoutMapper;
    @Resource
    DatacommMapper datacommMapper;
    @Resource
    EnumDao enumDao;
    @Resource
    DatapropulsionMapper datapropulsionMapper;
    @Resource
    DatawarheadMapper datawarheadMapper;
    @Resource
    DatamagazineMapper datamagazineMapper;
    @Autowired
    JWTUtil jwtUtil;

    static String dataship = "dataship";
    static String dataaircraft = "dataaircraft";
    static String datasubmarine = "datasubmarine";
    static String datafacility = "datafacility";
    static String datasatellite = "datasatellite";
    static String dataweapon = "dataweapon";
    @Override
    public List<Map<String, Object>> contrastCompent(String data) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
//        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
//        if(isOpen == 1){
//            userId = jwtUtil.getUserFromToken(request).getAccount();
//        }
        HashMap<String, Object> eachComponentMap = new HashMap<>();
        List<Map<String, Object>> componentList = new ArrayList<>();
        List<Map<String, Object>> headList = new ArrayList<>();
        HashMap<String, Object> headMap = new HashMap<>();
        eachComponentMap.put("type", "index");
        eachComponentMap.put("label", "序号");
        headList.add(eachComponentMap);

        eachComponentMap = new HashMap<>();
        eachComponentMap.put("prop", "fieldname");
        eachComponentMap.put("label", "属性");
        headList.add(eachComponentMap);
        String typeTableName = "" ;
        try{
            List<HashMap<String, Object>> mData = JSONMAPPER.readValue(data, ArrayList.class);
            String type = mData.get(0).get("entitytype").toString();
            if(type.equalsIgnoreCase("aircraft")){
                typeTableName = dataaircraft;
                for(HashMap<String, Object> eachMap : mData){
                    String guid = eachMap.get("guid").toString();
                    HashMap<String, String> eachOverallData = getBasicDataDao.getAircraftOverallData(guid,userId);
                    // 表头数据的组装————编号和名称的方式
                    eachComponentMap = new HashMap<>();
                    eachComponentMap.put("prop", guid);
                    eachComponentMap.put("label", eachOverallData.get("name"));
                    headList.add(eachComponentMap);
                }
                headMap.put("tableHead",headList);
                componentList.add(headMap);
                componentList = this.dataAircraftComponent(mData,componentList);
            }else if(type.equalsIgnoreCase("ship")){
                typeTableName = dataship;
                for(HashMap<String, Object> eachMap : mData){
                    String guid = eachMap.get("guid").toString();
                    HashMap<String, String> eachOverallData = getBasicDataDao.getShipOverallData(guid,userId);
                    // 表头数据的组装————编号和名称的方式
                    eachComponentMap = new HashMap<>();
                    eachComponentMap.put("prop", guid);
                    eachComponentMap.put("label", eachOverallData.get("name"));
                    headList.add(eachComponentMap);
                }
                headMap.put("tableHead",headList);
                componentList.add(headMap);
                componentList = this.dataShipComponent(mData,componentList);
            }else if(type.equalsIgnoreCase("submarine")){
                typeTableName = datasubmarine;
                for(HashMap<String, Object> eachMap : mData){
                    String guid = eachMap.get("guid").toString();
                    HashMap<String, String> eachOverallData = getBasicDataDao.getSubmarineOverallData(guid,userId);
                    // 表头数据的组装————编号和名称的方式
                    eachComponentMap = new HashMap<>();
                    eachComponentMap.put("prop", guid);
                    eachComponentMap.put("label", eachOverallData.get("name"));
                    headList.add(eachComponentMap);
                }
                headMap.put("tableHead",headList);
                componentList.add(headMap);
                componentList = this.dataSubmarineComponent(mData,componentList);
            }else if(type.equalsIgnoreCase("facility")){
                typeTableName = datafacility;
                for(HashMap<String, Object> eachMap : mData){
                    String guid = eachMap.get("guid").toString();
                    HashMap<String, String> eachOverallData = getBasicDataDao.getFacilityOverallData(guid,userId);
                    // 表头数据的组装————编号和名称的方式
                    eachComponentMap = new HashMap<>();
                    eachComponentMap.put("prop", guid);
                    eachComponentMap.put("label", eachOverallData.get("name"));
                    headList.add(eachComponentMap);
                }
                headMap.put("tableHead",headList);
                componentList.add(headMap);
                componentList = this.dataFacilityComponent(mData,componentList);
            }else if(type.equalsIgnoreCase("weapon")){
                typeTableName = dataweapon;
                for(HashMap<String, Object> eachMap : mData){
                    String guid = eachMap.get("guid").toString();
                    HashMap<String, String> eachOverallData = getBasicDataDao.getWeaponOverallData(guid,userId);
                    // 表头数据的组装————编号和名称的方式
                    eachComponentMap = new HashMap<>();
                    eachComponentMap.put("prop", guid);
                    eachComponentMap.put("label", eachOverallData.get("name"));
                    headList.add(eachComponentMap);
                }
                headMap.put("tableHead",headList);
                componentList.add(headMap);
                componentList = this.dataWeaponComponent(mData,componentList);
            }else if(type.equalsIgnoreCase("satellite")){
                typeTableName = datasatellite;
                for(HashMap<String, Object> eachMap : mData){
                    String guid = eachMap.get("guid").toString();
                    HashMap<String, String> eachOverallData = getBasicDataDao.getSatelliteOverallData(guid,userId);
                    // 表头数据的组装————编号和名称的方式
                    eachComponentMap = new HashMap<>();
                    eachComponentMap.put("prop", guid);
                    eachComponentMap.put("label", eachOverallData.get("name"));
                    headList.add(eachComponentMap);
                }
                headMap.put("tableHead",headList);
                componentList.add(headMap);
                componentList = this.dataSatelliteComponent(mData,componentList);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return componentList;
    }
    /**
     * 飞机组件对比数据组装
     *@author 徐佩
     *@date 2021/12/22 15:26
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    private List<Map<String, Object>> dataAircraftComponent(List<HashMap<String, Object>> mData,List<Map<String, Object>> componentList){
        Map<String,Object> componentMap = new HashMap<>();
        //传感器/电子战数据
        List<Map<String, Object>> sensorsHead = new ArrayList<>();
        Map<String,Object> sensorsIdMap = new HashMap<>();
        Map<String,Object> sensorsComponentNumberMap = new HashMap<>();
        Map<String,Object> sensorsGuidMap = new HashMap<>();
        List<List> sensorIdsList = new ArrayList<>();
        List<List> sensorGuidList = new ArrayList<>();
        //挂架数据
        List<Map<String, Object>> mountHead = new ArrayList<>();
        Map<String,Object> mountIdMap = new HashMap<>();
        Map<String,Object> mountGuidMap = new HashMap<>();
        Map<String,Object> mountComponentNumberMap = new HashMap<>();
        List<List> mountsIdsList = new ArrayList<>();
        List<List> mountsGuidList = new ArrayList<>();
        // 挂载方案
        List<Map<String, Object>> loadoutsHead = new ArrayList<>();
        Map<String,Object> loadoutsIdMap = new HashMap<>();
        Map<String,Object> loadoutsGuidMap = new HashMap<>();
        Map<String,Object> loadoutsCopyIdMap = new HashMap<>();
        List<List> loadoutIdsList = new ArrayList<>();
        List<List> loadoutGuidList = new ArrayList<>();
        //通信/数据链数据
        List<Map<String, Object>> commsHead = new ArrayList<>();
        Map<String,Object> commsIdMap = new HashMap<>();
        Map<String,Object> commsGuidMap = new HashMap<>();
        List<List> commIdsList = new ArrayList<>();
        List<List> commGuidList = new ArrayList<>();
        //信号特征数据
        List<Map<String, Object>> signaturesHead = new ArrayList<>();
        Map<String,Object> signaturesIdMap = new HashMap<>();
        Map<String,Object> signaturesGuidMap = new HashMap<>();
        List<List> signatureIdsList = new ArrayList<>();
        List<List> signatureGuidList = new ArrayList<>();
        //属性
        List<Map<String, Object>> codesHead = new ArrayList<>();
        Map<String,Object> codesIdMap = new HashMap<>();
        Map<String,Object> codesGuidMap = new HashMap<>();
        List<List> codeIdsList = new ArrayList<>();
        List<List> codeGuidList = new ArrayList<>();
        //推进系统
        List<Map<String, Object>> propulsionHead = new ArrayList<>();
        Map<String,Object> propulsionIdMap = new HashMap<>();
        Map<String,Object> propulsionGuidMap = new HashMap<>();
        List<List> propulsionsIdsList = new ArrayList<>();
        List<List> propulsionsGuidList = new ArrayList<>();
        //燃油
        List<Map<String, Object>> fuelHead = new ArrayList<>();
        Map<String,Object> fuelIdMap = new HashMap<>();
        Map<String,Object> fuelGuidMap = new HashMap<>();
        List<List> fuelsIdsList = new ArrayList<>();
        List<List> fuelsGuidList = new ArrayList<>();
        //航空保障设施数据
        List<Map<String, Object>> facilitiesHead = new ArrayList<>();
        Map<String,Object> facilitiesIdMap = new HashMap<>();
        Map<String,Object> facilitiesGuidMap = new HashMap<>();
        List<List> facilitieIdsList = new ArrayList<>();
        List<List> facilitieGuidList = new ArrayList<>();
        //有效目标数据
        List<Map<String, Object>> targetsHead = new ArrayList<>();
        Map<String,Object> targetsIdMap = new HashMap<>();
        Map<String,Object> targetsGuidMap = new HashMap<>();
        List<List> targetIdsList = new ArrayList<>();
        List<List> targetGuidList = new ArrayList<>();
        //战斗部数据
        List<Map<String, Object>> warheadsHead = new ArrayList<>();
        Map<String,Object> warheadsIdMap = new HashMap<>();
        Map<String,Object> warheadsGuidMap = new HashMap<>();
        List<List> warheadIdsList = new ArrayList<>();
        List<List> warheadGuidList = new ArrayList<>();
        for(HashMap<String, Object> eachMap : mData){
            List<String> sensorsIdList = new ArrayList();
            List<Map<String,Object>> sensorsComponentList = new ArrayList();
            List<String> sensorsGuidList = new ArrayList();
            //传感器/电子战数据
            List<Dataaircraftsensors> sensorsList = dataaircraftsensorsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataaircraftsensors dataaircraftsensors : sensorsList) {
                Map<String,Object>  sensorsComponentMap = new HashMap<>();
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(dataaircraftsensors.getComponentguid());
                String name = "";
                if(datasensor != null && !StringUtils.isEmpty(datasensor.getName())){
                    name = datasensor.getName();
                }
                sensorsIdList.add(dataaircraftsensors.getComponentid().toString() + "-" + name);
                sensorsComponentMap.put(dataaircraftsensors.getComponentid().toString(),dataaircraftsensors.getComponentnumber());
                sensorsComponentList.add(sensorsComponentMap);
                sensorsGuidList.add(dataaircraftsensors.getComponentguid());
            }
            sensorsIdMap.put("fieldname","DBID");
            sensorsIdMap.put("table","datasensor");
            sensorsIdMap.put(eachMap.get("guid").toString(),sensorsIdList);
            sensorsGuidMap.put(eachMap.get("guid").toString(),sensorsGuidList);
            sensorsComponentNumberMap.put(eachMap.get("guid").toString(),sensorsComponentList);
            sensorIdsList.add(sensorsIdList);
            sensorGuidList.add(sensorsGuidList);

            List<String> mountIdList = new ArrayList();
            List<String> mountGuidList = new ArrayList();
            List<Map<String,Object>> mountComponentList = new ArrayList();
            //挂架数据
            List<Dataaircraftmounts>  mountList = dataaircraftmountsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataaircraftmounts dataaircraftmounts : mountList) {
                Map<String,Object>  mountComponentMap = new HashMap<>();
                Datamount datamount = datamountMapper.selectByPrimaryKey(dataaircraftmounts.getComponentguid().toString());
                String name = "";
                if(datamount != null && !StringUtils.isEmpty(datamount.getName())){
                    name = datamount.getName();
                }
                mountIdList.add(dataaircraftmounts.getComponentid().toString() + "-" + name);
                mountGuidList.add(dataaircraftmounts.getComponentguid());
                mountComponentMap.put(dataaircraftmounts.getComponentid().toString(),dataaircraftmounts.getComponentnumber());
                mountComponentList.add(mountComponentMap);
            }
            mountIdMap.put("fieldname","DBID");
            mountIdMap.put("table","datamount");
            mountIdMap.put(eachMap.get("guid").toString(),mountIdList);
            mountGuidMap.put(eachMap.get("guid").toString(),mountGuidList);
            mountComponentNumberMap.put(eachMap.get("guid").toString(),mountComponentList);
            mountsIdsList.add(mountIdList);
            mountsGuidList.add(mountGuidList);

            // 挂载方案
            List<String> loadoutsIdList = new ArrayList();
            List<String> loadoutsGuidList = new ArrayList();
            List<Dataaircraftloadouts>  loadoutsList = dataaircraftloadoutsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataaircraftloadouts dataaircraftloadouts : loadoutsList) {
                Dataloadout dataloadout = dataloadoutMapper.selectByPrimaryKey(dataaircraftloadouts.getComponentguid().toString());
                String name = "";
                if(dataloadout != null && !StringUtils.isEmpty(dataloadout.getName())){
                    name = dataloadout.getName();
                }
                loadoutsIdList.add(dataaircraftloadouts.getComponentid().toString() + "-" + name);
                loadoutsGuidList.add(dataaircraftloadouts.getComponentguid());
            }
            loadoutsIdMap.put("fieldname","DBID");
            loadoutsIdMap.put("table","dataloadout");
            loadoutsIdMap.put(eachMap.get("guid").toString(),loadoutsIdList);
            loadoutsGuidMap.put(eachMap.get("guid").toString(),loadoutsGuidList);
            loadoutIdsList.add(loadoutsIdList);
            loadoutGuidList.add(loadoutsGuidList);

            // 通信/数据链数据
            List<String> commsIdList = new ArrayList();
            List<String> commsGuidList = new ArrayList();

            List<Dataaircraftcomms>  commsList = dataaircraftcommsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataaircraftcomms dataaircraftcomms : commsList) {
                Datacomm datacomm = datacommMapper.selectByPrimaryKey(dataaircraftcomms.getComponentguid());
                String name = "";
                if(datacomm != null && !StringUtils.isEmpty(datacomm.getName())){
                    name = datacomm.getName();
                }
                commsIdList.add(dataaircraftcomms.getComponentid().toString() + "-" + name);
                commsGuidList.add(dataaircraftcomms.getComponentguid());
            }
            commsIdMap.put("fieldname","DBID");
            commsIdMap.put("table","datacomm");
            commsIdMap.put(eachMap.get("guid").toString(),commsIdList);
            commsGuidMap.put(eachMap.get("guid").toString(),commsGuidList);
            commIdsList.add(commsIdList);
            commGuidList.add(commsGuidList);

            // 信号特征数据
            List<String> signaturesIdList = new ArrayList();
            List<String> signaturesGuidList = new ArrayList();

            List<Dataaircraftsignatures>  signaturesList = dataaircraftsignaturesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataaircraftsignatures dataaircraftsignatures : signaturesList) {
                String description = enumDao.selectSignatureData(dataaircraftsignatures.getType().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                signaturesIdList.add(dataaircraftsignatures.getType().toString() + "-" + name);
                signaturesGuidList.add(dataaircraftsignatures.getGuid());
            }
            signaturesIdMap.put("fieldname","DBID");
            signaturesIdMap.put("table","dataaircraftsignatures");
            signaturesIdMap.put(eachMap.get("guid").toString(),signaturesIdList);
            signaturesGuidMap.put(eachMap.get("guid").toString(),signaturesGuidList);
            signatureIdsList.add(signaturesIdList);
            signatureGuidList.add(signaturesGuidList);

            // 属性
            List<String> codesIdList = new ArrayList();
            List<String> codesGuidList = new ArrayList();

            List<Dataaircraftcodes>  codesList = dataaircraftcodesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataaircraftcodes dataaircraftcodes : codesList) {
                String description = enumDao.selectEnumaircraftcode(dataaircraftcodes.getCodeid().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                codesIdList.add(dataaircraftcodes.getCodeid().toString() + "-" + name);
                codesGuidList.add(dataaircraftcodes.getGuid());
            }
            codesIdMap.put("fieldname","DBID");
            codesIdMap.put("table","dataaircraftcodes");
            codesIdMap.put(eachMap.get("guid").toString(),codesIdList);
            codesGuidMap.put(eachMap.get("guid").toString(),codesGuidList);
            codeIdsList.add(codesIdList);
            codeGuidList.add(codesGuidList);

            // 推进系统数据
            List<String> propulsionIdList = new ArrayList();
            List<String> propulsionGuidList = new ArrayList();

            List<Dataaircraftpropulsion>  propulsionList = dataaircraftpropulsionMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataaircraftpropulsion dataaircraftpropulsion : propulsionList) {
                Datapropulsion datapropulsion = datapropulsionMapper.selectByPrimaryKey(dataaircraftpropulsion.getComponentguid().toString());
                String name = "";
                if(datapropulsion != null &&!StringUtils.isEmpty(datapropulsion.getName())){
                    name = datapropulsion.getName();
                }
                propulsionIdList.add(dataaircraftpropulsion.getComponentid().toString() + "-" + name);
                propulsionGuidList.add(dataaircraftpropulsion.getComponentguid());
            }
            propulsionIdMap.put("fieldname","DBID");
            propulsionIdMap.put("table","datapropulsion");
            propulsionIdMap.put(eachMap.get("guid").toString(),propulsionIdList);
            propulsionGuidMap.put(eachMap.get("guid").toString(),propulsionGuidList);
            propulsionsIdsList.add(propulsionIdList);
            propulsionsGuidList.add(propulsionGuidList);

            // 燃油
            List<String> fuelIdList = new ArrayList();
            List<String> fuelGuidList = new ArrayList();

            List<Dataaircraftfuel>  fuelList = dataaircraftfuelMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataaircraftfuel dataaircraftfuel : fuelList) {
                String description = enumDao.selectFueltype(dataaircraftfuel.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                fuelIdList.add(dataaircraftfuel.getComponentid().toString() + "-" + name);
                fuelGuidList.add(dataaircraftfuel.getComponentguid());
            }
            fuelIdMap.put("fieldname","DBID");
            fuelIdMap.put("table","dataaircraftfuel");
            fuelIdMap.put(eachMap.get("guid").toString(),fuelIdList);
            fuelGuidMap.put(eachMap.get("guid").toString(),fuelGuidList);
            fuelsIdsList.add(fuelIdList);
            fuelsGuidList.add(fuelGuidList);

            // 航空保障设施数据
            List<String> facilitiesIdList = new ArrayList();
            List<String> facilitiesGuidList = new ArrayList();

            List<Datahostairaircraftfacilities>  facilitiesList = datahostairaircraftfacilitiesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datahostairaircraftfacilities datahostairaircraftfacilities : facilitiesList) {
                String description = enumDao.selectEnumaircraftfacilitytype(datahostairaircraftfacilities.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                facilitiesIdList.add(datahostairaircraftfacilities.getComponentid().toString() + "-" + name);
                facilitiesGuidList.add(datahostairaircraftfacilities.getComponentguid());
            }
            facilitiesIdMap.put("fieldname","DBID");
            facilitiesIdMap.put("table","datahostairaircraftfacilities");
            facilitiesIdMap.put(eachMap.get("guid").toString(),facilitiesIdList);
            facilitiesGuidMap.put(eachMap.get("guid").toString(),facilitiesGuidList);
            facilitieIdsList.add(facilitiesIdList);
            facilitieGuidList.add(facilitiesGuidList);

            // 有效目标
            List<String> targetsIdList = new ArrayList();
            List<String> targetsGuidList = new ArrayList();

            List<Dataaircrafttargets>  targetsList = dataaircrafttargetsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataaircrafttargets dataaircrafttargets : targetsList) {
                String description = enumDao.selectEnumweapontarget(dataaircrafttargets.getCodeid().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                targetsIdList.add(dataaircrafttargets.getCodeid().toString() + "-" + name);
                targetsGuidList.add(dataaircrafttargets.getGuid());
            }
            targetsIdMap.put("fieldname","DBID");
            targetsIdMap.put("table","dataaircrafttargets");
            targetsIdMap.put(eachMap.get("guid").toString(),targetsIdList);
            targetsGuidMap.put(eachMap.get("guid").toString(),targetsGuidList);
            targetIdsList.add(targetsIdList);
            targetGuidList.add(targetsGuidList);

            // 战斗部
            List<String> warheadsIdList = new ArrayList();
            List<String> warheadsGuidList = new ArrayList();

            List<Dataaircraftwarheads>  warheadsList = dataaircraftwarheadsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataaircraftwarheads dataaircraftwarheads : warheadsList) {
                Datawarhead datawarhead = datawarheadMapper.selectByPrimaryKey(dataaircraftwarheads.getComponentguid());
                String name = "";
                if(null != datawarhead && !StringUtils.isEmpty(datawarhead.getName())){
                    name = datawarhead.getName();
                }
                warheadsIdList.add(dataaircraftwarheads.getComponentid().toString() + "-" + name);
                warheadsGuidList.add(dataaircraftwarheads.getComponentguid());
            }
            warheadsIdMap.put("fieldname","DBID");
            warheadsIdMap.put("table","datawarhead");
            warheadsIdMap.put(eachMap.get("guid").toString(),warheadsIdList);
            warheadsGuidMap.put(eachMap.get("guid").toString(),warheadsGuidList);
            warheadIdsList.add(warheadsIdList);
            warheadGuidList.add(warheadsGuidList);

        }
        //传感器/电子战数据
        sensorsHead.add(sensorsIdMap);
        sensorsHead.add(sensorsGuidMap);
        sensorsHead.add(sensorsComponentNumberMap);
        componentMap.put("sensors",sensorsHead);
        //名称
        componentData(sensorIdsList);
        //guid
        componentData(sensorGuidList);

        //挂架数据
        mountHead.add(mountIdMap);
        mountHead.add(mountGuidMap);
        mountHead.add(mountComponentNumberMap);
        componentMap.put("mount",mountHead);
        //名称
        componentData(mountsIdsList);
        //guid
        componentData(mountsGuidList);

        //挂载方案数据
        loadoutsHead.add(loadoutsIdMap);
        loadoutsHead.add(loadoutsGuidMap);
        componentMap.put("loadouts",loadoutsHead);
        //名称
        componentData(loadoutIdsList);
        //guid
        componentData(loadoutGuidList);

        //通信/数据链数据
        commsHead.add(commsIdMap);
        commsHead.add(commsGuidMap);
        componentMap.put("comms",commsHead);
        //名称
        componentData(commIdsList);
        //guid
        componentData(commGuidList);

        //信号特征数据
        signaturesHead.add(signaturesIdMap);
        signaturesHead.add(signaturesGuidMap);
        componentMap.put("signatures",signaturesHead);
        //名称
        componentData(signatureIdsList);
        //guid
        componentData(signatureGuidList);

        //属性数据
        codesHead.add(codesIdMap);
        codesHead.add(codesGuidMap);
        componentMap.put("codes",codesHead);
        //名称
        componentData(codeIdsList);
        //guid
        componentData(codeGuidList);

        //推进系统数据
        propulsionHead.add(propulsionIdMap);
        propulsionHead.add(propulsionGuidMap);
        componentMap.put("propulsion",propulsionHead);
        //名称
        componentData(propulsionsIdsList);
        //guid
        componentData(propulsionsGuidList);

        //燃油
        fuelHead.add(fuelIdMap);
        fuelHead.add(fuelGuidMap);
        componentMap.put("fuel",fuelHead);
        //名称
        componentData(fuelsIdsList);
        //guid
        componentData(fuelsGuidList);

        //航空保障设施数据
        facilitiesHead.add(facilitiesIdMap);
        facilitiesHead.add(facilitiesGuidMap);
        componentMap.put("facilities",facilitiesHead);
        //名称
        componentData(facilitieIdsList);
        //guid
        componentData(facilitieGuidList);

        //有效目标数据
        targetsHead.add(targetsIdMap);
        targetsHead.add(targetsGuidMap);
        componentMap.put("targets",targetsHead);
        //名称
        componentData(targetIdsList);
        //guid
        componentData(targetGuidList);

        //战斗部数据
        warheadsHead.add(warheadsIdMap);
        warheadsHead.add(warheadsGuidMap);
        componentMap.put("warheads",warheadsHead);
        //名称
        componentData(warheadIdsList);
        //guid
        componentData(warheadGuidList);

        componentList.add(componentMap);
        return componentList;
    }
    /**
     * 水面舰艇组件对比数据组装
     *@author 徐佩
     *@date 2021/12/22 15:26
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    private List<Map<String, Object>> dataShipComponent(List<HashMap<String, Object>> mData,List<Map<String, Object>> componentList){
        Map<String,Object> componentMap = new HashMap<>();
        //传感器/电子战数据
        List<Map<String, Object>> sensorsHead = new ArrayList<>();
        Map<String,Object> sensorsIdMap = new HashMap<>();
        Map<String,Object> sensorsComponentNumberMap = new HashMap<>();
        Map<String,Object> sensorsGuidMap = new HashMap<>();
        List<List> sensorIdsList = new ArrayList<>();
        List<List> sensorGuidList = new ArrayList<>();
        //挂架数据
        List<Map<String, Object>> mountHead = new ArrayList<>();
        Map<String,Object> mountIdMap = new HashMap<>();
        Map<String,Object> mountGuidMap = new HashMap<>();
        Map<String,Object> mountComponentNumberMap = new HashMap<>();
        List<List> mountsIdsList = new ArrayList<>();
        List<List> mountsGuidList = new ArrayList<>();
        //通信/数据链数据
        List<Map<String, Object>> commsHead = new ArrayList<>();
        Map<String,Object> commsIdMap = new HashMap<>();
        Map<String,Object> commsGuidMap = new HashMap<>();
        List<List> commIdsList = new ArrayList<>();
        List<List> commGuidList = new ArrayList<>();
        //信号特征数据
        List<Map<String, Object>> signaturesHead = new ArrayList<>();
        Map<String,Object> signaturesIdMap = new HashMap<>();
        Map<String,Object> signaturesGuidMap = new HashMap<>();
        List<List> signatureIdsList = new ArrayList<>();
        List<List> signatureGuidList = new ArrayList<>();
        //属性
        List<Map<String, Object>> codesHead = new ArrayList<>();
        Map<String,Object> codesIdMap = new HashMap<>();
        Map<String,Object> codesGuidMap = new HashMap<>();
        List<List> codeIdsList = new ArrayList<>();
        List<List> codeGuidList = new ArrayList<>();
        //推进系统
        List<Map<String, Object>> propulsionHead = new ArrayList<>();
        Map<String,Object> propulsionIdMap = new HashMap<>();
        Map<String,Object> propulsionGuidMap = new HashMap<>();
        List<List> propulsionsIdsList = new ArrayList<>();
        List<List> propulsionsGuidList = new ArrayList<>();
        //燃油
        List<Map<String, Object>> fuelHead = new ArrayList<>();
        Map<String,Object> fuelIdMap = new HashMap<>();
        Map<String,Object> fuelGuidMap = new HashMap<>();
        List<List> fuelsIdsList = new ArrayList<>();
        List<List> fuelsGuidList = new ArrayList<>();
        //航空保障设施数据
        List<Map<String, Object>> facilitiesHead = new ArrayList<>();
        Map<String,Object> facilitiesIdMap = new HashMap<>();
        Map<String,Object> facilitiesGuidMap = new HashMap<>();
        List<List> facilitieIdsList = new ArrayList<>();
        List<List> facilitieGuidList = new ArrayList<>();
        // 弹药库数据
        List<Map<String, Object>> magazinesHead = new ArrayList<>();
        Map<String,Object> magazinesIdMap = new HashMap<>();
        Map<String,Object> magazinesGuidMap = new HashMap<>();
        List<List> magazineIdsList = new ArrayList<>();
        List<List> magazineGuidList = new ArrayList<>();
        // 停靠设施
        List<Map<String, Object>> dockingHead = new ArrayList<>();
        Map<String,Object> dockingIdMap = new HashMap<>();
        Map<String,Object> dockingGuidMap = new HashMap<>();
        List<List> dockingsIdsList = new ArrayList<>();
        List<List> dockingsGuidList = new ArrayList<>();

        for(HashMap<String, Object> eachMap : mData){
            List<String> sensorsIdList = new ArrayList();
            List<Map<String,Object>> sensorsComponentList = new ArrayList();
            List<String> sensorsGuidList = new ArrayList();
            //传感器/电子战数据
            List<Datashipsensors> sensorsList = datashipsensorsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datashipsensors datashipsensors : sensorsList) {
                Map<String,Object>  sensorsComponentMap = new HashMap<>();
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(datashipsensors.getComponentguid());
                String name = "";
                if(datasensor != null && !StringUtils.isEmpty(datasensor.getName())){
                    name = datasensor.getName();
                }
                sensorsIdList.add(datashipsensors.getComponentid().toString() + "-" + name);
                sensorsComponentMap.put(datashipsensors.getComponentid().toString(),datashipsensors.getComponentnumber());
                sensorsComponentList.add(sensorsComponentMap);
                sensorsGuidList.add(datashipsensors.getComponentguid());
            }
            sensorsIdMap.put("fieldname","DBID");
            sensorsIdMap.put("table","datasensor");
            sensorsIdMap.put(eachMap.get("guid").toString(),sensorsIdList);
            sensorsGuidMap.put(eachMap.get("guid").toString(),sensorsGuidList);
            sensorsComponentNumberMap.put(eachMap.get("guid").toString(),sensorsComponentList);
            sensorIdsList.add(sensorsIdList);
            sensorGuidList.add(sensorsGuidList);

            List<String> mountIdList = new ArrayList();
            List<String> mountGuidList = new ArrayList();
            List<Map<String,Object>> mountComponentList = new ArrayList();
            //挂架数据
            List<Datashipmounts>  mountList = datashipmountsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datashipmounts datashipmounts : mountList) {
                Map<String,Object>  mountComponentMap = new HashMap<>();
                Datamount datamount = datamountMapper.selectByPrimaryKey(datashipmounts.getComponentguid());
                String name = "";
                if(datamount != null && !StringUtils.isEmpty(datamount.getName())){
                    name = datamount.getName();
                }
                mountIdList.add(datashipmounts.getComponentid().toString() + "-" + name);
                mountGuidList.add(datashipmounts.getComponentguid());
                mountComponentMap.put(datashipmounts.getComponentid().toString(),datashipmounts.getComponentnumber());
                mountComponentList.add(mountComponentMap);
            }
            mountIdMap.put("fieldname","DBID");
            mountIdMap.put("table","datamount");
            mountIdMap.put(eachMap.get("guid").toString(),mountIdList);
            mountGuidMap.put(eachMap.get("guid").toString(),mountGuidList);
            mountComponentNumberMap.put(eachMap.get("guid").toString(),mountComponentList);
            mountsIdsList.add(mountIdList);
            mountsGuidList.add(mountGuidList);

            // 通信/数据链数据
            List<String> commsIdList = new ArrayList();
            List<String> commsGuidList = new ArrayList();

            List<Datashipcomms>  commsList = datashipcommsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datashipcomms datashipcomms : commsList) {
                Datacomm datacomm = datacommMapper.selectByPrimaryKey(datashipcomms.getComponentguid());
                String name = "";
                if(datacomm != null && !StringUtils.isEmpty(datacomm.getName())){
                    name = datacomm.getName();
                }
                commsIdList.add(datashipcomms.getComponentid().toString() + "-" + name);
                commsGuidList.add(datashipcomms.getComponentguid());
            }
            commsIdMap.put("fieldname","DBID");
            commsIdMap.put("table","datacomm");
            commsIdMap.put(eachMap.get("guid").toString(),commsIdList);
            commsGuidMap.put(eachMap.get("guid").toString(),commsGuidList);
            commIdsList.add(commsIdList);
            commGuidList.add(commsGuidList);

            // 信号特征数据
            List<String> signaturesIdList = new ArrayList();
            List<String> signaturesGuidList = new ArrayList();

            List<Datashipsignatures>  signaturesList = datashipsignaturesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datashipsignatures datashipsignatures : signaturesList) {
                String description = enumDao.selectSignatureData(datashipsignatures.getType().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                signaturesIdList.add(datashipsignatures.getType().toString() + "-" + name);
                signaturesGuidList.add(datashipsignatures.getGuid());
            }
            signaturesIdMap.put("fieldname","DBID");
            signaturesIdMap.put("table","datashipsignatures");
            signaturesIdMap.put(eachMap.get("guid").toString(),signaturesIdList);
            signaturesGuidMap.put(eachMap.get("guid").toString(),signaturesGuidList);
            signatureIdsList.add(signaturesIdList);
            signatureGuidList.add(signaturesGuidList);

            // 属性
            List<String> codesIdList = new ArrayList();
            List<String> codesGuidList = new ArrayList();

            List<Datashipcodes>  codesList = datashipcodesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datashipcodes datashipcodes : codesList) {
                String description = enumDao.selectEnumshipcode(datashipcodes.getCodeid().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                codesIdList.add(datashipcodes.getCodeid().toString() + "-" + name);
                codesGuidList.add(datashipcodes.getGuid());
            }
            codesIdMap.put("fieldname","DBID");
            codesIdMap.put("table","datashipcodes");
            codesIdMap.put(eachMap.get("guid").toString(),codesIdList);
            codesGuidMap.put(eachMap.get("guid").toString(),codesGuidList);
            codeIdsList.add(codesIdList);
            codeGuidList.add(codesGuidList);

            // 推进系统数据
            List<String> propulsionIdList = new ArrayList();
            List<String> propulsionGuidList = new ArrayList();

            List<Datashippropulsion>  propulsionList = datashippropulsionMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datashippropulsion datashippropulsion : propulsionList) {
                Datapropulsion datapropulsion =datapropulsionMapper.selectByPrimaryKey(datashippropulsion.getComponentguid().toString());
                String name = "";
                if(datapropulsion != null && !StringUtils.isEmpty(datapropulsion.getName())){
                    name = datapropulsion.getName();
                }
                propulsionIdList.add(datashippropulsion.getComponentid().toString() + "-" + name);
                propulsionGuidList.add(datashippropulsion.getComponentguid());
            }
            propulsionIdMap.put("fieldname","DBID");
            propulsionIdMap.put("table","datapropulsion");
            propulsionIdMap.put(eachMap.get("guid").toString(),propulsionIdList);
            propulsionGuidMap.put(eachMap.get("guid").toString(),propulsionGuidList);
            propulsionsIdsList.add(propulsionIdList);
            propulsionsGuidList.add(propulsionGuidList);

            // 燃油
            List<String> fuelIdList = new ArrayList();
            List<String> fuelGuidList = new ArrayList();

            List<Datashipfuel>  fuelList = datashipfuelMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datashipfuel datashipfuel : fuelList) {
                String description = enumDao.selectFueltype(datashipfuel.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                fuelIdList.add(datashipfuel.getComponentid().toString() + "-" + name);
                fuelGuidList.add(datashipfuel.getComponentguid());
            }
            fuelIdMap.put("fieldname","DBID");
            fuelIdMap.put("table","datashipfuel");
            fuelIdMap.put(eachMap.get("guid").toString(),fuelIdList);
            fuelGuidMap.put(eachMap.get("guid").toString(),fuelGuidList);
            fuelsIdsList.add(fuelIdList);
            fuelsGuidList.add(fuelGuidList);

            // 航空保障设施数据
            List<String> facilitiesIdList = new ArrayList();
            List<String> facilitiesGuidList = new ArrayList();

            List<Datashipaircraftfacilities>  facilitiesList = datashipaircraftfacilitiesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datashipaircraftfacilities datashipaircraftfacilities : facilitiesList) {
                String description = enumDao.selectEnumaircraftfacilitytype(datashipaircraftfacilities.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                facilitiesIdList.add(datashipaircraftfacilities.getComponentid().toString() + "-" + name);
                facilitiesGuidList.add(datashipaircraftfacilities.getComponentguid());
            }
            facilitiesIdMap.put("fieldname","DBID");
            facilitiesIdMap.put("table","datashipaircraftfacilities");
            facilitiesIdMap.put(eachMap.get("guid").toString(),facilitiesIdList);
            facilitiesGuidMap.put(eachMap.get("guid").toString(),facilitiesGuidList);
            facilitieIdsList.add(facilitiesIdList);
            facilitieGuidList.add(facilitiesGuidList);

            // 弹药库
            List<String> magazinesIdList = new ArrayList();
            List<String> magazinesGuidList = new ArrayList();

            List<Datashipmagazines>  magazinesList = datashipmagazinesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datashipmagazines datashipmagazines : magazinesList) {
                Datamagazine datamagazine = datamagazineMapper.selectByPrimaryKey(datashipmagazines.getComponentguid());
                String name = "";
                if(datamagazine != null && !StringUtils.isEmpty(datamagazine.getName())){
                    name = datamagazine.getName();
                }
                magazinesIdList.add(datashipmagazines.getComponentid().toString() + "-" + name);
                magazinesGuidList.add(datashipmagazines.getComponentguid());
            }
            magazinesIdMap.put("fieldname","DBID");
            magazinesIdMap.put("table","datamagazine");
            magazinesIdMap.put(eachMap.get("guid").toString(),magazinesIdList);
            magazinesGuidMap.put(eachMap.get("guid").toString(),magazinesGuidList);
            magazineIdsList.add(magazinesIdList);
            magazineGuidList.add(magazinesGuidList);

            // 停靠设施
            List<String> dockingIdList = new ArrayList();
            List<String> dockingGuidList = new ArrayList();

            List<Datashipdockingfacilities>  dockingList = datashipdockingfacilitiesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datashipdockingfacilities datashipdockingfacilities : dockingList) {
                String description = enumDao.selectEnumdockingfacilitytype(datashipdockingfacilities.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                dockingIdList.add(datashipdockingfacilities.getComponentid().toString() + "-" + name);
                dockingGuidList.add(datashipdockingfacilities.getComponentguid());
            }
            dockingIdMap.put("fieldname","DBID");
            dockingIdMap.put("table","datashipdockingfacilities");
            dockingIdMap.put(eachMap.get("guid").toString(),dockingIdList);
            dockingGuidMap.put(eachMap.get("guid").toString(),dockingGuidList);
            dockingsIdsList.add(dockingIdList);
            dockingsGuidList.add(dockingGuidList);
        }
        //传感器/电子战数据
        sensorsHead.add(sensorsIdMap);
        sensorsHead.add(sensorsGuidMap);
        sensorsHead.add(sensorsComponentNumberMap);
        componentMap.put("sensors",sensorsHead);
        //名称
        componentData(sensorIdsList);
        //guid
        componentData(sensorGuidList);

        //挂架数据
        mountHead.add(mountIdMap);
        mountHead.add(mountGuidMap);
        mountHead.add(mountComponentNumberMap);
        componentMap.put("mount",mountHead);
        //名称
        componentData(mountsIdsList);
        //guid
        componentData(mountsGuidList);

        //通信/数据链数据
        commsHead.add(commsIdMap);
        commsHead.add(commsGuidMap);
        componentMap.put("comms",commsHead);
        //名称
        componentData(commIdsList);
        //guid
        componentData(commGuidList);

        //信号特征数据
        signaturesHead.add(signaturesIdMap);
        signaturesHead.add(signaturesGuidMap);
        componentMap.put("signatures",signaturesHead);
        //名称
        componentData(signatureIdsList);
        //guid
        componentData(signatureGuidList);

        //属性数据
        codesHead.add(codesIdMap);
        codesHead.add(codesGuidMap);
        componentMap.put("codes",codesHead);
        //名称
        componentData(codeIdsList);
        //guid
        componentData(codeGuidList);

        //推进系统数据
        propulsionHead.add(propulsionIdMap);
        propulsionHead.add(propulsionGuidMap);
        componentMap.put("propulsion",propulsionHead);
        //名称
        componentData(propulsionsIdsList);
        //guid
        componentData(propulsionsGuidList);

        //燃油
        fuelHead.add(fuelIdMap);
        fuelHead.add(fuelGuidMap);
        componentMap.put("fuel",fuelHead);
        //名称
        componentData(fuelsIdsList);
        //guid
        componentData(fuelsGuidList);

        //航空保障设施数据
        facilitiesHead.add(facilitiesIdMap);
        facilitiesHead.add(facilitiesGuidMap);
        componentMap.put("facilities",facilitiesHead);
        //名称
        componentData(facilitieIdsList);
        //guid
        componentData(facilitieGuidList);

        //弹药库
        magazinesHead.add(magazinesIdMap);
        magazinesHead.add(magazinesGuidMap);
        componentMap.put("magazines",magazinesHead);
        //名称
        componentData(magazineIdsList);
        //guid
        componentData(magazineGuidList);

        //停靠设施
        dockingHead.add(dockingIdMap);
        dockingHead.add(dockingGuidMap);
        componentMap.put("docking",dockingHead);
        //名称
        componentData(dockingsIdsList);
        //guid
        componentData(dockingsGuidList);

        componentList.add(componentMap);
        return componentList;
    }
    /**
     * 潜艇组件对比数据组装
     *@author 徐佩
     *@date 2021/12/22 15:26
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    private List<Map<String, Object>> dataSubmarineComponent(List<HashMap<String, Object>> mData,List<Map<String, Object>> componentList){
        Map<String,Object> componentMap = new HashMap<>();
        //传感器/电子战数据
        List<Map<String, Object>> sensorsHead = new ArrayList<>();
        Map<String,Object> sensorsIdMap = new HashMap<>();
        Map<String,Object> sensorsComponentNumberMap = new HashMap<>();
        Map<String,Object> sensorsGuidMap = new HashMap<>();
        List<List> sensorIdsList = new ArrayList<>();
        List<List> sensorGuidList = new ArrayList<>();
        //挂架数据
        List<Map<String, Object>> mountHead = new ArrayList<>();
        Map<String,Object> mountIdMap = new HashMap<>();
        Map<String,Object> mountGuidMap = new HashMap<>();
        Map<String,Object> mountComponentNumberMap = new HashMap<>();
        List<List> mountsIdsList = new ArrayList<>();
        List<List> mountsGuidList = new ArrayList<>();
        // 弹药库数据
        List<Map<String, Object>> magazinesHead = new ArrayList<>();
        Map<String,Object> magazinesIdMap = new HashMap<>();
        Map<String,Object> magazinesGuidMap = new HashMap<>();
        List<List> magazineIdsList = new ArrayList<>();
        List<List> magazineGuidList = new ArrayList<>();
        //通信/数据链数据
        List<Map<String, Object>> commsHead = new ArrayList<>();
        Map<String,Object> commsIdMap = new HashMap<>();
        Map<String,Object> commsGuidMap = new HashMap<>();
        List<List> commIdsList = new ArrayList<>();
        List<List> commGuidList = new ArrayList<>();
        //信号特征数据
        List<Map<String, Object>> signaturesHead = new ArrayList<>();
        Map<String,Object> signaturesIdMap = new HashMap<>();
        Map<String,Object> signaturesGuidMap = new HashMap<>();
        List<List> signatureIdsList = new ArrayList<>();
        List<List> signatureGuidList = new ArrayList<>();
        //属性
        List<Map<String, Object>> codesHead = new ArrayList<>();
        Map<String,Object> codesIdMap = new HashMap<>();
        Map<String,Object> codesGuidMap = new HashMap<>();
        List<List> codeIdsList = new ArrayList<>();
        List<List> codeGuidList = new ArrayList<>();
        //推进系统
        List<Map<String, Object>> propulsionHead = new ArrayList<>();
        Map<String,Object> propulsionIdMap = new HashMap<>();
        Map<String,Object> propulsionGuidMap = new HashMap<>();
        List<List> propulsionsIdsList = new ArrayList<>();
        List<List> propulsionsGuidList = new ArrayList<>();
        //燃油
        List<Map<String, Object>> fuelHead = new ArrayList<>();
        Map<String,Object> fuelIdMap = new HashMap<>();
        Map<String,Object> fuelGuidMap = new HashMap<>();
        List<List> fuelsIdsList = new ArrayList<>();
        List<List> fuelsGuidList = new ArrayList<>();
        // 停靠设施
        List<Map<String, Object>> dockingHead = new ArrayList<>();
        Map<String,Object> dockingIdMap = new HashMap<>();
        Map<String,Object> dockingGuidMap = new HashMap<>();
        List<List> dockingsIdsList = new ArrayList<>();
        List<List> dockingsGuidList = new ArrayList<>();
        //航空保障设施数据
        List<Map<String, Object>> facilitiesHead = new ArrayList<>();
        Map<String,Object> facilitiesIdMap = new HashMap<>();
        Map<String,Object> facilitiesGuidMap = new HashMap<>();
        List<List> facilitieIdsList = new ArrayList<>();
        List<List> facilitieGuidList = new ArrayList<>();

        for(HashMap<String, Object> eachMap : mData){
            List<String> sensorsIdList = new ArrayList();
            List<String> sensorsGuidList = new ArrayList();
            List<Map<String,Object>> sensorsComponentList = new ArrayList();
            //传感器/电子战数据
            List<Datasubmarinesensors> sensorsList = datasubmarinesensorsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasubmarinesensors datasubmarinesensors : sensorsList) {
                Map<String,Object>  sensorsComponentMap = new HashMap<>();
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(datasubmarinesensors.getComponentguid().toString());
                String name = "";
                if(datasensor != null && !StringUtils.isEmpty(datasensor.getName())){
                    name = datasensor.getName();
                }
                sensorsIdList.add(datasubmarinesensors.getComponentid().toString() + "-" + name);
                sensorsGuidList.add(datasubmarinesensors.getComponentguid());
                sensorsComponentMap.put(datasubmarinesensors.getComponentid().toString(),datasubmarinesensors.getComponentnumber());
                sensorsComponentList.add(sensorsComponentMap);
            }
            sensorsIdMap.put("fieldname","DBID");
            sensorsIdMap.put("table","datasensor");
            sensorsIdMap.put(eachMap.get("guid").toString(),sensorsIdList);
            sensorsGuidMap.put(eachMap.get("guid").toString(),sensorsGuidList);
            sensorsComponentNumberMap.put(eachMap.get("guid").toString(),sensorsComponentList);
            sensorIdsList.add(sensorsIdList);
            sensorGuidList.add(sensorsGuidList);

            List<String> mountIdList = new ArrayList();
            List<String> mountGuidList = new ArrayList();
            List<Map<String,Object>> mountComponentList = new ArrayList();
            //挂架数据
            List<Datasubmarinemounts>  mountList = datasubmarinemountsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasubmarinemounts datasubmarinemounts : mountList) {
                Map<String,Object>  mountComponentMap = new HashMap<>();
                Datamount datamount = datamountMapper.selectByPrimaryKey(datasubmarinemounts.getComponentguid().toString());
                String name = "";
                if(datamount != null && !StringUtils.isEmpty(datamount.getName())){
                    name = datamount.getName();
                }
                mountIdList.add(datasubmarinemounts.getComponentid().toString() + "-" + name);
                mountGuidList.add(datasubmarinemounts.getComponentguid());
                mountComponentMap.put(datasubmarinemounts.getComponentid().toString(),datasubmarinemounts.getComponentnumber());
                mountComponentList.add(mountComponentMap);
            }
            mountIdMap.put("fieldname","DBID");
            mountIdMap.put("table","datamount");
            mountIdMap.put(eachMap.get("guid").toString(),mountIdList);
            mountGuidMap.put(eachMap.get("guid").toString(),mountGuidList);
            mountComponentNumberMap.put(eachMap.get("guid").toString(),mountComponentList);
            mountsIdsList.add(mountIdList);
            mountsGuidList.add(mountGuidList);

            // 通信/数据链数据
            List<String> commsIdList = new ArrayList();
            List<String> commsGuidList = new ArrayList();

            List<Datasubmarinecomms>  commsList = datasubmarinecommsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasubmarinecomms datasubmarinecomms : commsList) {
                Datacomm datacomm = datacommMapper.selectByPrimaryKey(datasubmarinecomms.getComponentguid());
                String name = "";
                if(datacomm != null && !StringUtils.isEmpty(datacomm.getName())){
                    name = datacomm.getName();
                }
                commsIdList.add(datasubmarinecomms.getComponentid().toString() + "-" + name);
                commsGuidList.add(datasubmarinecomms.getComponentguid());
            }
            commsIdMap.put("fieldname","DBID");
            commsIdMap.put("table","datacomm");
            commsIdMap.put(eachMap.get("guid").toString(),commsIdList);
            commsGuidMap.put(eachMap.get("guid").toString(),commsGuidList);
            commIdsList.add(commsIdList);
            commGuidList.add(commsGuidList);

            // 信号特征数据
            List<String> signaturesIdList = new ArrayList();
            List<String> signaturesGuidList = new ArrayList();

            List<Datasubmarinesignatures>  signaturesList = datasubmarinesignaturesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasubmarinesignatures datasubmarinesignatures : signaturesList) {
                String description = enumDao.selectSignatureData(datasubmarinesignatures.getType().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                signaturesIdList.add(datasubmarinesignatures.getType().toString() + "-" + description);
                signaturesGuidList.add(datasubmarinesignatures.getGuid());
            }
            signaturesIdMap.put("fieldname","DBID");
            signaturesIdMap.put("table","datasubmarinesignatures");
            signaturesIdMap.put(eachMap.get("guid").toString(),signaturesIdList);
            signaturesGuidMap.put(eachMap.get("guid").toString(),signaturesGuidList);
            signatureIdsList.add(signaturesIdList);
            signatureGuidList.add(signaturesGuidList);

            // 属性
            List<String> codesIdList = new ArrayList();
            List<String> codesGuidList = new ArrayList();

            List<Datasubmarinecodes>  codesList = datasubmarinecodesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasubmarinecodes datasubmarinecodes : codesList) {
                String description = enumDao.selectEnumsubmarinecode(datasubmarinecodes.getCodeid().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                codesIdList.add(datasubmarinecodes.getCodeid().toString() + "-" + name);
                codesGuidList.add(datasubmarinecodes.getGuid());
            }
            codesIdMap.put("fieldname","DBID");
            codesIdMap.put("table","datasubmarinecodes");
            codesIdMap.put(eachMap.get("guid").toString(),codesIdList);
            codesGuidMap.put(eachMap.get("guid").toString(),codesGuidList);
            codeIdsList.add(codesIdList);
            codeGuidList.add(codesGuidList);

            // 推进系统数据
            List<String> propulsionIdList = new ArrayList();
            List<String> propulsionGuidList = new ArrayList();

            List<Datasubmarinepropulsion>  propulsionList = datasubmarinepropulsionMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasubmarinepropulsion datasubmarinepropulsion : propulsionList) {
                Datapropulsion datapropulsion =datapropulsionMapper.selectByPrimaryKey(datasubmarinepropulsion.getComponentguid().toString());
                String name = "";
                if(datapropulsion != null && !StringUtils.isEmpty(datapropulsion.getName())){
                    name = datapropulsion.getName();
                }
                propulsionIdList.add(datasubmarinepropulsion.getComponentid().toString() + "-" + name);
                propulsionGuidList.add(datasubmarinepropulsion.getComponentguid());
            }
            propulsionIdMap.put("fieldname","DBID");
            propulsionIdMap.put("table","datapropulsion");
            propulsionIdMap.put(eachMap.get("guid").toString(),propulsionIdList);
            propulsionGuidMap.put(eachMap.get("guid").toString(),propulsionGuidList);
            propulsionsIdsList.add(propulsionIdList);
            propulsionsGuidList.add(propulsionGuidList);

            // 燃油
            List<String> fuelIdList = new ArrayList();
            List<String> fuelGuidList = new ArrayList();

            List<Datasubmarinefuel>  fuelList = datasubmarinefuelMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasubmarinefuel datasubmarinefuel : fuelList) {
                String description = enumDao.selectFueltype(datasubmarinefuel.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                fuelIdList.add(datasubmarinefuel.getComponentid().toString() + "-" + name);
                fuelGuidList.add(datasubmarinefuel.getComponentguid());
            }
            fuelIdMap.put("fieldname","DBID");
            fuelIdMap.put("table","datasubmarinefuel");
            fuelIdMap.put(eachMap.get("guid").toString(),fuelIdList);
            fuelGuidMap.put(eachMap.get("guid").toString(),fuelGuidList);
            fuelsIdsList.add(fuelIdList);
            fuelsGuidList.add(fuelGuidList);

            // 航空保障设施数据
            List<String> facilitiesIdList = new ArrayList();
            List<String> facilitiesGuidList = new ArrayList();

            List<Datasubmarineaircraftfacilities>  facilitiesList = datasubmarineaircraftfacilitiesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasubmarineaircraftfacilities datasubmarineaircraftfacilities : facilitiesList) {
                String description = enumDao.selectEnumaircraftfacilitytype(datasubmarineaircraftfacilities.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                facilitiesIdList.add(datasubmarineaircraftfacilities.getComponentid().toString() + "-" + name);
                facilitiesGuidList.add(datasubmarineaircraftfacilities.getComponentguid());
            }
            facilitiesIdMap.put("fieldname","DBID");
            facilitiesIdMap.put("table","datasubmarineaircraftfacilities");
            facilitiesIdMap.put(eachMap.get("guid").toString(),facilitiesIdList);
            facilitiesGuidMap.put(eachMap.get("guid").toString(),facilitiesGuidList);
            facilitieIdsList.add(facilitiesIdList);
            facilitieGuidList.add(facilitiesGuidList);

            // 弹药库
            List<String> magazinesIdList = new ArrayList();
            List<String> magazinesGuidList = new ArrayList();

            List<Datasubmarinemagazines>  magazinesList = datasubmarinemagazinesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasubmarinemagazines datasubmarinemagazines : magazinesList) {
                Datamagazine datamagazine =datamagazineMapper.selectByPrimaryKey(datasubmarinemagazines.getComponentguid());
                String name = "";
                if(datamagazine != null && !StringUtils.isEmpty(datamagazine.getName())){
                    name = datamagazine.getName();
                }
                magazinesIdList.add(datasubmarinemagazines.getComponentid().toString() + "-" + name);
                magazinesGuidList.add(datasubmarinemagazines.getComponentguid());
            }
            magazinesIdMap.put("fieldname","DBID");
            magazinesIdMap.put("table","datamagazine");
            magazinesIdMap.put(eachMap.get("guid").toString(),magazinesIdList);
            magazinesGuidMap.put(eachMap.get("guid").toString(),magazinesGuidList);
            magazineIdsList.add(magazinesIdList);
            magazineGuidList.add(magazinesGuidList);

            // 停靠设施
            List<String> dockingIdList = new ArrayList();
            List<String> dockingGuidList = new ArrayList();

            List<Datasubmarinedockingfacilities>  dockingList = datasubmarinedockingfacilitiesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasubmarinedockingfacilities datasubmarinedockingfacilities : dockingList) {
                String description = enumDao.selectEnumdockingfacilitytype(datasubmarinedockingfacilities.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                dockingIdList.add(datasubmarinedockingfacilities.getComponentid().toString() + "-" + name);
                dockingGuidList.add(datasubmarinedockingfacilities.getComponentguid());
            }
            dockingIdMap.put("fieldname","DBID");
            dockingIdMap.put("table","datasubmarinedockingfacilities");
            dockingIdMap.put(eachMap.get("guid").toString(),dockingIdList);
            dockingGuidMap.put(eachMap.get("guid").toString(),dockingGuidList);
            dockingsIdsList.add(dockingIdList);
            dockingsGuidList.add(dockingGuidList);
        }
        //传感器/电子战数据
        sensorsHead.add(sensorsIdMap);
        sensorsHead.add(sensorsGuidMap);
        sensorsHead.add(sensorsComponentNumberMap);
        componentMap.put("sensors",sensorsHead);
        //名称
        componentData(sensorIdsList);
        //guid
        componentData(sensorGuidList);

        //挂架数据
        mountHead.add(mountIdMap);
        mountHead.add(mountGuidMap);
        mountHead.add(mountComponentNumberMap);
        componentMap.put("mount",mountHead);
        //名称
        componentData(mountsIdsList);
        //guid
        componentData(mountsGuidList);

        //通信/数据链数据
        commsHead.add(commsIdMap);
        commsHead.add(commsGuidMap);
        componentMap.put("comms",commsHead);
        //名称
        componentData(commIdsList);
        //guid
        componentData(commGuidList);

        //信号特征数据
        signaturesHead.add(signaturesIdMap);
        signaturesHead.add(signaturesGuidMap);
        componentMap.put("signatures",signaturesHead);
        //名称
        componentData(signatureIdsList);
        //guid
        componentData(signatureGuidList);

        //属性数据
        codesHead.add(codesIdMap);
        codesHead.add(codesGuidMap);
        componentMap.put("codes",codesHead);
        //名称
        componentData(codeIdsList);
        //guid
        componentData(codeGuidList);

        //推进系统数据
        propulsionHead.add(propulsionIdMap);
        propulsionHead.add(propulsionGuidMap);
        componentMap.put("propulsion",propulsionHead);
        //名称
        componentData(propulsionsIdsList);
        //guid
        componentData(propulsionsGuidList);

        //燃油
        fuelHead.add(fuelIdMap);
        fuelHead.add(fuelGuidMap);
        componentMap.put("fuel",fuelHead);
        //名称
        componentData(fuelsIdsList);
        //guid
        componentData(fuelsGuidList);

        //航空保障设施数据
        facilitiesHead.add(facilitiesIdMap);
        facilitiesHead.add(facilitiesGuidMap);
        componentMap.put("facilities",facilitiesHead);
        //名称
        componentData(facilitieIdsList);
        //guid
        componentData(facilitieGuidList);

        //弹药库
        magazinesHead.add(magazinesIdMap);
        magazinesHead.add(magazinesGuidMap);
        componentMap.put("magazines",magazinesHead);
        //名称
        componentData(magazineIdsList);
        //guid
        componentData(magazineGuidList);

        //停靠设施
        dockingHead.add(dockingIdMap);
        dockingHead.add(dockingGuidMap);
        componentMap.put("docking",dockingHead);
        //名称
        componentData(facilitieIdsList);
        //guid
        componentData(facilitieGuidList);

        componentList.add(componentMap);
        return componentList;
    }
    /**
     * 地面设施对比数据组装
     *@author 徐佩
     *@date 2021/12/22 15:26
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    private List<Map<String, Object>> dataFacilityComponent(List<HashMap<String, Object>> mData,List<Map<String, Object>> componentList){
        Map<String,Object> componentMap = new HashMap<>();
        //传感器/电子战数据
        List<Map<String, Object>> sensorsHead = new ArrayList<>();
        Map<String,Object> sensorsIdMap = new HashMap<>();
        Map<String,Object> sensorsComponentNumberMap = new HashMap<>();
        Map<String,Object> sensorsGuidMap = new HashMap<>();
        List<List> sensorIdsList = new ArrayList<>();
        List<List> sensorGuidList = new ArrayList<>();
        //航空保障设施数据
        List<Map<String, Object>> facilitiesHead = new ArrayList<>();
        Map<String,Object> facilitiesIdMap = new HashMap<>();
        Map<String,Object> facilitiesGuidMap = new HashMap<>();
        List<List> facilitieIdsList = new ArrayList<>();
        List<List> facilitieGuidList = new ArrayList<>();
        //挂架数据
        List<Map<String, Object>> mountHead = new ArrayList<>();
        Map<String,Object> mountIdMap = new HashMap<>();
        Map<String,Object> mountGuidMap = new HashMap<>();
        Map<String,Object> mountComponentNumberMap = new HashMap<>();
        List<List> mountsIdsList = new ArrayList<>();
        List<List> mountsGuidList = new ArrayList<>();
        // 弹药库数据
        List<Map<String, Object>> magazinesHead = new ArrayList<>();
        Map<String,Object> magazinesIdMap = new HashMap<>();
        Map<String,Object> magazinesGuidMap = new HashMap<>();
        List<List> magazineIdsList = new ArrayList<>();
        List<List> magazineGuidList = new ArrayList<>();
        //通信/数据链数据
        List<Map<String, Object>> commsHead = new ArrayList<>();
        Map<String,Object> commsIdMap = new HashMap<>();
        Map<String,Object> commsGuidMap = new HashMap<>();
        List<List> commIdsList = new ArrayList<>();
        List<List> commGuidList = new ArrayList<>();
        //信号特征数据
        List<Map<String, Object>> signaturesHead = new ArrayList<>();
        Map<String,Object> signaturesIdMap = new HashMap<>();
        Map<String,Object> signaturesGuidMap = new HashMap<>();
        List<List> signatureIdsList = new ArrayList<>();
        List<List> signatureGuidList = new ArrayList<>();
        //燃油
        List<Map<String, Object>> fuelHead = new ArrayList<>();
        Map<String,Object> fuelIdMap = new HashMap<>();
        Map<String,Object> fuelGuidMap = new HashMap<>();
        List<List> fuelsIdsList = new ArrayList<>();
        List<List> fuelsGuidList = new ArrayList<>();
        // 停靠设施
        List<Map<String, Object>> dockingHead = new ArrayList<>();
        Map<String,Object> dockingIdMap = new HashMap<>();
        Map<String,Object> dockingGuidMap = new HashMap<>();
        List<List> dockingsIdsList = new ArrayList<>();
        List<List> dockingsGuidList = new ArrayList<>();

        for(HashMap<String, Object> eachMap : mData){
            List<String> sensorsIdList = new ArrayList();
            List<String> sensorsGuidList = new ArrayList();
            List<Map<String,Object>> sensorsComponentList = new ArrayList();
            //传感器/电子战数据
            List<Datafacilitysensors> sensorsList = datafacilitysensorsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datafacilitysensors datafacilitysensors : sensorsList) {
                Map<String,Object>  sensorsComponentMap = new HashMap<>();
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(datafacilitysensors.getComponentguid());
                String name = "";
                if(datasensor != null && !StringUtils.isEmpty(datasensor.getName())){
                    name = datasensor.getName();
                }
                sensorsIdList.add(datafacilitysensors.getComponentid().toString() + "-" + name);
                sensorsGuidList.add(datafacilitysensors.getComponentguid());
                sensorsComponentMap.put(datafacilitysensors.getComponentid().toString(),datafacilitysensors.getComponentnumber());
                sensorsComponentList.add(sensorsComponentMap);
            }
            sensorsIdMap.put("fieldname","DBID");
            sensorsIdMap.put("table","datasensor");
            sensorsIdMap.put(eachMap.get("guid").toString(),sensorsIdList);
            sensorsGuidMap.put(eachMap.get("guid").toString(),sensorsGuidList);
            sensorsComponentNumberMap.put(eachMap.get("guid").toString(),sensorsComponentList);
            sensorIdsList.add(sensorsIdList);
            sensorGuidList.add(sensorsGuidList);

            List<String> mountIdList = new ArrayList();
            List<String> mountGuidList = new ArrayList();
            List<Map<String,Object>> mountComponentList = new ArrayList();
            //挂架数据
            List<Datafacilitymounts>  mountList = datafacilitymountsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datafacilitymounts datafacilitymounts : mountList) {
                Map<String,Object>  mountComponentMap = new HashMap<>();
                Datamount datamount = datamountMapper.selectByPrimaryKey(datafacilitymounts.getComponentguid());
                String name = "";
                if(datamount != null && !StringUtils.isEmpty(datamount.getName())){
                    name = datamount.getName();
                }
                mountIdList.add(datafacilitymounts.getComponentid().toString() + "-" + name);
                mountGuidList.add(datafacilitymounts.getComponentguid());
                mountComponentMap.put(datafacilitymounts.getComponentid().toString(),datafacilitymounts.getComponentnumber());
                mountComponentList.add(mountComponentMap);
            }
            mountIdMap.put("fieldname","DBID");
            mountIdMap.put("table","datamount");
            mountIdMap.put(eachMap.get("guid").toString(),mountIdList);
            mountGuidMap.put(eachMap.get("guid").toString(),mountGuidList);
            mountComponentNumberMap.put(eachMap.get("guid").toString(),mountComponentList);
            mountsIdsList.add(mountIdList);
            mountsGuidList.add(mountGuidList);

            // 通信/数据链数据
            List<String> commsIdList = new ArrayList();
            List<String> commsGuidList = new ArrayList();

            List<Datafacilitycomms>  commsList = datafacilitycommsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datafacilitycomms datafacilitycomms : commsList) {
                Datacomm datacomm = datacommMapper.selectByPrimaryKey(datafacilitycomms.getComponentguid());
                String name = "";
                if(datacomm != null && !StringUtils.isEmpty(datacomm.getName())){
                    name = datacomm.getName();
                }
                commsIdList.add(datafacilitycomms.getComponentid().toString() + "-" + name);
                commsGuidList.add(datafacilitycomms.getComponentguid());
            }
            commsIdMap.put("fieldname","DBID");
            commsIdMap.put("table","datacomm");
            commsIdMap.put(eachMap.get("guid").toString(),commsIdList);
            commsGuidMap.put(eachMap.get("guid").toString(),commsGuidList);
            commIdsList.add(commsIdList);
            commGuidList.add(commsGuidList);

            // 信号特征数据
            List<String> signaturesIdList = new ArrayList();
            List<String> signaturesGuidList = new ArrayList();

            List<Datafacilitysignatures>  signaturesList = datafacilitysignaturesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datafacilitysignatures datafacilitysignatures : signaturesList) {
                String description = enumDao.selectSignatureData(datafacilitysignatures.getType().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                signaturesIdList.add(datafacilitysignatures.getType().toString() + "-" + name);
                signaturesGuidList.add(datafacilitysignatures.getGuid());
            }
            signaturesIdMap.put("fieldname","DBID");
            signaturesIdMap.put("table","datafacilitysignatures");
            signaturesIdMap.put(eachMap.get("guid").toString(),signaturesIdList);
            signaturesGuidMap.put(eachMap.get("guid").toString(),signaturesGuidList);
            signatureIdsList.add(signaturesIdList);
            signatureGuidList.add(signaturesGuidList);

            // 燃油
            List<String> fuelIdList = new ArrayList();
            List<String> fuelGuidList = new ArrayList();

            List<Datafacilityfuel>  fuelList = datafacilityfuelMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datafacilityfuel datafacilityfuel : fuelList) {
                String description = enumDao.selectFueltype(datafacilityfuel.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                fuelIdList.add(datafacilityfuel.getComponentid().toString() + "-" + name);
                fuelGuidList.add(datafacilityfuel.getComponentguid());
            }
            fuelIdMap.put("fieldname","DBID");
            fuelIdMap.put("table","datafacilityfuel");
            fuelIdMap.put(eachMap.get("guid").toString(),fuelIdList);
            fuelGuidMap.put(eachMap.get("guid").toString(),fuelGuidList);
            fuelsIdsList.add(fuelIdList);
            fuelsGuidList.add(fuelGuidList);

            // 航空保障设施数据
            List<String> facilitiesIdList = new ArrayList();
            List<String> facilitiesGuidList = new ArrayList();

            List<Datafacilityaircraftfacilities>  facilitiesList = datafacilityaircraftfacilitiesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datafacilityaircraftfacilities datafacilityaircraftfacilities : facilitiesList) {
                String description = enumDao.selectEnumaircraftfacilitytype(datafacilityaircraftfacilities.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                facilitiesIdList.add(datafacilityaircraftfacilities.getComponentid().toString() + "-" + name);
                facilitiesGuidList.add(datafacilityaircraftfacilities.getComponentguid());
            }
            facilitiesIdMap.put("fieldname","DBID");
            facilitiesIdMap.put("table","datafacilityaircraftfacilities");
            facilitiesIdMap.put(eachMap.get("guid").toString(),facilitiesIdList);
            facilitiesGuidMap.put(eachMap.get("guid").toString(),facilitiesGuidList);
            facilitieIdsList.add(facilitiesIdList);
            facilitieGuidList.add(facilitiesGuidList);

            // 弹药库
            List<String> magazinesIdList = new ArrayList();
            List<String> magazinesGuidList = new ArrayList();

            List<Datafacilitymagazines>  magazinesList = datafacilitymagazinesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datafacilitymagazines datafacilitymagazines : magazinesList) {
                Datamagazine datamagazine = datamagazineMapper.selectByPrimaryKey(datafacilitymagazines.getComponentguid());
                String name = "";
                if(datamagazine != null && !StringUtils.isEmpty(datamagazine.getName())){
                    name = datamagazine.getName();
                }
                magazinesIdList.add(datafacilitymagazines.getComponentid().toString() + "-" + name);
                magazinesGuidList.add(datafacilitymagazines.getComponentguid());
            }
            magazinesIdMap.put("fieldname","DBID");
            magazinesIdMap.put("table","datamagazine");
            magazinesIdMap.put(eachMap.get("guid").toString(),magazinesIdList);
            magazinesGuidMap.put(eachMap.get("guid").toString(),magazinesGuidList);
            magazineIdsList.add(magazinesIdList);
            magazineGuidList.add(magazinesGuidList);

            // 停靠设施
            List<String> dockingIdList = new ArrayList();
            List<String> dockingGuidList = new ArrayList();

            List<Datafacilitydockingfacilities>  dockingList = datafacilitydockingfacilitiesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datafacilitydockingfacilities datafacilitydockingfacilities : dockingList) {
                String description = enumDao.selectEnumdockingfacilitytype(datafacilitydockingfacilities.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                dockingIdList.add(datafacilitydockingfacilities.getComponentid().toString() + "-" + name);
                dockingGuidList.add(datafacilitydockingfacilities.getComponentguid());
            }
            dockingIdMap.put("fieldname","DBID");
            dockingIdMap.put("table","datafacilitydockingfacilities");
            dockingIdMap.put(eachMap.get("guid").toString(),dockingIdList);
            dockingGuidMap.put(eachMap.get("guid").toString(),dockingGuidList);
            dockingsIdsList.add(dockingIdList);
            dockingsGuidList.add(dockingGuidList);
        }
        //传感器/电子战数据
        sensorsHead.add(sensorsIdMap);
        sensorsHead.add(sensorsGuidMap);
        sensorsHead.add(sensorsComponentNumberMap);
        componentMap.put("sensors",sensorsHead);
        //名称
        componentData(sensorIdsList);
        //guid
        componentData(sensorGuidList);

        //挂架数据
        mountHead.add(mountIdMap);
        mountHead.add(mountGuidMap);
        mountHead.add(mountComponentNumberMap);
        componentMap.put("mount",mountHead);
        //名称
        componentData(mountsIdsList);
        //guid
        componentData(mountsGuidList);

        //通信/数据链数据
        commsHead.add(commsIdMap);
        commsHead.add(commsGuidMap);
        componentMap.put("comms",commsHead);
        //名称
        componentData(commIdsList);
        //guid
        componentData(commGuidList);

        //信号特征数据
        signaturesHead.add(signaturesIdMap);
        signaturesHead.add(signaturesGuidMap);
        componentMap.put("signatures",signaturesHead);
        //名称
        componentData(signatureIdsList);
        //guid
        componentData(signatureGuidList);

        //燃油
        fuelHead.add(fuelIdMap);
        fuelHead.add(fuelGuidMap);
        componentMap.put("fuel",fuelHead);
        //名称
        componentData(fuelsIdsList);
        //guid
        componentData(fuelsGuidList);

        //航空保障设施数据
        facilitiesHead.add(facilitiesIdMap);
        facilitiesHead.add(facilitiesGuidMap);
        componentMap.put("facilities",facilitiesHead);
        //名称
        componentData(facilitieIdsList);
        //guid
        componentData(facilitieGuidList);

        //弹药库
        magazinesHead.add(magazinesIdMap);
        magazinesHead.add(magazinesGuidMap);
        componentMap.put("magazines",magazinesHead);
        //名称
        componentData(magazineIdsList);
        //guid
        componentData(magazineGuidList);

        //停靠设施
        dockingHead.add(dockingIdMap);
        dockingHead.add(dockingGuidMap);
        componentMap.put("docking",dockingHead);
        //名称
        componentData(dockingsIdsList);
        //guid
        componentData(dockingsGuidList);

        componentList.add(componentMap);
        return componentList;
    }
    /**
     * 卫星组件对比数据组装
     *@author 徐佩
     *@date 2021/12/22 15:26
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    private List<Map<String, Object>> dataSatelliteComponent(List<HashMap<String, Object>> mData,List<Map<String, Object>> componentList){
        Map<String,Object> componentMap = new HashMap<>();
        //传感器/电子战数据
        List<Map<String, Object>> sensorsHead = new ArrayList<>();
        Map<String,Object> sensorsIdMap = new HashMap<>();
        Map<String,Object> sensorsComponentNumberMap = new HashMap<>();
        Map<String,Object> sensorsGuidMap = new HashMap<>();
        List<List> sensorIdsList = new ArrayList<>();
        List<List> sensorGuidList = new ArrayList<>();
        //通信/数据链数据
        List<Map<String, Object>> commsHead = new ArrayList<>();
        Map<String,Object> commsIdMap = new HashMap<>();
        Map<String,Object> commsGuidMap = new HashMap<>();
        List<List> commIdsList = new ArrayList<>();
        List<List> commGuidList = new ArrayList<>();
        //信号特征数据
        List<Map<String, Object>> signaturesHead = new ArrayList<>();
        Map<String,Object> signaturesIdMap = new HashMap<>();
        Map<String,Object> signaturesGuidMap = new HashMap<>();
        List<List> signatureIdsList = new ArrayList<>();
        List<List> signatureGuidList = new ArrayList<>();

        for(HashMap<String, Object> eachMap : mData){
            List<String> sensorsIdList = new ArrayList();
            List<String> sensorsGuidList = new ArrayList();
            List<Map<String,Object>> sensorsComponentList = new ArrayList();
            //传感器/电子战数据
            List<Datasatellitesensors> sensorsList = datasatellitesensorsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasatellitesensors datasatellitesensors : sensorsList) {
                Map<String,Object>  sensorsComponentMap = new HashMap<>();
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(datasatellitesensors.getComponentguid());
                String name = "";
                if(datasensor != null && !StringUtils.isEmpty(datasensor.getName())){
                    name = datasensor.getName();
                }
                sensorsIdList.add(datasatellitesensors.getComponentid().toString() + "-" + name);
                sensorsGuidList.add(datasatellitesensors.getComponentguid());
                sensorsComponentMap.put(datasatellitesensors.getComponentid().toString(),datasatellitesensors.getComponentnumber());
                sensorsComponentList.add(sensorsComponentMap);
            }
            sensorsIdMap.put("fieldname","DBID");
            sensorsIdMap.put("table","datasensor");
            sensorsIdMap.put(eachMap.get("guid").toString(),sensorsIdList);
            sensorsGuidMap.put(eachMap.get("guid").toString(),sensorsGuidList);
            sensorsComponentNumberMap.put(eachMap.get("guid").toString(),sensorsComponentList);
            sensorIdsList.add(sensorsIdList);
            sensorGuidList.add(sensorsGuidList);
            // 通信/数据链数据
            List<String> commsIdList = new ArrayList();
            List<String> commsGuidList = new ArrayList();

            List<Datasatellitecomms>  commsList = datasatellitecommsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasatellitecomms datasatellitecomms : commsList) {
                Datacomm datacomm = datacommMapper.selectByPrimaryKey(datasatellitecomms.getComponentguid());
                String name = "";
                if(datacomm != null && !StringUtils.isEmpty(datacomm.getName())){
                    name = datacomm.getName();
                }
                commsIdList.add(datasatellitecomms.getComponentid().toString() + "-" + name);
                commsGuidList.add(datasatellitecomms.getComponentguid());
            }
            commsIdMap.put("fieldname","DBID");
            commsIdMap.put("table","datacomm");
            commsIdMap.put(eachMap.get("guid").toString(),commsIdList);
            commsGuidMap.put(eachMap.get("guid").toString(),commsGuidList);
            commIdsList.add(commsIdList);
            commGuidList.add(commsGuidList);
            // 信号特征数据
            List<String> signaturesIdList = new ArrayList();
            List<String> signaturesGuidList = new ArrayList();

            List<Datasatellitesignatures>  signaturesList = datasatellitesignaturesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Datasatellitesignatures datasatellitesignatures : signaturesList) {
                String description = enumDao.selectSignatureData(datasatellitesignatures.getType().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                signaturesIdList.add(datasatellitesignatures.getType().toString() + "-" + name);
                signaturesGuidList.add(datasatellitesignatures.getGuid());
            }
            signaturesIdMap.put("fieldname","DBID");
            signaturesIdMap.put("table","datasatellitesignatures");
            signaturesIdMap.put(eachMap.get("guid").toString(),signaturesIdList);
            signaturesGuidMap.put(eachMap.get("guid").toString(),signaturesGuidList);
            signatureIdsList.add(signaturesIdList);
            signatureGuidList.add(signaturesGuidList);
        }
        //传感器/电子战数据
        sensorsHead.add(sensorsIdMap);
        sensorsHead.add(sensorsGuidMap);
        sensorsHead.add(sensorsComponentNumberMap);
        componentMap.put("sensors",sensorsHead);
        //名称
        componentData(sensorIdsList);
        //guid
        componentData(sensorGuidList);

        //通信/数据链数据
        commsHead.add(commsIdMap);
        commsHead.add(commsGuidMap);
        componentMap.put("comms",commsHead);
        //名称
        componentData(commIdsList);
        //guid
        componentData(commGuidList);

        //信号特征数据
        signaturesHead.add(signaturesIdMap);
        signaturesHead.add(signaturesGuidMap);
        componentMap.put("signatures",signaturesHead);
        //名称
        componentData(signatureIdsList);
        //guid
        componentData(signatureGuidList);
        componentList.add(componentMap);
        return componentList;
    }

    /**
     * 武器组件对比数据组装
     *@author 徐佩
     *@date 2021/12/22 15:26
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    private List<Map<String, Object>> dataWeaponComponent(List<HashMap<String, Object>> mData,List<Map<String, Object>> componentList){
        Map<String,Object> componentMap = new HashMap<>();
        //传感器/电子战数据
        List<Map<String, Object>> sensorsHead = new ArrayList<>();
        Map<String,Object> sensorsIdMap = new HashMap<>();
        Map<String,Object> sensorsComponentNumberMap = new HashMap<>();
        Map<String,Object> sensorsGuidMap = new HashMap<>();
        List<List> sensorIdsList = new ArrayList<>();
        List<List> sensorGuidList = new ArrayList<>();
        //有效目标
        List<Map<String, Object>> targetsHead = new ArrayList<>();
        Map<String,Object> targetsIdMap = new HashMap<>();
        Map<String,Object> targetsGuidMap = new HashMap<>();
        List<List> targetIdsList = new ArrayList<>();
        List<List> targetGuidList = new ArrayList<>();
        //战斗部数据
        List<Map<String, Object>> warheadsHead = new ArrayList<>();
        Map<String,Object> warheadsIdMap = new HashMap<>();
        Map<String,Object> warheadsGuidMap = new HashMap<>();
        List<List> warheadIdsList = new ArrayList<>();
        List<List> warheadGuidList = new ArrayList<>();
        //通信/数据链数据
        List<Map<String, Object>> commsHead = new ArrayList<>();
        Map<String,Object> commsIdMap = new HashMap<>();
        Map<String,Object> commsGuidMap = new HashMap<>();
        List<List> commIdsList = new ArrayList<>();
        List<List> commGuidList = new ArrayList<>();
        //目标指示器数据
        List<Map<String, Object>> directorsHead = new ArrayList<>();
        Map<String,Object> directorsIdMap = new HashMap<>();
        Map<String,Object> directorsGuidMap = new HashMap<>();
        List<List> directorIdsList = new ArrayList<>();
        List<List> directorGuidList = new ArrayList<>();
        //信号特征数据
        List<Map<String, Object>> signaturesHead = new ArrayList<>();
        Map<String,Object> signaturesIdMap = new HashMap<>();
        Map<String,Object> signaturesGuidMap = new HashMap<>();
        List<List> signatureIdsList = new ArrayList<>();
        List<List> signatureGuidList = new ArrayList<>();
        //属性
        List<Map<String, Object>> codesHead = new ArrayList<>();
        Map<String,Object> codesIdMap = new HashMap<>();
        Map<String,Object> codesGuidMap = new HashMap<>();
        List<List> codeIdsList = new ArrayList<>();
        List<List> codeGuidList = new ArrayList<>();
        //推进系统
        List<Map<String, Object>> propulsionHead = new ArrayList<>();
        Map<String,Object> propulsionIdMap = new HashMap<>();
        Map<String,Object> propulsionGuidMap = new HashMap<>();
        List<List> propulsionsIdsList = new ArrayList<>();
        List<List> propulsionsGuidList = new ArrayList<>();
        //燃油
        List<Map<String, Object>> fuelHead = new ArrayList<>();
        Map<String,Object> fuelIdMap = new HashMap<>();
        Map<String,Object> fuelGuidMap = new HashMap<>();
        List<List> fuelsIdsList = new ArrayList<>();
        List<List> fuelsGuidList = new ArrayList<>();
        // 武器使用规则
        List<Map<String, Object>> weaponWraHead = new ArrayList<>();
        Map<String,Object> weaponWraIdMap = new HashMap<>();
        Map<String,Object> weaponWraGuidMap = new HashMap<>();
        List<List> weaponIdsList = new ArrayList<>();
        List<List> weaponGuidList = new ArrayList<>();
        // 武器杀伤性能数据
        List<Map<String, Object>> damageabilityHead = new ArrayList<>();
        Map<String,Object> damageabilityIdMap = new HashMap<>();
        Map<String,Object> damageabilityGuidMap = new HashMap<>();
        List<List> damageabilitysIdsList = new ArrayList<>();
        List<List> damageabilitysGuidList = new ArrayList<>();

        for(HashMap<String, Object> eachMap : mData){
            List<String> sensorsIdList = new ArrayList();
            List<String> sensorsGuidList = new ArrayList();
            List<Map<String,Object>> sensorsComponentList = new ArrayList();
            //传感器/电子战数据
            List<Dataweaponsensors> sensorsList = dataweaponsensorsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweaponsensors dataweaponsensors : sensorsList) {
                Map<String,Object>  sensorsComponentMap = new HashMap<>();
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(dataweaponsensors.getComponentguid());
                String name = "";
                if(datasensor != null && !StringUtils.isEmpty(datasensor.getName())){
                    name = datasensor.getName();
                }
                sensorsIdList.add(dataweaponsensors.getComponentid().toString() + "-" + name);
                sensorsGuidList.add(dataweaponsensors.getComponentguid());
                sensorsComponentMap.put(dataweaponsensors.getComponentid().toString(),dataweaponsensors.getComponentnumber());
                sensorsComponentList.add(sensorsComponentMap);
            }
            sensorsIdMap.put("fieldname","DBID");
            sensorsIdMap.put("table","datasensor");
            sensorsIdMap.put(eachMap.get("guid").toString(),sensorsIdList);
            sensorsGuidMap.put(eachMap.get("guid").toString(),sensorsGuidList);
            sensorsComponentNumberMap.put(eachMap.get("guid").toString(),sensorsComponentList);
            sensorIdsList.add(sensorsIdList);
            sensorGuidList.add(sensorsGuidList);

            //有效目标
            List<String> targetsIdList = new ArrayList();
            List<String> targetsGuidList = new ArrayList();
            List<Dataweapontargets> targetsList = dataweapontargetsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweapontargets dataweapontargets : targetsList) {
                String description = enumDao.selectEnumweapontarget(dataweapontargets.getCodeid().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                targetsIdList.add(dataweapontargets.getCodeid().toString() + "-" + name);
                targetsGuidList.add(dataweapontargets.getGuid());
            }
            targetsIdMap.put("fieldname","DBID");
            targetsIdMap.put("table","dataweapontargets");
            targetsIdMap.put(eachMap.get("guid").toString(),targetsIdList);
            targetsGuidMap.put(eachMap.get("guid").toString(),targetsGuidList);
            targetIdsList.add(targetsIdList);
            targetGuidList.add(targetsGuidList);

            // 战斗部
            List<String> warheadsIdList = new ArrayList();
            List<String> warheadsGuidList = new ArrayList();
            List<Dataweaponwarheads>  warheadsList = dataweaponwarheadsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweaponwarheads dataweaponwarheads : warheadsList) {
                Datawarhead datawarhead = datawarheadMapper.selectByPrimaryKey(dataweaponwarheads.getComponentguid());
                String name = "";
                if(datawarhead != null && !StringUtils.isEmpty(datawarhead.getName())){
                    name = datawarhead.getName();
                }
                warheadsIdList.add(dataweaponwarheads.getComponentid().toString() + "-" + name);
                warheadsGuidList.add(dataweaponwarheads.getComponentguid());
            }
            warheadsIdMap.put("fieldname","DBID");
            warheadsIdMap.put("table","datawarhead");
            warheadsIdMap.put(eachMap.get("guid").toString(),warheadsIdList);
            warheadsGuidMap.put(eachMap.get("guid").toString(),warheadsGuidList);
            warheadIdsList.add(warheadsIdList);
            warheadGuidList.add(warheadsGuidList);

            // 通信/数据链数据
            List<String> commsIdList = new ArrayList();
            List<String> commsGuidList = new ArrayList();
            List<Dataweaponcomms>  commsList = dataweaponcommsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweaponcomms dataweaponcomms : commsList) {
                Datacomm datacomm = datacommMapper.selectByPrimaryKey(dataweaponcomms.getComponentguid());
                String name = "";
                if(datacomm != null && !StringUtils.isEmpty(datacomm.getName())){
                    name = datacomm.getName();
                }
                commsIdList.add(dataweaponcomms.getComponentid().toString() + "-" + name);
                commsGuidList.add(dataweaponcomms.getComponentguid());
            }
            commsIdMap.put("fieldname","DBID");
            commsIdMap.put("table","datacomm");
            commsIdMap.put(eachMap.get("guid").toString(),commsIdList);
            commsGuidMap.put(eachMap.get("guid").toString(),commsGuidList);
            commIdsList.add(commsIdList);
            commGuidList.add(commsGuidList);

            //目标指示器数据
            List<String> directorsIdList = new ArrayList();
            List<String> directorsGuidList = new ArrayList();
            List<Dataweapondirectors>  directorsList = dataweapondirectorsMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweapondirectors dataweapondirectors : directorsList) {
                Datasensor datasensor = datasensorMapper.selectByPrimaryKey(dataweapondirectors.getComponentguid());
                String name = "";
                if(datasensor != null && !StringUtils.isEmpty(datasensor.getName())){
                    name = datasensor.getName();
                }
                directorsIdList.add(dataweapondirectors.getComponentid().toString() + "-" + name);
                directorsGuidList.add(dataweapondirectors.getComponentguid());
            }
            directorsIdMap.put("fieldname","DBID");
            directorsIdMap.put("table","dataweapondirectors");
            directorsIdMap.put(eachMap.get("guid").toString(),directorsIdList);
            directorsGuidMap.put(eachMap.get("guid").toString(),directorsGuidList);
            directorIdsList.add(directorsIdList);
            directorGuidList.add(directorsGuidList);

            // 信号特征数据
            List<String> signaturesIdList = new ArrayList();
            List<String> signaturesGuidList = new ArrayList();

            List<Dataweaponsignatures>  signaturesList = dataweaponsignaturesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweaponsignatures dataweaponsignatures : signaturesList) {
                String description = enumDao.selectSignatureData(dataweaponsignatures.getType().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                signaturesIdList.add(dataweaponsignatures.getType().toString() + "-" + name);
                signaturesGuidList.add(dataweaponsignatures.getGuid());
            }
            signaturesIdMap.put("fieldname","DBID");
            signaturesIdMap.put("table","dataweaponsignatures");
            signaturesIdMap.put(eachMap.get("guid").toString(),signaturesIdList);
            signaturesGuidMap.put(eachMap.get("guid").toString(),signaturesGuidList);
            signatureIdsList.add(signaturesIdList);
            signatureGuidList.add(signaturesGuidList);

            // 属性
            List<String> codesIdList = new ArrayList();
            List<String> codesGuidList = new ArrayList();

            List<Dataweaponcodes>  codesList = dataweaponcodesMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweaponcodes dataweaponcodes : codesList) {
                String description = enumDao.selectEnumweaponcode(dataweaponcodes.getCodeid().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                codesIdList.add(dataweaponcodes.getCodeid().toString() + "-" + name);
                codesGuidList.add(dataweaponcodes.getGuid());
            }
            codesIdMap.put("fieldname","DBID");
            codesIdMap.put("table","dataweaponcodes");
            codesIdMap.put(eachMap.get("guid").toString(),codesIdList);
            codesGuidMap.put(eachMap.get("guid").toString(),codesGuidList);
            codeIdsList.add(codesIdList);
            codeGuidList.add(codesGuidList);

            // 推进系统数据
            List<String> propulsionIdList = new ArrayList();
            List<String> propulsionGuidList = new ArrayList();
            List<Dataweaponpropulsion>  propulsionList = dataweaponpropulsionMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweaponpropulsion dataweaponpropulsion : propulsionList) {
                Datapropulsion datapropulsion = datapropulsionMapper.selectByPrimaryKey(dataweaponpropulsion.getComponentguid().toString());
                String name = "";
                if(datapropulsion !=null && !StringUtils.isEmpty(datapropulsion.getName())){
                    name = datapropulsion.getName();
                }
                propulsionIdList.add(dataweaponpropulsion.getComponentid().toString() + "-" + name);
                propulsionGuidList.add(dataweaponpropulsion.getComponentguid());
            }
            propulsionIdMap.put("fieldname","DBID");
            propulsionIdMap.put("table","datapropulsion");
            propulsionIdMap.put(eachMap.get("guid").toString(),propulsionIdList);
            propulsionGuidMap.put(eachMap.get("guid").toString(),propulsionGuidList);
            propulsionsIdsList.add(propulsionIdList);
            propulsionsGuidList.add(propulsionGuidList);

            // 燃油
            List<String> fuelIdList = new ArrayList();
            List<String> fuelGuidList = new ArrayList();
            List<Dataweaponfuel>  fuelList = dataweaponfuelMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweaponfuel dataweaponfuel : fuelList) {
                String description = enumDao.selectFueltype(dataweaponfuel.getComponentguid());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                fuelIdList.add(dataweaponfuel.getComponentid().toString() + "-" + name);
                fuelGuidList.add(dataweaponfuel.getComponentguid());
            }
            fuelIdMap.put("fieldname","DBID");
            fuelIdMap.put("table","dataweaponfuel");
            fuelIdMap.put(eachMap.get("guid").toString(),fuelIdList);
            fuelGuidMap.put(eachMap.get("guid").toString(),fuelGuidList);
            fuelsIdsList.add(fuelIdList);
            fuelsGuidList.add(fuelGuidList);

            // 武器使用规则
            List<String> weaponWraIdList = new ArrayList();
            List<String> weaponWraGuidList = new ArrayList();
            List<Dataweaponwra>  weaponWraList = dataweaponwraMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweaponwra dataweaponwra : weaponWraList) {
                String description = enumDao.selectEnumweaponwra(dataweaponwra.getCodeid().toString());
                String name = "";
                if(!StringUtils.isEmpty(description)){
                    name = description;
                }
                weaponWraIdList.add(dataweaponwra.getCodeid().toString() + "-" + name);
                weaponWraGuidList.add(dataweaponwra.getGuid());
            }
            weaponWraIdMap.put("fieldname","DBID");
            weaponWraIdMap.put("table","dataweaponwra");
            weaponWraIdMap.put(eachMap.get("guid").toString(),weaponWraIdList);
            weaponWraGuidMap.put(eachMap.get("guid").toString(),weaponWraGuidList);
            weaponIdsList.add(weaponWraIdList);
            weaponGuidList.add(weaponWraGuidList);

            // 武器杀伤性能数据
            List<String> damageabilityIdList = new ArrayList();
            List<String> damageabilityGuidList = new ArrayList();
            List<Dataweapondamageability>  damageabilityList = dataweapondamageabilityMapper.selectByPrimaryKey(eachMap.get("guid").toString());
            for (Dataweapondamageability dataweapondamageability : damageabilityList) {
                String RCS = enumDao.selectEnumrcs(dataweapondamageability.getRcs().toString());
                String name = "";
                if(!StringUtils.isEmpty(RCS)){
                    name = RCS;
                }
                damageabilityIdList.add(dataweapondamageability.getId().toString() + "-" + name);
                damageabilityGuidList.add(dataweapondamageability.getGuid());
            }
            damageabilityIdMap.put("fieldname","DBID");
            damageabilityIdMap.put("table","dataweapondamageability");
            damageabilityIdMap.put(eachMap.get("guid").toString(),damageabilityIdList);
            damageabilityGuidMap.put(eachMap.get("guid").toString(),damageabilityGuidList);
            damageabilitysIdsList.add(damageabilityIdList);
            damageabilitysGuidList.add(damageabilityGuidList);
        }
        //传感器/电子战数据
        sensorsHead.add(sensorsIdMap);
        sensorsHead.add(sensorsGuidMap);
        sensorsHead.add(sensorsComponentNumberMap);
        componentMap.put("sensors",sensorsHead);
        //名称
        componentData(sensorIdsList);
        //guid
        componentData(sensorGuidList);

        //有效目标
        targetsHead.add(targetsIdMap);
        targetsHead.add(targetsGuidMap);
        componentMap.put("targets",targetsHead);
        //名称
        componentData(targetIdsList);
        //guid
        componentData(targetGuidList);

        //通信/数据链数据
        commsHead.add(commsIdMap);
        commsHead.add(commsGuidMap);
        componentMap.put("comms",commsHead);
        //名称
        componentData(warheadIdsList);
        //guid
        componentData(warheadGuidList);

        //目标指示器
        directorsHead.add(directorsIdMap);
        directorsHead.add(directorsGuidMap);
        componentMap.put("directors",directorsHead);
        //名称
        componentData(directorIdsList);
        //guid
        componentData(directorGuidList);

        //信号特征数据
        signaturesHead.add(signaturesIdMap);
        signaturesHead.add(signaturesGuidMap);
        componentMap.put("signatures",signaturesHead);
        //名称
        componentData(signatureIdsList);
        //guid
        componentData(signatureGuidList);

        //属性数据
        codesHead.add(codesIdMap);
        codesHead.add(codesGuidMap);
        componentMap.put("codes",codesHead);
        //名称
        componentData(codeIdsList);
        //guid
        componentData(codeGuidList);

        //推进系统数据
        propulsionHead.add(propulsionIdMap);
        propulsionHead.add(propulsionGuidMap);
        componentMap.put("propulsion",propulsionHead);
        //名称
        componentData(propulsionsIdsList);
        //guid
        componentData(propulsionsGuidList);

        //燃油
        fuelHead.add(fuelIdMap);
        fuelHead.add(fuelGuidMap);
        componentMap.put("fuel",fuelHead);
        //名称
        componentData(fuelsIdsList);
        //guid
        componentData(fuelsGuidList);

        //战斗部数据
        warheadsHead.add(warheadsIdMap);
        warheadsHead.add(warheadsGuidMap);
        componentMap.put("warheads",warheadsHead);
        //名称
        componentData(warheadIdsList);
        //guid
        componentData(warheadGuidList);

        //武器使用规则
        weaponWraHead.add(weaponWraIdMap);
        weaponWraHead.add(weaponWraGuidMap);
        componentMap.put("weaponWra",weaponWraHead);
        //名称
        componentData(weaponIdsList);
        //guid
        componentData(weaponGuidList);

        //武器杀伤性能数据
        damageabilityHead.add(damageabilityIdMap);
        damageabilityHead.add(damageabilityGuidMap);
        componentMap.put("damageability",damageabilityHead);
        //名称
        componentData(damageabilitysIdsList);
        //guid
        componentData(damageabilitysGuidList);

        componentList.add(componentMap);
        return componentList;
    }

    /**
      * 数据组装
      *@author xupei
      *@date 2023/6/1 17:53
      *@param
      *@return java.util.List<java.util.List>
    */
    private  void componentData(List lists){
        for (int i = 0; i <lists.size()-1; i++) {
            List list1 = (List) lists.get(i);
            List list2 = (List) lists.get(i+1);
            if(list1.size() > list2.size()){
                assemblyComponentData(list2,list1);
            }else{
               assemblyComponentData(list1,list2);
            }

        }
    }
    /**
      * 组件数据组装
      *@author xupei
      *@date 2023/6/1 17:52
      *@param
      *@return java.util.List
    */
    private void assemblyComponentData(List list1, List list2){
        String[] str1 = null;
        if(list1.size() > list2.size()){
            str1 = new String[list1.size()];
        }else{
            str1 = new String[list2.size()];
        }
        List newList1 = new ArrayList();
        newList1.addAll(list1);
        newList1.removeAll(Collections.singleton(null));
        List newList2 = new ArrayList();
        newList2.addAll(list2);
        newList2.removeAll(Collections.singleton(null));
        List union = (List) CollectionUtils.union(newList1,newList2);
        Collections.sort(union);
        List newList = new ArrayList();
        for (int i = 0; i < union.size(); i++) {
            if(list1.contains(union.get(i)) && list2.contains(union.get(i))){
                int a = list1.indexOf(union.get(i));
                int b = list2.indexOf(union.get(i));
                if(a == b){
                    str1[a] = (String) union.get(i);
                }else{
                    str1[b] = (String) union.get(i);
                }
            }

            if(list1.contains(union.get(i)) && !list2.contains(union.get(i))){
               int num = list1.indexOf(union.get(i));
               str1[num] = (String) union.get(i);
            }
        }
        if(list1.size() > list2.size()){
            list2.clear();
            list2.addAll(Arrays.asList(str1));
        }else{
            list1.clear();
            list1.addAll(Arrays.asList(str1));
        }
    }
}