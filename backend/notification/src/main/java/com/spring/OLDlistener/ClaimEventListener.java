package com.spring.OLDlistener;

import com.spring.dto.Claim;
import com.spring.entity.NotificationEntity;
import com.spring.service.NotificationDbService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class ClaimEventListener {

    private final SimpMessagingTemplate messagingTemplate;
    private final NotificationDbService dbService;

    public ClaimEventListener(SimpMessagingTemplate messagingTemplate,
                              NotificationDbService dbService) {
        this.messagingTemplate = messagingTemplate;
        this.dbService = dbService;
    }

    @KafkaListener(topics = "claim-created", groupId = "notification-group")
    public void listen(Claim claim) {

      System.out.println(">>> KAFKA RECEIVED claimId=" + claim.getClaimId());

      NotificationEntity saved = dbService.saveClaimCreated(claim);
      System.out.println(">>> DB SAVED id=" + saved.getId());

      messagingTemplate.convertAndSend("/topic/notifications", saved);
    }

}
