package com.insurance.policy.repository;
 
import com.insurance.policy.model.PolicyEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
 
import java.util.UUID;
 
public interface EnrollmentRepository
        extends JpaRepository<PolicyEnrollment, UUID> {
}