package com.hsfw.wqzf.service.mongodb;

import com.hsfw.dbmodule.entity.mongodb.PatentEntity;
import com.hsfw.dbmodule.mongodb.PatentRepository;
import com.hsfw.dbmodule.vo.wqzf.ConditionVo;
import org.apache.commons.lang.StringUtils;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 专利数据MongoDB服务实现类
 */
@Service
public class PatentServiceImpl extends BaseMongoServiceImpl<PatentEntity> implements PatentService {

    private final PatentRepository patentRepository;

    /**
     * 专利数据库集合名称列表
     */
    public static final List<String> PATENT_DB = Arrays.asList(
            "invention_patents",
            "other_patents");

    /**
     * 构造方法
     * 
     * @param patentRepository 专利仓库
     */
    public PatentServiceImpl(PatentRepository patentRepository) {
        super(patentRepository);
        this.patentRepository = patentRepository;
    }

    // ========== 通用专利操作实现 ==========

    @Override
    public List<PatentEntity> findByKeywords(String[] keywords) {
        // 实现根据关键词查询专利
        List<PatentEntity> result = new ArrayList<>();
        for (String collection : PATENT_DB) {
            Query query = new Query();
            Criteria criteria = new Criteria();
            List<Criteria> keywordCriterias = new ArrayList<>();
            for (String keyword : keywords) {
                keywordCriterias.add(Criteria.where("title").regex(".*" + keyword + ".*", "i"));
                keywordCriterias.add(Criteria.where("abstract").regex(".*" + keyword + ".*", "i"));
                keywordCriterias.add(Criteria.where("keywords").regex(".*" + keyword + ".*", "i"));
            }
            criteria.orOperator(keywordCriterias.toArray(new Criteria[0]));
            query.addCriteria(criteria);
            List<PatentEntity> entities = patentRepository.findByQuery(query, collection);
            if (entities != null && !entities.isEmpty()) {
                result.addAll(entities);
            }
        }
        return result;
    }

    @Override
    public List<PatentEntity> findByTopicId(Integer topicId) {
        // 实现根据专题ID查询专利
        // 注意：这里需要根据实际的专题ID字段名进行调整
        List<PatentEntity> result = new ArrayList<>();
        for (String collection : PATENT_DB) {
            Query query = new Query();
            query.addCriteria(Criteria.where("topic_id").is(topicId));
            List<PatentEntity> entities = patentRepository.findByQuery(query, collection);
            if (entities != null && !entities.isEmpty()) {
                result.addAll(entities);
            }
        }
        return result;
    }

    @Override
    public List<PatentEntity> findByType(String type) {
        // 实现根据专利类型查询
        List<PatentEntity> result = new ArrayList<>();
        for (String collection : PATENT_DB) {
            Query query = new Query();
            query.addCriteria(Criteria.where("doc_type").is(type));
            List<PatentEntity> entities = patentRepository.findByQuery(query, collection);
            if (entities != null && !entities.isEmpty()) {
                result.addAll(entities);
            }
        }
        return result;
    }

    @Override
    public List<PatentEntity> advancedSearch(Query query) {
        // 实现高级检索
        List<PatentEntity> result = new ArrayList<>();
        for (String collection : PATENT_DB) {
            List<PatentEntity> entities = patentRepository.findByQuery(query, collection);
            if (entities != null && !entities.isEmpty()) {
                result.addAll(entities);
            }
        }
        return result;
    }

    // ========== 发明专利操作实现 ==========

    @Override
    public List<PatentEntity> findAllInventionPatents() {
        return patentRepository.findAllInventionPatents();
    }

    @Override
    public List<PatentEntity> findInventionPatentsByQuery(Query query) {
        return patentRepository.findInventionPatentsByQuery(query);
    }

    // ========== 实用新型专利操作实现 ==========

    @Override
    public List<PatentEntity> findAllUtilityModelPatents() {
        return patentRepository.findAllUtilityModelPatents();
    }

    @Override
    public List<PatentEntity> findUtilityModelPatentsByQuery(Query query) {
        return patentRepository.findUtilityModelPatentsByQuery(query);
    }

