package com.hsfw.wqzf.service.mongodb;

import com.hsfw.dbmodule.entity.mongodb.LiteratureEntity;
import com.hsfw.dbmodule.entity.mongodb.PatentEntity;
import com.hsfw.dbmodule.mongodb.LiteratureRepository;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;
import org.apache.commons.lang.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.data.domain.Sort;

/**
 * 文献数据MongoDB服务实现类
 */
@Service
public class LiteratureServiceImpl extends BaseMongoServiceImpl<LiteratureEntity> implements LiteratureService {

    private final LiteratureRepository literatureRepository;

    /**
     * 文献数据库集合名称列表
     */
    public static final List<String> LITERATURE_DB = Arrays.asList(
            "book_chapters",
            "journal_articles",
            "conference_proceedings",
            "book_reference_entries",
            "other_literature");

    // 构造方法注入仓库
    public LiteratureServiceImpl(LiteratureRepository literatureRepository) {
        super(literatureRepository);
        this.literatureRepository = literatureRepository;
    }

    @Override
    public void deleteByIds(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        try {
            // 遍历所有文献集合，删除每个集合中匹配的文档
            for (String collection : LITERATURE_DB) {
                literatureRepository.deleteByIds(ids, collection);
            }
        } catch (Exception e) {
            System.err.println("MongoDB批量删除文献失败: " + e.getMessage());
        }
    }

    @Override
    public List<LiteratureEntity> findByKeywords(String[] keywords) {
        Query query = new Query(Criteria.where("keywords").in((Object[]) keywords));
        return literatureRepository.findByQuery(query);
    }

    @Override
    public List<LiteratureEntity> findByTopicId(Integer topicId) {
        Query query = new Query(Criteria.where("topic_id").is(topicId));
        return literatureRepository.findByQuery(query);
    }

    @Override
    public List<LiteratureEntity> findByType(String type) {
        Query query = new Query(Criteria.where("type").is(type));
        return literatureRepository.findByQuery(query);
    }

    @Override
    public List<LiteratureEntity> advancedSearch(Query query) {
        // 添加默认条件：未删除的文档
        query.addCriteria(Criteria.where("delete_flag").is(0));
        return literatureRepository.findByQuery(query);
    }

    // ========== 章节文献操作实现 ==========

    @Override
    public List<LiteratureEntity> findAllBookChapters() {
        return literatureRepository.findAllBookChapters();
    }

    @Override
    public List<LiteratureEntity> findBookChaptersByQuery(Query query) {
        // 添加默认条件：未删除的文档
        query.addCriteria(Criteria.where("delete_flag").is(0));
        return literatureRepository.findBookChaptersByQuery(query);
    }

    // ========== 期刊文章操作实现 ==========

    @Override
    public List<LiteratureEntity> findAllJournalArticles() {
        return literatureRepository.findAllJournalArticles();
    }

    @Override
    public List<LiteratureEntity> findJournalArticlesByQuery(Query query) {
        // 添加默认条件：未删除的文档
        query.addCriteria(Criteria.where("delete_flag").is(0));
        return literatureRepository.findJournalArticlesByQuery(query);
    }

    // ========== 会议论文操作实现 ==========

    @Override
    public List<LiteratureEntity> findAllConferenceProceedings() {
        return literatureRepository.findAllConferenceProceedings();
    }

    @Override
    public List<LiteratureEntity> findConferenceProceedingsByQuery(Query query) {
        // 添加默认条件：未删除的文档
        query.addCriteria(Criteria.where("delete_flag").is(0));
        return literatureRepository.findConferenceProceedingsByQuery(query);
    }

    // ========== 图书参考条目操作实现 ==========

    @Override
    public List<LiteratureEntity> findAllBookReferenceEntries() {
        return literatureRepository.findAllBookReferenceEntries();
    }

    @Override
    public List<LiteratureEntity> findBookReferenceEntriesByQuery(Query query) {
        // 添加默认条件：未删除的文档
        query.addCriteria(Criteria.where("delete_flag").is(0));
        return literatureRepository.findBookReferenceEntriesByQuery(query);
    }

    // ========== 其他文献操作实现 ==========

    @Override
    public List<LiteratureEntity> findAllOtherLiterature() {
        return literatureRepository.findAllOtherLiterature();
    }

    @Override
    public List<LiteratureEntity> findOtherLiteratureByQuery(Query query) {
        // 添加默认条件：未删除的文档
        query.addCriteria(Criteria.where("delete_flag").is(0));
        return literatureRepository.findOtherLiteratureByQuery(query);
    }

