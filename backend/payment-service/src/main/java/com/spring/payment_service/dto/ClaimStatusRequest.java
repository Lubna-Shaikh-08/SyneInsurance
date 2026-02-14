package com.spring.payment_service.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class ClaimStatusRequest {
	
	private UUID claimId;
	private String status;

}
