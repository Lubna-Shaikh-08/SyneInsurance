package com.spring.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentNotificationEvent {

    private String eventId;          // UUID (idempotency key)

    private String eventType;        // PAYMENT_CAPTURED / PAYMENT_FAILED

    private String paymentId;

    private String claimId;

    private String userId;

    private Double amount;

    private String paymentMethod;

    private String transactionId;

    private String razorpayOrderId;

    private String status;           // CAPTURED / FAILED

    private OffsetDateTime occurredAt;
}
