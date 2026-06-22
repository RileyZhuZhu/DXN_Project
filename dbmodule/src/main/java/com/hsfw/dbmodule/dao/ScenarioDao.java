package com.hsfw.dbmodule.dao;

import com.hsfw.dbmodule.entity.ScenarioContent;
import com.hsfw.dbmodule.entity.ScenarioMission;
import com.hsfw.dbmodule.entity.ScenarioSearchParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Mapper
@Repository
public interface ScenarioDao {
    /**
     * @description 获取想定类别信息
     * @date 20200609
     * @author 邓康欣
     * @return 格式为List<HashMap<Integer, String>>的想定类别信息
     * */
    List<HashMap<String, String>> getScenarioTypeData(@Param("userId") String userId);
    /**
     * @description 获取想定运行时间下拉框数据
     * @date 20200609
     * @author 邓康欣
     * @return 格式为List<HashMap<Integer, String>>的想定运行时间下拉框数据
     * */
    List<HashMap<String, String>> getRuntimeDataByTypeCode(String typeCode);
    /**
     * @description 获取想定规模下拉框数据
     * @date 20200609
     * @author 邓康欣
     * @return 格式为List<HashMap<Integer, String>>的想定规模下拉框数据
     * */
    List<HashMap<String, String>> getScaleDataByTypeCode(String typeCode);
    /**
     * @description 获取想定年代下拉框数据
     * @date 20200609
     * @author 邓康欣
     * @return 格式为List<HashMap<Integer, String>>的想定年代下拉框数据
     * */
    List<HashMap<String, String>> getYearDataByTypeCode(String typeCode);
    /**
     * @description 获取作战样式下拉框数据
     * @date 20200609
     * @author 邓康欣
     * @return 格式为List<HashMap<Integer, String>>的作战样式下拉框数据
     * */
    List<HashMap<String, Object>> getWarTypeDataByTypeCode(String typeCode,@Param("userId") String userId);

    Map<String,Object> getWarTypeByTypeCode(@Param("ids")List<String> ids);
    /**
     * @description 获取想定来源下拉框数据
     * @date 20200609
     * @author 邓康欣
     * @return 格式为List<HashMap<Integer, String>>的想定来源下拉框数据
     * */
    List<HashMap<String, Object>> getSourceDataByTypeCode(String typeCode,@Param("userId") String userId);
    /**
     * @description 根据筛选条件获取想定详细数据，含分页功能
     * @date 20200609
     * @author 邓康欣
     * @return 格式为List<HashMap<Integer, String>>的想定详细数据
     * */
    List<HashMap<String, Object>> getScenarioData(@Param("searchParam") ScenarioSearchParam scenarioSearchParam,
                                                   @Param("startPage") int startPage,
                                                   @Param("pageNum") int pageNum,@Param("userId") String userId);
    /**
     * 获取查询调节下总条数
     * @param scenarioSearchParam
     * @return
     */
    int getScenarioDataNum(@Param("searchParam") ScenarioSearchParam scenarioSearchParam);

    /**
     * @description 编辑想定信息
     * @date 20200609
     * @author 王哲禹
     * @return int
     * */
    int updateScenarById(@Param("scenarioSearchParam")ScenarioSearchParam scenarioSearchParam);
    /**
     * @author 邓康欣
     * @date 20210202
     * @description 想定长文本信息
     * @param content 想定长文本对象
     * @return 更新影响行数
     * */
    Integer updateScenarioContentById(ScenarioContent content);
    /**
      * 更新想定文件
      *@author xupei
      *@date 2023/6/8 10:42
      *@param
      *@return java.lang.Integer
    */
    Integer updateScenStreamById(ScenarioContent content);
    /**
     * @description 删除想定信息
     * @date 20200609
     * @author 王哲禹
     * @return int
     * */
    int deleteScenarById(@Param("ids")List<String> ids,@Param("userId") String userId);

    /**
     * @description 取想定文件内容
     * @date 20200617
     * @author 邓康欣
     * @param scenarioID 想定id集合
     * @return List<ScenarioContent>类型的想定信息集合
     * */
    List<ScenarioContent> getScenarioContentByIds(@Param("scenarioID")List<String> scenarioID,@Param("userId") String userId);

