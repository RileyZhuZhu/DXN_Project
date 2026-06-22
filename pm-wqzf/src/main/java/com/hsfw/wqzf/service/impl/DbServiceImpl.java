/**
 * @title 数据库服务实现类
 * @description 提供数据库查询和导出功能
 * @author huangyy
 * @date 2026年1月22日
 * @version 1.0
 */
package com.hsfw.wqzf.service.impl;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import com.hsfw.dbmodule.entity.mongodb.BaseMongoEntity;
import com.hsfw.dbmodule.entity.mongodb.LiteratureEntity;
import com.hsfw.dbmodule.entity.mongodb.PatentEntity;
import com.hsfw.dbmodule.mongodb.LiteratureRepository;
import com.hsfw.dbmodule.mongodb.PatentRepository;
import com.hsfw.wqzf.service.mongodb.LiteratureService;
import com.hsfw.wqzf.service.mongodb.PatentService;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;
import com.hsfw.wqzf.service.DbService;
import com.hsfw.wqzf.service.SpecialTopicIndexService;

@Service
public class DbServiceImpl implements DbService {

    @Autowired
    LiteratureService literatureService;
    @Autowired
    PatentService patentService;
    @Autowired
    SpecialTopicIndexService indexService;
    @Autowired
    LiteratureRepository literatureRepository;
    @Autowired
    PatentRepository patentRepository;

    /**
     * @title 数据库查询（分页）
     * @description 根据条件查询文献和专利数据，支持分页，避免OOM
     * @param vo 查询条件对象
     * @return Map<String, Object> 包含data（数据列表）和total（总数）
     * @author hyy
     * @time 2026-06-01
     */
    @Override
    public Map<String, Object> searchDb(ConditionVo vo) {
        vo.setTitle(vo.getName());
        Map<String, Object> result = new HashMap<>();
        
        // 分页参数校验
        if (vo.getPageNum() == null || vo.getPageSize() == null || vo.getPageNum() < 1 || vo.getPageSize() < 1) {
            return result;
        }
        
        // 先统计总数（不加载全部数据）
        long literatureTotal = literatureService.countAllCollectionsByQuery(vo,null);
        long patentTotal = patentService.countAllCollectionsByQuery(vo,null);
        int totalSize = (int) (literatureTotal + patentTotal);
        
        // 如果没有数据，直接返回
        if (totalSize == 0) {
            result.put("data", new ArrayList<>());
            result.put("total", 0);
            return result;
        }
        
        // 计算分页参数
        int startIndex = (vo.getPageNum() - 1) * vo.getPageSize();
        int endIndex = Math.min(startIndex + vo.getPageSize(), totalSize);
        
        // 如果起始索引超过总记录数，返回空列表
        if (startIndex >= totalSize) {
            result.put("data", new ArrayList<>());
            result.put("total", totalSize);
            return result;
        }
        
        // 获取当前页数据（使用优化的分页查询）
        List<Object> pageData = searchDbWithPaging(vo, startIndex, vo.getPageSize(), literatureTotal, patentTotal);
        
        result.put("data", pageData);
        result.put("total", totalSize);
        return result;
    }