    @Override
    public Integer countAllLiterature() {
        // 统计所有文献集合的文档总数
        Query query = new Query();
        long totalCount = 0;
        try {
            for (String collection : LITERATURE_DB) {
                totalCount += literatureRepository.count(query, collection);
            }
            // // 章节文献数量
            // totalCount += literatureRepository.count(query, "book_chapters");
            // // 期刊文章数量
            // totalCount += literatureRepository.count(query, "journal_articles");
            // // 会议论文数量
            // totalCount += literatureRepository.count(query, "conference_proceedings");
            // // 图书参考条目数量
            // totalCount += literatureRepository.count(query, "book_reference_entries");
            // // 其他文献数量
            // totalCount += literatureRepository.count(query, "other_literature");
        } catch (Exception e) {
            // 捕获MongoDB连接或查询异常
            System.err.println("MongoDB统计文献数量失败: " + e.getMessage());
            // 记录日志
            // logger.error("MongoDB统计文献数量失败", e);
            // 返回0表示统计失败
            return 0;
        }
        // 计算总数并返回
        return (int) totalCount;
    }

    @Override
    public List<LiteratureEntity> searchAllCollectionsByQuery(ConditionVo vo) {
        // 创建模糊查询条件
        Query query = buildLiteratureQuery(vo);
        List<LiteratureEntity> resultList = new ArrayList<>();
        try {
            // 查询各个文献集合
            for (String collection : LITERATURE_DB) {
                resultList.addAll(literatureRepository.findByQuery(query, collection));
            }
            resultList.forEach(item -> item.setDbType("文献"));
        } catch (Exception e) {
            // 捕获MongoDB连接或查询异常
            System.err.println("MongoDB全局查询失败: " + e.getMessage());
            // 记录日志
            // logger.error("MongoDB全局查询失败", e);
            // 返回空列表表示查询失败
            return Collections.emptyList();
        }
        // 返回合并后的结果
        return resultList;
    }

    @Override
    public List<LiteratureEntity> searchAllCollectionsByQuery(ConditionVo conditionVo, Integer pageNum,
            Integer pageSize) {
        conditionVo.setPageNum(pageNum);
        conditionVo.setPageSize(pageSize);

        // 根据title模糊查询literature_db中所有集合的数据（支持分页）
        Query query = buildLiteratureQuery(conditionVo);
        List<LiteratureEntity> entities = new ArrayList<>();
        Integer start = (pageNum - 1) * pageSize;
        Integer remaining = pageSize; // 剩余需要的数据量

        for (String collection : LITERATURE_DB) {
            if (remaining <= 0) {
                break; // 已经获取足够的数据
            }

            long count = literatureRepository.count(query, collection);

            if (count < start) {
                start = start - (int) count;
                continue;
            }

            // 计算需要从这个集合获取的数据
            int skip = start;
            int limit = Math.min(remaining, (int) count - start);

            // 使用skip和limit进行分页
            Query pageQuery = query.skip(skip).limit(limit);
            List<LiteratureEntity> data = literatureRepository.findByQuery(pageQuery, collection);

            entities.addAll(data);
            remaining -= data.size();
            start = 0; // 后续集合从0开始
        }
        entities.forEach(item -> item.setDbType("文献"));
        return entities;
    }

    @Override
    public long countAllCollectionsByQuery(ConditionVo vo, String table) {
        // 创建模糊查询条件
        Query query = buildLiteratureQuery(vo);
        long totalCount = 0;
        try {
            // 统计各个文献集合的匹配数量
            if (table != null && !table.isEmpty()) {
                totalCount = literatureRepository.count(query, table);
                return totalCount;
            }
            for (String collection : LITERATURE_DB) {
                totalCount += literatureRepository.count(query, collection);
            }
        } catch (Exception e) {
            // 捕获MongoDB连接或查询异常
            System.err.println("MongoDB全局标题搜索计数失败: " + e.getMessage());
            // 记录日志
            // logger.error("MongoDB全局标题搜索计数失败", e);
            // 返回0表示查询失败
            return 0;
        }
        // 返回总记录数
        return totalCount;
    }

