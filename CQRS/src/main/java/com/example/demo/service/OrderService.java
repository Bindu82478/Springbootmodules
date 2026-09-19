package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Order;
import com.example.demo.orderrepo.OrderRepository;

@Service
public class OrderService {
	@Autowired
	private OrderRepository repo;
	
	private final KafkaTemplate<String, Object> kafkaTemplate;
    public OrderService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
	
	public String createOrder(Order order) {
		order.setStatus("CREATED");
		repo.save(order);
		kafkaTemplate.send("order-event", order);
		return "Order Created Successfully";
	}
}
