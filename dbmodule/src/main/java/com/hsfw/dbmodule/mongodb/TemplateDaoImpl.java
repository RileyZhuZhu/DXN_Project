package com.hsfw.dbmodule.mongodb;

import cn.hutool.core.lang.UUID;
import com.mongodb.client.gridfs.GridFSBucket;
import com.mongodb.client.gridfs.GridFSDownloadStream;
import com.mongodb.client.gridfs.model.GridFSFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.gridfs.GridFsResource;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * @author 邓康欣
 * @date 2020/11/2
 * @description
 */
@Component
public class TemplateDaoImpl implements TemplateDao {
    @Autowired
    private GridFsTemplate gridFsTemplate;

    @Autowired
    private GridFSBucket gridFSBucket;

    /**
     * @author 邓康欣
     * @date 20201103
     * @description 导入文件
     * @param in 文件输入流
     * @param contentType 文件类型
     * @return 上传的文件在mongodb中编号
     * */
    @Override
    public String uploadFileToGridFS(InputStream in, String contentType) {
        String gridfsid = UUID.randomUUID().toString(true);
        //将文件存储进GridFS中
        gridFsTemplate.store(in, gridfsid, contentType);
        return gridfsid;
    }

    /**
     * @author 邓康欣
     * @date 20201103
     * @description 根据文件编号删除文件资源
     * @param gridfsids mongodb文件编号集合
     * */
    @Override
    public void removeFile(List<String> gridfsids) {
        //根据文件ID删除fs.files和fs.chunks中的记录
        Query deleteFileQuery = new Query().addCriteria(Criteria.where("filename").in(gridfsids));
        gridFsTemplate.delete(deleteFileQuery);
    }

    /**
     * @author 邓康欣
     * @date 20201103
     * @description 获取mongodb中文件流数据
     * @param id mongodb文件编号
     * @return mongodb中文件流数据
     * */
    @Override
    public InputStream getFileById(String id) {
        Query gridQuery = new Query().addCriteria(Criteria.where("filename").is(id));
        try {
            //根据id查询文件
            GridFSFile fsFile = gridFsTemplate.findOne(gridQuery);
            //打开流下载对象
            GridFSDownloadStream in = gridFSBucket.openDownloadStream(fsFile.getObjectId());
            if(in.getGridFSFile().getLength() > 0){
                //获取流对象
                GridFsResource resource = new GridFsResource(fsFile, in);
                return resource.getInputStream();
            }
        }catch (IOException ex){
            ex.printStackTrace();
        }
        return null;
    }


    public void setGridFSBucket(GridFSBucket gridFSBucket) {
        this.gridFSBucket = gridFSBucket;
    }

    public void setGridFsTemplate(GridFsTemplate gridFsTemplate) {
        this.gridFsTemplate = gridFsTemplate;
    }

    public GridFSBucket getGridFSBucket() {
        return gridFSBucket;
    }

    public GridFsTemplate getGridFsTemplate() {
        return gridFsTemplate;
    }
}
