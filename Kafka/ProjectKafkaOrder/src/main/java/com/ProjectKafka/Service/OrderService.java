package com.ProjectKafka.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ProjectKafka.Entity.Orderkafka;
import com.ProjectKafka.Repository.OrderRepository;
@Service
public class OrderService {
	@Autowired
	private OrderProducer producer;

	@Autowired
	private OrderRepository repo;
	
	public String createOrder(Orderkafka order) {
		order.setStatus("PENDING");
		repo.save(order);
		producer.sendOrderEvent(order);
		return "Order created and saga started";
	}
}
