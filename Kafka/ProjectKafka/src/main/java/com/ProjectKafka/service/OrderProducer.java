package com.ProjectKafka.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {
private final KafkaTemplate<String, String> kafkaTemplate;
	
	public OrderProducer(KafkaTemplate<String, String> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}
	
	public String sendOrderEvent(String event) {
		kafkaTemplate.send("kafkaorders", event);
		return "Order event sent to Kafka: " + event;
	}
}
