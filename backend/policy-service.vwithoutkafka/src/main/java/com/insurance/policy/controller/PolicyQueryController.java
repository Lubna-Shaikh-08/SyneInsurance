package com.insurance.policy.controller;
 
import com.insurance.policy.model.Policy;
import com.insurance.policy.model.PolicyRead;
import com.insurance.policy.service.PolicyQueryService;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
import java.util.UUID;
 
/*
 * PolicyQueryController
 *
 * Handles all CUSTOMER operations (READ operations)
 */
@RestController
@RequestMapping("/api/policies")
public class PolicyQueryController {
 
    private final PolicyQueryService service;
 
    public PolicyQueryController(PolicyQueryService service) {
        this.service = service;
    }
 
    /*
     * GET ALL ACTIVE POLICIES
     * GET /api/policies
     */
    @GetMapping
    public List<PolicyRead> getActivePolicies() {
        return service.getActivePolicies();
    }
 
    /*
     * GET POLICY DETAILS BY ID
     * GET /api/policies/{policyId}
     */
    @GetMapping("/{policyId}")
    public Policy getPolicyById(@PathVariable UUID policyId) {
        return service.getPolicy(policyId);
    }
}
 