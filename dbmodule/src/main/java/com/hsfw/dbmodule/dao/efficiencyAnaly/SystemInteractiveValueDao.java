package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemInteractiveValue;

import java.util.List;
import java.util.Map;

public interface SystemInteractiveValueDao {
    /**
     * 新增
     *@author 徐佩
     *@date 2022/12/29 17:06
     *@param
     *@return int
     */
    int insert(SystemInteractiveValue systemInteractiveValue);

    /**
     * 查询
     *@author 徐佩
     *@date 2022/12/29 17:07
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorMeanValue>
     */
    List<SystemInteractiveValue> selectByPrimaryKey(SystemInteractiveValue systemInteractiveValue);

    /**
     *修改
     *@author 徐佩
     *@date 2022/12/29 17:07
     *@param
     *@return int
     */
    int update(SystemInteractiveValue systemInteractiveValue);

    List<Map<String,Object>> selectSystemInteractiveValueList(SystemInteractiveValue systemInteractiveValue);
    /**
     * 查询表头
     *@author 徐佩
     *@date 2023/1/3 14:05
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    Map<String,Object> selectSystemInteractiveValueList1(SystemInteractiveValue systemInteractiveValue);
    /**
     * 查询均值
     *@author 徐佩
     *@date 2023/1/3 15:01
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
    */
    List<Map<String,Object>> selectInteractiveValueList(SystemInteractiveValue systemInteractiveValue);
    /**
     * 查询均值
     *@author 徐佩
     *@date 2023/1/3 15:01
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> selectInteractiveValueList1(SystemInteractiveValue systemInteractiveValue);
    /**
     * 查询参数最大个数
     *@author 徐佩
     *@date 2023/1/3 15:01
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    Integer selectInteractiveValueCount(SystemInteractiveValue systemInteractiveValue);
}