    /**
     * 构建专利查询条件
     */
    @Override
    public Query buildLiteratureQuery(ConditionVo vo) {
        Query query = new Query();
        if (vo != null) {
            if (vo.getIds() != null && vo.getIds().size() > 0) {
                query.addCriteria(Criteria.where("_id").in(vo.getIds()));
            }
            if (vo.getArticleIds() != null && vo.getArticleIds().size() > 0) {
                query.addCriteria(Criteria.where("id").in(vo.getArticleIds()));
            }
            // 标题模糊查询
            if (vo.getTitle() != null && !vo.getTitle().isEmpty()) {
                query.addCriteria(Criteria.where("title").regex(".*" + vo.getTitle() + ".*", "i"));
            }
            // 出版商查询
            if (vo.getPublishers() != null && !vo.getPublishers().isEmpty()) {
                query.addCriteria(Criteria.where("publisher").in(vo.getPublishers()));
            }
            // 作者查询
            List<Criteria> authorCriterias = new ArrayList<>();
            if (vo.getAuthors() != null && !vo.getAuthors().isEmpty()) {
                String[] authors = new String[0];
                if (vo.getAuthors().contains(",")) {
                    authors = vo.getAuthors().split(",");
                } else if (vo.getAuthors().contains("，")) {
                    authors = vo.getAuthors().split("，");
                } else {
                    authors = new String[] { vo.getAuthors() };
                }
                if (authors.length > 0) {
                    for (String author : authors) {
                        if (author.length() > 0) {
                            authorCriterias.add(Criteria.where("authors.name").regex(".*" + author + ".*", "i"));
                        }
                    }
                }
            }

            // 研究领域查询
            List<Criteria> studyFieldCriterias = new ArrayList<>();
            if (vo.getStudyField() != null && !vo.getStudyField().isEmpty()) {
                String[] studyFields = new String[0];
                if (vo.getStudyField().contains(",")) {
                    studyFields = vo.getStudyField().split(",");
                } else if (vo.getStudyField().contains("，")) {
                    studyFields = vo.getStudyField().split("，");
                } else {
                    studyFields = new String[] { vo.getStudyField() };
                }
                if (studyFields.length > 0) {
                    for (String studyField : studyFields) {
                        if (studyField.length() > 0) {
                            studyFieldCriterias.add(Criteria.where("study_field").regex(".*" + studyField + ".*", "i"));
                        }
                    }
                }
            }
            // 关键字查询
            List<Criteria> keywordCriterias = new ArrayList<>();
            if (vo.getKeywords() != null && !vo.getKeywords().isEmpty()) {
                String[] keywords = new String[0];
                if (vo.getKeywords().contains(",")) {
                    keywords = vo.getKeywords().split(",");
                } else if (vo.getKeywords().contains("，")) {
                    keywords = vo.getKeywords().split("，");
                } else {
                    keywords = new String[] { vo.getKeywords() };
                }
                if (keywords.length > 0) {
                    for (String keyword : keywords) {
                        if (keyword.length() > 0) {
                            keywordCriterias.add(Criteria.where("keywords").regex(".*" + keyword + ".*", "i"));
                        }
                    }
                }
            }

            List<Criteria> criterias = new ArrayList<>();
            if (!keywordCriterias.isEmpty()) {
                criterias.add(new Criteria().orOperator(keywordCriterias.toArray(new Criteria[0])));
            }
            if (!authorCriterias.isEmpty()) {
                criterias.add(new Criteria().orOperator(authorCriterias.toArray(new Criteria[0])));
            }
            if (!studyFieldCriterias.isEmpty()) {
                criterias.add(new Criteria().orOperator(studyFieldCriterias.toArray(new Criteria[0])));
            }

            if (!criterias.isEmpty()) {
                query.addCriteria(new Criteria().andOperator(criterias.toArray(new Criteria[0])));
            }

            // 处理时间范围查询，将startTime和endTime合并到一个Criteria中
            if ((vo.getStartTime() != null && !vo.getStartTime().isEmpty())
                    || (vo.getEndTime() != null && !vo.getEndTime().isEmpty())) {
                Criteria yearCriteria = new Criteria("year");
                if (vo.getStartTime() != null && !vo.getStartTime().isEmpty()) {
                    yearCriteria = yearCriteria.gte(Integer.parseInt(vo.getStartTime()));
                }
                if (vo.getEndTime() != null && !vo.getEndTime().isEmpty()) {
                    yearCriteria = yearCriteria.lte(Integer.parseInt(vo.getEndTime()));
                }
                query.addCriteria(yearCriteria);
            }
        }
        return query;
    }

