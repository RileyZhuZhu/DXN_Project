package com.hsfw.pmbasicdata.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.base.DataweaponprofileDao;
import com.hsfw.dbmodule.dao.base.DeleteBasicDataDao;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dao.base.linetable.propulsion.DatapropulsionperformanceMapper;
import com.hsfw.dbmodule.entity.base.linetable.propulsion.Datapropulsionperformance;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.DeleteBasicDataService;
import com.hsfw.pmbasicdata.utils.GlobalFinalData;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 邓康欣
 * @date 20200928
 * @description 针对基础数据的相关删除操作
 * */
@Service
public class DeleteBasicDataServiceImpl implements DeleteBasicDataService {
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
    String enumloadoutmissionprofile = "enumloadoutmissionprofile";

    @Autowired
    DeleteBasicDataDao deleteBasicDataDao;
    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    DatapropulsionperformanceMapper datapropulsionperformanceMapper;
    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    DataweaponprofileDao dataweaponprofileDao;

    private static ObjectMapper JSONMAPPER = new ObjectMapper();
    /**
     * @author 邓康欣
     * @date 20200921
     * @param type 典型数据类型
     * @param id 典型数据的唯一编号
     * @description 根据典型数据类型和编号删除典型数据
     * @return 是否删除成功
     */
    @Override
    public Boolean delTypicalData(String type, Integer id) throws Exception {
        String lowerType = type.toLowerCase();

        Object isExist = getBasicDataDao.typicalDataIsUsed(type, id);
        if (ObjectUtils.isEmpty(isExist)) {
            int affectRowNum = 0;
            if (lowerType.equals("rcs")) {
                // 典型RCS
                affectRowNum = deleteBasicDataDao.deleteRcsDataById(id);
            } else if (lowerType.equals("speed")) {
                // 典型速度
                affectRowNum = deleteBasicDataDao.deleteSpeedDataById(id);
            } else if (lowerType.equals("height")) {
                // 典型高度
                affectRowNum = deleteBasicDataDao.deleteHeightDataById(id);
            }
            if (affectRowNum > 0) {
                return true;
            }
        } else {
            // 不为空，则代表在扩展数据中被引用，不能删除
            throw new RuntimeException("该数据在武器或者探测设备的扩展数据被使用了，如需删除请先删除相关的扩展数据");
        }
        return false;
    }

