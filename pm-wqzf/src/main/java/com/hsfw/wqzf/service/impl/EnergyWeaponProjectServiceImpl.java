package com.hsfw.wqzf.service.impl;

/**
 * @title 定向能项目服务实现类
 * @description 实现定向能项目相关业务逻辑
 * @author huangyy
 * @date 2025年12月16日
 * @version 1.0
 */

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import com.hsfw.dbmodule.utils.JWTUtil;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyEnumDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyWeaponProjectDao;
import com.hsfw.dbmodule.dao.wqzf.EnergyWeaponProjectFileDao;
import com.hsfw.dbmodule.dto.wqzf.EnergyWeaponProjectDto;
import com.hsfw.dbmodule.dto.wqzf.EnergyWeaponProjectQueryDto;
import com.hsfw.dbmodule.entity.UserDetail;
import com.hsfw.dbmodule.entity.wqzf.EnergyEnum;
import com.hsfw.dbmodule.entity.wqzf.EnergyWeaponProject;
import com.hsfw.dbmodule.entity.wqzf.EnergyWeaponProjectFile;
import com.hsfw.dbmodule.vo.wqzf.EnergyEnumTreeVo;
import com.hsfw.dbmodule.vo.wqzf.EnergyWeaponProjectVo;
import com.hsfw.wqzf.service.EnergyWeaponProjectService;
import com.hsfw.wqzf.utils.FileUtiles;
import com.hsfw.wqzf.utils.FileUtiles.FileInfo;
import cn.hutool.core.bean.BeanUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

@Service
public class EnergyWeaponProjectServiceImpl implements EnergyWeaponProjectService {

    private String uploadPath;
    @Autowired
    EnergyWeaponProjectDao energyWeaponProjectDao;
    @Autowired
    EnergyWeaponProjectFileDao energyWeaponProjectFileDao;
    @Autowired
    EnergyEnumDao energyEnumDao;
    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    JWTUtil jwtUtil;

    @Override
    public EnergyWeaponProject addEnergyWeaponProject(EnergyWeaponProjectDto projectDto) {
        // 获取当前登陆的用户名
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        UserDetail userDetail = jwtUtil.getUserFromToken(request);
        EnergyWeaponProject weaponProject = new EnergyWeaponProject();
        BeanUtil.copyProperties(projectDto, weaponProject);
        weaponProject.setCreateUserId(userDetail.getId());
        weaponProject.setCreateUser(userDetail.getUserName());
        energyWeaponProjectDao.insert(weaponProject);
        if (projectDto.getProjectFiles() != null) {
            List<EnergyWeaponProjectFile> files = projectDto.getProjectFiles();
            // 从files中抽取file字段组成List<MultipartFile>
            List<MultipartFile> projectFiles = files.stream().map(f -> f.getFile()).collect(Collectors.toList());
            // 保存文件
            if (projectFiles != null && !projectFiles.isEmpty()) {
                List<EnergyWeaponProjectFile> weaponProjectFiles = new ArrayList<>();
                // 保存文件获取文件信息
                List<FileInfo> filePaths = FileUtiles.uploadFiles(projectFiles, uploadPath);
                if (filePaths == null || filePaths.isEmpty()) {
                    return null;
                }
                for (FileInfo fileInfo : filePaths) {
                    EnergyWeaponProjectFile weaponProjectFile = new EnergyWeaponProjectFile();
                    weaponProjectFile.setProjectId(weaponProject.getId());
                    weaponProjectFile.setFileName(fileInfo.getOriginalFileName());
                    weaponProjectFile.setFileUrl(fileInfo.getFilePath());
                    weaponProjectFile.setFileSize((double) fileInfo.getFileSize());
                    weaponProjectFile.setType(fileInfo.getFileExtension());
                    weaponProjectFiles.add(weaponProjectFile);
                }
                energyWeaponProjectFileDao.batchInsert(weaponProjectFiles);
            }
        }
        return weaponProject;
    }

