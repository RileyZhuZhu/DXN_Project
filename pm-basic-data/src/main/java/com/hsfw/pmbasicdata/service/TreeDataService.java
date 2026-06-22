package com.hsfw.pmbasicdata.service;

import java.util.HashMap;
import java.util.List;

/**
 * @author 邓康欣
 * @date 20200918
 * @description 左侧树的相关操作和军标的相关操作
 * */
public interface TreeDataService {
    /**
     * @author 邓康欣
     * @date 20200828
     * @param nodeId 节点编号
     * @param ifNodeAll 是否获取全部节点
     * @param treeType 树类型
     * @description 获取左侧树的树节点数据
     * @return 类型为List<HashMap<String,Object>>的树节点数据
     */
    List<HashMap<String,Object>> getTreeMenuByNodeID(String nodeId,String ifNodeAll,String treeType);
    /**
     * @author 邓康欣
     * @date 20200824
     * @description 增加节点
     * @param parentId 选中的父节点
     * @param treeName 新增节点的名称
     * @param comments 新增节点的备注
     * @return 左侧树新增节点
     */
    Boolean addTreeNode(Integer parentId, String treeName, String entityType,String defaultType,String defaultCategory,String comments);
    /**
     * @author 邓康欣
     * @date 20200825
     * @description 左侧树修改节点名称/排序
     * @param id
     * @param treeName 新增节点的名称
     * @param comments 新增节点的备注
     * @return 修改节点成功与否
     */
    Boolean editTreeNode(Integer id, String treeName, String defaultType,String defaultCategory,String comments);
    /**
     * @author 邓康欣
     * @date 20200825
     * @description 根据id删除节点及其子节点
     * @param id 删除节点的编号
     * @return 删除节点成功与否
     */
    Boolean deleteTreeNode(Integer id);
    /**
     * @author 邓康欣
     * @date 20200826
     * @description 根据id获取节点的详情信息
     * @param id 节点的编号
     * @return 类型为HashMap<String, Object>的详情信息
     */
    HashMap<String, Object> getNodeDetailInfo(Integer id);
    /**
     * @author 邓康欣
     * @date 20200826
     * @description 左侧树修改节点排序，上/下移
     * @param id 选中的节点编号
     * @param parentId 选中节点的父节点编号
     * @param moveSignal 操作信号值，1代表上移，-1代表下移
     * @return 修改节点排序成功与否
     */
    Boolean editTreeNodeOrder(Integer id, Integer parentId, Integer moveSignal);

    /**
     * @author 邓康欣
     * @date 20200827
     * @description 获取军标类别数据组装成前台树结构
     * @return 类型为List<HashMap<String, String>>的军标类别数据
     */
    List<HashMap<String, String>> getIconTreeData();
    /**
     * @author 邓康欣
     * @date 20200827
     * @param type 军标分类
     * @description 根据军标分类获取该分类下所有军标信息
     * @return 类型为List<HashMap<String, Object>>的军标数据
     */
    List<HashMap<String, Object>> getIconDataByType(String type);
    /**
     * @author 邓康欣
     * @date 20200827
     * @param iconType 军标编号
     * @description 根据军标编号删除军标
     * @return 是否删除成功
     */
    Boolean delIconDataByIcontype(String iconType);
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
    Boolean updateIconDataByIcontype(String iconType, String iconexplain, String type, Boolean isrotative, String iconimage);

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
    Boolean addIconData(String iconType, String iconexplain, String type, Boolean isrotative, String iconimage);
}
