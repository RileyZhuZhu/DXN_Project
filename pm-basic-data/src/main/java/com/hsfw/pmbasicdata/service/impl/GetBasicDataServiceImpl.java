package com.hsfw.pmbasicdata.service.impl;

import cn.hutool.core.io.resource.ClassPathResource;
import cn.hutool.core.io.resource.Resource;
import com.esotericsoftware.kryo.Kryo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.ArmyDataDao;
import com.hsfw.dbmodule.dao.DeployDataDao;
import com.hsfw.dbmodule.dao.base.BaseEntityDirDao;
import com.hsfw.dbmodule.dao.base.DataweaponprofileDao;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dao.base.SensorTypeRoleRelationDao;
import com.hsfw.dbmodule.dao.base.component.DatafuelMapper;
import com.hsfw.dbmodule.entity.base.BaseentitydirDo;
import com.hsfw.dbmodule.entity.base.IconsetinfoDO;
import com.hsfw.dbmodule.entity.base.ImageDO;
import com.hsfw.dbmodule.entity.base.SensorTypeRoleRelationDO;
import com.hsfw.dbmodule.entityext.base.BaseEntitydirExt;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.GetBasicDataService;
import com.hsfw.pmbasicdata.utils.BaseUtil;
import com.hsfw.pmbasicdata.utils.GlobalFinalData;
import com.hsfw.pmbasicdata.utils.JsonUtils;
import com.hsfw.pmbasicdata.utils.SingleVolBasicData;
import com.hsfw.pmbasicdata.utils.TableConfigData;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * @author 邓康欣
 * @date 20200928
 * @description 针对基础数据的相关查询操作
 */
@Service
public class GetBasicDataServiceImpl implements GetBasicDataService {
    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    ArmyDataDao armyDataDao;
    @Autowired
    DeployDataDao deployDataDao;
    @Autowired
    SingleVolBasicData singleVolBasicData;
    @Autowired
    BaseEntityDirDao baseEntityDirDao;
    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    DataweaponprofileDao dataweaponprofileDao;
    @Autowired
    SensorTypeRoleRelationDao sensorTypeRoleRelationDao;
    @Autowired
    DatafuelMapper datafuelMapper;

    String weapontoweaponprofile = "weapontoweaponprofile";



    /**
     * 基础数据
     */
    String base = "base";
    /**
     * 部队编制
     */
    String army = "army";
    /**
     * 部署数据类型
     */
    String deploy = "deploy";
    /**
     * 表名
     */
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
    String enumloadoutmissionprofile = "enumloadoutmissionprofile";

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
    String beamtype = "beamtype";
    /**
     * 组装前台数据需要的key
     */
    String tableHead = "tableHead";
    String columnname = "columnname";
    String value = "value";
    String nodes = "nodes";
    String num = "num";
    String entityImage = "entityImage";
    String iconImage = "iconImage";
    String tablename = "tablename";
    String translate = "translate";
    /**
     * 组装任务剖面需要的key
     */
    String dataloadoutmissionprofile = "dataloadoutmissionprofile";

    /**
     * 配置对象
     */
    private static TableConfigData configData = TableConfigData.getInstance();
    /**
     * 用于对配置数据进行深拷贝的对象
     */
    private static Kryo kryo = new Kryo();

    /**
     * 获取基础数据模块左侧目录树
     * 
     * @author xp
     * @date 2024/12/17 16:51
     * @param treeType
     * @param tableName
     * @param parentId
     * @param startPage
     * @param pagNum
     * @param countryNum
     * @param name
     * @param id
     * @param flag
     * @return java.util.HashMap<java.lang.String,java.lang.Object>
     */
    @Override
    public HashMap<String, Object> getTableInfoListByParentId(String treeType, String tableName,
            String parentId, int startPage, int pagNum,
            String countryNum, String name, Integer id, Integer flag) {
        // 20201014 对查询的名称进行特殊字符处理
        name = name.trim().replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_")
                .replace("[", "\\[")
                .replace("]", "\\]")
                .replace("'", "\\'");
        HashMap res = new HashMap();
        if (tableName == null) {
            tableName = dataaircraft;
        }
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = "admin";
        if (jwtUtil.getUserFromToken(request) != null) {
            Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
            if (isOpen == 1) {
                userId = jwtUtil.getUserFromToken(request).getAccount();
            }
        }
        // 20200426 邓康欣 取节点及节点下所有节点的guid集合，组装成以逗号分割的字符串
        List<String> allParentIdList = singleVolBasicData.getNodeAllChildren(treeType, "'" + parentId + "'", userId);
        allParentIdList.add(parentId);
        String allParentIdStr = BaseUtil.convertListToString(allParentIdList);
        if (base.equalsIgnoreCase(treeType)) {
            res = getBaseTableInfoListByParentId(tableName, allParentIdStr, startPage, pagNum, countryNum, name, id,
                    flag, userId);
        } else if (army.equalsIgnoreCase(treeType)) {
            // 2020/4/22 邓康欣 部队编制数据获取
            res.put(nodes, armyDataDao.getArmyDataByNodeId(allParentIdStr, (startPage - 1) * pagNum, pagNum));
            res.put(num, armyDataDao.getTableNum(allParentIdStr));
        } else if (deploy.equalsIgnoreCase(treeType)) {
            List<HashMap<String, Object>> dirList = deployDataDao.getDirDataByNodeId(parentId);
            List<HashMap<String, Object>> hostRecordData;
            if (dirList.isEmpty()) {
                // 叶子节点情况，对应db_hostedrecords表
                hostRecordData = deployDataDao.getFileDataByNodeId(parentId);
                res.put(num, 1);
            } else {
                // 目录情况，对应db_deployfile表
                hostRecordData = deployDataDao.getFileDataByParentId(allParentIdStr, (startPage - 1) * pagNum, pagNum);
                res.put(num, deployDataDao.getFileCount(allParentIdStr));
            }
            // 每条数据，根据挂载实体的GUID和Type，取军标图片
            for (HashMap<String, Object> eachMap : hostRecordData) {
                String tableType = eachMap.get("membertype").toString().toLowerCase();
                IconsetinfoDO iconsetinfoDO = deployDataDao.getIconImage(
                        GlobalFinalData.tableMap.get(tableType).toUpperCase(), eachMap.get("member_dbguid").toString());
                if (iconsetinfoDO != null) {
                    eachMap.put("iconimage", Base64.encodeBase64String(iconsetinfoDO.getImage()));
                } else {
                    eachMap.put("iconimage", "");
                }
                Integer type = deployDataDao.getIconImage1(GlobalFinalData.tableMap.get(tableType).toUpperCase(),
                        eachMap.get("member_dbguid").toString());
                if (type != null) {
                    eachMap.put("iconType", type);
                } else {
                    eachMap.put("iconType", "");
                }
            }
            res.put(nodes, hostRecordData);
        }
        return res;
    }

