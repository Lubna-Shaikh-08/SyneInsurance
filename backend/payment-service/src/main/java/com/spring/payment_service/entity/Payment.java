package com.spring.payment_service.entity;


import jakarta.persistence.*;
import lombok.*;
 
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
 
@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;
    
    @Column(columnDefinition = "VARCHAR(36)")
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID claimId;

 
    private Long userId;
    private Double amount;
    private String paymentMethod;
 
    private String transactionId;
    private String razorpayOrderId;
    private String razorpayPaymentId;
 
    private String status;
 
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
 