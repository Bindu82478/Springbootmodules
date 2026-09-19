package com.ProjectKafka.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ProjectKafka.Entity.Orderkafka;
import com.ProjectKafka.Repository.OrderRepository;

@Service
public class OrderConsumer {
	@Autowired
	private OrderRepository repo;
	
	@KafkaListener(topics = "payment-processed-kafka", groupId = "saga-group-kafka")
	public void handlePaymentSuccess(Orderkafka order) {
	    Orderkafka existing = repo.findById(order.getId()).get();
	    existing.setStatus("COMPLETED");
	    repo.save(existing);
	}

	@KafkaListener(topics = "payment-failed-kafka", groupId = "saga-group-kafka")
	public void handlePaymentFailure(Orderkafka order) {
		System.out.println("Handling payment-failed");
	    Orderkafka existing = repo.findById(order.getId()).get();
	    existing.setStatus("CANCELLED");
	    repo.save(existing);
	}
}