    @Override
    public EnergyWeaponProject updateEnergyWeaponProject(EnergyWeaponProjectDto project) {
        // 获取当前登陆的用户名
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        UserDetail userDetail = jwtUtil.getUserFromToken(request);
        EnergyWeaponProject weaponProject = new EnergyWeaponProject();
        BeanUtil.copyProperties(project, weaponProject);
        weaponProject.setUpdateUserId(userDetail.getId());
        weaponProject.setUpdateUser(userDetail.getUserName());
        energyWeaponProjectDao.update(weaponProject);
        // if (project.getProjectFiles() == null && project.getProjectFiles().size() == 0) {
        //     return weaponProject;
        // }
        // 处理上传的文件
        List<EnergyWeaponProjectFile> files = project.getProjectFiles();
        if(files == null || files.isEmpty()){
            files = new ArrayList<>();
        }
        List<Integer> oldFilsIdes = new ArrayList<>();
        List<EnergyWeaponProjectFile> newFiles = new ArrayList<>();
        for (EnergyWeaponProjectFile file : files) {
            if (file.getId() != null) {
                oldFilsIdes.add(file.getId());
            } else {
                FileInfo fileInfo = FileUtiles.uploadSingleFile(file.getFile(), uploadPath);
                file.setProjectId(project.getId());
                file.setFileName(fileInfo.getOriginalFileName());
                file.setFileUrl(fileInfo.getFilePath());
                file.setFileSize((double) fileInfo.getFileSize());
                file.setType(fileInfo.getFileExtension());
                newFiles.add(file);
            }
        }
        // 将已经删除的文件删除
        energyWeaponProjectFileDao.deleteByProject(project.getId(), oldFilsIdes.size() == 0 ? null : oldFilsIdes);
        // 新增新的文件
        if (newFiles != null && !newFiles.isEmpty()) { 
            energyWeaponProjectFileDao.batchInsert(newFiles);
        }
        return weaponProject;
    }

    @Override
    public Integer deleteEnergyWeaponProject(Integer id) {
        return energyWeaponProjectDao.delete(id);
    }

    @Override
    public Integer batchDeleteEnergyWeaponProjects(List<Integer> ids) {
        return energyWeaponProjectDao.batchDelete(ids);
    }

    @Override
    public Map<String, Object> queryAll(EnergyWeaponProjectQueryDto queryDto) {
        Map<String, Object> resuMap = new HashMap<>();
        List<EnergyWeaponProjectVo> weaponProjectVos = queryList(queryDto);
        Integer num = energyWeaponProjectDao.selectCount(queryDto);
        resuMap.put("list", weaponProjectVos);
        resuMap.put("total", num);
        return resuMap;
    }

    @Override
    public List<EnergyWeaponProjectFile> addFiles(List<MultipartFile> files) {
        List<EnergyWeaponProjectFile> weaponProjectFiles = new ArrayList<>();
        List<FileInfo> filePaths = FileUtiles.uploadFiles(files, uploadPath);
        if (filePaths == null || filePaths.isEmpty()) {
            return null;
        }
        for (FileInfo fileInfo : filePaths) {
            EnergyWeaponProjectFile weaponProjectFile = new EnergyWeaponProjectFile();
            weaponProjectFile.setFileName(fileInfo.getOriginalFileName());
            weaponProjectFile.setFileUrl(fileInfo.getFilePath());
            weaponProjectFile.setFileSize((double) fileInfo.getFileSize());
            weaponProjectFile.setType(fileInfo.getFileExtension());
            weaponProjectFiles.add(weaponProjectFile);
        }
        energyWeaponProjectFileDao.batchInsert(weaponProjectFiles);
        return weaponProjectFiles;
    }

    // 查询数据
    public List<EnergyWeaponProjectVo> queryList(EnergyWeaponProjectQueryDto queryDto) {
        // 枚举翻译
        List<EnergyEnum> energyEnums = energyEnumDao.selectAll();
        Map<Integer, String> enumsMap = energyEnums.stream()
                .collect(Collectors.toMap(EnergyEnum::getId, EnergyEnum::getValue));
        List<HashMap<String, String>> countryList = getBasicDataDao.getCountryData();
        Map<String, String> countryMap = countryList.stream().collect(
                Collectors.toMap(item -> String.valueOf(item.get("value")), item -> item.get("label").toString()));
        List<EnergyWeaponProjectVo> weaponProjectVos = new ArrayList<>();
        // 获取项目信息
        List<EnergyWeaponProject> weaponProjects = energyWeaponProjectDao.selectAll(queryDto);
        if (weaponProjects != null && !weaponProjects.isEmpty()) {
            weaponProjectVos = weaponProjects.stream().map(weaponProject -> {
                EnergyWeaponProjectVo weaponProjectVo = new EnergyWeaponProjectVo();
                BeanUtil.copyProperties(weaponProject, weaponProjectVo);
                // 查询项目文件
                List<EnergyWeaponProjectFile> weaponProjectFiles = energyWeaponProjectFileDao
                        .selectByProjectId(weaponProject.getId());
                weaponProjectVo.setProjectFiles(weaponProjectFiles);
                return weaponProjectVo;
            }).collect(Collectors.toList());
        }
        for (EnergyWeaponProjectVo weaponProjectVo : weaponProjectVos) {
            weaponProjectVo.setProjectTypeValue(
                    weaponProjectVo.getProjectType() != null ? enumsMap.get(weaponProjectVo.getProjectType()) : "");
            weaponProjectVo.setDevelopPhaseValue(
                    weaponProjectVo.getDevelopPhase() != null ? enumsMap.get(weaponProjectVo.getDevelopPhase()) : "");
            weaponProjectVo.setCountryValue(
                    weaponProjectVo.getCountry() != null ? countryMap.get(String.valueOf(weaponProjectVo.getCountry()))
                            : "");
        }
        return weaponProjectVos;
    }

