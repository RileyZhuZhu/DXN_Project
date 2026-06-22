package com.hsfw.wqzf.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import com.hsfw.dbmodule.dao.sys.UserDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyAdaptabilityAnalysisDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyDirectedScenarioDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyEnumDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyScenarioStepDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyTechnologicalDao;
import com.hsfw.dbmodule.dto.wqzf.EnergyDirectedScenarioDetailDto.EnergyAdaptabilityAnalysisDto;
import com.hsfw.dbmodule.dto.wqzf.EnergyDirectedScenarioDetailDto;
import com.hsfw.dbmodule.dto.wqzf.EnergyDirectedScenarioQueryDto;
import com.hsfw.dbmodule.dto.wqzf.EnergyDirectedScenarioDetailDto.EnergyScenarioStepDto;
import com.hsfw.dbmodule.entity.UserDetail;
import com.hsfw.dbmodule.entity.wqzf.EnergyAdaptabilityAnalysis;
import com.hsfw.dbmodule.entity.wqzf.EnergyDirectedScenario;
import com.hsfw.dbmodule.entity.wqzf.EnergyEnum;
import com.hsfw.dbmodule.entity.wqzf.EnergyScenarioStep;
import com.hsfw.dbmodule.entity.wqzf.EnergyTechnological;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.dbmodule.utils.ResponseCode;
import com.hsfw.dbmodule.vo.wqzf.EnergyDirectedScenarioDetailVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyDirectedScenarioDetailVo.EnergyAdaptabilityAnalysisVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyDirectedScenarioDetailVo.EnergyScenarioStepVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyDirectedScenarioVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyTechnologicalVo;
import com.hsfw.dbmodule.vo.wqzf.WeaponAndTechnologicalVo;
import com.hsfw.dbmodule.vo.wqzf.WeaponAndTechnologicalVo.Weapon;
import com.hsfw.wqzf.service.EnergyDirectedScenarioService;

/**
 * @title 定向场景服务实现类
 * @description 请填写描述信息
 * @author huangyy
 * @date 2026年1月07日
 * @version 1.0
 */
@Service
public class EnergyDirectedScenarioServiceImpl implements EnergyDirectedScenarioService {

    @Autowired
    EnergyDirectedScenarioDao scenarioDao;
    @Autowired
    EnergyEnumDao energyEnumDao;
    @Autowired
    EnergyScenarioStepDao scenarioStepDao;
    @Autowired
    EnergyAdaptabilityAnalysisDao analysisDao;
    @Autowired
    JWTUtil jwtUtil;
    @Autowired
    EnergyTechnologicalDao energyTechnologicalDao;
    @Autowired
    UserDao userDao;

    /**
     * @title 查询所有定向场景
     * @description 分页查询定向能场景概要信息，包含场景ID、场景名称、战斗域、任务类型、场景状态、创建时间、更新时间，不包含场景详情
     * @param queryDto 查询参数
     * @return 定向场景列表
     */
    @Override
    public Map<String, Object> queryAll(EnergyDirectedScenarioQueryDto queryDto) {
        Map<String, Object> result = new HashMap<>();
        // 获取当前登陆的用户名
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        UserDetail userDetail = jwtUtil.getUserFromToken(request);
        if (userDetail == null) {
            result.put("message", "未查询到登录用户");
            return result;
        }
        // 枚举翻译
        List<EnergyEnum> energyEnums = energyEnumDao.selectAll();
        Map<Integer, String> enumsMap = energyEnums.stream()
                .collect(Collectors.toMap(EnergyEnum::getId, EnergyEnum::getValue));
        List<EnergyDirectedScenario> list = scenarioDao.queryAll(queryDto);
        List<EnergyDirectedScenarioVo> voList = list.stream().map(item -> {
            EnergyDirectedScenarioVo vo = new EnergyDirectedScenarioVo();
            BeanUtils.copyProperties(item, vo);
            if (!"admin".equals(userDetail.getAccount())) {
                vo.setIsUpd(userDetail.getId().equals(item.getCreateUserId()) ? 0 : 1);
            }
            return vo;
        }).collect(Collectors.toList());
        // 枚举翻译
        voList.forEach(item -> {
            item.setCombatDomainValue(item.getCombatDomain() != null ? enumsMap.get(item.getCombatDomain()) : null);
            item.setMissionTypeValue(item.getMissionType() != null ? enumsMap.get(item.getMissionType()) : null);
            if (item.getTactic() != null) {
                String[] tactics = item.getTactic().split(",");
                item.setTacticValue(Arrays.stream(tactics).map(t -> enumsMap.get(Integer.parseInt(t))).collect(Collectors.joining(",")));
            }
        });
        int total = scenarioDao.queryAllCount(queryDto);
        result.put("list", voList);
        result.put("total", total);
        return result;
    }

