package com.spring.payment_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.spring.payment_service.dto.ClaimStatusRequest;

import java.util.UUID;

@FeignClient(name = "CLAIM-SERVICE")

public interface ClaimClient {
	
	@PostMapping("/claims/change-status")
	void changeClaimStatus(@RequestBody ClaimStatusRequest request);

}