    /**
     * @title 导出定向能项目数据到Word文档
     * @description 使用Apache POI将定向能项目数据导出为Word文档
     * @param ids 项目ID列表
     * @param response HTTP响应对象
     * @throws Exception 导出异常
     * @author hyy
     * @time 2026-06-01
     */
    @Override
    public void exportToWord(List<Integer> ids, HttpServletResponse response) throws Exception {
        EnergyWeaponProjectQueryDto weaponProjectDto = new EnergyWeaponProjectQueryDto();
        weaponProjectDto.setIds(ids);
        List<EnergyWeaponProjectVo> weaponProjectVos = queryList(weaponProjectDto);

        XWPFDocument document = new XWPFDocument();

        XWPFParagraph titleParagraph = document.createParagraph();
        XWPFRun titleRun = titleParagraph.createRun();
        titleRun.setFontFamily("宋体");
        titleRun.setFontSize(20);
        titleRun.setBold(true);
        titleRun.setText("定向能项目数据导出");

        document.createParagraph();

        XWPFParagraph infoParagraph = document.createParagraph();
        XWPFRun infoRun = infoParagraph.createRun();
        infoRun.setFontFamily("宋体");
        infoRun.setFontSize(12);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        infoRun.setText("导出时间：" + sdf.format(new Date()));

        XWPFParagraph countParagraph = document.createParagraph();
        XWPFRun countRun = countParagraph.createRun();
        countRun.setFontFamily("宋体");
        countRun.setFontSize(12);
        countRun.setText("导出数量：" + (weaponProjectVos != null ? weaponProjectVos.size() : 0) + " 条");

        document.createParagraph();

        if (weaponProjectVos != null && !weaponProjectVos.isEmpty()) {
            XWPFTable table = document.createTable();

            XWPFTableRow headerRow = table.getRow(0);
            setCellText(headerRow.getCell(0), "序号", true);
            setCellText(headerRow.addNewTableCell(), "项目名称", true);
            setCellText(headerRow.addNewTableCell(), "项目类型", true);
            setCellText(headerRow.addNewTableCell(), "当前研发阶段", true);
            setCellText(headerRow.addNewTableCell(), "项目负责人", true);
            setCellText(headerRow.addNewTableCell(), "所属国家", true);
            setCellText(headerRow.addNewTableCell(), "项目机构", true);
            setCellText(headerRow.addNewTableCell(), "项目时间", true);

            int index = 1;
            for (EnergyWeaponProjectVo project : weaponProjectVos) {
                XWPFTableRow dataRow = table.createRow();
                setCellText(dataRow.getCell(0), String.valueOf(index++), false);
                setCellText(dataRow.getCell(1), project.getProjectName() != null ? project.getProjectName() : "", false);
                setCellText(dataRow.getCell(2), project.getProjectTypeValue() != null ? project.getProjectTypeValue() : "", false);
                setCellText(dataRow.getCell(3), project.getDevelopPhaseValue() != null ? project.getDevelopPhaseValue() : "", false);
                setCellText(dataRow.getCell(4), project.getProjectManager() != null ? project.getProjectManager() : "", false);
                setCellText(dataRow.getCell(5), project.getCountryValue() != null ? project.getCountryValue() : "", false);
                setCellText(dataRow.getCell(6), project.getProjectOrg() != null ? project.getProjectOrg() : "", false);
                String projectTimeStr = "";
                if (project.getProjectTime() != null) {
                    projectTimeStr = new SimpleDateFormat("yyyy-MM-dd").format(project.getProjectTime());
                }
                setCellText(dataRow.getCell(7), projectTimeStr, false);
            }
        } else {
            XWPFParagraph noDataParagraph = document.createParagraph();
            XWPFRun noDataRun = noDataParagraph.createRun();
            noDataRun.setFontFamily("宋体");
            noDataRun.setFontSize(12);
            noDataRun.setText("暂无数据");
        }

        response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        response.setCharacterEncoding("UTF-8");
        String fileName = "projectData_" + sdf.format(new Date()) + ".docx";
        String encodedFileName = java.net.URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=UTF-8''" + encodedFileName + ";filename=\""
                + new String(fileName.getBytes("UTF-8"), "ISO-8859-1") + "\"");

