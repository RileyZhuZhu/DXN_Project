package com.hsfw.pmauthzuul;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.cloud.netflix.zuul.EnableZuulProxy;
import org.springframework.scheduling.annotation.EnableScheduling;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@EnableZuulProxy
@EnableEurekaClient
@SpringBootApplication(exclude= {DataSourceAutoConfiguration.class} ,scanBasePackages = {"com.hsfw.pmauthzuul","com.hsfw.dbmodule"})
@MapperScan({"com.hsfw.dbmodule.dao","com.hsfw.dbmodule.cypher","com.hsfw.dbmodule.customer"})
@EnableScheduling
@EnableSwagger2
public class PmAuthZuulApplication {

    public static void main(String[] args) {
        SpringApplication.run(PmAuthZuulApplication.class, args);
    }

}