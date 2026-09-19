package com.ProjectKafkaPayment.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ProjectKafkaPayment.dto.Order;
import com.ProjectKafkaPayment.entity.PaymentKafka;
import com.ProjectKafkaPayment.repository.PaymentRepository;

@Service
public class PaymentService {
	
	private final PaymentRepository repo;

	
	private final KafkaTemplate<String, Object> kafkaTemplate;
	

	public PaymentService(PaymentRepository repo, KafkaTemplate<String, Object> kafkaTemplate) {
		super();
		this.repo = repo;
		this.kafkaTemplate = kafkaTemplate;
	}


	@KafkaListener(topics = "inventory-reserved-kafka")
	public void processPayment(Order order) {

		PaymentKafka payment = new PaymentKafka();
		payment.setOrderId(order.getId());
		Boolean Value=new Random().nextBoolean();
		//Boolean value2=TRUE;
	//	boolean value3=true;

		if (Value) {
			payment.setStatus("SUCCESS");
			repo.save(payment);
			System.out.println("payyment proccesedv successfully");
			kafkaTemplate.send("payment-processed-kafka", order);
			// Only Order Service will Listen
		} else {
			System.out.println("payyment failed successfully");
			payment.setStatus("FAILED");
			System.out.println("payyment failed successfully");
			repo.save(payment);
			
			kafkaTemplate.send("payment-failed-kafka", order);
			// Inventory & order Services will Listen
		}
	}
}
