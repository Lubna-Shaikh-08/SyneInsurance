package com.insurance.policy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
 
/*
* Entry point of Policy Service
*/
@SpringBootApplication
@EnableFeignClients(basePackages = "com.insurance.policy.client")

public class PolicyServiceApplication {
 
    public static void main(String[] args) {
        SpringApplication.run(PolicyServiceApplication.class, args);
    }
}