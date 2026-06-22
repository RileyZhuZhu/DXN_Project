package com.hsfw.dbmodule.dao.efficiencyAnaly;

import com.hsfw.dbmodule.entity.efficiencyAnaly.SystemAnalysisOfCredibility;

import java.util.List;

public interface SystemAnalysisOfCredibilityDao {

    int insert(SystemAnalysisOfCredibility systemAnalysisOfCredibility);

    List<SystemAnalysisOfCredibility> selectByPrimaryKey(SystemAnalysisOfCredibility systemAnalysisOfCredibility);

    int updateByPrimaryKey(SystemAnalysisOfCredibility systemAnalysisOfCredibility);

    SystemAnalysisOfCredibility selectByEstimateSystemId(SystemAnalysisOfCredibility systemAnalysisOfCredibility);
}