    /**
     * @title 分页查询数据
     * @description 参考专利接口的分页查询方式，使用skip和limit在数据库层面分页，不排序
     * @param vo 查询条件对象
     * @param offset 偏移量
     * @param limit 每页数量
     * @param literatureTotal 文献总数
     * @param patentTotal 专利总数
     * @return List<Object> 当前页的数据列表
     * @author hyy
     * @time 2026-06-02
     */
    private List<Object> searchDbWithPaging(ConditionVo vo, int offset, int limit, long literatureTotal, long patentTotal) {
        List<Object> resultList = new ArrayList<>();
        
        try {
            // 构建查询条件（不排序）
            
            int start = offset;
            int remaining = limit;
            
            // 查询所有文献集合
            String[] literatureCollections = {"book_chapters", "journal_articles", "conference_proceedings", "book_reference_entries", "other_literature"};
            for (String collection : literatureCollections) {
                if (remaining <= 0) {
                    break;
                }
                long count = literatureService.countAllCollectionsByQuery(vo, collection);
                if (count < start) {
                    start = start - (int) count;
                    continue;
                }
                int skip = start;
                int queryLimit = Math.min(remaining, (int) count - start);
                Query query = literatureService.buildLiteratureQuery(vo);
                Query pageQuery = query.skip(skip).limit(queryLimit);
                List<LiteratureEntity> entities = literatureRepository.findByQuery(pageQuery, collection);
                if (entities != null && !entities.isEmpty()) {
                    entities.forEach(item -> item.setDbType("文献"));
                    resultList.addAll(entities);
                    remaining -= entities.size();
                }
                start = 0;
            }
            
            // 查询所有专利集合
            String[] patentCollections = {"invention_patents", "other_patents"};
            for (String collection : patentCollections) {
                if (remaining <= 0) {
                    break;
                }
                long count = patentService.countAllCollectionsByQuery(vo, collection);
                if (count < start) {
                    start = start - (int) count;
                    continue;
                }
                int skip = start;
                int queryLimit = Math.min(remaining, (int) count - start);
                Query query = patentService.buildPatentQuery(vo);
                Query pageQuery = query.skip(skip).limit(queryLimit);
                List<PatentEntity> entities = patentRepository.findByQuery(pageQuery, collection);
                if (entities != null && !entities.isEmpty()) {
                    entities.forEach(item -> item.setDbType("专利"));
                    resultList.addAll(entities);
                    remaining -= entities.size();
                }
                start = 0;
            }
            
        } catch (Exception e) {
            System.err.println("分页查询失败: " + e.getMessage());
            return new ArrayList<>();
        }
        
        return resultList;
    }

    @Override
    public List<Object> serchDbAll(ConditionVo vo) {
        List<LiteratureEntity> literatureEntities = literatureService.searchAllCollectionsByQuery(vo);
        List<PatentEntity> patentEntities = patentService.searchAllCollectionsByQuery(vo);
        List<Object> all = new ArrayList<>();
        all.addAll(literatureEntities);
        all.addAll(patentEntities);
        all = all.stream().sorted(Comparator.comparingInt(o -> {
            if (o instanceof LiteratureEntity) {
                return ((LiteratureEntity) o).getYear();
            } else if (o instanceof PatentEntity) {
                return ((PatentEntity) o).getYear();
            }
            return 0;
        }).reversed()).collect(Collectors.toList());
        return all;
    }

    /**
     * @title 导出为Word文档
     * @description 使用Apache POI将查询结果导出为Word文档
     * @param vo 查询条件对象
     * @param response HTTP响应对象
     * @throws Exception 导出异常
     * @author hyy
     * @time 2026-06-01
     */
    @Override
    public void exportToWord(ConditionVo vo, HttpServletResponse response) throws Exception {
        List<Object> allList = serchDbAll(vo);
        // 按DbType分组
        Map<String, List<Object>> groupedByDbType = allList.stream()
                .collect(Collectors.groupingBy(item -> {
                    if (item instanceof BaseMongoEntity) {
                        return ((BaseMongoEntity) item).getDbType();
                    }
                    return "其他";
                }));
        
        // 使用Apache POI创建Word文档
        XWPFDocument document = new XWPFDocument();
        
        // 添加文档标题
        XWPFParagraph titleParagraph = document.createParagraph();
        XWPFRun titleRun = titleParagraph.createRun();
        titleRun.setFontFamily("宋体");
        titleRun.setFontSize(20);
        titleRun.setBold(true);
        titleRun.setText("数据导出");
        
        // 添加空行
        document.createParagraph();
        
        // 添加导出时间
        XWPFParagraph infoParagraph = document.createParagraph();
        XWPFRun infoRun = infoParagraph.createRun();
        infoRun.setFontFamily("宋体");
        infoRun.setFontSize(12);
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        infoRun.setText("导出时间：" + sdf.format(new java.util.Date()));
        
        // 添加导出数量
        XWPFParagraph countParagraph = document.createParagraph();
        XWPFRun countRun = countParagraph.createRun();
        countRun.setFontFamily("宋体");
        countRun.setFontSize(12);
        countRun.setText("导出数量：" + allList.size() + " 条");
        
        // 添加空行
        document.createParagraph();
        
        // 处理每个DbType分组
        for (Map.Entry<String, List<Object>> entry : groupedByDbType.entrySet()) {
            String dbType = entry.getKey();
            List<Object> items = entry.getValue();
            
            // 添加分组标题
            XWPFParagraph groupParagraph = document.createParagraph();
            XWPFRun groupRun = groupParagraph.createRun();
            groupRun.setFontFamily("宋体");
            groupRun.setFontSize(16);
            groupRun.setBold(true);
            groupRun.setText(dbType + "数据（共" + items.size() + "条）");
            
            // 添加空行
            document.createParagraph();
            
            // 分类数据
            List<LiteratureEntity> literatureEntitys = new ArrayList<>();
            List<PatentEntity> patentEntitys = new ArrayList<>();
            if ("文献".equals(dbType)) {
                for (Object item : items) {
                    literatureEntitys.add((LiteratureEntity) item);
                }
            } else if ("专利".equals(dbType)) {
                for (Object item : items) {
                    patentEntitys.add((PatentEntity) item);
                }
            }
            
            // 调用服务写入详细内容
            indexService.toWord(document, literatureEntitys, patentEntitys);
        }
        
        // 设置HTTP响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        response.setHeader("Content-Disposition",
                "attachment; filename=data_export_" + System.currentTimeMillis() + ".docx");
        
