package com.insurance.policy.model;
 
import jakarta.persistence.*;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
 
/*
 * Read-optimized policy table
 * Used for customer listing
 */
@Entity
@Table(name = "policy_read")
public class PolicyRead {
 
    @Id
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "policy_id", columnDefinition= "CHAR(36)")
    private UUID policyId;
 
    private String name;
    private Double premium;
 
    @Column(name = "is_active")
    private Boolean isActive;
 
    // getters & setters
    public UUID getPolicyId() { return policyId; }
    public void setPolicyId(UUID policyId) { this.policyId = policyId; }
 
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
 
    public Double getPremium() { return premium; }
    public void setPremium(Double premium) { this.premium = premium; }
 
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean active) { isActive = active; }
}
 