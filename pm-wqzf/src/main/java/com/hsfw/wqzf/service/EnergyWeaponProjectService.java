package com.hsfw.wqzf.service;

import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import com.hsfw.dbmodule.dto.wqzf.EnergyWeaponProjectDto;
import com.hsfw.dbmodule.dto.wqzf.EnergyWeaponProjectQueryDto;
import com.hsfw.dbmodule.entity.wqzf.EnergyWeaponProject;
import com.hsfw.dbmodule.entity.wqzf.EnergyWeaponProjectFile;
import com.hsfw.dbmodule.vo.wqzf.EnergyEnumTreeVo;

/**
 * @title 定向能项目服务接口
 * @description 定义了定向能项目的业务操作方法
 * @author huangyy
 * @date 2025年12月16日
 * @version 1.0
 */
public interface EnergyWeaponProjectService {
    /**
     * @title 新增定向能项目
     * @description 添加一个新的定向能项目
     * @param project 定向能项目对象
     * @return 添加结果
     */
    EnergyWeaponProject addEnergyWeaponProject(EnergyWeaponProjectDto project);

    /**
     * @title 修改定向能项目
     * @description 更新定向能项目信息
     * @param project 定向能项目对象
     * @return 更新结果
     */
    EnergyWeaponProject updateEnergyWeaponProject(EnergyWeaponProjectDto project);

    /**
     * @title 软删除定向能项目
     * @description 根据ID软删除定向能项目（标记为删除状态）
     * @param id 项目ID
     * @return 软删除结果
     */
    Integer deleteEnergyWeaponProject(Integer id);

    /**
     * @title 批量软删除定向能项目
     * @description 批量软删除多个定向能项目（标记为删除状态）
     * @param ids 项目ID列表
     * @return 软删除结果
     */
    Integer batchDeleteEnergyWeaponProjects(List<Integer> ids);

    /**
     * @title 查询所有定向能项目
     * @description 查询所有未删除的定向能项目
     * @return 所有定向能项目列表
     */
    Map<String,Object> queryAll(EnergyWeaponProjectQueryDto queryDto);

    /**
     * @title 上传文件
     * @description 上传定向能项目文件
     * @param weaponProjectFiles 定向能项目文件列表
     * @return 上传结果
     */
    List<EnergyWeaponProjectFile> addFiles(List<MultipartFile> files);

    /**
     * @title 导出定向能项目数据
     * @description 将定向能项目数据导出为Word文档
     * @param   ids 导出项目id
     * @param response HTTP响应对象
     * @throws Exception 导出异常
     */
    void exportToWord(List<Integer> ids, HttpServletResponse response) throws Exception;

    /**
     * @title 获取枚举树
     * @description 
     * @param 
     * @return 枚举列表
     */
    List<Object> getEnergyEnumTree();
    
    /**
     * @title 下载定向能项目文件
     * @description 根据文件ID下载定向能项目文件
     * @param fileId 文件ID
     * @param response HTTP响应对象
     * @throws Exception 下载异常
     */
    void downloadFile(Integer fileId, HttpServletResponse response) throws Exception;
}