    /**
     * @param tableName      表名
     * @param allParentIdStr 父id组装成以逗号分隔的字符串
     * @param startPage      （分页）开始页
     * @param pagNum         （分页）页大小
     * @param countryNum     国家编号
     * @param name           名称
     *                       基础数据部分，获取实体、组件、卫星轨道表格数据
     * @date 20200426
     * @author 邓康欣
     */
    public HashMap getBaseTableInfoListByParentId(String tableName, String allParentIdStr,
            int startPage, int pagNum,
            String countryNum, String name, Integer id, Integer flag, String userId) {
        HashMap res = new HashMap();
        if (dataaircraft.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getAircraftTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, countryNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getEntityTableNum(allParentIdStr, tableName.toUpperCase(), countryNum, name,
                    id, userId, flag));
        } else if (dataship.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getShipTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, countryNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getEntityTableNum(allParentIdStr, tableName.toUpperCase(), countryNum, name,
                    id, userId, flag));
        } else if (datasubmarine.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getSubmarineTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, countryNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getEntityTableNum(allParentIdStr, tableName.toUpperCase(), countryNum, name,
                    id, userId, flag));
        } else if (datafacility.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getFacilityTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, countryNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getEntityTableNum(allParentIdStr, tableName.toUpperCase(), countryNum, name,
                    id, userId, flag));
        } else if (datasatellite.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getSatelliteTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, countryNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getEntityTableNum(allParentIdStr, tableName.toUpperCase(), countryNum, name,
                    id, userId, flag));
        } else if (dataweapon.equalsIgnoreCase(tableName)) {
            // 2020/4/22 邓康欣 武器的国家可以多选，需要特殊处理.（数据格式为：多个国家的编号以英文“,”做分隔）
            List<HashMap<String, Object>> weaponData = getBasicDataDao.getWeaponTable(allParentIdStr,
                    (startPage - 1) * pagNum, pagNum, countryNum, name, id, userId, flag);
            for (HashMap<String, Object> eachWeaponData : weaponData) {
                String countryList = eachWeaponData.get("operatorcountry").toString();
                // 国家非空判断
                if (StringUtils.isNotEmpty(countryList)) {
                    String[] countryNameList = getBasicDataDao.getWeaponCountryNames(countryList);
                    // 2020/4/22 邓康欣 把多个国家名称拼接成一个以逗号分割的字符串
                    eachWeaponData.put("operatorcountry", StringUtils.join(countryNameList, ","));
                }
            }
            res.put(nodes, weaponData);
            res.put(num, getBasicDataDao.getWeaponTableNum(allParentIdStr, tableName.toUpperCase(), countryNum, name,
                    id, userId, flag));
        } else if (datasensor.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getSensorTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getComponentTableNum(allParentIdStr, tableName.toUpperCase(), name, id, userId,
                    flag));
        } else if (datacomm.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getCommTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getComponentTableNum(allParentIdStr, tableName.toUpperCase(), name, id, userId,
                    flag));
        } else if (datapropulsion.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getPropulsionTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getComponentTableNum(allParentIdStr, tableName.toUpperCase(), name, id, userId,
                    flag));
        } else if (datawarhead.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getWarheadTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getComponentTableNum(allParentIdStr, tableName.toUpperCase(), name, id, userId,
                    flag));
        } else if (datamagazine.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getMagazineTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getComponentTableNum(allParentIdStr, tableName.toUpperCase(), name, id, userId,
                    flag));
        } else if (dataloadout.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getLoadoutTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getComponentTableNum(allParentIdStr, tableName.toUpperCase(), name, id, userId,
                    flag));
        } else if (datamount.equalsIgnoreCase(tableName)) {
            res.put(nodes, getBasicDataDao.getMountTable(allParentIdStr, (startPage - 1) * pagNum,
                    pagNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getComponentTableNum(allParentIdStr, tableName.toUpperCase(), name, id, userId,
                    flag));
        } else if (datasatelliteorbits.equalsIgnoreCase(tableName)) {
            List<HashMap<String, Object>> satelliteorbitTable = getBasicDataDao.getSatelliteorbitTable(allParentIdStr,
                    (startPage - 1) * pagNum, pagNum, countryNum, name, id, userId, flag);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            // 对取出来的卫星轨道数据做处理，把时间戳类型数据转换为string类型，用于前台展示
            for (HashMap<String, Object> eachMap : satelliteorbitTable) {
                for (Map.Entry<String, Object> entry : eachMap.entrySet()) {
                    if (entry.getKey().matches("^\\w*date$")) {
                        eachMap.put(entry.getKey(), sdf.format(entry.getValue()));
                    }
                    // eachMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            // System.out.println(satelliteorbitTable);
            res.put(nodes, satelliteorbitTable);
            res.put(num, getBasicDataDao.getSatelliteorbitTableNum(allParentIdStr, tableName.toUpperCase(), countryNum,
                    name, id, userId, flag));
        } else if (enumloadoutmissionprofile.equalsIgnoreCase(tableName)) {
            // 任务剖面
            res.put(nodes,
                    getBasicDataDao.getMissionProfileTable((startPage - 1) * pagNum, pagNum, name, id, userId, flag));
            res.put(num, getBasicDataDao.getMissionProfileTableNum(tableName.toUpperCase(), name, id, userId, flag));
        }

        return res;
    }

    /**
     * @date 20200429
     * @author 邓康欣
     *         根据表名和guid取实体的总体数据信息及挂载组件的中间信息
     */
    @Override
    public List getEntityInfoById(String tableName, String guid, Integer componentNumber) {
        // 获取当前登录人id
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if (isOpen == 1) {
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        List<HashMap<String, Object>> returnData = new ArrayList<>();
        // 总体数据
        HashMap<String, Object> overallDataMap = new HashMap<>();
        overallDataMap.put("tableName", "总体数据");
        // 表头信息，总体数据只有两列
        overallDataMap.put(tableHead, GlobalFinalData.overallTableHeadData);

        // 前台展示的数据
        HashMap<String, String> overallData = new HashMap<>();
        String tle1 = "", tle2 = "";
        if (datasensor.equalsIgnoreCase(tableName)) {
            // 传感器
            overallData = getBasicDataDao.getSensorOverallData(guid, userId);
        } else if (datacomm.equalsIgnoreCase(tableName)) {
            // 通信数据链
            overallData = getBasicDataDao.getCommOverallData(guid, userId);
        } else if (datapropulsion.equalsIgnoreCase(tableName)) {
            // 推进系统
            overallData = getBasicDataDao.getPropulsionOverallData(guid, userId);
        } else if (datawarhead.equalsIgnoreCase(tableName)) {
            // 战斗部
            overallData = getBasicDataDao.getWarheadOverallData(guid, userId);
        } else if (datamagazine.equalsIgnoreCase(tableName)) {
            // 弹药库
            overallData = getBasicDataDao.getMagazineOverallData(guid, userId);
        } else if (dataloadout.equalsIgnoreCase(tableName)) {
            // 挂载方案
            overallData = getBasicDataDao.getLoadoutOverallData(guid, userId);
        } else if (datamount.equalsIgnoreCase(tableName)) {
            // 挂架
            overallData = getBasicDataDao.getMountOverallData(guid, userId);
        } else if (datasatelliteorbits.equalsIgnoreCase(tableName)) {
            // 卫星轨道
            overallData = getBasicDataDao.getSatelliteorbitsOverallData(guid, componentNumber, userId);
            // 卫星两行根式特殊处理
            String tleValue = overallData.get("tle");
            if ("-".equals(tleValue)) {
                tle1 = "-";
                tle2 = "";
            } else if ("".equals(tleValue)) {
                tle1 = "";
                tle2 = "";
            } else {
                // 两行数据以\r?\n做分隔
                String[] twoTleValue = tleValue.split("\\r?\\n");
                tle1 = twoTleValue[0];
                tle2 = twoTleValue[1];
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            // 对取出来的卫星轨道数据做处理，把时间戳类型数据转换为string类型，用于前台展示
            for (Map.Entry<String, String> entry : overallData.entrySet()) {
                if (entry.getKey().matches("^\\w*date$")) {
                    overallData.put(entry.getKey(), sdf.format(entry.getValue()));
                }
            }
            // 对取出来的卫星轨道数据做处理，把时间戳类型数据转换为string类型，用于前台展示
        } else if (enumloadoutmissionprofile.equalsIgnoreCase(tableName)) {
            // 任务剖面
            overallData = getBasicDataDao.getMissionProfileOverallData(guid, userId);
        } else {
            if (dataaircraft.equalsIgnoreCase(tableName)) {
                // 飞机
                overallData = getBasicDataDao.getAircraftOverallData(guid, userId);
            } else if (dataship.equalsIgnoreCase(tableName)) {
                // 水面舰艇
                overallData = getBasicDataDao.getShipOverallData(guid, userId);
            } else if (datasubmarine.equalsIgnoreCase(tableName)) {
                // 潜艇
                overallData = getBasicDataDao.getSubmarineOverallData(guid, userId);
            } else if (datafacility.equalsIgnoreCase(tableName)) {
                // 地面兵力与设施
                overallData = getBasicDataDao.getFacilityOverallData(guid, userId);
                // 地面兵力与设施的列子分类需要特殊处理，
                if (overallData.containsKey(mobilecategory)) {
                    String mobilecategoryValue = overallData.get(mobilecategory);
                    if (GlobalFinalData.mobileCategoryMap.containsKey(mobilecategoryValue)) {
                        overallData.put(mobilecategory, GlobalFinalData.mobileCategoryMap.get(mobilecategoryValue));
                    } else {
                        overallData.put(mobilecategory, "未分类");
                    }
                }
            } else if (datasatellite.equalsIgnoreCase(tableName)) {
                // 卫星
                overallData = getBasicDataDao.getSatelliteOverallData(guid, userId);
            } else if (dataweapon.equalsIgnoreCase(tableName)) {
                // 武器
                overallData = getBasicDataDao.getWeaponOverallData(guid, userId);
                // 地面兵力与设施的列子分类需要特殊处理，
                if (overallData.containsKey(beamtype)) {
                    String beamtypeValue = String.valueOf(overallData.get(beamtype));
                    if (GlobalFinalData.beamtypeMap.containsKey(beamtypeValue)) {
                        overallData.put(beamtype, GlobalFinalData.beamtypeMap.get(beamtypeValue));
                    } else {
                        overallData.put(beamtype, "窄波束");
                    }
                }
            }

            // 只有六大实体有图片和军标图片，封装进map中
            String iconType = overallData.get("icontype");
            HashMap<String, Object> imgMap = this.getImg(tableName.toLowerCase(), guid, iconType, userId);
            overallDataMap.put(entityImage, imgMap.get("entityImg"));
            overallDataMap.put(iconImage, imgMap.get("iconImg"));
        }

        // 前台显示的列数据
        List<HashMap<String, Object>> overallField;
        if (datasensor.equalsIgnoreCase(tableName)) {
            // 传感器需要特殊处理，不同的传感器类型sensorType，前台展示的列不同
            Integer sensorTypeId;
            if (overallData.containsKey("type")) {
                // 根据名称获取类型id
                sensorTypeId = Integer.valueOf(
                        String.valueOf(getBasicDataDao.getSensorTypeByName(overallData.get("type")).get("id")));
            } else {
                // 传感器默认类型为：1001——其他
                sensorTypeId = 1001;
            }
            // 把通用列和特定列筛选出来
            Predicate<HashMap<String, Object>> withoutKey = e -> !e.containsKey("showcorrelate");
            Predicate<HashMap<String, Object>> hasId = e -> Arrays
                    .asList(String.valueOf(e.get("showcorrelate")).split(",")).contains(String.valueOf(sensorTypeId));
            overallField = kryo.copy(configData.getTableData().get(tableName.toLowerCase()).stream()
                    .filter(withoutKey.or(hasId)).collect(Collectors.toList()));
        } else {
            // 拷贝对象报错--待解决 2023-06-28 xp
            overallField = kryo.copy(configData.getTableData().get(tableName.toLowerCase()));
            // overallField = (List<HashMap<String, Object>>)
            // SerializationUtils.clone(configData.getTableData().get(tableName.toLowerCase()));
        }

        // 数据组装，例如：fieldname——名称，value——“jk飞机”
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
                } else if (dataweapon.equalsIgnoreCase(tableName)
                        && "operatorcountry".equalsIgnoreCase(columnNameValue)) {
                    // 武器的国家需要特殊处理，把多个国家名称拼接成一个以逗号分割的字符串，用于前台展示
                    if (StringUtils.isNotEmpty(columnNameValue)) {
                        String[] countryNameList = getBasicDataDao
                                .getWeaponCountryNames(overallData.get(columnNameValue));
                        eachFieldMap.put(value, StringUtils.join(countryNameList, ","));
                    } else {
                        eachFieldMap.put(value, "");
                    }
                } else if ("cruisethrottlesettingingress".equalsIgnoreCase(columnNameValue)
                        || "cruisethrottlesettingegress".equalsIgnoreCase(columnNameValue)
                        || "attackthrottlesetting".equalsIgnoreCase(columnNameValue)
                        || "stationthrottlesetting".equalsIgnoreCase(columnNameValue)
                        || "combatthrottlesetting".equalsIgnoreCase(columnNameValue)) {
                    // 油门的下拉数据在数据库中是没有枚举表对应的，这里做特殊处理
                    // 数据库中存油门类型的列为double类型，这里取int值
                    Double dataValue = Double.parseDouble(String.valueOf(overallData.get(columnNameValue)));
                    eachFieldMap.put(value, GlobalFinalData.commonThrottleMapData.get(dataValue.intValue()));
                } else {
                    eachFieldMap.put(value, overallData.get(columnNameValue));
                }
            } else {
                // 总体数据中不存在该值
                if ("tle1".equalsIgnoreCase(columnNameValue)) {
                    eachFieldMap.put(value, tle1);
                } else if ("tle2".equalsIgnoreCase(columnNameValue)) {
                    eachFieldMap.put(value, tle2);
                } else if ("realsensorid".equalsIgnoreCase(columnNameValue)) {
                    String masqueradeasValue = String.valueOf(overallData.get("masqueradeas"));
                    if ("1001".equals(masqueradeasValue)) {
                        // 正式传感器时，不显示
                        eachFieldMap.put(value, "");
                    } else {
                        // 伪装类型传感器时，赋值并显示
                        eachFieldMap.put(value, masqueradeasValue);
                    }
                } else if ("realweaponid".equalsIgnoreCase(columnNameValue)) {
                    if ("武器 (DP=武器 ID)".equals(String.valueOf(overallData.get("type")))) {
                        // 武器类型战斗部,赋值并显示
                        eachFieldMap.put(value, overallData.get("damagepoints"));
                    } else {
                        // 正常战斗部
                        eachFieldMap.put(value, "");
                    }
                } else {
                    // 如果都不是，存一个空字符
                    eachFieldMap.put(value, "");
                }
            }
        }

        overallDataMap.put("tableData", overallField);
        returnData.add(overallDataMap);

        // 取实体的所有组件信息（表名，翻译），再根据该信息去循环取组件的table信息
        List<HashMap<String, Object>> allComponentData = kryo
                .copy(configData.getComponentData().get(tableName.toLowerCase()));
        // List<HashMap<String, Object>> allComponentData =
        // configData.getComponentData().get(tableName.toLowerCase());
        // 传感器需要特殊处理，esm和雷达类型的传感器，前台需要多展示几个特定的扩展组件
        if (datasensor.equalsIgnoreCase(tableName) && overallData.containsKey("type")) {
            String sensorType = overallData.get("type").toLowerCase();
            if (sensorType.indexOf("esm") != -1) {
                // 信号情报收集类型传感器——电子侦察
                allComponentData.addAll(configData.getComponentData().get("esm"));
            } else if (sensorType.indexOf("雷达") != -1) {
                // 对空搜索类型传感器——探测性能、辐射特征
                allComponentData.addAll(configData.getComponentData().get("radar"));
            } else if (sensorType.indexOf("传感器组") != -1) {
                // 传感器组类型传感器——传感器
                allComponentData.addAll(configData.getComponentData().get("sensorgroup"));
            }
        }

        for (HashMap<String, Object> eachMap : allComponentData) {
            HashMap<String, Object> eachComponentMap = getComponentTableData(guid,
                    String.valueOf(eachMap.get(tablename)),
                    String.valueOf(eachMap.get(translate)), userId);
            returnData.add(eachComponentMap);
        }

        return returnData;
    }

    /**
     * @date 20200429
     * @author 邓康欣
     *         根据表名、guid和翻译取组件的中间信息
     */
    private HashMap<String, Object> getComponentTableData(String guid, String tableName, String translate,
            String userId) {
        String lowerCaseTableName = tableName.toLowerCase();
        HashMap<String, Object> componentDataMap = new HashMap<>();
        componentDataMap.put("tableName", translate + "数据");
        List<HashMap<String, String>> tableData = new ArrayList<>();
        // 根据表名调用不同的dao接口取数据
        // sensor和director都是取的sensor表
        if (lowerCaseTableName.matches("^\\w*" + sensors + "$")
                || lowerCaseTableName.equalsIgnoreCase("datamountdirectors")) {
            // 传感器、挂架目标指示器
            // 表头信息
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(sensors));
            // 武器传感器设置导引头特殊处理
            if ("dataweaponsensors".equals(lowerCaseTableName)) {
                tableData = getBasicDataDao.getWeaponSensorComponentDataByGuid(tableName.toUpperCase(), guid, userId);
            } else {
                tableData = getBasicDataDao.getSensorComponentDataByGuid(tableName.toUpperCase(), guid, userId);
            }
        } else if (lowerCaseTableName.matches("^\\w*" + directors + "$")) {
            // 目标指示器组件，除了挂架目标指示器，其他都没有角度设置
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(sensors));
            tableData = getBasicDataDao.getDirectorComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + comms + "$")) {
            // 通信数据链
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(comms));
            tableData = getBasicDataDao.getCommComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + mounts + "$")) {
            // 挂架
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(mounts));
            tableData = getBasicDataDao.getMountComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + loadouts + "$")) {
            // 挂载方案
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(loadouts));
            tableData = getBasicDataDao.getLoadoutComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + signatures + "$")) {
            // 信号特征
            // 武器的信号特征没有top这一列，需要特殊处理(其他都有)
            if (lowerCaseTableName.indexOf(weaponsignatures) != -1) {
                componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(weaponsignatures));
                tableData = getBasicDataDao.getWeaponsignatureComponentDataByGuid(tableName.toUpperCase(), guid,
                        userId);
            } else {
                componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(signatures));
                tableData = getBasicDataDao.getSignatureComponentDataByGuid(tableName.toUpperCase(), guid, userId);
            }
            if (tableData.size() > 0) {
                // 有数据的情况，调用处理方法
                this.dealSignatureData(tableData);
            }
        } else if (lowerCaseTableName.matches("^\\w*" + codes + "$")) {
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(codes));
            // 不同实体挂载的属性组件链接到不同的枚举表,这里取枚举表名称
            String enumTableName = GlobalFinalData.enumCodeTableMap.get(tableName.toLowerCase());
            tableData = getBasicDataDao.getCodeComponentDataByGuid(tableName.toUpperCase(), enumTableName.toUpperCase(),
                    guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + propulsion + "$")) {
            // 推进系统
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(propulsion));
            tableData = getBasicDataDao.getPropulsionComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + fuel + "$")) {
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(fuel));
            tableData = getBasicDataDao.getFuelComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + aircraftfacilities + "$")) {
            // 航空保障设施
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(aircraftfacilities));
            tableData = getBasicDataDao.getAircraftFacilitiesComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + magazines + "$")) {
            // 弹药库
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(magazines));
            tableData = getBasicDataDao.getMagazineComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + targets + "$")) {
            // 目标指示器
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(targets));
            tableData = getBasicDataDao.getTargetComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + warheads + "$")) {
            // 战斗部
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(warheads));
            tableData = getBasicDataDao.getWarheadComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + dockingfacilities + "$")) {
            // 停靠设施
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(dockingfacilities));
            tableData = getBasicDataDao.getDockingFacilitiesComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + wra + "$")) {
            // 使用规则
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(wra));
            tableData = getBasicDataDao.getWraComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + weapondamageability + "$")) {
            // 武器毁伤能力
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(weapondamageability));
            tableData = getBasicDataDao.getWeapondamageabilityComponentDataByGuid(tableName.toUpperCase(), guid);
        } else if (lowerCaseTableName.matches("^\\w*" + capabilities + "$")) {
            // 能力
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(capabilities));
            // 传感器和通信数据链链接到的枚举表不同，所以判断处理
            if (lowerCaseTableName.matches("^\\w*sensorcapabilities$")) {
                tableData = getBasicDataDao.getSensorCapabilityComponentDataByGuid(tableName.toUpperCase(), guid,
                        userId);
                for (HashMap map : tableData) {
                    if (String.valueOf(map.get("codeidid")).equals("6001")) {
                        // 针对“生成假目标”类型的传感器能力特殊处理，加入它的假目标设置数据，注：只会有一条该数据，因为能力不能重复
                        map.put("fakeTargetData", getBasicDataDao.getFakeTargetDataByGuid(guid));
                        break;
                    }
                }
            } else if (lowerCaseTableName.matches("^\\w*commcapabilities$")) {
                tableData = getBasicDataDao.getCommCapabilityComponentDataByGuid(tableName.toUpperCase(), guid);
            }
        } else if (lowerCaseTableName.matches("^\\w*" + frequencyilluminate + "$") ||
                lowerCaseTableName.matches("^\\w*" + frequencysearchandtrack + "$")) {
            // 雷达照射频率、搜索和跟踪频率
            // 这两个组件前台展示列和关联的枚举表相同
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(frequencyilluminate));
            tableData = getBasicDataDao.getFrequencyIlluminateComponentDataByGuid(tableName.toUpperCase(), guid,
                    userId);
        } else if (lowerCaseTableName.matches("^\\w*" + sensorgroups + "$")) {
            // 传感器组
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(sensorgroups));
            tableData = getBasicDataDao.getSensorGroupComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + electronicreconnaissancerability + "$")) {
            // 电子侦察
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(electronicreconnaissancerability));
            tableData = getBasicDataDao.getElectReconAbilityComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + detectability + "$")) {
            // 探测能力
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(detectability));
            tableData = getBasicDataDao.getDetectAbilityComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + radarradiateopmodefeature + "$")) {
            // 传感器的辐射特征
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(radarradiateopmodefeature));
            tableData = getBasicDataDao.getRadarradiatefeatureComponentDataByGuid(tableName.toUpperCase(), guid,
                    userId);
        } else if (lowerCaseTableName.matches("^\\w*" + commradiateopmodefeature + "$")) {
            // 通信数据链的辐射特征
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(commradiateopmodefeature));
            tableData = getBasicDataDao.getCommradiatefeatureComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + performance + "$")) {
            // 性能
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(performance));
            tableData = getBasicDataDao.getPerformanceComponentDataByGuid(tableName.toUpperCase(), guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + weapons + "$")) {
            // 武器或者弹药库武器
            if (lowerCaseTableName.matches("^\\w*" + loadoutweapons + "$")) {
                // 挂载方案的弹型弹量设置需要特殊处理，多了两列——可选、内部
                componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(loadoutweapons));
                tableData = getBasicDataDao.getLoadoutweaponComponentDataByGuid(tableName.toUpperCase(), guid, userId);
            } else {
                componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(weapons));
                tableData = getBasicDataDao.getWeaponComponentDataByGuid(tableName.toUpperCase(), guid, userId);
            }
        } else if (lowerCaseTableName.matches("^\\w*" + loadoutmissionprofile + "$")) {
            // 挂载方案中的任务剖面
            componentDataMap.put(tableHead, GlobalFinalData.componentTableHead.get(loadoutmissionprofile));
            Map<String, String> map = getBasicDataDao.getLoadoutOverallData(guid, userId);
            if (map != null && map.size() > 0) {
                String missionprofileguid = map.get("defaultmissionprofileguid");
                Map<String, String> missionprofileMap = getBasicDataDao.getMissionProfileOverallData(missionprofileguid,
                        userId);
                // 前台显示的列数据
                List<HashMap<String, Object>> overallField = new ArrayList<>();
                overallField = kryo.copy(configData.getTableData().get("enumloadoutmissionprofile"));
                for (HashMap<String, Object> eachFieldMap : overallField) {
                    HashMap<String, String> missionMap = new HashMap<>();
                    String columnNameValue = String.valueOf(eachFieldMap.get(columnname)).toLowerCase();
                    // 设置值
                    missionMap.put("fieldname", String.valueOf(eachFieldMap.get("fieldname")));
                    if ("attackthrottlesetting".equalsIgnoreCase(columnNameValue)
                            || "stationthrottlesetting".equalsIgnoreCase(columnNameValue)
                            || "combatthrottlesetting".equalsIgnoreCase(columnNameValue)) {
                        // 油门的下拉数据在数据库中是没有枚举表对应的，这里做特殊处理

                        List<Map<String, Object>> valueList = GlobalFinalData.commonThrottleSelectData;
                        for (int i = 0; i < valueList.size(); i++) {
                            if (missionprofileMap != null && missionprofileMap.size() > 0) {
                                if (String.valueOf(Integer.parseInt(missionprofileMap.get(columnNameValue)))
                                        .equals(valueList.get(i).get("value") + "")) {
                                    missionMap.put("value", valueList.get(i).get("label") + "");
                                    break;
                                }
                            }
                        }
                    } else if ("cruisethrottlesettingingress".equalsIgnoreCase(columnNameValue)
                            || "cruisethrottlesettingegress".equalsIgnoreCase(columnNameValue)) {

                        List<Map<String, Object>> valueList = GlobalFinalData.sailThrottleSelectData;
                        for (int i = 0; i < valueList.size(); i++) {
                            if (missionprofileMap != null && missionprofileMap.size() > 0) {
                                if (String.valueOf(Integer.parseInt(missionprofileMap.get(columnNameValue)))
                                        .equals(valueList.get(i).get("value") + "")) {
                                    missionMap.put("value", valueList.get(i).get("label") + "");
                                    break;
                                }
                            }
                        }

                    } else {
                        if (missionprofileMap != null && missionprofileMap.size() > 0) {
                            missionMap.put("value", missionprofileMap.get(columnNameValue));
                        } else {
                            missionMap.put("value", "");
                        }
                    }
                    tableData.add(missionMap);

                }

            }
            // getBasicDataDao.getMissionProfileOverallData();
            // tableData = getBasicDataDao.getWeaponComponentDataByGuid(tableName, guid);
        } else if (lowerCaseTableName.matches("^\\w*" + weapontoweaponprofile + "$")) {
            // 武器剖面表
            tableData = getBasicDataDao.getWeaponprofileDataByGuid(guid);
        }

        componentDataMap.put("tableData", tableData);
        componentDataMap.put("tableType", tableName);
        return componentDataMap;
    }

    /**
     * @date 20200506
     * @author 邓康欣
     *         获取基础数据中，国家下拉框的数据
     */
    @Override
    public List<HashMap<String, String>> getCountryData() {
        return getBasicDataDao.getCountryData();
    }

    /**
     * @param tableName dataaircraft-飞机 dataship-水面舰艇 datasubmarine-潜艇
     *                  datafacility-地面兵力与设施 datasatellite-卫星 dataweapon-武器
     *                  datasensor-传感器 datacomm-通信/数据链 datapropulsion-推进系统
     *                  datawarhead-战斗部 datamagazine-弹药库
     *                  dataloadout-挂载方案 datamount -挂架 datasatelliteorbits-卫星轨道
     * @return 新增操作需要的数据
     * @author 邓康欣
     * @date 20200806
     * @description 根据表名获取新增操作需要的数据（含各项数据的默认值）
     */
    @Override
    public List<HashMap<String, Object>> getAddDataByType(String tableName) {
        // 获取当前登录人id
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if (isOpen == 1) {
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        List<HashMap<String, Object>> returnData = new ArrayList<>();
        // 总体数据
        HashMap<String, Object> overallDataMap = new HashMap<>();
        overallDataMap.put("tableName", "总体数据");
        overallDataMap.put("tableType", tableName);
        if (dataaircraft.equalsIgnoreCase(tableName) || dataship.equalsIgnoreCase(tableName)
                || datasubmarine.equalsIgnoreCase(tableName)
                || datafacility.equalsIgnoreCase(tableName) || datasatellite.equalsIgnoreCase(tableName)
                || dataweapon.equalsIgnoreCase(tableName)) {
            // 设置六大实体图片、军标图片为暂无图片
            HashMap<String, Object> imgMap = this.getImg(null, null, null, userId);
            overallDataMap.put(entityImage, imgMap.get("entityImg"));
            overallDataMap.put(iconImage, imgMap.get("entityImg"));
        }
        // 表头信息，总体数据只有两列
        overallDataMap.put(tableHead, GlobalFinalData.overallTableHeadData);

        // 表数据
        List<HashMap<String, Object>> tableData;
        if (datasensor.equalsIgnoreCase(tableName)) {
            // 添加传感器默认为添加类型为“其他”即编号为1001的传感器
            Predicate<HashMap<String, Object>> withoutKey = e -> !e.containsKey("showcorrelate");
            Predicate<HashMap<String, Object>> hasId = e -> Arrays
                    .asList(String.valueOf(e.get("showcorrelate")).split(",")).contains(String.valueOf(1001));
            tableData = kryo.copy(configData.getTableData().get(tableName.toLowerCase()).stream()
                    .filter(withoutKey.or(hasId)).collect(Collectors.toList()));
        } else {
            tableData = kryo.copy(configData.getTableData().get(tableName.toLowerCase()));
        }
        // 对于增加的情况，有部分数据不允许用户添加，标识位为“canEdit”——false:不能在添加时显示，一般数据都无该数据项
        Iterator<HashMap<String, Object>> iterator = tableData.iterator();
        while (iterator.hasNext()) {
            HashMap<String, Object> map = iterator.next();
            if (map.containsKey("canEdit")) {
                Boolean bool = Boolean.parseBoolean(String.valueOf(map.get("canEdit")));
                if (!bool) {
                    iterator.remove();
                }
            }
        }

        // 对数据进行处理
        for (HashMap<String, Object> eachDataMap : tableData) {
            // 把默认值赋值到key为value对象中
            eachDataMap.put(value, eachDataMap.containsKey("default_value") ? eachDataMap.get("default_value") : "");

            // 真实传感器、武器类型战斗部显示设置,默认不显示
            String columnname = String.valueOf(eachDataMap.get("columnname"));
            if ("realsensorid".equalsIgnoreCase(columnname) || "realweaponid".equalsIgnoreCase(columnname)) {
                eachDataMap.put("isShow", false);
            }
        }
        // 对于下拉框需要进行特殊处理,把下拉框数据封装到data键值对中

        this.combineEnumData(tableData, userId);
        // 数组组装到返回前台数据对象中
        overallDataMap.put("tableData", tableData);
        returnData.add(overallDataMap);

        // 取实体的所有组件信息（表名，翻译），再根据该信息去循环取组件的table信息
        List<HashMap<String, Object>> allComponentData = kryo
                .copy(configData.getComponentData().get(tableName.toLowerCase()));
        for (HashMap<String, Object> eachMap : allComponentData) {
            // 针对添加的情况，组件数据都为空
            HashMap<String, Object> eachComponentMap = getComponentTableData(null,
                    String.valueOf(eachMap.get(tablename)),
                    String.valueOf(eachMap.get(translate)), userId);
            returnData.add(eachComponentMap);
        }
        return returnData;
    }

    /**
     * @param tableName         表名
     * @param currentPage       当前页
     * @param pageSize          每页个数
     * @param componentName     搜索的组件名称
     * @param componentType     搜索的燃油、航空保障设施、停靠设置类型编号
     * @param componentCapacity 搜索的燃油容量
     * @return 新增操作需要的组件数据
     * @author 邓康欣
     * @date 20200806
     * @description 根据表名获取新增操作需要的数据（含各项数据的默认值）
     */
    @Override
    public HashMap<String, Object> getComponentAddData(String tableName, int currentPage, int pageSize,
            String componentName, Integer componentType,
            String componentCapacity, Integer componentId,
            Integer parentdirid, String componentFlag, String createUser, String flag) {
        // 表名
        String lowerCaseTableName = tableName.toLowerCase();
        HashMap<String, Object> componentDataMap = new HashMap<>();
        // 组件表格数据
        List<HashMap<String, Object>> tableData;
        // 添加组件的表头
        List<HashMap<String, Object>> tableHead;
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = "";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if (isOpen == 0) {
            userId = "admin";
        } else {
            // 组件筛选是可以筛选出公私有数据
            if ("1".equals(componentFlag) || "2".equals(componentFlag)) {
                userId = jwtUtil.getUserFromToken(request).getAccount();
            } else {
                if ("admin".equals(createUser) && jwtUtil.getUserFromToken(request).getAccount().equals(createUser)) {
                    userId = "admin";
                } else {
                    userId = createUser;
                }
            }
        }
        // 组件总数
        int count = 0;
        // 根据表名调用不同的dao接口取数据
        if (lowerCaseTableName.matches("^\\w*" + loadouts + "$")) {
            // 挂载方案组件
            count = getBasicDataDao.getCommonTableCount(dataloadout.toUpperCase(), componentName, componentId, null,
                    parentdirid, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get(loadouts);
            tableData = getBasicDataDao.getLoadoutComponentData((currentPage - 1) * pageSize, pageSize, componentName,
                    componentId, parentdirid, userId, flag);
            // 把挂载方案挂载的武器信息封装好给前端展示用
            String finalUserId = userId;
            tableData.forEach(eachData -> {
                eachData.put("weaponData", getBasicDataDao.getLoadoutweaponComponentDataByGuid("DATALOADOUTWEAPONS",
                        String.valueOf(eachData.get("guid")), finalUserId));
            });
        } else if (lowerCaseTableName.matches("^\\w*" + fuel + "$")) {
            // 燃油组件
            Integer capacityMin = null, capacityMax = null;
            if (!StringUtils.isEmpty(componentCapacity)) {
                String[] capacitys = componentCapacity.split(",");
                if (capacitys.length == 2) {
                    capacityMin = Integer.valueOf(capacitys[0]);
                    capacityMax = Integer.valueOf(capacitys[1]);
                } else if (capacitys.length == 1) {
                    // 2000000的情况
                    capacityMax = Integer.valueOf(capacitys[0]);
                }
            }
            count = getBasicDataDao.getFuelComponentCount(componentType, capacityMin, capacityMax, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get(fuel);
            tableData = getBasicDataDao.getFuelComponentData((currentPage - 1) * pageSize, pageSize, componentType,
                    capacityMin, capacityMax, userId, flag);
            // 类型、容量筛选的下拉框数据返回给前台
            componentDataMap.put("typeData", getBasicDataDao.getEnumData("ENUMFUELTYPE", "ID", "DESCRIPTION"));
            componentDataMap.put("capacityData", GlobalFinalData.fuelCapacity);
        } else if (lowerCaseTableName.matches("^\\w*" + dockingfacilities + "$")) {
            // 停靠设施组件
            count = getBasicDataDao.getFacilitiesComponentCount("DATADOCKINGFACILITY", componentType, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get(dockingfacilities);
            tableData = getBasicDataDao.getDockingFacilitiesComponentData((currentPage - 1) * pageSize, pageSize,
                    componentType, userId, flag);
            // 类型筛选的下拉框数据返回给前台
            componentDataMap.put("typeData",
                    getBasicDataDao.getEnumData("ENUMDOCKINGFACILITYTYPE", "ID", "DESCRIPTION"));
        } else if (lowerCaseTableName.matches("^\\w*" + aircraftfacilities + "$")) {
            // 航空保障设施组件
            count = getBasicDataDao.getFacilitiesComponentCount("DATAAIRCRAFTFACILITY", componentType, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get(aircraftfacilities);
            tableData = getBasicDataDao.getAircraftFacilitiesComponentData((currentPage - 1) * pageSize, pageSize,
                    componentType, userId, flag);
            // 类型筛选的下拉框数据返回给前台
            componentDataMap.put("typeData",
                    getBasicDataDao.getEnumData("ENUMAIRCRAFTFACILITYTYPE", "ID", "DESCRIPTION"));
        } else if ((lowerCaseTableName.matches("^\\w*" + sensors + "$")
                || lowerCaseTableName.matches("^\\w*" + directors + "$"))
                || lowerCaseTableName.matches("^\\w*" + sensorgroups + "$")) {
            // 传感器、目标指示器、传感器组
            String typeId = "";
            String typeName = "";

            if (lowerCaseTableName.matches("^\\w*" + sensors + "$")) {
                typeName = "传感器";

            } else if (lowerCaseTableName.matches("^\\w*" + directors + "$")) {
                typeName = "目标指示器";
            } else if (lowerCaseTableName.matches("^\\w*" + sensorgroups + "$")) {
                typeName = "传感器组";
            }

            Map<String, Object> map = getBasicDataDao.getSensorTypeByName(typeName);
            if (map != null) {
                typeId = map.get("id").toString();
            }
            count = getBasicDataDao.getCommonTableCount(datasensor.toUpperCase(), componentName, componentId, typeId,
                    parentdirid, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get(sensors);
            tableData = getBasicDataDao.getSensorComponentData((currentPage - 1) * pageSize, pageSize, componentName,
                    componentId, typeId, parentdirid, userId, flag);
        } else if (lowerCaseTableName.matches("^\\w*" + comms + "$")) {
            // 通信数据链
            count = getBasicDataDao.getCommonTableCount(datacomm.toUpperCase(), componentName, componentId, null,
                    parentdirid, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get(comms);
            tableData = getBasicDataDao.getCommComponentData((currentPage - 1) * pageSize, pageSize, componentName,
                    componentId, parentdirid, userId, flag);
        } else if (lowerCaseTableName.matches("^\\w*" + mounts + "$")) {
            // 挂架
            count = getBasicDataDao.getCommonTableCount(datamount.toUpperCase(), componentName, componentId, null,
                    parentdirid, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get(mounts);
            tableData = getBasicDataDao.getMountComponentData((currentPage - 1) * pageSize, pageSize, componentName,
                    componentId, parentdirid, userId, flag);
        } else if (lowerCaseTableName.matches("^\\w*" + propulsion + "$")) {
            // 推进系统
            count = getBasicDataDao.getCommonTableCount(datapropulsion.toUpperCase(), componentName, componentId, null,
                    parentdirid, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get(propulsion);
            tableData = getBasicDataDao.getPropulsionComponentData((currentPage - 1) * pageSize, pageSize,
                    componentName, componentId, parentdirid, userId, flag);
        } else if (lowerCaseTableName.matches("^\\w*" + warheads + "$")) {
            // 战斗部
            count = getBasicDataDao.getCommonTableCount(datawarhead.toUpperCase(), componentName, componentId, null,
                    parentdirid, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get(warheads);
            tableData = getBasicDataDao.getWarheadComponentData((currentPage - 1) * pageSize, pageSize, componentName,
                    componentId, parentdirid, userId, flag);
        } else if (lowerCaseTableName.matches("^\\w*" + magazines + "$")) {
            // 弹药库
            count = getBasicDataDao.getCommonTableCount(datamagazine.toUpperCase(), componentName, componentId, null,
                    parentdirid, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get(magazines);
            tableData = getBasicDataDao.getMagazineComponentData((currentPage - 1) * pageSize, pageSize, componentName,
                    componentId, userId, flag);
        } else if (lowerCaseTableName.matches("^\\w*" + weapons + "$")) {
            // 武器或者弹药库武器
            count = getBasicDataDao.getCommonTableCount(dataweapon.toUpperCase(), componentName, componentId, null,
                    parentdirid, userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get("weaponadd");
            tableData = getBasicDataDao.getWeaponComponentData((currentPage - 1) * pageSize, pageSize, componentName,
                    componentId, parentdirid, userId, flag);
        } else if (lowerCaseTableName.matches("^\\w*" + loadoutmissionprofile + "$")) {
            // 挂载方案展示任务剖面信息
            count = getBasicDataDao.getMissionProfileTableNum1(tableName.toUpperCase(), componentName, componentId,
                    userId, flag);
            tableHead = GlobalFinalData.addComponentHead.get("loadoutmissionprofile");
            tableData = getBasicDataDao.getMissionProfileTable1((currentPage - 1) * pageSize, pageSize, componentName,
                    componentId, userId, flag);
        } else {
            // 下拉框类别
            // 该类别的表头都相同
            tableHead = GlobalFinalData.overallTableHeadData;
            List<HashMap<String, Object>> overallField = kryo
                    .copy(configData.getComponentData().get(tableName.toLowerCase()));

            // 对于下拉框需要进行特殊处理,把下拉框数据封装到data键值对中
            for (HashMap<String, Object> eachDataMap : overallField) {
                // 把默认值赋值到key为value对象中
                eachDataMap.put(value,
                        eachDataMap.containsKey("default_value") ? eachDataMap.get("default_value") : "");
            }
            // 对于下拉框需要进行特殊处理,把下拉框数据封装到data键值对中
            tableData = this.combineEnumData(overallField, userId);
        }

        componentDataMap.put("tableHead", tableHead);
        componentDataMap.put("tableName",
                configData.getTableNameData().get(lowerCaseTableName).get("translate") + "数据");
        componentDataMap.put("tableData", tableData);
        componentDataMap.put("tableType", tableName);
        componentDataMap.put("num", count);
        return componentDataMap;
    }

    /**
     * @param tableName dataaircraft-飞机 dataship-水面舰艇 datasubmarine-潜艇
     *                  datafacility-地面兵力与设施 datasatellite-卫星 dataweapon-武器
     *                  datasensor-传感器 datacomm-通信/数据链 datapropulsion-推进系统
     *                  datawarhead-战斗部 datamagazine-弹药库
     *                  dataloadout-挂载方案 datamount -挂架 datasatelliteorbits-卫星轨道
     * @return 编辑某一条数据展示的数据
     * @author 邓康欣
     * @date 20200813
     * @description 根据表名获取编辑操作需要的数据（含各项数据的默认值）
     */
    @Override
    public List<HashMap<String, Object>> getEditDataByType(String tableName, String guid, Integer componentNumber) {
        List<HashMap<String, Object>> returnData = new ArrayList<>();
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = "admin";
        if (jwtUtil.getUserFromToken(request) != null) {
            Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
            if (isOpen == 1) {
                userId = jwtUtil.getUserFromToken(request).getAccount();
            }
        }
        // 总体数据
        HashMap<String, Object> overallDataMap = new HashMap<>();
        overallDataMap.put("tableName", "总体数据");
        overallDataMap.put("tableType", tableName);
        // 表头信息，总体数据只有两列
        overallDataMap.put(tableHead, GlobalFinalData.overallTableHeadData);
        // 表数据
        HashMap<String, String> overallData = new HashMap<>();
        if (datasensor.equalsIgnoreCase(tableName)) {
            overallData = getBasicDataDao.getSensorOverallDataForEdit(guid, userId);
        } else if (datacomm.equalsIgnoreCase(tableName)) {
            overallData = getBasicDataDao.getCommOverallDataForEdit(guid, userId);
        } else if (datapropulsion.equalsIgnoreCase(tableName)) {
            overallData = getBasicDataDao.getPropulsionOverallDataForEdit(guid, userId);
        } else if (datawarhead.equalsIgnoreCase(tableName)) {
            overallData = getBasicDataDao.getWarheadOverallDataForEdit(guid, userId);
        } else if (datamagazine.equalsIgnoreCase(tableName)) {
            overallData = getBasicDataDao.getMagazineOverallDataForEdit(guid, userId);
        } else if (dataloadout.equalsIgnoreCase(tableName)) {
            overallData = getBasicDataDao.getLoadoutOverallDataForEdit(guid, userId);
        } else if (datamount.equalsIgnoreCase(tableName)) {
            overallData = getBasicDataDao.getMountOverallDataForEdit(guid, userId);
        } else if (datasatelliteorbits.equalsIgnoreCase(tableName)) {
            overallData = getBasicDataDao.getSatelliteorbitsOverallDataForEdit(guid, componentNumber);
        } else if (enumloadoutmissionprofile.equalsIgnoreCase(tableName)) {
            // 任务剖面没有关联枚举表，都是输入项，所以和查询用同意一条sql
            overallData = getBasicDataDao.getMissionProfileOverallData(guid, userId);
        } else {
            if (dataaircraft.equalsIgnoreCase(tableName)) {
                overallData = getBasicDataDao.getAircraftOverallDataForEdit(guid, userId);
            } else if (dataship.equalsIgnoreCase(tableName)) {
                overallData = getBasicDataDao.getShipOverallDataForEdit(guid, userId);
            } else if (datasubmarine.equalsIgnoreCase(tableName)) {
                overallData = getBasicDataDao.getSubmarineOverallDataForEdit(guid, userId);
            } else if (datafacility.equalsIgnoreCase(tableName)) {
                overallData = getBasicDataDao.getFacilityOverallDataForEdit(guid, userId);
                if (overallData == null) {
                    throw new RuntimeException("数据不存在，请刷新后重试！");
                }
                // 地面兵力与设施的列子分类需要特殊处理，
                if (overallData.containsKey(mobilecategory)) {
                    String mobilecategoryValue = overallData.get(mobilecategory);
                    if (!GlobalFinalData.mobileCategoryMap.containsKey(mobilecategoryValue)) {
                        // 子分类值不在枚举数据中，填充未分类的key值
                        overallData.put(mobilecategory, "None");
                    }
                }
            } else if (datasatellite.equalsIgnoreCase(tableName)) {
                overallData = getBasicDataDao.getSatelliteOverallDataForEdit(guid, userId);
            } else if (dataweapon.equalsIgnoreCase(tableName)) {
                overallData = getBasicDataDao.getWeaponOverallDataForEdit(guid, userId);
                // 地面兵力与设施的列子分类需要特殊处理，
                if (overallData.containsKey(beamtype)) {
                    String beamtypeValue = String.valueOf(overallData.get(beamtype));
                    if (GlobalFinalData.beamtypeMap.containsKey(beamtypeValue)) {
                        overallData.put(beamtype, GlobalFinalData.beamtypeMap.get(beamtypeValue));
                    } else {
                        overallData.put(beamtype, "窄波束");
                    }
                }

            }
            // 只有六大实体有图片和军标图片，封装进map中
            String iconType = overallData.get("icontype");
            HashMap<String, Object> imgMap = this.getImg(tableName.toLowerCase(), guid, iconType, userId);
            overallDataMap.put(entityImage, imgMap.get("entityImg"));
            overallDataMap.put(iconImage, imgMap.get("iconImg"));
            overallDataMap.put("icontype", iconType);
        }
        if (overallData == null) {
            throw new RuntimeException("数据不存在，请刷新后重试！");
        }

        // 前台显示的列数据
        List<HashMap<String, Object>> overallField = new ArrayList<>();
        if (datasensor.equalsIgnoreCase(tableName)) {
            // 传感器需要特殊处理，不同的传感器类型sensorType，前台展示的列不同
            Integer sensorTypeId;
            if (overallData.containsKey("type")) {
                // 这里取出来的时传感器类型编号
                sensorTypeId = Integer.valueOf(String.valueOf(overallData.get("type")));
            } else {
                // 传感器默认类型为：1001——其他
                sensorTypeId = 1001;
            }
            // 把通用列和特定列筛选出来
            Predicate<HashMap<String, Object>> withoutKey = e -> !e.containsKey("showcorrelate");
            Predicate<HashMap<String, Object>> hasId = e -> Arrays
                    .asList(String.valueOf(e.get("showcorrelate")).split(",")).contains(String.valueOf(sensorTypeId));
            overallField = kryo.copy(configData.getTableData().get(tableName.toLowerCase()).stream()
                    .filter(withoutKey.or(hasId)).collect(Collectors.toList()));
        } else {
            overallField = kryo.copy(configData.getTableData().get(tableName.toLowerCase()));
        }

        // 按照格式组装数据，例如：fieldname——名称，value——“jk飞机”
        // 卫星两行根式特殊处理
        String tle1 = "", tle2 = "", masqueradeasValue = "";
        if (datasatelliteorbits.equalsIgnoreCase(tableName)) {
            String tleValue = overallData.get("tle");
            if ("-".equals(tleValue)) {
                tle1 = "-";
                tle2 = "";
            } else if ("".equals(tleValue)) {
                tle1 = "";
                tle2 = "";
            } else {
                // 两行数据以\r?\n做分隔
                String[] twoTleValue = tleValue.split("\\r?\\n");
                tle1 = twoTleValue[0];
                tle2 = twoTleValue[1];
            }
        }

        for (HashMap<String, Object> eachFieldMap : overallField) {
            String columnNameValue = String.valueOf(eachFieldMap.get(columnname)).toLowerCase();
            // 设置值
            if (overallData.containsKey(columnNameValue)) {
                if ("masqueradeas".equalsIgnoreCase(columnNameValue)) {
                    // 传感器的伪装这一列数据需要特殊处理
                    masqueradeasValue = String.valueOf(overallData.get(columnNameValue));
                    if ("1001".equals(masqueradeasValue)) {
                        // 1001代表不是伪装
                        eachFieldMap.put(value, false);
                    } else {
                        eachFieldMap.put(value, true);
                    }
                } else if (dataweapon.equalsIgnoreCase(tableName)
                        && "operatorcountry".equalsIgnoreCase(columnNameValue)) {
                    // 武器的国家需要特殊处理，转成一个数组，用于前台展示
                    if (StringUtils.isNotEmpty(overallData.get(columnNameValue))) {
                        // 排除国家为空的数据
                        String[] countrys = overallData.get(columnNameValue).split(",");
                        List<Integer> countryList = new ArrayList<>();
                        for (int i = 0; i < countrys.length; i++) {
                            countryList.add(Integer.valueOf(countrys[i]));
                        }
                        eachFieldMap.put(value, countryList);
                    } else {
                        eachFieldMap.put(value, "");
                    }
                } else if ("datetime".equalsIgnoreCase(String.valueOf(eachFieldMap.get("valuetype")))) {
                    // 对于时间戳格式的日期数据转成国际标准格式的日期数据值，例如2000-01-01T00:00:00.000Z
                    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    try {
                        Date date = format.parse(String.valueOf(overallData.get(columnNameValue)));
                        // 数据库取出来的是东八区的时间，这里转成UTC时间是因为前台el组件再转成东八区时间，即前台会把后台的值再加8
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(date);
                        calendar.set(Calendar.HOUR, calendar.get(Calendar.HOUR) - 8);
                        SimpleDateFormat utcFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                        eachFieldMap.put(value, utcFormat.format(calendar.getTime()));
                    } catch (ParseException e) {
                        e.printStackTrace();
                    }
                } else if ("defaultmissionprofile".equalsIgnoreCase(columnNameValue)) {
                    eachFieldMap.put(value, overallData.get("defaultmissionprofileguid"));
                } else {
                    eachFieldMap.put(value, overallData.get(columnNameValue));
                }
            } else {
                // 总体数据中不存在该key值
                if ("tle1".equalsIgnoreCase(columnNameValue)) {
                    eachFieldMap.put(value, tle1);
                } else if ("tle2".equalsIgnoreCase(columnNameValue)) {
                    eachFieldMap.put(value, tle2);
                } else if ("realsensorid".equalsIgnoreCase(columnNameValue)) {
                    if ("1001".equals(masqueradeasValue)) {
                        // 正式传感器时，不显示
                        eachFieldMap.put("isShow", false);
                        eachFieldMap.put(value, "");
                    } else {
                        // 伪装类型传感器时，赋值并显示
                        eachFieldMap.put(value, masqueradeasValue);
                        eachFieldMap.put("realsensorid", masqueradeasValue);
                        eachFieldMap.put("realsensorguid", overallData.get("masqueradeasguid"));
                        eachFieldMap.put("isShow", true);
                    }
                } else if ("realweaponid".equalsIgnoreCase(columnNameValue)) {
                    if ("5002".equals(String.valueOf(overallData.get("type")))) {
                        // 武器类型战斗部,赋值并显示
                        eachFieldMap.put("isShow", true);
                        eachFieldMap.put(value, overallData.get("damagepoints"));
                        eachFieldMap.put("realweaponid", overallData.get("damagepoints"));
                        eachFieldMap.put("realweaponguid", overallData.get("damagepointsguid"));
                    } else {
                        // 正常战斗部
                        eachFieldMap.put("isShow", false);
                        eachFieldMap.put(value, "");
                    }
                } else {
                    // 如都不是，存一个空字符
                    eachFieldMap.put(value, "");
                }
            }
        }

        // 对于下拉框需要进行特殊处理,把下拉框数据封装到data键值对中
        overallField = this.combineEnumData(overallField, userId);

        overallDataMap.put("tableData", overallField);
        returnData.add(overallDataMap);

        // 取实体的所有组件信息（表名，翻译），再根据该信息去循环取组件的table信息
        List<HashMap<String, Object>> allComponentData = kryo
                .copy(configData.getComponentData().get(tableName.toLowerCase()));
        // 传感器需要特殊处理，esm和雷达类型的传感器，前台需要多展示几个特定的扩展组件
        if (datasensor.equalsIgnoreCase(tableName) && overallData.containsKey("type")) {
            Integer sensorTypeId = Integer.valueOf(String.valueOf(overallData.get("type")));
            String sensorType = String.valueOf(getBasicDataDao.getSensorTypeNameById(sensorTypeId).get("description"))
                    .toLowerCase();
            if (sensorType.indexOf("esm") != -1) {
                // 信号情报收集类型传感器——电子侦察
                allComponentData.addAll(configData.getComponentData().get("esm"));
            } else if (sensorType.indexOf("雷达") != -1) {
                // 对空搜索类型传感器——探测性能、辐射特征
                allComponentData.addAll(configData.getComponentData().get("radar"));
            } else if (sensorType.indexOf("传感器组") != -1) {
                // 传感器组类型传感器——传感器
                allComponentData.addAll(configData.getComponentData().get("sensorgroup"));
            }
        }

        for (HashMap<String, Object> eachMap : allComponentData) {
            HashMap<String, Object> eachComponentMap = getComponentTableData(guid,
                    String.valueOf(eachMap.get(tablename)),
                    String.valueOf(eachMap.get(translate)), userId);
            returnData.add(eachComponentMap);
        }

        return returnData;
    }

    /**
     * @param tableName 表名
     * @param guid      编号
     * @return 详情数据
     * @author 邓康欣
     * @date 20200819
     * @description 根据表名和guid取组件的详情数据
     */
    @Override
    public HashMap<String, Object> getDetailDataByGuid(String tableName, String guid) throws Exception {
        HashMap<String, Object> returnMap = new HashMap<>();
        HashMap<String, String> overallData = new HashMap<>();
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if (isOpen == 1) {
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        // 实体、组件前台显示的列
        List<HashMap<String, Object>> overallField;
        String lowerCaseTableName = tableName.toLowerCase();
        // 前台传过来的tableName是如dataaircaftsensor，但是现在取得是飞机搭载的传感器的详细信息，所有需要传datasensor
        String realTableName = null;
        if (lowerCaseTableName.matches("^\\w*" + sensors + "$")
                || lowerCaseTableName.matches("^\\w*" + directors + "$")
                || lowerCaseTableName.equalsIgnoreCase("datasensorsensorgroups")) {
            realTableName = datasensor;
            overallData = getBasicDataDao.getSensorOverallData(guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + comms + "$")) {
            realTableName = datacomm;
            overallData = getBasicDataDao.getCommOverallData(guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + propulsion + "$")) {
            realTableName = datapropulsion;
            overallData = getBasicDataDao.getPropulsionOverallData(guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + warheads + "$")) {
            realTableName = datawarhead;
            overallData = getBasicDataDao.getWarheadOverallData(guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + magazines + "$")) {
            realTableName = datamagazine;
            overallData = getBasicDataDao.getMagazineOverallData(guid, userId);
        } else if (lowerCaseTableName.matches("^\\w*" + loadouts + "$")) {
            realTableName = dataloadout;
            overallData = getBasicDataDao.getLoadoutOverallData(guid, userId);
            // 挂载方案的具体武器信息展示
            returnMap.put("weaponData",
                    getBasicDataDao.getLoadoutweaponComponentDataByGuid("dataloadoutweapons", guid, userId));
        } else if (lowerCaseTableName.matches("^\\w*" + mounts + "$")) {
            realTableName = datamount;
            overallData = getBasicDataDao.getMountOverallData(guid, userId);
        }

        if (lowerCaseTableName.matches("^\\w*" + sensors + "$") || lowerCaseTableName.matches("^\\w*" + directors + "$")
                || lowerCaseTableName.equalsIgnoreCase("datasensorsensorgroups")) {
            // 传感器需要特殊处理，不同的传感器类型sensorType，前台展示的列不同
            Integer sensorTypeId;
            if (overallData.containsKey("type")) {
                // 根据名称获取类型id
                sensorTypeId = Integer.valueOf(
                        String.valueOf(getBasicDataDao.getSensorTypeByName(overallData.get("type")).get("id")));
            } else {
                // 传感器默认类型为：1001——其他
                sensorTypeId = 1001;
            }
            // 把通用列和特定列筛选出来
            Predicate<HashMap<String, Object>> withoutKey = e -> !e.containsKey("showcorrelate");
            Predicate<HashMap<String, Object>> hasId = e -> Arrays
                    .asList(String.valueOf(e.get("showcorrelate")).split(",")).contains(String.valueOf(sensorTypeId));
            overallField = kryo.copy(configData.getTableData().get(realTableName).stream()
                    .filter(withoutKey.or(hasId)).collect(Collectors.toList()));
        } else {
            overallField = kryo.copy(configData.getTableData().get(realTableName));
        }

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
                } else {
                    eachFieldMap.put(value, overallData.get(columnNameValue));
                }
            } else {
                // 如果没有，存一个空字符
                eachFieldMap.put(value, "");
            }

            // 类型为武器 (DP=武器 ID)，真实DBID为损耗值
            if ("realweaponid".equalsIgnoreCase(columnNameValue)) {
                if ("武器 (DP=武器 ID)".equals(String.valueOf(overallData.get("type")))) {
                    // 武器类型战斗部,赋值并显示
                    eachFieldMap.put(value, overallData.get("damagepoints"));
                } else {
                    // 正常战斗部
                    eachFieldMap.put(value, "");
                }
            }
        }
        returnMap.put("tableData", overallField);

        return returnMap;
    }

    /**
     * @param tableName 表名
     * @param guid      实体guid编号
     * @param iconType  军标编号
     * @return 图片数据的map对象
     * @author 邓康欣
     * @date 20200928
     * @description 获取军标图片、实体图片，如果数据库中图片数据为空，则取“暂无图片”图片数据
     */
    private HashMap<String, Object> getImg(String tableName, String guid, String iconType, String userId) {
        ImageDO entityImg = null;
        ImageDO iconImg = null;
        if (StringUtils.isNotEmpty(tableName) && StringUtils.isNotEmpty(guid)) {
            entityImg = getBasicDataDao.getEntityImage1(GlobalFinalData.imageTableMap.get(tableName).toUpperCase(),
                    guid, userId);
        }
        if (StringUtils.isNotEmpty(iconType)) {
            iconImg = getBasicDataDao.getIconImageByIcontype1(iconType);
        }
        if (ObjectUtils.isEmpty(entityImg) || ObjectUtils.isEmpty(iconImg)) {
            byte[] img = null;
            try {
                Resource entityResource = new ClassPathResource("static/img/noimg.jpg");
                InputStream entityStream = entityResource.getStream();
                ByteArrayOutputStream entityOutput = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024 * 4];
                int n;
                while (-1 != (n = entityStream.read(buffer))) {
                    entityOutput.write(buffer, 0, n);
                }
                img = entityOutput.toByteArray();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (ObjectUtils.isEmpty(entityImg)) {
                entityImg = new ImageDO();
                // 如果数据库中无图片，则替换为“暂无图片”
                entityImg.setImage(img);
            }
            if (ObjectUtils.isEmpty(iconImg)) {
                iconImg = new ImageDO();
                iconImg.setImage(img);
            }
        }
        HashMap<String, Object> returnMap = new HashMap<>();
        returnMap.put("entityImg", Base64.encodeBase64String(entityImg.getImage()));
        returnMap.put("iconImg", Base64.encodeBase64String(iconImg.getImage()));
        return returnMap;
    }

    /**
     * @param overallFieldData 总体数据数据
     * @return 组装了下拉框数据后的总体数据
     * @author 邓康欣
     * @date 20200928
     * @description 把下拉框数据组装总体数据
     */
    private List<HashMap<String, Object>> combineEnumData(List<HashMap<String, Object>> overallFieldData,
            String userId) {
        for (HashMap<String, Object> eachFieldMap : overallFieldData) {
            String valueType = String.valueOf(eachFieldMap.get("valuetype"));
            if ("combotree".equalsIgnoreCase(valueType)) {
                // 下拉树的情况,从默认值中获取该类别对应的baseentitydir中的id值
                // 针对新增的情况，key为default_value
                String defaultTreeId = String.valueOf(eachFieldMap.get("default_value"));
                Map<String, Object> treeData = getBasicDataDao.getOneTreeDataById(Integer.valueOf(defaultTreeId));
                treeData.put("children", singleVolBasicData.getTreeMenuByNodeID(defaultTreeId, "INIT", "base"));
                eachFieldMap.put("data", new ArrayList() {
                    {
                        this.add(treeData);
                    }
                });
                // 把下拉树的label名称传给前台
                String treeName = getBasicDataDao
                        .getTreeNameById(Integer.parseInt(String.valueOf(eachFieldMap.get("value"))));
                eachFieldMap.put("treeName", treeName);
            } else if ("combobox".equalsIgnoreCase(valueType) || "combostr".equalsIgnoreCase(valueType)) {
                // 下拉框的情况
                // 枚举表表名
                String enumTableName = String.valueOf(eachFieldMap.get("enumtable"));
                String columnname = String.valueOf(eachFieldMap.get("columnname"));
                if (mobilecategory.equalsIgnoreCase(columnname)) {
                    eachFieldMap.put("data", GlobalFinalData.mobileCategoryList);
                } else if ("defaultmissionprofile".equalsIgnoreCase(columnname)) {
                    // 任务剖面的枚举数据需要特殊处理，相对于一般的枚举表多了guid列
                    eachFieldMap.put("data", getBasicDataDao.getMissionProfileEnumData());
                    HashMap<String, String> missionProfileData = getBasicDataDao
                            .getMissionProfileOverallData(String.valueOf(eachFieldMap.get(value)), userId);
                    if (ObjectUtils.isEmpty(missionProfileData)) {
                        // 当枚举数据被删除，数据置为空
                        eachFieldMap.put(value, "");
                        eachFieldMap.put("defaultmissionprofile", "");
                        eachFieldMap.put("defaultmissionprofileguid", "");
                    } else {
                        eachFieldMap.put(value, missionProfileData.get("description"));
                        eachFieldMap.put("defaultmissionprofile", missionProfileData.get("id"));
                        eachFieldMap.put("defaultmissionprofileguid", missionProfileData.get("guid"));
                    }
                } else if ("attackthrottlesetting".equalsIgnoreCase(columnname)
                        || "stationthrottlesetting".equalsIgnoreCase(columnname)
                        || "combatthrottlesetting".equalsIgnoreCase(columnname)) {
                    // 油门的下拉数据在数据库中是没有枚举表对应的，这里做特殊处理
                    eachFieldMap.put("data", GlobalFinalData.commonThrottleSelectData);
                } else if ("cruisethrottlesettingingress".equalsIgnoreCase(columnname)
                        || "cruisethrottlesettingegress".equalsIgnoreCase(columnname)) {
                    eachFieldMap.put("data", GlobalFinalData.sailThrottleSelectData);
                } else if ("operatorcountry".equalsIgnoreCase(columnname)) {
                    // 国家下拉框的数据有权重排序，特殊处理
                    List<Map<String, Object>> enumData = getBasicDataDao.getOperatorCountryEnumData();
                    eachFieldMap.put("data", enumData);
                } else if (beamtype.equalsIgnoreCase(columnname)) {
                    eachFieldMap.put("data", GlobalFinalData.beamtypeList);
                } else {
                    String relatedField = String.valueOf(eachFieldMap.get("relatedfield"));
                    String showField = String.valueOf(eachFieldMap.get("showfield"));
                    List<Map<String, Object>> enumData = null;
                    if ("datasensor".equals(enumTableName) || "dataweapon".equals(enumTableName)) {
                        enumData = getBasicDataDao.getEnumData1(enumTableName.toUpperCase(), relatedField.toUpperCase(),
                                showField.toUpperCase(), userId);
                    } else {
                        enumData = getBasicDataDao.getEnumData(enumTableName.toUpperCase(), relatedField.toUpperCase(),
                                showField.toUpperCase());
                    }
                    eachFieldMap.put("data", enumData);
                }
            } else if ("cascader".equalsIgnoreCase(valueType)) {
                // tacviewname 是这种特殊情况
                List<HashMap<String, Object>> enumData = getBasicDataDao.selectTacviewType();
                for (HashMap<String, Object> eachData : enumData) {
                    eachData.put("children",
                            getBasicDataDao.selectTacviewTreeDataByType(String.valueOf(eachData.get("value"))));
                }
                eachFieldMap.put("data", enumData);
            }
        }
        return overallFieldData;
    }

    /**
     * @param type        典型数据类型
     * @param currentPage 当前页
     * @param pageSize    每页记录数
     * @return 类型为HashMap<String,Object>的典型数据
     * @author 邓康欣
     * @date 20200921
     * @description 根据军标类型获取典型数据
     */
    @Override
    public HashMap<String, Object> getTypicalData(String type, Integer currentPage, Integer pageSize) {
        String lowerType = type.toLowerCase();
        HashMap<String, Object> returnMap = new HashMap<>();
        HashMap<String, Object> typicalData = new HashMap<>();

        typicalData.put(tableHead, GlobalFinalData.addComponentHead.get(lowerType));

        String realTableName = "";
        List<Map<String, Object>> tableData = new ArrayList<>();
        if (lowerType.equals("rcs")) {
            // 典型RCS
            tableData = getBasicDataDao.getRcsData((currentPage - 1) * pageSize, pageSize);
            realTableName = "enumrcs";
        } else if (lowerType.equals("speed")) {
            // 典型速度
            tableData = getBasicDataDao.getSpeedData((currentPage - 1) * pageSize, pageSize);
            realTableName = "enumspeed";
        } else if (lowerType.equals("height")) {
            // 典型高度
            tableData = getBasicDataDao.getHeightData((currentPage - 1) * pageSize, pageSize);
            realTableName = "enumheight";
        }
        typicalData.put("tableData", tableData);
        int num = getBasicDataDao.getCommonTableCount1(realTableName, null, null, null, null);

        returnMap.put("data", typicalData);
        returnMap.put("num", num);
        return returnMap;
    }

    /**
     * @param typeid 传感器类型编号
     * @return 总体数据列信息和组件信息
     * @author 邓康欣
     * @date 20200922
     * @description 根据传感器类别编号获取总体数据列和组件
     */
    @Override
    public HashMap<String, Object> getSensorAssociateDataByType(Integer typeid) {
        HashMap<String, Object> returnMap = new HashMap<>();
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if (isOpen == 1) {
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        // 不同的传感器类型typeid，前台展示的列不同.把通用列和特定列筛选出来
        Predicate<HashMap<String, Object>> withoutKey = e -> !e.containsKey("showcorrelate");
        Predicate<HashMap<String, Object>> hasId = e -> Arrays.asList(String.valueOf(e.get("showcorrelate")).split(","))
                .contains(String.valueOf(typeid));
        List<HashMap<String, Object>> overallField = kryo.copy(configData.getTableData().get(datasensor).stream()
                .filter(withoutKey.or(hasId)).collect(Collectors.toList()));
        for (HashMap<String, Object> eachDataMap : overallField) {
            // 把默认值放在value中
            eachDataMap.put(value, eachDataMap.get("default_value"));
        }
        // 下拉框数据的组装
        overallField = this.combineEnumData(overallField, userId);

        returnMap.put("tableData", overallField);

        // 组件数据的组装
        List<HashMap<String, Object>> componentData = new ArrayList<>();
        String sensorType = String.valueOf(getBasicDataDao.getSensorTypeNameById(typeid).get("description"))
                .toLowerCase();
        if (sensorType.indexOf("esm") != -1) {
            // 信号情报收集类型传感器——电子侦察
            HashMap<String, Object> configMap = kryo.copy(configData.getComponentData().get("esm").get(0));
            HashMap<String, Object> middleMap = new HashMap<>();
            middleMap.put("tableName", configMap.get("translate") + "数据");
            middleMap.put("tableType", configMap.get("tablename"));
            middleMap.put(tableHead, GlobalFinalData.componentTableHead.get(electronicreconnaissancerability));
            middleMap.put("tableData", new ArrayList<>());
            componentData.add(middleMap);
        } else if (sensorType.indexOf("雷达") != -1) {
            // 对空搜索类型传感器——探测性能、辐射特征
            List<HashMap<String, Object>> configMap = kryo.copy(configData.getComponentData().get("radar"));
            HashMap<String, Object> middleMap1 = new HashMap<>();
            middleMap1.put("tableName", configMap.get(0).get("translate") + "数据");
            middleMap1.put("tableType", configMap.get(0).get("tablename"));
            middleMap1.put(tableHead, GlobalFinalData.componentTableHead.get(detectability));
            middleMap1.put("tableData", new ArrayList<>());
            componentData.add(middleMap1);

            HashMap<String, Object> middleMap2 = new HashMap<>();
            middleMap2.put("tableName", configMap.get(1).get("translate") + "数据");
            middleMap2.put("tableType", configMap.get(1).get("tablename"));
            middleMap2.put(tableHead, GlobalFinalData.componentTableHead.get(radarradiateopmodefeature));
            middleMap2.put("tableData", new ArrayList<>());
            componentData.add(middleMap2);
        } else if (sensorType.indexOf("传感器组") != -1) {
            // 传感器组类型传感器——传感器
            HashMap<String, Object> configMap = kryo.copy(configData.getComponentData().get("sensorgroup").get(0));
            HashMap<String, Object> middleMap = new HashMap<>();
            middleMap.put("tableName", configMap.get("translate") + "数据");
            middleMap.put("tableType", configMap.get("tablename"));
            middleMap.put(tableHead, GlobalFinalData.componentTableHead.get(sensorgroups));
            middleMap.put("tableData", new ArrayList<>());
            componentData.add(middleMap);
        }

        returnMap.put("componentData", componentData);

        return returnMap;
    }

    /**
     * @param typeId 实体类型编号
     * @return tacview默认值
     * @author 邓康欣
     * @date 20201125
     * @description 6大实体类型修改，对应的tacview值变动
     */
    @Override
    public String getTacviewDefaultDataByType(String tableName, Integer typeId) {
        Map<String, Map<String, String>> allData = configData.getTacviewDefaultValue();
        if (allData.containsKey(tableName)) {
            Map<String, String> data = allData.get(tableName);
            if (data.containsKey(String.valueOf(typeId))) {
                return data.get(String.valueOf(typeId));
            } else {
                // 没有对应数据情况，返回空
                return null;
            }
        } else {
            // 没有对应数据情况，返回空
            return null;
        }
    }

    /**
     * 获取实体类型类别
     *
     * @param entityType
     * @return
     * @author Ly
     * @DATE 2020-12-17
     */
    @Override
    public HashMap<String, Object> getEntityCategoryType(String entityType) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("type", getBasicDataDao.getEntityType(entityType));
        map.put("category", getBasicDataDao.getEntityCategory(entityType));
        return map;
    }

    @Override
    public List<BaseEntitydirExt> findBaseEntityList(BaseentitydirDo baseentitydirDo) {
        return baseEntityDirDao.getEntityDir(baseentitydirDo);
    }

    /**
     * @param signatureData 信号特征原始数据
     * @author 邓康欣
     * @date 20210113
     * @description 根据不同类别，处理信号特征数据
     */
    private void dealSignatureData(List<HashMap<String, String>> signatureData) {
        signatureData.forEach(eachMap -> {
            String typeID = String.valueOf(eachMap.get("typeid"));
            Double front = Double.parseDouble(String.valueOf(eachMap.get("front")));
            Double side = Double.parseDouble(String.valueOf(eachMap.get("side")));
            Double rear = Double.parseDouble(String.valueOf(eachMap.get("rear")));
            if (typeID.startsWith("1") || typeID.startsWith("2")) {
                eachMap.put("front", front + "dB");
                eachMap.put("side", side + "dB");
                eachMap.put("rear", rear + "dB");
                if (eachMap.containsKey("top")) {
                    eachMap.put("top", String.valueOf(eachMap.get("top")) + "dB");
                }
            } else if (typeID.startsWith("3") || typeID.startsWith("4")) {
                eachMap.put("front", this.roundOff(front * 1.852) + "千米");
                eachMap.put("side", this.roundOff(side * 1.852) + "千米");
                eachMap.put("rear", this.roundOff(rear * 1.852) + "千米");
                if (eachMap.containsKey("top")) {
                    eachMap.put("top",
                            this.roundOff(Double.parseDouble(String.valueOf(eachMap.get("top"))) * 1.852) + "千米");
                }
            } else if (typeID.startsWith("5")) {
                eachMap.put("front", front + "dB平方米 " + this.roundOff(Math.pow(10, front / 10)) + "平方米");
                eachMap.put("side", side + "dB平方米 " + this.roundOff(Math.pow(10, side / 10)) + "平方米");
                eachMap.put("rear", rear + "dB平方米 " + this.roundOff(Math.pow(10, rear / 10)) + "平方米");
                if (eachMap.containsKey("top")) {
                    Double top = Double.parseDouble(String.valueOf(eachMap.get("top")));
                    eachMap.put("top", top + "dB平方米 " + this.roundOff(Math.pow(10, top / 10)) + "平方米");
                }
            }
        });
    }

    /**
     * @param value 原始double类型数据
     * @return 类型为String的四舍五入结果
     * @author 邓康欣
     * @date 20210113
     * @description 根据数据大小限定小数位数
     */
    private String roundOff(double value) {
        if (value < 1.0 & value >= 0.1) {
            return String.format("%.2f", value);
        } else if (value < 0.1 & value >= 0.01) {
            return String.format("%.3f", value);
        } else if (value < 0.01 & value >= 0.001) {
            return String.format("%.4f", value);
        } else if (value < 0.001 & value >= 0.0001) {
            return String.format("%.5f", value);
        } else if (value < 0.0001 & value >= 0.00001) {
            return String.format("%.6f", value);
        } else {
            return String.format("%.2f", value);
        }
    }

    /**
     * 获取六大实体总数
     * 
     * @author 徐佩
     * @date 2021/12/2 14:44
     * @param
     * @return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public Map<String, Object> getEntityCount() {
        Map<String, Object> map = new HashMap<>();
        map.put("aircraftCount", getBasicDataDao.queryAircraftCount());
        map.put("shipCount", getBasicDataDao.queryShipCount());
        map.put("submarineCount", getBasicDataDao.querySubmarineCount());
        map.put("facilityCount", getBasicDataDao.queryFacilityCount());
        map.put("satelliteCount", getBasicDataDao.querySatelliteCount());
        map.put("weaponCount", getBasicDataDao.queryWeaponCount());
        map.put("sensorCount", getBasicDataDao.querySensorCount());
        map.put("commCount", getBasicDataDao.queryCommCount());
        map.put("propulsionCount", getBasicDataDao.queryPropulsionCount());
        map.put("warheadCount", getBasicDataDao.queryWarheadCount());
        map.put("magazineCount", getBasicDataDao.queryMagazineCount());
        map.put("loadoutCount", getBasicDataDao.queryLoadoutCount());
        map.put("mountCount", getBasicDataDao.queryMountCount());
        map.put("missionprofileCount", getBasicDataDao.queryMissionprofileCount());
        return map;
    }

    /**
     * 查询武器剖面
     * 
     * @author 徐佩
     * @date 2022/4/15 11:35
     * @param
     * @return java.util.Map<java.lang.String,java.lang.Object>
     */
    @Override
    public Map<String, Object> getWeaponProfilesList(String requset) {
        HttpServletRequest request1 = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = jwtUtil.getUserFromToken(request1).getAccount();
        Map<String, Object> dataweaponprofileMap = new HashMap<>();
        String guid = "";
        try {
            Map<String, Object> map = JsonUtils.getObjectMapper().readValue(requset, Map.class);
            if (map.containsKey("guid")) {
                guid = map.get("guid").toString();
            }
            Integer currentPage = Integer.valueOf(map.get("startPage").toString());
            Integer pageSize = Integer.valueOf(map.get("pageNum").toString());
            map.put("currentPage", (currentPage - 1) * pageSize);
            map.put("pageSize", pageSize);
            map.put("userId", userId);
            map.put("guid", guid);
            // 武器剖面
            List<Map<String, Object>> dataweaponprofileList = dataweaponprofileDao.getWeaponProfilesTable(map);
            Integer number = dataweaponprofileDao.getWeaponProfilesCount(map);
            dataweaponprofileMap.put("dataweaponprofileList", dataweaponprofileList);
            dataweaponprofileMap.put("count", number);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return dataweaponprofileMap;
    }

    /**
     * 查询传感器种类
     * 
     * @author 徐佩
     * @date 2022/8/5 14:43
     * @param
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    @Override
    public List<Map<String, Object>> getSensorRoleList(SensorTypeRoleRelationDO sensorTypeRoleRelationDO) {
        return sensorTypeRoleRelationDao.selectByPrimaryKey(sensorTypeRoleRelationDO);
    }

    /**
     * 获取传感器类型列表
     *
     * @param sensorTypeName 传感器类型名称
     * @return 包含传感器类型数据的列表
     */
    @Override
    public List<Map<String, Object>> getSensorTypeInfoList(String sensorTypeName) {
        return getBasicDataDao.getSensorTypeList(sensorTypeName);
    }

    /**
     * 查询传感器种类
     * 
     * @author 徐佩
     * @date 2022/8/5 14:43
     * @param
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    @Override
    public List<Map<String, Object>> getSensorRoleInfoList(String sensorRoleName) {
        return getBasicDataDao.getSensorRoleList(sensorRoleName);
    }

    /**
     * 查询飞机种类
     * 
     * @author 徐佩
     * @date 2022/8/5 14:43
     * @param
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    @Override
    public List<Map<String, Object>> getAircraftTypeInfoList(String aircraftTypeName) {
        return null;
    }

    /**
     * 查询飞机分类
     * 
     * @author 徐佩
     * @date 2022/8/5 14:43
     * @param
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    @Override
    public List<Map<String, Object>> getAircraftCategoryInfoList(String aircraftCategoryName) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getShipTypeInfoList(String shipTypeName) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getShipCategoryInfoList(String shipCategoryName) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getSubmarineTypeInfoList(String submarineTypeName) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getSubmarineCategoryInfoList(String submarineCategoryName) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getSatelliteTypeInfoList(String satelliteTypeName) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getSatelliteCategoryInfoList(String satelliteCategoryName) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getFacilityTypeInfoList(String facilityTypeName) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getFacilityCategoryInfoList(String facilityCategoryName) {
        return null;
    }

    @Override
    public List<Object> getArmyIconImageByIconType(String IconType) {
        return getBasicDataDao.getArmyIconImageByIconType(IconType);
    }

    /**
     * 查询燃油信息
     * 
     * @author xupei
     * @date 2024/3/21 16:40
     * @param
     * @return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    @Override
    public Map<String, Object> getFuelList(String request) {
        HttpServletRequest request1 = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = jwtUtil.getUserFromToken(request1).getAccount();
        Map<String, Object> fuelMap = new HashMap<>();

        try {
            Map<String, Object> map = JsonUtils.getObjectMapper().readValue(request, Map.class);
            Integer currentPage = Integer.valueOf(map.get("startPage").toString());
            Integer pageSize = Integer.valueOf(map.get("pageNum").toString());
            String type = map.get("type").toString();
            String id = map.get("id").toString();
            int startNum = (currentPage - 1) * pageSize;

            List<Map<String, Object>> fuelList = datafuelMapper.selectByType(id, type, startNum, pageSize);
            int number = datafuelMapper.selectByTypeCount(id, type);
            fuelMap.put("fuelList", fuelList);
            fuelMap.put("count", number);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return fuelMap;
    }

    /**
     *
     * @author xupei
     * @date 2024/3/21 16:53
     * @param
     * @return int
     */
    @Override
    public boolean addFuelInfo(String request) {
        HttpServletRequest request1 = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = jwtUtil.getUserFromToken(request1).getAccount();
        Map<String, Object> fuelMap = new HashMap<>();

        try {
            Map<String, Object> map = JsonUtils.getObjectMapper().readValue(request, Map.class);
            String guid = UUID.randomUUID().toString();
            String type = map.get("type").toString();
            String capacity = map.get("capacity").toString();
            int number = datafuelMapper.insertFuel(guid, type, capacity);
            if (number > 0) {
                return true;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }
}