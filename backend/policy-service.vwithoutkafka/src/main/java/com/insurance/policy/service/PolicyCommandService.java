package com.insurance.policy.service;
 
import com.insurance.policy.dto.PolicyCreateRequest;
import com.insurance.policy.kafka.PolicyEventProducer;
import com.insurance.policy.model.Policy;
import com.insurance.policy.model.PolicyRead;
import com.insurance.policy.repository.PolicyReadRepository;
import com.insurance.policy.repository.PolicyRepository;
import org.springframework.stereotype.Service;
 
import java.util.UUID;
 
/*
 * PolicyCommandService
 *
 * Handles all WRITE operations:
 * - Create policy
 * - Update policy
 * - Delete policy
 * - Activate / Deactivate policy
 *
 * Also keeps READ model in sync (Partial CQRS)
 */
@Service
public class PolicyCommandService {
 
    PolicyRepository policyRepository;
    PolicyReadRepository policyReadRepository;
    PolicyEventProducer eventProducer;
 
    public PolicyCommandService(
            PolicyRepository policyRepository,
            PolicyReadRepository policyReadRepository,
            PolicyEventProducer eventProducer) {
 
        this.policyRepository = policyRepository;
        this.policyReadRepository = policyReadRepository;
       this.eventProducer = eventProducer;
    }
 
    /*
     * CREATE POLICY
     * Admin creates new policy
     */
    public Policy createPolicy(PolicyCreateRequest request) {
 
        // Convert DTO → Entity
        Policy policy = new Policy();
        policy.setName(request.getName());
        policy.setPremium(request.getPremium());
        policy.setCoverage(request.getCoverage());
        policy.setTenureMonths(request.getTenureMonths());
        policy.setIsActive(request.getIsActive());
 
        // Save to WRITE table
        Policy savedPolicy = policyRepository.save(policy);
 
        // Sync READ table
        syncReadModel(savedPolicy);
 
        // Publish event (Kafka placeholder)
//        eventProducer.publishPolicyCreated(savedPolicy.getPolicyId().toString());
// 
        return savedPolicy;
    }
 
    /*
     * UPDATE POLICY
     */
    public Policy updatePolicy(UUID policyId, PolicyCreateRequest request) {
 
        Policy existingPolicy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));
 
        // Update fields
        existingPolicy.setName(request.getName());
        existingPolicy.setPremium(request.getPremium());
        existingPolicy.setCoverage(request.getCoverage());
        existingPolicy.setTenureMonths(request.getTenureMonths());
        existingPolicy.setIsActive(request.getIsActive());
 
        Policy updatedPolicy = policyRepository.save(existingPolicy);
 
        // Sync READ table
        syncReadModel(updatedPolicy);
 
        return updatedPolicy;
    }
 
    /*
     * DELETE POLICY (Hard delete)
     * Removes from both tables
     */
    public void deletePolicy(UUID policyId) {
 
        if (!policyRepository.existsById(policyId)) {
            throw new RuntimeException("Policy not found");
        }
 
        policyRepository.deleteById(policyId);
        policyReadRepository.deleteById(policyId);
    }
 
    /*
     * ACTIVATE POLICY (Soft lifecycle control)
     */
    public Policy activatePolicy(UUID policyId) {
 
        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));
 
        policy.setIsActive(true);
 
        Policy updated = policyRepository.save(policy);
 
        syncReadModel(updated);
 
        return updated;
    }
 
    /*
     * DEACTIVATE POLICY
     */
    public Policy deactivatePolicy(UUID policyId) {
 
        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));
 
        policy.setIsActive(false);
 
        Policy updated = policyRepository.save(policy);
 
        syncReadModel(updated);
 
        return updated;
    }
 
    /*
     * PRIVATE METHOD
     * Keeps READ model synchronized with WRITE model
     */
    private void syncReadModel(Policy policy) {
 
        PolicyRead read = policyReadRepository.findById(policy.getPolicyId())
                .orElse(new PolicyRead());
 
        read.setPolicyId(policy.getPolicyId());
        read.setName(policy.getName());
        read.setPremium(policy.getPremium());
        read.setIsActive(policy.getIsActive());
 
        policyReadRepository.save(read);
    }
}
 