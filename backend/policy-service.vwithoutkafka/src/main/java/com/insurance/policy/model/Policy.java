package com.insurance.policy.model;
 
import jakarta.persistence.*;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
 
/*
* Master policy table (WRITE model)
* Owned by Policy Service
*/
@Entity
@Table(name = "policy")
public class Policy {
 
    @Id
    @GeneratedValue
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "policy_id" , columnDefinition = "CHAR(36)")
    private UUID policyId;
 
    private String name;
    private Double premium;
    private Double coverage;
 
    @Column(name = "tenure_months")
    private Integer tenureMonths;
 
    @Column(name = "is_active")
    private Boolean isActive;
 
    // getters & setters
    public UUID getPolicyId() { return policyId; }
    public void setPolicyId(UUID policyId) { this.policyId = policyId; }
 
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
 
    public Double getPremium() { return premium; }
    public void setPremium(Double premium) { this.premium = premium; }
 
    public Double getCoverage() { return coverage; }
    public void setCoverage(Double coverage) { this.coverage = coverage; }
 
    public Integer getTenureMonths() { return tenureMonths; }
    public void setTenureMonths(Integer tenureMonths) { this.tenureMonths = tenureMonths; }
 
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean active) { isActive = active; }
}