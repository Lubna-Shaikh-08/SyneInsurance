package com.spring.payment_service.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.payment_service.entity.Payment;

import java.util.Optional;
import java.util.UUID;
 
public interface PaymentRepository extends JpaRepository<Payment, Long> {
 
    Optional<Payment> findByClaimId(UUID claimId);
 
    Optional<Payment> findByRazorpayOrderId(String razorpayOrderId);
}
 