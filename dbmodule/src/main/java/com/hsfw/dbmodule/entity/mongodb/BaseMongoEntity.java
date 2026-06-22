package com.hsfw.dbmodule.entity.mongodb;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;
import java.io.Serializable;
import java.util.List;

/**
 * MongoDB基础实体类
 */
public abstract class BaseMongoEntity implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // MongoDB文档ID
    @Id
    private String _id;
    
    // 业务ID
    @Field("id")
    private String id;
    
    // 标题
    @Field("title")
    private String title;
    
    // 作者列表
    @Field("authors")
    private List<Author> authors;

    private String authorsValue;
    
    // 研究领域
    @Field("study_field")
    private List<String> studyField;

    private String studyFieldValue;
    
    // 引用次数
    @Field("n_citation")
    private Integer citationCount;
    
    // DOI
    @Field("doi")
    private String doi;
    
    // 出版商
    @Field("publisher")
    private String publisher;
    
    // 年份
    @Field("year")
    private Integer year;
    
    // 起始页码
    @Field("page_start")
    private String pageStart;
    
    // 结束页码
    @Field("page_end")
    private String pageEnd;
    
    // 文档类型
    @Field("doc_type")
    private String docType;
    
    // 链接列表
    @Field("url")
    private List<String> url;
    
    // 摘要
    @Field("abstract")
    private String abstractContent;
    
    // 语言列表
    @Field("lang")
    private List<String> lang;
    
    // 关键词列表
    @Field("keywords")
    private List<String> keywords;

    private String keywordsValue;
    
    private String dbType;
    
    // 作者内部类
    public static class Author {
        private String name;
        private String org;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOrg() {
        return org;
    }

    public void setOrg(String org) {
        this.org = org;
    }
    }

    public long getSerialVersionUID() {
        return serialVersionUID;
    }
    public String get_id() {
        return _id;
    }
    public String getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public List<Author> getAuthors() {
        return authors;
    }
    public String getAuthorsValue() {
        return authorsValue;
    }
    public List<String> getStudyField() {
        return studyField;
    }
    public String getStudyFieldValue() {
        return studyFieldValue;
    }
    public Integer getCitationCount() {
        return citationCount;
    }
    public String getDoi() {
        return doi;
    }
    public String getPublisher() {
        return publisher;
    }
    public Integer getYear() {
        return year;
    }
    public String getPageStart() {
        return pageStart;
    }
    public String getPageEnd() {
        return pageEnd;
    }
    public String getDocType() {
        return docType;
    }
    public List<String> getUrl() {
        return url;
    }
    public String getAbstractContent() {
        return abstractContent;
    }
    public List<String> getLang() {
        return lang;
    }
    public List<String> getKeywords() {
        return keywords;
    }
    public String getKeywordsValue() {
        return keywordsValue;
    }
    public String getDbType() {
        return dbType;
    }
    public void setSerialVersionUID(long serialVersionUID) {
    }
    public void set_id(String _id) {
        this._id = _id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }
    public void setAuthorsValue(String authorsValue) {
        this.authorsValue = authorsValue;
    }
    public void setStudyField(List<String> studyField) {
        this.studyField = studyField;
    }
    public void setStudyFieldValue(String studyFieldValue) {
        this.studyFieldValue = studyFieldValue;
    }
    public void setCitationCount(Integer citationCount) {
        this.citationCount = citationCount;
    }
    public void setDoi(String doi) {
        this.doi = doi;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    public void setYear(Integer year) {
        this.year = year;
    }
    public void setPageStart(String pageStart) {
        this.pageStart = pageStart;
    }
    public void setPageEnd(String pageEnd) {
        this.pageEnd = pageEnd;
    }
    public void setDocType(String docType) {
        this.docType = docType;
    }
    public void setUrl(List<String> url) {
        this.url = url;
    }
    public void setAbstractContent(String abstractContent) {
        this.abstractContent = abstractContent;
    }
    public void setLang(List<String> lang) {
        this.lang = lang;
    }
    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }
    public void setKeywordsValue(String keywordsValue) {
        this.keywordsValue = keywordsValue;
    }
    public void setDbType(String dbType) {
        this.dbType = dbType;
    }


}
