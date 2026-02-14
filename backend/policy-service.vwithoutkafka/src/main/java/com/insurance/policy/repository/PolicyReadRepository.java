package com.insurance.policy.repository;

import com.insurance.policy.model.PolicyRead;
import org.springframework.data.jpa.repository.JpaRepository;
 
import java.util.List;
import java.util.UUID;
 
public interface PolicyReadRepository extends JpaRepository<PolicyRead, UUID> {
 
    List<PolicyRead> findByIsActiveTrue();
}