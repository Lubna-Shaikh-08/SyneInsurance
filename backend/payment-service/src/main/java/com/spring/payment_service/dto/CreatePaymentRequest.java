package com.spring.payment_service.dto;


import java.util.UUID;

import lombok.Data;
 
@Data
public class CreatePaymentRequest {
 
    private UUID claimId;
    private Long userId;
    private Double amount;
}
 