    // ========== 外观设计专利操作实现 ==========

    @Override
    public List<PatentEntity> findAllDesignPatents() {
        return patentRepository.findAllDesignPatents();
    }

    @Override
    public List<PatentEntity> findDesignPatentsByQuery(Query query) {
        return patentRepository.findDesignPatentsByQuery(query);
    }

    // ========== 统计操作实现 ==========

    @Override
    public Integer countAllPatents() {
        // 统计patent_db中所有集合的专利总数
        int total = 0;
        for (String collection : PATENT_DB) {
            Query query = new Query();
            long count = patentRepository.count(query, collection);
            total += count;
        }
        return total;
    }

    // ========== 全局查询操作实现 ==========

    @Override
    public List<PatentEntity> searchAllCollectionsByQuery(ConditionVo vo) {
        // 根据title模糊查询patent_db中所有集合的数据
        List<PatentEntity> result = new ArrayList<>();
        Query query = buildPatentQuery(vo);
        for (String collection : PATENT_DB) {
            List<PatentEntity> entities = patentRepository.findByQuery(query, collection);
            if (entities != null && !entities.isEmpty()) {
                result.addAll(entities);
            }
        }
        result.forEach(item -> item.setDbType("专利"));
        return result;
    }

    @Override
    public List<PatentEntity> searchAllCollectionsByQuery(ConditionVo conditionVo, Integer pageNum, Integer pageSize) {
        // 校据分页参数调整查询条件
        conditionVo.setPageNum(pageNum);
        conditionVo.setPageSize(pageSize);

        // 根据title模糊查询patent_db中所有集合的数据（支持分页）

        Query query = buildPatentQuery(conditionVo);
        List<PatentEntity> entities = new ArrayList<>();
        Integer start = (pageNum - 1) * pageSize;
        Integer remaining = pageSize; // 剩余需要的数据量

        for (String collection : PATENT_DB) {
            if (remaining <= 0) {
                break; // 已经获取足够的数据
            }
            long count = patentRepository.count(query, collection);
            if (count < start) {
                start = start - (int) count;
                continue;
            }
            // 计算需要从这个集合获取的数据
            int skip = start;
            int limit = Math.min(remaining, (int) count - start);
            // 使用skip和limit进行分页
            Query pageQuery = query.skip(skip).limit(limit);
            List<PatentEntity> data = patentRepository.findByQuery(pageQuery, collection);
            entities.addAll(data);
            remaining -= data.size();
            start = 0; // 后续集合从0开始
        }
        entities.forEach(item -> item.setDbType("专利"));
        return entities;

    }

    @Override
    public long countAllCollectionsByQuery(ConditionVo conditionVo, String table) {
        // 根据title模糊查询patent_db中所有集合的总记录数
        long total = 0;
        Query query = buildPatentQuery(conditionVo);
        if (table != null && !table.isEmpty()) {
            total = patentRepository.count(query, table);
            return total;
        }
        for (String collection : PATENT_DB) {
            long count = patentRepository.count(query, collection);
            total += count;
        }
        return total;
    }

    @Override
    public List<String> getAllUniquePublishers() {
        // 查询patent_db库中所有集合的publisher字段，返回去重后的结果
        Set<String> publishers = new HashSet<>();
        for (String collection : PATENT_DB) {
            Query query = new Query();
            // 只查询publisher字段
            query.fields().include("publisher");
            List<PatentEntity> entities = patentRepository.findByQuery(query, collection);
            if (entities != null && !entities.isEmpty()) {
                for (PatentEntity entity : entities) {
                    if (entity.getPublisher() != null && !entity.getPublisher().isEmpty()) {
                        publishers.add(entity.getPublisher());
                    }
                }
            }
        }
        return new ArrayList<>(publishers);
    }

    // ========== 辅助方法 ==========

