package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorMeanValue;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface SystemIndicatorMeanValueDao {
    /**
     * 新增
     *@author 徐佩
     *@date 2022/12/29 17:06
     *@param
     *@return int
    */
    int insert(SystemIndicatorMeanValue systemIndicatorMeanValue);

    /**
     * 查询
     *@author 徐佩
     *@date 2022/12/29 17:07
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicatorMeanValue>
    */
    List<SystemIndicatorMeanValue> selectByPrimaryKey(SystemIndicatorMeanValue systemIndicatorMeanValue);

    /**
     *修改
     *@author 徐佩
     *@date 2022/12/29 17:07
     *@param
     *@return int
    */
    int update(SystemIndicatorMeanValue systemIndicatorMeanValue);

    List<Map<String,Object>> selectMaxAndMinValue(@Param("experId") String experId,@Param("templateLineId") String templateLineId,@Param("estimateSystemId") String estimateSystemId,@Param("nodeKey") String nodeKey);
}
