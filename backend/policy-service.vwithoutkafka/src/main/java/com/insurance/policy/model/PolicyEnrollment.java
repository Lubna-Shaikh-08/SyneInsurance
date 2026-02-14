// ...existing code...
package com.insurance.policy.model;

import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/*
 * Enrollment table
 * OWNED by Enrollment Service
 * Policy Service reads only (future use)
 */
@Entity
@Table(name = "policy_enrollment")
public class PolicyEnrollment {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(
            name = "UUID",
            strategy = "org.hibernate.id.UUIDGenerator"
    )
    @Column(name = "enrollment_id", updatable = false, nullable = false)
    private UUID enrollmentId;

    @Column(name = "customer_id", nullable = false)
    private UUID customerId;

    @Column(name = "policy_id", nullable = false)
    private UUID policyId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    public PolicyEnrollment() {
    }

    public PolicyEnrollment(UUID enrollmentId, UUID customerId, UUID policyId, Status status, LocalDate startDate, LocalDate endDate) {
        this.enrollmentId = enrollmentId;
        this.customerId = customerId;
        this.policyId = policyId;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public UUID getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(UUID enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }

    public UUID getPolicyId() {
        return policyId;
    }

    public void setPolicyId(UUID policyId) {
        this.policyId = policyId;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        PolicyEnrollment that = (PolicyEnrollment) o;
        return Objects.equals(enrollmentId, that.enrollmentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enrollmentId);
    }

    @Override
    public String toString() {
        return "PolicyEnrollment{" +
                "enrollmentId=" + enrollmentId +
                ", customerId=" + customerId +
                ", policyId=" + policyId +
                ", status=" + status +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                '}';
    }

    public enum Status {
        PENDING_PAYMENT,
        ACTIVE,
        EXPIRED
    }
}
// ...existing code...