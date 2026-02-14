package com.spring.payment_service.kafka;

import java.time.OffsetDateTime;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.payment_service.dto.NotificationDTO;

@RestController
@RequestMapping("/payment-producer")
public class PaymentProducerController {
	
	private final PaymentEventPublisher publisher;
	
	public PaymentProducerController(PaymentEventPublisher publisher) {
		this.publisher = publisher;
	}
	
	 @PostMapping("/publish")
	    public ResponseEntity<String> publish(@RequestBody NotificationDTO event) {
	        // Ensure event has minimum required fields
	        if (event.getEventId() == null) event.setEventId(UUID.randomUUID().toString());
	        if (event.getOccurredAt() == null) event.setOccurredAt(OffsetDateTime.now());
	        if (event.getEventType() == null) event.setEventType("PAYMENT_CAPTURED");

	        publisher.publish(event);
	        return ResponseEntity.ok("Published to Kafka topic: payment-events, eventId=" + event.getEventId());
	    }

	    // 2) Quick dummy event (no body needed)
	    @PostMapping("/publish-dummy")
	    public ResponseEntity<String> publishDummy() {
	        NotificationDTO ev = new NotificationDTO();
	        ev.setEventId(UUID.randomUUID().toString());
	        ev.setEventType("PAYMENT_CAPTURED");
	        ev.setPaymentId("PAY_TEST_001");
	        ev.setClaimId("CLM00");
	        ev.setUserId("USR01");
	        ev.setAmount(10000.0);
	        ev.setPaymentMethod("UPI");
	        ev.setTransactionId("TXN_TEST_001");
	        ev.setRazorpayOrderId("ORDER_TEST_001");
	        ev.setStatus("CAPTURED");
	        ev.setOccurredAt(OffsetDateTime.now());

	        publisher.publish(ev);
	        return ResponseEntity.ok("Dummy payment event published. eventId=" + ev.getEventId());
	    }
	}


