package com.spring.kafka;

import com.spring.dto.Claim;
import com.spring.entity.NotificationEntity;
import com.spring.service.NotificationDbService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class ClaimEventConsumer {

    private final SimpMessagingTemplate messagingTemplate;
    private final NotificationDbService dbService;

    public ClaimEventConsumer(SimpMessagingTemplate messagingTemplate,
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



/*
 * package com.spring.kafka;
 * 
 * import org.springframework.kafka.annotation.KafkaListener; import
 * org.springframework.messaging.simp.SimpMessagingTemplate; import
 * org.springframework.stereotype.Service;
 * 
 * import com.spring.dto.Claim;
 * 
 * @Service public class ClaimEventConsumer {
 * 
 * private final SimpMessagingTemplate messagingTemplate;
 * 
 * public ClaimEventConsumer(SimpMessagingTemplate messagingtemplate) {
 * this.messagingTemplate = messagingtemplate; }
 * 
 * 
 * @KafkaListener(topics="claim-created",groupId="notification-group") public
 * void consume(Claim claim) {
 * 
 * System.out.println("Claim Received"); System.out.println("Claim ID: " +
 * claim.getClaimId()); System.out.println("Policy ID: " + claim.getPolicyId());
 * System.out.println("Customer ID: " + claim.getCustomerId());
 * System.out.println("Amount: " + claim.getAmount());
 * System.out.println("Status: " + claim.getStatus()); }
 * 
 * 
 * @KafkaListener(topics="claim-created",groupId="notification-group") public
 * void listen(Claim claim) {
 * 
 * System.out.println("Claim Received: "+ claim);
 * 
 * messagingTemplate.convertAndSend("/topic/notifications",claim);
 * 
 * }
 * 
 * 
 * }
 */