    /**
     * @title 添加定向场景详情
     * @description 添加新的定向场景详情，包含场景步骤、适配度分析，
     *              场景步骤包含场景步骤名称、场景步骤描述、场景步骤其他条件，
     *              适配度分析包含武器/技术适配度分析、装备/资源适配度分析，
     *              武器/技术适配度分析包含增强度、创新度、成熟度，
     *              装备/资源适配度分析包含装备/资源适配度。
     *              · 包含适配度结果运算，武器/技术适配度分析得分=(增强度+创新度+成熟度)/总分，
     * @param dto 定向场景DTO
     * @return 添加结果
     */
    @Override
    @Transactional
    public Map<String, Object> addScenarioDetail(EnergyDirectedScenarioDetailDto dto) {
        Map<String, Object> result = new HashMap<>();
        // 获取当前登陆的用户名
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        UserDetail userDetail = jwtUtil.getUserFromToken(request);
        if (userDetail == null) {
            result.put("massage", "未查询到登录用户");
            // throw new RuntimeException("未查询到登录用户");
        }

        // 新增场景内容
        EnergyDirectedScenario scenario = new EnergyDirectedScenario();
        BeanUtils.copyProperties(dto, scenario);
        scenario.setCreateUser(userDetail.getUserName());
        scenario.setCreateUserId(userDetail.getId());
        scenarioDao.addDirectedScenario(scenario);
        // 场景ID
        Integer scenarioId = scenario.getId();
        Double totalScore = 0.0;
        // 场景步骤
        List<EnergyScenarioStepDto> steps = dto.getScenarioSteps();
        // 计算场景总得分
        totalScore = steps.stream().mapToDouble(analysisDto -> {
            return analysisDto.getAdaptabilityAnalyses().stream().filter(item -> item.getType() == 1)
                    .mapToDouble(
                            adaptabilityDto -> (adaptabilityDto.getEnhance() == null ? 0 : adaptabilityDto.getEnhance())
                                    + (adaptabilityDto.getInnovation() == null ? 0 : adaptabilityDto.getInnovation())
                                    + (adaptabilityDto.getMaturity() == null ? 0 : adaptabilityDto.getMaturity()))
                    .sum();
        }).sum();
        for (EnergyScenarioStepDto step : steps) {
            EnergyScenarioStep entity = new EnergyScenarioStep();
            BeanUtils.copyProperties(step, entity);
            entity.setScenarioId(scenarioId);
            entity.setCreateTime(new Date());
            scenarioStepDao.addStep(entity);
            step.setId(entity.getId());
            addAnergyAddAnalysis(step, totalScore, userDetail);
        }
        result.put("scenarioId", scenarioId);
        result.put("totalScore", totalScore);
        result.put("massage", "新增成功");
        return result;
    }

    private void addAnergyAddAnalysis(EnergyScenarioStepDto step, Double totalScore, UserDetail userDetail) {
        Double weight = 1.0;
        // 适配度分析-武器/技术
        List<EnergyAdaptabilityAnalysisDto> analyses = step.getAdaptabilityAnalyses();
        if (analyses != null && !analyses.isEmpty()) {
            List<EnergyAdaptabilityAnalysis> analysisEntities = new ArrayList<>();
            for (EnergyAdaptabilityAnalysisDto analysisDto : analyses) {
                EnergyAdaptabilityAnalysis analysisEntity = new EnergyAdaptabilityAnalysis();
                BeanUtils.copyProperties(analysisDto, analysisEntity);
                if (analysisDto.getType() == 1) {
                    // Role role = userDetail.getRole();
                    // 领域专家
                    if (userDetail.getDomainProficiency() != null) {
                        EnergyEnum energyEnum = energyEnumDao
                                .selectById(Integer.valueOf(userDetail.getDomainProficiency()));
                        weight = Double.valueOf(energyEnum.getRemark());
                    }
                    if (totalScore != 0) {
                        double score = (analysisDto.getEnhance() + analysisDto.getInnovation()
                                + analysisDto.getMaturity()) / totalScore;
                        analysisEntity.setAdaptabilityScore(weight * score);
                    } else {
                        analysisEntity.setAdaptabilityScore(0.0);
                    }
                }
                analysisEntity.setStepId(step.getId());
                analysisEntity.setCreateTime(new Date());
                analysisEntity.setTechnologicalId(analysisDto.getTechnologicalId());
                analysisEntity.setCalculateTime(new Date());
                analysisEntities.add(analysisEntity);
            }
            analysisDao.addBatch(analysisEntities);
        }
    }

