package com.insurance.policy.kafka;
 
import org.springframework.stereotype.Component;
 
/*
* Kafka producer placeholder
* Currently no real Kafka integration
*/
@Component   // ✅ VERY IMPORTANT
public class PolicyEventProducer {
 
    public void publishPolicyCreated(String policyId) {
        // No-op for now
        System.out.println("Policy created event: " + policyId);
    }
}