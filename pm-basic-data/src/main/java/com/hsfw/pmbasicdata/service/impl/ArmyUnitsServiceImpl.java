package com.hsfw.pmbasicdata.service.impl;


import com.hsfw.dbmodule.dao.armyUnits.ArmyUnitsDao;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dao.base.ImportDao;
import com.hsfw.dbmodule.dao.base.UpdateBasicDataDao;
import com.hsfw.dbmodule.dto.armyUnits.BattleFrameArmDto;
import com.hsfw.dbmodule.dto.armyUnits.EntityDataDto;
import com.hsfw.dbmodule.entity.armyUnits.BattleFrameArm;
import com.hsfw.dbmodule.entity.armyUnits.BattleFrameDir;
import com.hsfw.dbmodule.entity.armyUnits.EntityData;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.ArmyUnitsService;
import com.hsfw.pmbasicdata.utils.BaseUtil;
import com.hsfw.pmbasicdata.utils.GlobalFinalData;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

@Service

public class ArmyUnitsServiceImpl implements ArmyUnitsService {

    @Autowired
    ArmyUnitsDao armyUnitsDao;
    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    UpdateBasicDataDao updateBasicDataDao;
    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    ImportDao importDao;

    /**
     * 是否设置数据分区，映射配置文件中的设置
     * */
    private String setDataGapValue;
    /**
     * 获取目录节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @Override
    public List<BattleFrameDir> getArmyTreeMenu(BattleFrameDir battleFrameDir) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        battleFrameDir.setCreateUser(userId);
        return armyUnitsDao.getArmyTreeMenu(battleFrameDir);
    }

    /**
     * 获取编制数据
     *
     * @param battleFrameArmDto
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @Override
    public Map<String, Object> getArmyData(BattleFrameArmDto battleFrameArmDto) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
//        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
//        if(isOpen == 1){
//            userId = jwtUtil.getUserFromToken(request).getAccount();
//        }
        Map<String, Object> returnMap = new HashMap<>();
        List<String> allNodeIdList = new ArrayList<>();
        allNodeIdList.add(battleFrameArmDto.getParentGuid());
        allNodeIdList.addAll(getNodeAllChildren(allNodeIdList));
        battleFrameArmDto.setParentGUIDList(allNodeIdList);
        battleFrameArmDto.setFromRecord((battleFrameArmDto.getStartPage() - 1) * battleFrameArmDto.getPageSize());
        battleFrameArmDto.setCreateUser(userId);
        battleFrameArmDto.setUpdateUser(userId);
        List<BattleFrameArm> list = armyUnitsDao.getArmyData(battleFrameArmDto);
        for (BattleFrameArm a : list){
            a.setPath(getAllParentNames(a.getParentId()));
        }
        returnMap.put("info", list);
        returnMap.put("num", armyUnitsDao.getArmyDataCount(battleFrameArmDto));
        return returnMap;
    }
    // 取编制列
    private String getAllParentNames(Integer id){
        List<String> arr = new ArrayList<>();
        this.getAllParentByID(arr,id);
        return StringUtils.join(arr,"->");
    }
    // 根据ID取其所有编制路径
    private void getAllParentByID(List<String> arr,Integer id){
        BattleFrameDir dir = armyUnitsDao.selectByPrimaryKey(id);
        if(dir.getId().equals(1)){
            return;
        }else {
            getAllParentByID(arr,dir.getParentId());
            arr.add(dir.getName());
        }
    }

    /**
     * 新增编制目录节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @Override
    public boolean insertArmyTreeNode(BattleFrameDir battleFrameDir) {
        String userName = "";
        String userId = "";
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            if (jwtUtil.getUserFromToken(request) != null) {
                userName = jwtUtil.getUserFromToken(request).getUserName();
                userId = jwtUtil.getUserFromToken(request).getAccount();
            }
        }else{
            userId = "admin";
            userName = "超级管理员";
        }
        Boolean setDataGap = Boolean.parseBoolean(setDataGapValue);
        if (setDataGap) {
            String isAoutIncrement = importDao.selectIsAoutIncrement("BATTLEFRAMEDIR");
            // 客户用的情况——id从两百万开始自增
            updateBasicDataDao.updateIdAutoColumnValue("BATTLEFRAMEDIR", 2000000,isAoutIncrement==null?"":"1");
        }
        // 编制和基础数据不同，GUID不论设置数据分区与否都随机生成
        battleFrameDir.setGuid(UUID.randomUUID().toString());
        battleFrameDir.setCreateTime((new Date()).toString());
        battleFrameDir.setOrderNum(this.getNewOrderNum(battleFrameDir.getParentGuid()));

        if (battleFrameDir.getParentId() == null) {
            throw new RuntimeException("parentId不能为空");
        }
        if (battleFrameDir.getName() == null || battleFrameDir.getName().equals("")) {
            throw new RuntimeException("节点名称不能为空");
        }

        BattleFrameDir battleFrameDir1 = new BattleFrameDir();
        //根据父ID和名称查询，看同级目录下是否重复
        battleFrameDir1.setParentGuid(battleFrameDir.getParentGuid());
        battleFrameDir1.setName(battleFrameDir.getName());
        battleFrameDir1.setCreateUser(userId);
        List<BattleFrameDir> battleFrameDirList = armyUnitsDao.getArmyTreeMenu(battleFrameDir1);
        if (battleFrameDirList != null && battleFrameDirList.size() > 0) {
            throw new RuntimeException("同级目录下名称不能重复！");
        }
        battleFrameDir.setCreateBy(userName);
        battleFrameDir.setCreateUser(userId);
        armyUnitsDao.insertArmyTreeNode(battleFrameDir);

        return true;
    }

    /**
     * @author 邓康欣
     * @date 20210121
     * @description 取个排序号
     * @param parentGUID 父节点GUID
     * @return 新增节点的排序号
     */
    public int getNewOrderNum(String parentGUID){
        Integer getOrder = armyUnitsDao.selectMaxOrderNumByParentGUID(parentGUID);
        if(getOrder == null) {
            // 父节点文件下无子节点的情况
            getOrder = 1;
        }else {
            getOrder += 1;
        }
        return getOrder;
    }

