package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;

@RestController
public class QueryController {

	private final OrderService service;
	public QueryController(OrderService orderService) {
		this.service = orderService;
	}

	@GetMapping("/orders/{orderId}")
	public Order getOrderById(@PathVariable Long orderId) {
		return service.getOrderById(orderId);
	}
	
	@GetMapping("/orders/customer/{customerName}")
	public List<Order> getOrdersByCustomerName(@PathVariable String customerName) {
		return service.getOrdersByCustomerName(customerName);
	}
}