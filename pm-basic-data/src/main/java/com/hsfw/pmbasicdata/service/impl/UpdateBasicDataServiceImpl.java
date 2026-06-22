package com.hsfw.pmbasicdata.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.base.*;
import com.hsfw.dbmodule.entity.base.*;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.UpdateBasicDataService;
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

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Pattern;

/**
 * @author 邓康欣
 * @date 20200928
 * @description 针对基础数据的相关编辑更新操作
 * */
@Service
public class UpdateBasicDataServiceImpl implements UpdateBasicDataService {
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
    String DATASENSORFAKETARGET = "datasensorfaketarget";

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
    String weapontoweaponprofile = "weapontoweaponprofile";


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
    DataweaponprofileDao dataweaponprofileDao;

    private String setDataGapValue;
    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    ImportDao importDao;

    /**
     * @author 邓康欣
     * @date 20200817
     * @description 更新功能，根据表名和数据插入数据库
     * @param tableName 表名
     * @param entityGuid 实体guid
     * @param entityId 实体id
     * @param data 更新的数据
     * @return 更新操作成功与否
     */
    @Override
    public Boolean updateDataByGuid(String tableName, String entityGuid, Integer entityId, Integer orbitNumber, String data) throws Exception {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        ArrayList<Object> dataList = JsonUtils.getObjectMapper().readValue(data, ArrayList.class);
        if (dataList.size() > 0 ) {
            // 总体数据
            HashMap overallMap = (HashMap)dataList.get(0);
            HashMap map = (HashMap)overallMap.get("tableData");
            // 卫星轨道特殊处理,无图片，无组件数据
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
                // 传过来的data总体数据中没有id、guid、ComponentNumber值
                entity.setComponentnumber(orbitNumber);
                entity.setId(entityId);
                entity.setGuid(entityGuid);
                entity.setUpdateUser(userId);
                // 两行根数做处理
                if ("".equals(map.get("tle1")) || "".equals(map.get("tle2")) || "-".equals(map.get("tle1"))
                        || "-".equals(map.get("tle2"))) {
                    entity.setTle("-");
                } else {
                    entity.setTle(map.get("tle1") + "\r\n" + map.get("tle2"));
                }

                updateBasicDataDao.updateSatelliteorbitOverallData(entity);
            } else if (datasensor.equalsIgnoreCase(tableName)) {
                DatasensorDO entity = new DatasensorDO();
                BeanUtils.populate(entity, map);
                entity.setId(entityId);
                entity.setGuid(entityGuid);
                entity.setUpdateUser(userId);
                // 伪装类型传感器的处理
                if ("true".equals(String.valueOf(map.get("masqueradeas")).toLowerCase())) {
                    // 是伪装类型传感器，则把masqueradeas赋值为key为realSensorName的值
                    entity.setMasqueradeas(Integer.valueOf(String.valueOf(map.get("realsensorid"))));
                    entity.setMasqueradeasguid(String.valueOf(map.get("realsensorguid")));
                } else {
                    entity.setMasqueradeas(1001);
                }

                updateBasicDataDao.updateSensorOverallData(entity);
            } else if (datacomm.equalsIgnoreCase(tableName)) {
                DatacommDO entity = new DatacommDO();
                BeanUtils.populate(entity, map);
                entity.setId(entityId);
                entity.setGuid(entityGuid);
                entity.setUpdateUser(userId);
                updateBasicDataDao.updateCommOverallData(entity);
            } else if (datapropulsion.equalsIgnoreCase(tableName)) {
                DatapropulsionDO entity = new DatapropulsionDO();
                BeanUtils.populate(entity, map);
                entity.setId(entityId);
                entity.setGuid(entityGuid);
                entity.setUpdateUser(userId);
                updateBasicDataDao.updatePropulsionOverallData(entity);
            } else if (datawarhead.equalsIgnoreCase(tableName)) {
                DatawarheadDO entity = new DatawarheadDO();
                BeanUtils.populate(entity, map);
                entity.setId(entityId);
                entity.setGuid(entityGuid);
                entity.setUpdateUser(userId);
                // 武器类型战斗部特殊处理
                if ("5002".equals(String.valueOf(map.get("type")))) {
                    // 是武器类型战斗部
                    entity.setDamagepoints(Double.valueOf(String.valueOf(map.get("realweaponid"))));
                    entity.setDamagepointsguid(String.valueOf(map.get("realweaponguid")));
                }

                updateBasicDataDao.updateWarheadOverallData(entity);
            } else if (datamagazine.equalsIgnoreCase(tableName)) {
                DatamagazineDO entity = new DatamagazineDO();
                BeanUtils.populate(entity, map);
                entity.setId(entityId);
                entity.setGuid(entityGuid);
                entity.setUpdateUser(userId);
                updateBasicDataDao.updateMagazineOverallData(entity);
            } else if (dataloadout.equalsIgnoreCase(tableName)) {
                DataloadoutDO entity = new DataloadoutDO();
                BeanUtils.populate(entity, map);
                entity.setId(entityId);
                entity.setGuid(entityGuid);
                entity.setUpdateUser(userId);
                updateBasicDataDao.updateLoadoutOverallData(entity);
            } else if (datamount.equalsIgnoreCase(tableName)) {
                DatamountDO entity = new DatamountDO();
                BeanUtils.populate(entity, map);
                entity.setId(entityId);
                entity.setGuid(entityGuid);
                entity.setUpdateUser(userId);
                updateBasicDataDao.updateMountOverallData(entity);
            } else if (enumloadoutmissionprofile.equalsIgnoreCase(tableName)) {
                EnumloadoutmissionprofileDO entity = new EnumloadoutmissionprofileDO();
                BeanUtils.populate(entity, map);
                entity.setId(entityId);
                entity.setGuid(entityGuid);
                entity.setUpdateUser(userId);
                updateBasicDataDao.updateMissionProfileOverallData(entity);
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

                    entity.setId(entityId);
                    entity.setGuid(entityGuid);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateAircraftOverallData(entity);
                } else if (dataship.equalsIgnoreCase(tableName)) {
                    DatashipDO entity = new DatashipDO();
                    BeanUtils.populate(entity, map);
                    // 军标的设置
                    if (overallMap.containsKey("icontype")) {
                        String iconType = String.valueOf(overallMap.get("icontype"));
                        entity.setIcontype(iconType);
                    }

                    entity.setId(entityId);
                    entity.setGuid(entityGuid);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateShipOverallData(entity);
                } else if (datasubmarine.equalsIgnoreCase(tableName)) {
                    DatasubmarineDO entity = new DatasubmarineDO();
                    BeanUtils.populate(entity, map);
                    // 军标的设置
                    if (overallMap.containsKey("icontype")) {
                        String iconType = String.valueOf(overallMap.get("icontype"));
                        entity.setIcontype(iconType);
                    }

                    entity.setId(entityId);
                    entity.setGuid(entityGuid);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateSubmarineOverallData(entity);
                } else if (datafacility.equalsIgnoreCase(tableName)) {
                    DatafacilityDO entity = new DatafacilityDO();
                    BeanUtils.populate(entity, map);
                    // 军标的设置
                    if (overallMap.containsKey("icontype")) {
                        String iconType = String.valueOf(overallMap.get("icontype"));
                        entity.setIcontype(iconType);
                    }

                    entity.setId(entityId);
                    entity.setGuid(entityGuid);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateFacilityOverallData(entity);
                } else if (datasatellite.equalsIgnoreCase(tableName)) {
                    DatasatelliteDO entity = new DatasatelliteDO();
                    BeanUtils.populate(entity, map);
                    // 军标的设置
                    if (overallMap.containsKey("icontype")) {
                        String iconType = String.valueOf(overallMap.get("icontype"));
                        entity.setIcontype(iconType);
                    }

                    entity.setId(entityId);
                    entity.setGuid(entityGuid);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateSatelliteOverallData(entity);
                } else if (dataweapon.equalsIgnoreCase(tableName)) {
                    DataweaponDO entity = new DataweaponDO();
                    BeanUtils.populate(entity, map);
                    // 军标的设置
                    if (overallMap.containsKey("icontype")) {
                        String iconType = String.valueOf(overallMap.get("icontype"));
                        entity.setIcontype(iconType);
                    }

                    entity.setId(entityId);
                    entity.setGuid(entityGuid);
                    entity.setUpdateUser(userId);
                    updateBasicDataDao.updateWeaponOverallData(entity);
                }
                ImageDO entityImg = getBasicDataDao.getEntityImage1(GlobalFinalData.imageTableMap.get(tableName.toLowerCase()).toUpperCase(), entityGuid,userId);
                if(entityImg != null){
                    // 更新实体图片
                    updateBasicDataDao.updateImageByGuid(GlobalFinalData.imageTableMap.get(tableName.toLowerCase()).toUpperCase(),
                            entityGuid,
                            Base64.decodeBase64(overallMap.get("entityImage").toString().trim()),userId);
                }else{
                    ImageDO imageDO = new ImageDO();
                    imageDO.setGuid(entityGuid);
                    imageDO.setId(entityId);
                    // base64转byte[]
                    byte[] entityImage = Base64.decodeBase64(overallMap.get("entityImage").toString().trim());
                    imageDO.setImage(entityImage);
                    insertBasicDataDao.insertImage(GlobalFinalData.imageTableMap.get(tableName.toLowerCase()).toUpperCase(), imageDO);
                }

            }

