package com.insurance.policy.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "user-service", url = "http://localhost:8081")

//@Component
public interface UserClient {
    @GetMapping("/auth/validate")
    String validateUser(@RequestHeader("Authorization") String token);
}
