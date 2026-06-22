package com.hsfw.pmbasicdata.service;

import java.io.File;

public interface ExportDataService {
    /**
     * 导出数据并生成xml格式
     *@author 徐佩
     *@date 2021/3/15 11:30
     *@param
     *@return java.io.File
    */
    File generateEquipXmlFile(String data);
}
