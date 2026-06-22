package com.hsfw.wqzf.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import com.hsfw.dbmodule.dto.wqzf.BasicCountDto;
import com.hsfw.dbmodule.entity.mongodb.LiteratureEntity;
import com.hsfw.dbmodule.entity.mongodb.PatentEntity;
import com.hsfw.dbmodule.vo.wqzf.BasicCountVo;

/**
 * @title 专题指标服务接口
 * @description 提供对专题指标的业务逻辑操作
 * @author huangyy
 * @date 2026年1月06日
 * @version 1.0
 */

public interface SpecialTopicIndexService {
    /**
     * @title 情报专题数据库统计
     * @description 统计情报专题数据库中的指标数据
     * @return 情报专题数据库统计结果
     */
    BasicCountVo intelligenceDataCount();

    /**
     * 获取文档出处列表
     * 
     * @param type (文档类型 literature：文献，patent：专利)
     * @return
     */
    List<String> getPublishers(String type);

    /**
     * 导出Word文档
     * 
     * @param ids 需要导出的记录主键集合
     * @param type 导出的文献类型
     * @param response HTTP响应对象，用于输出Word文件流
     * @throws Exception 
     */
    void exportToWord(List<String> ids, String type , HttpServletResponse response) throws Exception;


    /**
     * 导出数据库备份
     * 
     * @param ids  需要导出的记录主键集合
     * @param type 导出的文献类型
     * @param response HTTP响应对象，用于输出备份文件流
     * @throws Exception
     */
    void exportDBBackup(List<String> ids, String type , HttpServletResponse response) throws Exception;



    /**
     * @title 将文献和专利数据写入Word文档
     * @description 使用Apache POI将文献和专利数据写入Word文档
     * @param document XWPFDocument对象，用于构建Word文档
     * @param literatureList 文献实体列表
     * @param patentList 专利实体列表
     * @throws Exception 处理异常
     * @author hyy
     * @time 2026-06-01
     */
    void toWord(XWPFDocument document, List<LiteratureEntity> literatureList, List<PatentEntity> patentList)
            throws Exception;

    /**
     * 生成数据库备份内容
     * 
     * @param literatureList 文献实体列表
     * @param patentList 专利实体列表
     * @param backupContent 备份内容构建器，用于存储生成的备份脚本
     * @throws Exception 处理异常
     */
    void exportDBBackup(List<LiteratureEntity> literatureList, List<PatentEntity> patentList, StringBuilder backupContent)
            throws Exception;

    /**
     * @title 情报专题数据库统计
     * @description 统计情报专题数据库中的指标数据
     * @return 情报专题数据库统计结果
     */
    Map<String,Object> basicCount(BasicCountDto basicCountDto);

    /**
     * 获取基础数据菜单
     * @return
     */
    List<Map<String,Object>> menuTree();

}
