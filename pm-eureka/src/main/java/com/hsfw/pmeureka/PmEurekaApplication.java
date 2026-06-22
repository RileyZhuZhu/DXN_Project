package com.hsfw.pmeureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.cloud.netflix.hystrix.EnableHystrix;
@EnableEurekaServer
@EnableHystrix
@SpringBootApplication
public class PmEurekaApplication {

    public static void main(String[] args) {
        SpringApplication.run(PmEurekaApplication.class, args);
    }

}
