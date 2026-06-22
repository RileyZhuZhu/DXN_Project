package com.hsfw.dbmodule.dao.efficiencyAnaly;

import cn.hutool.core.map.CaseInsensitiveMap;
import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicator;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BasicIndicatorsDao {
    /**
     * 校验SQL
     *
     * @param sqlStatement
     * @return
     * @author Ly
     * @DATE 2020-12-31
     */
    List<CaseInsensitiveMap<String, Object>> runSqlStatement(@Param("sqlStatement") String sqlStatement);

    /**
     * 新增指标
     *
     * @param systemIndicator
     * @return
     * @author Ly
     * @DATE 2020-12-31
     */
    Integer insertIndicator(SystemIndicator systemIndicator);

    /**
     * 更新指标
     *
     * @param systemIndicator
     * @return
     * @author Ly
     * @DATE 2020-12-31
     */
    Integer updateIndicator(SystemIndicator systemIndicator);

    /**
     * 查询指标
     *
     * @param systemIndicator
     * @return
     * @author Ly
     * @DATE 2021-01-04
     */
    List<SystemIndicator> selectIndicator(SystemIndicator systemIndicator);
    /**
     * 查询固定指标
     *@author 徐佩
     *@date 2022/10/8 14:40
     *@param
     *@return java.util.List<com.hsfw.dbmodule.entity.efficiencyAnaly.SystemIndicator>
    */
    List<SystemIndicator> selectFixedIndicator(SystemIndicator systemIndicator);

    Integer deleteIndicator(@Param("id") String id);
    /**
      * 根据分组删除指标
      *@author xupei
      *@date 2024/1/18 10:02
      *@param
      *@return int
    */
    int deleteIndicatorBygroup(@Param("id") int id);
}
