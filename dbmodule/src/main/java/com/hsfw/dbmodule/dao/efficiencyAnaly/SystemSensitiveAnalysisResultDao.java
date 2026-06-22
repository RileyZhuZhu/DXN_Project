package com.hsfw.dbmodule.dao.efficiencyAnaly;


import com.hsfw.dbmodule.entity.efficiencyAnaly.EstimateSystem;
import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemSensitiveAnalysisResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

@Mapper
public interface SystemSensitiveAnalysisResultDao {


    int updateSystemSensitiveAnalysisResult(@Param("id") Integer id, @Param("score") BigDecimal score);


    int insertSystemSensitiveAnalysisResult(SystemSensitiveAnalysisResult systemSensitiveAnalysisResult);

    int deleteSystemSensitiveAnalysisResult(EstimateSystem estimateSystem);


}
