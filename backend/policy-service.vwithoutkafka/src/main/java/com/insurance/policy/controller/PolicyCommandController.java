package com.insurance.policy.controller;
 
import com.insurance.policy.dto.PolicyCreateRequest;
import com.insurance.policy.model.Policy;
import com.insurance.policy.service.PolicyCommandService;
import org.springframework.web.bind.annotation.*;
 
import java.util.UUID;
 
/*
 * PolicyCommandController
 *
 * Handles all ADMIN operations (WRITE operations)
 */
@RestController
@RequestMapping("/api/admin/policies")
public class PolicyCommandController {
 
    private final PolicyCommandService service;
 
    public PolicyCommandController(PolicyCommandService service) {
        this.service = service;
    }
 
    /*
     * CREATE POLICY
     * POST /api/admin/policies
     */
    @PostMapping
    public Policy createPolicy(@RequestBody PolicyCreateRequest request) {
        return service.createPolicy(request);
    }
 
    /*
     * UPDATE POLICY
     * PUT /api/admin/policies/{policyId}
     */
    @PutMapping("/{policyId}")
    public Policy updatePolicy(@PathVariable UUID policyId,
                               @RequestBody PolicyCreateRequest request) {
        return service.updatePolicy(policyId, request);
    }
 
    /*
     * DELETE POLICY (Hard delete)
     * DELETE /api/admin/policies/{policyId}
     */
    @DeleteMapping("/{policyId}")
    public String deletePolicy(@PathVariable UUID policyId) {
        service.deletePolicy(policyId);
        return "Policy deleted successfully";
    }
 
    /*
     * ACTIVATE POLICY
     * PATCH /api/admin/policies/{policyId}/activate
     */
    @PatchMapping("/{policyId}/activate")
    public Policy activatePolicy(@PathVariable UUID policyId) {
        return service.activatePolicy(policyId);
    }
 
    /*
     * DEACTIVATE POLICY
     * PATCH /api/admin/policies/{policyId}/deactivate
     */
    @PatchMapping("/{policyId}/deactivate")
    public Policy deactivatePolicy(@PathVariable UUID policyId) {
        return service.deactivatePolicy(policyId);
    }
}
 