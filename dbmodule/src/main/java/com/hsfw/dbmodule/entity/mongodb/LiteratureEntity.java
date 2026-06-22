package com.hsfw.dbmodule.entity.mongodb;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 * 文献实体类
 */
@Document(collection = "book_chapters")  // 默认集合
public class LiteratureEntity extends BaseMongoEntity {
    
    private static final long serialVersionUID = 1L;
    
    // 卷号（期刊文章特有）
    @Field("volume")
    private String volume;
    
    // 期号（期刊文章特有）
    @Field("issue")
    private String issue;
    
    // 来源（期刊文章特有）
    @Field("source")
    private String source;


    public long getSerialVersionUID() {
        return serialVersionUID;
    }
    public String getVolume() {
        return volume;
    }
    public String getIssue() {
        return issue;
    }
    public String getSource() {
        return source;
    }
    public void setSerialVersionUID(long serialVersionUID) {
    }
    public void setVolume(String volume) {
        this.volume = volume;
    }
    public void setIssue(String issue) {
        this.issue = issue;
    }
    public void setSource(String source) {
        this.source = source;
    }




}