    /**
     * @author 邓康欣
     * @date 20210125
     * @description 左侧树修改节点排序，上/下移
     * @param guid 选中的节点编号
     * @param parentGUID 选中节点的父节点编号
     * @param moveSignal 操作信号值，1代表上移，-1代表下移
     * @return 修改节点排序成功与否
     */
    @Override
    public Boolean updateTreeNodeOrder(String guid, String parentGUID, Integer moveSignal) throws Exception {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        Integer newOrderNum = null, oldOrderNum = null;
        String changeGUID = null;
        // 根据父节点GUID获取同级所有的节点
        BattleFrameDir parentDir = new BattleFrameDir();
        parentDir.setParentGuid(parentGUID);
        parentDir.setCreateUser(userId);
        List<BattleFrameDir> dirs = armyUnitsDao.getArmyTreeMenu(parentDir);
        for (int i = 0; i < dirs.size(); i++) {
            BattleFrameDir eachDir = dirs.get(i);
            if (eachDir.getGuid().equals(guid)) {
                // 找到当前节点对象
                oldOrderNum = eachDir.getOrderNum();
                if (moveSignal == 1) {
                    // 上移，获取同级上一个树节点信息
                    BattleFrameDir targetDir = dirs.get(i-1);
                    newOrderNum = targetDir.getOrderNum();
                    changeGUID = targetDir.getGuid();
                } else if (moveSignal == -1) {
                    // 下移，获取同级下一个树节点信息
                    BattleFrameDir targetDir = dirs.get(i+1);
                    newOrderNum = targetDir.getOrderNum();
                    changeGUID = targetDir.getGuid();
                }
            }
        }

        if (null != newOrderNum && null != oldOrderNum && null != changeGUID) {
            int editDo = armyUnitsDao.updateTreeNodeOrder(guid, newOrderNum, changeGUID, oldOrderNum,userId);
            if (editDo == 1) {
                return true;
            }
        } else {
            // 同级上/下一个树节点获取失败，报异常
            throw new RuntimeException("数据错误，无上级节点或者下级节点");
        }

        return false;
    }
    /**
     * 更新编制目录节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @Override
    public boolean updateArmyTreeNode(BattleFrameDir battleFrameDir) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        if (battleFrameDir.getGuid() == null) {
            throw new RuntimeException("guid不能为空");
        }
        if (battleFrameDir.getName() == null || battleFrameDir.getName().equals("")) {
            throw new RuntimeException("节点名称不能为空");
        }
        BattleFrameDir battleFrameDir1 = new BattleFrameDir();
        battleFrameDir1.setGuid(battleFrameDir.getGuid());
        battleFrameDir1.setCreateUser(userId);
        List<BattleFrameDir> battleFrameDirList = armyUnitsDao.getArmyTreeMenu(battleFrameDir1);

        if (battleFrameDirList == null || battleFrameDirList.size() == 0) {
            throw new RuntimeException("节点不存在");

        }
        Integer parentId=battleFrameDirList.get(0).getParentId();
        battleFrameDir1.setGuid(null);
        battleFrameDir1.setName(battleFrameDir.getName());
        battleFrameDir1.setParentId(parentId);
        battleFrameDirList = armyUnitsDao.getArmyTreeMenu(battleFrameDir1);
        if (battleFrameDirList != null && battleFrameDirList.size() > 0) {
            if (!battleFrameDirList.get(0).getGuid().equals(battleFrameDir.getGuid())) {
                throw new RuntimeException("同级目录下名称不能重复！");
            }
        }
        battleFrameDir1.setUpdateUser(userId);
        armyUnitsDao.updateArmyTreeNode(battleFrameDir);
        return true;
    }

    /**
     * 删除编制目录节点
     *
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @Override
    public boolean deleteArmyTreeNode(BattleFrameDir battleFrameDir) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        if (battleFrameDir.getGuid() == null || battleFrameDir.getGuid().equals("")) {
            throw new RuntimeException("guid 不能为空！");
        }
        List<String> allNodeIdList = new ArrayList<>();
        // 修改为GUID，因为主键为GUID
        allNodeIdList.add(battleFrameDir.getGuid());
        allNodeIdList.addAll(getNodeAllChildren(allNodeIdList));
        BattleFrameArmDto battleFrameArmDto = new BattleFrameArmDto();
        battleFrameArmDto.setParentGUIDList(allNodeIdList);
        battleFrameArmDto.setCreateUser(userId);
        Integer num = armyUnitsDao.getArmyDataCount(battleFrameArmDto);
        if (!num.equals(0)) {
            throw new RuntimeException("存在编制数据不能删除");
        } else {
            armyUnitsDao.deleteArmyTreeNode(allNodeIdList,userId);
        }
        return true;
    }

    /**
     * 新增部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @Override
    public boolean insertArmyData(BattleFrameArm battleFrameArm) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        String isAoutIncrement = importDao.selectIsAoutIncrement("BATTLEFRAMEARM");
        //获取最大ID，生成guid
        Integer maxId = getBasicDataDao.getMaxId("BATTLEFRAMEARM") + 1;
        updateBasicDataDao.updateIdAutoColumnValue("BATTLEFRAMEARM", maxId,isAoutIncrement==null?"":"1");
        String entityGuid = BaseUtil.LPADForJava("hsfw-battleframearm-", maxId, 10);
        battleFrameArm.setGuid(entityGuid);

        if (battleFrameArm.getParentId() == null) {
            throw new RuntimeException("parentId不能为空");
        }

        if (battleFrameArm.getArmName() == null || battleFrameArm.getArmName().equals("")) {
            throw new RuntimeException("节点名称不能为空");
        }
        if (battleFrameArm.getArmCount() == null || battleFrameArm.getArmCount().equals("") || battleFrameArm.getArmCount() <= 0) {
            battleFrameArm.setArmCount(1);
        }
        if (battleFrameArm.getArmType() == null || battleFrameArm.getArmType().equals("")) {
            throw new RuntimeException("类型不能为空");
        }
        if (!"Aircraft".equals(battleFrameArm.getArmType()) &&
                !"Ship".equals(battleFrameArm.getArmType()) &&
                !"Submarine".equals(battleFrameArm.getArmType()) &&
                !"Facility".equals(battleFrameArm.getArmType()) &&
                !"Satellite".equals(battleFrameArm.getArmType()) &&
                !"Weapon".equals(battleFrameArm.getArmType())) {
            throw new RuntimeException("类型有误");
        }
        if (battleFrameArm.getArmId() == null || battleFrameArm.getArmId().equals("")) {
            throw new RuntimeException("armId不能为空");
        }
        if (battleFrameArm.getArmGuid() == null || battleFrameArm.getArmGuid().equals("")) {
            throw new RuntimeException("armGuid不能为空");
        }


        //根据父id，查询父guid
        BattleFrameDir battleFrameDir1 = new BattleFrameDir();
        battleFrameDir1.setId(battleFrameArm.getParentId());
        List<BattleFrameDir> battleFrameDirList = armyUnitsDao.getArmyTreeMenu(battleFrameDir1);
        if (battleFrameDirList == null || battleFrameDirList.size() == 0) {
            throw new RuntimeException("parentId有误");
        } else {
            battleFrameArm.setParentGuid(battleFrameDirList.get(0).getGuid());
        }
        //根据父ID和名称查询，看同级目录下是否重复
        BattleFrameArm battleFrameArm1 = new BattleFrameArm();
        battleFrameArm1.setParentId(battleFrameArm.getParentId());
        battleFrameArm1.setArmName(battleFrameArm1.getArmName());
        List<BattleFrameArm> battleFrameArmList = armyUnitsDao.getArmyDataById(battleFrameArm1);

        if (battleFrameArmList != null && battleFrameArmList.size() > 0) {
            throw new RuntimeException("同级目录下编制名称不能重复！");
        }
        battleFrameArm.setCreateUser(userId);
        armyUnitsDao.insertArmyData(battleFrameArm);

        return true;

    }

    /**
     * 更新部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @Override
    public boolean updateArmyData(BattleFrameArm battleFrameArm) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        if (battleFrameArm.getArmName() == null
                || "".equals(battleFrameArm.getArmName())) {

            throw new RuntimeException("编制名称不能为空");
        }
        if (battleFrameArm.getId() == null || "".equals(battleFrameArm.getId())) {
            throw new RuntimeException("id不能为空");
        }
        if (battleFrameArm.getArmCount() == null || "".equals(battleFrameArm.getArmCount())) {
            throw new RuntimeException("编制数量不能为空");
        }

        BattleFrameArm battleFrameArm1 = new BattleFrameArm();
        battleFrameArm1.setId(battleFrameArm.getId());
        battleFrameArm1.setCreateUser(userId);
        List<BattleFrameArm> battleFrameArmList = armyUnitsDao.getArmyDataById(battleFrameArm1);
        if (battleFrameArmList == null || battleFrameArmList.size() == 0) {
            throw new RuntimeException("id有误");
        }
        battleFrameArm1.setParentId(battleFrameArmList.get(0).getParentId());
        battleFrameArm1.setArmName(battleFrameArm.getArmName());
        battleFrameArm1.setId(null);
        battleFrameArmList = armyUnitsDao.getArmyDataById(battleFrameArm1);
        if (battleFrameArmList != null
                && battleFrameArmList.size() > 0) {
            if (!battleFrameArm.getId().equals(battleFrameArmList.get(0).getId())) {
                throw new RuntimeException("同级目录下编制名称不能重复！");
            }
        }
        battleFrameArm.setUpdateUser(userId);
        armyUnitsDao.updateArmyData(battleFrameArm);
        return true;
    }

    /**
     * 删除部队编制数据
     *
     * @param battleFrameArm
     * @return
     * @author Ly
     * @DATE 2021-01-12
     */
    @Override
    public boolean deleteArmyData(BattleFrameArm battleFrameArm) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        if (battleFrameArm.getId() == null || "".equals(battleFrameArm.getId())) {
            throw new RuntimeException("id不能为空");
        }
        battleFrameArm.setCreateUser(userId);
        armyUnitsDao.deleteArmyData(battleFrameArm);
        return true;
    }

    /**
     * 分页查询六大实体数据
     *
     * @param entityDataDto
     * @return
     * @author Ly
     * @DATE 2021-01-13
     */
    @Override
    public Map<String, Object> getEntityData(EntityDataDto entityDataDto) {
        Map<String, Object> returnMap = new HashMap<>();
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        entityDataDto.setCreateUser(userId);
        entityDataDto.setFromRecord((entityDataDto.getStartPage() - 1) * entityDataDto.getPageSize());
        List<EntityData> entityDataList = armyUnitsDao.getEntityData(entityDataDto);
        if("Weapon".equals(entityDataDto.getType())){
            for (int i = 0; i < entityDataList.size(); i++) {
                String operatorCountrys = entityDataList.get(i).getCountryId();
                String[] countryNameList = getBasicDataDao.getWeaponCountryNames(operatorCountrys);
                entityDataList.get(i).setOperatorCountry(org.apache.commons.lang.StringUtils.join(countryNameList, ","));
            }
        }

        returnMap.put("info", entityDataList);
        returnMap.put("num", armyUnitsDao.getEntityDataCount(entityDataDto));
        return returnMap;
    }

    /**
     * @param battleFrameDir
     * @return
     * @author Ly
     * @DATE 2021-01-15
     */
    @Override
    public Map<String, Object> getArmyDetailData(BattleFrameDir battleFrameDir) {
        Map<String, Object> returnMap = new HashMap<>();
        List<String> listNode = new ArrayList<>();
        listNode.add(battleFrameDir.getGuid());
        List<BattleFrameDir> battleFrameDirList = armyUnitsDao.getArmyTreeMenu(battleFrameDir);
        if (battleFrameDirList == null || battleFrameDirList.size() == 0) {
            return null;
        } else {
            battleFrameDir = battleFrameDirList.get(0);
            List<String> allNodeList = getNodeAllChildren(listNode);
            listNode.addAll(allNodeList);
            // 返回数据格式错误，修改
            returnMap.put("tableHead", GlobalFinalData.overallTableHeadData);
            List<Map<String, String>> dataList = GlobalFinalData.armyTreeDetailColumnList;
            for (int i = 0; i < dataList.size(); i++) {
                Map<String, String> eachData = dataList.get(i);

                String columnName = eachData.get("columnname");
                if ("dirname".equals(columnName)) {
                    eachData.put("value", battleFrameDir.getName());
                } else if ("comments".equals(columnName)) {
                    eachData.put("value", battleFrameDir.getComments());
                } else if ("createby".equals(columnName)) {
                    eachData.put("value", battleFrameDir.getCreateBy());
                } else if ("createtime".equals(columnName)) {
                    eachData.put("value", battleFrameDir.getCreateTime());
                } else if ("categorynum".equals(columnName)) {
                    eachData.put("value", String.valueOf(allNodeList.size()));
                } else if ("equiptypenum".equals(columnName)) {
                    eachData.put("value", String.valueOf(armyUnitsDao.getArmyTypeNum(listNode)));
                } else if ("equipnum".equals(columnName)) {
                    eachData.put("value", String.valueOf(armyUnitsDao.getArmyEquipSum(listNode)));
                }
            }

            returnMap.put("tableData", dataList);
        }
        return returnMap;
    }

    /**
     * 根据nodeId 循环查询所有子节点
     *
     * @param nodeId
     * @return
     * @author Ly
     * @DATE 2020-01-12
     */
    public List<String> getNodeAllChildren(List<String> nodeId) {
        List<String> allNodeIdList = new ArrayList<>();
        allNodeIdList = armyUnitsDao.getChildIdListByIdList(nodeId);
        if (!allNodeIdList.isEmpty()) {

            allNodeIdList.addAll(getNodeAllChildren(allNodeIdList));
        }
        return allNodeIdList;
    }





    public void setSetDataGapValue(String setDataGapValue) {
        this.setDataGapValue = setDataGapValue;
    }

    public String getSetDataGapValue() {
        return setDataGapValue;
    }
}
