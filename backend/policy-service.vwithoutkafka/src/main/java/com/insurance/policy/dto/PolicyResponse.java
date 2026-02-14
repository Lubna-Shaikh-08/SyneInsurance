package com.insurance.policy.dto;
 
import java.util.UUID;
 
/*
* Response DTO sent to Customer
*/
public class PolicyResponse {
 
    private UUID policyId;
    private String name;
    private Double premium;
    private Integer tenureMonths;
	public UUID getPolicyId() {
		return policyId;
	}
	public void setPolicyId(UUID policyId) {
		this.policyId = policyId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getPremium() {
		return premium;
	}
	public void setPremium(Double premium) {
		this.premium = premium;
	}
	public Integer getTenureMonths() {
		return tenureMonths;
	}
	public void setTenureMonths(Integer tenureMonths) {
		this.tenureMonths = tenureMonths;
	}
 
    // getters & setters
}