package com.insurance.policy.service;
 
import com.insurance.policy.model.Policy;
import com.insurance.policy.model.PolicyRead;
import com.insurance.policy.repository.PolicyReadRepository;
import com.insurance.policy.repository.PolicyRepository;
import org.springframework.stereotype.Service;
 
import java.util.List;
import java.util.UUID;
 
@Service
public class PolicyQueryService {
 
    private final PolicyReadRepository policyReadRepository;
    private final PolicyRepository policyRepository;
 
    public PolicyQueryService(
            PolicyReadRepository policyReadRepository,
            PolicyRepository policyRepository) {
 
        this.policyReadRepository = policyReadRepository;
        this.policyRepository = policyRepository;
    }
 
    public List<PolicyRead> getActivePolicies() {
        return policyReadRepository.findByIsActiveTrue();
    }
 
    public Policy getPolicy(UUID policyId) {
        return policyRepository.findById(policyId).orElse(null);
    }
}
 