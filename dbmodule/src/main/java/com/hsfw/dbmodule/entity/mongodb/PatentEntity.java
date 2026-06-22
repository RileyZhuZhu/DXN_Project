package com.hsfw.dbmodule.entity.mongodb;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 * 专利实体类
 */
@Document(collection = "invention_patents")  // 默认集合
public class PatentEntity extends BaseMongoEntity {
    
    private static final long serialVersionUID = 1L;
    
    // 专利号
    @Field("patent_number")
    private String patentNumber;
    
    // 申请号
    @Field("application_number")
    private String applicationNumber;
    
    // 申请日期
    @Field("application_date")
    private String applicationDate;
    
    // 公开日期
    @Field("publication_date")
    private String publicationDate;
    
    // 授权日期
    @Field("grant_date")
    private String grantDate;
    
    // IPC分类号
    @Field("ipc_classification")
    private String ipcClassification;
    
    // 法律状态
    @Field("legal_status")
    private String legalStatus;


    public long getSerialVersionUID() {
        return serialVersionUID;
    }
    public String getPatentNumber() {
        return patentNumber;
    }
    public String getApplicationNumber() {
        return applicationNumber;
    }
    public String getApplicationDate() {
        return applicationDate;
    }
    public String getPublicationDate() {
        return publicationDate;
    }
    public String getGrantDate() {
        return grantDate;
    }
    public String getIpcClassification() {
        return ipcClassification;
    }
    public String getLegalStatus() {
        return legalStatus;
    }
    public void setSerialVersionUID(long serialVersionUID) {
    }
    public void setPatentNumber(String patentNumber) {
        this.patentNumber = patentNumber;
    }
    public void setApplicationNumber(String applicationNumber) {
        this.applicationNumber = applicationNumber;
    }
    public void setApplicationDate(String applicationDate) {
        this.applicationDate = applicationDate;
    }
    public void setPublicationDate(String publicationDate) {
        this.publicationDate = publicationDate;
    }
    public void setGrantDate(String grantDate) {
        this.grantDate = grantDate;
    }
    public void setIpcClassification(String ipcClassification) {
        this.ipcClassification = ipcClassification;
    }
    public void setLegalStatus(String legalStatus) {
        this.legalStatus = legalStatus;
    }




}

