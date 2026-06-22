package com.hsfw.pmbasicdata.service.impl;

import com.alibaba.excel.EasyExcel;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.base.*;
import com.hsfw.dbmodule.dao.base.component.*;
import com.hsfw.dbmodule.dao.base.entity.DatasatelliteMapper;
import com.hsfw.dbmodule.dao.base.entity.DataweaponMapper;
import com.hsfw.dbmodule.dao.base.linetable.loadout.DataloadoutweaponsMapper;
import com.hsfw.dbmodule.dao.base.linetable.loadoutMissionProfile.EnumLoadoutMissionProfileMapper;
import com.hsfw.dbmodule.dao.base.linetable.magazine.DatamagazineweaponsMapper;
import com.hsfw.dbmodule.dao.base.linetable.mount.DatamountmagazineweaponsMapper;
import com.hsfw.dbmodule.dao.base.linetable.mount.DatamountweaponsMapper;
import com.hsfw.dbmodule.dao.base.linetable.propulsion.DatapropulsionperformanceMapper;
import com.hsfw.dbmodule.dao.base.linetable.satellite.DatasatellitecommsMapper;
import com.hsfw.dbmodule.dao.base.linetable.satellite.DatasatellitesensorsMapper;
import com.hsfw.dbmodule.dao.base.linetable.satellite.DatasatellitesignaturesMapper;
import com.hsfw.dbmodule.dao.base.linetable.sensor.*;
import com.hsfw.dbmodule.dao.base.linetable.ship.DatashipsignaturesMapper;
import com.hsfw.dbmodule.dao.base.linetable.weapon.*;
import com.hsfw.dbmodule.entity.SatelliteRootsDO;
import com.hsfw.dbmodule.entity.base.*;
import com.hsfw.dbmodule.entity.base.linetable.magazine.Datamagazineweapons;
import com.hsfw.dbmodule.entity.base.linetable.sensor.Datasensorcodes;
import com.hsfw.dbmodule.entity.base.linetable.weapon.Dataweaponsignatures;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.InsertBasicDataService;
import com.hsfw.pmbasicdata.utils.GlobalFinalData;
import com.hsfw.pmbasicdata.utils.JsonUtils;
import com.hsfw.pmbasicdata.utils.SingleVolBasicData;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.beanutils.Converter;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Pattern;

import static java.math.BigDecimal.ROUND_HALF_DOWN;

/**
 * @author 邓康欣
 * @date 20200928
 * @description 针对基础数据的相关增加操作
 * */
@Service
public class InsertBasicDataServiceImpl implements InsertBasicDataService {
    /**
     * 表名
     * */
    String dataaircraft = "dataaircraft";
    String dataship = "dataship";
    String datasubmarine = "datasubmarine";
    String datafacility = "datafacility";
    String datasatellite = "datasatellite";
    String dataweapon = "dataweapon";
    String datasensor = "datasensor";
    String datacomm = "datacomm";
    String datapropulsion = "datapropulsion";
    String datawarhead = "datawarhead";
    String datamagazine = "datamagazine";
    String dataloadout = "dataloadout";
    String datamount = "datamount";
    String datasatelliteorbits = "datasatelliteorbits";
    String dataweaponrecord = "dataweaponrecord";
    String enumloadoutmissionprofile = "enumloadoutmissionprofile";
    String DATASENSORCAPABILITIES = "datasensorcapabilities";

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
    String weapontoweaponprofile = "weapontoweaponprofile";
    @Autowired
    JWTUtil jwtUtil;


    private String setDataGapValue;

    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    UpdateBasicDataDao updateBasicDataDao;
    @Autowired
    DeleteBasicDataDao deleteBasicDataDao;
    @Autowired
    InsertBasicDataDao insertBasicDataDao;
    @Autowired
    SingleVolBasicData singleVolBasicData;
    @Autowired
    DatasensorMapper datasensorMapper;
    @Autowired
    DatamountMapper datamountMapper;
    @Autowired
    DatacommMapper datacommMapper;
    @Autowired
    DataloadoutMapper dataloadoutMapper;
    @Autowired
    DatapropulsionMapper datapropulsionMapper;
    @Autowired
    DatamagazineMapper datamagazineMapper;
    @Autowired
    DatawarheadMapper datawarheadMapper;
    @Autowired
    DatasensorgroupMapper datasensorgroupMapper;
    @Autowired
    DatasensordetectabilityMapper datasensordetectabilityMapper;
    @Autowired
    DatasensorelectronicreconnaissancerabilityMapper datasensorelectronicreconnaissancerabilityMapper;
    @Autowired
    DataradarradiateopmodefeatureMapper dataradarradiateopmodefeatureMapper;
    @Autowired
    DatapropulsionperformanceMapper datapropulsionperformanceMapper;
    @Autowired
    DataweaponcodesMapper dataweaponcodesMapper;
    @Autowired
    DataweaponrecordMapper dataweaponrecordMapper;
    @Autowired
    EnumLoadoutMissionProfileMapper enumLoadoutMissionProfileMapper;
    @Autowired
    DatasensorcodesMapper datasensorcodesMapper;
    @Autowired
    DatasensorcapabilitiesMapper datasensorcapabilitiesMapper;
    @Autowired
    DatasensorfrequencyilluminateMapper datasensorfrequencyilluminateMapper;
    @Autowired
    DatasensorfrequencysearchandtrackMapper datasensorfrequencysearchandtrackMapper;
    @Autowired
    DatamagazineweaponsMapper datamagazineweaponsMapper;
    @Autowired
    DataweaponsensorsMapper dataweaponsensorsMapper;
    @Autowired
    DataweapontargetsMapper dataweapontargetsMapper;
    @Autowired
    DataweaponwarheadsMapper dataweaponwarheadsMapper;
    @Autowired
    DataweaponcommsMapper dataweaponcommsMapper;
    @Autowired
    DataweapondirectorsMapper dataweapondirectorsMapper;
    @Autowired
    DataweaponsignaturesMapper dataweaponsignaturesMapper;
    @Autowired
    DataweaponpropulsionMapper dataweaponpropulsionMapper;
    @Autowired
    DataweaponfuelMapper dataweaponfuelMapper;
    @Autowired
    DataweaponwraMapper dataweaponwraMapper;
    @Autowired
    DataweapondamageabilityMapper dataweapondamageabilityMapper;
    @Autowired
    DataloadoutweaponsMapper dataloadoutweaponsMapper;
    @Autowired
    DatamountweaponsMapper datamountweaponsMapper;
    @Autowired
    DatamountmagazineweaponsMapper datamountmagazineweaponsMapper;
    @Autowired
    DatasatellitesensorsMapper datasatellitesensorsMapper;
    @Autowired
    DatasatelliteMapper datasatelliteMapper;
    @Autowired
    DatasatellitecommsMapper datasatellitecommsMapper;
    @Autowired
    DatasatellitesignaturesMapper datasatellitesignaturesMapper;
    @Autowired
    DatashipsignaturesMapper datashipsignaturesMapper;
    @Autowired
    DataweaponMapper dataweaponMapper;
    @Autowired
    DataRelationDao dataRelationDao;
    @Autowired
    DataweaponprofileDao dataweaponprofileDao;
    @Autowired
    BaseEntityDirDao baseEntityDirDao;
    @Autowired
    SensorTypeRoleRelationDao sensorTypeRoleRelationDao;
    @Autowired
    ImportDao importDao;

