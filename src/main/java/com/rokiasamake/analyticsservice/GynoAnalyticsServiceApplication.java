package com.rokiasamake.analyticsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class GynoAnalyticsServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GynoAnalyticsServiceApplication.class, args);
    }

}
