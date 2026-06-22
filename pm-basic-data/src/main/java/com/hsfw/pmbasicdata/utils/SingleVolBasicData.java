package com.hsfw.pmbasicdata.utils;

import com.hsfw.dbmodule.dao.ArmyDataDao;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dao.DeployDataDao;
import com.hsfw.dbmodule.dao.common.BattleEtreeNode;
import com.hsfw.dbmodule.dao.deploy.DbHostedrecordsMapper;
import com.hsfw.pmbasicdata.service.GetBasicDataService;
import com.hsfw.pmbasicdata.service.TreeDataService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;

/**
 * 主要提供通用方法——对于树的数据获取
 */

@Component
public class SingleVolBasicData {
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
    String dataweaponrecord = "dataweaponrecord";
    String enumloadoutmissionprofile = "enumloadoutmissionprofile";

    private final Logger log = LoggerFactory.getLogger(SingleVolBasicData.class);

    @Autowired
    GetBasicDataService basicDataService;
    @Autowired
    TreeDataService treeDataService;

    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    ArmyDataDao armyDataDao;
    @Autowired
    DeployDataDao deployDataDao;
    @Autowired
    private DbHostedrecordsMapper dbHostedrecordsMapper;
    //基础数据树形菜单缓存
    private List<HashMap<String, Object>> baseTreeMenuList;
    //部队编制树形菜单缓存
    private List<HashMap<String, Object>> armyTreeMenuList;
    //部署数据树形菜单缓存
    private List<HashMap<String, Object>> deployTreeMenuList;
    private String baseTreeType="base";
    private String armyTreeType="army";
    private String deployTreeType="deploy";
    /**
     * 卫星轨道
     * */
    private String orbit = "orbit";

    private static volatile SingleVolBasicData singleVolDictionary;

    private SingleVolBasicData() {
    }

    public static SingleVolBasicData getInstance() {
        if (singleVolDictionary == null) {
            synchronized (SingleVolBasicData.class) {
                if (singleVolDictionary == null) {
                    singleVolDictionary = new SingleVolBasicData();
                }
            }
        }
        return singleVolDictionary;
    }

    public List<HashMap<String, Object>> gettreeMenuAll(String treeType) {
        List<HashMap<String, Object>> res=new ArrayList<>();
        if (baseTreeType.equals(treeType)) {
            if (baseTreeMenuList == null) {
                baseTreeMenuList = treeDataService.getTreeMenuByNodeID("-1", "INIT",baseTreeType);
                res=baseTreeMenuList;
            }else {
                res=baseTreeMenuList;
            }
        }else if (armyTreeType.equals(treeType)) {
            if (armyTreeMenuList == null) {
                armyTreeMenuList = treeDataService.getTreeMenuByNodeID("hsfw-battleframedir-0000000001", "INIT",armyTreeType);
                res=armyTreeMenuList;
            }else {
                res=armyTreeMenuList;
            }
        }else if (deployTreeType.equals(treeType)) {
            if (deployTreeMenuList == null) {
                deployTreeMenuList = treeDataService.getTreeMenuByNodeID("hsfw-deployfile-00000000000001", "INIT",deployTreeType);
                res=deployTreeMenuList;
            }else {
                res=deployTreeMenuList;
            }
        }
        log.info("已经初始化树形菜单数据");
        return res;
    }

    public List<HashMap<String, Object>> refreshTreeMenuAll(String treeType) {
        List<HashMap<String, Object>> resTree=new ArrayList<>();
        if (baseTreeType.equals(treeType)){
            baseTreeMenuList = treeDataService.getTreeMenuByNodeID("-1", "INIT",baseTreeType);
            resTree=baseTreeMenuList;
        }else if (armyTreeType.equals(treeType)){
            armyTreeMenuList = treeDataService.getTreeMenuByNodeID("hsfw-battleframedir-0000000001", "INIT",armyTreeType);
            resTree=armyTreeMenuList;
        }else if (deployTreeType.equals(treeType)){
            deployTreeMenuList = treeDataService.getTreeMenuByNodeID("hsfw-deployfile-00000000000001", "INIT",deployTreeType);
            resTree=deployTreeMenuList;
        }
        log.info("已经刷新树形菜单数据");
        return resTree;
    }

