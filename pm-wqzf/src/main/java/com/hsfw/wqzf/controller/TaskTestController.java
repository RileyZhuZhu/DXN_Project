package com.hsfw.wqzf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hsfw.dbmodule.dao.wqzf.EnergyTechnologicalDao;
import com.hsfw.dbmodule.entity.wqzf.EnergyTechnological;
import com.hsfw.dbmodule.vo.wqzf.TechnologicalVo;
import com.hsfw.wqzf.service.TechnologicalAnalyseService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * @title 定时任务测试控制器
 * @description 用于测试定时任务的执行
 * @author hyy
 * @time 2026-05-27
 */
@RestController
@RequestMapping("/wqzf/task")
@Api(tags = "定时任务测试接口")
public class TaskTestController {
    private static final Logger log = LoggerFactory.getLogger(TaskTestController.class);

    @Autowired
    private EnergyTechnologicalDao energyTechnologicalDao;

    @Autowired
    private TechnologicalAnalyseService technologicalAnalyseService;

    /**
     * @title 测试技术点分析定时任务
     * @description 手动触发技术点分析定时任务执行
     * @return 执行结果
     * @author hyy
     * @time 2026-05-27
     */
    @GetMapping("/testTechnologicalAnalysis")
    @ApiOperation(value = "测试技术点分析定时任务")
    public String testTechnologicalAnalysis() {
        log.info("========== 手动触发技术点分析任务 ==========");
        long startTime = System.currentTimeMillis();

        try {
            List<EnergyTechnological> needUpdateList = energyTechnologicalDao.selectNeedUpdateTechnological();

            if (needUpdateList == null || needUpdateList.isEmpty()) {
                return "没有需要更新的技术点";
            }

            log.info("共找到 {} 个需要更新的技术点", needUpdateList.size());

            int successCount = 0;
            int failCount = 0;
            StringBuilder result = new StringBuilder();
            result.append("技术点分析结果：\n\n");

            for (EnergyTechnological technological : needUpdateList) {
                try {
                    String technologicalName = technological.getName();
                    log.info("开始分析技术点: {}", technologicalName);

                    TechnologicalVo vo = new TechnologicalVo();
                    vo.setTechnologicalName(technologicalName);
                    vo.setType(0);

                    technologicalAnalyseService.technologicalAnalysis(vo);

                    successCount++;
                    result.append("✅ 技术点 [").append(technologicalName).append("] 分析完成\n");
                    log.info("技术点 [{}] 分析完成", technologicalName);

                } catch (Exception e) {
                    failCount++;
                    result.append("❌ 技术点 [").append(technological.getName()).append("] 分析失败: ").append(e.getMessage()).append("\n");
                    log.error("技术点 [{}] 分析失败: {}", technological.getName(), e.getMessage(), e);
                }
            }

            long endTime = System.currentTimeMillis();
            long duration = (endTime - startTime) / 1000;

            result.append("\n========== 执行统计 ==========\n");
            result.append("总耗时: ").append(duration).append(" 秒\n");
            result.append("成功: ").append(successCount).append(" 个\n");
            result.append("失败: ").append(failCount).append(" 个\n");

            return result.toString();

        } catch (Exception e) {
            log.error("技术点分析任务执行异常: {}", e.getMessage(), e);
            return "执行异常: " + e.getMessage();
        }
    }

    /**
     * @title 查询需要更新的技术点列表
     * @description 查询满足更新条件的技术点列表，不执行分析
     * @return 技术点列表
     * @author hyy
     * @time 2026-05-27
     */
    @GetMapping("/getNeedUpdateList")
    @ApiOperation(value = "查询需要更新的技术点列表")
    public String getNeedUpdateList() {
        try {
            List<EnergyTechnological> needUpdateList = energyTechnologicalDao.selectNeedUpdateTechnological();

            if (needUpdateList == null || needUpdateList.isEmpty()) {
                return "没有需要更新的技术点";
            }

            StringBuilder result = new StringBuilder();
            result.append("需要更新的技术点列表（共 ").append(needUpdateList.size()).append(" 个）：\n\n");

            for (EnergyTechnological tech : needUpdateList) {
                result.append("技术点名称: ").append(tech.getName()).append("\n");
                result.append("  - innovation: ").append(tech.getInnovation()).append("\n");
                result.append("  - maturity: ").append(tech.getMaturity()).append("\n");
                result.append("  - enhance: ").append(tech.getEnhance()).append("\n");
                result.append("  - update_time: ").append(tech.getUpdateTime()).append("\n");
                result.append("\n");
            }

            return result.toString();

        } catch (Exception e) {
            log.error("查询失败: {}", e.getMessage(), e);
            return "查询失败: " + e.getMessage();
        }
    }

    public void setTechnologicalAnalyseService(TechnologicalAnalyseService technologicalAnalyseService) {
        this.technologicalAnalyseService = technologicalAnalyseService;
    }

    public void setEnergyTechnologicalDao(EnergyTechnologicalDao energyTechnologicalDao) {
        this.energyTechnologicalDao = energyTechnologicalDao;
    }

    public TechnologicalAnalyseService getTechnologicalAnalyseService() {
        return technologicalAnalyseService;
    }

    public EnergyTechnologicalDao getEnergyTechnologicalDao() {
        return energyTechnologicalDao;
    }
}