    @Override
    public List<String> getAllUniquePublishers() {
        // 使用Set存储去重后的publisher
        Set<String> publishersSet = new HashSet<>();

        try {
            // 为每个集合执行查询
            for (String collection : LITERATURE_DB) {
                // 创建查询，只返回publisher字段
                Query query = new Query();
                query.fields().include("publisher");
                // 查询所有文档的publisher字段
                List<LiteratureEntity> entities = literatureRepository.findByQuery(query, collection);
                // 提取publisher值并添加到Set中（自动去重）
                for (LiteratureEntity entity : entities) {
                    if (entity != null && entity.getPublisher() != null && !entity.getPublisher().isEmpty()) {
                        publishersSet.add(entity.getPublisher());
                    }
                }
            }
        } catch (Exception e) {
            // 捕获MongoDB连接或查询异常
            // System.err.println("MongoDB查询所有publisher失败: " + e.getMessage());
            // 记录日志
            // logger.error("MongoDB查询所有publisher失败", e);
            // 返回空列表表示查询失败
            return Collections.emptyList();
        }
        // 转换为List并排序后返回
        List<String> resultList = new ArrayList<>(publishersSet);
        Collections.sort(resultList);
        return resultList;
    }

    @Override
    public List<LiteratureEntity> searchByIds(List<String> ids) {
        // 查询所有匹配的文献
        List<LiteratureEntity> literatureList = new ArrayList<>();
        try {
            // 遍历所有文献集合，查询每个集合中匹配的文档
            for (String collection : LITERATURE_DB) {
                Query query = new Query();
                query.addCriteria(Criteria.where("_id").in(ids));
                List<LiteratureEntity> entities = literatureRepository.findByQuery(query, collection);
                if (entities != null && !entities.isEmpty()) {
                    literatureList.addAll(entities);
                }
            }
        } catch (Exception e) {
            // 捕获MongoDB连接或查询异常
            System.err.println("MongoDB查询文献失败: " + e.getMessage());
            // 记录日志
            // logger.error("MongoDB查询文献失败", e);
            throw new RuntimeException("查询文献数据失败", e);
        }
        // 如果没有查询到数据，抛出异常
        if (literatureList.isEmpty()) {
            throw new RuntimeException("未查询到匹配的文献数据");
        }
        return literatureList;
    }

    @Override
    public Map<String, Object> queryLiterature(ConditionVo conditionVO) {
        // 获取分页参数
        Integer pageNum = conditionVO.getPageNum();
        Integer pageSize = conditionVO.getPageSize();
        // 调用带分页的查询方法
        List<LiteratureEntity> data = searchAllCollectionsByQuery(
                conditionVO, pageNum, pageSize);
        data.forEach(item -> {
            if (item.getAuthors() != null && item.getAuthors().size() != 0) {
                item.setAuthorsValue(
                        item.getAuthors().stream().map(author -> author.getName()).collect(Collectors.joining("，")));
            }
            if (item.getKeywords() != null && item.getKeywords().size() != 0) {
                item.setKeywordsValue(StringUtils.join(item.getKeywords(), ","));
            }
            if (item.getStudyField() != null && item.getStudyField().size() != 0) {
                item.setStudyFieldValue(StringUtils.join(item.getStudyField(), ","));
            }
        });
        // 获取总记录数
        long total = countAllCollectionsByQuery(conditionVO, null);
        // 构建返回结果，包含分页信息
        Map<String, Object> result = new HashMap<>();
        result.put("data", data);
        result.put("total", total);
        result.put("pageNum", pageNum);
        result.put("pageSize", pageSize);
        result.put("totalPages", (total + pageSize - 1) / pageSize);

        return result;
    }

    /**
     * @title 带限制的查询
     * @description 查询文献数据，限制返回数量，避免OOM
     * @param vo 查询条件对象
     * @param limit 最大返回数量
     * @return List<LiteratureEntity> 文献列表
     * @author hyy
     * @time 2026-06-01
     */
    @Override
    public List<LiteratureEntity> searchWithLimit(ConditionVo vo, int limit) {
        // 创建查询条件
        Query query = buildLiteratureQuery(vo);
        // 添加限制条件，避免查询过多数据
        query.limit(limit);
        
        List<LiteratureEntity> resultList = new ArrayList<>();
        try {
            // 查询各个文献集合
            int remaining = limit;
            for (String collection : LITERATURE_DB) {
                if (remaining <= 0) {
                    break; // 已获取足够数据
                }
                Query limitedQuery = query.limit(remaining);
                List<LiteratureEntity> entities = literatureRepository.findByQuery(limitedQuery, collection);
                if (entities != null && !entities.isEmpty()) {
                    resultList.addAll(entities);
                    remaining -= entities.size();
                }
            }
            resultList.forEach(item -> item.setDbType("文献"));
        } catch (Exception e) {
            System.err.println("MongoDB带限制查询失败: " + e.getMessage());
            return Collections.emptyList();
        }
        return resultList;
    }


    public void setLiteratureRepository(LiteratureRepository literatureRepository) {
        this.literatureRepository = literatureRepository;
    }

    public LiteratureRepository getLiteratureRepository() {
        return literatureRepository;
    }
}
