package com.hsfw.pmbasicdata.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser.Feature;

/**
 * JSON 工具类，提供统一的 ObjectMapper 配置
 * 处理 UTF-8 BOM 问题
 * @author hyy
 * @date 2026-03-16
 */
public class JsonUtils {
    
    /**
     * 统一配置的 ObjectMapper 实例
     */
    private static final ObjectMapper JSONMAPPER;
    
    static {
        // 创建配置好的 JsonFactory
        JsonFactory jsonFactory = new JsonFactory();
        // 配置 JsonFactory 以允许注释
        jsonFactory.enable(com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_COMMENTS);
        
        // 使用配置好的 JsonFactory 创建 ObjectMapper
        JSONMAPPER = new ObjectMapper(jsonFactory);
        
        // 配置 ObjectMapper 以允许未加引号的字段名和单引号
        JSONMAPPER.configure(Feature.ALLOW_UNQUOTED_FIELD_NAMES, true);
        JSONMAPPER.configure(com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_SINGLE_QUOTES, true);
    }
    
    /**
     * 获取配置好的ObjectMapper实例
     * @return 配置好的ObjectMapper实例
     */
    public static ObjectMapper getObjectMapper() {
        return JSONMAPPER;
    }
}