    @Override
    public EnergyDirectedScenarioDetailVo queryDetailById(Integer id) {

        // 获取当前登陆的用户名
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        UserDetail userDetail = jwtUtil.getUserFromToken(request);
        List<EnergyEnum> enumList = energyEnumDao.selectAll();
        Map<Integer, Object> enumMap = enumList.stream()
                .collect(Collectors.toMap(EnergyEnum::getId, EnergyEnum::getValue));
        List<EnergyTechnological> technologicalsList = energyTechnologicalDao.selectAll();
        Map<Integer, Object> technologicalsMap = technologicalsList.stream()
                .collect(Collectors.toMap(EnergyTechnological::getId, EnergyTechnological::getName));

        EnergyDirectedScenario scenario = scenarioDao.getById(id);
        EnergyDirectedScenarioDetailVo detailVo = new EnergyDirectedScenarioDetailVo();
        if(scenario == null){
            return detailVo;
        }
        BeanUtils.copyProperties(scenario, detailVo);
        // 不是本人和管理员（不能编辑、删除）
        if (!userDetail.getId().equals(scenario.getCreateUserId()) && !"admin".equals(userDetail.getUserName())) {
            detailVo.setIsUpd(1);
        }
        List<EnergyScenarioStep> stepList = scenarioStepDao.queryByScenarioId(id);
        List<EnergyScenarioStepVo> stepVoList = stepList.stream().map(item -> {
            EnergyScenarioStepVo stepVo = new EnergyScenarioStepVo();
            BeanUtils.copyProperties(item, stepVo);
            // 查询该步骤的适配度分析
            List<EnergyAdaptabilityAnalysis> analysisList = analysisDao.queryByStepId(item.getId());
            if (analysisList != null && !analysisList.isEmpty()) {
                List<EnergyAdaptabilityAnalysisVo> analysisVoList = analysisList.stream().map(analysis -> {
                    EnergyAdaptabilityAnalysisVo analysisVo = new EnergyAdaptabilityAnalysisVo();
                    BeanUtils.copyProperties(analysis, analysisVo);
                    analysisVo.setTechnologicalValue(analysis.getTechnologicalId() != null
                            ? technologicalsMap.get(analysis.getTechnologicalId()).toString()
                            : null);
                    analysisVo.setWeaponValue(
                            analysis.getWeaponId() != null ? enumMap.get(analysis.getWeaponId()).toString() : null);
                    return analysisVo;
                }).collect(Collectors.toList());
                stepVo.setAdaptabilityAnalyses(analysisVoList);
            }
            return stepVo;
        }).collect(Collectors.toList());
        detailVo.setScenarioSteps(stepVoList);
        return detailVo;
    }

