package com.hsfw.wqzf.service;

import java.util.List;

import com.hsfw.dbmodule.vo.wqzf.EnergyEnumTreeVo;

/**
 * @title 枚举服务接口
 * @description 定义了枚举的业务操作方法
 * @author huangyy
 * @date 2024年01月01日
 * @version 1.0
 */
public interface EnergyEnumService {

    /**
     * @title 获取枚举树
     * @description 
     * @param 
     * @return 枚举列表
     */
    List<EnergyEnumTreeVo> getEnergyEnumTree();

    
    // /**
    //  * @title 新增枚举
    //  * @description 添加一个新的枚举
    //  * @param energyEnum 枚举对象
    //  * @return 添加后的枚举对象
    //  */
    // EnergyEnum addEnergyEnum(EnergyEnum energyEnum);

    // /**
    //  * @title 修改枚举
    //  * @description 更新枚举信息
    //  * @param energyEnum 枚举对象
    //  * @return 更新后的枚举对象
    //  */
    // EnergyEnum updateEnergyEnum(EnergyEnum energyEnum);

    // /**
    //  * @title 删除枚举
    //  * @description 根据ID删除枚举
    //  * @param id 枚举ID
    //  * @return 删除结果
    //  */
    // Integer deleteEnergyEnum(Long id);

    // /**
    //  * @title 批量删除枚举
    //  * @description 批量删除多个枚举
    //  * @param ids 枚举ID列表
    //  * @return 删除结果
    //  */
    // Integer batchDeleteEnergyEnums(List<Long> ids);

    // /**
    //  * @title 查询枚举
    //  * @description 根据ID查询枚举信息
    //  * @param id 枚举ID
    //  * @return 枚举对象
    //  */
    // EnergyEnum queryById(Long id);

    // /**
    //  * @title 查询所有枚举
    //  * @description 查询所有枚举信息
    //  * @return 枚举列表
    //  */
    // List<EnergyEnum> queryAll();

    // /**
    //  * @title 根据父级查询枚举
    //  * @description 根据父级查询枚举列表
    //  * @param parent 父级
    //  * @return 枚举列表
    //  */
    // List<EnergyEnum> queryByParent(String parent);
}
