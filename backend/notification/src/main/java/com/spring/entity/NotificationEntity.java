package com.spring.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
    name = "notifications",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_notifications_event_id", columnNames = "event_id")
    }
)
public class NotificationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // NEW: for idempotency (webhook retries)
    @Column(name = "event_id", length = 60, unique = true)
    private String eventId;

    // NEW: user-specific notifications
    @Column(name = "user_id", length = 50)
    private String userId;

    @Column(name="event_type", length = 30, nullable = false)
    private String eventType;

    // Existing claim fields (still useful)
    @Column(name="claim_id", length = 50)
    private String claimId;

    @Column(name="policy_id", length = 50)
    private String policyId;

    // customerId can be used as userId if you want, but keep both for now
    @Column(name="customer_id", length = 50)
    private String customerId;

    // NEW: generic reference (paymentId etc.)
    @Column(name = "reference_id", length = 80)
    private String referenceId;

    // NEW: message formatting for bell UI / DB history
    @Column(name = "title", length = 120)
    private String title;

    @Column(name = "message", length = 255)
    private String message;

    // FIX: remove precision/scale for Double (avoids Hibernate error)
    @Column(name="amount")
    private BigDecimal amount;

    @Column(name="status", length = 30)
    private String status;

    @Column(name="created_at", columnDefinition = "DATETIME", nullable = false)
    private LocalDateTime createdAt;

    public NotificationEntity() {}

    @PrePersist
    public void onCreate() {
        if (createdAt == null) createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getClaimId() { return claimId; }
    public void setClaimId(String claimId) { this.claimId = claimId; }

    public String getPolicyId() { return policyId; }
    public void setPolicyId(String policyId) { this.policyId = policyId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getReferenceId() { return referenceId; }
    public void setReferenceId(String referenceId) { this.referenceId = referenceId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
