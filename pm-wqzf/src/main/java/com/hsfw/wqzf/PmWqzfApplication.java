package com.hsfw.wqzf;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.actuate.autoconfigure.security.servlet.ManagementWebSecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableEurekaClient
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class, SecurityAutoConfiguration.class,
        ManagementWebSecurityAutoConfiguration.class},
        scanBasePackages = {"com.hsfw.wqzf", "com.hsfw.dbmodule"})
@MapperScan({"com.hsfw.dbmodule.dao", "com.hsfw.dbmodule.cypher"})
@ServletComponentScan
@EnableScheduling
public class PmWqzfApplication {

    public static void main(String[] args) {
        SpringApplication.run(PmWqzfApplication.class, args);
    }

}