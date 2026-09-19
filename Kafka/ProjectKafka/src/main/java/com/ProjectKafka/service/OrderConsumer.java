package com.ProjectKafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
	@KafkaListener(topics = "kafkaorders", groupId = "kafkaorder-group")
	public void consume(String event) {
		System.out.println("Received event: " + event);
	
	}
}
