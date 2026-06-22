package com.hsfw.pmbasicdata.service.impl;

import com.hsfw.dbmodule.dao.ArmyDataDao;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dao.DeployDataDao;
import com.hsfw.dbmodule.dao.base.DeleteBasicDataDao;
import com.hsfw.dbmodule.dao.base.InsertBasicDataDao;
import com.hsfw.dbmodule.dao.base.UpdateBasicDataDao;
import com.hsfw.dbmodule.entity.base.BaseentitydirDo;
import com.hsfw.dbmodule.entity.base.IconsetinfoDO;
import com.hsfw.pmbasicdata.utils.BaseUtil;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.pmbasicdata.service.TreeDataService;
import com.hsfw.pmbasicdata.utils.GlobalFinalData;
import com.hsfw.pmbasicdata.utils.SingleVolBasicData;
import com.hsfw.pmbasicdata.utils.TableConfigData;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 邓康欣
 * @date 20200918
 * @description 左侧树的相关操作和军标的相关操作
 * */
@Service
public class TreeDataServiceImpl implements TreeDataService {

    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    InsertBasicDataDao insertBasicDataDao;
    @Autowired
    UpdateBasicDataDao updateBasicDataDao;
    @Autowired
    DeleteBasicDataDao deleteBasicDataDao;
    @Autowired
    SingleVolBasicData singleVolBasicData;
    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    ArmyDataDao armyDataDao;
    @Autowired
    DeployDataDao deployDataDao;

    /**
     * 基础数据
     * */
    String base = "base";
    /**
     * 实体类型的key
     * */
    String entitytype = "entitytype";
    /**
     * 排序值的key
     * */
    String ordernum = "ordernum";
    /**
     * 值的key
     * */
    String value = "value";

    /**
     * 配置对象
     * */
    private static TableConfigData configData = TableConfigData.getInstance();

    @Override
    public List<HashMap<String, Object>> getTreeMenuByNodeID(String nodeId, String ifNodeAll,String treeType) {
        return singleVolBasicData.getTreeMenuByNodeID(nodeId, ifNodeAll, treeType);
    }


    /**
     * @author 邓康欣
     * @date 20200824
     * @description 增加节点
     * @param parentId 选中的父节点
     * @param treeName 新增节点的名称
     * @param entityType 实体类型
     * @param comments 新增节点的备注
     * @return 左侧树新增节点
     */
    @Override
    public Boolean addTreeNode(Integer parentId, String treeName,String entityType,String defaultType,String defaultCategory, String comments) {
        BaseentitydirDo baseentitydirDo = new BaseentitydirDo();
        // 取当前时间
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String createTime = df.format(System.currentTimeMillis());
        baseentitydirDo.setCreatetime(createTime);
        // 获取当前登陆的用户名
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
//        String userName = jwtUtil.getUserFromToken(request).getUserName();
        String userName = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userName = jwtUtil.getUserFromToken(request).getUserName();
        }
        //20201217 Ly 新增时校验是否在同级目录下存在相同的名称
        List<HashMap<String,Object>> mapList=getBasicDataDao.getEntityDir(treeName,null,null,parentId+"");
        if(mapList!=null&&mapList.size()>0)
        {
            throw new RuntimeException("新增失败,同级目录下名称不能重复");
        }
        baseentitydirDo.setCreateby(userName);
        baseentitydirDo.setCreateby(userName);
        baseentitydirDo.setDirname(treeName);
        baseentitydirDo.setParentid(parentId);
        //2020-12-16 Ly 添加默认类型和默认类别
        baseentitydirDo.setDefaultType(defaultType);
        baseentitydirDo.setDefaultCategory(defaultCategory);
        baseentitydirDo.setComments(comments);

