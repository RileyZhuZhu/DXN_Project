package com.hsfw.pmbasicdata.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hsfw.dbmodule.dao.deploy.DbHostedrecordsMapper;
import com.hsfw.dbmodule.dao.deploy.DbRecordChildrenMapper;
import com.hsfw.dbmodule.dao.deploy.DeployfileMapper;
import com.hsfw.dbmodule.entity.deploy.*;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.DeployfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.*;

@Service
public class DeployfileServiceImpl implements DeployfileService {
    @Autowired
    private DeployfileMapper deployfileMapper;
    @Autowired
    private DbHostedrecordsMapper dbHostedrecordsMapper;
    @Autowired
    private DbRecordChildrenMapper dbRecordChildrenMapper;
    @Autowired
    JWTUtil jwtUtil;
    /**
     * 新增分类
     *@author 徐佩
     *@date 2021/12/20 10:16
     *@param
     *@return java.lang.String
    */
    @Override
    public String addDir(Deployfile deployfile) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        Deployfile dbDeployfile1 = deployfileMapper.selectByPrimaryKey(deployfile.getParentdirguid());
        deployfile.setParentdirid(dbDeployfile1.getId());

        deployfile.setGuid(UUID.randomUUID().toString());
        deployfile.setCreateUser(userId);
        deployfileMapper.addDir(deployfile);
        return deployfile.getGuid();  /*返回自增id的值，返回值无作用，*/
    }

    /**
     * 编辑分类
     *@author 徐佩
     *@date 2021/12/20 10:17
     *@param
     *@return int
    */
    @Override
    public int editDir(Deployfile deployfile) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        deployfile.setUpdateUser(userId);
        return deployfileMapper.updateByPrimaryKeySelective(deployfile);
    }

    /**
     * 是否显示
     *@author 徐佩
     *@date 2021/12/20 10:26
     *@param
     *@return int
    */
    @Override
    public int setNodeIsshow(String guid, Boolean beDir) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        int changeIsShowValue;
        if(beDir) { /*目录*/
            int isshow = deployfileMapper.getDirIsShowValue(guid);
            changeIsShowValue = isshow-1;
            changeIsShowValue = Math.abs(changeIsShowValue); /*不显示0 --> 变成显示1*/ /*显示1 --> 变成不显示0*/
            /*更新两个表中的isshow值，目录、目录下的目录、目录下文件的显示状态*/

            List<String> dirIdList = this.getChildrenDirIdsById(guid);/*取该目录下所有子目录id*/
            dirIdList.add(guid); /*选中节点本身也需要包含进来*/

            // 2020/4/17 邓康欣 先注释掉该部分代码
            deployfileMapper.updateDirIsshowValue(dirIdList, changeIsShowValue,userId);
            dbHostedrecordsMapper.updateChildFileIsshowValue(dirIdList, changeIsShowValue,userId);
        }else { /*文件*/
            int isshow = dbHostedrecordsMapper.getFileIsShowValue(guid);
            changeIsShowValue = isshow-1;
            changeIsShowValue = Math.abs(changeIsShowValue); /*不显示0 --> 变成显示1*/ /*显示1 --> 变成不显示0*/
            /*只用更新文件表中的显示状态*/
            dbHostedrecordsMapper.updateFileIsshowValue(guid, changeIsShowValue,userId);
        }

        return changeIsShowValue;
    }

    @Override
    public List<String> deleteDir(String guid, Boolean beDir) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        List<String> fileIdList;
        if(beDir) { /*目录*/
            List<String> dirIdList = this.getChildrenDirIdsById(guid);/*取该目录下所有子目录id*/
            dirIdList.add(guid); /*选中节点本身也需要删除*/
            fileIdList = this.getFileIdsByDirId(dirIdList); /*取该目录下所有文件id*/

            if(dirIdList.size() > 0) {
                DbDeployfileExample example = new DbDeployfileExample();
                example.createCriteria().andGuidIn(dirIdList);
                 deployfileMapper.deleteByExample(example);
            }
            if(fileIdList.size() > 0) {
                DbHostedrecordsExample example = new DbHostedrecordsExample();
                example.createCriteria().andGuidIn(fileIdList);
                dbHostedrecordsMapper.deleteByExample(example);
                DbRecordChildrenExample example1 = new DbRecordChildrenExample();
                example1.createCriteria().andParentrecordguidIn(fileIdList);
                dbRecordChildrenMapper.deleteByExample(example1);
            }
        }else { /*文件*/
            fileIdList = new ArrayList<>();
            fileIdList.add(guid);
            DbHostedrecordsExample example = new DbHostedrecordsExample();
            example.createCriteria().andGuidIn(fileIdList);
            dbHostedrecordsMapper.deleteByExample(example);
            DbRecordChildrenExample example1 = new DbRecordChildrenExample();
            example1.createCriteria().andParentrecordguidIn(fileIdList);
            dbRecordChildrenMapper.deleteByExample(example1);
        }

        return this.getReturnFileIdList(fileIdList); /*前台删除地球上的标点需要的(isshow为1)ID集合,可能返回null*/
    }

    @Override
    public List<HashMap<String, Object>> getCountryList() {
        List<HashMap<String, Object>> returnData = deployfileMapper.getCountryList();
        returnData.get(0).put("selected",true); /*默认选中第一项，即全部*/
        return returnData;
    }

    @Override
    public HashMap<String, Object> getUtilInfoById(String guid, Boolean beDir) {
        HashMap<String,Object> returnHashMap = new HashMap<>();
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        if(beDir){ /*目录*/
            HashMap<String,Object> getDirInfo = deployfileMapper.getDirInfoById(guid,userId);
            /*代码重构，还原之前的数据组装格式，避免后续相关操作需要用到的数据没有*/
            HashMap<String,Object> filmap = new HashMap<>();
            filmap.put("name","#DBID");
            filmap.put("value","#"+getDirInfo.get("id"));
            filmap.put("group","文件属性");

            HashMap<String,Object> filmap1 = new HashMap<>();
            filmap1.put("name","所属部署");     // 目前是id
            String parentDirGUID = getDirInfo.get("ParentDirGUID").toString();
            if(!parentDirGUID.equals("hsfw-deployfile-00000000000000")) {  /*树的根目录的情况，即“部署数据”节点*/
                HashMap<String,Object> getParentDirInfo = deployfileMapper.getDirInfoById(parentDirGUID,userId);
                filmap1.put("value",getParentDirInfo.get("deployfilename"));
            }else {
                filmap1.put("value",null);
            }
            filmap1.put("group","文件属性");
            filmap1.put("editor","");

            HashMap<String,Object> filmap2 = new HashMap<>();
            filmap2.put("name","文件名");
            filmap2.put("value",getDirInfo.get("deployfilename"));
            filmap2.put("group","文件属性");
            filmap2.put("editor","");

            HashMap<String,Object> filmap3 = new HashMap<>();
            filmap3.put("name","版本号");
            filmap3.put("value",getDirInfo.get("FormatVersion"));
            filmap3.put("group","文件属性");
            filmap3.put("editor","");

            HashMap<String,Object> filmap4 = new HashMap<>();
            filmap4.put("name","数据起始有效期");
            filmap4.put("value",getDirInfo.get("ValidFrom"));
            filmap4.put("group","文件属性");
            filmap4.put("editor","");

            HashMap<String,Object> filmap5 = new HashMap<>();
            filmap5.put("name","数据终止有效期");
            filmap5.put("value",getDirInfo.get("ValidUntil"));
            filmap5.put("group","文件属性");
            filmap5.put("editor","");

            HashMap<String,Object> filmap6 = new HashMap<>();
            filmap6.put("name","文件全称");
            filmap6.put("value",getDirInfo.get("allName"));
            filmap6.put("group","文件属性");
            filmap6.put("editor","");

            HashMap<String,Object> filmap7 = new HashMap<>();
            filmap7.put("name","注释");
            filmap7.put("value",getDirInfo.get("Comments"));
            filmap7.put("group","文件属性");
            filmap7.put("editor","");
            List<HashMap<String, Object>> dirInfoDataList = new ArrayList<>();
            dirInfoDataList.add(filmap);
            dirInfoDataList.add(filmap1);
            dirInfoDataList.add(filmap2);
            dirInfoDataList.add(filmap3);
            dirInfoDataList.add(filmap4);
            dirInfoDataList.add(filmap5);
            dirInfoDataList.add(filmap6);
            dirInfoDataList.add(filmap7);
            returnHashMap.put("dirInfoData", dirInfoDataList);
        }else if(!beDir) { /*文件*/
            HashMap<String,Object> getFileInfo = dbHostedrecordsMapper.getFileInfoById(guid);

            HashMap<String,Object> filmap = new HashMap<>();
            filmap.put("name","#DBID");
            filmap.put("value",getFileInfo.get("id"));
            filmap.put("group","单元属性");
            filmap.put("type","");

            HashMap<String,Object> filmap1 = new HashMap<>();
            filmap1.put("name","所属类型ID");     // 目前时id
            filmap1.put("value",getFileInfo.get("Member_DBID"));
            filmap1.put("group","单元属性");
            filmap1.put("type","");

            HashMap<String,Object> filmap2 = new HashMap<>();
            filmap2.put("name","GUID");
            filmap2.put("value",getFileInfo.get("Member_GUID"));
            filmap2.put("group","单元属性");
            filmap2.put("type","");

            HashMap<String,Object> filmap3 = new HashMap<>();
            filmap3.put("name","类型");
            filmap3.put("value",getFileInfo.get("translate"));
            filmap3.put("group","单元属性");
            filmap3.put("type",getFileInfo.get("MemberType"));

            HashMap<String,Object> filmap4 = new HashMap<>();
            filmap4.put("name","单元名称");
            filmap4.put("value",getFileInfo.get("MemberName"));
            filmap4.put("group","单元属性");
            filmap4.put("type","text");
            filmap4.put("ctrlid","MemberName");

            HashMap<String,Object> filmap5 = new HashMap<>();
            filmap5.put("name","所属编组名");
            filmap5.put("value",getFileInfo.get("ParentGroupName"));
            filmap5.put("group","单元属性");
            filmap5.put("type","");

            HashMap<String,Object> filmap6 = new HashMap<>();
            filmap6.put("name","经度");
            filmap6.put("value",getFileInfo.get("Longitude"));
            filmap6.put("group","单元属性");
            filmap6.put("type","number");
            filmap6.put("ctrlid","Longitude");

            HashMap<String,Object> filmap7 = new HashMap<>();
            filmap7.put("name","纬度");
            filmap7.put("value",getFileInfo.get("Latitude"));
            filmap7.put("group","单元属性");
            filmap7.put("type","number");
            filmap6.put("ctrlid","Latitude");

            HashMap<String,Object> filmap8 = new HashMap<>();
            filmap8.put("name","海拔");
            filmap8.put("value",getFileInfo.get("Altitude"));
            filmap8.put("group","单元属性");
            filmap8.put("type","number");
            filmap8.put("ctrlid","Altitude");

            HashMap<String,Object> filmap9 = new HashMap<>();
            filmap9.put("name","挂载ID");     // 目前时id
            filmap9.put("value",getFileInfo.get("LoadoutID"));
            filmap9.put("group","单元属性");
            filmap9.put("type","");

            HashMap<String,Object> filmap10 = new HashMap<>();
            filmap10.put("name","方位角");
            filmap10.put("value",getFileInfo.get("Orientation"));
            filmap10.put("group","单元属性");
            filmap10.put("type","");
            filmap10.put("Member_DBGUID",getFileInfo.get("Member_DBGUID"));

            List<HashMap<String,Object>> fileInfoDataList = new ArrayList<>();
            fileInfoDataList.add(filmap);
            fileInfoDataList.add(filmap1);
            fileInfoDataList.add(filmap2);
            fileInfoDataList.add(filmap3);
            fileInfoDataList.add(filmap4);
            fileInfoDataList.add(filmap5);
            fileInfoDataList.add(filmap6);
            fileInfoDataList.add(filmap7);
            fileInfoDataList.add(filmap8);
            fileInfoDataList.add(filmap9);
            fileInfoDataList.add(filmap10);

            /*获得文件的单元列表*/
            HashMap<String,Object> unitData = dbRecordChildrenMapper.getUnitUnderFileById(guid);

            returnHashMap.put("unitData", unitData);
            returnHashMap.put("fileInfoData", fileInfoDataList);
        }
        return returnHashMap;
    }

    @Override
    public HashMap<String, Object> getDirEditInfoById(String guid) {
        return deployfileMapper.getDirEditInfoById(guid);
    }

    @Override
    public int updateByPrimaryKeySelective(DbHostedrecords record) {
        HttpServletRequest request1 = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = jwtUtil.getUserFromToken(request1).getAccount();
        record.setUpdateUser(userId);
        return dbHostedrecordsMapper.updateByPrimaryKeySelective(record);
    }
    /**
     * 手动添加获取详情
     *@author 徐佩
     *@date 2021/12/21 17:39
     *@param
     *@return java.util.Map<java.lang.String,java.lang.Object>
    */
    @Override
    public Map<String, Object> getDatagridDataList(String request) throws IOException {
//        HttpServletRequest request1 = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
//        String userId = jwtUtil.getUserFromToken(request1).getAccount();
        String userId = "admin";
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String,Object> requstMap = objectMapper.readValue(request, Map.class);
        Map<String, Object> map = new HashMap<>();
        int startPage = Integer.valueOf(requstMap.get("startPage").toString());
        int pageSize = Integer.valueOf(requstMap.get("pageSize").toString());
        String type = requstMap.get("type").toString();
        int isJX = Integer.valueOf(requstMap.get("isJX").toString());
        String searchName = requstMap.get("searchName").toString();
        int countryId = Integer.valueOf(requstMap.get("countryId").toString());

        String tableName = deployfileMapper.getTableName(type);
        Integer fromRecord = (startPage -1) * pageSize;
        List<HashMap<String,Object>> result = deployfileMapper.getDatagridDataList(fromRecord,pageSize,tableName.toUpperCase(), isJX, searchName, countryId,userId);
        Integer num  = deployfileMapper.getDatagridDataCount(fromRecord,pageSize,tableName, isJX, searchName, countryId,userId);
        map.put("data",result);
        map.put("number",num);
        return map;
    }

    /**
     * 添加设施
     *@author 徐佩
     *@date 2021/12/21 10:59
     *@param
     *@return java.lang.String
    */
    @Override
    public String insertSelective(DbHostedrecords record) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        record.setGuid(UUID.randomUUID().toString());
        /*2020/3/27 邓康欣 mozisever 需要用，随机生成一个*/
        record.setMember_guid(UUID.randomUUID().toString());
        /*根据guid，取目录的id*/
        Deployfile dbDeployfile = deployfileMapper.selectByPrimaryKey(record.getParentguid());
        record.setParentid(dbDeployfile.getId());
        record.setCreateUser(userId);
        dbHostedrecordsMapper.insertSelective(record);
        return record.getGuid();
    }

    /*2019/8/28 邓康欣 根据id获取目录下的所有子目录id  递归调用*/
    public List<String> getChildrenDirIdsById(String guid) {
        List<String> childrenCatagoryIds =  new ArrayList<>();
        List<String> middleList = deployfileMapper.getChildrenCatalogIdsById(guid);
        childrenCatagoryIds.addAll(middleList);
        for(String middleId : middleList) {
            childrenCatagoryIds.addAll(getChildrenDirIdsById(middleId)); /*递归调用，取该目录下所有dir的id*/
        }
        return childrenCatagoryIds;
    }

    /*2019/8/28 邓康欣 通过dirId集合取所有文件的id集合*/
    public List<String> getFileIdsByDirId(List<String> dirIds){
        DbHostedrecordsExample example = new DbHostedrecordsExample();
        example.createCriteria().andParentguidIn(dirIds);
        List<DbHostedrecords> dbHostedrecordsList = dbHostedrecordsMapper.selectByExample(example);
        List<String> childrenFileIds = new ArrayList<>();
        for(DbHostedrecords middleRecords : dbHostedrecordsList) {
            childrenFileIds.add(middleRecords.getGuid());
        }
        return childrenFileIds;
    }
    /*前台删除地球上的标点需要的ID集合,isshow为1*/
    public List<String> getReturnFileIdList(List<String> fileIdList) {
        List<String> returnFileIdList = new ArrayList<>();
        if(returnFileIdList.size() > 0){
            DbHostedrecordsExample example = new DbHostedrecordsExample();
            example.createCriteria().andGuidIn(fileIdList).andIsshowEqualTo(1);
            List<DbHostedrecords> middleList = dbHostedrecordsMapper.selectByExample(example);
            for(DbHostedrecords dbHostedrecords : middleList) {
                returnFileIdList.add(dbHostedrecords.getGuid());
            }
        }
        return returnFileIdList;
    }

    public void setDbRecordChildrenMapper(DbRecordChildrenMapper dbRecordChildrenMapper) {
        this.dbRecordChildrenMapper = dbRecordChildrenMapper;
    }

    public void setDbHostedrecordsMapper(DbHostedrecordsMapper dbHostedrecordsMapper) {
        this.dbHostedrecordsMapper = dbHostedrecordsMapper;
    }

    public void setDeployfileMapper(DeployfileMapper deployfileMapper) {
        this.deployfileMapper = deployfileMapper;
    }

    public DbRecordChildrenMapper getDbRecordChildrenMapper() {
        return dbRecordChildrenMapper;
    }

    public DbHostedrecordsMapper getDbHostedrecordsMapper() {
        return dbHostedrecordsMapper;
    }

    public DeployfileMapper getDeployfileMapper() {
        return deployfileMapper;
    }
}
