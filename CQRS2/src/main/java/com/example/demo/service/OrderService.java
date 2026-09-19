package com.example.demo.service;

import java.util.List;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Order;
import com.example.demo.repository.OrderRepository;

@Service
public class OrderService {
	private final OrderRepository or;

	public OrderService(OrderRepository or) {
		super();
		this.or = or;
	}
	@KafkaListener(topics = "order-event", groupId = "query-group")
    public void consumeOrderEvent(Order order) {
		 System.out.println("Received Event Payload: " + order);
        // Save the order to the database
		if ("CREATED".equals(order.getStatus())) {
			or.save(order);
			System.out.println("Order event consumed: " + order);
		} 	else {
			System.out.println("Order event ignored (not CREATED): " + order);
		}
    }

	public Order getOrderById(Long id) {
		return or.findById(id)
				.orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
	}
	
	public List<Order> getOrdersByCustomerName(String customerName) {
		return or.findByCustomerName(customerName);
	}
}
