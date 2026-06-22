package com.hsfw.dbmodule.config;

import com.mongodb.MongoClientURI;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.mongo.MongoProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.mongodb.MongoDbFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.SimpleMongoDbFactory;

/**
 * MongoDB多数据库配置类
 * 用于配置和管理多个MongoDB数据库连接，包括：
 * 1. 文献数据库（literature_db）
 * 2. 专利数据库（patent_db）
 */
@Configuration
public class MultipleMongoConfig {

    /**
     * 主MongoDB配置
     * 从application.properties或yaml文件中读取前缀为"spring.data.mongodb"的配置
     * 标记为@Primary以满足Spring Boot自动配置的需求
     */
    @Primary
    @Bean(name = "mongoProperties")
    @ConfigurationProperties(prefix = "spring.data.mongodb")
    public MongoProperties mongoProperties() {
        // 创建默认配置，避免配置文件中未指定时出现空指针
        MongoProperties properties = new MongoProperties();
        return properties;
    }

    /**
     * 文献数据库配置
     * 从application.properties或yaml文件中读取前缀为"spring.data.mongodb.literature"的配置
     * 用于连接literature_db数据库
     */
    @Bean(name = "literatureMongoProperties")
    @ConfigurationProperties(prefix = "spring.data.mongodb.literature")
    public MongoProperties literatureMongoProperties() {
        return new MongoProperties();
    }

    /**
     * 专利数据库配置
     * 从application.properties或yaml文件中读取前缀为"spring.data.mongodb.patent"的配置
     * 用于连接patent_db数据库
     */
    @Bean(name = "patentMongoProperties")
    @ConfigurationProperties(prefix = "spring.data.mongodb.patent")
    public MongoProperties patentMongoProperties() {
        return new MongoProperties();
    }

    /**
     * 文献MongoDbFactory
     * 创建文献数据库（literature_db）的MongoDbFactory实例
     * 用于获取文献数据库连接和执行操作
     */
    @Bean(name = "literatureMongoDbFactory")
    public MongoDbFactory literatureMongoDbFactory(@Qualifier("literatureMongoProperties") MongoProperties mongoProperties) {
        // 如果没有配置文献数据库URI，使用默认配置
        if (mongoProperties.getUri() == null || mongoProperties.getUri().isEmpty()) {
            return new SimpleMongoDbFactory(new MongoClientURI("mongodb://localhost:27017/literature_db"));
        }
        return new SimpleMongoDbFactory(new MongoClientURI(mongoProperties.getUri()));
    }

    /**
     * 专利MongoDbFactory
     * 创建专利数据库（patent_db）的MongoDbFactory实例
     * 用于获取专利数据库连接和执行操作
     */
    @Bean(name = "patentMongoDbFactory")
    public MongoDbFactory patentMongoDbFactory(@Qualifier("patentMongoProperties") MongoProperties mongoProperties) {
        // 如果没有配置专利数据库URI，使用默认配置
        if (mongoProperties.getUri() == null || mongoProperties.getUri().isEmpty()) {
            return new SimpleMongoDbFactory(new MongoClientURI("mongodb://localhost:27017/patent_db"));
        }
        return new SimpleMongoDbFactory(new MongoClientURI(mongoProperties.getUri()));
    }

    /**
     * 文献MongoTemplate
     * 创建文献数据库（literature_db）的MongoTemplate实例
     * 用于对文献数据库进行CRUD操作
     */
    @Bean(name = "literatureMongoTemplate")
    public MongoTemplate literatureMongoTemplate(@Qualifier("literatureMongoDbFactory") MongoDbFactory mongoDbFactory) {
        return new MongoTemplate(mongoDbFactory);
    }

    /**
     * 专利MongoTemplate
     * 创建专利数据库（patent_db）的MongoTemplate实例
     * 用于对专利数据库进行CRUD操作
     */
    @Bean(name = "patentMongoTemplate")
    public MongoTemplate patentMongoTemplate(@Qualifier("patentMongoDbFactory") MongoDbFactory mongoDbFactory) {
        return new MongoTemplate(mongoDbFactory);
    }
    
    /**
     * 主MongoDbFactory
     * 标记为@Primary以满足Spring Boot自动配置的需求
     * 使用主配置创建MongoDbFactory实例
     */
    @Primary
    @Bean(name = "mongoDbFactory")
    public MongoDbFactory mongoDbFactory(@Qualifier("mongoProperties") MongoProperties mongoProperties) {
        // 如果没有配置主数据库URI，返回null或使用默认配置
        if (mongoProperties.getUri() == null || mongoProperties.getUri().isEmpty()) {
            // 使用文献数据库作为默认数据库，避免启动失败
            return new SimpleMongoDbFactory(new MongoClientURI("mongodb://localhost:27017/default_db"));
        }
        return new SimpleMongoDbFactory(new MongoClientURI(mongoProperties.getUri()));
    }
    
    /**
     * 主MongoTemplate
     * 标记为@Primary以满足Spring Boot自动配置的需求
     */
    @Primary
    @Bean(name = "mongoTemplate")
    public MongoTemplate mongoTemplate(@Qualifier("mongoDbFactory") MongoDbFactory mongoDbFactory) {
        return new MongoTemplate(mongoDbFactory);
    }
}
