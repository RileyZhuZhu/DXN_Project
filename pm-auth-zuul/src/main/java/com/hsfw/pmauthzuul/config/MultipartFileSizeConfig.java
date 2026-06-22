package com.hsfw.pmauthzuul.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.MultipartConfigFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.unit.DataSize;

import javax.servlet.MultipartConfigElement;

/**
 * @author wangzheyu
 * @version V1.0.0
 * @projectName parent
 * @title     MultipartFileSizeConfig
 * @date   2020/6/11 15:19
 */
@Configuration
public class MultipartFileSizeConfig {

    private String uplaodMax;

    /**
     * 配置文件上传大小
     */
    @Bean
    public MultipartConfigElement multipartConfigElement(){
        MultipartConfigFactory factory = new MultipartConfigFactory();
        //  单个数据大小 10240000M
        factory.setMaxFileSize(DataSize.ofKilobytes(Long.valueOf(uplaodMax)));
        /// 总上传数据大小 10240000M
        factory.setMaxRequestSize(DataSize.ofKilobytes(Long.valueOf(uplaodMax)));
        return factory.createMultipartConfig();
    }




    public void setUplaodMax(String uplaodMax) {
        this.uplaodMax = uplaodMax;
    }

    public String getUplaodMax() {
        return uplaodMax;
    }
}
