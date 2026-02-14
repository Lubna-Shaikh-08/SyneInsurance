package com.spring.dto;

import lombok.Data;

@Data
public class Claim {
	
	private String claimId;
	private String policyId;
	private String customerId;
	private double amount;
	private String status;

}