    /**
     * @description 导出时文件
     * @date 20200609
     * @author 王哲禹
     * @return int
     * */

    int insertScenario(ScenarioSearchParam scenarioSearchParam);

    /**
     * @description 插入不同类型
     * @date 20200615
     * @author 王哲禹
     * @return int
     * */
    int insertScenarioType(@Param("tableName")String tableName,@Param("typeName")String typeName,@Param("userId")String userId);

    /**
     * @description 编辑不同类型
     * @date 20200615
     * @author 王哲禹
     * @return int
     * */
    int updateScenarioType(@Param("tableName")String tableName,@Param("typeName")String typeName,@Param("typeCode")String typeCode,@Param("userId")String userId);

    /**
     * @description 查询不同类型是否存在
     * @date 20200615
     * @author 王哲禹
     * @return int
     * */
    int selectIsExistsType(@Param("statusType")String statusType,@Param("typeCode")String typeCode);

    /**
     * @description 删除分类
     * @date 20200615
     * @author 王哲禹
     * @return int
     * */
    int deleteScenarioType(@Param("tableName")String tableName,@Param("ids")List<String> strings,@Param("userId")String userId);

    /**
     * @description 插入想定内容表数据
     * @date 20200616
     * @author 邓康欣
     * @param content 想定内容
     * @return Integer
     * */
    Integer insertScenarioContent(ScenarioContent content);
    /**
     * @description 根据表名和typeName取typeCode值
     * @date 20200616
     * @author 邓康欣
     * @param tableName 表名
     * @param typeName 类型名
     * @return String
     * */
    String getTypecode(@Param("tableName")String tableName, @Param("typeName")String typeName);

    /**
     * @author 邓康欣
     * @date 20201023
     * @description 增加节点
     * @param typeName 新增节点的名称
     * @return 想定类别左侧树新增节点成功与否
     */
    Integer insertTypeNode(@Param("typeName") String typeName,@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20201023
     * @description 想定类别左侧树修改节点名称
     * @param id 选中的节点编号
     * @param typeName 编辑节点的名称
     * @return 修改节点成功与否
     */
    Integer updateTypeNode(@Param("id") Integer id, @Param("typeName") String typeName,@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20201023
     * @description 根据id删除想定类别左侧树节点及其子节点
     * @param id 删除节点的编号
     * @return 删除节点成功与否
     */
    Integer deleteTypeNode(@Param("id") Integer id,@Param("userId") String userId);
    /**
     * @author 邓康欣
     * @date 20201023
     * @description 判断是否有想定在该类别下
     * @param id 想定类别节点的typeCode
     * @return 是否存在想定在该类别下
     */
    //Integer typeNodeIsUsed(@Param("id") Integer id);
    //2020-12-10 Ly 修改返回类型
    List<Map<String,Object>> typeNodeIsUsed(@Param("id") Integer id);
    /**
     * @author Ly
     * @date 2020-12-08
     * 根据类型查询是否存在
     * @param typeName
     * @return
     */
    Map<String,Object> selectTypeNodeByName(@Param("typeName")String typeName,@Param("userId")String userId);

    Integer getSumScenarioType(@Param("userId")String userId);

    /**
     * @author 邓康欣
     * @date 20210203
     * @description 插入想定任务信息
     * @param missions 选中的节点编号
     * @return 影响行数
     */
    Integer insertMissionData(@Param("missions")List<ScenarioMission> missions);
    /**
     * @author 邓康欣
     * @date 20210203
     * @description 根据想定id获取想定任务数据
     * @param id 想定id
     * @return 想定任务数据
     */
    List<ScenarioMission> selectMissionDataById(Integer id);

    String selectScenarioOfGridfsid(@Param("ScenarioId") String ScenarioId);
    /**
      *查询作战任务及作战任务id
      *@author xupei
      *@date 2023/5/8 11:05
      *@param
      *@return java.util.List<com.hsfw.dbmodule.entity.ScenarioMission>
    */
    List<ScenarioMission> selectMissionInfo(ScenarioMission scenarioMission);
}