        OutputStream out = response.getOutputStream();
        document.write(out);
        out.flush();
        out.close();
        document.close();
    }

    /**
     * @title 设置单元格文本
     * @description 设置Word表格单元格的文本内容和样式
     * @param cell 单元格对象
     * @param text 文本内容
     * @param bold 是否加粗
     * @author hyy
     * @time 2026-06-01
     */
    private void setCellText(XWPFTableCell cell, String text, boolean bold) {
        if (cell == null) return;
        XWPFParagraph para = cell.getParagraphs().get(0);
        XWPFRun run = para.createRun();
        run.setFontFamily("宋体");
        run.setFontSize(11);
        run.setBold(bold);
        run.setText(text != null ? text : "");
    }

    @Override
    public List<Object> getEnergyEnumTree() {
        // 查询所有枚举数据
        List<EnergyEnum> allEnums = energyEnumDao.selectAll();

        // 如果数据为空，返回空列表
        if (allEnums == null || allEnums.isEmpty()) {
            return new ArrayList<>();
        }

        // 使用Map存储所有节点，key为节点ID，value为节点对象
        Map<Integer, EnergyEnumTreeVo> nodeMap = new HashMap<>();
        // 存储根节点列表
        List<Object> rootNodes = new ArrayList<>();

        // 第一遍遍历：将所有枚举转换为树节点并存入Map
        for (EnergyEnum energyEnum : allEnums) {
            EnergyEnumTreeVo node = convertToTreeVo(energyEnum);
            nodeMap.put(node.getId(), node);
        }

        // 第二遍遍历：构建树形结构，将子节点添加到父节点的children列表中
        for (EnergyEnumTreeVo node : nodeMap.values()) {
            Integer parentId = node.getParent();
            // 如果没有父节点或父节点ID为0，则为根节点
            if (parentId == null || parentId == 0) {
                rootNodes.add(node);
            } else {
                // 根据父节点ID查找父节点并将当前节点添加到父节点的children中
                EnergyEnumTreeVo parentNode = nodeMap.get(parentId);
                if (parentNode != null) {
                    if (parentNode.getChildren() == null) {
                        parentNode.setChildren(new ArrayList<>());
                    }
                    parentNode.getChildren().add(node);
                }
            }
        }

        List<Map<String, Object>> enumoperatorService = energyEnumDao.getEnumoperatorService();

        Map<String, Object> enumoperatorServiceMap = new HashMap<>();
        enumoperatorServiceMap.put("children", enumoperatorService);
        enumoperatorServiceMap.put("value", "军种");
        enumoperatorServiceMap.put("id", 100001);

        rootNodes.add(enumoperatorServiceMap);
        return rootNodes;
    }

    @Override
    public void downloadFile(Integer fileId, HttpServletResponse response) throws Exception {
        // 根据文件ID查询文件信息
        EnergyWeaponProjectFile file = energyWeaponProjectFileDao.selectById(fileId);
        if (file == null || file.getFileUrl() == null || file.getFileUrl().isEmpty()) {
            throw new Exception("文件不存在/文件路径为空/文件已被删除");
        }
        // 获取文件路径
        String filePath = file.getFileUrl();
        // 设置响应头
        response.setContentType("application/octet-stream");
        response.setCharacterEncoding("UTF-8");
        String fileName = file.getFileName();
        String encodedFileName = java.net.URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=UTF-8''" + encodedFileName + ";filename=\""
                + new String(fileName.getBytes("UTF-8"), "ISO-8859-1") + "\"");

        // 读取文件并写入响应流
        File fileObj = new File(filePath);
        try (OutputStream out = response.getOutputStream();
                FileInputStream fis = new FileInputStream(fileObj);
                BufferedInputStream bis = new BufferedInputStream(fis)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = bis.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            out.flush();
        }
    }

    /**
     * 将枚举实体转换为树节点VO
     * 
     * @param energyEnum 枚举实体
     * @return 树节点VO
     */
    private EnergyEnumTreeVo convertToTreeVo(EnergyEnum energyEnum) {
        EnergyEnumTreeVo vo = new EnergyEnumTreeVo();
        vo.setId(energyEnum.getId());
        vo.setValue(energyEnum.getValue());
        vo.setParent(energyEnum.getParent());
        vo.setOrder(energyEnum.getOrder());
        vo.setRemark(energyEnum.getRemark());
        return vo;
    }




    public void setUploadPath(String uploadPath) {
        this.uploadPath = uploadPath;
    }

    public String getUploadPath() {
        return uploadPath;
    }
}