            // 组件的数据更新
            for (int i = 1; i < dataList.size(); i++) {
                HashMap<String, Object> componentMap = (HashMap) dataList.get(i);
                List<Object> componentDataList = (List) componentMap.get("tableData");
                if (componentDataList.size() > 0) {
                    updateComponentData(String.valueOf(componentMap.get("tableType")).toUpperCase(), componentDataList, entityGuid, entityId,userId);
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
    private Boolean updateComponentData(String tableName, List<Object> tableData, String entityGuid, int entityId,String userId) throws Exception {
        String lowerCaseTableName = tableName.toLowerCase();
        if (lowerCaseTableName.matches("^\\w*"+sensors+"$") || lowerCaseTableName.matches("^\\w*"+directors+"$")) {
            // 传感器、目标指示器
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    SensorComponentDO component = new SensorComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getComponentnumber());
                    } else if (editStatus == 1) {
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
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+comms+"$")) {
            // 通信数据链
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    CommComponentDO component = new CommComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getComponentnumber());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        //根据前段值替换，0支持，1不支持
                        if(component.getParentspecific() == false){
                            component.setParentspecific(true);
                        }else{
                            component.setParentspecific(false);
                        }
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertCommComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+mounts+"$")) {
            // 挂架
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    MountComponentDO component = new MountComponentDO();
                    BeanUtils.populate(component, (HashMap)tableData.get(j));
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getComponentnumber());
                    } else if (editStatus == 1) {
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
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+loadouts+"$")) {
            // 挂载方案
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    LoadoutComponentDO component = new LoadoutComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况, guid和Componentguid确定唯一一行数据
                        deleteBasicDataDao.deleteComponentDataByComponentGuid(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getComponentguid());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 挂载方案关系表没有componentNumber列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertLoadoutComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+signatures+"$")) {
            // 信号特征
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    SignatureComponentDO component = new SignatureComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByType(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getType());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertSignatureComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+codes+"$")) {
            // 属性
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    CodeComponentDO component = new CodeComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataBycodeId(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getCodeid());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setCreateUser(userId);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertCodeComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+propulsion+"$")) {
            // 推进系统
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    PropulsionComponentDO component = new PropulsionComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getComponentnumber());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertPropulsionComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+fuel+"$")) {
            // 燃油
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    FuelComponentDO component = new FuelComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getComponentnumber());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        insertBasicDataDao.insertFuelComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+aircraftfacilities+"$")) {
            // 航空保障设施
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    AircraftfacilityComponentDO component = new AircraftfacilityComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getComponentnumber());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertAircraftFacilityComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+magazines+"$")) {
            // 弹药库
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    MagazineComponentDO component = new MagazineComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getComponentnumber());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertMagazineComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+targets+"$")) {
            // 目标指示器
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    TargetComponentDO component = new TargetComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataBycodeId(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getCodeid());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertTargetComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+warheads+"$")) {
            // 战斗部
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    WarheadComponentDO component = new WarheadComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName,
                                component.getGuid(),
                                component.getComponentnumber());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertWarheadComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+dockingfacilities+"$")) {
            // 停靠设施
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    DockingfacilityComponentDO component = new DockingfacilityComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getComponentnumber());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertDockingFacilityComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+wra+"$")) {
            // 使用规则
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    WraComponentDO component = new WraComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataBycodeId(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getCodeid());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertWraComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+weapondamageability+"$")) {
            // 武器毁伤能力
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    DamageabilityComponentDO component = new DamageabilityComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByRcs(tableName.toUpperCase(),
                                component.getGuid(), component.getRcs(), component.getSpeed(), component.getHeight());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertWeapondamageabilityComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+capabilities+"$")) {
            // 能力
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    CapabilityComponentDO component = new CapabilityComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus.equals(-1)) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataBycodeId(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getCodeid());
                    } else if (editStatus.equals(1)) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertCapabilityComponentData(tableName.toUpperCase(), component);
                        if (lowerCaseTableName.equals(DATASENSORCAPABILITIES) && component.getCodeid().equals(6001)) {
                            // “生成假目标”种类的传感器能力还需要插入假目标数据
                            DatasensorfaketargetDO targetDO = new DatasensorfaketargetDO();
                            BeanUtils.populate(targetDO, (HashMap)eachData.get("fakeTargetData"));
                            targetDO.setGuid(entityGuid);
                            targetDO.setUpdateUser(userId);
                            HashMap<String, String> map = getBasicDataDao.getFakeTargetDataByGuid(entityGuid);
                            if(map !=null){
                                updateBasicDataDao.updateDatasensorfaketarget(targetDO);
                            }else{
                                targetDO.setCreateUser(userId);
                                insertBasicDataDao.insertFakeTargetData(targetDO);
                            }
                        }
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+frequencyilluminate+"$") ||
                lowerCaseTableName.matches("^\\w*"+frequencysearchandtrack+"$")) {
            // 雷达照射频率、搜索和跟踪频率
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    FrequencyComponentDO component = new FrequencyComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByFrequency(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getFrequency());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertFrequencyComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+sensorgroups+"$")) {
            // 传感器组
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    SensorgroupComponentDO component = new SensorgroupComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getComponentnumber());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 取表中已存在的最大ComponentNumber值
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentnumber(componentNumber+1);
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertSensorGroupComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+electronicreconnaissancerability+"$")) {
            // 电子侦察
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    EleabilityComponentDO component = new EleabilityComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByGuid(tableName.toUpperCase(), component.getGuid());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertElectronicReconnaissancerAbilityComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+detectability+"$")) {
            // 探测能力
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    DetectAbilityComponentDO component = new DetectAbilityComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByRcs(tableName.toUpperCase(), component.getGuid(),
                                component.getRcs(), component.getSpeed(), component.getHeight());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertDetectAbilityComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+radarradiateopmodefeature+"$")) {
            // 辐射特征
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    RadarradiatefeatureComponentDO component = new RadarradiatefeatureComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByMode(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getMode());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertRadarradiatefeatureComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+commradiateopmodefeature+"$")) {
            // 辐射特征
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    CommradiatefeatureComponentDO component = new CommradiatefeatureComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteComponentDataByMode(tableName.toUpperCase(),
                                component.getGuid(),
                                component.getMode());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertCommradiatefeatureComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+performance+"$")) {
            // 性能
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    PerformanceComponentDO component = new PerformanceComponentDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deletePerformanceData(component.getGuid(),
                                component.getAltitudeband(),
                                component.getThrottle());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        component.setId(entityId);
                        component.setGuid(entityGuid);
                        component.setUpdateUser(userId);
                        component.setCreateUser(userId);
                        insertBasicDataDao.insertPerformanceComponentData(tableName.toUpperCase(), component);
                    }
                }
            }
        } else if (lowerCaseTableName.matches("^\\w*"+weapons+"$")) {
            Boolean setDataGap = Boolean.parseBoolean(setDataGapValue);
            // 武器或者弹药库武器
            if (lowerCaseTableName.matches("^\\w*"+loadoutweapons+"$")) {
                // 挂载方案的弹型弹量设置需要特殊处理，多了两列——可选、内部
                for(int j=0; j<tableData.size(); j++) {
                    HashMap eachData = (HashMap)tableData.get(j);
                    if (eachData.containsKey("editStatus")) {
                        Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                        if (editStatus == -1) {
                            // 删除组件的情况
                            LoadoutweaponComponentDO component = new LoadoutweaponComponentDO();
                            BeanUtils.populate(component, eachData);
                            // 删除武器记录
                            deleteBasicDataDao.deleteWeaponRecordDataByGuid(new ArrayList(){{this.add(eachData.get("recordguid"));}},userId);
                            deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                    component.getGuid(),
                                    component.getComponentnumber());
                        } else if (editStatus == 1) {
                            // 新增组件的情况
                            // 武器记录需要单独处理数据分段
                            String recordGuid;
                            String isAoutIncrement = importDao.selectIsAoutIncrement(dataweaponrecord.toUpperCase());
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

                            // 先插入武器记录
                            recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                            recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                            recordComponentDO.setGuid(recordGuid);
                            // 用于获取自增id
                            recordComponentDO.setId(null);
                            recordComponentDO.setUpdateUser(userId);
                            recordComponentDO.setCreateUser(userId);
                            insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);

                            LoadoutweaponComponentDO component = new LoadoutweaponComponentDO();
                            // 多了两列——可选、内部
                            BeanUtils.populate(component, eachData);
                            // 取表中已存在的最大ComponentNumber值
                            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                            component.setComponentnumber(componentNumber+1);
                            component.setComponentid(recordComponentDO.getId());
                            component.setComponentguid(recordGuid);
                            component.setId(entityId);
                            component.setGuid(entityGuid);
                            component.setUpdateUser(userId);
                            component.setCreateUser(userId);
                            insertBasicDataDao.insertLoadoutweapondComponentData(tableName.toUpperCase(), component);
                        }
                    }
                }
            } else {
                for(int j=0; j<tableData.size(); j++) {
                    HashMap<String, String> eachData = (HashMap)tableData.get(j);
                    if (eachData.containsKey("editStatus")) {
                        Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                        if (editStatus == -1) {
                            WeaponComponentDO component = new WeaponComponentDO();
                            BeanUtils.populate(component, eachData);
                            // 删除组件的情况
                            // 删除武器记录
                            deleteBasicDataDao.deleteWeaponRecordDataByGuid(new ArrayList(){{this.add(eachData.get("recordguid"));}},userId);
                            deleteBasicDataDao.deleteComponentDataByComponentNumber(tableName.toUpperCase(),
                                    component.getGuid(),
                                    component.getComponentnumber());
                        } else if (editStatus == 1) {
                            // 新增的情况
                            // 武器记录需要单独处理数据分段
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

                            // 先插入武器记录
                            recordComponentDO.setComponentid(Integer.valueOf(String.valueOf(eachData.get("weaponid"))));
                            recordComponentDO.setComponentguid(String.valueOf(eachData.get("weaponguid")));
                            recordComponentDO.setGuid(recordGuid);
                            // 用于获取自增id
                            recordComponentDO.setId(null);
                            recordComponentDO.setUpdateUser(userId);
                            recordComponentDO.setCreateUser(userId);
                            insertBasicDataDao.insertWeaponRecordComponentData(recordComponentDO);

                            WeaponComponentDO weaponComponent = new WeaponComponentDO();
                            // 取表中已存在的最大ComponentNumber值
                            int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                            weaponComponent.setComponentnumber(componentNumber+1);
                            weaponComponent.setId(entityId);
                            weaponComponent.setGuid(entityGuid);
                            weaponComponent.setComponentguid(recordGuid);
                            weaponComponent.setComponentid(recordComponentDO.getId());
                            weaponComponent.setUpdateUser(userId);
                            weaponComponent.setCreateUser(userId);
                            insertBasicDataDao.insertWeaponComponentData(tableName.toUpperCase(), weaponComponent);
                        }
                    }
                }
            }
        }else if (lowerCaseTableName.matches("^\\w*"+weapontoweaponprofile+"$")) {
            // 武器剖面
            for(int j=0; j<tableData.size(); j++) {
                HashMap eachData = (HashMap)tableData.get(j);
                if (eachData.containsKey("editStatus")) {
                    Integer editStatus = Integer.valueOf(String.valueOf(eachData.get("editStatus")));
                    DataWeaponToWeaponProfileDO component = new DataWeaponToWeaponProfileDO();
                    BeanUtils.populate(component, eachData);
                    if (editStatus == -1) {
                        // 删除组件的情况
                        deleteBasicDataDao.deleteWeaponProfileData(component.getGuid(),component.getComponentNumber().toString(),component.getComponentGuid());
                    } else if (editStatus == 1) {
                        // 新增组件的情况
                        // 该组件没有componentID、componentGUID列
                        int componentNumber = getBasicDataDao.getMaxComponentNumber(tableName.toUpperCase(), entityGuid);
                        component.setComponentNumber(componentNumber+1);
                        component.setComponentGuid(component.getGuid());
                        component.setGuid(entityGuid);
                        insertBasicDataDao.insertWeaponProfileComponentData(component);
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
     * @param id 编辑的典型数据编号
     * @param value 编辑的典型数据
     * @description 编辑典型数据
     * @return 是否编辑成功
     */
    @Override
    public Boolean editTypicalData(String type, Integer id, Double value) {
        String lowerType = type.toLowerCase();

        Object isExist = getBasicDataDao.typicalValueIsExist(type, value);
        if (ObjectUtils.isEmpty(isExist)) {
            int affectRowNum = 0;
            if (lowerType.equals("rcs")) {
                // 典型RCS
                affectRowNum = updateBasicDataDao.updateRcsData(id, value);
            } else if (lowerType.equals("speed")) {
                // 典型速度
                affectRowNum = updateBasicDataDao.updateSpeedData(id, value);
            } else if (lowerType.equals("height")) {
                // 典型高度
                affectRowNum = updateBasicDataDao.updateHeightData(id, value);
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
     * 编辑武器剖面
     *@author 徐佩
     *@date 2022/4/15 11:51
     *@param
     *@return java.lang.Boolean
     */
    @Override
    public Boolean editWeaponProfiles(String request) {
        try {
            Map<String,Object> map = JsonUtils.getObjectMapper().readValue(request,Map.class);
            Integer num =  dataweaponprofileDao.updateWeaponProfilesTable(map);
            if(num > 0){
                return true ;
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        return false;
    }
    /**
     * 编辑导引头信息
     *@author 徐佩
     *@date 2022/4/15 11:51
     *@param
     *@return java.lang.Boolean
     */
    @Override
    public Boolean editSeekerInfo(String request) {
        Integer num = 0;
        try {
            Map<String,Object> map = JsonUtils.getObjectMapper().readValue(request,Map.class);
            String tableName = map.get("tableType").toString().toLowerCase();
            if (dataaircraft.equalsIgnoreCase(tableName)) {
                num = updateBasicDataDao.updateDataAircraftSeekerInfo(map);
            } else if (dataship.equalsIgnoreCase(tableName)) {
                num = updateBasicDataDao.updateDataShipSeekerInfo(map);
            } else if (datasubmarine.equalsIgnoreCase(tableName)) {
                num = updateBasicDataDao.updateDataSubmarineSeekerInfo(map);
            } else if (datafacility.equalsIgnoreCase(tableName)) {
                num = updateBasicDataDao.updateDataFacilitySeekerInfo(map);
            } else if (datasatellite.equalsIgnoreCase(tableName)) {
                num = updateBasicDataDao.updateDataSatellitesensorsSeekerInfo(map);
            } else if (dataweapon.equalsIgnoreCase(tableName)) {
                num = updateBasicDataDao.updateSeekerInfo(map);
            }else if (datamount.equalsIgnoreCase(tableName)) {
                num = updateBasicDataDao.updateDatamountsensorsSeekerInfo(map);
            }
            if(num > 0){
                return true ;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }



    public void setSetDataGapValue(String setDataGapValue) {
        this.setDataGapValue = setDataGapValue;
    }

    public String getSetDataGapValue() {
        return setDataGapValue;
    }
}