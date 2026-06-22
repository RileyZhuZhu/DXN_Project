package com.hsfw.wqzf.service.impl;

import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Modifier;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.BreakType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.hsfw.dbmodule.dao.base.GetBasicDataDao;
import com.hsfw.dbmodule.dto.wqzf.BasicCountDto;
import com.hsfw.dbmodule.dto.wqzf.BasicCountDto.BasicTable;
import com.hsfw.dbmodule.entity.mongodb.BaseMongoEntity;
import com.hsfw.dbmodule.entity.mongodb.BaseMongoEntity.Author;
import com.hsfw.dbmodule.entity.mongodb.LiteratureEntity;
import com.hsfw.dbmodule.entity.mongodb.PatentEntity;
import com.hsfw.dbmodule.utils.JWTUtil;
import com.hsfw.wqzf.service.mongodb.LiteratureService;
import com.hsfw.wqzf.service.mongodb.PatentService;
import com.hsfw.dbmodule.vo.wqzf.BasicCountVo;
import com.hsfw.wqzf.service.SpecialTopicIndexService;

/**
 * @title 专题指标服务实现类
 * @description 提供对专题指标的业务逻辑操作实现
 * @author huangyy
 * @date 2026年1月06日
 * @version 1.0
 */
@Service
public class SpecialTopicIndexServiceImpl implements SpecialTopicIndexService {

    @Autowired
    GetBasicDataDao getBasicDataDao;
    @Autowired
    LiteratureService literatureService;
    @Autowired
    PatentService patentService;
    @Autowired
    JWTUtil jwtUtil;

    /**
     * 基础数据
     */
    String base = "base";
    String dataaircraft = "dataaircraft";
    String dataship = "dataship";
    String datasubmarine = "datasubmarine";
    String datafacility = "datafacility";
    String datasatellite = "datasatellite";
    String dataweapon = "dataweapon";

    @Override
    public BasicCountVo intelligenceDataCount() {

        // dataAircraft 飞机数量
        Integer dataAircraft = getBasicDataDao.getDataCount("dataaircraft");
        // dataShip 水面舰艇数量
        Integer dataShip = getBasicDataDao.getDataCount("dataship");
        // dataSubmarine 潜艇数量
        Integer dataSubmarine = getBasicDataDao.getDataCount("datasubmarine");
        // dataFacility 地面兵力与设施数量
        Integer dataFacility = getBasicDataDao.getDataCount("datafacility");
        // dataSatellite 卫星数量
        Integer dataSatellite = getBasicDataDao.getDataCount("datasatellite");
        // dataWeapon 武器数量
        Integer dataWeapon = getBasicDataDao.getDataCount("dataweapon");
        // 装备总数量
        Integer equipmentNum = dataAircraft + dataShip + dataSubmarine + dataFacility + dataSatellite + dataWeapon;
        // battleframearm 编制数量
        Integer battleframearm = getBasicDataDao.getDataCount("battleframearm");
        // db_deployfile 部署数量
        Integer hostedrecords = getBasicDataDao.getDataCount("db_hostedrecords");
        // dataTotal 总数量
        BasicCountVo basicCountVo = new BasicCountVo();
        basicCountVo.setEquipmentNum(equipmentNum);
        basicCountVo.setBattleframearmNum(battleframearm);
        basicCountVo.setHostedrecordsNum(hostedrecords);
        // mongodb数据 - 文献数量（统计literature_db中所有集合的文献总数）
        Integer literatureNum = literatureService.countAllLiterature();
        basicCountVo.setLiteratureNum(literatureNum);
        Integer patentNum = patentService.countAllPatents();
        basicCountVo.setRetrievePatentNum(patentNum);
        return basicCountVo;
    }

    @Override
    public List<String> getPublishers(String type) {
        List<String> result = new ArrayList();
        // 文献
        if ("literature".equals(type)) {
            result = literatureService.getAllUniquePublishers();
        }
        if ("patent".equals(type)) {
            result = patentService.getAllUniquePublishers();
        }
        return result;
    }

