package com.hsfw.pmefficiencyanaly;

import org.apache.catalina.connector.Connector;
import org.apache.catalina.startup.Tomcat;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.autoconfigure.security.servlet.ManagementWebSecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.web.ServerProperties;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableEurekaClient
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class, SecurityAutoConfiguration.class,
        ManagementWebSecurityAutoConfiguration.class},
        scanBasePackages = {"com.hsfw.pmefficiencyanaly", "com.hsfw.dbmodule"})
@MapperScan({"com.hsfw.dbmodule.dao", "com.hsfw.dbmodule.cypher"})
@ServletComponentScan
@EnableScheduling
public class PmEfficiencyanalyApplication {
    public static void main(String[] args) {
        SpringApplication.run(PmEfficiencyanalyApplication.class, args);
    }
}