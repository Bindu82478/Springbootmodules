package com.ProjectKafka.Service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ProjectKafka.Entity.Orderkafka;

@Service
public class OrderProducer {
	private final KafkaTemplate<String, Object> kafkaTemplate;
    public OrderProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrderEvent(Orderkafka order) {
    	System.out.println("Sending order event: " + order.getId());
        kafkaTemplate.send("order-created-kafka", order);
    }
}
