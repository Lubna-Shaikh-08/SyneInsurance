// ...existing code...
package com.insurance.policy.dto;
 
import java.util.UUID;
 
/*
 * Sent to Enrollment Service (future)
 */
public class EnrollmentRequest {
 
    private UUID policyId;
    private UUID customerId;

    public EnrollmentRequest() {
    }

    public EnrollmentRequest(UUID policyId, UUID customerId) {
        this.policyId = policyId;
        this.customerId = customerId;
    }

    public UUID getPolicyId() {
        return policyId;
    }

    public void setPolicyId(UUID policyId) {
        this.policyId = policyId;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }

    @Override
    public String toString() {
        return "EnrollmentRequest{" +
                "policyId=" + policyId +
                ", customerId=" + customerId +
                '}';
    }
}