    String ordernum = "ordernum";
    /**
     * @author 邓康欣
     * @date 20200813
     * @description 新增功能，根据表名和数据插入数据库
     * @param tableName 表名
     * @param orbitGuid 卫星guid
     * @param orbitId 卫星id
     * @param data 插入的数据
     * @return 插入操作成功与否
     */
    @Override
    public Boolean insertData(String tableName, String orbitGuid, Integer orbitId, String data) throws Exception {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        // 把前台传过来的string类型数据转成数组
        ArrayList<Object> dataList = JsonUtils.getObjectMapper().readValue(data, ArrayList.class);
        if (dataList.size() > 0 ) {
            Boolean setDataGap = Boolean.parseBoolean(setDataGapValue);
            String entityGuid;
            String isAoutIncrement = importDao.selectIsAoutIncrement(tableName.toUpperCase());
            if (setDataGap) {
                // 客户用的情况——id从两百万开始自增；guid随机生成
                entityGuid = UUID.randomUUID().toString();
                updateBasicDataDao.updateIdAutoColumnValue(tableName.toUpperCase(), 2000000,isAoutIncrement==null?"":"1");
            } else {
                // 自用——id从表中最大id值+1开始自增、guid使用特定的规则
                Integer maxId = getBasicDataDao.getMaxId(tableName.toUpperCase()) + 1;
                updateBasicDataDao.updateIdAutoColumnValue(tableName.toUpperCase(), maxId,isAoutIncrement==null?"":"1");
//                entityGuid = singleVolBasicData.generateGuid(tableName, maxId);
                entityGuid = UUID.randomUUID().toString();
            }

            // 插入实体/组件的总体数据并返回id编号，用于后面的组件插入
            int entityId = this.insertOverallData(tableName, orbitGuid, orbitId, entityGuid, (HashMap)dataList.get(0),userId);

            // 组件的数据插入
            for (int i = 1; i < dataList.size(); i++) {
                HashMap<String, Object> componentMap = (HashMap)dataList.get(i);
                List<Object> componentDataList = (List)componentMap.get("tableData");
                if (componentDataList.size() > 0) {
                    this.insertComponentData(String.valueOf(componentMap.get("tableType")), entityGuid, entityId, componentDataList,userId);
                }
            }

            return true;
        }

        return false;
    }
    /**
     * @author 邓康欣
     * @date 20200813
     * @description 新增功能，根据表名和数据插入数据库
     * @param tableName 表名
     * @param orbitGuid 卫星guid
     * @param orbitId 卫星id
     * @param entityGuid 实体guid编号
     * @param overallMap 实体/组件总体数据
     * @return 插入操作成功与否
     */
    private int insertOverallData(String tableName, String orbitGuid, Integer orbitId, String entityGuid, HashMap overallMap,String userId) throws Exception{
        int entityId = 0;
        HashMap<String, String> map = (HashMap)overallMap.get("tableData");
        if (datasatelliteorbits.equalsIgnoreCase(tableName)) {
            ConvertUtils.register(new Converter() {
                @Override
                public Object convert(Class type, Object value) {
                    try {
                        String dateStr = value.toString();
                        SimpleDateFormat format;
                        Boolean isRegre = Pattern.matches("^[0-9]{4}\\-[0-9]{2}\\-[0-9]{2}T[0-9]{2}:[0-9]{2}:[0-9]{2}.[0-9]{3}Z$", dateStr);
                        if (isRegre) {
                            format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                        } else {
                            format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                        }
                        // 先转成BKG东8区时间,因为前台传过来的是UTC国际通用时间
                        format.setTimeZone(TimeZone.getTimeZone("GBK"));

                        return format.parse(dateStr);
                    } catch (java.text.ParseException e) {
                        e.printStackTrace();
                    }
                    return null;
                }
            }, Date.class);
            DatasatelliteorbitsDO entity = new DatasatelliteorbitsDO();
            // 由map转成JavaBean对象
            BeanUtils.populate(entity, map);
            // 两行根数做处理
            if ("".equals(map.get("tle1")) || "".equals(map.get("tle2")) || "-".equals(map.get("tle1"))
                    || "-".equals(map.get("tle2"))) {
                entity.setTle("-");
            } else {
                entity.setTle(map.get("tle1") + "\r\n" + map.get("tle2"));
            }

            entity.setGuid(orbitGuid);
            entity.setId(orbitId);
            // 取表中已存在的最大ComponentNumber值
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), orbitGuid);
            // 根据表中最大值加1得到一个新的ComponentNumber
            entity.setComponentnumber(componentNumber+1);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            insertBasicDataDao.insertSatelliteorbitOverallData(entity);
        } else if (datasensor.equalsIgnoreCase(tableName)) {
            DatasensorDO entity = new DatasensorDO();
            BeanUtils.populate(entity, map);
            // 伪装类型传感器的处理
            if ("true".equals(String.valueOf(map.get("masqueradeas")).toLowerCase())) {
                // 是伪装类型传感器，则把masqueradeas赋值为key为realSensorName的值
                entity.setMasqueradeas(Integer.valueOf(String.valueOf(map.get("realsensorid"))));
                entity.setMasqueradeasguid(String.valueOf(map.get("realsensorguid")));
            } else {
                entity.setMasqueradeas(1001);
            }
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            insertBasicDataDao.insertSensorOverallData(entity);
            entityId = entity.getId();
        } else if (datacomm.equalsIgnoreCase(tableName)) {
            DatacommDO entity = new DatacommDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            insertBasicDataDao.insertCommOverallData(entity);
            entityId = entity.getId();
        } else if (datapropulsion.equalsIgnoreCase(tableName)) {
            DatapropulsionDO entity = new DatapropulsionDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            insertBasicDataDao.insertPropulsionOverallData(entity);
            entityId = entity.getId();
        } else if (datawarhead.equalsIgnoreCase(tableName)) {
            DatawarheadDO entity = new DatawarheadDO();
            BeanUtils.populate(entity, map);
            // 武器类型战斗部特殊处理
            if ("5002".equals(String.valueOf(map.get("type")))) {
                // 是武器类型战斗部
                entity.setDamagepoints(Double.valueOf(String.valueOf(map.get("realweaponid"))));
                entity.setDamagepointsguid(String.valueOf(map.get("realweaponguid")));
            }
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            insertBasicDataDao.insertWarheadOverallData(entity);
            entityId = entity.getId();
        } else if (datamagazine.equalsIgnoreCase(tableName)) {
            DatamagazineDO entity = new DatamagazineDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            insertBasicDataDao.insertMagazineOverallData(entity);
            entityId = entity.getId();
        } else if (dataloadout.equalsIgnoreCase(tableName)) {
            DataloadoutDO entity = new DataloadoutDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            insertBasicDataDao.insertLoadoutOverallData(entity);
            entityId = entity.getId();
        } else if (datamount.equalsIgnoreCase(tableName)) {
            DatamountDO entity = new DatamountDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            insertBasicDataDao.insertMountOverallData(entity);
            entityId = entity.getId();
        } else if (enumloadoutmissionprofile.equalsIgnoreCase(tableName)) {
            EnumloadoutmissionprofileDO entity = new EnumloadoutmissionprofileDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            insertBasicDataDao.insertMissionProfileOverallData(entity);
            entityId = entity.getId();
        } else {
            // 只有六大实体才有图片的操作，单独分出来
            if (dataaircraft.equalsIgnoreCase(tableName)) {
                DataaircraftDO entity = new DataaircraftDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }

                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertAircraftOverallData(entity);
                // id为自增，插入后赋值到对象的id属性中，取出来用于插入实体和组件的关系数据
                entityId = entity.getId();
            } else if (dataship.equalsIgnoreCase(tableName)) {
                DatashipDO entity = new DatashipDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }

                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertShipOverallData(entity);
                entityId = entity.getId();
            } else if (datasubmarine.equalsIgnoreCase(tableName)) {
                DatasubmarineDO entity = new DatasubmarineDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }

                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertSubmarineOverallData(entity);
                entityId = entity.getId();
            } else if (datafacility.equalsIgnoreCase(tableName)) {
                DatafacilityDO entity = new DatafacilityDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }

                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertFacilityOverallData(entity);
                entityId = entity.getId();
            } else if (datasatellite.equalsIgnoreCase(tableName)) {
                DatasatelliteDO entity = new DatasatelliteDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }

                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertSatelliteOverallData(entity);
                entityId = entity.getId();
            } else if (dataweapon.equalsIgnoreCase(tableName)) {
                DataweaponDO entity = new DataweaponDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }

                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertWeaponOverallData(entity);
                entityId = entity.getId();
            }

            // 插入实体图片
            ImageDO imageDO = new ImageDO();
            imageDO.setGuid(entityGuid);
            imageDO.setId(entityId);
            // base64转byte[]
            byte[] entityImage = Base64.decodeBase64(overallMap.get("entityImage").toString().trim());
            imageDO.setImage(entityImage);
            imageDO.setId(entityId);
            imageDO.setCreateUser(userId);
            insertBasicDataDao.insertImage(GlobalFinalData.imageTableMap.get(tableName.toLowerCase()).toUpperCase(), imageDO);
        }
        return entityId;
    }
    /**
     * @author 邓康欣
     * @date 20200813
     * @description 新增功能，根据表名和数据插入数据库
     * @param tableName 表名
     * @param orbitGuid 卫星guid
     * @param orbitId 卫星id
     * @param entityGuid 实体guid编号
     * @param overallMap 实体/组件总体数据
     * @return 插入操作成功与否
     */
    public int insertPrivateOverallData(String tableName, String orbitGuid, Integer orbitId, String entityGuid, HashMap overallMap,Integer isApply,String oldGuid,String userId) throws Exception{
        int entityId = 0;
        HashMap<String, String> map = (HashMap)overallMap.get("tableData");
        if (datasatelliteorbits.equalsIgnoreCase(tableName)) {
            ConvertUtils.register(new Converter() {
                @Override
                public Object convert(Class type, Object value) {
                    try {
                        String dateStr = value.toString();
                        SimpleDateFormat format;
                        Boolean isRegre = Pattern.matches("^[0-9]{4}\\-[0-9]{2}\\-[0-9]{2}T[0-9]{2}:[0-9]{2}:[0-9]{2}.[0-9]{3}Z$", dateStr);
                        if (isRegre) {
                            format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
                        } else {
                            format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                        }
                        // 先转成BKG东8区时间,因为前台传过来的是UTC国际通用时间
                        format.setTimeZone(TimeZone.getTimeZone("GBK"));

                        return format.parse(dateStr);
                    } catch (java.text.ParseException e) {
                        e.printStackTrace();
                    }
                    return null;
                }
            }, Date.class);
            DatasatelliteorbitsDO entity = new DatasatelliteorbitsDO();
            // 由map转成JavaBean对象
            BeanUtils.populate(entity, map);
            // 两行根数做处理
            if ("".equals(map.get("tle1")) || "".equals(map.get("tle2")) || "-".equals(map.get("tle1"))
                    || "-".equals(map.get("tle2"))) {
                entity.setTle("-");
            } else {
                entity.setTle(map.get("tle1") + "\r\n" + map.get("tle2"));
            }

            Map<String,Object> datasatelliteMap = datasatelliteMapper.selectByGuid(orbitGuid);
            List datasatelliteList = new ArrayList();
            datasatelliteList.add(datasatelliteMap);
            Map<String,Object> satelliteMap = this.addsatellite(entityGuid,datasatelliteList,userId);
            // 取表中已存在的最大ComponentNumber值
            Integer componentNumber = null;
            if(satelliteMap != null){
                entity.setGuid(satelliteMap.get("orbitGuid").toString());
                entity.setId(Integer.valueOf(satelliteMap.get("orbitId").toString()));
                componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), satelliteMap.get("orbitGuid").toString());
            }else{
                entity.setGuid(orbitGuid);
                entity.setId(orbitId);
                componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), orbitGuid);
            }
            // 根据表中最大值加1得到一个新的ComponentNumber
            entity.setComponentnumber(componentNumber+1);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            if(isApply ==1){
                HashMap<String, String> overallData = getBasicDataDao.getSatelliteOverallData(oldGuid,"admin");
                entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
            }
            insertBasicDataDao.insertSatelliteorbitOverallData(entity);
            entityId = entity.getId();
        } else if (datasensor.equalsIgnoreCase(tableName)) {
            DatasensorDO entity = new DatasensorDO();
            BeanUtils.populate(entity, map);
            // 伪装类型传感器的处理
            if ("true".equals(String.valueOf(map.get("masqueradeas")).toLowerCase())) {
                // 是伪装类型传感器，则把masqueradeas赋值为key为realSensorName的值
                entity.setMasqueradeas(Integer.valueOf(String.valueOf(map.get("realsensorid"))));
                entity.setMasqueradeasguid(String.valueOf(map.get("realsensorguid")));
                // 处理伪装传感器复制问题
                SensorComponentDO component = new SensorComponentDO();
                Map<String,Object> datasensorMap = datasensorMapper.selectByGuid(String.valueOf(map.get("realsensorguid")));
                String newGuid1 = this.addSensor(component,(HashMap) datasensorMap,tableName,entityGuid,entityId,userId,datasensorMap,0);
                Map<String,Object> map1 = datasensorgroupMapper.selectByGuid(entity.getGuid(),"","");
                if(map1 != null && !map1.get("masqueradeasguid").toString().equals(null)){
                    Map<String,Object> map2 = datasensorMapper.selectByGuid(map1.get("componentguid").toString());
                    SensorComponentDO component1 = new SensorComponentDO();
                    tableName = "datasensorsensorgroups";
                    String guid = this.addSensor(component1,(HashMap) datasensorMap,tableName,newGuid1,entityId,userId,map2,2);
                    Map<String,Object> sensorMap = datasensorMapper.selectByGuid(guid);
                    DatasensorDO datasensorDO = new DatasensorDO();
                    datasensorDO.setGuid(sensorMap.get("guid").toString());
                    datasensorDO.setMasqueradeas(Integer.valueOf(sensorMap.get("id").toString()));
                    datasensorDO.setMasqueradeasguid(sensorMap.get("guid").toString());
                    updateBasicDataDao.updateSensorOverallData(datasensorDO);
                }
            } else {
                entity.setMasqueradeas(1001);
            }
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            if(isApply ==1){
                HashMap<String, String> overallData = getBasicDataDao.getSensorOverallData(oldGuid,"admin");
                entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
            }
            insertBasicDataDao.insertSensorOverallData(entity);
            entityId = entity.getId();
        } else if (datacomm.equalsIgnoreCase(tableName)) {
            DatacommDO entity = new DatacommDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            if(isApply ==1){
                HashMap<String, String> overallData = getBasicDataDao.getCommOverallData(oldGuid,"admin");
                entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
            }
            insertBasicDataDao.insertCommOverallData(entity);
            entityId = entity.getId();
        } else if (datapropulsion.equalsIgnoreCase(tableName)) {
            DatapropulsionDO entity = new DatapropulsionDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            if(isApply ==1){
                HashMap<String, String> overallData = getBasicDataDao.getPropulsionOverallData(oldGuid,"admin");
                entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
            }
            insertBasicDataDao.insertPropulsionOverallData(entity);
            entityId = entity.getId();
        } else if (datawarhead.equalsIgnoreCase(tableName)) {
            DatawarheadDO entity = new DatawarheadDO();
            BeanUtils.populate(entity, map);
            // 武器类型战斗部特殊处理
            if ("5002".equals(String.valueOf(map.get("type")))) {
                //查询真实武器是不是私有数据
                Map<String,Object> dataweaponMap = dataweaponMapper.selectByGuid(String.valueOf(map.get("realweaponguid")));
                List list = new ArrayList();
                list.add(dataweaponMap);
                Map<String,Object>  realWeaponMap =  this.realWeaponGuid(entityGuid, list,userId);
                // realWeaponMap为空武器已是公有数据，使用原有真实武器dbid，否则使用新dbid。
                if(realWeaponMap != null && realWeaponMap.size() > 0){
                    // 是武器类型战斗部
                    entity.setDamagepoints(Double.valueOf(String.valueOf(realWeaponMap.get("realweaponid"))));
                    entity.setDamagepointsguid(String.valueOf(realWeaponMap.get("realweaponguid")));
                }else{
                    // 是武器类型战斗部
                    entity.setDamagepoints(Double.valueOf(String.valueOf(map.get("realweaponid"))));
                    entity.setDamagepointsguid(String.valueOf(map.get("realweaponguid")));
                }
            }
            if(isApply ==1){
                HashMap<String, String> overallData = getBasicDataDao.getWarheadOverallData(oldGuid,"admin");
                entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
            }
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            insertBasicDataDao.insertWarheadOverallData(entity);
            entityId = entity.getId();
        } else if (datamagazine.equalsIgnoreCase(tableName)) {
            DatamagazineDO entity = new DatamagazineDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            if(isApply ==1){
                HashMap<String, String> overallData = getBasicDataDao.getMagazineOverallData(oldGuid,"admin");
                entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
            }
            insertBasicDataDao.insertMagazineOverallData(entity);
            entityId = entity.getId();
        } else if (dataloadout.equalsIgnoreCase(tableName)) {
            DataloadoutDO entity = new DataloadoutDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            if(isApply ==1){
                HashMap<String, String> overallData = getBasicDataDao.getLoadoutOverallData(oldGuid,"admin");
                entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
            }
            insertBasicDataDao.insertLoadoutOverallData(entity);
            entityId = entity.getId();
        } else if (datamount.equalsIgnoreCase(tableName)) {
            DatamountDO entity = new DatamountDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            if(isApply ==1){
                HashMap<String, String> overallData = getBasicDataDao.getMountOverallData(oldGuid,"admin");
                entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
            }
            insertBasicDataDao.insertMountOverallData(entity);
            entityId = entity.getId();
        } else if (enumloadoutmissionprofile.equalsIgnoreCase(tableName)) {
            EnumloadoutmissionprofileDO entity = new EnumloadoutmissionprofileDO();
            BeanUtils.populate(entity, map);
            entity.setGuid(entityGuid);
            entity.setCreateUser(userId);
            entity.setUpdateUser(userId);
            if(isApply ==1){
                HashMap<String, String> overallData = getBasicDataDao.getMissionProfileOverallData(oldGuid,"admin");
                entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
            }
            insertBasicDataDao.insertMissionProfileOverallData(entity);
            entityId = entity.getId();
        } else {
            // 只有六大实体才有图片的操作，单独分出来
            if (dataaircraft.equalsIgnoreCase(tableName)) {
                DataaircraftDO entity = new DataaircraftDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }
                if(isApply ==1){
                    HashMap<String, String> overallData = getBasicDataDao.getAircraftOverallData(oldGuid,"admin");
                    entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
                }
                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertAircraftOverallData(entity);
                // id为自增，插入后赋值到对象的id属性中，取出来用于插入实体和组件的关系数据
                entityId = entity.getId();
            } else if (dataship.equalsIgnoreCase(tableName)) {
                DatashipDO entity = new DatashipDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }
                if(isApply ==1){
                    HashMap<String, String> overallData = getBasicDataDao.getShipOverallData(oldGuid,"admin");
                    entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
                }
                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertShipOverallData(entity);
                entityId = entity.getId();
            } else if (datasubmarine.equalsIgnoreCase(tableName)) {
                DatasubmarineDO entity = new DatasubmarineDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }
                if(isApply ==1){
                    HashMap<String, String> overallData = getBasicDataDao.getSubmarineOverallData(oldGuid,"admin");
                    entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
                }
                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertSubmarineOverallData(entity);
                entityId = entity.getId();
            } else if (datafacility.equalsIgnoreCase(tableName)) {
                DatafacilityDO entity = new DatafacilityDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }
                if(isApply ==1){
                    HashMap<String, String> overallData = getBasicDataDao.getFacilityOverallData(oldGuid,"admin");
                    entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
                }
                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertFacilityOverallData(entity);
                entityId = entity.getId();
            } else if (datasatellite.equalsIgnoreCase(tableName)) {
                DatasatelliteDO entity = new DatasatelliteDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }
                if(isApply ==1){
                    HashMap<String, String> overallData = getBasicDataDao.getSatelliteOverallData(oldGuid,"admin");
                    entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
                }
                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertSatelliteOverallData(entity);
                entityId = entity.getId();
            } else if (dataweapon.equalsIgnoreCase(tableName)) {
                DataweaponDO entity = new DataweaponDO();
                BeanUtils.populate(entity, map);
                // 军标的设置
                if (overallMap.containsKey("icontype")) {
                    String iconType = String.valueOf(overallMap.get("icontype"));
                    entity.setIcontype(iconType);
                }
                if(isApply ==1){
                    HashMap<String, String> overallData = getBasicDataDao.getWeaponOverallData(oldGuid,"admin");
                    entity.setRemark("本数据由用户"+ overallData.get("createUser") + "提供");
                }
                entity.setGuid(entityGuid);
                entity.setCreateUser(userId);
                entity.setUpdateUser(userId);
                insertBasicDataDao.insertWeaponOverallData(entity);
                entityId = entity.getId();
            }

            // 插入实体图片
            ImageDO imageDO = new ImageDO();
            imageDO.setGuid(entityGuid);
            imageDO.setId(entityId);
            // base64转byte[]
            byte[] entityImage = Base64.decodeBase64(overallMap.get("entityImage").toString().trim());
            imageDO.setImage(entityImage);
            imageDO.setId(entityId);
            imageDO.setCreateUser(userId);
            insertBasicDataDao.insertImage(GlobalFinalData.imageTableMap.get(tableName.toLowerCase()), imageDO);
        }
        return entityId;
    }
    /**
     * @author 邓康欣
     * @date 20200813
     * @description 插入实体组件关系数据
     * @param tableName 组件表明
     * @param entityGuid 实体主键
     * @param entityId 实体自增编号
     * @param tableData 组件数据
     * @return 插入操作成功与否
     */
    private Boolean insertComponentData(String tableName, String entityGuid, int entityId, List<Object> tableData,String userId) throws Exception {
        String lowerCaseTableName = tableName.toLowerCase();
        if (lowerCaseTableName.matches("^\\w*"+sensors+"$") || lowerCaseTableName.matches("^\\w*"+directors+"$")) {
            // 传感器、目标指示器
            for(int j=0; j<tableData.size(); j++) {
                SensorComponentDO component = new SensorComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // componentNumber赋值
                component.setComponentnumber(j+1);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertSensorComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+comms+"$")) {
            // 通信数据链
            for(int j=0; j<tableData.size(); j++) {
                CommComponentDO component = new CommComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                component.setComponentnumber(j+1);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertCommComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+mounts+"$")) {
            // 挂架
            for(int j=0; j<tableData.size(); j++) {
                MountComponentDO component = new MountComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                component.setComponentnumber(j+1);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertMountComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+loadouts+"$")) {
            // 挂载方案
            for(int j=0; j<tableData.size(); j++) {
                LoadoutComponentDO component = new LoadoutComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 挂载方案关系表没有componentNumber列component.setId(entityId);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertLoadoutComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+signatures+"$")) {
            // 信号特征
            for(int j=0; j<tableData.size(); j++) {
                SignatureComponentDO component = new SignatureComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertSignatureComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+codes+"$")) {
            // 属性
            for(int j=0; j<tableData.size(); j++) {
                CodeComponentDO component = new CodeComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertCodeComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+propulsion+"$")) {
            // 推进系统
            for(int j=0; j<tableData.size(); j++) {
                PropulsionComponentDO component = new PropulsionComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                component.setComponentnumber(j+1);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertPropulsionComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+fuel+"$")) {
            // 燃油
            for(int j=0; j<tableData.size(); j++) {
                FuelComponentDO component = new FuelComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                component.setComponentnumber(j+1);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertFuelComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+aircraftfacilities+"$")) {
            // 航空保障设施
            for(int j=0; j<tableData.size(); j++) {
                AircraftfacilityComponentDO component = new AircraftfacilityComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                component.setComponentnumber(j+1);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertAircraftFacilityComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+magazines+"$")) {
            // 弹药库
            for(int j=0; j<tableData.size(); j++) {
                MagazineComponentDO component = new MagazineComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                component.setComponentnumber(j+1);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertMagazineComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+targets+"$")) {
            // 目标指示器
            for(int j=0; j<tableData.size(); j++) {
                TargetComponentDO component = new TargetComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertTargetComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+warheads+"$")) {
            // 战斗部
            for(int j=0; j<tableData.size(); j++) {
                WarheadComponentDO component = new WarheadComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                component.setComponentnumber(j+1);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertWarheadComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+dockingfacilities+"$")) {
            // 停靠设施
            for(int j=0; j<tableData.size(); j++) {
                DockingfacilityComponentDO component = new DockingfacilityComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                component.setComponentnumber(j+1);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertDockingFacilityComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+wra+"$")) {
            // 使用规则
            for(int j=0; j<tableData.size(); j++) {
                WraComponentDO component = new WraComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertWraComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+weapondamageability+"$")) {
            // 武器毁伤能力
            for(int j=0; j<tableData.size(); j++) {
                DamageabilityComponentDO component = new DamageabilityComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertWeapondamageabilityComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+capabilities+"$")) {
            // 能力
            for(int j=0; j<tableData.size(); j++) {
                HashMap capabilityData = (HashMap)tableData.get(j);
                CapabilityComponentDO component = new CapabilityComponentDO();
                BeanUtils.populate(component, capabilityData);
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertCapabilityComponentData(tableName.toUpperCase(), component);
                if (lowerCaseTableName.equals(DATASENSORCAPABILITIES) && component.getCodeid() == 6001) {
                    // “生成假目标”种类的传感器能力还需要插入假目标数据
                    DatasensorfaketargetDO targetDO = new DatasensorfaketargetDO();
                    BeanUtils.populate(targetDO, (HashMap)capabilityData.get("fakeTargetData"));
                    targetDO.setGuid(entityGuid);
                    targetDO.setCreateUser(userId);
                    targetDO.setUpdateUser(userId);
                    insertBasicDataDao.insertFakeTargetData(targetDO);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+frequencyilluminate+"$") ||
                lowerCaseTableName.matches("^\\w*"+frequencysearchandtrack+"$")) {
            // 雷达照射频率、搜索和跟踪频率
            for(int j=0; j<tableData.size(); j++) {
                FrequencyComponentDO component = new FrequencyComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertFrequencyComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+sensorgroups+"$")) {
            // 传感器组
            for(int j=0; j<tableData.size(); j++) {
                SensorgroupComponentDO component = new SensorgroupComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                component.setComponentnumber(j+1);
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertSensorGroupComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+electronicreconnaissancerability+"$")) {
            // 电子侦察
            for(int j=0; j<tableData.size(); j++) {
                EleabilityComponentDO component = new EleabilityComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+detectability+"$")) {
            // 探测能力
            for(int j=0; j<tableData.size(); j++) {
                DetectAbilityComponentDO component = new DetectAbilityComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertDetectAbilityComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+radarradiateopmodefeature+"$")) {
            // 辐射特征
            for(int j=0; j<tableData.size(); j++) {
                RadarradiatefeatureComponentDO component = new RadarradiatefeatureComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertRadarradiatefeatureComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+commradiateopmodefeature+"$")) {
            // 辐射特征
            for(int j=0; j<tableData.size(); j++) {
                CommradiatefeatureComponentDO component = new CommradiatefeatureComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertCommradiatefeatureComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+performance+"$")) {
            // 性能
            for(int j=0; j<tableData.size(); j++) {
                PerformanceComponentDO component = new PerformanceComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                // 该组件没有componentID、componentGUID列
                component.setId(entityId);
                component.setGuid(entityGuid);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertPerformanceComponentData(tableName.toUpperCase(), component);
            }
        } else if (lowerCaseTableName.matches("^\\w*"+weapons+"$")) {
            Boolean setDataGap = Boolean.parseBoolean(setDataGapValue);
            // 武器或者弹药库武器
            for(int j=0; j<tableData.size(); j++) {
                HashMap<String, Object> eachData = (HashMap)tableData.get(j);
                // 武器记录需要单独处理数据分段
                String recordGuid;
                String isAoutIncrement = importDao.selectIsAoutIncrement(tableName.toUpperCase());
                if (setDataGap) {
                    // 客户用的情况——id从两百万开始自增；guid随机生成
                    recordGuid = String.valueOf(UUID.randomUUID());
                    updateBasicDataDao.updateIdAutoColumnValue(dataweaponrecord.toUpperCase(), 2000000,isAoutIncrement==null?"":"1");
                } else {
                    // 自用——id从表中最大id值+1开始自增、guid使用特定的规则
                    Integer maxId = getBasicDataDao.getMaxId(dataweaponrecord.toUpperCase()) + 1;
                    updateBasicDataDao.updateIdAutoColumnValue(dataweaponrecord.toUpperCase(), maxId,isAoutIncrement==null?"":"1");
                    recordGuid = singleVolBasicData.generateGuid(dataweaponrecord, maxId);
                }
                WeaponRecordComponentDO recordComponentDO = new WeaponRecordComponentDO();
                BeanUtils.populate(recordComponentDO, eachData);

                // 先插入武器记录
                recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                recordComponentDO.setGuid(recordGuid);
                // 用于获取自增id
                recordComponentDO.setId(null);
                recordComponentDO.setCreateUser(userId);
                recordComponentDO.setUpdateUser(userId);
                insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);

                if (lowerCaseTableName.matches("^\\w*"+loadoutweapons+"$")) {
                    LoadoutweaponComponentDO component = new LoadoutweaponComponentDO();
                    // 多了两列——可选、内部
                    BeanUtils.populate(component, eachData);
                    component.setComponentnumber(j+1);
                    component.setComponentid(recordComponentDO.getId());
                    component.setComponentguid(recordGuid);
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertLoadoutweapondComponentData(tableName.toUpperCase(), component);
                } else {
                    WeaponComponentDO component = new WeaponComponentDO();
                    component.setComponentnumber(j+1);
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    component.setComponentguid(recordGuid);
                    component.setComponentid(recordComponentDO.getId());
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWeaponComponentData(tableName.toUpperCase(), component);
                }
            }

        }else if (lowerCaseTableName.matches("^\\w*"+weapontoweaponprofile+"$")) {
            // 武器与剖面关系表
            for(int j=0; j<tableData.size(); j++) {
                DataWeaponToWeaponProfileDO component = new DataWeaponToWeaponProfileDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                component.setComponentNumber(j+1);
                component.setComponentGuid(component.getGuid());
                component.setGuid(entityGuid);
                insertBasicDataDao.insertWeaponProfileComponentData(component);
            }
        }
        return true;
    }

    /**
     * @author 邓康欣
     * @date 20200818
     * @description 复制功能，根据表名把数据插入数据库
     * @param data 复制的数据
     * @param tableName 表名
     * @return 复制操作成功与否
     */
    @Override
    public Boolean copyEntityData(String tableName, String orbitGuid, Integer orbitId, String data,Integer flag) throws Exception {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        // 把前台传过来的string类型数据转成数组
        ArrayList<Object> dataList = JsonUtils.getObjectMapper().readValue(data, ArrayList.class);
        if (dataList.size() > 0 ) {
            Boolean setDataGap = Boolean.parseBoolean(setDataGapValue);
            String entityGuid;
            String isAoutIncrement = importDao.selectIsAoutIncrement(tableName.toUpperCase());
            if (setDataGap) {
                // 客户用的情况——id从两百万开始自增；guid随机生成
                entityGuid = UUID.randomUUID().toString();
                if(isAoutIncrement == null){
                    updateBasicDataDao.updateIdAutoColumnValue(tableName.toUpperCase(), 2000000,"");
                }else{
                    updateBasicDataDao.updateIdAutoColumnValue(tableName.toUpperCase(), 2000000,"1");
                }
            } else {
                // 自用——id从表中最大id值+1开始自增、guid使用特定的规则
                Integer maxId = getBasicDataDao.getMaxId(tableName.toUpperCase()) + 1;
                updateBasicDataDao.updateIdAutoColumnValue(tableName.toUpperCase(), maxId,isAoutIncrement==null ? "" :"1");
                entityGuid = singleVolBasicData.generateGuid(tableName, maxId);
            }
            //管理员复制私有数据
            if("admin".equals(userId) && flag == 1){
                entityGuid = UUID.randomUUID().toString();
                // 插入实体/组件的总体数据并返回id编号，用于后面的组件插入
                int entityId = this.insertPrivateOverallData(tableName, orbitGuid, orbitId, entityGuid, (HashMap)dataList.get(0),0,"",userId);
                // 组件的数据插入
                for (int i = 1; i < dataList.size(); i++) {
                    HashMap<String, Object> componentMap = (HashMap)dataList.get(i);
                    List<Object> componentDataList = (List)componentMap.get("tableData");
                    if (componentDataList.size() > 0) {
                        this.copyPrivateComponentData(String.valueOf(componentMap.get("tableType")), entityGuid, entityId, componentDataList,userId);
                    }
                }
            }else{
                // 插入实体/组件的总体数据并返回id编号，用于后面的组件插入
                int entityId = this.insertOverallData(tableName, orbitGuid, orbitId, entityGuid, (HashMap)dataList.get(0),userId);
                // 组件的数据插入
                for (int i = 1; i < dataList.size(); i++) {
                    HashMap<String, Object> componentMap = (HashMap)dataList.get(i);
                    List<Object> componentDataList = (List)componentMap.get("tableData");
                    if (componentDataList.size() > 0) {
                        this.copyComponentData(String.valueOf(componentMap.get("tableType")), entityGuid, entityId, componentDataList,userId);
                    }
                }
            }
            return true;
        }

        return false;
    }
    /**
     * @author 邓康欣
     * @date 20200817
     * @description 更新实体和组件的关联关系
     * @param tableName 表名
     * @param tableData 组件数据
     * @param entityGuid 实体guid编号
     * @param entityId 实体id编号
     * @return 更新操作成功与否
     */
    private Boolean copyComponentData(String tableName, String entityGuid, int entityId, List<Object> tableData,String userId) throws Exception {
        String lowerCaseTableName = tableName.toLowerCase();
        if (lowerCaseTableName.matches("^\\w*"+sensors+"$") || lowerCaseTableName.matches("^\\w*"+directors+"$")) {
            // 传感器、目标指示器
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                SensorComponentDO component = new SensorComponentDO();
                BeanUtils.populate(component, eachData);
                component.setDetectAzimuthAngle(component.getDetectAzimuthAngleMin()+","+component.getDetectAzimuthAngleMax());
                component.setDetectPitchAngle(component.getDetectPitchAngleMin()+","+component.getDetectPitchAngleMax());
                // 被复制对象的原有组件关系永远在前面，componentNumber就不会重复
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertSensorComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertSensorComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+comms+"$")) {
            // 通信数据链
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                CommComponentDO component = new CommComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertCommComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertCommComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+mounts+"$")) {
            // 挂架
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                MountComponentDO component = new MountComponentDO();
                BeanUtils.populate(component, (HashMap)tableData.get(j));
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值,新增加的组件的componentNumber为最大值加1
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertMountComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertMountComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+loadouts+"$")) {
            // 挂载方案
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                LoadoutComponentDO component = new LoadoutComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 挂载方案关系表没有componentNumber列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertLoadoutComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertLoadoutComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+signatures+"$")) {
            // 信号特征
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                SignatureComponentDO component = new SignatureComponentDO();
                for(Object key: eachData.keySet())
                {
                    String value =eachData.get(key)+"";
                    if(value.indexOf("千米")!=-1)
                    {
                        value= value.substring(0,value.indexOf("千米"));
                        eachData.put(key,new BigDecimal(value).divide(new BigDecimal(1.852),4,ROUND_HALF_DOWN));
                    }else if(value.indexOf("dB平方米")!=-1)
                    {
                        value= value.substring(0,value.indexOf("dB平方米"));
                        eachData.put(key,value);
                    }else if(value.indexOf("dB")!=-1){
                        value= value.substring(0,value.indexOf("dB"));
                        eachData.put(key,value);
                    }
                }
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertSignatureComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据

                    //去掉单位、并除换算率
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertSignatureComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+codes+"$")) {
            // 属性
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                CodeComponentDO component = new CodeComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertCodeComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertCodeComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+propulsion+"$")) {
            // 推进系统
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                PropulsionComponentDO component = new PropulsionComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertPropulsionComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertPropulsionComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+fuel+"$")) {
            // 燃油
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                FuelComponentDO component = new FuelComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertFuelComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertFuelComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+aircraftfacilities+"$")) {
            // 航空保障设施
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                AircraftfacilityComponentDO component = new AircraftfacilityComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertAircraftFacilityComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertAircraftFacilityComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+magazines+"$")) {
            // 弹药库
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                MagazineComponentDO component = new MagazineComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertMagazineComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertMagazineComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+targets+"$")) {
            // 目标指示器
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                TargetComponentDO component = new TargetComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertTargetComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertTargetComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+warheads+"$")) {
            // 战斗部
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                WarheadComponentDO component = new WarheadComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertWarheadComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWarheadComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+dockingfacilities+"$")) {
            // 停靠设施
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                DockingfacilityComponentDO component = new DockingfacilityComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertDockingFacilityComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertDockingFacilityComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+wra+"$")) {
            // 使用规则
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                WraComponentDO component = new WraComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertWraComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWraComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+weapondamageability+"$")) {
            // 武器毁伤能力
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                DamageabilityComponentDO component = new DamageabilityComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertWeapondamageabilityComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWeapondamageabilityComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+capabilities+"$")) {
            // 能力
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                CapabilityComponentDO component = new CapabilityComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertCapabilityComponentData(tableName.toUpperCase(), component);
                        if (lowerCaseTableName.equals(DATASENSORCAPABILITIES) && component.getCodeid() == 6001) {
                            // “生成假目标”种类的传感器能力还需要插入假目标数据
                            DatasensorfaketargetDO targetDO = new DatasensorfaketargetDO();
                            BeanUtils.populate(targetDO, (HashMap)eachData.get("fakeTargetData"));
                            targetDO.setGuid(entityGuid);
                            targetDO.setCreateUser(userId);
                            targetDO.setUpdateUser(userId);
                            insertBasicDataDao.insertFakeTargetData(targetDO);
                        }
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertCapabilityComponentData(tableName.toUpperCase(), component);
                    if (lowerCaseTableName.equals(DATASENSORCAPABILITIES) && component.getCodeid() == 6001) {
                        // “生成假目标”种类的传感器能力还需要插入假目标数据
                        DatasensorfaketargetDO targetDO = new DatasensorfaketargetDO();
                        BeanUtils.populate(targetDO, (HashMap)eachData.get("fakeTargetData"));
                        targetDO.setGuid(entityGuid);
                        targetDO.setCreateUser(userId);
                        targetDO.setUpdateUser(userId);
                        insertBasicDataDao.insertFakeTargetData(targetDO);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+frequencyilluminate+"$") ||
                lowerCaseTableName.matches("^\\w*"+frequencysearchandtrack+"$")) {
            // 雷达照射频率、搜索和跟踪频率
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                FrequencyComponentDO component = new FrequencyComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertFrequencyComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertFrequencyComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+sensorgroups+"$")) {
            // 传感器组
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                SensorgroupComponentDO component = new SensorgroupComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertSensorGroupComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertSensorGroupComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+electronicreconnaissancerability+"$")) {
            // 电子侦察
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                EleabilityComponentDO component = new EleabilityComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+detectability+"$")) {
            // 探测能力
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                DetectAbilityComponentDO component = new DetectAbilityComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertDetectAbilityComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertDetectAbilityComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+radarradiateopmodefeature+"$")) {
            // 辐射特征
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                RadarradiatefeatureComponentDO component = new RadarradiatefeatureComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertRadarradiatefeatureComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertRadarradiatefeatureComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+commradiateopmodefeature+"$")) {
            // 辐射特征
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                CommradiatefeatureComponentDO component = new CommradiatefeatureComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertCommradiatefeatureComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertCommradiatefeatureComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+performance+"$")) {
            // 性能
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                PerformanceComponentDO component = new PerformanceComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertPerformanceComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertPerformanceComponentData(tableName.toUpperCase(), component);
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+weapons+"$")) {
            // 武器或者弹药库武器
            Boolean setDataGap = Boolean.parseBoolean(setDataGapValue);
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                String recordGuid;
                String isAoutIncrement = importDao.selectIsAoutIncrement(tableName.toUpperCase());
                if (setDataGap) {
                    // 客户用的情况——id从两百万开始自增；guid随机生成
                    recordGuid = UUID.randomUUID().toString();
                    updateBasicDataDao.updateIdAutoColumnValue(dataweaponrecord.toUpperCase(), 2000000,isAoutIncrement==null?"":"1");
                } else {
                    // 自用——id从表中最大id值+1开始自增、guid使用特定的规则
                    Integer maxId = getBasicDataDao.getMaxId(dataweaponrecord.toUpperCase()) + 1;
                    updateBasicDataDao.updateIdAutoColumnValue(dataweaponrecord.toUpperCase(), maxId,isAoutIncrement==null?"":"1");
                    recordGuid = singleVolBasicData.generateGuid(dataweaponrecord, maxId);
                }

                WeaponRecordComponentDO recordComponentDO = new WeaponRecordComponentDO();
                BeanUtils.populate(recordComponentDO, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 先插入武器记录
                        recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                        recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                        recordComponentDO.setGuid(recordGuid);
                        // 用于获取自增id
                        recordComponentDO.setId(null);
                        recordComponentDO.setCreateUser(userId);
                        recordComponentDO.setUpdateUser(userId);
                        insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);
                    }
                } else {
                    // 先插入武器记录,前台穿过来的数据含武器的编号
                    recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                    recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                    recordComponentDO.setGuid(recordGuid);
                    // 用于获取自增id
                    recordComponentDO.setId(null);
                    recordComponentDO.setCreateUser(userId);
                    recordComponentDO.setUpdateUser(userId);
                    insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);
                }

                if (!eachData.containsKey("editStatus") || (eachData.containsKey("editStatus")
                        && String.valueOf(eachData.get("editStatus")).equalsIgnoreCase("1"))) {
                    if (lowerCaseTableName.matches("^\\w*" + loadoutweapons + "$")) {
                        // 挂载方案的弹型弹量设置需要特殊处理，多了两列——可选、内部
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        // 插入关系表数据
                        LoadoutweaponComponentDO component = new LoadoutweaponComponentDO();
                        BeanUtils.populate(component, eachData);
                        component.setComponentnumber(componentNumber + 1);
                        component.setComponentid(recordComponentDO.getId());
                        component.setComponentguid(recordComponentDO.getGuid());
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertLoadoutweapondComponentData(tableName.toUpperCase(), component);
                    } else {
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        // 插入关系表数据
                        WeaponComponentDO component = new WeaponComponentDO();
                        BeanUtils.populate(component, eachData);
                        component.setComponentnumber(componentNumber + 1);
                        component.setComponentid(recordComponentDO.getId());
                        component.setComponentguid(recordComponentDO.getGuid());
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertWeaponComponentData(tableName.toUpperCase(), component);
                    }
                }
            }

        }else if (lowerCaseTableName.matches("^\\w*"+weapontoweaponprofile+"$")) {
            // 武器剖面
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                DataWeaponToWeaponProfileDO component = new DataWeaponToWeaponProfileDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentNumber(componentNumber+1);
                        component.setComponentGuid(component.getGuid());
                        component.setGuid(entityGuid);
                        insertBasicDataDao.insertWeaponProfileComponentData(component);
                    }
                } else {
                    component.setComponentGuid(eachData.get("componentGuid").toString());
                    component.setGuid(entityGuid);
                    insertBasicDataDao.insertWeaponProfileComponentData(component);
                }
            }
        }

        return true;
    }
    /**
     * 更新实体与组件关系表
     *@author 徐佩
     *@date 2022/3/29 13:58
     *@param
     *@return java.lang.Boolean
     */
    public Boolean copyPrivateComponentData(String tableName, String entityGuid, int entityId, List<Object> tableData,String userId) throws Exception {
        String lowerCaseTableName = tableName.toLowerCase();
        //传感器
        if (lowerCaseTableName.matches("^\\w*"+sensors+"$") || lowerCaseTableName.matches("^\\w*"+directors+"$")) {
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                SensorComponentDO component = new SensorComponentDO();
                BeanUtils.populate(component, eachData);
                //查询此组件是否是公有数据
                Map<String,Object> map = datasensorMapper.selectByGuid(eachData.get("componentguid").toString());
                // 处理伪装传感器
                if(map != null && map.get("masqueradeasguid") !=null){
                    String newGuid1 = this.addSensor(component,eachData,tableName,entityGuid,entityId,userId,map,0);
                    //传感器组
                    Map<String,Object> map1 = datasensorgroupMapper.selectByGuid(eachData.get("componentguid").toString(),"",eachData.get("componentnumber").toString());
                    if(map1 != null){
                        Map<String,Object> map2 = datasensorMapper.selectByGuid(map1.get("componentguid").toString());
                        SensorComponentDO component1 = new SensorComponentDO();
                        tableName = "datasensorsensorgroups";
                        String guid = this.addSensor(component1,eachData,tableName,newGuid1,entityId,userId,map2,2);
                        Map<String,Object> sensorMap = datasensorMapper.selectByGuid(guid);
                        DatasensorDO datasensorDO = new DatasensorDO();
                        datasensorDO.setGuid(sensorMap.get("guid").toString());
                        datasensorDO.setMasqueradeas(Integer.valueOf(sensorMap.get("id").toString()));
                        datasensorDO.setMasqueradeasguid(sensorMap.get("guid").toString());
                        updateBasicDataDao.updateSensorOverallData(datasensorDO);
                    }
                }
                String newGuid1 = this.addSensor(component,eachData,tableName,entityGuid,entityId,userId,map,0);
                //传感器组
                Map<String,Object> map1 = datasensorgroupMapper.selectByGuid(eachData.get("componentguid").toString(),"",eachData.get("componentnumber").toString());
                if(map1 != null){
                    Map<String,Object> map2 = datasensorMapper.selectByGuid(map1.get("componentguid").toString());
                    SensorComponentDO component1 = new SensorComponentDO();
                    tableName = "datasensorsensorgroups";
                    this.addSensor(component1,eachData,tableName,newGuid1,entityId,userId,map2,2);
                }
            }
        }
        // 通信数据链
        if (lowerCaseTableName.matches("^\\w*"+comms+"$")){
            this.addComms(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 挂架
        if (lowerCaseTableName.matches("^\\w*"+mounts+"$")) {
            this.addMounts(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 挂载方案
        if (lowerCaseTableName.matches("^\\w*"+loadouts+"$")) {
            this.addLoadouts(tableData,tableName,null,entityGuid,entityId,userId);
        }
        //信号特征
        if (lowerCaseTableName.matches("^\\w*"+signatures+"$")) {
            this.addsignatures(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 属性
        if (lowerCaseTableName.matches("^\\w*"+codes+"$")) {
            this.addCodes(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 推进系统
        if (lowerCaseTableName.matches("^\\w*"+propulsion+"$")) {
            this.addPropulsion(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 燃油(枚举表不处理)
        if (lowerCaseTableName.matches("^\\w*"+fuel+"$")) {
            this.addFuel(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 航空保障设施(枚举表不处理)
        if (lowerCaseTableName.matches("^\\w*"+aircraftfacilities+"$")) {
            this.addAircraftfacilities(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 弹药库
        if (lowerCaseTableName.matches("^\\w*"+magazines+"$")) {
            this.addMagazines(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 有效目标数据
        if (lowerCaseTableName.matches("^\\w*"+targets+"$")) {
            this.addTargets(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 战斗部
        if (lowerCaseTableName.matches("^\\w*"+warheads+"$")) {
            this.addWarheads(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 停靠设施
        if (lowerCaseTableName.matches("^\\w*"+dockingfacilities+"$")) {
            this.addDockingFacilities(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 使用规则
        if (lowerCaseTableName.matches("^\\w*"+wra+"$")) {
            this.addUsageRules(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 武器毁伤能力
        if (lowerCaseTableName.matches("^\\w*"+weapondamageability+"$")) {
            this.addWeapondAmageAbility(tableData,tableName,null,entityGuid,entityId,userId);
        }
        //能力数据
        if (lowerCaseTableName.matches("^\\w*"+capabilities+"$")) {
            this.addCapabilities(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 雷达照射频率
        if (lowerCaseTableName.matches("^\\w*"+frequencyilluminate+"$")) {
            this.addFrequency(tableData,tableName,null,entityGuid,entityId,userId);
        }
        //搜索和跟踪频率
        if (lowerCaseTableName.matches("^\\w*"+frequencysearchandtrack+"$")) {
            this.addFrequency(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 传感器组
        if (lowerCaseTableName.matches("^\\w*"+sensorgroups+"$")) {
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                SensorgroupComponentDO component = new SensorgroupComponentDO();
                BeanUtils.populate(component, eachData);
                //查询此组件是否是公有数据
                Map<String,Object> map = datasensorMapper.selectByGuid(eachData.get("componentguid").toString());
                // 处理伪装传感器，如果有伪装先把伪装转成公有再转私有，再转传感器组
                if(map !=null && !map.get("masqueradeasguid").toString().equals("")){
                    SensorComponentDO component1 = new SensorComponentDO();
                    String guid = this.addSensor(component1,eachData,tableName,entityGuid,entityId,userId,map,1);
                    Map<String,Object> map2 = datasensorMapper.selectByGuid(guid);
                    DatasensorDO datasensorDO = new DatasensorDO();
                    datasensorDO.setGuid(map2.get("guid").toString());
                    datasensorDO.setMasqueradeas(Integer.valueOf(map2.get("id").toString()));
                    datasensorDO.setMasqueradeasguid(map2.get("guid").toString());
                    updateBasicDataDao.updateSensorOverallData(datasensorDO);
                }
                SensorComponentDO component1 = new SensorComponentDO();
                this.addSensor(component1,eachData,tableName,entityGuid,entityId,userId,map,1);
            }
        }

        // 电子侦察
        if (lowerCaseTableName.matches("^\\w*"+electronicreconnaissancerability+"$")) {
            this.addSensorElectronicreconnaisSancerAbility(tableData,tableName,null,entityGuid,entityId,userId);
        }
        //探测
        if (lowerCaseTableName.matches("^\\w*"+detectability+"$")) {
            this.addDetectAbility(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 辐射特征
        if (lowerCaseTableName.matches("^\\w*"+radarradiateopmodefeature+"$")) {
            this.addRadarradiateopmodeFeature(tableData,tableName,null,entityGuid,entityId,userId);
        }
        if (lowerCaseTableName.matches("^\\w*"+commradiateopmodefeature+"$")) {
            // 辐射特征
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                CommradiatefeatureComponentDO component = new CommradiatefeatureComponentDO();
                BeanUtils.populate(component, eachData);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertCommradiatefeatureComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertCommradiatefeatureComponentData(tableName.toUpperCase(), component);
                }
            }
        }
        // 性能
        if (lowerCaseTableName.matches("^\\w*"+performance+"$")) {
            this.addPerformance(tableData,tableName,null,entityGuid,entityId,userId);
        }
        // 弹药库武器
        if (lowerCaseTableName.matches("^\\w*"+weapons+"$")) {
            this.addWeapons(tableData,tableName,null,entityGuid,entityId,userId);
        }
        //任务剖面
        if (lowerCaseTableName.matches("^\\w*"+loadoutmissionprofile+"$")) {
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                EnumloadoutmissionprofileDO component = new EnumloadoutmissionprofileDO();
                BeanUtils.populate(component, eachData);
                //查询此组件是否是公有数据
                Map<String,Object> map = enumLoadoutMissionProfileMapper.selectByGuid(eachData.get("componentguid").toString());
                if(!"admin".equals(map.get("createUser"))){
                    // 查询私有组件和公有组件的映射关系是否存在
                    List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(eachData.get("componentguid").toString());

                    //如果存在公有与上级建立关系，并更新私有组件
                    if(list.size() > 0){
                        // 私有组件覆盖公有组件
                        EnumloadoutmissionprofileDO entity = new EnumloadoutmissionprofileDO();
                        BeanUtils.populate(entity, map);
                        entity.setUpdateUser(userId);
                        updateBasicDataDao.updateMissionProfileOverallData(entity);
                    }else{
                        EnumloadoutmissionprofileDO entity = new EnumloadoutmissionprofileDO();
                        BeanUtils.populate(entity, map);
                        String newGuid = UUID.randomUUID().toString();
                        Integer number = getBasicDataDao.getMaxId("ENUMLOADOUTMISSIONPROFILE");
                        //复制私有组件为公有组件
                        entity.setGuid(newGuid);
                        entity.setCreateUser(userId);
                        entity.setId(number+1);
                        insertBasicDataDao.insertMissionProfileOverallData(entity);

                        //更新挂载方案表中的任务剖面id
                        DataloadoutDO entity1 = new DataloadoutDO();
                        entity1.setGuid(entityGuid);
                        entity1.setDefaultmissionprofileguid(newGuid);
                        entity1.setUpdateUser(userId);
                        updateBasicDataDao.updateLoadoutOverallData(entity1);

                        // 新增私有组件与公有组件映射关系
                        Map<String,Object> relationMap = new HashMap<>();
                        relationMap.put("newGuid",newGuid);
                        relationMap.put("oldGuid",map.get("guid").toString());
                        relationMap.put("createUser",userId);
                        dataRelationDao.insertDataRelationData(relationMap);
                    }
                }
            }
        }
        // 武器剖面
        if (lowerCaseTableName.matches("^\\w*"+weapontoweaponprofile+"$")) {
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                DataWeaponToWeaponProfileDO component = new DataWeaponToWeaponProfileDO();
                BeanUtils.populate(component, eachData);
                //查询此组件是否是公有数据
                Map<String,Object> map = dataweaponprofileDao.selectByGuid(eachData.get("componentguid").toString());
                if(!"admin".equals(map.get("createUser"))){
                    if (eachData.containsKey("editStatus")) {
                        Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                        if (editStatus == 1) {
                            // 新增组件的情况
                            // 取表中已存在的最大ComponentNumber值
                            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                            component.setComponentNumber(componentNumber+1);
                            component.setComponentGuid(component.getGuid());
                            component.setGuid(entityGuid);
                            insertBasicDataDao.insertWeaponProfileComponentData(component);
                        }
                    } else {
                        component.setComponentGuid(eachData.get("componentGuid").toString());
                        component.setGuid(entityGuid);
                        insertBasicDataDao.insertWeaponProfileComponentData(component);
                    }
                }else{
                    String guid;
                    if(eachData.containsKey("componentguid")){
                        guid = eachData.get("componentguid").toString();
                    }else{
                        guid = eachData.get("guid").toString();
                    }
                    // 查询私有组件和公有组件的映射关系是否存在
                    List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(guid);
                    //如果存在公有与上级建立关系，并更新私有组件
                    if(list.size() > 0){
                        // 私有组件覆盖公有组件
                        map.put("updateUser",userId);
                        dataweaponprofileDao.updateWeaponProfilesTable(map);
                    }else{
                        //复制私有组件为公有组件
                        map.put("createUser", userId);
                        map.put("guid", entityGuid);
                        dataweaponprofileDao.insertWeaponProfiles(map);

                        // 新增私有组件与公有组件映射关系
                        Map<String, Object> relationMap = new HashMap<>();
                        relationMap.put("newGuid", entityGuid);
                        relationMap.put("oldGuid", map.get("guid").toString());
                        relationMap.put("createUser", userId);
                        dataRelationDao.insertDataRelationData(relationMap);
                    }
                }

            }
        }
        return true;
    }


    /**
     * @author 邓康欣
     * @date 20200921
     * @param type 典型数据类型
     * @param value 新增的典型数据
     * @description 新增典型数据
     * @return 是否新增成功
     */
    @Override
    public Boolean addTypicalData(String type, Double value) {
        String lowerType = type.toLowerCase();

        Object isExist = getBasicDataDao.typicalValueIsExist(type, value);
        if (ObjectUtils.isEmpty(isExist)) {
            int affectRowNum = 0;
            if (lowerType.equals("rcs")) {
                // 典型RCS
                affectRowNum = insertBasicDataDao.insertRcsData(value);
            } else if (lowerType.equals("speed")) {
                // 典型速度
                affectRowNum = insertBasicDataDao.insertSpeedData(value);
            } else if (lowerType.equals("height")) {
                // 典型高度
                affectRowNum = insertBasicDataDao.insertHeightData(value);
            }
            if (affectRowNum > 0) {
                return true;
            }
        } else {
            // 不为空，则代表典型值已经存在，不可重复添加
            throw new RuntimeException("该典型值已存在，请重新输入");
        }

        return false;
    }
    /**
     * 传感器
     *@author 徐佩
     *@date 2022/4/1 10:48
     *@param
     *@return void
     */
    private String addSensor(SensorComponentDO component,HashMap eachData,String tableName,String entityGuid,Integer entityId,String userId,Map<String,Object> map,Integer flag) throws Exception {
        //插入传感器
        DatasensorDO entity = new DatasensorDO();
        BeanUtils.populate(entity, map);
        String  newGuid1 = UUID.randomUUID().toString();

        //如果是公有数据则添加关系
        if("admin".equals(map.get("createUser"))){
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 取表中已存在的最大ComponentNumber值
                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertSensorComponentData(tableName.toUpperCase(), component);
                }
            } else {
                component.setComponentnumber(Integer.valueOf(eachData.get("componentnumber").toString()));
                component.setGuid(entityGuid);
                component.setId(entityId);
                component.setComponentguid(eachData.get("componentguid").toString());
                component.setComponentid(Integer.valueOf(eachData.get("componentid").toString()));
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertSensorComponentData(tableName.toUpperCase(), component);
            }
        }else{

            entity.setGuid(newGuid1);
            entity.setCreateUser(userId);
            entity.setId(null);
            insertBasicDataDao.insertSensorOverallData(entity);
            // 查询私有组件和公有组件的映射关系是否存在
            List<Map<String,Object>> list = null;
            if(flag == 2){
                list =  dataRelationDao.selectByPrimaryKey(map.get("guid").toString());
            }else{
                list =  dataRelationDao.selectByPrimaryKey(eachData.get("componentguid").toString());
            }
            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
            //如果存在公有与上级建立关系，并更新私有组件
            if(list.size() > 0){
                // 私有组件和新实体建立关系
                component.setGuid(entityGuid);
                if(flag == 2){
                    component.setComponentguid(entity.getGuid());
                }else{
                    component.setComponentguid(eachData.get("componentguid").toString());
                }

                component.setComponentid(Integer.valueOf(map.get("id").toString()));
                component.setId(entityId);
                component.setComponentnumber(componentNumber + 1);
                component.setCreateUser(userId);
                insertBasicDataDao.insertSensorComponentData(tableName.toUpperCase(), component);

                // 私有组件覆盖公有组件
                DatasensorDO entity1 = new DatasensorDO();
                BeanUtils.populate(entity1, map);
                updateBasicDataDao.updateSensorOverallData(entity1);
            }else{

                // 私有组件和新实体建立关系
                if(flag == 2){
                    component.setComponentguid(entity.getGuid());
                }else{
                    component.setComponentguid(newGuid1);
                }
                component.setGuid(entityGuid);
                component.setComponentid(entity.getId()+1);
                component.setId(entityId);
                component.setComponentnumber(componentNumber + 1);
                component.setCreateUser(userId);
                insertBasicDataDao.insertSensorComponentData(tableName.toUpperCase(), component);

                // 新增私有组件与公有组件映射关系
                Map<String,Object> relationMap = new HashMap<>();
                relationMap.put("newGuid",newGuid1);
                relationMap.put("oldGuid",map.get("guid").toString());
                relationMap.put("createUser",userId);
                dataRelationDao.insertDataRelationData(relationMap);
            }
        }


        List dataSensorCodesList = datasensorcodesMapper.selectByGuid(eachData.get("componentguid").toString());
        if(dataSensorCodesList != null && dataSensorCodesList.size() > 0){
//            dataSensorCodesList.add(dataSensorCodesMap);
            //属性数据
            String tableName1 = "dataSensorCodes";
            this.addCodes(dataSensorCodesList,tableName1.toUpperCase(),newGuid1,entityGuid,entityId,userId);
        }

        List dataSensorCapabilitiesList = datasensorcapabilitiesMapper.selectByGuid(eachData.get("componentguid").toString());
        if(dataSensorCapabilitiesList != null && dataSensorCapabilitiesList.size() > 0){
            //能力数据
            String tableName1 = "dataSensorCapabilities";
            this.addCapabilities(dataSensorCapabilitiesList,tableName1.toUpperCase(),newGuid1,entityGuid,entityId,userId);
        }

        List dataSensorFrequencyIlluminateList = datasensorfrequencyilluminateMapper.selectByGuid(eachData.get("componentguid").toString());
        if(dataSensorFrequencyIlluminateList != null && dataSensorFrequencyIlluminateList.size() > 0){
            //雷达照射频率
            String tableName1 = "datasensorfrequencyilluminate";
            this.addFrequency(dataSensorCapabilitiesList,tableName1.toUpperCase(),newGuid1,entityGuid,entityId,userId);
        }
        List datasensorfrequencysearchandtrackList = datasensorfrequencysearchandtrackMapper.selectByGuid(eachData.get("componentguid").toString());
        if(datasensorfrequencysearchandtrackList != null && datasensorfrequencysearchandtrackList.size() > 0){
            //雷达照射频率
            String tableName1 = "datasensorfrequencysearchandtrack";
            this.addFrequency(datasensorfrequencysearchandtrackList,tableName1.toUpperCase(),newGuid1,entityGuid,entityId,userId);
        }
        List dataSensorDetectAbilityList =  datasensordetectabilityMapper.selectByGuid(eachData.get("componentguid").toString());
        if(dataSensorDetectAbilityList != null && dataSensorDetectAbilityList.size() > 0){
            //探测能力
            String tableName1 = "datasensordetectability";
            this.addDetectAbility(dataSensorDetectAbilityList,tableName1.toUpperCase(),newGuid1,entityGuid,entityId,userId);
        }
        List dataRadarradiateopmodeFeatureList =  dataradarradiateopmodefeatureMapper.selectByGuid(eachData.get("componentguid").toString());
        if(dataRadarradiateopmodeFeatureList != null && dataRadarradiateopmodeFeatureList.size() > 0){
            //辐射特征
            String tableName1 = "dataradarradiateopmodefeature";
            this.addRadarradiateopmodeFeature(dataSensorDetectAbilityList,tableName1.toUpperCase(),newGuid1,entityGuid,entityId,userId);
        }
        //电子侦查
        List dataSensorElectronicreconnaisSancerAbilityList =  datasensorelectronicreconnaissancerabilityMapper.selectByGuid(eachData.get("componentguid").toString());
        if(dataSensorElectronicreconnaisSancerAbilityList != null){
            //电子侦查
            String tableName1 = "datasensorelectronicreconnaissancerAbility";
            this.addSensorElectronicreconnaisSancerAbility(dataSensorElectronicreconnaisSancerAbilityList,tableName1.toUpperCase(),newGuid1,entityGuid,entityId,userId);
        }

        return newGuid1;
    }

    /**
     * 属性数据
     *@author 徐佩
     *@date 2022/4/1 14:03
     *@param
     *@return void
     */
    private void addCodes(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId) throws Exception {
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            CodeComponentDO component = new CodeComponentDO();
            BeanUtils.populate(component, eachData);
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 该组件没有componentID、componentGUID列
                    component.setId(entityId);
                    if(newGuid != null){
                        component.setGuid(newGuid);
                    }else{
                        component.setGuid(entityGuid);
                    }
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertCodeComponentData(tableName.toUpperCase(), component);
                }
            } else {
                // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                if(newGuid != null){
                    component.setGuid(newGuid);
                }else{
                    component.setGuid(entityGuid);
                }
                component.setId(entityId);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertCodeComponentData(tableName.toUpperCase(), component);
            }
        }
    }
    /**
     * 能力数据
     *@author 徐佩
     *@date 2022/4/1 14:40
     *@param
     *@return void
     */
    private void addCapabilities(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception {
        String lowerCaseTableName = tableName.toLowerCase();
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            CapabilityComponentDO component = new CapabilityComponentDO();
            BeanUtils.populate(component, eachData);
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 该组件没有componentID、componentGUID列
                    component.setId(entityId);
                    if(newGuid != null){
                        component.setGuid(newGuid);
                    }else{
                        component.setGuid(entityGuid);
                    }
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertCapabilityComponentData(tableName.toUpperCase(), component);
                    if (lowerCaseTableName.equals(DATASENSORCAPABILITIES) && component.getCodeid() == 6001) {
                        // “生成假目标”种类的传感器能力还需要插入假目标数据
                        DatasensorfaketargetDO targetDO = new DatasensorfaketargetDO();
                        BeanUtils.populate(targetDO, (HashMap)eachData.get("fakeTargetData"));
                        HashMap<String, String> map  = getBasicDataDao.getFakeTargetDataByGuid(targetDO.getGuid());
                        if(newGuid != null){
                            targetDO.setGuid(newGuid);
                        }else{
                            targetDO.setGuid(entityGuid);
                        }
                        targetDO.setCreateUser(userId);
                        targetDO.setUpdateUser(userId);
                        if("admin".equals(map.get("createUser"))){
                            updateBasicDataDao.updateDatasensorfaketarget(targetDO);
                        }else{
                            insertBasicDataDao.insertFakeTargetData(targetDO);
                        }
                    }
                }
            } else {
                // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                if(newGuid != null){
                    component.setGuid(newGuid);
                }else{
                    component.setGuid(entityGuid);
                }
                component.setId(entityId);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertCapabilityComponentData(tableName.toUpperCase(), component);
                if (lowerCaseTableName.equals(DATASENSORCAPABILITIES) && component.getCodeid() == 6001) {
                    // “生成假目标”种类的传感器能力还需要插入假目标数据
                    DatasensorfaketargetDO targetDO = new DatasensorfaketargetDO();
                    HashMap<String, String> map  = getBasicDataDao.getFakeTargetDataByGuid(eachData.get("guid").toString());
                    if(map !=null){
                        BeanUtils.populate(targetDO, map);
                        if(newGuid != null){
                            targetDO.setGuid(newGuid);
                        }else{
                            targetDO.setGuid(entityGuid);
                        }
                        targetDO.setCreateUser(userId);
                        targetDO.setUpdateUser(userId);
                        if("admin".equals(map.get("createUser"))){
                            updateBasicDataDao.updateDatasensorfaketarget(targetDO);
                        }else{
                            insertBasicDataDao.insertFakeTargetData(targetDO);
                        }
                    }
                }
            }
        }
    }
    /**
     * 雷达照射频率及搜索和跟踪频率
     *@author 徐佩
     *@date 2022/4/1 14:40
     *@param
     *@return void
     */
    private void addFrequency(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception {
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            FrequencyComponentDO component = new FrequencyComponentDO();
            BeanUtils.populate(component, eachData);
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 该组件没有componentID、componentGUID列
                    component.setId(entityId);
                    if(newGuid != null){
                        component.setGuid(newGuid);
                    }else{
                        component.setGuid(entityGuid);
                    }
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertFrequencyComponentData(tableName.toUpperCase(), component);
                }
            } else {
                // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                component.setGuid(entityGuid);
                component.setId(entityId);
                if(newGuid != null){
                    component.setGuid(newGuid);
                }else{
                    component.setGuid(entityGuid);
                }
                component.setUpdateUser(userId);
                insertBasicDataDao.insertFrequencyComponentData(tableName.toUpperCase(), component);
            }
        }
    }
    /**
     * 探测能力
     *@author 徐佩
     *@date 2022/4/2 10:19
     *@param
     *@return void
     */
    private void addDetectAbility(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception {
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            DetectAbilityComponentDO component = new DetectAbilityComponentDO();
            BeanUtils.populate(component, eachData);
            //查询此组件是否是公有数据
            Map<String,Object> map = datasensordetectabilityMapper.selectDatasensordetectabilityInfo(eachData.get("guid").toString(),Integer.valueOf(eachData.get("rcs").toString()),
                    Integer.valueOf(eachData.get("speed").toString()),Integer.valueOf(eachData.get("height").toString()));
            if("admin".equals(map.get("createUser"))){
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertDetectAbilityComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertDetectAbilityComponentData(tableName.toUpperCase(), component);
                }
            }else{
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(entityGuid);

                //如果存在公有与上级建立关系，并更新私有组件
                if(list.size() > 0){
                    // 私有组件覆盖公有组件
                    DetectAbilityComponentDO entity = new DetectAbilityComponentDO();
                    BeanUtils.populate(entity, map);
                    entity.setGuid(entityGuid);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateDetectAbilityComponentData(tableName.toUpperCase(),entity);
                }else{
                    DetectAbilityComponentDO entity = new DetectAbilityComponentDO();
                    BeanUtils.populate(entity, map);

                    //复制私有组件为公有组件
                    entity.setGuid(entityGuid);
                    entity.setCreateUser(userId);
                    insertBasicDataDao.insertDetectAbilityComponentData(tableName.toUpperCase(),entity);

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",entityGuid);
                    relationMap.put("oldGuid",map.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                }
            }
        }
    }
    /**
     * 辐射特征
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addRadarradiateopmodeFeature(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception {

        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            RadarradiatefeatureComponentDO component = new RadarradiatefeatureComponentDO();
            BeanUtils.populate(component, eachData);
            //查询此组件是否是公有数据
            Map<String,Object> map = dataradarradiateopmodefeatureMapper.selectDatasensordetectabilityInfo(eachData.get("guid").toString(),Integer.valueOf(eachData.get("mode").toString()));
            if("admin".equals(map.get("createUser"))){
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertRadarradiatefeatureComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertRadarradiatefeatureComponentData(tableName.toUpperCase(), component);
                }
            }else{
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(entityGuid);

                //如果存在公有与上级建立关系，并更新私有组件
                if(list.size() > 0){
                    // 私有组件覆盖公有组件
                    RadarradiatefeatureComponentDO entity = new RadarradiatefeatureComponentDO();
                    BeanUtils.populate(entity, map);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateRadarradiatefeatureComponentData(tableName.toUpperCase(),entity);
                }else{
                    RadarradiatefeatureComponentDO entity = new RadarradiatefeatureComponentDO();
                    BeanUtils.populate(entity, map);

                    //复制私有组件为公有组件
                    entity.setGuid(entityGuid);
                    entity.setCreateUser(userId);
                    insertBasicDataDao.insertRadarradiatefeatureComponentData(tableName.toUpperCase(),entity);

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",entityGuid);
                    relationMap.put("oldGuid",map.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                }
            }
        }
    }
    /**
     * 电子侦查
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addSensorElectronicreconnaisSancerAbility(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            EleabilityComponentDO component = new EleabilityComponentDO();
            BeanUtils.populate(component, eachData);
            //查询此组件是否是公有数据
            Map<String,Object> map = datasensorelectronicreconnaissancerabilityMapper.selectByGuid1(eachData.get("guid").toString());
            if("admin".equals(map.get("createUser"))){
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(), component);
                }
            }else{
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(eachData.get("guid").toString());

                //如果存在公有与上级建立关系，并更新私有组件
                if(list.size() > 0){
                    // 私有组件覆盖公有组件
                    EleabilityComponentDO entity = new EleabilityComponentDO();
                    BeanUtils.populate(entity, map);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(),entity);
                }else{
                    EleabilityComponentDO entity = new EleabilityComponentDO();
                    BeanUtils.populate(entity, map);

                    //复制私有组件为公有组件
                    entity.setGuid(entityGuid);
                    entity.setCreateUser(userId);
                    insertBasicDataDao.insertElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(),entity);

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",entityGuid);
                    relationMap.put("oldGuid",map.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                }
            }
        }
    }
    /**
     * 通信数据链
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addComms(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            CommComponentDO component = new CommComponentDO();
            BeanUtils.populate(component, eachData);

            //查询此组件是否是公有数据
            Map<String,Object> map = datacommMapper.selectByGuid(eachData.get("componentguid").toString());
            if("admin".equals(map.get("createUser"))){
                // 被复制对象的原有组件关系永远在前面，componentNumber就不会重复
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertCommComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    //查询是否存在
                    int num = getBasicDataDao.selectcommCount(tableName.toUpperCase(), entityGuid,userId);
                    if(num < 1){
                        insertBasicDataDao.insertCommComponentData(tableName.toUpperCase(), component);
                    }else{
                        updateBasicDataDao.updateCommComponentData(tableName.toUpperCase(), component);
                    }
                }
            }else{
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(eachData.get("componentguid").toString());
                //如果存在公有与上级建立关系，并更新私有组件
                if(list.size() > 0){
                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(eachData.get("componentguid").toString());
                    component.setComponentid(Integer.valueOf(map.get("id").toString()));
                    component.setId(entityId);
                    component.setComponentnumber(j+1);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertCommComponentData(tableName.toUpperCase(), component);

                    // 私有组件覆盖公有组件
                    DatacommDO entity = new DatacommDO();
                    BeanUtils.populate(entity, map);
                    updateBasicDataDao.updateCommOverallData(entity);
                }else{
                    DatacommDO entity = new DatacommDO();
                    BeanUtils.populate(entity, map);
                    String newGuid1 = UUID.randomUUID().toString();

                    //复制私有组件为公有组件
                    entity.setGuid(newGuid1);
                    entity.setCreateUser(userId);
                    insertBasicDataDao.insertCommOverallData(entity);

                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(newGuid);
                    component.setComponentid(entity.getId());
                    component.setId(entityId);
                    component.setComponentnumber(j+1);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertCommComponentData(tableName.toUpperCase(), component);

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",newGuid);
                    relationMap.put("oldGuid",map.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                }
            }
        }
    }
    /**
     * 挂架
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addMounts(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            MountComponentDO component = new MountComponentDO();
            BeanUtils.populate(component, eachData);

            //查询此组件是否是公有数据
            Map<String,Object> map = datamountMapper.selectByGuid(eachData.get("componentguid").toString());
            if("admin".equals(map.get("createUser"))){
                // 被复制对象的原有组件关系永远在前面，componentNumber就不会重复
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值,新增加的组件的componentNumber为最大值加1
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertMountComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertMountComponentData(tableName.toUpperCase(), component);
                }
            }else{
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(eachData.get("componentguid").toString());
                //如果存在公有与上级建立关系，并更新私有组件
                if(list.size() > 0){
                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(eachData.get("componentguid").toString());
                    component.setComponentid(Integer.valueOf(map.get("id").toString()));
                    component.setId(entityId);
                    component.setComponentnumber(j+1);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertMountComponentData(tableName.toUpperCase(), component);

                    // 私有组件覆盖公有组件
                    DatamountDO entity = new DatamountDO();
                    BeanUtils.populate(entity, map);
                    updateBasicDataDao.updateMountOverallData(entity);
                }else{
                    DatamountDO entity = new DatamountDO();
                    BeanUtils.populate(entity, map);
                    String newGuid1 = UUID.randomUUID().toString();

                    //复制私有组件为公有组件
                    entity.setGuid(newGuid1);
                    entity.setCreateUser(userId);
                    insertBasicDataDao.insertMountOverallData(entity);

                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(newGuid);
                    component.setComponentid(entity.getId());
                    component.setId(entityId);
                    component.setComponentnumber(j+1);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertMountComponentData(tableName.toUpperCase(), component);

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",newGuid);
                    relationMap.put("oldGuid",map.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                }
            }
        }
    }
    /**
     * 挂载方案
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addLoadouts(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            LoadoutComponentDO component = new LoadoutComponentDO();
            BeanUtils.populate(component, eachData);

            //查询此组件是否是公有数据
            Map<String,Object> map = dataloadoutMapper.selectByGuid(eachData.get("componentguid").toString());
            if("admin".equals(map.get("createUser"))){
                // 被复制对象的原有组件关系永远在前面，componentNumber就不会重复
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 挂载方案关系表没有componentNumber列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertLoadoutComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertLoadoutComponentData(tableName.toUpperCase(), component);
                }
            }else{
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(eachData.get("componentguid").toString());

                //如果存在公有与上级建立关系，并更新私有组件
                if(list.size() > 0){
                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(eachData.get("componentguid").toString());
                    component.setComponentid(Integer.valueOf(map.get("id").toString()));
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertLoadoutComponentData(tableName.toUpperCase(), component);

                    // 私有组件覆盖公有组件
                    LoadoutComponentDO entity = new LoadoutComponentDO();
                    BeanUtils.populate(entity, map);
                    updateBasicDataDao.updateLoadoutComponentData(tableName.toUpperCase(), entity);
                }else{
                    DataloadoutDO entity = new DataloadoutDO();
                    BeanUtils.populate(entity, map);
                    String newGuid1 = UUID.randomUUID().toString();

                    //复制私有组件为公有组件
                    entity.setGuid(newGuid1);
                    entity.setCreateUser(userId);
                    entity.setId(entityId);
                    insertBasicDataDao.insertLoadoutOverallData(entity);

                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(newGuid);
                    component.setComponentid(Integer.valueOf(map.get("id").toString()));
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertLoadoutComponentData(tableName.toUpperCase(), component);

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",newGuid);
                    relationMap.put("oldGuid",map.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                }
            }
        }
    }
    /**
     * 信号特征
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addsignatures(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            SignatureComponentDO component = new SignatureComponentDO();
            for(Object key: eachData.keySet())
            {
                String value =eachData.get(key)+"";
                if(value.indexOf("千米")!=-1)
                {
                    value= value.substring(0,value.indexOf("千米"));
                    eachData.put(key,new BigDecimal(value).divide(new BigDecimal(1.852),4,ROUND_HALF_DOWN));
                }else if(value.indexOf("dB平方米")!=-1)
                {
                    value= value.substring(0,value.indexOf("dB平方米"));
                    eachData.put(key,value);
                }else if(value.indexOf("dB")!=-1){
                    value= value.substring(0,value.indexOf("dB"));
                    eachData.put(key,value);
                }
            }
            BeanUtils.populate(component, eachData);
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 该组件没有componentID、componentGUID列
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertSignatureComponentData(tableName.toUpperCase(), component);
                }
            } else {
                component.setGuid(entityGuid);
                component.setId(entityId);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                //查询是否存在
                int num = getBasicDataDao.selectBytype(tableName.toUpperCase(), entityGuid,userId,String.valueOf(component.getType()));
                if(num < 1){
                    insertBasicDataDao.insertSignatureComponentData(tableName.toUpperCase(), component);
                }else{
                    updateBasicDataDao.updateSignatureComponentData(tableName.toUpperCase(), component);
                }
            }
        }
    }
    /**
     * 推进器系统
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addPropulsion(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            PropulsionComponentDO component = new PropulsionComponentDO();
            BeanUtils.populate(component, eachData);
            Map<String,Object> map = datapropulsionMapper.selectByGuid(eachData.get("componentguid").toString());
            if("admin".equals(map.get("createUser"))){
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertPropulsionComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertPropulsionComponentData(tableName.toUpperCase(), component);
                }
            }else{
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(eachData.get("componentguid").toString());

                //如果存在公有与上级建立关系，并更新私有组件
                if(list.size() > 0){
                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(eachData.get("componentguid").toString());
                    component.setComponentid(Integer.valueOf(map.get("id").toString()));
                    component.setId(entityId);
                    component.setComponentnumber(j+1);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertPropulsionComponentData(tableName.toUpperCase(), component);

                    // 私有组件覆盖公有组件
                    DatapropulsionDO entity = new DatapropulsionDO();
                    BeanUtils.populate(entity, map);
                    updateBasicDataDao.updatePropulsionOverallData(entity);
                }else{
                    DatapropulsionDO entity = new DatapropulsionDO();
                    BeanUtils.populate(entity, map);
                    String newGuid1 = UUID.randomUUID().toString();

                    //复制私有组件为公有组件
                    entity.setGuid(newGuid1);
                    entity.setCreateUser(userId);
                    entity.setId(entityId);
                    insertBasicDataDao.insertPropulsionOverallData(entity);

                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(newGuid1);
                    component.setComponentid(entity.getId());
                    component.setId(entityId);
                    component.setComponentnumber(j+1);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertPropulsionComponentData(tableName.toUpperCase(), component);

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",newGuid);
                    relationMap.put("oldGuid",map.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                }
            }

        }
    }
    /**
     * 燃油
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addFuel(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            FuelComponentDO component = new FuelComponentDO();
            BeanUtils.populate(component, eachData);
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 取表中已存在的最大ComponentNumber值
                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertFuelComponentData(tableName.toUpperCase(), component);
                }
            } else {
                // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                component.setGuid(entityGuid);
                component.setId(entityId);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertFuelComponentData(tableName.toUpperCase(), component);
            }
        }
    }
    /**
     * 航空保障设施
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addAircraftfacilities(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            AircraftfacilityComponentDO component = new AircraftfacilityComponentDO();
            BeanUtils.populate(component, eachData);
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 取表中已存在的最大ComponentNumber值
                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertAircraftFacilityComponentData(tableName.toUpperCase(), component);
                }
            } else {
                // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                component.setGuid(entityGuid);
                component.setId(entityId);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertAircraftFacilityComponentData(tableName.toUpperCase(), component);
            }
        }
    }
    /**
     * 弹药库
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addMagazines(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            MagazineComponentDO component = new MagazineComponentDO();
            BeanUtils.populate(component, eachData);
            //查询此组件是否是公有数据
            Map<String,Object> map = datamagazineMapper.selectByGuid(eachData.get("componentguid").toString());
            if("admin".equals(map.get("createUser"))){
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertMagazineComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertMagazineComponentData(tableName.toUpperCase(), component);
                }
            }else{
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(eachData.get("componentguid").toString());

                //如果存在公有与上级建立关系，并更新私有组件
                if(list.size() > 0){
                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(eachData.get("componentguid").toString());
                    component.setComponentid(Integer.valueOf(map.get("id").toString()));
                    component.setId(entityId);
                    component.setComponentnumber(j+1);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertMagazineComponentData(tableName.toUpperCase(), component);

                    // 私有组件覆盖公有组件
                    DatamagazineDO entity = new DatamagazineDO();
                    BeanUtils.populate(entity, map);
                    updateBasicDataDao.updateMagazineOverallData(entity);
                }else{
                    DatamagazineDO entity = new DatamagazineDO();
                    BeanUtils.populate(entity, map);
                    String newGuid1 = UUID.randomUUID().toString();

                    //复制私有组件为公有组件
                    entity.setGuid(newGuid1);
                    entity.setCreateUser(userId);
                    insertBasicDataDao.insertMagazineOverallData(entity);

                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(newGuid);
                    component.setComponentid(entity.getId());
                    component.setId(entityId);
                    component.setComponentnumber(j+1);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertMagazineComponentData(tableName.toUpperCase(), component);

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",newGuid);
                    relationMap.put("oldGuid",map.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                }
            }
        }
    }
    /**
     * 有效目标
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addTargets(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            TargetComponentDO component = new TargetComponentDO();
            BeanUtils.populate(component, eachData);
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 该组件没有componentID、componentGUID列
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertTargetComponentData(tableName.toUpperCase(), component);
                }
            } else {
                // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                component.setGuid(entityGuid);
                component.setId(entityId);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertTargetComponentData(tableName.toUpperCase(), component);
            }
        }
    }
    /**
     * 战斗部
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addWarheads(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            WarheadComponentDO component = new WarheadComponentDO();
            BeanUtils.populate(component, eachData);
            //查询此组件是否是公有数据
            Map<String,Object> map = datawarheadMapper.selectByGuid(eachData.get("componentguid").toString());
            if("admin".equals(map.get("createUser"))){
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertWarheadComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWarheadComponentData(tableName.toUpperCase(), component);
                }
            }else{
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(eachData.get("componentguid").toString());

                //如果存在公有与上级建立关系，并更新私有组件
                if(list.size() > 0){
                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(eachData.get("componentguid").toString());
                    component.setComponentid(Integer.valueOf(map.get("id").toString()));
                    component.setId(entityId);
                    component.setComponentnumber(j+1);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertWarheadComponentData(tableName.toUpperCase(), component);

                    // 私有组件覆盖公有组件
                    DatawarheadDO entity = new DatawarheadDO();
                    BeanUtils.populate(entity, map);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateWarheadOverallData(entity);
                }else{
                    DatawarheadDO entity = new DatawarheadDO();
                    BeanUtils.populate(entity, map);
                    String newGuid1 = UUID.randomUUID().toString();
                    //查看战斗部是否有真实武器dbid
                    if ("5002".equals(String.valueOf(entity.getType()))) {
                        //查询真实武器是不是私有数据
                        Map<String,Object> dataweaponMap = dataweaponMapper.selectByGuid(String.valueOf(map.get("realweaponguid")));
                        List realWeaponList = new ArrayList();
                        realWeaponList.add(dataweaponMap);
                        Map<String,Object>  realWeaponMap =  this.realWeaponGuid(entityGuid, realWeaponList,userId);
                        // realWeaponMap为空武器已是公有数据，使用原有真实武器dbid，否则使用新dbid。
                        if(realWeaponMap != null && realWeaponMap.size() >0){
                            // 是武器类型战斗部
                            entity.setDamagepoints(Double.valueOf(String.valueOf(realWeaponMap.get("realweaponid"))));
                            entity.setDamagepointsguid(String.valueOf(realWeaponMap.get("realweaponguid")));
                        }
                    }
                    //复制私有组件为公有组件
                    entity.setGuid(newGuid1);
                    entity.setCreateUser(userId);
                    insertBasicDataDao.insertWarheadOverallData(entity);

                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName, entityGuid);
                    // 私有组件和新实体建立关系
                    component.setGuid(entityGuid);
                    component.setComponentguid(newGuid1);
                    component.setComponentid(entity.getId());
                    component.setId(entityId);
                    component.setComponentnumber(componentNumber+1);
                    component.setCreateUser(userId);
                    insertBasicDataDao.insertWarheadComponentData(tableName, component);

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",newGuid1);
                    relationMap.put("oldGuid",map.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                }
            }
        }
    }
    /**
     * 停靠设施
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addDockingFacilities(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            DockingfacilityComponentDO component = new DockingfacilityComponentDO();
            BeanUtils.populate(component, eachData);
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 取表中已存在的最大ComponentNumber值
                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertDockingFacilityComponentData(tableName.toUpperCase(), component);
                }
            } else {
                // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                component.setGuid(entityGuid);
                component.setId(entityId);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertDockingFacilityComponentData(tableName.toUpperCase(), component);
            }
        }
    }
    /**
     * 使用规则
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addUsageRules(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            WraComponentDO component = new WraComponentDO();
            BeanUtils.populate(component, eachData);
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 该组件没有componentID、componentGUID列
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWraComponentData(tableName.toUpperCase(), component);
                }
            } else {
                // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                component.setGuid(entityGuid);
                component.setId(entityId);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertWraComponentData(tableName.toUpperCase(), component);
            }
        }
    }
    /**
     * 武器毁伤能力
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addWeapondAmageAbility(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            DamageabilityComponentDO component = new DamageabilityComponentDO();
            BeanUtils.populate(component, eachData);
            if (eachData.containsKey("editStatus")) {
                Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                if (editStatus == 1) {
                    // 新增组件的情况
                    // 该组件没有componentID、componentGUID列
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWeapondamageabilityComponentData(tableName.toUpperCase(), component);
                }
            } else {
                // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                component.setGuid(entityGuid);
                component.setId(entityId);
                component.setCreateUser(userId);
                component.setUpdateUser(userId);
                insertBasicDataDao.insertWeapondamageabilityComponentData(tableName.toUpperCase(), component);
            }
        }
    }
    /**
     * 性能
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addPerformance(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            PerformanceComponentDO component = new PerformanceComponentDO();
            BeanUtils.populate(component, eachData);
            //查询此组件是否是公有数据
            Map<String,Object> map = datapropulsionperformanceMapper.selectByGuid(eachData.get("guid").toString(),eachData.get("altitudeband").toString(),eachData.get("throttle").toString());
            if("admin".equals(map.get("createUser"))){
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertPerformanceComponentData(tableName.toUpperCase(), component);
                    }
                } else {
                    // 原被复制的对象的组件数据，替换为新实体/组件的编号，插入数据
                    component.setGuid(entityGuid);
                    component.setId(entityId);
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertPerformanceComponentData(tableName.toUpperCase(), component);
                }
            }else{
                String guid;
                if(eachData.containsKey("componentguid")){
                    guid = eachData.get("componentguid").toString();
                }else{
                    guid = eachData.get("guid").toString();
                }
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(guid);

                //如果存在公有与上级建立关系，并更新私有组件
                if(list.size() > 0){
                    // 私有组件覆盖公有组件
                    PerformanceComponentDO entity = new PerformanceComponentDO();
                    BeanUtils.populate(entity, map);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updatePerformanceComponentData(tableName.toUpperCase(),entity);
                }else{
                    PerformanceComponentDO entity = new PerformanceComponentDO();
                    BeanUtils.populate(entity, map);

                    //复制私有组件为公有组件
                    entity.setGuid(entityGuid);
                    entity.setCreateUser(userId);
                    insertBasicDataDao.insertPerformanceComponentData(tableName.toUpperCase(),entity);

//                    // 新增私有组件与公有组件映射关系
//                    Map<String,Object> relationMap = new HashMap<>();
//                    relationMap.put("newGuid",entityGuid);
//                    relationMap.put("oldGuid",map.get("guid").toString());
//                    relationMap.put("createUser",userId);
//                    dataRelationDao.insertDataRelationData(relationMap);
                }
            }
        }
    }
    /**
     * 武器或弹药库武器
     *@author 徐佩
     *@date 2022/4/2 10:24
     *@param
     *@return void
     */
    private void addWeapons(List<Object> tableData,String tableName,String newGuid,String entityGuid,Integer entityId,String userId)throws Exception{
        String lowerCaseTableName = tableName.toLowerCase();
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            String recordGuid = UUID.randomUUID().toString();
            Map<String,Object> map = null;
            //挂架武器
            if(lowerCaseTableName.equals("datamountweapons")){
                if (!eachData.containsKey("editStatus")) {
                    map = datamountweaponsMapper.selectGuid(eachData.get("guid").toString(),eachData.get("componentguid").toString());
                }
            }
            //挂架弹药库
            if(lowerCaseTableName.equals("datamountmagazineweapons")){
                if (!eachData.containsKey("editStatus")) {
                    map = datamountmagazineweaponsMapper.selectGuid(eachData.get("guid").toString(),eachData.get("componentguid").toString());
                }
            }
            //挂载方案里的弹药库
            if(lowerCaseTableName.equals("dataloadoutweapons")){
                if (!eachData.containsKey("editStatus")) {
                    map = dataloadoutweaponsMapper.selectGuid(eachData.get("guid").toString(),eachData.get("componentguid").toString());
                }
            }
            //弹药库
            if(lowerCaseTableName.equals("datamagazineweapons")){
                //查看弹药库是否是公有
                if (!eachData.containsKey("editStatus")) {
                    map = datamagazineweaponsMapper.selectGuid(eachData.get("guid").toString(),eachData.get("componentguid").toString());
                }
            }
            if(map != null && !"admin".equals(map.get("createUser"))){
                //查看武器记录是否是公有
                Map<String,Object> recordMap = dataweaponrecordMapper.selectByGuid(map.get("componentguid").toString());
                if(recordMap != null && !"admin".equals(recordMap.get("createUser"))){
                    String weapGuid = UUID.randomUUID().toString();
                    //查看武器是否是公有
                    Map<String,Object> dataweaponMap = dataweaponMapper.selectByGuid(recordMap.get("componentguid").toString());
                    if(dataweaponMap != null && !"admin".equals(dataweaponMap.get("createUser"))){
                        // 查询私有组件和公有组件的映射关系是否存在
                        List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(eachData.get("guid").toString());

                        if(list.size() > 0){
                            // 私有组件覆盖公有组件
                            DataweaponDO entity = new DataweaponDO();
                            BeanUtils.populate(entity, dataweaponMap);
                            entity.setUpdateUser(userId);
                            updateBasicDataDao.updateWeaponOverallData(entity);
                        }else{
                            DataweaponDO entity = new DataweaponDO();
                            BeanUtils.populate(entity, dataweaponMap);
                            entity.setGuid(weapGuid);
                            entity.setCreateUser(userId);
                            //新增武器表
                            insertBasicDataDao.insertWeaponOverallData(entity);
                            entityId = entity.getId();

                            // 新增私有组件与公有组件映射关系
                            Map<String,Object> relationMap = new HashMap<>();
                            relationMap.put("newGuid",weapGuid);
                            relationMap.put("oldGuid",dataweaponMap.get("guid").toString());
                            relationMap.put("createUser",userId);
                            dataRelationDao.insertDataRelationData(relationMap);
                        }

                        //插入武器记录表
                        WeaponRecordComponentDO recordComponentDO = new WeaponRecordComponentDO();
                        BeanUtils.populate(recordComponentDO, recordMap);
                        recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(entityId)));
                        recordComponentDO.setComponentguid(String.valueOf(weapGuid));
                        recordComponentDO.setId(null);
                        recordComponentDO.setGuid(recordGuid);
                        recordComponentDO.setCreateUser(userId);
                        insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);
                        Integer recordId = recordComponentDO.getId();

                        String tableName1 ="";
                        //挂架武器
                        if(lowerCaseTableName.equals("datamountweapons")){
                            tableName1 ="datamountweapons";
                            WeaponComponentDO weaponComponentDO = new WeaponComponentDO();
                            BeanUtils.populate(weaponComponentDO, map);
                            weaponComponentDO.setGuid(entityGuid);
                            weaponComponentDO.setCreateUser(userId);
                            weaponComponentDO.setComponentguid(recordGuid);
                            weaponComponentDO.setComponentid(recordId);
                            weaponComponentDO.setComponentnumber(j+1);
                            insertBasicDataDao.insertWeaponComponentData(tableName1.toUpperCase(),weaponComponentDO);
                        }
                        //挂架弹药库
                        if(lowerCaseTableName.equals("datamountmagazineweapons")){
                            tableName1 ="datamountmagazineweapons";
                            WeaponComponentDO weaponComponentDO = new WeaponComponentDO();
                            BeanUtils.populate(weaponComponentDO, map);
                            weaponComponentDO.setGuid(entityGuid);
                            weaponComponentDO.setCreateUser(userId);
                            weaponComponentDO.setComponentguid(recordGuid);
                            weaponComponentDO.setComponentid(recordId);
                            weaponComponentDO.setComponentnumber(j+1);
                            insertBasicDataDao.insertWeaponComponentData(tableName1.toUpperCase(),weaponComponentDO);
                        }
                        //挂载方案里的弹药库
                        if(lowerCaseTableName.equals("dataloadoutweapons")){
                            tableName1 ="dataloadoutweapons";
                            LoadoutweaponComponentDO loadoutweaponComponentDO = new LoadoutweaponComponentDO();
                            BeanUtils.populate(loadoutweaponComponentDO, map);
                            loadoutweaponComponentDO.setGuid(entityGuid);
                            loadoutweaponComponentDO.setCreateUser(userId);
                            loadoutweaponComponentDO.setComponentguid(recordGuid);
                            loadoutweaponComponentDO.setComponentid(recordId);
                            loadoutweaponComponentDO.setComponentnumber(j+1);
                            insertBasicDataDao.insertLoadoutweapondComponentData(tableName1.toUpperCase(),loadoutweaponComponentDO);
                        }
                        //弹药库
                        if(lowerCaseTableName.equals("datamagazineweapons")){
                            tableName1 ="datamagazineweapons";
                            //插入弹药库
                            MagazineComponentDO magazineComponentDO = new MagazineComponentDO();
                            BeanUtils.populate(magazineComponentDO, map);
                            magazineComponentDO.setGuid(entityGuid);
                            magazineComponentDO.setCreateUser(userId);
                            magazineComponentDO.setComponentguid(recordGuid);
                            magazineComponentDO.setComponentid(recordId);
                            magazineComponentDO.setComponentnumber(j+1);
                            insertBasicDataDao.insertMagazineComponentData(tableName1.toUpperCase(),magazineComponentDO);
                        }

                        // 传感器/电子战数据
                        List dataweaponsensorsList = dataweaponsensorsMapper.selectDataweaponsensorsList(dataweaponMap.get("guid").toString());
                        if(dataweaponsensorsList != null && dataweaponsensorsList.size() > 0){
                            for (int k = 0; k < dataweaponsensorsList.size(); k++) {
                                HashMap eachData1 = (HashMap)dataweaponsensorsList.get(k);
                                SensorComponentDO component = new SensorComponentDO();
                                BeanUtils.populate(component, eachData1);
                                //查询此组件是否是公有数据
                                Map<String,Object> datasensorMap = datasensorMapper.selectByGuid(eachData1.get("componentguid").toString());
                                // 处理伪装传感器
                                if(datasensorMap != null && datasensorMap.get("masqueradeasguid") != null && !datasensorMap.get("masqueradeasguid").equals("")){
                                    String newGuid1 = this.addSensor(component,eachData1,"datasensor",entityGuid,entityId,userId,datasensorMap,0);
                                    //传感器组
                                    Map<String,Object> map1 = datasensorgroupMapper.selectByGuid(eachData1.get("componentguid").toString(),"",eachData1.get("componentnumber").toString());
                                    if(map1 != null){
                                        Map<String,Object> map2 = datasensorMapper.selectByGuid(map1.get("componentguid").toString());
                                        SensorComponentDO component1 = new SensorComponentDO();
                                        tableName = "datasensorsensorgroups";
                                        String guid = this.addSensor(component1,eachData1,tableName,newGuid1,entityId,userId,map2,2);
                                        Map<String,Object> sensorMap = datasensorMapper.selectByGuid(guid);
                                        DatasensorDO datasensorDO = new DatasensorDO();
                                        datasensorDO.setGuid(sensorMap.get("guid").toString());
                                        datasensorDO.setMasqueradeas(Integer.valueOf(sensorMap.get("id").toString()));
                                        datasensorDO.setMasqueradeasguid(sensorMap.get("guid").toString());
                                        updateBasicDataDao.updateSensorOverallData(datasensorDO);
                                    }
                                }
                                String newGuid1 = this.addSensor(component,eachData1,"dataweaponsensors",weapGuid,entityId,userId,datasensorMap,0);
                                //传感器组
                                Map<String,Object> map1 = datasensorgroupMapper.selectByGuid(eachData.get("componentguid").toString(),"",eachData1.get("componentnumber").toString());
                                if(map1 != null){
                                    Map<String,Object> map2 = datasensorMapper.selectByGuid(map1.get("componentguid").toString());
                                    SensorComponentDO component1 = new SensorComponentDO();
                                    tableName = "datasensorsensorgroups";
                                    this.addSensor(component1,eachData1,tableName,newGuid1,entityId,userId,map2,2);
                                }
                            }
                        }
                        //有效目标数据
                        List dataweapontargetsList = dataweapontargetsMapper.selectDataWeaponTargetsList(dataweaponMap.get("guid").toString());
                        if(dataweaponsensorsList != null && dataweaponsensorsList.size() > 0){
                            this.addTargets(dataweapontargetsList,"dataweapontargets",null,weapGuid,entityId,userId);
                        }
                        // 战斗部数据
                        List dataweaponwarheadsList = dataweaponwarheadsMapper.selectDataWeaponWarHeadsList(dataweaponMap.get("guid").toString());
                        if(dataweaponwarheadsList != null && dataweaponwarheadsList.size() > 0){
                            this.addWarheads(dataweaponwarheadsList,"dataweaponwarheads",null,weapGuid,entityId,userId);
                        }
                        //通信/数据链数据
                        List dataweaponcommsList = dataweaponcommsMapper.selectDataweaponcommsList(dataweaponMap.get("guid").toString());
                        if(dataweaponcommsList != null && dataweaponcommsList.size() > 0){
                            this.addComms(dataweaponcommsList,"dataweaponcomms",null,weapGuid,entityId,userId);
                        }
                        //目标指示器数据
                        List dataweapondirectorsList  = dataweapondirectorsMapper.selectDataweapondirectorsList(dataweaponMap.get("guid").toString());
                        if(dataweapondirectorsList != null && dataweapondirectorsList.size() > 0){
                            this.copyPrivateComponentData("dataweapondirectors",weapGuid,entityId,dataweapondirectorsList,userId);
                        }
                        // 信号特征数据
                        List dataweaponsignaturesList  = dataweaponsignaturesMapper.selectDataweaponsignaturesList(dataweaponMap.get("guid").toString());
                        if(dataweaponsignaturesList != null && dataweaponsignaturesList.size() > 0){
                            this.copyPrivateComponentData("dataweaponsignatures",weapGuid,entityId,dataweaponsignaturesList,userId);
                        }
                        //属性数据
                        List dataweaponcodesList  = dataweaponcodesMapper.selectDataweaponcodesList(dataweaponMap.get("guid").toString());
                        if(dataweaponcodesList != null && dataweaponcodesList.size() > 0){
                            this.copyPrivateComponentData("dataweaponcodes",weapGuid,entityId,dataweaponcodesList,userId);
                        }
                        //推进系统数据
                        List dataweaponpropulsionList  = dataweaponpropulsionMapper.selectDataweaponpropulsionList(dataweaponMap.get("guid").toString());
                        if(dataweaponpropulsionList != null && dataweaponpropulsionList.size() > 0){
                            this.copyPrivateComponentData("dataweaponpropulsion",weapGuid,entityId,dataweaponpropulsionList,userId);
                        }
                        //燃油数据
                        List dataweaponfuelList  = dataweaponfuelMapper.selectDataweaponfuelList(dataweaponMap.get("guid").toString());
                        if(dataweaponfuelList != null && dataweaponfuelList.size() > 0){
                            this.copyPrivateComponentData("dataweaponfuel",weapGuid,entityId,dataweaponfuelList,userId);
                        }
                        //武器使用规则数据
                        List dataweaponwraList  = dataweaponwraMapper.selectDataweaponwraList(dataweaponMap.get("guid").toString());
                        if(dataweaponwraList != null && dataweaponwraList.size() > 0){
                            this.copyPrivateComponentData("dataweaponwra",weapGuid,entityId,dataweaponwraList,userId);
                        }
                        //武器杀伤性能数据
                        List dataweapondamageabilityList  = dataweapondamageabilityMapper.selectDataweapondamageabilityList(dataweaponMap.get("guid").toString());
                        if(dataweapondamageabilityList != null && dataweapondamageabilityList.size() > 0){
                            this.copyPrivateComponentData("dataweapondamageability",weapGuid,entityId,dataweapondamageabilityList,userId);
                        }
                    }else{
                        String tableName1 ="";
                        //弹药库
                        if(lowerCaseTableName.equals("datamagazineweapons")){
                            tableName1 ="datamagazineweapons";
                            //插入弹药库
                            MagazineComponentDO magazineComponentDO = new MagazineComponentDO();
                            BeanUtils.populate(magazineComponentDO, map);
                            magazineComponentDO.setGuid(entityGuid);
                            magazineComponentDO.setCreateUser(userId);
                            insertBasicDataDao.insertMagazineComponentData(tableName1,magazineComponentDO);
                        }
                        //挂架武器
                        if(lowerCaseTableName.equals("datamountweapons")){
                            tableName1 ="datamountweapons";
                            WeaponComponentDO weaponComponentDO = new WeaponComponentDO();
                            BeanUtils.populate(weaponComponentDO, map);
                            weaponComponentDO.setGuid(entityGuid);
                            weaponComponentDO.setCreateUser(userId);
                            insertBasicDataDao.insertWeaponComponentData(tableName1,weaponComponentDO);
                        }
                        //挂架弹药库
                        if(lowerCaseTableName.equals("datamountmagazineweapons")){
                            tableName1 ="datamountmagazineweapons";
                            WeaponComponentDO weaponComponentDO = new WeaponComponentDO();
                            BeanUtils.populate(weaponComponentDO, map);
                            weaponComponentDO.setGuid(entityGuid);
                            weaponComponentDO.setCreateUser(userId);
                            insertBasicDataDao.insertWeaponComponentData(tableName1,weaponComponentDO);
                        }
                        //挂载方案里的弹药库
                        if(lowerCaseTableName.equals("dataloadoutweapons")){
                            tableName1 ="dataloadoutweapons";
                            LoadoutweaponComponentDO loadoutweaponComponentDO = new LoadoutweaponComponentDO();
                            BeanUtils.populate(loadoutweaponComponentDO, map);
                            loadoutweaponComponentDO.setGuid(entityGuid);
                            loadoutweaponComponentDO.setCreateUser(userId);
                            insertBasicDataDao.insertLoadoutweapondComponentData(tableName1,loadoutweaponComponentDO);
                        }
                    }

                }
            }else{
                //挂架武器关系表
                if(lowerCaseTableName.equals("datamountweapons")){
                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName, entityGuid);
                    WeaponComponentDO component = new WeaponComponentDO();
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    WeaponRecordComponentDO recordComponentDO = new WeaponRecordComponentDO();
                    BeanUtils.populate(recordComponentDO, eachData);
                    if(map ==null){
                        recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                        recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                        recordComponentDO.setGuid(recordGuid);
                        // 用于获取自增id
                        recordComponentDO.setId(null);
                        recordComponentDO.setCreateUser(userId);
                        recordComponentDO.setUpdateUser(userId);
                        insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);
                        component.setComponentguid(recordComponentDO.getGuid());
                        component.setComponentid(recordComponentDO.getId());
                    }else{
                        recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                        recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                        recordComponentDO.setGuid(recordGuid);
                        // 用于获取自增id
                        recordComponentDO.setId(null);
                        recordComponentDO.setCreateUser(userId);
                        recordComponentDO.setUpdateUser(userId);
                        insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);

                        component.setComponentguid(map.get("componentguid").toString());
                        component.setComponentid(Integer.valueOf(map.get("componentid").toString()));
                    }

                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWeaponComponentData(tableName, component);
                }
                //挂架弹药库关系表
                if(lowerCaseTableName.equals("datamountmagazineweapons")){
                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName, entityGuid);
                    WeaponComponentDO component = new WeaponComponentDO();
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    WeaponRecordComponentDO recordComponentDO = new WeaponRecordComponentDO();
                    BeanUtils.populate(recordComponentDO, eachData);
                    if(map ==null){
                        recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                        recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                        recordComponentDO.setGuid(recordGuid);
                        // 用于获取自增id
                        recordComponentDO.setId(null);
                        recordComponentDO.setCreateUser(userId);
                        recordComponentDO.setUpdateUser(userId);
                        insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);
                        component.setComponentguid(recordComponentDO.getGuid());
                        component.setComponentid(recordComponentDO.getId());
                    }else{
                        recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                        recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                        recordComponentDO.setGuid(recordGuid);
                        // 用于获取自增id
                        recordComponentDO.setId(null);
                        recordComponentDO.setCreateUser(userId);
                        recordComponentDO.setUpdateUser(userId);
                        insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);

                        component.setComponentguid(map.get("componentguid").toString());
                        component.setComponentid(Integer.valueOf(map.get("componentid").toString()));
                    }

                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWeaponComponentData(tableName, component);
                }
                if(lowerCaseTableName.equals("dataloadoutweapons")){
                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName, entityGuid);
                    LoadoutweaponComponentDO component = new LoadoutweaponComponentDO();
                    BeanUtils.populate(component, eachData);
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    WeaponRecordComponentDO recordComponentDO = new WeaponRecordComponentDO();
                    BeanUtils.populate(recordComponentDO, eachData);
                    if(map ==null){
                        recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                        recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                        recordComponentDO.setGuid(recordGuid);
                        // 用于获取自增id
                        recordComponentDO.setId(null);
                        recordComponentDO.setCreateUser(userId);
                        recordComponentDO.setUpdateUser(userId);
                        insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);
                        component.setComponentguid(recordComponentDO.getGuid());
                        component.setComponentid(recordComponentDO.getId());
                    }else{
                        recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                        recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                        recordComponentDO.setGuid(recordGuid);
                        // 用于获取自增id
                        recordComponentDO.setId(null);
                        recordComponentDO.setCreateUser(userId);
                        recordComponentDO.setUpdateUser(userId);
                        insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);

                        component.setComponentguid(map.get("componentguid").toString());
                        component.setComponentid(Integer.valueOf(map.get("componentid").toString()));
                    }
                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertLoadoutweapondComponentData(tableName, component);
                }
                if(lowerCaseTableName.equals("datamagazineweapons")){
                    int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName, entityGuid);
                    WeaponComponentDO component = new WeaponComponentDO();
                    component.setComponentnumber(componentNumber+1);
                    component.setId(entityId);
                    component.setGuid(entityGuid);
                    WeaponRecordComponentDO recordComponentDO = new WeaponRecordComponentDO();
                    BeanUtils.populate(recordComponentDO, eachData);
                    if(map ==null){
                        recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                        recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                        recordComponentDO.setGuid(recordGuid);
                        // 用于获取自增id
                        recordComponentDO.setId(null);
                        recordComponentDO.setCreateUser(userId);
                        recordComponentDO.setUpdateUser(userId);
                        insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);
                        component.setComponentguid(recordComponentDO.getGuid());
                        component.setComponentid(recordComponentDO.getId());
                    }else{
                        recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                        recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                        recordComponentDO.setGuid(recordGuid);
                        // 用于获取自增id
                        recordComponentDO.setId(null);
                        recordComponentDO.setCreateUser(userId);
                        recordComponentDO.setUpdateUser(userId);
                        insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);

                        component.setComponentguid(map.get("componentguid").toString());
                        component.setComponentid(Integer.valueOf(map.get("componentid").toString()));
                    }

                    component.setCreateUser(userId);
                    component.setUpdateUser(userId);
                    insertBasicDataDao.insertWeaponComponentData(tableName, component);
                }
            }
        }

    }
    /**
     * 处理真实武器
     *@author 徐佩
     *@date 2022/4/8 9:57
     *@param
     *@return void
     */
    private Map<String,Object> realWeaponGuid(String entityGuid, List<Object> tableData,String userId) throws Exception{
        String tableName = "";
        Map<String,Object> realWeaponMap = new HashMap<>();
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            DataweaponDO component = new DataweaponDO();
            BeanUtils.populate(component, eachData);
            String weapGuid = UUID.randomUUID().toString();
            Integer entityId = null;
            //查看武器是否是公有
            if(eachData != null && !"admin".equals(eachData.get("createUser"))){
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(eachData.get("guid").toString());
                if(list.size() > 0){
                    // 私有组件覆盖公有组件
                    DataweaponDO entity = new DataweaponDO();
                    BeanUtils.populate(entity, eachData);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateWeaponOverallData(entity);
                    //返回武器id和guid用于关联战斗部的真实武器dbid
                    realWeaponMap = null;
                }else{
                    DataweaponDO entity = new DataweaponDO();
                    BeanUtils.populate(entity, eachData);
                    entity.setGuid(weapGuid);
                    entity.setCreateUser(userId);
                    //新增武器表
                    insertBasicDataDao.insertWeaponOverallData(entity);
                    entityId = entity.getId();

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",weapGuid);
                    relationMap.put("oldGuid",eachData.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                    //返回武器id和guid用于关联战斗部的真实武器dbid
                    realWeaponMap.put("realweaponid",entityId);
                    realWeaponMap.put("realweaponguid",weapGuid);
                }

                // 传感器/电子战数据
                List dataweaponsensorsList = dataweaponsensorsMapper.selectDataweaponsensorsList(eachData.get("guid").toString());
                if(dataweaponsensorsList != null && dataweaponsensorsList.size() > 0){
                    for (int k = 0; k < dataweaponsensorsList.size(); k++) {
                        HashMap eachData1 = (HashMap)dataweaponsensorsList.get(k);
                        SensorComponentDO sensorComponentDO = new SensorComponentDO();
                        BeanUtils.populate(sensorComponentDO, eachData1);
                        //查询此组件是否是公有数据
                        Map<String,Object> datasensorMap = datasensorMapper.selectByGuid(eachData1.get("componentguid").toString());
                        // 处理伪装传感器
                        if(datasensorMap != null && datasensorMap.get("masqueradeasguid") != null){
                            String newGuid1 = this.addSensor(sensorComponentDO,eachData1,"DATASENSOR",entityGuid,entityId,userId,datasensorMap,0);
                            //传感器组
                            Map<String,Object> map1 = datasensorgroupMapper.selectByGuid(eachData1.get("componentguid").toString(),"",eachData1.get("componentnumber").toString());
                            if(map1 != null){
                                Map<String,Object> map2 = datasensorMapper.selectByGuid(map1.get("componentguid").toString());
                                SensorComponentDO component1 = new SensorComponentDO();
                                tableName = "datasensorsensorgroups";
                                String guid = this.addSensor(component1,eachData1,tableName,newGuid1,entityId,userId,map2,2);
                                Map<String,Object> sensorMap = datasensorMapper.selectByGuid(guid);
                                DatasensorDO datasensorDO = new DatasensorDO();
                                datasensorDO.setGuid(sensorMap.get("guid").toString());
                                datasensorDO.setMasqueradeas(Integer.valueOf(sensorMap.get("id").toString()));
                                datasensorDO.setMasqueradeasguid(sensorMap.get("guid").toString());
                                updateBasicDataDao.updateSensorOverallData(datasensorDO);
                            }
                        }
                        String newGuid1 = this.addSensor(sensorComponentDO,eachData1,"DATAWEAPONSENSORS",weapGuid,entityId,userId,datasensorMap,0);
                        //传感器组
                        Map<String,Object> map1 = datasensorgroupMapper.selectByGuid(eachData.get("componentguid").toString(),"",eachData1.get("componentnumber").toString());
                        if(map1 != null){
                            Map<String,Object> map2 = datasensorMapper.selectByGuid(map1.get("componentguid").toString());
                            SensorComponentDO component1 = new SensorComponentDO();
                            tableName = "datasensorsensorgroups";
                            this.addSensor(component1,eachData1,tableName.toUpperCase(),newGuid1,entityId,userId,map2,2);
                        }
                    }
                }
                //有效目标数据
                List dataweapontargetsList = dataweapontargetsMapper.selectDataWeaponTargetsList(eachData.get("guid").toString());
                if(dataweaponsensorsList != null && dataweaponsensorsList.size() > 0){
                    this.addTargets(dataweapontargetsList,"dataweapontargets",null,weapGuid,entityId,userId);
                }
                // 战斗部数据
                List dataweaponwarheadsList = dataweaponwarheadsMapper.selectDataWeaponWarHeadsList(eachData.get("guid").toString());
                if(dataweaponwarheadsList != null && dataweaponwarheadsList.size() > 0){
                    this.addWarheads(dataweaponwarheadsList,"dataweaponwarheads",null,weapGuid,entityId,userId);
                }
                //通信/数据链数据
                List dataweaponcommsList = dataweaponcommsMapper.selectDataweaponcommsList(eachData.get("guid").toString());
                if(dataweaponcommsList != null && dataweaponcommsList.size() > 0){
                    this.addComms(dataweaponcommsList,"dataweaponcomms",null,weapGuid,entityId,userId);
                }
                //目标指示器数据
                List dataweapondirectorsList  = dataweapondirectorsMapper.selectDataweapondirectorsList(eachData.get("guid").toString());
                if(dataweapondirectorsList != null && dataweapondirectorsList.size() > 0){
                    this.copyPrivateComponentData("dataweapondirectors",weapGuid,entityId,dataweapondirectorsList,userId);
                }
                // 信号特征数据
                List dataweaponsignaturesList  = dataweaponsignaturesMapper.selectDataweaponsignaturesList(eachData.get("guid").toString());
                if(dataweaponsignaturesList != null && dataweaponsignaturesList.size() > 0){
                    this.copyPrivateComponentData("dataweaponsignatures",weapGuid,entityId,dataweaponsignaturesList,userId);
                }
                //属性数据
                List dataweaponcodesList  = dataweaponcodesMapper.selectDataweaponcodesList(eachData.get("guid").toString());
                if(dataweaponcodesList != null && dataweaponcodesList.size() > 0){
                    this.copyPrivateComponentData("dataweaponcodes",weapGuid,entityId,dataweaponcodesList,userId);
                }
                //推进系统数据
                List dataweaponpropulsionList  = dataweaponpropulsionMapper.selectDataweaponpropulsionList(eachData.get("guid").toString());
                if(dataweaponpropulsionList != null && dataweaponpropulsionList.size() > 0){
                    this.copyPrivateComponentData("dataweaponpropulsion",weapGuid,entityId,dataweaponpropulsionList,userId);
                }
                //燃油数据
                List dataweaponfuelList  = dataweaponfuelMapper.selectDataweaponfuelList(eachData.get("guid").toString());
                if(dataweaponfuelList != null && dataweaponfuelList.size() > 0){
                    this.copyPrivateComponentData("dataweaponfuel",weapGuid,entityId,dataweaponfuelList,userId);
                }
                //武器使用规则数据
                List dataweaponwraList  = dataweaponwraMapper.selectDataweaponwraList(eachData.get("guid").toString());
                if(dataweaponwraList != null && dataweaponwraList.size() > 0){
                    this.copyPrivateComponentData("dataweaponwra",weapGuid,entityId,dataweaponwraList,userId);
                }
                //武器杀伤性能数据
                List dataweapondamageabilityList  = dataweapondamageabilityMapper.selectDataweapondamageabilityList(eachData.get("guid").toString());
                if(dataweapondamageabilityList != null && dataweapondamageabilityList.size() > 0){
                    this.copyPrivateComponentData("dataweapondamageability",weapGuid,entityId,dataweapondamageabilityList,userId);
                }
            }


        }
        return realWeaponMap;
    }
    /**
     * 复制卫星轨道时先处理卫星是否是公有数据
     *@author 徐佩
     *@date 2022/4/8 9:57
     *@param
     *@return void
     */
    private Map<String,Object> addsatellite(String entityGuid, List<Object> tableData,String userId) throws Exception{
        String tableName = "";
        Map<String,Object> satelliteMap = new HashMap<>();
        String datasatelliteGuid = UUID.randomUUID().toString();
        for(int j=0; j<tableData.size(); j++) {
            HashMap eachData = (HashMap)tableData.get(j);
            DatasatelliteDO datasatelliteDO = new DatasatelliteDO();
            BeanUtils.populate(datasatelliteDO, eachData);
            Integer entityId = datasatelliteDO.getId();
            //查看卫星是否是公有数据
            if(eachData != null && !"admin".equals(eachData.get("createUser"))){
                String guid;
                if(eachData.containsKey("componentguid")){
                    guid = eachData.get("componentguid").toString();
                }else{
                    guid = eachData.get("guid").toString();
                }
                // 查询私有组件和公有组件的映射关系是否存在
                List<Map<String,Object>> list =  dataRelationDao.selectByPrimaryKey(guid);
                if(list.size() > 0){
                    // 私有组件覆盖公有组件
                    DatasatelliteDO entity = new DatasatelliteDO();
                    BeanUtils.populate(entity, eachData);
                    entity.setUpdateUser(userId);
                    entityId = entity.getId();
                    updateBasicDataDao.updateSatelliteOverallData(entity);
                    //返回武器id和guid用于关联战斗部的真实武器dbid
//                    satelliteMap = null;
                    satelliteMap.put("orbitGuid",entity.getGuid());
                    satelliteMap.put("orbitId",entityId);
                }else{
                    DatasatelliteDO entity = new DatasatelliteDO();
                    BeanUtils.populate(entity, eachData);
                    //复制卫星私有组件为公有组件
                    entity.setGuid(datasatelliteGuid);
                    entity.setCreateUser(userId);
                    entity.setId(null);
                    insertBasicDataDao.insertSatelliteOverallData(entity);
                    entityId = entity.getId();

                    // 新增私有组件与公有组件映射关系
                    Map<String,Object> relationMap = new HashMap<>();
                    relationMap.put("newGuid",datasatelliteGuid);
                    relationMap.put("oldGuid",eachData.get("guid").toString());
                    relationMap.put("createUser",userId);
                    dataRelationDao.insertDataRelationData(relationMap);
                    satelliteMap.put("orbitGuid",datasatelliteGuid);
                    satelliteMap.put("orbitId",entityId);
                }
            }else{
                datasatelliteGuid = datasatelliteDO.getGuid();
            }
            satelliteMap.put("orbitGuid",datasatelliteGuid);
            satelliteMap.put("orbitId",entityId);
            //卫星传感器
            List<Map<String,Object>>  datasatellitesensorsList = datasatellitesensorsMapper.selectByGuid(eachData.get("guid").toString(),"");
            if(datasatellitesensorsList != null && datasatellitesensorsList.size() > 0) {
                for (int i = 0; i < datasatellitesensorsList.size(); i++) {
                    HashMap eachData1 = (HashMap)datasatellitesensorsList.get(i);
                    SensorComponentDO component = new SensorComponentDO();
                    BeanUtils.populate(component, eachData1);
                    //查询此组件是否是公有数据
                    Map<String,Object> datasensorMap = datasensorMapper.selectByGuid(eachData1.get("componentguid").toString());
                    // 处理伪装传感器
                    if(datasensorMap != null && datasensorMap.get("masqueradeasguid") != null){
                        String newGuid1 = this.addSensor(component,eachData1,"DATASENSOR",datasatelliteGuid,entityId,userId,datasensorMap,0);
                        //传感器组
                        Map<String,Object> map1 = datasensorgroupMapper.selectByGuid(eachData1.get("componentguid").toString(),"",eachData1.get("componentnumber").toString());
                        if(map1 != null){
                            Map<String,Object> map2 = datasensorMapper.selectByGuid(map1.get("componentguid").toString());
                            SensorComponentDO component1 = new SensorComponentDO();
                            tableName = "datasensorsensorgroups";
                            String guid = this.addSensor(component1,eachData1,tableName,newGuid1,entityId,userId,map2,2);
                            Map<String,Object> sensorMap = datasensorMapper.selectByGuid(guid);
                            DatasensorDO datasensorDO = new DatasensorDO();
                            datasensorDO.setGuid(sensorMap.get("guid").toString());
                            datasensorDO.setMasqueradeas(Integer.valueOf(sensorMap.get("id").toString()));
                            datasensorDO.setMasqueradeasguid(sensorMap.get("guid").toString());
                            updateBasicDataDao.updateSensorOverallData(datasensorDO);
                        }
                    }
                    String newGuid1 = this.addSensor(component,eachData1,"datasatellitesensors",datasatelliteGuid,entityId,userId,datasensorMap,0);
                    //传感器组
                    Map<String,Object> map1 = datasensorgroupMapper.selectByGuid(eachData.get("componentguid").toString(),"",eachData1.get("componentnumber").toString());
                    if(map1 != null){
                        Map<String,Object> map2 = datasensorMapper.selectByGuid(map1.get("componentguid").toString());
                        SensorComponentDO component1 = new SensorComponentDO();
                        tableName = "datasensorsensorgroups";
                        this.addSensor(component1,eachData1,tableName,newGuid1,entityId,userId,map2,2);
                    }
                }
            }
            //通信/数据链数据
            List datasatellitecommsList = datasatellitecommsMapper.selectByGuid(eachData.get("guid").toString());
            if(datasatellitecommsList != null && datasatellitecommsList.size() > 0) {
                this.addComms(datasatellitecommsList,"datasatellitecomms",null,datasatelliteGuid,entityId,userId);
            }
            //信号特征数据
            List datasatellitesignaturesList = datasatellitesignaturesMapper.selectByGuid(eachData.get("guid").toString());
            if(datasatellitesignaturesList != null && datasatellitesignaturesList.size() > 0) {
                this.addsignatures(datasatellitesignaturesList, "datasatellitesignatures", null, datasatelliteGuid, entityId, userId);
            }
        }
        return satelliteMap;
    }
    /**
     * 添加武器剖面信息
     *@author 徐佩
     *@date 2022/4/15 11:20
     *@param
     *@return java.lang.Boolean
     */
    @Override
    public Boolean addWeaponProfiles(String request) {
        HttpServletRequest request1 = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = jwtUtil.getUserFromToken(request1).getAccount();
        try {
            Map<String,Object> map = JsonUtils.getObjectMapper().readValue(request,Map.class);
            String guid =UUID.randomUUID().toString();
            //复制
            if(map.containsKey("guid")){
                String createUser = map.get("createUser").toString();
                map.put("createUser",userId);
                map.put("updateUser",userId);
                map.put("guid",guid);
                //管理员复制私有数据
                if("admin".equals(userId)){
                    map.put("remark","本数据由用户"+ createUser + "提供");
                }
            }else{
                map.put("createUser",userId);
                map.put("updateUser",userId);
                map.put("guid",guid);
            }
            Integer num = dataweaponprofileDao.insertWeaponProfiles(map);
            if(num > 0){
                return true;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
    /**
     * 复制武器任务剖面
     *@author 徐佩
     *@date 2022/7/7 19:21
     *@param
     *@return java.lang.Boolean
     */
    @Override
    public Boolean copyWeaponProfiles(String request,String guid) {
        HttpServletRequest request1 = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = jwtUtil.getUserFromToken(request1).getAccount();
        try {
            Map<String,Object> map = JsonUtils.getObjectMapper().readValue(request,Map.class);
            Map<String,Object> map1 = (Map) map.get("data");
            //复制
            if(map1.containsKey("guid")){
                String createUser = map1.get("createUser").toString();
                map1.put("createUser",userId);
                map1.put("updateUser",userId);
                map1.put("guid",guid);
                //管理员复制私有数据
                if("admin".equals(userId)){
                    map1.put("remark","本数据由用户"+ createUser + "提供");
                }
            }
            Integer num = dataweaponprofileDao.insertWeaponProfiles(map1);
            if(num > 0){
                return true;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
    /**
     * 导入两行根数txt类型
     *@author 徐佩
     *@date 2022/7/12 10:32
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public Map<String, Object> importSatelliteFileSingle(String id,String guid, MultipartFile[] txtFile) {
        Map<String,Object> map = new HashMap<>();
        String telResult = "";
        int count = 0;
        for (MultipartFile mFile : txtFile) {
            try {
                InputStream inputStream = mFile.getInputStream();
                telResult = txt2String(inputStream);
                String[] telResult1 = telResult.split(System.lineSeparator());
                List<DatasatelliteorbitsDO> list = new ArrayList();
                for (int i = 1; i < telResult1.length; i++) {
                    //退役日期、回收日期，当前时间往后推10年
                    DatasatelliteorbitsDO datasatelliteorbitsDO = new DatasatelliteorbitsDO();
                    Date date = new Date();
                    Calendar cal = Calendar.getInstance();
                    cal.setTime(date);
                    cal.add(Calendar.YEAR,10);

                    count++;
                    String tel1 = telResult1[i].substring(telResult1[i].indexOf(","),telResult1[i].lastIndexOf(","));
                    String tel2 = telResult1[i].substring(telResult1[i].lastIndexOf(","));
                    String missonname = telResult1[i].substring(0,telResult1[i].indexOf(","));
                    String tel = tel1.substring(1) + "\r\n" + tel2.substring(1);
                    String[] s1 = tel2.substring(1).split("\\s+");
                    String internationalNumber = s1[1].trim();
                    // 根据表中最大值加1得到一个新的ComponentNumber
                    int componentNumber = getBasicDataDao.getMaxComponentNumber("dataSatelliteorbits", guid);

                    datasatelliteorbitsDO.setComponentnumber(componentNumber+i);
                    datasatelliteorbitsDO.setTle(tel);
                    datasatelliteorbitsDO.setMissonname(missonname.trim());
                    datasatelliteorbitsDO.setInternationalnumber(internationalNumber);
                    datasatelliteorbitsDO.setGuid(guid);
                    datasatelliteorbitsDO.setId(Integer.valueOf(id));
                    datasatelliteorbitsDO.setOperational(false);
                    datasatelliteorbitsDO.setLaunchdate(new Date());
                    datasatelliteorbitsDO.setCommissioningdate(new Date());
                    datasatelliteorbitsDO.setDecommissioningdate(cal.getTime());
                    datasatelliteorbitsDO.setDeorbitingdate(cal.getTime());
                    datasatelliteorbitsDO.setMissonid("-");
                    datasatelliteorbitsDO.setSatellitenumber(1.00);
                    list.add(datasatelliteorbitsDO);
                }
                insertBasicDataDao.insertSatelliteorbitBatch(list);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        map.put("total",count);
        return map;
    }

    /**
     * 组合导入两行根
     *@author 徐佩
     *@date 2022/7/13 9:54
     *@param cover 是否覆盖，0-不覆盖，新建数据，1-覆盖 更新数据
     *@param guid 卫星id
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public Map<String, Object> importSatelliteFile(Integer cover, String guid, MultipartFile[] excelFile, MultipartFile[] txtFile){
        Map<String,Object> map = new HashMap<>();
        List<Map<String,Object>> excelList = new ArrayList<>();
        List<Map<String,Object>> txtList = new ArrayList<>();
        //excle不为空
        for (MultipartFile mFile : excelFile) {
            try {
                if(!ObjectUtils.isEmpty(mFile) || mFile.getSize() > 0){
                    InputStream inputStream = mFile.getInputStream();
                    Map<String, Object> excleMap = this.readExcle(cover, guid, inputStream);
                    excelList.add(excleMap);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        //txt不为空
        for (MultipartFile mFile : txtFile) {
            try {
                if(!ObjectUtils.isEmpty(mFile) || mFile.getSize() > 0) {
                    InputStream inputStream = mFile.getInputStream();
                    Map<String, Object> excleMap = this.readTxt(cover,inputStream);
                    txtList.add(excleMap);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        int tableTotal =0;
        int satelliteCount = 0;
        int satelliteDiscardCount = 0;
        int satelliteorbitsCount = 0;
        int satelliteorbitsDiscardCount = 0;
        int txtTotal = 0;
        int txtDiscardCount =0;
        if(excelList !=null && excelList.size() > 0){
            for (int i = 0; i < excelList.size(); i++) {
                tableTotal += Integer.valueOf(excelList.get(i).get("tableTotal").toString());
                satelliteCount += Integer.valueOf(excelList.get(i).get("satelliteCount").toString());
                satelliteDiscardCount += Integer.valueOf(excelList.get(i).get("satelliteDiscardCount").toString());
                satelliteorbitsCount += Integer.valueOf(excelList.get(i).get("satelliteorbitsCount").toString());
                satelliteorbitsDiscardCount += Integer.valueOf(excelList.get(i).get("satelliteorbitsDiscardCount").toString());
            }
        }
        if(txtList !=null && txtList.size() > 0){
            for (int j = 0; j < txtList.size(); j++) {
                txtTotal += Integer.valueOf(txtList.get(j).get("txtTotal").toString());
                txtDiscardCount += Integer.valueOf(txtList.get(j).get("txtDiscard").toString());
            }
        }
        map.put("tableTotal",tableTotal);
        map.put("satelliteCount",satelliteCount);
        map.put("satelliteorbitsCount",satelliteorbitsCount);
        map.put("satelliteDiscardCount",satelliteDiscardCount);
        map.put("satelliteorbitsDiscardCount",satelliteorbitsDiscardCount);
        map.put("txtTotal",txtTotal);
        map.put("txtDiscard",txtDiscardCount);//优化
        return map;
    }
    /**
     * 解析excle
     *@author 徐佩
     *@date 2022/7/13 17:42
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    private Map<String,Object> readExcle(Integer cover,String guid,InputStream inputStream){
        Map<String,Object> map = new HashMap<>();
        List<SatelliteRootsDO> list = new ArrayList();
        list =  EasyExcel.read(inputStream).head(SatelliteRootsDO.class).sheet(0).doReadSync();
        int tableTotal = list.size();
        int satelliteCount = 0;
        int satelliteDiscardCount = 0;
        int satelliteorbitsCount = 0;
        int satelliteorbitsDiscardCount = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        int j = 0;
        StringBuffer sb = new StringBuffer();
        for (SatelliteRootsDO satelliteRootsDO:list) {
            if (satelliteRootsDO.getInternationalNumber() == null || satelliteRootsDO.getInternationalNumber().equals("")) {
                j++;
                sb.append("第"+(j+2)+"行:国际编号不能为空 ");
            } else {
                String newGUID = UUID.randomUUID().toString();
                Integer parentId = null;
                //检查目录树是否已经存在此类型的目录
                List<Map<String, Object>> dirList = baseEntityDirDao.getBaseentitydirInfo(satelliteRootsDO.getType(), guid);
                //查询默认类型
                Map<String, Object> map2 = baseEntityDirDao.getBaseentitydirdetail(guid);

                if (dirList != null && dirList.size() < 1) {
                    BaseentitydirDo baseentitydirDo = new BaseentitydirDo();
                    HashMap<String, Object> dirData = getBasicDataDao.getBaseDirDataById(Integer.valueOf(guid));
                    Integer orderNum = Integer.valueOf(String.valueOf(dirData.get(ordernum))) + 1;
                    baseentitydirDo.setOrdernum(orderNum);
                    baseentitydirDo.setDirname(satelliteRootsDO.getType());
                    baseentitydirDo.setParentid(Integer.valueOf(guid));
                    baseentitydirDo.setEntitytype("Satellite");
                    baseentitydirDo.setDefaultCategory(map2.get("defaultCategory") == null ? "" : map2.get("defaultCategory").toString());
                    baseentitydirDo.setDefaultType(map2.get("defaultType") == null ? "" : map2.get("defaultType").toString());
                    insertBasicDataDao.insertBaseDirData(baseentitydirDo);
                    parentId = baseentitydirDo.getId();
                } else {
                    parentId = Integer.valueOf(dirList.get(0).get("id").toString());
                }

                DatasatelliteDO datasatelliteDO = new DatasatelliteDO();
                datasatelliteDO.setGuid(newGUID);
                datasatelliteDO.setParentdirid(parentId);
                datasatelliteDO.setName(satelliteRootsDO.getEntityName() == null ? satelliteRootsDO.getName() : satelliteRootsDO.getEntityName());
                datasatelliteDO.setCategory(map2.get("defaultCategory") == null ? null : Integer.valueOf(map2.get("defaultCategory").toString()));
                datasatelliteDO.setType(map2.get("defaultCategory") == null ? null : Integer.valueOf(map2.get("defaultCategory").toString()));

                Integer id = null;
                String newGuid = "";
                List<Map<String, Object>> list1 = null;
                //不覆盖时新增卫星数据
                if (cover == 0) {
                    // 新建卫星
                    insertBasicDataDao.insertSatelliteOverallData(datasatelliteDO);
                    id = datasatelliteDO.getId();
                    newGuid = datasatelliteDO.getGuid();
                    satelliteCount++;
                } else {
                    String name = satelliteRootsDO.getEntityName() == null ? satelliteRootsDO.getName() : satelliteRootsDO.getEntityName();
                    /** 2023-2-8 修改，朱洪博最后一次修改
                     *使用原数据：卫星是否存在，不存在创建，存在不创建
                     * 使用原数据：将此数据更新到guid最大的卫星下创建一条轨道。
                     *
                     */
                    // 查询卫星是否存在并小于1
                    list1 = datasatelliteMapper.selectDatasatelliteByParentDirId(parentId, name);
                    if (list1 != null && list1.size() < 1) {
                        insertBasicDataDao.insertSatelliteOverallData(datasatelliteDO);
                        id = datasatelliteDO.getId();
                        newGuid = datasatelliteDO.getGuid();
                        satelliteCount++;
                    } else {
                        //查询当前id最大挂载卫星轨道
                        Map<String, Object> map3 = datasatelliteMapper.getDatasatelliteByParentDirId(parentId, name);
                        id = Integer.valueOf(map3.get("id").toString());
                        newGuid = map3.get("guid").toString();
                        satelliteDiscardCount++;
                    }
                }

                //退役日期、回收日期，当前时间往后推10年
                Date date = new Date();
                Calendar cal = Calendar.getInstance();
                cal.setTime(date);
                cal.add(Calendar.YEAR, 10);
                // 根据表中最大值加1得到一个新的ComponentNumber
                int componentNumber = 0;
                if(list1 == null){
                    componentNumber = getBasicDataDao.getMaxComponentNumber("dataSatelliteorbits", guid);
                }else{
                    for (int i = 0; i < list1.size(); i++) {
                        // 根据表中最大值加1得到一个新的ComponentNumber
                        componentNumber = getBasicDataDao.getMaxComponentNumber("dataSatelliteorbits", list1.get(i).get("guid").toString());
                    }
                }
                DatasatelliteorbitsDO datasatelliteorbitsDO = new DatasatelliteorbitsDO();
                datasatelliteorbitsDO.setId(id);
                datasatelliteorbitsDO.setGuid(newGuid);
                datasatelliteorbitsDO.setComponentnumber(componentNumber + 1);
                datasatelliteorbitsDO.setInternationalnumber(satelliteRootsDO.getInternationalNumber());
                datasatelliteorbitsDO.setMissonname(satelliteRootsDO.getName());
                datasatelliteorbitsDO.setSatellitecode(satelliteRootsDO.getSatelliteCode());
                datasatelliteorbitsDO.setOperational(false);

                try {
                    if (satelliteRootsDO.getLaunchDate() == null) {
                        datasatelliteorbitsDO.setLaunchdate(new Date());

                        datasatelliteorbitsDO.setCommissioningdate(new Date());
                    } else {
                        Date date1 = sdf.parse(satelliteRootsDO.getLaunchDate().replace(".", "-"));
                        datasatelliteorbitsDO.setLaunchdate(date1);
                        datasatelliteorbitsDO.setCommissioningdate(date1);
                    }
                    if (satelliteRootsDO.getDecommissioningDate() == null) {
                        datasatelliteorbitsDO.setDecommissioningdate(cal.getTime());
                    } else {
                        Date date1 = sdf.parse(satelliteRootsDO.getLaunchDate().replace(".", "-"));
                        datasatelliteorbitsDO.setDecommissioningdate(date1);
                    }
                } catch (ParseException e) {
                    e.printStackTrace();
                }

                datasatelliteorbitsDO.setDeorbitingdate(cal.getTime());
                datasatelliteorbitsDO.setMissonid("-");
                datasatelliteorbitsDO.setSatellitenumber(1.00);
                datasatelliteorbitsDO.setComments(satelliteRootsDO.getRemark());
                datasatelliteorbitsDO.setTle("-");

                //不覆盖时新增卫星数据
                if (cover == 0) {
                    //新建卫星轨道
                    insertBasicDataDao.insertSatelliteorbitOverallData(datasatelliteorbitsDO);
                    satelliteorbitsCount++;
                } else {
                    //查询轨道是否重复
                    List<Map<String, Object>> list2 = getBasicDataDao.getDatasatelliteorbitsByinternationalNumber(satelliteRootsDO.getInternationalNumber(), satelliteRootsDO.getName());
                    if (list2 != null && list2.size() < 1) {
                        //插入新数据
                        insertBasicDataDao.insertSatelliteorbitOverallData(datasatelliteorbitsDO);
                        satelliteorbitsCount++;
                    } else {
                        //放弃更新
                        satelliteorbitsDiscardCount++;
                    }
                }
            }
        }
        map.put("errorMsg", sb.toString());
        map.put("tableTotal",tableTotal);
        map.put("satelliteCount",satelliteCount);
        map.put("satelliteorbitsCount",satelliteorbitsCount);
        map.put("satelliteDiscardCount",satelliteDiscardCount);
        map.put("satelliteorbitsDiscardCount",satelliteorbitsDiscardCount);
        return map;
    }

    /**
     * 解析国际编号更新卫星两行根
     *@author 徐佩
     *@date 2022/7/13 17:43
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
     */
    private Map<String,Object> readTxt(Integer cover,InputStream inputStream){
        Map<String, Object> map = new HashMap<>();
        int count = 0;
        int txtDiscardCount = 0;

        String tleResult = "";
        tleResult = txt2String(inputStream);
        String[] tleResult1 = tleResult.split(System.lineSeparator());
        for (int i = 1; i < tleResult1.length; i++) {
            String tel1 = tleResult1[i].substring(tleResult1[i].indexOf(","), tleResult1[i].lastIndexOf(","));
            String tel2 = tleResult1[i].substring(tleResult1[i].lastIndexOf(","));
            String missonname = tleResult1[i].substring(0, tleResult1[i].indexOf(","));
            String tle = tel1.substring(1) + "\r\n" + tel2.substring(1);
            String[] s1 = tel2.substring(1).split("\\s+");
            String internationalNumber = s1[1].trim();

            List<Map<String, Object>> list = getBasicDataDao.getDatasatelliteorbitsByinternationalNumber(internationalNumber, "");
            if (list != null && list.size() > 0) {
                for (int j = 0; j < list.size(); j++) {
                    DatasatelliteorbitsDO datasatelliteorbitsDO = new DatasatelliteorbitsDO();
                    datasatelliteorbitsDO.setTle(tle);
                    datasatelliteorbitsDO.setGuid(list.get(j).get("guid").toString());
                    datasatelliteorbitsDO.setComponentnumber(Integer.valueOf(list.get(j).get("componentNumber").toString()));
                    String tle3 = list.get(j).get("tle").toString();
                    // 使用原有数据，国际编号，判断tle是否为空，为空更新，不为空放弃
                    if (cover == 1) {
                        if ("-".equals(tle3) || tle3.equals(null) || "".equals(tle3)) {
                            updateBasicDataDao.updateSatelliteorbitOverallData(datasatelliteorbitsDO);
                        }
                    } else {
                        //使用新数据 ,国际编号是否存在，tle更新，不存在放弃
                        updateBasicDataDao.updateSatelliteorbitOverallData(datasatelliteorbitsDO);
                    }
                }
                count++;
            } else {
                txtDiscardCount++;
            }
        }

        map.put("txtTotal",count);
        map.put("txtDiscard",txtDiscardCount);
        return map;
    }

    /**
     * 解析txt
     *@author 徐佩
     *@date 2022/7/12 16:25
     *@param
     *@return java.lang.String
     */
    private String txt2String(InputStream inputStream){
        StringBuilder result = new StringBuilder();
        try{
            BufferedReader br = new BufferedReader(new InputStreamReader(inputStream,"UTF-8"));
            String s = null;
            while ((s = br.readLine()) != null){
                String subString = s.substring(0,1);
                if(Integer.valueOf(subString) == 0){
                    result.append(System.lineSeparator() + s.substring(1,s.length()));
                }else{
                    result.append("," + s);
                }
            }
            br.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return result.toString();
    }
    /**
     * 校验数据有效性
     *@author 徐佩
     *@date 2022/7/19 12:24
     *@param
     *@return java.lang.String
     */
    @Override
    public String validateImportData(MultipartFile[] excelFile) {
        StringBuffer resultStr = new StringBuffer();
        for (MultipartFile mFile : excelFile) {
            StringBuffer sb = new StringBuffer();
            try {
                if(!ObjectUtils.isEmpty(mFile) || mFile.getSize() > 0){
                    InputStream inputStream = mFile.getInputStream();
                    List<SatelliteRootsDO> list =  EasyExcel.read(inputStream).head(SatelliteRootsDO.class).sheet(0).doReadSync();
                    for (int i = 0; i < list.size(); i++) {
                        SatelliteRootsDO satelliteRootsDO = list.get(i);
                        sb.setLength(0);
                        if (satelliteRootsDO.getType() == null || satelliteRootsDO.getType().equals("")) {
                            sb.append("卫星类型不能为空 ");
                        }
                        if (satelliteRootsDO.getName() == null || satelliteRootsDO.getName().equals("")) {
                            sb.append("卫星轨道名称不能为空 ");
                        }
//                        if (satelliteRootsDO.getInternationalNumber() == null || satelliteRootsDO.getInternationalNumber().equals("")) {
//                            sb.append("国际编号不能为空 ");
//                        }
                        if(sb != null && !sb.toString().equals("")){
                            resultStr.append("第"+(i+2)+"行:");
                            resultStr.append(sb);
                            resultStr.append("<br/>");
                        }
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return resultStr.toString();
    }

    /**
     *添加传感器类型与种类关系
     *@author 徐佩
     *@date 2022/8/4 16:43
     *@param
     *@return boolean
     */
    @Override
    public boolean addSensorTypeAndRoleInfo(String request) {
        HttpServletRequest request1 = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String account = jwtUtil.getUserFromToken(request1).getAccount();
        Map<String,Object> map = null;
        try {
            map = JsonUtils.getObjectMapper().readValue(request, Map.class);
            String sensorRoleId = map.get("sensorRoleId").toString();
            String sensorTypeId = map.get("sensorTypeId").toString();
            String[] roleIds = sensorRoleId.split(",");
            for (int i = 0; i < roleIds.length; i++) {
                SensorTypeRoleRelationDO sensorTypeRoleRelationDO1 = new SensorTypeRoleRelationDO();
                sensorTypeRoleRelationDO1.setSensorTypeId(Integer.valueOf(sensorTypeId));
                sensorTypeRoleRelationDO1.setSensorRoleId(Integer.valueOf(roleIds[i]));
                sensorTypeRoleRelationDO1.setCreateUser(account);
                int count = sensorTypeRoleRelationDao.getSensorTypeRoleRelationCount(sensorTypeRoleRelationDO1);
                if(count < 1){
                    int num = sensorTypeRoleRelationDao.insert(sensorTypeRoleRelationDO1);
                    if (num < 1) {
                        return false;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return true;
    }



    public void setSetDataGapValue(String setDataGapValue) {
        this.setDataGapValue = setDataGapValue;
    }

    public String getSetDataGapValue() {
        return setDataGapValue;
    }
}