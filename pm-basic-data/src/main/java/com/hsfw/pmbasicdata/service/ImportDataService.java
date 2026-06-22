package com.hsfw.pmbasicdata.service;

import org.springframework.web.multipart.MultipartFile;
/**
 * 解析前端上传xml文件类
 * @author xp
 * @date 2024/12/17 17:02
 * @param null
 * @return null
 */
public interface ImportDataService {
    /**
     * @param cover       是否覆盖
     * @param uploadFiles 上传的文件
     * @return 是否导入成功
     * @date 20201120
     * @author 邓康欣
     * @description 解析前台上传的xml文件
     */
    Boolean processEquipmentXmlFile(Boolean cover, MultipartFile[] uploadFiles);
}