    public List<HashMap<String, Object>> getTreeMenuByNodeID(String nodeId, String ifNodeAll,String treeType) {
        if ("YES".equals(ifNodeAll)) {
            return gettreeMenuAll(treeType);
        } else if ("INIT".equals(ifNodeAll)) {
            return getAllNode(nodeId, "YES",treeType);
        } else if ("REFRESH".equals(ifNodeAll)) {
            return refreshTreeMenuAll(treeType);
        } else {
            return getAllNode(nodeId, ifNodeAll,treeType);
        }
    }

    private List<HashMap<String, Object>> getAllNode(String nodeId, String ifNodeAll,String treeType) {
        List<HashMap<String, Object>> res = new ArrayList<>();
        // 2020/4/23 邓康欣 根据不同的树类型取树数据，”base“-基础数据，”army“-部队编制，”deploy“-部署数据
        if (baseTreeType.equalsIgnoreCase(treeType)) {
            res = getBasicDataDao.getBaseTreeMenuByNodeId(nodeId);
        }else if (orbit.equalsIgnoreCase(treeType)) {
            // 20201016 邓康欣 "-3"为前端的卫星轨道节点的key值，这里“5”为表baseentitydir中Satellite对应的的ID值，卫星轨道左侧树数由baseentitydir中卫星目录数据+卫星数据
            if ("-3".equalsIgnoreCase(nodeId)) {
                nodeId = "5";
            }
            Pattern p = Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$");
            Boolean b = p.matcher(nodeId.replace("'","")).matches();
            if(!b){
                res = getBasicDataDao.getBaseTreeMenuByNodeId(nodeId);
            }else{
                res = getBasicDataDao.getBaseTreeMenuByNodeId1(nodeId);
            }

            res.addAll(getBasicDataDao.getOrbitTreeMenuByNodeId(nodeId));
        } else if (armyTreeType.equalsIgnoreCase(treeType)) {
            res = armyDataDao.getArmyTreeMenuByNodeId(nodeId);
        } else if (deployTreeType.equalsIgnoreCase(treeType)) {
             res = deployDataDao.getDeployTreeOfDFMenuByNodeId(nodeId);
            for (int j = 0; j <res.size(); j++) {
                res.get(j).put("beDir",true);
            }
             List<HashMap<String, Object>>  list =  deployDataDao.getDeployTreeOfHRMenuByNodeId(nodeId);
            for (int i = 0; i <list.size(); i++) {
                list.get(i).put("beDir",false);
            }
            res.addAll(list);
        }
        if ("YES".equals(ifNodeAll)) {
            for (HashMap<String, Object> map : res) {
                map.put("children", getAllNode(map.get("guid").toString(), "YES",treeType));
            }
        }
        return res;
    }
    /**
     * @date 20200426
     * @author 邓康欣
     * @description 根据nodeId取该节点下所有的子节点、孙子节点、孙孙子节点...的guid集合
     */
    public List<String> getNodeAllChildren(String treeType, String nodeId, String userId) {
        List<String> allNodeIdList = new ArrayList<>();
        if (baseTreeType.equalsIgnoreCase(treeType)) {
            Pattern p = Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$");
            Boolean b = p.matcher(nodeId.replace("'","")).matches();
//            Boolean b = nodeId.contains("-");
            if(!b){
                allNodeIdList = getBasicDataDao.getChildIdListByParentIdList(nodeId,userId);
            }else{
                allNodeIdList = getBasicDataDao.getChildIdListByParentIdList1(nodeId,userId);
            }
        } else if (armyTreeType.equalsIgnoreCase(treeType)) {
            allNodeIdList = armyDataDao.getChildIdListByParentIdList(nodeId);
        } else if (deployTreeType.equalsIgnoreCase(treeType)) {
            allNodeIdList = deployDataDao.getChildDirIdListByParentIdList(nodeId);
        }

        if (!allNodeIdList.isEmpty()) {
            String allNodeIdStr = BaseUtil.convertListToString(allNodeIdList);
            allNodeIdList.addAll(getNodeAllChildren(treeType, allNodeIdStr,userId));
        }
        return allNodeIdList;
    }