    @Override
    public Map<Integer, Object> updScenarioDetail(EnergyDirectedScenarioDetailDto detailDto) {
        Map<Integer, Object> result = new HashMap<>();
        // 获取当前登陆的用户名
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        UserDetail userDetail = jwtUtil.getUserFromToken(request);
        EnergyDirectedScenario scenario = scenarioDao.getById(detailDto.getId());
        // 不是本人和管理员（不能编辑、删除）
        if (!userDetail.getId().equals(scenario.getCreateUserId()) && !"admin".equals(userDetail.getUserName())) {
            result.put(ResponseCode.NO_ACCESS_RIGHTS.getCode(), ResponseCode.NO_ACCESS_RIGHTS.getMsg());
            return result;
        }
        BeanUtils.copyProperties(detailDto, scenario);
        scenario.setUpdateUser(userDetail.getUserName());
        scenario.setUpdateUserId(userDetail.getId());
        scenarioDao.updateScenario(scenario);
        Double totalScore = 0.0;
        // 步骤数据
        List<EnergyScenarioStep> stepOldList = scenarioStepDao.queryByScenarioId(detailDto.getId());
        List<Integer> stepOldIds = stepOldList.stream().map(EnergyScenarioStep::getId).collect(Collectors.toList());
        List<EnergyScenarioStepDto> stepDtos = detailDto.getScenarioSteps();
        // 计算场景总得分
        totalScore = stepDtos.stream().mapToDouble(analysisDto -> {
            if(analysisDto.getAdaptabilityAnalyses()== null){
                return 0.0;
            }
            return analysisDto.getAdaptabilityAnalyses().stream().filter(item -> item.getType() == 1)
                    .mapToDouble(
                            adaptabilityDto -> (adaptabilityDto.getEnhance() == null ? 0 : adaptabilityDto.getEnhance())
                                    + (adaptabilityDto.getInnovation() == null ? 0 : adaptabilityDto.getInnovation())
                                    + (adaptabilityDto.getMaturity() == null ? 0 : adaptabilityDto.getMaturity()))
                    .sum();
        }).sum();
        // 删除原有评分，重新计算评分
        analysisDao.delAnalysisByStepId(stepOldIds);
        for (EnergyScenarioStepDto stepDto : stepDtos) {
            // 更新原数据
            if (stepDto.getId() != null) {
                EnergyScenarioStep scenarioStep = new EnergyScenarioStep();
                BeanUtils.copyProperties(stepDto, scenarioStep);
                scenarioStep.setScenarioId(detailDto.getId());
                scenarioStepDao.update(scenarioStep);
                // analysisDao.delAnalysisByStepId(stepDto.getId());
                addAnergyAddAnalysis(stepDto, totalScore, userDetail);
                stepOldIds.remove(stepDto.getId());
            } else {
                EnergyScenarioStep entity = new EnergyScenarioStep();
                BeanUtils.copyProperties(stepDto, entity);
                entity.setScenarioId(detailDto.getId());
                entity.setCreateTime(new Date());
                entity.setScenarioId(detailDto.getId());
                scenarioStepDao.addStep(entity);
                stepDto.setId(entity.getId());
                addAnergyAddAnalysis(stepDto, totalScore, userDetail);
            }
        }
        if (stepOldIds != null && stepOldIds.size() > 0) {
            scenarioStepDao.batchDelById(stepOldIds);
        }
        result.put(ResponseCode.SUCCESS.getCode(), ResponseCode.SUCCESS.getMsg());
        return result;
    }

    @Override
    public Integer batchDelByIds(List<Integer> ids) {
        // 获取当前登陆的用户名
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        UserDetail userDetail = jwtUtil.getUserFromToken(request);
        EnergyDirectedScenario scenario = new EnergyDirectedScenario();
        scenario.setUpdateUserId(userDetail.getId());
        scenario.setUpdateUser(userDetail.getUserName());
        scenario.setCreateUserId("admin".equals(userDetail.getAccount()) ? null : userDetail.getId());
        Integer num = scenarioDao.batchDelByIds(ids, scenario);
        return num;
    }

    @Override
    public WeaponAndTechnologicalVo getWeaponAndTechnological() {
        WeaponAndTechnologicalVo result = new WeaponAndTechnologicalVo();

        List<EnergyEnum> weightEnums = energyEnumDao.selectByParent("36");
        List<EnergyTechnological> technologicals = energyTechnologicalDao.selectProportionNew(
            Double.valueOf(weightEnums.get(0).getRemark()), 
            Double.valueOf(weightEnums.get(1).getRemark()), 
            Double.valueOf(weightEnums.get(2).getRemark()));
        List<EnergyTechnologicalVo> technologicalVos = new ArrayList<>();
        technologicalVos = technologicals.stream().map(item -> {
            EnergyTechnologicalVo vo = new EnergyTechnologicalVo();
            BeanUtils.copyProperties(item, vo);
            return vo;
        }).collect(Collectors.toList());

        //偏好       
        List<EnergyEnum> preferenceEnums = energyEnumDao.selectByParent("40");
        Map<String, List<EnergyTechnologicalVo>> preferenceList = new HashMap<>();
        for(EnergyEnum preferenceEnum : preferenceEnums){
            String key = preferenceEnum.getValue();
            String[] values = preferenceEnum.getRemark().split(",");
            
            // 预处理关键词：提前计算小写和trim，避免重复计算
            List<String> lowerCaseValues = Arrays.stream(values)
                    .filter(value -> value != null && !value.trim().isEmpty())
                    .map(value -> value.trim().toLowerCase())
                    .collect(Collectors.toList());
            
            // 筛选出技术点命中包含values中值的技术点，不区分大小写
            List<EnergyTechnologicalVo> filteredTechnologicals = technologicalVos.stream()
                    .filter(tech -> {
                        if (tech.getName() == null) {
                            return false;
                        }
                        String techName = tech.getName().toLowerCase();
                        // 使用预处理后的关键词进行匹配
                        for (String lowerValue : lowerCaseValues) {
                            if (techName.contains(lowerValue)) {
                                return true;
                            }
                        }
                        return false;
                    })
                    .collect(Collectors.toList());
            
            // 将筛选结果放入Map中
            preferenceList.put(key, filteredTechnologicals);
        }


        List<EnergyEnum> energyEnums = energyEnumDao.selectByParent("29");

        List<Weapon> weapons = energyEnums.stream().map(item -> {
            Weapon weapon = new Weapon();
            weapon.setId(item.getId());
            weapon.setName(item.getValue());
            return weapon;
        }).collect(Collectors.toList());

        result.setTechnologicalList(preferenceList);
        result.setWeaponList(weapons);
        return result;
    }