        // 获取实体类型、最大排序值
        HashMap<String, Object> dirData = getBasicDataDao.getBaseDirDataById(parentId);
        //2020-12-16 Ly 父节点实体类型不为空时，取父节点的实体类型，为空时取传过来的实体类型
        if(dirData.get(entitytype)!=null &&!"".equals(String.valueOf(dirData.get(entitytype))))
        {
            baseentitydirDo.setEntitytype(String.valueOf(dirData.get(entitytype)));
        }else if(StringUtils.isNotBlank(entityType)){
            baseentitydirDo.setEntitytype(entityType);
        }
        // 取表中同父节点最大ordernum值，+1
        Integer orderNum = Integer.valueOf(String.valueOf(dirData.get(ordernum))) + 1;
        baseentitydirDo.setOrdernum(orderNum);

        Integer insertDo = insertBasicDataDao.insertBaseDirData(baseentitydirDo);
        if (insertDo == 1) {
            return true;
        }
        return false;
    }

    /**
     * @author 邓康欣
     * @date 20200825
     * @description 左侧树修改节点名称和备注
     * @param id
     * @return 修改节点成功与否
     */
    @Override
    public Boolean editTreeNode(Integer id, String treeName,String defaultType,String defaultCategory, String comments) {
        BaseentitydirDo baseentitydirDo = new BaseentitydirDo();
        //2020-12-17 更新时校验是否在同级目录下存在相同的名称
        List<HashMap<String,Object>> mapList=getBasicDataDao.getEntityDir(null,id+"",null,null);
        if(mapList!=null&&mapList.size()>0)
        {
            String parentId=mapList.get(0).get("ParentId")+"";
            List<HashMap<String ,Object>> mapList1=getBasicDataDao.getEntityDir(treeName,null,null,parentId);
            if(mapList1!=null&&mapList1.size()>0)
            {
                for (int i=0 ;i<mapList1.size();i++)
                {
                    String id1=mapList1.get(i).get("ID")+"";
                    if(!(id+"").equals(id1))
                    {
                        throw new RuntimeException("更新失败，同级目录下存在相同的名称");
                    }
                }
            }
        }else
        {
            throw new RuntimeException("传入的ID有误");
        }

        baseentitydirDo.setId(id);
        baseentitydirDo.setDirname(treeName);
        baseentitydirDo.setDefaultType(defaultType);
        baseentitydirDo.setDefaultCategory(defaultCategory);
        baseentitydirDo.setComments(comments);
        int updateDo = updateBasicDataDao.updateTreeNode(baseentitydirDo);
        if (updateDo == 1) {
            return true;
        }
        return false;
    }

    /**
     * @author 邓康欣
     * @date 20200825
     * @description 根据id删除节点及其子节点
     * @param id 删除节点的编号
     * @return 删除节点成功与否
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteTreeNode(Integer id) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        // 取节点及节点下所有节点的guid集合，组装成以逗号分割的字符串
        List<String> allChildIdList = singleVolBasicData.getNodeAllChildren(base, String.valueOf(id),userId);
        allChildIdList.add(String.valueOf(id));
        String allIdStr = BaseUtil.convertListToString(allChildIdList);

        //子节点下挂的实体之后
        int num=
        getBasicDataDao.getEntityTableNum(allIdStr,"dataaircraft",null,null,null,userId,null)+
        getBasicDataDao.getEntityTableNum(allIdStr,"dataship",null,null,null,userId,null)+
        getBasicDataDao.getEntityTableNum(allIdStr,"datasubmarine",null,null,null,userId,null)+
        getBasicDataDao.getEntityTableNum(allIdStr,"datasatellite",null,null,null,userId,null)+
        getBasicDataDao.getEntityTableNum(allIdStr,"datafacility",null,null,null,userId,null)+
        getBasicDataDao.getEntityTableNum(allIdStr,"dataweapon",null,null,null,userId,null);
        if(num>0)
        {
            throw new RuntimeException("删除失败，当前目录或子目录下存在实体数据");
        }
        // 删除左侧节点时，把和它关联的实体/组件数据的ParentId更新为上级节点
      /*  Map<String, Object> treeData = getBasicDataDao.getOneTreeDataById(id);
        updateBasicDataDao.updateDirParentId(GlobalFinalData.tableMap.get(String.valueOf(treeData.get(entitytype)).toLowerCase()),
                Integer.valueOf(String.valueOf(treeData.get("parentid"))),
                allIdStr);*/

        int deleteDo = deleteBasicDataDao.deleteTreeNodeByIds(allIdStr);
        if (deleteDo >= 1) {
            return true;
        }
        return false;
    }

    /**
     * @author 邓康欣
     * @date 20200826
     * @description 根据id获取节点的详情信息
     * @param id 节点的编号
     * @return 类型为HashMap<String, Object>的详情信息
     */
    @Override
    public HashMap<String, Object> getNodeDetailInfo(Integer id) {
        HashMap<String, Object> returnMap = new HashMap<>();
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        String userId = "admin";
        Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
        if(isOpen == 1){
            userId = jwtUtil.getUserFromToken(request).getAccount();
        }
        returnMap.put("tableHead", GlobalFinalData.overallTableHeadData);

        // 根据id取节点的所有相关数据
        HashMap<String, String> nodeData = getBasicDataDao.getBaseTreeDataById(id);
        // 根据entitytype获取表名
        String tableName = GlobalFinalData.tableMap.get(nodeData.get(entitytype).toLowerCase());
        // 把表名的中文翻译放入进去
        nodeData.put("translate", configData.getTableNameData().get(tableName).get("translate"));
        // 所有子分类的个数、包含所有的实体个数，这两个数据需要单独计算出值
        // 取节点及节点下所有节点的id集合
        List<String> allChildIdList = singleVolBasicData.getNodeAllChildren(base, String.valueOf(id),userId);
        Integer categoryNum = allChildIdList.size();
        allChildIdList.add(String.valueOf(id));
        String allIdStr = BaseUtil.convertListToString(allChildIdList);
        // 国家和名称的筛选这里用不着
        Integer entityNum = getBasicDataDao.getEntityTableNum(allIdStr, tableName, "", null, null,userId,null);

        // 拼接数据
        List<Map<String, String>> dataList = GlobalFinalData.treeDetailColumnList;
        dataList.forEach(eachData -> {
            String columnname = eachData.get("columnname");
            if (nodeData.containsKey(columnname)) {
                eachData.put(value, nodeData.get(columnname));
            } else {
                if ("categorynum".equalsIgnoreCase(columnname)) {
                    // 所有子分类的个数
                    eachData.put(value, String.valueOf(categoryNum));
                } else if ("entitynum".equalsIgnoreCase(columnname)) {
                    // 包含所有的实体个数
                    eachData.put(value, String.valueOf(entityNum));
                } else {
                    eachData.put(value, "");
                }
            }
        });

        returnMap.put("tableData", dataList);
        return returnMap;
    }

    /**
     * @author 邓康欣
     * @date 20200826
     * @description 左侧树修改节点排序，上/下移
     * @param id 选中的节点编号
     * @param parentId 选中节点的父节点编号
     * @param moveSignal 操作信号值，1代表上移，-1代表下移
     * @return 修改节点排序成功与否
     */
    @Override
    public Boolean editTreeNodeOrder(Integer id, Integer parentId, Integer moveSignal) {
        Integer newOrderNum = null, oldOrderNum = null, changeId = null;

        List<HashMap<String, Object>> allChildData = getBasicDataDao.getBaseTreeMenuByNodeId(String.valueOf(parentId));
        for (int i=0; i<allChildData.size(); i++) {
            if (allChildData.get(i).get("guid").equals(id)) {
                oldOrderNum = Integer.valueOf(String.valueOf(allChildData.get(i).get(ordernum)));
                if (moveSignal == 1) {
                    // 上移
                    newOrderNum = Integer.valueOf(String.valueOf(allChildData.get(i-1).get(ordernum)));
                    changeId = Integer.valueOf(String.valueOf(allChildData.get(i-1).get("guid")));
                } else if (moveSignal == -1) {
                    // 下移
                    newOrderNum = Integer.valueOf(String.valueOf(allChildData.get(i+1).get(ordernum)));
                    changeId = Integer.valueOf(String.valueOf(allChildData.get(i+1).get("guid")));
                }
            }
        }

        if (null != newOrderNum && null != oldOrderNum && null != changeId) {
            int editDo = updateBasicDataDao.updateTreeNodeOrder(id, newOrderNum, changeId, oldOrderNum);
            if (editDo == 1) {
                return true;
            }
        }
        return false;
    }

    /**
     * @author 邓康欣
     * @date 20200827
     * @description 获取军标类别数据组装成前台树结构
     * @return 类型为List<HashMap<String, String>>的军标类别数据
     */
    @Override
    public List<HashMap<String, String>> getIconTreeData() {
        List<HashMap<String, String>> treeData = getBasicDataDao.getIconCategory();
        return treeData;
    }

    /**
     * @author 邓康欣
     * @date 20200827
     * @param type 军标分类
     * @description 根据军标分类获取该分类下所有军标信息
     * @return 类型为List<HashMap<String, Object>>的军标数据
     */
    @Override
    public List<HashMap<String, Object>> getIconDataByType(String type) {
        List<HashMap<String, Object>> list = new ArrayList<>();
        //需要处理达梦数据库获取图片，修改成这样
        List<IconsetinfoDO> iconData = getBasicDataDao.getIconDataByType(type);
        for(int i =0 ; i < iconData.size() ; i++){
            HashMap<String, Object> map = new HashMap<>();
            map.put("id",iconData.get(i).getId());
            map.put("icontype",iconData.get(i).getIconType());
            map.put("type",iconData.get(i).getType());
            map.put("iconimage",Base64.encodeBase64String(iconData.get(i).getImage()));
            map.put("iconexplain",iconData.get(i).getIconExplain());
            map.put("isrotative",iconData.get(i).getIsRotative());
            list.add(map);
        }
        return list;
    }

    /**
     * @author 邓康欣
     * @date 20200827
     * @param iconType 军标编号
     * @description 根据军标编号删除军标
     * @return 是否删除成功
     */
    @Override
    public Boolean delIconDataByIcontype(String iconType) {
        int b = deleteBasicDataDao.delIconDataByIcontype(iconType);
        if (b == 1) {
            return true;
        }

        return false;
    }

    /**
     * @author 邓康欣
     * @date 20200828
     * @param iconType 军标编号
     * @param iconexplain 军标名称
     * @param type 军标类型
     * @param isrotative 是否转向
     * @param iconimage 军标图片
     * @description 根据军标编号更新军标信息
     * @return 是否编辑成功
     */
    @Override
    public Boolean updateIconDataByIcontype(String iconType, String iconexplain, String type, Boolean isrotative, String iconimage) {
        int b = 0;
        try {
            byte[] img = Base64.decodeBase64(iconimage.toString().trim());
            b = updateBasicDataDao.updateIconDataByIcontype(iconType, iconexplain, type, isrotative, img);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (b == 1) {
            return true;
        }

        return false;
    }

    /**
     * @author 邓康欣
     * @date 20200828
     * @param iconType 军标编号
     * @param iconexplain 军标名称
     * @param type 军标类型
     * @param isrotative 是否转向
     * @param iconimage 军标图片
     * @description 新增军标数据
     * @return 是否新增成功
     */
    @Override
    public Boolean addIconData(String iconType, String iconexplain, String type, Boolean isrotative, String iconimage) {
        int b = 0;
        // 通过根据军标编号取军标图片判断该军标编号是否存在，存在则向前台给出提示信息
        int icontypeIsExist = getBasicDataDao.getIcontypeIsExist(iconType);
        if (icontypeIsExist == 0) {
            try {
                byte[] img = Base64.decodeBase64(iconimage.toString().trim());
                b = insertBasicDataDao.insertIconData(iconType, iconexplain, type, isrotative, img);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (b == 1) {
                return true;
            }

            return false;
        } else {
            throw new RuntimeException("已存在相同的军标编号，请重新输入");
        }
    }
}
