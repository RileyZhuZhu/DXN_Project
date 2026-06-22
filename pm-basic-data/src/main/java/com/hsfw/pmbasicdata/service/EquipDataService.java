package com.hsfw.pmbasicdata.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;
import java.util.Map;

public interface EquipDataService {
    /**
     * @author 邓康欣
     * @date 20200820
     * @description 根据选中实体数据导出装备数据word文档
     * @param data 前台选中的实体
     * @return 详情数据
     */
    File exportEquipDoc(String data);
    /**
     * @author 邓康欣
     * @date 20200821
     * @description 根据导入的xml想定文件，导出装备数据word文档
     * @param uploadFileArray 导入的xml想定文件
     * @return 装备数据word文档
     */
    File exportEquipDocForXml(MultipartFile[] uploadFileArray);
    /**
     * @author 邓康欣
     * @date 20200821
     * @description 根据选中的同类型实体数据，返回对比数据
     * @param data 前台选中的实体
     * @return 把对比的实体数据组装成前台需要的格式
     */
    Map<String, Object> contrastEquip(String data);


}