    /**
     * @author 邓康欣
     * @date 20200903
     * @description 根据表名生成特定规则的guid
     * @param tableName 表名
     * @param dbid id编号
     * @return guid
     */
    public String generateGuid(String tableName, Integer dbid) {
        String entityGuid = null;
        if (datasensor.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-datasensor-", dbid, 14);
        } else if (datacomm.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-datacomm-", dbid, 16);
        } else if (datapropulsion.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-datapropulsion-", dbid, 10);
        } else if (datawarhead.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-datawarhead-", dbid, 13);
        } else if (datamagazine.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-datamagazine-", dbid, 12);
        } else if (dataloadout.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-dataloadout-", dbid, 13);
        } else if (datamount.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-datamount-", dbid, 15);
        } else if (dataaircraft.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-dataaircraft-", dbid, 12);
        } else if (dataship.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-dataship-", dbid, 16);
        } else if (datasubmarine.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-datasubmarine-", dbid, 11);
        } else if (datafacility.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-datafacility-", dbid, 12);
        } else if (datasatellite.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-datasatellite-", dbid, 11);
        } else if (dataweapon.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-dataweapon-", dbid, 14);
        } else if (dataweaponrecord.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("hsfw-dataweaponrecord-", dbid, 11);
        } else if (enumloadoutmissionprofile.equalsIgnoreCase(tableName)) {
            entityGuid = BaseUtil.LPADForJava("604caf51-f60d-4e52-9b81-", dbid, 12);
        }

        return entityGuid;
    }

    public void setOrbit(String orbit) {
        this.orbit = orbit;
    }

    public void setDeployTreeType(String deployTreeType) {
        this.deployTreeType = deployTreeType;
    }

    public void setArmyTreeType(String armyTreeType) {
        this.armyTreeType = armyTreeType;
    }

    public void setBaseTreeType(String baseTreeType) {
        this.baseTreeType = baseTreeType;
    }

    public void setDeployTreeMenuList(List<HashMap<String, Object>> deployTreeMenuList) {
        this.deployTreeMenuList = deployTreeMenuList;
    }

    public void setArmyTreeMenuList(List<HashMap<String, Object>> armyTreeMenuList) {
        this.armyTreeMenuList = armyTreeMenuList;
    }

    public void setBaseTreeMenuList(List<HashMap<String, Object>> baseTreeMenuList) {
        this.baseTreeMenuList = baseTreeMenuList;
    }

    public void setDbHostedrecordsMapper(DbHostedrecordsMapper dbHostedrecordsMapper) {
        this.dbHostedrecordsMapper = dbHostedrecordsMapper;
    }

    public String getOrbit() {
        return orbit;
    }

    public String getDeployTreeType() {
        return deployTreeType;
    }

    public String getArmyTreeType() {
        return armyTreeType;
    }

    public String getBaseTreeType() {
        return baseTreeType;
    }

    public List<HashMap<String, Object>> getDeployTreeMenuList() {
        return deployTreeMenuList;
    }

    public List<HashMap<String, Object>> getArmyTreeMenuList() {
        return armyTreeMenuList;
    }

    public List<HashMap<String, Object>> getBaseTreeMenuList() {
        return baseTreeMenuList;
    }

    public DbHostedrecordsMapper getDbHostedrecordsMapper() {
        return dbHostedrecordsMapper;
    }

    public Logger getLog() {
        return log;
    }




}
