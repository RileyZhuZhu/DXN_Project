
package com.hsfw.wqzf.service.impl;
import org.springframework.stereotype.Service;
import com.hsfw.wqzf.service.EnergyTechnologicalMetricService;

/**
 * @title 
 * @description 请填写描述信息
 * @author huangyy
 * @date 2025年12月11日
 * @version 1.0
 */

@Service
public class EnergyTechnologicalMetricServiceImpl implements EnergyTechnologicalMetricService {

    // @Autowired
    // EnergyTechnologicalMetricDao energyTechnologicalMetricDao;

    // @Override
    // public List<EnergyTechnologicalMetricDto> queryTree() {
    //     List<EnergyTechnologicalMetric> metrics = energyTechnologicalMetricDao.queryAll();
    //     //子集分组
    //     Map<Integer, List<EnergyTechnologicalMetric>> childrenList = metrics.stream()
    //             .filter(metric -> metric.getParent() != 0)
    //             .collect(Collectors.groupingBy(EnergyTechnologicalMetric::getParent));
    //     //获取父亲节点
    //     List<EnergyTechnologicalMetricDto> dtoList = metrics.stream()
    //             .filter(metric -> metric.getParent() == 0)
    //             .map(metric -> {
    //                 EnergyTechnologicalMetricDto dto = new EnergyTechnologicalMetricDto();
    //                 dto.setId(metric.getId());
    //                 dto.setName(metric.getName());
    //                 dto.setParent(metric.getParent());
    //                 dto.setWeight(metric.getWeight());
    //                 dto.setSort(metric.getSort());
    //                 dto.setRemark(metric.getRemark());
    //                 return dto;
    //             })
    //             .collect(Collectors.toList()); 
    //     dtoList.forEach(dto -> {
    //         dto.setChildren(childrenList.get(dto.getId().intValue()));
    //     });
    //     return dtoList;
    // }

    // @Override
    // public List<EnergyTechnologicalMetric> queryByIds(List<Integer> idList) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'queryByIds'");
    // }

    // @Override
    // public List<EnergyTechnologicalMetric> queryByParentId(Integer parentId) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'queryByParentId'");
    // }
    
}
