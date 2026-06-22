package com.hsfw.dbmodule.dao.efficiencyAnaly.ExperimentalDesign;

import com.hsfw.dbmodule.entity.efficiencyAnaly.ExperimentalDesign.AreaManageZone;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface AreaManageZoneDao {
    /**
     * 新增区域
     *@author xupei
     *@date 2023/3/20 11:12
     *@param
     *@return java.lang.Integer
     */
    Integer insertAreaManageZone(AreaManageZone areaManageZone);
    /**
     * 查询区域
     *@author xupei
     *@date 2024/9/21 10:41
     *@param
     *@return java.util.List<java.util.Map<java.lang.String,java.lang.Object>>
     */
    List<Map<String,Object>> queryAreaManageZones(AreaManageZone areaManageZone);
}