    /**
     * 构建专利查询条件
     */
    @Override   
    public Query buildPatentQuery(ConditionVo vo) {
        Query query = new Query();
        if (vo != null) {

            // List<Criteria> criterias = new ArrayList<>();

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
    public List<PatentEntity> searchByIds(List<String> ids) {
        // 查询所有匹配的专利
        List<PatentEntity> patentList = new ArrayList<>();
        try {
            // 遍历所有专利集合，查询每个集合中匹配的文档
            for (String collection : PATENT_DB) {
                Query query = new Query();
                query.addCriteria(Criteria.where("_id").in(ids));
                List<PatentEntity> entities = patentRepository.findByQuery(query, collection);
                if (entities != null && !entities.isEmpty()) {
                    patentList.addAll(entities);
                }
            }
        } catch (Exception e) {
            // 捕获MongoDB连接或查询异常
            System.err.println("MongoDB查询专利失败: " + e.getMessage());
            throw new RuntimeException("查询专利数据失败", e);
        }
        // 如果没有查询到数据，抛出异常
        if (patentList.isEmpty()) {
            throw new RuntimeException("未查询到匹配的专利数据");
        }
        return patentList;
    }

    @Override
    public Map<String, Object> queryPatent(ConditionVo conditionVo) {
        // 获取分页参数
        Integer pageNum = conditionVo.getPageNum();
        Integer pageSize = conditionVo.getPageSize();
        List<PatentEntity> data = searchAllCollectionsByQuery(
                conditionVo, pageNum, pageSize);
        data.forEach(item -> {
            if (item.getAuthors() != null && item.getAuthors().size() != 0) {
                item.setAuthorsValue(
                        item.getAuthors().stream().map(author -> author.getName()).collect(Collectors.joining("，")));
            }
            if (item.getKeywords() != null && item.getKeywords().size() != 0) {
                item.setKeywordsValue(StringUtils.join(item.getKeywords(), "，"));
            }
            if (item.getStudyField() != null && item.getStudyField().size() != 0) {
                item.setStudyFieldValue(StringUtils.join(item.getStudyField(), "，"));
            }
        });

        long total = countAllCollectionsByQuery(conditionVo,null);
        // 构建返回结果，包含分页信息
        Map<String, Object> result = new HashMap<>();
        result.put("data", data);
        result.put("total", total);
        result.put("pageNum", pageNum);
        result.put("pageSize", pageSize);
        result.put("totalPages", (total + pageSize - 1) / pageSize);
        return result;
    }

    @Override
    public void deleteByIds(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        try {
            // 遍历所有文献集合，删除每个集合中匹配的文档
            for (String collection : PATENT_DB) {
                patentRepository.deleteByIds(ids, collection);
            }
        } catch (Exception e) {
            System.err.println("MongoDB批量删除文献失败: " + e.getMessage());
        }
    }

    /**
     * @title 带限制的查询
     * @description 查询专利数据，限制返回数量，避免OOM
     * @param vo 查询条件对象
     * @param limit 最大返回数量
     * @return List<PatentEntity> 专利列表
     * @author hyy
     * @time 2026-06-01
     */
    @Override
    public List<PatentEntity> searchWithLimit(ConditionVo vo, int limit) {
        // 创建查询条件
        Query query = buildPatentQuery(vo);
        // 添加限制条件，避免查询过多数据
        query.limit(limit);
        
        List<PatentEntity> resultList = new ArrayList<>();
        try {
            // 查询各个专利集合
            int remaining = limit;
            for (String collection : PATENT_DB) {
                if (remaining <= 0) {
                    break; // 已获取足够数据
                }
                Query limitedQuery = query.limit(remaining);
                List<PatentEntity> entities = patentRepository.findByQuery(limitedQuery, collection);
                if (entities != null && !entities.isEmpty()) {
                    resultList.addAll(entities);
                    remaining -= entities.size();
                }
            }
            resultList.forEach(item -> item.setDbType("专利"));
        } catch (Exception e) {
            System.err.println("MongoDB带限制查询失败: " + e.getMessage());
            return new ArrayList<>();
        }
        return resultList;
    }


    public void setPatentRepository(PatentRepository patentRepository) {
        this.patentRepository = patentRepository;
    }

    public PatentRepository getPatentRepository() {
        return patentRepository;
    }
}
