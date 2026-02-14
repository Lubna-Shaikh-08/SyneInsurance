// ...existing code...
package com.insurance.policy.dto;

public class PolicyCreateRequest {

    private String name;
    private Double premium;
    private Double coverage;
    private Integer tenureMonths;
    private Boolean isActive;

    public PolicyCreateRequest() {
    }

    public PolicyCreateRequest(String name, Double premium, Double coverage, Integer tenureMonths, Boolean isActive) {
        this.name = name;
        this.premium = premium;
        this.coverage = coverage;
        this.tenureMonths = tenureMonths;
        this.isActive = isActive;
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

    public Double getCoverage() {
        return coverage;
    }

    public void setCoverage(Double coverage) {
        this.coverage = coverage;
    }

    public Integer getTenureMonths() {
        return tenureMonths;
    }

    public void setTenureMonths(Integer tenureMonths) {
        this.tenureMonths = tenureMonths;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    @Override
    public String toString() {
        return "PolicyCreateRequest{" +
                "name='" + name + '\'' +
                ", premium=" + premium +
                ", coverage=" + coverage +
                ", tenureMonths=" + tenureMonths +
                ", isActive=" + isActive +
                '}';
    }
}
