package com.hsfw.pmbasicdata.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.DataPrivateApplicationDao;
import com.hsfw.dbmodule.dao.DataProcessDao;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.ApplyPrivateDateService;
import com.hsfw.pmbasicdata.service.InsertBasicDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.*;

@Service
public class ApplyPrivateDateServiceImpl implements ApplyPrivateDateService {

    @Autowired
    DataPrivateApplicationDao dataPrivateApplicationDao;
    @Autowired
    DataProcessDao dataProcessDao;
    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    private InsertBasicDataServiceImpl insertBasicDataServiceImpl;
    private static ApplyPrivateDateServiceImpl applyPrivateDateServiceImpl;

    // 调用复制的service方法
    @PostConstruct
    public void init() {
        applyPrivateDateServiceImpl = this;
        applyPrivateDateServiceImpl.insertBasicDataServiceImpl = this.insertBasicDataServiceImpl;
    }

    /**
     * jackson 转换json字符串为list、map的对象
     * */
    private static ObjectMapper JSONMAPPER = new ObjectMapper();
    /**
     *申请私有转公有
     *@author 徐佩
     *@date 2022/3/24 9:40
     *@param
     *@return java.lang.Boolean
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean insertApplyData(String requset){
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String account = jwtUtil.getUserFromToken(request).getAccount();
        String userName = jwtUtil.getUserFromToken(request).getUserName();
        Boolean flag = false;
        Integer status = 1;
        try {
            Map<String,Object> map = JSONMAPPER.readValue(requset,HashMap.class);
            map.put("status",status);
            map.put("account",account);
            map.put("userName",userName);
            // 申请表
           int num =  dataPrivateApplicationDao.saveApplyData(map);
           if(num > 0){
               // 申请之后状态编成撤销
               map.put("status",status + 1);
               map.put("lastStatus",status);
               map.put("nextStatus",status + 2);
               Map<String,Object> dataDrocessMap = dataProcessDao.getDataDrocessInfo(map);
               int number = 0;
               if(dataDrocessMap != null){
                   number = dataProcessDao.updateProcessData(map);
               }else{
                   //流程表
                   number = dataProcessDao.saveProcessData(map);
               }
               if(number > 0){
                   flag = true;
               }
           }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return flag;
    }
    /**
     * 更新私有转公有
     *@author 徐佩
     *@date 2022/3/24 9:41
     *@param
     *@return java.lang.Boolean
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateApplyData(String requset){
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String account = jwtUtil.getUserFromToken(request).getAccount();
        String userName = jwtUtil.getUserFromToken(request).getUserName();
        Boolean flag = false;
        Integer status = 1;
        try {
            Map<String,Object> map = JSONMAPPER.readValue(requset,HashMap.class);
            map.put("status",status);
            map.put("account",account);
            map.put("userName",userName);
            // 申请表
            int num =  dataPrivateApplicationDao.saveApplyData(map);
            if(num > 0){
                // 申请更新
                map.put("lastStatus",3);
                map.put("status",2);
                int number = dataProcessDao.updateProcessData(map);
                if(number > 0){
                    flag = true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return flag;
    }
    /**
     * 撤销申请
     *@author 徐佩
     *@date 2022/3/24 9:41
     *@param
     *@return java.lang.Boolean
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean cancelApplyData(String requset){
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userName = jwtUtil.getUserFromToken(request).getUserName();
        Boolean flag = false;
        try {
            Map<String,Object>  map = JSONMAPPER.readValue(requset, HashMap.class);
            Integer id = dataPrivateApplicationDao.getDataprivateApplicationOfId(map);
            map.put("id",id);
            map.put("userName",userName);
            Integer status = 2;
            Integer lastStatus = Integer.valueOf(map.get("lastStatus").toString());
            map.put("lastStatus",lastStatus);
            map.put("status",lastStatus);
            //流程表
            int number = dataProcessDao.updateProcessData(map);
            if(number > 0){
                map.put("status",4);//撤销状态
                //申请表
                int applyNumber = dataPrivateApplicationDao.updateApplyData(map);
                if(applyNumber > 0){
                    flag = true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return flag;
    }

    /**
     * 同意申请
     *@author 徐佩
     *@date 2022/3/24 9:42
     *@param
     *@return java.lang.String
     */
    @Override
    public Boolean acceptApplyData(String requset){
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String account = jwtUtil.getUserFromToken(request).getUserName();
        String userId = jwtUtil.getUserFromToken(request).getAccount();
        Boolean flag = false;
        try {
            Map<String,Object>  map = JSONMAPPER.readValue(requset, HashMap.class);
            map.put("userName",account);
            map.put("status",2);
            //todo 复制逻辑
            String entityGuid = UUID.randomUUID().toString();
            String tableName = map.get("tableName").toString();
            String data = map.get("data").toString();
            String orbitGuid = "";
            Integer orbitId = null;
            //武器剖面
            if(tableName.equals("dataweaponswprofile")){
                insertBasicDataServiceImpl.copyWeaponProfiles(requset,entityGuid);
            }else{
                if(map.get("orbitGuid").toString() != null && map.get("orbitGuid").toString() !=""){
                    orbitGuid = map.get("orbitGuid").toString();
                }
                if(map.get("orbitId").toString() !=null  && map.get("orbitId").toString() !=""){
                    orbitId = Integer.valueOf(map.get("orbitId").toString());
                }
                //管理员同意后复制私有数据为公有数据
                ArrayList<Object> dataList = JSONMAPPER.readValue(data, ArrayList.class);
                if (dataList.size() > 0 ) {
                    // 插入实体/组件的总体数据并返回id编号，用于后面的组件插入
                    int entityId = insertBasicDataServiceImpl.insertPrivateOverallData(tableName, orbitGuid, orbitId, entityGuid, (HashMap)dataList.get(0),1,map.get("guid").toString(),userId);
                    // 组件的数据插入
                    for (int i = 1; i < dataList.size(); i++) {
                        HashMap<String, Object> componentMap = (HashMap)dataList.get(i);
                        List<Object> componentDataList = (List)componentMap.get("tableData");
                        if (componentDataList.size() > 0) {
                            insertBasicDataServiceImpl.copyPrivateComponentData(String.valueOf(componentMap.get("tableType")), entityGuid, entityId, componentDataList,userId);
                        }
                    }
                }
            }

            map.put("newGuid",entityGuid);
            int applyNumber = dataPrivateApplicationDao.updateApplyData(map);
//            Map<String,Object> dataDrocessMap = dataProcessDao.getDataDrocessInfo(map);
            if(applyNumber > 0){
                map.put("status",3);
                int processDataNumber = dataProcessDao.updateProcessData(map);
                if(processDataNumber > 0){
                    flag =true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    /**
     * 拒绝申请
     *@author 徐佩
     *@date 2022/3/24 9:42
     *@param
     *@return java.lang.String
     */
    @Override
    public Boolean refuseApplyData(String requset){
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userName = jwtUtil.getUserFromToken(request).getUserName();
        Boolean flag = false;
        try {
            Map<String,Object>  map = JSONMAPPER.readValue(requset, HashMap.class);
            map.put("userName",userName);
            map.put("status",3);
            int applyNumber = dataPrivateApplicationDao.updateApplyData(map);
            Map<String,Object> dataDrocessMap = dataProcessDao.getDataDrocessInfo(map);
            if(applyNumber > 0){
                map.put("status",dataDrocessMap.get("lastStatus"));
                int processDataNumber = dataProcessDao.updateProcessData(map);
                if(processDataNumber > 0){
                    flag =true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return flag;
    }

    /**
     * 查询申请表信息
     *@author 徐佩
     *@date 2022/3/24 15:09
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    @Override
    public Map<String, Object> getApplyDataInfo(String requset) {
        Map<String,Object>  reslutMap = new HashMap<>();
        try {
            Map<String,Object>  map = JSONMAPPER.readValue(requset, HashMap.class);
            //手动分页
            int startPage = Integer.valueOf(map.get("startPage").toString());
            int pageSize = Integer.valueOf(map.get("pageSize").toString());
            startPage = (startPage - 1) * pageSize;
            map.put("startPage",startPage);
            map.put("pageSize",pageSize);

            List<Map<String,Object>> list = dataPrivateApplicationDao.selectDataprivateApplicationList(map);
            int number = dataPrivateApplicationDao.selectDataprivateApplicationListCount(map);
            reslutMap.put("list",list);
            reslutMap.put("count",number);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return reslutMap;
    }

    public void setInsertBasicDataServiceImpl(InsertBasicDataServiceImpl insertBasicDataServiceImpl) {
        this.insertBasicDataServiceImpl = insertBasicDataServiceImpl;
    }

    public InsertBasicDataServiceImpl getInsertBasicDataServiceImpl() {
        return insertBasicDataServiceImpl;
    }
}