        // 将文档写入响应流
        OutputStream outputStream = response.getOutputStream();
        document.write(outputStream);
        document.close();
        outputStream.close();
    }

    @Override
    public void exportToDb(ConditionVo vo, HttpServletResponse response) throws Exception {

         List<Object> allList = serchDbAll(vo);
        // 按DbType分组
        Map<String, List<Object>> groupedByDbType = allList.stream()
                .collect(Collectors.groupingBy(item -> {
                    if (item instanceof BaseMongoEntity) {
                        return ((BaseMongoEntity) item).getDbType();
                    }
                    return "其他";
                }));
        // 设置响应头
        response.setContentType("text/plain; charset=utf-8");
        response.setHeader("Content-Disposition", "attachment; filename=data_export_" + System.currentTimeMillis() + ".js");
        // 写入备份数据
        OutputStream outputStream = response.getOutputStream();
        StringBuilder backupContent = new StringBuilder();


          // 处理每个DbType分组
        for (Map.Entry<String, List<Object>> entry : groupedByDbType.entrySet()) {
            String dbType = entry.getKey();
            List<Object> items = entry.getValue();
            List<LiteratureEntity> literatureEntitys = new ArrayList<>();
            List<PatentEntity> patentEntitys = new ArrayList<>();
            // 处理每个项目
            if ("文献".equals(dbType)) {
                for (Object item : items) {
                    literatureEntitys.add((LiteratureEntity) item);
                }
            } else if ("专利".equals(dbType)) {
                for (Object item : items) {
                    patentEntitys.add((PatentEntity) item);
                }
            }
            // 导出数据库备份
            indexService.exportDBBackup(literatureEntitys, patentEntitys, backupContent);
        }
        // 写入输出流
        outputStream.write(backupContent.toString().getBytes("utf-8"));
        outputStream.flush();
        outputStream.close();
    }

    /**
     * 删除数据库数据
     * 
     * @param vo 搜索条件对象，包含查询参数
     * @return 删除的记录数
     */
    @Override
    public void delDb(ConditionVo vo) {
        List<Map<String, Object>> idAndType =  vo.getIdAndType();
        List<String> patentIds = new ArrayList<>();
        List<String> literatureIds = new ArrayList<>();
        /**
         * 遍历idAndType列表，根据dbType将id分类到不同的列表中
         */
        for(Map<String, Object> map : idAndType){
            String id = (String) map.get("id");
            String dbType = (String) map.get("dbType");
            if("专利".equals(dbType)){
                patentIds.add(id);
            }else if("文献".equals(dbType)){
                literatureIds.add(id);
            }
        }
        if(!patentIds.isEmpty()){
            patentService.deleteByIds(patentIds);
        }
        if(!literatureIds.isEmpty()){
            literatureService.deleteByIds(literatureIds);
        }
    }

}
