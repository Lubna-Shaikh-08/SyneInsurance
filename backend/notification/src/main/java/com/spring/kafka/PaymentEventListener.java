package com.spring.kafka;

import com.spring.dto.PaymentNotificationEvent;
import com.spring.entity.NotificationEntity;
import com.spring.repository.NotificationRepository;

import java.math.BigDecimal;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentEventListener {

    private final NotificationRepository repo;
    private final SimpMessagingTemplate messagingTemplate;

    public PaymentEventListener(NotificationRepository repo, SimpMessagingTemplate messagingTemplate) {
        this.repo = repo;
        this.messagingTemplate = messagingTemplate;
    }

    @KafkaListener(topics = "payment-events", groupId = "notification-group")
    public void listen(PaymentNotificationEvent ev) {

        System.out.println(">>> PAYMENT EVENT RECEIVED: eventId=" + ev.getEventId()
                + ", userId=" + ev.getUserId()
                + ", paymentId=" + ev.getPaymentId()
                + ", status=" + ev.getStatus());

        NotificationEntity n = new NotificationEntity();
        n.setEventId(ev.getEventId());               // idempotency
        n.setUserId(ev.getUserId());                 // target user
        n.setEventType(ev.getEventType());           // PAYMENT_CAPTURED etc.

        n.setClaimId(ev.getClaimId());               // optional but useful context
        n.setAmount(ev.getAmount() != null? BigDecimal.valueOf(ev.getAmount()):null);
        n.setStatus(ev.getStatus());

        // store paymentId in generic referenceId
        n.setReferenceId(ev.getPaymentId());

        // pretty message for UI bell
        String title = "Payment " + (ev.getStatus() != null ? ev.getStatus() : "UPDATE");
        String msg = "Payment " + ev.getStatus()
                + " for Claim " + ev.getClaimId()
                + " Amount: " + ev.getAmount()
                + (ev.getPaymentMethod() != null ? (" via " + ev.getPaymentMethod()) : "");

        n.setTitle(title);
        n.setMessage(msg);

        NotificationEntity saved;
        try {
            saved = repo.save(n);
        } catch (DataIntegrityViolationException dup) {
            // event_id already exists -> duplicate webhook retry
            System.out.println(">>> DUPLICATE eventId ignored: " + ev.getEventId());
            return;
        }

        // send ONLY to that user's topic
        messagingTemplate.convertAndSend("/topic/notifications/" + ev.getUserId(), saved);
    }
}