    /**
     * @title 导出为Word文档
     * @description 使用Apache POI将文献或专利数据导出为Word文档
     * @param ids 需要导出的记录主键集合
     * @param type 导出的文献类型
     * @param response HTTP响应对象
     * @throws Exception 导出异常
     * @author hyy
     * @time 2026-06-01
     */
    @Override
    public void exportToWord(List<String> ids, String type, HttpServletResponse response) throws Exception {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("ID列表不能为空");
        }
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("文档类型不能为空 literature：文献、patent：专利");
        }
        Integer num = 0;
        List<LiteratureEntity> literatureEntities = new ArrayList<>();
        List<PatentEntity> patentEntities = new ArrayList<>();
        
        // 文献导出
        if ("literature".equals(type)) {
            literatureEntities = literatureService.searchByIds(ids);
            num = literatureEntities.size();
        }
        // 专利导出
        if ("patent".equals(type)) {
            patentEntities = patentService.searchByIds(ids);
            num = patentEntities.size();
        }
        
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
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        infoRun.setText("导出时间：" + sdf.format(new Date()));
        
        // 添加导出数量
        XWPFParagraph countParagraph = document.createParagraph();
        XWPFRun countRun = countParagraph.createRun();
        countRun.setFontFamily("宋体");
        countRun.setFontSize(12);
        countRun.setText("导出数量：" + num + " 条");
        
        // 添加空行
        document.createParagraph();
        
        // 文献导出
        if ("literature".equals(type)) {
            toWordLiterature(document, literatureEntities);
        }
        if ("patent".equals(type)) {
            toWordPatent(document, patentEntities);
        }
        
        // 设置HTTP响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        response.setHeader("Content-Disposition",
                "attachment; filename=" + type + "_export_" + System.currentTimeMillis() + ".docx");
        
        // 将文档写入响应流
        OutputStream outputStream = response.getOutputStream();
        document.write(outputStream);
        document.close();
        outputStream.close();
    }

    /**
     * @title 将文献和专利数据写入Word文档
     * @description 使用Apache POI将文献和专利数据写入Word文档
     * @param document XWPFDocument对象
     * @param literatureList 文献实体列表
     * @param patentList 专利实体列表
     * @throws Exception 处理异常
     * @author hyy
     * @time 2026-06-01
     */
    @Override
    public void toWord(XWPFDocument document, List<LiteratureEntity> literatureList, List<PatentEntity> patentList)
            throws Exception {
        if (literatureList != null && literatureList.size() > 0) {
            toWordLiterature(document, literatureList);
        }
        if (patentList != null && patentList.size() > 0) {
            toWordPatent(document, patentList);
        }
    }

    /**
     * @title 将文献列表导出为Word表格
     * @description 每个文献独占一个纵向表格，字段名与字段值左右分布
     * @param document XWPFDocument对象
     * @param literatureList 待导出的文献实体列表
     * @throws Exception 文档操作异常
     * @author hyy
     * @time 2026-06-01
     */
    private void toWordLiterature(XWPFDocument document, List<LiteratureEntity> literatureList) throws Exception {
        int index = 1;
        for (LiteratureEntity literature : literatureList) {
            XWPFParagraph titleParagraph = document.createParagraph();
            XWPFRun titleRun = titleParagraph.createRun();
            titleRun.setFontFamily("宋体");
            titleRun.setFontSize(14);
            titleRun.setBold(true);
            titleRun.setText("文献 " + index++);
            
            document.createParagraph();
            
            XWPFTable table = document.createTable(1, 2);
            
            XWPFTableRow firstRow = table.getRow(0);
            setCellText(firstRow.getCell(0), "序号", true);
            setCellText(firstRow.getCell(1), String.valueOf(index - 1), false);
            
            addTableRow(table, "文献类型", literature.getDocType() != null ? literature.getDocType() : "无");
            addTableRow(table, "标题", literature.getTitle() != null ? literature.getTitle() : "无");
            addTableRow(table, "作者", formatAuthors(literature.getAuthors()));
            addTableRow(table, "年份", literature.getYear() != null ? literature.getYear().toString() : "无");
            addTableRow(table, "出版商", literature.getPublisher() != null ? literature.getPublisher() : "无");
            
            String studyFieldStr = "无";
            if (literature.getStudyField() != null && !literature.getStudyField().isEmpty()) {
                studyFieldStr = formatList(literature.getStudyField());
            }
            addTableRow(table, "研究领域", studyFieldStr);
            addTableRow(table, "摘要", literature.getAbstractContent() != null ? literature.getAbstractContent() : "无");
            
            String keywordsStr = "无";
            if (literature.getKeywords() != null && !literature.getKeywords().isEmpty()) {
                keywordsStr = formatList(literature.getKeywords());
            }
            addTableRow(table, "关键词", keywordsStr);
            
            if (literature.getDoi() != null && !literature.getDoi().isEmpty()) {
                addTableRow(table, "DOI", literature.getDoi());
            }
            if (literature.getCitationCount() != null) {
                addTableRow(table, "引用次数", literature.getCitationCount().toString());
            }
            if (literature.getUrl() != null && !literature.getUrl().isEmpty()) {
                addTableRow(table, "链接", formatList(literature.getUrl()));
            }
            
            for (XWPFTableRow row : table.getRows()) {
                if (row.getCell(0) != null) {
                    row.getCell(0).setWidth("1500");
                }
                if (row.getTableCells().size() > 1 && row.getCell(1) != null) {
                    row.getCell(1).setWidth("7000");
                }
            }
            
            XWPFParagraph breakParagraph = document.createParagraph();
            breakParagraph.createRun().addBreak(BreakType.PAGE);
        }
    }

    /**
     * @title 将专利列表导出为Word表格
     * @description 每个专利独占一个纵向表格，字段名与字段值左右分布
     * @param document XWPFDocument对象
     * @param patentList 待导出的专利实体列表
     * @throws Exception 文档操作异常
     * @author hyy
     * @time 2026-06-01
     */
    private void toWordPatent(XWPFDocument document, List<PatentEntity> patentList) throws Exception {
        int index = 1;
        for (PatentEntity patent : patentList) {
            XWPFParagraph titleParagraph = document.createParagraph();
            XWPFRun titleRun = titleParagraph.createRun();
            titleRun.setFontFamily("宋体");
            titleRun.setFontSize(14);
            titleRun.setBold(true);
            titleRun.setText("专利信息" + index++);
            
            document.createParagraph();
            
            XWPFTable table = document.createTable(1, 2);
            
            XWPFTableRow firstRow = table.getRow(0);
            setCellText(firstRow.getCell(0), "标题", true);
            setCellText(firstRow.getCell(1), patent.getTitle() != null ? patent.getTitle() : "无", false);
            
            addTableRow(table, "发明人", formatAuthors(patent.getAuthors()));
            addTableRow(table, "研究领域", formatList(patent.getStudyField()));
            addTableRow(table, "年份", patent.getYear() != null ? patent.getYear().toString() : "无");
            addTableRow(table, "摘要", patent.getAbstractContent() != null ? patent.getAbstractContent() : "无");
            addTableRow(table, "关键词", formatList(patent.getKeywords()));
            addTableRow(table, "相关网址", formatList(patent.getUrl()));
            
            for (XWPFTableRow row : table.getRows()) {
                if (row.getCell(0) != null) {
                    row.getCell(0).setWidth("1500");
                }
                if (row.getTableCells().size() > 1 && row.getCell(1) != null) {
                    row.getCell(1).setWidth("7000");
                }
            }
            
            XWPFParagraph breakParagraph = document.createParagraph();
            breakParagraph.createRun().addBreak(BreakType.PAGE);
        }
    }

    /**
     * @title 添加表格行的辅助方法
     * @description 向表格添加一行数据，包含字段名和字段值
     * @param table XWPFTable表格对象
     * @param key 字段名称
     * @param value 字段值
     * @author hyy
     * @time 2026-06-01
     */
    private void addTableRow(XWPFTable table, String key, String value) {
        XWPFTableRow row = table.createRow();
        
        XWPFTableCell cell0 = row.getCell(0);
        if (cell0 == null) {
            cell0 = row.addNewTableCell();
        }
        XWPFTableCell cell1 = row.getCell(1);
        if (cell1 == null) {
            cell1 = row.addNewTableCell();
        }
        
        XWPFParagraph para0 = cell0.getParagraphs().get(0);
        XWPFRun run0 = para0.createRun();
        run0.setFontFamily("宋体");
        run0.setFontSize(11);
        run0.setBold(true);
        run0.setText(key);
        
        XWPFParagraph para1 = cell1.getParagraphs().get(0);
        XWPFRun run1 = para1.createRun();
        run1.setFontFamily("宋体");
        run1.setFontSize(10);
        run1.setText(value != null ? value : "");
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

    /**
     * 格式化列表
     */
    private String formatList(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) {
                sb.append("; ");
            }
        }
        return sb.toString();
    }

    /**
     * 格式化作者列表
     */
    private String formatAuthors(List<Author> authors) {
        if (authors == null || authors.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < authors.size(); i++) {
            sb.append(authors.get(i).getName());
            if (i < authors.size() - 1) {
                sb.append("; ");
            }
        }
        return sb.toString();
    }

    @Override
    public void exportDBBackup(List<String> ids, String type, HttpServletResponse response) throws Exception {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("ID列表不能为空");
        }
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("文档类型不能为空 literature：文献、patent：专利");
        }
        List<LiteratureEntity> literatures = new ArrayList();
        List<PatentEntity> patents = new ArrayList<>();
        // 文献导出
        if ("literature".equals(type)) {
            literatures = literatureService.searchByIds(ids);
        } else if ("patent".equals(type)) {
            // 专利导出
            patents = patentService.searchByIds(ids);
        } else {
            throw new IllegalArgumentException("文档类型不能为空 literature：文献、patent：专利");
        }

        // 设置响应头
        response.setContentType("text/plain; charset=utf-8");
        response.setHeader("Content-Disposition", "attachment; filename=" + type + System.currentTimeMillis() + ".js");
        // 写入备份数据
        OutputStream outputStream = response.getOutputStream();
        StringBuilder backupContent = new StringBuilder();
        // 生成mongodb插入语句
        if ("literature".equals(type) && literatures != null && !literatures.isEmpty()) {
            createMongoDBBackup(literatures, backupContent);
        } else if ("patent".equals(type) && patents != null && !patents.isEmpty()) {
            createMongoDBBackup(patents, backupContent);
        }
        // 写入输出流
        outputStream.write(backupContent.toString().getBytes("utf-8"));
        outputStream.flush();
        outputStream.close();
    }

    /**
     * 为MongoDB实体生成备份数据
     * 
     * @param entityList    实体列表
     * @param backupContent 备份内容构建器
     * @param <T>           实体类型，必须继承自BaseMongoEntity
     * @throws Exception 处理异常
     */
    private <T extends BaseMongoEntity> void createMongoDBBackup(List<T> entityList, StringBuilder backupContent)
            throws Exception {
        for (T entity : entityList) {
            // 确定集合名称
            String collectionName = getCollectionNameByDocType(entity.getDocType());
            // 生成插入语句
            backupContent.append("db.getCollection(\"").append(collectionName).append("\").insert( {");
            // 处理_id字段（优先使用_id，其次使用id）
            String idValue = entity.get_id();
            if (idValue == null || idValue.isEmpty()) {
                idValue = entity.getId();
            }
            backupContent.append("\n    _id: ObjectId(\"").append(idValue).append("\"),");
            // 使用反射动态处理其他字段
            processEntityFields(entity, backupContent);
            // 移除最后一个逗号并结束文档
            int lastCommaIndex = backupContent.lastIndexOf(",");
            if (lastCommaIndex != -1) {
                backupContent.delete(lastCommaIndex, lastCommaIndex + 1);
            }
            backupContent.append("\n} );").append("\n\n");
        }
    }

    /**
     * 根据文献类型获取集合名称
     */
    private String getCollectionNameByDocType(String docType) {
        if ("BookChapter".equals(docType)) {
            return "book_chapters";
        } else if ("BookReferenceEntry".equals(docType)) {
            return "book_reference_entries";
        } else if ("Conference".equals(docType)) {
            return "conference_proceedings";
        } else if ("OtherLiterature".equals(docType)) {
            return "other_literature";
        } else if ("Journal".equals(docType)) {
            return "journal_articles";
        } else if ("Patent".equals(docType)) {
            return "invention_patents";
        } else if ("UtilityModel".equals(docType)) {
            return "utility_model_patents";
        } else if ("OtherPatent".equals(docType)) {
            return "other_patents";
        }
        return "";

    }

    /**
     * 使用反射处理实体字段，生成MongoDB字段和值
     */
    private <T> void processEntityFields(T entity, StringBuilder builder) throws Exception {
        // 获取所有字段（包括父类字段）
        Class<?> clazz = entity.getClass();
        List<java.lang.reflect.Field> fields = new ArrayList<>();

        // 遍历所有父类，获取所有字段
        while (clazz != null && clazz != Object.class) {
            fields.addAll(Arrays.asList(clazz.getDeclaredFields()));
            clazz = clazz.getSuperclass();
        }
        // 处理每个字段
        for (java.lang.reflect.Field field : fields) {
            // 跳过静态字段和合成字段
            if (Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) {
                continue;
            }
            // 跳过字段
            if ("_id".equals(field.getName()) || "dbType".equals(field.getName())) {
                continue;
            }
            field.setAccessible(true);
            Object value = field.get(entity);
            // 跳过null值
            if (value == null) {
                continue;
            }
            // 获取MongoDB字段名（优先使用@Field注解）
            String fieldName = field.getName();
            Field fieldAnnotation = field.getAnnotation(Field.class);
            if (fieldAnnotation != null && !fieldAnnotation.value().isEmpty()) {
                fieldName = fieldAnnotation.value();
            }
            // 处理不同类型的字段
            builder.append("\n    ").append(fieldName).append(": ");
            processFieldValue(value, builder);
            builder.append(",");
        }
    }

    /**
     * 处理不同类型的字段值
     */
    private void processFieldValue(Object value, StringBuilder builder) throws Exception {
        if (value == null) {
            builder.append("");
            return;
        }
        Class<?> valueClass = value.getClass();
        // 处理字符串类型
        if (String.class.isAssignableFrom(valueClass)) {
            builder.append("\"").append(((String) value).replace("\"", "\\\"").replace("\n", "\\n")).append("\"");
        }
        // 处理数字类型
        else if (Number.class.isAssignableFrom(valueClass)) {
            if (value instanceof Integer) {
                builder.append("Int32(\"").append(value).append("\")");
            } else {
                builder.append(value.toString());
            }
        }
        // 处理布尔类型
        else if (Boolean.class.isAssignableFrom(valueClass) || boolean.class == valueClass) {
            builder.append(value.toString());
        }
        // 处理集合类型
        else if (Collection.class.isAssignableFrom(valueClass)) {
            builder.append("[");
            Collection<?> collection = (Collection<?>) value;
            int index = 0;
            for (Object item : collection) {
                if (index > 0) {
                    builder.append(",");
                }
                builder.append("\n        ");
                processFieldValue(item, builder);
                index++;
            }
            builder.append("\n    ]");
        }
        // 处理数组类型
        else if (valueClass.isArray()) {
            builder.append("[");
            int length = Array.getLength(value);
            for (int i = 0; i < length; i++) {
                if (i > 0) {
                    builder.append(",");
                }
                builder.append("\n        ");
                processFieldValue(Array.get(value, i), builder);
            }
            builder.append("\n    ]");
        }
        // 处理作者等内部类对象
        else if (valueClass.getName().contains("Author")) {
            builder.append("{");
            java.lang.reflect.Field nameField = valueClass.getDeclaredField("name");
            nameField.setAccessible(true);
            Object nameValue = nameField.get(value);
            builder.append("\n            name: ");
            processFieldValue(nameValue, builder);
            builder.append(",");
            java.lang.reflect.Field orgField = valueClass.getDeclaredField("org");
            orgField.setAccessible(true);
            Object org = orgField.get(value);
            // 添加空的org字段
            builder.append("\n            org: ");
            processFieldValue(org, builder);
            builder.append(",");
            builder.append("\n        }");
        }
        // 处理其他对象类型（简单对象，非嵌套复杂对象）
        else {
            // 对于其他对象，尝试获取其toString()值
            builder.append("\"").append(value.toString().replace("\"", "\\\"")).append("\"");
        }
    }

    @Override
    public void exportDBBackup(List<LiteratureEntity> literatureList, List<PatentEntity> patentList,
            StringBuilder backupContent) throws Exception {
        // 导出文献
        if (literatureList != null && !literatureList.isEmpty()) {
            backupContent.append("use \"literature_db\";\n\n");
            createMongoDBBackup(literatureList, backupContent);
        }
        // 导出专利
        if (patentList != null && !patentList.isEmpty()) {
            backupContent.append("use \"patent_db\";\n\n");
            createMongoDBBackup(patentList, backupContent);
        }
    }

    @Override
    public Map<String, Object> basicCount(BasicCountDto basicCountDto) {
        Map<String, Object> result = new HashMap<>();
        List<BasicTable> bases = basicCountDto.getBases();
        if (bases == null || bases.isEmpty()) {
            throw new IllegalArgumentException("请添加要统计的表");
        }
        // 根据类型分类查询
        Map<String, List<Map<String, Object>>> equipmentList = new HashMap<>();
        for (BasicTable base : bases) {
            Integer startTime = basicCountDto.getStartTime();
            Integer endTime = basicCountDto.getEndTime();
            equipmentList.put(base.getDirName(),
                    getBaseTableAllInfo(base.getTableName(), base.getParentId(),
                            startTime, endTime, basicCountDto.getCountryNums(), basicCountDto.getOperatorServices()));
        }
        Map<String, Map<Object, Long>> countryTotalMap = new HashMap<>();
        // Set<Object> countries = new HashSet<>();
        List<String> countries = Arrays.asList(basicCountDto.getCountryNums().split(","));

        // countries.forEach(item -> {
        // String[] countryNames = getBasicDataDao.getWeaponCountryNames(item);
        // item = countryNames.length > 0
        // ? countryNames[0]
        // : "无";
        // });
        for (int i = 0; i < countries.size(); i++) {
            String[] countryNames = getBasicDataDao.getWeaponCountryNames(countries.get(i));
            countries.set(i, countryNames.length > 0
                    ? countryNames[0]
                    : "无");
        }

        for (Map.Entry<String, List<Map<String, Object>>> entry : equipmentList.entrySet()) {
            entry.getKey();
            List<Map<String, Object>> countryList = (List<Map<String, Object>>) entry.getValue();
            Map<Object, Long> countryMap = countryList.stream()
                    .collect(Collectors.groupingBy(map -> map.get("operatorcountry"), Collectors.counting()));
            // countries = countryMap.keySet();
            countryTotalMap.put(entry.getKey(), countryMap);
        }
        List<Map<String, Object>> equipmentTypes = new ArrayList<>();
        Integer index = 0;
        for (Map.Entry<String, Map<Object, Long>> entry : countryTotalMap.entrySet()) {
            Map<String, Object> equipmentType = new HashMap<>();
            equipmentType.put("id", index++);
            equipmentType.put("name", entry.getKey());
            List<Object> valus = new ArrayList<>();
            for (Object obj : countries) {
                valus.add(entry.getValue().get(obj) == null ? 0 : entry.getValue().get(obj));
            }
            equipmentType.put("values", valus);
            equipmentTypes.add(equipmentType);
        }
        result.put("countries", countries);
        result.put("equipmentTypes", equipmentTypes);
        return result;
    }

    @Override
    public List<Map<String, Object>> menuTree() {
        List<Map<String, Object>> menus = getBasicDataDao.getBaseMenuTree();
        Map<Object, List<Map<String, Object>>> menuMap = menus.stream()
                .collect(Collectors.groupingBy(map -> map.get("parentId")));
        List<Map<String, Object>> list = menuMap.get(-1);
        for (Map<String, Object> map : list) {
            if (menuMap.containsKey(map.get("id"))) {
                map.put("children", menuMap.get(map.get("id")));
            }
        }
        return list;
    }

    /**
     * 查询基础数据模块所有数据
     * 
     * @author 黄洋洋
     * @date 2026/01/28
     * @param tableName        表名
     * @param allParentIdStr   父目录id
     * @param startTime        开始时间
     * @param endTime          结束时间
     * @param countryNums      国家编号列表
     * @param operatorServices 服务类型列表
     * @return java.util.List<java.util.HashMap<java.lang.String,java.lang.Object>>
     */
    private List<Map<String, Object>> getBaseTableAllInfo(String tableName,
            String parentId,
            Integer startTime,
            Integer endTime,
            String countryNums,
            String operatorServices) {
        String oldCountryNums = countryNums;
        if (tableName == null) {
            tableName = dataaircraft;
        }
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                .getRequest();
        String userId = "admin";
        if (jwtUtil.getUserFromToken(request) != null) {
            Integer isOpen = jwtUtil.getUserFromToken(request).getIsOpen();
            if (isOpen == 1) {
                userId = jwtUtil.getUserFromToken(request).getAccount();
            }
        }
        List<String> allParentIdList = getNodeAllChildren(base, "'" + parentId + "'", userId);
        allParentIdList.add(parentId);
        String allParentIdStr = convertListToString(allParentIdList);
        if (countryNums != null  && countryNums !="") {
            countryNums = convertListToString(Arrays.asList(countryNums.split(",")));
        }
        if (operatorServices != null && operatorServices !="") {
            String[] operatorServiceStrs = operatorServices.split(",");
            operatorServices = convertListToString(Arrays.asList(operatorServiceStrs));
        }
        List<Map<String, Object>> res = new ArrayList<>();
        // 获取飞机数据
        if (dataaircraft.equalsIgnoreCase(tableName)) {
            res.addAll(getBasicDataDao.getAircraftTableInfoAll(allParentIdStr, startTime, endTime, countryNums,
                    operatorServices));
            // 获取水面舰艇数据
        } else if (dataship.equalsIgnoreCase(tableName)) {
            res.addAll(getBasicDataDao.getShipTableInfoAll(allParentIdStr, startTime, endTime, countryNums,
                    operatorServices));
            // 获取潜艇数据
        } else if (datasubmarine.equalsIgnoreCase(tableName)) {
            res.addAll(getBasicDataDao.getSubmarineTableInfoAll(allParentIdStr, startTime, endTime, countryNums,
                    operatorServices));
            // 获取设施数据
        } else if (datafacility.equalsIgnoreCase(tableName)) {
            res.addAll(getBasicDataDao.getFacilityTableInfoAll(allParentIdStr, startTime, endTime, countryNums,
                    operatorServices));
            // 获取卫星轨道数据
        } else if (datasatellite.equalsIgnoreCase(tableName)) {
            res.addAll(getBasicDataDao.getSatelliteTableInfoAll(allParentIdStr, startTime, endTime, countryNums,
                    operatorServices));
            // 获取武器数据
        } else if (dataweapon.equalsIgnoreCase(tableName)) {
            // 武器的国家可以多选，需要特殊处理.（数据格式为：多个国家的编号以英文“,”做分隔）
            List<HashMap<String, Object>> weaponData = getBasicDataDao.getWeaponTableInfoAll(allParentIdStr,
                    startTime, endTime, Arrays.asList(oldCountryNums.split(",")), operatorServices);
            for (HashMap<String, Object> eachWeaponData : weaponData) {
                String countryList = eachWeaponData.get("operatorcountry").toString();
                // 国家非空判断
                if (StringUtils.isNotEmpty(countryList)) {
                    String[] countryNameList = getBasicDataDao.getWeaponCountryNames(countryList);
                    // 把多个国家名称拼接成一个以逗号分割的字符串
                    eachWeaponData.put("operatorcountry", StringUtils.join(countryNameList, ","));
                }
            }
            res.addAll(weaponData);
        }
        return res;
    }

    /**
     * 将List<String>集合 转化为'1','2','3','4','5'
     */
    private String convertListToString(List<String> strlist) {
        StringBuilder sb = new StringBuilder();
        if (!CollectionUtils.isEmpty(strlist)) {
            for (int i = 0; i < strlist.size(); i++) {
                if (i == 0) {
                    sb.append("'").append(strlist.get(i)).append("'");
                } else {
                    sb.append(",").append("'").append(strlist.get(i)).append("'");
                }
            }
        }
        return sb.toString();
    }

    public List<String> getNodeAllChildren(String treeType, String nodeId, String userId) {
        List<String> allNodeIdList = new ArrayList<>();
        if (base.equalsIgnoreCase(treeType)) {
            Pattern p = Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$");
            Boolean b = p.matcher(nodeId.replace("'", "")).matches();
            // Boolean b = nodeId.contains("-");
            if (!b) {
                allNodeIdList = getBasicDataDao.getChildIdListByParentIdList(nodeId, userId);
            } else {
                allNodeIdList = getBasicDataDao.getChildIdListByParentIdList1(nodeId, userId);
            }
        }

        if (!allNodeIdList.isEmpty()) {
            String allNodeIdStr = convertListToString(allNodeIdList);
            allNodeIdList.addAll(getNodeAllChildren(treeType, allNodeIdStr, userId));
        }
        return allNodeIdList;
    }
}
