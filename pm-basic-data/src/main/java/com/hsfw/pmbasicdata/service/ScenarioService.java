package com.hsfw.pmbasicdata.service;

import com.hsfw.dbmodule.entity.ScenarioContent;
import com.hsfw.dbmodule.entity.ScenarioSearchParam;
import com.hsfw.dbmodule.entity.base.ScenarioActiveUnits;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.HashMap;
import java.util.List;

public interface ScenarioService {

    /**
     * @description 取想定的类别数据
     * @date 20200609
     * @author 邓康欣
     * @return 格式为List<HashMap<String, String>>的想定类别数据
     * */
    List<HashMap<String,String>> getScenarioTypeData();
    /**
     * @description 根据想定类别ID取一系列的下拉框数据，组装成前端需要的map格式
     * @date 20200609
     * @author 邓康欣
     * @param typeCode 想定类别ID
     * @return 格式为HashMap<String, Object>的下拉框数据
     * */
    HashMap<String, Object> getDropdownDataByTypeId(String typeCode);
    /**
     * @description 根据搜索条件和分页参数获取想定数据
     * @date 20200610
     * @author 邓康欣
     * @param scenarioSearchParam 想定搜索信息
     * @param startPage 开始页
     * @param pageSize 每页条数
     * @return 格式为List<HashMap<String, String>>的想定数据
     * */
    HashMap<String, Object>  getScenarioData(ScenarioSearchParam scenarioSearchParam, Integer startPage, Integer pageSize);
    /**
     * @author 邓康欣
     * @date 20200201
     * @description 根据id获取特定一条想定数据的详情信息
     * @param id 想定编号
     * @return 想定数据的详情信息
     * */
    HashMap<String, Object> getScenarioDetail(Integer id);
    /**
     * @description 根据搜索条件和分页参数获取想定数据
     * @date 20200610
     * @author 王哲禹
     * @param scenarioSearchParam 想定搜索信息
     * @param content 想定长文本信息
     * @return boolean
     * */
    boolean updateScenario(ScenarioSearchParam scenarioSearchParam, ScenarioContent content);

    /**
     * @description 根据搜索条件和分页参数获取想定数据
     * @date 20200610
     * @author 王哲禹
     * @param ids 删除主键id
     * @return boolean
     * */
    boolean deleteScenario(String ids);

    /**
     * @description 导入时上传的文件
     * @date 20200610
     * @author 王哲禹
     * @param oo 读取的文件内容
     * @return boolean
     * */
    boolean saveFileUpload(ScenarioSearchParam param, ScenarioContent content, MultipartFile[] oo, HttpServletRequest request) throws Exception;

    /**
     * @description 导出时上传的文件
     * @date 20200611
     * @author 王哲禹
     * @param uploadFile 读取的文件内容
     * @return zip文件
     * */
    File exportFile(List<String> uploadFile);

    /**
     * @description 分类添加
     * @date 20200615
     * @author 王哲禹
     * @param typeOption typeOption
     * @param typeName typeName
     * @return boolean
     * */
    boolean classificationAdd(String typeOption,String typeName);

    /**
     * @description 分类编辑
     * @date 20200615
     * @author 王哲禹
     * @param typeOption typeOption
     * @param typeName typeName
     * @param typeCode typeCode
     * @return boolean
     * */
    boolean classificationUpdate(String typeOption,String typeName,String typeCode);

    /**
     * @description 分类删除
     * @date 20200615
     * @author 王哲禹
     * @param typeOption typeOption
     * @param typeCode typeCode
     * @return boolean
     * */
    boolean classificationDelete(String typeOption,String typeCode);

    /**
     * @author 邓康欣
     * @date 20201023
     * @description 增加节点
     * @param treeName 新增节点的名称
     * @return 想定类别左侧树新增节点成功与否
     */
    Boolean addTypeNode(String treeName);
    /**
     * @author 邓康欣
     * @date 20201023
     * @description 想定类别左侧树修改节点名称
     * @param id 选中的节点编号
     * @param treeName 编辑节点的名称
     * @return 修改节点成功与否
     */
    Boolean editTypeNode(Integer id, String treeName);
    /**
     * @author 邓康欣
     * @date 20201023
     * @description 根据id删除想定类别左侧树节点及其子节点
     * @param id 删除节点的编号
     * @return 删除节点成功与否
     */
    Boolean deleteTypeNode(Integer id);

    /**
     * 获取活动单元及作战编成数据
     *@author 徐佩
     *@date 2022/12/21 20:26
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.base.ScenarioActiveUnits>
     */
    List<ScenarioActiveUnits> queryActiveUntis (ScenarioActiveUnits ScenarioActiveUnits);
}
