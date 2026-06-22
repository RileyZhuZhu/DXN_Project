package com.hsfw.wqzf.task;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.hsfw.dbmodule.dao.wqzf.EnergyTechnologicalDao;
import com.hsfw.dbmodule.entity.wqzf.EnergyTechnological;
import com.hsfw.dbmodule.vo.wqzf.TechnologicalVo;
import com.hsfw.wqzf.service.TechnologicalAnalyseService;

/**
 * @title 技术点分析定时任务
 * @description 每天凌晨2点自动执行技术点分析任务，更新技术点的创新水平、成熟度、增加值等指标
 * @author hyy
 * @time 2026-05-27
 * @version 1.0
 */
@Component
public class TechnologicalAnalysisTask {

    private static final Logger logger = LoggerFactory.getLogger(TechnologicalAnalysisTask.class);

    @Autowired
    private EnergyTechnologicalDao energyTechnologicalDao;

    @Autowired
    private TechnologicalAnalyseService technologicalAnalyseService;

    /**
     * @title 技术点分析定时任务
     * @description 每天凌晨2点执行，自动更新需要重新分析的技术点数据
     *              执行条件：
     *              1. innovation、maturity、enhance 任意一个值为空
     *              2. 或者 update_time 早于 technical_point 表内对应技术点 created_at 最晚时间
     * @author hyy
     * @time 2026-05-27
     */
    @Scheduled(cron = "0 0 2 * * ?")
    public void executeTechnologicalAnalysis() {
        logger.info("========== 技术点分析定时任务开始执行 ==========");
        long startTime = System.currentTimeMillis();

        try {
            List<EnergyTechnological> needUpdateList = energyTechnologicalDao.selectNeedUpdateTechnological();

            if (needUpdateList == null || needUpdateList.isEmpty()) {
                logger.info("没有需要更新的技术点，任务结束");
                return;
            }

            logger.info("共找到 {} 个需要更新的技术点", needUpdateList.size());

            int successCount = 0;
            int failCount = 0;

            for (EnergyTechnological technological : needUpdateList) {
                try {
                    String technologicalName = technological.getName();
                    logger.info("开始分析技术点: {}", technologicalName);

                    TechnologicalVo vo = new TechnologicalVo();
                    vo.setTechnologicalName(technologicalName);
                    vo.setType(0);

                    technologicalAnalyseService.technologicalAnalysis(vo);

                    successCount++;
                    logger.info("技术点 [{}] 分析完成", technologicalName);

                } catch (Exception e) {
                    failCount++;
                    logger.error("技术点 [{}] 分析失败: {}", technological.getName(), e.getMessage(), e);
                }
            }

            long endTime = System.currentTimeMillis();
            long duration = (endTime - startTime) / 1000;

            logger.info("========== 技术点分析定时任务执行完成 ==========");
            logger.info("总耗时: {} 秒", duration);
            logger.info("成功: {} 个, 失败: {} 个", successCount, failCount);

        } catch (Exception e) {
            logger.error("技术点分析定时任务执行异常: {}", e.getMessage(), e);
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
