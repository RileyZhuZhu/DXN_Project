package com.hsfw.pmbasicdata.service.impl;

import com.hsfw.dbmodule.aop.SqlAnnotation;
import com.hsfw.dbmodule.dao.base.*;
import com.hsfw.dbmodule.dao.base.component.*;
import com.hsfw.dbmodule.dao.base.entity.DataweaponMapper;
import com.hsfw.dbmodule.dao.base.linetable.comm.DatacommcapabilitiesMapper;
import com.hsfw.dbmodule.dao.base.linetable.comm.DatacommextendattributeMapper;
import com.hsfw.dbmodule.dao.base.linetable.propulsion.DatapropulsionperformanceMapper;
import com.hsfw.dbmodule.dao.base.linetable.sensor.DataradarradiateopmodefeatureMapper;
import com.hsfw.dbmodule.dao.base.linetable.sensor.DatasensordetectabilityMapper;
import com.hsfw.dbmodule.dao.base.linetable.sensor.DatasensorelectronicreconnaissancerabilityMapper;
import com.hsfw.dbmodule.dao.base.linetable.sensor.DatasensorgroupMapper;
import com.hsfw.dbmodule.entity.base.*;
import com.hsfw.dbmodule.entity.base.component.Dataweaponrecord;
import com.hsfw.dbmodule.entity.base.entitymodel.Dataweapon;
import com.hsfw.dbmodule.utils.Convert;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.ImportDataService;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang3.StringUtils;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.ObjectUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ImportDataServiceImpl implements ImportDataService {

    @Autowired
    DeleteBasicDataDao deleteBasicDataDao;
    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    InsertBasicDataDao insertBasicDataDao;
    @Autowired
    UpdateBasicDataDao updateBasicDataDao;
    @Autowired
    ImportDao importDao;
    @Autowired
    private DataweaponMapper dataweaponMapper;
    @Autowired
    private DataweaponrecordMapper dataweaponrecordMapper;

    /*组件*/
    @Autowired
    private DatasensorMapper datasensorMapper;
    @Autowired
    private DatamountMapper datamountMapper;
    @Autowired
    private DataloadoutMapper dataloadoutMapper;
    @Autowired
    private DatacommMapper datacommMapper;
    @Autowired
    private DatapropulsionMapper datapropulsionMapper;
    @Autowired
    private DatafuelMapper datafuelMapper;
    @Autowired
    private DataaircraftfacilityMapper dataaircraftfacilityMapper;
    @Autowired
    private DatamagazineMapper datamagazineMapper;
    @Autowired
    private DatadockingfacilityMapper datadockingfacilityMapper;
    @Autowired
    private DatawarheadMapper datawarheadMapper;
    @Autowired
    private DatasensordetectabilityMapper datasensordetectabilityMapper;
    @Autowired
    private DataradarradiateopmodefeatureMapper dataradarradiateopmodefeatureMapper;
    @Autowired
    private DatacommcapabilitiesMapper datacommcapabilitiesMapper;
    @Autowired
    private DatacommextendattributeMapper datacommextendattributeMapper;
    @Autowired
    private DatapropulsionperformanceMapper datapropulsionperformanceMapper;
    @Autowired
    private DatasensorelectronicreconnaissancerabilityMapper datasensorelectronicreconnaissancerabilityMapper;
    @Autowired
    private DatasensorgroupMapper datasensorgroupMapper;
    @Autowired
    JWTUtil jwtUtil;

    static final String DATAAIRCRAFT = "dataaircraft";
    static final String DATASUBMARINE = "datasubmarine";
    static final String DATASHIP = "dataship";
    static final String DATAFACILITY = "datafacility";
    static final String DATASATELLITE = "datasatellite";
    static final String DATAWEAPON = "dataweapon";
    static final String DATAWEAPONRECORD = "dataweaponrecord";

    /*2020/03/06 邓康欣 用于存组件的DBID，避免重复插入*/
    HashMap<String, String> sensorMap = new HashMap();
    HashMap<String, String> mountMap = new HashMap();
    HashMap<String, String> loadoutMap = new HashMap();
    HashMap<String, String> commMap = new HashMap();
    HashMap<String, String> propulsionMap = new HashMap();
    HashMap<String, String> fuelMap = new HashMap();
    HashMap<String, String> warheadMap = new HashMap();
    HashMap<String, String> aircraftfacilityMap = new HashMap();
    HashMap<String, String> magazineMap = new HashMap();
    HashMap<String, String> dockingfacilityMap = new HashMap();
    HashMap<String, String> weaponrecordMap = new HashMap();
    HashMap<String, String> weaponMap = new HashMap();
    HashMap<String, String> aircraftMap = new HashMap();
    HashMap<String, String> facilityMap = new HashMap();
    HashMap<String, String> shipMap = new HashMap();
    HashMap<String, String> submarineMap = new HashMap();
    HashMap<String, String> satelliteMap = new HashMap();

    private static double processTime = 0;

    private String valueRegex = ",(?=([^\\']*\\'[^\\']*\\')*[^\\']*$)";

    String sensors = "sensors";
    String comms = "comms";
    String mounts = "mounts";
    String loadouts = "loadouts";
    String signatures = "signatures";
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
    String loadoutmissionprofile = "loadoutmissionprofile";
    String DATASENSORCAPABILITIES = "datasensorcapabilities";
    /**
     * @param cover       是否覆盖
     * @param uploadFiles 上传的文件
     * @return 是否导入成功
     * @date 20201120
     * @author 邓康欣
     * @description 解析前台上传的xml文件
     */
    /*解析前台上传的xml文件*/
//    @Transactional(isolation = Isolation.READ_COMMITTED, rollbackFor = Exception.class)
    public Boolean processEquipmentXmlFile(Boolean cover, MultipartFile[] uploadFiles) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        // 清空导入数据
        this.sensorMap.clear();
        this.mountMap.clear();
        this.loadoutMap.clear();
        this.commMap.clear();
        this.propulsionMap.clear();
        this.fuelMap.clear();
        this.warheadMap.clear();
        this.aircraftfacilityMap.clear();
        this.magazineMap.clear();
        this.dockingfacilityMap.clear();
        this.weaponrecordMap.clear();
        this.weaponMap.clear();
        this.aircraftMap.clear();
        this.facilityMap.clear();
        this.shipMap.clear();
        this.submarineMap.clear();
        this.satelliteMap.clear();

        try {
            for (int i = 0; i < uploadFiles.length; i++) {
                InputStream inputStream = uploadFiles[i].getInputStream();  //获得文件流//
                // 加载document对象
                SAXReader reader = new SAXReader();
                Document document = reader.read(inputStream);
                Element root = document.getRootElement();

                List<Element> allNode = new ArrayList<>();
                //飞机
                List<Element> aircraft = root.elements("aircraft");
                allNode.addAll(aircraft);
                //水面舰艇
                List<Element> ship = root.elements("ship");
                allNode.addAll(ship);
                //潜艇
                List<Element> submarine = root.elements("submarine");
                allNode.addAll(submarine);
                //地面兵力与设施
                List<Element> facility = root.elements("facility");
                allNode.addAll(facility);
                //卫星
                List<Element> satellite = root.elements("satellite");
                allNode.addAll(satellite);
                //武器
                List<Element> weapon = root.elements("weapon");
                allNode.addAll(weapon);
                // 导入数据
                if (cover) {
                    // 覆盖的情况
                    for (int j = 0; j < allNode.size(); j++) {
                        Element eachElement = allNode.get(j);
                        //管理员导入
                        if("admin".equals(userId)){
                            // 删除实体及实体和组件的中间关系数据
//                            deleteExistEntity(eachElement.getName(), eachElement.attributeValue("GUID"));
                            // 删除组件及它和其他组件的关联关系
//                            deleteComponent(eachElement.element("component"));
//                            directInsert(eachElement.getName(), eachElement);
                            dataManageImportData(eachElement.getName(), eachElement,userId);
                        }else{
                            //普通用户导入
                            generalImportData(eachElement.getName(), eachElement,userId);
                        }
                        processTime = ((double) i * allNode.size() + (j + 1)) / (allNode.size() * uploadFiles.length) * 100;
                    }
                } else {
                    // 重复就新增的情况
                    for (int j = 0; j < allNode.size(); j++) {
                        judgeInsert(allNode.get(j).getName(), allNode.get(j),userId);
                        processTime = ((double) i * allNode.size() + (j + 1)) / (allNode.size() * uploadFiles.length) * 100;
                    }
                }
            }
        } catch (Exception e) {
            //手动回滚
//            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            e.printStackTrace();
            return false;
        }
        return true;
    }

    /**
     * @param componentElement 名称为component的Element节点
     * @date 20201120
     * @author 邓康欣
     * @description 调用具体删除逻辑，删除需要做删除的所有组件（都含有独立GUID）
     */
    private void deleteComponent(Element componentElement,String userId) throws Exception {
        deleteEachComponent(componentElement, datasensorMapper, "sensor",userId);
        deleteEachComponent(componentElement, datamountMapper, "mount",userId);
        deleteEachComponent(componentElement, dataloadoutMapper, "loadout",userId);
        deleteEachComponent(componentElement, datacommMapper, "comm",userId);
        deleteEachComponent(componentElement, datapropulsionMapper, "propulsion",userId);
        deleteEachComponent(componentElement, datafuelMapper, "fuel",userId);
        deleteEachComponent(componentElement, datawarheadMapper, "warhead",userId);
        deleteEachComponent(componentElement, dataaircraftfacilityMapper, "aircraftfacility",userId);
        deleteEachComponent(componentElement, datamagazineMapper, "magazine",userId);
        deleteEachComponent(componentElement, datadockingfacilityMapper, "dockingfacility",userId);
        deleteEachComponent(componentElement, datasensorMapper, "director",userId);
        deleteEachComponent(componentElement, dataweaponrecordMapper, "weaponrecord",userId);
        deleteEachComponent(componentElement, dataweaponrecordMapper, "magazineweapon",userId);
        deleteEachComponent(componentElement, datasensorMapper, "sensorgroup",userId);
    }

    /**
     * @param componentElement 名称为component的Element节点
     * @date 20201120
     * @author 邓康欣
     * @description 具体的删除组件逻辑
     */
    private <T> void deleteEachComponent(Element componentElement, T mapper, String componentName,String userId) throws Exception {
        // 根据名称获取节点对象，如 sensors
        Element eachComponentElements = componentElement.element(componentName + "s");
        if (eachComponentElements != null) {
            // 含该组件的情况
            // 根据名称获取节点对象，如 sensor(没有s)
            List<Element> componentElementList = eachComponentElements.elements(componentName);
            for (Element eachElement : componentElementList) {
                // 组件的GUID
                String componentGuid = eachElement.attribute("GUID").getValue();
                // 无论哪种情况，都需要判断删除组件的组件及以下
                Element cC = eachElement.element("component");
                if (null != cC && cC.hasContent()) {
                    // 存在组件的组件，只处理有独立GUID的组件、而不是枚举
                    if (null != cC.element("weaponrecords")) {
                        List<Element> oneTypeCC = cC.element("weaponrecords").elements("weaponrecord");
                        for (Element eachType : oneTypeCC) {
                            deleteWeaponRecordComponentData(eachType,userId);
                        }
                    }
                    if (null != cC.element("magazineweapons")) {
                        List<Element> oneTypeCC = cC.element("magazineweapons").elements("magazineweapon");
                        for (Element eachType : oneTypeCC) {
                            deleteWeaponRecordComponentData(eachType,userId);
                        }
                    }
                    Element sensorElement = cC.element("sensors"), directorElement = cC.element("directors"),
                            groupElement = cC.element("sensorgroups");
                    if (null != sensorElement || null != directorElement || null != groupElement) {
                        List<Element> oneTypeCC = new ArrayList<>();
                        if (null != sensorElement) {
                            oneTypeCC.addAll(sensorElement.elements("sensor"));
                        }
                        if (null != directorElement) {
                            oneTypeCC.addAll(directorElement.elements("director"));
                        }
                        if (null != groupElement) {
                            oneTypeCC.addAll(groupElement.elements("sensorgroup"));
                        }
                        for (Element eachType : oneTypeCC) {
                            ArrayList list = new ArrayList();
                            // 传感器需要删除真实传感器数据
                            Element realSensorElement = eachType.element("realSensor");
                            if (null != realSensorElement) {
                                list.add(realSensorElement.attribute("GUID").getValue());
                            }
                            String typeID = eachType.attribute("GUID").getValue();
                            list.add(typeID);
                            datasensorMapper.deleteByListId(list);

                            deleteComponent(eachType.element("component"),userId);
                        }
                    }
                    if (null != cC.element("comms")) {
                        List<Element> oneTypeCC = cC.element("comms").elements("comm");
                        for (Element eachType : oneTypeCC) {
                            String typeID = eachType.attribute("GUID").getValue();
                            datacommMapper.deleteByListId(new ArrayList<String>() {{
                                this.add(typeID);
                            }});
                            deleteComponent(eachType.element("component"),userId);
                        }
                    }
                }
                // 后删除组件
                Method method = mapper.getClass().getMethod("selectByPrimaryKey", String.class);
                Object obj = method.invoke(mapper, componentGuid);
                if (null != obj) {
                    // 存在，需要删除组件
                    if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                        deleteWeaponRecordComponentData(eachElement,userId);
                    } else {
                        if (componentName.equalsIgnoreCase("sensor")
                                || componentName.equalsIgnoreCase("director") || componentName.equalsIgnoreCase("sensorgroup")) {
                            // 传感器需要删除真实传感器数据
                            Element realSensorElement = eachElement.element("realSensor");
                            if (null != realSensorElement) {
                                ArrayList list = new ArrayList();
                                list.add(realSensorElement.attribute("GUID").getValue());
                                datasensorMapper.deleteByListId(list);
                            }
                        } else if (componentName.equalsIgnoreCase("warhead")) {
                            // 战斗部需要删除真实武器数据
                            Element realWeaponElement = eachElement.element("realWeapon");
                            if (null != realWeaponElement) {

                                deleteBasicDataDao.deleteWeaponAssociatedDataByGuid(new ArrayList<String>() {{
                                    this.add(realWeaponElement.attribute("GUID").getValue());
                                }},userId);
//                                  dataweaponService.deleteByPrimaryKey(realWeaponElement.attribute("GUID").getValue());
                            }
                        }
                        // 其他情况都可以统一处理
                        Method deleteMethod = mapper.getClass().getMethod("deleteByListId", List.class);
                        List list = new ArrayList();
                        list.add(componentGuid);
                        deleteMethod.invoke(mapper, list);
                    }
                }
            }
        }
    }


    private void deleteWeaponRecordComponentData(Element eachElement,String userId) throws Exception {
        // 取weaponrecord的DBID
        String typeID = eachElement.attribute("GUID").getValue();
        // 删除武器及组件
        String weaponGuid = eachElement.attribute("weaponGUID").getValue();
        Dataweapon weapon = dataweaponMapper.selectByPrimaryKey(weaponGuid);
        if (null != weapon) {
            deleteExistEntity("weapon", weaponGuid,userId);
            deleteComponent(eachElement.element("component"),userId);
            // 武器不存在了，删除武器记录
            dataweaponrecordMapper.deleteByListId(new ArrayList<String>() {{
                this.add(typeID);
            }});
        }
        // 武器是否存在都需要删除组件
        deleteComponent(eachElement.element("component"),userId);

        // 删除武器记录

        Dataweaponrecord dw = dataweaponrecordMapper.selectByPrimaryKey(typeID);
        if (null != dw) {
            // 重复的情况
            dataweaponrecordMapper.deleteByListId(new ArrayList<String>() {{
                this.add(typeID);
            }});
        }
    }

    /**
     * @param entityType 实体类别
     * @param GUID       实体GUID
     * @date 20201120
     * @author 邓康欣
     * @description 删除数据库中已存在的实体及 实体与组件的关联信息
     */
    private void deleteExistEntity(String entityType, String GUID,String userId) {
        List<String> lista= Convert.toListStrArray(GUID);
        if (entityType.equals("aircraft")) {
            deleteBasicDataDao.deleteImgByGuid("aircraftimage", GUID,userId);
            deleteBasicDataDao.deleteAircraftAssociatedDataByGuid(lista,userId);
        } else if (entityType.equals("submarine")) {
            deleteBasicDataDao.deleteImgByGuid("submarineimage", GUID,userId);
            deleteBasicDataDao.deleteSubmarineAssociatedDataByGuid(lista,userId);
        } else if (entityType.equals("ship")) {
            deleteBasicDataDao.deleteImgByGuid("shipimage", GUID,userId);
            deleteBasicDataDao.deleteShipAssociatedDataByGuid(lista,userId);
        } else if (entityType.equals("facility")) {
            deleteBasicDataDao.deleteImgByGuid("facilityimage", GUID,userId);
            deleteBasicDataDao.deleteFacilityAssociatedDataByGuid(lista,userId);
        } else if (entityType.equals("satellite")) {
            deleteBasicDataDao.deleteImgByGuid("satelliteimage", GUID,userId);
            deleteBasicDataDao.deleteSatelliteAssociatedDataByGuid(lista,userId);
        } else if (entityType.equals("weapon")) {
            deleteBasicDataDao.deleteImgByGuid("weaponimage", GUID,userId);
            deleteBasicDataDao.deleteWeaponAssociatedDataByGuid(lista,userId);
            deleteBasicDataDao.deleteExtendAttributeById(GUID,userId);
        }

    }


    /**
     * @param type 表名
     * @param dbid id编号
     * @return guid
     * @author 邓康欣
     * @date 20200903
     * @description 根据表名生成特定规则的guid
     */
    public String generateGuid(String type, Integer dbid) {
        String entityGuid = null;
        if ("sensor".equalsIgnoreCase(type) || "director".equalsIgnoreCase(type) || "sensorgroup".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datasensor-", dbid, 14);
        } else if ("comm".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datacomm-", dbid, 16);
        } else if ("propulsion".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datapropulsion-", dbid, 10);
        } else if ("warhead".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datawarhead-", dbid, 13);
        } else if ("magazine".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datamagazine-", dbid, 12);
        } else if ("loadout".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-dataloadout-", dbid, 13);
        } else if ("mount".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datamount-", dbid, 15);
        } else if ("aircraft".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-dataaircraft-", dbid, 12);
        } else if ("ship".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-dataship-", dbid, 16);
        } else if ("submarine".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datasubmarine-", dbid, 11);
        } else if ("facility".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datafacility-", dbid, 12);
        } else if ("satellite".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datasatellite-", dbid, 11);
        } else if ("weapon".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-dataweapon-", dbid, 14);
        } else if ("weaponrecord".equalsIgnoreCase(type) || "magazineweapon".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-dataweaponrecord-", dbid, 11);
        } else if ("fuel".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datafuel-", dbid, 16);
        } else if ("aircraftfacility".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-dataairfacility-", dbid, 11);
        } else if ("dockingfacility".equalsIgnoreCase(type)) {
            entityGuid = this.LPADForJava("hsfw-datadockingfacility-", dbid, 11);
        }

        return entityGuid;
    }

    /**
     * @param prefix 前缀
     * @param DBID   编号
     * @param num    位数
     * @return guid
     * @author 邓康欣
     * @date 20200903
     * @description 根据下面几个参数生成特定规则的guid
     */
    public static String LPADForJava(String prefix, Integer DBID, int num) {
        String dbidStr = DBID.toString();
        int dbidLength = dbidStr.length();
        if (dbidLength >= num) {
            return prefix + dbidStr.substring(0, num);
        } else {
            String returnStr = "";
            int gapLength = num - dbidLength;
            for (int i = 0; i < gapLength; i++) {
                returnStr += "0";
            }
            return prefix + returnStr + dbidStr;
        }
    }

    /**
     * @param entityType    实体类型
     * @param entityElement 实体Element
     * @author 邓康欣
     * @date 20200903
     * @description 判断是否有重复之后，插入实体数据及关联数据
     */
    private void judgeInsert(String entityType, Element entityElement,String userId) throws Exception {
        if (entityType.equals("aircraft")) {
            this.generateNewEntityData("aircraft", DATAAIRCRAFT, entityElement,userId);
        } else if (entityType.equals("submarine")) {
            this.generateNewEntityData("submarine", DATASUBMARINE, entityElement,userId);
        } else if (entityType.equals("ship")) {
            this.generateNewEntityData("ship", DATASHIP, entityElement,userId);
        } else if (entityType.equals("facility")) {
            this.generateNewEntityData("facility", DATAFACILITY, entityElement,userId);
        } else if (entityType.equals("satellite")) {
            this.generateNewEntityData("satellite", DATASATELLITE, entityElement,userId);
        } else if (entityType.equals("weapon")) {
            this.generateNewEntityData("weapon", DATAWEAPON, entityElement,userId);
        }
    }

    /**
     * @param tableName     表名
     * @param entityElement 实体Element
     * @param mapper        实体mapper
     * @return 新实体数据的guid、id
     * @author 邓康欣
     * @date 20200903
     * @description 判断是否有重复之后，插入实体数据及关联数据
     */
    private HashMap<String, Object> generateNewEntityData(String componentName, String tableName, Element entityElement, String userId) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        String oldGUID = entityElement.attribute("GUID").getValue();
        Integer oldID = Integer.valueOf(entityElement.attribute("ID").getValue());
        String sqlValue = entityElement.element("overallDataValue").getText();
        String sqlColumn = entityElement.element("overallDataColumn").getText().replaceAll("`","");

        sqlColumn = sqlColumn +",create_user" +",create_date";
        sqlValue = sqlValue +",'" + userId +"','" + sdf.format(date)+"'";
        String newEntityGuid = oldGUID;
        Integer newEntityId = oldID;
        HashMap<String, Object> returnData = new HashMap<>();

        String entityIsInsertValue = judgeComponentIsInsert(componentName, oldGUID);
        if (null != entityIsInsertValue) {
            HashMap<String, String> map = new HashMap<>();
            if (DATAAIRCRAFT.equals(tableName)) {
                map = getBasicDataDao.getAircraftOverallData(entityIsInsertValue,userId);
            } else if (DATASUBMARINE.equals(tableName)) {
                map = getBasicDataDao.getSubmarineOverallData(entityIsInsertValue,userId);
            } else if (DATASHIP.equals(tableName)) {
                map = getBasicDataDao.getShipOverallData(entityIsInsertValue,userId);
            } else if (DATAFACILITY.equals(tableName)) {
                map = getBasicDataDao.getFacilityOverallData(entityIsInsertValue,userId);
            } else if (DATASATELLITE.equals(tableName)) {
                map = getBasicDataDao.getSatelliteOverallData(entityIsInsertValue,userId);
            } else if (DATAWEAPON.equals(tableName)) {
                map = getBasicDataDao.getWeaponOverallData(entityIsInsertValue,userId);
            }
            newEntityId = Integer.valueOf(map.get("id"));
            newEntityGuid = entityIsInsertValue;
        } else {
            HashMap<String, String> map = new HashMap<>();
            if (DATAAIRCRAFT.equals(tableName)) {
                map = getBasicDataDao.getAircraftOverallData(oldGUID,userId);
            } else if (DATASUBMARINE.equals(tableName)) {
                map = getBasicDataDao.getSubmarineOverallData(oldGUID,userId);
            } else if (DATASHIP.equals(tableName)) {
                map = getBasicDataDao.getShipOverallData(oldGUID,userId);
            } else if (DATAFACILITY.equals(tableName)) {
                map = getBasicDataDao.getFacilityOverallData(oldGUID,userId);
            } else if (DATASATELLITE.equals(tableName)) {
                map = getBasicDataDao.getSatelliteOverallData(oldGUID,userId);
            } else if (DATAWEAPON.equals(tableName)) {
                map = getBasicDataDao.getWeaponOverallData(oldGUID,userId);
            }
            String isAoutIncrement = importDao.selectIsAoutIncrement(tableName.toUpperCase());
            if (ObjectUtils.isEmpty(map)) {
                // 不重复,直接插入
                importDao.directInsert(tableName.toUpperCase(), sqlColumn.toUpperCase(), sqlValue,isAoutIncrement==null?"":"1");
            } else {
                // 重复,id>2000000,GUID随机生成；id<2000000,根据规则生成
                if (oldID < 2000000) {
                    newEntityId = importDao.selectMiddleNewID(tableName);
                    String type="";
                    if (DATAAIRCRAFT.equals(tableName)) {
                        type="aircraft";
                    } else if (DATASUBMARINE.equals(tableName)) {
                        type="submarine";
                    } else if (DATASHIP.equals(tableName)) {
                        type="ship";
                    } else if (DATAFACILITY.equals(tableName)) {
                        type="facility";
                    } else if (DATASATELLITE.equals(tableName)) {
                        type="satellite";
                    } else if (DATAWEAPON.equals(tableName)) {
                        type="weapon";
                    }
                    newEntityGuid = this.generateGuid(type, newEntityId);
                } else {
                    newEntityId = importDao.selectNewID(tableName);
                    newEntityGuid = UUID.randomUUID().toString();
                }

                String[] values = sqlValue.split(valueRegex);
                values[0] = String.valueOf(newEntityId);
                values[1] = "'" + newEntityGuid + "'";
                importDao.directInsert(tableName.toUpperCase(), sqlColumn.toUpperCase(), StringUtils.join(values, ","),isAoutIncrement==null?"":"1");
            }
            // 保存新插入的GUID
            saveComponentId(componentName, oldGUID, oldGUID);

            // 插入组件
            Element componentElement = entityElement.element("component");
            if (null != componentElement && componentElement.hasContent()) {
                judgeInsertComponent(componentElement, componentName, newEntityGuid, newEntityId,userId);
//                judgeInsertComponent(componentElement, componentName, oldGUID, oldID);
            }
        }
        returnData.put("newEntityGuid", newEntityGuid);
        returnData.put("newEntityId", newEntityId);

        return returnData;
    }

    /**
     * @param componentName    组件名
     * @param componentElement 组件Element
     * @param RsTable          关系表
     * @param CTable           实体表
     * @param entityGuid       实体guid
     * @param entityId         实体id
     * @author 邓康欣
     * @date 20200903
     * @description 判断是否有重复之后，插入组件数据及关联数据
     */
    private void judgeInsertEachComponent(Element componentElement, String componentName,
                                          String RsTable, String CTable,
                                          String entityGuid, Integer entityId,String userId) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        Element componentsElementList = componentElement.element(componentName + "s");
        if (null != componentsElementList) {
            List<Element> componentElementList = componentsElementList.elements(componentName);
            for (Element eachComponent : componentElementList) {
                // 实体和组件的关系数据
                String relationshipValue = eachComponent.element("relationshipValue").getText();
                String relationshipColumn = eachComponent.element("relationshipColumn").getText().replaceAll("`","");

                relationshipColumn = relationshipColumn +",create_user" +",create_date";
                relationshipValue = relationshipValue +",'" + userId +"','" + sdf.format(date)+"'";

                if (null != CTable) {
                    // mapper不为空，说明组件有总体数据
                    String oldComponentGUID = eachComponent.attribute("GUID").getValue();
                    Integer oldComponentID = Integer.valueOf(eachComponent.attribute("ID").getValue());
                    String newComponentGUID = oldComponentGUID;
                    Integer newComponentID = oldComponentID;

                    String componentIsInsertValue = judgeComponentIsInsert(componentName, oldComponentGUID);
                    if (null != componentIsInsertValue) {
                        // 该组件插入过
                        newComponentGUID = componentIsInsertValue;

                        if ("datasensor".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getSensorOverallData(componentIsInsertValue,"admin").get("id")));
                        } else if ("dataweaponrecord".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getWeaponRecordOverallData(componentIsInsertValue,"admin").get("id")));
                        } else if ("datacomm".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getCommOverallData(componentIsInsertValue,"admin").get("id")));
                        } else if ("datawarhead".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getWarheadOverallData(componentIsInsertValue,"admin").get("id")));
                        } else if ("datapropulsion".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getPropulsionOverallData(componentIsInsertValue,"admin").get("id")));
                        } else if ("datafuel".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getFuelOverallData(componentIsInsertValue,"admin").get("id")));
                        } else if ("dataaircraftfacility".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getAircraftFacilitiesOverallData(componentIsInsertValue,"admin").get("id")));
                        } else if ("datamagazine".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getMagazineOverallData(componentIsInsertValue,"admin").get("id")));
                        } else if ("datamount".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getMountOverallData(componentIsInsertValue,"admin").get("id")));
                        } else if ("datadockingfacility".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getDockingFacilitiesOverallData(componentIsInsertValue,"admin").get("id")));
                        } else if ("dataloadout".equals(CTable)) {
                            newComponentID = Integer.valueOf(String.valueOf(getBasicDataDao.getLoadoutOverallData(componentIsInsertValue,"admin").get("id")));
                        }
                      /*  Method method = mapper.getClass().getMethod("selectByPrimaryKey", String.class);
                        Object result = method.invoke(mapper, componentIsInsertValue);
                        Method getId = result.getClass().getMethod("getId");
                        newComponentID = Integer.valueOf(String.valueOf(getId.invoke(result)));*/
                    } else {
                        // 该组件没有插入过
                        String componentValue = eachComponent.element("overallDataValue").getText();
                        String componentColumn = eachComponent.element("overallDataColumn").getText();
                        componentColumn = componentColumn +",create_user" +",create_date";
                        componentValue = componentValue +",'" + userId +"','" + sdf.format(date)+"'";
                        HashMap<String, String> map = new HashMap<>();
                        if ("datasensor".equals(CTable)) {
                            map = getBasicDataDao.getSensorOverallData(oldComponentGUID,"admin");
                        } else if ("dataweaponrecord".equals(CTable)) {
                            map = getBasicDataDao.getWeaponRecordOverallData(oldComponentGUID,"admin");
                        } else if ("datacomm".equals(CTable)) {
                            map = getBasicDataDao.getCommOverallData(oldComponentGUID,"admin");
                        } else if ("datawarhead".equals(CTable)) {
                            map = getBasicDataDao.getWarheadOverallData(oldComponentGUID,"admin");
                        } else if ("datapropulsion".equals(CTable)) {
                            map = getBasicDataDao.getPropulsionOverallData(oldComponentGUID,"admin");
                        } else if ("datafuel".equals(CTable)) {
                            map = getBasicDataDao.getFuelOverallData(oldComponentGUID,"admin");
                        } else if ("dataaircraftfacility".equals(CTable)) {
                            map = getBasicDataDao.getAircraftFacilitiesOverallData(oldComponentGUID,"admin");
                        } else if ("datamagazine".equals(CTable)) {
                            map = getBasicDataDao.getMagazineOverallData(oldComponentGUID,"admin");
                        } else if ("datamount".equals(CTable)) {
                            map = getBasicDataDao.getMountOverallData(oldComponentGUID,"admin");
                        } else if ("datadockingfacility".equals(CTable)) {
                            map = getBasicDataDao.getDockingFacilitiesOverallData(oldComponentGUID,"admin");
                        } else if ("dataloadout".equals(CTable)) {
                            map = getBasicDataDao.getLoadoutOverallData(oldComponentGUID,"admin");
                        }
                        // 调用mapper，执行方法，取组件的总体数据
                      /*  Method method = mapper.getClass().getMethod("selectByPrimaryKey", String.class);
                        Object result = method.invoke(mapper, oldComponentGUID);*/
                        if (!ObjectUtils.isEmpty(map)) {
                            // 组件重复
                            if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                                String isAoutIncrement = importDao.selectIsAoutIncrement(CTable.toUpperCase());
                                HashMap<String, Object> newWeaponData = this.judgeInsertWeaponRecordData(eachComponent,userId);
                                // 插入武器记录总体数据
                                if (oldComponentID < 2000000) {
                                    newComponentID = importDao.selectMiddleNewID(DATAWEAPONRECORD.toUpperCase());
                                    newComponentGUID = this.generateGuid("weaponrecord", newComponentID);
                                } else {
                                    newComponentID = importDao.selectNewID(DATAWEAPONRECORD.toUpperCase());
                                    newComponentGUID = UUID.randomUUID().toString();
                                }
                                String[] values = componentValue.split(valueRegex);
                                values[0] = String.valueOf(newComponentID);
                                values[1] = "'" + newComponentGUID + "'";
                                values[2] = String.valueOf(newWeaponData.get("newWeaponID"));
                                values[3] = "'" + newWeaponData.get("newWeaponGUID") + "'";
                                importDao.directInsert(CTable.toUpperCase(), componentColumn.toUpperCase(), StringUtils.join(values, ","),isAoutIncrement==null?"":"1");
                            } else {
                                String isAoutIncrement = importDao.selectIsAoutIncrement(CTable.toUpperCase());
                                // 伪装组件的特殊处理
                                if ("sensor".equalsIgnoreCase(componentName) || "director".equalsIgnoreCase(componentName) || "sensorgroup".equalsIgnoreCase(componentName)) {
                                    // 伪装类型传感器
                                    Element realSensorElement = eachComponent.element("realSensor");
                                    if (null != realSensorElement) {
                                        componentValue = this.judgeInsertRealData(realSensorElement, "sensor", "DATASENSOR", componentColumn, componentValue,userId);
                                    }
                                } else if ("warhead".equalsIgnoreCase(componentName)) {
                                    // 武器类型战斗部
                                    Element realWeaponElement = eachComponent.element("realWeapon");
                                    if (null != realWeaponElement) {
                                        componentValue = this.judgeInsertRealData(realWeaponElement, "weapon", "DATAWEAPON", componentColumn, componentValue,userId);
                                    }
                                }
                                if (oldComponentID < 2000000) {
                                    newComponentID = importDao.selectMiddleNewID(CTable.toUpperCase());
                                    newComponentGUID = this.generateGuid(componentName, newComponentID);
                                } else {
                                    newComponentID = importDao.selectNewID(CTable);
                                    newComponentGUID = UUID.randomUUID().toString();
                                }
                                String[] values = componentValue.split(valueRegex);
                                values[0] = String.valueOf(newComponentID);
                                values[1] = "'"+newComponentGUID+"'";
                                if(componentColumn.contains("type")){
                                    componentColumn = componentColumn.replace("`type`","\"type\"");
                                }
                                if(componentColumn.contains("role")){
                                    componentColumn = componentColumn.replace("`role`","\"role\"");
                                }
                                importDao.directInsert(CTable.toUpperCase(), componentColumn.replace("`","\"").toUpperCase(), StringUtils.join(values, ","),isAoutIncrement==null?"":"1");

                                // 组件的组件
                                Element cC = eachComponent.element("component");
                                if (null != cC && cC.hasContent()) {
                                    // 存在组件的组件，有独立DBID的组件、而不是枚举
                                    judgeInsertComponent(eachComponent.element("component"), componentName, newComponentGUID, newComponentID,userId);
                                }
                            }
//                            Element cC = eachComponent.element("component");
//                            if (null != cC && cC.hasContent()) {
//                                // 存在组件的组件，有独立DBID的组件、而不是枚举
//                                judgeInsertComponent(eachComponent.element("component"), componentName, newComponentGUID, newComponentID);
//                            }
                        } else {
                            String isAoutIncrement = importDao.selectIsAoutIncrement(CTable.toUpperCase());
                            // 不重复，直接插入
                            if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                                // weaponrecord 特殊处理
                                HashMap<String, Object> newWeaponData = this.judgeInsertWeaponRecordData(eachComponent,userId);

                                // 插入weponrecord
                                String[] values = componentValue.split(valueRegex);
                                values[2] = String.valueOf(newWeaponData.get("newWeaponID"));
                                values[3] = "'" + newWeaponData.get("newWeaponGUID") + "'";
                                importDao.directInsert(CTable.toUpperCase(), componentColumn.toUpperCase(), StringUtils.join(values, ","),isAoutIncrement==null?"":"1");
                            } else {
                                // 伪装组件的特殊处理
                                if ("sensor".equalsIgnoreCase(componentName) || "director".equalsIgnoreCase(componentName) || "sensorgroup".equalsIgnoreCase(componentName)) {
                                    // 伪装类型传感器
                                    Element realSensorElement = eachComponent.element("realSensor");
                                    if (null != realSensorElement) {
                                        componentValue = this.judgeInsertRealData(realSensorElement, "sensor", "DATASENSOR", componentColumn, componentValue,userId);
                                    }
                                } else if ("warhead".equalsIgnoreCase(componentName)) {
                                    // 武器类型战斗部
                                    Element realWeaponElement = eachComponent.element("realWeapon");
                                    if (null != realWeaponElement) {
                                        componentValue = this.judgeInsertRealData(realWeaponElement, "weapon", "DATAWEAPON", componentColumn, componentValue,userId);
                                    }
                                }

                                // 插入总体数据
                                importDao.directInsert(CTable.toUpperCase(), componentColumn.toUpperCase(), componentValue,isAoutIncrement==null?"":"1");
                                // 组件的组件
                                Element cC = eachComponent.element("component");
                                if (null != cC && cC.hasContent()) {
                                    // 存在组件的组件，有独立DBID的组件、而不是枚举
                                    judgeInsertComponent(eachComponent.element("component"), componentName, newComponentGUID, newComponentID,userId);
                                }
                            }
                        }
                        // 保存新插入组件GUID，避免重复
                        saveComponentId(componentName, oldComponentGUID, newComponentGUID);
                    }
                    //判断关系是否存在，存在则不插入
                    List<HashMap<String,String>> rsMapList= importDao.selectRsByGuid(RsTable,entityGuid,newComponentGUID);
                    if(rsMapList==null ||rsMapList.size()==0) {
                        // 插入实体和组件的关系
                        String[] values = relationshipValue.split(valueRegex);
                        values[0] = String.valueOf(entityId);
                        values[1] = "'" + entityGuid + "'";
                        if (values.length < 7) {
                            // 比如loadout挂载方案组件, 无componentNumber列
                            values[2] = String.valueOf(newComponentID);
                            values[3] = "'" + newComponentGUID + "'";
                        } else {
                            //  Method serviceMethod = service.getClass().getDeclaredMethod("getOneCanUseComponentNumber", String.class);
                            //   serviceMethod.setAccessible(true);
                            //   Integer componentNumber = (Integer) serviceMethod.invoke(service, entityGuid);
                            Integer componentNumber = getBasicDataDao.getMaxComponentNumber(RsTable.toUpperCase(), entityGuid) + 1;
                            values[2] = String.valueOf(componentNumber);
                            values[3] = String.valueOf(newComponentID);
                            values[4] = "'" + newComponentGUID + "'";
                        }
                        //解决达梦数据库开启自增时，表没有自增字段报错问题 2023-12-16 徐佩
                        String isAoutIncrement = importDao.selectIsAoutIncrement(RsTable.toUpperCase());
                        importDao.directInsert(RsTable.toUpperCase(), relationshipColumn.toUpperCase(), StringUtils.join(values, ","),isAoutIncrement==null?"":"1");
                    }
                } else {
                    // mapper为null,即该组件只有中间表的关系数据，无总体数据（无单独表）
                    String[] values = relationshipValue.split(valueRegex);
                    values[0] = String.valueOf(entityId);
                    values[1] = "'" + entityGuid + "'";
                    try {
                        String isAoutIncrement = importDao.selectIsAoutIncrement(RsTable.toUpperCase());
                        if(RsTable.matches("^\\w*"+signatures+"$")){
                            if(relationshipColumn.contains("top")){
                                relationshipColumn = relationshipColumn.replace("top","\"top\"");
                            }
                        }
                        importDao.directInsert(RsTable.toUpperCase(), relationshipColumn.toUpperCase(), StringUtils.join(values, ","),isAoutIncrement==null?"":"1");
                    }catch (Exception e)
                    {
                        System.out.println("关系存在，不插入");
                    }
                }
            }
        }
    }

    /**
     * @param eachComponent 组件Element
     * @author 邓康欣
     * @date 20200903
     * @description 单独处理，插入武器记录关联的武器数据
     */
    private HashMap<String, Object> judgeInsertWeaponRecordData(Element eachComponent, String userId) throws Exception {
        String oldWeaponGUID = eachComponent.attribute("weaponGUID").getValue();
        Integer oldWeaponID = Integer.valueOf(eachComponent.attribute("weaponID").getValue());
        String weaponIdHasInsert = judgeComponentIsInsert("weapon", oldWeaponGUID);
        Integer newWeaponID = oldWeaponID;
        String newWeaponGUID = oldWeaponGUID;
        if (null != weaponIdHasInsert) {
            // 武器已经插入过了
            newWeaponID = dataweaponMapper.selectByPrimaryKey(weaponIdHasInsert).getId();
            newWeaponGUID = weaponIdHasInsert;
        } else {
            String weaponOverallDataValue = eachComponent.element("weaponOverallDataValue").getText();
            String weaponOverallDataColumn = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date date = new Date();
            weaponOverallDataColumn = weaponOverallDataColumn +",create_user" +",create_date";
            weaponOverallDataValue = weaponOverallDataValue +",'" + userId +"','" + sdf.format(date)+"'";
            Dataweapon dw = dataweaponMapper.selectByPrimaryKey(oldWeaponGUID);
            String isAoutIncrement = importDao.selectIsAoutIncrement("DATAWEAPON");
            if (null != dw) {
                // 武器重复
                if (oldWeaponID < 2000000) {
                    newWeaponID = importDao.selectMiddleNewID(DATAWEAPON);
                    newWeaponGUID = this.generateGuid("weapon", newWeaponID);
                } else {
                    newWeaponID = importDao.selectNewID(DATAWEAPON);
                    newWeaponGUID = UUID.randomUUID().toString();
                }
                String[] values = weaponOverallDataValue.split(valueRegex);
                values[0] = String.valueOf(newWeaponID);
                values[1] = "'" + newWeaponGUID + "'";
                importDao.directInsert("DATAWEAPON", weaponOverallDataColumn.toUpperCase(), StringUtils.join(values, ","),isAoutIncrement==null?"":"1");
            } else {
                importDao.directInsert("DATAWEAPON", weaponOverallDataColumn.toUpperCase(), weaponOverallDataValue,isAoutIncrement==null?"":"1");
            }
            // 保存新插入的武器GUID
            saveComponentId("weapon", oldWeaponGUID, newWeaponGUID);

            // 插入武器的组件
            Element cC = eachComponent.element("component");
            if (null != cC && cC.hasContent()) {
                // 存在组件的组件，有独立DBID的组件、而不是枚举
                judgeInsertComponent(eachComponent.element("component"), "weapon", newWeaponGUID, newWeaponID,userId);
            }
        }

        HashMap<String, Object> returnData = new HashMap<>();
        returnData.put("newWeaponID", newWeaponID);
        returnData.put("newWeaponGUID", newWeaponGUID);

        return returnData;
    }

    /**
     * @param realElement   真实Element节点
     * @param componentName 组件名称
     * @param tableName     表名
     * @param mapper        组件mapper对象
     * @author 邓康欣
     * @date 20201211
     * @description 插入真实数据，比如真实传感器、真实武器数据
     */
    private String judgeInsertRealData(Element realElement, String componentName, String tableName,
                                       String componentColumn, String componentValue,String userId) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        String realGUID = realElement.attributeValue("GUID");
        Integer realID = Integer.valueOf(realElement.attributeValue("ID"));
        String realValue = realElement.element("overallDataValue").getText();
        String realColumn = realElement.element("overallDataColumn").getText().replaceAll("`","");

        String realDataIsInsertValue = judgeComponentIsInsert(componentName, realGUID);

        realColumn = realColumn +",create_user" +",create_date";
        realValue = realValue +",'" + userId +"','" + sdf.format(date)+"'";
        Integer newRealID = 0;
        String newRealGUID;
        if (null != realDataIsInsertValue) {
            // 插入过了
            newRealGUID = realDataIsInsertValue;
            // 获取插入过的实体的ID
            if ("datasensor".equals(tableName)) {
                HashMap<String, String>  sensorMap = getBasicDataDao.getSensorOverallData(realDataIsInsertValue,"admin");
                newRealID = Integer.valueOf(String.valueOf(sensorMap.get("id")));
            } else if ("dataweapon".equals(tableName)) {
                HashMap<String, String>  weaponMap =  getBasicDataDao.getWeaponOverallData(realDataIsInsertValue,"admin");
                newRealID = Integer.valueOf(String.valueOf(weaponMap.get("id")));
            }
           /* Method method = mapper.getClass().getMethod("selectByPrimaryKey", String.class);
            Object obj = method.invoke(mapper, realDataIsInsertValue);
            Method getID = obj.getClass().getMethod("getId");
            newRealID = Integer.valueOf(String.valueOf(getID.invoke(obj)));*/
        } else {
            // 真实数据没插入过
            Element nextRealElement = realElement.element(realElement.getName());
            if (null != nextRealElement) {
                // 递归调用,真实传感器也是伪装传感器
                realValue = this.judgeInsertRealData(nextRealElement, componentName, tableName, realColumn, realValue,userId);
            }
            HashMap<String, String> map = new HashMap<>();
            if ("datasensor".equals(tableName)) {
                map = getBasicDataDao.getSensorOverallData(realDataIsInsertValue,"admin");
            } else if ("dataweapon".equals(tableName)) {
                map = getBasicDataDao.getWeaponOverallData(realDataIsInsertValue,"admin");
            }
          /*  // 调用mapper，执行方法，取目的库中的组件数据
            Method method = mapper.getClass().getMethod("selectByPrimaryKey", String.class);
            Object result = method.invoke(mapper, realGUID);*/
            String isAoutIncrement = importDao.selectIsAoutIncrement(tableName.toUpperCase());
            if (!ObjectUtils.isEmpty(map)) {
                //  重复的情况
                if (realID < 2000000) {
                    newRealID = importDao.selectMiddleNewID(tableName.toUpperCase());
                    newRealGUID = this.generateGuid(componentName, newRealID);
                } else {
                    newRealID = importDao.selectNewID(tableName.toUpperCase());
                    newRealGUID = UUID.randomUUID().toString();
                }
                String[] values = realValue.split(valueRegex);
                values[0] = String.valueOf(newRealID);
                values[1] = "'" + newRealGUID + "'";

                importDao.directInsert(tableName.toUpperCase(), realColumn.toUpperCase(), StringUtils.join(values, ","),isAoutIncrement==null?"":"1");
            } else {
                // 不重复的情况
                newRealID = realID;
                newRealGUID = realGUID;
                String numm = importDao.selectIsExist(tableName.toUpperCase(),newRealGUID);
               if(numm == null){
                   importDao.directInsert(tableName.toUpperCase(), realColumn.toUpperCase(), realValue,isAoutIncrement==null?"":"1");
               }
            }

            // 保存新插入的GUID
            saveComponentId(componentName, realGUID, newRealGUID);
            // 插入组件的组件
            Element cC = realElement.element("component");
            if (null != cC && cC.hasContent()) {
                judgeInsertComponent(cC, componentName, newRealGUID, newRealID,userId);
            }
        }

        String[] columns = componentColumn.split(valueRegex);
        String[] values = componentValue.split(valueRegex);
        if ("sensor".equalsIgnoreCase(componentName)) {
            for (int i = 0; i < columns.length; i++) {
                // 注意这里的符号“`”，为了消除插入时mysql关键字影响，所以导出的xml中列都加了该符号
                if (columns[i].equalsIgnoreCase("`masqueradeas`")) {
                    values[i] = String.valueOf(newRealID);
                } else if (columns[i].equalsIgnoreCase("`masqueradeasguid`")) {
                    values[i] = "'" + newRealGUID + "'";
                }
            }
        } else if ("weapon".equalsIgnoreCase(componentName)) {
            // 武器类型战斗部
            for (int i = 0; i < columns.length; i++) {
                if (columns[i].equalsIgnoreCase("`damagepoints`")) {
                    values[i] = String.valueOf(newRealID);
                } else if (columns[i].equalsIgnoreCase("`damagepointsguid`")) {
                    values[i] = "'" + newRealGUID + "'";
                }
            }
        }

        return StringUtils.join(values, ",");
    }

    /**
     * @param ccElement     组件的组件Element
     * @param componentName 组件名称
     * @param componentGUID 组件guid
     * @param componentID   组件id
     * @author 邓康欣
     * @date 20200903
     * @description 判断是否有重复之后，插入实体数据及关联数据
     */
    private void judgeInsertComponent(Element ccElement, String componentName, String componentGUID, Integer componentID,String userId) throws Exception {
        if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director") || componentName.equalsIgnoreCase("sensorgroup")) {
            judgeInsertEachComponent(ccElement, "sensorCode", "datasensorcodes", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "capability", "datasensorcapabilities", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "frequencyilluminate", "datasensorfrequencyilluminate", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "frequencysearchandtrack", "datasensorfrequencysearchandtrack", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "sensorDetectAbility", "datasensordetectability", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "radarRadiateFeature", "dataradarradiateopmodefeature", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "sensorElectronicReconnaissancerAbility", "datasensorelectronicreconnaissancerability", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "sensorgroup", "datasensorsensorgroups", "datasensor", componentGUID, componentID,userId);
        } else if (componentName.equalsIgnoreCase("comm")) {
            judgeInsertEachComponent(ccElement, "capability", "datacommcapabilities", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "director", "datacommdirectors", "datasensor", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "commRadiateFeature", "datacommradiateopmodefeature", null, componentGUID, componentID,userId);
        } else if (componentName.equalsIgnoreCase("propulsion")) {
            judgeInsertEachComponent(ccElement, "performance", "datapropulsionperformance", null, componentGUID, componentID,userId);
        } else if (componentName.equalsIgnoreCase("magazine")) {
            judgeInsertEachComponent(ccElement, "weaponrecord", "datamagazineweapons", "dataweaponrecord", componentGUID, componentID,userId);
        } else if (componentName.equalsIgnoreCase("loadout")) {
            judgeInsertEachComponent(ccElement, "weaponrecord", "dataloadoutweapons", "dataweaponrecord", componentGUID, componentID,userId);
        } else if (componentName.equalsIgnoreCase("mount")) {
            judgeInsertEachComponent(ccElement, "sensor", "datamountsensors", "datasensor", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "comm", "datamountcomms", "datacomm", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "director", "datamountdirectors", "datasensor", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "weaponrecord", "datamountweapons", "dataweaponrecord", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "magazineweapon", "datamountmagazineweapons", "dataweaponrecord", componentGUID, componentID,userId);
        } else if (componentName.equalsIgnoreCase("weapon")) {
            judgeInsertEachComponent(ccElement, "sensor", "dataweaponsensors", "datasensor", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "target", "dataweapontargets", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "warhead", "dataweaponwarheads", "datawarhead", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "comm", "dataweaponcomms", "datacomm", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "director", "dataweapondirectors", "datasensor", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "signature", "dataweaponsignatures", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "code", "dataweaponcodes", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "propulsion", "dataweaponpropulsion", "datapropulsion", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "fuel", "dataweaponfuel", "datafuel", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "wra", "dataweaponwra", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "damageability", "dataweapondamageability", null, componentGUID, componentID,userId);
        } else if (componentName.equalsIgnoreCase("aircraft")) {
            judgeInsertEachComponent(ccElement, "sensor", "dataaircraftsensors", "datasensor", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "mount", "dataaircraftmounts", "datamount", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "loadout", "dataaircraftloadouts", "dataloadout", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "comm", "dataaircraftcomms", "datacomm", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "signature", "dataaircraftsignatures", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "code", "dataaircraftcodes", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "propulsion", "dataaircraftpropulsion", "datapropulsion", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "fuel", "dataaircraftfuel", "datafuel", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "warhead", "dataaircraftwarheads", "datawarhead", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "target", "dataaircrafttargets", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "aircraftfacility", "datahostairaircraftfacilities", "dataaircraftfacility", componentGUID, componentID,userId);

        } else if (componentName.equalsIgnoreCase("submarine")) {
            judgeInsertEachComponent(ccElement, "sensor", "datasubmarinesensors", "datasensor", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "mount", "datasubmarinemounts", "datamount", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "magazine", "datasubmarinemagazines", "datamagazine", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "comm", "datasubmarinecomms", "datacomm", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "signature", "datasubmarinesignatures", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "code", "datasubmarinecodes", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "propulsion", "datasubmarinepropulsion", "datapropulsion", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "fuel", "datasubmarinefuel", "datafuel", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "dockingfacility", "datasubmarinedockingfacilities", "datadockingfacility", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "aircraftfacility", "datasubmarineaircraftfacilities", "dataaircraftfacility", componentGUID, componentID,userId);
        } else if (componentName.equalsIgnoreCase("ship")) {
            judgeInsertEachComponent(ccElement, "sensor", "datashipsensors", "datasensor", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "mount", "datashipmounts", "datamount", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "magazine", "datashipmagazines", "datamagazine", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "comm", "datashipcomms", "datacomm", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "signature", "datashipsignatures", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "code", "datashipcodes", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "propulsion", "datashippropulsion", "datapropulsion", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "fuel", "datashipfuel", "datafuel", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "dockingfacility", "datashipdockingfacilities", "datadockingfacility", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "aircraftfacility", "datashipaircraftfacilities", "dataaircraftfacility", componentGUID, componentID,userId);
        } else if (componentName.equalsIgnoreCase("facility")) {
            judgeInsertEachComponent(ccElement, "sensor", "datafacilitysensors", "datasensor", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "mount", "datafacilitymounts", "datamount", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "magazine", "datafacilitymagazines", "datamagazine", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "comm", "datafacilitycomms", "datacomm", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "signature", "datafacilitysignatures", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "fuel", "datafacilityfuel", "datafuel", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "dockingfacility", "datafacilitydockingfacilities", "datadockingfacility", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "aircraftfacility", "datafacilityaircraftfacilities", "dataaircraftfacility", componentGUID, componentID,userId);
        } else if (componentName.equalsIgnoreCase("satellite")) {
            judgeInsertEachComponent(ccElement, "sensor", "datasatellitesensors", "datasensor", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "comm", "datasatellitecomms", "datacomm", componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "signature", "datasatellitesignatures", null, componentGUID, componentID,userId);
            judgeInsertEachComponent(ccElement, "code", "datasatellitecodes", null, componentGUID, componentID,userId);
        }
    }

    /**
     * @param componentName    组件名称
     * @param oldComponentGuid 旧组件guid
     * @param newComponentGuid 新组件guid
     * @author 邓康欣
     * @date 20200903
     * @description 插入一个组件，就把组件guid存在对应类型的set中,用于后期判断是否插入过
     */
    private void saveComponentId(String componentName, String oldComponentGuid, String newComponentGuid) {
        if ("sensor".equals(componentName) || "sensorgroup".equalsIgnoreCase(componentName)
                || "director".equals(componentName)) {
            sensorMap.put(oldComponentGuid, newComponentGuid);
        } else if ("mount".equals(componentName)) {
            mountMap.put(oldComponentGuid, newComponentGuid);
        } else if ("loadout".equals(componentName)) {
            loadoutMap.put(oldComponentGuid, newComponentGuid);
        } else if ("comm".equals(componentName)) {
            commMap.put(oldComponentGuid, newComponentGuid);
        } else if ("propulsion".equals(componentName)) {
            propulsionMap.put(oldComponentGuid, newComponentGuid);
        } else if ("fuel".equals(componentName)) {
            fuelMap.put(oldComponentGuid, newComponentGuid);
        } else if ("warhead".equals(componentName)) {
            warheadMap.put(oldComponentGuid, newComponentGuid);
        } else if ("aircraftfacility".equals(componentName)) {
            aircraftfacilityMap.put(oldComponentGuid, newComponentGuid);
        } else if ("magazine".equals(componentName)) {
            magazineMap.put(oldComponentGuid, newComponentGuid);
        } else if ("dockingfacility".equals(componentName)) {
            dockingfacilityMap.put(oldComponentGuid, newComponentGuid);
        } else if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
            weaponrecordMap.put(oldComponentGuid, newComponentGuid);
        } else if ("weapon".equals(componentName)) {
            weaponMap.put(oldComponentGuid, newComponentGuid);
        } else if ("aircraft".equals(componentName)) {
            aircraftMap.put(oldComponentGuid, newComponentGuid);
        } else if ("facility".equals(componentName)) {
            facilityMap.put(oldComponentGuid, newComponentGuid);
        } else if ("ship".equals(componentName)) {
            shipMap.put(oldComponentGuid, newComponentGuid);
        } else if ("submarine".equals(componentName)) {
            submarineMap.put(oldComponentGuid, newComponentGuid);
        } else if ("satellite".equals(componentName)) {
            satelliteMap.put(oldComponentGuid, newComponentGuid);
        }
    }

    /**
     * @param componentName 组件名称
     * @param componentGuid 旧组件guid
     * @return 新组件guid
     * @author 邓康欣
     * @date 20200903
     * @description 判断是否已经插入过了
     */
    private String judgeComponentIsInsert(String componentName, String componentGuid) {
        if (("sensor".equals(componentName) || "director".equals(componentName)
                || "sensorgroup".equalsIgnoreCase(componentName)) && sensorMap.containsKey(componentGuid)) {
            return sensorMap.get(componentGuid);
        } else if ("mount".equals(componentName) && mountMap.containsKey(componentGuid)) {
            return mountMap.get(componentGuid);
        } else if ("loadout".equals(componentName) && loadoutMap.containsKey(componentGuid)) {
            return loadoutMap.get(componentGuid);
        } else if ("comm".equals(componentName) && commMap.containsKey(componentGuid)) {
            return commMap.get(componentGuid);
        } else if ("propulsion".equals(componentName) && propulsionMap.containsKey(componentGuid)) {
            return propulsionMap.get(componentGuid);
        } else if ("fuel".equals(componentName) && fuelMap.containsKey(componentGuid)) {
            return fuelMap.get(componentGuid);
        } else if ("warhead".equals(componentName) && warheadMap.containsKey(componentGuid)) {
            return warheadMap.get(componentGuid);
        } else if ("aircraftfacility".equals(componentName) && aircraftfacilityMap.containsKey(componentGuid)) {
            return aircraftfacilityMap.get(componentGuid);
        } else if ("magazine".equals(componentName) && magazineMap.containsKey(componentGuid)) {
            return magazineMap.get(componentGuid);
        } else if ("dockingfacility".equals(componentName) && dockingfacilityMap.containsKey(componentGuid)) {
            return dockingfacilityMap.get(componentGuid);
        } else if (("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName))
                && weaponrecordMap.containsKey(componentGuid)) {
            return weaponrecordMap.get(componentGuid);
        } else if ("weapon".equals(componentName) && weaponMap.containsKey(componentGuid)) {
            return weaponMap.get(componentGuid);
        } else if ("aircraft".equals(componentName) && aircraftMap.containsKey(componentGuid)) {
            aircraftMap.get(componentGuid);
        } else if ("facility".equals(componentName) && facilityMap.containsKey(componentGuid)) {
            facilityMap.get(componentGuid);
        } else if ("ship".equals(componentName) && shipMap.containsKey(componentGuid)) {
            shipMap.get(componentGuid);
        } else if ("submarine".equals(componentName) && submarineMap.containsKey(componentGuid)) {
            submarineMap.get(componentGuid);
        } else if ("satellite".equals(componentName) && satelliteMap.containsKey(componentGuid)) {
            satelliteMap.get(componentGuid);
        }

        // 之前没有插入过
        return null;
    }


    /**
     * @param entityType    实体名称
     * @param entityElement 实体Element
     * @author 邓康欣
     * @date 20200903
     * @description 无需判断是否重复，实体数据直接插入数据库
     */
    private void directInsert(String entityType, Element entityElement,String userId) throws Exception {
        String value = entityElement.element("overallDataValue").getText();
        String column = entityElement.element("overallDataColumn").getText().replaceAll("`","");
        String entityGuid = entityElement.attribute("GUID").getValue();
        Element componentElement = entityElement.element("component");

        if (entityType.equals("aircraft")) {
            HashMap<String, String> entity = getBasicDataDao.getAircraftOverallData(entityGuid,"admin");

            if (null == entity) {
                String isAoutIncrement = importDao.selectIsAoutIncrement(DATAAIRCRAFT.toUpperCase());
                importDao.directInsert(DATAAIRCRAFT.toUpperCase(), column.toUpperCase(), value,isAoutIncrement==null?"":"1");
            }

            directInsertEachComponent(componentElement, "sensor", "dataaircraftsensors", "datasensor",userId);
            directInsertEachComponent(componentElement, "mount", "dataaircraftmounts", "datamount",userId);
            directInsertEachComponent(componentElement, "loadout", "dataaircraftloadouts", "dataloadout",userId);
            directInsertEachComponent(componentElement, "comm", "dataaircraftcomms", "datacomm",userId);
            directInsertEachComponent(componentElement, "signature", "dataaircraftsignatures", null,userId);
            directInsertEachComponent(componentElement, "code", "dataaircraftcodes", null,userId);
            directInsertEachComponent(componentElement, "propulsion", "dataaircraftpropulsion", "datapropulsion",userId);
            directInsertEachComponent(componentElement, "fuel", "dataaircraftfuel", "datafuel",userId);
            directInsertEachComponent(componentElement, "warhead", "dataaircraftwarheads", "datawarhead",userId);
            directInsertEachComponent(componentElement, "target", "dataaircrafttargets", null,userId);
            directInsertEachComponent(componentElement, "aircraftfacility", "datahostairaircraftfacilities", "dataaircraftfacility",userId);

        } else if (entityType.equals("submarine")) {
            HashMap<String, String> entity = getBasicDataDao.getSubmarineOverallData(entityGuid,"admin");
            if (null == entity) {
                String isAoutIncrement = importDao.selectIsAoutIncrement(DATAAIRCRAFT.toUpperCase());
                importDao.directInsert(DATASUBMARINE.toUpperCase(), column.toUpperCase(), value,isAoutIncrement==null?"":"1");
            }

            directInsertEachComponent(componentElement, "sensor", "datasubmarinesensors", "datasensor",userId);
            directInsertEachComponent(componentElement, "mount", "datasubmarinemounts", "datamount",userId);
            directInsertEachComponent(componentElement, "magazine", "datasubmarinemagazines", "datamagazine",userId);
            directInsertEachComponent(componentElement, "comm", "datasubmarinecomms", "datacomm",userId);
            directInsertEachComponent(componentElement, "signature", "datasubmarinesignatures", null,userId);
            directInsertEachComponent(componentElement, "code", "datasubmarinecodes", null,userId);
            directInsertEachComponent(componentElement, "propulsion", "datasubmarinepropulsion", "datapropulsion",userId);
            directInsertEachComponent(componentElement, "fuel", "datasubmarinefuel", "datafuel",userId);
            directInsertEachComponent(componentElement, "dockingfacility", "datasubmarinedockingfacilities", "datadockingfacility",userId);
            directInsertEachComponent(componentElement, "aircraftfacility", "datasubmarineaircraftfacilities", "dataaircraftfacility",userId);
        } else if (entityType.equals("ship")) {
            HashMap<String, String> entity = getBasicDataDao.getShipOverallData(entityGuid,"admin");

            if (null == entity) {
                String isAoutIncrement = importDao.selectIsAoutIncrement(DATASHIP.toUpperCase());
                importDao.directInsert(DATASHIP.toUpperCase(), column.toUpperCase(), value,isAoutIncrement==null?"":"1");
            }

            directInsertEachComponent(componentElement, "sensor", "datashipsensors", "datasensor",userId);
            directInsertEachComponent(componentElement, "mount", "datashipmounts", "datamount",userId);
            directInsertEachComponent(componentElement, "magazine", "datashipmagazines", "datamagazine",userId);
            directInsertEachComponent(componentElement, "comm", "datashipcomms", "datacomm",userId);
            directInsertEachComponent(componentElement, "signature", "datashipsignatures", null,userId);
            directInsertEachComponent(componentElement, "code", "datashipcodes", null,userId);
            directInsertEachComponent(componentElement, "propulsion", "datashippropulsion", "datapropulsion",userId);
            directInsertEachComponent(componentElement, "fuel", "datashipfuel", "datafuel",userId);
            directInsertEachComponent(componentElement, "dockingfacility", "datashipdockingfacilities", "datadockingfacility",userId);
            directInsertEachComponent(componentElement, "aircraftfacility", "datashipaircraftfacilities", "dataaircraftfacility",userId);
        } else if (entityType.equals("facility")) {
            HashMap<String, String> entity = getBasicDataDao.getFacilityOverallData(entityGuid,"admin");
            if (null == entity) {
                String isAoutIncrement = importDao.selectIsAoutIncrement(DATASHIP.toUpperCase());
                importDao.directInsert(DATAFACILITY.toUpperCase(), column.toUpperCase(), value,isAoutIncrement==null?"":"1");
            }

            directInsertEachComponent(componentElement, "sensor", "datafacilitysensors", "datasensor",userId);
            directInsertEachComponent(componentElement, "mount", "datafacilitymounts", "datamount",userId);
            directInsertEachComponent(componentElement, "magazine", "datafacilitymagazines", "datamagazine",userId);
            directInsertEachComponent(componentElement, "comm", "datafacilitycomms", "datacomm",userId);
            directInsertEachComponent(componentElement, "signature", "datafacilitysignatures", null,userId);
            directInsertEachComponent(componentElement, "fuel", "datafacilityfuel", "datafuel",userId);
            directInsertEachComponent(componentElement, "dockingfacility", "datafacilitydockingfacilities", "datadockingfacility",userId);
            directInsertEachComponent(componentElement, "aircraftfacility", "datafacilityaircraftfacilities", "dataaircraftfacility",userId);
        } else if (entityType.equals("satellite")) {
            HashMap<String, String> entity = getBasicDataDao.getSatelliteOverallData(entityGuid,"admin");
            if (null == entity) {
                String isAoutIncrement = importDao.selectIsAoutIncrement(DATASHIP.toUpperCase());
                importDao.directInsert(DATASATELLITE.toUpperCase(), column.toUpperCase(), value,isAoutIncrement==null?"":"1");
            }

            directInsertEachComponent(componentElement, "sensor", "datasatellitesensors", "datasensor",userId);
            directInsertEachComponent(componentElement, "comm", "datasatellitecomms", "datacomm",userId);
            directInsertEachComponent(componentElement, "signature", "datasatellitesignatures", null,userId);
            directInsertEachComponent(componentElement, "code", "datasatellitecodes", null,userId);
        } else if (entityType.equals("weapon")) {
            HashMap<String, String> entity = getBasicDataDao.getWeaponOverallData(entityGuid,"admin");
            if (null == entity) {
                String isAoutIncrement = importDao.selectIsAoutIncrement(DATASHIP.toUpperCase());
                importDao.directInsert(DATAWEAPON.toUpperCase(), column.toUpperCase(), value,isAoutIncrement==null?"":"1");
            }

            directInsertEachComponent(componentElement, "sensor", "dataweaponsensors", "datasensor",userId);
            directInsertEachComponent(componentElement, "target", "dataweapontargets", null,userId);
            directInsertEachComponent(componentElement, "warhead", "dataweaponwarheads", "datawarhead",userId);
            directInsertEachComponent(componentElement, "comm", "dataweaponcomms", "datacomm",userId);
            directInsertEachComponent(componentElement, "director", "dataweapondirectors", "datasensor",userId);
            directInsertEachComponent(componentElement, "signature", "dataweaponsignatures", null,userId);
            directInsertEachComponent(componentElement, "code", "dataweaponcodes", null,userId);
            directInsertEachComponent(componentElement, "propulsion", "dataweaponpropulsion", "datapropulsion",userId);
            directInsertEachComponent(componentElement, "fuel", "dataweaponfuel", "datafuel",userId);
            directInsertEachComponent(componentElement, "wra", "dataweaponwra", null,userId);
            directInsertEachComponent(componentElement, "damageability", "dataweapondamageability", null,userId);
        }
    }
    /**
     * 普通用户导入数据
     * 1、guid已存在，且数据为公有数据，不导入
     *2、guid已存在，数据为本人私有数据，导入覆盖
     * 3、guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
     * 4、数据为新数据，导入该数据，导入为私有数据
     *@author 徐佩
     *@date 2022/3/8 15:24
     *@param
     *@return
    */
    private void generalImportData(String entityType, Element entityElement,String userId) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        String value = entityElement.element("overallDataValue").getText();
        String column = entityElement.element("overallDataColumn").getText().replaceAll("`","");
        String entityGuid = entityElement.attribute("GUID").getValue();
        Element componentElement = entityElement.element("component");
        if (entityType.equals("aircraft")) {
            HashMap<String, String> entity = getBasicDataDao.getAircraftOverallData(entityGuid,"admin");
            String aircraftGuid = UUID.randomUUID().toString();
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DataaircraftDO dataaircraftDO = new DataaircraftDO();
            BeanUtils.populate(dataaircraftDO, map);
            //数据为新数据，导入该数据，导入为私有数据
            if (null == entity) {
                dataaircraftDO.setCreateUser(userId);
                aircraftGuid = dataaircraftDO.getGuid();
                insertBasicDataDao.insertAircraftOverallData(dataaircraftDO);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    aircraftGuid = dataaircraftDO.getGuid();
                    dataaircraftDO.setUpdateUser(userId);
                    updateBasicDataDao.updateAircraftOverallData(dataaircraftDO);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if( !"admin".equals(entity.get("createUser")) && !userId.equals(entity.get("createUser"))){
                    dataaircraftDO.setId(null);
                    dataaircraftDO.setGuid(aircraftGuid);
                    dataaircraftDO.setCreateUser(userId);
                    insertBasicDataDao.insertAircraftOverallData(dataaircraftDO);
                }
            }

            directInsertCommonEachComponent(componentElement, "sensor", "dataaircraftsensors", "datasensor",entityGuid,aircraftGuid,userId);
            directInsertCommonEachComponent(componentElement, "mount", "dataaircraftmounts", "datamount",entityGuid,aircraftGuid,userId);
            directInsertCommonEachComponent(componentElement, "loadout", "dataaircraftloadouts", "dataloadout",entityGuid,aircraftGuid,userId);
            directInsertCommonEachComponent(componentElement, "comm", "dataaircraftcomms", "datacomm",entityGuid,aircraftGuid,userId);
            directInsertCommonEachComponent(componentElement, "signature", "dataaircraftsignatures", "null",entityGuid,aircraftGuid,userId);
            directInsertCommonEachComponent(componentElement, "code", "dataaircraftcodes", "null",entityGuid,aircraftGuid,userId);
            directInsertCommonEachComponent(componentElement, "propulsion", "dataaircraftpropulsion", "datapropulsion",entityGuid,aircraftGuid,userId);
            directInsertCommonEachComponent(componentElement, "fuel", "dataaircraftfuel", "datafuel",entityGuid,aircraftGuid,userId);
            directInsertCommonEachComponent(componentElement, "warhead", "dataaircraftwarheads", "datawarhead",entityGuid,aircraftGuid,userId);
            directInsertCommonEachComponent(componentElement, "target", "dataaircrafttargets", "null",entityGuid,aircraftGuid,userId);
            directInsertCommonEachComponent(componentElement, "aircraftfacility", "datahostairaircraftfacilities", "dataaircraftfacility",entityGuid,aircraftGuid,userId);

        }
        if (entityType.equals("submarine")) {
            HashMap<String, String> entity = getBasicDataDao.getSubmarineOverallData(entityGuid,"admin");
            String submarineGuid = UUID.randomUUID().toString();
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DatasubmarineDO datasubmarineDO = new DatasubmarineDO();
            BeanUtils.populate(datasubmarineDO, map);
            //数据为新数据，导入该数据，导入为私有数据
            if (null == entity) {
                datasubmarineDO.setCreateUser(userId);
                submarineGuid = datasubmarineDO.getGuid();
                insertBasicDataDao.insertSubmarineOverallData(datasubmarineDO);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    submarineGuid = datasubmarineDO.getGuid();
                    datasubmarineDO.setUpdateUser(userId);
                    updateBasicDataDao.updateSubmarineOverallData(datasubmarineDO);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if( !"admin".equals(entity.get("createUser")) && !userId.equals(entity.get("createUser"))){
                    datasubmarineDO.setId(null);
                    datasubmarineDO.setGuid(submarineGuid);
                    datasubmarineDO.setCreateUser(userId);
                    insertBasicDataDao.insertSubmarineOverallData(datasubmarineDO);
                }
            }

            directInsertCommonEachComponent(componentElement, "sensor", "datasubmarinesensors", "datasensor",entityGuid,submarineGuid,userId);
            directInsertCommonEachComponent(componentElement, "mount", "datasubmarinemounts", "datamount",entityGuid,submarineGuid,userId);
            directInsertCommonEachComponent(componentElement, "magazine", "datasubmarinemagazines", "datamagazine",entityGuid,submarineGuid,userId);
            directInsertCommonEachComponent(componentElement, "comm", "datasubmarinecomms", "datacomm",entityGuid,submarineGuid,userId);
            directInsertCommonEachComponent(componentElement, "signature", "datasubmarinesignatures", "null",entityGuid,submarineGuid,userId);
            directInsertCommonEachComponent(componentElement, "code", "datasubmarinecodes", "null",entityGuid,submarineGuid,userId);
            directInsertCommonEachComponent(componentElement, "propulsion", "datasubmarinepropulsion", "datapropulsion",entityGuid,submarineGuid,userId);
            directInsertCommonEachComponent(componentElement, "fuel", "datasubmarinefuel", "datafuel",entityGuid,submarineGuid,userId);
            directInsertCommonEachComponent(componentElement, "dockingfacility", "datasubmarinedockingfacilities", "datadockingfacility",entityGuid,submarineGuid,userId);
            directInsertCommonEachComponent(componentElement, "aircraftfacility", "datasubmarineaircraftfacilities", "dataaircraftfacility",entityGuid,submarineGuid,userId);
        }
        if (entityType.equals("ship")) {
            String shipGuid = UUID.randomUUID().toString();
            HashMap<String, String> entity = getBasicDataDao.getShipOverallData(entityGuid,"admin");
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DatashipDO datashipDO = new DatashipDO();
            BeanUtils.populate(datashipDO, map);
            //数据为新数据，导入该数据，导入为私有数据
            if (null == entity) {
                insertBasicDataDao.insertShipOverallData(datashipDO);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    datashipDO.setUpdateUser(userId);
                    updateBasicDataDao.updateShipOverallData(datashipDO);
                    shipGuid = datashipDO.getGuid();
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if( !"admin".equals(entity.get("createUser")) && !userId.equals(entity.get("createUser"))){

                    datashipDO.setId(null);
                    datashipDO.setGuid(shipGuid);
                    datashipDO.setCreateUser(userId);
                    insertBasicDataDao.insertShipOverallData(datashipDO);
                }
            }

            directInsertCommonEachComponent(componentElement, "sensor", "datashipsensors", "datasensor",entityGuid, shipGuid,userId);
            directInsertCommonEachComponent(componentElement, "mount", "datashipmounts", "datamount",entityGuid, shipGuid,userId);
            directInsertCommonEachComponent(componentElement, "magazine", "datashipmagazines", "datamagazine",entityGuid, shipGuid,userId);
            directInsertCommonEachComponent(componentElement, "comm", "datashipcomms", "datacomm",entityGuid, shipGuid,userId);
            directInsertCommonEachComponent(componentElement, "signature", "datashipsignatures", "null",entityGuid, shipGuid,userId);
            directInsertCommonEachComponent(componentElement, "code", "datashipcodes", "null",entityGuid, shipGuid,userId);
            directInsertCommonEachComponent(componentElement, "propulsion", "datashippropulsion", "datapropulsion",entityGuid, shipGuid,userId);
            directInsertCommonEachComponent(componentElement, "fuel", "datashipfuel", "datafuel",entityGuid, shipGuid,userId);
            directInsertCommonEachComponent(componentElement, "dockingfacility", "datashipdockingfacilities", "datadockingfacility",entityGuid, shipGuid,userId);
            directInsertCommonEachComponent(componentElement, "aircraftfacility", "datashipaircraftfacilities", "dataaircraftfacility",entityGuid, shipGuid,userId);

        }
        if (entityType.equals("satellite")) {
            String satelliteGuid = UUID.randomUUID().toString();
            HashMap<String, String> entity = getBasicDataDao.getSatelliteOverallData(entityGuid,"admin");
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DatasatelliteDO datasatelliteDO = new DatasatelliteDO();
            BeanUtils.populate(datasatelliteDO, map);
            //数据为新数据，导入该数据，导入为私有数据
            if (null == entity) {
                datasatelliteDO.setCreateUser(userId);
                satelliteGuid = datasatelliteDO.getGuid();
                insertBasicDataDao.insertSatelliteOverallData(datasatelliteDO);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    satelliteGuid = datasatelliteDO.getGuid();
                    datasatelliteDO.setUpdateUser(userId);
                    updateBasicDataDao.updateSatelliteOverallData(datasatelliteDO);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if( !"admin".equals(entity.get("createUser")) && !userId.equals(entity.get("createUser"))){
                    datasatelliteDO.setId(null);
                    datasatelliteDO.setGuid(satelliteGuid);
                    datasatelliteDO.setCreateUser(userId);
                    insertBasicDataDao.insertSatelliteOverallData(datasatelliteDO);
                }
            }
            directInsertCommonEachComponent(componentElement, "signature", "datasatellitesignatures", "null",entityGuid, satelliteGuid,userId);
            directInsertCommonEachComponent(componentElement, "comm", "datasatellitecomms", "datacomm",entityGuid, satelliteGuid,userId);
            directInsertCommonEachComponent(componentElement, "sensor", "datasatellitesensors", "datasensor",entityGuid, satelliteGuid,userId);
        }
        if (entityType.equals("weapon")) {
            HashMap<String, String> entity = getBasicDataDao.getWeaponOverallData(entityGuid,"admin");
            String weaponGuid = UUID.randomUUID().toString();
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DataweaponDO dataweaponDO = new DataweaponDO();
            BeanUtils.populate(dataweaponDO, map);
            //数据为新数据，导入该数据，导入为私有数据
            if (null == entity) {
                dataweaponDO.setCreateUser(userId);
                weaponGuid = dataweaponDO.getGuid();
                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    weaponGuid = dataweaponDO.getGuid();
                    dataweaponDO.setUpdateUser(userId);
                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if( !"admin".equals(entity.get("createUser")) && !userId.equals(entity.get("createUser"))){
                    dataweaponDO.setId(null);
                    dataweaponDO.setGuid(weaponGuid);
                    dataweaponDO.setCreateUser(userId);
                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                }
            }
            directInsertCommonEachComponent(componentElement, "sensor", "dataweaponsensors", "datasensor",entityGuid,weaponGuid,userId);
            directInsertCommonEachComponent(componentElement, "target", "dataweapontargets", "null",entityGuid,weaponGuid,userId);
            directInsertCommonEachComponent(componentElement, "warhead", "dataweaponwarheads", "datawarhead",entityGuid,weaponGuid,userId);
            directInsertCommonEachComponent(componentElement, "comm", "dataweaponcomms", "datacomm",entityGuid,weaponGuid,userId);
            directInsertCommonEachComponent(componentElement, "director", "dataweapondirectors", "datasensor",entityGuid,weaponGuid,userId);
            directInsertCommonEachComponent(componentElement, "signature", "dataweaponsignatures", "null",entityGuid,weaponGuid,userId);
            directInsertCommonEachComponent(componentElement, "code", "dataweaponcodes", "null",entityGuid,weaponGuid,userId);
            directInsertCommonEachComponent(componentElement, "propulsion", "dataweaponpropulsion", "datapropulsion",entityGuid,weaponGuid,userId);
            directInsertCommonEachComponent(componentElement, "fuel", "dataweaponfuel", "datafuel",entityGuid,weaponGuid,userId);
            directInsertCommonEachComponent(componentElement, "wra", "dataweaponwra", "null",entityGuid,weaponGuid,userId);
            directInsertCommonEachComponent(componentElement, "damageability", "dataweapondamageability", "null",entityGuid,weaponGuid,userId);
        }
        if (entityType.equals("facility")) {
            HashMap<String, String> entity = getBasicDataDao.getFacilityOverallData(entityGuid,"admin");
            String facilityGuid = UUID.randomUUID().toString();
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DatafacilityDO datafacilityDO = new DatafacilityDO();
            BeanUtils.populate(datafacilityDO, map);
            //数据为新数据，导入该数据，导入为私有数据
            if (null == entity) {
                datafacilityDO.setCreateUser(userId);
                facilityGuid = datafacilityDO.getGuid();
                insertBasicDataDao.insertFacilityOverallData(datafacilityDO);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    facilityGuid = datafacilityDO.getGuid();
                    datafacilityDO.setUpdateUser(userId);
                    updateBasicDataDao.updateFacilityOverallData(datafacilityDO);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if( !"admin".equals(entity.get("createUser")) && !userId.equals(entity.get("createUser"))){
                    datafacilityDO.setId(null);
                    datafacilityDO.setGuid(facilityGuid);
                    datafacilityDO.setCreateUser(userId);
                    insertBasicDataDao.insertFacilityOverallData(datafacilityDO);
                }
            }
            directInsertCommonEachComponent(componentElement, "sensor", "datafacilitysensors", "datasensor",entityGuid,facilityGuid,userId);
            directInsertCommonEachComponent(componentElement, "mount", "datafacilitymounts", "datamount",entityGuid,facilityGuid,userId);
            directInsertCommonEachComponent(componentElement, "magazine", "datafacilitymagazines", "datamagazine",entityGuid,facilityGuid,userId);
            directInsertCommonEachComponent(componentElement, "comm", "datafacilitycomms", "datacomm",entityGuid,facilityGuid,userId);
            directInsertCommonEachComponent(componentElement, "signature", "datafacilitysignatures", "null",entityGuid,facilityGuid,userId);
            directInsertCommonEachComponent(componentElement, "fuel", "datafacilityfuel", "datafuel",entityGuid,facilityGuid,userId);
            directInsertCommonEachComponent(componentElement, "dockingfacility", "datafacilitydockingfacilities", "datadockingfacility",entityGuid,facilityGuid,userId);
            directInsertCommonEachComponent(componentElement, "aircraftfacility", "datafacilityaircraftfacilities", "dataaircraftfacility",entityGuid,facilityGuid,userId);
        }
    }

    /**
     * 管理员导入数据
     * 1、guid已存在，且数据为公有数据，导入覆盖
     * 2、guid已存在，数据为私有数据，复制导入公有
     * 3、数据为新数据，导入该数据，导入为公有有数据
     *@author 徐佩
     *@date 2022/4/14 15:58
     *@param
     *@return void
    */
    private void dataManageImportData(String entityType, Element entityElement,String userId) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        String value = entityElement.element("overallDataValue").getText();
        String column = entityElement.element("overallDataColumn").getText().replaceAll("`","");
        String entityGuid = entityElement.attribute("GUID").getValue();
        Element componentElement = entityElement.element("component");

        if (entityType.equals("aircraft")) {
            HashMap<String, String> entity = getBasicDataDao.getAircraftOverallData(entityGuid,"admin");
            String aircraftGuid = UUID.randomUUID().toString();
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            Integer aircraftId = null;
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }

            DataaircraftDO dataaircraftDO = new DataaircraftDO();
            BeanUtils.populate(dataaircraftDO, map);
            //数据为新数据，导入该数据，导入为公有数据
            if (null == entity) {
                dataaircraftDO.setCreateUser(userId);
                aircraftGuid = dataaircraftDO.getGuid();
                insertBasicDataDao.insertAircraftOverallData(dataaircraftDO);
            }else{
                //guid已存在，且数据为公有数据，导入覆盖
                if("admin".equals(entity.get("createUser"))){
                    aircraftGuid = dataaircraftDO.getGuid();
                    dataaircraftDO.setUpdateUser(userId);
                    updateBasicDataDao.updateAircraftOverallData(dataaircraftDO);
                }else{
                    //guid已存在，数据为私有数据，复制导入公有
                    dataaircraftDO.setId(null);
                    dataaircraftDO.setGuid(aircraftGuid);
                    dataaircraftDO.setCreateUser(userId);
                    insertBasicDataDao.insertAircraftOverallData(dataaircraftDO);
                    aircraftGuid = dataaircraftDO.getGuid();
                    aircraftId = dataaircraftDO.getId();
                }
            }

            directInsertdataManageEachComponent(componentElement, "sensor", "dataaircraftsensors", "datasensor",entityGuid,aircraftGuid,aircraftId,userId);
            directInsertdataManageEachComponent(componentElement, "mount", "dataaircraftmounts", "datamount",entityGuid,aircraftGuid,aircraftId,userId);
            directInsertdataManageEachComponent(componentElement, "loadout", "dataaircraftloadouts", "dataloadout",entityGuid,aircraftGuid,aircraftId,userId);
            directInsertdataManageEachComponent(componentElement, "comm", "dataaircraftcomms", "datacomm",entityGuid,aircraftGuid,aircraftId,userId);
            directInsertdataManageEachComponent(componentElement, "signature", "dataaircraftsignatures", "null",entityGuid,aircraftGuid,aircraftId,userId);
            directInsertdataManageEachComponent(componentElement, "code", "dataaircraftcodes", "null",entityGuid,aircraftGuid,aircraftId,userId);
            directInsertdataManageEachComponent(componentElement, "propulsion", "dataaircraftpropulsion", "datapropulsion",entityGuid,aircraftGuid,aircraftId,userId);
            directInsertdataManageEachComponent(componentElement, "fuel", "dataaircraftfuel", "datafuel",entityGuid,aircraftGuid,aircraftId,userId);
            directInsertdataManageEachComponent(componentElement, "warhead", "dataaircraftwarheads", "datawarhead",entityGuid,aircraftGuid,aircraftId,userId);
            directInsertdataManageEachComponent(componentElement, "target", "dataaircrafttargets", "null",entityGuid,aircraftGuid,aircraftId,userId);
            directInsertdataManageEachComponent(componentElement, "aircraftfacility", "datahostairaircraftfacilities", "dataaircraftfacility",entityGuid,aircraftGuid,aircraftId,userId);

        }
        if (entityType.equals("submarine")) {
            HashMap<String, String> entity = getBasicDataDao.getSubmarineOverallData(entityGuid,"admin");
            String submarineGuid = UUID.randomUUID().toString();
            Integer submarineId = null;
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DatasubmarineDO datasubmarineDO = new DatasubmarineDO();
            BeanUtils.populate(datasubmarineDO, map);
            //数据为新数据，导入该数据，导入为公有数据
            if (null == entity) {
                datasubmarineDO.setCreateUser(userId);
                submarineGuid = datasubmarineDO.getGuid();
                insertBasicDataDao.insertSubmarineOverallData(datasubmarineDO);
                submarineId = datasubmarineDO.getId();
            }else{
                //guid已存在，且数据为公有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    submarineGuid = datasubmarineDO.getGuid();
                    datasubmarineDO.setUpdateUser(userId);
                    updateBasicDataDao.updateSubmarineOverallData(datasubmarineDO);
                    submarineId = datasubmarineDO.getId();
                }else {
                    //guid已存在，数据为私有数据，复制导入公有
                    datasubmarineDO.setId(null);
                    datasubmarineDO.setGuid(submarineGuid);
                    datasubmarineDO.setCreateUser(userId);
                    insertBasicDataDao.insertSubmarineOverallData(datasubmarineDO);
                    submarineGuid = datasubmarineDO.getGuid();
                    submarineId = datasubmarineDO.getId();
                }
            }

            directInsertdataManageEachComponent(componentElement, "sensor", "datasubmarinesensors", "datasensor",entityGuid,submarineGuid,submarineId,userId);
            directInsertdataManageEachComponent(componentElement, "mount", "datasubmarinemounts", "datamount",entityGuid,submarineGuid,submarineId,userId);
            directInsertdataManageEachComponent(componentElement, "magazine", "datasubmarinemagazines", "datamagazine",entityGuid,submarineGuid,submarineId,userId);
            directInsertdataManageEachComponent(componentElement, "comm", "datasubmarinecomms", "datacomm",entityGuid,submarineGuid,submarineId,userId);
            directInsertdataManageEachComponent(componentElement, "signature", "datasubmarinesignatures", "null",entityGuid,submarineGuid,submarineId,userId);
            directInsertdataManageEachComponent(componentElement, "code", "datasubmarinecodes", "null",entityGuid,submarineGuid,submarineId,userId);
            directInsertdataManageEachComponent(componentElement, "propulsion", "datasubmarinepropulsion", "datapropulsion",entityGuid,submarineGuid,submarineId,userId);
            directInsertdataManageEachComponent(componentElement, "fuel", "datasubmarinefuel", "datafuel",entityGuid,submarineGuid,submarineId,userId);
            directInsertdataManageEachComponent(componentElement, "dockingfacility", "datasubmarinedockingfacilities", "datadockingfacility",entityGuid,submarineGuid,submarineId,userId);
            directInsertdataManageEachComponent(componentElement, "aircraftfacility", "datasubmarineaircraftfacilities", "dataaircraftfacility",entityGuid,submarineGuid,submarineId,userId);
        }
        if (entityType.equals("ship")) {
            String shipGuid = UUID.randomUUID().toString();
            Integer shipId = null;
            HashMap<String, String> entity = getBasicDataDao.getShipOverallData(entityGuid,"admin");
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DatashipDO datashipDO = new DatashipDO();
            BeanUtils.populate(datashipDO, map);
            //数据为新数据，导入该数据，导入为公有数据
            if (null == entity) {
                datashipDO.setCreateUser(userId);
                shipGuid = datashipDO.getGuid();
                insertBasicDataDao.insertShipOverallData(datashipDO);
            }else{
                //guid已存在，且数据为公有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    datashipDO.setUpdateUser(userId);
                    shipGuid = datashipDO.getGuid();
                    updateBasicDataDao.updateShipOverallData(datashipDO);
                }else{
                    //guid已存在，数据为私有数据，复制导入公有
                    datashipDO.setId(null);
                    datashipDO.setGuid(shipGuid);
                    datashipDO.setCreateUser(userId);
                    insertBasicDataDao.insertShipOverallData(datashipDO);
                    shipGuid = datashipDO.getGuid();
                    shipId = datashipDO.getId();
                }
            }

            directInsertdataManageEachComponent(componentElement, "sensor", "datashipsensors", "datasensor",entityGuid, shipGuid,shipId,userId);
            directInsertdataManageEachComponent(componentElement, "mount", "datashipmounts", "datamount",entityGuid, shipGuid,shipId,userId);
            directInsertdataManageEachComponent(componentElement, "magazine", "datashipmagazines", "datamagazine",entityGuid, shipGuid,shipId,userId);
            directInsertdataManageEachComponent(componentElement, "comm", "datashipcomms", "datacomm",entityGuid, shipGuid,shipId,userId);
            directInsertdataManageEachComponent(componentElement, "signature", "datashipsignatures", "null",entityGuid, shipGuid,shipId,userId);
            directInsertdataManageEachComponent(componentElement, "code", "datashipcodes", "null",entityGuid, shipGuid,shipId,userId);
            directInsertdataManageEachComponent(componentElement, "propulsion", "datashippropulsion", "datapropulsion",entityGuid, shipGuid,shipId,userId);
            directInsertdataManageEachComponent(componentElement, "fuel", "datashipfuel", "datafuel",entityGuid, shipGuid,shipId,userId);
            directInsertdataManageEachComponent(componentElement, "dockingfacility", "datashipdockingfacilities", "datadockingfacility",entityGuid, shipGuid,shipId,userId);
            directInsertdataManageEachComponent(componentElement, "aircraftfacility", "datashipaircraftfacilities", "dataaircraftfacility",entityGuid, shipGuid,shipId,userId);

        }
        if (entityType.equals("satellite")) {
            String satelliteGuid = UUID.randomUUID().toString();
            Integer satelliteId = null;
            HashMap<String, String> entity = getBasicDataDao.getSatelliteOverallData(entityGuid,"admin");
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DatasatelliteDO datasatelliteDO = new DatasatelliteDO();
            BeanUtils.populate(datasatelliteDO, map);
            //数据为新数据，导入该数据，导入为公有数据
            if (null == entity) {
                datasatelliteDO.setCreateUser(userId);
                satelliteGuid = datasatelliteDO.getGuid();
                insertBasicDataDao.insertSatelliteOverallData(datasatelliteDO);
            }else{
                //guid已存在，且数据为公有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    satelliteGuid = datasatelliteDO.getGuid();
                    datasatelliteDO.setUpdateUser(userId);
                    updateBasicDataDao.updateSatelliteOverallData(datasatelliteDO);
                }else{
                    //guid已存在，数据为私有数据，复制导入公有
                    datasatelliteDO.setId(null);
                    datasatelliteDO.setGuid(satelliteGuid);
                    datasatelliteDO.setCreateUser(userId);
                    insertBasicDataDao.insertSatelliteOverallData(datasatelliteDO);
                    satelliteGuid = datasatelliteDO.getGuid();
                    satelliteId  = datasatelliteDO.getId();
                }
            }
            directInsertdataManageEachComponent(componentElement, "signature", "datasatellitesignatures", "null",entityGuid, satelliteGuid,satelliteId,userId);
            directInsertdataManageEachComponent(componentElement, "comm", "datasatellitecomms", "datacomm",entityGuid, satelliteGuid,satelliteId,userId);
            directInsertdataManageEachComponent(componentElement, "sensor", "datasatellitesensors", "datasensor",entityGuid, satelliteGuid,satelliteId,userId);
        }
        if (entityType.equals("weapon")) {
            HashMap<String, String> entity = getBasicDataDao.getWeaponOverallData(entityGuid,"admin");
            String weaponGuid = UUID.randomUUID().toString();
            Integer weaponId = null;
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DataweaponDO dataweaponDO = new DataweaponDO();
            BeanUtils.populate(dataweaponDO, map);
            //数据为新数据，导入该数据，导入为私有数据
            if (null == entity) {
                dataweaponDO.setCreateUser(userId);
                weaponGuid = dataweaponDO.getGuid();
                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    weaponGuid = dataweaponDO.getGuid();
                    dataweaponDO.setUpdateUser(userId);
                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                }else{
                    //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                    dataweaponDO.setId(null);
                    dataweaponDO.setGuid(weaponGuid);
                    dataweaponDO.setCreateUser(userId);
                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                    weaponId = dataweaponDO.getId();
                }
            }

            directInsertdataManageEachComponent(componentElement, "sensor", "dataweaponsensors", "datasensor",entityGuid,weaponGuid,weaponId,userId);
            directInsertdataManageEachComponent(componentElement, "target", "dataweapontargets", "null",entityGuid,weaponGuid,weaponId,userId);
            directInsertdataManageEachComponent(componentElement, "warhead", "dataweaponwarheads", "datawarhead",entityGuid,weaponGuid,weaponId,userId);
            directInsertdataManageEachComponent(componentElement, "comm", "dataweaponcomms", "datacomm",entityGuid,weaponGuid,weaponId,userId);
            directInsertdataManageEachComponent(componentElement, "director", "dataweapondirectors", "datasensor",entityGuid,weaponGuid,weaponId,userId);
            directInsertdataManageEachComponent(componentElement, "signature", "dataweaponsignatures", "null",entityGuid,weaponGuid,weaponId,userId);
            directInsertdataManageEachComponent(componentElement, "code", "dataweaponcodes", "null",entityGuid,weaponGuid,weaponId,userId);
            directInsertdataManageEachComponent(componentElement, "propulsion", "dataweaponpropulsion", "datapropulsion",entityGuid,weaponGuid,weaponId,userId);
            directInsertdataManageEachComponent(componentElement, "fuel", "dataweaponfuel", "datafuel",entityGuid,weaponGuid,weaponId,userId);
            directInsertdataManageEachComponent(componentElement, "wra", "dataweaponwra", "null",entityGuid,weaponGuid,weaponId,userId);
            directInsertdataManageEachComponent(componentElement, "damageability", "dataweapondamageability", "null",entityGuid,weaponGuid,weaponId,userId);
        }
        if (entityType.equals("facility")) {
            HashMap<String, String> entity = getBasicDataDao.getFacilityOverallData(entityGuid,"admin");
            String facilityGuid = UUID.randomUUID().toString();
            Integer facilityId = null;
            String[] args = value.split(valueRegex);
            String[] str = column.split(",");
            // 转换成map
            Map map = new HashMap();
            for (int i=0; i< args.length;i++) {
                map.put(str[i],args[i].toString().replaceAll("'",""));
            }
            DatafacilityDO datafacilityDO = new DatafacilityDO();
            BeanUtils.populate(datafacilityDO, map);
            //数据为新数据，导入该数据，导入为私有数据
            if (null == entity) {
                datafacilityDO.setCreateUser(userId);
                facilityGuid = datafacilityDO.getGuid();
                insertBasicDataDao.insertFacilityOverallData(datafacilityDO);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(entity.get("createUser"))){
                    facilityGuid = datafacilityDO.getGuid();
                    datafacilityDO.setUpdateUser(userId);
                    updateBasicDataDao.updateFacilityOverallData(datafacilityDO);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if( !"admin".equals(entity.get("createUser")) && !userId.equals(entity.get("createUser"))){
                    datafacilityDO.setId(null);
                    datafacilityDO.setGuid(facilityGuid);
                    datafacilityDO.setCreateUser(userId);
                    insertBasicDataDao.insertFacilityOverallData(datafacilityDO);
                    facilityId = datafacilityDO.getId();
                }
            }
            directInsertdataManageEachComponent(componentElement, "sensor", "datafacilitysensors", "datasensor",entityGuid,facilityGuid,facilityId,userId);
            directInsertdataManageEachComponent(componentElement, "mount", "datafacilitymounts", "datamount",entityGuid,facilityGuid,facilityId,userId);
            directInsertdataManageEachComponent(componentElement, "magazine", "datafacilitymagazines", "datamagazine",entityGuid,facilityGuid,facilityId,userId);
            directInsertdataManageEachComponent(componentElement, "comm", "datafacilitycomms", "datacomm",entityGuid,facilityGuid,facilityId,userId);
            directInsertdataManageEachComponent(componentElement, "signature", "datafacilitysignatures", "null",entityGuid,facilityGuid,facilityId,userId);
            directInsertdataManageEachComponent(componentElement, "fuel", "datafacilityfuel", "datafuel",entityGuid,facilityGuid,facilityId,userId);
            directInsertdataManageEachComponent(componentElement, "dockingfacility", "datafacilitydockingfacilities", "datadockingfacility",entityGuid,facilityGuid,facilityId,userId);
            directInsertdataManageEachComponent(componentElement, "aircraftfacility", "datafacilityaircraftfacilities", "dataaircraftfacility",entityGuid,facilityGuid,facilityId,userId);
        }
    }

    /**
     * @param componentElement 实体Element
     * @param componentName    实体名称
     * @param RsTable          实体组件中间关系表
     * @param CTable           组件表
     * @param mapper           组件mapper对象
     * @author 邓康欣
     * @date 20200903
     * @description 直接插入组件数据
     */
    private void directInsertEachComponent(Element componentElement, String componentName, String RsTable,
                                           String CTable, String userId) throws Exception {

        if (null != componentElement.element(componentName + "s")) {
            List<Element> componentElementList = componentElement.element(componentName + "s").elements(componentName);
            for (Element eachComponent : componentElementList) {
                String eachRS = eachComponent.element("relationshipValue").getText();
                String eachRSColumn = eachComponent.element("relationshipColumn").getText().replaceAll("`","");
                String isAoutIncrement = importDao.selectIsAoutIncrement(RsTable.toUpperCase());
                // 查询导入
                importDao.directInsert(RsTable.toUpperCase(), eachRSColumn.toUpperCase(), eachRS,isAoutIncrement==null?"":"1");

                if (null != CTable) {
                    // 有组件的总体数据
                    String componentGuid = eachComponent.attribute("GUID").getValue();

                    HashMap<String, String> map = new HashMap<>();
                    String componentIsInsertValue = judgeComponentIsInsert(componentName, componentGuid);

                    //没有新增过的组件
                    if (componentIsInsertValue == null) {
                        //传感器
                        if ("sensor".equals(componentName)) {
                            map = getBasicDataDao.getSensorOverallData(componentGuid,"admin");
                        }
                        //挂架
                        else if ("mount".equals(componentName)) {
                            map = getBasicDataDao.getMountOverallData(componentGuid,"admin");
                        }
                        //挂载
                        else if ("loadout".equals(componentName)) {
                            map = getBasicDataDao.getLoadoutOverallData(componentGuid,"admin");
                        }
                        //通信/数据链数据
                        else if ("comm".equals(componentName)) {
                            map = getBasicDataDao.getCommOverallData(componentGuid,"admin");
                        }
                        //推进系统
                        else if ("propulsion".equals(componentName)) {
                            map = getBasicDataDao.getPropulsionOverallData(componentGuid,"admin");
                        }
                        //战斗部
                        else if ("warhead".equals(componentName)) {
                            map = getBasicDataDao.getWarheadOverallData(componentGuid,"admin");
                        }
                        //燃油
                        else if ("fuel".equals(componentName)) {
                            map = getBasicDataDao.getFuelOverallData(componentGuid,"admin");
                        }
                        //航空保障
                        else if ("aircraftfacility".equals(componentName)) {
                            map = getBasicDataDao.getAircraftFacilitiesOverallData(componentGuid,"admin");
                        } else if ("magazine".equals(componentName)) {
                            map = getBasicDataDao.getMagazineOverallData(componentGuid,userId);
                        } else if ("dockingfacility".equals(componentName)) {
                            map = getBasicDataDao.getDockingFacilitiesOverallData(componentGuid,"admin");
                        } else if ("weaponrecord".equals(componentName) || "magazineweapon".equals(componentName)) {
                            map = getBasicDataDao.getWeaponRecordOverallData(componentGuid,"admin");
                        }


                        if (null == map) {
                            String isAoutIncrement2 = importDao.selectIsAoutIncrement(CTable.toUpperCase());
                            // 组件不存在，避免重复插入数据
                            String eachOD = eachComponent.element("overallDataValue").getText();
                            String eachODColumn = eachComponent.element("overallDataColumn").getText();
                            importDao.directInsert(CTable.toUpperCase(), eachODColumn.toUpperCase(), eachOD,isAoutIncrement2==""?"":"1");
                            //将插入过的组件记录，第二次不插入
                            saveComponentId(componentName,componentGuid,componentGuid);

                            if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                                // 多个武器记录可能对应一个武器，不可重复插入
                                String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                                HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                                if (null == dw) {
                                    String isAoutIncrement1 = importDao.selectIsAoutIncrement("DATAWEAPON");
                                    // 武器不存在
                                    String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                                    String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText();
                                    importDao.directInsert("DATAWEAPON", weaponODColum.toUpperCase(), weaponOD,isAoutIncrement1==""?"":"1");
                                    if (null != eachComponent.element("component")) {
                                        directInsertCC(eachComponent.element("component"), "weapon",userId);
                                    }
                                }
                            } else {
                                if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                        || componentName.equalsIgnoreCase("sensorgroup")) {
                                    // 传感器需要插入真实传感器数据
                                    this.directInsertRealData(eachComponent, "realSensor", "datasensor", "sensor",userId);
                                } else if (componentName.equalsIgnoreCase("warhead")) {
                                    // 战斗部需要插入真实武器数据
                                    this.directInsertRealData(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCC(eachComponent.element("component"), componentName,userId);//*组件的组件*//*
                                }
                            }
                        }

                    }
                }
            }
        }
    }
    /**
     * 组件关系
     * 实体与组件关系，组件的组件关系
     * @param componentElement 实体Element
     * @param componentName    实体名称
     * @param RsTable          实体组件中间关系表
     * @param CTable           组件表
     * @param comGuid          实体guid
     * @param satelliteGuid    新实体体guid
     *@author 徐佩
     *@date 2022/4/12 17:09
     *@param
     *@return void
     */
    private void directInsertCommonEachComponent(Element componentElement, String componentName, String RsTable,
                                               String CTable,String comGuid,String satelliteGuid,String userId) throws Exception {
        String lowerCaseTableName = RsTable.toLowerCase();
        Integer id = null;
        if (null != componentElement.element(componentName + "s")) {
            List<Element> componentElementList = componentElement.element(componentName + "s").elements(componentName);
            for (Element eachComponent : componentElementList) {
                String newGUid = "";
                String eachRS = eachComponent.element("relationshipValue").getText();
                String eachRSColumn = eachComponent.element("relationshipColumn").getText().replaceAll("`","");
                String entityGuid = String.valueOf(eachComponent.attribute("GUID"));
                if(!entityGuid.equals("null")){
                    entityGuid = eachComponent.attribute("GUID").getValue();
                }else{
                    entityGuid = "";
                }
                String[] value = eachRS.split(valueRegex);
                String[] column = eachRSColumn.split(",");
                // 转换成map
                Map map = new HashMap();
                for (int i=0; i < value.length; i++) {
                    map.put(column[i],value[i].toString().replaceAll("'",""));
                }
                String componentnumber = "";
                if(map.containsKey("componentnumber")){
                    componentnumber = map.get("componentnumber").toString();
                }
                String type = "";
                if(map.containsKey("type")){
                    type = map.get("type").toString();
                }
                String codeid = "";
                if(map.containsKey("codeid")){
                    codeid = map.get("codeid").toString();
                }
                String frequency = "";
                if(map.containsKey("frequency")){
                    frequency = map.get("frequency").toString();
                }
                String altitudeband = "";
                if(map.containsKey("altitudeband")){
                    altitudeband = map.get("altitudeband").toString();
                }
                String throttle = "";
                if(map.containsKey("throttle")){
                    throttle = map.get("throttle").toString();
                }
                String mode = "";
                if(map.containsKey("mode")){
                    mode = map.get("mode").toString();
                }

                String createUser = getBasicDataDao.selectCreateUserInfo(RsTable.toUpperCase(),comGuid,entityGuid,componentnumber,type,codeid,frequency,altitudeband,throttle,mode);
                //如果组件表不为空处理组件关系
                if (!"null".equals(CTable)) {
                    // 有组件的总体数据
                    String componentGuid = eachComponent.attribute("GUID").getValue();
                    HashMap<String, String> overallDataMap = new HashMap<>();
                    //传感器
                    if ("sensor".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getSensorOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatasensorDO entity = new DatasensorDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertSensorOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，数据为本人私有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatasensorDO entity = new DatasensorDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateSensorOverallData(entity);
                                id = entity.getId();
                            }
                            //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                            if(!"admin".equals(overallDataMap.get("createUser")) && !userId.equals(overallDataMap.get("createUser"))){
                                DatasensorDO entity = new DatasensorDO();
                                BeanUtils.populate(entity, componentMap);
                                satelliteGuid = UUID.randomUUID().toString();
                                entity.setGuid(satelliteGuid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertSensorOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                id = dataweaponDO.getId();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData1(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData1(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, satelliteGuid,0,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //挂架
                    if ("mount".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getMountOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatamountDO entity = new DatamountDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertMountOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，数据为本人私有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatamountDO entity = new DatamountDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateMountOverallData(entity);
                                id = entity.getId();
                            }
                            //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                            if(!"admin".equals(overallDataMap.get("createUser")) && !userId.equals(overallDataMap.get("createUser"))){
                                DatamountDO entity = new DatamountDO();
                                BeanUtils.populate(entity, componentMap);
                                satelliteGuid = UUID.randomUUID().toString();
                                entity.setGuid(satelliteGuid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertMountOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                id = dataweaponDO.getId();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData1(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData1(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, satelliteGuid,0,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //挂载
                    if ("loadout".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getLoadoutOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DataloadoutDO entity = new DataloadoutDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertLoadoutOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，数据为本人私有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DataloadoutDO entity = new DataloadoutDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateLoadoutOverallData(entity);
                                id = entity.getId();
                            }
                            //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                            if(!"admin".equals(overallDataMap.get("createUser")) && !userId.equals(overallDataMap.get("createUser"))){
                                DataloadoutDO entity = new DataloadoutDO();
                                BeanUtils.populate(entity, componentMap);
                                satelliteGuid = UUID.randomUUID().toString();
                                entity.setGuid(satelliteGuid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertLoadoutOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData1(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData1(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, satelliteGuid,0,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //通信/数据链数据
                    if ("comm".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getCommOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatacommDO component = new DatacommDO();
                            BeanUtils.populate(component, componentMap);
                            component.setCreateUser(userId);
                            component.setUpdateUser(userId);
                            insertBasicDataDao.insertCommOverallData(component);
                            id = component.getId();
                        }else{
                            //guid已存在，数据为本人私有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatacommDO entity = new DatacommDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateCommOverallData(entity);
                                id = entity.getId();
                            }
                            //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                            if(!"admin".equals(overallDataMap.get("createUser")) && !userId.equals(overallDataMap.get("createUser"))){
                                DatacommDO entity = new DatacommDO();
                                satelliteGuid = UUID.randomUUID().toString();
                                BeanUtils.populate(entity, componentMap);
                                satelliteGuid = UUID.randomUUID().toString();
                                entity.setGuid(satelliteGuid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertCommOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData1(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData1(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, satelliteGuid,0,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //推进系统
                    if ("propulsion".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getPropulsionOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatapropulsionDO entity = new DatapropulsionDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertPropulsionOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，数据为本人私有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatapropulsionDO entity = new DatapropulsionDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updatePropulsionOverallData(entity);
                                id = entity.getId();
                            }
                            //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                            if(!"admin".equals(overallDataMap.get("createUser")) && !userId.equals(overallDataMap.get("createUser"))){
                                DatapropulsionDO entity = new DatapropulsionDO();
                                BeanUtils.populate(entity, componentMap);
                                satelliteGuid = UUID.randomUUID().toString();
                                entity.setGuid(satelliteGuid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertPropulsionOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData1(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData1(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, satelliteGuid,0,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //战斗部
                    if ("warhead".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getWarheadOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatawarheadDO entity = new DatawarheadDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertWarheadOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，数据为本人私有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatawarheadDO entity = new DatawarheadDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateWarheadOverallData(entity);
                                id = entity.getId();
                            }
                            //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                            if(!"admin".equals(overallDataMap.get("createUser")) && !userId.equals(overallDataMap.get("createUser"))){
                                DatawarheadDO entity = new DatawarheadDO();
                                BeanUtils.populate(entity, componentMap);
                                satelliteGuid = UUID.randomUUID().toString();
                                entity.setGuid(satelliteGuid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertWarheadOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData1(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData1(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, satelliteGuid,0,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //弹药库
                    if ("magazine".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getMagazineOverallData(componentGuid,userId);
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatamagazineDO entity = new DatamagazineDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertMagazineOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，数据为本人私有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatamagazineDO entity = new DatamagazineDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateMagazineOverallData(entity);
                                id = entity.getId();
                            }
                            //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                            if(!"admin".equals(overallDataMap.get("createUser")) && !userId.equals(overallDataMap.get("createUser"))){
                                DatamagazineDO entity = new DatamagazineDO();
                                BeanUtils.populate(entity, componentMap);
                                satelliteGuid = UUID.randomUUID().toString();
                                entity.setGuid(satelliteGuid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertMagazineOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,0,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData1(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData1(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, satelliteGuid,0,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                }
                //关系表
                directInsertRelation(map,lowerCaseTableName,satelliteGuid,"",createUser == null?"admin":createUser,id,userId);
            }
        }
    }
    /**
     * 组件关系
     * 实体与组件关系，组件的组件关系
     * @param componentElement 实体Element
     * @param componentName    实体名称
     * @param RsTable          实体组件中间关系表
     * @param CTable           组件表
     * @param comGuid          实体guid
     * @param Guid             新实体guid
     * @param entityId         新实体id
     *@author 徐佩
     *@date 2022/4/12 17:09
     *@param
     *@return void
     */
    private void directInsertdataManageEachComponent(Element componentElement, String componentName, String RsTable,
                                                 String CTable,String comGuid,String Guid,Integer entityId,String userId) throws Exception {
        String lowerCaseTableName = RsTable.toLowerCase();
        if (null != componentElement.element(componentName + "s")) {
            List<Element> componentElementList = componentElement.element(componentName + "s").elements(componentName);
            for (Element eachComponent : componentElementList) {
                String newGUid = "";
                String eachRS = eachComponent.element("relationshipValue").getText();
                String eachRSColumn = eachComponent.element("relationshipColumn").getText().replaceAll("`","");
                String entityGuid = String.valueOf(eachComponent.attribute("GUID"));
                if(!entityGuid.equals("null")){
                    entityGuid = eachComponent.attribute("GUID").getValue();
                }else{
                    entityGuid = "";
                }
                String[] value = eachRS.split(valueRegex);
                String[] column = eachRSColumn.split(",");
                // 转换成map
                Map map = new HashMap();
                for (int i=0; i < value.length; i++) {
                    map.put(column[i],value[i].toString().replaceAll("'",""));
                }
                String componentnumber = "";
                if(map.containsKey("componentnumber")){
                    componentnumber = map.get("componentnumber").toString();
                }
                String type = "";
                if(map.containsKey("type")){
                    type = map.get("type").toString();
                }
                String codeid = "";
                if(map.containsKey("codeid")){
                    codeid = map.get("codeid").toString();
                }
                String frequency = "";
                if(map.containsKey("frequency")){
                    frequency = map.get("frequency").toString();
                }
                String altitudeband = "";
                if(map.containsKey("altitudeband")){
                    altitudeband = map.get("altitudeband").toString();
                }
                String throttle = "";
                if(map.containsKey("throttle")){
                    throttle = map.get("throttle").toString();
                }
                String mode = "";
                if(map.containsKey("mode")){
                    mode = map.get("mode").toString();
                }

                String createUser = getBasicDataDao.selectCreateUserInfo(RsTable.toUpperCase(),comGuid,entityGuid,componentnumber,type,codeid,frequency,altitudeband,throttle,mode);
                //如果组件表不为空处理组件关系
                if (!"null".equals(CTable)) {
                    // 有组件的总体数据
                    String componentGuid = eachComponent.attribute("GUID").getValue();
                    HashMap<String, String> overallDataMap = new HashMap<>();
                    Integer id = null;
                    //传感器
                    if ("sensor".equals(componentName)) {

                        overallDataMap = getBasicDataDao.getSensorOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatasensorDO entity = new DatasensorDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertSensorOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，且数据为公有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatasensorDO entity = new DatasensorDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateSensorOverallData(entity);
                                id = entity.getId();
                            }else{
                                DatasensorDO entity = new DatasensorDO();
                                BeanUtils.populate(entity, componentMap);
                                Guid = UUID.randomUUID().toString();
                                entity.setGuid(Guid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertSensorOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                id = dataweaponDO.getId();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1 ,id,userId);
                                }

                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData2(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData2(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, Guid,1,id,userId);//*组件的组件*//*
                            }
                        }

                    }
                    //挂架
                    if ("mount".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getMountOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatamountDO entity = new DatamountDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertMountOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，且数据为公有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatamountDO entity = new DatamountDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateMountOverallData(entity);
                                id = entity.getId();
                            }else{
                                DatamountDO entity = new DatamountDO();
                                BeanUtils.populate(entity, componentMap);
                                Guid = UUID.randomUUID().toString();
                                entity.setGuid(Guid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertMountOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData2(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData2(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, Guid,1,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //挂载
                    if ("loadout".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getLoadoutOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DataloadoutDO entity = new DataloadoutDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertLoadoutOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，且数据为公有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DataloadoutDO entity = new DataloadoutDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateLoadoutOverallData(entity);
                                id = entity.getId();
                            }else{
                                DataloadoutDO entity = new DataloadoutDO();
                                BeanUtils.populate(entity, componentMap);
                                Guid = UUID.randomUUID().toString();
                                entity.setGuid(Guid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertLoadoutOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData2(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData2(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, Guid,1,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //通信/数据链数据
                    if ("comm".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getCommOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatacommDO component = new DatacommDO();
                            BeanUtils.populate(component, componentMap);
                            component.setCreateUser(userId);
                            component.setUpdateUser(userId);
                            insertBasicDataDao.insertCommOverallData(component);
                            id = component.getId();
                        }else{
                            //guid已存在，且数据为公有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatacommDO entity = new DatacommDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateCommOverallData(entity);
                                id = entity.getId();
                            }else{
                                DatacommDO entity = new DatacommDO();
                                BeanUtils.populate(entity, componentMap);
                                Guid = UUID.randomUUID().toString();
                                entity.setGuid(Guid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertCommOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData2(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData2(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, Guid,1,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //推进系统
                    if ("propulsion".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getPropulsionOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatapropulsionDO entity = new DatapropulsionDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertPropulsionOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，且数据为公有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatapropulsionDO entity = new DatapropulsionDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updatePropulsionOverallData(entity);
                                id = entity.getId();
                            }else{
                                DatapropulsionDO entity = new DatapropulsionDO();
                                BeanUtils.populate(entity, componentMap);
                                Guid = UUID.randomUUID().toString();
                                entity.setGuid(Guid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertPropulsionOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData2(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData2(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, Guid,1,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //战斗部
                    if ("warhead".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getWarheadOverallData(componentGuid,"admin");
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatawarheadDO entity = new DatawarheadDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertWarheadOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，且数据为公有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatawarheadDO entity = new DatawarheadDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateWarheadOverallData(entity);
                                id = entity.getId();
                            }else{
                                DatawarheadDO entity = new DatawarheadDO();
                                BeanUtils.populate(entity, componentMap);
                                Guid = UUID.randomUUID().toString();
                                entity.setGuid(Guid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertWarheadOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData2(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData2(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, Guid,1,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                    //弹药库
                    if ("magazine".equals(componentName)) {
                        overallDataMap = getBasicDataDao.getMagazineOverallData(componentGuid,userId);
                        String eachOD = eachComponent.element("overallDataValue").getText();
                        String eachODColumn = eachComponent.element("overallDataColumn").getText().replaceAll("`","");
                        String[] valueArray = eachOD.split(valueRegex);
                        String[] columnArray = eachODColumn.split(",");
                        // 转换成map
                        Map componentMap = new HashMap();
                        for (int i=0; i < valueArray.length; i++) {
                            componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                        }
                        if(null == overallDataMap || overallDataMap.size() == 0){
                            //插入新数据
                            DatamagazineDO entity = new DatamagazineDO();
                            BeanUtils.populate(entity, componentMap);
                            entity.setCreateUser(userId);
                            entity.setUpdateUser(userId);
                            insertBasicDataDao.insertMagazineOverallData(entity);
                            id = entity.getId();
                        }else{
                            //guid已存在，且数据为公有数据，导入覆盖
                            if(userId.equals(overallDataMap.get("createUser"))){
                                DatamagazineDO entity = new DatamagazineDO();
                                BeanUtils.populate(entity, componentMap);
                                entity.setUpdateUser(userId);
                                updateBasicDataDao.updateMagazineOverallData(entity);
                                id = entity.getId();
                            }else{
                                DatamagazineDO entity = new DatamagazineDO();
                                BeanUtils.populate(entity, componentMap);
                                Guid = UUID.randomUUID().toString();
                                entity.setGuid(Guid);
                                entity.setCreateUser(userId);
                                insertBasicDataDao.insertMagazineOverallData(entity);
                                id = entity.getId();
                            }
                        }
                        if ("weaponrecord".equalsIgnoreCase(componentName) || "magazineweapon".equalsIgnoreCase(componentName)) {
                            // 多个武器记录可能对应一个武器，不可重复插入
                            String weaponGuid = eachComponent.attribute("weaponGUID").getValue();
                            HashMap<String, String> dw = getBasicDataDao.getWeaponOverallData(weaponGuid,"admin");
                            // 武器不存在
                            String weaponOD = eachComponent.element("weaponOverallDataValue").getText();
                            String weaponODColum = eachComponent.element("weaponOverallDataColumn").getText().replaceAll("`","");
                            String[] args = weaponOD.split(",");
                            String[] str = weaponODColum.split(",");
                            // 转换成map
                            Map weaponMap = new HashMap();
                            for (int i=0; i< args.length;i++) {
                                weaponMap.put(str[i],args[i].toString().replaceAll("'",""));
                            }
                            DataweaponDO dataweaponDO = new DataweaponDO();
                            BeanUtils.populate(dataweaponDO, weaponMap);
                            if (null == dw) {
                                dataweaponDO.setCreateUser(userId);
                                weaponGuid = dataweaponDO.getGuid();
                                insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                id = dataweaponDO.getId();
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }else{
                                //guid已存在，数据为本人私有数据，导入覆盖
                                if(userId.equals(dw.get("createUser"))){
                                    weaponGuid = dataweaponDO.getGuid();
                                    dataweaponDO.setUpdateUser(userId);
                                    updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                                if( !"admin".equals(dw.get("createUser")) && !userId.equals(dw.get("createUser"))){
                                    dataweaponDO.setId(null);
                                    dataweaponDO.setGuid(weaponGuid);
                                    dataweaponDO.setCreateUser(userId);
                                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                                    id = dataweaponDO.getId();
                                }
                                if (null != eachComponent.element("component")) {
                                    directInsertCompentInfo(eachComponent.element("component"), "weapon",entityGuid, weaponGuid,1,id,userId);
                                }
                            }
                        } else {
                            if (componentName.equalsIgnoreCase("sensor") || componentName.equalsIgnoreCase("director")
                                    || componentName.equalsIgnoreCase("sensorgroup")) {
                                // 传感器需要插入真实传感器数据
                                this.directInsertRealData2(eachComponent, "realSensor", "datasensor", "sensor",userId);
                            } else if (componentName.equalsIgnoreCase("warhead")) {
                                // 战斗部需要插入真实武器数据
                                this.directInsertRealData2(eachComponent, "realWeapon", "dataweapon", "weapon",userId);
                            }
                            //查看组件的组件
                            if (null != eachComponent.element("component")) {
                                directInsertCompentInfo(eachComponent.element("component"), componentName,entityGuid, Guid,1,id,userId);//*组件的组件*//*
                            }
                        }
                    }
                }
                //关系表
                directInsertRelation(map,lowerCaseTableName,Guid,"",createUser == null?"admin":createUser,entityId,userId);
            }
        }
    }
    /**
     * 插入关系表
     *@author 徐佩
     *@date 2022/4/13 14:07
     *@param map 实体/组件数据
     *@param tableName 表名
     *@param newGuid 新实体guid
     *@param entityGuid 实体里组件guid
     *@return void
    */
    private void directInsertRelation(Map map, String tableName,String newGuid,String entityGuid,String createUser,Integer entityId,String userId) throws Exception {

        // 传感器、目标指示器
        if (tableName.matches("^\\w*"+sensors+"$") || tableName.matches("^\\w*"+directors+"$")) {
            SensorComponentDO component = new SensorComponentDO();
            BeanUtils.populate(component, map);
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);

            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertSensorComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateSensorComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertSensorComponentData(tableName.toUpperCase(),component);
                }
            }
        }
        // 通信数据链
        if (tableName.matches("^\\w*"+comms+"$")) {
            CommComponentDO component = new CommComponentDO();
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
            BeanUtils.populate(component, map);

            if(null == createUser){
                component.setGuid(newGuid);
                component.setCreateUser(userId);
                component.setComponentnumber(componentNumber+1);
                insertBasicDataDao.insertCommComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateCommComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setComponentnumber(componentNumber+1);
                    insertBasicDataDao.insertCommComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 挂架
        if (tableName.matches("^\\w*"+mounts+"$")) {
            MountComponentDO component = new MountComponentDO();
            BeanUtils.populate(component, map);
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertMountComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateMountComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertMountComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 挂载方案
        if (tableName.matches("^\\w*"+loadouts+"$")) {
            LoadoutComponentDO component = new LoadoutComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertLoadoutComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateLoadoutComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertLoadoutComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        //信号特征
        if(tableName.matches("^\\w*"+signatures+"$")){
            SignatureComponentDO component = new SignatureComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertSignatureComponentData(tableName.toUpperCase(),component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateSignatureComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertSignatureComponentData(tableName.toUpperCase(),component);
                }
            }
        }
        // 属性
        if (tableName.matches("^\\w*"+codes+"$")) {
            CodeComponentDO component = new CodeComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertCodeComponentData(tableName.toUpperCase(),component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateCodeComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertCodeComponentData(tableName.toUpperCase(),component);
                }
            }
        }
        // 推进系统
        if (tableName.matches("^\\w*"+propulsion+"$")) {
            PropulsionComponentDO component = new PropulsionComponentDO();
            BeanUtils.populate(component, map);
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertPropulsionComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updatePropulsionComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertPropulsionComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 燃油
        if (tableName.matches("^\\w*"+fuel+"$")) {
            FuelComponentDO component = new FuelComponentDO();
            BeanUtils.populate(component,map);
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertFuelComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateFuelComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertFuelComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 航空保障设施
        if (tableName.matches("^\\w*"+aircraftfacilities+"$")) {
            AircraftfacilityComponentDO component = new AircraftfacilityComponentDO();
            BeanUtils.populate(component, map);
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertAircraftFacilityComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateAircraftFacilityComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertAircraftFacilityComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 弹药库
        if (tableName.matches("^\\w*"+magazines+"$")) {
            MagazineComponentDO component = new MagazineComponentDO();
            BeanUtils.populate(component, map);
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertMagazineComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateMagazineComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertMagazineComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 目标
        if (tableName.matches("^\\w*"+targets+"$")) {
            TargetComponentDO component = new TargetComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertTargetComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateTargetComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertTargetComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 战斗部
        if (tableName.matches("^\\w*"+warheads+"$")) {
            WarheadComponentDO component = new WarheadComponentDO();
            BeanUtils.populate(component, map);
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertWarheadComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateWarheadComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWarheadComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 停靠设施
        if (tableName.matches("^\\w*"+dockingfacilities+"$")) {
            DockingfacilityComponentDO component = new DockingfacilityComponentDO();
            BeanUtils.populate(component, map);
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertDockingFacilityComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateDockingFacilityComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertDockingFacilityComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 使用规则
        if (tableName.matches("^\\w*"+wra+"$")) {
            WraComponentDO component = new WraComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertWraComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateWraComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWraComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 武器毁伤能力
        if (tableName.matches("^\\w*"+weapondamageability+"$")) {
            DamageabilityComponentDO component = new DamageabilityComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertWeapondamageabilityComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateWeapondamageabilityComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWeapondamageabilityComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 能力
        if (tableName.matches("^\\w*"+capabilities+"$")) {
            CapabilityComponentDO component = new CapabilityComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertCapabilityComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateCapabilityComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
//                    component.setId(Integer.valueOf(entityId));
//                    component.setId(null);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertCapabilityComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 雷达照射频率、搜索和跟踪频率
        if (tableName.matches("^\\w*"+frequencyilluminate+"$") ||
                tableName.matches("^\\w*"+frequencysearchandtrack+"$")) {
            FrequencyComponentDO component = new FrequencyComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertFrequencyComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateFrequencyComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertFrequencyComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 传感器组
        if (tableName.matches("^\\w*"+sensorgroups+"$")) {
            SensorgroupComponentDO component = new SensorgroupComponentDO();
            BeanUtils.populate(component, map);
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertSensorGroupComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateSensorGroupComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertSensorGroupComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 电子侦察
        if (tableName.matches("^\\w*"+electronicreconnaissancerability+"$")) {
            EleabilityComponentDO component = new EleabilityComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 探测能力
        if (tableName.matches("^\\w*"+detectability+"$")) {
            DetectAbilityComponentDO component = new DetectAbilityComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertDetectAbilityComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateDetectAbilityComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertDetectAbilityComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 雷达辐射特征
        if (tableName.matches("^\\w*"+radarradiateopmodefeature+"$")) {
            RadarradiatefeatureComponentDO component = new RadarradiatefeatureComponentDO();
            BeanUtils.populate(component,map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertRadarradiatefeatureComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateRadarradiatefeatureComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertRadarradiatefeatureComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 通信链辐射特征
        if (tableName.matches("^\\w*"+commradiateopmodefeature+"$")) {
            CommradiatefeatureComponentDO component = new CommradiatefeatureComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertCommradiatefeatureComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updateCommradiatefeatureComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertCommradiatefeatureComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 性能
        if (tableName.matches("^\\w*"+performance+"$")) {
            PerformanceComponentDO component = new PerformanceComponentDO();
            BeanUtils.populate(component, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == createUser){
                component.setCreateUser(userId);
                insertBasicDataDao.insertPerformanceComponentData(tableName.toUpperCase(), component);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(createUser)){
                    component.setUpdateUser(userId);
                    updateBasicDataDao.updatePerformanceComponentData(tableName.toUpperCase(),component);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(createUser) && !userId.equals(createUser)){
                    component.setId(entityId);
                    component.setGuid(newGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertPerformanceComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        //挂载及挂载方案设置弹药库，先添加武器记录后添加关系表
        if (tableName.matches("^\\w*"+weapons+"$")) {
            String user = getBasicDataDao.selectCreateUserInfo("DATAWEAPONRECORD",map.get("guid").toString(),map.get("componentguid").toString(),"","","","","","","");
            String recordGuid = UUID.randomUUID().toString();
            WeaponRecordComponentDO recordComponentDO = new WeaponRecordComponentDO();
            BeanUtils.populate(recordComponentDO, map);
            //数据为新数据，导入该数据，导入为私有数据
            if(null == user){
                recordComponentDO.setCreateUser(userId);
                insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);
            }else{
                //guid已存在，数据为本人私有数据，导入覆盖
                if(userId.equals(user)){
                    recordComponentDO.setUpdateUser(userId);
                    updateBasicDataDao.updateWeaponRecordComponentData(recordComponentDO);
                }
                //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                if(!"admin".equals(user) && !userId.equals(user)){
                    // 先插入武器记录
                    recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(map.get("componentid"))));
                    recordComponentDO.setComponentguid(String.valueOf(map.get("componentguid")));
                    recordComponentDO.setGuid(recordGuid);
                    // 用于获取自增id
                    recordComponentDO.setId(null);
                    recordComponentDO.setCreateUser(userId);
                    recordComponentDO.setUpdateUser(userId);
                    insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);
                }
            }
                if (tableName.matches("^\\w*"+loadoutweapons+"$")) {
                    LoadoutweaponComponentDO component = new LoadoutweaponComponentDO();
                    BeanUtils.populate(component, map);
                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
                    if(null == createUser){
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertLoadoutweapondComponentData(tableName.toUpperCase(), component);
                    }else{
                        //guid已存在，数据为本人私有数据，导入覆盖
                        if(userId.equals(createUser)){
                            component.setUpdateUser(userId);
                            updateBasicDataDao.updateLoadoutweapondComponentData(tableName.toUpperCase(), component);
                        }
                        //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                        if(!"admin".equals(createUser) && !userId.equals(createUser)){
                            component.setComponentnumber(componentNumber+1);
                            component.setComponentid(recordComponentDO.getId());
                            component.setComponentguid(recordGuid);
                            component.setId(entityId);
                            component.setGuid(newGuid);
                            component.setCreateUser(userId);
                            component.setUpdateUser(userId);
                            insertBasicDataDao.insertLoadoutweapondComponentData(tableName.toUpperCase(), component);
                        }
                    }

                } else {
                    WeaponComponentDO component = new WeaponComponentDO();
                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), newGuid);
                    BeanUtils.populate(component, map);
                    if(null == createUser){
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertWeaponComponentData(tableName.toUpperCase(), component);
                    }else{
                        //guid已存在，数据为本人私有数据，导入覆盖
                        if(userId.equals(createUser)){
                            component.setUpdateUser(userId);
                            updateBasicDataDao.updateWeapondComponentData(tableName.toUpperCase(), component);
                        }
                        //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                        if(!"admin".equals(createUser) && !userId.equals(createUser)){
                            component.setComponentnumber(componentNumber+1);
//                            component.setId(entityId);
                            component.setGuid(newGuid);
                            component.setComponentguid(recordGuid);
                            component.setComponentid(recordComponentDO.getId());
                            component.setCreateUser(userId);
                            component.setUpdateUser(userId);
                            insertBasicDataDao.insertWeaponComponentData(tableName.toUpperCase(), component);
                        }
                    }
                }
        }
    }
    /**
     * 插入组件信息
     *@author 徐佩
     *@date 2022/4/14 14:23
     *@param
     *@return void
    */
    private void directInsertCompentInfo(Element ccElement, String componentName,String entityGuid, String satelliteGuid,Integer flag,Integer entityId,String userId) throws Exception {
        //管理员导入
        if(flag == 1){
            if (componentName.equals("sensor") || componentName.equals("director") || componentName.equals("sensorgroup")) {
                directInsertdataManageEachComponent(ccElement, "sensorCode", "datasensorcodes", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "capability", "datasensorcapabilities", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "frequencyilluminate", "datasensorfrequencyilluminate", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "frequencysearchandtrack", "datasensorfrequencysearchandtrack", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "sensorDetectAbility", "datasensordetectability", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "radarRadiateFeature", "dataradarradiateopmodefeature", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "sensorElectronicReconnaissancerAbility", "datasensorelectronicreconnaissancerability", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "sensorgroup", "datasensorsensorgroups", "datasensor",entityGuid, satelliteGuid,entityId,userId);
            } else if (componentName.equals("comm")) {
                directInsertdataManageEachComponent(ccElement, "capability", "datacommcapabilities", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "director", "datacommdirectors", "datasensor",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "commRadiateFeature", "datacommradiateopmodefeature", "null",entityGuid, satelliteGuid,entityId,userId);
            } else if (componentName.equals("propulsion")) {
                directInsertdataManageEachComponent(ccElement, "performance", "datapropulsionperformance", "null",entityGuid, satelliteGuid,entityId,userId);
            } else if (componentName.equals("magazine")) {
                directInsertdataManageEachComponent(ccElement, "weaponrecord", "datamagazineweapons", "dataweaponrecord",entityGuid, satelliteGuid,entityId,userId);
            } else if (componentName.equals("loadout")) {
                directInsertdataManageEachComponent(ccElement, "weaponrecord", "dataloadoutweapons", "dataweaponrecord",entityGuid, satelliteGuid,entityId,userId);
            } else if (componentName.equals("mount")) {
                directInsertdataManageEachComponent(ccElement, "sensor", "datamountsensors", "datasensor",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "comm", "datamountcomms", "datacomm",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "director", "datamountdirectors", "datasensor",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "weaponrecord", "datamountweapons", "dataweaponrecord",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "magazineweapon", "datamountmagazineweapons", "dataweaponrecord",entityGuid, satelliteGuid,entityId,userId);
            } else if ("weapon".equalsIgnoreCase(componentName)) {
                directInsertdataManageEachComponent(ccElement, "sensor", "dataweaponsensors", "datasensor",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "target", "dataweapontargets", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "warhead", "dataweaponwarheads", "datawarhead",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "comm", "dataweaponcomms", "datacomm",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "director", "dataweapondirectors", "datasensor",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "signature", "dataweaponsignatures", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "code", "dataweaponcodes", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "propulsion", "dataweaponpropulsion", "datapropulsion",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "fuel", "dataweaponfuel", "datafuel",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "wra", "dataweaponwra", "null",entityGuid, satelliteGuid,entityId,userId);
                directInsertdataManageEachComponent(ccElement, "damageability", "dataweapondamageability", "null",entityGuid, satelliteGuid,entityId,userId);
            }
        }else{
            if (componentName.equals("sensor") || componentName.equals("director") || componentName.equals("sensorgroup")) {
                directInsertCommonEachComponent(ccElement, "sensorCode", "datasensorcodes", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "capability", "datasensorcapabilities", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "frequencyilluminate", "datasensorfrequencyilluminate", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "frequencysearchandtrack", "datasensorfrequencysearchandtrack", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "sensorDetectAbility", "datasensordetectability", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "radarRadiateFeature", "dataradarradiateopmodefeature", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "sensorElectronicReconnaissancerAbility", "datasensorelectronicreconnaissancerability", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "sensorgroup", "datasensorsensorgroups", "datasensor",entityGuid, satelliteGuid,userId);
            } else if (componentName.equals("comm")) {
                directInsertCommonEachComponent(ccElement, "capability", "datacommcapabilities", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "director", "datacommdirectors", "datasensor",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "commRadiateFeature", "datacommradiateopmodefeature", "null",entityGuid, satelliteGuid,userId);
            } else if (componentName.equals("propulsion")) {
                directInsertCommonEachComponent(ccElement, "performance", "datapropulsionperformance", "null",entityGuid, satelliteGuid,userId);
            } else if (componentName.equals("magazine")) {
                directInsertCommonEachComponent(ccElement, "weaponrecord", "datamagazineweapons", "dataweaponrecord",entityGuid, satelliteGuid,userId);
            } else if (componentName.equals("loadout")) {
                directInsertCommonEachComponent(ccElement, "weaponrecord", "dataloadoutweapons", "dataweaponrecord",entityGuid, satelliteGuid,userId);
            } else if (componentName.equals("mount")) {
                directInsertCommonEachComponent(ccElement, "sensor", "datamountsensors", "datasensor",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "comm", "datamountcomms", "datacomm",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "director", "datamountdirectors", "datasensor",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "weaponrecord", "datamountweapons", "dataweaponrecord",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "magazineweapon", "datamountmagazineweapons", "dataweaponrecord",entityGuid, satelliteGuid,userId);
            } else if ("weapon".equalsIgnoreCase(componentName)) {
                directInsertCommonEachComponent(ccElement, "sensor", "dataweaponsensors", "datasensor",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "target", "dataweapontargets", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "warhead", "dataweaponwarheads", "datawarhead",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "comm", "dataweaponcomms", "datacomm",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "director", "dataweapondirectors", "datasensor",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "signature", "dataweaponsignatures", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "code", "dataweaponcodes", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "propulsion", "dataweaponpropulsion", "datapropulsion",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "fuel", "dataweaponfuel", "datafuel",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "wra", "dataweaponwra", "null",entityGuid, satelliteGuid,userId);
                directInsertCommonEachComponent(ccElement, "damageability", "dataweapondamageability", "null",entityGuid, satelliteGuid,userId);
            }
        }


    }

    private void directInsertCC(Element ccElement, String componentName,String userId) throws Exception {
        if (componentName.equals("sensor") || componentName.equals("director") || componentName.equals("sensorgroup")) {
            directInsertEachComponent(ccElement, "sensorCode", "datasensorcodes", null,userId);
            directInsertEachComponent(ccElement, "capability", "datasensorcapabilities", null,userId);
            directInsertEachComponent(ccElement, "frequencyilluminate", "datasensorfrequencyilluminate", null,userId);
            directInsertEachComponent(ccElement, "frequencysearchandtrack", "datasensorfrequencysearchandtrack", null,userId);
            directInsertEachComponent(ccElement, "sensorDetectAbility", "datasensordetectability", null,userId);
            directInsertEachComponent(ccElement, "radarRadiateFeature", "dataradarradiateopmodefeature", null,userId);
            directInsertEachComponent(ccElement, "sensorElectronicReconnaissancerAbility", "datasensorelectronicreconnaissancerability", null,userId);
            directInsertEachComponent(ccElement, "sensorgroup", "datasensorsensorgroups", "datasensor",userId);
        } else if (componentName.equals("comm")) {
            directInsertEachComponent(ccElement, "capability", "datacommcapabilities", null,userId);
            directInsertEachComponent(ccElement, "director", "datacommdirectors", "datasensor",userId);
            directInsertEachComponent(ccElement, "commRadiateFeature", "datacommradiateopmodefeature", null,userId);
        } else if (componentName.equals("propulsion")) {
            directInsertEachComponent(ccElement, "performance", "datapropulsionperformance", null,userId);
        } else if (componentName.equals("magazine")) {
            directInsertEachComponent(ccElement, "weaponrecord", "datamagazineweapons", "dataweaponrecord",userId);
        } else if (componentName.equals("loadout")) {
            directInsertEachComponent(ccElement, "weaponrecord", "dataloadoutweapons", "dataweaponrecord",userId);
        } else if (componentName.equals("mount")) {
            directInsertEachComponent(ccElement, "sensor", "datamountsensors", "datasensor",userId);
            directInsertEachComponent(ccElement, "comm", "datamountcomms", "datacomm",userId);
            directInsertEachComponent(ccElement, "director", "datamountdirectors", "datasensor",userId);
            directInsertEachComponent(ccElement, "weaponrecord", "datamountweapons", "dataweaponrecord",userId);
            directInsertEachComponent(ccElement, "magazineweapon", "datamountmagazineweapons", "dataweaponrecord",userId);
        } else if ("weapon".equalsIgnoreCase(componentName)) {
            directInsertEachComponent(ccElement, "sensor", "dataweaponsensors", "datasensor",userId);
            directInsertEachComponent(ccElement, "target", "dataweapontargets", null,userId);
            directInsertEachComponent(ccElement, "warhead", "dataweaponwarheads", "datawarhead",userId);
            directInsertEachComponent(ccElement, "comm", "dataweaponcomms", "datacomm",userId);
            directInsertEachComponent(ccElement, "director", "dataweapondirectors", "datasensor",userId);
            directInsertEachComponent(ccElement, "signature", "dataweaponsignatures", null,userId);
            directInsertEachComponent(ccElement, "code", "dataweaponcodes", null,userId);
            directInsertEachComponent(ccElement, "propulsion", "dataweaponpropulsion", "datapropulsion",userId);
            directInsertEachComponent(ccElement, "fuel", "dataweaponfuel", "datafuel",userId);
            directInsertEachComponent(ccElement, "wra", "dataweaponwra", null,userId);
            directInsertEachComponent(ccElement, "damageability", "dataweapondamageability", null,userId);
        }

    }

    /**
     * @return double类型进度条值
     * @author 邓康欣
     * @date 20201125
     * @description 获取进度条的值
     */
    public double getProgressValue() {
        return processTime;
    }

    /**
     * @param element       真实Element父节点
     * @param realName      真实组件名称
     * @param tableName     表名
     * @param componentName 组件名称
     * @param mapper        组件mapper对象
     * @author 邓康欣
     * @date 20201211
     * @description 插入真实数据，比如真实传感器、真实武器数据
     */
    public void directInsertRealData(Element element, String realName, String tableName, String componentName, String userId) throws Exception {
        Element realSensorElement = element.element(realName);
        if (null != realSensorElement) {
            Object result = null;
            if ("sensor".equals(componentName)) {
                result = getBasicDataDao.getSensorOverallData(realSensorElement.attributeValue("GUID"),"admin");
            } else if ("weapon".equals(componentName)) {
                result = getBasicDataDao.getWeaponOverallData(realSensorElement.attributeValue("GUID"),"admin");
            }
            if (null == result) {
                // 真实组件没被插入过
                // 递归调用，真实传感器也是伪装传感器
                this.directInsertRealData(realSensorElement, realName, tableName, componentName,userId);
                String realOD = realSensorElement.element("overallDataValue").getText();
                String realODColumn = realSensorElement.element("overallDataColumn").getText();
                String isAoutIncrement = importDao.selectIsAoutIncrement(tableName.toUpperCase());
                importDao.directInsert(tableName.toUpperCase(), realODColumn.toUpperCase(), realOD,isAoutIncrement==null?"":"1");
                // 插入组件的组件
                if (null != realSensorElement.element("component")) {
                    directInsertCC(realSensorElement.element("component"), componentName,userId);
                }
            }
        }
    }

    /**
     * @param element       真实Element父节点
     * @param realName      真实组件名称
     * @param tableName     表名
     * @param componentName 组件名称
     * @param mapper        组件mapper对象
     * @author 邓康欣
     * @date 20201211
     * @description 插入真实数据，比如真实传感器、真实武器数据 -- 普通用户
     */
    public void directInsertRealData1(Element element, String realName, String tableName, String componentName, String userId) throws Exception {
        Element realSensorElement = element.element(realName);
        if (null != realSensorElement) {
            HashMap<String, String> result = null;
            if ("sensor".equals(componentName)) {
                result = getBasicDataDao.getSensorOverallData(realSensorElement.attributeValue("GUID"),"admin");
            } else if ("weapon".equals(componentName)) {
                result = getBasicDataDao.getWeaponOverallData(realSensorElement.attributeValue("GUID"),"admin");
            }
            if (null == result) {
                // 真实组件没被插入过
                // 递归调用，真实传感器也是伪装传感器
                this.directInsertRealData1(realSensorElement, realName, tableName, componentName,userId);
                String realOD = realSensorElement.element("overallDataValue").getText();
                String realODColumn = realSensorElement.element("overallDataColumn").getText().replaceAll("`","");
                String[] valueArray = realOD.split(",");
                String[] columnArray = realODColumn.split(",");
                String newguid = "";
                String entityGuid = String.valueOf(realSensorElement.attribute("GUID"));
                if(!entityGuid.equals("null")){
                    entityGuid = realSensorElement.attribute("GUID").getValue();
                }else{
                    entityGuid = "";
                }
                Integer id = null;
                // 转换成map
                Map componentMap = new HashMap();
                for (int i=0; i < valueArray.length; i++) {
                    componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                }
                if ("sensor".equals(componentName)) {
                    //插入新数据
                    DatasensorDO entity = new DatasensorDO();
                    BeanUtils.populate(entity, componentMap);
                    entity.setCreateUser(userId);
                    entity.setUpdateUser(userId);
                    newguid = entity.getGuid();
                    insertBasicDataDao.insertSensorOverallData(entity);
                    id = entity.getId();
                }else{
                    DataweaponDO dataweaponDO = new DataweaponDO();
                    BeanUtils.populate(dataweaponDO, componentMap);
                    dataweaponDO.setCreateUser(userId);
                    newguid = dataweaponDO.getGuid();
                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                    id = dataweaponDO.getId();
                }
                // 插入组件的组件
                if (null != realSensorElement.element("component")) {
                    directInsertCompentInfo(realSensorElement.element("component"), componentName,entityGuid, newguid,0,id,userId);//*组件的组件*//*
                }
            }else{
                this.directInsertRealData1(realSensorElement, realName, tableName, componentName,userId);
                String entityGuid = String.valueOf(realSensorElement.attribute("GUID"));
                if(!entityGuid.equals("null")){
                    entityGuid = realSensorElement.attribute("GUID").getValue();
                }else{
                    entityGuid = "";
                }
                String newguid = "";
                Integer id = null;
                String realOD = realSensorElement.element("overallDataValue").getText();
                String realODColumn = realSensorElement.element("overallDataColumn").getText().replaceAll("`","");
                String[] valueArray = realOD.split(",");
                String[] columnArray = realODColumn.split(",");
                // 转换成map
                Map componentMap = new HashMap();
                for (int i=0; i < valueArray.length; i++) {
                    componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                }
                if ("sensor".equals(componentName)) {
                    if(userId.equals(result.get("createUser"))){
                        DatasensorDO entity = new DatasensorDO();
                        BeanUtils.populate(entity, componentMap);
                        entity.setUpdateUser(userId);
                        updateBasicDataDao.updateSensorOverallData(entity);
                        id = entity.getId();
                    }
                    //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                    if(!"admin".equals(result.get("createUser")) && !userId.equals(result.get("createUser"))){
                        DatasensorDO entity = new DatasensorDO();
                        BeanUtils.populate(entity, componentMap);
                        newguid = UUID.randomUUID().toString();
                        entity.setGuid(newguid);
                        entity.setCreateUser(userId);
                        insertBasicDataDao.insertSensorOverallData(entity);
                        id = entity.getId();
                    }
                }else{
                    //guid已存在，数据为本人私有数据，导入覆盖
                    if(userId.equals(result.get("createUser"))){
                        DataweaponDO dataweaponDO = new DataweaponDO();
                        BeanUtils.populate(dataweaponDO, componentMap);
                        dataweaponDO.setUpdateUser(userId);
                        updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                        id = dataweaponDO.getId();
                    }
                    //guid已存在，数据为他人私有数据，复制数据导入，并为本人私有数据
                    if( !"admin".equals(result.get("createUser")) && !userId.equals(result.get("createUser"))){
                        DataweaponDO dataweaponDO = new DataweaponDO();
                        BeanUtils.populate(dataweaponDO, componentMap);
                        dataweaponDO.setId(null);
                        newguid = UUID.randomUUID().toString();
                        dataweaponDO.setGuid(newguid);
                        dataweaponDO.setCreateUser(userId);
                        insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                        id = dataweaponDO.getId();
                    }
                }
                // 插入组件的组件
                if (null != realSensorElement.element("component")) {
                    directInsertCompentInfo(realSensorElement.element("component"), componentName,entityGuid, newguid,0,id,userId);//*组件的组件*//*
                }
            }
        }
    }
    /**
     * @param element       真实Element父节点
     * @param realName      真实组件名称
     * @param tableName     表名
     * @param componentName 组件名称
     * @param mapper        组件mapper对象
     * @author 邓康欣
     * @date 20201211
     * @description 插入真实数据，比如真实传感器、真实武器数据 -- 管理员
     */
    public void directInsertRealData2(Element element, String realName, String tableName, String componentName, String userId) throws Exception {
        Element realSensorElement = element.element(realName);
        if (null != realSensorElement) {
            HashMap<String, String> result = null;
            if ("sensor".equals(componentName)) {
                result = getBasicDataDao.getSensorOverallData(realSensorElement.attributeValue("GUID"),"admin");
            } else if ("weapon".equals(componentName)) {
                result = getBasicDataDao.getWeaponOverallData(realSensorElement.attributeValue("GUID"),"admin");
            }
            if (null == result) {
                // 真实组件没被插入过
                // 递归调用，真实传感器也是伪装传感器
                this.directInsertRealData2(realSensorElement, realName, tableName, componentName,userId);
                String realOD = realSensorElement.element("overallDataValue").getText();
                String realODColumn = realSensorElement.element("overallDataColumn").getText().replaceAll("`","");
                String[] valueArray = realOD.split(",");
                String[] columnArray = realODColumn.split(",");
                String newguid = "";
                String entityGuid = String.valueOf(realSensorElement.attribute("GUID"));
                if(!entityGuid.equals("null")){
                    entityGuid = realSensorElement.attribute("GUID").getValue();
                }else{
                    entityGuid = "";
                }
                Integer id = null;
                // 转换成map
                Map componentMap = new HashMap();
                for (int i=0; i < valueArray.length; i++) {
                    componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                }
                if ("sensor".equals(componentName)) {
                    //插入新数据
                    DatasensorDO entity = new DatasensorDO();
                    BeanUtils.populate(entity, componentMap);
                    entity.setCreateUser(userId);
                    entity.setUpdateUser(userId);
                    newguid = entity.getGuid();
                    insertBasicDataDao.insertSensorOverallData(entity);
                    id = entity.getId();
                }else{
                    DataweaponDO dataweaponDO = new DataweaponDO();
                    BeanUtils.populate(dataweaponDO, componentMap);
                    dataweaponDO.setCreateUser(userId);
                    newguid = dataweaponDO.getGuid();
                    insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                    id = dataweaponDO.getId();
                }
                // 插入组件的组件
                if (null != realSensorElement.element("component")) {
                    directInsertCompentInfo(realSensorElement.element("component"), componentName,entityGuid, newguid,1,id,userId);//*组件的组件*//*
                }
            }else{
                this.directInsertRealData1(realSensorElement, realName, tableName, componentName,userId);
                String entityGuid = String.valueOf(realSensorElement.attribute("GUID"));
                if(!entityGuid.equals("null")){
                    entityGuid = realSensorElement.attribute("GUID").getValue();
                }else{
                    entityGuid = "";
                }
                String newguid = "";
                String realOD = realSensorElement.element("overallDataValue").getText();
                String realODColumn = realSensorElement.element("overallDataColumn").getText().replaceAll("`","");
                String[] valueArray = realOD.split(valueRegex);
                String[] columnArray = realODColumn.split(",");
                Integer id = null;
                // 转换成map
                Map componentMap = new HashMap();
                for (int i=0; i < valueArray.length; i++) {
                    componentMap.put(columnArray[i],valueArray[i].toString().replaceAll("'",""));
                }
                if ("sensor".equals(componentName)) {
                    //guid已存在，且数据为公有数据，导入覆盖
                    if(userId.equals(result.get("createUser"))){
                        DatasensorDO entity = new DatasensorDO();
                        BeanUtils.populate(entity, componentMap);
                        entity.setUpdateUser(userId);
                        updateBasicDataDao.updateSensorOverallData(entity);
                        id = entity.getId();
                    }else{
                        DatasensorDO entity = new DatasensorDO();
                        BeanUtils.populate(entity, componentMap);
                        newguid = UUID.randomUUID().toString();
                        entity.setGuid(newguid);
                        entity.setCreateUser(userId);
                        insertBasicDataDao.insertSensorOverallData(entity);
                        id = entity.getId();
                    }

                }else{
                    //guid已存在，且数据为公有数据，导入覆盖
                    if(userId.equals(result.get("createUser"))){
                        DataweaponDO dataweaponDO = new DataweaponDO();
                        BeanUtils.populate(dataweaponDO, componentMap);
                        dataweaponDO.setUpdateUser(userId);
                        updateBasicDataDao.updateWeaponOverallData(dataweaponDO);
                        id = dataweaponDO.getId();
                    }else{
                        DataweaponDO dataweaponDO = new DataweaponDO();
                        BeanUtils.populate(dataweaponDO, componentMap);
                        dataweaponDO.setId(null);
                        newguid = UUID.randomUUID().toString();
                        dataweaponDO.setGuid(newguid);
                        dataweaponDO.setCreateUser(userId);
                        insertBasicDataDao.insertWeaponOverallData(dataweaponDO);
                        id = dataweaponDO.getId();
                    }
                }
                // 插入组件的组件
                if (null != realSensorElement.element("component")) {
                    directInsertCompentInfo(realSensorElement.element("component"), componentName,entityGuid, newguid,1,id,userId);//*组件的组件*//*
                }
            }
        }
    }

    /**
     * 格式化数据
     *@author 徐佩
     *@date 2022/3/8 19:48
     *@param
     *@return java.util.List<java.lang.String>
    */
    private List<String> dataPattern(String data){
        List<String> list = new ArrayList<>();
        String expression = "[\\\\'](.*?)[\\\\']|[0-9]+\\.\\d{1,3}|[0-9]+";
        Pattern pattern = Pattern.compile(expression);
        Matcher matcher = pattern.matcher(data);
        while (matcher.find()){
            list.add(matcher.group(0).replaceAll("'",""));
        }
        return list;
    }

    public void setDatasensorgroupMapper(DatasensorgroupMapper datasensorgroupMapper) {
        this.datasensorgroupMapper = datasensorgroupMapper;
    }

    public void setDatasensorelectronicreconnaissancerabilityMapper(DatasensorelectronicreconnaissancerabilityMapper datasensorelectronicreconnaissancerabilityMapper) {
        this.datasensorelectronicreconnaissancerabilityMapper = datasensorelectronicreconnaissancerabilityMapper;
    }

    public void setDatapropulsionperformanceMapper(DatapropulsionperformanceMapper datapropulsionperformanceMapper) {
        this.datapropulsionperformanceMapper = datapropulsionperformanceMapper;
    }

    public void setDatacommextendattributeMapper(DatacommextendattributeMapper datacommextendattributeMapper) {
        this.datacommextendattributeMapper = datacommextendattributeMapper;
    }

    public void setDatacommcapabilitiesMapper(DatacommcapabilitiesMapper datacommcapabilitiesMapper) {
        this.datacommcapabilitiesMapper = datacommcapabilitiesMapper;
    }

    public void setDataradarradiateopmodefeatureMapper(DataradarradiateopmodefeatureMapper dataradarradiateopmodefeatureMapper) {
        this.dataradarradiateopmodefeatureMapper = dataradarradiateopmodefeatureMapper;
    }

    public void setDatasensordetectabilityMapper(DatasensordetectabilityMapper datasensordetectabilityMapper) {
        this.datasensordetectabilityMapper = datasensordetectabilityMapper;
    }

    public void setDatawarheadMapper(DatawarheadMapper datawarheadMapper) {
        this.datawarheadMapper = datawarheadMapper;
    }

    public void setDatadockingfacilityMapper(DatadockingfacilityMapper datadockingfacilityMapper) {
        this.datadockingfacilityMapper = datadockingfacilityMapper;
    }

    public void setDatamagazineMapper(DatamagazineMapper datamagazineMapper) {
        this.datamagazineMapper = datamagazineMapper;
    }

    public void setDataaircraftfacilityMapper(DataaircraftfacilityMapper dataaircraftfacilityMapper) {
        this.dataaircraftfacilityMapper = dataaircraftfacilityMapper;
    }

    public void setDatafuelMapper(DatafuelMapper datafuelMapper) {
        this.datafuelMapper = datafuelMapper;
    }

    public void setDatapropulsionMapper(DatapropulsionMapper datapropulsionMapper) {
        this.datapropulsionMapper = datapropulsionMapper;
    }

    public void setDatacommMapper(DatacommMapper datacommMapper) {
        this.datacommMapper = datacommMapper;
    }

    public void setDataloadoutMapper(DataloadoutMapper dataloadoutMapper) {
        this.dataloadoutMapper = dataloadoutMapper;
    }

    public void setDatamountMapper(DatamountMapper datamountMapper) {
        this.datamountMapper = datamountMapper;
    }

    public void setDatasensorMapper(DatasensorMapper datasensorMapper) {
        this.datasensorMapper = datasensorMapper;
    }

    public void setDataweaponrecordMapper(DataweaponrecordMapper dataweaponrecordMapper) {
        this.dataweaponrecordMapper = dataweaponrecordMapper;
    }

    public void setDataweaponMapper(DataweaponMapper dataweaponMapper) {
        this.dataweaponMapper = dataweaponMapper;
    }

    public DatasensorgroupMapper getDatasensorgroupMapper() {
        return datasensorgroupMapper;
    }

    public DatasensorelectronicreconnaissancerabilityMapper getDatasensorelectronicreconnaissancerabilityMapper() {
        return datasensorelectronicreconnaissancerabilityMapper;
    }

    public DatapropulsionperformanceMapper getDatapropulsionperformanceMapper() {
        return datapropulsionperformanceMapper;
    }

    public DatacommextendattributeMapper getDatacommextendattributeMapper() {
        return datacommextendattributeMapper;
    }

    public DatacommcapabilitiesMapper getDatacommcapabilitiesMapper() {
        return datacommcapabilitiesMapper;
    }

    public DataradarradiateopmodefeatureMapper getDataradarradiateopmodefeatureMapper() {
        return dataradarradiateopmodefeatureMapper;
    }

    public DatasensordetectabilityMapper getDatasensordetectabilityMapper() {
        return datasensordetectabilityMapper;
    }

    public DatawarheadMapper getDatawarheadMapper() {
        return datawarheadMapper;
    }

    public DatadockingfacilityMapper getDatadockingfacilityMapper() {
        return datadockingfacilityMapper;
    }

    public DatamagazineMapper getDatamagazineMapper() {
        return datamagazineMapper;
    }

    public DataaircraftfacilityMapper getDataaircraftfacilityMapper() {
        return dataaircraftfacilityMapper;
    }

    public DatafuelMapper getDatafuelMapper() {
        return datafuelMapper;
    }

    public DatapropulsionMapper getDatapropulsionMapper() {
        return datapropulsionMapper;
    }

    public DatacommMapper getDatacommMapper() {
        return datacommMapper;
    }

    public DataloadoutMapper getDataloadoutMapper() {
        return dataloadoutMapper;
    }

    public DatamountMapper getDatamountMapper() {
        return datamountMapper;
    }

    public DatasensorMapper getDatasensorMapper() {
        return datasensorMapper;
    }

    public DataweaponrecordMapper getDataweaponrecordMapper() {
        return dataweaponrecordMapper;
    }

    public DataweaponMapper getDataweaponMapper() {
        return dataweaponMapper;
    }

    public String getValueRegex() {
        return valueRegex;
    }

    public void setValueRegex(String valueRegex) {
        this.valueRegex = valueRegex;
    }
}