    /**
     * @author 邓康欣
     * @date 20200817
     * @description 删除功能，根据表名和guid（卫星轨道还需要componentNumber）删除实体及关联数据
     * @param tableName 表名
     * @param guid 编号
     * @param componentNumber 卫星轨道编号
     * @return 删除操作成功与否
     */
    @Override
    public Boolean delEntityByGuid(String tableName, String guid, Integer componentNumber) throws Exception {
        //获取当前登录人id
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        if (datasatelliteorbits.equalsIgnoreCase(tableName)) {
            deleteBasicDataDao.deleteSatelliteorbitAssociatedDataByGuid(guid, componentNumber,userId);
        } else if (datasensor.equalsIgnoreCase(tableName)) {
            deleteBasicDataDao.deleteSensorAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
        } else if (datacomm.equalsIgnoreCase(tableName)) {
            deleteBasicDataDao.deleteCommAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
        } else if (datapropulsion.equalsIgnoreCase(tableName)) {
            deleteBasicDataDao.deletePropulsionAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
        } else if (datawarhead.equalsIgnoreCase(tableName)) {
            deleteBasicDataDao.deleteWarheadAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
        } else if (datamagazine.equalsIgnoreCase(tableName)) {
            List<HashMap<String, String>> tableData = getBasicDataDao.getWeaponComponentDataByGuid("DATAMAGAZINEWEAPONS", guid,userId);
            List<String> recordGuidList = new ArrayList<>();
            tableData.stream().forEach(each -> recordGuidList.add(each.get("recordguid")));
            deleteBasicDataDao.deleteWeaponRecordDataByGuid(recordGuidList,userId);

            deleteBasicDataDao.deleteMagazineAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
        } else if (dataloadout.equalsIgnoreCase(tableName)) {
            List<HashMap<String, String>> tableData = getBasicDataDao.getWeaponComponentDataByGuid("DATALOADOUTWEAPONS", guid,userId);
            List<String> recordGuidList = new ArrayList<>();
            tableData.stream().forEach(each -> recordGuidList.add(each.get("recordguid")));
            deleteBasicDataDao.deleteWeaponRecordDataByGuid(recordGuidList,userId);

            deleteBasicDataDao.deleteLoadoutAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
        } else if (datamount.equalsIgnoreCase(tableName)) {
            List<String> recordGuidList = new ArrayList<>();
            // 弹型弹量
            List<HashMap<String, String>> weaponTableData = getBasicDataDao.getWeaponComponentDataByGuid("DATAMOUNTWEAPONS", guid,userId);
            weaponTableData.stream().forEach(each -> recordGuidList.add(each.get("recordguid")));
            // 弹药库武器
            List<HashMap<String, String>> magazineTableData = getBasicDataDao.getWeaponComponentDataByGuid("DATAMOUNTMAGAZINEWEAPONS", guid,userId);
            magazineTableData.stream().forEach(each -> recordGuidList.add(each.get("recordguid")));
            deleteBasicDataDao.deleteWeaponRecordDataByGuid(recordGuidList,userId);

            deleteBasicDataDao.deleteMountAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
        } else if (enumloadoutmissionprofile.equalsIgnoreCase(tableName)) {
            int isUsed = getBasicDataDao.missionProfileIsUsed(guid);
            if (isUsed == 0) {
                // 任务剖面没有被使用，直接删除
                deleteBasicDataDao.deleteMissionProfileDataByGuid(new ArrayList(){{this.add(guid);}},userId);
            } else {
                // 被使用的情况，提示不让删除
                throw new RuntimeException("此任务剖面当前正在被使用，无法删除！");
            }
        }else {
            // 只有六大实体才有图片的操作，单独分出来
            if (dataaircraft.equalsIgnoreCase(tableName)) {
                deleteBasicDataDao.deleteAircraftAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
            } else if (dataship.equalsIgnoreCase(tableName)) {
                deleteBasicDataDao.deleteShipAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
            } else if (datasubmarine.equalsIgnoreCase(tableName)) {
                deleteBasicDataDao.deleteSubmarineAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
            } else if (datafacility.equalsIgnoreCase(tableName)) {
                deleteBasicDataDao.deleteFacilityAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
            } else if (datasatellite.equalsIgnoreCase(tableName)) {
                deleteBasicDataDao.deleteSatelliteAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
            } else if (dataweapon.equalsIgnoreCase(tableName)) {
                deleteBasicDataDao.deleteWeaponAssociatedDataByGuid(new ArrayList(){{this.add(guid);}},userId);
            }

            // 删除实体图片
            deleteBasicDataDao.deleteImgByGuid(GlobalFinalData.imageTableMap.get(tableName.toLowerCase()).toUpperCase(), guid,userId);
        }
        return true;
    }

    /**
     * 删除性能数据
     *@author 徐佩
     *@date 2021/6/10 15:40
     *@param
     *@return java.lang.Integer
    */
    @Override
    public Integer delPropulsionInfo(Datapropulsionperformance datapropulsionperformance) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        String guid = datapropulsionperformance.getGuid();
        String altitudeband = String.valueOf(datapropulsionperformance.getAltitudeband());
        String throttle = String.valueOf(datapropulsionperformance.getThrottle());
        return datapropulsionperformanceMapper.deletePropulsionInfo(guid,altitudeband,throttle,userId);
    }

    @Override
    public Boolean delWeaponProfilesInfo(String request) {
        try{
            Map<String,Object> map= JSONMAPPER.readValue(request,Map.class);
            Integer num = dataweaponprofileDao.deleteWeaponProfilesByGuid(map);
            if(num >= 0){
                return true;
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
