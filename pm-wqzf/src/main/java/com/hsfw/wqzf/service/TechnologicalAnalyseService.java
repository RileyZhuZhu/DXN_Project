package com.hsfw.wqzf.service;

import java.util.Map;
import java.util.Set;

import com.hsfw.dbmodule.vo.wqzf.TechnologicalVo;

/**
 * @title 技术点服务接口
 * @description 定义技术点相关的业务操作
 * @author huangyy
 * @date 2025年12月12日
 * @version 1.0
 */
public interface TechnologicalAnalyseService {
    /**
     * @title 技术点对比分析
     * @description 对比多个技术点的指标得分
     * @param vo 技术点对比分析参数
     * @return 技术点对比分析结果（柱形图）
     */
    Map<String, Object> technologicalAnalysis(TechnologicalVo vo);

    /**
     * @title 计算技术点-创新水平、成熟度、新增点
     * @description 计算多个技术点的指标得分
     * @param dataList 技术点数据列表
     * @return 技术点指标得分（创新水平、成熟度、新增点）
     */
    Map<String, String> getTechnologicalMap(Set<String> dataList);
}
