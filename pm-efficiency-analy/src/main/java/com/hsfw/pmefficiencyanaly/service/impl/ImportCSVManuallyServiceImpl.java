package com.hsfw.pmefficiencyanaly.service.impl;

import com.hsfw.dbmodule.dao.efficiencyAnaly.*;
import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperResult;
import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperimentExperDis;
import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemExperimentExperInfo;
import com.hsfw.dbmodule.entity.efficiencyAnaly.csvAnaly.*;
import com.hsfw.dbmodule.mongodb.TemplateDao;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmefficiencyanaly.service.ImportCSVManuallyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

@Service
public class ImportCSVManuallyServiceImpl implements ImportCSVManuallyService {
    private static ArrayList<String> listname = new ArrayList<>();

    @Autowired
    ExperResultAnalyDao experResultAnalyDao;
    @Autowired
    ExperimentInfoDao experimentInfoDao;
    @Autowired
    TemplateDao mongoTemplateDao;
    @Autowired
    SystemExperResultDao systemExperResultDao;
    @Autowired
    ExperimentDisDao experimentDisDao;
    @Autowired
    PlayTimeDao playTimeDao;
    @Autowired
    JWTUtil jwtUtil;
    private int rows = 5000;
    ExecutorService pool = Executors.newFixedThreadPool(5);
    final Semaphore s = new Semaphore(5, true);
    /**
     * 导入想定
     *@author 徐佩
     *@date 2022/5/30 10:17
     *@param
     *@return void
    */
    @Override
    public void importCSVManually(MultipartFile uploadFiles, String name,String experId) {
        //解压后文件目录
        File folder = new File(System.getProperty("user.dir").substring(0,2)+"/manually");
        if(!folder.exists() && !folder.isDirectory()){
            folder.mkdirs();
        }
        //压缩文件路径
        File folder1 = new File(System.getProperty("user.dir").substring(0,2)+"/FTPServerPath");
        if(!folder1.exists() && !folder1.isDirectory()){
            folder1.mkdirs();
        }
        File file = new File(folder1.getPath()+"/"+uploadFiles.getOriginalFilename());
        try {
            uploadFiles.transferTo(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
        //解压文件
        this.unzip(file.getPath(),folder.getPath()+"/");

        String fileName = uploadFiles.getOriginalFilename();
        int pos = fileName.lastIndexOf(".");
        if(pos > -1){
            fileName = fileName.substring(0,pos);
        }else{
            fileName = fileName;
        }
        this.readAllFile(folder.getPath()+ "/" +fileName, Integer.parseInt(experId),"");
    }

    /**
     * 递归csv文件
     *@author 徐佩
     *@date 2022/5/30 10:16
     *@param
     *@return void
    */
    private void readAllFile(String filepath,int experId,String runSeqNo){
        File file = new File(filepath);
        if(!file.isDirectory()){
            String fileName = file.getName();
            String fileFormat = "";
            if(fileName.lastIndexOf(".") != -1 && fileName.lastIndexOf(".") !=0){
                fileFormat = fileName.substring(fileName.lastIndexOf(".")+1);
            }
            if("csv".equals(fileFormat)){
                listname.add(file.getName());
                FileInputStream fis = null;
                try {
                    fis = new FileInputStream(file);
                    this.analysisCsv(fis,fileName,experId,runSeqNo);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
                this.downLoadFile(file, String.valueOf(experId),"1",runSeqNo);
                //写入数据库
            }else if("txt".equals(fileFormat)){
                listname.add(file.getName());
                FileInputStream fis = null;
                try {
                    fis = new FileInputStream(file);
                    this.analysisTxt(fis,fileName,experId,runSeqNo);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }else{
            String[] fileList = file.list();
            for (int i = 0; i < fileList.length; i++) {
                File readFile = new File(filepath);
                if(!readFile.isDirectory()){
                    listname.add(readFile.getName());
                }else if(readFile.isDirectory()){
                    readAllFile(filepath+"\\"+fileList[i],experId,readFile.getName());
                }
            }
        }
    }
    /**
     * 解析csv数据
     *@author 徐佩
     *@date 2023/1/6 11:13
     *@param
     *@return void
    */
    private  void analysisCsv(InputStream inputStream, String fileName,int experId,String runSeqNo){
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                try {
                    s.acquire();
                    String[] csvHeaderArr = new String[10];
                    String line = "";
                    if (fileName.contains("WeaponFired")) {
//                        experResultAnalyDao.deleteWeaponFiredByExperId(String.valueOf(experId), "1", runSeqNo);

                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = null;
                            int k = 0;
                            List<WeaponFired> weaponFireds = new ArrayList<>();
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                k++;
                                WeaponFired weaponFired = new WeaponFired();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "TimelineID") == j) {
                                        weaponFired.setTimelineID(stringArr[j]);//单元时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        weaponFired.setTime(stringArr[j]); //时刻
                                    } else if (indexArray(csvHeaderArr, "FiringUnitID") == j) {
                                        weaponFired.setFiringUnitID(stringArr[j]);//开火单元GUID
                                    } else if (indexArray(csvHeaderArr, "FiringUnitName") == j) {
                                        weaponFired.setFiringUnitName(stringArr[j]); //开火单元名称
                                    } else if (indexArray(csvHeaderArr, "FiringGroupID") == j) {
                                        weaponFired.setFiringGroupID(stringArr[j]); //开火单元所在编组GUID
                                    } else if (indexArray(csvHeaderArr, "FiringGroupName") == j) {
                                        weaponFired.setFiringGroupName(stringArr[j]);   //开火单元所在编组名称
                                    } else if (indexArray(csvHeaderArr, "FiringUnitClass") == j) {
                                        weaponFired.setFiringUnitClass(stringArr[j]);   //开火单元型号
                                    } else if (indexArray(csvHeaderArr, "FiringUnitSide") == j) {
                                        weaponFired.setFiringUnitSide(stringArr[j]);   //开火单元所在推演方
                                    } else if (indexArray(csvHeaderArr, "FiringUnitLongitude") == j) {
                                        weaponFired.setFiringUnitLongitude(stringArr[j]);   //开火单元经度
                                    } else if (indexArray(csvHeaderArr, "FiringUnitLatitude") == j) {
                                        weaponFired.setFiringUnitLatitude(stringArr[j]);   //开火单元纬度
                                    } else if (indexArray(csvHeaderArr, "FiringUnitCourse") == j) {
                                        weaponFired.setFiringUnitCourse(stringArr[j]);   //开火单元航向
                                    } else if (indexArray(csvHeaderArr, "FiringUnitSpeed_kts") == j) {
                                        weaponFired.setFiringUnitSpeed_kts(stringArr[j]);   //开火单元速度
                                    } else if (indexArray(csvHeaderArr, "FiringUnitAltitude_m") == j) {
                                        weaponFired.setFiringUnitAltitude_m(stringArr[j]);   //开火单元海拔高度
                                    } else if (indexArray(csvHeaderArr, "FiringUnitAGL_m") == j) {
                                        weaponFired.setFiringUnitAGL_m(stringArr[j]);   //开火单元地形高度
                                    } else if (indexArray(csvHeaderArr, "WeaponID") == j) {
                                        weaponFired.setWeaponID(stringArr[j]);   //武器GUID
                                    } else if (indexArray(csvHeaderArr, "WeaponClass") == j) {
                                        weaponFired.setWeaponClass(stringArr[j]);   //武器型号
                                    } else if (indexArray(csvHeaderArr, "WeaponType") == j) {
                                        weaponFired.setWeaponType(stringArr[j]);   //武器类型
                                    } else if (indexArray(csvHeaderArr, "WeaponValue") == j) {
                                        weaponFired.setWeaponValue(stringArr[j]);   //武器类型
                                    } else if (indexArray(csvHeaderArr, "TargetContactID") == j) {
                                        weaponFired.setTargetContactID(stringArr[j]);   //目标探测GUID
                                    } else if (indexArray(csvHeaderArr, "TargetContactLongitude") == j) {
                                        weaponFired.setTargetContactLongitude(stringArr[j]);   //目标探测经度
                                    } else if (indexArray(csvHeaderArr, "TargetContactLatitude") == j) {
                                        weaponFired.setTargetContactLatitude(stringArr[j]);   //目标探测纬度
                                    } else if (indexArray(csvHeaderArr, "TargetContactHeading") == j) {
                                        weaponFired.setTargetContactHeading(stringArr[j]);   //目标航向
                                    } else if (indexArray(csvHeaderArr, "TargetContactSpeed") == j) {
                                        weaponFired.setTargetContactSpeed(stringArr[j]);   //目标速度（节）
                                    } else if (indexArray(csvHeaderArr, "TargetContactAltitude") == j) {
                                        weaponFired.setTargetContactAltitude(stringArr[j]);   //目标高度（米）
                                    } else if (indexArray(csvHeaderArr, "TargetContactRangeHoriz_nm") == j) {
                                        weaponFired.setTargetContactRangeHoriz_nm(stringArr[j]);   //开火单元与目标的水平距离（海里）
                                    } else if (indexArray(csvHeaderArr, "TargetContactRangeSlant_nm") == j) {
                                        weaponFired.setTargetContactRangeSlant_nm(stringArr[j]);   //开火单元与目标的直线距离（海里）
                                    } else if (indexArray(csvHeaderArr, "TargetContactAndGroupLeaderRangeHoriz_nm") == j) {
                                        weaponFired.setTargetContactAndGroupLeaderRangeHoriz_nm(stringArr[j]);   //开火单元编组领队与目标的水平距离（海里）
                                    } else if (indexArray(csvHeaderArr, "TargetContactAndGroupLeaderRangeSlant_nm") == j) {
                                        weaponFired.setTargetContactAndGroupLeaderRangeSlant_nm(stringArr[j]);   //开火单元编组领队与目标的直线距离（海里）
                                    } else if (indexArray(csvHeaderArr, "TargetContactActualUnitID") == j) {
                                        weaponFired.setTargetContactActualUnitID(stringArr[j]);   //目标真实GUID
                                    } else if (indexArray(csvHeaderArr, "TargetContactActualUnitName") == j) {
                                        weaponFired.setTargetContactActualUnitName(stringArr[j]);   //目标真实名称
                                    } else if (indexArray(csvHeaderArr, "TargetContactActualUnitClass") == j) {
                                        weaponFired.setTargetContactActualUnitClass(stringArr[j]);   //目标真实型号
                                    } else if (indexArray(csvHeaderArr, "TargetContactActualUnitSide") == j) {
                                        weaponFired.setTargetContactActualUnitSide(stringArr[j]);   //目标真实推演方
                                    }
                                }
                                weaponFired.setExperId(String.valueOf(experId));
                                weaponFired.setPlanId("1");
                                weaponFired.setRunSeqNo(runSeqNo);
                                weaponFireds.add(weaponFired);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertWeaponFired(weaponFireds);
                                    k = 0;
                                    weaponFireds.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertWeaponFired(weaponFireds);
                                k = 0;
                                weaponFireds.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    } //3、位置信息文件
                    else if (fileName.contains("UnitPositions")) {
//                        experResultAnalyDao.deleteUnitPositionsByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = null;
                            int k = 0;
                            List<UnitPositions> unitPositions = new ArrayList<>();
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                k++;
                                UnitPositions unitPosition = new UnitPositions();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "TimelineID") == j) {
                                        unitPosition.setTimelineID(stringArr[j]);//单元时间线ID
                                    }else if (indexArray(csvHeaderArr, "Time") == j) {
                                        unitPosition.setTime(stringArr[j]); //时刻
                                    }else if (indexArray(csvHeaderArr, "UnitID") == j) {
                                        unitPosition.setUnitID(stringArr[j]); //单元ID
                                    }else if (indexArray(csvHeaderArr, "UnitName") == j) {
                                        unitPosition.setUnitName(stringArr[j]); //单元名称
                                    }else if (indexArray(csvHeaderArr, "UnitClass") == j) {
                                        unitPosition.setUnitClass(stringArr[j]); //单元型号
                                    }else if (indexArray(csvHeaderArr, "UnitSide") == j) {
                                        unitPosition.setUnitSide(stringArr[j]); //单元推演方
                                    }else if (indexArray(csvHeaderArr, "UnitLongitude") == j) {
                                        unitPosition.setUnitLongitude(stringArr[j]); //单元经度
                                    }else if (indexArray(csvHeaderArr, "UnitLatitude") == j) {
                                        unitPosition.setUnitLatitude(stringArr[j]);  //单元纬度
                                    }else if (indexArray(csvHeaderArr, "UnitCourse") == j) {
                                        unitPosition.setUnitCourse(stringArr[j]);  //单元航向
                                    }else if (indexArray(csvHeaderArr, "UnitSpeed_kms") == j) {
                                        unitPosition.setUnitSpeed_kms(stringArr[j]);  //单元速度（公里/小时）
                                    }else if (indexArray(csvHeaderArr, "UnitAltitude_m") == j) {
                                        unitPosition.setUnitAltitude_m(stringArr[j]);   //单元海拔高度（米）
                                    }else if (indexArray(csvHeaderArr, "UnitAttitude_Pitch") == j) {
                                        unitPosition.setUnitAttitude_Pitch(stringArr[j]);   //单元俯仰角
                                    }else if (indexArray(csvHeaderArr, "UnitAttitude_Roll") == j) {
                                        unitPosition.setUnitAttitude_Roll(stringArr[j]);   //单元滚动角
                                    }else if (indexArray(csvHeaderArr, "UnitType") == j) {
                                        unitPosition.setUnitType(stringArr[j]);    //单元类型
                                    }else if (indexArray(csvHeaderArr, "OperationalMission") == j) {
                                        unitPosition.setOperationalMission(stringArr[j]); //单元任务
                                    }else if (indexArray(csvHeaderArr, "NextNavigatorLatitude") == j) {
                                        unitPosition.setNextNavigatorLatitude(stringArr[j]);   //单元速度（公里/小时）
                                    }else if (indexArray(csvHeaderArr, "NextNavigatorLongitude") == j) {
                                        unitPosition.setNextNavigatorLongitude(stringArr[j]);  //下一导航点经度
                                    }else if (indexArray(csvHeaderArr, "DamageValue") == j) {
                                        unitPosition.setDamageValue(stringArr[j]);   //毁伤百分比
                                    }else if (indexArray(csvHeaderArr, "DamageControlInformation") == j) {
                                        unitPosition.setDamageControlInformation(stringArr[j]);  //毁伤控制信息
                                    }else if (indexArray(csvHeaderArr, "SID") == j) {
                                        unitPosition.setSID(stringArr[j]);   //卫星轨道数据
                                    }else if (indexArray(csvHeaderArr, "UnitDBGUID") == j) {
                                        unitPosition.setUnitDBGUID(stringArr[j]);  //单元DBGUID
                                    }else if (indexArray(csvHeaderArr, "UnitState") == j) {
                                        unitPosition.setUnitState(stringArr[j]);  //单元状态
                                    }else if (indexArray(csvHeaderArr, "MissionID") == j) {
                                        unitPosition.setMissionID(stringArr[j]); //任务GUID
                                    }else if (indexArray(csvHeaderArr, "Escort") == j) {
                                        unitPosition.setEscort(stringArr[j]);   //是否护航
                                    }else if (indexArray(csvHeaderArr, "PrimaryTargetID") == j) {
                                        unitPosition.setPrimaryTargetID(stringArr[j]);  //主要目标GUID
                                    }else if (indexArray(csvHeaderArr, "ValidTargetingContactIDs") == j) {
                                        unitPosition.setValidTargetingContactIDs(stringArr[j]);  //可攻击目标GUID
                                    }
                                }
                                unitPosition.setExperId(String.valueOf(experId));
                                unitPosition.setPlanId("1");
                                unitPosition.setRunSeqNo(runSeqNo);
                                unitPositions.add(unitPosition);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertUnitPositions(unitPositions);
                                    k = 0;
                                    unitPositions.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertUnitPositions(unitPositions);
                                k = 0;
                                unitPositions.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //4、射击循环的文件
                    else if (fileName.contains("EngagementCycle")) {
//                        experResultAnalyDao.deleteEngagementCycleByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = null;
                            int k = 0;
                            List<EngagementCycle> engagementCycleList = new ArrayList<>();
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                EngagementCycle engagementCycle = new EngagementCycle();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        engagementCycle.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        engagementCycle.setTime(stringArr[j]);//时刻
                                    } else if (indexArray(csvHeaderArr, "UnitID") == j) {
                                        engagementCycle.setUnitID(stringArr[j]); //单元ID
                                    } else if (indexArray(csvHeaderArr, "UnitSide") == j) {
                                        engagementCycle.setUnitSide(stringArr[j]); //单元推演方
                                    } else if (indexArray(csvHeaderArr, "CycleAction") == j) {
                                        engagementCycle.setCycleAction(stringArr[j]);//循环动作
                                    } else if (indexArray(csvHeaderArr, "ContactID") == j) {
                                        engagementCycle.setContactID(stringArr[j]);//被探测目标ID
                                    } else if (indexArray(csvHeaderArr, "ContactName") == j) {
                                        engagementCycle.setContactName(stringArr[j]);//被探测目标名称
                                    } else if (indexArray(csvHeaderArr, "ContactLongitude") == j) {
                                        engagementCycle.setContactLongitude(stringArr[j]);//被探测目标经度
                                    } else if (indexArray(csvHeaderArr, "ContactLatitude") == j) {
                                        engagementCycle.setContactLatitude(stringArr[j]);//被探测目标纬度
                                    } else if (indexArray(csvHeaderArr, "ContactRangeHoriz_km") == j) {
                                        engagementCycle.setContactRangeHoriz_km(stringArr[j]);//被探测目标与探测单元之间的水平距离（公里）
                                    } else if (indexArray(csvHeaderArr, "ContactRangeSlant_km") == j) {
                                        engagementCycle.setContactRangeSlant_km(stringArr[j]);//被探测目标与探测单元之间的直线距离（公里）
                                    } else if (indexArray(csvHeaderArr, "ContactActualUnitID") == j) {
                                        engagementCycle.setContactActualUnitID(stringArr[j]);//被探测单元真实GUID
                                    } else if (indexArray(csvHeaderArr, "ContactActualUnitName") == j) {
                                        engagementCycle.setContactActualUnitName(stringArr[j]);//被探测单元真实名称
                                    } else if (indexArray(csvHeaderArr, "ContactActualUnitClass") == j) {
                                        engagementCycle.setContactActualUnitClass(stringArr[j]);//被探测单元真实型号
                                    } else if (indexArray(csvHeaderArr, "ContactActualUnitSide") == j) {
                                        engagementCycle.setContactActualUnitSide(stringArr[j]); //被探测单元真实推演方
                                    } else if (indexArray(csvHeaderArr, "MiscInfo") == j) {
                                        engagementCycle.setMiscInfo(stringArr[j]);//其他信息
                                    }
                                }
                                engagementCycle.setExperId(String.valueOf(experId));
                                engagementCycle.setPlanId("1");
                                engagementCycle.setRunSeqNo(runSeqNo);
                                engagementCycleList.add(engagementCycle);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertEngagementCycle(engagementCycleList);
                                    k = 0;
                                    engagementCycleList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertEngagementCycle(engagementCycleList);
                                k = 0;
                                engagementCycleList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //5、燃油信息文件
                    else if (fileName.contains("FuelConsumed")) {
//                        experResultAnalyDao.deleteFuelConsumedByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String[] stringArr = new String[10];
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");

                            List<FuelConsumed> fuelConsumedList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                FuelConsumed fuelConsumed = new FuelConsumed();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        fuelConsumed.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        fuelConsumed.setTime(stringArr[j]);//时刻
                                    } else if (indexArray(csvHeaderArr, "UnitID") == j) {
                                        fuelConsumed.setUnitID(stringArr[j]);//时刻
                                    }else if (indexArray(csvHeaderArr, "UnitName") == j) {
                                        fuelConsumed.setUnitName(stringArr[j]);//单元名称
                                    }else if (indexArray(csvHeaderArr, "UnitClass") == j) {
                                        fuelConsumed.setUnitClass(stringArr[j]);//单元型号
                                    }else if (indexArray(csvHeaderArr, "UnitSide") == j) {
                                        fuelConsumed.setUnitSide(stringArr[j]);//单元所在推演方
                                    }else if (indexArray(csvHeaderArr, "FuelQuantity") == j) {
                                        fuelConsumed.setFuelQuantity(stringArr[j]);//燃油总量
                                    }else if (indexArray(csvHeaderArr, "FuelType") == j) {
                                        fuelConsumed.setFuelType(stringArr[j]);//燃油类型
                                    }else if (indexArray(csvHeaderArr, "MiscInfo") == j) {
                                        fuelConsumed.setMiscInfo(stringArr[j]);//其他信息
                                    }else if (indexArray(csvHeaderArr, "RemainFuel") == j) {
                                        fuelConsumed.setRemainFuel(stringArr[j]);//其他信息
                                    }
                                }
                                fuelConsumed.setExperId(String.valueOf(experId));
                                fuelConsumed.setPlanId("1");
                                fuelConsumed.setRunSeqNo(runSeqNo);
                                fuelConsumedList.add(fuelConsumed);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertFuelConsumed(fuelConsumedList);
                                    k = 0;
                                    fuelConsumedList.clear();
                                }

                            }
                            if (k > 0) {
                                experResultAnalyDao.insertFuelConsumed(fuelConsumedList);
                                k = 0;
                                fuelConsumedList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //6、传感器探测尝试文件
                    else if (fileName.contains("SensorDetectionAttempt")) {
//                        experResultAnalyDao.deleteSensorDetectionAttemptByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = null;
                            int k = 0;
                            List<SensorDetectionAttempt> sensorDetectionAttempts = new ArrayList<>();
                            while ((line = reader.readLine()) != null) {
                                //修改探测名称里包含逗号，不做分割
                                stringArr = line.trim().split(",(?=([^\\\"]*\\\"[^\\\"]*\\\")*[^\\\"]*$)", -1);
                                SensorDetectionAttempt sensorDetectionAttempt = new SensorDetectionAttempt();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        sensorDetectionAttempt.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        sensorDetectionAttempt.setTime(stringArr[j]);//时刻
                                    }else if (indexArray(csvHeaderArr, "SensorID") == j) {
                                        sensorDetectionAttempt.setSensorID(stringArr[j]);//传感器GUID
                                    }else if (indexArray(csvHeaderArr, "SensorName") == j) {
                                        sensorDetectionAttempt.setSensorName(stringArr[j]);//传感器名称
                                    }else if (indexArray(csvHeaderArr, "SensorParentID") == j) {
                                        sensorDetectionAttempt.setSensorParentID(stringArr[j]);//传感器平台GUID
                                    }else if (indexArray(csvHeaderArr, "SensorParentName") == j) {
                                        sensorDetectionAttempt.setSensorParentName(stringArr[j]);//传感器平台名称
                                    }else if (indexArray(csvHeaderArr, "GroupID") == j) {
                                        sensorDetectionAttempt.setGroupID(stringArr[j]);//编组GUID
                                    }else if (indexArray(csvHeaderArr, "GroupName") == j) {
                                        sensorDetectionAttempt.setGroupName(stringArr[j]);//编组名称
                                    }else if (indexArray(csvHeaderArr, "SensorParentLongitude") == j) {
                                        sensorDetectionAttempt.setSensorParentLongitude(stringArr[j]);//传感器平台经度
                                    }else if (indexArray(csvHeaderArr, "SensorParentLatitude") == j) {
                                        sensorDetectionAttempt.setSensorParentLatitude(stringArr[j]);//传感器平台纬度
                                    }else if (indexArray(csvHeaderArr, "SensorParentAltitude_ASL") == j) {
                                        sensorDetectionAttempt.setSensorParentAltitude_ASL(stringArr[j]);//传感器平台海拔高度（米）
                                    }else if (indexArray(csvHeaderArr, "SensorParentAltitude_AGL") == j) {
                                        sensorDetectionAttempt.setSensorParentAltitude_AGL(stringArr[j]);//传感器平台地形高度（米）
                                    }else if (indexArray(csvHeaderArr, "SensorParentSide") == j) {
                                        sensorDetectionAttempt.setSensorParentSide(stringArr[j]);//传感器平台推演方
                                    }else if (indexArray(csvHeaderArr, "DetectionMode") == j) {
                                        sensorDetectionAttempt.setDetectionMode(stringArr[j]);//传感器工作模式
                                    }else if (indexArray(csvHeaderArr, "TargetID") == j) {
                                        sensorDetectionAttempt.setTargetID(stringArr[j]);//目标GUID
                                    }else if (indexArray(csvHeaderArr, "TargetName") == j) {
                                        sensorDetectionAttempt.setTargetName(stringArr[j]);//目标名称
                                    }else if (indexArray(csvHeaderArr, "TargetDBGUID") == j) {
                                        sensorDetectionAttempt.setTargetDBGUID(stringArr[j]);//目标数据库GUID
                                    }else if (indexArray(csvHeaderArr, "TargetSide") == j) {
                                        sensorDetectionAttempt.setTargetSide(stringArr[j]);//目标推演方
                                    }else if (indexArray(csvHeaderArr, "TargetLongitude") == j) {
                                        sensorDetectionAttempt.setTargetLongitude(stringArr[j]);//目标经度
                                    }else if (indexArray(csvHeaderArr, "TargetLatitude") == j) {
                                        sensorDetectionAttempt.setTargetLatitude(stringArr[j]);//目标纬度
                                    }else if (indexArray(csvHeaderArr, "TargetAltitude_ASL_m") == j) {
                                        sensorDetectionAttempt.setTargetAltitude_ASL_m(stringArr[j]);//目标海拔高度（米）
                                    }else if (indexArray(csvHeaderArr, "TargetAltitude_AGL_m") == j) {
                                        sensorDetectionAttempt.setTargetAltitude_AGL_m(stringArr[j]);//目标速度（公里/小时）
                                    }else if (indexArray(csvHeaderArr, "TargetSpeed_kms") == j) {
                                        sensorDetectionAttempt.setTargetSpeed_kms(stringArr[j]);//目标速度（公里/小时）
                                    }else if (indexArray(csvHeaderArr, "TargetHeading") == j) {
                                        sensorDetectionAttempt.setTargetHeading(stringArr[j]);//目标航向
                                    }else if (indexArray(csvHeaderArr, "TargetRangeHoriz_km") == j) {
                                        sensorDetectionAttempt.setTargetRangeHoriz_km(stringArr[j]);//目标与探测单元之间的水平距离（公里）
                                    }else if (indexArray(csvHeaderArr, "TargetRangeSlant_km") == j) {
                                        sensorDetectionAttempt.setTargetRangeSlant_km(stringArr[j]);//目标与探测单元之间的直线距离（公里）
                                    }else if (indexArray(csvHeaderArr, "TargetAndGroupLeaderRangeHoriz_km") == j) {
                                        sensorDetectionAttempt.setTargetAndGroupLeaderRangeHoriz_km(stringArr[j]);//目标与探测单元所在编组领队之间的水平距离（公里）
                                    }else if (indexArray(csvHeaderArr, "TargetAndGroupLeaderRangeSlant_km") == j) {
                                        sensorDetectionAttempt.setTargetAndGroupLeaderRangeSlant_km(stringArr[j]);//目标与探测单元所在编组领队之间的直线距离（公里）
                                    }else if (indexArray(csvHeaderArr, "TargetDamagePts") == j) {
                                        sensorDetectionAttempt.setTargetDamagePts(stringArr[j]);//目标毁伤比
                                    }else if (indexArray(csvHeaderArr, "TargetBattleDamageAssessment") == j) {
                                        sensorDetectionAttempt.setTargetBattleDamageAssessment(stringArr[j]);//目标战场毁伤评估
                                    }else if (indexArray(csvHeaderArr, "DetectionResult") == j) {
                                        sensorDetectionAttempt.setDetectionResult(stringArr[j]);//探测结果
                                    }else if (indexArray(csvHeaderArr, "DetectionAOU") == j) {
                                        sensorDetectionAttempt.setDetectionAOU(stringArr[j]);//目标确定区域
                                    }else if (indexArray(csvHeaderArr, "SensorType") == j) {
                                        sensorDetectionAttempt.setSensorType(stringArr[j]);//传感器类型
                                    }else if (indexArray(csvHeaderArr, "DLevel") == j) {
                                        sensorDetectionAttempt.setDLevel(stringArr[j]);//被探测等级
                                    }else if (indexArray(csvHeaderArr, "DTargetLongitude") == j) {
                                        sensorDetectionAttempt.setDTargetLongitude(stringArr[j]);//目标实际经度
                                    }else if (indexArray(csvHeaderArr, "DTargetLatitude") == j) {
                                        sensorDetectionAttempt.setDTargetLatitude(stringArr[j]);//目标实际纬度
                                    }else if (indexArray(csvHeaderArr, "DTargetAltitude_ASL_m") == j) {
                                        sensorDetectionAttempt.setDTargetAltitude_ASL_m(stringArr[j]);//目标实际海拔高度
                                    }else if (indexArray(csvHeaderArr, "DTargetAltitude_AGL_m") == j) {
                                        sensorDetectionAttempt.setDTargetAltitude_AGL_m(stringArr[j]);//目标实际离地高度
                                    }else if (indexArray(csvHeaderArr, "DTargetSpeed_kmh") == j) {
                                        sensorDetectionAttempt.setDTargetSpeed_kmh(stringArr[j]);//目标实际速度
                                    }else if (indexArray(csvHeaderArr, "DTargetHeading") == j) {
                                        sensorDetectionAttempt.setDTargetHeading(stringArr[j]);//目标实际朝向
                                    }else if (indexArray(csvHeaderArr, "DTargetRangeHoriz_km") == j) {
                                        sensorDetectionAttempt.setDTargetRangeHoriz_km(stringArr[j]);//目标实际水平距离
                                    }else if (indexArray(csvHeaderArr, "DTargetRangeSlant_km") == j) {
                                        sensorDetectionAttempt.setDTargetRangeSlant_km(stringArr[j]);//目标实际直线距离
                                    }else if (indexArray(csvHeaderArr, "TargetTotalJourney_nm") == j) {
                                        sensorDetectionAttempt.setTargetTotalJourney_nm(stringArr[j]);//目标累计运动路程
                                    }else if (indexArray(csvHeaderArr, "ScanInterval") == j) {
                                        sensorDetectionAttempt.setScanInterval(stringArr[j]);//目标累计运动路程
                                    }else if (indexArray(csvHeaderArr, "IdentificationStatus") == j) {
                                        sensorDetectionAttempt.setIdentificationStatus(stringArr[j]);//目标累计运动路程
                                    }else if (indexArray(csvHeaderArr, "SensorTypeValue") == j) {
                                        sensorDetectionAttempt.setSensorTypeValue(stringArr[j]);//
                                    }
                                }
                                sensorDetectionAttempt.setExperId(String.valueOf(experId));
                                sensorDetectionAttempt.setPlanId("1");
                                sensorDetectionAttempt.setRunSeqNo(runSeqNo);
                                sensorDetectionAttempts.add(sensorDetectionAttempt);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertSensorDetectionAttempt(sensorDetectionAttempts);
                                    k = 0;
                                    sensorDetectionAttempts.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertSensorDetectionAttempt(sensorDetectionAttempts);
                                k = 0;
                                sensorDetectionAttempts.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //7、武器交战
                    else if (fileName.contains("WeaponEndgame")) {
//                        experResultAnalyDao.deleteWeaponEndgameByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = null;
                            int k = 0;
                            List<WeaponEndgame> weaponEndgameList = new ArrayList<>();
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                WeaponEndgame weaponEndgame = new WeaponEndgame();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        weaponEndgame.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        weaponEndgame.setTime(stringArr[j]);//时刻
                                    }else if (indexArray(csvHeaderArr, "WeaponID") == j) {
                                        weaponEndgame.setWeaponID(stringArr[j]);//武器GUID
                                    }else if (indexArray(csvHeaderArr, "WeaponName") == j) {
                                        weaponEndgame.setWeaponName(stringArr[j]);//武器名称
                                    }else if (indexArray(csvHeaderArr, "WeaponSide") == j) {
                                        weaponEndgame.setWeaponSide(stringArr[j]);//武器推演方
                                    }else if (indexArray(csvHeaderArr, "ParentFiringUnitID") == j) {
                                        weaponEndgame.setParentFiringUnitID(stringArr[j]);//武器开火单元GUID
                                    }else if (indexArray(csvHeaderArr, "ParentFiringUnitName") == j) {
                                        weaponEndgame.setParentFiringUnitName(stringArr[j]);//武器开火单元名称
                                    }else if (indexArray(csvHeaderArr, "TargetID") == j) {
                                        weaponEndgame.setTargetID(stringArr[j]);//目标GUID
                                    }else if (indexArray(csvHeaderArr, "TargetName") == j) {
                                        weaponEndgame.setTargetName(stringArr[j]);//目标名称
                                    }else if (indexArray(csvHeaderArr, "TargetSide") == j) {
                                        weaponEndgame.setTargetSide(stringArr[j]);//目标推演方
                                    }else if (indexArray(csvHeaderArr, "TargetLongitude") == j) {
                                        weaponEndgame.setTargetLongitude(stringArr[j]);//目标经度
                                    }else if (indexArray(csvHeaderArr, "TargetLatitude") == j) {
                                        weaponEndgame.setTargetLatitude(stringArr[j]);//目标纬度
                                    }else if (indexArray(csvHeaderArr, "TargetAltitude_ASL_m") == j) {
                                        weaponEndgame.setTargetAltitude_ASL_m(stringArr[j]);//目标海拔高度（米）
                                    }else if (indexArray(csvHeaderArr, "TargetAltitude_AGL_m") == j) {
                                        weaponEndgame.setTargetAltitude_AGL_m(stringArr[j]);//目标地形高度（米）
                                    }else if (indexArray(csvHeaderArr, "TargetDamagePts") == j) {
                                        weaponEndgame.setTargetDamagePts(stringArr[j]);//目标毁伤百分比
                                    }else if (indexArray(csvHeaderArr, "DistanceFromFiringUnit_Horiz") == j) {
                                        weaponEndgame.setDistanceFromFiringUnit_Horiz(stringArr[j]);//目标与开火单元之间的水平距离
                                    }else if (indexArray(csvHeaderArr, "Result") == j) {
                                        weaponEndgame.setResult(stringArr[j]);//目标与开火单元之间的水平距离
                                    }else if (indexArray(csvHeaderArr, "EndgameMessage") == j) {
                                        weaponEndgame.setEndgameMessage(stringArr[j]);//目标与开火单元之间的水平距离
                                    }
                                }
                                weaponEndgame.setExperId(String.valueOf(experId));
                                weaponEndgame.setPlanId("1");
                                weaponEndgame.setRunSeqNo(runSeqNo);
                                weaponEndgameList.add(weaponEndgame);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertWeaponEndgame(weaponEndgameList);
                                    k = 0;
                                    weaponEndgameList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertWeaponEndgame(weaponEndgameList);
                                k = 0;
                                weaponEndgameList.clear();
                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //8、电子侦察报告和记录文件
                    else if (fileName.contains("ContactDetectionRecordsAndSenseReport")) {
//                        experResultAnalyDao.deleteContactDetectionRecordsAndSenseReportByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = null;
                            List<ContactDetectionRecordsAndSenseReport> contactDetectionRecordsAndSenseReportList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                ContactDetectionRecordsAndSenseReport contactDetectionRecordsAndSenseReport = new ContactDetectionRecordsAndSenseReport();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        contactDetectionRecordsAndSenseReport.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        contactDetectionRecordsAndSenseReport.setTime(stringArr[j]);//时刻
                                    }else if (indexArray(csvHeaderArr, "ContactGuid") == j) {
                                        contactDetectionRecordsAndSenseReport.setContactGuid(stringArr[j]);//传感器GUID
                                    }else if (indexArray(csvHeaderArr, "ContactOriginalDetectorSide") == j) {
                                        contactDetectionRecordsAndSenseReport.setContactOriginalDetectorSide(stringArr[j]);//传感器所在推演方
                                    }else if (indexArray(csvHeaderArr, "ElectromagnetismEradiateTitle") == j) {
                                        contactDetectionRecordsAndSenseReport.setElectromagnetismEradiateTitle(stringArr[j]);//电磁辐射探测结果
                                    }else if (indexArray(csvHeaderArr, "ElectromagnetismEradiate") == j) {
                                        contactDetectionRecordsAndSenseReport.setElectromagnetismEradiate(stringArr[j]);//电磁辐射
                                    }else if (indexArray(csvHeaderArr, "MatchingTitle") == j) {
                                        contactDetectionRecordsAndSenseReport.setMatchingTitle(stringArr[j]);//匹配结果
                                    }else if (indexArray(csvHeaderArr, "MatchingDBIDList") == j) {
                                        contactDetectionRecordsAndSenseReport.setMatchingDBIDList(stringArr[j]);//匹配数据库ID
                                    }else if (indexArray(csvHeaderArr, "RadiantPoint") == j) {
                                        contactDetectionRecordsAndSenseReport.setRadiantPoint(stringArr[j]);//辐射点
                                    }else if (indexArray(csvHeaderArr, "DetectionRecord") == j) {
                                        contactDetectionRecordsAndSenseReport.setDetectionRecord(stringArr[j]);//探测记录
                                    }
                                }
                                contactDetectionRecordsAndSenseReport.setExperId(String.valueOf(experId));
                                contactDetectionRecordsAndSenseReport.setPlanId("1");
                                contactDetectionRecordsAndSenseReport.setRunSeqNo(runSeqNo);
                                k++;
                                contactDetectionRecordsAndSenseReportList.add(contactDetectionRecordsAndSenseReport);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertContactDetectionRecordsAndSenseReport(contactDetectionRecordsAndSenseReportList);
                                    k = 0;
                                    contactDetectionRecordsAndSenseReportList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertContactDetectionRecordsAndSenseReport(contactDetectionRecordsAndSenseReportList);
                                k = 0;
                                contactDetectionRecordsAndSenseReportList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //9、探测位置信息
                    else if (fileName.contains("ContactPositions")) {
//                        experResultAnalyDao.deleteContactPositionsByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = null;
                            List<ContactPositions> contactPositionsList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                ContactPositions contactPositions = new ContactPositions();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        contactPositions.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        contactPositions.setTime(stringArr[j]);//时刻
                                    } else if (indexArray(csvHeaderArr, "ContactName") == j) {
                                        contactPositions.setContactName(stringArr[j]);//被探测到的单元名称
                                    }else if (indexArray(csvHeaderArr, "ContactGuid") == j) {
                                        contactPositions.setContactGuid(stringArr[j]);//被探测的单元的GUID
                                    }else if (indexArray(csvHeaderArr, "ContactAltitude_AGL") == j) {
                                        contactPositions.setContactAltitude_AGL(stringArr[j]);//被探测的单元地形高度
                                    }else if (indexArray(csvHeaderArr, "ContactAltitude_ASL") == j) {
                                        contactPositions.setContactAltitude_ASL(stringArr[j]);//被探测的单元海拔高度
                                    }else if (indexArray(csvHeaderArr, "ContactSide") == j) {
                                        contactPositions.setContactSide(stringArr[j]);//被探测的单元的推演方
                                    }else if (indexArray(csvHeaderArr, "ContactClass") == j) {
                                        contactPositions.setContactClass(stringArr[j]);//被探测的单元的型号
                                    }else if (indexArray(csvHeaderArr, "ContactLatitude") == j) {
                                        contactPositions.setContactLatitude(stringArr[j]);//被探测的单元的经度
                                    }else if (indexArray(csvHeaderArr, "ContactLongitude") == j) {
                                        contactPositions.setContactLongitude(stringArr[j]);//被探测的单元的纬度
                                    }else if (indexArray(csvHeaderArr, "ContactCurrentHeading") == j) {
                                        contactPositions.setContactCurrentHeading(stringArr[j]);//被探测的单元的朝向
                                    }else if (indexArray(csvHeaderArr, "ContactCurrentSpeed") == j) {
                                        contactPositions.setContactCurrentSpeed(stringArr[j]);//被探测的单元的速度
                                    }else if (indexArray(csvHeaderArr, "ContactCurrentAltitude_ASL") == j) {
                                        contactPositions.setContactCurrentAltitude_ASL(stringArr[j]);//被探测的单元当前海拔高度
                                    }else if (indexArray(csvHeaderArr, "ContactPitch") == j) {
                                        contactPositions.setContactPitch(stringArr[j]);//被探测的单元的俯仰角
                                    }else if (indexArray(csvHeaderArr, "ContactRoll") == j) {
                                        contactPositions.setContactRoll(stringArr[j]);//被探测的单元的滚动角
                                    }else if (indexArray(csvHeaderArr, "ContactIsOnLand") == j) {
                                        contactPositions.setContactIsOnLand(stringArr[j]);//被探测的单元是否在陆地上
                                    }else if (indexArray(csvHeaderArr, "ContactType") == j) {
                                        contactPositions.setContactType(stringArr[j]);//被探测的单元的类型
                                    }else if (indexArray(csvHeaderArr, "ContactSideIsKnown") == j) {
                                        contactPositions.setContactSideIsKnown(stringArr[j]);//目标属方是否已知
                                    }else if (indexArray(csvHeaderArr, "ContactIdentificationStatus") == j) {
                                        contactPositions.setContactIdentificationStatus(stringArr[j]);//目标认证状态
                                    }else if (indexArray(csvHeaderArr, "ContactActualUnit") == j) {
                                        contactPositions.setContactActualUnit(stringArr[j]);//实际的探测单元
                                    }else if (indexArray(csvHeaderArr, "ContactOriginalDetectorSide") == j) {
                                        contactPositions.setContactOriginalDetectorSide(stringArr[j]);//探测单元所在推演方
                                    }else if (indexArray(csvHeaderArr, "ContactSidePostureStanceDictionary") == j) {
                                        contactPositions.setContactSidePostureStanceDictionary(stringArr[j]);//探测方与被探测方的对抗关系
                                    }else if (indexArray(csvHeaderArr, "ContactSpeedKnown") == j) {
                                        contactPositions.setContactSpeedKnown(stringArr[j]);//能确定速度
                                    }else if (indexArray(csvHeaderArr, "ContactHeadingKnown") == j) {
                                        contactPositions.setContactHeadingKnown(stringArr[j]);//能够确定航向
                                    }else if (indexArray(csvHeaderArr, "ContactAltitudeKnown") == j) {
                                        contactPositions.setContactAltitudeKnown(stringArr[j]);//能够确定高度
                                    }else if (indexArray(csvHeaderArr, "ContactUncertaintyArea") == j) {
                                        contactPositions.setContactUncertaintyArea(stringArr[j]);//探测不确定区域
                                    }else if (indexArray(csvHeaderArr, "ContactAge") == j) {
                                        contactPositions.setContactAge(stringArr[j]);//目标已被探测时长
                                    }else if (indexArray(csvHeaderArr, "ContactMaxDetectRange") == j) {
                                        contactPositions.setContactMaxDetectRange(stringArr[j]);//被探测单元对空最大探测距离
                                    }else if (indexArray(csvHeaderArr, "ContactMaxRange_DetectSurfaceAndFacility") == j) {
                                        contactPositions.setContactMaxRange_DetectSurfaceAndFacility(stringArr[j]);//被探测单元对水面和地面设施最大探测距离
                                    }else if (indexArray(csvHeaderArr, "ContactMaxRange_DetectSubsurface") == j) {
                                        contactPositions.setContactMaxRange_DetectSubsurface(stringArr[j]);//被探测单元对水下最大探测距离
                                    }else if (indexArray(csvHeaderArr, "ContactTimeSinceDetection_Visual") == j) {
                                        contactPositions.setContactTimeSinceDetection_Visual(stringArr[j]);//可见光探测时间
                                    }else if (indexArray(csvHeaderArr, "ContactWeaponsAimingAtMe") == j) {
                                        contactPositions.setContactWeaponsAimingAtMe(stringArr[j]);//被探测单元有多少武器正在瞄准我
                                    }else if (indexArray(csvHeaderArr, "ContactAirRangeMax") == j) {
                                        contactPositions.setContactAirRangeMax(stringArr[j]);//被探测单元对空最大打击距离
                                    }else if (indexArray(csvHeaderArr, "ContactSurfaceRangeMax") == j) {
                                        contactPositions.setContactSurfaceRangeMax(stringArr[j]);//被探测单元对海最大打击距离
                                    }else if (indexArray(csvHeaderArr, "ContactLandRangeMax") == j) {
                                        contactPositions.setContactLandRangeMax(stringArr[j]);//被探测单元对陆最大打击距离
                                    }else if (indexArray(csvHeaderArr, "ContactSubsurfaceRangeMax") == j) {
                                        contactPositions.setContactSubsurfaceRangeMax(stringArr[j]);//被探测单元对潜最大打击距离
                                    }else if (indexArray(csvHeaderArr, "ContactEmissionContainer") == j) {
                                        contactPositions.setContactEmissionContainer(stringArr[j]);//被探测单元的火控雷达
                                    }else if (indexArray(csvHeaderArr, "bFirstDetection") == j) {
                                        contactPositions.setbFirstDetection(stringArr[j]);//被探测单元的火控雷达
                                    }
                                }
                                contactPositions.setExperId(String.valueOf(experId));
                                contactPositions.setPlanId("1");
                                contactPositions.setRunSeqNo(runSeqNo);
                                contactPositionsList.add(contactPositions);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertContactPositions(contactPositionsList);
                                    k = 0;
                                    contactPositionsList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertContactPositions(contactPositionsList);
                                k = 0;
                                contactPositionsList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //10、探测状态信息文件
                    else if (fileName.contains("DetectingStatus")) {
//                        experResultAnalyDao.deleteDetectingStatusByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = new String[10];
                            int k = 0;
                            List<DetectingStatus> detectingStatusesList = new ArrayList<>();
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                DetectingStatus detectingStatus = new DetectingStatus();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        detectingStatus.setTimeLineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        detectingStatus.setTime(stringArr[j]);//时刻
                                    }else if (indexArray(csvHeaderArr, "UnitSide") == j) {
                                        detectingStatus.setUnitSide(stringArr[j]);//探测单元推演方
                                    }else if (indexArray(csvHeaderArr, "SensorId") == j) {
                                        detectingStatus.setSensorId(stringArr[j]);//传感器GUID
                                    }else if (indexArray(csvHeaderArr, "SensorDBID") == j) {
                                        detectingStatus.setSensorDBID(stringArr[j]);//传感器GUID
                                    }else if (indexArray(csvHeaderArr, "SensorName") == j) {
                                        detectingStatus.setSensorName(stringArr[j]);//传感器名称
                                    }else if (indexArray(csvHeaderArr, "SensorParentId") == j) {
                                        detectingStatus.setSensorParentId(stringArr[j]);//传感器平台的GUID
                                    }else if (indexArray(csvHeaderArr, "DetectionMode") == j) {
                                        detectingStatus.setDetectionMode(stringArr[j]);//工作模式
                                    }else if (indexArray(csvHeaderArr, "DetectionRange") == j) {
                                        detectingStatus.setDetectionRange(stringArr[j]);//探测距离
                                    }else if (indexArray(csvHeaderArr, "DtctStatus") == j) {
                                        detectingStatus.setDtctStatus(stringArr[j]);//工作状态
                                    }
                                }

                                detectingStatus.setExperId(String.valueOf(experId));
                                detectingStatus.setPlanId("1");
                                detectingStatus.setRunSeqNo(runSeqNo);
                                detectingStatusesList.add(detectingStatus);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertDetectingStatus(detectingStatusesList);
                                    k = 0;
                                    detectingStatusesList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertDetectingStatus(detectingStatusesList);
                                k = 0;
                                detectingStatusesList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //11、单元挂载方案武器信息
                    else if (fileName.contains("UnitLoadoutWeapons")) {
//                        experResultAnalyDao.deleteUnitLoadoutWeaponsByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = new String[10];
                            int k = 0;
                            List<UnitLoadoutWeapons> unitLoadoutWeaponsList = new ArrayList<>();
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                UnitLoadoutWeapons unitLoadoutWeapons = new UnitLoadoutWeapons();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        unitLoadoutWeapons.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        unitLoadoutWeapons.setTime(stringArr[j]);//时刻
                                    }else if (indexArray(csvHeaderArr, "LoadoutID") == j) {
                                        unitLoadoutWeapons.setLoadoutID(stringArr[j]);//挂载方案GUID
                                    }else if (indexArray(csvHeaderArr, "LoadoutName") == j) {
                                        unitLoadoutWeapons.setLoadoutName(stringArr[j]);//挂载方案名称
                                    }else if (indexArray(csvHeaderArr, "LoadoutSide") == j) {
                                        unitLoadoutWeapons.setLoadoutSide(stringArr[j]);//挂载方案推演方
                                    }else if (indexArray(csvHeaderArr, "LoadoutParentId") == j) {
                                        unitLoadoutWeapons.setLoadoutParentId(stringArr[j]);//挂载方案平台GUID
                                    }else if (indexArray(csvHeaderArr, "WeaponRecID") == j) {
                                        unitLoadoutWeapons.setWeaponRecID(stringArr[j]);//武器记录GUID
                                    }else if (indexArray(csvHeaderArr, "WeaponName") == j) {
                                        unitLoadoutWeapons.setWeaponName(stringArr[j]);//武器名称
                                    }else if (indexArray(csvHeaderArr, "WeaponDBID") == j) {
                                        unitLoadoutWeapons.setWeaponDBID(stringArr[j]);//武器DBGUID
                                    }else if (indexArray(csvHeaderArr, "WeaponRecCurrentLoadCount") == j) {
                                        unitLoadoutWeapons.setWeaponRecCurrentLoadCount(stringArr[j]);//武器当前挂载数量
                                    }else if (indexArray(csvHeaderArr, "WeaponRecMaxLoad") == j) {
                                        unitLoadoutWeapons.setWeaponRecMaxLoad(stringArr[j]);//武器最大挂载数量
                                    }else if (indexArray(csvHeaderArr, "RangeAAWMax") == j) {
                                        unitLoadoutWeapons.setRangeAAWMax(stringArr[j]);//空对空最大射程（海里）
                                    }else if (indexArray(csvHeaderArr, "RangeAAWMin") == j) {
                                        unitLoadoutWeapons.setRangeAAWMin(stringArr[j]);//空对空最小射程（海里）
                                    }else if (indexArray(csvHeaderArr, "RangeLandMax") == j) {
                                        unitLoadoutWeapons.setRangeLandMax(stringArr[j]);//对陆最大射程（海里）
                                    }else if (indexArray(csvHeaderArr, "RangeLandMin") == j) {
                                        unitLoadoutWeapons.setRangeLandMin(stringArr[j]);//对陆最小射程（海里）
                                    }
                                }

                                unitLoadoutWeapons.setExperId(String.valueOf(experId));
                                unitLoadoutWeapons.setPlanId("1");
                                unitLoadoutWeapons.setRunSeqNo(runSeqNo);
                                unitLoadoutWeaponsList.add(unitLoadoutWeapons);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertUnitLoadoutWeapons(unitLoadoutWeaponsList);
                                    k = 0;
                                    unitLoadoutWeaponsList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertUnitLoadoutWeapons(unitLoadoutWeaponsList);
                                k = 0;
                                unitLoadoutWeaponsList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //12、单元挂载方案武器信息
                    else if (fileName.contains("UnitMountWeapons")) {
//                        experResultAnalyDao.deleteUnitMountWeaponsByExperId(String.valueOf(experId), "1", runSeqNo);

                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = new String[10];
                            List<UnitMountWeapons> unitMountWeaponsList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                UnitMountWeapons unitMountWeapons = new UnitMountWeapons();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        unitMountWeapons.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        unitMountWeapons.setTime(stringArr[j]);//时刻
                                    }else if (indexArray(csvHeaderArr, "MountID") == j) {
                                        unitMountWeapons.setMountID(stringArr[j]);//挂架GUID
                                    }else if (indexArray(csvHeaderArr, "MountName") == j) {
                                        unitMountWeapons.setMountName(stringArr[j]);//挂载名称
                                    }else if (indexArray(csvHeaderArr, "MountSide") == j) {
                                        unitMountWeapons.setMountSide(stringArr[j]);//挂载名称
                                    }else if (indexArray(csvHeaderArr, "MountParentId") == j) {
                                        unitMountWeapons.setMountParentId(stringArr[j]);//挂载平台GUID
                                    }else if (indexArray(csvHeaderArr, "MountStatus") == j) {
                                        unitMountWeapons.setMountStatus(stringArr[j]);//挂架状态
                                    }else if (indexArray(csvHeaderArr, "MountDamageSeverity") == j) {
                                        unitMountWeapons.setMountDamageSeverity(stringArr[j]);//挂架毁伤等级
                                    }else if (indexArray(csvHeaderArr, "WeaponRecID") == j) {
                                        unitMountWeapons.setWeaponRecID(stringArr[j]);//武器记录GUID
                                    }else if (indexArray(csvHeaderArr, "WeaponName") == j) {
                                        unitMountWeapons.setWeaponName(stringArr[j]);//武器名称
                                    }else if (indexArray(csvHeaderArr, "WeaponDBID") == j) {
                                        unitMountWeapons.setWeaponDBID(stringArr[j]);//武器DBGUID
                                    }else if (indexArray(csvHeaderArr, "WeaponFireState") == j) {
                                        unitMountWeapons.setWeaponFireState(stringArr[j]);//武器开火状态
                                    }else if (indexArray(csvHeaderArr, "WeaponRecCurrentLoadCount") == j) {
                                        unitMountWeapons.setWeaponRecCurrentLoadCount(stringArr[j]);//武器当前挂载数量
                                    }else if (indexArray(csvHeaderArr, "WeaponRecMaxLoad") == j) {
                                        unitMountWeapons.setWeaponRecMaxLoad(stringArr[j]);//武器当前挂载数量
                                    }else if (indexArray(csvHeaderArr, "RangeAAWMax") == j) {
                                        unitMountWeapons.setRangeAAWMax(stringArr[j]);//空对空最大射程（海里）
                                    }else if (indexArray(csvHeaderArr, "RangeAAWMin") == j) {
                                        unitMountWeapons.setRangeAAWMin(stringArr[j]);//空对空最小射程（海里）
                                    }else if (indexArray(csvHeaderArr, "RangeLandMax") == j) {
                                        unitMountWeapons.setRangeLandMax(stringArr[j]);//对陆最大射程（海里）
                                    }else if (indexArray(csvHeaderArr, "RangeLandMin") == j) {
                                        unitMountWeapons.setRangeLandMin(stringArr[j]);//对陆最小射程（海里）
                                    }
                                }

                                unitMountWeapons.setExperId(String.valueOf(experId));
                                unitMountWeapons.setPlanId("1");
                                unitMountWeapons.setRunSeqNo(runSeqNo);
                                k++;
                                unitMountWeaponsList.add(unitMountWeapons);
                                if (k == rows) {
                                    experResultAnalyDao.insertUnitMountWeapons(unitMountWeaponsList);
                                    k = 0;
                                    unitMountWeaponsList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertUnitMountWeapons(unitMountWeaponsList);
                                k = 0;
                                unitMountWeaponsList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //13、单元任务信息文件
                    else if (fileName.contains("UnitMission")) {

//                        experResultAnalyDao.deleteUnitMissionByExperId(String.valueOf(experId), "1", runSeqNo);

                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = new String[10];
                            int k = 0;
                            List<UnitMission> unitMissionList = new ArrayList<>();
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                UnitMission unitMission = new UnitMission();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        unitMission.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        unitMission.setTime(stringArr[j]);//时刻
                                    }else if (indexArray(csvHeaderArr, "MissionID") == j) {
                                        unitMission.setMissionID(stringArr[j]);//任务GUID
                                    }else if (indexArray(csvHeaderArr, "MissionName") == j) {
                                        unitMission.setMissionName(stringArr[j]);//任务名称
                                    }else if (indexArray(csvHeaderArr, "MissionSide") == j) {
                                        unitMission.setMissionSide(stringArr[j]);//任务推演方
                                    }else if (indexArray(csvHeaderArr, "MissionState") == j) {
                                        unitMission.setMissionState(stringArr[j]);//任务状态
                                    }else if (indexArray(csvHeaderArr, "MissionClass") == j) {
                                        unitMission.setMissionClass(stringArr[j]);//任务类型
                                    }else if (indexArray(csvHeaderArr, "MissionType") == j) {
                                        unitMission.setMissionType(stringArr[j]);//任务子类型
                                    }else if (indexArray(csvHeaderArr, "Attacktarget") == j) {
                                        unitMission.setAttacktarget(stringArr[j]);//攻击目标
                                    }else if (indexArray(csvHeaderArr, "PatrolZone") == j) {
                                        unitMission.setPatrolZone(stringArr[j]);//巡逻区域
                                    }else if (indexArray(csvHeaderArr, "PrecautionArea") == j) {
                                        unitMission.setPrecautionArea(stringArr[j]);//警戒区域
                                    }else if (indexArray(csvHeaderArr, "SupportArea") == j) {
                                        unitMission.setSupportArea(stringArr[j]);//支援任务航线
                                    }
                                }
                                unitMission.setExperId(String.valueOf(experId));
                                unitMission.setPlanId("1");
                                unitMission.setRunSeqNo(runSeqNo);
                                unitMissionList.add(unitMission);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertUnitMission(unitMissionList);
                                    k = 0;
                                    unitMissionList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertUnitMission(unitMissionList);
                                k = 0;
                                unitMissionList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                    }
                    //14、单元传感器信息文件
                    else if (fileName.contains("UnitSensors")) {
//                        experResultAnalyDao.deleteUnitSensorsByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = new String[10];
                            List<UnitSensors> unitSensorsList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                UnitSensors unitSensors = new UnitSensors();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        unitSensors.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        unitSensors.setTime(stringArr[j]);//时刻
                                    }else if (indexArray(csvHeaderArr, "SensorID") == j) {
                                        unitSensors.setSensorID(stringArr[j]);//传感器GUID
                                    }else if (indexArray(csvHeaderArr, "SensorName") == j) {
                                        unitSensors.setSensorName(stringArr[j]);//传感器名称
                                    }else if (indexArray(csvHeaderArr, "SensorDBID") == j) {
                                        unitSensors.setSensorDBID(stringArr[j]);//传感器DBGUID
                                    }else if (indexArray(csvHeaderArr, "SensorSide") == j) {
                                        unitSensors.setSensorSide(stringArr[j]);//传感器推演方
                                    }else if (indexArray(csvHeaderArr, "SensorParentId") == j) {
                                        unitSensors.setSensorParentId(stringArr[j]);//传感器所在平台GUID
                                    }else if (indexArray(csvHeaderArr, "SensorType") == j) {
                                        unitSensors.setSensorType(stringArr[j]);//传感器类型
                                    }else if (indexArray(csvHeaderArr, "SensorRole") == j) {
                                        unitSensors.setSensorRole(stringArr[j]);//传感器角色
                                    }else if (indexArray(csvHeaderArr, "DetectionMode") == j) {
                                        unitSensors.setDetectionMode(stringArr[j]);//工作模式
                                    }else if (indexArray(csvHeaderArr, "DetectionMaxRange") == j) {
                                        unitSensors.setDetectionMaxRange(stringArr[j]);//最大探测距离（海里）
                                    }else if (indexArray(csvHeaderArr, "DetectionMinRange") == j) {
                                        unitSensors.setDetectionMinRange(stringArr[j]);//最小探测距离（海里）
                                    }else if (indexArray(csvHeaderArr, "DtctStatus") == j) {
                                        unitSensors.setDtctStatus(stringArr[j]);//传感器是否开机
                                    }else if (indexArray(csvHeaderArr, "SensorStatus") == j) {
                                        unitSensors.setSensorStatus(stringArr[j]);//传感器状态
                                    }else if (indexArray(csvHeaderArr, "SensorDamageSeverity") == j) {
                                        unitSensors.setSensorDamageSeverity(stringArr[j]);//毁伤等级
                                    }else if (indexArray(csvHeaderArr, "TrackingTargetsWhenUsedAsDirector") == j) {
                                        unitSensors.setTrackingTargetsWhenUsedAsDirector(stringArr[j]);//当前传感器目标照射数
                                    }
                                }
                                unitSensors.setExperId(String.valueOf(experId));
                                unitSensors.setPlanId("1");
                                unitSensors.setRunSeqNo(runSeqNo);
                                unitSensorsList.add(unitSensors);
                                k++;

                                if (k == rows) {
                                    experResultAnalyDao.insertUnitSensors(unitSensorsList);
                                    k = 0;
                                    unitSensorsList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertUnitSensors(unitSensorsList);
                                k = 0;
                                unitSensorsList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                    }
                    //15、单元通信设备信息文件
                    else if (fileName.contains("CommDeviceRadiateOpTypeFeature")) {

//                        experResultAnalyDao.deleteCommDeviceRadiateOpTypeFeatureByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            String[] stringArr = new String[10];
                            List<CommDeviceRadiateOpTypeFeature> commDeviceRadiateOpTypeFeatureList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                CommDeviceRadiateOpTypeFeature commDeviceRadiateOpTypeFeature = new CommDeviceRadiateOpTypeFeature();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if (indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        commDeviceRadiateOpTypeFeature.setTimelineID(stringArr[j]);//时间线ID
                                    } else if (indexArray(csvHeaderArr, "Time") == j) {
                                        commDeviceRadiateOpTypeFeature.setTime(stringArr[j]);//时刻
                                    }else if (indexArray(csvHeaderArr, "TimeSecond") == j) {
                                        commDeviceRadiateOpTypeFeature.setTimeSecond(stringArr[j]);//当前时刻（秒）
                                    }else if (indexArray(csvHeaderArr, "CommDeviceID") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceID(stringArr[j]);//通信设备GUID
                                    }else if (indexArray(csvHeaderArr, "CommDeviceName") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceName(stringArr[j]);//通信设备名称
                                    }else if (indexArray(csvHeaderArr, "CommDeviceDBID") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceDBID(stringArr[j]);//通信设备DBGUID
                                    }else if (indexArray(csvHeaderArr, "CommDeviceSide") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceSide(stringArr[j]);//通信设备推演方
                                    }else if (indexArray(csvHeaderArr, "CommDeviceParentId") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceParentId(stringArr[j]);//通信设备所在平台GUID
                                    }else if (indexArray(csvHeaderArr, "CommDeviceType") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceType(stringArr[j]);//通信设备类型
                                    }else if (indexArray(csvHeaderArr, "CommDeviceIsActive") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceIsActive(stringArr[j]);//通信设备是否开机
                                    }else if (indexArray(csvHeaderArr, "CommDeviceComponentStatus") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceComponentStatus(stringArr[j]);//通信设备状态
                                    }else if (indexArray(csvHeaderArr, "CommDeviceDamageSeverity") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceDamageSeverity(stringArr[j]);//通信设备毁伤等级
                                    }else if (indexArray(csvHeaderArr, "CommDeviceMode") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceMode(stringArr[j]);//通讯设备工作模式
                                    }else if (indexArray(csvHeaderArr, "CommDeviceStatus") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceStatus(stringArr[j]);//通讯设备工作状态
                                    }else if (indexArray(csvHeaderArr, "CommDeviceTypeMode") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceTypeMode(stringArr[j]);//通讯设备调制方式
                                    }else if (indexArray(csvHeaderArr, "CommDeviceTypeSent") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceTypeSent(stringArr[j]);//通讯设备调制方式
                                    }else if (indexArray(csvHeaderArr, "CommDeviceFrequency") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDeviceFrequency(stringArr[j]);//通讯设备调制方式
                                    }else if (indexArray(csvHeaderArr, "CommDevicePulseWidth") == j) {
                                        commDeviceRadiateOpTypeFeature.setCommDevicePulseWidth(stringArr[j]);//通讯设备调制方式
                                    }
                                }
                                commDeviceRadiateOpTypeFeature.setExperId(String.valueOf(experId));
                                commDeviceRadiateOpTypeFeature.setPlanId("1");
                                commDeviceRadiateOpTypeFeature.setRunSeqNo(runSeqNo);
                                commDeviceRadiateOpTypeFeatureList.add(commDeviceRadiateOpTypeFeature);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertCommDeviceRadiateOpTypeFeature(commDeviceRadiateOpTypeFeatureList);
                                    k = 0;
                                    commDeviceRadiateOpTypeFeatureList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertCommDeviceRadiateOpTypeFeature(commDeviceRadiateOpTypeFeatureList);
                                k = 0;
                                commDeviceRadiateOpTypeFeatureList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //16、初始兵力编成文件
                    else if (fileName.contains("InitOrderBattle")) {
//                        experResultAnalyDao.deleteInitOrderBattleByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String[] stringArr = new String[10];
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            List<InitOrderBattle> initOrderBattleList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                InitOrderBattle initOrderBattle = new InitOrderBattle();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if(indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        initOrderBattle.setTimelineID(stringArr[j]); //时间线ID
                                    }else if(indexArray(csvHeaderArr, "Time") == j){
                                        initOrderBattle.setTime(stringArr[j]);// 时刻
                                    }else if(indexArray(csvHeaderArr, "UnitID") == j){
                                        initOrderBattle.setUnitID(stringArr[j]);// 单元GUID
                                    }else if(indexArray(csvHeaderArr, "UnitDBGUID") == j){
                                        initOrderBattle.setUnitDBGUID(stringArr[j]);// 单元DBGUID
                                    }else if(indexArray(csvHeaderArr, "UnitType") == j){
                                        initOrderBattle.setUnitType(stringArr[j]);// 单元类型
                                    }else if(indexArray(csvHeaderArr, "SubType") == j){
                                        initOrderBattle.setSubType(stringArr[j]);// 单元子类型
                                    }else if(indexArray(csvHeaderArr, "UnitCategory") == j){
                                        initOrderBattle.setUnitCategory(stringArr[j]);//单元类别
                                    }else if(indexArray(csvHeaderArr, "UnitName") == j){
                                        initOrderBattle.setUnitName(stringArr[j]);//单元名称
                                    }else if(indexArray(csvHeaderArr, "UnitClass") == j){
                                        initOrderBattle.setUnitClass(stringArr[j]);//单元型号
                                    }else if(indexArray(csvHeaderArr, "UnitSide") == j){
                                        initOrderBattle.setUnitSide(stringArr[j]);//单元所在推演方
                                    }else if(indexArray(csvHeaderArr, "GroupID") == j){
                                        initOrderBattle.setGroupID(stringArr[j]);//编组ID
                                    }else if(indexArray(csvHeaderArr, "GroupName") == j){
                                        initOrderBattle.setGroupName(stringArr[j]);//编组名称
                                    }else if(indexArray(csvHeaderArr, "TotalDP") == j){
                                        initOrderBattle.setTotalDP(stringArr[j]);//
                                    }else if(indexArray(csvHeaderArr, "CurrentDP") == j){
                                        initOrderBattle.setCurrentDP(stringArr[j]);//
                                    }else if(indexArray(csvHeaderArr, "InitialDP") == j){
                                        initOrderBattle.setInitialDP(stringArr[j]);//
                                    }else if(indexArray(csvHeaderArr, "UnitValue") == j){
                                        initOrderBattle.setUnitValue(stringArr[j]);//
                                    }else if(indexArray(csvHeaderArr, "OODADetectionCycle") == j){
                                        initOrderBattle.setOODADetectionCycle(stringArr[j]);//
                                    }else if(indexArray(csvHeaderArr, "OODATargetingCycle") == j){
                                        initOrderBattle.setOODATargetingCycle(stringArr[j]);//
                                    }else if(indexArray(csvHeaderArr, "OODAEvasiveCycle") == j){
                                        initOrderBattle.setOODAEvasiveCycle(stringArr[j]);//
                                    }
                                }
                                initOrderBattle.setExperId(String.valueOf(experId));
                                initOrderBattle.setPlanId("1");
                                initOrderBattle.setRunSeqNo(runSeqNo);
                                initOrderBattleList.add(initOrderBattle);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertInitOrderBattle(initOrderBattleList);
                                    k = 0;
                                    initOrderBattleList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertInitOrderBattle(initOrderBattleList);
                                k = 0;
                                initOrderBattleList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                    }
                    //17、单元进出区域文件
                    else if (fileName.contains("InFoeArea")) {

//                        experResultAnalyDao.deleteInFoeAreaByExperId(String.valueOf(experId), "1", runSeqNo);

                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String[] stringArr = new String[10];
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            List<InFoeArea> inFoeAreaList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                InFoeArea inFoeArea = new InFoeArea();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if(indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        inFoeArea.setTimelineID(stringArr[j]); //时间线ID
                                    }else if(indexArray(csvHeaderArr, "Time") == j){
                                        inFoeArea.setTime(stringArr[j]);// 时刻
                                    }else if(indexArray(csvHeaderArr, "UnitID") == j){
                                        inFoeArea.setUnitID(stringArr[j]);//单元GUID
                                    }else if(indexArray(csvHeaderArr, "UnitName") == j){
                                        inFoeArea.setUnitName(stringArr[j]);//单元名称
                                    }else if(indexArray(csvHeaderArr, "UnitClass") == j){
                                        inFoeArea.setUnitClass(stringArr[j]);//单元型号
                                    }else if(indexArray(csvHeaderArr, "UnitSide") == j){
                                        inFoeArea.setUnitSide(stringArr[j]);//单元所在推演方
                                    }else if(indexArray(csvHeaderArr, "TargetAreaID") == j){
                                        inFoeArea.setTargetAreaID(stringArr[j]);//区域ID
                                    }else if(indexArray(csvHeaderArr, "TargetAreaName") == j){
                                        inFoeArea.setTargetAreaName(stringArr[j]);//区域名称
                                    }else if(indexArray(csvHeaderArr, "TargetAreaSideName") == j){
                                        inFoeArea.setTargetAreaSideName(stringArr[j]);//区域所在推演方
                                    }else if(indexArray(csvHeaderArr, "EnterOrLeave") == j){
                                        inFoeArea.setEnterOrLeave(stringArr[j]);//单元动作
                                    }
                                }
                                inFoeArea.setExperId(String.valueOf(experId));
                                inFoeArea.setPlanId("1");
                                inFoeArea.setRunSeqNo(runSeqNo);
                                inFoeAreaList.add(inFoeArea);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertInFoeArea(inFoeAreaList);
                                    k = 0;
                                    inFoeAreaList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertInFoeArea(inFoeAreaList);
                                k = 0;
                                inFoeAreaList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //18、油料传输文件
                    else if (fileName.contains("FuelTransfer")) {
//                        experResultAnalyDao.deleteFuelTransferByExperId(String.valueOf(experId), "1", runSeqNo);

                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String[] stringArr = new String[10];
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            List<FuelTransfer> fuelTransferList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                FuelTransfer fuelTransfer = new FuelTransfer();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if(indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        fuelTransfer.setTimelineID(stringArr[j]); //时间线ID
                                    }else if(indexArray(csvHeaderArr, "Time") == j){
                                        fuelTransfer.setTime(stringArr[j]);// 时刻
                                    }else if(indexArray(csvHeaderArr, "UnitID") == j){
                                        fuelTransfer.setUnitID(stringArr[j]);//单元GUID
                                    }else if(indexArray(csvHeaderArr, "UnitName") == j){
                                        fuelTransfer.setUnitName(stringArr[j]);//单元名称
                                    }else if(indexArray(csvHeaderArr, "UnitClass") == j){
                                        fuelTransfer.setUnitClass(stringArr[j]);//单元类型
                                    }else if(indexArray(csvHeaderArr, "UnitSide") == j){
                                        fuelTransfer.setUnitSide(stringArr[j]);//单元所在推演方
                                    }else if(indexArray(csvHeaderArr, "ReceiverID") == j){
                                        fuelTransfer.setReceiverID(stringArr[j]);//接收单元GUID
                                    }else if(indexArray(csvHeaderArr, "ReceiverName") == j){
                                        fuelTransfer.setReceiverName(stringArr[j]);//接收单元名称
                                    }else if(indexArray(csvHeaderArr, "ReceiverClass") == j){
                                        fuelTransfer.setReceiverClass(stringArr[j]);//接收单元型号
                                    }else if(indexArray(csvHeaderArr, "FuelQuantity") == j){
                                        fuelTransfer.setFuelQuantity(stringArr[j]);//输送燃料数量
                                    }else if(indexArray(csvHeaderArr, "MiscInfo") == j){
                                        fuelTransfer.setMiscInfo(stringArr[j]);//其他信息
                                    }
                                }
                                fuelTransfer.setExperId(String.valueOf(experId));
                                fuelTransfer.setPlanId("1");
                                fuelTransfer.setRunSeqNo(runSeqNo);
                                fuelTransferList.add(fuelTransfer);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertFuelTransfer(fuelTransferList);
                                    k = 0;
                                    fuelTransferList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertFuelTransfer(fuelTransferList);
                                k = 0;
                                fuelTransferList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //19、推演方分数文件
                    else if (fileName.contains("SidesPoints")) {
//                        experResultAnalyDao.deleteSidesPointsByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String[] stringArr = new String[10];
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            List<SidesPoints> sidesPointsList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                SidesPoints sidesPoints = new SidesPoints();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if(indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        sidesPoints.setTimelineID(stringArr[j]); //时间线ID
                                    }else if(indexArray(csvHeaderArr, "Time") == j){
                                        sidesPoints.setTime(stringArr[j]);// 时刻
                                    }else if(indexArray(csvHeaderArr, "SideName") == j){
                                        sidesPoints.setSideName(stringArr[j]);//推演方
                                    }else if(indexArray(csvHeaderArr, "Points") == j){
                                        sidesPoints.setPoints(stringArr[j]);
                                    }
                                }
                                sidesPoints.setExperId(String.valueOf(experId));
                                sidesPoints.setPlanId("1");
                                sidesPoints.setRunSeqNo(runSeqNo);
                                sidesPointsList.add(sidesPoints);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertSidesPoints(sidesPointsList);
                                    k = 0;
                                    sidesPointsList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertSidesPoints(sidesPointsList);
                                k = 0;
                                sidesPointsList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    else if (fileName.contains("InitRangeAnalysis")) {
//                        experResultAnalyDao.deleteInitRangeAnalysisByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String[] stringArr = null ;
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            List<InitRangeAnalysis> initRangeAnalysisList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                InitRangeAnalysis initRangeAnalysis = new InitRangeAnalysis();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if(indexArray(csvHeaderArr, "﻿TimelineID") == j) {
                                        initRangeAnalysis.setTimelineID(stringArr[j]); //时间线ID
                                    }else if(indexArray(csvHeaderArr, "Time") == j){
                                        initRangeAnalysis.setTime(stringArr[j]);// 时间
                                    }else if(indexArray(csvHeaderArr, "Side") == j){
                                        initRangeAnalysis.setSide(stringArr[j]);// 推演方
                                    }else if(indexArray(csvHeaderArr, "Detection_Air") == j){
                                        initRangeAnalysis.setDetection_Air(stringArr[j]);//对空探测
                                    }else if(indexArray(csvHeaderArr, "Detection_Sea") == j){
                                        initRangeAnalysis.setDetection_Sea(stringArr[j]);//对海探测
                                    }else if(indexArray(csvHeaderArr, "Detection_Subsurface") == j){
                                        initRangeAnalysis.setDetection_Subsurface(stringArr[j]);//对潜探测
                                    }else if(indexArray(csvHeaderArr, "Strike_Air") == j){
                                        initRangeAnalysis.setStrike_Air(stringArr[j]);//对空打击
                                    }else if(indexArray(csvHeaderArr, "Strike_Land") == j){
                                        initRangeAnalysis.setStrike_Land(stringArr[j]);//对陆打击
                                    }else if(indexArray(csvHeaderArr, "Strike_Sea") == j){
                                        initRangeAnalysis.setStrike_Sea(stringArr[j]);//对海打击
                                    }else if(indexArray(csvHeaderArr, "Strike_Subsurface") == j){
                                        initRangeAnalysis.setStrike_Subsurface(stringArr[j]);//对潜打击
                                    }
                                }
                                initRangeAnalysis.setExperId(String.valueOf(experId));
                                initRangeAnalysis.setPlanId("1");
                                initRangeAnalysis.setRunSeqNo(runSeqNo);
                                initRangeAnalysisList.add(initRangeAnalysis);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertInitRangeAnalysis(initRangeAnalysisList);
                                    k = 0;
                                    initRangeAnalysisList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertInitRangeAnalysis(initRangeAnalysisList);
                                k = 0;
                                initRangeAnalysisList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //20、最终兵力编成文件
                    else if (fileName.contains("FinishOrderBattle")) {
//                        experResultAnalyDao.deleteInitRangeAnalysisByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String[] stringArr = null ;
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            List<FinishOrderBattle> finishOrderBattleList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                FinishOrderBattle finishOrderBattle = new FinishOrderBattle();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if(indexArray1(csvHeaderArr, "UnitID") == j){
                                        finishOrderBattle.setUnitID(stringArr[j]);// 单元GUID
                                    }else if(indexArray1(csvHeaderArr, "UnitName") == j){
                                        finishOrderBattle.setUnitName(stringArr[j]);// 单元名称
                                    }else if(indexArray1(csvHeaderArr, "UnitDBGUID") == j){
                                        finishOrderBattle.setUnitDBGUID(stringArr[j]);// 单元DBGUID
                                    }else if(indexArray1(csvHeaderArr, "UnitSide") == j){
                                        finishOrderBattle.setUnitSide(stringArr[j]);// 单元类型
                                    }else if(indexArray1(csvHeaderArr, "UnitCurrentDP") == j){
                                        finishOrderBattle.setUnitCurrentDP(stringArr[j]);
                                    }
                                }
                                finishOrderBattle.setExperId(Integer.valueOf(experId));
                                finishOrderBattle.setPlanId(1);
                                finishOrderBattle.setRunSeqNo(Integer.valueOf(runSeqNo));
                                finishOrderBattleList.add(finishOrderBattle);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertFinishOrderBattle(finishOrderBattleList);
                                    k = 0;
                                    finishOrderBattleList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertFinishOrderBattle(finishOrderBattleList);
                                k = 0;
                                finishOrderBattleList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    //21、诱饵
                    else if (fileName.contains("DecoyTowed")) {
//                        experResultAnalyDao.deleteInitRangeAnalysisByExperId(String.valueOf(experId), "1", runSeqNo);
                        try {
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String[] stringArr = new String[10];
                            String header = reader.readLine();
                            csvHeaderArr = header.split(",");
                            List<DecoyTowed> decoyTowedList = new ArrayList<>();
                            int k = 0;
                            while ((line = reader.readLine()) != null) {
                                stringArr = line.split(",");
                                DecoyTowed decoyTowed = new DecoyTowed();
                                for (int j = 0; j < stringArr.length; j++) {
                                    if(indexArray(csvHeaderArr, "TimelineID") == j){
                                        decoyTowed.setTimelineID(stringArr[j]);// 单元GUID
                                    }else if(indexArray(csvHeaderArr, "Time") == j){
                                        decoyTowed.setTime(stringArr[j]);// 单元DBGUID
                                    }else if(indexArray(csvHeaderArr, "FiringUnitID") == j){
                                        decoyTowed.setFiringUnitID(stringArr[j]);// 单元类型
                                    }else if(indexArray(csvHeaderArr, "FiringUnitName") == j){
                                        decoyTowed.setFiringUnitName(stringArr[j]);
                                    }else if(indexArray(csvHeaderArr, "FiringUnitSide") == j){
                                        decoyTowed.setFiringUnitSide(stringArr[j]);
                                    }else if(indexArray(csvHeaderArr, "WeaponID") == j){
                                        decoyTowed.setWeaponID(stringArr[j]);
                                    }else if(indexArray(csvHeaderArr, "WeaponName") == j){
                                        decoyTowed.setWeaponName(stringArr[j]);
                                    }else if(indexArray(csvHeaderArr, "WeaponDBID") == j){
                                        decoyTowed.setWeaponDBID(stringArr[j]);
                                    }else if(indexArray(csvHeaderArr, "WeaponValue") == j){
                                        decoyTowed.setWeaponValue(stringArr[j]);
                                    }else if(indexArray(csvHeaderArr, "TargetContactID") == j){
                                        decoyTowed.setTargetContactID(stringArr[j]);
                                    }else if(indexArray(csvHeaderArr, "bSuccess") == j){
                                        decoyTowed.setbSuccess(stringArr[j]);
                                    }
                                }
                                decoyTowed.setExperId(String.valueOf(experId));
                                decoyTowed.setPlanId("1");
                                decoyTowed.setRunSeqNo(runSeqNo);
                                decoyTowedList.add(decoyTowed);
                                k++;
                                if (k == rows) {
                                    experResultAnalyDao.insertDecoyTowed(decoyTowedList);
                                    k = 0;
                                    decoyTowedList.clear();
                                }
                            }
                            if (k > 0) {
                                experResultAnalyDao.insertDecoyTowed(decoyTowedList);
                                k = 0;
                                decoyTowedList.clear();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    Thread.currentThread().interrupt();
                } finally {
                    s.release();
                }

            }
        };
        pool.execute(runnable);
    }
    /**
     * 解析想定时间
     *@author 徐佩
     *@date 2023/1/6 11:13
     *@param
     *@return void
    */
    private  void analysisTxt(InputStream inputStream, String fileName,int experId,String runSeqNo){
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                try {
                    s.acquire();
                    String[] csvHeaderArr = new String[10];
                    String line = "";
                    if (fileName.contains("DurationTime")) {
                        try {
                            PlayTime playTime1 =new PlayTime();
                            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                            String header = reader.readLine();
                            List<PlayTime> playTimes = new ArrayList<>();
                            PlayTime playTime =new PlayTime();
                            playTime.setExperId(String.valueOf(experId));
                            playTime.setTime(line);
                            playTimes.add(playTime);
                            int num = playTimeDao.selectCount(playTime);
                            if(num < 1){
                                experResultAnalyDao.insertPlayTime(playTimes);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    Thread.currentThread().interrupt();
                } finally {
                    s.release();
                }
            }
        };
        pool.execute(runnable);
    }

    /**
     * 解析csv文件存入数据库
     *@author 徐佩
     *@date 2022/5/30 10:16
     *@param
     *@return int
    */
    private int indexArray(String[] array, String value) {
        for (int i = 0; i < array.length; i++) {
            //TimelineID 有特殊字符
            if(value.equals("TimelineID")){
                if(array[i].length() ==11){
                    char[] c = array[i].toCharArray();
                    char[] c1 = Arrays.copyOfRange(c,1,11);
                    if(value.equals(String.valueOf(c1))){
                        return i;
                    }
                }
            }else{
                if(value.trim().equalsIgnoreCase(array[i])){
                    return i;
                }
            }
        }
        return -1;
    }

    private int indexArray1(String[] array, String value) {
        for (int i = 0; i < array.length; i++) {
            //UnitID 有特殊字符
             if(value.equals("UnitID")){
                if(array[i].length() ==7){
                    char[] c = array[i].toCharArray();
                    char[] c1 = Arrays.copyOfRange(c,1,7);
                    if(value.equals(String.valueOf(c1))){
                        return i;
                    }
                }
            }else{
                if(value.trim().equalsIgnoreCase(array[i])){
                    return i;
                }
            }
        }
        return -1;
    }
    /**
     * 实验运行次数
     *@author 徐佩
     *@date 2022/5/30 10:13
     *@param
     *@return void
    */
    private int experimentNumberOfRuns(String filepath){
        File file = new File(filepath);
        int num = 0;
        if(file.isDirectory()){
            String[] fileList = file.list();
            for (int i = 0; i < fileList.length; i++) {
                if(!fileList[i].toString().contains(".")){
                    num ++;
                }
            }
        }
        return num;
    }
    /**
     * 解压
     *@author 徐佩
     *@date 2022/5/30 17:16
     *@param
     *@return java.lang.String
    */
    public  String unzip(String filePath,String zipDir){
        String name = "";
        try {
            BufferedOutputStream dest = null;
            BufferedInputStream is = null;
            ZipEntry entry;
            ZipFile zipfile = new ZipFile(filePath, Charset.forName("GBK"));
            Enumeration dir = zipfile.entries();
            while(dir.hasMoreElements()){
                entry = (ZipEntry) dir.nextElement();
                if(entry.isDirectory()){
                    name = entry.getName();
                    name = name.substring(0,name.length() - 1);
                    File  fileObject = new File(zipDir + name);
                    fileObject.mkdir();
                }
            }
            Enumeration e = zipfile.entries();
            while(e.hasMoreElements()){
                entry = (ZipEntry)e.nextElement();
                if(entry.isDirectory()){
                    continue;
                }else{
                    is = new BufferedInputStream(zipfile.getInputStream(entry));
                    int count;
                    byte[] dataByte = new byte[1024];
                    FileOutputStream fos = new FileOutputStream(zipDir + entry.getName());
                    dest = new BufferedOutputStream(fos ,1024);
                    while((count = is.read(dataByte,0,1024))!= -1){
                        dest.write(dataByte,0,count);
                    }
                    dest.flush();
                    dest.close();
                    is.close();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return name;
    }
    /**
     * 上传mongodb
     *@author 徐佩
     *@date 2022/5/31 17:31
     *@param
     *@return void
    */
    public void downLoadFile(File f,String experimentId, String planId, String runSeqNo){
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String createUser = "admin";
        if (jwtUtil.getUserFromToken(request) != null) {
            Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
            if(isOpen == 1){
                createUser = jwtUtil.getUserFromToken(request).getAccount();
            }
        }
        SystemExperResult systemExperResult = new SystemExperResult();
        String name = f.getName();
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(f);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        //插入到mongodb
        String gridfsid = mongoTemplateDao.uploadFileToGridFS(fis, name.substring(name.lastIndexOf(".") + 1));
        systemExperResult.setExperId(Integer.valueOf(experimentId));
        systemExperResult.setPlanId(Integer.valueOf("1"));
        systemExperResult.setFileName(name);
        systemExperResult.setRunSeqNo(Integer.valueOf(runSeqNo));
        systemExperResult.setFileExtend(name.substring(name.lastIndexOf(".") + 1));
        systemExperResult.setFileSize(String.valueOf(f.length()));
        systemExperResult.setCreateUser(createUser);
        //如果实验结果表存在修改,否则新增
        List<Map<String,Object>> list = systemExperResultDao.selectSystemExperResultInfo(systemExperResult);
        if(list.size() > 0){
            List<String> gridfsids = new ArrayList<>();
            gridfsids.add(list.get(0).get("gridfsid").toString());
            mongoTemplateDao.removeFile(gridfsids);
            String id = mongoTemplateDao.uploadFileToGridFS(fis, name.substring(name.lastIndexOf(".") + 1));
            systemExperResult.setGridfsid(id);
            systemExperResult.setId(Integer.valueOf(list.get(0).get("id").toString()));
            systemExperResult.setStatus("1");
            systemExperResultDao.updateSystemExperResult(systemExperResult);
        }else {
            systemExperResult.setStatus("1");
            systemExperResult.setGridfsid(gridfsid);
            systemExperResultDao.addSystemExperResult(systemExperResult);
        }
    }

    /**
     *上传mongobd
     *@author 徐佩
     *@date 2022/5/31 17:34
     *@param
     *@return void
    */
    @Override
    public Map<String,Object> upLoadFile(MultipartFile uploadFiles, String name) {
        Map<String,Object> map = new HashMap<>();
        //解压后文件目录
        File folder = new File(System.getProperty("user.dir").substring(0,2)+"/manually");
        if(!folder.exists() && !folder.isDirectory()){
            folder.mkdirs();
        }
        //压缩文件路径
        File folder1 = new File(System.getProperty("user.dir").substring(0,2)+"/FTPServerPath");
        if(!folder.exists() && !folder.isDirectory()){
            folder.mkdirs();
        }
        File file = new File(folder1.getPath()+"/"+uploadFiles.getOriginalFilename());
        try {
            uploadFiles.transferTo(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
        //解压文件
        this.unzip(file.getPath(),folder.getPath()+"/");

        String fileName = uploadFiles.getOriginalFilename();
        int pos = fileName.lastIndexOf(".");
        if(pos > -1){
            fileName = fileName.substring(0,pos);
        }else{
            fileName = fileName;
        }
//        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
//        Integer createUser = jwtUtil.getUserFromToken(request).getId();
        Integer createUser = 1;
        // 实验次数
        int planSum = this.experimentNumberOfRuns(folder.getPath()+ "/" +fileName);
        SystemExperimentExperInfo systemExperimentExperInfo = new SystemExperimentExperInfo();
        systemExperimentExperInfo.setExperName(name);
        systemExperimentExperInfo.setPlanSum(1);
        systemExperimentExperInfo.setRuns(planSum);
        systemExperimentExperInfo.setStatus("2");
        systemExperimentExperInfo.setCreateUser(String.valueOf(createUser));
        systemExperimentExperInfo.setGridfsid("");
        systemExperimentExperInfo.setFolder(0);
//         插入体系实验主表
        experimentInfoDao.addSystemExperimentInfo(systemExperimentExperInfo);

        int experId = systemExperimentExperInfo.getId();
        List<SystemExperimentExperDis> disList = new ArrayList<>();
        for (int m = 0; m < planSum; m++) {
            SystemExperimentExperDis dis=new SystemExperimentExperDis();
            dis.setExperId(Integer.valueOf(experId));
            dis.setExperPlanId("1");
            dis.setExperName(name);
            dis.setPlanId("1");
            dis.setRunSeqNo((m + 1) + "");
            dis.setCreateUser("");
            disList.add(dis);
        }
        experimentDisDao.insertExperDis(disList);
        this.readAllFile1(folder.getPath()+ "/" +fileName,experId,"");
        map.put("experId",experId);
        return map;
    }

    /**
     * 上传mongobd
     *@author 徐佩
     *@date 2022/5/31 18:02
     *@param
     *@return void
    */
    private void readAllFile1(String filepath,int experId,String runSeqNo){
        File file = new File(filepath);
        if(!file.isDirectory()){
            String fileName = file.getName();
            String fileFormat = "";
            if(fileName.lastIndexOf(".") != -1 && fileName.lastIndexOf(".") !=0){
                fileFormat = fileName.substring(fileName.lastIndexOf(".")+1);
            }
            if("csv".equals(fileFormat)){
                this.downLoadFile(file, String.valueOf(experId),"1",runSeqNo);
            }
        }else{
            String[] fileList = file.list();
            for (int i = 0; i < fileList.length; i++) {
                File readFile = new File(filepath);
                if(!readFile.isDirectory()){
                }else if(readFile.isDirectory()){
                    readAllFile1(filepath+"\\"+fileList[i],experId,readFile.getName());
                }
            }
        }
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public int getRows() {
        return rows;
    }
}