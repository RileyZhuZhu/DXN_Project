package com.hsfw.dbmodule.vo.wqzf;

import java.util.List;
import java.util.Map;

import io.swagger.annotations.ApiModelProperty;

/**
 * @title 条件VO
 * @description 检索添加
 * @author huangyy
 * @date Dec 12, 2025
 * @version 1.0
 */

public class ConditionVo {
    
    //主键id
    @ApiModelProperty(value = "id")
    private Integer id;

    @ApiModelProperty(value = "ids")
    private List<String> ids;
    
    //文章标题
    @ApiModelProperty(value = "标题")
    private String title;

       //文章标题
    @ApiModelProperty(value = "标题")
    private String name;

    @ApiModelProperty(value = "文章id列表")
    private List<String> articleIds;

    @ApiModelProperty(value = "作者")
    private String authors;

    @ApiModelProperty(value = "文档类型 literature：文献、patent：专利")
    private String type;

    //出处
    @ApiModelProperty(value = "文档出处")
    private List<String> publishers;

    @ApiModelProperty(value = "涉及领域")
    private String studyField;

    //检索值
    @ApiModelProperty(value = "关键词")
    private String keywords;

    @ApiModelProperty(value = "开始时间")
    private String startTime;

    @ApiModelProperty(value = "结束时间")
    private String endTime;

    @ApiModelProperty(value = "页码")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页数量")
    private Integer pageSize = 10;

    List<Map<String, Object>> idAndType;

    public Integer getId() {
        return id;
    }
    public List<String> getIds() {
        return ids;
    }
    public String getTitle() {
        return title;
    }
    public String getName() {
        return name;
    }
    public List<String> getArticleIds() {
        return articleIds;
    }
    public String getAuthors() {
        return authors;
    }
    public String getType() {
        return type;
    }
    public List<String> getPublishers() {
        return publishers;
    }
    public String getStudyField() {
        return studyField;
    }
    public String getKeywords() {
        return keywords;
    }
    public String getStartTime() {
        return startTime;
    }
    public String getEndTime() {
        return endTime;
    }
    public Integer getPageNum() {
        return pageNum;
    }
    public Integer getPageSize() {
        return pageSize;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public void setIds(List<String> ids) {
        this.ids = ids;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setArticleIds(List<String> articleIds) {
        this.articleIds = articleIds;
    }
    public void setAuthors(String authors) {
        this.authors = authors;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setPublishers(List<String> publishers) {
        this.publishers = publishers;
    }
    public void setStudyField(String studyField) {
        this.studyField = studyField;
    }
    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }
    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }




}
