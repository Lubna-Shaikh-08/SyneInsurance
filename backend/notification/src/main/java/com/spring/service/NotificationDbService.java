package com.spring.service;

import com.spring.dto.Claim;
import com.spring.entity.NotificationEntity;
import com.spring.repository.NotificationRepository;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class NotificationDbService {

    private final NotificationRepository repo;

    public NotificationDbService(NotificationRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public NotificationEntity saveClaimCreated(Claim claim) {
        NotificationEntity n = new NotificationEntity();
        n.setEventType("CLAIM_CREATED");
        n.setClaimId(claim.getClaimId());
        n.setPolicyId(claim.getPolicyId());
        n.setCustomerId(claim.getCustomerId());
        n.setAmount(BigDecimal.valueOf(claim.getAmount()));
        n.setStatus(claim.getStatus());
        return repo.save(n);
    }

    public List<NotificationEntity> getAll() {
        return repo.findAll();
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    public void clearAll() {
        repo.deleteAll();
    }
}