    /**
     * 计算能源导向场景的适配度分数
     * 根据用户领域熟练度获取权重,计算每个适配度分析项的得分占比,并设置最终的适配度分数
     *
     * @param dto 能源导向场景详情DTO,包含场景步骤和适配度分析数据
     * @return EnergyDirectedScenarioDetailDto 计算完适配度分数后的场景详情DTO
     * @author hyy
     * @time 2026-06-01
     */
    @Override
    public EnergyDirectedScenarioDetailDto calculateAdaptation(EnergyDirectedScenarioDetailDto dto) {
        // ==================== 第一步:获取用户权重 ====================
        // 获取当前登录用户信息
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        UserDetail userDetail = jwtUtil.getUserFromToken(request);
        // 根据用户领域熟练度确定权重值(默认为1.0)
        Double weight = 1.0;
        if (userDetail.getDomainProficiency() != null) {
            EnergyEnum energyEnum = energyEnumDao.selectById(Integer.valueOf(userDetail.getDomainProficiency()));
            weight = Double.valueOf(energyEnum.getRemark());
        }
        // ==================== 第二步:提取适配度分析数据 ====================
        // 从所有场景步骤中提取适配度分析数据
        List<EnergyAdaptabilityAnalysisDto> allAnalyses = dto.getScenarioSteps().stream()
                .flatMap(item -> item.getAdaptabilityAnalyses() == null 
                        ? Stream.empty() 
                        : item.getAdaptabilityAnalyses().stream())
                .collect(Collectors.toList());
        
        // 如果没有适配度分析数据,直接返回
        if (allAnalyses == null || allAnalyses.size() == 0) {
            return dto;
        }
        // ==================== 第三步:计算总得分 ====================
        // 计算所有类型为1的适配度分析项的总得分
        // 得分 = 提升值 + 创新值 + 成熟度值
        double totalScore = allAnalyses.stream()
                .filter(item -> item.getType() == 1)
                .mapToDouble(adaptabilityDto -> 
                        (adaptabilityDto.getEnhance() == null ? 0 : adaptabilityDto.getEnhance())
                                + (adaptabilityDto.getInnovation() == null ? 0 : adaptabilityDto.getInnovation())
                                + (adaptabilityDto.getMaturity() == null ? 0 : adaptabilityDto.getMaturity()))
                .sum();
        
        // ==================== 第四步:计算并设置每个分析项的适配度分数 ====================
        final double finalWeight = weight;
        // 遍历所有场景步骤,计算每个分析项的适配度分数
        // 适配度分数 = (该项得分 / 总得分) * 权重
        dto.getScenarioSteps().forEach(item -> {
            if (item.getAdaptabilityAnalyses() != null) {
                item.getAdaptabilityAnalyses().forEach(analysisDto -> {
                    // 只计算类型为1的分析项
                    if (analysisDto.getType() == 1) {
                        // 计算当前分析项的得分
                        double currentScore = (analysisDto.getEnhance() == null ? 0 : analysisDto.getEnhance())
                                + (analysisDto.getInnovation() == null ? 0 : analysisDto.getInnovation())
                                + (analysisDto.getMaturity() == null ? 0 : analysisDto.getMaturity());
                        // 设置适配度分数 = (得分占比) * 权重
                        analysisDto.setAdaptabilityScore((currentScore / totalScore) * finalWeight);
                    }
                });
            }
        });
        return dto;
    }
}
