package com.spring.payment_service.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.spring.payment_service.dto.NotificationDTO;

@Service
public class PaymentEventPublisher {

    private final KafkaTemplate<String, NotificationDTO> kafkaTemplate;

    public PaymentEventPublisher(KafkaTemplate<String, NotificationDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(NotificationDTO event) {
        kafkaTemplate.send("payment-events", event.getUserId(), event);
    }
}
