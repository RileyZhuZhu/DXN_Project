package com.hsfw.dbmodule.mongodb;

import com.hsfw.dbmodule.entity.FileInfoDO;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

/**
 * @author 邓康欣
 * @date 2020/11/2
 * @description
 */
public interface TemplateDao {
    /**
     * @author 邓康欣
     * @date 20201103
     * @description 导入文件
     * @param in 文件输入流
     * @param contentType 文件类型
     * @return 上传的文件在mongodb中编号
     * */
    String uploadFileToGridFS(InputStream in , String contentType);

    /**
     * @author 邓康欣
     * @date 20201103
     * @description 根据文件编号删除文件资源
     * @param gridfsids mongodb文件编号集合
     * */
    void removeFile(List<String> gridfsids);

    /**
     * @author 邓康欣
     * @date 20201103
     * @description 获取mongodb中文件流数据
     * @param id mongodb文件编号
     * @return mongodb中文件流数据
     * */
    InputStream getFileById(String id);
}
